antigravity\test-db.bat
@echo off
echo Testing Database Connection...
javac -cp "lib\postgresql-42.7.8.jar" -d bin src\com\attendance\util\*.java
if %errorlevel% equ 0 (
    java -cp "bin;lib\postgresql-42.7.8.jar" com.attendance.util.TestConnection
) else (
    echo Compilation failed!
)
