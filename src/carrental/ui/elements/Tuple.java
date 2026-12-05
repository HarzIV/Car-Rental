package carrental.ui.elements;

import java.util.ArrayList;
import java.util.LinkedList;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;

public class Tuple extends UIElement {
    private static final int NO_OFFSET = -1;

    private ArrayList<UIElement> uiElements = new ArrayList<>();
    private int offset = NO_OFFSET;

    public Tuple(UIElement... elements) {
        for (UIElement e : elements) {
            uiElements.add(e);
        }
    }

    public Tuple() {

    }

    public Tuple addElements(UIElement... elements) {
        for (UIElement e : elements) {
            uiElements.add(e);
        }

        return this;
    }

    public UIElement get(int i) {
        if (i < 0 || i >= uiElements.size()) {
            return null;
        }

        return uiElements.get(i);
    }

    public int size() {
        return uiElements.size();
    }

    public Tuple setOffset(int x) {
        offset = x;

        return this;
    }

    @Override
    public int getStringLength() {
        int max = 0;
        for (UIElement e : uiElements) {
            max = Math.max(e.getStringLength(), max);
        }

        return max;
    }

    @Override
    public void onInput(KeyStroke key) {
        for (UIElement e : uiElements) {
            e.onInput(key);
        }
    }

    @Override
    public int drawAt(TextGraphics g, int x, int y) {
        if (offset == NO_OFFSET) {
            int cur = x;
            for (UIElement e : uiElements) {
                cur = e.drawAt(g, cur, y) + 1;
            }

            return cur;
        }
        else {
            int i = 0;
            for (UIElement e : uiElements) {
                e.drawAt(g, x + offset * i, y);
                i++;
            }

            return x + offset * i;
        }
    }
}
