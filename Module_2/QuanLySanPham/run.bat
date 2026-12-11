@echo off
cd /d "%~dp0"
chcp 65001 >nul

:run
call gradlew.bat --console=plain --quiet classes
if errorlevel 1 goto end
java -Dfile.encoding=UTF-8 -cp "build\classes\java\main" Main
echo.
choice /C YN /M "Chay lai chuong trinh?"
if errorlevel 2 goto end
goto run

:end
