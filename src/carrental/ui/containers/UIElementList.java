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

import carrental.controller.MenuAction;
import carrental.ui.elements.UIElement;

public class UIElementList {
    private UIElement[] uiElements;

    private UIElement[] selectableElements;
    private int selected = 0;

    private int paddingX = 2;
    private int paddingY = 1;

    private MenuAction menuAction;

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

    public UIElementList(UIElement[] elements) {
        if (elements != null) {
            this.uiElements = Arrays.copyOf(elements, elements.length);
            setSelectableElements();
        }
    }

    public UIElementList() {

    }

    public UIElementList setElements(UIElement[] elements) {
        if (elements != null) {
            this.uiElements = Arrays.copyOf(elements, elements.length);
            setSelectableElements();
        }

        return this;
    }

    public UIElement[] getSelectableElements() {
        return selectableElements;
    }

    public MenuAction getMenuAction() {
        return menuAction;
    }

    public UIElementList setPaddingX(int p) {
        paddingX = p;

        return this;
    }

    public UIElementList setPaddingY(int p) {
        paddingY = p;

        return this;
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
                //g.enableModifiers(SGR.REVERSE);
                g.putString(paddingX, i + paddingY, "> ");
                uiElements[i].drawAt(g, paddingX + 2, i + paddingY);
                //g.disableModifiers(SGR.REVERSE);
            } else {
                uiElements[i].drawAt(g, paddingX + 2, i + paddingY);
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

        menuAction = null;

        selectableElements[selected].onInput(key);

        KeyType type = key.getKeyType();

        switch (type) {
            case ArrowUp -> {
                nextUp();
            }

            case ArrowDown -> {
                nextDown();
            }

            case Enter -> {
                menuAction = selectableElements[selected].getMenuAction();
            }
            
            case EOF -> {
                menuAction = MenuAction.BACK;
            }
            case Escape -> {
                menuAction = MenuAction.BACK;
            }
        }
    }

    public void onMenuAction(MenuAction action) {

    }
}
