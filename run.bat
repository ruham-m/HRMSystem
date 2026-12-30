@echo off
setlocal
cd /d "%~dp0"
if not exist out\hrm\Main.class call build.bat
java -cp out hrm.Main
endlocal
