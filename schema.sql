-- Create Lecturers Table
DROP TABLE IF EXISTS lecturers CASCADE;
CREATE TABLE IF NOT EXISTS lecturers (
    id SERIAL PRIMARY KEY,
    lecturer_id VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100)
);

-- Create Courses Table
CREATE TABLE IF NOT EXISTS courses (
    course_code VARCHAR(20) PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    lecturer_id INT REFERENCES lecturers(id)
);

-- Create Students Table
CREATE TABLE IF NOT EXISTS students (
    student_id VARCHAR(20) PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL
);

-- Create Enrollments Table (Many-to-Many relationship between Courses and Students)
CREATE TABLE IF NOT EXISTS enrollments (
    course_code VARCHAR(20) REFERENCES courses(course_code),
    student_id VARCHAR(20) REFERENCES students(student_id),
    PRIMARY KEY (course_code, student_id)
);

-- Create Attendance Sessions Table (Represents a single class session)
CREATE TABLE IF NOT EXISTS attendance_sessions (
    session_id SERIAL PRIMARY KEY,
    course_code VARCHAR(20) REFERENCES courses(course_code),
    session_date DATE DEFAULT CURRENT_DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create Attendance Records Table (Individual student status for a session)
CREATE TABLE IF NOT EXISTS attendance_records (
    record_id SERIAL PRIMARY KEY,
    session_id INT REFERENCES attendance_sessions(session_id),
    student_id VARCHAR(20) REFERENCES students(student_id),
    status VARCHAR(20) CHECK (status IN ('Present', 'Absent', 'AbsentWithoutExcuse', 'Late')),
    remarks TEXT
);

-- Dummy Data for Testing
INSERT INTO lecturers (lecturer_id, password, full_name) VALUES ('prof_smith', 'password123', 'Professor John Smith') ON CONFLICT DO NOTHING;
INSERT INTO courses (course_code, course_name, lecturer_id) VALUES ('CS101', 'Intro to CS', 1) ON CONFLICT DO NOTHING;
INSERT INTO students (student_id, full_name) VALUES ('S001', 'Alice Johnson'), ('S002', 'Bob Williams') ON CONFLICT DO NOTHING;
INSERT INTO enrollments (course_code, student_id) VALUES ('CS101', 'S001'), ('CS101', 'S002') ON CONFLICT DO NOTHING;
