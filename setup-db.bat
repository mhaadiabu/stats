w@echo off
echo Setting up the attendance database...
echo.

REM Parse db_config.properties for credentials
for /f "tokens=1,2 delims==" %%a in (db_config.properties) do (
    if "%%a"=="db.user" set db_user=%%b
    if "%%a"=="db.password" set db_password=%%b
)

REM Set environment variable for password
set PGPASSWORD=%db_password%

echo Creating database 'attendance_db' if it doesn't exist...
psql -U %db_user% -d postgres -c "CREATE DATABASE attendance_db;" 2>nul || echo Database may already exist, continuing...

echo Creating tables and inserting dummy data...
psql -U %db_user% -d attendance_db -f schema.sql

if %errorlevel% equ 0 (
    echo Database setup completed successfully!
) else (
    echo Database setup failed. Please check:
    echo 1. PostgreSQL is installed and running
    echo 2. Credentials in db_config.properties are correct
    echo 3. You have permissions to create databases and tables
)

REM Unset password
set PGPASSWORD=
