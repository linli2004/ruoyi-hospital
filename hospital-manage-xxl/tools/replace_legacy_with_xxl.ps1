param(
    [switch]$ConfirmReplace
)

$ErrorActionPreference = "Stop"

$source = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
$workspace = (Resolve-Path (Join-Path $source "..")).Path
$legacy = Join-Path $workspace "hospital-manage"
$backup = Join-Path $workspace "hospital-manage-legacy"
$target = Join-Path $workspace "hospital-manage"

function Assert-UnderWorkspace([string]$Path) {
    $full = [System.IO.Path]::GetFullPath($Path)
    $root = [System.IO.Path]::GetFullPath($workspace)
    if (-not $full.StartsWith($root, [System.StringComparison]::OrdinalIgnoreCase)) {
        throw "Refusing to operate outside workspace: $full"
    }
}

Assert-UnderWorkspace $source
Assert-UnderWorkspace $legacy
Assert-UnderWorkspace $backup

if (-not $ConfirmReplace) {
    Write-Output "Dry run only. Re-run with -ConfirmReplace to:"
    Write-Output "1. Rename $legacy to $backup"
    Write-Output "2. Copy $source to $target"
    Write-Output "3. Remove generated build/runtime folders from the new target"
    exit 0
}

if (-not (Test-Path $source)) {
    throw "Source not found: $source"
}
if (-not (Test-Path $legacy)) {
    throw "Legacy directory not found: $legacy"
}
if (Test-Path $backup) {
    throw "Backup already exists: $backup"
}

Move-Item -LiteralPath $legacy -Destination $backup
New-Item -ItemType Directory -Force -Path $target | Out-Null

$excludeTopLevel = @(
    "runtime-logs",
    ".m2",
    ".m2repo",
    ".idea",
    "target",
    "temp-client-main-patch",
    "temp-jar-patch",
    "temp-jar-verify-1207"
)

Get-ChildItem -LiteralPath $source -Force | Where-Object {
    $excludeTopLevel -notcontains $_.Name
} | ForEach-Object {
    Copy-Item -LiteralPath $_.FullName -Destination $target -Recurse -Force
}

Get-ChildItem -LiteralPath $target -Recurse -Directory -Force -Filter "target" | ForEach-Object {
    Remove-Item -LiteralPath $_.FullName -Recurse -Force
}

Write-Output "Replacement complete."
Write-Output "Backup: $backup"
Write-Output "New project: $target"
