package carrental.controller;

import carrental.backend.User; 

class SessionManager {

    private User currentUser;

    public void login(User user) {
        currentUser = user;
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
