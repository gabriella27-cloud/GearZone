package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.plaf.basic.BasicScrollBarUI;

public class HistoryView extends JFrame {
    public JPanel historyItemsPanel;
    public JLabel backButtonLabel;
    public JButton cartButton, historyButton, profileButton;
    public JButton backButton;
    private final Color PANEL_BG = new Color(51, 65, 85);
    private final Color TEXT_WHITE = Color.WHITE;
    private final Color ACCENT_BLUE = new Color(59, 130, 246);

    public HistoryView() {
        this.setTitle("GearZone - Riwayat Transaksi");
        this.setSize(1480, 1000);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(30, 41, 59));
        this.setLayout(new BorderLayout());

        JPanel headerPanel = new JPanel(new BorderLayout(20, 0));
        headerPanel.setBackground(new Color(15, 23, 42));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        headerPanel.setPreferredSize(new Dimension(getWidth(), 70));

        ImageIcon backIcon = new ImageIcon("src/img/GearZone.jpg");
        Image backImage = backIcon.getImage().getScaledInstance(100, 50, Image.SCALE_SMOOTH);

        backButtonLabel = new JLabel(new ImageIcon(backImage));
        backButtonLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel titleLabel = new JLabel("Riwayat Transaksi", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        rightPanel.setOpaque(false);

        cartButton = new JButton("🛒");
        cartButton.setPreferredSize(new Dimension(50, 50));
        cartButton.setFont(new Font("Arial", Font.PLAIN, 20));
        cartButton.setBackground(new Color(71, 85, 105));
        cartButton.setBorder(BorderFactory.createEmptyBorder());
        cartButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cartButton.setFocusPainted(false);
        cartButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if (cartButton.isEnabled()) {
                    cartButton.setBackground(new Color(51, 65, 85));
                }
            }
            public void mouseExited(MouseEvent e) {
                if (cartButton.isEnabled()) {
                    cartButton.setBackground(new Color(71, 85, 105));
                }
            }
        });

        historyButton = new JButton("📜");
        historyButton.setPreferredSize(new Dimension(50, 50));
        historyButton.setFont(new Font("Arial", Font.PLAIN, 20));
        historyButton.setBackground(new Color(71, 85, 105));
        historyButton.setBorder(BorderFactory.createEmptyBorder());
        historyButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        historyButton.setFocusPainted(false);
        historyButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if (historyButton.isEnabled()) {
                    historyButton.setBackground(new Color(51, 65, 85));
                }
            }
            public void mouseExited(MouseEvent e) {
                if (historyButton.isEnabled()) {
                    historyButton.setBackground(new Color(71, 85, 105));
                }
            }
        });

        profileButton = new JButton("👤");
        profileButton.setPreferredSize(new Dimension(50, 50));
        profileButton.setFont(new Font("Arial", Font.PLAIN, 20));
        profileButton.setBackground(new Color(71, 85, 105));
        profileButton.setBorder(BorderFactory.createEmptyBorder());
        profileButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        profileButton.setFocusPainted(false);
        profileButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if (profileButton.isEnabled()) {
                    profileButton.setBackground(new Color(51, 65, 85));
                }
            }
            public void mouseExited(MouseEvent e) {
                if (profileButton.isEnabled()) {
                    profileButton.setBackground(new Color(71, 85, 105));
                }
            }
        });

        historyButton.setEnabled(false);

        rightPanel.add(cartButton);
        rightPanel.add(historyButton);
        rightPanel.add(profileButton);

        headerPanel.add(backButtonLabel, BorderLayout.WEST);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(rightPanel, BorderLayout.EAST);
        this.add(headerPanel, BorderLayout.NORTH);

        historyItemsPanel = new JPanel();
        historyItemsPanel.setLayout(new BoxLayout(historyItemsPanel, BoxLayout.Y_AXIS));
        historyItemsPanel.setBackground(new Color(30, 41, 59));
        historyItemsPanel.setBorder(new EmptyBorder(10, 50, 10, 50));

        JScrollPane scrollPane = new JScrollPane(historyItemsPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setOpaque(false);

        Color scrollBarTrackColor = new Color(30, 41, 59);
        scrollPane.getVerticalScrollBar().setUI(new ModernScrollBarUI(scrollBarTrackColor));
        scrollPane.getHorizontalScrollBar().setUI(new ModernScrollBarUI(scrollBarTrackColor));
        this.add(scrollPane, BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        southPanel.setOpaque(false);
        southPanel.setBorder(new EmptyBorder(10, 0, 20, 0));

        backButton = new JButton("⬅️ Kembali ke Home");
        backButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        backButton.setBackground(ACCENT_BLUE);
        backButton.setForeground(TEXT_WHITE);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setBorder(new EmptyBorder(10, 25, 10, 25));
        southPanel.add(backButton);

        this.add(southPanel, BorderLayout.SOUTH);
    }

    public JPanel createHistoryItemPanel(String invId, LocalDate date, int totalItems, int totalPrice, String invoiceStatus, String returnStatus, int damageFee, int lateFee) {
        JPanel itemPanel = new JPanel(new BorderLayout(30, 0));
        itemPanel.setBackground(PANEL_BG);
        itemPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(71, 85, 105)),
                new EmptyBorder(15, 20, 15, 20)
        ));
        itemPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        JPanel combinedInfoPanel = new JPanel(new GridLayout(2, 4, 20, 8));
        combinedInfoPanel.setOpaque(false);
        combinedInfoPanel.add(createStyledLabel("Invoice ID:", Font.BOLD));
        combinedInfoPanel.add(createStyledLabel(invId, Font.PLAIN));
        combinedInfoPanel.add(createStyledLabel("Total Item:", Font.BOLD));
        combinedInfoPanel.add(createStyledLabel(totalItems + " unit", Font.PLAIN));
        combinedInfoPanel.add(createStyledLabel("Tanggal:", Font.BOLD));
        combinedInfoPanel.add(createStyledLabel(date.format(DateTimeFormatter.ofPattern("dd MMMM uuuu")), Font.PLAIN));

        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        currencyFormat.setMaximumFractionDigits(0);
        combinedInfoPanel.add(createStyledLabel("Total Harga:", Font.BOLD));
        combinedInfoPanel.add(createStyledLabel(currencyFormat.format(totalPrice), Font.PLAIN));

        JPanel mainActionPanel = new JPanel(new BorderLayout(25, 0));
        mainActionPanel.setOpaque(false);

        JPanel finesPanel = new JPanel();
        finesPanel.setOpaque(false);
        finesPanel.setLayout(new BoxLayout(finesPanel, BoxLayout.Y_AXIS));

        if (damageFee > 0 || lateFee > 0) {
            JLabel fineTitle = new JLabel("Rincian Denda:");
            fineTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
            fineTitle.setForeground(Color.WHITE);
            finesPanel.add(fineTitle);
            finesPanel.add(Box.createRigidArea(new Dimension(0, 5)));

            if (damageFee > 0) {
                JLabel damageLabel = new JLabel("Kerusakan: " + currencyFormat.format(damageFee));
                damageLabel.setForeground(Color.ORANGE);
                damageLabel.setFont(new Font("Segoe UI", Font.ITALIC, 13));
                finesPanel.add(damageLabel);
            }
            if (lateFee > 0) {
                JLabel lateLabel = new JLabel("Keterlambatan: " + currencyFormat.format(lateFee));
                lateLabel.setForeground(Color.ORANGE);
                lateLabel.setFont(new Font("Segoe UI", Font.ITALIC, 13));
                finesPanel.add(lateLabel);
            }
        }

        JPanel buttonsPanel = new JPanel(new GridLayout(0, 1, 0, 5));
        buttonsPanel.setOpaque(false);

        JLabel statusLabel = new JLabel(invoiceStatus, SwingConstants.CENTER);
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        statusLabel.setOpaque(true);
        statusLabel.setBorder(new EmptyBorder(5, 15, 5, 15));
        statusLabel.setForeground(TEXT_WHITE);
        statusLabel.setBackground(invoiceStatus.equals("Selesai") ? new Color(34, 197, 94) : new Color(249, 115, 22));
        buttonsPanel.add(statusLabel);

        if (returnStatus.equals("Not Returned")) {
            JButton confirmButton = new CustomColorButton("Konfirmasi Pengembalian");
            confirmButton.setActionCommand(invId);
            confirmButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
            confirmButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            confirmButton.setBackground(new Color(16, 185, 129));
            confirmButton.setForeground(Color.WHITE);
            buttonsPanel.add(confirmButton);
        }

        if (invoiceStatus.equals("Aktif") && (damageFee > 0 || lateFee > 0)) {
            JButton payFineButton = new JButton("Bayar Denda");
            payFineButton.setActionCommand(invId);
            payFineButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
            buttonsPanel.add(payFineButton);
        }

        JButton detailButton = new JButton("Lihat Detail Transaksi");
        detailButton.setActionCommand(invId);
        detailButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        detailButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buttonsPanel.add(detailButton);

        mainActionPanel.add(finesPanel, BorderLayout.CENTER);
        mainActionPanel.add(buttonsPanel, BorderLayout.EAST);

        itemPanel.add(combinedInfoPanel, BorderLayout.WEST);
        itemPanel.add(mainActionPanel, BorderLayout.EAST);

        return itemPanel;
    }

    private JLabel createStyledLabel(String text, int style) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", style, 15));
        label.setForeground(TEXT_WHITE);

        return label;
    }

    private class CustomColorButton extends JButton {
        public CustomColorButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (getModel().isPressed()) {
                g2.setColor(getBackground().darker());
            } else {
                g2.setColor(getBackground());
            }

            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.setColor(getForeground());
            g2.setFont(getFont());
            FontMetrics fm = g2.getFontMetrics();

            int x = (getWidth() - fm.stringWidth(getText())) / 2;
            int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(getText(), x, y);
            g2.dispose();
        }
    }

    static class ModernScrollBarUI extends BasicScrollBarUI {
        private final Color trackColor;
        public ModernScrollBarUI(Color trackColor) {
            this.trackColor = trackColor;
        }

        @Override protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
            g.setColor(trackColor);
            g.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);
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