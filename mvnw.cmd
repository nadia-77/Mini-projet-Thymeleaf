@echo off
set MAVEN_VERSION=3.9.6
set MAVEN_DIR=%~dp0.mvn\apache-maven-%MAVEN_VERSION%
set MAVEN_ZIP=%~dp0.mvn\maven.zip

if not exist "%MAVEN_DIR%" (
    echo [INFO] Apache Maven not found. Downloading version %MAVEN_VERSION%...
    if not exist "%~dp0.mvn" mkdir "%~dp0.mvn"
    powershell -Command "[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; Invoke-WebRequest -Uri 'https://archive.apache.org/dist/maven/maven-3/%MAVEN_VERSION%/binaries/apache-maven-%MAVEN_VERSION%-bin.zip' -OutFile '%MAVEN_ZIP%'"
    echo [INFO] Extracting Maven...
    powershell -Command "Expand-Archive -Path '%MAVEN_ZIP%' -DestinationPath '%~dp0.mvn'"
    if exist "%MAVEN_ZIP%" del "%MAVEN_ZIP%"
    echo [INFO] Maven installed successfully at %MAVEN_DIR%.
)

"%MAVEN_DIR%\bin\mvn.cmd" %*
