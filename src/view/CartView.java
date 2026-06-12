package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.plaf.basic.BasicScrollBarUI;

public class CartView extends JFrame {
    public final Color BG_DARK_BLUE = new Color(15, 23, 42);
    public final Color CONTENT_DARK_BLUE = new Color(30, 41, 59);
    public final Color ACCENT_BLUE = new Color(59, 130, 246);
    public final Color CARD_DARK_GRAY = new Color(51, 65, 85);
    public final Color BORDER_DARK_GRAY = new Color(71, 85, 105);
    public final Color TEXT_WHITE = Color.WHITE;
    public final Color TEXT_GRAY = new Color(156, 163, 175);

    public JLabel backButtonLabel;
    public JButton cartButton, historyButton, profileButton;
    public JCheckBox selectAllCheckbox;
    public JButton checkoutButton;
    public JPanel itemsPanel;
    public JLabel totalLabel;

    public CartView() {
        this.setTitle("GearZone - Keranjang Belanja");
        this.setLayout(new BorderLayout());
        this.getContentPane().setBackground(CONTENT_DARK_BLUE);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1480, 1000);
        this.setLocationRelativeTo(null);

        JPanel headerPanel = new JPanel(new BorderLayout(20, 0));
        headerPanel.setBackground(BG_DARK_BLUE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        headerPanel.setPreferredSize(new Dimension(getWidth(), 70));

        ImageIcon backIcon = new ImageIcon("src/img/GearZone.jpg");
        Image backImage = backIcon.getImage().getScaledInstance(100, 50, Image.SCALE_SMOOTH);
        backButtonLabel = new JLabel(new ImageIcon(backImage));
        backButtonLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel titleLabel = new JLabel("Keranjang Saya", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_WHITE);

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

        cartButton.setEnabled(false);

        rightPanel.add(cartButton);
        rightPanel.add(historyButton);
        rightPanel.add(profileButton);

        headerPanel.add(backButtonLabel, BorderLayout.WEST);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(rightPanel, BorderLayout.EAST);
        this.add(headerPanel, BorderLayout.NORTH);

        itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        itemsPanel.setBackground(CONTENT_DARK_BLUE);
        itemsPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JScrollPane scrollPane = new JScrollPane(itemsPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setOpaque(false);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getVerticalScrollBar().setUI(new ModernScrollBarUI(CONTENT_DARK_BLUE));
        scrollPane.getHorizontalScrollBar().setUI(new ModernScrollBarUI(CONTENT_DARK_BLUE));
        this.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(BG_DARK_BLUE);
        bottomPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_DARK_GRAY),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));

        selectAllCheckbox = new JCheckBox("Pilih semua item");
        selectAllCheckbox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        selectAllCheckbox.setOpaque(false);
        selectAllCheckbox.setForeground(TEXT_WHITE);
        selectAllCheckbox.setFocusPainted(false);

        totalLabel = new JLabel("Total: Rp 0", SwingConstants.RIGHT);
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        totalLabel.setForeground(TEXT_WHITE);

        checkoutButton = new JButton("CHECKOUT");
        checkoutButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        checkoutButton.setBackground(ACCENT_BLUE);
        checkoutButton.setForeground(TEXT_WHITE);
        checkoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        checkoutButton.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        checkoutButton.setFocusPainted(false);

        JPanel totalPanel = new JPanel(new BorderLayout(15, 0));
        totalPanel.setOpaque(false);
        totalPanel.add(totalLabel, BorderLayout.CENTER);
        totalPanel.add(checkoutButton, BorderLayout.EAST);

        bottomPanel.add(selectAllCheckbox, BorderLayout.WEST);
        bottomPanel.add(totalPanel, BorderLayout.CENTER);
        this.add(bottomPanel, BorderLayout.SOUTH);
    }

    public JPanel createCartItemWithImage(String name, String id, String price, String duration, String total, String imagePath) {
        JPanel itemPanel = new JPanel(new BorderLayout(15, 0));
        itemPanel.setBackground(CARD_DARK_GRAY);
        itemPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_DARK_GRAY, 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        itemPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        JPanel leftPanel = new JPanel(new BorderLayout(10, 0));
        leftPanel.setOpaque(false);

        JCheckBox selectCheckbox = new JCheckBox();
        selectCheckbox.setOpaque(false);

        JLabel imageLabel = new JLabel();
        imageLabel.setPreferredSize(new Dimension(100, 100));
        imageLabel.setBorder(BorderFactory.createLineBorder(BORDER_DARK_GRAY, 1));
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setOpaque(true);
        imageLabel.setBackground(Color.WHITE);

        ImageIcon icon = new ImageIcon(new ImageIcon(imagePath).getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
        imageLabel.setIcon(icon);

        leftPanel.add(selectCheckbox, BorderLayout.WEST);
        leftPanel.add(imageLabel, BorderLayout.CENTER);

        JPanel infoPanel = new JPanel(new GridLayout(0, 1, 0, 8));
        infoPanel.setOpaque(false);

        JLabel nameLabel = new JLabel(name);
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        nameLabel.setForeground(TEXT_WHITE);

        JLabel idLabel = new JLabel(id);
        idLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        idLabel.setForeground(TEXT_GRAY);

        infoPanel.add(nameLabel);
        infoPanel.add(idLabel);

        JPanel pricePanel = new JPanel(new GridLayout(0, 1, 0, 8));
        pricePanel.setOpaque(false);

        JLabel priceLabel = new JLabel(price, SwingConstants.RIGHT);
        priceLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        priceLabel.setForeground(TEXT_WHITE);

        JLabel durationLabel = new JLabel(duration, SwingConstants.RIGHT);
        durationLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        durationLabel.setForeground(TEXT_GRAY);

        JLabel totalItemLabel = new JLabel(total, SwingConstants.RIGHT);
        totalItemLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        totalItemLabel.setForeground(ACCENT_BLUE);

        pricePanel.add(priceLabel);
        pricePanel.add(durationLabel);
        pricePanel.add(totalItemLabel);

        JButton removeButton = new JButton("Hapus");
        removeButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        removeButton.setForeground(new Color(239, 68, 68)); // Merah
        removeButton.setContentAreaFilled(false);
        removeButton.setBorderPainted(false);
        removeButton.setFocusPainted(false);
        removeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setOpaque(false);
        centerPanel.add(infoPanel, BorderLayout.CENTER);
        centerPanel.add(pricePanel, BorderLayout.EAST);
        centerPanel.add(removeButton, BorderLayout.SOUTH);

        itemPanel.add(leftPanel, BorderLayout.WEST);
        itemPanel.add(centerPanel, BorderLayout.CENTER);

        return itemPanel;
    }

    public JCheckBox getSelectAllCheckbox() {
        return selectAllCheckbox;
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