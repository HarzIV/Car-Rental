package carrental.ui.menus;

import java.io.IOException;
import java.util.Optional;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import carrental.backend.PriceRange;

public class PriceSpanInput {
    private static PriceRange selectPriceRange(Screen screen) throws IOException {
        double[] prices = new double[2];
        StringBuilder input = new StringBuilder();

        int current = 0;

        while (true) {
            draw(screen, current, input, prices);

            KeyStroke key = screen.readInput();

            if (key == null) continue;

            KeyType type = key.getKeyType();

            if (type == KeyType.Escape) {
                return null;
            }

            if (type == KeyType.Enter) {
                if (input.length() == 0) continue;

                try {
                    double value = Double.parseDouble(
                            input.toString().replace(',', '.')
                    );

                    if (!Double.isFinite(value) || value < 0) {
                        continue;
                    }

                    if (current == 0) {
                        prices[0] = value;
                        current = 1;
                        input.setLength(0);
                    } else {
                        if (value <= prices[0]) {
                            continue;
                        }

                        prices[1] = value;

                        return new PriceRange(prices[0], prices[1]);
                    }

                } catch (NumberFormatException ignored) {
                    // Invalid number
                }

                continue;
            }

            if (type == KeyType.Backspace) {
                if (input.length() > 0) {
                    input.deleteCharAt(input.length() - 1);
                }
                continue;
            }

            if (type == KeyType.Character) {
                char c = key.getCharacter();

                if (Character.isDigit(c)) {
                    input.append(c);
                } else if ((c == '.' || c == ',') && !input.toString().contains(".") && !input.toString().contains(",")) {
                    input.append(c);
                }
            }
        }
    }

    private static void draw(Screen screen, int current, StringBuilder input, double[] prices) throws IOException {
        screen.clear();

        TextGraphics g = screen.newTextGraphics();

        int paddingX = 2;
        int paddingY = 0;

        g.setForegroundColor(TextColor.ANSI.WHITE);
        g.enableModifiers(SGR.BOLD);
        g.putString(paddingX, paddingY, "PREISSPANNE AUSWÄHLEN");
        g.disableModifiers(SGR.BOLD);

        g.putString(paddingX, paddingY + 1, "Geben Sie die Preise in Euro (€) ein.");

        g.setForegroundColor(current == 0 ? TextColor.ANSI.GREEN : TextColor.ANSI.WHITE);

        g.putString(paddingX, paddingY + 3, "Minimum Preis:");

        if (current == 0) {
            g.setForegroundColor(TextColor.ANSI.GREEN);
            g.putString(paddingX, paddingY + 4, "€ " + input + "_");
        } else {
            g.setForegroundColor(TextColor.ANSI.WHITE);
            g.putString(paddingX, paddingY + 4, "€ " + prices[0]);
        }

        g.setForegroundColor(current == 1 ? TextColor.ANSI.GREEN : TextColor.ANSI.WHITE);

        g.putString(paddingX, paddingY + 6, "Maximum Preis:");

        if (current == 1) {
            g.setForegroundColor(TextColor.ANSI.GREEN);
            g.putString(paddingX, paddingY + 7, "€ " + input + "_");
        } else {
            g.setForegroundColor(TextColor.ANSI.WHITE);
            g.putString(paddingX, paddingY + 7, "€ --");
        }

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

    public static PriceRange select(Screen screen) {
        try {
            return selectPriceRange(screen);
        }
        catch (Exception e) {
            return null;
        }
    }
}
