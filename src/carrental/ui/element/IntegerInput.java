package carrental.ui.element;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public class IntegerInput extends Input {
    public IntegerInput() {
        setMaxLength(9);
    }

    @Override 
    public IntegerInput setText(String text) {
        super.setText(text);
        return this;
    }

    @Override 
    public IntegerInput setTextColor(TextColor color) {
        super.setTextColor(color);
        return this;
    }

    @Override 
    public IntegerInput setId(int id) {
        super.setId(id);

        return this;
    }

    public IntegerInput setMaxLength(int maxLength) {
        this.maxLength = maxLength;
        return this;
    }

    public int getInputAsInt() {
        return Integer.parseInt(input.toString());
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
            char c = key.getCharacter();

            if (Character.isDigit(c)) {
                input.append(c);
            }
        }
    }
}
