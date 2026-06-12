package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class StaffView extends JFrame {
    private final Color BG_DARK_BLUE = new Color(15, 23, 42);
    private final Color CONTENT_DARK_BLUE = new Color(30, 41, 59);
    private final Color CARD_DARK_GRAY = new Color(51, 65, 85);
    private final Color BORDER_DARK_GRAY = new Color(71, 85, 105);
    private final Color TEXT_WHITE = Color.WHITE;
    private final Color TEXT_GRAY = new Color(156, 163, 175);
    private final Color ACCENT_BLUE = new Color(59, 130, 246);
    private final Color ACCENT_RED = new Color(220, 38, 38);

    public JTextField itemNameField, priceDayField, priceWeekField, priceWeekendField, stockField;
    public JTextArea itemDescArea;
    public JComboBox<String> categoryComboBox;
    public JCheckBox isPopularCheckBox;
    public JButton saveItemButton;
    public JTable updateItemTable, deleteItemTable;
    public JTextField updateItemNameField, updatePriceDayField, updatePriceWeekField, updatePriceWeekendField, updateStockField;
    public JTextArea updateItemDescArea;
    public JComboBox<String> updateCategoryComboBox;
    public JCheckBox updateIsPopularCheckBox;
    public JButton updateItemButton, deleteItemButton;
    public JLabel selectedItemUpdateLabel, selectedItemDeleteLabel;
    public JTable pendingReturnsTable;
    public JTextArea inspectionDetailArea;
    public JTextField damageFeeField, lateFeeField;
    public JButton createReportButton;
    public JTable pendingFinesTable;
    public JLabel staffInfoLabel;
    public JButton logoutButton;
    public JLabel selectedInvoiceLabel;
    public JLabel latenessInfoLabel;

    public StaffView() {
        this.setTitle("GearZone - Halaman Staff");
        this.setSize(1480, 1000);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(CONTENT_DARK_BLUE);
        this.setLayout(new BorderLayout(10, 10));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(new EmptyBorder(10, 15, 10, 15));

        staffInfoLabel = new JLabel("Memuat info staff...");
        staffInfoLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        staffInfoLabel.setForeground(TEXT_WHITE);

        logoutButton = new JButton("Keluar");
        logoutButton.setBackground(ACCENT_RED);
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutButton.setBorder(new EmptyBorder(8, 18, 8, 18));
        logoutButton.setFocusPainted(false);

        headerPanel.add(staffInfoLabel, BorderLayout.CENTER);
        headerPanel.add(logoutButton, BorderLayout.EAST);
        this.add(headerPanel, BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tabbedPane.setBackground(BG_DARK_BLUE);
        tabbedPane.setForeground(TEXT_GRAY);
        UIManager.put("TabbedPane.selected", CARD_DARK_GRAY);
        UIManager.put("TabbedPane.contentAreaColor", CARD_DARK_GRAY);
        UIManager.put("TabbedPane.focus", BG_DARK_BLUE);
        SwingUtilities.updateComponentTreeUI(tabbedPane);

        tabbedPane.addTab("Tambah Item Baru", createAddItemTab());
        tabbedPane.addTab("Ubah Data Item", createUpdateItemTab());
        tabbedPane.addTab("Hapus Item", createDeleteItemTab());
        tabbedPane.addTab("Konfirmasi Pengembalian & Laporan", createReturnConfirmationTab());
        tabbedPane.addTab("Konfirmasi Pembayaran Denda", createFineConfirmationTab());

        this.add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel createAddItemTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(createStyledLabel("Nama Item:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        itemNameField = createStyledTextField();
        formPanel.add(itemNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(createStyledLabel("Kategori:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        categoryComboBox = new JComboBox<>();
        formPanel.add(categoryComboBox, gbc);

        gbc.gridx = 2;
        gbc.gridy = 1;
        isPopularCheckBox = new JCheckBox("Jadikan Populer");
        isPopularCheckBox.setOpaque(false);
        isPopularCheckBox.setForeground(TEXT_WHITE);
        isPopularCheckBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(isPopularCheckBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.NORTH;
        formPanel.add(createStyledLabel("Deskripsi:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.ipady = 80;
        itemDescArea = new JTextArea();
        itemDescArea.setBackground(CONTENT_DARK_BLUE);
        itemDescArea.setForeground(TEXT_WHITE);
        itemDescArea.setCaretColor(TEXT_WHITE);
        itemDescArea.setLineWrap(true);
        itemDescArea.setWrapStyleWord(true);
        itemDescArea.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER_DARK_GRAY), new EmptyBorder(5, 5, 5, 5)));
        JScrollPane descScrollPane = new JScrollPane(itemDescArea);
        descScrollPane.getVerticalScrollBar().setUI(new ModernScrollBarUI(CONTENT_DARK_BLUE));
        descScrollPane.getHorizontalScrollBar().setUI(new ModernScrollBarUI(CONTENT_DARK_BLUE));
        formPanel.add(descScrollPane, gbc);

        gbc.ipady = 0;
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(createStyledLabel("Harga Harian:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        priceDayField = createStyledTextField();
        formPanel.add(priceDayField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(createStyledLabel("Harga Mingguan:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 4;
        priceWeekField = createStyledTextField();
        formPanel.add(priceWeekField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        formPanel.add(createStyledLabel("Harga Akhir Pekan:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 5;
        priceWeekendField = createStyledTextField();
        formPanel.add(priceWeekendField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        formPanel.add(createStyledLabel("Jumlah Stok:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 6;
        stockField = createStyledTextField();
        formPanel.add(stockField, gbc);
        panel.add(formPanel, BorderLayout.CENTER);

        saveItemButton = new JButton("Simpan Item Baru");
        saveItemButton.setBackground(ACCENT_BLUE);
        saveItemButton.setForeground(Color.WHITE);
        saveItemButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        saveItemButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        saveItemButton.setBorder(new EmptyBorder(8, 18, 8, 18));
        saveItemButton.setFocusPainted(false);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        buttonPanel.add(saveItemButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createUpdateItemTab() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
        leftPanel.setOpaque(false);
        leftPanel.add(createStyledLabel("Pilih Item yang Akan Diubah:"), BorderLayout.NORTH);

        updateItemTable = new JTable();
        updateItemTable.setBackground(CARD_DARK_GRAY);
        updateItemTable.setForeground(TEXT_WHITE);
        updateItemTable.setGridColor(BORDER_DARK_GRAY);
        updateItemTable.setRowHeight(25);
        updateItemTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        updateItemTable.setSelectionBackground(new Color(59, 130, 246));
        updateItemTable.setSelectionForeground(TEXT_WHITE);

        JTableHeader header = updateItemTable.getTableHeader();
        header.setBackground(BG_DARK_BLUE);
        header.setForeground(TEXT_WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBorder(BorderFactory.createLineBorder(BORDER_DARK_GRAY));

        JScrollPane tableScrollPane = new JScrollPane(updateItemTable);
        styleDarkScrollPane(tableScrollPane);
        leftPanel.add(tableScrollPane, BorderLayout.CENTER);
        panel.add(leftPanel, BorderLayout.CENTER);

        JPanel formPanelWrapper = new JPanel(new BorderLayout(10, 10));
        formPanelWrapper.setOpaque(false);
        formPanelWrapper.setBorder(new EmptyBorder(5, 10, 5, 10));

        JPanel titleContainer = new JPanel();
        titleContainer.setOpaque(false);
        titleContainer.setLayout(new BoxLayout(titleContainer, BoxLayout.Y_AXIS));

        JLabel formTitle = new JLabel("Detail Item");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        formTitle.setForeground(TEXT_WHITE);
        formTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        selectedItemUpdateLabel = createStyledLabel("Pilih item dari tabel di sebelah kiri.");
        selectedItemUpdateLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        selectedItemUpdateLabel.setForeground(TEXT_GRAY);
        selectedItemUpdateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        titleContainer.add(formTitle);
        titleContainer.add(Box.createRigidArea(new Dimension(0, 5)));
        titleContainer.add(selectedItemUpdateLabel);
        titleContainer.setBorder(new EmptyBorder(0,0,10,0));

        formPanelWrapper.add(titleContainer, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        formPanel.add(createStyledLabel("Nama Item:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        updateItemNameField = createStyledTextField();
        formPanel.add(updateItemNameField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        formPanel.add(createStyledLabel("Kategori:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        updateCategoryComboBox = new JComboBox<>();
        updateCategoryComboBox.setEnabled(false);
        formPanel.add(updateCategoryComboBox, gbc);

        gbc.gridy++;
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        updateIsPopularCheckBox = new JCheckBox("Jadikan Populer");
        updateIsPopularCheckBox.setOpaque(false);
        updateIsPopularCheckBox.setForeground(TEXT_WHITE);
        formPanel.add(updateIsPopularCheckBox, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.NORTH;
        formPanel.add(createStyledLabel("Deskripsi:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.ipady = 120;
        updateItemDescArea = new JTextArea();
        updateItemDescArea.setBackground(CONTENT_DARK_BLUE);
        updateItemDescArea.setForeground(TEXT_WHITE);
        updateItemDescArea.setCaretColor(TEXT_WHITE);
        updateItemDescArea.setLineWrap(true);
        updateItemDescArea.setWrapStyleWord(true);
        updateItemDescArea.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER_DARK_GRAY), new EmptyBorder(5, 5, 5, 5)));
        JScrollPane descScrollPane = new JScrollPane(updateItemDescArea);
        styleDarkScrollPane(descScrollPane);
        formPanel.add(descScrollPane, gbc);

        gbc.ipady = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        formPanel.add(createStyledLabel("Harga Harian:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        updatePriceDayField = createStyledTextField();
        formPanel.add(updatePriceDayField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        formPanel.add(createStyledLabel("Harga Mingguan:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        updatePriceWeekField = createStyledTextField();
        formPanel.add(updatePriceWeekField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        formPanel.add(createStyledLabel("Harga Akhir Pekan:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        updatePriceWeekendField = createStyledTextField();
        formPanel.add(updatePriceWeekendField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.weightx = 0.0;
        formPanel.add(createStyledLabel("Jumlah Stok:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        updateStockField = createStyledTextField();
        formPanel.add(updateStockField, gbc);

        formPanelWrapper.add(formPanel, BorderLayout.CENTER);

        updateItemButton = new JButton("Simpan Perubahan");
        updateItemButton.setBackground(ACCENT_BLUE);
        updateItemButton.setForeground(Color.WHITE);
        updateItemButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        updateItemButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        updateItemButton.setBorder(new EmptyBorder(8, 18, 8, 18));
        updateItemButton.setFocusPainted(false);
        updateItemButton.setEnabled(false);

        JPanel buttonPanelWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanelWrapper.setOpaque(false);
        buttonPanelWrapper.add(updateItemButton);
        formPanelWrapper.add(buttonPanelWrapper, BorderLayout.SOUTH);
        formPanelWrapper.setPreferredSize(new Dimension(550, 0));
        panel.add(formPanelWrapper, BorderLayout.EAST);

        return panel;
    }

    private JPanel createDeleteItemTab() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel contentPanel = new JPanel(new BorderLayout(10,10));
        contentPanel.setOpaque(false);

        deleteItemTable = new JTable();
        deleteItemTable.setBackground(CARD_DARK_GRAY);
        deleteItemTable.setForeground(TEXT_WHITE);
        deleteItemTable.setGridColor(BORDER_DARK_GRAY);
        deleteItemTable.setRowHeight(25);
        deleteItemTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        deleteItemTable.setSelectionBackground(new Color(59, 130, 246));
        deleteItemTable.setSelectionForeground(TEXT_WHITE);

        JTableHeader header = deleteItemTable.getTableHeader();
        header.setBackground(BG_DARK_BLUE);
        header.setForeground(TEXT_WHITE); header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBorder(BorderFactory.createLineBorder(BORDER_DARK_GRAY));

        JScrollPane tableScrollPane = new JScrollPane(deleteItemTable);
        styleDarkScrollPane(tableScrollPane);
        contentPanel.add(tableScrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);

        selectedItemDeleteLabel = new JLabel("Pilih item dari tabel untuk dihapus.");
        selectedItemDeleteLabel.setForeground(TEXT_GRAY);
        selectedItemDeleteLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));

        deleteItemButton = new JButton("Hapus Item Terpilih");
        deleteItemButton.setBackground(ACCENT_RED);
        deleteItemButton.setForeground(Color.WHITE);
        deleteItemButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        deleteItemButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        deleteItemButton.setBorder(new EmptyBorder(8, 18, 8, 18));
        deleteItemButton.setFocusPainted(false);
        deleteItemButton.setEnabled(false);

        bottomPanel.add(selectedItemDeleteLabel);
        bottomPanel.add(deleteItemButton);
        contentPanel.add(bottomPanel, BorderLayout.SOUTH);
        panel.add(contentPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createReturnConfirmationTab() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setOpaque(false); panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        pendingReturnsTable = new JTable();
        pendingReturnsTable.setBackground(CARD_DARK_GRAY);
        pendingReturnsTable.setForeground(TEXT_WHITE);
        pendingReturnsTable.setGridColor(BORDER_DARK_GRAY);
        pendingReturnsTable.setRowHeight(25);
        pendingReturnsTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        pendingReturnsTable.setSelectionBackground(new Color(59, 130, 246));
        pendingReturnsTable.setSelectionForeground(TEXT_WHITE);

        JTableHeader headerReturns = pendingReturnsTable.getTableHeader();
        headerReturns.setBackground(BG_DARK_BLUE);
        headerReturns.setForeground(TEXT_WHITE);
        headerReturns.setFont(new Font("Segoe UI", Font.BOLD, 14));
        headerReturns.setBorder(BorderFactory.createLineBorder(BORDER_DARK_GRAY));

        JScrollPane tableScrollPane = new JScrollPane(pendingReturnsTable);
        styleDarkScrollPane(tableScrollPane);
        panel.add(tableScrollPane, BorderLayout.CENTER);

        JPanel reportPanel = new JPanel(new BorderLayout(10, 10));
        reportPanel.setBackground(CARD_DARK_GRAY);
        reportPanel.setBorder(BorderFactory.createLineBorder(BORDER_DARK_GRAY));

        JLabel reportTitleLabel = new JLabel("Buat Laporan Inspeksi", SwingConstants.CENTER);
        reportTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        reportTitleLabel.setForeground(TEXT_WHITE);
        reportTitleLabel.setBorder(new EmptyBorder(10, 10, 10, 10));
        reportPanel.add(reportTitleLabel, BorderLayout.NORTH);

        JPanel formContainer = new JPanel(new BorderLayout(5, 10));
        formContainer.setOpaque(false); formContainer.setBorder(new EmptyBorder(5, 10, 5, 10));

        JPanel topInfoPanel = new JPanel();
        topInfoPanel.setOpaque(false); topInfoPanel.setLayout(new BoxLayout(topInfoPanel, BoxLayout.Y_AXIS));

        selectedInvoiceLabel = new JLabel("Pilih invoice dari tabel untuk membuat laporan");
        selectedInvoiceLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        selectedInvoiceLabel.setForeground(TEXT_WHITE);

        latenessInfoLabel = new JLabel("Status Pengembalian: -"); latenessInfoLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        latenessInfoLabel.setForeground(TEXT_GRAY);

        topInfoPanel.add(selectedInvoiceLabel);
        topInfoPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        topInfoPanel.add(latenessInfoLabel);
        formContainer.add(topInfoPanel, BorderLayout.NORTH);

        JPanel reportForm = new JPanel(new GridBagLayout());
        reportForm.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.NORTH; reportForm.add(createStyledLabel("Detail Inspeksi:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.ipady = 80;
        inspectionDetailArea = new JTextArea();
        inspectionDetailArea.setBackground(CONTENT_DARK_BLUE);
        inspectionDetailArea.setForeground(TEXT_WHITE);
        inspectionDetailArea.setCaretColor(TEXT_WHITE);
        inspectionDetailArea.setLineWrap(true);
        inspectionDetailArea.setWrapStyleWord(true);
        inspectionDetailArea.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER_DARK_GRAY), new EmptyBorder(5, 5, 5, 5)));
        JScrollPane detailScrollPane = new JScrollPane(inspectionDetailArea);
        styleDarkScrollPane(detailScrollPane);
        reportForm.add(detailScrollPane, gbc);

        gbc.ipady = 0;
        gbc.gridx = 0;
        gbc.gridy = 1;
        reportForm.add(createStyledLabel("Denda Kerusakan (Rp):"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        damageFeeField = createStyledTextField();
        damageFeeField.setText("0");
        reportForm.add(damageFeeField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        reportForm.add(createStyledLabel("Denda Keterlambatan (Rp):"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        lateFeeField = createStyledTextField();
        lateFeeField.setText("0"); reportForm.add(lateFeeField, gbc);
        formContainer.add(reportForm, BorderLayout.CENTER); reportPanel.add(formContainer, BorderLayout.CENTER);

        createReportButton = new JButton("Buat Laporan & Kirim Denda");
        createReportButton.setBackground(ACCENT_BLUE);
        createReportButton.setForeground(Color.WHITE);
        createReportButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        createReportButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        createReportButton.setBorder(new EmptyBorder(8, 18, 8, 18));
        createReportButton.setFocusPainted(false);
        createReportButton.setEnabled(false);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        buttonPanel.add(createReportButton);
        reportPanel.add(buttonPanel, BorderLayout.SOUTH);
        reportPanel.setPreferredSize(new Dimension(550, 0));
        panel.add(reportPanel, BorderLayout.EAST);

        return panel;
    }

    private JPanel createFineConfirmationTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setOpaque(false); panel.setBorder(new EmptyBorder(15, 15, 15, 15));
        JLabel infoLabel = new JLabel("Daftar invoice dengan pembayaran denda yang perlu dikonfirmasi.", SwingConstants.CENTER);
        infoLabel.setForeground(TEXT_WHITE);
        panel.add(infoLabel, BorderLayout.NORTH);

        pendingFinesTable = new JTable(); pendingFinesTable.setBackground(CARD_DARK_GRAY);
        pendingFinesTable.setForeground(TEXT_WHITE);
        pendingFinesTable.setGridColor(BORDER_DARK_GRAY);
        pendingFinesTable.setRowHeight(25);
        pendingFinesTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        pendingFinesTable.setSelectionBackground(new Color(59, 130, 246));
        pendingFinesTable.setSelectionForeground(TEXT_WHITE);

        JTableHeader headerFines = pendingFinesTable.getTableHeader();
        headerFines.setBackground(BG_DARK_BLUE);
        headerFines.setForeground(TEXT_WHITE);
        headerFines.setFont(new Font("Segoe UI", Font.BOLD, 14));
        headerFines.setBorder(BorderFactory.createLineBorder(BORDER_DARK_GRAY));

        JScrollPane tableScrollPane = new JScrollPane(pendingFinesTable);
        styleDarkScrollPane(tableScrollPane); panel.add(tableScrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void styleDarkScrollPane(JScrollPane scrollPane) {
        scrollPane.getViewport().setBackground(CARD_DARK_GRAY);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_DARK_GRAY));
        scrollPane.getVerticalScrollBar().setUI(new ModernScrollBarUI(CARD_DARK_GRAY));
        scrollPane.getHorizontalScrollBar().setUI(new ModernScrollBarUI(CARD_DARK_GRAY));
    }

    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(TEXT_WHITE);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        return label;
    }

    private JTextField createStyledTextField() {
        JTextField textField = new JTextField(20);
        textField.setBackground(CONTENT_DARK_BLUE);
        textField.setForeground(TEXT_WHITE);
        textField.setCaretColor(TEXT_WHITE);
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_DARK_GRAY),
            new EmptyBorder(5, 5, 5, 5)
        ));

        return textField;
    }

    static class ModernScrollBarUI extends BasicScrollBarUI {
        private final Color trackColor;

        public ModernScrollBarUI(Color trackColor) {
            this.trackColor = trackColor;
        }

        @Override protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
            g.setColor(trackColor); g.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);
        }

        @Override protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
            Graphics2D g2 = (Graphics2D)g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(isThumbRollover() ? new Color(160, 160, 160) : new Color(190, 190, 190));
            g2.fillRoundRect(thumbBounds.x, thumbBounds.y, thumbBounds.width, thumbBounds.height, 10, 10);
            g2.dispose();
        }

        @Override protected JButton createDecreaseButton(int o) {
            JButton b = new JButton();
            b.setPreferredSize(new Dimension(0, 0));
            return b;
        }

        @Override protected JButton createIncreaseButton(int o) {
            JButton b = new JButton();
            b.setPreferredSize(new Dimension(0, 0));
            return b;
        }
    }
}