@echo off
cd /d "%~dp0"
chcp 65001 >nul

:run
call gradlew.bat --console=plain run
echo.
choice /C YN /M "Chay lai chuong trinh?"
if errorlevel 2 goto end
goto run

:end
