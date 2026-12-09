package carrental.ui;
import carrental.controller.SessionManager;

/*
 * An abtraction layer to log in with account data
 */
public class LoginManager {
    /**
     * Log in and modifies the session
     *
     * @param userName The userName
     * @param password The unhashed password
     * @param session  The sessionManager
     * @return Returns whether the login was successful or not
     */
    public static boolean login(String userName, String password, SessionManager session) {
        return session.login(userName, password);
    }
}
