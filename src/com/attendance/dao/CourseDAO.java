package com.attendance.dao;

import com.attendance.db.DatabaseHelper;
import com.attendance.models.Course;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {
    private DatabaseHelper dbHelper;

    public CourseDAO() {
        this.dbHelper = DatabaseHelper.getInstance();
    }

    public List<Course> getCoursesByLecturer(int lecturerId) {
        List<Course> courses = new ArrayList<>();
        String query = "SELECT course_code, course_name, lecturer_id FROM courses WHERE lecturer_id = ?";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = dbHelper.getConnection();
            stmt = conn.prepareStatement(query);
            stmt.setInt(1, lecturerId);

            rs = stmt.executeQuery();

            while (rs.next()) {
                Course course = new Course();
                course.setCourseCode(rs.getString("course_code"));
                course.setCourseName(rs.getString("course_name"));
                course.setLecturerId(rs.getInt("lecturer_id"));
                courses.add(course);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching courses: " + e.getMessage());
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

        return courses;
    }

    public Course getCourseByCourseCode(String courseCode) {
        String query = "SELECT course_code, course_name, lecturer_id FROM courses WHERE course_code = ?";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = dbHelper.getConnection();
            stmt = conn.prepareStatement(query);
            stmt.setString(1, courseCode);

            rs = stmt.executeQuery();

            if (rs.next()) {
                Course course = new Course();
                course.setCourseCode(rs.getString("course_code"));
                course.setCourseName(rs.getString("course_name"));
                course.setLecturerId(rs.getInt("lecturer_id"));
                return course;
            }
        } catch (SQLException e) {
            System.err.println("Error fetching course: " + e.getMessage());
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

        return null;
    }
}
