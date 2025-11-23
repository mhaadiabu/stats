package com.attendance.dao;

import com.attendance.db.DatabaseHelper;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class AttendanceDAO {

  private DatabaseHelper dbHelper;

  public AttendanceDAO() {
    this.dbHelper = DatabaseHelper.getInstance();
  }

  public int getOrCreateSession(String courseCode) {
    String selectQuery =
      "SELECT session_id FROM attendance_sessions WHERE course_code = ? AND session_date >= CURRENT_DATE - INTERVAL '7 days' ORDER BY session_date DESC LIMIT 1";
    Connection conn = null;
    PreparedStatement stmt = null;
    ResultSet rs = null;

    try {
      conn = dbHelper.getConnection();
      stmt = conn.prepareStatement(selectQuery);
      stmt.setString(1, courseCode);

      rs = stmt.executeQuery();

      if (rs.next()) {
        return rs.getInt("session_id");
      } else {
        // Create new session
        return createAttendanceSession(courseCode);
      }
    } catch (SQLException e) {
      System.err.println(
        "Error getting or creating attendance session: " + e.getMessage()
      );
      e.printStackTrace();
    } finally {
      try {
        if (rs != null) rs.close();
        if (stmt != null) stmt.close();
        if (conn != null) conn.close();
      } catch (SQLException e) {
        e.printStackTrace();
      }
    }

    return -1;
  }

  public int createAttendanceSession(String courseCode) {
    String query =
      "INSERT INTO attendance_sessions (course_code) VALUES (?) RETURNING session_id";
    Connection conn = null;
    PreparedStatement stmt = null;
    ResultSet rs = null;

    try {
      conn = dbHelper.getConnection();
      stmt = conn.prepareStatement(query);
      stmt.setString(1, courseCode);

      rs = stmt.executeQuery();

      if (rs.next()) {
        return rs.getInt("session_id");
      }
    } catch (SQLException e) {
      System.err.println(
        "Error creating attendance session: " + e.getMessage()
      );
      e.printStackTrace();
    } finally {
      try {
        if (rs != null) rs.close();
        if (stmt != null) stmt.close();
        if (conn != null) conn.close();
      } catch (SQLException e) {
        e.printStackTrace();
      }
    }

    return -1;
  }

  public Map<String, String> getAttendanceRecords(int sessionId) {
    Map<String, String> records = new HashMap<>();
    String query =
      "SELECT student_id, status FROM attendance_records WHERE session_id = ?";
    Connection conn = null;
    PreparedStatement stmt = null;
    ResultSet rs = null;

    try {
      conn = dbHelper.getConnection();
      stmt = conn.prepareStatement(query);
      stmt.setInt(1, sessionId);

      rs = stmt.executeQuery();

      while (rs.next()) {
        records.put(rs.getString("student_id"), rs.getString("status"));
      }
    } catch (SQLException e) {
      System.err.println(
        "Error fetching attendance records: " + e.getMessage()
      );
      e.printStackTrace();
    } finally {
      try {
        if (rs != null) rs.close();
        if (stmt != null) stmt.close();
        if (conn != null) conn.close();
      } catch (SQLException e) {
        e.printStackTrace();
      }
    }

    return records;
  }

  public boolean saveAttendanceRecord(
    int sessionId,
    String studentId,
    String status
  ) {
    // First, delete existing record if any
    deleteAttendanceRecord(sessionId, studentId);

    String query =
      "INSERT INTO attendance_records (session_id, student_id, status) VALUES (?, ?, ?)";
    Connection conn = null;
    PreparedStatement stmt = null;

    try {
      conn = dbHelper.getConnection();
      stmt = conn.prepareStatement(query);
      stmt.setInt(1, sessionId);
      stmt.setString(2, studentId);
      stmt.setString(3, status);

      int rowsAffected = stmt.executeUpdate();
      return rowsAffected > 0;
    } catch (SQLException e) {
      System.err.println("Error saving attendance record: " + e.getMessage());
      e.printStackTrace();
    } finally {
      try {
        if (stmt != null) stmt.close();
        if (conn != null) conn.close();
      } catch (SQLException e) {
        e.printStackTrace();
      }
    }

    return false;
  }

  private boolean deleteAttendanceRecord(int sessionId, String studentId) {
    String query =
      "DELETE FROM attendance_records WHERE session_id = ? AND student_id = ?";
    Connection conn = null;
    PreparedStatement stmt = null;

    try {
      conn = dbHelper.getConnection();
      stmt = conn.prepareStatement(query);
      stmt.setInt(1, sessionId);
      stmt.setString(2, studentId);

      stmt.executeUpdate();
      return true;
    } catch (SQLException e) {
      System.err.println("Error deleting attendance record: " + e.getMessage());
      e.printStackTrace();
    } finally {
      try {
        if (stmt != null) stmt.close();
        if (conn != null) conn.close();
      } catch (SQLException e) {
        e.printStackTrace();
      }
    }

    return false;
  }
}
