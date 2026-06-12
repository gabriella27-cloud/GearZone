package model;

import java.awt.Color;
import java.io.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import model.CartModel.CartItem;

public class CheckoutModel {

    public Connection conn;
    private final String userID;
    private final List<CartItem> itemsToCheckout;

    public CheckoutModel(String userID, List<CartItem> itemsToCheckout) {
        this.conn = DatabaseConnector.getConnection();
        this.userID = userID;
        this.itemsToCheckout = itemsToCheckout;
    }

    public String getCustomerAddress() {
        String query = "SELECT Cust_Addr, Cust_City FROM Customer WHERE Cust_ID = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, userID);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getString("Cust_Addr") + ", " + rs.getString("Cust_City");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return "Alamat tidak ditemukan.";
    }

    public List<Branch> getBranches() {
        List<Branch> branches = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("CabangGearZone.txt"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");

                if (parts.length == 3) {
                    branches.add(new Branch(parts[0], parts[1], parts[2]));
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return branches;
    }

    public List<PaymentMethod> getPaymentMethods() {
        List<PaymentMethod> methods = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("payment.txt"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("[")) {
                    continue;
                }

                String[] parts = line.split("\\|");

                if (parts.length == 3) {
                    String[] rgb = parts[2].split(",");
                    Color color = new Color(Integer.parseInt(rgb[0]), Integer.parseInt(rgb[1]), Integer.parseInt(rgb[2]));
                    methods.add(new PaymentMethod(parts[0], parts[1], color));
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return methods;
    }

    public boolean processCheckout(String paymentMethod, String pickupMethod, String storeOrAddressDetail, double grandTotal) {
        String newInvID;
        String datePrefix = new SimpleDateFormat("yyMMdd").format(new Date());
        String queryId = "SELECT MAX(Inv_ID) FROM Invoice WHERE Inv_ID LIKE ?";

        try (PreparedStatement pstmt = conn.prepareStatement(queryId)) {
            pstmt.setString(1, datePrefix + "%");
            ResultSet rs = pstmt.executeQuery();
            int nextNumber = 1;

            if (rs.next()) {
                String lastID = rs.getString(1);

                if (lastID != null) {
                    nextNumber = Integer.parseInt(lastID.substring(6)) + 1;
                }
            }

            newInvID = datePrefix + String.format("%04d", nextNumber);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

        int totalItems = itemsToCheckout.stream().mapToInt(CartItem::getQuantity).sum();
        int gainPoint = (int) grandTotal / 100000;
        String finalStoreDetail;
        int deliveryFee = 0;

        if ("Delivery".equalsIgnoreCase(pickupMethod)) {
            deliveryFee = 20000;
            String customerCity = null;
            String cityQuery = "SELECT Cust_City FROM Customer WHERE Cust_ID = ?";

            try (PreparedStatement pstmt = conn.prepareStatement(cityQuery)) {
                pstmt.setString(1, userID);
                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {
                    customerCity = rs.getString("Cust_City");
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }

            if (customerCity == null) {
                finalStoreDetail = "Cabang Pusat";
            } else {
                List<Branch> branches = getBranches();
                String foundDetail = null;

                for (Branch branch : branches) {
                    if (branch.name().toLowerCase().contains(customerCity.toLowerCase())) {
                        foundDetail = branch.name() + ", " + branch.address() + ", " + branch.phone();
                        break;
                    }
                }

                if (foundDetail != null) {
                    finalStoreDetail = foundDetail;
                } else {
                    finalStoreDetail = !branches.isEmpty() ? branches.get(0).name() + ", " + branches.get(0).address() + ", " + branches.get(0).phone() : "Cabang Pusat";
                }
            }
        } else {
            deliveryFee = 0;
            List<Branch> branches = getBranches();
            String foundDetail = storeOrAddressDetail;

            for (Branch branch : branches) {
                if (branch.name().equals(storeOrAddressDetail)) {
                    foundDetail = branch.name() + ", " + branch.address() + ", " + branch.phone();
                    break;
                }
            }

            finalStoreDetail = foundDetail;
        }

        String invoiceSQL = "INSERT INTO Invoice (Inv_ID, Cust_ID, Report_ID, Inv_Date, Inv_Total_Item, Inv_Total_Price, Inv_PickupMethod, Inv_Store_Detail, Inv_Delivery_Fee, Inv_Gain_Point, Inv_Payment, Inv_Status, Status_Del) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        String detailSQL = "INSERT INTO Invoice_Detail (Inv_Detail_ID, Inv_ID, Item_ID, Rental_Date, Due_Date, Rental_Type, Quantity, Total_Price, Return_Date, Return_Status, Status_Del) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        String updateStockSQL = "UPDATE Item SET Item_AvailableStock = Item_AvailableStock - ? WHERE Item_ID = ?";
        String updatePointsSQL = "UPDATE Customer SET Cust_Points = Cust_Points + ? WHERE Cust_ID = ?";

        try {
            conn.setAutoCommit(false);

            try (PreparedStatement invPstmt = conn.prepareStatement(invoiceSQL)) {
                invPstmt.setString(1, newInvID);
                invPstmt.setString(2, this.userID);
                invPstmt.setNull(3, Types.VARCHAR);
                invPstmt.setDate(4, new java.sql.Date(new Date().getTime()));
                invPstmt.setInt(5, totalItems);
                invPstmt.setInt(6, (int) grandTotal + deliveryFee);
                invPstmt.setString(7, pickupMethod);
                invPstmt.setString(8, finalStoreDetail);
                invPstmt.setInt(9, deliveryFee);
                invPstmt.setInt(10, gainPoint);
                invPstmt.setString(11, paymentMethod);
                invPstmt.setString(12, "0");
                invPstmt.setString(13, "0");
                invPstmt.executeUpdate();
            }

            try (PreparedStatement detPstmt = conn.prepareStatement(detailSQL); PreparedStatement stockPstmt = conn.prepareStatement(updateStockSQL)) {
                for (CartItem item : itemsToCheckout) {
                    String rentalType;
                    LocalDate startDate = item.getStartDate();
                    LocalDate endDate = item.getEndDate();
                    long days = ChronoUnit.DAYS.between(startDate, endDate);

                    if (days >= 7) {
                        rentalType = "PerWeek";
                    } else if (startDate.getDayOfWeek() == DayOfWeek.SATURDAY && endDate.getDayOfWeek() == DayOfWeek.SUNDAY && days == 1) {
                        rentalType = "Weekend";
                    } else if (days == 0 && (startDate.getDayOfWeek() == DayOfWeek.SATURDAY || startDate.getDayOfWeek() == DayOfWeek.SUNDAY)) {
                        rentalType = "Weekend";
                    } else {
                        rentalType = "PerDay";
                    }

                    detPstmt.setNull(1, Types.INTEGER);
                    detPstmt.setString(2, newInvID);
                    detPstmt.setString(3, item.getItemID());
                    detPstmt.setDate(4, java.sql.Date.valueOf(item.getStartDate()));
                    detPstmt.setDate(5, java.sql.Date.valueOf(item.getEndDate()));
                    detPstmt.setString(6, rentalType);
                    detPstmt.setInt(7, item.getQuantity());
                    detPstmt.setInt(8, (int) item.getTotalPrice());
                    detPstmt.setNull(9, Types.DATE);
                    detPstmt.setString(10, "1");
                    detPstmt.setString(11, "0");
                    detPstmt.addBatch();

                    stockPstmt.setInt(1, item.getQuantity());
                    stockPstmt.setString(2, item.getItemID());
                    stockPstmt.addBatch();
                }

                detPstmt.executeBatch();
                stockPstmt.executeBatch();
            }

            try (PreparedStatement pointsPstmt = conn.prepareStatement(updatePointsSQL)) {
                pointsPstmt.setInt(1, gainPoint);
                pointsPstmt.setString(2, this.userID);
                pointsPstmt.executeUpdate();
            }

            conn.commit();

            try {
                File historyDir = new File("src/history/");

                if (!historyDir.exists()) {
                    historyDir.mkdirs();
                }

                String historyFilePath = "src/history/" + newInvID + ".txt";

                try (BufferedWriter writer = new BufferedWriter(new FileWriter(historyFilePath))) {
                    for (CartItem item : itemsToCheckout) {
                        String line = String.join("|", item.getItemID(), item.getItemName(), item.getImagePath(), String.valueOf(item.getQuantity()), item.getStartDate().toString(), item.getEndDate().toString(), String.valueOf(item.getTotalPrice()));
                        writer.write(line);
                        writer.newLine();
                    }
                }

            } catch (IOException e) {
                System.err.println("Gagal menulis file riwayat transaksi untuk invoice " + newInvID + ": " + e.getMessage());
            }

            File cartFile = new File("src/cart/cart_" + this.userID + ".txt");

            if (cartFile.exists()) {
                cartFile.delete();
            }

            return true;

        } catch (SQLException e) {
            e.printStackTrace();

            try {
                conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            return false;
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public record Branch(String name, String address, String phone) {

    }

    public record PaymentMethod(String name, String description, Color accentColor) {

    }
}