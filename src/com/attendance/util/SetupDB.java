package com.attendance.util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Utility class to set up the database by executing the schema.sql script
 */
public class SetupDB {
    public static void main(String[] args) {
        System.out.println("Setting up database tables and data...");

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             BufferedReader br = new BufferedReader(new FileReader("schema.sql"))) {

            StringBuilder sql = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sql.append(line).append("\n");
            }

            // Execute the entire SQL script
            stmt.execute(sql.toString());

            System.out.println("Database setup completed successfully!");

        } catch (SQLException | IOException e) {
            System.err.println("Error setting up database: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
