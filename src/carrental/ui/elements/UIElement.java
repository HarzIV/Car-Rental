package carrental.ui.elements;

import java.io.IOException;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;

public abstract class UIElement {
    private boolean selectable = false;

    public void setSelectable(boolean val) {
        selectable = val;
    }

    public boolean isSelectable() {
        return selectable;
    }

    public void onInput(KeyStroke key) {

    }

    public void drawAt(Screen screen, int x, int y) throws IOException {

    }
}
