package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RegisterView extends JFrame {
    public JTextField nameField;
    public JTextField phoneField;
    public JTextField addressField;
    public JTextField cityField;
    public JTextField usernameField;
    public JPasswordField passwordField;
    public JButton registerButton;
    public JButton goToLoginButton;

    public RegisterView() {
        this.setTitle("GearZone - Halaman Pendaftaran");
        this.setSize(1480, 1000);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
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

        JLabel heading = new JLabel("Buat Akun Baru");
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(heading);

        formPanel.add(Box.createVerticalStrut(30));

        nameField = new JTextField();
        formPanel.add(createFormField("Nama Lengkap", nameField));
        phoneField = new JTextField();
        formPanel.add(createFormField("Nomor HP", phoneField));
        addressField = new JTextField();
        formPanel.add(createFormField("Alamat", addressField));
        cityField = new JTextField();
        formPanel.add(createFormField("Kota", cityField));
        usernameField = new JTextField();
        formPanel.add(createFormField("Username", usernameField));
        passwordField = new JPasswordField();
        formPanel.add(createFormField("Password", passwordField));

        formPanel.add(Box.createVerticalStrut(20));

        registerButton = new JButton("Daftar");
        registerButton.setMaximumSize(new Dimension(300, 40));
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerButton.setFont(new Font("Arial", Font.BOLD, 16));
        registerButton.setBackground(new Color(59, 130, 246));
        registerButton.setForeground(Color.WHITE);
        registerButton.setBorderPainted(false);
        registerButton.setFocusPainted(false);
        registerButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        registerButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                registerButton.setBackground(new Color(37, 99, 235));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                registerButton.setBackground(new Color(59, 130, 246));
            }
        });
        formPanel.add(registerButton);
        formPanel.add(Box.createVerticalStrut(15));

        goToLoginButton = new JButton("Sudah punya akun? Login di sini");
        goToLoginButton.setFocusPainted(false);
        goToLoginButton.setBorderPainted(false);
        goToLoginButton.setContentAreaFilled(false);
        goToLoginButton.setForeground(new Color(59, 130, 246));
        goToLoginButton.setFont(new Font("Arial", Font.BOLD, 14));
        goToLoginButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        goToLoginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        goToLoginButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                goToLoginButton.setForeground(new Color(37, 99, 235));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                goToLoginButton.setForeground(new Color(59, 130, 246));
            }
        });
        formPanel.add(goToLoginButton);

        formPanel.add(Box.createVerticalGlue());

        this.add(leftPanel, BorderLayout.WEST);
        this.add(formPanel, BorderLayout.CENTER);
    }

    private JPanel createFormField(String labelText, JComponent field) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(30, 41, 59));

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.PLAIN, 16));
        label.setForeground(Color.WHITE);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        field.setMaximumSize(new Dimension(300, 40));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setBackground(new Color(71, 85, 105));
        field.setForeground(Color.WHITE);

        if (field instanceof JTextField) {
            ((JTextField) field).setCaretColor(Color.WHITE);
        }

        field.setBorder(new EmptyBorder(5, 10, 5, 10));
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                field.setBackground(new Color(51, 65, 85));
            }

            @Override
            public void focusLost(FocusEvent e) {
                field.setBackground(new Color(71, 85, 105));
            }
        });

        JPanel fieldGroup = new JPanel();
        fieldGroup.setLayout(new BoxLayout(fieldGroup, BoxLayout.Y_AXIS));
        fieldGroup.setBackground(new Color(30, 41, 59));
        fieldGroup.setMaximumSize(new Dimension(300, 70));
        fieldGroup.add(label);

        fieldGroup.add(Box.createVerticalStrut(5));

        fieldGroup.add(field);

        fieldGroup.add(Box.createVerticalStrut(10));

        fieldGroup.setAlignmentX(Component.CENTER_ALIGNMENT);

        return fieldGroup;
    }
}