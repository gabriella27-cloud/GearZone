package controller;

import model.CartModel;
import model.HistoryModel;
import model.ItemModel;
import view.*;

import javax.swing.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.NumberFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

public class ItemController {
    public ItemController(ItemView view, ItemModel model, String userID, String userName) {
        view.productName.setText(model.getItemName());
        view.productCategory.setText(model.getCategoryName());
        view.descText.setText(model.getDescription());
        view.descText.setCaretPosition(0);

        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        currencyFormat.setMaximumFractionDigits(0);

        view.dailyPrice.setText(currencyFormat.format(model.getPricePerDay()) + " (Harga Harian)");
        view.weeklyPrice.setText(currencyFormat.format(model.getPricePerWeek()) + " (Harga Mingguan)");
        view.weekendPrice.setText(currencyFormat.format(model.getPriceWeekend()) + " (Harga Akhir Pekan)");

        view.stockLabel.setText("Stok tersisa: " + model.getAvailableStock());

        view.imageLabel.setIcon(new ImageIcon(new ImageIcon(model.getImagePath()).getImage().getScaledInstance(400, 200, java.awt.Image.SCALE_SMOOTH)));

        Runnable calculateAndSetSubtotal = () -> {
            LocalDate startDate = view.startDatePicker.getDate();
            LocalDate endDate = view.endDatePicker.getDate();

            if (startDate == null || endDate == null || endDate.isBefore(startDate)) {
                view.subtotalText.setText("Subtotal: -");
                return;
            }

            int quantity;

            try {
                quantity = Integer.parseInt(view.quantityField.getText());

                if (quantity <= 0) {
                    quantity = 1;
                }
            } catch (NumberFormatException ex) {
                view.subtotalText.setText("Subtotal: -");
                return;
            }

            long duration = ChronoUnit.DAYS.between(startDate, endDate);

            if (duration == 0) {
                duration = 1;
            }

            long totalCost = 0;

            if (duration >= 7) {
                totalCost += (duration / 7) * model.getPricePerWeek();
                totalCost += (duration % 7) * model.getPricePerDay();
            } else {
                LocalDate currentDate = startDate;

                for (int i = 0; i < duration; i++) {
                    DayOfWeek day = currentDate.getDayOfWeek();
                    totalCost += (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) ? model.getPriceWeekend() : model.getPricePerDay();
                    currentDate = currentDate.plusDays(1);
                }
            }

            long finalSubtotal = totalCost * quantity;
            NumberFormat subtotalFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
            subtotalFormat.setMaximumFractionDigits(0);
            view.subtotalText.setText("Subtotal: " + subtotalFormat.format(finalSubtotal));
        };

        view.backButtonLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                view.dispose();
                new HomeView(model.getConnection(), userID, userName).setVisible(true);
            }
        });

        view.cartButtonHeader.addActionListener(e -> {
            view.dispose();
            CartView cartView = new CartView();
            CartModel cartModel = new CartModel(userID);

            new CartController(cartView, cartModel, userID, userName);
            cartView.setVisible(true);
        });

        view.historyButton.addActionListener(e -> {
            view.dispose();
            HistoryView historyView = new HistoryView();
            HistoryModel historyModel = new HistoryModel(model.getConnection());

            new HistoryController(historyView, historyModel, userID, userName);
            historyView.setVisible(true);
        });

        view.profileButton.addActionListener(e -> {
            view.dispose();
            new ProfileView(model.getConnection(), userID, userName).setVisible(true);
        });

        view.plusBtn.addActionListener(e -> {
            int currentQuantity = Integer.parseInt(view.quantityField.getText());

            if (currentQuantity < model.getAvailableStock()) {
                view.quantityField.setText(String.valueOf(currentQuantity + 1));
                calculateAndSetSubtotal.run();
            }
        });

        view.minusBtn.addActionListener(e -> {
            int currentQuantity = Integer.parseInt(view.quantityField.getText());

            if (currentQuantity > 1) {
                view.quantityField.setText(String.valueOf(currentQuantity - 1));
                calculateAndSetSubtotal.run();
            }
        });

        view.quantityField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                try {
                    int quantity = Integer.parseInt(view.quantityField.getText());

                    if (model.getAvailableStock() == 0) {
                        view.quantityField.setText("0");
                    } else if (quantity > model.getAvailableStock()) {
                        JOptionPane.showMessageDialog(view, "Kuantitas melebihi stok (" + model.getAvailableStock() + ").", "Stok Tidak Cukup", JOptionPane.WARNING_MESSAGE);
                        view.quantityField.setText(String.valueOf(model.getAvailableStock()));
                    } else if (quantity <= 0) {
                        view.quantityField.setText("1");
                    }
                } catch (NumberFormatException ex) {
                    view.quantityField.setText("1");
                }

                calculateAndSetSubtotal.run();
            }
        });

        view.startDatePicker.addDateChangeListener(e -> calculateAndSetSubtotal.run());
        view.endDatePicker.addDateChangeListener(e -> calculateAndSetSubtotal.run());

        view.modernCartButton.addActionListener(e -> {
            LocalDate startDate = view.startDatePicker.getDate();
            LocalDate endDate = view.endDatePicker.getDate();

            if (startDate == null || endDate == null || endDate.isBefore(startDate)) {
                JOptionPane.showMessageDialog(view, "Silakan pilih periode tanggal yang valid.", "Tanggal Tidak Valid", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (model.getAvailableStock() == 0) {
                JOptionPane.showMessageDialog(view, "Stok item ini sedang habis.", "Stok Habis", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int quantity = Integer.parseInt(view.quantityField.getText());
            String subtotalString = view.subtotalText.getText().replaceAll("[^\\d]", "");
            double finalSubtotal;

            try {
                finalSubtotal = Double.parseDouble(subtotalString);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(view, "Subtotal tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            CartModel.CartItem cartItem = new CartModel.CartItem(
                model.getItemID(), model.getItemName(), model.getImagePath(),
                quantity, startDate, endDate, finalSubtotal
            );

            CartModel cartModel = new CartModel(userID);
            cartModel.addItem(cartItem);

            JOptionPane.showMessageDialog(view, "Item berhasil ditambahkan ke keranjang!", "Sukses", JOptionPane.INFORMATION_MESSAGE);

            view.dispose();
            CartView cartView = new CartView();

            new CartController(cartView, cartModel, userID, userName);
            cartView.setVisible(true);
        });

        calculateAndSetSubtotal.run();
    }
}