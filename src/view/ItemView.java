package view;

import com.github.lgooddatepicker.components.DatePicker;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.time.LocalDate;
import javax.swing.plaf.basic.BasicScrollBarUI;

public class ItemView extends JFrame {
    private static final Color BG_DARK_BLUE = new Color(15, 23, 42);
    private static final Color CONTENT_DARK_BLUE = new Color(30, 41, 59);
    private static final Color CARD_DARK_GRAY = new Color(51, 65, 85);
    private static final Color BORDER_DARK_GRAY = new Color(71, 85, 105);
    private static final Color TEXT_WHITE = Color.WHITE;
    private static final Color TEXT_GRAY = new Color(156, 163, 175);
    private static final Color ACCENT_BLUE = new Color(59, 130, 246);
    public JLabel backButtonLabel;
    public JButton cartButtonHeader, historyButton, profileButton;
    public JLabel imageLabel;
    public JLabel productName;
    public JLabel productCategory;
    public JLabel dailyPrice, weeklyPrice, weekendPrice;
    public JTextArea descText;
    public JLabel stockLabel;
    public DatePicker startDatePicker, endDatePicker;
    public JTextField quantityField;
    public JButton minusBtn, plusBtn;
    public ModernButton modernCartButton;
    public JLabel subtotalText;

    public ItemView() {
        this.setTitle("GearZone - Halaman Item");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1480, 1000);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());

        JPanel backgroundPanel = new JPanel(new BorderLayout());
        backgroundPanel.setBackground(CONTENT_DARK_BLUE);
        this.add(backgroundPanel, BorderLayout.CENTER);

        JPanel headerPanel = new JPanel(new BorderLayout(20, 0));
        headerPanel.setBackground(BG_DARK_BLUE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        headerPanel.setPreferredSize(new Dimension(getWidth(), 70));

        ImageIcon backIcon = new ImageIcon("src/img/GearZone.jpg");
        Image backImage = backIcon.getImage().getScaledInstance(100, 50, Image.SCALE_SMOOTH);
        backButtonLabel = new JLabel(new ImageIcon(backImage));
        backButtonLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel titleLabel = new JLabel("Detail Produk", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_WHITE);

        JPanel rightPanelHeader = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        rightPanelHeader.setOpaque(false);

        cartButtonHeader = new JButton("🛒");
        cartButtonHeader.setPreferredSize(new Dimension(50, 50));
        cartButtonHeader.setFont(new Font("Arial", Font.PLAIN, 20));
        cartButtonHeader.setForeground(TEXT_WHITE);
        cartButtonHeader.setContentAreaFilled(false);
        cartButtonHeader.setBorder(BorderFactory.createEmptyBorder());
        cartButtonHeader.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cartButtonHeader.setFocusPainted(false);

        historyButton = new JButton("📜");
        historyButton.setPreferredSize(new Dimension(50, 50));
        historyButton.setFont(new Font("Arial", Font.PLAIN, 20));
        historyButton.setForeground(TEXT_WHITE);
        historyButton.setContentAreaFilled(false);
        historyButton.setBorder(BorderFactory.createEmptyBorder());
        historyButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        historyButton.setFocusPainted(false);

        profileButton = new JButton("👤");
        profileButton.setPreferredSize(new Dimension(50, 50));
        profileButton.setFont(new Font("Arial", Font.PLAIN, 20));
        profileButton.setForeground(TEXT_WHITE);
        profileButton.setContentAreaFilled(false);
        profileButton.setBorder(BorderFactory.createEmptyBorder());
        profileButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        profileButton.setFocusPainted(false);

        rightPanelHeader.add(cartButtonHeader);
        rightPanelHeader.add(historyButton);
        rightPanelHeader.add(profileButton);

        headerPanel.add(backButtonLabel, BorderLayout.WEST);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(rightPanelHeader, BorderLayout.EAST);
        backgroundPanel.add(headerPanel, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setOpaque(false);

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setOpaque(false);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getVerticalScrollBar().setUI(new ModernScrollBarUI(CONTENT_DARK_BLUE));
        scrollPane.getHorizontalScrollBar().setUI(new ModernScrollBarUI(CONTENT_DARK_BLUE));
        backgroundPanel.add(scrollPane, BorderLayout.CENTER);

        GridBagConstraints leftConstraints = new GridBagConstraints();
        leftConstraints.gridx = 0;
        leftConstraints.gridy = 0;
        leftConstraints.weightx = 0.7;
        leftConstraints.weighty = 1.0;
        leftConstraints.fill = GridBagConstraints.BOTH;
        leftConstraints.insets = new Insets(20, 30, 20, 15);

        RoundedPanel leftPanel = new RoundedPanel(20, CARD_DARK_GRAY);
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.add(leftPanel, leftConstraints);

        JPanel topLeftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        topLeftPanel.setOpaque(false);
        leftPanel.add(topLeftPanel);

        imageLabel = new JLabel();
        imageLabel.setOpaque(true);
        imageLabel.setBackground(Color.WHITE);
        imageLabel.setPreferredSize(new Dimension(404, 204));
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        topLeftPanel.add(imageLabel);

        JPanel productNamePanel = new JPanel();
        productNamePanel.setLayout(new BoxLayout(productNamePanel, BoxLayout.Y_AXIS));
        productNamePanel.setOpaque(false);
        topLeftPanel.add(productNamePanel);

        productName = new JLabel("Memuat...");
        productName.setFont(new Font("SansSerif", Font.BOLD, 30));
        productName.setForeground(TEXT_WHITE);
        productNamePanel.add(productName);

        productCategory = new JLabel("...");
        productCategory.setFont(new Font("SansSerif", Font.ITALIC, 14));
        productCategory.setForeground(TEXT_GRAY);
        productNamePanel.add(productCategory);
        productNamePanel.add(Box.createRigidArea(new Dimension(0, 10)));

        JPanel pricePanel = new JPanel();
        pricePanel.setLayout(new BoxLayout(pricePanel, BoxLayout.Y_AXIS));
        pricePanel.setOpaque(false);
        pricePanel.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        pricePanel.setBackground(CONTENT_DARK_BLUE);

        dailyPrice = new JLabel("Rp... (Harian)");
        dailyPrice.setFont(new Font("SansSerif", Font.BOLD, 13));
        dailyPrice.setForeground(ACCENT_BLUE);

        weeklyPrice = new JLabel("Rp... (Mingguan)");
        weeklyPrice.setFont(new Font("SansSerif", Font.BOLD, 13));
        weeklyPrice.setForeground(ACCENT_BLUE);

        weekendPrice = new JLabel("Rp... (Akhir Pekan)");
        weekendPrice.setFont(new Font("SansSerif", Font.BOLD, 13));
        weekendPrice.setForeground(ACCENT_BLUE);

        pricePanel.add(dailyPrice);
        pricePanel.add(weeklyPrice);
        pricePanel.add(weekendPrice);
        productNamePanel.add(pricePanel);

        leftPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        JPanel bottomLeftPanel = new JPanel(new BorderLayout());
        bottomLeftPanel.setOpaque(false);
        leftPanel.add(bottomLeftPanel);

        JLabel descTitle = new JLabel("Deskripsi Produk");
        descTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        descTitle.setForeground(TEXT_WHITE);
        descTitle.setBorder(new EmptyBorder(0, 0, 10, 0));
        bottomLeftPanel.add(descTitle, BorderLayout.NORTH);

        descText = new JTextArea("Memuat deskripsi...");
        descText.setLineWrap(true);
        descText.setWrapStyleWord(true);
        descText.setEditable(false);
        descText.setBackground(CONTENT_DARK_BLUE);
        descText.setForeground(TEXT_GRAY);
        descText.setBorder(new EmptyBorder(15, 15, 15, 15));

        JScrollPane descScrollPane = new JScrollPane(descText);
        descScrollPane.setBorder(null);
        descScrollPane.getVerticalScrollBar().setUI(new ModernScrollBarUI(CONTENT_DARK_BLUE));
        descScrollPane.getHorizontalScrollBar().setUI(new ModernScrollBarUI(CONTENT_DARK_BLUE));
        bottomLeftPanel.add(descScrollPane, BorderLayout.CENTER);

        GridBagConstraints rightConstraints = new GridBagConstraints();
        rightConstraints.gridx = 1;
        rightConstraints.gridy = 0;
        rightConstraints.weightx = 0.3;
        rightConstraints.weighty = 1.0;
        rightConstraints.anchor = GridBagConstraints.NORTH;
        rightConstraints.insets = new Insets(20, 15, 20, 30);

        RoundedPanel rightPanel = new RoundedPanel(20, CARD_DARK_GRAY);
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.add(rightPanel, rightConstraints);

        JLabel orderInfoLabel = new JLabel("Informasi Pesanan");
        orderInfoLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        orderInfoLabel.setForeground(TEXT_WHITE);
        orderInfoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        rightPanel.add(orderInfoLabel);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        JLabel startDateLabel = new JLabel("Tanggal Mulai");
        startDateLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        startDateLabel.setForeground(TEXT_GRAY);
        startDateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        rightPanel.add(startDateLabel);

        startDatePicker = new DatePicker();
        startDatePicker.getSettings().setDateRangeLimits(LocalDate.now(), null);
        startDatePicker.setAlignmentX(Component.CENTER_ALIGNMENT);
        startDatePicker.setMaximumSize(startDatePicker.getPreferredSize());
        rightPanel.add(startDatePicker);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        JLabel endDateLabel = new JLabel("Tanggal Selesai");
        endDateLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        endDateLabel.setForeground(TEXT_GRAY);
        endDateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        rightPanel.add(endDateLabel);

        endDatePicker = new DatePicker();
        endDatePicker.getSettings().setDateRangeLimits(LocalDate.now(), null);
        endDatePicker.setAlignmentX(Component.CENTER_ALIGNMENT);
        endDatePicker.setMaximumSize(endDatePicker.getPreferredSize());
        rightPanel.add(endDatePicker);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        stockLabel = new JLabel("Stok tersisa: ...");
        stockLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        stockLabel.setForeground(TEXT_WHITE);
        stockLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        rightPanel.add(stockLabel);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        JPanel quantityPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        quantityPanel.setOpaque(false);

        minusBtn = new JButton("-");
        minusBtn.setFont(new Font("SansSerif", Font.BOLD, 16));

        quantityField = new JTextField("1", 3);
        quantityField.setHorizontalAlignment(JTextField.CENTER);

        plusBtn = new JButton("+");
        plusBtn.setFont(new Font("SansSerif", Font.BOLD, 16));

        quantityPanel.add(minusBtn);
        quantityPanel.add(quantityField);
        quantityPanel.add(plusBtn);
        rightPanel.add(quantityPanel);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel subtotalPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        subtotalPanel.setOpaque(false);
        subtotalPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        subtotalText = new JLabel("Subtotal: -");
        subtotalText.setFont(new Font("SansSerif", Font.BOLD, 16));
        subtotalText.setForeground(ACCENT_BLUE);

        subtotalPanel.add(subtotalText);
        rightPanel.add(subtotalPanel);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel panelCart = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelCart.setOpaque(false);

        modernCartButton = new ModernButton("➕ Tambah ke Keranjang", new Color(13, 110, 253), new Color(0, 105, 217), new Color(0, 105, 217), new Color(0, 84, 173));
        modernCartButton.setPreferredSize(new Dimension(220, 45));

        panelCart.add(modernCartButton);
        rightPanel.add(panelCart);
    }

    public class RoundedPanel extends JPanel {
        private int cornerRadius;
        private Color backgroundColor;

        public RoundedPanel(int radius, Color bgColor) {
            this.cornerRadius = radius; this.backgroundColor = bgColor; setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(backgroundColor);
            g2d.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius));
            g2d.dispose();
        }
    }

    public class ModernButton extends JButton {
        private Color startColor, endColor, hoverStart, hoverEnd;
        private boolean isHovered = false;

        public ModernButton(String text, Color start, Color end, Color hStart, Color hEnd) {
            super(text);
            this.startColor = start;
            this.endColor = end;
            this.hoverStart = hStart;
            this.hoverEnd = hEnd;
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setForeground(Color.WHITE);
            setFont(new Font("SansSerif", Font.BOLD, 14));

            addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    isHovered = true; repaint();
                }

                public void mouseExited(java.awt.event.MouseEvent evt) {
                    isHovered = false; repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color start = isHovered ? hoverStart : startColor;
            Color end = isHovered ? hoverEnd : endColor;
            GradientPaint gradient = new GradientPaint(0, 0, start, 0, getHeight(), end);
            g2d.setPaint(gradient);
            g2d.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 15, 15));
            g2d.dispose();
            super.paintComponent(g);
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