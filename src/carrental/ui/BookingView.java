package carrental.ui;

import java.io.IOException;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import carrental.backend.Car;
import carrental.backend.CarFilter;
import carrental.backend.DateRange;
import carrental.backend.json.CarRepository;
import carrental.controller.SessionManager;
import carrental.ui.element.Button;
import carrental.ui.element.ButtonWithPreview;
import carrental.ui.element.Element;
import carrental.ui.element.SeperatorLine;
import carrental.ui.element.Text;
import carrental.ui.element.Title;
import carrental.ui.menus.BasicMenu;
import carrental.ui.menus.BooleanSelection;
import carrental.ui.menus.InfoBox;
import carrental.ui.menus.TimeSpanInput;

public class BookingView {
    /**
      * Show the booking menu of the last car that was selected in DetailedCarView.
      * Returns when done with the booking process.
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
        Button buttonRent = new Button().setText("Mieten");
        Button buttonBack = new Button().setText("Zurück");
        Text textDayCount = new Text();
        Text textPriceForTheTimeSpan = new Text();

        // menu for no dates selected
        Element[] menuElementsNoDateSelected = new Element[]{
            new Title().setText(car.name + " mieten"),
            buttonDateSpan,
            buttonBack,
            new Text(),
            new Text().setText("Es muss ein Zeitraum ausgewählt werden!").setTextColor(TextColor.ANSI.RED)
        };
        Element[] menuElementsNotAvailableForTheDate = new Element[]{
            new Title().setText(car.name + " mieten"),
            buttonDateSpan,
            buttonBack,
            new Text(),
            new Text().setText("Das Auto ist in diesem Zeitraum nicht verfügbar!").setTextColor(TextColor.ANSI.RED)
        };
        // menu for dates selected
        Element[] menuElementsDateSelected = new Element[]{
            new Title().setText(car.name + " mieten"),
            buttonDateSpan,
            new Text(),
            new SeperatorLine(),
            new Text(),
            new Text().setText(String.format("Preis pro Tag:                      %.2f€", car.pricePerDayInEuro)),
            textDayCount,
            new Text(),
            textPriceForTheTimeSpan,
            new Text().setText(String.format("Kaution:                            %.2f€", (double)car.deposit)),
            new Text(),
            new SeperatorLine(),
            new Text(),
            buttonRent,
            buttonBack
        };
        BasicMenu menu = new BasicMenu(menuElementsNoDateSelected);

        // getting the date range from filters
        DateRange dateRange = CarFilter.getInstance().dateRange;
        if (dateRange == null) {
            // no filter set
            buttonDateSpan.setPreview("Nicht ausgewählt");
            menu.setElements(menuElementsNoDateSelected);
        }

        KeyStroke key = new KeyStroke(KeyType.Unknown);
        double totalPrice = 0;

        while (menu.isOpen()) {
            // reloading the info if a date range is set
            if (dateRange != null) {
                menu.setElements(menuElementsDateSelected);

                long dayCount = dateRange.dayCount();
                totalPrice = car.pricePerDayInEuro * dayCount;
                textDayCount.setText(String.format("Anzahl Tage:                        %d", dayCount));
                textPriceForTheTimeSpan.setText(String.format("Preis für den angegebenen Zeitraum: %.2f€", totalPrice));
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
                    dateRange = TimeSpanInput.get(screen, CarRepository.getUnavailableDays(car));
                }
                else if (element == buttonRent) {
                    // booking process with confirmation before
                    boolean confirmation = BooleanSelection.get(screen, "Wollen Sie die Buchung tätigen?", "Ja", "Nein");

                    if (confirmation) {
                        // book here
                        boolean result = CarRepository.isCarAvailable(car, dateRange);

                        if (result) {
                            CarRepository.bookCar(car.numberPlate, username, dateRange, totalPrice);
                            InfoBox.show(screen, "Buchung", "Ihre Buchung ist bestätigt.");
                        }
                        else {
                            InfoBox.show(screen, "Buchung", "Ihre Buchung ist fehlgeschlagen.");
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
