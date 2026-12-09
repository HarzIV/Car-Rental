package carrental.backend;

/**
 * Handels all user related thing, for the currently logged in user.
 */
public class User {
    private String userName;
    private int userID;
    private Role role;
    private String hashedPassword;
    private boolean authenticated;

    /**
     * The User Role deciding what the current user is allowed to do and what not
     */
    public enum Role {
        CLIENT,
        EMPLOYEE,
        ADMIN;

        @Override
        public String toString() {
            StringBuilder result = new StringBuilder(name().toLowerCase());
            result.setCharAt(0, Character.toUpperCase(name().charAt(0)));

            return result.toString();
        }

        public static Role stringToEnum(String str) {
            return switch(str.toUpperCase()) {
                case "ADMIN" -> ADMIN;
                case "EMPLOYEE" -> EMPLOYEE;
                default -> CLIENT;
            };
        }
    };

    public User(String userName, int userID, Role role, String hashedPassword) {
        this.userName = userName;
        this.userID = userID;
        this.role = role;
        this.hashedPassword = hashedPassword;

        authenticated = false;
    }

    /**
     * Authenticates the user
     * 
     * @param password  Password for the account
     *
     * @return  Returns {@code true} if the password is correct and {@code false} if not.
     *          If the authentication was successful, it is saved and can be checked by
     *          calling {@code authenticated()}. 
     */
    public boolean authenticate(String password) {
        authenticated = hashedPassword.equals(Hash.sha256(password));

        return authenticated;
    }

    /**
     * Check the authentication state of the user
     *
     * @return  Returns {@code true} if the user is authenticated and {@code false} if not.
     */
    public boolean authenticated() {
        return authenticated;
    }

    public String getUserName() {
        return userName;
    }

    public Role getRole() {
        return role;
    }

    public int getUserID() {
        return userID;
    }
}
