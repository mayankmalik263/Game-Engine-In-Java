@echo off
setlocal
call "%~dp0mvnw.cmd" -B clean test package
exit /b %ERRORLEVEL%

