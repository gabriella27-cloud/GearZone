package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HomeModel {
    private final Connection conn;
    public record SearchResult(String id, String name, String price, String imagePath) {}
    public HomeModel(Connection conn) {
        this.conn = conn;
    }

    public int getCustomerPoints(String custID) {
        String query = "SELECT Cust_Points FROM Customer WHERE Cust_ID = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, custID);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("Cust_Points");
                }
            }

        } catch (SQLException e) {
            System.err.println("Error fetching customer points: " + e.getMessage());
            e.printStackTrace();
        }

        return 0;
    }

    public List<SearchResult> searchItems(String searchTerm) throws SQLException {
        List<SearchResult> results = new ArrayList<>();
        String query = "SELECT Item_ID, Item_Name, Item_PricePerDay FROM Item WHERE Item_Name LIKE ? AND Status_Del = '0'";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, "%" + searchTerm + "%");

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String id = rs.getString("Item_ID");
                    String name = rs.getString("Item_Name");
                    String price = "Rp " + rs.getString("Item_PricePerDay") + "/day";
                    String imagePath = "src/img/" + id + ".jpg";

                    results.add(new SearchResult(id, name, price, imagePath));
                }
            }
        }

        return results;
    }

    public List<SearchResult> getPopularItems() throws SQLException {
        List<SearchResult> results = new ArrayList<>();
        String query = "SELECT Item_ID, Item_Name, Item_PricePerDay FROM Item WHERE Item_IsPopular = '0' ORDER BY Item_ID ASC";

        try (PreparedStatement pstmt = conn.prepareStatement(query); ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                String id = rs.getString("Item_ID");
                String name = rs.getString("Item_Name");
                String price = "Rp " + rs.getString("Item_PricePerDay") + "/day";
                String imagePath = "src/img/" + id + ".jpg";

                results.add(new SearchResult(id, name, price, imagePath));
            }
        }

        return results;
    }

    public List<SearchResult> getAllItems() throws SQLException {
        List<SearchResult> results = new ArrayList<>();
        String query = "SELECT Item_ID, Item_Name, Item_PricePerDay FROM Item ORDER BY Item_ID ASC";

        try (PreparedStatement pstmt = conn.prepareStatement(query); ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                String id = rs.getString("Item_ID");
                String name = rs.getString("Item_Name");
                String price = "Rp " + rs.getString("Item_PricePerDay") + "/day";
                String imagePath = "src/img/" + id + ".jpg";

                results.add(new SearchResult(id, name, price, imagePath));
            }
        }

        return results;
    }

    public List<SearchResult> getSpecificItems(String categoryID) throws SQLException {
        List<SearchResult> results = new ArrayList<>();
        String query = "SELECT Item_ID, Item_Name, Item_PricePerDay FROM Item WHERE ItemCategory_ID = ? ORDER BY Item_ID ASC ";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, categoryID);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String id = rs.getString("Item_ID");
                    String name = rs.getString("Item_Name");
                    String price = "Rp " + rs.getString("Item_PricePerDay") + "/day";
                    String imagePath = "src/img/" + id + ".jpg";

                    results.add(new SearchResult(id, name, price, imagePath));
                }
            }
        }

        return results;
    }

    public String getCategoryID(String categoryname) throws SQLException {
        String query = "SELECT ItemCategory_ID FROM ItemCategory WHERE ItemCategory_name = ? ";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, categoryname);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("ItemCategory_ID");
                }
            }
        }
        return null;
    }

    public Connection getConnection() {
        return conn;
    }
}