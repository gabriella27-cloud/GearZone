package controller;

import model.ProfileModel;
import view.ChangeView;
import view.HomeView;
import view.LoginView;
import view.ProfileView;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

public class ProfileController implements ActionListener {
    private final ProfileView view;
    private final ProfileModel model;
    private final String userID;
    private final String userName;

    public ProfileController(ProfileView view, ProfileModel model, String userID, String userName) {
        this.view = view;
        this.model = model;
        this.userID = userID;
        this.userName = userName;

        this.view.back.addActionListener(this);
        this.view.changepassword.addActionListener(this);
        this.view.logout.addActionListener(this);

        Map<String, String> data = model.getUserDetails(userID);

        if (!data.isEmpty()) {
            view.usernamearea.setText(data.get("username"));
            view.passwordarea.setText(data.get("password"));
            view.namearea.setText(data.get("name"));
            view.phonearea.setText(data.get("phone"));
            view.pointarea.setText(data.get("points"));
            view.addressarea.setText(data.get("address"));
            view.cityarea.setText(data.get("city"));

            view.usernamearea.setEnabled(false);
            view.passwordarea.setEnabled(false);
            view.pointarea.setEnabled(false);
            view.namearea.setEnabled(false);
            view.phonearea.setEnabled(false);
            view.addressarea.setEnabled(false);
            view.cityarea.setEnabled(false);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == view.back) {
            view.dispose();
            new HomeView(model.getConnection(), userID, userName).setVisible(true);
        } else if (source == view.changepassword) {
            view.dispose();
            new ChangeView(model.getConnection(), userID, userName).setVisible(true);
        } else if (source == view.logout) {
            int response = JOptionPane.showConfirmDialog(view, "Apakah Anda yakin ingin logout?", "Konfirmasi Logout", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

            if (response == JOptionPane.YES_OPTION) {
                view.dispose();
                LoginView loginView = new LoginView();

                new LoginController(loginView, new model.LoginModel());
                loginView.setVisible(true);
            }
        }
    }
}