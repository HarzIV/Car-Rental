package carrental.ui;
import carrental.controller.SessionManager;

public class LoginManager {
    public static boolean login(String userName, String password, SessionManager session) {
        return session.login(userName, password);
    }
}
