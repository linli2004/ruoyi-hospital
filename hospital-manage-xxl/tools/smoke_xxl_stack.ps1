$ErrorActionPreference = "Stop"

$projectRoot = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
Set-Location $projectRoot

try {
    & powershell -ExecutionPolicy Bypass -File (Join-Path $PSScriptRoot "start_xxl_stack.ps1")
    & powershell -ExecutionPolicy Bypass -File (Join-Path $PSScriptRoot "check_xxl_stack.ps1")
} finally {
    & powershell -ExecutionPolicy Bypass -File (Join-Path $PSScriptRoot "stop_xxl_stack.ps1")
}
