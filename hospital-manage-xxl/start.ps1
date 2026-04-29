param(
    [switch]$Build,
    [switch]$Pull
)

$ErrorActionPreference = "Stop"
$ProjectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $ProjectRoot

function Invoke-Compose {
    param([string[]]$Args)
    $dockerCompose = Get-Command docker-compose -ErrorAction SilentlyContinue
    if ($dockerCompose) {
        & $dockerCompose.Source @Args
        return
    }
    & docker compose @Args
}

if ($Pull) {
    Invoke-Compose @("-f", "docker-compose.yml", "pull")
}

if ($Build) {
    Invoke-Compose @("-f", "docker-compose.yml", "build")
}

Invoke-Compose @("-f", "docker-compose.yml", "up", "-d")
Invoke-Compose @("-f", "docker-compose.yml", "ps")
