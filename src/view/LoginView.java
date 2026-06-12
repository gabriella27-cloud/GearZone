package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class LoginView extends JFrame {
    public JTextField usernameField;
    public JPasswordField passwordField;
    public JButton loginButton;
    public JButton registerButton;

    public LoginView() {
        this.setTitle("GearZone - Halaman Login");
        this.setSize(1480, 1000);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());

        JPanel leftPanel = new JPanel(null);
        leftPanel.setBackground(new Color(15, 23, 42));
        leftPanel.setPreferredSize(new Dimension(740, 1000));

        JLabel imageLabel = new JLabel();
        ImageIcon icon = new ImageIcon("src/img/GearZone.jpg");
        Image scaledImage = icon.getImage().getScaledInstance(600, 520, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(scaledImage));
        imageLabel.setBounds(70, 80, 600, 520);
        leftPanel.add(imageLabel);

        JLabel title = new JLabel("Gear Zone");
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        title.setBounds(295, 650, 150, 30);
        leftPanel.add(title);

        JLabel subtitle = new JLabel("Gaya Aktif tanpa Hambatan");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 18));
        subtitle.setForeground(Color.WHITE);
        subtitle.setBounds(240, 690, 300, 20);
        leftPanel.add(subtitle);

        JPanel formPanel = new JPanel();
        formPanel.setBackground(new Color(30, 41, 59));
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        formPanel.add(Box.createVerticalGlue());

        JLabel loginLabel = new JLabel("Login ke Akunmu");
        loginLabel.setFont(new Font("Arial", Font.BOLD, 28));
        loginLabel.setForeground(Color.WHITE);
        loginLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(loginLabel);

        formPanel.add(Box.createVerticalStrut(30));

        JPanel userPanel = new JPanel();
        userPanel.setLayout(new BoxLayout(userPanel, BoxLayout.Y_AXIS));
        userPanel.setBackground(new Color(30, 41, 59));
        userPanel.setMaximumSize(new Dimension(300, 70));

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        userPanel.add(usernameLabel);

        userPanel.add(Box.createVerticalStrut(5));

        usernameField = new JTextField();
        usernameField.setMaximumSize(new Dimension(300, 40));
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        usernameField.setBackground(new Color(71, 85, 105));
        usernameField.setForeground(Color.WHITE);
        usernameField.setCaretColor(Color.WHITE);
        usernameField.setBorder(new EmptyBorder(5, 10, 5, 10));
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                usernameField.setBackground(new Color(51, 65, 85));
            }

            @Override
            public void focusLost(FocusEvent e) {
                usernameField.setBackground(new Color(71, 85, 105));
            }
        });

        userPanel.add(usernameField);
        userPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(userPanel);

        formPanel.add(Box.createVerticalStrut(10));

        JPanel passwordPanel = new JPanel();
        passwordPanel.setLayout(new BoxLayout(passwordPanel, BoxLayout.Y_AXIS));
        passwordPanel.setBackground(new Color(30, 41, 59));
        passwordPanel.setMaximumSize(new Dimension(300, 70));

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordPanel.add(passwordLabel);
        passwordPanel.add(Box.createVerticalStrut(5));

        passwordField = new JPasswordField();
        passwordField.setMaximumSize(new Dimension(300, 40));
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordField.setBackground(new Color(71, 85, 105));
        passwordField.setForeground(Color.WHITE);
        passwordField.setCaretColor(Color.WHITE);
        passwordField.setBorder(new EmptyBorder(5, 10, 5, 10));
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                passwordField.setBackground(new Color(51, 65, 85));
            }

            @Override
            public void focusLost(FocusEvent e) {
                passwordField.setBackground(new Color(71, 85, 105));
            }
        });

        passwordPanel.add(passwordField);
        passwordPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(passwordPanel);

        formPanel.add(Box.createVerticalStrut(30));

        loginButton = new JButton("Login");
        loginButton.setMaximumSize(new Dimension(300, 40));
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));
        loginButton.setBackground(new Color(59, 130, 246));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBorderPainted(false);
        loginButton.setFocusPainted(false);
        loginButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                loginButton.setBackground(new Color(37, 99, 235));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                loginButton.setBackground(new Color(59, 130, 246));
            }
        });
        formPanel.add(loginButton);

        formPanel.add(Box.createVerticalStrut(20));

        JLabel info = new JLabel("Belum punya akun?");
        info.setFont(new Font("Arial", Font.PLAIN, 14));
        info.setForeground(Color.WHITE);
        info.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(info);

        formPanel.add(Box.createVerticalStrut(5));

        registerButton = new JButton("Daftar di sini");
        registerButton.setFocusPainted(false);
        registerButton.setBorderPainted(false);
        registerButton.setContentAreaFilled(false);
        registerButton.setForeground(new Color(59, 130, 246));
        registerButton.setFont(new Font("Arial", Font.BOLD, 14));
        registerButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                registerButton.setForeground(new Color(37, 99, 235));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                registerButton.setForeground(new Color(59, 130, 246));
            }
        });
        formPanel.add(registerButton);

        formPanel.add(Box.createVerticalGlue());

        this.add(leftPanel, BorderLayout.WEST);
        this.add(formPanel, BorderLayout.CENTER);
    }
}