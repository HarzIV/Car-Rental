package carrental.ui.element;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

/**
 * A Input field UI-Element for floating point numbers. Can be selected.
 */ 
public class FloatingPointInput extends Input {
    public FloatingPointInput() {
        setMaxLength(9);
    }

    @Override 
    public FloatingPointInput setText(String text) {
        super.setText(text);
        return this;
    }

    @Override 
    public FloatingPointInput setTextColor(TextColor color) {
        super.setTextColor(color);
        return this;
    }

    @Override 
    public FloatingPointInput setId(int id) {
        super.setId(id);
        return this;
    }

    @Override 
    public FloatingPointInput setMaxLength(int maxLength) {
        this.maxLength = maxLength;
        return this;
    }

    /**
     * @return Returns the current user input as a double.
     */
    public double getInputAsDouble() {
        return Double.parseDouble(input.toString());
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

        if (type == KeyType.Backspace && !input.isEmpty()) {
            // removing a character from the current input
            input.deleteCharAt(input.length() - 1);
        } 
        else if (type == KeyType.Character && input.length() < maxLength) {
            char c = key.getCharacter();

            // checking if the input is a digit or a comma. Only one comma allowed.

            if (Character.isDigit(c)) {
                input.append(c);
            } 
            else if ((c == '.' || c == ',') && !input.toString().contains(".") && !input.toString().contains(",")) {
                input.append(c);
            }
        }
    }
}
