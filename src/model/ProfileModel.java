package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class ProfileModel {
    private Connection conn;

    public ProfileModel(Connection conn) {
        this.conn = conn;
    }

    public Map<String, String> getUserDetails(String custID) {
        Map<String, String> userDetails = new HashMap<>();
        String query = "SELECT Cust_Name, Cust_Addr, Cust_City, Cust_Phone, Cust_Username, Cust_Password, Cust_Points FROM Customer WHERE Cust_ID = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, custID);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    userDetails.put("name", rs.getString("Cust_Name"));
                    userDetails.put("address", rs.getString("Cust_Addr"));
                    userDetails.put("city", rs.getString("Cust_City"));
                    userDetails.put("phone", rs.getString("Cust_Phone"));
                    userDetails.put("username", rs.getString("Cust_Username"));
                    userDetails.put("password", rs.getString("Cust_Password"));
                    userDetails.put("points", String.valueOf(rs.getInt("Cust_Points")));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return userDetails;
    }

    public Connection getConnection() {
        return conn;
    }
}