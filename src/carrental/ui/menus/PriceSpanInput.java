package carrental.ui.menus;

import java.io.IOException;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import carrental.backend.PriceRange;

/**
 * Contains get() to get a price span selection screen. 
 * Independent of the other UI-Element classes.
 */
public class PriceSpanInput {
    /**
      * The main method for selecting the price range.
      * @param screen  The current terminal screen of type com.googlecode.lanterna.screen.Screen.
      * @return Returns a price range of type PriceRange.
      */
    private static PriceRange selectPriceRange(Screen screen) throws IOException {
        // prices
        double[] prices = new double[2];
        // user input
        StringBuilder input = new StringBuilder();

        int current = 0;

        while (true) {
            // drawing the screen
            draw(screen, current, input, prices);

            KeyStroke key = screen.readInput();

            if (key == null) continue;

            KeyType type = key.getKeyType();

            if (type == KeyType.Escape || type == KeyType.EOF) {
                // exiting the selection
                return null;
            }

            if (type == KeyType.Enter) {
                if (input.length() == 0) continue;

                // something is inputted.
                // if the input is a double value, it either switches to the next input
                // or returns the range.

                try {
                    double value = Double.parseDouble(
                            input.toString().replace(',', '.')
                    );

                    if (!Double.isFinite(value) || value < 0) {
                        continue;
                    }

                    if (current == 0) {
                        // switching to next input
                        prices[0] = value;
                        current = 1;
                        input.setLength(0);
                    } else {
                        if (value <= prices[0]) {
                            // second price has to be greater than the first price
                            continue;
                        }

                        prices[1] = value;

                        // valid price range
                        return new PriceRange(prices[0], prices[1]);
                    }

                } catch (NumberFormatException ignored) {
                    // Invalid number
                }

                continue;
            }

            // removing characters from the input
            if (type == KeyType.Backspace) {
                if (input.length() > 0) {
                    input.deleteCharAt(input.length() - 1);
                }
                continue;
            }

            // appending characters to the input
            if (type == KeyType.Character) {
                char c = key.getCharacter();

                // has to be a digit and is only allowed to contain maximum of one comma.
                if (Character.isDigit(c)) {
                    input.append(c);
                } else if ((c == '.' || c == ',') && !input.toString().contains(".") && !input.toString().contains(",")) {
                    input.append(c);
                }
            }
        }
    }

    /**
      * Drawing the price selector.
      * @param screen  The current terminal screen of type com.googlecode.lanterna.screen.Screen.
      * @param current The current input field. {@code 0} is the first one, {@code 1} is the second one.
      * @param input   The current user input.
      * @param prices  An array of two elements for the prices.
      */
    private static void draw(Screen screen, int current, StringBuilder input, double[] prices) throws IOException {
        screen.clear();

        TextGraphics g = screen.newTextGraphics();

        final int paddingX = 2;
        final int paddingY = 0;

        // title
        g.setForegroundColor(TextColor.ANSI.WHITE);
        g.enableModifiers(SGR.BOLD);
        g.putString(paddingX, paddingY, "PREISSPANNE AUSWÄHLEN");
        g.disableModifiers(SGR.BOLD);

        // explanation
        g.putString(paddingX, paddingY + 1, "Geben Sie die Preise in Euro (€) ein.");

        g.setForegroundColor(current == 0 ? TextColor.ANSI.GREEN : TextColor.ANSI.WHITE);

        // minimum price rendering
        g.putString(paddingX, paddingY + 3, "Minimum Preis:");
        if (current == 0) {
            g.setForegroundColor(TextColor.ANSI.GREEN);
            g.putString(paddingX, paddingY + 4, "€ " + input + "_");
        } else {
            g.setForegroundColor(TextColor.ANSI.WHITE);
            g.putString(paddingX, paddingY + 4, "€ " + prices[0]);
        }

        g.setForegroundColor(current == 1 ? TextColor.ANSI.GREEN : TextColor.ANSI.WHITE);

        // maximum price rendering
        g.putString(paddingX, paddingY + 6, "Maximum Preis:");
        if (current == 1) {
            g.setForegroundColor(TextColor.ANSI.GREEN);
            g.putString(paddingX, paddingY + 7, "€ " + input + "_");
        } else {
            g.setForegroundColor(TextColor.ANSI.WHITE);
            g.putString(paddingX, paddingY + 7, "€ --");
        }

        // the information below
        g.setForegroundColor(TextColor.ANSI.YELLOW);
        g.putString(paddingX, paddingY + 9, "Enter: Bestätigen");
        g.putString(paddingX, paddingY + 10, "Backspace: Löschen");
        g.putString(paddingX, paddingY + 11, "ESC: Zurück");

        if (current == 1) {
            g.setForegroundColor(TextColor.ANSI.RED);
            g.putString(paddingX, paddingY + 13, "Das Maximum muss größer als das Minimum sein!");
        }

        screen.refresh();
    }

    /**
      * Select a price range. Returns when user is done selecting.
      * @param screen The current terminal screen of type com.googlecode.lanterna.screen.Screen.
      * @return Returns either the price range of type PriceRange, or {@code null}, if an exception 
      *         occurs or the menu is closed with Escape or EOF.
      */
    public static PriceRange get(Screen screen) {
        try {
            return selectPriceRange(screen);
        }
        catch (Exception e) {
            return null;
        }
    }
}
