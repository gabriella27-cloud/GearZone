package view;

import controller.HomeController;
import model.HomeModel;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import javax.swing.plaf.basic.BasicScrollBarUI;

public class HomeView extends JFrame {
    public JTextField searchField;
    public JLabel point;
    public JButton cart, profile, golfbutton, gymbutton, tennisbutton, badmintonbutton, footballbutton, lainnyabutton, historyButton;
    public HomeModel homeModel;
    public JLabel kategorilbl, lainnyalbl, popularlbl;
    public JPanel popularPanel, lainnyaPanel;
    private String currentUserID;
    private String currentUserName;

    public HomeView(Connection conn, String userID, String userName) {
        this.currentUserID = userID;
        this.currentUserName = userName;
        this.homeModel = new HomeModel(conn);
        this.setTitle("GearZone - Halaman Utama");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1480, 1000);
        this.setLocationRelativeTo(null);

        JPanel panelUtama = new JPanel(new BorderLayout());
        panelUtama.setBackground(new Color(15, 23, 42));

        JPanel panelIsi = new JPanel();
        panelIsi.setLayout(new BoxLayout(panelIsi, BoxLayout.Y_AXIS));
        panelIsi.setBackground(new Color(30, 41, 59));

        JPanel header = new JPanel();
        header.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 15));
        header.setPreferredSize(new Dimension(getWidth(), 70));
        header.setBackground(new Color(15, 23, 42));
        header.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 20));

        ImageIcon logoIcon = new ImageIcon("src/img/GearZone.jpg");
        Image scaledImage = logoIcon.getImage().getScaledInstance(80, 50, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(scaledImage));
        logo.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));

        searchField = new JTextField("🔍Cari produk...");
        searchField.setPreferredSize(new Dimension(400, 35));
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchField.setBorder(new EmptyBorder(5, 10, 5, 10));
        searchField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent evt) {
                if (searchField.getText().equals("🔍Cari produk...")) {
                    searchField.setText("");
                }
            }
            public void focusLost(FocusEvent evt) {
                if (searchField.getText().isEmpty()) {
                    searchField.setText("🔍Cari produk...");
                }
            }
        });

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        rightPanel.setOpaque(false);

        JPanel pointsPanel = new JPanel(new GridBagLayout());
        pointsPanel.setBackground(new Color(59, 130, 246));
        pointsPanel.setPreferredSize(new Dimension(85, 35));

        JPanel innerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        innerPanel.setOpaque(false);

        JLabel pointsIcon = new JLabel("🪙");
        point = new JLabel("0");
        point.setFont(new Font("Arial", Font.BOLD, 14));
        point.setForeground(Color.WHITE);

        innerPanel.add(pointsIcon);
        innerPanel.add(point);
        pointsPanel.add(innerPanel, new GridBagConstraints());

        cart = new JButton("🛒");
        cart.setPreferredSize(new Dimension(50, 50));
        cart.setFont(new Font("Arial", Font.PLAIN, 20));
        cart.setBackground(new Color(71, 85, 105));
        cart.setBorder(BorderFactory.createEmptyBorder());
        cart.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        cart.setFocusPainted(false);
        cart.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                cart.setBackground(new Color(51, 65, 85));
            }
            public void mouseExited(MouseEvent e) {
                cart.setBackground(new Color(71, 85, 105));
            }
        });

        historyButton = new JButton("📜");
        historyButton.setPreferredSize(new Dimension(50, 50));
        historyButton.setFont(new Font("Arial", Font.PLAIN, 20));
        historyButton.setBackground(new Color(71, 85, 105));
        historyButton.setBorder(BorderFactory.createEmptyBorder());
        historyButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        historyButton.setFocusPainted(false);
        historyButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                historyButton.setBackground(new Color(51, 65, 85));
            }
            public void mouseExited(MouseEvent e) {
                historyButton.setBackground(new Color(71, 85, 105));
            }
        });

        profile = new JButton("👤");
        profile.setPreferredSize(new Dimension(50, 50));
        profile.setFont(new Font("Arial", Font.PLAIN, 20));
        profile.setBackground(new Color(71, 85, 105));
        profile.setBorder(BorderFactory.createEmptyBorder());
        profile.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        profile.setFocusPainted(false);
        profile.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                profile.setBackground(new Color(51, 65, 85));
            }
            public void mouseExited(MouseEvent e) {
                profile.setBackground(new Color(71, 85, 105));
            }
        });

        rightPanel.add(pointsPanel);
        rightPanel.add(cart);
        rightPanel.add(historyButton);
        rightPanel.add(profile);

        header.add(logo);
        header.add(searchField);
        header.add(Box.createHorizontalStrut(10));
        header.add(rightPanel);
        panelIsi.add(header);
        panelIsi.add(Box.createVerticalStrut(10));

        JPanel banner = new JPanel(new BorderLayout());
        banner.setPreferredSize(new Dimension(0, 300));
        banner.setMaximumSize(new Dimension(1400, 300));

        String[] slides = {"src/img/1.jpg","src/img/2.jpg","src/img/3.jpg"};
        JLabel slideLabel = new JLabel();
        banner.add(slideLabel, BorderLayout.CENTER);

        ImageIcon icon = new ImageIcon(slides[0]);
        Image img = icon.getImage().getScaledInstance(1400, 300, Image.SCALE_SMOOTH);
        slideLabel.setIcon(new ImageIcon(img));

        int[] currentIndex = {0};
        Timer timer = new Timer(3000, e -> {
            currentIndex[0] = (currentIndex[0] + 1) % slides.length;
            try {
                ImageIcon newIcon = new ImageIcon(slides[currentIndex[0]]);
                Image newImg = newIcon.getImage().getScaledInstance(1400, 300,Image.SCALE_SMOOTH);
                slideLabel.setIcon(new ImageIcon(newImg));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        timer.start();
        panelIsi.add(banner);
        panelIsi.add(Box.createVerticalStrut(20));

        JPanel containerKategori = new JPanel();
        containerKategori.setLayout(new BoxLayout(containerKategori, BoxLayout.Y_AXIS));
        containerKategori.setOpaque(false);
        containerKategori.setBorder(new EmptyBorder(0, 20, 0, 20));

        kategorilbl = new JLabel("📂Kategori Produk");
        kategorilbl.setFont(new Font("Arial", Font.BOLD, 20));
        kategorilbl.setForeground(Color.WHITE);
        kategorilbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        containerKategori.add(kategorilbl);
        containerKategori.add(Box.createVerticalStrut(15));

        JPanel gridKategori = new JPanel(new GridLayout(2, 3, 15, 15));
        gridKategori.setOpaque(false);

        Color categoryButtonColor = new Color(100, 116, 139);

        golfbutton = createCategoryButton("🏒 Golf", categoryButtonColor);
        gridKategori.add(golfbutton);

        tennisbutton = createCategoryButton("🥎 Tennis", categoryButtonColor);
        gridKategori.add(tennisbutton);

        badmintonbutton = createCategoryButton("🏸 Badminton", categoryButtonColor);
        gridKategori.add(badmintonbutton);

        gymbutton = createCategoryButton("🏋🏻‍ Gym", categoryButtonColor);
        gridKategori.add(gymbutton);

        footballbutton = createCategoryButton("🏈 Football", categoryButtonColor);
        gridKategori.add(footballbutton);

        lainnyabutton = createCategoryButton("🤼Lainnya", categoryButtonColor);
        gridKategori.add(lainnyabutton);

        containerKategori.add(gridKategori);
        panelIsi.add(containerKategori);
        panelIsi.add(Box.createVerticalStrut(20));

        popularPanel = new JPanel();
        popularPanel.setLayout(new BoxLayout(popularPanel, BoxLayout.Y_AXIS));
        popularPanel.setOpaque(false);
        popularPanel.setBorder(new EmptyBorder(0, 20, 20, 20));

        popularlbl = new JLabel("🔥Produk Terpopuler");
        popularlbl.setFont(new Font("Arial", Font.BOLD, 20));
        popularlbl.setForeground(Color.WHITE);

        popularPanel.add(popularlbl);
        popularPanel.add(Box.createVerticalStrut(15));
        panelIsi.add(popularPanel);

        lainnyaPanel = new JPanel();
        lainnyaPanel.setLayout(new BoxLayout(lainnyaPanel, BoxLayout.Y_AXIS));
        lainnyaPanel.setOpaque(false);
        lainnyaPanel.setBorder(new EmptyBorder(0, 20, 20, 20));

        lainnyalbl = new JLabel("Produk Lainnya");
        lainnyalbl.setFont(new Font("Arial", Font.BOLD, 20));
        lainnyalbl.setForeground(Color.WHITE);

        lainnyaPanel.add(lainnyalbl);
        lainnyaPanel.add(Box.createVerticalStrut(15));
        panelIsi.add(lainnyaPanel);

        new HomeController(this, homeModel, this.currentUserID, this.currentUserName);

        JScrollPane scroll = new JScrollPane(panelIsi);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        Color scrollBarTrackColor = new Color(30, 41, 59);
        scroll.getVerticalScrollBar().setUI(new ModernScrollBarUI(scrollBarTrackColor));
        scroll.getHorizontalScrollBar().setUI(new ModernScrollBarUI(scrollBarTrackColor));

        panelUtama.add(scroll, BorderLayout.CENTER);
        this.add(panelUtama);
    }

    private JButton createCategoryButton(String text, Color color) {
        JButton button = new JButton();
        button.setLayout(new BorderLayout());
        button.setPreferredSize(new Dimension(180, 70));
        button.setBackground(color);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(Color.WHITE);
        button.add(label, BorderLayout.CENTER);

        return button;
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