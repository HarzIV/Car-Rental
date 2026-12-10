package carrental.ui;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import carrental.backend.User;
import carrental.controller.MenuAction;
import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

public class UserMainPage {

    /**
     * This method handles the main menu of every role
     * 
     * @param screen Screen object
     * @param role   session user role. This can be {@code User.Role.ADMIN},
     *               {@code User.Role.EMPLOYEE} or {@code User.Role.CLIENT}
     * @return Desired MenuAction
     * @throws IOException
     */
    public static MenuAction frontpage(Screen screen, User.Role role) throws IOException {
        List<MenuAction> options = new ArrayList<>();
        options.add(MenuAction.SHOW_CARS);

        // Add options depending on the role
        switch (role) {
            case CLIENT:
                break;

            case EMPLOYEE:
                options.add(MenuAction.ADD_CAR);
                options.add(MenuAction.SHOW_LOGS);
                break;

            case ADMIN:
                options.add(MenuAction.CREATE_USER);
                options.add(MenuAction.ADD_CAR);
                options.add(MenuAction.FINANCES);
                options.add(MenuAction.SHOW_LOGS);
                break;

            default:
                return MenuAction.QUIT;
        }
        options.add(MenuAction.LOGOUT);
        options.add(MenuAction.QUIT);
        int selected = 0;

        // Main loop to draw options
        while (true) {
            screen.doResizeIfNecessary();
            screen.clear();
            TextGraphics g = screen.newTextGraphics();
            for (int i = 0; i < options.size(); i++) {
                if (i == selected) {
                    g.putString(2, i + 1, "> " + options.get(i), SGR.REVERSE);
                } else {
                    g.putString(2, i + 1, "  " + options.get(i));
                }
            }
            screen.refresh();

            // handle input
            var key = screen.readInput();
            KeyType type = key == null ? KeyType.EOF : key.getKeyType();
            if (type == KeyType.ArrowUp) {
                selected = (selected - 1 + options.size()) % options.size();
            } else if (type == KeyType.ArrowDown) {
                selected = (selected + 1) % options.size();
            } else if (type == KeyType.Enter) {
                return options.get(selected);
            } else if (type == KeyType.Escape || type == KeyType.EOF) {
                return MenuAction.BACK;
            }
        }
    }
}
