$ErrorActionPreference = 'Stop'

$ApiBase = if ($env:HOSPITAL_BASE_URL) { $env:HOSPITAL_BASE_URL } else { 'http://127.0.0.1:48080/admin-api' }
$Headers = @{
  Authorization = 'Bearer test1'
  'tenant-id' = '1'
  'Content-Type' = 'application/json'
}

$script:seq = 0
$script:prefix = Get-Date -Format 'yyyyMMddHHmmss'

function Next-Seq {
  $script:seq++
  return $script:seq
}

function New-Code([string]$tag) {
  $raw = if ($tag) { $tag } else { 'X' }
  $clean = ($raw -replace '[^A-Za-z0-9]', '').ToUpper()
  if ($clean.Length -eq 0) {
    $clean = 'X'
  }
  if ($clean.Length -gt 4) {
    $clean = $clean.Substring(0, 4)
  }
  return ('{0}{1:D4}' -f $clean, (Next-Seq))
}

function F-DateTime {
  return (Get-Date).ToString('yyyy-MM-dd HH:mm:ss')
}

function F-Date {
  return (Get-Date).ToString('yyyy-MM-dd')
}

function F-FutureDate([int]$days) {
  return (Get-Date).AddDays($days).ToString('yyyy-MM-dd')
}

function Invoke-Api {
  param(
    [string]$Method,
    [string]$Path,
    [object]$Body = $null
  )

  $uri = "$ApiBase$Path"
  $jsonBody = $null
  if ($null -ne $Body) {
    $jsonBody = $Body | ConvertTo-Json -Depth 20 -Compress
  }

  try {
    if ($null -ne $jsonBody) {
      $resp = Invoke-WebRequest -UseBasicParsing -Method $Method -Uri $uri -Headers $Headers -Body $jsonBody -TimeoutSec 30
    }
    else {
      $resp = Invoke-WebRequest -UseBasicParsing -Method $Method -Uri $uri -Headers $Headers -TimeoutSec 30
    }

    $content = [string]$resp.Content
    $obj = $null
    try {
      $obj = $content | ConvertFrom-Json -ErrorAction Stop
    }
    catch {}

    return [pscustomobject]@{
      ok         = $true
      httpStatus = [int]$resp.StatusCode
      code       = if ($obj) { [string]$obj.code } else { $null }
      msg        = if ($obj) { [string]$obj.msg } else { $null }
      data       = if ($obj) { $obj.data } else { $null }
      raw        = $content
      path       = $Path
      method     = $Method
    }
  }
  catch {
    $status = 'EXCEPTION'
    $content = $_.Exception.Message
    if ($_.Exception.Response) {
      $r = $_.Exception.Response
      $status = [int]$r.StatusCode
      $sr = New-Object System.IO.StreamReader($r.GetResponseStream())
      $content = $sr.ReadToEnd()
      $sr.Close()
    }

    $obj = $null
    try {
      $obj = $content | ConvertFrom-Json -ErrorAction Stop
    }
    catch {}

    return [pscustomobject]@{
      ok         = $false
      httpStatus = $status
      code       = if ($obj) { [string]$obj.code } else { $null }
      msg        = if ($obj) { [string]$obj.msg } else { $content }
      data       = if ($obj) { $obj.data } else { $null }
      raw        = $content
      path       = $Path
      method     = $Method
    }
  }
}

function Assert-Code0 {
  param(
    $Res,
    [string]$Label
  )

  if ($Res.code -ne '0') {
    throw "$Label failed: http=$($Res.httpStatus) code=$($Res.code) msg=$($Res.msg) path=$($Res.path)"
  }
}

function Get-PageData {
  param(
    [string]$Base,
    [int]$PageNo = 1,
    [int]$PageSize = 200
  )

  $res = Invoke-Api -Method 'GET' -Path "$Base/page?pageNo=$PageNo&pageSize=$PageSize"
  Assert-Code0 -Res $res -Label "page $Base"

  $list = @()
  $total = 0
  if ($null -eq $res.data) {
    return [pscustomobject]@{ list = @(); total = 0 }
  }

  if ($res.data.PSObject.Properties.Name -contains 'list') {
    $list = @($res.data.list)
    $total = [int]$res.data.total
  }
  else {
    $list = @($res.data)
    $total = $list.Count
  }

  return [pscustomobject]@{ list = $list; total = $total }
}

function Pick-Id {
  param([System.Collections.IList]$Ids)

  if ($null -eq $Ids -or $Ids.Count -eq 0) {
    return 1
  }
  return $Ids[(Get-Random -Minimum 0 -Maximum $Ids.Count)]
}

function Resolve-CreateId {
  param(
    $Data,
    [string]$Pk
  )

  if ($null -eq $Data) {
    return $null
  }

  if ($Data -is [int] -or $Data -is [long] -or $Data -is [double] -or $Data -is [decimal]) {
    return [long]$Data
  }

  if ($Data -is [string]) {
    $v = 0L
    if ([long]::TryParse($Data, [ref]$v)) {
      return $v
    }
  }

  $props = $Data.PSObject.Properties.Name
  if ($props -contains $Pk) {
    return [long]$Data.$Pk
  }

  $cand = $props | Where-Object { $_ -match 'Id$' } | Select-Object -First 1
  if ($cand) {
    return [long]$Data.$cand
  }

  return $null
}

$state = [ordered]@{
  supplierIds              = New-Object System.Collections.ArrayList
  patientIds               = New-Object System.Collections.ArrayList
  drugIds                  = New-Object System.Collections.ArrayList
  bedIds                   = New-Object System.Collections.ArrayList
  inpatientIds             = New-Object System.Collections.ArrayList
  adviceIds                = New-Object System.Collections.ArrayList
  inspectionItemIds        = New-Object System.Collections.ArrayList
  inspectionApplyIds       = New-Object System.Collections.ArrayList
  outpatientRegistrationIds = New-Object System.Collections.ArrayList
  outpatientMedicalRecordIds = New-Object System.Collections.ArrayList
  outpatientPrescriptionIds = New-Object System.Collections.ArrayList
}

function Set-Ids {
  param(
    [string]$StateKey,
    [string]$Base,
    [string]$Pk
  )

  $page = Get-PageData -Base $Base
  $ids = @($page.list | ForEach-Object { $_.$Pk } | Where-Object { $null -ne $_ })
  $state[$StateKey].Clear()
  foreach ($id in $ids) {
    [void]$state[$StateKey].Add([long]$id)
  }
}

function Refresh-StatePools {
  Set-Ids -StateKey 'supplierIds' -Base '/hospital/supplier' -Pk 'supplierId'
  Set-Ids -StateKey 'patientIds' -Base '/hospital/patient' -Pk 'patientId'
  Set-Ids -StateKey 'drugIds' -Base '/hospital/drug' -Pk 'drugId'
  Set-Ids -StateKey 'bedIds' -Base '/hospital/bed' -Pk 'bedId'
  Set-Ids -StateKey 'inpatientIds' -Base '/hospital/inpatient-registration' -Pk 'inpatientId'
  Set-Ids -StateKey 'adviceIds' -Base '/hospital/inpatient-advice' -Pk 'adviceId'
  Set-Ids -StateKey 'inspectionItemIds' -Base '/hospital/inspection-item' -Pk 'itemId'
  Set-Ids -StateKey 'inspectionApplyIds' -Base '/hospital/inspection-apply' -Pk 'applyId'
  Set-Ids -StateKey 'outpatientRegistrationIds' -Base '/hospital/outpatient-registration' -Pk 'registrationId'
  Set-Ids -StateKey 'outpatientMedicalRecordIds' -Base '/hospital/outpatient-medical-record' -Pk 'medicalRecordId'
  Set-Ids -StateKey 'outpatientPrescriptionIds' -Base '/hospital/outpatient-prescription' -Pk 'prescriptionId'
}

$modules = @(
  [pscustomobject]@{ name = 'supplier'; base = '/hospital/supplier'; pk = 'supplierId'; table = 'biz_supplier'; stateKey = 'supplierIds'; make = { param($i) @{ supplierName = New-Code 'SUP'; contactPerson = "cp$i"; phone = ('1390000{0:D4}' -f (Next-Seq)); address = "addr-$i"; createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'patient'; base = '/hospital/patient'; pk = 'patientId'; table = 'biz_patient'; stateKey = 'patientIds'; make = { param($i) @{ patientName = New-Code 'PAT'; gender = '1'; age = 30; idCard = ('11010119900101{0:D4}' -f (Next-Seq)); phone = ('1380000{0:D4}' -f (Next-Seq)); patientType = '0'; status = '0'; createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'drug'; base = '/hospital/drug'; pk = 'drugId'; table = 'biz_drug'; stateKey = 'drugIds'; make = { param($i) @{ drugNo = New-Code 'DRUGNO'; drugName = New-Code 'DRUG'; specification = '500mg'; manufacturer = 'mfg'; dosageForm = 'tablet'; drugType = 'western'; unit = 'box'; unitPrice = 12.5; stock = 100; warningStock = 10; expireDate = (F-FutureDate 365); createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'bed'; base = '/hospital/bed'; pk = 'bedId'; table = 'biz_hospital_bed'; stateKey = 'bedIds'; make = { param($i) @{ deptId = 1; bedNo = New-Code 'BED'; bedType = '0'; bedPrice = 100; createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'inspection-item'; base = '/hospital/inspection-item'; pk = 'itemId'; table = 'biz_inspection_item'; stateKey = 'inspectionItemIds'; make = { param($i) @{ itemNo = New-Code 'ITEMNO'; itemName = New-Code 'ITEM'; itemType = 'routine'; itemPrice = 60; createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'inpatient-registration'; base = '/hospital/inpatient-registration'; pk = 'inpatientId'; table = 'biz_inpatient_registration'; stateKey = 'inpatientIds'; make = { param($i) @{ patientId = Pick-Id $state.patientIds; deptId = 1; bedId = Pick-Id $state.bedIds; doctorId = 1; nurseId = 1; admissionTime = (F-DateTime); admissionDiagnosis = 'auto admission'; admissionType = '0'; deposit = 500; createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'inpatient-advice'; base = '/hospital/inpatient-advice'; pk = 'adviceId'; table = 'biz_inpatient_advice'; stateKey = 'adviceIds'; make = { param($i) @{ inpatientId = Pick-Id $state.inpatientIds; patientId = Pick-Id $state.patientIds; doctorId = 1; adviceNo = New-Code 'ADV'; adviceType = '0'; adviceContent = 'auto advice'; startTime = (F-DateTime); createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'inpatient-course-record'; base = '/hospital/inpatient-course-record'; pk = 'courseId'; table = 'biz_inpatient_course_record'; stateKey = ''; make = { param($i) @{ inpatientId = Pick-Id $state.inpatientIds; patientId = Pick-Id $state.patientIds; doctorId = 1; recordTime = (F-DateTime); courseContent = 'auto course'; createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'inpatient-nursing-record'; base = '/hospital/inpatient-nursing-record'; pk = 'nursingId'; table = 'biz_inpatient_nursing_record'; stateKey = ''; make = { param($i) @{ inpatientId = Pick-Id $state.inpatientIds; patientId = Pick-Id $state.patientIds; nurseId = 1; recordTime = (F-DateTime); temperature = 36.6; bloodPressure = '120/80'; heartRate = 80; respiratoryRate = 18; nursingContent = 'auto nursing'; createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'inpatient-settlement'; base = '/hospital/inpatient-settlement'; pk = 'settlementId'; table = 'biz_inpatient_settlement'; stateKey = ''; make = { param($i) @{ inpatientId = Pick-Id $state.inpatientIds; patientId = Pick-Id $state.patientIds; settlementNo = New-Code 'SETL'; payType = '0'; settlementTime = (F-DateTime); settlementUserId = 1; createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'outpatient-registration'; base = '/hospital/outpatient-registration'; pk = 'registrationId'; table = 'biz_outpatient_registration'; stateKey = 'outpatientRegistrationIds'; make = { param($i) @{ patientId = Pick-Id $state.patientIds; deptId = 1; doctorId = 1; registrationType = '0'; registrationFee = 20; registrationDate = (F-Date); registrationTime = '09:30:00'; serialNumber = (1000 + (Next-Seq)); status = '0'; registrationUserId = 1; createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'outpatient-medical-record'; base = '/hospital/outpatient-medical-record'; pk = 'medicalRecordId'; table = 'biz_outpatient_medical_record'; stateKey = 'outpatientMedicalRecordIds'; make = { param($i) @{ registrationId = Pick-Id $state.outpatientRegistrationIds; patientId = Pick-Id $state.patientIds; doctorId = 1; mainComplaint = 'auto complaint'; presentIllness = 'auto illness'; physicalExamination = 'auto pe'; diagnosisResult = 'auto dx'; createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'outpatient-prescription'; base = '/hospital/outpatient-prescription'; pk = 'prescriptionId'; table = 'biz_outpatient_prescription'; stateKey = 'outpatientPrescriptionIds'; make = { param($i) @{ medicalRecordId = Pick-Id $state.outpatientMedicalRecordIds; registrationId = Pick-Id $state.outpatientRegistrationIds; patientId = Pick-Id $state.patientIds; doctorId = 1; prescriptionNo = New-Code 'RX'; prescriptionType = '0'; prescriptionTime = (F-DateTime); totalAmount = 30; status = '0'; createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'outpatient-prescription-item'; base = '/hospital/outpatient-prescription-item'; pk = 'itemId'; table = 'biz_outpatient_prescription_item'; stateKey = ''; make = { param($i) @{ prescriptionId = Pick-Id $state.outpatientPrescriptionIds; drugId = Pick-Id $state.drugIds; drugName = 'auto drug'; specification = '500mg'; dosage = 1; dosageUnit = 'tablet'; usage = 'oral'; usageFrequency = 'bid'; quantity = 2; unitPrice = 10; totalPrice = 20; createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'outpatient-charge'; base = '/hospital/outpatient-charge'; pk = 'chargeId'; table = 'biz_outpatient_charge'; stateKey = ''; make = { param($i) @{ registrationId = Pick-Id $state.outpatientRegistrationIds; patientId = Pick-Id $state.patientIds; chargeNo = New-Code 'CHG'; payType = '0'; chargeUserId = 1; createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'inspection-apply'; base = '/hospital/inspection-apply'; pk = 'applyId'; table = 'biz_inspection_apply'; stateKey = 'inspectionApplyIds'; make = { param($i) @{ applyNo = New-Code 'APPLY'; patientId = Pick-Id $state.patientIds; relatedId = Pick-Id $state.outpatientRegistrationIds; applyType = '0'; deptId = 1; doctorId = 1; applyTime = (F-DateTime); inspectionItems = ((Pick-Id $state.inspectionItemIds).ToString()); totalPrice = 60; createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'inspection-report'; base = '/hospital/inspection-report'; pk = 'reportId'; table = 'biz_inspection_report'; stateKey = ''; make = { param($i) @{ applyId = Pick-Id $state.inspectionApplyIds; patientId = Pick-Id $state.patientIds; itemId = Pick-Id $state.inspectionItemIds; itemName = 'auto item'; inspectionResult = 'normal'; reportTime = (F-DateTime); checkUserId = 1; createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'drug-inbound'; base = '/hospital/drug-inbound'; pk = 'inboundId'; table = 'biz_drug_inbound'; stateKey = ''; make = { param($i) @{ inboundNo = New-Code 'INB'; drugId = Pick-Id $state.drugIds; supplierId = Pick-Id $state.supplierIds; quantity = 20; unitPrice = 10; totalPrice = 200; inboundTime = (F-DateTime); expireDate = (F-FutureDate 365); inboundUserId = 1; checkUserId = 1; checkTime = (F-DateTime); createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'drug-outbound'; base = '/hospital/drug-outbound'; pk = 'outboundId'; table = 'biz_drug_outbound'; stateKey = ''; make = { param($i) @{ outboundNo = New-Code 'OUT'; drugId = Pick-Id $state.drugIds; outboundType = '0'; relatedId = Pick-Id $state.outpatientRegistrationIds; quantity = 5; unitPrice = 10; totalPrice = 50; outboundTime = (F-DateTime); outboundUserId = 1; createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'drug-scrap'; base = '/hospital/drug-scrap'; pk = 'scrapId'; table = 'biz_drug_scrap'; stateKey = ''; make = { param($i) @{ scrapNo = New-Code 'SCRAP'; drugId = Pick-Id $state.drugIds; quantity = 1; scrapReason = 'expired'; scrapTime = (F-DateTime); scrapUserId = 1; approveUserId = 1; approveTime = (F-DateTime); createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'inpatient-drug-delivery'; base = '/hospital/inpatient-drug-delivery'; pk = 'deliveryId'; table = 'biz_inpatient_drug_delivery'; stateKey = ''; make = { param($i) @{ inpatientId = Pick-Id $state.inpatientIds; adviceId = Pick-Id $state.adviceIds; drugId = Pick-Id $state.drugIds; drugName = 'auto drug'; specification = '500mg'; quantity = 1; dosage = 1; dosageUnit = 'tablet'; usage = 'oral'; deliveryTime = (F-DateTime); pharmacistId = 1; nurseId = 1; createBy = 'auto-seed' } } },
  [pscustomobject]@{ name = 'patient-follow'; base = '/hospital/patient-follow'; pk = 'followId'; table = 'biz_patient_follow'; stateKey = ''; make = { param($i) @{ patientId = Pick-Id $state.patientIds; followTime = (F-DateTime); followType = '0'; followContent = 'auto follow'; followUserId = 1; createBy = 'auto-seed' } } }
)

Write-Output "=== STAGE 1: seed each hospital table to at least 10 rows via API ==="

Refresh-StatePools
$seedResults = New-Object System.Collections.Generic.List[object]

foreach ($m in $modules) {
  $page = Get-PageData -Base $m.base
  $before = [int]$page.total
  $created = 0

  while ($page.total -lt 10) {
    $payload = & $m.make ($page.total + 1)
    $createRes = Invoke-Api -Method 'POST' -Path ($m.base + '/create') -Body $payload
    if ($createRes.code -ne '0') {
      $payloadJson = $payload | ConvertTo-Json -Depth 20 -Compress
      throw "seed create failed for $($m.name): http=$($createRes.httpStatus) code=$($createRes.code) msg=$($createRes.msg) payload=$payloadJson"
    }
    $created++
    $page = Get-PageData -Base $m.base
  }

  if ($m.stateKey) {
    Set-Ids -StateKey $m.stateKey -Base $m.base -Pk $m.pk
  }

  $seedResults.Add([pscustomobject]@{
      module = $m.name
      base   = $m.base
      before = $before
      created = $created
      after  = [int]$page.total
      table  = $m.table
    }) | Out-Null
}

Write-Output "=== SEED SUMMARY ==="
$seedResults | Format-Table -AutoSize | Out-String | Write-Output

Write-Output "=== STAGE 2: DB count check (deleted=0) ==="
$db = 'ruoyi-vue-pro'
$mysql = $null
if ($env:MYSQL_EXE -and (Test-Path -LiteralPath $env:MYSQL_EXE)) {
  $mysql = $env:MYSQL_EXE
}
elseif (Get-Command mysql.exe -ErrorAction SilentlyContinue) {
  $mysql = (Get-Command mysql.exe -ErrorAction SilentlyContinue).Source
}
else {
  $mysqlCandidates = @(
    'C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe',
    'C:\Program Files\MySQL\MySQL Server 5.7\bin\mysql.exe',
    'C:\mysql\bin\mysql.exe',
    'D:\mysql\bin\mysql.exe'
  )
  foreach ($c in $mysqlCandidates) {
    if (Test-Path -LiteralPath $c) {
      $mysql = $c
      break
    }
  }
}

if (-not $mysql) {
  throw 'mysql client not found. Please set MYSQL_EXE environment variable or install mysql.exe in PATH.'
}

Write-Output ("MYSQL_CLIENT=" + $mysql)
$dbCheck = New-Object System.Collections.Generic.List[object]
$uniqueTables = @($modules.table | Select-Object -Unique)

foreach ($t in $uniqueTables) {
  $count = $null
  $q = "SELECT COUNT(1) FROM $t WHERE deleted = 0;"
  try {
    $raw = & $mysql --protocol=TCP --host=127.0.0.1 --port=3306 --user=root --password=200433 --database=$db --batch --skip-column-names --execute=$q
    if ($LASTEXITCODE -eq 0) {
      $count = [int]$raw
    }
  }
  catch {}

  if ($null -eq $count) {
    $q2 = "SELECT COUNT(1) FROM $t;"
    $raw2 = & $mysql --protocol=TCP --host=127.0.0.1 --port=3306 --user=root --password=200433 --database=$db --batch --skip-column-names --execute=$q2
    $count = [int]$raw2
  }

  $dbCheck.Add([pscustomobject]@{ table = $t; count = $count; pass = ($count -ge 10) }) | Out-Null
}

$dbCheck | Sort-Object table | Format-Table -AutoSize | Out-String | Write-Output

$failedDb = @($dbCheck | Where-Object { -not $_.pass })
if ($failedDb.Count -gt 0) {
  throw "db count check failed, tables below 10: $((($failedDb | Select-Object -ExpandProperty table) -join ','))"
}

Write-Output "=== STAGE 3: full hospital API regression (create/get/update/page/delete) ==="

Refresh-StatePools
$regression = New-Object System.Collections.Generic.List[object]

foreach ($m in $modules) {
  $payload = & $m.make (9000 + (Next-Seq))

  $createRes = Invoke-Api -Method 'POST' -Path ($m.base + '/create') -Body $payload
  $createOk = ($createRes.code -eq '0')
  $id = $null

  if ($createOk) {
    $id = Resolve-CreateId -Data $createRes.data -Pk $m.pk
    if ($null -eq $id) {
      $pageTmp = Get-PageData -Base $m.base
      $first = $pageTmp.list | Select-Object -First 1
      if ($first) {
        $id = $first.($m.pk)
      }
    }
  }

  $getRes = if ($id) { Invoke-Api -Method 'GET' -Path ($m.base + '/get?id=' + $id) } else { $null }

  $updateBody = @{}
  foreach ($k in $payload.Keys) {
    $updateBody[$k] = $payload[$k]
  }
  if ($id) {
    $updateBody[$m.pk] = [long]$id
  }
  $updateBody['remark'] = 'regression-update'

  $updateRes = if ($id) { Invoke-Api -Method 'PUT' -Path ($m.base + '/update') -Body $updateBody } else { $null }
  $pageRes = Invoke-Api -Method 'GET' -Path ($m.base + '/page?pageNo=1&pageSize=10')
  $deleteRes = if ($id) { Invoke-Api -Method 'DELETE' -Path ($m.base + '/delete?id=' + $id) } else { $null }

  $pass = ($createRes.code -eq '0') -and ($null -ne $getRes -and $getRes.code -eq '0') -and ($null -ne $updateRes -and $updateRes.code -eq '0') -and ($pageRes.code -eq '0') -and ($null -ne $deleteRes -and $deleteRes.code -eq '0')

  $regression.Add([pscustomobject]@{
      module     = $m.name
      createCode = if ($createRes) { $createRes.code } else { '<null>' }
      getCode    = if ($getRes) { $getRes.code } else { '<null>' }
      updateCode = if ($updateRes) { $updateRes.code } else { '<null>' }
      pageCode   = if ($pageRes) { $pageRes.code } else { '<null>' }
      deleteCode = if ($deleteRes) { $deleteRes.code } else { '<null>' }
      pass       = $pass
    }) | Out-Null
}

$regression | Format-Table -AutoSize | Out-String | Write-Output

$failedReg = @($regression | Where-Object { -not $_.pass })
if ($failedReg.Count -gt 0) {
  throw "regression failed modules: $((($failedReg | Select-Object -ExpandProperty module) -join ','))"
}

Write-Output "=== STAGE 4: final count recheck ==="
$recheck = New-Object System.Collections.Generic.List[object]
foreach ($m in $modules) {
  $p = Get-PageData -Base $m.base -PageNo 1 -PageSize 1
  $recheck.Add([pscustomobject]@{ module = $m.name; total = [int]$p.total; pass = ([int]$p.total -ge 10) }) | Out-Null
}
$recheck | Format-Table -AutoSize | Out-String | Write-Output

$failedFinal = @($recheck | Where-Object { -not $_.pass })
if ($failedFinal.Count -gt 0) {
  throw "final page total check failed modules: $((($failedFinal | Select-Object -ExpandProperty module) -join ','))"
}

Write-Output 'ALL_DONE'
