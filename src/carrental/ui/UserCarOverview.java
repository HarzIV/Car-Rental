package carrental.ui;

import carrental.backend.Car;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

public class UserCarOverview {
    public static boolean ListCars(Screen screen, Car[] carList) throws Exception {
        int selected = 0;

        while (true) {
            screen.doResizeIfNecessary();
            screen.clear();
            TextGraphics g = screen.newTextGraphics();

            for (int i = 0; i < carList.length; i++) {
                if (i == selected) {
                    g.putString(2, i + 1, "> " + carList[i].name, SGR.REVERSE);
                } else {
                    g.putString(2, i + 1, "  " + carList[i].name);
                }
            }
            screen.refresh();

            KeyStroke key = screen.readInput(); // wartet auf Taste
            KeyType type = key.getKeyType();

            if (type == KeyType.Escape || type == KeyType.EOF) {
                break;
            } else if (carList.length == 0) {
                continue; // keine Autos vorhanden
            } else if (type == KeyType.ArrowUp) {
                selected = (selected - 1 + carList.length) % carList.length;
            } else if (type == KeyType.ArrowDown) {
                selected = (selected + 1) % carList.length;
            } else if (type == KeyType.Enter) {
                DetailedCarView.show(screen, carList, selected); // Weiterleitung
            }
        }

        return true;
    }
}