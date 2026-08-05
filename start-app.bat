@echo off
REM Start FoodExpress Application
REM This script starts the application on port 8080

cd /d "%~dp0"

echo ========================================
echo Starting FoodExpress Application
echo ========================================
echo.
echo Application will run on: http://localhost:8080
echo.
echo Press Ctrl+C to stop the application
echo.

.\mvnw.cmd spring-boot:run -Dspring-boot.run.arguments="--server.port=8080"

pause

