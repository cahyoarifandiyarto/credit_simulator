@echo off
set SCRIPT_DIR=%~dp0
set JAR_FILE=%SCRIPT_DIR%credit_simulator.jar

java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo Error: Java is not installed or not in PATH
    echo Please install Java 21 or later to run this application
    exit /b 1
)

if not exist "%JAR_FILE%" (
    echo Error: credit_simulator.jar not found in %SCRIPT_DIR%
    exit /b 1
)

java -jar "%JAR_FILE%" %*