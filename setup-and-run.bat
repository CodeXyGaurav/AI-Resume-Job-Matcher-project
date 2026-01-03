@echo off
echo ========================================
echo AI Resume-Job Matcher Setup (Windows)
echo ========================================

echo.
echo Checking prerequisites...

:: Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 17 or higher
    pause
    exit /b 1
)

:: Check if Node.js is installed
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Node.js is not installed or not in PATH
    echo Please install Node.js 16 or higher
    pause
    exit /b 1
)

:: Check if MySQL is running
echo Checking MySQL connection...
mysql -u root -ppassword -e "SELECT 1;" >nul 2>&1
if %errorlevel% neq 0 (
    echo WARNING: Cannot connect to MySQL with default credentials
    echo Please ensure MySQL is running and update credentials in application.properties
    echo Default expected: username=root, password=password, database=resume_matcher_db
    echo.
    echo You can continue setup and configure MySQL later, or press Ctrl+C to exit
    timeout /t 5 >nul
)

echo Prerequisites check completed!
echo.

:: Setup Backend
echo ========================================
echo Setting up Backend...
echo ========================================
cd resume-matcher-backend

echo Installing backend dependencies...
call .\mvnw.cmd clean install -DskipTests
if %errorlevel% neq 0 (
    echo ERROR: Backend setup failed
    pause
    exit /b 1
)

echo Starting backend server...
start "Resume Matcher Backend" cmd /k ".\mvnw.cmd spring-boot:run"

cd ..

:: Setup Frontend
echo ========================================
echo Setting up Frontend...
echo ========================================
cd resume-matcher-frontend

echo Installing frontend dependencies...
call npm install
if %errorlevel% neq 0 (
    echo ERROR: Frontend setup failed
    pause
    exit /b 1
)

echo Starting frontend development server...
start "Resume Matcher Frontend" cmd /k "npm run dev"

cd ..

echo.
echo ========================================
echo Setup Complete!
echo ========================================
echo.
echo Backend: http://localhost:8080
echo Frontend: http://localhost:5173
echo.
echo The application should open automatically in your browser.
echo If not, navigate to http://localhost:5173
echo.
echo Press any key to exit...
pause >nul