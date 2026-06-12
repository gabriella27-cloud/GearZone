package controller;

import model.DatabaseConnector;
import model.LoginModel;
import model.RegisterModel;
import model.StaffModel;
import view.HomeView;
import view.LoginView;
import view.RegisterView;
import view.StaffView;

import javax.swing.*;
import java.sql.Connection;

public class LoginController {
    public LoginController(LoginView view, LoginModel model) {

        view.loginButton.addActionListener(e -> {
            String username = view.usernameField.getText().trim();
            String password = new String(view.passwordField.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Username dan password tidak boleh kosong.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String[] userDetails = model.validateUser(username, password);
            if (userDetails != null) {
                String userID = userDetails[0];
                String userName = userDetails[1];

                JOptionPane.showMessageDialog(view, "Login berhasil! Selamat datang, " + userName + ".", "Login Sukses", JOptionPane.INFORMATION_MESSAGE);
                view.dispose();

                Connection conn = DatabaseConnector.getConnection();
                new HomeView(conn, userID, userName).setVisible(true);
                return;
            }

            StaffModel staffModel = new StaffModel();
            String[] staffDetails = staffModel.validateStaff(username, password);

            if (staffDetails != null) {
                String staffID = staffDetails[0];
                String staffName = staffDetails[1];

                JOptionPane.showMessageDialog(view, "Login berhasil! Selamat datang, Staff " + staffName + ".", "Login Staff Sukses", JOptionPane.INFORMATION_MESSAGE);
                view.dispose();

                StaffView staffView = new StaffView();
                new StaffController(staffView, staffModel, staffID, staffName);
                staffView.setVisible(true);
                return;
            }

            JOptionPane.showMessageDialog(view, "Username atau password salah!", "Login Gagal", JOptionPane.ERROR_MESSAGE);
        });

        view.registerButton.addActionListener(e -> {
            view.dispose();
            RegisterView view2 = new RegisterView();
            RegisterModel model2 = new RegisterModel();

            new RegisterController(view2, model2);
            view2.setVisible(true);
        });
    }
}