@echo off
if not exist "bin" (
    echo Please run compile.bat first!
    pause
    exit /b
)

echo Starting AeroSystem Web Server on port 8080...
"C:\Program Files\Microsoft\jdk-11.0.12.7-hotspot\bin\java.exe" -cp bin com.aerosystem.server.AeroServer
pause
