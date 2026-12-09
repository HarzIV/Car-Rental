package carrental.ui;

import java.io.IOException;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import carrental.backend.User;
import carrental.backend.json.UserRepository;
import carrental.controller.MenuAction;

public class CreateUser {
    public static MenuAction show(Screen screen, User user) throws IOException {
        String[] input = { "", "" }; // Username, Password
        User.Role[] roles = new User.Role[]{User.Role.CLIENT};
        if (user != null && user.getRole() == User.Role.ADMIN) {
            roles = User.Role.values();
        }

        int role = 0;                // Index in roles
        int active = 0;              // 0 = Name, 1 = Passwort, 2 = Rolle, 3 = Erstellen
        String meldung = "";

        while (true) {
            TextGraphics g = neueSeite(screen, "CAR LEASING - ACCOUNT ERSTELLEN");
            g.putString(2, 3, (active == 0 ? "> " : "  ") + "Benutzername: " + input[0]);
            g.putString(2, 4, (active == 1 ? "> " : "  ") + "Passwort:     "
                    + "*".repeat(input[1].length()));
            g.putString(2, 5, (active == 2 ? "> " : "  ") + "Rolle:        < " + roles[role] + " >");
            g.putString(2, 6, (active == 3 ? "> " : "  ") + "Account erstellen");
            g.putString(2, 8, "[Enter] Weiter   [←/→] Rolle   [ESC] Zurück");
            g.putString(2, 9, meldung, SGR.BOLD);
            screen.refresh();

            KeyStroke key = screen.readInput();
            KeyType type = key == null ? KeyType.EOF : key.getKeyType();

            if (type == KeyType.Escape || type == KeyType.EOF) {
                return MenuAction.BACK;
            } else if (type == KeyType.ArrowUp) {
                active = (active + 3) % 4;
            } else if (type == KeyType.ArrowDown) {
                active = (active + 1) % 4;
            } else if (type == KeyType.ArrowLeft && active == 2) {
                role = (role + roles.length - 1) % roles.length;
            } else if (type == KeyType.ArrowRight && active == 2) {
                role = (role + 1) % roles.length;
            } else if (type == KeyType.Backspace && active < 2 && !input[active].isEmpty()) {
                input[active] = input[active].substring(0, input[active].length() - 1);
            } else if (type == KeyType.Character && active < 2 && input[active].length() < 30) {
                input[active] += key.getCharacter();
            } else if (type == KeyType.Enter) {
                if (active < 3) {
                    active++;
                } else if (input[0].isBlank() || input[1].isEmpty()) {
                    meldung = "Bitte alle Felder ausfüllen.";
                } else {
                    boolean signInWorked = UserRepository.createUser(input[0], input[1], roles[role]);
                    if(signInWorked) return MenuAction.BACK;
                }
            }
        }
    }

    private static TextGraphics neueSeite(Screen screen, String titel) throws IOException {
        screen.doResizeIfNecessary();
        screen.clear();
        TextGraphics g = screen.newTextGraphics();
        g.putString(2, 1, titel, SGR.BOLD);
        return g;
    }
}