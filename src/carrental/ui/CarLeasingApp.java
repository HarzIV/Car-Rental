package carrental.ui;

import java.io.IOException;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

public class CarLeasingApp {

    // ---------- Testdata ----------

    // {Username, password, Type}
    private static final String[][] BENUTZER = {
            { "owner", "owner", "Owner" },
            { "mitarbeiter", "mitarbeiter", "Mitarbeiter" },
            { "kunde", "kunde", "Kunde" }
    };

    public static void main() throws Exception {
        Screen screen = new DefaultTerminalFactory().createScreen();
        screen.startScreen();
        try {
            String role = anmelden(screen);
            if (role == null) {
                return;
            }

            switch (role) {
                case "Kunde":
                    UserMainPage.frontpage();
                    break;
                case "Owner":
                    // TODO: Owner-Ansicht öffnen
                    break;
                case "Mitarbeiter":
                    // TODO: Mitarbeiter-Ansicht öffnen
                    break;
                default:
                    break;
            }
        } finally {
            screen.stopScreen();
        }
    }

    // ---------- Sign in ----------

    //Returns the roll
    public static String anmelden(Screen screen) throws IOException {
        String[] input = { "", "" }; // Username, Password
        int active = 0;
        String meldung = "";

        while (true) {
            TextGraphics g = neueSeite(screen, "CAR LEASING - ANMELDUNG");
            g.putString(2, 3, (active == 0 ? "> " : "  ") + "Benutzername: " + input[0]);
            g.putString(2, 4, (active == 1 ? "> " : "  ") + "Passwort:     "
                    + "*".repeat(input[1].length()));
            g.putString(2, 6, "[Enter] Weiter/Anmelden   [ESC] Beenden");
            g.putString(2, 8, meldung, SGR.BOLD);
            screen.refresh();

            KeyStroke key = screen.readInput();
            KeyType type = key.getKeyType();

            if (type == KeyType.Escape || type == KeyType.EOF) {
                return null;
            } else if (type == KeyType.ArrowUp || type == KeyType.ArrowDown) {
                active = 1 - active;
            } else if (type == KeyType.Backspace && !input[active].isEmpty()) {
                input[active] = input[active].substring(0, input[active].length() - 1);
            } else if (type == KeyType.Character && input[active].length() < 30) {
                input[active] += key.getCharacter();
            } else if (type == KeyType.Enter) {
                if (active == 0) {
                    active = 1;
                    continue;
                }
                for (String[] b : BENUTZER) {
                    if (b[0].equals(input[0]) && b[1].equals(input[1])) {
                        return b[2];
                    }
                }
                meldung = "Benutzername oder Passwort falsch.";
                input[1] = "";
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

    /** Selectionmenu */
    private static int menu(Screen screen, String titel, String... optionen) throws IOException {
        int selected = 0;

        while (true) {
            TextGraphics g = neueSeite(screen, titel);
            for (int i = 0; i < optionen.length; i++) {
                if (i == selected) {
                    g.putString(2, i + 3, "> " + optionen[i], SGR.REVERSE);
                } else {
                    g.putString(2, i + 3, "  " + optionen[i]);
                }
            }
            screen.refresh();

            KeyType type = screen.readInput().getKeyType();

            if (type == KeyType.ArrowUp) {
                selected = (selected - 1 + optionen.length) % optionen.length;
            } else if (type == KeyType.ArrowDown) {
                selected = (selected + 1) % optionen.length;
            } else if (type == KeyType.Enter) {
                return selected;
            } else if (type == KeyType.Escape || type == KeyType.EOF) {
                return -1;
            }
        }
    }
}