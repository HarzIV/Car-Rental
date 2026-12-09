package carrental.ui;

import java.io.IOException;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import carrental.backend.Car;
import carrental.backend.DateRange;
import carrental.backend.json.CarRepository;
import carrental.ui.element.Button;
import carrental.ui.element.ButtonWithPreview;
import carrental.ui.element.Element;
import carrental.ui.element.Input;
import carrental.ui.element.Text;
import carrental.ui.element.Title;
import carrental.ui.menus.BasicMenu;
import carrental.ui.menus.BooleanSelection;
import carrental.ui.menus.InfoBox;
import carrental.ui.menus.TimeSpanInput;

public class BlockCarView {
    /**
      * Show the blocking menu of the last car that was selected in DetailedCarView.
      * Returns when done with the blocking process.
      * @param screen The current terminal screen of type com.googlecode.lanterna.screen.Screen.
      */ 
    public static void show(Screen screen, String username) throws IOException {
        // just close the menu when no car was selected (theoretically impossible)
        Car car = DetailedCarView.getLastSelectedCar();
        if (car == null) {
            return;
        }

        // setting up the ui
        ButtonWithPreview buttonDateSpan = new ButtonWithPreview().setText("Zeitraum");
        Input inputReason = new Input().setText("Grund: ");
        Button buttonRent = new Button().setText("Sperren");
        Button buttonBack = new Button().setText("Zurück");

        // menu for no dates selected
        Element[] menuElementsNoDateSelected = new Element[]{
            new Title().setText(car.name + " sperren"),
            buttonDateSpan,
            buttonBack,
            new Text(),
            new Text().setText("Es muss ein Zeitraum ausgewählt werden!").setTextColor(TextColor.ANSI.RED)
        };
        // menu for dates selected
        Element[] menuElementsDateSelected = new Element[]{
            new Title().setText(car.name + " sperren"),
            buttonDateSpan,
            inputReason,
            buttonRent,
            buttonBack
        };
        BasicMenu menu = new BasicMenu(menuElementsNoDateSelected);

        // getting the date range from filters
        DateRange dateRange = null;
        buttonDateSpan.setPreview("Nicht ausgewählt");

        KeyStroke key = new KeyStroke(KeyType.Unknown);

        while (menu.isOpen()) {
            // reloading the info if a date range is set
            if (dateRange != null) {
                menu.setElements(menuElementsDateSelected);

                buttonDateSpan.setPreview(dateRange.toString());
            }

            // draw the menu
            menu.draw(screen);

            // update the menu
            key = screen.readInput();
            Element element = menu.update(key);

            // any option clicked
            if (key.getKeyType() == KeyType.Enter) {
                if (element == buttonDateSpan) {
                    // date range selection
                    dateRange = TimeSpanInput.get(screen, CarRepository.getUnavailableDays(car), true);
                }
                else if (element == buttonRent) {
                    // blocking process with confirmation before
                    boolean confirmation = BooleanSelection.get(screen, "Wollen Sie die Sperrung tätigen?", "Ja", "Nein");

                    if (confirmation) {
                        // blocking
                        boolean result = CarRepository.blockCar(car.numberPlate, username, dateRange, inputReason.getInput());

                        if (result) {
                            InfoBox.show(screen, "Sperrung", "Ihre Sperrung war erfolgreich.");
                        }
                        else {
                            InfoBox.show(screen, "Sperrung", "Ihre Sperrung ist fehlgeschlagen.");
                        }

                        menu.close();
                    }
                }
                else if (element == buttonBack) {
                    // close the menu
                    menu.close();
                }
            }
        }
    }
}
