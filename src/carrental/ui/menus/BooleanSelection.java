package carrental.ui.menus;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import carrental.ui.element.Element;
import carrental.ui.element.Button;
import carrental.ui.element.Title;

/**
 * A class containing a simple selection between two options. Call BooleanSelection.get(...).
 */ 
public class BooleanSelection {
    /**
      * Opens a new menu page with the option of selecting two different items.
      * Returns when done selecting.
      * 
      * @param screen      The current terminal window of type com.googlecode.lanterna.screen.Screen.
      * @param title       The title of the selection screen.
      * @param optionTrue  The first option.
      * @param optionFalse The second option.
      * 
      * @return Returns {@code true}, if the first option {@code optionTrue} was selected and 
      * {@code false}, if the second option {@code optionFalse} was selected.
      */ 
    public static boolean get(Screen screen, String title, String optionTrue, String optionFalse) {

        // Creating the UI
        BasicMenu menu = new BasicMenu(new Element[]{
            new Title().setText(title),
            new Button().setText(optionTrue).setId(1),
            new Button().setText(optionFalse).setId(0)
        });

        KeyStroke key = new KeyStroke(KeyType.Unknown);

        try {
            // only exits when a selection is done or the program ends
            while (key.getKeyType() != KeyType.EOF) {
                menu.draw(screen);

                key = screen.readInput();
                Element element = menu.update(key);

                if (key.getKeyType() != KeyType.Enter) {
                    continue;
                }

                if (element.getId() == 1) {
                    // optionTrue was selected
                    return true;
                } else {
                    // optionFalse was selected
                    return false;
                }
            }
        }
        catch(Exception e) {
            
        }

        // never reached if everything works properly
        return false;
    }
}
