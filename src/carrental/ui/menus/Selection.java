package carrental.ui.menus;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import org.w3c.dom.Text;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import carrental.ui.element.Element;
import carrental.ui.element.OptionWithPreview;

public class Selection {
    private int selected = 0;

    private List<Element> elements = new ArrayList<>();

    private List<Element> options = new ArrayList<>();
    private int maxStringLen = 0;

    private void rebuild() {
        options.clear();
        for (Element element : this.elements) {
            if (element.isSelectable()) {
                options.add(element);
            }
        }

        maxStringLen = 0;
        for (Element option : options) {
            maxStringLen = Math.max(maxStringLen, option.toString().length());
        }
    }

    public Selection(Element... elements) {
        for (Element element : elements) {
            this.elements.add(element);
        }

        rebuild();
    }

    public void setElements(Element... elements) {
        this.elements.clear();
        options.clear();
        for (Element element : elements) {
            this.elements.add(element);
        }

        rebuild();
    }

    public void addElements(Element... elements) {
        for (Element e : elements) {
            this.elements.add(e);
        }

        rebuild();
    }

    public void popElement() {
        elements.remove(elements.size() - 1);
    }

    public Element get(Screen screen, KeyStroke key) throws IOException {
        options.get(selected).update(key);

        KeyType type = key == null ? KeyType.Unknown : key.getKeyType();

        if (type == KeyType.ArrowUp) {
            selected = (selected - 1 + options.size()) % options.size();
        } 
        else if (type == KeyType.ArrowDown) {
            selected = (selected + 1) % options.size();
        } 
        
        screen.doResizeIfNecessary();
        screen.clear();
        
        TextGraphics g = screen.newTextGraphics();

        for (int i = 0; i < elements.size(); i++) {
            Element element = elements.get(i);

            g.setForegroundColor(TextColor.ANSI.DEFAULT);

            if (element == options.get(selected)) {
                if (element.isHighlightedOnSelection()) {
                    g.putString(2, i + 1, "> " + elements.get(i), SGR.REVERSE);
                }
                else {
                    g.putString(2, i + 1, "> " + elements.get(i));
                }
            } 
            else if (elements.get(i).isSelectable()) {
                g.putString(2, i + 1, "  " + elements.get(i));
            } 
            else {
                SGR style = elements.get(i).getStyle();
                if (style != null) {
                    g.putString(2, i + 1, elements.get(i).toString(), style);
                } else {
                    g.putString(2, i + 1, elements.get(i).toString());
                }
            }
            if (elements.get(i) instanceof OptionWithPreview && elements.get(i).isSelectable()) {
                g.setForegroundColor(TextColor.ANSI.BLACK_BRIGHT);
                g.putString(6 + maxStringLen, i + 1, ((OptionWithPreview)elements.get(i)).getPreview());
            }
        }

        screen.refresh();
        
        if (selected >= 0 && selected < options.size()) {
            return options.get(selected);
        }

        return Element.NONE;
    }
}
