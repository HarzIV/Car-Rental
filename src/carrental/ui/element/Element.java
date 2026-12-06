package carrental.ui.element;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.input.KeyStroke;

public class Element {
    public static final Element NONE = new Element();
    public static final int NO_ID = -1;

    protected String text = "";
    private boolean selectable = true;
    private int id = NO_ID;
    private SGR style = null;

    private boolean highlighted = false;

    protected Element setStyle(SGR style) {
        this.style = style;
        return this;
    }

    protected void setHighlightedOnSelection(boolean val) {
        highlighted = val;
    }

    public boolean isHighlightedOnSelection() {
        return highlighted;
    }

    public SGR getStyle() {
        return style;
    }

    public Element setId(int id) {
        this.id = id;

        return this;
    }

    public int getId() {
        return id;
    }

    public boolean isSelectable() {
        return selectable;
    }

    protected void setSelectable(boolean selectable) {
        this.selectable = selectable;
    }

    public void update(KeyStroke key) {

    }

    public Element setText(String text) {
        if (text != null) {
            this.text = text;
        }

        return this;
    }

    public String getText() {
        return toString();
    }

    @Override
    public String toString() {
        return text;
    }
}
