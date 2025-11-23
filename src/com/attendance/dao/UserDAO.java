package com.attendance.dao;

import com.attendance.db.DatabaseHelper;
import com.attendance.models.Lecturer;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

  private DatabaseHelper dbHelper;

  public UserDAO() {
    this.dbHelper = DatabaseHelper.getInstance();
  }

  public Lecturer authenticate(String username, String password) {
    String query =
      "SELECT id, lecturer_id, full_name FROM lecturers WHERE lecturer_id = ? AND password = ?";
    Connection conn = null;
    PreparedStatement stmt = null;
    ResultSet rs = null;

    try {
      conn = dbHelper.getConnection();
      stmt = conn.prepareStatement(query);
      stmt.setString(1, username);
      stmt.setString(2, password);

      rs = stmt.executeQuery();

      if (rs.next()) {
        Lecturer lecturer = new Lecturer();
        lecturer.setId(rs.getInt("id"));
        lecturer.setLecturerId(rs.getString("lecturer_id"));
        lecturer.setFullName(rs.getString("full_name"));
        return lecturer;
      }
    } catch (SQLException e) {
      System.err.println("Error authenticating user: " + e.getMessage());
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

    return null;
  }
}
