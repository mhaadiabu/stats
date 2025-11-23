# Student Attendance Tracking System

A Java Swing-based desktop application for tracking student attendance in courses.

## Features
- Lecturer authentication
- Course selection
- Mark attendance (Present, Absent, Absent Without Excuse, Late)
- PostgreSQL database integration

## Setup

### Prerequisites
- Java JDK 17 or higher
- PostgreSQL database (version 9.1 or newer recommended)
- PostgreSQL JDBC Driver (postgresql-42.7.8.jar) - already included in `lib/` folder

### Database Setup
1. Install PostgreSQL if not already installed (download from https://www.postgresql.org/download/)
2. Start the PostgreSQL service
3. Create a database named `attendance_db`:
   - Open pgAdmin or command line and run: `CREATE DATABASE attendance_db;`
4. Update `db_config.properties` with your PostgreSQL username and password (default is user: postgres, password: password, but change if different)
5. Run the setup script to create tables and insert dummy data:
   - On Windows: Run `setup-db.bat`
   - On Linux/Mac: `psql -U your_user -d attendance_db -f schema.sql`
6. Test the database connection: Run `test-db.bat`

### Configuration
Edit `db_config.properties`:
```properties
db.url=jdbc:postgresql://localhost:5432/attendance_db
db.user=your_username
db.password=your_password
```

### Configuration
Edit `db_config.properties`:
```properties
db.url=jdbc:postgresql://localhost:5432/attendance_db
db.user=your_username
db.password=your_password
```

## Compilation & Running

### Compile
Run `compile.bat` (Windows) or:
```bash
javac -cp ".;lib/postgresql-42.7.8.jar" -d bin src/com/attendance/**/*.java
```

### Run
Run `run.bat` (Windows) or:
```bash
java -cp ".;bin;lib/postgresql-42.7.8.jar;lib/flatlaf-3.4.jar" com.attendance.Main
```

### Build JAR
Run `build.bat` (Windows) or:
```bash
javac -cp "lib/postgresql-42.7.8.jar;lib/flatlaf-3.4.jar" -d bin src/com/attendance/**/*.java
jar cfm StudentAttendanceSystem.jar manifest.mf -C bin .
```

### Run JAR
```bash
java -jar StudentAttendanceSystem.jar
```
Make sure the `lib/` folder is in the same directory as the JAR file.

## Default Test Credentials
- ID: `prof_smith`
- Password: `password123`
- Course: `CS101`

## Project Structure
```
src/
├── com/attendance/
│   ├── Main.java
│   ├── db/
│   │   └── DatabaseHelper.java
│   ├── models/
│   │   ├── Lecturer.java
│   │   ├── Course.java
│   │   ├── Student.java
│   │   └── AttendanceSession.java
│   ├── dao/
│   │   ├── UserDAO.java
│   │   ├── CourseDAO.java
│   │   ├── StudentDAO.java
│   │   └── AttendanceDAO.java
│   └── ui/
│       ├── LoginFrame.java
│       ├── DashboardFrame.java
│       └── AttendancePanel.java
```
