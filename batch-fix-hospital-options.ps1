$ErrorActionPreference = 'Stop'
Set-Location 'c:\Users\30532\Desktop\ruoyi-vue-pro-master-jdk17\yudao-ui-admin-vue3-master\yudao-ui-admin-vue3-master'

# Build the placeholder text from char codes to avoid script-file encoding issues in PowerShell 5.1
$placeholder = [string]::Concat([char]0x8BF7,[char]0x9009,[char]0x62E9,[char]0x5B57,[char]0x5178,[char]0x751F,[char]0x6210)
$escapedPlaceholder = [regex]::Escape($placeholder)
$selectPlaceholderPattern = '(?m)^(\s*)<el-option\s+label="' + $escapedPlaceholder + '"\s+value=""\s*/>'
$radioPlaceholderPattern = '(?m)^(\s*)<el-radio[^\n]*>' + $escapedPlaceholder + '</el-radio>'

$files = Get-ChildItem -Path 'src/views/hospital' -Recurse -File -Filter '*.vue' | Where-Object {
  # Force UTF-8 decoding to avoid Chinese pattern matching failures in PowerShell 5.1
  (Get-Content -Raw -LiteralPath $_.FullName -Encoding utf8) -match $placeholder
}

$changedFiles = New-Object System.Collections.Generic.HashSet[string]
$changedBlocks = 0
$unresolved = New-Object System.Collections.Generic.List[string]

foreach ($f in $files) {
  $text = Get-Content -Raw -LiteralPath $f.FullName -Encoding utf8
  $newText = [regex]::Replace($text, '<el-form-item[\s\S]*?</el-form-item>', {
      param($m)
      $block = $m.Value
      if ($block -notmatch $placeholder) { return $block }

      $lm = [regex]::Match($block, 'label="([^"]+)"')
      if (-not $lm.Success) {
        $unresolved.Add(($f.FullName + ' | no-label'))
        return $block
      }
      $labelText = $lm.Groups[1].Value

      $opts = [regex]::Matches($labelText, '(\d+)([^\d]+?)(?=\s+\d+|$)')
      if ($opts.Count -eq 0) {
        $unresolved.Add(($f.FullName + ' | ' + $labelText + ' | no-enum'))
        return $block
      }

      if ($block -match '<el-select') {
        $im = [regex]::Match($block, $selectPlaceholderPattern)
        if (-not $im.Success) {
          $unresolved.Add(($f.FullName + ' | ' + $labelText + ' | select-no-placeholder'))
          return $block
        }
        $indent = $im.Groups[1].Value
        $gen = ($opts | ForEach-Object {
            $v = $_.Groups[1].Value
            $t = $_.Groups[2].Value.Trim()
            "$indent<el-option label=`"$t`" :value=`"$v`" />"
          }) -join "`r`n"

        $replaced = [regex]::Replace($block, $selectPlaceholderPattern, $gen, 1)
        if ($replaced -ne $block) { $script:changedBlocks++ }
        return $replaced
      }

      if ($block -match '<el-radio-group') {
        $im = [regex]::Match($block, $radioPlaceholderPattern)
        if (-not $im.Success) {
          $unresolved.Add(($f.FullName + ' | ' + $labelText + ' | radio-no-placeholder'))
          return $block
        }
        $indent = $im.Groups[1].Value
        $gen = ($opts | ForEach-Object {
            $v = $_.Groups[1].Value
            $t = $_.Groups[2].Value.Trim()
            "$indent<el-radio :value=`"$v`">$t</el-radio>"
          }) -join "`r`n"

        $replaced = [regex]::Replace($block, $radioPlaceholderPattern, $gen, 1)
        if ($replaced -ne $block) { $script:changedBlocks++ }
        return $replaced
      }

      $unresolved.Add(($f.FullName + ' | ' + $labelText + ' | unknown-control'))
      return $block
    }, 'Singleline')

  if ($newText -ne $text) {
    [System.IO.File]::WriteAllText($f.FullName, $newText, [System.Text.UTF8Encoding]::new($false))
    $changedFiles.Add($f.FullName.Replace((Get-Location).Path + '\\', '')) | Out-Null
  }
}

Write-Output ('CHANGED_FILES=' + $changedFiles.Count)
$changedFiles | Sort-Object | ForEach-Object { Write-Output $_ }
Write-Output ('CHANGED_BLOCKS=' + $changedBlocks)
Write-Output ('UNRESOLVED=' + $unresolved.Count)
$unresolved | Select-Object -First 50 | ForEach-Object { Write-Output $_ }

$left = New-Object System.Collections.Generic.List[string]
Get-ChildItem -Path 'src/views/hospital' -Recurse -File -Filter '*.vue' | ForEach-Object {
  $lines = Get-Content -LiteralPath $_.FullName -Encoding utf8
  for ($i = 0; $i -lt $lines.Count; $i++) {
    if ($lines[$i] -like ('*' + $placeholder + '*')) {
      $left.Add(($_.FullName.Replace((Get-Location).Path + '\\', '')) + ':' + ($i + 1))
    }
  }
}
Write-Output ('LEFT_MATCHES=' + $left.Count)
$left | Select-Object -First 80 | ForEach-Object { Write-Output $_ }
