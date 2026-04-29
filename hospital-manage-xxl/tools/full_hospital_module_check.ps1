param(
    [switch]$KeepRunning
)

$ErrorActionPreference = "Stop"

$projectRoot = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
$workspaceRoot = (Resolve-Path (Join-Path $projectRoot "..")).Path
$uiDist = Join-Path $workspaceRoot "hospital-manage\hospital-ui-admin-vue3\dist"
$logDir = Join-Path $projectRoot "runtime-logs"
New-Item -ItemType Directory -Force -Path $logDir | Out-Null

$base = "http://127.0.0.1:8091"
$checks = New-Object System.Collections.Generic.List[object]

function Add-Check([string]$name, [bool]$ok, [string]$detail) {
    $checks.Add([pscustomobject]@{
        name = $name
        ok = $ok
        detail = $detail
    }) | Out-Null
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
        return Invoke-RestMethod -Method $method -Uri $url -TimeoutSec 20
    }
    return Invoke-RestMethod -Method $method -Uri $url -ContentType "application/json" -Body ($body | ConvertTo-Json -Depth 10) -TimeoutSec 20
}

function Get-Page([string]$module, [int]$pageSize = 200) {
    return Invoke-Json "Get" "$base/admin-api/hospital/$module/page?pageNo=1&pageSize=$pageSize"
}

function Get-Ids([string]$module, [string]$idField) {
    $resp = Get-Page $module
    if ($resp.code -ne 200 -or -not $resp.data -or -not $resp.data.list) {
        return @()
    }
    return @($resp.data.list) | ForEach-Object { $_.$idField } | Where-Object { $_ -ne $null }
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

function Merge-Hashtable([hashtable]$target, [hashtable]$source) {
    foreach ($key in $source.Keys) {
        $target[$key] = $source[$key]
    }
    return $target
}

function Test-PageGetExport([string]$module, [string]$idField) {
    try {
        $page = Get-Page $module 10
        $total = if ($page.data) { [int]$page.data.total } else { 0 }
        Add-Check "page_$module" ($page.code -eq 200) "code=$($page.code), total=$total"

        $rows = if ($page.data -and $page.data.list) { @($page.data.list) } else { @() }
        if ($rows.Count -gt 0 -and $rows[0].$idField -ne $null) {
            $id = $rows[0].$idField
            $get = Invoke-Json "Get" "$base/admin-api/hospital/$module/get?id=$id"
            Add-Check "get_$module" ($get.code -eq 200) "id=$id, code=$($get.code)"
        } else {
            Add-Check "get_$module" $true "skipped: no row"
        }

        $export = Invoke-WebRequest -Uri "$base/admin-api/hospital/$module/export-excel?pageNo=1&pageSize=10" -UseBasicParsing -TimeoutSec 20
        Add-Check "export_$module" ($export.StatusCode -eq 200 -and $export.RawContentLength -ge 0) "status=$($export.StatusCode), bytes=$($export.RawContentLength)"
    } catch {
        Add-Check "module_$module" $false $_.Exception.Message
    }
}

function Test-Crud([string]$module, [string]$idField, [hashtable]$createBody, [hashtable]$updatePatch) {
    $createdId = $null
    try {
        $before = Get-Ids $module $idField
        $create = Invoke-Json "Post" "$base/admin-api/hospital/$module/create" $createBody
        Add-Check "create_$module" ($create.code -eq 200 -and [bool]$create.data) "code=$($create.code), data=$($create.data)"

        Start-Sleep -Seconds 1
        $after = Get-Ids $module $idField
        $createdId = Find-NewId $before $after
        Add-Check "created_id_$module" ($createdId -ne $null) "$idField=$createdId"
        if ($createdId -eq $null) {
            return
        }

        $get = Invoke-Json "Get" "$base/admin-api/hospital/$module/get?id=$createdId"
        Add-Check "crud_get_$module" ($get.code -eq 200 -and $get.data -ne $null) "code=$($get.code)"

        $updateBody = @{}
        foreach ($key in $createBody.Keys) {
            $updateBody[$key] = $createBody[$key]
        }
        $updateBody[$idField] = $createdId
        Merge-Hashtable $updateBody $updatePatch | Out-Null
        $update = Invoke-Json "Put" "$base/admin-api/hospital/$module/update" $updateBody
        Add-Check "update_$module" ($update.code -eq 200 -and [bool]$update.data) "code=$($update.code), data=$($update.data)"

        $delete = Invoke-Json "Delete" "$base/admin-api/hospital/$module/delete?id=$createdId"
        Add-Check "delete_$module" ($delete.code -eq 200 -and [bool]$delete.data) "code=$($delete.code), data=$($delete.data)"
        $createdId = $null
    } catch {
        Add-Check "crud_$module" $false $_.Exception.Message
    } finally {
        if ($createdId -ne $null) {
            try {
                Invoke-Json "Delete" "$base/admin-api/hospital/$module/delete?id=$createdId" | Out-Null
            } catch {
            }
        }
    }
}

function Start-StaticUi() {
    if (-not (Test-Path $uiDist)) {
        Add-Check "ui_dist" $false "dist not found: $uiDist"
        return
    }
    $uiOut = Join-Path $logDir "ui_static.out.log"
    $uiErr = Join-Path $logDir "ui_static.err.log"
    $python = (Get-Command python -ErrorAction SilentlyContinue)
    if (-not $python) {
        Add-Check "ui_static_start" $false "python command not found"
        return
    }
    $proc = Start-Process -FilePath $python.Source -ArgumentList "-m", "http.server", "3000", "--bind", "127.0.0.1" -WorkingDirectory $uiDist -RedirectStandardOutput $uiOut -RedirectStandardError $uiErr -WindowStyle Hidden -PassThru
    $proc.Id | Set-Content -Path (Join-Path $logDir "ui.pid") -Encoding Ascii
    $ready = Wait-Http "http://127.0.0.1:3000" 30
    Add-Check "ui_static_start" $ready "pid=$($proc.Id), url=http://127.0.0.1:3000"
}

function Count-MenuNodes($menus) {
    $count = 0
    foreach ($menu in @($menus)) {
        if ($null -eq $menu) {
            continue
        }
        $count++
        if ($menu.children) {
            $count += Count-MenuNodes $menu.children
        }
    }
    return $count
}

$moduleIds = [ordered]@{
    "patient" = "patientId"
    "drug" = "drugId"
    "bed" = "bedId"
    "drug-inbound" = "inboundId"
    "drug-outbound" = "outboundId"
    "drug-scrap" = "scrapId"
    "supplier" = "supplierId"
    "outpatient-registration" = "registrationId"
    "outpatient-medical-record" = "medicalRecordId"
    "outpatient-prescription" = "prescriptionId"
    "outpatient-prescription-item" = "itemId"
    "outpatient-charge" = "chargeId"
    "inpatient-registration" = "inpatientId"
    "inpatient-advice" = "adviceId"
    "inpatient-course-record" = "courseId"
    "inpatient-drug-delivery" = "deliveryId"
    "inpatient-nursing-record" = "nursingId"
    "inpatient-settlement" = "settlementId"
    "inspection-apply" = "applyId"
    "inspection-item" = "itemId"
    "inspection-report" = "reportId"
    "patient-follow" = "followId"
}

try {
    & (Join-Path $PSScriptRoot "stop_xxl_stack.ps1") | Out-Host
    & (Join-Path $PSScriptRoot "start_xxl_stack.ps1") | Out-Host

    Add-Check "server_ready" (Wait-Http "http://127.0.0.1:8090" 20) "url=http://127.0.0.1:8090"
    Add-Check "client_ready" (Wait-Http "$base/admin-api/system/auth/get-permission-info" 20) "url=$base"

    Start-StaticUi
    try {
        $ui = Invoke-WebRequest -Uri "http://127.0.0.1:3000" -UseBasicParsing -TimeoutSec 10
        Add-Check "ui_home" ($ui.StatusCode -eq 200 -and $ui.Content.Contains("<div id=`"app`"")) "status=$($ui.StatusCode)"
    } catch {
        Add-Check "ui_home" $false $_.Exception.Message
    }

    try {
        $login = Invoke-Json "Post" "$base/admin-api/system/auth/login" @{
            username = "admin"
            password = "admin123"
            captchaVerification = ""
        }
        Add-Check "admin_login" ($login.code -eq 200) "code=$($login.code)"
    } catch {
        Add-Check "admin_login" $false $_.Exception.Message
    }

    try {
        $perm = Invoke-Json "Get" "$base/admin-api/system/auth/get-permission-info"
        $menuCount = if ($perm.data -and $perm.data.menus) { @($perm.data.menus).Count } else { 0 }
        $menuNodeCount = if ($perm.data -and $perm.data.menus) { Count-MenuNodes $perm.data.menus } else { 0 }
        Add-Check "permission_info" ($perm.code -eq 200 -and $menuNodeCount -ge 20) "code=$($perm.code), rootMenus=$menuCount, menuNodes=$menuNodeCount"
    } catch {
        Add-Check "permission_info" $false $_.Exception.Message
    }

    foreach ($module in $moduleIds.Keys) {
        Test-PageGetExport $module $moduleIds[$module]
    }

    $stamp = [DateTimeOffset]::Now.ToUnixTimeMilliseconds()
    Test-Crud "patient" "patientId" @{
        patientName = "Auto Patient $stamp"
        gender = "1"
        age = 31
        idCard = "AUTO$stamp"
        phone = "138$($stamp.ToString().Substring(5,8))"
        address = "Auto Test Address"
        patientType = "0"
        status = "0"
        createBy = "codex"
        updateBy = "codex"
        remark = "full_check_create"
    } @{
        remark = "full_check_update"
    }

    Test-Crud "drug" "drugId" @{
        drugNo = "AUTO-DRUG-$stamp"
        drugName = "Auto Drug $stamp"
        specification = "10mg"
        manufacturer = "Auto Test"
        dosageForm = "tablet"
        drugType = "0"
        unit = "box"
        unitPrice = 12.5
        stock = 10
        warningStock = 2
        expireDate = "2030-01-01"
        status = "0"
        createBy = "codex"
        updateBy = "codex"
        remark = "full_check_create"
    } @{
        stock = 11
        remark = "full_check_update"
    }

    Test-Crud "bed" "bedId" @{
        bedNo = "AUTO-BED-$stamp"
        wardNo = "AUTO-WARD"
        wardName = "Auto Ward"
        deptId = 1
        deptName = "Auto Dept"
        bedType = "0"
        status = "0"
        bedPrice = 50
        createBy = "codex"
        updateBy = "codex"
        remark = "full_check_create"
    } @{
        status = "1"
        remark = "full_check_update"
    }

    Test-Crud "supplier" "supplierId" @{
        supplierName = "Auto Supplier $stamp"
        supplierCode = "AUTO-SUP-$stamp"
        contactPerson = "Auto Contact"
        contactPhone = "139$($stamp.ToString().Substring(5,8))"
        supplierType = "0"
        status = "0"
        createBy = "codex"
        updateBy = "codex"
        remark = "full_check_create"
    } @{
        remark = "full_check_update"
    }

    Test-Crud "outpatient-registration" "registrationId" @{
        patientId = 1
        patientName = "Auto Patient"
        registrationNo = "AUTO-REG-$stamp"
        deptId = 1
        department = "Auto Dept"
        doctorId = "1"
        doctorName = "Auto Doctor"
        registrationType = "0"
        registrationFee = 10
        registrationStatus = "0"
        registrationDate = "2026-04-29"
        registrationTime = "2026-04-29 10:00:00"
        status = "0"
        createBy = "codex"
        updateBy = "codex"
        remark = "full_check_create"
    } @{
        status = "1"
        remark = "full_check_update"
    }

    Test-Crud "outpatient-prescription" "prescriptionId" @{
        recordId = 1
        medicalRecordId = 1
        registrationId = 1
        patientId = 1
        doctorId = 1
        prescriptionNo = "AUTO-RX-$stamp"
        prescriptionType = "0"
        diagnosis = "Auto Diagnosis"
        totalAmount = 12.5
        status = "0"
        prescriptionDate = "2026-04-29 10:00:00"
        createBy = "codex"
        updateBy = "codex"
        remark = "full_check_create"
    } @{
        status = "1"
        remark = "full_check_update"
    }

    Test-Crud "outpatient-prescription-item" "itemId" @{
        prescriptionId = 1
        drugId = 1
        drugName = "Auto Drug"
        specification = "10mg"
        unit = "box"
        unitPrice = 1.25
        quantity = 2
        dosage = "1 tablet"
        frequency = "bid"
        route = "po"
        totalPrice = 2.5
        createBy = "codex"
        updateBy = "codex"
        remark = "full_check_create"
    } @{
        quantity = 3
        remark = "full_check_update"
    }

    Test-Crud "inpatient-registration" "inpatientId" @{
        patientId = 1
        registrationNo = "AUTO-IN-$stamp"
        deptId = 1
        deptName = "Auto Dept"
        bedId = 1
        bedNo = "A001"
        doctorId = 1
        doctorName = "Auto Doctor"
        admissionType = "0"
        admissionReason = "Auto Reason"
        admissionTime = "2026-04-29 10:00:00"
        status = "0"
        depositAmount = "100"
        deposit = 100
        createBy = "codex"
        updateBy = "codex"
        remark = "full_check_create"
    } @{
        status = "1"
        remark = "full_check_update"
    }

    try {
        $rawPatient = Invoke-Json "Get" "$base/patient/list"
        Add-Check "rpc_patient_list" (@($rawPatient).Count -ge 1) "count=$(@($rawPatient).Count)"
    } catch {
        Add-Check "rpc_patient_list" $false $_.Exception.Message
    }
    try {
        $rawDrug = Invoke-Json "Get" "$base/drug/list"
        Add-Check "rpc_drug_list" (@($rawDrug).Count -ge 1) "count=$(@($rawDrug).Count)"
    } catch {
        Add-Check "rpc_drug_list" $false $_.Exception.Message
    }
} finally {
    if (-not $KeepRunning) {
        & (Join-Path $PSScriptRoot "stop_xxl_stack.ps1") | Out-Host
    }
}

$failed = @($checks | Where-Object { -not $_.ok })
Write-Output ("FULL_CHECK_TOTAL=" + $checks.Count)
Write-Output ("FULL_CHECK_FAILED=" + $failed.Count)
$checks | Format-Table -AutoSize

if ($failed.Count -gt 0) {
    exit 2
}
exit 0
