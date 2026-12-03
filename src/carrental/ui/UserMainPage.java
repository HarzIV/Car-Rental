package carrental.ui;

import java.io.IOException;

import carrental.controller.MenuAction;
import carrental.backend.User;
import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

public class UserMainPage {
    public static MenuAction frontpage(Screen screen) throws IOException {
        return frontpage(screen, User.Role.CLIENT);
    }

    public static MenuAction frontpage(Screen screen, User.Role userType) throws IOException {
        String[] options = { "Auto mieten", "Abmelden", "Beenden" };
        MenuAction[] actions = { MenuAction.SHOW_CARS, MenuAction.LOGOUT, MenuAction.QUIT };
        int selected = 0;

        while (true) {
            screen.doResizeIfNecessary();
            screen.clear();
            TextGraphics g = screen.newTextGraphics();
            g.putString(2, 0, "Hauptmenü - " + userType, SGR.BOLD);
            for (int i = 0; i < options.length; i++) {
                if (i == selected) {
                    g.putString(2, i + 1, "> " + options[i], SGR.REVERSE);
                } else {
                    g.putString(2, i + 1, "  " + options[i]);
                }
            }
            screen.refresh();

            var key = screen.readInput();
            KeyType type = key == null ? KeyType.EOF : key.getKeyType();
            if (type == KeyType.ArrowUp) {
                selected = (selected - 1 + options.length) % options.length;
            } else if (type == KeyType.ArrowDown) {
                selected = (selected + 1) % options.length;
            } else if (type == KeyType.Enter) {
                return actions[selected];
            } else if (type == KeyType.Escape || type == KeyType.EOF) {
                return MenuAction.QUIT;
            }
        }
    }
}
