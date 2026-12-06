package carrental.ui.element;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public class Input extends Element {
    protected int maxLength = 30;

    protected StringBuilder input = new StringBuilder();

    public Input setText(String text) {
        super.setText(text);
        return this;
    }

    public Input setMaxLength(int maxLength) {
        this.maxLength = maxLength;
        return this;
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
}
