package controller;

import model.LoginModel;
import model.StaffModel;
import view.LoginView;
import view.StaffView;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumnModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class StaffController {

    private final StaffView view;
    private final StaffModel model;
    private final String staffID;
    private final String staffName;
    private final Map<String, String> categoryMap;
    private List<StaffModel.PendingReturn> currentPendingReturns;
    private List<StaffModel.ItemDetails> allItems;

    public StaffController(StaffView view, StaffModel model, String staffID, String staffName) {
        this.view = view;
        this.model = model;
        this.staffID = staffID;
        this.staffName = staffName;

        view.staffInfoLabel.setText("Login sebagai: " + staffName + " (" + staffID + ")");
        this.categoryMap = model.getItemCategories();

        view.categoryComboBox.removeAllItems();
        for (String categoryName : categoryMap.keySet()) {
            view.categoryComboBox.addItem(categoryName);
        }

        view.updateCategoryComboBox.removeAllItems();
        for (String categoryName : categoryMap.keySet()) {
            view.updateCategoryComboBox.addItem(categoryName);
        }

        loadAllItems();

        view.updateItemTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && view.updateItemTable.getSelectedRow() != -1) {
                int modelRow = view.updateItemTable.convertRowIndexToModel(view.updateItemTable.getSelectedRow());
                StaffModel.ItemDetails selectedItem = allItems.get(modelRow);

                view.selectedItemUpdateLabel.setText("Item: " + selectedItem.name() + " (" + selectedItem.id() + ")");
                view.updateItemNameField.setText(selectedItem.name());
                view.updateItemDescArea.setText(selectedItem.desc());
                view.updatePriceDayField.setText(String.valueOf(selectedItem.priceDay()));
                view.updatePriceWeekField.setText(String.valueOf(selectedItem.priceWeek()));
                view.updatePriceWeekendField.setText(String.valueOf(selectedItem.priceWeekend()));
                view.updateStockField.setText(String.valueOf(selectedItem.stock()));
                view.updateIsPopularCheckBox.setSelected(selectedItem.isPopular());

                for (Map.Entry<String, String> entry : categoryMap.entrySet()) {
                    if (entry.getValue().equals(selectedItem.categoryId())) {
                        view.updateCategoryComboBox.setSelectedItem(entry.getKey());
                        break;
                    }
                }

                view.updateItemButton.setEnabled(true);
            } else if (view.updateItemTable.getSelectedRow() == -1) {
                clearUpdateForm();
            }
        });

        view.updateItemButton.addActionListener(e -> {
            int selectedRow = view.updateItemTable.getSelectedRow();

            if (selectedRow == -1) {
                return;
            }

            try {
                int modelRow = view.updateItemTable.convertRowIndexToModel(selectedRow);
                String itemID = allItems.get(modelRow).id();
                Map<String, Object> itemData = new HashMap<>();

                itemData.put("name", view.updateItemNameField.getText());
                itemData.put("desc", view.updateItemDescArea.getText());
                itemData.put("categoryID", categoryMap.get(view.updateCategoryComboBox.getSelectedItem().toString()));
                itemData.put("isPopular", view.updateIsPopularCheckBox.isSelected());
                itemData.put("priceDay", Integer.parseInt(view.updatePriceDayField.getText()));
                itemData.put("priceWeek", Integer.parseInt(view.updatePriceWeekField.getText()));
                itemData.put("priceWeekend", Integer.parseInt(view.updatePriceWeekendField.getText()));
                itemData.put("stock", Integer.parseInt(view.updateStockField.getText()));

                if (model.updateItem(itemID, itemData)) {
                    JOptionPane.showMessageDialog(view, "Data item berhasil diubah.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                    loadAllItems();
                    clearUpdateForm();
                } else {
                    JOptionPane.showMessageDialog(view, "Gagal mengubah data item.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, "Input tidak valid. Periksa kembali semua data.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        view.deleteItemTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && view.deleteItemTable.getSelectedRow() != -1) {
                int modelRow = view.deleteItemTable.convertRowIndexToModel(view.deleteItemTable.getSelectedRow());
                StaffModel.ItemDetails selectedItem = allItems.get(modelRow);

                view.selectedItemDeleteLabel.setText("Item terpilih: " + selectedItem.name());
                view.deleteItemButton.setEnabled(true);
            } else {
                view.selectedItemDeleteLabel.setText("Pilih item dari tabel untuk dihapus.");
                view.deleteItemButton.setEnabled(false);
            }
        });

        view.deleteItemButton.addActionListener(e -> {
            int selectedRow = view.deleteItemTable.getSelectedRow();

            if (selectedRow == -1) {
                return;
            }

            int modelRow = view.deleteItemTable.convertRowIndexToModel(selectedRow);
            String itemName = allItems.get(modelRow).name();
            String itemID = allItems.get(modelRow).id();
            int response = JOptionPane.showConfirmDialog(view, "Anda yakin ingin menghapus item '" + itemName + "'?\nTindakan ini tidak dapat dibatalkan.", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

            if (response == JOptionPane.YES_OPTION) {
                if (model.deleteItem(itemID)) {
                    JOptionPane.showMessageDialog(view, "Item '" + itemName + "' berhasil dihapus.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                    loadAllItems();

                    view.selectedItemDeleteLabel.setText("Pilih item dari tabel untuk dihapus.");
                    view.deleteItemButton.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(view, "Gagal menghapus item.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        this.currentPendingReturns = model.getPendingReturns();
        String[] columnNamesReturns = {"Invoice ID", "Customer ID", "Tanggal Invoice"};
        DefaultTableModel tableModelReturns = new DefaultTableModel(columnNamesReturns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; }
        };

        for (StaffModel.PendingReturn item : currentPendingReturns) {
            tableModelReturns.addRow(new Object[]{
                    item.invId(), item.custId(), item.invDate()
            });
        }

        view.pendingReturnsTable.setModel(tableModelReturns);

        List<StaffModel.PendingFine> fines = model.getPendingFines();
        String[] columnNamesFines = {"Invoice ID", "Customer ID", "Denda Kerusakan", "Denda Telat", "Aksi"};
        DefaultTableModel tableModelFines = new DefaultTableModel(columnNamesFines, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4;
            }
        };

        for (StaffModel.PendingFine item : fines) {
            tableModelFines.addRow(new Object[]{
                    item.invId(), item.custId(), "Rp " + item.damageFee(), "Rp " + item.lateFee(), "Konfirmasi"
            });
        }

        view.pendingFinesTable.setModel(tableModelFines);

        new ButtonColumn(view.pendingFinesTable, 4, invId -> {
            int response = JOptionPane.showConfirmDialog(view, "Konfirmasi pembayaran denda untuk invoice " + invId + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);

            if (response == JOptionPane.YES_OPTION) {
                if (model.confirmFinePayment(invId)) {
                    JOptionPane.showMessageDialog(view, "Pembayaran denda berhasil dikonfirmasi.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(view, "Gagal mengonfirmasi pembayaran.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        view.saveItemButton.addActionListener(e -> {
            try {
                Map<String, Object> itemData = new HashMap<>();
                itemData.put("name", view.itemNameField.getText());
                itemData.put("desc", view.itemDescArea.getText());
                itemData.put("categoryID", categoryMap.get(view.categoryComboBox.getSelectedItem().toString()));
                itemData.put("isPopular", view.isPopularCheckBox.isSelected());
                itemData.put("priceDay", Integer.parseInt(view.priceDayField.getText()));
                itemData.put("priceWeek", Integer.parseInt(view.priceWeekField.getText()));
                itemData.put("priceWeekend", Integer.parseInt(view.priceWeekendField.getText()));
                itemData.put("stock", Integer.parseInt(view.stockField.getText()));

                if (model.addItem(itemData, this.staffID)) {
                    JOptionPane.showMessageDialog(view, "Item baru berhasil disimpan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                    loadAllItems();
                    view.itemNameField.setText("");
                    view.itemDescArea.setText("");
                    view.priceDayField.setText("");
                    view.priceWeekField.setText("");
                    view.priceWeekendField.setText("");
                    view.stockField.setText("");
                    view.isPopularCheckBox.setSelected(false);
                    if (view.categoryComboBox.getItemCount() > 0) {
                        view.categoryComboBox.setSelectedIndex(0);
                    }
                } else {
                    JOptionPane.showMessageDialog(view, "Gagal menyimpan item.", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, "Input tidak valid.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        view.pendingReturnsTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && view.pendingReturnsTable.getSelectedRow() != -1) {
                int selectedRow = view.pendingReturnsTable.getSelectedRow();
                StaffModel.PendingReturn selectedReturn = currentPendingReturns.get(selectedRow);
                view.selectedInvoiceLabel.setText("Laporan untuk Invoice: " + selectedReturn.invId());

                if (selectedReturn.daysLate() > 0) {
                    view.latenessInfoLabel.setText("Status: Terlambat " + selectedReturn.daysLate() + " hari");
                    view.latenessInfoLabel.setForeground(Color.RED);
                } else {
                    view.latenessInfoLabel.setText("Status: Pengembalian Tepat Waktu");
                    view.latenessInfoLabel.setForeground(new Color(34, 197, 94));
                }

                view.createReportButton.setEnabled(true);
            } else {
                view.selectedInvoiceLabel.setText("Pilih invoice dari tabel");
                view.latenessInfoLabel.setText("Status Pengembalian: -");
                view.latenessInfoLabel.setForeground(Color.GRAY);
                view.createReportButton.setEnabled(false);
            }
        });

        view.createReportButton.addActionListener(e -> {
            int selectedRow = view.pendingReturnsTable.getSelectedRow();

            if (selectedRow == -1) {
                return;
            }

            String invId = view.pendingReturnsTable.getValueAt(selectedRow, 0).toString();
            String detail = view.inspectionDetailArea.getText();

            if (detail.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Detail inspeksi tidak boleh kosong.", "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                int damageFee = Integer.parseInt(view.damageFeeField.getText());
                int lateFee = Integer.parseInt(view.lateFeeField.getText());

                if (model.createInspectionReportAndUpdateInvoice(invId, this.staffID, detail, damageFee, lateFee)) {
                    JOptionPane.showMessageDialog(view, "Laporan berhasil dibuat untuk invoice " + invId, "Sukses", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(view, "Gagal membuat laporan.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(view, "Denda harus berupa angka.", "Input Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        view.logoutButton.addActionListener(e -> {
            view.dispose();
            LoginView loginView = new LoginView();

            new LoginController(loginView, new LoginModel());
            loginView.setVisible(true);
        });
    }

    private void loadAllItems() {
        this.allItems = model.getAllActiveItems();
        String[] columnNames = {"ID", "Nama Item", "Kategori"};

        DefaultTableModel updateModel = new DefaultTableModel(columnNames, 0) {
            @Override public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        DefaultTableModel deleteModel = new DefaultTableModel(columnNames, 0) {
            @Override public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        for (StaffModel.ItemDetails item : allItems) {
            String categoryName = categoryMap.entrySet().stream().filter(entry -> entry.getValue().equals(item.categoryId())).map(Map.Entry::getKey).findFirst().orElse("N/A");
            Object[] rowData = {item.id(), item.name(), categoryName};
            updateModel.addRow(rowData);
            deleteModel.addRow(rowData);
        }

        view.updateItemTable.setModel(updateModel);
        view.deleteItemTable.setModel(deleteModel);
    }

    private void clearUpdateForm() {
        view.selectedItemUpdateLabel.setText("Pilih item dari tabel di sebelah kiri.");
        view.updateItemNameField.setText("");
        view.updateItemDescArea.setText("");
        view.updatePriceDayField.setText("");
        view.updatePriceWeekField.setText("");
        view.updatePriceWeekendField.setText("");
        view.updateStockField.setText("");
        view.updateIsPopularCheckBox.setSelected(false);
        view.updateCategoryComboBox.setSelectedIndex(-1);
        view.updateItemButton.setEnabled(false);
        view.updateItemTable.clearSelection();
    }
}

class ButtonColumn extends AbstractCellEditor implements TableCellRenderer, TableCellEditor, ActionListener {
    private JTable table;
    private JButton renderButton;
    private JButton editButton;
    private String text;
    private Consumer<String> action;
    private int editedRow;

    public ButtonColumn(JTable table, int column, Consumer<String> action) {
        this.table = table;
        this.action = action;

        this.renderButton = new JButton();
        styleButton(renderButton);

        this.editButton = new JButton();
        styleButton(editButton);
        this.editButton.addActionListener(this);

        TableColumnModel columnModel = table.getColumnModel();
        columnModel.getColumn(column).setCellRenderer(this);
        columnModel.getColumn(column).setCellEditor(this);
    }

    private void styleButton(JButton button) {
        button.setBackground(new Color(71, 85, 105));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBorder(new EmptyBorder(2, 8, 2, 8));
        button.setFocusPainted(false);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        renderButton.setText((value == null) ? "" : value.toString());
        return renderButton;
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        this.editedRow = row;
        text = (value == null) ? "" : value.toString();
        editButton.setText(text);
        return editButton;
    }

    @Override
    public Object getCellEditorValue() {
        return text;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        fireEditingStopped();
        String invId = table.getValueAt(this.editedRow, 0).toString();
        action.accept(invId);
    }
}