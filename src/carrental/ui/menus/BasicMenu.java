package carrental.ui.menus;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import carrental.ui.element.Element;

/**
 * A Container Class for the UI Elements carrental.ui.element.*. Used to create a basic
 * menu structure in the terminal with little code.
 */ 
public class BasicMenu {
    private List<Element> elements = new ArrayList<>();
    private List<Element> options = new ArrayList<>();
    private int selected = 0;
    private int maxStringLen = 0;
    private boolean open = true;

    /**
     * Creates a list containing all selectable UI-Elements in the elements list
     * and computes the offset for Buttons with additional information.
     * Only called internally when elements are added or removed.
     */
    private void rebuild() {
        options.clear();
        for (Element element : this.elements) {
            if (element.isSelectable()) {
                options.add(element);
            }
        }

        maxStringLen = 0;
        for (Element option : options) {
            maxStringLen = Math.max(maxStringLen, option.toString().length());
        }
    }

    /**
     * Creates a new UIElementList.
     * 
     * @param elements  Any amount of UI-Elements
     */
    public BasicMenu(Element... elements) {
        for (Element element : elements) {
            this.elements.add(element);
        }

        rebuild();
    }

    /**
     * Set the elements of the UIElementList. Overwrites everything.
     * 
     * @param elements  Any amount of UI-Elements
     */
    public void setElements(Element... elements) {
        this.elements.clear();
        options.clear();
        for (Element element : elements) {
            this.elements.add(element);
        }

        rebuild();
    }

    /**
     * Add elements to the UIElementList.
     * 
     * @param elements  Any amount of UI-Elements
     */
    public void addElements(Element... elements) {
        for (Element e : elements) {
            this.elements.add(e);
        }

        rebuild();
    }

    /**
     * Removes the last element of the list.
     * 
     * @param elements  Any amount of UI-Elements
     */
    public void popElement() {
        elements.remove(elements.size() - 1);

        rebuild();
    }

    /**
     * Selects an element of the list.
     * 
     * @param index If the index is less than zero or bigger than the 
     * selectable options length, nothing happens.
     */
    public void select(int index) {
        if (index < 0 || index >= options.size()) {
            return;
        }

        selected = index;
    }

    /**
     * Sets the open flag to true. Only important when using isOpen() and the 
     * list is already closed. An Instance of UIElementList is open by default.
     */
    public void open() {
        open = true;
    }

    /**
     * Sets the open flag to false. Only important when using isOpen().
     */
    public void close() {
        open = false;
    }

    /**
     * Checks the open flag. The flag can be set with open(), close() or 
     * by update() when pressing Escape or closing the window.
     * 
     * @return  Returns the open flag.
     */
    public boolean isOpen() {
        return open;
    }

    /**
     * Handles the whole selection logic and updates the UI-Elements.
     * 
     * @param screen The current terminal window of type com.googlecode.lanterna.screen.Screen.
     * @param key    The currently pressed key of type com.googlecode.lanterna.input.KeyStroke. Result of
     *               screen.readInput() or screen.pollInput().
     * 
     * @return  Returns the currently selected element or {@code null} when theres
     *          no selectable element.
     */
    public Element update(KeyStroke key) {
        // updating only the selected UI-Element.
        if (selected >= 0 && selected < options.size()) {
            options.get(selected).update(key);
        }

        KeyType type = key == null ? KeyType.Unknown : key.getKeyType();

        // selection handling
        if (type == KeyType.ArrowUp) {
            selected = (selected - 1 + options.size()) % options.size();
        } 
        else if (type == KeyType.ArrowDown) {
            selected = (selected + 1) % options.size();
        } 
        else if (type == KeyType.Escape || type == KeyType.EOF) {
            open = false;
        }
        
        // return the selected option
        if (selected >= 0 && selected < options.size()) {
            return options.get(selected);
        }

        // no selectable object or selection out of bounds
        return null;
    }

    /**
     * Draws the Menu
     * 
     * @param screen The current terminal window of type com.googlecode.lanterna.screen.Screen.
     */
    public void draw(Screen screen) throws IOException {
        // hide the cursor by default (if there is no edit field selected)
        screen.setCursorPosition(null);
        
        screen.doResizeIfNecessary();

        //clearing the screen to rerender
        screen.clear();
        
        TextGraphics g = screen.newTextGraphics();

        // draw every element from top to bottom
        for (int i = 0; i < elements.size(); i++) {
            Element element = elements.get(i);

            element.drawAt(g, 2, i + 1, element == options.get(selected), maxStringLen);
        }

        // show the screen
        screen.refresh();
    }
}
