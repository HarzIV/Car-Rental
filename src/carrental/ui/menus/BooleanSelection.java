package carrental.ui.menus;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import carrental.ui.element.Element;
import carrental.ui.element.Button;
import carrental.ui.element.Title;

public class BooleanSelection {
    public static boolean get(Screen screen, String title, String optionTrue, String optionFalse) {
        UIElementList menu = new UIElementList(new Element[]{
            new Title().setText(title),
            new Button().setText(optionTrue).setId(1),
            new Button().setText(optionFalse).setId(0)
        });

        KeyStroke key = new KeyStroke(KeyType.Unknown);

        try {
            while (key.getKeyType() != KeyType.Escape && key.getKeyType() != KeyType.EOF) {
                Element element = menu.update(screen, key);
                key = screen.readInput();

                if (key.getKeyType() != KeyType.Enter) {
                    continue;
                }

                if (element.getId() == 1) {
                    return true;
                } else {
                    return false;
                }
            }
        }
        catch(Exception e) {
            
        }

        return false;
    }
}
