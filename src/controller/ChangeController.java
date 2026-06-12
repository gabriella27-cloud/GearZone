package controller;

import model.ChangeModel;
import view.ChangeView;
import view.ProfileView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;

public class ChangeController implements ActionListener {
    private final ChangeView view;
    private final ChangeModel model;
    private final String userID;
    private final String userName;

    public ChangeController(ChangeView view, ChangeModel model, String userID, String userName) {
        this.view = view;
        this.model = model;
        this.userID = userID;
        this.userName = userName;

        this.view.submitButton.addActionListener(this);
        this.view.cancelButton.addActionListener(this);
        this.view.backButton.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == view.submitButton) {
            String currentPassword = new String(view.currentPasswordField.getPassword()).trim();
            String newPassword = new String(view.newPasswordField.getPassword()).trim();
            String confirmPassword = new String(view.confirmPasswordField.getPassword()).trim();

            if (currentPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Semua kolom password harus diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (newPassword.equals(currentPassword)) {
                JOptionPane.showMessageDialog(view, "Password baru tidak boleh sama dengan password lama.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!newPassword.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(view, "Password baru dan konfirmasi password tidak cocok.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!model.validateCurrentPassword(userID, currentPassword)) {
                JOptionPane.showMessageDialog(view, "Password saat ini salah.", "Validasi Gagal", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean success = model.updatePassword(userID, newPassword);

            if (success) {
                JOptionPane.showMessageDialog(view, "Password berhasil diubah.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                view.dispose();
                Connection conn = model.getConnection();
                new ProfileView(conn, userID, userName).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(view, "Terjadi kesalahan saat mengubah password.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } else if (source == view.cancelButton) {
            view.currentPasswordField.setText("");
            view.newPasswordField.setText("");
            view.confirmPasswordField.setText("");
        } else if (source == view.backButton) {
            view.dispose();
            Connection conn = model.getConnection();
            new ProfileView(conn, userID, userName).setVisible(true);
        }
    }
}