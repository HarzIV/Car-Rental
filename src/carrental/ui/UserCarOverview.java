package carrental.ui;

import java.io.IOException;

import javax.xml.crypto.dsig.keyinfo.KeyValue;

import carrental.backend.Car;
import carrental.backend.User.Role;
import carrental.backend.json.CarRepository;
import carrental.ui.menus.BasicMenu;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

public class UserCarOverview {
    public static final int BACK = -1;
    public static final int OPEN_FILTER = -2;

    /**
     * This method handles the CarOverview UI
     * @param screen screen object
     * @param carList every car that should show up
     * @param initialIndex standard highlighted car
     * @return index of selected car in carList
     * @throws IOException
     */
    public static int selectCar(Screen screen, Car[] carList, int initialIndex) throws IOException {
        int selected = carList.length == 0 ? 0 : Math.max(0, Math.min(initialIndex, carList.length - 1));

        while (true) {
            screen.doResizeIfNecessary();
            screen.clear();
            TextGraphics g = screen.newTextGraphics();

            if (carList.length == 0) {
                g.putString(2, 1, "Keine Autos vorhanden.");
            }
            for (int i = 0; i < carList.length; i++) {
                if (CarRepository.checkIfCarisCurrentlyAvailable(carList[i])) {
                    if (i == selected) {
                        g.setForegroundColor(TextColor.ANSI.WHITE);
                        g.putString(2, i + 1, "> " + carList[i].name, SGR.REVERSE);
                    } else {
                        g.setForegroundColor(TextColor.ANSI.BLACK_BRIGHT);
                        g.putString(2, i + 1, "  " + carList[i].name);
                    }
                } else {
                    if (i == selected) {
                        g.setForegroundColor(TextColor.ANSI.RED);
                        g.putString(2, i + 1, "> " + carList[i].name + "    (Aktuell nicht verfügbar)", SGR.REVERSE);
                    } else {
                        g.setForegroundColor(TextColor.ANSI.RED);
                        g.putString(2, i + 1, "  " + carList[i].name + "    (Aktuell nicht verfügbar)");
                    }
                }
            }
            g.setForegroundColor(TextColor.ANSI.WHITE);
            int hintRow = Math.max(1, carList.length) + 2;
            if (carList.length > 0) {
                g.putString(2, hintRow++, "[↑/↓] Auswählen   [Enter] Fahrzeugdetails");
            }
            g.putString(2, hintRow, "[F] Filter   [ESC] Zurück");
            screen.refresh();

            //Handle input

            KeyStroke key = screen.readInput();
            KeyType type = key == null ? KeyType.EOF : key.getKeyType();

            if (type == KeyType.Escape || type == KeyType.EOF) {
                return BACK;
            } else if (key.getKeyType() == KeyType.Character && Character.toLowerCase(key.getCharacter()) == 'f') {
                return OPEN_FILTER;
            } else if (carList.length == 0) {
                continue; // keine Autos vorhanden
            } else if (type == KeyType.ArrowUp) {
                selected = (selected - 1 + carList.length) % carList.length;
            } else if (type == KeyType.ArrowDown) {
                selected = (selected + 1) % carList.length;
            } else if (type == KeyType.Enter) {
                return selected;
            }
        }
    }
}
