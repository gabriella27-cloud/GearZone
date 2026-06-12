package view;

import controller.ProfileController;
import model.ProfileModel;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;

public class ProfileView extends JFrame {
    public JTextField namearea, phonearea, addressarea, cityarea, usernamearea, pointarea;
    public JPasswordField passwordarea;
    private final Color TEXT_WHITE = new Color(255, 255, 255);
    private final Color INPUT_BG = new Color(255, 255, 255);
    public JButton back, changepassword, logout;

    public ProfileView(Connection conn, String userID, String userName) {
        this.setSize(1400, 900);
        this.setTitle("GearZone - Halaman Profil");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());

        JPanel backgroundPanel = new JPanel();
        backgroundPanel.setBackground (new Color(30, 41, 59));
        backgroundPanel.setLayout(new BorderLayout());
        this.setContentPane(backgroundPanel);

        JPanel north = new JPanel();
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.setOpaque(false);
        north.setBorder(BorderFactory.createEmptyBorder(40, 0, 40, 0));

        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setOpaque(false);

        JPanel profilePicPanel = new JPanel();
        profilePicPanel.setOpaque(false);
        profilePicPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

        JPanel panelicon = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2d.setColor(new Color(255, 255, 255, 95));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            }
        };
        panelicon.setPreferredSize(new Dimension(140, 140));
        panelicon.setLayout(new BorderLayout());
        panelicon.setOpaque(false);

        JLabel picLabel = new JLabel("👤", SwingConstants.CENTER);
        picLabel.setFont(new Font("Arial", Font.PLAIN, 50));
        picLabel.setForeground(TEXT_WHITE);
        panelicon.add(picLabel);
        profilePicPanel.add(panelicon);

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        JLabel titleLabel = new JLabel("Setelan Profil", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 42));
        titleLabel.setForeground(TEXT_WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Kelola informasi pribadi dan preferensi Anda", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subtitleLabel.setForeground(new Color(255, 255, 255, 180));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(8));
        titlePanel.add(subtitleLabel);

        headerPanel.add(profilePicPanel);
        headerPanel.add(titlePanel);

        north.add(headerPanel);

        JPanel centerWrapper = new JPanel(new BorderLayout());
        centerWrapper.setOpaque(false);
        centerWrapper.setBorder(BorderFactory.createEmptyBorder(0, 150, 50, 150));

        JPanel center = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(255, 255, 255, 95));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            }
        };

        center.setLayout(new GridLayout(7, 2, 20, 25));
        center.setOpaque(false);
        center.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));

        JLabel usernameLabel = createStyledLabel("Username");
        JLabel passlabel = createStyledLabel("Password");
        JLabel namalabel = createStyledLabel("Full Name");
        JLabel phonelabel = createStyledLabel("Phone Number");
        JLabel poinlabel = createStyledLabel("Loyalty Points");
        JLabel addresslabel = createStyledLabel("Address");
        JLabel citylabel = createStyledLabel("City");

        usernamearea = new JTextField();
        passwordarea = new JPasswordField();
        namearea = new JTextField();
        pointarea =  new JTextField();
        phonearea = new JTextField();
        addressarea = new JTextField();
        cityarea = new JTextField();

        JTextField[] fields = {usernamearea, namearea, pointarea, phonearea, addressarea, cityarea};
        for (JTextField field : fields) {
            field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            field.setBackground(INPUT_BG);
            field.setForeground(new Color(30, 41, 59));
        }
        passwordarea.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        passwordarea.setBackground(INPUT_BG);
        passwordarea.setForeground(new Color(30, 41, 59));

        center.add(usernameLabel);
        center.add(usernamearea);
        center.add(passlabel);
        center.add(passwordarea);
        center.add(namalabel);
        center.add(namearea);
        center.add(phonelabel);
        center.add(phonearea);
        center.add(poinlabel);
        center.add(pointarea);
        center.add(addresslabel);
        center.add(addressarea);
        center.add(citylabel);
        center.add(cityarea);

        centerWrapper.add(center, BorderLayout.CENTER);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        south.setOpaque(false);
        south.setPreferredSize(new Dimension(0, 50));

        back = new JButton("⬅️");
        changepassword = new JButton("🔑");
        logout = new JButton("🚪");

        logout.setForeground(new Color(239, 68, 68));

        south.add(back);
        south.add(new JLabel("Kembali"));
        south.add(changepassword);
        south.add(new JLabel("Rubah Password"));
        south.add(logout);
        south.add(new JLabel("Keluar"));

        add(north, BorderLayout.NORTH);
        add(south, BorderLayout.SOUTH);
        add(centerWrapper, BorderLayout.CENTER);

        new ProfileController(this, new ProfileModel(conn), userID, userName);
    }

    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.LEFT);
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(new Color(30, 41, 59));
        label.setBorder(BorderFactory.createEmptyBorder(0, 5, 8, 0));
        return label;
    }
}