package carrental.ui.elements;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.gui2.menu.Menu;
import com.googlecode.lanterna.input.KeyStroke;

import carrental.controller.MenuAction;

public abstract class UIElement {
    private boolean selectable = false;
    private TextColor color;
    private SGR modifier;
    private int padding;

    private MenuAction menuAction;

    public UIElement setSelectable(boolean val) {
        selectable = val;

        return this;
    }

    public UIElement setMenuAction(MenuAction action) {
        menuAction = action;

        return this;
    }

    public MenuAction getMenuAction() {
        return menuAction;
    }

    public boolean isSelectable() {
        return selectable;
    }

    public void onInput(KeyStroke key) {

    }

    public UIElement setPadding(int p) {
        this.padding = p;
        return this;
    }

    public int getPadding() {
        return padding;
    }

    public UIElement setTextColor(TextColor color) {
        this.color = color;
        return this;
    }

    public TextColor getTextColor() {
        return color;
    }

    public UIElement setModifier(SGR modifier) {
        this.modifier = modifier;
        return this;
    }

    public SGR getModifier() {
        return modifier;
    }

    public int drawAt(TextGraphics g, int x, int y) {
        if (color != null) {
            g.setForegroundColor(color);
        }
        else {
            g.setForegroundColor(TextColor.ANSI.DEFAULT);
        }

        if (modifier != null) {
            g.enableModifiers(modifier);
        }

        String str = toString();
        int len = str.length();

        g.putString(x + padding, y, str);

        if (modifier != null) {
            g.disableModifiers(modifier);
        }

        return x + len;
    }
}
