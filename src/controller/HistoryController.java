package controller;

import model.CartModel;
import model.HistoryModel;
import model.InvoiceModel;
import view.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class HistoryController {
    private final HistoryView view;
    private final HistoryModel model;
    private final String userID;
    private final String userName;

    public HistoryController(HistoryView view, HistoryModel model, String userID, String userName) {
        this.view = view;
        this.model = model;
        this.userID = userID;
        this.userName = userName;

        loadHistoryData();
        view.backButtonLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                view.dispose();
                new HomeView(model.getConnection(), userID, userName).setVisible(true);
            }
        });

        view.backButton.addActionListener(e -> {
            view.dispose();
            new HomeView(model.getConnection(), userID, userName).setVisible(true);
        });

        view.cartButton.addActionListener(e -> {
            view.dispose();
            CartView cartView = new CartView();
            CartModel cartModel = new CartModel(userID);

            new CartController(cartView, cartModel, userID, userName);
            cartView.setVisible(true);
        });
        view.profileButton.addActionListener(e -> {
            view.dispose();
            new ProfileView(model.getConnection(), userID, userName).setVisible(true);
        });
    }

    private void loadHistoryData() {
        List<HistoryModel.InvoiceSummary> invoices = model.getInvoicesForUser(userID);
        view.historyItemsPanel.removeAll();

        if (invoices.isEmpty()) {
            JLabel emptyLabel = new JLabel("Anda belum memiliki riwayat transaksi.", SwingConstants.CENTER);
            emptyLabel.setFont(new Font("Segoe UI", Font.ITALIC, 20));
            emptyLabel.setForeground(Color.LIGHT_GRAY);

            view.historyItemsPanel.setLayout(new BorderLayout());
            view.historyItemsPanel.add(emptyLabel, BorderLayout.CENTER);
        } else {
            for (HistoryModel.InvoiceSummary invoice : invoices) {
                JPanel itemPanel = view.createHistoryItemPanel(
                    invoice.id(), invoice.date(), invoice.totalItems(), invoice.totalPrice(),
                    invoice.invoiceStatus(), invoice.returnStatus(), invoice.damageFee(), invoice.lateFee()
                );
                findAndAddActionListeners(itemPanel);

                view.historyItemsPanel.add(itemPanel);
                view.historyItemsPanel.add(Box.createRigidArea(new Dimension(0, 15)));
            }

        }

        view.historyItemsPanel.revalidate();
        view.historyItemsPanel.repaint();
    }

    private void findAndAddActionListeners(Container container) {
        for (Component comp : container.getComponents()) {
            if (comp instanceof JButton) {
                JButton button = (JButton) comp;
                if (button.getText().equals("Lihat Detail Transaksi")) {
                    button.addActionListener(e -> {
                        view.dispose();
                        InvoiceView invoiceView = new InvoiceView();
                        InvoiceModel invoiceModel = new InvoiceModel(e.getActionCommand());

                        new InvoiceController(invoiceView, invoiceModel,e.getActionCommand(), userID, userName, model.getConnection());
                    });
                } else if (button.getText().contains("Konfirmasi Pengembalian")) {
                    button.addActionListener(e -> {
                        int response = JOptionPane.showConfirmDialog(view, "Apakah Anda yakin semua item untuk invoice " + e.getActionCommand() + " sudah dikembalikan?", "Konfirmasi Pengembalian", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

                        if (response == JOptionPane.YES_OPTION) {
                            boolean success = model.confirmReturn(e.getActionCommand());
                            if (success) {
                                JOptionPane.showMessageDialog(view, "Pengembalian berhasil dikonfirmasi!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                                loadHistoryData();
                            } else {
                                JOptionPane.showMessageDialog(view, "Gagal mengupdate status pengembalian.", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    });
                } else if (button.getText().contains("Bayar Denda")) {
                    button.addActionListener(e -> {
                        int response = JOptionPane.showConfirmDialog(view, "Anda akan melanjutkan ke pembayaran denda.\nSetelah ini, status akan menunggu konfirmasi dari staff.\n\nLanjutkan?", "Konfirmasi Pembayaran Denda", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

                        if (response == JOptionPane.YES_OPTION) {
                            boolean success = model.initiateFinePayment(e.getActionCommand());

                            if (success) {
                                JOptionPane.showMessageDialog(view, "Permintaan pembayaran denda telah dikirim.\nMohon tunggu konfirmasi dari staff.", "Informasi", JOptionPane.INFORMATION_MESSAGE);
                                loadHistoryData();
                            } else {
                                JOptionPane.showMessageDialog(view, "Gagal memproses permintaan pembayaran denda.", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    });
                }
            } else if (comp instanceof Container) {
                findAndAddActionListeners((Container) comp);
            }
        }
    }
}