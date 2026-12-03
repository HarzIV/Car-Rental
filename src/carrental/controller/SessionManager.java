package carrental.controller;

import carrental.backend.AuthService;
import carrental.backend.User;

public class SessionManager {

    private final AuthService auth = new AuthService();
    private User currentUser;

    /** Checks credentials in the backend and starts a session only on success. */
    public boolean login(String userName, String password) {
        currentUser = auth.login(userName, password);
        return isLoggedIn();
    }

    public void logout() {
        // TODO: Write changes to user.json
        currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean isLoggedIn() {
        return (currentUser != null);
    }

}
