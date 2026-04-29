$ErrorActionPreference = "Continue"

function Stop-FromPidFile([string]$PidFile, [string]$Name) {
    if (-not (Test-Path $PidFile)) {
        Write-Output "$Name not running (pid file missing)."
        return
    }

    $procId = Get-Content -Path $PidFile -ErrorAction SilentlyContinue
    if ([string]::IsNullOrWhiteSpace($procId)) {
        Remove-Item -Path $PidFile -Force -ErrorAction SilentlyContinue
        Write-Output "$Name pid file empty, cleaned."
        return
    }

    $proc = Get-Process -Id $procId -ErrorAction SilentlyContinue
    if ($proc) {
        Stop-Process -Id $procId -Force -ErrorAction SilentlyContinue
        Write-Output "$Name stopped pid=$procId"
    } else {
        Write-Output "$Name process not found pid=$procId"
    }
    Remove-Item -Path $PidFile -Force -ErrorAction SilentlyContinue
}

$projectRoot = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
$logDir = Join-Path $projectRoot "runtime-logs"

$serverPidFile = Join-Path $logDir "server.pid"
$clientPidFile = Join-Path $logDir "client.pid"
$uiPidFile = Join-Path $logDir "ui.pid"

Stop-FromPidFile -PidFile $uiPidFile -Name "ui"
Stop-FromPidFile -PidFile $clientPidFile -Name "client"
Stop-FromPidFile -PidFile $serverPidFile -Name "server"

Write-Output "stack stop complete."
