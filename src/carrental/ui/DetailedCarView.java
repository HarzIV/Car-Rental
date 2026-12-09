package carrental.ui;

import java.io.IOException;
import java.util.Locale;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import carrental.backend.Car;
import carrental.backend.User;
import carrental.controller.MenuAction;

public class DetailedCarView {

    private static final int WIDTH = 68;
    private static final int INNER = WIDTH - 2;

    private static Car lastSelected = null;

    public static Car getLastSelectedCar() {
        return lastSelected;
    }

    private static final String[] BILD = {
            "           ______________________",
            "      _/   |        |         \\_____",
            " __/_____|________|______________ \\__",
            "|  ___                       ___    |_|",
            " |_/   \\_____________________/   \\___|",
            "     \\___/                     \\___/"
    };

    /**
     * Shows a detailed view of the selected car.
     * 
     * @param screen Screen object
     * @param cars every car that should show up
     * @param index selected car
     * @param currentUser logged-in user, used to determine staff actions
     * @return the navigation action selected by the user
     * @throws IOException
     */
    public static MenuAction show(Screen screen, Car[] cars, int index, User currentUser) throws IOException {
        if (cars.length == 0) {
            return MenuAction.BACK;
        }

        index = Math.max(0, Math.min(index, cars.length - 1));
        String meldung = "";
        boolean canBlock = currentUser != null
                && (currentUser.getRole() == User.Role.ADMIN || currentUser.getRole() == User.Role.EMPLOYEE);

        while (true) {
            screen.doResizeIfNecessary();
            screen.clear();
            draw(screen.newTextGraphics(), cars[index], meldung, canBlock);
            screen.refresh();

            lastSelected = cars[index];

            KeyStroke key = screen.readInput();
            KeyType type = key == null ? KeyType.EOF : key.getKeyType();

            if (type == KeyType.Escape || type == KeyType.EOF) {
                return MenuAction.BACK; // zurück zur Liste
            }
            else if (type == KeyType.ArrowLeft) {
                index = (index - 1 + cars.length) % cars.length;
                meldung = "";
            }
            else if (type == KeyType.ArrowRight) {
                index = (index + 1) % cars.length;
                meldung = "";
            } else if (type == KeyType.Character
                    && (Character.toLowerCase(key.getCharacter()) == 'b'
                    || Character.toLowerCase(key.getCharacter()) == 'm')) {
                return MenuAction.BOOK;
            } else if (canBlock && type == KeyType.Character
                    && Character.toLowerCase(key.getCharacter()) == 's') {
                // TODO: Connect the block action once the backend is available.
                meldung = "Sperren noch nicht verfügbar: Backend fehlt.";
            }
        }
    }

    private static void draw(TextGraphics g, Car c, String meldung, boolean canBlock) {
        int y = 0;

        line(g, y++, "=");
        row(g, y++, spread(" FAHRZEUGDETAILS", "[ESC] Zurück "));
        line(g, y++, "=");

        row(g, y++, "");
        for (String zeile : BILD) {
            row(g, y++, " ".repeat(13) + zeile);
        }
        row(g, y++, "");

        line(g, y++, "-");
        row(g, y++, columns(" Marke: " + c.brand, "Modell: " + c.name));
        row(g, y++, columns(" Kategorie: " + c.category, "Kennzeichen: " + c.numberPlate));
        line(g, y++, "-");
        row(g, y++, " TECHNISCHE DATEN");
        row(g, y++, columns(" Antrieb:   " + c.motor + ", " + c.forceInHorsePower + "PS",
                "Sitze:       " + c.seats));
        row(g, y++, columns(" Getriebe:  " + c.transmission, "Türen:       " + c.doors));
        row(g, y++, " Verbrauch: " + zahl("%.1f", c.consumptionPer100km) + " l/100 km");
        row(g, y++, " Kilometer inkl.: " + c.kilometerPerDay + " / Tag");
        line(g, y++, "-");
        row(g, y++, columns(" PREIS     " + zahl("%.2f", c.pricePerDayInEuro) + " EUR / Tag",
                "Kaution: " + zahl("%.2f", c.deposit) + " EUR"));
        row(g, y++, columns(" Mindestalter: " + c.ageRequirement,
                "Status:   Unbekannt"));
        line(g, y++, "=");
        row(g, y++, spread(" [B] Jetzt buchen", "[<] Vorheriges   [>] Nächstes "));
        if (canBlock) {
            row(g, y++, " [S] Fahrzeug sperren");
        }
        line(g, y++, "=");

        g.putString(1, y, meldung, SGR.BOLD);
    }

    // ---------- Hilfsmethoden fürs Layout ----------

    /** Trennlinie: +=====+ oder +-----+ */
    private static void line(TextGraphics g, int y, String zeichen) {
        g.putString(0, y, "+" + zeichen.repeat(INNER) + "+");
    }

    /** Inhaltszeile mit Rahmen; wird auf die feste Breite aufgefüllt bzw. gekürzt. */
    private static void row(TextGraphics g, int y, String text) {
        g.putString(0, y, "|" + fit(text, INNER) + "|");
    }

    /** Zwei Spalten, die rechte beginnt immer an derselben Position. */
    private static String columns(String links, String rechts) {
        return fit(links, 31) + " " + rechts;
    }

    /** Text links und rechtsbündig. */
    private static String spread(String links, String rechts) {
        return fit(links, INNER - rechts.length()) + rechts;
    }

    private static String fit(String text, int breite) {
        if (text.length() > breite) {
            return text.substring(0, breite);
        }
        return text + " ".repeat(breite - text.length());
    }

    private static String zahl(String format, double wert) {
        return String.format(Locale.GERMANY, format, wert);
    }
}
