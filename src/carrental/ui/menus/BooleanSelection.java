package carrental.ui.menus;

import com.googlecode.lanterna.screen.Screen;

public class BooleanSelection {
    public static boolean select(Screen screen, String title, String optionTrue, String optionFalse) {
        int res = Selection.select(screen, title, new String[] {optionTrue, optionFalse}, null);

        return res == 0;
    }
}
