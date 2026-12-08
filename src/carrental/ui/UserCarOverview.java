package carrental.ui;

import java.io.IOException;

import javax.xml.crypto.dsig.keyinfo.KeyValue;

import carrental.backend.Car;
import carrental.backend.User.Role;
import carrental.backend.json.CarRepository;
import carrental.ui.menus.UIElementList;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

public class UserCarOverview {
    public static final int BACK = -1;
    public static final int OPEN_FILTER = -2;

    public static int selectCar(Screen screen, Car[] carList, int initialIndex) throws IOException {
        int selected = carList.length == 0 ? 0 : Math.max(0, Math.min(initialIndex, carList.length - 1));

        //Selection.get(screen, "", null, null);

        while (true) {
            screen.doResizeIfNecessary();
            screen.clear();
            TextGraphics g = screen.newTextGraphics();

            if (carList.length == 0) {
                g.putString(2, 1, "Keine Autos vorhanden. [ESC] Zurück");
            }
            for (int i = 0; i < carList.length; i++) {
                // TODO: Session role must be implemented later
                if (CarRepository.checkIfCarisCurrentlyAvailable(carList[i], null)) {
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
                        g.putString(2, i + 1, "> " + carList[i].name, SGR.REVERSE);
                    } else {
                        g.setForegroundColor(TextColor.ANSI.RED);
                        g.putString(2, i + 1, "  " + carList[i].name);
                    }
                }
            }
            screen.refresh();

            KeyStroke key = screen.readInput(); // wartet auf Taste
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
