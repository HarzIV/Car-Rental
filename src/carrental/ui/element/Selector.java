package carrental.ui.element;

import java.util.ArrayList;
import java.util.List;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

/**
 * A Selector UI-Element containing different options. Can be selected.
 */ 
public class Selector extends Element {
    private List<String> options = new ArrayList<>();
    private int selected = 0;

    @Override 
    public Selector setText(String text) {
        super.setText(text);

        return this;
    }

    @Override 
    public Selector setId(int id) {
        super.setId(id);

        return this;
    }

    @Override 
    public Selector setTextColor(TextColor color) {
        super.setTextColor(color);
        return this;
    }

    /**
     * Setting the options of the selector. Overwrites everything.
     * @param options Any amount of options as strings.
     * @return Returns the current instance.
     */
    public Selector setOptions(String... options) {
        this.options.clear();

        for (String option : options) {
            this.options.add(option);
        }

        return this;
    }

    /**
     * @return Returns current selected option as a string. If the
     *         selection is out of bounds, an empty string is returned.
     */
    public String getSelectedOption() {
        if (selected < 0 || selected >= options.size()) {
            return "";
        }

        return options.get(selected);
    }

    /**
     * @return Returns the index of the currently selected option.
     */
    public int getSelectedIndex() {
        return selected;
    }

    @Override
    public String toString() {
        return super.toString() + getSelectedOption();
    }
    
    /**    
     * Handles the events for key presses of ArrowLeft and ArrowRight
     * 
     * @see carrental.ui.element.Element#update(com.googlecode.lanterna.input.KeyStroke)
     */
    @Override
    public void update(KeyStroke key) {
        if (key == null) {
            return;
        }
        
        KeyType type = key.getKeyType();

        if (options.size() == 0) {
            return;
        }

        // next option
        switch (type) {
            case ArrowLeft -> {
                selected++;
            }
            case ArrowRight -> {
                selected--;
            }
        }

        // keep the selection in bounds of the options list
        if (selected >= options.size()) {
            selected = 0;
        }
        else if (selected < 0) {
            selected = options.size() - 1;
        }
    }
}
