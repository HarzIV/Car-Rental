package carrental.ui;

import java.io.IOException;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import carrental.Main;
import carrental.backend.User;
import carrental.controller.MenuAction;
import carrental.controller.SessionManager;

public class CarLeasingApp {

    /** Compatibility entry point; Main owns the terminal lifecycle. */
    public static void main() throws IOException {
        Main.main(new String[0]);
    }

    // ---------- Sign in ----------

    // Returns the authenticated backend user.
    public static User anmelden(Screen screen) throws IOException {
        return anmelden(screen, new SessionManager());
    }

    public static User anmelden(Screen screen, SessionManager session) throws IOException {
        String[] input = { "", "" }; // Username, Password
        int active = 0; // 0 = Name, 1 = Passwort, 2 = Account erstellen
        String meldung = "";

        while (true) {
            TextGraphics g = neueSeite(screen, "CAR LEASING - ANMELDUNG");
            g.putString(2, 3, (active == 0 ? "> " : "  ") + "Benutzername: " + input[0]);
            g.putString(2, 4, (active == 1 ? "> " : "  ") + "Passwort:     "
                    + "*".repeat(input[1].length()));
            g.putString(2, 5, (active == 2 ? "> " : "  ") + "Account erstellen");
            g.putString(2, 7, "[Enter] Auswählen   [ESC] Beenden");
            g.putString(2, 8, meldung, SGR.BOLD);
            screen.refresh();

            KeyStroke key = screen.readInput();
            KeyType type = key == null ? KeyType.EOF : key.getKeyType();

            if (type == KeyType.Escape || type == KeyType.EOF) {
                return null;
            } else if (type == KeyType.ArrowUp) {
                active = (active + 2) % 3;
            } else if (type == KeyType.ArrowDown) {
                active = (active + 1) % 3;
            } else if (type == KeyType.Backspace && active < 2 && !input[active].isEmpty()) {
                input[active] = input[active].substring(0, input[active].length() - 1);
            } else if (type == KeyType.Character && active < 2 && input[active].length() < 30) {
                input[active] += key.getCharacter();
            } else if (type == KeyType.Enter) {
                if (active == 0) {
                    active = 1;
                } else if (active == 1) {
                    if (LoginManager.login(input[0], input[1], session)) {
                        return session.getCurrentUser();
                    }
                    meldung = "Benutzername oder Passwort falsch.";
                    input[1] = "";
                } else {
                    return null;
                }
            }
        }
    }

    // ---------- Helping methods ----------

    private static TextGraphics neueSeite(Screen screen, String titel) throws IOException {
        screen.doResizeIfNecessary();
        screen.clear();
        TextGraphics g = screen.newTextGraphics();
        g.putString(2, 1, titel, SGR.BOLD);
        return g;
    }

}
