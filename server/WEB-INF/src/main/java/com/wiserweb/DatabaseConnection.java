package main.java.com.wiserweb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

final class DatabaseConnection {
    private DatabaseConnection() {}

    static Connection initializeDatabase() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Connector/J is missing from the web application", e);
        }

        return DriverManager.getConnection(
                requiredSetting("WISER_DB_URL"),
                requiredSetting("WISER_DB_USER"),
                requiredSetting("WISER_DB_PASSWORD"));
    }

    private static String requiredSetting(String name) throws SQLException {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new SQLException("Missing environment variable " + name);
        }
        return value;
    }
}
