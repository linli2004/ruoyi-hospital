$ErrorActionPreference = 'Stop'

$projectRoot = (Resolve-Path (Join-Path $PSScriptRoot '..')).Path
$workspaceRoot = (Resolve-Path (Join-Path $projectRoot '..')).Path
$serverJar = (Resolve-Path (Join-Path $projectRoot 'hospital-manage-xxl-server\target\hospital-manage-xxl-server-2026.01-SNAPSHOT.jar')).Path
$clientJar = (Resolve-Path (Join-Path $projectRoot 'hospital-manage-xxl-client\target\hospital-manage-xxl-client-2026.01-SNAPSHOT.jar')).Path
$uiDir = (Resolve-Path (Join-Path $workspaceRoot 'hospital-manage\hospital-ui-admin-vue3')).Path
$logDir = (Resolve-Path (Join-Path $projectRoot 'runtime-logs')).Path

$serverOut = Join-Path $logDir 'debug_server.out.log'
$serverErr = Join-Path $logDir 'debug_server.err.log'
$clientOut = Join-Path $logDir 'debug_client.out.log'
$clientErr = Join-Path $logDir 'debug_client.err.log'
$uiOut = Join-Path $logDir 'debug_ui.out.log'
$uiErr = Join-Path $logDir 'debug_ui.err.log'
Remove-Item $serverOut,$serverErr,$clientOut,$clientErr,$uiOut,$uiErr -ErrorAction SilentlyContinue

$results = New-Object System.Collections.Generic.List[object]
function Add-Result([string]$name, [bool]$ok, [string]$detail) {
  $results.Add([pscustomobject]@{ name = $name; ok = $ok; detail = $detail }) | Out-Null
}

function Wait-Url([string]$url, [int]$timeoutSec) {
  $end = (Get-Date).AddSeconds($timeoutSec)
  while ((Get-Date) -lt $end) {
    try {
      $null = Invoke-WebRequest -Uri $url -UseBasicParsing -TimeoutSec 5
      return $true
    } catch {
      if ($_.Exception.Response) {
        return $true
      }
    }
    Start-Sleep -Seconds 2
  }
  return $false
}

function Wait-ClientLogin([int]$timeoutSec) {
  $end = (Get-Date).AddSeconds($timeoutSec)
  while ((Get-Date) -lt $end) {
    try {
      $resp = Invoke-RestMethod -Method Post -Uri 'http://127.0.0.1:8091/admin-api/system/auth/login' -ContentType 'application/json' -Body (@{username='admin';password='admin123';captchaVerification=''} | ConvertTo-Json)
      if ($resp.code -eq 200) { return $resp }
    } catch {
      Start-Sleep -Seconds 2
    }
  }
  throw 'client login endpoint not ready in time'
}

$serverProc = $null
$clientProc = $null
$uiProc = $null
$exitCode = 0

try {
  $serverProc = Start-Process -FilePath java -ArgumentList '-jar',$serverJar -RedirectStandardOutput $serverOut -RedirectStandardError $serverErr -WindowStyle Hidden -PassThru
  if (Wait-Url -url 'http://127.0.0.1:8090' -timeoutSec 180) {
    Add-Result 'server_start' $true "pid=$($serverProc.Id)"
  } else {
    Add-Result 'server_start' $false '8090 not reachable'
    throw 'server start failed'
  }

  $clientProc = Start-Process -FilePath java -ArgumentList '-jar',$clientJar -RedirectStandardOutput $clientOut -RedirectStandardError $clientErr -WindowStyle Hidden -PassThru
  $null = Wait-ClientLogin -timeoutSec 180
  Add-Result 'client_start' $true "pid=$($clientProc.Id)"

  $uiProc = Start-Process -FilePath pnpm.cmd -WorkingDirectory $uiDir -ArgumentList 'dev' -RedirectStandardOutput $uiOut -RedirectStandardError $uiErr -WindowStyle Hidden -PassThru
  if (Wait-Url -url 'http://127.0.0.1:5173' -timeoutSec 240) {
    $uiIndex = Invoke-WebRequest -Uri 'http://127.0.0.1:5173' -UseBasicParsing -TimeoutSec 10
    $ok = ($uiIndex.StatusCode -eq 200) -and ($uiIndex.Content -like '*<div id="app">*')
    Add-Result 'ui_web_entry' $ok ("status=" + $uiIndex.StatusCode)
  } else {
    Add-Result 'ui_web_entry' $false '5173 not reachable (vite spawn EPERM in current sandbox)'
  }

  $loginResp = Invoke-RestMethod -Method Post -Uri 'http://127.0.0.1:8091/admin-api/system/auth/login' -ContentType 'application/json' -Body (@{username='admin';password='admin123';captchaVerification=''} | ConvertTo-Json)
  $loginOk = ($loginResp.code -eq 200) -and ($null -ne $loginResp.data)
  Add-Result 'admin_login' $loginOk ("code=" + $loginResp.code)

  $token = $null
  if ($loginResp.data -and $loginResp.data.accessToken) { $token = $loginResp.data.accessToken }
  $headers = @{}
  if ($token) { $headers['Authorization'] = "Bearer $token" }
  $headers['tenant-id'] = '1'

  $perm = Invoke-RestMethod -Method Get -Uri 'http://127.0.0.1:8091/admin-api/system/auth/get-permission-info' -Headers $headers
  Add-Result 'permission_info' ($perm.code -eq 200 -and $perm.data -ne $null) ("code=" + $perm.code)

  $patientPage = Invoke-RestMethod -Method Get -Uri 'http://127.0.0.1:8091/admin-api/hospital/patient/page?pageNo=1&pageSize=10' -Headers $headers
  $patientTotal = [int]$patientPage.data.total
  Add-Result 'admin_patient_page' ($patientPage.code -eq 200 -and $patientTotal -ge 5) ("total=" + $patientTotal)

  $drugPage = Invoke-RestMethod -Method Get -Uri 'http://127.0.0.1:8091/admin-api/hospital/drug/page?pageNo=1&pageSize=10' -Headers $headers
  $drugTotal = [int]$drugPage.data.total
  Add-Result 'admin_drug_page' ($drugPage.code -eq 200 -and $drugTotal -ge 5) ("total=" + $drugTotal)

  $firstPatientId = $null
  if ($patientPage.data.list.Count -gt 0) { $firstPatientId = $patientPage.data.list[0].patientId }
  if ($firstPatientId) {
    $updatePatient = @{
      patientId = $firstPatientId
      patientName = 'Patient-01'
      gender = '1'
      age = 33
      idCard = '110101199001010001'
      phone = '13900000001'
      address = 'Web Updated Addr'
      patientType = '0'
      status = '0'
      createBy = 'seed'
      updateBy = 'web-debug'
      remark = 'web-debug-update'
    }
    $patientUpdateResp = Invoke-RestMethod -Method Put -Uri 'http://127.0.0.1:8091/admin-api/hospital/patient/update' -Headers $headers -ContentType 'application/json' -Body ($updatePatient | ConvertTo-Json)
    Add-Result 'admin_patient_update' ($patientUpdateResp.code -eq 200 -and $patientUpdateResp.data -eq $true) ("code=" + $patientUpdateResp.code)
  } else {
    Add-Result 'admin_patient_update' $false 'no patient id'
  }

  $firstDrugId = $null
  if ($drugPage.data.list.Count -gt 0) { $firstDrugId = $drugPage.data.list[0].drugId }
  if ($firstDrugId) {
    $updateDrug = @{
      drugId = $firstDrugId
      drugNo = 'DRUG001'
      drugName = 'Drug-01'
      specification = '500mg*12'
      manufacturer = 'Demo Pharma A'
      dosageForm = '1'
      drugType = 'antibiotic'
      unit = 'box'
      unitPrice = 12.50
      stock = 120
      warningStock = 10
      status = '0'
      createBy = 'seed'
      updateBy = 'web-debug'
      remark = 'web-debug-update'
      expireDate = '2028-01-01 00:00:00'
    }
    $drugUpdateResp = Invoke-RestMethod -Method Put -Uri 'http://127.0.0.1:8091/admin-api/hospital/drug/update' -Headers $headers -ContentType 'application/json' -Body ($updateDrug | ConvertTo-Json)
    Add-Result 'admin_drug_update' ($drugUpdateResp.code -eq 200 -and $drugUpdateResp.data -eq $true) ("code=" + $drugUpdateResp.code)
  } else {
    Add-Result 'admin_drug_update' $false 'no drug id'
  }

  $apiChecks = @(
    @{ name='patient_list'; uri='http://127.0.0.1:8091/patient/list' },
    @{ name='drug_list'; uri='http://127.0.0.1:8091/drug/list' },
    @{ name='supplier_list'; uri='http://127.0.0.1:8091/supplier/list' },
    @{ name='hospital_bed_list'; uri='http://127.0.0.1:8091/hospital-bed/list' },
    @{ name='outpatient_registration_list'; uri='http://127.0.0.1:8091/outpatient-registration/list' },
    @{ name='outpatient_medical_record_by_patient'; uri='http://127.0.0.1:8091/outpatient-medical-record/listByPatient?patientId=1' },
    @{ name='outpatient_prescription_by_patient'; uri='http://127.0.0.1:8091/outpatient-prescription/listByPatient?patientId=1' },
    @{ name='outpatient_charge_by_patient'; uri='http://127.0.0.1:8091/outpatient-charge/listByPatient?patientId=1' },
    @{ name='inpatient_registration_by_patient'; uri='http://127.0.0.1:8091/inpatient-registration/listByPatient?patientId=1' },
    @{ name='inpatient_advice_by_patient'; uri='http://127.0.0.1:8091/inpatient-advice/listByPatient?patientId=1' },
    @{ name='inpatient_course_record_by_patient'; uri='http://127.0.0.1:8091/inpatient-course-record/listByPatient?patientId=1' },
    @{ name='inpatient_drug_delivery_by_patient'; uri='http://127.0.0.1:8091/inpatient-drug-delivery/listByPatient?patientId=1' },
    @{ name='inpatient_nursing_record_by_patient'; uri='http://127.0.0.1:8091/inpatient-nursing-record/listByPatient?patientId=1' },
    @{ name='inpatient_settlement_by_patient'; uri='http://127.0.0.1:8091/inpatient-settlement/listByPatient?patientId=1' },
    @{ name='inspection_apply_by_patient'; uri='http://127.0.0.1:8091/inspection-apply/listByPatient?patientId=1' },
    @{ name='inspection_item_list'; uri='http://127.0.0.1:8091/inspection-item/list' },
    @{ name='inspection_report_by_patient'; uri='http://127.0.0.1:8091/inspection-report/listByPatient?patientId=1' },
    @{ name='drug_inbound_by_drug'; uri='http://127.0.0.1:8091/drug-inbound/listByDrug?drugId=1' },
    @{ name='drug_outbound_by_drug'; uri='http://127.0.0.1:8091/drug-outbound/listByDrug?drugId=1' },
    @{ name='drug_scrap_by_drug'; uri='http://127.0.0.1:8091/drug-scrap/listByDrug?drugId=1' },
    @{ name='patient_follow_by_patient'; uri='http://127.0.0.1:8091/patient-follow/listByPatient?patientId=1' }
  )

  foreach ($item in $apiChecks) {
    try {
      $resp = Invoke-RestMethod -Method Get -Uri $item.uri -TimeoutSec 20
      $count = 0
      if ($resp -is [System.Array]) {
        $count = $resp.Count
      } elseif ($resp -and $resp.PSObject.Properties.Name -contains 'Count') {
        $count = [int]$resp.Count
      } elseif ($resp) {
        $count = 1
      }
      Add-Result $item.name ($count -ge 1) ("count=" + $count)
    } catch {
      Add-Result $item.name $false $_.Exception.Message
    }
  }

  $tmpDir = Join-Path $PSScriptRoot 'tmp'
  New-Item -ItemType Directory -Path $tmpDir -Force | Out-Null
  $javaFile = Join-Path $tmpDir 'TableCountPrinter.java'
  @'
import java.sql.*;
import java.util.*;
public class TableCountPrinter {
    public static void main(String[] args) throws Exception {
        String jdbcUrl = args[0];
        String user = args[1];
        String pass = args[2];
        List<String> tables = Arrays.asList(
            "biz_patient","biz_drug","biz_outpatient_registration","biz_outpatient_medical_record",
            "biz_outpatient_prescription","biz_outpatient_charge","biz_inpatient_registration","biz_inpatient_advice",
            "biz_inpatient_course_record","biz_inpatient_drug_delivery","biz_inpatient_nursing_record","biz_inpatient_settlement",
            "biz_inspection_apply","biz_inspection_item","biz_inspection_report","biz_hospital_bed",
            "biz_drug_inbound","biz_drug_outbound","biz_drug_scrap","biz_supplier","biz_patient_follow"
        );
        try (Connection conn = DriverManager.getConnection(jdbcUrl, user, pass); Statement stmt = conn.createStatement()) {
            for (String table : tables) {
                try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM " + table)) {
                    rs.next();
                    System.out.println(table + "=" + rs.getInt(1));
                }
            }
        }
    }
}
'@ | Set-Content -Path $javaFile -Encoding Ascii

  $mysqlJar = Join-Path $projectRoot '.m2\repository\com\mysql\mysql-connector-j\9.5.0\mysql-connector-j-9.5.0.jar'
  javac -cp $mysqlJar $javaFile | Out-Null
  $countLines = java -cp "$mysqlJar;$tmpDir" TableCountPrinter 'jdbc:mysql://127.0.0.1:3306/hospital_manage?useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true' 'root' '200433'
  foreach ($line in $countLines) {
    if ($line -match '^(?<table>[^=]+)=(?<count>\d+)$') {
      $table = $Matches['table']
      $count = [int]$Matches['count']
      Add-Result ("table_count_" + $table) ($count -eq 5) ("count=" + $count)
    }
  }

} catch {
  Add-Result 'fatal_error' $false $_.Exception.Message
  $exitCode = 2
} finally {
  foreach ($proc in @($uiProc, $clientProc, $serverProc)) {
    if ($proc) {
      try {
        if (Get-Process -Id $proc.Id -ErrorAction SilentlyContinue) {
          Stop-Process -Id $proc.Id -Force
        }
      } catch {}
    }
  }
}

$failed = $results | Where-Object { -not $_.ok }
Write-Output ("TEST_TOTAL=" + $results.Count)
Write-Output ("TEST_FAILED=" + $failed.Count)
Write-Output "TEST_RESULTS_JSON="
$results | ConvertTo-Json -Depth 8

if ($failed.Count -gt 0) { exit 2 } else { exit $exitCode }
