package carrental.ui.element;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public class FloatingPointInput extends Input {
    public FloatingPointInput() {
        setMaxLength(9);
    }

    public FloatingPointInput setText(String text) {
        super.setText(text);
        return this;
    }

    public FloatingPointInput setMaxLength(int maxLength) {
        this.maxLength = maxLength;
        return this;
    }

    public double getInputAsDouble() {
        return Double.parseDouble(input.toString());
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
            else if ((c == '.' || c == ',') && !input.toString().contains(".") && !input.toString().contains(",")) {
                input.append(c);
            }
        }
    }
}
