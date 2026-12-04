package carrental.ui.elements;

import java.util.Arrays;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public class Selector extends UIElement {
    private String[] elements;
    private int index = 0;

    public Selector() {
        setSelectable(true);
    }

    public Selector(String[] elements) {
        this.elements = Arrays.copyOf(elements, elements.length);
        setSelectable(true);
    }

    public Selector setElements(String[] elements) {
        this.elements = Arrays.copyOf(elements, elements.length);
        
        return this;
    }

    public void setSelected(int i) {
        if (i < 0 || i >= elements.length) {
            return;
        }

        index = i;
    }

    public void nextRight() {
        index++;
        if (index >= elements.length) {
            index = 0;
        }
    }

    public void nextLeft() {
        index--;
        if (index < 0) {
            index = elements.length - 1;
        }
    }

    @Override
    public void onInput(KeyStroke key) {
        if (key == null || elements == null || elements.length == 0) {
            return;
        }

        KeyType type = key.getKeyType();

        switch (type) {
            case ArrowLeft -> {
                nextLeft();
            }

            case ArrowRight -> {
                nextRight();
            }
        }
    }

    @Override
    public String toString() {
        if (elements == null || elements.length == 0) {
            return "";
        }

        if (index < 0 || index >= elements.length) {
            return "";
        }

        return elements[index];
    }
}
