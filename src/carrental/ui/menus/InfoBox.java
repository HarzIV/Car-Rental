package carrental.ui.menus;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import carrental.ui.element.Button;
import carrental.ui.element.Element;
import carrental.ui.element.Text;
import carrental.ui.element.Title;

/**
 * A class containing a simple info box UI. Call InfoBox.show(...).
 */ 
public class InfoBox {
    /**
      * Opens a new screen with an info. Returns when done selecting.
      * 
      * @param screen The current terminal window of type com.googlecode.lanterna.screen.Screen.
      * @param title  The title of the selection screen.
      * @param info   The info text.
      */ 
    public static void show(Screen screen, String title, String info) {

        // Creating the UI
        BasicMenu menu = new BasicMenu(new Element[]{
            new Title().setText(title)
        });

        // adding the info text
        for (String infoPart : info.split("\n")) {
            menu.addElements(new Text().setText(infoPart));
        }

        // adding the confirm button
        menu.addElements(
            new Text(),
            new Button().setText("Ok")
        );

        KeyStroke key = new KeyStroke(KeyType.Unknown);

        try {
            // only exits when a selection is done or the program ends
            while (menu.isOpen()) {
                menu.draw(screen);

                key = screen.readInput();
                menu.update(key);

                if (key.getKeyType() == KeyType.Enter) {
                    menu.close();
                }
            }
        }
        catch(Exception e) {
            
        }
    }
}
