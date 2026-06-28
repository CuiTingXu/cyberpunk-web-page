@echo off
echo Compiling Task Manager Application...
echo.

REM Create output directory if it doesn't exist
if not exist "out" mkdir out

REM Compile all Java files
javac -d out -sourcepath src src/com/taskmanager/**/*.java src/com/taskmanager/*.java

if %errorlevel% equ 0 (
    echo.
    echo Compilation successful!
    echo.
    echo To run the application, execute: run.bat
) else (
    echo.
    echo Compilation failed. Please check the error messages above.
)

pause