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
    
    public String getInput() {
        return input;
    }

    @Override
    public String toString() {
        return super.toString() + input;
    }
}
