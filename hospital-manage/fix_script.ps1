$utf8NoBom = New-Object System.Text.UTF8Encoding($false)

# 1) 清理历史日志与无关升级痕迹
$removed = 0
$removeTargets = @(
  ".github/java-upgrade",
  "hospital-server/startup.log",
  "hospital-server/server.log",
  "hospital-server/server-start.out.log",
  "hospital-server/hospital-build.log",
  "hospital-server/step1-hospital-compile.log",
  "hospital-server/step2-server-package.log",
  "hospital-build.log",
  "step1-hospital-compile.log",
  "step2-server-package.log",
  "mvn-biz-tenant-install.log",
  "mvn-hospital-module-hospital-install.log"
)
foreach ($t in $removeTargets) {
  if (Test-Path $t) {
    Remove-Item -LiteralPath $t -Recurse -Force
    $removed++
  }
}

# 2) 全文件文本替换（按 UTF-8 文本处理，跳过含 NUL 的二进制）
$modified = 0
$allFiles = Get-ChildItem -Recurse -File
foreach ($f in $allFiles) {
  $bytes = [System.IO.File]::ReadAllBytes($f.FullName)
  if ($bytes -contains 0) { continue }

  try {
    $old = [System.Text.Encoding]::UTF8.GetString($bytes)
  } catch {
    continue
  }
  $new = $old

  # 先长串后短串，区分大小写
  $new = $new.Replace('hospital-manage', 'hospital-manage')
  $new = $new.Replace('Hospital-Manage', 'Hospital-Manage')
  $new = $new.Replace('HOSPITAL-MANAGE', 'HOSPITAL-MANAGE')
  $new = $new.Replace('hospital-manage', 'hospital-manage')
  $new = $new.Replace('Hospital-Manage', 'Hospital-Manage')

  $new = $new.Replace('cn.iocoder.hospital', 'cn.iocoder.hospital')

  $new = $new.Replace('Hospital', 'Hospital')
  $new = $new.Replace('HOSPITAL', 'HOSPITAL')
  $new = $new.Replace('hospital', 'hospital')

  $new = $new.Replace('Hospital', 'Hospital')
  $new = $new.Replace('HOSPITAL', 'HOSPITAL')
  $new = $new.Replace('hospital', 'hospital')

  # 作者统一
  $new = [System.Text.RegularExpressions.Regex]::Replace($new, '(^\s*\*\s*@author\s+).+$', '$1Linli', [System.Text.RegularExpressions.RegexOptions]::Multiline)
  $new = [System.Text.RegularExpressions.Regex]::Replace($new, '(^\s*//\s*@author\s+).+$', '$1Linli', [System.Text.RegularExpressions.RegexOptions]::Multiline)
  $new = [System.Text.RegularExpressions.Regex]::Replace($new, '(^\s*作者[：:]\s*).+$', '$1Linli', [System.Text.RegularExpressions.RegexOptions]::Multiline)

  if ($new -ne $old) {
    [System.IO.File]::WriteAllText($f.FullName, $new, $utf8NoBom)
    $modified++
  }
}

# 3) 回正 Java 类文件名：hospitalXxx*.java -> HospitalXxx*.java
$renamedClassFiles = 0
$classRenameMap = @{}
$javaFiles = Get-ChildItem -Recurse -File -Filter "*.java" | Where-Object { $_.Name -match '^hospital[A-Z].*\.java$' }
foreach ($jf in $javaFiles) {
  $oldBase = [System.IO.Path]::GetFileNameWithoutExtension($jf.Name)
  $newBase = 'Hospital' + $oldBase.Substring(8)
  $newName = $newBase + '.java'
  $target = Join-Path $jf.Directory.FullName $newName
  if (-not (Test-Path $target)) {
    Rename-Item -LiteralPath $jf.FullName -NewName $newName
    $classRenameMap[$oldBase] = $newBase
    $renamedClassFiles++
  }
}

# 4) 同步替换类名引用（旧 token -> 新 token）
if ($classRenameMap.Count -gt 0) {
  $allFiles2 = Get-ChildItem -Recurse -File
  foreach ($f in $allFiles2) {
    $bytes = [System.IO.File]::ReadAllBytes($f.FullName)
    if ($bytes -contains 0) { continue }
    try {
      $old = [System.Text.Encoding]::UTF8.GetString($bytes)
    } catch {
      continue
    }
    $new = $old
    foreach ($k in $classRenameMap.Keys) {
      $v = $classRenameMap[$k]
      $new = $new.Replace($k, $v)
    }
    if ($new -ne $old) {
      [System.IO.File]::WriteAllText($f.FullName, $new, $utf8NoBom)
    }
  }
}

# 5) 强制前端 package author
$pkg = "hospital-ui-admin-vue3/package.json"
if (Test-Path $pkg) {
  $pOld = [System.IO.File]::ReadAllText($pkg)
  $pNew = [System.Text.RegularExpressions.Regex]::Replace($pOld, '("author"\s*:\s*")[^"]*(")', '$1Linli$2')
  if ($pNew -ne $pOld) { [System.IO.File]::WriteAllText($pkg, $pNew, $utf8NoBom) }
}

# 6) 根/子 pom parent artifactId 统一为 hospital-manage
$pomFiles = Get-ChildItem -Recurse -Filter pom.xml -File
foreach ($pf in $pomFiles) {
  $old = [System.IO.File]::ReadAllText($pf.FullName)
  $new = $old
  if ($pf.FullName -eq (Join-Path (Get-Location).Path 'pom.xml')) {
    $new = $new.Replace('<artifactId>hospital</artifactId>', '<artifactId>hospital-manage</artifactId>')
  } else {
    $new = $new.Replace('<artifactId>hospital</artifactId>', '<artifactId>hospital-manage</artifactId>')
  }
  if ($new -ne $old) { [System.IO.File]::WriteAllText($pf.FullName, $new, $utf8NoBom) }
}

# 7) 统计残留（文本）
$remain = 0
$allFiles3 = Get-ChildItem -Recurse -File
foreach ($f in $allFiles3) {
  $bytes = [System.IO.File]::ReadAllBytes($f.FullName)
  if ($bytes -contains 0) { continue }
  try {
    $txt = [System.Text.Encoding]::UTF8.GetString($bytes)
  } catch { continue }
  if ($txt -match 'hospital|hospital|Hospital|Hospital|HOSPITAL|HOSPITAL') { $remain++ }
}

Write-Host "REMOVED_ITEMS=$removed"
Write-Host "MODIFIED_TEXT_FILES=$modified"
Write-Host "RENAMED_CLASS_FILES=$renamedClassFiles"
Write-Host "REMAIN_FILES_WITH_MATCH=$remain"

# 顶层目录输出
Get-ChildItem -Force | Select-Object Name,Mode
