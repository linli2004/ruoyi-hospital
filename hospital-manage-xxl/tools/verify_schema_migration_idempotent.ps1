param(
    [string]$JdbcUrl = "jdbc:mysql://127.0.0.1:3306/hospital_manage?useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true&nullCatalogMeansCurrent=true&rewriteBatchedStatements=true",
    [string]$Username = "root",
    [string]$Password = "200433",
    [string]$SqlScript = "sql\hospital_manage_init.sql"
)

$ErrorActionPreference = "Stop"

$projectRoot = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
$logDir = Join-Path $projectRoot "runtime-logs"
New-Item -ItemType Directory -Force -Path $logDir | Out-Null

$connector = Join-Path $projectRoot ".m2\repository\com\mysql\mysql-connector-j\9.5.0\mysql-connector-j-9.5.0.jar"
if (-not (Test-Path $connector)) {
    throw "MySQL connector jar not found: $connector"
}

Push-Location $projectRoot
try {
    javac tools\DatabaseBackup.java
    javac tools\SchemaAdditiveMigrator.java

    $stamp = Get-Date -Format "yyyyMMdd_HHmmss"
    $backup = Join-Path $logDir "hospital_manage_backup_$stamp.sql"
    java -cp "tools;$connector" DatabaseBackup $JdbcUrl $Username $Password $backup

    $output = java -cp "tools;$connector" SchemaAdditiveMigrator $JdbcUrl $Username $Password $SqlScript
    Write-Output $output
    if ($LASTEXITCODE -ne 0) {
        throw "SchemaAdditiveMigrator exited with code $LASTEXITCODE"
    }
    if ($output -notmatch "createdTables=0" -or $output -notmatch "addedColumns=0") {
        throw "Migration is not idempotent: $output"
    }

    Write-Output "Schema Migration Idempotency Passed"
    Write-Output "Backup file: $backup"
} finally {
    Pop-Location
}
