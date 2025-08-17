@echo off
echo Starting AI Resume Generator Backend...
echo.

cd resume-ai-backend

echo Checking if Java is installed...
java -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 21 or higher
    pause
    exit /b 1
)

echo Java found. Starting Spring Boot application...
echo.
echo The backend will be available at: http://localhost:8080
echo Press Ctrl+C to stop the server
echo.

mvnw spring-boot:run

pause
