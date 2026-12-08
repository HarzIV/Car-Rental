package carrental.ui.element;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;

/**
 * The basic UI-Element class. Only used as base for the other elements. 
 * No instance can be created.
 */ 
public abstract class Element {
    public static final int DEFAULT_ID = Integer.MIN_VALUE;

    private String text = "";
    private int id = DEFAULT_ID;
    private boolean selectable = true;
    private boolean highlighted = false;
    private TextColor textColor = TextColor.ANSI.DEFAULT;
    private SGR style = null;

    /**
      * Setting the rendered text of the UI-Element.
      * @param text The text as a string. Does nothing for {@code null}.
      * @return Returns the current instance.
      */ 
    public Element setText(String text) {
        if (text != null) {
            this.text = text;
        }

        return this;
    }

    /**
      * Setting the text color of the UI-Element.
      * @param color The textcolor of type com.googlecode.lanterna.TextColor.
      *              Does nothing for {@code null}.
      * @return Returns the current instance.
      */ 
    public Element setTextColor(TextColor color) {
        if (color != null) {
            textColor = color;
        }
        return this;
    }

    /**
      * Sets the id. Can be used to check if this object is selected.
      * @param id The id. The internal id is {@code Element.NO_ID} by by default.
      * @return Returns the current instance.
      */ 
    public Element setId(int id) {
        this.id = id;

        return this;
    }

    /**
      * Set the rendering style of the UI-Element. Only used internally.
      * @param style The style of type com.googlecode.lanterna.SGR.
      *              If {@code null}, the custom styling is removed.
      * @return Returns the current instance.
      */ 
    protected Element setStyle(SGR style) {
        this.style = style;
        return this;
    }

    /**
      * Set the rendering style of the UI-Element. Only used internally.
      * @param val If the element should be highlighted on selection.
      */ 
    protected void setHighlightedOnSelection(boolean val) {
        highlighted = val;
    }

    /**
      * Set whether the UI-Element can be selected. Only used internally.
      * @param selectable If selection should be possible.
      */ 
    protected void setSelectable(boolean selectable) {
        this.selectable = selectable;
    }

    /**
      * @return Returns the rendered text of the UI-Element.
      */ 
    public String getText() {
        return toString();
    }

    /**
      * @return Returns the ID of the UI-Element which was set with setId().
      */ 
    public int getId() {
        return id;
    }

    /**
      * @return Returns the style of the UI-Element of type com.googlecode.lanterna.SGR. 
      * Can be {@code null} if no styling is used.
      */ 
    public SGR getStyle() {
        return style;
    }

    /**
      * @return Returns whether the UI-Element is highlighted on selection or not.
      */ 
    public boolean isHighlightedOnSelection() {
        return highlighted;
    }

    /**
      * @return Returns whether the UI-Element is selectable or not.
      */ 
    public boolean isSelectable() {
        return selectable;
    }

    /**
      * @return Returns the current text color of type com.googlecode.lanterna.TextColor.
      */ 
    public TextColor getTextColor() {
        return textColor;
    }

    /**
      * Updates the UI-Element. Important for interactive UI-Elements.
      * @param key The currently pressed key of type com.googlecode.lanterna.input.KeyStroke.
      */ 
    public void update(KeyStroke key) {

    }

    @Override
    public String toString() {
        return text;
    }

    /**
      * Drawes the UI-Element.
      * @param textGraphics The textGraphics object of type com.googlecode.lanterna.graphics.TextGraphics.
      * @param x            The x position of where to render
      * @param y            The y position of where to render
      * @param selected     Whether the object is currently selected.
      * @param maxStringLen The computed maxStringLength of all UI-Elements in a container so the additional
      *                     information can be shown beautifully.
      */
    public void drawAt(TextGraphics textGraphics, int x, int y, boolean selected, int maxStringLen) {
        if (getStyle() != null) {
            // enable the style
            textGraphics.enableModifiers(getStyle());
        }
        if (isHighlightedOnSelection() && selected) {
            // enable the highlighting
            textGraphics.enableModifiers(SGR.REVERSE);
        }
        // set the UI-Elements text color
        textGraphics.setForegroundColor(getTextColor());

        // drawing
        if (isSelectable() && selected) {
            // for selectable UI-Elements that are selected
            textGraphics.putString(x, y, "> " + toString());
        }
        else if (isSelectable()) {
            // for selectable UI-Elements that are not selected
            textGraphics.putString(x, y, "  " + toString());
        }
        else {
            // for all other UI-Elements
            textGraphics.putString(x, y, toString());
        }

        // resetting the start config
        textGraphics.setForegroundColor(TextColor.ANSI.DEFAULT);
        if (isHighlightedOnSelection() && selected) {
            textGraphics.disableModifiers(SGR.REVERSE);
        }
        if (getStyle() != null) {
            textGraphics.disableModifiers(getStyle());
        }
    }
}
