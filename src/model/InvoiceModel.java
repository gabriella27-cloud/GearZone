package model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class InvoiceModel {
    public record InvoiceItem(String id, String name, String imagePath, int quantity, String rentalDate, String dueDate, double price) {}
    private final List<InvoiceItem> items;
    private double totalPrice = 0;

    public InvoiceModel(String invID) {
        this.items = new ArrayList<>();
        String filePath = "src/history/" + invID + ".txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");

                if (parts.length == 7) {
                    String id = parts[0];
                    String name = parts[1];
                    String imagePath = parts[2];
                    int quantity = Integer.parseInt(parts[3]);
                    String rentalDate = parts[4];
                    String dueDate = parts[5];
                    double price = Double.parseDouble(parts[6]);

                    items.add(new InvoiceItem(id, name, imagePath, quantity, rentalDate, dueDate, price));
                    this.totalPrice += price;
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Gagal membaca atau mem-parsing file invoice: " + filePath);
            e.printStackTrace();
        }
    }

    public List<InvoiceItem> getInvoiceItems() {
        return items;
    }

    public double getTotalPrice() {
        return totalPrice;
    }
}