package carrental.ui.element;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public class Input extends Element {
    private int maxLength = 30;

    private String input = "";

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
            input = input.substring(0, input.length() - 1);
        } else if (type == KeyType.Character && input.length() < maxLength) {
            input += key.getCharacter();
        }
    }

    /**
     * Manually set the text of the input.
     * @param text Maximum length is 30, anything longer gets cut.
     */
    public void setInput(String text){
        text = (text.length() > maxLength) ? text.substring(0, maxLength) : text;
        this.input = text;
    }
    
    public String getInput() {
        return input;
    }

    @Override
    public String toString() {
        return super.toString() + input;
    }
}
