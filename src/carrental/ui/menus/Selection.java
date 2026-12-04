package carrental.ui.menus;

import org.w3c.dom.Text;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

public class Selection {
    public static final int NO_SELECTION = -1;

    public static int select(Screen screen, String title, String[] options) {
        return select(screen, title, options, null);
    }

    public static int select(Screen screen, String title, String[] options, String[] additionalInfo) {
        int selected = 0;

        int maxStringLen = 0;
        for (String option : options) {
            maxStringLen = Math.max(maxStringLen, option.length());
        }

        try {
            while (true) {
                screen.doResizeIfNecessary();
                screen.clear();
                TextGraphics g = screen.newTextGraphics();
                g.putString(2, 0, title, SGR.BOLD);
                for (int i = 0; i < options.length; i++) {
                    g.setForegroundColor(TextColor.ANSI.DEFAULT);
                    if (i == selected) {
                        g.putString(2, i + 1, "> " + options[i], SGR.REVERSE);
                    } else {
                        g.putString(2, i + 1, "  " + options[i]);
                    }

                    if (additionalInfo != null) {
                        g.setForegroundColor(TextColor.ANSI.BLACK_BRIGHT);
                        g.putString(6 + maxStringLen, i + 1, additionalInfo[i]);
                    }
                }
                screen.refresh();

                var key = screen.readInput();
                KeyType type = key == null ? KeyType.EOF : key.getKeyType();
                if (type == KeyType.ArrowUp) {
                    selected = (selected - 1 + options.length) % options.length;
                } else if (type == KeyType.ArrowDown) {
                    selected = (selected + 1) % options.length;
                } else if (type == KeyType.Enter) {
                    return selected;
                } else if (type == KeyType.Escape || type == KeyType.EOF) {
                    return NO_SELECTION;
                }
            }
        }
        catch (Exception e) {
            return NO_SELECTION;
        }
    }
}
