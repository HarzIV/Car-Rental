package carrental.ui.containers;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedList;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import carrental.ui.elements.UIElement;

public class Container {
    private UIElement[] uiElements;

    private UIElement[] selectableElements;
    private int selected = 0;

    private int padding = 2;

    private void setSelectableElements() {
        LinkedList<UIElement> list = new LinkedList<>();
        for (UIElement e : uiElements) {
            if (e.isSelectable()) {
                list.add(e);
            }
        }

        selectableElements = new UIElement[list.size()];

        list.toArray(selectableElements);
    }

    public Container(UIElement[] elements) {
        if (elements != null) {
            this.uiElements = Arrays.copyOf(elements, elements.length);
            setSelectableElements();
        }
    }

    public Container() {

    }

    public void setElements(UIElement[] elements) {
        if (elements != null) {
            this.uiElements = Arrays.copyOf(elements, elements.length);
            setSelectableElements();
        }
    }

    public void setPadding(int p) {
        padding = p;
    }

    public void show(Screen screen) throws IOException {
        if (screen == null || uiElements == null || uiElements.length == 0) {
            return;
        }

        screen.doResizeIfNecessary();
        screen.clear();

        TextGraphics g = screen.newTextGraphics();

        for (int i = 0; i < uiElements.length; i++) {
            g.setForegroundColor(TextColor.ANSI.DEFAULT);

            if (selectableElements.length > 0 && selectableElements[selected] == uiElements[i]) {
                g.putString(padding, i + 1, "> " + uiElements[i], SGR.REVERSE);
            } else {
                g.putString(padding, i + 1, "  " + uiElements[i]);
            }
        }

        screen.refresh();
    }

    public void nextDown() {
        selected++;
        if (selected >= selectableElements.length) {
            selected = 0;
        }
    }

    public void nextUp() {
        selected--;
        if (selected < 0) {
            selected = selectableElements.length - 1;
        }
    }

    public void update(KeyStroke key) {
        if (key == null || uiElements == null || selectableElements.length == 0) {
            return;
        }

        if (selected < 0 || selected >= selectableElements.length) {
            return;
        }

        KeyType type = key.getKeyType();

        switch (type) {
            case ArrowUp -> {
                nextUp();
            }

            case ArrowDown -> {
                nextDown();
            }
        }
    }
}
