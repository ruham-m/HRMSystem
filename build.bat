@echo off
setlocal
cd /d "%~dp0"
if not exist out mkdir out
echo Compiling HRM System...
dir /s /b src\*.java > sources.txt
javac -d out @sources.txt
set RC=%ERRORLEVEL%
del sources.txt
if not %RC%==0 (
    echo BUILD FAILED.
    pause
    exit /b 1
)
echo Build OK.
endlocal
