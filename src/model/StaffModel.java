package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Date;

public class StaffModel {
    private Connection conn;
    public record PendingReturn(String invId, String custId, Date invDate, int daysLate) {}
    public record PendingFine(String invId, String custId, int damageFee, int lateFee) {}
    public record ItemDetails(String id, String name, String desc, String categoryId, boolean isPopular, int priceDay, int priceWeek, int priceWeekend, int stock) {}

    public StaffModel() {
        this.conn = DatabaseConnector.getConnection();
    }
    public Connection getConnection() {
        return this.conn;
    }

    public String[] validateStaff(String username, String password) {
        String query = "SELECT Staff_ID, Staff_Name FROM Staff WHERE Staff_Username = ? AND Staff_Password = ? AND Status_Del = '0'";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new String[]{
                    rs.getString("Staff_ID"),
                    rs.getString("Staff_Name")
                };
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public Map<String, String> getItemCategories() {
        Map<String, String> categories = new HashMap<>();
        String query = "SELECT ItemCategory_ID, ItemCategory_Name FROM ItemCategory WHERE Status_Del = '0'";

        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                categories.put(rs.getString("ItemCategory_Name"), rs.getString("ItemCategory_ID"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return categories;
    }

    public boolean addItem(Map<String, Object> itemData, String staffID) {
        String query = "INSERT INTO Item (Item_ID, Item_IsPopular, ItemCategory_ID, Staff_ID, Item_Name, Item_Desc, Item_PricePerDay, Item_PricePerWeek, Item_WeekendPrice, Item_Stock, Item_AvailableStock, Status_Del) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, '0')";

        try {
            String categoryID = (String) itemData.get("categoryID");
            String itemID;
            String prefix;

            String categoryNameQuery = "SELECT ItemCategory_Name FROM ItemCategory WHERE ItemCategory_ID = ?";
            String categoryName = "";
            try (PreparedStatement pstmtCat = conn.prepareStatement(categoryNameQuery)) {
                pstmtCat.setString(1, categoryID);
                ResultSet rsCat = pstmtCat.executeQuery();
                if (rsCat.next()) {
                    categoryName = rsCat.getString("ItemCategory_Name");
                } else {
                    System.err.println("Error: ItemCategory_ID '" + categoryID + "' tidak ditemukan.");
                    return false;
                }
            }

            if (categoryName.length() >= 2) {
                if (categoryName.equalsIgnoreCase("Gym Equipment")) {
                    prefix = "GE";
                } else {
                    prefix = categoryName.substring(0, 2).toUpperCase();
                }
            } else {
                System.err.println("Error: Nama kategori '" + categoryName + "' terlalu pendek untuk membuat prefix.");
                return false;
            }

            String idQuery = "SELECT MAX(Item_ID) FROM Item WHERE Item_ID LIKE ?";
            try (PreparedStatement pstmtId = conn.prepareStatement(idQuery)) {
                pstmtId.setString(1, prefix + "%");
                ResultSet rs = pstmtId.executeQuery();
                int nextNum = 1;

                if (rs.next() && rs.getString(1) != null) {
                    nextNum = Integer.parseInt(rs.getString(1).substring(2)) + 1;
                }

                itemID = prefix + String.format("%03d", nextNum);
            }

            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, itemID);
            pstmt.setInt(2, (boolean) itemData.get("isPopular") ? 1 : 0);
            pstmt.setString(3, categoryID);
            pstmt.setString(4, staffID);
            pstmt.setString(5, (String) itemData.get("name"));
            pstmt.setString(6, (String) itemData.get("desc"));
            pstmt.setInt(7, (int) itemData.get("priceDay"));
            pstmt.setInt(8, (int) itemData.get("priceWeek"));
            pstmt.setInt(9, (int) itemData.get("priceWeekend"));
            pstmt.setInt(10, (int) itemData.get("stock"));
            pstmt.setInt(11, (int) itemData.get("stock"));

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<ItemDetails> getAllActiveItems() {
        List<ItemDetails> items = new ArrayList<>();
        String query = "SELECT Item_ID, Item_Name, Item_Desc, ItemCategory_ID, Item_IsPopular, Item_PricePerDay, Item_PricePerWeek, Item_WeekendPrice, Item_Stock FROM Item WHERE Status_Del = '0' ORDER BY Item_Name";

        try (Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                items.add(new ItemDetails(
                    rs.getString("Item_ID"),
                    rs.getString("Item_Name"),
                    rs.getString("Item_Desc"),
                    rs.getString("ItemCategory_ID"),
            rs.getInt("Item_IsPopular") == 1,
                    rs.getInt("Item_PricePerDay"),
                    rs.getInt("Item_PricePerWeek"),
                    rs.getInt("Item_WeekendPrice"),
                    rs.getInt("Item_Stock")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }

    public boolean updateItem(String itemID, Map<String, Object> itemData) {
        String query = "UPDATE Item SET Item_Name = ?, Item_Desc = ?, ItemCategory_ID = ?, Item_IsPopular = ?, " +
                "Item_PricePerDay = ?, Item_PricePerWeek = ?, Item_WeekendPrice = ?, Item_Stock = ? " +
                "WHERE Item_ID = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, (String) itemData.get("name"));
            pstmt.setString(2, (String) itemData.get("desc"));
            pstmt.setString(3, (String) itemData.get("categoryID"));
            pstmt.setInt(4, (boolean) itemData.get("isPopular") ? 1 : 0);
            pstmt.setInt(5, (int) itemData.get("priceDay"));
            pstmt.setInt(6, (int) itemData.get("priceWeek"));
            pstmt.setInt(7, (int) itemData.get("priceWeekend"));
            pstmt.setInt(8, (int) itemData.get("stock"));
            pstmt.setString(9, itemID);

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteItem(String itemID) {
        String query = "DELETE FROM Item WHERE Item_ID = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, itemID);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<PendingReturn> getPendingReturns() {
        List<PendingReturn> returns = new ArrayList<>();
        String query = "SELECT i.Inv_ID, i.Cust_ID, i.Inv_Date, DATEDIFF(MAX(d.Return_Date), MAX(d.Due_Date)) AS DaysLate " +
                "FROM Invoice i JOIN Invoice_Detail d ON i.Inv_ID = d.Inv_ID " +
                "WHERE i.Inv_Status = '0' AND i.Report_ID IS NULL AND d.Return_Status = '0' " +
                "GROUP BY i.Inv_ID, i.Cust_ID, i.Inv_Date";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                int daysLate = rs.getInt("DaysLate");
                if (daysLate < 0) {
                    daysLate = 0;
                }
                returns.add(new PendingReturn(
                        rs.getString("Inv_ID"),
                        rs.getString("Cust_ID"),
                        rs.getDate("Inv_Date"),
                        daysLate
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return returns;
    }

    public boolean createInspectionReportAndUpdateInvoice(String invId, String staffId, String detail, int damageFee, int lateFee) {
        String reportId;

        try {
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery("SELECT MAX(Report_ID) FROM Returned_Item_Inspections")) {
                if (rs.next() && rs.getString(1) != null) {
                    int nextNum = Integer.parseInt(rs.getString(1).substring(1)) + 1;
                    reportId = "R" + String.format("%04d", nextNum);
                } else {
                    reportId = "R0001";
                }
            }

            conn.setAutoCommit(false);

            String reportQuery = "INSERT INTO Returned_Item_Inspections (Report_ID, Staff_ID, Inspection_Date, Inspection_Detail, Damage_Fee, Late_Fee, Status_Del) VALUES (?, ?, CURDATE(), ?, ?, ?, '0')";
            PreparedStatement reportPstmt = conn.prepareStatement(reportQuery);
            reportPstmt.setString(1, reportId);
            reportPstmt.setString(2, staffId);
            reportPstmt.setString(3, detail);
            reportPstmt.setInt(4, damageFee);
            reportPstmt.setInt(5, lateFee);
            reportPstmt.executeUpdate();

            String invoiceQuery = "UPDATE Invoice SET Report_ID = ? WHERE Inv_ID = ?";
            PreparedStatement invoicePstmt = conn.prepareStatement(invoiceQuery);
            invoicePstmt.setString(1, reportId);
            invoicePstmt.setString(2, invId);
            invoicePstmt.executeUpdate();

            conn.commit();
            return true;
        } catch (SQLException e) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
            return false;
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public List<PendingFine> getPendingFines() {
        List<PendingFine> fines = new ArrayList<>();
        String query = "SELECT i.Inv_ID, i.Cust_ID, r.Damage_Fee, r.Late_Fee " +
                "FROM Invoice i JOIN Returned_Item_Inspections r ON i.Report_ID = r.Report_ID " +
                "WHERE i.Inv_Status = '2'";

        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                fines.add(new PendingFine(rs.getString("Inv_ID"), rs.getString("Cust_ID"), rs.getInt("Damage_Fee"), rs.getInt("Late_Fee")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return fines;
    }

    public boolean confirmFinePayment(String invId) {
        String query = "UPDATE Invoice SET Inv_Status = '1' WHERE Inv_ID = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, invId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}