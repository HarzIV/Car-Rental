package carrental.ui.element;

import java.util.ArrayList;
import java.util.List;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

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

    public Selector setOptions(String... options) {
        this.options.clear();

        for (String option : options) {
            this.options.add(option);
        }

        return this;
    }

    public String getSelectedOption() {
        if (selected < 0 || selected >= options.size()) {
            return "";
        }

        return options.get(selected);
    }

    public int getSelectedIndex() {
        return selected;
    }

    @Override
    public String toString() {
        if (selected < 0 || selected >= options.size()) {
            return "";
        }

        return super.toString() + options.get(selected);
    }
    
    @Override
    public void update(KeyStroke key) {
        if (key == null) {
            return;
        }
        
        KeyType type = key.getKeyType();

        if (options.size() == 0) {
            return;
        }

        switch (type) {
            case ArrowLeft -> {
                selected++;
            }
            case ArrowRight -> {
                selected--;
            }
        }

        if (selected >= options.size()) {
            selected = 0;
        }
        else if (selected < 0) {
            selected = options.size() - 1;
        }
    }
}
