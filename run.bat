@echo off
setlocal
if not exist out mkdir out
javac -d out *.java mypack\*.java
if errorlevel 1 (
    echo.
    echo Compilation failed. Read the compiler message above.
    pause
    exit /b 1
)
echo.
echo Starting Java Resource Companion...
java -cp out JavaResourceCompanion
pause
