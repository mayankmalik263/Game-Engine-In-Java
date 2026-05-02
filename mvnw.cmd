@echo off
setlocal EnableExtensions EnableDelayedExpansion

set "MAVEN_VERSION=3.9.9"
set "BASE_DIR=%~dp0"
set "MVN_HOME=%BASE_DIR%.mvn\apache-maven-%MAVEN_VERSION%"
set "MVN_BIN=%MVN_HOME%\bin\mvn.cmd"
set "MVN_ZIP=%BASE_DIR%.mvn\apache-maven-%MAVEN_VERSION%-bin.zip"

where mvn >nul 2>nul
if %ERRORLEVEL% EQU 0 (
    call mvn %*
    exit /b %ERRORLEVEL%
)

if exist "%MVN_BIN%" goto run_maven

if not exist "%BASE_DIR%.mvn" mkdir "%BASE_DIR%.mvn"

echo [mvnw] Maven not found on PATH. Bootstrapping Maven %MAVEN_VERSION%...
if not exist "%MVN_ZIP%" (
    curl -fL "https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/%MAVEN_VERSION%/apache-maven-%MAVEN_VERSION%-bin.zip" -o "%MVN_ZIP%"
    if %ERRORLEVEL% NEQ 0 (
        echo [mvnw] Failed to download Maven.
        exit /b 1
    )
)

tar -xf "%MVN_ZIP%" -C "%BASE_DIR%.mvn"
if %ERRORLEVEL% NEQ 0 (
    echo [mvnw] Failed to extract Maven archive.
    exit /b 1
)

:run_maven
call "%MVN_BIN%" %*
exit /b %ERRORLEVEL%

