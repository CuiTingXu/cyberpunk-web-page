@echo off
echo Starting Task Manager Application...
echo.

REM Check if compiled classes exist
if not exist "out\com\taskmanager" (
    echo Compiled classes not found. Please run compile.bat first.
    pause
    exit /b 1
)

REM Run the application
java -cp out com.taskmanager.TaskManagerApp

if %errorlevel% neq 0 (
    echo.
    echo Application exited with errors.
    pause
)