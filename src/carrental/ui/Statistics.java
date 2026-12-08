package carrental.ui;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import carrental.backend.User;
import carrental.backend.json.AdminRepository;
import carrental.controller.MenuAction;
import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;


public class Statistics {
    public static MenuAction show(Screen screen, User.Role role) throws IOException {
        // Employees should only see the stats from employees.json with their username
        List<MenuAction> options = new ArrayList<>();

        switch (role) {
            case ADMIN:
                options.add(MenuAction.SHOW_EMPLOYEES);
                break;

            default:
                break;
        }

        int selected = 0;

        while (true) {
            screen.doResizeIfNecessary();
            screen.clear();
            TextGraphics tg = screen.newTextGraphics();
            int width = screen.getTerminalSize().getColumns();

            // Drei Zeilen statischer Text
            tg.putString(0, 0, "Autovermietung - Statistiken");
            tg.putString(0, 1, "Umsatz: " + AdminRepository.getTotalRevenue() + " €");
            tg.putString(0, 2, "Ausgaben: " + AdminRepository.getTotalExpenditures() + " €");

            // Zeile 3 bleibt leer (Absatz), Zeile 4 ist die Trennlinie
            tg.putString(0, 4, "=".repeat(width));

            // Optionen ab Zeile 5
            for (int i = 0; i < options.size(); i++) {
                String label = options.get(i).name();

                if (i == selected) {
                    tg.putString(0, 5 + i, "> " + label, SGR.REVERSE);
                } else {
                    tg.putString(0, 5 + i, "  " + label);
                }
            }

            screen.refresh();

            KeyStroke key = screen.readInput();

            if (key.getKeyType() == KeyType.Escape || key.getKeyType() == KeyType.EOF) {
                return null;
            }

            // Ohne Optionen gibt es nichts auszuwählen
            if (options.isEmpty()) {
                continue;
            }

            if (key.getKeyType() == KeyType.ArrowUp) {
                selected = (selected - 1 + options.size()) % options.size();
            } else if (key.getKeyType() == KeyType.ArrowDown) {
                selected = (selected + 1) % options.size();
            } else if (key.getKeyType() == KeyType.Enter) {
                return options.get(selected);
            }
        }
    }
}