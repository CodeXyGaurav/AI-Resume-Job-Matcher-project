@echo off
echo Starting Resume Matcher Backend...
cd resume-matcher-backend
call .\mvnw.cmd spring-boot:run
pause