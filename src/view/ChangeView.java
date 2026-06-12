package view;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import controller.ChangeController;
import model.ChangeModel;

public class ChangeView extends JFrame {
    public JPasswordField currentPasswordField, newPasswordField, confirmPasswordField;
    public final Color TEXT_WHITE = new Color(255, 255, 255);
    public JButton submitButton, cancelButton, backButton;

    public ChangeView(Connection conn, String userID, String userName) {
        this.setSize(1400, 900);
        this.setTitle("GearZone - Ganti Password");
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

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        JLabel titleLabel = new JLabel("Ganti Password", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 42));
        titleLabel.setForeground(TEXT_WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Perbarui Password Anda", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subtitleLabel.setForeground(new Color(255, 255, 255, 180));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(8));
        titlePanel.add(subtitleLabel);

        headerPanel.add(titlePanel);
        north.add(headerPanel);

        JPanel centerWrapper = new JPanel(new BorderLayout());
        centerWrapper.setOpaque(false);
        centerWrapper.setBorder(BorderFactory.createEmptyBorder(80, 300, 150, 300));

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

        center.setLayout(new GridLayout(3, 2, 20, 50));
        center.setOpaque(false);
        center.setBorder(BorderFactory.createEmptyBorder(70, 50, 60, 50));

        JLabel currentPasswordLabel = new JLabel("Pasword Saat Ini", SwingConstants.LEFT);
        currentPasswordLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        currentPasswordLabel.setForeground(new Color(30, 41, 59));
        currentPasswordLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 8, 0));
        currentPasswordField = new JPasswordField();

        JLabel newPasswordLabel = new JLabel("Password Baru", SwingConstants.LEFT);
        newPasswordLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        newPasswordLabel.setForeground(new Color(30, 41, 59));
        newPasswordLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 8, 0));
        newPasswordField = new JPasswordField();

        JLabel confirmPasswordLabel = new JLabel("Konfirmasi Password", SwingConstants.LEFT);
        confirmPasswordLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        confirmPasswordLabel.setForeground(new Color(30, 41, 59));
        confirmPasswordLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 8, 0));
        confirmPasswordField = new JPasswordField();

        center.add(currentPasswordLabel);
        center.add(currentPasswordField);
        center.add(newPasswordLabel);
        center.add(newPasswordField);
        center.add(confirmPasswordLabel);
        center.add(confirmPasswordField);

        centerWrapper.add(center, BorderLayout.CENTER);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.CENTER));
        south.setOpaque(false);
        south.setPreferredSize(new Dimension(0, 100));

        cancelButton = new JButton("❌");
        cancelButton.setForeground(new Color(30, 41, 59));
        JLabel canclelbl = new JLabel("Batal");
        canclelbl.setForeground(Color.WHITE);

        submitButton = new JButton("✅");
        submitButton.setForeground(Color.WHITE);
        JLabel submitlbl = new JLabel("Ganti");
        submitlbl.setForeground(Color.WHITE);

        backButton = new JButton("⬅");
        backButton.setForeground(new Color(30, 41, 59));
        JLabel backbl = new JLabel("Kembali");
        backbl.setForeground(Color.WHITE);

        south.add(backButton);
        south.add(backbl);
        south.add(cancelButton);
        south.add(canclelbl);
        south.add(submitButton);
        south.add(submitlbl);

        JPanel east = new JPanel();
        east.setOpaque(false);
        east.setPreferredSize(new Dimension(50, 0));

        JPanel west = new JPanel();
        west.setOpaque(false);
        west.setPreferredSize(new Dimension(50, 0));

        add(north, BorderLayout.NORTH);
        add(south, BorderLayout.SOUTH);
        add(east, BorderLayout.EAST);
        add(west, BorderLayout.WEST);
        add(centerWrapper, BorderLayout.CENTER);

        ChangeModel changeModel = new ChangeModel(conn);
        new ChangeController(this, changeModel, userID, userName);
    }
}



