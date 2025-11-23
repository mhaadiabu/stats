package com.attendance.util;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Test class to verify database connection
 */
public class TestConnection {

  public static void main(String[] args) {
    System.out.println("Testing PostgreSQL JDBC Connection...");
    System.out.println("=====================================");

    if (DatabaseConnection.testConnection()) {
      System.out.println("✓ Connection successful!");
      System.out.println("Database is ready to use.");

      try (Connection conn = DatabaseConnection.getConnection()) {
        System.out.println("✓ Database: " + conn.getCatalog());
        System.out.println("✓ URL: " + conn.getMetaData().getURL());
        System.out.println("✓ User: " + conn.getMetaData().getUserName());

        // Check if tables exist and have data
        try (Statement stmt = conn.createStatement()) {
          ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM lecturers");
          if (rs.next()) {
            int count = rs.getInt(1);
            System.out.println(
              "✓ Lecturers table exists with " + count + " records"
            );
            if (count > 0) {
              rs = stmt.executeQuery(
                "SELECT lecturer_id, password FROM lecturers LIMIT 1"
              );
              if (rs.next()) {
                System.out.println(
                  "✓ Sample lecturer: " +
                    rs.getString("lecturer_id") +
                    " / " +
                    rs.getString("password")
                );
              }
            }
          } else {
            System.out.println("✗ Lecturers table query failed");
          }
        } catch (SQLException e) {
          System.out.println(
            "✗ Error checking lecturers table: " + e.getMessage()
          );
        }
      } catch (Exception e) {
        System.err.println(
          "Error getting connection details: " + e.getMessage()
        );
      }
    } else {
      System.out.println("✗ Connection failed!");
      System.out.println("Please check:");
      System.out.println("  1. PostgreSQL is running");
      System.out.println("  2. Database 'attendance_db' exists");
      System.out.println(
        "  3. Credentials in db_config.properties are correct"
      );
    }
  }
}
