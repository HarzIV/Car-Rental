package carrental.ui.element;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

/**
 * A Input field UI-Element for integers. Can be selected.
 */ 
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

    @Override 
    public IntegerInput setMaxLength(int maxLength) {
        this.maxLength = maxLength;
        return this;
    }

    /**
     * @return Returns the current user input as an integer.
     */
    public int getInputAsInt() {
        return Integer.parseInt(input.toString());
    }

    /**    
     * Handles the character input aswell as backspace input
     * 
     * @see carrental.ui.element.Input#update(com.googlecode.lanterna.input.KeyStroke)
     */
    @Override
    public void update(KeyStroke key) {
        if (key == null) {
            return;
        }

        KeyType type = key.getKeyType();

        // removing a character from the current input
        if (type == KeyType.Backspace && !input.isEmpty()) {
            input.deleteCharAt(input.length() - 1);
        } 
        else if (type == KeyType.Character && input.length() < maxLength) {
            char c = key.getCharacter();

            // checking if the input is a digit
            if (Character.isDigit(c)) {
                input.append(c);
            }
        }
    }
}
