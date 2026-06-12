package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ChangeModel {
    private Connection conn;

    public ChangeModel(Connection conn) {
        this.conn = conn;
    }

    public boolean validateCurrentPassword(String custID, String currentPassword) {
        String query = "SELECT Cust_Password FROM Customer WHERE Cust_ID = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, custID);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    String dbPassword = rs.getString("Cust_Password");
                    return dbPassword.equals(currentPassword);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error validating password: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    public boolean updatePassword(String custID, String newPassword) {
        String query = "UPDATE Customer SET Cust_Password = ? WHERE Cust_ID = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, newPassword);
            pstmt.setString(2, custID);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.err.println("Error updating password: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public Connection getConnection() {
        return conn;
    }
}