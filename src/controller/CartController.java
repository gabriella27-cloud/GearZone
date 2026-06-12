package controller;

import model.CartModel;
import model.CheckoutModel;
import model.DatabaseConnector;
import model.HistoryModel;
import view.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CartController {
    private CartView view;
    private CartModel model;
    private boolean isUpdatingCheckboxes = false;
    private String userID;
    private String userName;

    public CartController(CartView view, CartModel model, String userID, String userName) {
        this.view = view;
        this.model = model;
        this.userID = userID;
        this.userName = userName;

        populateCartWithListeners();

        view.backButtonLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                view.dispose();
                Connection conn = DatabaseConnector.getConnection();
                new HomeView(conn, userID, userName).setVisible(true);
            }
        });

        view.historyButton.addActionListener(e -> {
            view.dispose();
            HistoryView historyView = new HistoryView();
            HistoryModel historyModel = new HistoryModel(DatabaseConnector.getConnection());

            new HistoryController(historyView, historyModel, userID, userName);
            historyView.setVisible(true);
        });

        view.profileButton.addActionListener(e -> {
            view.dispose();
            new ProfileView(DatabaseConnector.getConnection(), userID, userName).setVisible(true);
        });

        view.selectAllCheckbox.addItemListener(e -> {
            if (isUpdatingCheckboxes) {
                return;
            }

            boolean isSelected = view.selectAllCheckbox.isSelected();

            for (Component comp : view.itemsPanel.getComponents()) {
                if (comp instanceof JPanel) {
                    JCheckBox itemCheckbox = findComponent((Container) comp, JCheckBox.class, null);

                    if (itemCheckbox != null) {
                        itemCheckbox.setSelected(isSelected);
                    }
                }
            }
        });

        view.checkoutButton.addActionListener(e -> {
            List<CartModel.CartItem> selectedItems = new ArrayList<>();
            double selectedTotal = 0.0;

            for (Component comp : view.itemsPanel.getComponents()) {
                if (comp instanceof JPanel) {
                    JCheckBox itemCheckbox = findComponent((Container) comp, JCheckBox.class, null);
                    if (itemCheckbox != null && itemCheckbox.isSelected()) {
                        JButton removeButton = findComponent((Container) comp, JButton.class, "Hapus");
                        if (removeButton != null) {
                            String uniqueId = removeButton.getActionCommand();

                            for(CartModel.CartItem item : model.getCartItems()){
                                String currentItemUniqueId = item.getItemID() + "|" + item.getStartDate().toString() + "|" + item.getEndDate().toString();

                                if(currentItemUniqueId.equals(uniqueId)){
                                    selectedItems.add(item);
                                    selectedTotal += item.getTotalPrice();
                                    break;
                                }
                            }
                        }
                    }
                }
            }

            if (selectedItems.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Pilih setidaknya satu item untuk di-checkout.", "Tidak ada item terpilih", JOptionPane.WARNING_MESSAGE);
                return;
            }

            view.dispose();
            CheckoutView checkoutView = new CheckoutView();
            CheckoutModel checkoutModel = new CheckoutModel(userID, selectedItems);

            new CheckoutController(checkoutView, checkoutModel, userID, userName, selectedItems, selectedTotal);
            checkoutView.setVisible(true);
        });
    }

    private void populateCartWithListeners() {
        view.itemsPanel.removeAll();
        List<CartModel.CartItem> items = model.getCartItems();

        if (items.isEmpty()) {
            view.itemsPanel.setLayout(new BorderLayout());
            JLabel emptyLabel = new JLabel("Keranjang Anda kosong.", SwingConstants.CENTER);
            emptyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
            emptyLabel.setForeground(Color.GRAY);
            view.itemsPanel.add(emptyLabel, BorderLayout.CENTER);
            view.getSelectAllCheckbox().setEnabled(false);
        } else {
            view.itemsPanel.setLayout(new BoxLayout(view.itemsPanel, BoxLayout.Y_AXIS));
            view.getSelectAllCheckbox().setEnabled(true);

            for (CartModel.CartItem item : items) {
                long days = ChronoUnit.DAYS.between(item.getStartDate(), item.getEndDate());

                if (days == 0) {
                    days = 1;
                }

                String durationInfo = String.format("%d hari dari %s", days, item.getStartDate().format(DateTimeFormatter.ofPattern("dd MMM")));
                String priceInfo = String.format("Qty: %d", item.getQuantity());
                String totalInfo = String.format(new Locale("id", "ID"), "Rp %,.0f", item.getTotalPrice());

                JPanel itemPanel = view.createCartItemWithImage(item.getItemName(), "ID: " + item.getItemID(), priceInfo, durationInfo, totalInfo, item.getImagePath());
                itemPanel.putClientProperty("itemPrice", item.getTotalPrice());

                JCheckBox itemCheckbox = findComponent(itemPanel, JCheckBox.class, null);
                if (itemCheckbox != null) {
                    itemCheckbox.setSelected(true);
                    itemCheckbox.addItemListener(e -> recalculateSelectedTotal());
                }

                JButton removeButton = findComponent(itemPanel, JButton.class, "Hapus");
                if (removeButton != null) {
                    String uniqueId = item.getItemID() + "|" + item.getStartDate().toString() + "|" + item.getEndDate().toString();
                    removeButton.setActionCommand(uniqueId);
                    removeButton.addActionListener(e -> {
                        int confirm = JOptionPane.showConfirmDialog(view, "Anda yakin ingin menghapus item ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);

                        if (confirm == JOptionPane.YES_OPTION) {
                            model.removeItemByUniqueId(e.getActionCommand());
                            populateCartWithListeners();
                        }
                    });
                }
                view.itemsPanel.add(itemPanel);
                view.itemsPanel.add(Box.createRigidArea(new Dimension(0, 15)));
            }
        }

        view.itemsPanel.revalidate();
        view.itemsPanel.repaint();
        recalculateSelectedTotal();
    }

    private void recalculateSelectedTotal() {
        if (isUpdatingCheckboxes) {
            return;
        }

        double selectedTotal = 0.0;
        int selectedCount = 0;
        int totalItems = 0;

        for (Component comp : view.itemsPanel.getComponents()) {
            if (comp instanceof JPanel) {
                totalItems++;
                JCheckBox itemCheckbox = findComponent((Container) comp, JCheckBox.class, null);

                if (itemCheckbox != null && itemCheckbox.isSelected()) {
                    selectedCount++;
                    Double price = (Double) ((JPanel) comp).getClientProperty("itemPrice");

                    if (price != null) {
                        selectedTotal += price;
                    }
                }
            }
        }

        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        currencyFormat.setMaximumFractionDigits(0);
        view.totalLabel.setText("Total: " + currencyFormat.format(selectedTotal));

        isUpdatingCheckboxes = true;
        view.getSelectAllCheckbox().setSelected(totalItems > 0 && selectedCount == totalItems);
        isUpdatingCheckboxes = false;
    }

    private <T extends Component> T findComponent(Container container, Class<T> type, String text) {
        for (Component c : container.getComponents()) {
            if (type.isInstance(c)) {
                if (text == null || (c instanceof JButton && text.equals(((JButton) c).getText()))) {
                    return type.cast(c);
                }
            }
            if (c instanceof Container) {
                T found = findComponent((Container) c, type, text);
                if (found != null) return found;
            }
        }

        return null;
    }
}