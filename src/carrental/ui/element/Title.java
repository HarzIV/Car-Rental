package carrental.ui.element;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;

/**
 * A basic title UI-Element. Is basically a text UI-Element but in bold.
 */ 
public class Title extends Text {
    public Title() {
        super();
        // bold
        setStyle(SGR.BOLD);
    }

    @Override 
    public Title setText(String text) {
        super.setText(text);
        return this;
    }

    @Override 
    public Title setTextColor(TextColor color) {
        super.setTextColor(color);
        return this;
    }

    @Override 
    public Title setId(int id) {
        super.setId(id);
        return this;
    }
}
