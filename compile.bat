@echo off
if not exist "bin" mkdir bin

echo Finding source files...
dir /s /b src\*.java > sources.txt

echo Compiling...
"C:\Program Files\Microsoft\jdk-11.0.12.7-hotspot\bin\javac.exe" -d bin @sources.txt

echo Done.
del sources.txt
pause
