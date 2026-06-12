package controller;

import model.LoginModel;
import model.RegisterModel;
import view.LoginView;
import view.RegisterView;
import javax.swing.*;

public class RegisterController {
    public RegisterController(RegisterView view, RegisterModel model) {
        view.registerButton.addActionListener(e -> {
            String name = view.nameField.getText().trim();
            String phone = view.phoneField.getText().trim();
            String address = view.addressField.getText().trim();
            String city = view.cityField.getText().trim();
            String username = view.usernameField.getText().trim();
            String password = new String(view.passwordField.getPassword()).trim();

            if (name.isEmpty() || phone.isEmpty() || address.isEmpty() || city.isEmpty() || username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Semua kolom harus diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!phone.matches("\\d{7,15}")) {
                JOptionPane.showMessageDialog(view, "Nomor HP harus terdiri dari 7 hingga 15 digit angka.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (model.isUsernameTaken(username)) {
                JOptionPane.showMessageDialog(view, "Username sudah digunakan. Silakan pilih yang lain.", "Registrasi Gagal", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean success = model.registerUser(name, address, city, phone, username, password);

            if (success) {
                JOptionPane.showMessageDialog(view, "Registrasi berhasil! Silakan login.", "Sukses", JOptionPane.INFORMATION_MESSAGE);

                view.dispose();
                LoginView loginView = new LoginView();
                LoginModel loginModel = new LoginModel();

                new LoginController(loginView, loginModel);
                loginView.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(view, "Terjadi kesalahan saat registrasi. Pastikan data unik dan coba lagi.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        view.goToLoginButton.addActionListener(e -> {
            view.dispose();
            LoginView loginView = new LoginView();
            LoginModel loginModel = new LoginModel();

            new LoginController(loginView, loginModel);
            loginView.setVisible(true);
        });
    }
}