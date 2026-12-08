package carrental.ui.element;

import java.io.Console;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;

public class Element {
    public static final Element NONE = new Element();
    public static final int NO_ID = -1;

    protected String text = "";
    private boolean selectable = true;
    private int id = NO_ID;
    private SGR style = null;
    private TextColor textColor = TextColor.ANSI.DEFAULT;

    private boolean highlighted = false;

    public Element setText(String text) {
        if (text != null) {
            this.text = text;
        }

        return this;
    }

    public Element setId(int id) {
        this.id = id;

        return this;
    }

    protected Element setStyle(SGR style) {
        this.style = style;
        return this;
    }

    protected void setHighlightedOnSelection(boolean val) {
        highlighted = val;
    }

    protected void setSelectable(boolean selectable) {
        this.selectable = selectable;
    }

    public String getText() {
        return toString();
    }

    public Element setTextColor(TextColor color) {
        if (color != null) {
            textColor = color;
        }
        return this;
    }

    public int getId() {
        return id;
    }

    public SGR getStyle() {
        return style;
    }

    public boolean isHighlightedOnSelection() {
        return highlighted;
    }

    public boolean isSelectable() {
        return selectable;
    }

    public TextColor getTextColor() {
        return textColor;
    }

    public void update(KeyStroke key) {

    }

    @Override
    public String toString() {
        return text;
    }

    public void drawAt(TextGraphics textGraphics, int x, int y, boolean selected, int maxStringLen) {
        if (getStyle() != null) {
            textGraphics.enableModifiers(getStyle());
        }
        if (isHighlightedOnSelection() && selected) {
            textGraphics.enableModifiers(SGR.REVERSE);
        }
        textGraphics.setForegroundColor(getTextColor());

        if (isSelectable() && selected) {
            textGraphics.putString(x, y, "> " + toString());
        }
        else if (isSelectable()) {
            textGraphics.putString(x, y, "  " + toString());
        }
        else {
            textGraphics.putString(x, y, toString());
        }

        textGraphics.setForegroundColor(TextColor.ANSI.DEFAULT);
        if (isHighlightedOnSelection() && selected) {
            textGraphics.disableModifiers(SGR.REVERSE);
        }
        if (getStyle() != null) {
            textGraphics.disableModifiers(getStyle());
        }
    }
}
