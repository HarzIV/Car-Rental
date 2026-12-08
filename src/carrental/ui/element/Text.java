package carrental.ui.element;

import com.googlecode.lanterna.TextColor;

/**
 * A basic text UI-Element. Cannot be selected. Only visual.
 */ 
public class Text extends Element {
    public Text() {
        setSelectable(false);
    }

    @Override 
    public Text setText(String text) {
        super.setText(text);
        return this;
    }

    @Override 
    public Text setTextColor(TextColor color) {
        super.setTextColor(color);
        return this;
    }

    @Override 
    public Text setId(int id) {
        super.setId(id);
        return this;
    }
}
