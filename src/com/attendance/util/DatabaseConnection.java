package com.attendance.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Utility class for managing database connections
 */
public class DatabaseConnection {
    private static Properties properties = new Properties();
    private static boolean initialized = false;

    /**
     * Load database configuration from properties file
     */
    private static void initialize() {
        if (!initialized) {
            try (FileInputStream fis = new FileInputStream("db_config.properties")) {
                properties.load(fis);
                // Load PostgreSQL JDBC driver
                Class.forName("org.postgresql.Driver");
                initialized = true;
            } catch (IOException e) {
                System.err.println("Error loading database configuration: " + e.getMessage());
                e.printStackTrace();
            } catch (ClassNotFoundException e) {
                System.err.println("PostgreSQL JDBC Driver not found: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    /**
     * Get a connection to the database
     * @return Connection object
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        initialize();
        String url = properties.getProperty("db.url");
        String user = properties.getProperty("db.user");
        String password = properties.getProperty("db.password");
        
        return DriverManager.getConnection(url, user, password);
    }

    /**
     * Test the database connection
     * @return true if connection is successful, false otherwise
     */
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Database connection test failed: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Close a connection safely
     * @param conn Connection to close
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
