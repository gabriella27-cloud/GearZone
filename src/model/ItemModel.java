package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ItemModel {
    private String itemID;
    private String itemName;
    private String categoryName;
    private String description;
    private int pricePerDay;
    private int pricePerWeek;
    private int priceWeekend;
    private int availableStock;
    private String imagePath;
    private Connection connection;

    public ItemModel(Connection conn, String itemID) {
        this.connection = conn;
        this.itemID = itemID;

        String query = "SELECT i.Item_Name, c.ItemCategory_Name, i.Item_Desc, " +
                "i.Item_PricePerDay, i.Item_PricePerWeek, i.Item_WeekendPrice, i.Item_AvailableStock " +
                "FROM Item i " +
                "JOIN ItemCategory c ON i.ItemCategory_ID = c.ItemCategory_ID " +
                "WHERE i.Item_ID = ? AND i.Status_Del = '0'";

        try (PreparedStatement pstmt = this.connection.prepareStatement(query)) {
            pstmt.setString(1, itemID); // Mengatur parameter ID item pada query

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    this.itemName = rs.getString("Item_Name");
                    this.categoryName = rs.getString("ItemCategory_Name");
                    this.description = rs.getString("Item_Desc");
                    this.pricePerDay = rs.getInt("Item_PricePerDay");
                    this.pricePerWeek = rs.getInt("Item_PricePerWeek");
                    this.priceWeekend = rs.getInt("Item_WeekendPrice");
                    this.availableStock = rs.getInt("Item_AvailableStock");

                    this.imagePath = "src/img/" + this.itemID + ".jpg";
                } else {
                    System.err.println("Error: Item dengan ID '" + itemID + "' tidak ditemukan.");
                    javax.swing.JOptionPane.showMessageDialog(null, "Item tidak ditemukan.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(null, "Gagal memuat data item dari database: " + e.getMessage(), "Database Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    public String getItemID() {
        return itemID;
    }
    public String getItemName() {
        return itemName;
    }
    public String getCategoryName() {
        return categoryName;
    }
    public String getDescription() {
        return description;
    }
    public int getPricePerDay() {
        return pricePerDay;
    }
    public int getPricePerWeek() {
        return pricePerWeek;
    }
    public int getPriceWeekend() {
        return priceWeekend;
    }
    public int getAvailableStock() {
        return availableStock;
    }
    public String getImagePath() {
        return imagePath;
    }
    public Connection getConnection() {
        return connection;
    }
}