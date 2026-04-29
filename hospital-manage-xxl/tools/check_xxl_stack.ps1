param(
    [int]$Retry = 8,
    [int]$RetryIntervalSec = 2
)

$ErrorActionPreference = "Stop"

function Invoke-WithRetry([scriptblock]$Action, [int]$Times, [int]$WaitSec) {
    for ($i = 1; $i -le $Times; $i++) {
        try {
            return & $Action
        } catch {
            if ($i -eq $Times) {
                throw
            }
            Start-Sleep -Seconds $WaitSec
        }
    }
}

$checks = New-Object System.Collections.Generic.List[object]
function Add-Check([string]$name, [bool]$ok, [string]$detail) {
    $checks.Add([pscustomobject]@{
        name = $name
        ok = $ok
        detail = $detail
    }) | Out-Null
}

try {
    $loginResp = Invoke-WithRetry -Times $Retry -WaitSec $RetryIntervalSec -Action {
        Invoke-RestMethod -Method Post -Uri "http://127.0.0.1:8091/admin-api/system/auth/login" -ContentType "application/json" -Body (@{
            username = "admin"
            password = "admin123"
            captchaVerification = ""
        } | ConvertTo-Json)
    }
    Add-Check "admin_login" ($loginResp.code -eq 200) ("code=" + $loginResp.code)

    $permResp = Invoke-WithRetry -Times $Retry -WaitSec $RetryIntervalSec -Action {
        Invoke-RestMethod -Method Get -Uri "http://127.0.0.1:8091/admin-api/system/auth/get-permission-info"
    }
    $menuCount = 0
    $menuChildrenCount = 0
    if ($permResp.data -and $permResp.data.menus) {
        $menuCount = @($permResp.data.menus).Count
        if ($menuCount -gt 0 -and $permResp.data.menus[0].children) {
            $menuChildrenCount = @($permResp.data.menus[0].children).Count
        }
    }
    Add-Check "permission_info" ($permResp.code -eq 200 -and $menuCount -ge 1 -and $menuChildrenCount -ge 20) ("code=" + $permResp.code + ", menus=" + $menuCount + ", children=" + $menuChildrenCount)

    $patientResp = Invoke-WithRetry -Times $Retry -WaitSec $RetryIntervalSec -Action {
        Invoke-RestMethod -Method Get -Uri "http://127.0.0.1:8091/admin-api/hospital/patient/page?pageNo=1&pageSize=10"
    }
    $patientTotal = if ($patientResp.data) { [int]$patientResp.data.total } else { 0 }
    Add-Check "patient_page" ($patientResp.code -eq 200) ("code=" + $patientResp.code + ", total=" + $patientTotal)

    $drugResp = Invoke-WithRetry -Times $Retry -WaitSec $RetryIntervalSec -Action {
        Invoke-RestMethod -Method Get -Uri "http://127.0.0.1:8091/admin-api/hospital/drug/page?pageNo=1&pageSize=10"
    }
    $drugTotal = if ($drugResp.data) { [int]$drugResp.data.total } else { 0 }
    Add-Check "drug_page" ($drugResp.code -eq 200) ("code=" + $drugResp.code + ", total=" + $drugTotal)

    $modulePages = @(
        "bed",
        "drug-inbound",
        "drug-outbound",
        "drug-scrap",
        "supplier",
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
        "patient-follow"
    )
    foreach ($module in $modulePages) {
        $moduleResp = Invoke-WithRetry -Times $Retry -WaitSec $RetryIntervalSec -Action {
            Invoke-RestMethod -Method Get -Uri ("http://127.0.0.1:8091/admin-api/hospital/" + $module + "/page?pageNo=1&pageSize=10")
        }
        $moduleTotal = if ($moduleResp.data) { [int]$moduleResp.data.total } else { 0 }
        Add-Check ("page_" + $module) ($moduleResp.code -eq 200) ("code=" + $moduleResp.code + ", total=" + $moduleTotal)
    }

    $rawPatientResp = Invoke-WithRetry -Times $Retry -WaitSec $RetryIntervalSec -Action {
        Invoke-RestMethod -Method Get -Uri "http://127.0.0.1:8091/patient/list"
    }
    $rawPatientCount = @($rawPatientResp).Count
    Add-Check "rpc_patient_list" ($rawPatientCount -ge 1) ("count=" + $rawPatientCount)

    $rawDrugResp = Invoke-WithRetry -Times $Retry -WaitSec $RetryIntervalSec -Action {
        Invoke-RestMethod -Method Get -Uri "http://127.0.0.1:8091/drug/list"
    }
    $rawDrugCount = @($rawDrugResp).Count
    Add-Check "rpc_drug_list" ($rawDrugCount -ge 1) ("count=" + $rawDrugCount)

} catch {
    Add-Check "fatal_error" $false $_.Exception.Message
}

$failed = $checks | Where-Object { -not $_.ok }
Write-Output ("CHECK_TOTAL=" + $checks.Count)
Write-Output ("CHECK_FAILED=" + $failed.Count)
$checks | Format-Table -AutoSize

if ($failed.Count -gt 0) {
    exit 2
}
exit 0
