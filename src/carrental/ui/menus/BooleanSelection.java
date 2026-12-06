package carrental.ui.menus;

import com.googlecode.lanterna.screen.Screen;

public class BooleanSelection {
    public static boolean get(Screen screen, String title, String optionTrue, String optionFalse) {
        int res = Selection.get(screen, title, new String[] {optionTrue, optionFalse}, null);

        return res == 0;
    }
}
