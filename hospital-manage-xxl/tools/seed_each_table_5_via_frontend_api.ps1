param(
    [string]$BaseUrl = "http://127.0.0.1:8091",
    [int]$RowsPerModule = 5,
    [string]$VerifyBatch = "",
    [switch]$VerifyOnly
)

$ErrorActionPreference = "Stop"

$modules = @(
    "patient",
    "drug",
    "supplier",
    "bed",
    "outpatient-registration",
    "outpatient-medical-record",
    "outpatient-prescription",
    "outpatient-prescription-item",
    "outpatient-charge",
    "inpatient-registration",
    "inpatient-advice",
    "inpatient-course-record",
    "inpatient-drug-delivery",
    "inpatient-nursing-record",
    "inpatient-settlement",
    "inspection-apply",
    "inspection-item",
    "inspection-report",
    "drug-inbound",
    "drug-outbound",
    "drug-scrap",
    "patient-follow"
)

function Invoke-Json([string]$Method, [string]$Url, $Body = $null, [hashtable]$Headers = @{}) {
    if ($null -eq $Body) {
        return Invoke-RestMethod -Method $Method -Uri $Url -Headers $Headers -TimeoutSec 30
    }
    return Invoke-RestMethod -Method $Method -Uri $Url -Headers $Headers -ContentType "application/json" -Body ($Body | ConvertTo-Json -Depth 12) -TimeoutSec 30
}

function Wait-Http([string]$Url, [int]$TimeoutSec = 60) {
    $end = (Get-Date).AddSeconds($TimeoutSec)
    while ((Get-Date) -lt $end) {
        try {
            $resp = Invoke-WebRequest -Uri $Url -UseBasicParsing -TimeoutSec 3
            if ($resp.StatusCode -ge 200 -and $resp.StatusCode -lt 500) {
                return $true
            }
        } catch {}
        Start-Sleep -Seconds 1
    }
    return $false
}

function Get-Page([string]$Module, [hashtable]$Headers) {
    return Invoke-Json "Get" "$BaseUrl/admin-api/hospital/$Module/page?pageNo=1&pageSize=2000" $null $Headers
}

function New-Common([string]$Batch, [int]$Index) {
    return @{
        tenantId = 1
        creator = "frontend-seed"
        updater = "frontend-seed"
        createBy = "frontend-seed"
        updateBy = "frontend-seed"
        createTime = "2026-04-29 10:00:00"
        updateTime = "2026-04-29 10:00:00"
        remark = "$Batch row $Index"
        status = "0"
    }
}

function Merge-Body([hashtable]$Base, [hashtable]$Extra) {
    $body = @{}
    foreach ($key in $Base.Keys) { $body[$key] = $Base[$key] }
    foreach ($key in $Extra.Keys) { $body[$key] = $Extra[$key] }
    return $body
}

function New-Body([string]$Module, [string]$Batch, [int]$Index) {
    $common = New-Common $Batch $Index
    $shortBatch = $Batch
    if ($shortBatch.Length -gt 8) {
        $shortBatch = $shortBatch.Substring($shortBatch.Length - 8)
    }
    $suffix = "$shortBatch-$Index"
    $patientName = "Seed Patient $suffix"
    $drugName = "Seed Drug $suffix"
    $supplierName = "Seed Supplier $suffix"

    switch ($Module) {
        "patient" {
            return Merge-Body $common @{
                patientName = $patientName
                gender = [string]($Index % 2)
                age = 25 + $Index
                idCard = "1101011990010100{0:D2}" -f $Index
                phone = "1389000{0:D4}" -f $Index
                address = "Seed Address $Index"
                allergyHistory = "None"
                pastMedicalHistory = "None"
                patientType = "0"
                deptId = 1
            }
        }
        "drug" {
            return Merge-Body $common @{
                drugNo = "SEED-DRUG-$suffix"
                drugCode = "SEED-DRUG-$suffix"
                drugName = $drugName
                specification = "10mg*10"
                manufacturer = "Seed Pharma"
                dosageForm = "tablet"
                drugType = "0"
                category = "0"
                unit = "box"
                price = 12.5 + $Index
                unitPrice = 12.5 + $Index
                stockQuantity = 100 + $Index
                stock = 100 + $Index
                minStock = 10
                warningStock = 10
                expiryDate = "2030-01-01 00:00:00"
                expireDate = "2030-01-01"
                supplierId = "1"
            }
        }
        "supplier" {
            return Merge-Body $common @{
                supplierName = $supplierName
                supplierCode = "SEED-SUP-$suffix"
                contactPerson = "Seed Contact $Index"
                contactPhone = "1399000{0:D4}" -f $Index
                phone = "1399000{0:D4}" -f $Index
                email = "seed$Index@example.test"
                address = "Seed Supplier Address $Index"
                licenseNo = "SEED-LIC-$suffix"
                qualification = "SEED-LIC-$suffix"
                licenceExpiry = "2030-12-31 00:00:00"
                qualificationExpire = "2030-12-31"
                businessScope = "Medical supplies"
                supplierType = "0"
                creditRating = "A"
            }
        }
        "bed" {
            return Merge-Body $common @{
                bedNo = "SEED-BED-$suffix"
                wardNo = "SEED-WARD"
                wardName = "Seed Ward"
                deptId = 1
                deptName = "Seed Dept"
                bedType = "0"
                bedPrice = 50 + $Index
                patientId = 1
                currentPatientId = 1
                doctorId = 1
                occupyTime = "2026-04-29 10:00:00"
                expectedDischargeTime = "2026-05-05 10:00:00"
            }
        }
        "outpatient-registration" {
            return Merge-Body $common @{
                patientId = 1
                patientName = $patientName
                registrationNo = "SEED-REG-$suffix"
                department = "Seed Dept"
                deptId = 1
                doctorId = "1"
                doctorName = "Seed Doctor"
                registrationType = "0"
                registrationFee = 20
                registrationStatus = "0"
                registrationTime = "2026-04-29 10:00:00"
                registrationDate = "2026-04-29"
                serialNumber = $Index
                registrationUserId = 1
            }
        }
        "outpatient-medical-record" {
            return Merge-Body $common @{
                registrationId = 1
                patientId = 1
                doctorId = 1
                chiefComplaint = "Seed chief complaint $Index"
                mainComplaint = "Seed chief complaint $Index"
                presentIllness = "Seed present illness"
                pastHistory = "None"
                pastIllness = "None"
                physicalExamination = "Normal"
                diagnosis = "Seed diagnosis"
                diagnosisResult = "Seed diagnosis"
                diagnosisCode = "SEED-DIAG"
                treatmentPlan = "Seed treatment"
                treatmentSuggest = "Seed treatment"
                advice = "Seed advice"
                visitDate = "2026-04-29 10:00:00"
                revisitTime = "2026-05-06 10:00:00"
            }
        }
        "outpatient-prescription" {
            return Merge-Body $common @{
                recordId = 1
                medicalRecordId = 1
                registrationId = 1
                patientId = 1
                doctorId = 1
                prescriptionNo = "SEED-RX-$suffix"
                prescriptionType = "0"
                diagnosis = "Seed diagnosis"
                totalAmount = 25.5
                prescriptionDate = "2026-04-29 10:00:00"
                prescriptionTime = "2026-04-29 10:00:00"
            }
        }
        "outpatient-prescription-item" {
            return Merge-Body $common @{
                prescriptionId = 1
                drugId = 1
                drugName = $drugName
                specification = "10mg*10"
                unit = "box"
                unitPrice = 5.25
                quantity = 2 + $Index
                dosage = "1 tablet"
                dosageUnit = "tablet"
                frequency = "bid"
                usageFrequency = "bid"
                route = "po"
                usage = "oral"
                usageNotes = "After meal"
                course = 3
                totalPrice = 10.5 + $Index
            }
        }
        "outpatient-charge" {
            return Merge-Body $common @{
                registrationId = 1
                patientId = 1
                chargeNo = "SEED-CHG-$suffix"
                chargeType = "0"
                totalAmount = 50 + $Index
                actualAmount = 50 + $Index
                registrationFee = 20
                drugFee = 20
                checkFee = 10
                totalFee = 50 + $Index
                paymentMethod = "cash"
                payType = "cash"
                invoiceNo = "SEED-INV-$suffix"
                chargeStatus = "1"
                payStatus = "1"
                cashierId = 1
                chargeUserId = 1
                chargeTime = "2026-04-29 10:00:00"
                payTime = "2026-04-29 10:00:00"
            }
        }
        "inpatient-registration" {
            return Merge-Body $common @{
                patientId = 1
                registrationId = 1
                registrationNo = "SEED-IN-$suffix"
                deptId = 1
                deptName = "Seed Dept"
                bedId = 1
                bedNo = "SEED-BED"
                doctorId = 1
                doctorName = "Seed Doctor"
                nurseId = 1
                admissionType = "0"
                admissionReason = "Seed admission reason"
                admissionDiagnosis = "Seed admission diagnosis"
                admissionTime = "2026-04-29 10:00:00"
                expectedDischargeTime = "2026-05-05 10:00:00"
                depositAmount = "100"
                deposit = 100
            }
        }
        "inpatient-advice" {
            return Merge-Body $common @{
                registrationId = 1
                inpatientId = 1
                patientId = 1
                doctorId = 1
                adviceNo = "SEED-ADV-$suffix"
                adviceType = "0"
                adviceContent = "Seed advice content $Index"
                startTime = "2026-04-29 10:00:00"
                stopTime = "2026-05-01 10:00:00"
                endTime = "2026-05-01 10:00:00"
                executeUserId = 1
                executeTime = "2026-04-29 12:00:00"
            }
        }
        "inpatient-course-record" {
            return Merge-Body $common @{
                registrationId = 1
                inpatientId = 1
                patientId = 1
                doctorId = 1
                recordId = 1
                recordType = "0"
                courseContent = "Seed course content $Index"
                recordTime = "2026-04-29 10:00:00"
                recorderId = "1"
                temperature = 36.5
                bloodPressure = "120/80"
                heartRate = 72
            }
        }
        "inpatient-drug-delivery" {
            return Merge-Body $common @{
                registrationId = 1
                inpatientId = 1
                adviceId = 1
                patientId = 1
                drugId = 1
                drugName = $drugName
                specification = "10mg*10"
                quantity = 1 + $Index
                unit = "box"
                dosage = 1
                dosageUnit = "tablet"
                usage = "oral"
                deliveryMethod = "ward"
                deliveryTime = "2026-04-29 10:00:00"
                nurseId = 1
                pharmacistId = 1
            }
        }
        "inpatient-nursing-record" {
            return Merge-Body $common @{
                recordId = 1
                registrationId = 1
                inpatientId = 1
                patientId = 1
                nurseId = 1
                recordType = "0"
                nursingContent = "Seed nursing content $Index"
                recordTime = "2026-04-29 10:00:00"
                vitalSigns = "Stable"
                temperature = "36.5"
                bloodPressure = "120/80"
                pulse = "72"
                heartRate = 72
                respiratoryRate = 18
            }
        }
        "inpatient-settlement" {
            return Merge-Body $common @{
                registrationId = 1
                inpatientId = 1
                patientId = 1
                settlementNo = "SEED-SET-$suffix"
                totalCost = 200 + $Index
                medicalInsurancePay = 80
                personalPay = 120 + $Index
                deposit = 100
                refundAmount = 0
                paymentMethod = "cash"
                settlementStatus = "1"
                settlementTime = "2026-04-29 10:00:00"
                cashierId = 1
                bedFee = 50
                drugFee = 50
                checkFee = 30
                treatmentFee = 40
                nursingFee = 20
                otherFee = 10
                totalFee = 200 + $Index
                payableFee = 120 + $Index
                paidFee = 120 + $Index
                refundFee = 0
                payType = "cash"
                settlementUserId = 1
                invoiceNo = "SEED-SET-INV-$suffix"
            }
        }
        "inspection-apply" {
            return Merge-Body $common @{
                patientId = 1
                doctorId = 1
                applyNo = "SEED-APP-$suffix"
                inspectionType = "blood"
                applyType = "blood"
                clinicalInfo = "Seed clinical info"
                inspectionPart = "blood"
                applyReason = "Seed apply reason"
                applyTime = "2026-04-29 10:00:00"
                scheduledTime = "2026-04-30 10:00:00"
                relatedId = 1
                deptId = 1
                inspectionItems = "Seed inspection item"
                totalPrice = 30 + $Index
                inspectionUserId = 1
            }
        }
        "inspection-item" {
            return Merge-Body $common @{
                itemNo = "SEED-ITEM-$suffix"
                itemCode = "SEED-ITEM-$suffix"
                itemName = "Seed Inspection Item $Index"
                category = "blood"
                itemType = "blood"
                description = "Seed description"
                itemDesc = "Seed description"
                sampleType = "blood"
                turnaroundTime = "24h"
                price = 30 + $Index
                itemPrice = 30 + $Index
            }
        }
        "inspection-report" {
            return Merge-Body $common @{
                applyId = 1
                itemId = 1
                itemName = "Seed Inspection Item"
                patientId = 1
                doctorId = 1
                reportNo = "SEED-RPT-$suffix"
                inspectionResult = "Normal"
                normalRange = "Normal"
                referenceRange = "Normal"
                resultDesc = "Seed result normal"
                reportStatus = "1"
                examinerId = 1
                reviewerId = 1
                checkUserId = 1
                examinationTime = "2026-04-29 10:00:00"
                reviewTime = "2026-04-29 11:00:00"
                reportTime = "2026-04-29 11:30:00"
                reportContent = "Seed report content $Index"
            }
        }
        "drug-inbound" {
            return Merge-Body $common @{
                inboundNo = "SEED-INB-$suffix"
                supplierId = 1
                supplierName = $supplierName
                drugId = 1
                drugName = $drugName
                batchNo = "SEED-BATCH-$suffix"
                quantity = 10 + $Index
                unit = "box"
                unitPrice = 5.25
                totalAmount = 52.5 + $Index
                totalPrice = 52.5 + $Index
                productionDate = "2026-01-01 00:00:00"
                expiryDate = "2030-01-01 00:00:00"
                expireDate = "2030-01-01"
                inboundTime = "2026-04-29 10:00:00"
                operatorId = 1
                inboundUserId = 1
                inboundStatus = "0"
            }
        }
        "drug-outbound" {
            return Merge-Body $common @{
                outboundNo = "SEED-OUT-$suffix"
                drugId = 1
                drugName = $drugName
                batchNo = "SEED-BATCH-$suffix"
                quantity = 1 + $Index
                unit = "box"
                outboundType = "0"
                recipientDept = "Seed Dept"
                recipientId = 1
                receiveUserId = 1
                outboundTime = "2026-04-29 10:00:00"
                operatorId = 1
                outboundUserId = 1
                outboundStatus = "0"
                relatedId = 1
                unitPrice = 5.25
                totalPrice = 5.25 + $Index
            }
        }
        "drug-scrap" {
            return Merge-Body $common @{
                scrapNo = "SEED-SCRAP-$suffix"
                drugId = 1
                drugName = $drugName
                batchNo = "SEED-BATCH-$suffix"
                quantity = 1 + $Index
                unit = "box"
                scrapReason = "Expired sample"
                scrapTime = "2026-04-29 10:00:00"
                operatorId = 1
                scrapUserId = 1
                approveUserId = 1
                approveTime = "2026-04-29 11:00:00"
                scrapStatus = "0"
            }
        }
        "patient-follow" {
            return Merge-Body $common @{
                patientId = 1
                patientName = $patientName
                followType = "phone"
                followTime = "2026-04-29 10:00:00"
                nextFollowTime = "2026-05-06 10:00:00"
                followContent = "Seed follow content $Index"
                followResult = "Stable"
                followStatus = "pending"
                doctorId = 1
                followUserId = 1
            }
        }
    }

    throw "Unsupported module: $Module"
}

if (-not (Wait-Http "$BaseUrl/admin-api/system/auth/get-permission-info" 60)) {
    throw "Frontend API is not ready: $BaseUrl"
}

$login = Invoke-Json "Post" "$BaseUrl/admin-api/system/auth/login" @{
    username = "admin"
    password = "admin123"
    captchaVerification = ""
}
if ($login.code -ne 200 -or -not $login.data.accessToken) {
    throw "Login failed: code=$($login.code)"
}

$headers = @{
    Authorization = "Bearer $($login.data.accessToken)"
}

$batch = $VerifyBatch
if ([string]::IsNullOrWhiteSpace($batch)) {
    $batch = "frontend-seed-" + [DateTimeOffset]::Now.ToUnixTimeMilliseconds()
}
$results = New-Object System.Collections.Generic.List[object]

foreach ($module in $modules) {
    Write-Host "Seeding module: $module"
    $beforePage = Get-Page $module $headers
    $beforeTotal = [long]$beforePage.data.total
    if (-not $VerifyOnly) {
        for ($i = 1; $i -le $RowsPerModule; $i++) {
            Write-Host "  creating row $i/$RowsPerModule"
            $body = New-Body $module $batch $i
            $resp = Invoke-Json "Post" "$BaseUrl/admin-api/hospital/$module/create" $body $headers
            if ($resp.code -ne 200 -or -not [bool]$resp.data) {
                throw "Create failed: module=$module row=$i code=$($resp.code) data=$($resp.data)"
            }
            Start-Sleep -Milliseconds 120
        }
    }
    $afterPage = Get-Page $module $headers
    $afterTotal = [long]$afterPage.data.total
    $seedRows = @($afterPage.data.list | Where-Object { $_.remark -like "$batch*" }).Count
    $results.Add([pscustomobject]@{
        module = $module
        beforeTotal = $beforeTotal
        afterTotal = $afterTotal
        addedByTotal = $afterTotal - $beforeTotal
        seedRowsVisible = $seedRows
        ok = ($seedRows -ge $RowsPerModule)
    }) | Out-Null
}

$failed = @($results | Where-Object { -not $_.ok })
$results | Format-Table -AutoSize
Write-Output "BATCH=$batch"
Write-Output "VERIFY_ONLY=$([bool]$VerifyOnly)"
Write-Output "MODULE_TOTAL=$($modules.Count)"
Write-Output "ROWS_PER_MODULE=$RowsPerModule"
Write-Output "TOTAL_INSERTED=$($modules.Count * $RowsPerModule)"
Write-Output "FAILED_MODULES=$($failed.Count)"
if ($failed.Count -gt 0) {
    throw "Some modules did not verify."
}
Write-Output "Seed 5 Rows Per Table Passed"
