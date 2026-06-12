package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class HistoryModel {
    private final Connection conn;
    public record InvoiceSummary(String id, LocalDate date, int totalItems, int totalPrice, String invoiceStatus, String returnStatus, int damageFee, int lateFee) {}
    public HistoryModel(Connection conn) {
        this.conn = conn;
    }
    public Connection getConnection() {
        return conn;
    }

    public List<InvoiceSummary> getInvoicesForUser(String custID) {
        List<InvoiceSummary> invoices = new ArrayList<>();
        String invoiceQuery = "SELECT i.Inv_ID, i.Inv_Date, i.Inv_Total_Item, i.Inv_Total_Price, i.Inv_Status, r.Damage_Fee, r.Late_Fee " +
                "FROM Invoice i LEFT JOIN Returned_Item_Inspections r ON i.Report_ID = r.Report_ID " +
                "WHERE i.Cust_ID = ? AND i.Status_Del = '0' ORDER BY i.Inv_Date DESC";

        try (PreparedStatement invoicePstmt = conn.prepareStatement(invoiceQuery)) {
            invoicePstmt.setString(1, custID);
            ResultSet rs = invoicePstmt.executeQuery();

            while (rs.next()) {
                String invId = rs.getString("Inv_ID");
                String dbStatus = rs.getString("Inv_Status");
                String invoiceStatus;

                if ("1".equals(dbStatus)) {
                    invoiceStatus = "Selesai";
                } else if ("2".equals(dbStatus)) {
                    invoiceStatus = "Menunggu Konfirmasi Denda";
                } else {
                    invoiceStatus = "Aktif";
                }

                String returnStatusQuery = "SELECT MIN(Return_Status) FROM Invoice_Detail WHERE Inv_ID = ?";
                String returnStatus = "Returned";

                try (PreparedStatement detailPstmt = conn.prepareStatement(returnStatusQuery)) {
                    detailPstmt.setString(1, invId);
                    ResultSet detailRs = detailPstmt.executeQuery();

                    if (detailRs.next()) {
                        String minStatus = detailRs.getString(1);

                        if (minStatus != null && minStatus.equals("1")) {
                            returnStatus = "Not Returned";
                        }
                    }
                }

                invoices.add(new InvoiceSummary(
                    invId,
                    rs.getDate("Inv_Date").toLocalDate(),
                    rs.getInt("Inv_Total_Item"),
                    rs.getInt("Inv_Total_Price"),
                    invoiceStatus,
                    returnStatus,
                    rs.getInt("Damage_Fee"),
                    rs.getInt("Late_Fee")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return invoices;
    }

    public boolean confirmReturn(String invID) {
        String query = "UPDATE Invoice_Detail SET Return_Status = '0', Return_Date = CURDATE() WHERE Inv_ID = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, invID);
            int affectedRows = pstmt.executeUpdate();

            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal mengkonfirmasi pengembalian.", "Database Error", JOptionPane.ERROR_MESSAGE);

            return false;
        }
    }

    public boolean initiateFinePayment(String invID) {
        String query = "UPDATE Invoice SET Inv_Status = '2' WHERE Inv_ID = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, invID);
            int affectedRows = pstmt.executeUpdate();

            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();

            return false;
        }
    }
}