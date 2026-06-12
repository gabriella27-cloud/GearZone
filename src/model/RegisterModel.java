package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RegisterModel {
    private Connection conn;

    public RegisterModel() {
        this.conn = DatabaseConnector.getConnection();
    }

    public boolean isUsernameTaken(String username) {
        String query = "SELECT 1 FROM Customer WHERE Cust_Username = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return true;
        }
    }

    public boolean registerUser(String name, String address, String city, String phone, String username, String password) {
        if (isUsernameTaken(username)) {
            return false;
        }

        String newCustID;
        String prefix;
        String trimmedName = name.trim();

        if (trimmedName.isEmpty()) {
            prefix = "CU";
        } else {
            String[] nameParts = trimmedName.split("\\s+");

            if (nameParts.length >= 2) {
                char firstNameInitial = nameParts[0].charAt(0);
                char lastNameInitial = nameParts[nameParts.length - 1].charAt(0);
                prefix = ("" + firstNameInitial + lastNameInitial).toUpperCase();
            } else {
                if (trimmedName.length() >= 2) {
                    prefix = trimmedName.substring(0, 2).toUpperCase();
                } else {
                    prefix = (trimmedName + trimmedName).toUpperCase();
                }
            }
        }

        int maxNum = 0;
        String querySelect = "SELECT Cust_ID FROM Customer WHERE Cust_ID LIKE ?";

        try (PreparedStatement ps = conn.prepareStatement(querySelect)) {
            ps.setString(1, prefix + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                try {
                    String id = rs.getString("Cust_ID");
                    String numericPart = id.substring(2);
                    int currentNum = Integer.parseInt(numericPart);
                    if (currentNum > maxNum) {
                        maxNum = currentNum;
                    }
                } catch (NumberFormatException | StringIndexOutOfBoundsException e) {

                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

        int nextNum = maxNum + 1;

        if (nextNum > 999) {
            System.err.println("Batas ID untuk prefix '" + prefix + "' telah tercapai.");
            return false;
        }

        newCustID = prefix + String.format("%03d", nextNum);

        String queryInsert = "INSERT INTO Customer (Cust_ID, Cust_Name, Cust_Addr, Cust_City, Cust_Phone, Cust_Username, Cust_Password, Cust_Points, Status_Del) VALUES (?, ?, ?, ?, ?, ?, ?, 0, '0')";

        try (PreparedStatement pstmt = conn.prepareStatement(queryInsert)) {
            pstmt.setString(1, newCustID);
            pstmt.setString(2, name);
            pstmt.setString(3, address);

            String formattedCity = city.substring(0, 1).toUpperCase() + city.substring(1).toLowerCase();
            pstmt.setString(4, formattedCity);
            pstmt.setString(5, phone);
            pstmt.setString(6, username);
            pstmt.setString(7, password);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.err.println("Error registering user: " + e.getMessage());
            e.printStackTrace();

            return false;
        }
    }
}