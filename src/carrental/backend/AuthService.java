package carrental.backend;

public class AuthService {
    /** Returns the authenticated user, or null if the credentials are invalid. */
    public User login(String userName, String password) {
        if (userName == null || password == null) {
            return null;
        }
        User user = carrental.backend.json.UserRepository.getUser(userName);
        return user != null && user.authenticate(password) ? user : null;
    }
}
