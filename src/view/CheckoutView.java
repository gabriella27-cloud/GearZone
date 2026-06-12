package view;

import controller.CheckoutController;
import model.CartModel.CartItem;
import model.CheckoutModel.Branch;
import model.CheckoutModel.PaymentMethod;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Locale;

public class CheckoutView extends JFrame {
    private final Color BG_DARK_BLUE = new Color(15, 23, 42);
    private final Color CONTENT_DARK_BLUE = new Color(30, 41, 59);
    private final Color ACCENT_BLUE = new Color(59, 130, 246);
    private final Color CARD_DARK_GRAY = new Color(51, 65, 85);
    private final Color BORDER_DARK_GRAY = new Color(71, 85, 105);
    private final Color TEXT_WHITE = Color.WHITE;
    private final Color TEXT_GRAY = new Color(156, 163, 175);
    private CheckoutController controller;
    public JPanel itemsPanelContainer, deliverySubOptionsPanel, paymentMethodsPanelContainer, deliveryOptionsMasterPanel;
    public JLabel totalLabelValue, cartItemCountLabel;
    public JButton backButton, payButton;
    public JPanel deliveryOptionPanel, pickupOptionPanel;
    public JPanel selectedDeliveryOptionPanel = null, selectedPaymentOptionPanel = null, selectedSubOptionPanel = null;

    public CheckoutView() {
        this.setTitle("GearZone - Menyelesaikan Transaksi");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1480, 1000);
        this.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 0));
        mainPanel.setBackground(CONTENT_DARK_BLUE);
        mainPanel.setBorder(new EmptyBorder(25, 25, 25, 25));

        JPanel cartPanel = new JPanel(new BorderLayout(0, 20));
        cartPanel.setOpaque(false);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JPanel titleContainer = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        titleContainer.setOpaque(false);

        backButton = new JButton("←");
        backButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        backButton.setForeground(ACCENT_BLUE);
        backButton.setFocusPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setContentAreaFilled(false);

        JLabel titleLabel = new JLabel("Checkout");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(TEXT_WHITE);

        titleContainer.add(backButton);
        titleContainer.add(titleLabel);

        cartItemCountLabel = new JLabel("0");
        cartItemCountLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cartItemCountLabel.setForeground(Color.WHITE);
        cartItemCountLabel.setBackground(new Color(245, 101, 101));
        cartItemCountLabel.setOpaque(true);
        cartItemCountLabel.setHorizontalAlignment(SwingConstants.CENTER);
        cartItemCountLabel.setBorder(new EmptyBorder(5, 10, 5, 10));

        headerPanel.add(titleContainer, BorderLayout.WEST);
        headerPanel.add(cartItemCountLabel, BorderLayout.EAST);

        itemsPanelContainer = new JPanel();
        itemsPanelContainer.setLayout(new BoxLayout(itemsPanelContainer, BoxLayout.Y_AXIS));
        itemsPanelContainer.setBackground(CARD_DARK_GRAY);
        itemsPanelContainer.setBorder(new EmptyBorder(15,15,15,15));

        JScrollPane itemsScrollPane = new JScrollPane(itemsPanelContainer);
        itemsScrollPane.setBorder(null);
        itemsScrollPane.getViewport().setBackground(CARD_DARK_GRAY);
        itemsScrollPane.getVerticalScrollBar().setUI(new ModernScrollBarUI(CARD_DARK_GRAY));
        itemsScrollPane.getHorizontalScrollBar().setUI(new ModernScrollBarUI(CARD_DARK_GRAY));

        cartPanel.add(headerPanel, BorderLayout.NORTH);
        cartPanel.add(itemsScrollPane, BorderLayout.CENTER);
        mainPanel.add(cartPanel, BorderLayout.CENTER);

        JPanel sidePanel = new JPanel(new BorderLayout(0, 20));
        sidePanel.setOpaque(false);
        sidePanel.setPreferredSize(new Dimension(450, 0));

        JPanel shippingPanel = new JPanel(new BorderLayout(0, 10));
        shippingPanel.setBackground(CARD_DARK_GRAY);
        shippingPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_DARK_GRAY),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));

        JLabel shippingTitleLabel = new JLabel("Metode Pengiriman");
        shippingTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        shippingTitleLabel.setForeground(TEXT_WHITE);
        shippingPanel.add(shippingTitleLabel, BorderLayout.NORTH);

        deliveryOptionsMasterPanel = new JPanel();
        deliveryOptionsMasterPanel.setLayout(new BoxLayout(deliveryOptionsMasterPanel, BoxLayout.Y_AXIS));
        deliveryOptionsMasterPanel.setOpaque(false);

        deliveryOptionPanel = createGeneralOptionPanel("Delivery", "Barang diantar dari cabang terdekat ke rumah anda", ACCENT_BLUE);
        deliveryOptionPanel.putClientProperty("optionName", "Delivery");

        pickupOptionPanel = createGeneralOptionPanel("Pickup", "Ambil sendiri dari cabang terdekat", new Color(34, 197, 94));
        pickupOptionPanel.putClientProperty("optionName", "Pickup");

        deliverySubOptionsPanel = new JPanel();
        deliverySubOptionsPanel.setLayout(new BoxLayout(deliverySubOptionsPanel, BoxLayout.Y_AXIS));
        deliverySubOptionsPanel.setOpaque(false);
        deliverySubOptionsPanel.setBorder(new EmptyBorder(10, 0, 0, 0));
        deliverySubOptionsPanel.setVisible(false);

        deliveryOptionsMasterPanel.add(deliveryOptionPanel);
        deliveryOptionsMasterPanel.add(Box.createVerticalStrut(10));
        deliveryOptionsMasterPanel.add(pickupOptionPanel);
        deliveryOptionsMasterPanel.add(deliverySubOptionsPanel);
        shippingPanel.add(deliveryOptionsMasterPanel, BorderLayout.CENTER);

        JPanel paymentPanel = new JPanel(new BorderLayout(0, 10));
        paymentPanel.setBackground(CARD_DARK_GRAY);
        paymentPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_DARK_GRAY),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));

        JLabel paymentTitleLabel = new JLabel("Metode Pembayaran");
        paymentTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        paymentTitleLabel.setForeground(TEXT_WHITE);
        paymentPanel.add(paymentTitleLabel, BorderLayout.NORTH);

        paymentMethodsPanelContainer = new JPanel();
        paymentMethodsPanelContainer.setLayout(new BoxLayout(paymentMethodsPanelContainer, BoxLayout.Y_AXIS));
        paymentMethodsPanelContainer.setOpaque(false);

        JScrollPane paymentScrollPane = new JScrollPane(paymentMethodsPanelContainer);
        paymentScrollPane.setBorder(null);
        paymentScrollPane.getViewport().setOpaque(false);
        paymentScrollPane.setOpaque(false);;
        paymentScrollPane.getVerticalScrollBar().setUI(new ModernScrollBarUI(CARD_DARK_GRAY));
        paymentPanel.add(paymentScrollPane, BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new BorderLayout(0, 15));
        southPanel.setOpaque(false);

        JPanel totalPanel = new JPanel(new BorderLayout());
        totalPanel.setBackground(BG_DARK_BLUE);
        totalPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel totalTextLabel = new JLabel("Total");
        totalTextLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        totalTextLabel.setForeground(TEXT_WHITE);

        totalLabelValue = new JLabel("Rp 0");
        totalLabelValue.setFont(new Font("Segoe UI", Font.BOLD, 18));
        totalLabelValue.setForeground(ACCENT_BLUE);

        totalPanel.add(totalTextLabel, BorderLayout.WEST);
        totalPanel.add(totalLabelValue, BorderLayout.EAST);

        payButton = new JButton("Bayar Sekarang");
        payButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        payButton.setBackground(ACCENT_BLUE);
        payButton.setForeground(Color.WHITE);
        payButton.setFocusPainted(false);
        payButton.setBorder(new EmptyBorder(15, 0, 15, 0));
        payButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        southPanel.add(totalPanel, BorderLayout.CENTER);
        southPanel.add(payButton, BorderLayout.SOUTH);

        sidePanel.add(shippingPanel, BorderLayout.NORTH);
        sidePanel.add(paymentPanel, BorderLayout.CENTER);
        sidePanel.add(southPanel, BorderLayout.SOUTH);
        mainPanel.add(sidePanel, BorderLayout.EAST);

        this.add(mainPanel);
    }

    public void setController(CheckoutController controller) {
        this.controller = controller;
    }

    public void updateCartItems(List<CartItem> items) {
        itemsPanelContainer.removeAll();

        for (CartItem item : items) {
            JPanel itemPanel = new JPanel(new BorderLayout(15, 0));
            itemPanel.setOpaque(false);
            itemPanel.setBorder(new EmptyBorder(10,10,10,10));
            itemPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));
            JLabel imageLabel = new JLabel();

            ImageIcon icon = new ImageIcon(new ImageIcon(item.getImagePath()).getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
            imageLabel.setIcon(icon);

            imageLabel.setPreferredSize(new Dimension(100, 100));
            imageLabel.setBorder(BorderFactory.createLineBorder(BORDER_DARK_GRAY));
            imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

            JPanel infoPanel = new JPanel();
            infoPanel.setOpaque(false);
            infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));

            JLabel title = new JLabel(item.getItemName());
            title.setFont(new Font("Segoe UI", Font.BOLD, 18));
            title.setForeground(TEXT_WHITE);

            long days = ChronoUnit.DAYS.between(item.getStartDate(), item.getEndDate());
            if (days == 0) {
                days = 1;
            }

            JLabel dateLabel = new JLabel(String.format("%d hari: %s - %s", days, item.getStartDate().format(DateTimeFormatter.ofPattern("dd MMM")), item.getEndDate().format(DateTimeFormatter.ofPattern("dd MMM"))));
            dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            dateLabel.setForeground(TEXT_GRAY);

            infoPanel.add(title);
            infoPanel.add(Box.createVerticalStrut(5));
            infoPanel.add(dateLabel);

            JPanel priceAndQuantityContainer = new JPanel();
            priceAndQuantityContainer.setOpaque(false);
            priceAndQuantityContainer.setLayout(new BoxLayout(priceAndQuantityContainer, BoxLayout.Y_AXIS));

            NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
            currencyFormat.setMaximumFractionDigits(0);
            JLabel priceLabel = new JLabel(currencyFormat.format(item.getTotalPrice()));
            priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
            priceLabel.setForeground(ACCENT_BLUE);
            priceLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);

            JLabel quantityLabel = new JLabel("Qty: " + item.getQuantity());
            quantityLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            quantityLabel.setForeground(TEXT_GRAY);
            quantityLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);

            priceAndQuantityContainer.add(priceLabel);
            priceAndQuantityContainer.add(Box.createVerticalStrut(5));
            priceAndQuantityContainer.add(quantityLabel);

            itemPanel.add(imageLabel, BorderLayout.WEST);
            itemPanel.add(infoPanel, BorderLayout.CENTER);
            itemPanel.add(priceAndQuantityContainer, BorderLayout.EAST);

            itemsPanelContainer.add(itemPanel);
            itemsPanelContainer.add(Box.createVerticalStrut(15));
        }

        itemsPanelContainer.revalidate();
        itemsPanelContainer.repaint();
    }

    public void displayPaymentMethods(List<PaymentMethod> methods) {
        paymentMethodsPanelContainer.removeAll();

        for (PaymentMethod method : methods) {
            JPanel optionPanel = createGeneralOptionPanel(method.name(), method.description(), method.accentColor());
            optionPanel.addMouseListener(new MouseAdapter() {
                @Override public void mouseClicked(MouseEvent e) {
                    controller.handlePaymentMethodSelected(method.name());
                }
            });

            paymentMethodsPanelContainer.add(optionPanel);
            paymentMethodsPanelContainer.add(Box.createVerticalStrut(10));
        }

        paymentMethodsPanelContainer.revalidate();
        paymentMethodsPanelContainer.repaint();
    }
    public void showBranchChooser(List<Branch> branches) {
        deliverySubOptionsPanel.removeAll();
        JLabel subHeader = new JLabel("Pilih Cabang Pengambilan:");
        subHeader.setFont(new Font("Segoe UI", Font.BOLD, 13));
        subHeader.setForeground(TEXT_WHITE);
        subHeader.setBorder(new EmptyBorder(0, 5, 5, 0));
        deliverySubOptionsPanel.add(subHeader);

        for (Branch branch : branches) {
            JPanel branchOption = createSubOptionPanel(branch.name(), branch.address());

            branchOption.addMouseListener(new MouseAdapter() {
                @Override public void mouseClicked(MouseEvent e) {
                    controller.handleSubOptionSelected(branch.name());
                }
            });

            deliverySubOptionsPanel.add(branchOption);
            deliverySubOptionsPanel.add(Box.createVerticalStrut(10));
        }

        deliverySubOptionsPanel.setVisible(true);
        revalidate();
        repaint();
    }
    public void showAddressChooser(String address) {
        deliverySubOptionsPanel.removeAll();
        JLabel subHeader = new JLabel("Barang dikirim ke alamat:");
        subHeader.setFont(new Font("Segoe UI", Font.BOLD, 13));
        subHeader.setForeground(TEXT_WHITE);
        subHeader.setBorder(new EmptyBorder(0, 5, 5, 0));

        deliverySubOptionsPanel.add(subHeader);
        JPanel addressOption = createSubOptionPanel("Alamat Saya", address);

        addressOption.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                controller.handleSubOptionSelected("Alamat Saya");
            }
        });

        deliverySubOptionsPanel.add(addressOption);
        deliverySubOptionsPanel.setVisible(true);

        revalidate();
        repaint();
    }
    public void updateSelectedDeliveryUIMaster(String type, JPanel selectedPanel) {
        if (selectedDeliveryOptionPanel != null) {
            selectedDeliveryOptionPanel.setBackground(CONTENT_DARK_BLUE);
            selectedDeliveryOptionPanel.setBorder(BorderFactory.createLineBorder(BORDER_DARK_GRAY));
        }

        selectedPanel.setBackground(new Color(71, 85, 105));
        selectedPanel.setBorder(BorderFactory.createLineBorder(ACCENT_BLUE, 2));
        selectedDeliveryOptionPanel = selectedPanel;
    }
    public void updateSelectedPaymentUIMaster(String paymentName) {
        if (selectedPaymentOptionPanel != null) {
            selectedPaymentOptionPanel.setBackground(CONTENT_DARK_BLUE);
            selectedPaymentOptionPanel.setBorder(BorderFactory.createLineBorder(BORDER_DARK_GRAY));
        }

        for(Component comp : paymentMethodsPanelContainer.getComponents()){
            if(comp instanceof JPanel && ((JPanel) comp).getClientProperty("optionName").equals(paymentName)){
                JPanel panelToSelect = (JPanel) comp;
                panelToSelect.setBackground(new Color(71, 85, 105));
                panelToSelect.setBorder(BorderFactory.createLineBorder(ACCENT_BLUE, 2));
                selectedPaymentOptionPanel = panelToSelect;
                break;
            }
        }
    }
    public void updateAddressOrBranchSelectionUI(String detailName) {
        if (selectedSubOptionPanel != null) {
            selectedSubOptionPanel.setBackground(CONTENT_DARK_BLUE);
            selectedSubOptionPanel.setBorder(BorderFactory.createLineBorder(BORDER_DARK_GRAY));
        }
        for(Component comp : deliverySubOptionsPanel.getComponents()){
            if(comp instanceof JPanel && ((JPanel) comp).getClientProperty("optionName").equals(detailName)){
                JPanel panelToSelect = (JPanel) comp;
                panelToSelect.setBackground(new Color(6, 78, 59));
                panelToSelect.setBorder(BorderFactory.createLineBorder(new Color(34, 197, 94), 2));
                selectedSubOptionPanel = panelToSelect;
                break;
            }
        }
    }

    private JPanel createGeneralOptionPanel(String name, String description, Color accentColor) {
        JPanel optionPanel = new JPanel(new BorderLayout(10, 0));
        optionPanel.setBackground(CONTENT_DARK_BLUE);
        optionPanel.setBorder(BorderFactory.createLineBorder(BORDER_DARK_GRAY));
        optionPanel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        optionPanel.putClientProperty("optionName", name);

        JPanel colorIndicator = new JPanel();
        colorIndicator.setPreferredSize(new Dimension(5, 0));
        colorIndicator.setBackground(accentColor);

        JPanel contentPanel = new JPanel(new GridLayout(0, 1, 0, 2));
        contentPanel.setOpaque(false);
        contentPanel.setBorder(new EmptyBorder(10, 15, 10, 15));

        JLabel nameLabel = new JLabel(name);
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nameLabel.setForeground(TEXT_WHITE);

        JLabel descLabel = new JLabel("<html>"+description+"</html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descLabel.setForeground(TEXT_GRAY);

        contentPanel.add(nameLabel);
        contentPanel.add(descLabel);

        optionPanel.add(colorIndicator, BorderLayout.WEST);
        optionPanel.add(contentPanel, BorderLayout.CENTER);

        return optionPanel;
    }
    private JPanel createSubOptionPanel(String title, String detail) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CONTENT_DARK_BLUE);
        panel.setBorder(BorderFactory.createLineBorder(BORDER_DARK_GRAY));
        panel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.putClientProperty("optionName", title);

        JPanel content = new JPanel(new GridLayout(0,1,0,2));
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(8, 12, 8, 12));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        titleLabel.setForeground(TEXT_WHITE);

        JLabel detailLabel = new JLabel("<html>"+detail+"</html>");
        detailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        detailLabel.setForeground(TEXT_GRAY);

        content.add(titleLabel);
        content.add(detailLabel);
        panel.add(content, BorderLayout.CENTER);

        return panel;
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