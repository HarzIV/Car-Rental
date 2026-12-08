package carrental.ui;

import java.io.IOException;
import java.security.Key;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import carrental.backend.CarFilter;
import carrental.backend.DateRange;
import carrental.backend.PriceRange;
import carrental.ui.element.Element;
import carrental.ui.element.Input;
import carrental.ui.element.Button;
import carrental.ui.element.ButtonWithPreview;
import carrental.ui.element.Text;
import carrental.ui.element.Title;
import carrental.ui.menus.BooleanSelection;
import carrental.ui.menus.PriceSpanInput;
import carrental.ui.menus.UIElementList;
import carrental.ui.menus.TimeSpanInput;

public class FilterView {
    // button IDs
    private static final int CAR_TYPE = 0;
    private static final int PRICE_SPAN = 1;
    private static final int TIME_SPAN = 2;
    private static final int MOTOR_TYPE = 3;
    private static final int TRANSMISSION = 4;
    private static final int RESET = 5;
    private static final int BACK = 6;
    private static final int NO_FILTER = 7;

    // the buttons with preview
    private static ButtonWithPreview carType = new ButtonWithPreview().setText("Auto Typ").setPreview("Kein Filter");
    private static ButtonWithPreview priceRange = new ButtonWithPreview().setText("Preis pro Tag").setPreview("Kein Filter");
    private static ButtonWithPreview timeSpan = new ButtonWithPreview().setText("Zeitraum").setPreview("Kein Filter");
    private static ButtonWithPreview motorType = new ButtonWithPreview().setText("Motor Typ").setPreview("Kein Filter");
    private static ButtonWithPreview transmission = new ButtonWithPreview().setText("Getriebe").setPreview("Kein Filter");

    // UI-Elements of the filter menu
    private static Element[] options = { 
        new Text().setText("Filter einstellen"),
        carType.setId(CAR_TYPE),
        priceRange.setId(PRICE_SPAN),
        timeSpan.setId(TIME_SPAN), 
        motorType.setId(MOTOR_TYPE),
        transmission.setId(TRANSMISSION),
        new Button().setText("Alle Zurücksetzen").setId(RESET),
        new Button().setText("Zurück").setId(BACK)
    };

    /**
      * Updates the previews of a button of the filter menu
      * @param filters the filters of type CarFilter.
      * @param which The button ID
      */ 
    private static void updateInfo(CarFilter filters, int which) {
        switch (which) {
            case CAR_TYPE -> {
                
            }
            case PRICE_SPAN -> {
                if (filters.priceRange == null) {
                    priceRange.setPreview("Kein Filter");
                }
                else {
                    priceRange.setPreview(filters.priceRange.toString());
                }
            }
            case TIME_SPAN -> {
                if (filters.dateRange == null) {
                    timeSpan.setPreview("Kein Filter");
                }
                else {
                    timeSpan.setPreview(filters.dateRange.toString());
                }
            }
            case MOTOR_TYPE -> {
                if (filters.motorType == null) {
                    motorType.setPreview("Kein Filter");
                }
                else {
                    motorType.setPreview(filters.motorType);
                }
            }
            case TRANSMISSION -> {
                if (filters.transmissionType == null) {
                    transmission.setPreview("Kein Filter");
                }
                else {
                    transmission.setPreview(filters.transmissionType);
                }
            }
        }
    }

    /**
      * Show the filter settings menu. Returns when everything is selected.
      * @param screen The current terminal screen of type com.googlecode.lanterna.screen.Screen.
      */ 
    public static void show(Screen screen) throws IOException {
        KeyStroke key = new KeyStroke(KeyType.Unknown);

        // getting the current filters
        CarFilter filters = CarFilter.getInstance();

        // creating the main menu
        UIElementList menu = new UIElementList(options);

        while (key.getKeyType() != KeyType.Escape && key.getKeyType() != KeyType.EOF) {
            // get the current selection
            int selection = menu.update(screen, key).getId();
            key = screen.readInput();

            if (key.getKeyType() != KeyType.Enter) {
                continue;
            }

            // handling the selection because enter is pressed here.
            // A submenu is being opened.

            switch (selection) {
                case CAR_TYPE -> {
                    // selection for the car type

                    Element[] subOptions = { 
                        new Title().setText("Kategorie"),
                        new Button().setText("Zurück") 
                    };

                    // creating a submenu
                    UIElementList submenu = new UIElementList(subOptions);
                    KeyStroke key2 = new KeyStroke(KeyType.Unknown);

                    // finishes after the user is done configuring
                    while (submenu.isOpen()) {
                        submenu.update(screen, key2);
                        key2 = screen.readInput();

                        if (key2.getKeyType() == KeyType.Enter) {
                            // something selected
                            submenu.close();
                        }
                    }
                }
                case PRICE_SPAN -> {
                    // selection for the price span

                    // calling the price span input screen to get the range
                    PriceRange buffer = PriceSpanInput.get(screen);

                    // no input
                    if (buffer == null) {
                        // delete the filter or leave it
                        if (BooleanSelection.get(screen, "Soll der Filter entfernt werden?", "Ja", "Nein")) {
                            filters.priceRange = null;
                        }
                    }
                    // input
                    else {
                        filters.priceRange = buffer;
                    }

                    updateInfo(filters, PRICE_SPAN);
                }
                case TIME_SPAN -> {
                    // selection for the time span

                    // get the date range from the time span input screen
                    DateRange buffer = TimeSpanInput.get(screen);

                    // no input
                    if (buffer == null) {
                        // delete the filter or leave it
                        if (BooleanSelection.get(screen, "Soll der Filter entfernt werden?", "Ja", "Nein")) {
                            filters.dateRange = null;
                        }
                    }
                    // input
                    else {
                        filters.dateRange = buffer;
                    }

                    updateInfo(filters, TIME_SPAN);
                }
                case MOTOR_TYPE -> {
                    // selection for the motor type
    
                    // UI-Elements
                    Element[] subOptions = { 
                        new Title().setText("Motor Typ"),
                        new Button().setText("Diesel"), 
                        new Button().setText("Benzin"), 
                        new Button().setText("Elektro"), 
                        new Button().setText("Hybrid"), 
                        new Button().setText("Kein Filter").setId(NO_FILTER),
                        new Button().setText("Zurück").setId(BACK)
                    };

                    // creating the submenu
                    UIElementList submenu = new UIElementList(subOptions);
                    KeyStroke key2 = new KeyStroke(KeyType.Unknown);

                    // finishes after the user is done configuring
                    while (submenu.isOpen()) {
                        Element selected = submenu.update(screen, key2);
                        key2 = screen.readInput();

                        if (key2.getKeyType() == KeyType.Enter) {
                            // something selected
                            switch (selected.getId()) {
                                case NO_FILTER -> {
                                    filters.motorType = null;
                                }
                                case BACK -> {}
                                default -> {
                                    filters.motorType = selected.getText();
                                }
                            }

                            updateInfo(filters, MOTOR_TYPE);
                            submenu.close();
                        }
                    }

                }
                case TRANSMISSION -> {
                    // selection for the transmission type

                    // UI-Elements
                    Element[] subOptions = { 
                        new Title().setText("Getriebe"),
                        new Button().setText("Automatik"), 
                        new Button().setText("Manuell"), 
                        new Button().setText("Kein Filter").setId(NO_FILTER),
                        new Button().setText("Zurück").setId(BACK)
                    };

                    // creating the submenu
                    UIElementList submenu = new UIElementList(subOptions);
                    KeyStroke key2 = new KeyStroke(KeyType.Unknown);

                    // finishes after the user is done configuring
                    while (submenu.isOpen()) {
                        Element selected = submenu.update(screen, key2);
                        key2 = screen.readInput();

                        if (key2.getKeyType() == KeyType.Enter) {
                            // something selected
                            switch (selected.getId()) {
                                case NO_FILTER -> {
                                    filters.transmissionType = null;
                                }
                                case BACK -> {}
                                default -> {
                                    filters.transmissionType = selected.getText();
                                }
                            }

                            updateInfo(filters, TRANSMISSION);
                            submenu.close();
                        }
                    }
                }
                case RESET -> {
                    // resetting all filters
                    filters.reset();

                    // update every button info
                    for (int i = 0; i < 5; i++) {
                        updateInfo(filters, i);
                    }
                }
                case BACK -> {
                    // go back
                    menu.close();
                }
            }
        }

        return;
    }
} 

