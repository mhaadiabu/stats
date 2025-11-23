package com.attendance.dao;

import com.attendance.db.DatabaseHelper;
import com.attendance.models.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private DatabaseHelper dbHelper;

    public StudentDAO() {
        this.dbHelper = DatabaseHelper.getInstance();
    }

    public List<Student> getStudentsByCourse(String courseCode) {
        List<Student> students = new ArrayList<>();
        String query = "SELECT s.student_id, s.full_name " +
                "FROM students s " +
                "JOIN enrollments e ON s.student_id = e.student_id " +
                "WHERE e.course_code = ? " +
                "ORDER BY s.student_id";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = dbHelper.getConnection();
            stmt = conn.prepareStatement(query);
            stmt.setString(1, courseCode);

            rs = stmt.executeQuery();

            while (rs.next()) {
                Student student = new Student();
                student.setStudentId(rs.getString("student_id"));
                student.setFullName(rs.getString("full_name"));
                students.add(student);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching students: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (rs != null)
                    rs.close();
                if (stmt != null)
                    stmt.close();
                if (conn != null)
                    conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return students;
    }
}
