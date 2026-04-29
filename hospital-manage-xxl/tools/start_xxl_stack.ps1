param(
    [switch]$IncludeUi
)

$ErrorActionPreference = "Stop"

function Wait-Http([string]$Url, [int]$TimeoutSec = 120) {
    $end = (Get-Date).AddSeconds($TimeoutSec)
    while ((Get-Date) -lt $end) {
        try {
            $resp = Invoke-WebRequest -Uri $Url -UseBasicParsing -TimeoutSec 3
            if ($resp.StatusCode -ge 200 -and $resp.StatusCode -lt 500) {
                return $true
            }
        } catch {
            if ($_.Exception.Response) {
                return $true
            }
        }
        Start-Sleep -Seconds 2
    }
    return $false
}

function Ensure-NotRunning([string]$PidFile) {
    if (-not (Test-Path $PidFile)) {
        return
    }
    $existingPid = Get-Content -Path $PidFile -ErrorAction SilentlyContinue
    if ([string]::IsNullOrWhiteSpace($existingPid)) {
        Remove-Item -Path $PidFile -Force -ErrorAction SilentlyContinue
        return
    }
    $proc = Get-Process -Id $existingPid -ErrorAction SilentlyContinue
    if ($proc) {
        throw "Process already running with PID=$existingPid (pid file: $PidFile). Run tools/stop_xxl_stack.ps1 first."
    }
    Remove-Item -Path $PidFile -Force -ErrorAction SilentlyContinue
}

$projectRoot = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
$workspaceRoot = (Resolve-Path (Join-Path $projectRoot "..")).Path
$uiDir = Join-Path $workspaceRoot "hospital-manage\hospital-ui-admin-vue3"
$logDir = Join-Path $projectRoot "runtime-logs"
New-Item -ItemType Directory -Force -Path $logDir | Out-Null

$serverJar = Join-Path $projectRoot "hospital-manage-xxl-server\target\hospital-manage-xxl-server-2026.01-SNAPSHOT.jar"
$clientJar = Join-Path $projectRoot "hospital-manage-xxl-client\target\hospital-manage-xxl-client-2026.01-SNAPSHOT.jar"

if (-not (Test-Path $serverJar)) {
    throw "Server jar not found: $serverJar"
}
if (-not (Test-Path $clientJar)) {
    throw "Client jar not found: $clientJar"
}

$serverPidFile = Join-Path $logDir "server.pid"
$clientPidFile = Join-Path $logDir "client.pid"
$uiPidFile = Join-Path $logDir "ui.pid"

Ensure-NotRunning $serverPidFile
Ensure-NotRunning $clientPidFile
Ensure-NotRunning $uiPidFile

$serverOut = Join-Path $logDir "server.out.log"
$serverErr = Join-Path $logDir "server.err.log"
$clientOut = Join-Path $logDir "client.out.log"
$clientErr = Join-Path $logDir "client.err.log"
$uiOut = Join-Path $logDir "ui.out.log"
$uiErr = Join-Path $logDir "ui.err.log"

$serverArgs = @(
    "-jar",
    $serverJar,
    "--xxl.rpc.provider.address=127.0.0.1:7080"
)
$serverProc = Start-Process -FilePath "java" -ArgumentList $serverArgs -WorkingDirectory (Join-Path $projectRoot "hospital-manage-xxl-server") -RedirectStandardOutput $serverOut -RedirectStandardError $serverErr -WindowStyle Hidden -PassThru
$serverProc.Id | Set-Content -Path $serverPidFile -Encoding Ascii
Write-Output "server started pid=$($serverProc.Id)"

if (-not (Wait-Http "http://127.0.0.1:8090" 180)) {
    throw "Server did not become ready on 8090."
}

$clientArgs = @(
    "-jar",
    $clientJar,
    "--xxl.rpc.direct.server-address=127.0.0.1:7080"
)
$clientProc = Start-Process -FilePath "java" -ArgumentList $clientArgs -WorkingDirectory (Join-Path $projectRoot "hospital-manage-xxl-client") -RedirectStandardOutput $clientOut -RedirectStandardError $clientErr -WindowStyle Hidden -PassThru
$clientProc.Id | Set-Content -Path $clientPidFile -Encoding Ascii
Write-Output "client started pid=$($clientProc.Id)"

if (-not (Wait-Http "http://127.0.0.1:8091/admin-api/system/auth/get-permission-info" 180)) {
    throw "Client did not become ready on 8091."
}

if ($IncludeUi) {
    if (-not (Test-Path $uiDir)) {
        throw "UI directory not found: $uiDir"
    }
    $uiProc = Start-Process -FilePath "pnpm.cmd" -ArgumentList "dev" -WorkingDirectory $uiDir -RedirectStandardOutput $uiOut -RedirectStandardError $uiErr -WindowStyle Hidden -PassThru
    $uiProc.Id | Set-Content -Path $uiPidFile -Encoding Ascii
    Write-Output "ui started pid=$($uiProc.Id)"

    $uiReady = $false
    $end = (Get-Date).AddSeconds(120)
    while ((Get-Date) -lt $end) {
        if (-not (Get-Process -Id $uiProc.Id -ErrorAction SilentlyContinue)) {
            break
        }
        try {
            $resp = Invoke-WebRequest -Uri "http://127.0.0.1:5173" -UseBasicParsing -TimeoutSec 3
            if ($resp.StatusCode -ge 200 -and $resp.StatusCode -lt 500) {
                $uiReady = $true
                break
            }
        } catch {}
        Start-Sleep -Seconds 2
    }

    if (-not $uiReady) {
        if (-not (Get-Process -Id $uiProc.Id -ErrorAction SilentlyContinue)) {
            Remove-Item -Path $uiPidFile -Force -ErrorAction SilentlyContinue
            Write-Warning "UI process exited. Check runtime-logs/ui.err.log."
        } else {
            Write-Warning "UI endpoint 5173 is not ready yet. Check runtime-logs/ui.err.log."
        }
    }
}

Write-Output "stack startup complete."
Write-Output "logs: $logDir"
