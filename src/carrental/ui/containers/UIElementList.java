package carrental.ui.containers;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.ArrayList;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import carrental.controller.MenuAction;
import carrental.controller.AppController;
import carrental.ui.elements.Tuple;
import carrental.ui.elements.UIElement;

public class UIElementList {
    private ArrayList<UIElement> uiElements = new ArrayList<>();

    private ArrayList<UIElement> selectableElements = new ArrayList<>();
    private int selected = 0;

    private int paddingX = 2;
    private int paddingY = 1;

    private Runnable function;

    private void setSelectableElements() {
        selectableElements.clear();

        for (UIElement e : uiElements) {
            if (e.isSelectable()) {
                selectableElements.add(e);
            }
        }
    }

    public UIElementList(UIElement... elements) {
        if (elements != null) {
            for (UIElement e : elements) {
                uiElements.add(e);
            }
            setSelectableElements();
        }
    }

    public UIElementList() {

    }

    public UIElementList setElements(UIElement... elements) {
        uiElements.clear();

        if (elements != null) {
            for (UIElement e : elements) {
                uiElements.add(e);
            }
            setSelectableElements();
        }

        return this;
    }

    public UIElementList addElement(UIElement element) {
        if (element != null) {
            uiElements.add(element);
            setSelectableElements();
        }

        return this;
    }

    public ArrayList<UIElement> getSelectableElements() {
        return selectableElements;
    }

    public UIElementList setPaddingX(int p) {
        paddingX = p;

        return this;
    }

    public UIElementList setPaddingY(int p) {
        paddingY = p;

        return this;
    }

    public UIElementList onEnter(Runnable func) {
        function = func;

        return this;
    }

    public void show(Screen screen) throws IOException {
        if (screen == null || uiElements.size() == 0) {
            return;
        }

        screen.doResizeIfNecessary();
        screen.clear();

        TextGraphics g = screen.newTextGraphics();

        int offset = 0;

        for (UIElement e : uiElements) {
            offset = Math.max(e.getStringLength(), offset);
        }
        offset += 2;

        for (UIElement e : uiElements) {
            if (e instanceof Tuple) {
                Tuple t = (Tuple)e;
                t.setOffset(offset);
            }
        }

        for (int i = 0; i < uiElements.size(); i++) {
            g.setForegroundColor(TextColor.ANSI.DEFAULT);

            if (selectableElements.size() > 0 && selectableElements.get(selected) == uiElements.get(i)) {
                //g.enableModifiers(SGR.REVERSE);
                g.putString(paddingX, i + paddingY, "> ");
                uiElements.get(i).drawAt(g, paddingX + 2, i + paddingY);
                //g.disableModifiers(SGR.REVERSE);
            } else {
                uiElements.get(i).drawAt(g, paddingX + 2, i + paddingY);
            }
        }

        screen.refresh();
    }

    public void nextDown() {
        selected++;
        if (selected >= selectableElements.size()) {
            selected = 0;
        }
    }

    public void nextUp() {
        selected--;
        if (selected < 0) {
            selected = selectableElements.size() - 1;
        }
    }

    public void update(KeyStroke key) {
        if (key == null) {
            return;
        }

        UIElement current = null;

        if (key != null && selectableElements.size() != 0 && selected >= 0 && selected < selectableElements.size()) {
            current = selectableElements.get(selected);
        }

        if (current != null) {
            current.onInput(key);
        }

        KeyType type = key.getKeyType();

        switch (type) {
            case ArrowUp -> {
                nextUp();
            }

            case ArrowDown -> {
                nextDown();
            }

            case Enter -> {
                if (current != null) {
                    Runnable func = current.getFunction();
                    
                    if (func != null) {
                        func.run();
                    }

                    if (this.function != null) {
                        this.function.run();
                    }
                }
            }
            
            case EOF -> {
                AppController.pushAction(MenuAction.BACK);
            }
            case Escape -> {
                AppController.pushAction(MenuAction.BACK);
            }
        }
    }
}
