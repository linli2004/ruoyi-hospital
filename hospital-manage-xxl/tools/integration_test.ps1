param(
    [string]$BaseUrl = "http://127.0.0.1:8091",
    [switch]$StartLocalStack,
    [switch]$KeepRunning
)

$ErrorActionPreference = "Stop"

$checks = New-Object System.Collections.Generic.List[object]
$created = New-Object System.Collections.Generic.List[object]

function Add-Check([string]$name, [bool]$ok, [string]$detail) {
    $checks.Add([pscustomobject]@{
        name = $name
        ok = $ok
        detail = $detail
    }) | Out-Null
    if (-not $ok) {
        throw "$name failed: $detail"
    }
}

function Wait-Http([string]$url, [int]$timeoutSec = 120) {
    $end = (Get-Date).AddSeconds($timeoutSec)
    while ((Get-Date) -lt $end) {
        try {
            $resp = Invoke-WebRequest -Uri $url -UseBasicParsing -TimeoutSec 3
            if ($resp.StatusCode -ge 200 -and $resp.StatusCode -lt 500) {
                return $true
            }
        } catch {
            if ($_.Exception.Response) {
                $status = [int]$_.Exception.Response.StatusCode
                if ($status -ge 200 -and $status -lt 500) {
                    return $true
                }
            }
        }
        Start-Sleep -Seconds 2
    }
    return $false
}

function Invoke-Json([string]$method, [string]$url, $body = $null) {
    if ($null -eq $body) {
        return Invoke-RestMethod -Method $method -Uri $url -TimeoutSec 30
    }
    return Invoke-RestMethod -Method $method -Uri $url -ContentType "application/json" -Body ($body | ConvertTo-Json -Depth 12) -TimeoutSec 30
}

function Add-QueryParams([string]$url, [hashtable]$query) {
    if ($null -eq $query) {
        return $url
    }
    foreach ($key in $query.Keys) {
        if ($null -eq $query[$key]) {
            continue
        }
        $encodedKey = [uri]::EscapeDataString([string]$key)
        $encodedValue = [uri]::EscapeDataString([string]$query[$key])
        $url = "$url&$encodedKey=$encodedValue"
    }
    return $url
}

function Get-Page([string]$module, [int]$pageSize = 500, [hashtable]$query = @{}) {
    $url = "$BaseUrl/admin-api/hospital/$module/page?pageNo=1&pageSize=$pageSize"
    return Invoke-Json "Get" (Add-QueryParams $url $query)
}

function Get-Ids([string]$module, [string]$idField, [hashtable]$query = @{}) {
    $page = Get-Page $module 500 $query
    if ($page.code -ne 200 -or -not $page.data -or -not $page.data.list) {
        return @()
    }
    return @($page.data.list) | ForEach-Object { $_.$idField } | Where-Object { $_ -ne $null }
}

function Find-NewId($before, $after) {
    $beforeSet = @{}
    foreach ($id in @($before)) {
        $beforeSet[[string]$id] = $true
    }
    $newIds = @($after) | Where-Object { -not $beforeSet.ContainsKey([string]$_) }
    if ($newIds.Count -gt 0) {
        return ($newIds | Sort-Object -Descending | Select-Object -First 1)
    }
    return ($after | Sort-Object -Descending | Select-Object -First 1)
}

function Create-Module([string]$module, [string]$idField, [hashtable]$body, [bool]$cleanup = $true, [hashtable]$query = @{}) {
    $before = Get-Ids $module $idField $query
    $resp = Invoke-Json "Post" "$BaseUrl/admin-api/hospital/$module/create" $body
    Add-Check "create_$module" ($resp.code -eq 200 -and [bool]$resp.data) "code=$($resp.code), data=$($resp.data)"
    Start-Sleep -Milliseconds 500
    $after = Get-Ids $module $idField $query
    $id = Find-NewId $before $after
    Add-Check "id_$module" ($id -ne $null) "$idField=$id"
    if ($cleanup) {
        $created.Add([pscustomobject]@{ module = $module; id = $id }) | Out-Null
    }
    return $id
}

function Get-Module([string]$module, [long]$id) {
    $resp = Invoke-Json "Get" "$BaseUrl/admin-api/hospital/$module/get?id=$id"
    Add-Check "get_$module" ($resp.code -eq 200 -and $resp.data -ne $null) "id=$id, code=$($resp.code)"
    return $resp.data
}

function Cleanup-Created() {
    foreach ($item in @($created | Sort-Object { $_.id } -Descending)) {
        try {
            Invoke-Json "Delete" "$BaseUrl/admin-api/hospital/$($item.module)/delete?id=$($item.id)" | Out-Null
        } catch {
        }
    }
}

$projectRoot = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
$started = $false

try {
    if ($StartLocalStack) {
        & (Join-Path $PSScriptRoot "stop_xxl_stack.ps1") | Out-Host
        & (Join-Path $PSScriptRoot "start_xxl_stack.ps1") | Out-Host
        $started = $true
    }

    Add-Check "client_ready" (Wait-Http "$BaseUrl/admin-api/system/auth/get-permission-info" 120) "url=$BaseUrl"

    $login = Invoke-Json "Post" "$BaseUrl/admin-api/system/auth/login" @{
        username = "admin"
        password = "admin123"
        captchaVerification = ""
    }
    Add-Check "admin_login" ($login.code -eq 200) "code=$($login.code)"

    $stamp = [DateTimeOffset]::Now.ToUnixTimeMilliseconds()
    $today = "2026-04-29"
    $nowText = "2026-04-29 10:00:00"

    $patientId = Create-Module "patient" "patientId" @{
        patientName = "Integration Patient $stamp"
        gender = "1"
        age = 35
        idCard = "IT$stamp"
        phone = "137$($stamp.ToString().Substring(5,8))"
        address = "Integration Test Address"
        patientType = "0"
        status = "0"
        createBy = "integration"
        updateBy = "integration"
        remark = "integration_patient"
    }
    $patient = Get-Module "patient" $patientId
    Add-Check "patient_created" ($patient.patientName -like "Integration Patient*") "patientId=$patientId"

    $drugId = Create-Module "drug" "drugId" @{
        drugNo = "IT-DRUG-$stamp"
        drugName = "Integration Drug $stamp"
        specification = "10mg"
        manufacturer = "Integration Factory"
        dosageForm = "tablet"
        drugType = "0"
        unit = "box"
        unitPrice = 5.25
        stock = 20
        warningStock = 2
        expireDate = "2030-01-01"
        status = "0"
        createBy = "integration"
        updateBy = "integration"
        remark = "integration_drug"
    }

    $registrationId = Create-Module "outpatient-registration" "registrationId" @{
        patientId = $patientId
        patientName = $patient.patientName
        registrationNo = "IT-REG-$stamp"
        deptId = 1
        department = "Integration Dept"
        doctorId = "1"
        doctorName = "Integration Doctor"
        registrationType = "0"
        registrationFee = 10
        registrationStatus = "0"
        registrationDate = $today
        registrationTime = $nowText
        status = "0"
        createBy = "integration"
        updateBy = "integration"
        remark = "integration_registration"
    }

    $prescriptionId = Create-Module "outpatient-prescription" "prescriptionId" @{
        recordId = 1
        medicalRecordId = 1
        registrationId = $registrationId
        patientId = $patientId
        doctorId = 1
        prescriptionNo = "IT-RX-$stamp"
        prescriptionType = "0"
        diagnosis = "Integration Diagnosis"
        totalAmount = 10.5
        status = "0"
        prescriptionDate = $nowText
        createBy = "integration"
        updateBy = "integration"
        remark = "integration_prescription"
    }

    $prescriptionItemId = Create-Module "outpatient-prescription-item" "itemId" @{
        prescriptionId = $prescriptionId
        drugId = $drugId
        drugName = "Integration Drug $stamp"
        specification = "10mg"
        unit = "box"
        unitPrice = 5.25
        quantity = 2
        dosage = "1 tablet"
        frequency = "bid"
        route = "po"
        totalPrice = 10.5
        createBy = "integration"
        updateBy = "integration"
        remark = "integration_prescription_item"
    }

    $stockResp = Invoke-WebRequest -Method Post -Uri "$BaseUrl/drug/updateStock?drugId=$drugId&quantity=-2" -UseBasicParsing -TimeoutSec 30
    Add-Check "drug_stock_deduct" ($stockResp.StatusCode -eq 200) "status=$($stockResp.StatusCode)"
    $rawDrug = Invoke-Json "Get" "$BaseUrl/drug/get?drugId=$drugId"
    Add-Check "drug_stock_after_deduct" ([int]$rawDrug.stockQuantity -eq 18) "stockQuantity=$($rawDrug.stockQuantity)"

    $chargeId = Create-Module "outpatient-charge" "chargeId" @{
        registrationId = $registrationId
        patientId = $patientId
        chargeNo = "IT-CHG-$stamp"
        chargeType = "0"
        totalAmount = 20.5
        actualAmount = 20.5
        paymentMethod = "cash"
        invoiceNo = "IT-INV-$stamp"
        chargeStatus = "1"
        cashierId = 1
        chargeTime = $nowText
        createBy = "integration"
        updateBy = "integration"
        remark = "integration_charge"
    } $false @{
        drugId = $drugId
        supplierId = $supplierId
    }
    $charge = Get-Module "outpatient-charge" $chargeId
    Add-Check "charge_links_patient" ([long]$charge.patientId -eq [long]$patientId) "chargeId=$chargeId, patientId=$($charge.patientId)"

    $supplierId = Create-Module "supplier" "supplierId" @{
        supplierName = "Integration Supplier $stamp"
        supplierCode = "IT-SUP-$stamp"
        contactPerson = "Integration Contact"
        contactPhone = "136$($stamp.ToString().Substring(5,8))"
        supplierType = "0"
        status = "0"
        createBy = "integration"
        updateBy = "integration"
        remark = "integration_supplier"
    }

    $bedId = Create-Module "bed" "bedId" @{
        bedNo = "IT-BED-$stamp"
        wardNo = "IT-WARD"
        wardName = "Integration Ward"
        deptId = 1
        deptName = "Integration Dept"
        bedType = "0"
        status = "0"
        bedPrice = 50
        createBy = "integration"
        updateBy = "integration"
        remark = "integration_bed"
    }

    $inpatientId = Create-Module "inpatient-registration" "inpatientId" @{
        patientId = $patientId
        registrationNo = "IT-IN-$stamp"
        deptId = 1
        deptName = "Integration Dept"
        bedId = $bedId
        bedNo = "IT-BED-$stamp"
        doctorId = 1
        doctorName = "Integration Doctor"
        admissionType = "0"
        admissionReason = "Integration Admission"
        admissionTime = $nowText
        status = "0"
        depositAmount = "100"
        deposit = 100
        createBy = "integration"
        updateBy = "integration"
        remark = "integration_inpatient"
    }
    $inpatient = Get-Module "inpatient-registration" $inpatientId
    Add-Check "inpatient_links_bed" ([long]$inpatient.bedId -eq [long]$bedId) "inpatientId=$inpatientId, bedId=$($inpatient.bedId)"

    $inboundId = Create-Module "drug-inbound" "inboundId" @{
        inboundNo = "IT-INB-$stamp"
        supplierId = $supplierId
        supplierName = "Integration Supplier $stamp"
        drugId = $drugId
        drugName = "Integration Drug $stamp"
        batchNo = "IT-BATCH-$stamp"
        quantity = 3
        unit = "box"
        unitPrice = 5.25
        totalAmount = 15.75
        inboundTime = $nowText
        operatorId = 1
        inboundStatus = "0"
        createBy = "integration"
        updateBy = "integration"
        remark = "integration_inbound"
    } $false @{
        drugId = $drugId
        supplierId = $supplierId
    }
    $inbound = Get-Module "drug-inbound" $inboundId
    Add-Check "inbound_links_supplier" ([long]$inbound.supplierId -eq [long]$supplierId) "inboundId=$inboundId, supplierId=$($inbound.supplierId)"

    $outboundId = Create-Module "drug-outbound" "outboundId" @{
        outboundNo = "IT-OUT-$stamp"
        drugId = $drugId
        drugName = "Integration Drug $stamp"
        batchNo = "IT-BATCH-$stamp"
        quantity = 1
        unit = "box"
        outboundType = "inpatient"
        recipientDept = "Integration Ward"
        recipientId = $inpatientId
        outboundTime = $nowText
        operatorId = 1
        outboundStatus = "0"
        relatedId = $inpatientId
        unitPrice = 5.25
        totalPrice = 5.25
        createBy = "integration"
        updateBy = "integration"
        remark = "integration_outbound"
    } $false @{
        drugId = $drugId
        outboundType = "inpatient"
    }
    $outbound = Get-Module "drug-outbound" $outboundId
    Add-Check "outbound_links_inpatient" ([long]$outbound.relatedId -eq [long]$inpatientId -or [long]$outbound.recipientId -eq [long]$inpatientId) "outboundId=$outboundId"

    Write-Output ("INTEGRATION_CHECK_TOTAL=" + $checks.Count)
    $checks | Format-Table -AutoSize
    Write-Output "Integration Test Passed"
} finally {
    Cleanup-Created
    if ($StartLocalStack -and -not $KeepRunning) {
        & (Join-Path $PSScriptRoot "stop_xxl_stack.ps1") | Out-Host
    }
}
