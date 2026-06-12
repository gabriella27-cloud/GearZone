package model;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class CartModel {

    private List<CartItem> cartItems;
    private String userCartFile;

    public CartModel(String userID) {
        this.cartItems = new ArrayList<>();
        String cartDirectoryPath = "src/cart/";
        File cartDir = new File(cartDirectoryPath);

        if (!cartDir.exists()) {
            cartDir.mkdirs();
        }

        if (userID == null || userID.trim().isEmpty()) {
            System.err.println("WARNING: UserID is null or empty. Cart will be temporary.");
            this.userCartFile = cartDirectoryPath + "cart_guest.txt";
        } else {
            this.userCartFile = cartDirectoryPath + "cart_" + userID + ".txt";
        }

        File file = new File(this.userCartFile);

        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;

                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split("\\|");

                    if (parts.length == 7) {
                        try {
                            cartItems.add(new CartItem(
                                    parts[0], parts[1], parts[2],
                                    Integer.parseInt(parts[3]),
                                    LocalDate.parse(parts[4]),
                                    LocalDate.parse(parts[5]),
                                    Double.parseDouble(parts[6])
                            ));
                        } catch (NumberFormatException | DateTimeParseException e) {
                            System.err.println("Skipping malformed line in " + this.userCartFile + ": " + line);
                        }
                    }
                }

            } catch (IOException e) {
                System.err.println("Error loading cart from file " + this.userCartFile + ": " + e.getMessage());
            }
        }
    }

    public void addItem(CartItem newItem) {
        boolean itemExists = false;

        for (int i = 0; i < cartItems.size(); i++) {
            CartItem oldItem = cartItems.get(i);

            if (oldItem.getItemID().equals(newItem.getItemID()) && oldItem.getStartDate().equals(newItem.getStartDate()) && oldItem.getEndDate().equals(newItem.getEndDate())) {
                int newQuantity = oldItem.getQuantity() + newItem.getQuantity();
                double pricePerUnit = oldItem.getTotalPrice() / oldItem.getQuantity();
                double newTotalPrice = pricePerUnit * newQuantity;

                CartItem updatedItem = new CartItem(
                    oldItem.getItemID(), oldItem.getItemName(), oldItem.getImagePath(),
                    newQuantity, oldItem.getStartDate(), oldItem.getEndDate(), newTotalPrice
                );

                cartItems.set(i, updatedItem);
                itemExists = true;
                break;
            }
        }

        if (!itemExists) {
            cartItems.add(newItem);
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(this.userCartFile))) {
            for (CartItem item : cartItems) {
                String line = String.join("|",
                    item.getItemID(),
                    item.getItemName(),
                    item.getImagePath(),
                    String.valueOf(item.getQuantity()),
                    item.getStartDate().toString(),
                    item.getEndDate().toString(),
                    String.valueOf(item.getTotalPrice())
                );

                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving cart to file " + this.userCartFile + ": " + e.getMessage());
        }
    }

    public void removeItemByUniqueId(String uniqueId) {
        cartItems.removeIf(item -> {
            String currentItemUniqueId = item.getItemID() + "|" + item.getStartDate().toString() + "|" + item.getEndDate().toString();
            return currentItemUniqueId.equals(uniqueId);
        });

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(this.userCartFile))) {
            for (CartItem item : cartItems) {
                String line = String.join("|",
                    item.getItemID(),
                    item.getItemName(),
                    item.getImagePath(),
                    String.valueOf(item.getQuantity()),
                    item.getStartDate().toString(),
                    item.getEndDate().toString(),
                    String.valueOf(item.getTotalPrice())
                );

                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving cart to file " + this.userCartFile + ": " + e.getMessage());
        }
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public static class CartItem {
        private String itemID, itemName, imagePath;
        private int quantity;
        private LocalDate startDate, endDate;
        private double totalPrice;

        public CartItem(String itemID, String itemName, String imagePath, int quantity, LocalDate startDate, LocalDate endDate, double totalPrice) {
            this.itemID = itemID; this.itemName = itemName; this.imagePath = imagePath; this.quantity = quantity;
            this.startDate = startDate; this.endDate = endDate; this.totalPrice = totalPrice;
        }

        public String getItemID() {
            return itemID;
        }
        public String getItemName() {
            return itemName;
        }
        public String getImagePath() {
            return imagePath;
        }
        public int getQuantity() {
            return quantity;
        }
        public LocalDate getStartDate() {
            return startDate;
        }
        public LocalDate getEndDate() {
            return endDate;
        }
        public double getTotalPrice() {
            return totalPrice;
        }
    }
}