$ErrorActionPreference = "Stop"
$projectDir = "$PSScriptRoot\..\backend-java"
Set-Location $projectDir

$jdk = Get-ChildItem -Path "C:\Program Files\Java" -Filter "jdk-21*" -Directory | Select-Object -First 1
if (-not $jdk) { $jdk = $env:JAVA_HOME }
$env:JAVA_HOME = $jdk.FullName
$env:PATH = "$($jdk.FullName)\bin;$env:PATH"

$env:SPRING_DATASOURCE_URL = "jdbc:postgresql://localhost:5433/chessarbiter"
$env:SPRING_DATASOURCE_USERNAME = "postgres"
$env:SPRING_DATASOURCE_PASSWORD = "postgres"
$env:AUTH_SECRET = "dev-secret-at-least-32-chars-long!!"
$env:ADMIN_EMAIL = "admin@example.com"
$env:ADMIN_PASSWORD = "change-me"

mvn spring-boot:run
