package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginModel {
    private Connection conn;
    public LoginModel() {
        this.conn = DatabaseConnector.getConnection();
    }
    public String[] validateUser(String username, String password) {
        String query = "SELECT Cust_ID, Cust_Name FROM Customer WHERE Cust_Username = ? AND Cust_Password = ? AND Status_Del = '0'";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    String[] userDetails = {
                        rs.getString("Cust_ID"),
                        rs.getString("Cust_Name")
                    };

                    return userDetails;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}