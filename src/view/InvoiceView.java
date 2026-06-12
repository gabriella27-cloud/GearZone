package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.plaf.basic.BasicScrollBarUI;

public class InvoiceView extends JFrame {
    private final Color BG_DARK_BLUE = new Color(15, 23, 42);
    private final Color CONTENT_DARK_BLUE = new Color(30, 41, 59);
    private final Color ACCENT_BLUE = new Color(59, 130, 246);
    private final Color CARD_DARK_GRAY = new Color(51, 65, 85);
    private final Color BORDER_DARK_GRAY = new Color(71, 85, 105);
    private final Color TEXT_WHITE = Color.WHITE;
    private final Color TEXT_GRAY = new Color(156, 163, 175);
    public JPanel itemsPanel;
    public JLabel totalPriceLabel;
    public JButton backButton;

    public InvoiceView() {
        this.setTitle("GearZone - Detail Transaksi");
        this.setSize(1480, 1000);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        this.getContentPane().setBackground(CONTENT_DARK_BLUE);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(BG_DARK_BLUE);
        headerPanel.setBorder(new EmptyBorder(15, 25, 15, 25));

        JLabel titleLabel = new JLabel("Detail Transaksi", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(TEXT_WHITE);

        headerPanel.add(titleLabel, BorderLayout.CENTER);
        this.add(headerPanel, BorderLayout.NORTH);

        itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        itemsPanel.setOpaque(false);
        itemsPanel.setBorder(new EmptyBorder(20, 50, 20, 50));

        JScrollPane scrollPane = new JScrollPane(itemsPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setOpaque(false);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getVerticalScrollBar().setUI(new ModernScrollBarUI(CONTENT_DARK_BLUE));
        scrollPane.getHorizontalScrollBar().setUI(new ModernScrollBarUI(CONTENT_DARK_BLUE));
        this.add(scrollPane, BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new BorderLayout(0, 15));
        southPanel.setBackground(BG_DARK_BLUE);
        southPanel.setBorder(new EmptyBorder(20, 25, 20, 25));

        totalPriceLabel = new JLabel("Total: Rp 0", SwingConstants.RIGHT);
        totalPriceLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        totalPriceLabel.setForeground(TEXT_WHITE);
        southPanel.add(totalPriceLabel, BorderLayout.NORTH);

        backButton = new JButton("⬅️ Kembali ke Riwayat");
        backButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setBackground(ACCENT_BLUE);
        backButton.setForeground(TEXT_WHITE);
        backButton.setBorder(new EmptyBorder(10, 20, 10, 20));
        southPanel.add(backButton, BorderLayout.CENTER);

        this.add(southPanel, BorderLayout.SOUTH);
    }

    public JPanel createItemPanel(String imagePath, String name, int quantity, String rentalDate, String dueDate, double price) {
        JPanel panel = new JPanel(new BorderLayout(15, 0));
        panel.setBackground(CARD_DARK_GRAY);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_DARK_GRAY),
                new EmptyBorder(15, 15, 15, 15)
        ));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));

        JLabel imageLabel = new JLabel();
        ImageIcon icon = new ImageIcon(new ImageIcon(imagePath).getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH));
        imageLabel.setIcon(icon);
        imageLabel.setPreferredSize(new Dimension(80, 80));
        panel.add(imageLabel, BorderLayout.WEST);

        JPanel infoPanel = new JPanel();
        infoPanel.setOpaque(false);
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));

        JLabel nameLabel = new JLabel(name);
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        nameLabel.setForeground(TEXT_WHITE);

        JLabel dateLabel = new JLabel("Disewa: " + rentalDate + " s/d " + dueDate);
        dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        dateLabel.setForeground(TEXT_GRAY);

        infoPanel.add(nameLabel);
        infoPanel.add(Box.createVerticalStrut(5));
        infoPanel.add(dateLabel);
        panel.add(infoPanel, BorderLayout.CENTER);

        JPanel pricePanel = new JPanel();
        pricePanel.setOpaque(false);
        pricePanel.setLayout(new BoxLayout(pricePanel, BoxLayout.Y_AXIS));

        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        currencyFormat.setMaximumFractionDigits(0);
        JLabel priceLabel = new JLabel(currencyFormat.format(price));
        priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        priceLabel.setForeground(ACCENT_BLUE);
        priceLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JLabel quantityLabel = new JLabel("Jumlah: " + quantity);
        quantityLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        quantityLabel.setForeground(TEXT_GRAY);
        quantityLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);

        pricePanel.add(priceLabel);
        pricePanel.add(Box.createVerticalStrut(5));
        pricePanel.add(quantityLabel);
        panel.add(pricePanel, BorderLayout.EAST);

        return panel;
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