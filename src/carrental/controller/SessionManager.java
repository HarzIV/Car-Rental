package carrental.controller;

import carrental.backend.AuthService;
import carrental.backend.User;

/**
 * Holds the application's current user session.
 * 
 * <p>Delegates credential verification to {@link AuthService} and keeps
 * the authenticated user until logout or another login attempt.
 */
public class SessionManager {

    private final AuthService auth = new AuthService();
    private User currentUser;

    /** Checks credentials in the backend and starts a session only on success. */
    public boolean login(String userName, String password) {
        currentUser = auth.login(userName, password);
        return isLoggedIn();
    }
    /**
     * Clears the current user session.
     */
    public void logout() {
        currentUser = null;
    }

    /**
     * Returns the user associated with the current session.
     * 
     * @return the authenticated user, or null if no user is logged in
     */
    public User getCurrentUser() {
        return currentUser;
    }

    /**
     * Checks whether a user is currently logged in.
     * 
     * @return true if the session contains a user;
     *         false otherwise
     */
    public boolean isLoggedIn() {
        return (currentUser != null);
    }

}
