# Task Manager - Cyberpunk Edition
# Run this script to start the application

$javaPath = "C:\Users\Administrator\.jdks\temurin-23\bin"

# Check if out directory exists
if (!(Test-Path "out")) {
    Write-Host "Compiling..." -ForegroundColor Cyan
    & "$javaPath\javac.exe" -d out -sourcepath src src/com/taskmanager/model/*.java src/com/taskmanager/ui/*.java src/com/taskmanager/TaskManagerApp.java
}

# Run the application
Write-Host "Starting Task Manager // Cyberpunk Edition..." -ForegroundColor Green
& "$javaPath\java.exe" -cp out com.taskmanager.TaskManagerApp