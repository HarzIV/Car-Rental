package carrental.ui.element;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class Button extends Element {
    public Button() {
        setHighlightedOnSelection(true);
    }

    @Override 
    public Button setText(String text) {
        super.setText(text);
        return this;
    }

    @Override 
    public Button setTextColor(TextColor color) {
        super.setTextColor(color);
        return this;
    }

    @Override 
    public Button setId(int id) {
        super.setId(id);
        return this;
    }
}
