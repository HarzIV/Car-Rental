package carrental.ui.element;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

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

    public Input setMaxLength(int maxLength) {
        this.maxLength = maxLength;
        return this;
    }

    /**
     * Manually set the text of the input.
     * @param text Maximum length is 30, anything longer gets cut.
     */
    public Input setInput(String text){
        if (text == null) {
            return this;
        }
        text = (text.length() > maxLength) ? text.substring(0, maxLength) : text;
        this.input = new StringBuilder(text);

        return this;
    }

    public String getInput() {
        return input.toString();
    }

    @Override
    public String toString() {
        return super.toString() + input.toString();
    }

    @Override
    public void update(KeyStroke key) {
        if (key == null) {
            return;
        }
        KeyType type = key.getKeyType();

        if (type == KeyType.Backspace && !input.isEmpty()) {
            input.deleteCharAt(input.length() - 1);
        } 
        else if (type == KeyType.Character && input.length() < maxLength) {
            input.append(key.getCharacter());
        }
    }

    @Override
    public void drawAt(TextGraphics textGraphics, int x, int y, boolean selected, int maxStringLen) {
        if (selected) {
            textGraphics.putString(x + toString().length() + 2, y, "_", SGR.BLINK);
        }

        super.drawAt(textGraphics, x, y, selected, maxStringLen);
    }
}
