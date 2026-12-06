package carrental.ui.menus;

import com.googlecode.lanterna.screen.Screen;

import carrental.ui.element.Element;
import carrental.ui.element.Option;
import carrental.ui.element.Text;

public class BooleanSelection {
    public static boolean get(Screen screen, String title, String optionTrue, String optionFalse) {
        /*Element res = Selection.get(screen, new Element[] {
            new Text().setText(title), 
            new Option().setText(optionTrue).setId(0), 
            new Option().setText(optionFalse).setId(1)
        }, null);

        return res.getId() == 0;*/

        return false;
    }
}
