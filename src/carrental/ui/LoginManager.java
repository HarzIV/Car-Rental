package carrental.ui;

import java.io.Console;
import java.io.IOException;

import com.googlecode.lanterna.screen.Screen;

import carrental.backend.User;
import carrental.backend.json.UserRepository;

public class LoginManager {
    public static User login(Screen screen) throws IOException {
        return CarLeasingApp.anmelden(screen);
    }

    public static User login() {
        Console console = System.console();

        if (console == null) {
            throw new IllegalStateException("No console available; use the terminal UI login.");
        }

        System.out.print("Username: ");
        String userName = console.readLine();

        System.out.print("Password: ");
        String password = new String(console.readPassword());

        User user = UserRepository.getUser(userName);
        if (user == null || !user.authenticate(password)) {
            System.err.println("Authentication failed.");
            return null;
        }

        return user;
    }

    public static void signup() {
        
    }
}
