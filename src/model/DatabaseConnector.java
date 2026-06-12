package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnector {
    private static Connection connection;
    private static final String DB_URL = "jdbc:mysql://localhost:3306/db_gearzone";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "root";

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
                System.out.println("Database  successfully");
            }

            return connection;
        } catch (SQLException e) {
            System.out.println( "Failed to database ");
            return null;
        }
    }
}