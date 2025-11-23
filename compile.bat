@echo off
echo Compiling Java files...
javac -cp "lib\postgresql-42.7.8.jar;lib\flatlaf-3.4.jar" -d bin src\com\attendance\Main.java src\com\attendance\db\DatabaseHelper.java src\com\attendance\models\AttendanceSession.java src\com\attendance\models\Course.java src\com\attendance\models\Lecturer.java src\com\attendance\models\Student.java src\com\attendance\dao\AttendanceDAO.java src\com\attendance\dao\CourseDAO.java src\com\attendance\dao\StudentDAO.java src\com\attendance\dao\UserDAO.java src\com\attendance\ui\AttendancePanel.java src\com\attendance\ui\DashboardFrame.java src\com\attendance\ui\LoginFrame.java src\com\attendance\util\DatabaseConnection.java src\com\attendance\util\SetupDB.java src\com\attendance\util\TestConnection.java
if %errorlevel% equ 0 (
    echo Compilation successful!
) else (
    echo Compilation failed!
)
