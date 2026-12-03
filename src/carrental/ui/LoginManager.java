package carrental.ui;

import java.io.Console;
import java.io.IOException;

import com.googlecode.lanterna.screen.Screen;

import carrental.backend.User;
import carrental.controller.SessionManager;

public class LoginManager {
    public static User login(Screen screen) throws IOException {
        return login(screen, new SessionManager());
    }

    public static User login(Screen screen, SessionManager session) throws IOException {
        return CarLeasingApp.anmelden(screen, session);
    }

    public static boolean login(String userName, String password, SessionManager session) {
        return session.login(userName, password);
    }

    public static User login() {
        return login(new SessionManager());
    }

    public static User login(SessionManager session) {
        Console console = System.console();

        if (console == null) {
            throw new IllegalStateException("No console available; use the terminal UI login.");
        }

        System.out.print("Username: ");
        String userName = console.readLine();

        System.out.print("Password: ");
        char[] passwordInput = console.readPassword();
        String password = passwordInput == null ? null : new String(passwordInput);

        if (!login(userName, password, session)) {
            System.err.println("Authentication failed.");
            return null;
        }

        return session.getCurrentUser();
    }

    public static void signup() {
        
    }
}
