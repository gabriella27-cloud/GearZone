import controller.LoginController;
import model.LoginModel;
import view.LoginView;

public class Main {
    public static void main(String[] args) {
        LoginView view = new LoginView();
        LoginModel model = new LoginModel();
        new LoginController(view, model);
        view.setVisible(true);
    }
}