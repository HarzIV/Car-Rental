package carrental.ui.element;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

/**
 * A Input field UI-Element. Can be selected.
 */ 
public class Input extends Element {
    protected int maxLength = 30;

    protected StringBuilder input = new StringBuilder();

    @Override 
    public Input setText(String text) {
        super.setText(text);
        return this;
    }

    @Override 
    public Input setTextColor(TextColor color) {
        super.setTextColor(color);
        return this;
    }

    @Override 
    public Input setId(int id) {
        super.setId(id);
        return this;
    }

    /**
     * Set the maximum Length of the user inpu
     * @param maxLength The maximum length
     * @return Returns the current instance
     */
    public Input setMaxLength(int maxLength) {
        this.maxLength = maxLength;
        return this;
    }

    /**
     * Manually set the text of the input.
     * @param text Maximum length is 30 by default, anything longer gets cut.
     *             {@code null} does nothing.
     */
    public Input setInput(String text){
        if (text == null) {
            return this;
        }
        text = (text.length() > maxLength) ? text.substring(0, maxLength) : text;
        this.input = new StringBuilder(text);

        return this;
    }

    /**
     * @return Returns the current user input.
     */
    public String getInput() {
        return input.toString();
    }

    @Override
    public String toString() {
        return super.toString();
    }

    /**    
     * Handles the character input aswell as backspace input
     * 
     * @see carrental.ui.element.Element#update(com.googlecode.lanterna.input.KeyStroke)
     */
    @Override
    public void update(KeyStroke key) {
        if (key == null) {
            return;
        }
        KeyType type = key.getKeyType();

        if (type == KeyType.Backspace && !input.isEmpty()) {
            // removing a character from the current input
            input.deleteCharAt(input.length() - 1);
        } 
        else if (type == KeyType.Character && input.length() < maxLength) {
            // adding a new character to the input
            input.append(key.getCharacter());
        }
    }

    /**
     * Draws the text and the input string as seperate elements
     * 
     * @see carrental.ui.element.Element#drawAt(com.googlecode.lanterna.graphics.TextGraphics, int, int, boolean, int)
     */
    @Override
    public void drawAt(TextGraphics textGraphics, int x, int y, boolean selected, int maxStringLen) {
        int inputOffset = x + toString().length() + 2;
        
        // draw a blinking cursor when selected
        if (selected) {
            textGraphics.putString(inputOffset + getInput().length(), y, "_", SGR.BLINK);
        }

        textGraphics.putString(inputOffset, y, getInput());

        // main draw call
        super.drawAt(textGraphics, x, y, selected, maxStringLen);
    }
}
