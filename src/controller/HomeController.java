package controller;

import model.CartModel;
import model.HistoryModel;
import model.HomeModel;
import model.ItemModel;
import view.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.awt.*;

public class HomeController implements ActionListener {
    private final HomeView view;
    private final HomeModel model;
    private final String userID;
    private final String userName;
    private String activeCategory = null;

    public HomeController(HomeView view, HomeModel model, String userID, String userName) {
        this.view = view;
        this.model = model;
        this.userID = userID;
        this.userName = userName;

        int points = model.getCustomerPoints(this.userID);
        view.point.setText(String.valueOf(points));

        view.searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                String searchTerm = view.searchField.getText().trim();

                if (searchTerm.equals("🔍Cari produk...")) {
                    return;
                }

                if (searchTerm.isEmpty()) {
                    refreshDefaultView();
                    return;
                }

                try {
                    List<HomeModel.SearchResult> results = model.searchItems(searchTerm);
                    view.popularlbl.setText("Hasil Pencarian untuk: '" + searchTerm + "'");
                    updateProductGrid(view.popularPanel, results);

                    view.lainnyaPanel.setVisible(false);
                    view.kategorilbl.setVisible(false);
                    view.golfbutton.getParent().setVisible(false);

                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(view, "Gagal melakukan pencarian: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
                }
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                String searchTerm = view.searchField.getText().trim();

                if (searchTerm.equals("🔍Cari produk...")) {
                    return;
                }

                if (searchTerm.isEmpty()) {
                    refreshDefaultView();
                    return;
                }

                try {
                    List<HomeModel.SearchResult> results = model.searchItems(searchTerm);
                    view.popularlbl.setText("Hasil Pencarian untuk: '" + searchTerm + "'");
                    updateProductGrid(view.popularPanel, results);

                    view.lainnyaPanel.setVisible(false);
                    view.kategorilbl.setVisible(false);
                    view.golfbutton.getParent().setVisible(false);

                } catch (SQLException exx) {
                    exx.printStackTrace();
                    JOptionPane.showMessageDialog(view, "Gagal melakukan pencarian: " + exx.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
            }
        });
        refreshDefaultView();

        view.cart.addActionListener(this);
        view.historyButton.addActionListener(this);
        view.profile.addActionListener(this);
        view.golfbutton.addActionListener(this);
        view.badmintonbutton.addActionListener(this);
        view.tennisbutton.addActionListener(this);
        view.gymbutton.addActionListener(this);
        view.footballbutton.addActionListener(this);
        view.lainnyabutton.addActionListener(this);
    }

    private void refreshDefaultView() {
        try {
            view.lainnyaPanel.setVisible(true);
            view.kategorilbl.setVisible(true);
            view.golfbutton.getParent().setVisible(true);

            view.popularlbl.setText("🔥Produk Terpopuler");
            List<HomeModel.SearchResult> popularItems = model.getPopularItems();
            updateProductGrid(view.popularPanel, popularItems);

            view.lainnyalbl.setText("Produk Lainnya");
            List<HomeModel.SearchResult> allItems = model.getAllItems();
            updateProductGrid(view.lainnyaPanel, allItems);

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(view, "Gagal memuat produk: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == view.cart) {
            view.dispose();
            CartModel cartModel = new CartModel(this.userID);
            CartView cartView = new CartView();

            new CartController(cartView, cartModel, this.userID, this.userName);
            cartView.setVisible(true);
            return;
        }
        if (source == view.historyButton) {
            view.dispose();
            HistoryView historyView = new HistoryView();
            HistoryModel historyModel = new HistoryModel(model.getConnection());

            new HistoryController(historyView, historyModel, this.userID, this.userName);
            historyView.setVisible(true);
            return;
        }
        if (source == view.profile) {
            view.dispose();
            Connection conn = model.getConnection();

            new ProfileView(conn, this.userID, this.userName).setVisible(true);
            return;
        }

        String clickedCategory = null;
        String displayLabel = null;

        if (source == view.golfbutton) {
            clickedCategory = "Golf"; displayLabel = "⛳ Golf Equipment";
        } else if (source == view.tennisbutton) {
            clickedCategory = "Tennis"; displayLabel = "🥎 Tennis Equipment";
        } else if (source == view.badmintonbutton) {
            clickedCategory = "Badminton"; displayLabel = "🏸 Badminton Equipment";
        } else if (source == view.gymbutton) {
            clickedCategory = "Gym Equipment"; displayLabel = "🏋🏻‍ Gym Equipment";
        } else if (source == view.footballbutton) {
            clickedCategory = "Football"; displayLabel = "🏈 Football Equipment";
        } else if (source == view.lainnyabutton) {
            clickedCategory = "Lainnya"; displayLabel = "🤼 Equipment Lainnya";
        }

        if (clickedCategory != null) {
            try {
                if (clickedCategory.equals(activeCategory)) {
                    refreshDefaultView();
                    activeCategory = null;
                } else {
                    String categoryID = model.getCategoryID(clickedCategory);
                    List<HomeModel.SearchResult> categoryItems = model.getSpecificItems(categoryID);
                    view.popularlbl.setText(displayLabel);
                    updateProductGrid(view.popularPanel, categoryItems);
                    view.lainnyaPanel.setVisible(false);
                    activeCategory = clickedCategory;
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(view, "Gagal memuat produk kategori: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        if (source instanceof JButton) {
            String itemID = e.getActionCommand();
            if (itemID != null && !itemID.isEmpty() && !((JButton)e.getSource()).getText().contains(" ")) {
                view.dispose();
                Connection conn = model.getConnection();
                ItemModel itemModel = new ItemModel(conn, itemID);
                ItemView itemView = new ItemView();

                new ItemController(itemView, itemModel, this.userID, this.userName);
                itemView.setVisible(true);
            }
        }
    }

    private void updateProductGrid(JPanel targetPanel, List<HomeModel.SearchResult> items) {
        Component[] components = targetPanel.getComponents();
        for (Component component : components) {
            if (component instanceof JPanel) {
                targetPanel.remove(component);
            }
        }

        JPanel gridProduk = new JPanel(new GridLayout(0, 4, 15, 15));
        gridProduk.setOpaque(false);

        if (items.isEmpty()) {
            JLabel noResultLabel = new JLabel("Tidak ada produk ditemukan.", SwingConstants.CENTER);
            noResultLabel.setFont(new Font("Arial", Font.ITALIC, 16));
            noResultLabel.setForeground(Color.GRAY);
            gridProduk.setLayout(new BorderLayout());
            gridProduk.add(noResultLabel, BorderLayout.CENTER);
        } else {
            for (HomeModel.SearchResult item : items) {
                JButton cardProduk = new JButton();
                cardProduk.setLayout(new BorderLayout());
                cardProduk.setPreferredSize(new Dimension(200, 250));
                cardProduk.setBackground(new Color(51, 65, 85));
                cardProduk.setBorder(BorderFactory.createLineBorder(new Color(71, 85, 105), 1));
                cardProduk.setCursor(new Cursor(Cursor.HAND_CURSOR));
                cardProduk.setActionCommand(item.id());
                cardProduk.addActionListener(this);

                JPanel panelGambar = new JPanel(new BorderLayout());
                panelGambar.setPreferredSize(new Dimension(0, 150));
                panelGambar.setBackground(Color.WHITE);

                ImageIcon icon = new ImageIcon(item.imagePath());
                Image img = icon.getImage().getScaledInstance(280, 140, Image.SCALE_SMOOTH);
                panelGambar.add(new JLabel(new ImageIcon(img)), BorderLayout.CENTER);
                cardProduk.add(panelGambar, BorderLayout.NORTH);

                JPanel panelInfo = new JPanel();
                panelInfo.setLayout(new BoxLayout(panelInfo, BoxLayout.Y_AXIS));
                panelInfo.setBorder(new EmptyBorder(10, 10, 10, 10));
                panelInfo.setBackground(new Color(51, 65, 85));

                JLabel labelNama = new JLabel(item.name());
                labelNama.setFont(new Font("Arial", Font.PLAIN, 14));
                labelNama.setForeground(Color.WHITE);

                JLabel labelHarga = new JLabel(item.price());
                labelHarga.setFont(new Font("Arial", Font.BOLD, 18));
                labelHarga.setForeground(new Color(59, 130, 246));

                panelInfo.add(labelNama);
                panelInfo.add(Box.createVerticalStrut(5));
                panelInfo.add(labelHarga);

                cardProduk.add(panelInfo, BorderLayout.SOUTH);
                gridProduk.add(cardProduk);
            }
        }

        targetPanel.add(gridProduk);
        targetPanel.revalidate();
        targetPanel.repaint();
    }
}