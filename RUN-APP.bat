@echo off
title AI Resume-Job Matcher
color 0A

echo.
echo  ╔══════════════════════════════════════════════════════════════╗
echo  ║                AI Resume-Job Matcher                         ║
echo  ║                    Quick Start                               ║
echo  ╚══════════════════════════════════════════════════════════════╝
echo.

echo [INFO] Using H2 in-memory database (no MySQL setup required)
echo [INFO] Starting application...
echo.

:: Start Backend
echo [1/2] Starting Backend Server...
cd resume-matcher-backend
start "AI Resume Matcher - Backend" cmd /c "echo Starting Backend... && .\mvnw.cmd spring-boot:run"
cd ..

:: Wait for backend to initialize
echo [INFO] Waiting for backend to initialize...
timeout /t 15 /nobreak >nul

:: Start Frontend
echo [2/2] Starting Frontend Server...
cd resume-matcher-frontend
start "AI Resume Matcher - Frontend" cmd /c "echo Starting Frontend... && npm run dev"
cd ..

echo.
echo  ╔══════════════════════════════════════════════════════════════╗
echo  ║                    🚀 STARTUP COMPLETE!                     ║
echo  ╠══════════════════════════════════════════════════════════════╣
echo  ║  Frontend:    http://localhost:5173                         ║
echo  ║  Backend:     http://localhost:8080                         ║
echo  ║  H2 Console:  http://localhost:8080/h2-console              ║
echo  ╠══════════════════════════════════════════════════════════════╣
echo  ║  Wait 30 seconds for full startup, then open:               ║
echo  ║  👉 http://localhost:5173                                   ║
echo  ╚══════════════════════════════════════════════════════════════╝
echo.

echo [INFO] Both services are starting in separate windows...
echo [INFO] This window can be closed after startup completes.
echo.

:: Auto-open browser after delay
timeout /t 30 /nobreak >nul
start http://localhost:5173

echo [INFO] Browser opened. Enjoy the AI Resume-Job Matcher!
pause