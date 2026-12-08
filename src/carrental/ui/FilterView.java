package carrental.ui;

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
    private static final int CAR_TYPE = 0;
    private static final int PRICE_SPAN = 1;
    private static final int TIME_SPAN = 2;
    private static final int MOTOR_TYPE = 3;
    private static final int TRANSMISSION = 4;
    private static final int RESET = 5;

    private static ButtonWithPreview carType = new ButtonWithPreview().setText("Auto Typ").setPreview("Kein Filter");
    private static ButtonWithPreview priceRange = new ButtonWithPreview().setText("Preis pro Tag").setPreview("Kein Filter");
    private static ButtonWithPreview timeSpan = new ButtonWithPreview().setText("Zeitraum").setPreview("Kein Filter");
    private static ButtonWithPreview motorType = new ButtonWithPreview().setText("Motor Typ").setPreview("Kein Filter");
    private static ButtonWithPreview transmission = new ButtonWithPreview().setText("Getriebe").setPreview("Kein Filter");

    private static Element[] options = { 
        new Text().setText("Filter einstellen"),
        carType.setId(CAR_TYPE),
        priceRange.setId(PRICE_SPAN),
        timeSpan.setId(TIME_SPAN), 
        motorType.setId(MOTOR_TYPE),
        transmission.setId(TRANSMISSION),
        new ButtonWithPreview().setText("Alle Zurücksetzen").setId(RESET),
        new Button().setText("Zurück")
    };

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

    public static void show(Screen screen) {
        int selection = 0;
        KeyStroke key = new KeyStroke(KeyType.Unknown);

        CarFilter filters = CarFilter.getInstance();
        filters.dateRange = null;

        UIElementList menu = new UIElementList(options);

        try {
        while (key.getKeyType() != KeyType.Escape && key.getKeyType() != KeyType.EOF) {
            selection = menu.update(screen, key).getId();
            key = screen.readInput();

            if (key.getKeyType() != KeyType.Enter) {
                continue;
            }

            switch (selection) {
                case CAR_TYPE -> {
                    Element[] subOptions = { 
                        new Title().setText("Kategorie"),
                        new Input().setText("Input:"),
                        new Button().setText("Zurück") 
                    };

                    UIElementList submenu = new UIElementList(subOptions);
                    KeyStroke key2 = new KeyStroke(KeyType.Unknown);

                    while (key2.getKeyType() != KeyType.Escape && key.getKeyType() != KeyType.EOF) {
                        submenu.update(screen, key2);
                        key2 = screen.readInput();
                    }
                }
                case PRICE_SPAN -> {
                    PriceRange buffer = PriceSpanInput.get(screen);

                    if (buffer == null) {
                        if (BooleanSelection.get(screen, "Soll der Filter entfernt werden?", "Ja", "Nein")) {
                            filters.priceRange = null;
                        }
                    }
                    else {
                        filters.priceRange = buffer;
                    }

                    updateInfo(filters, PRICE_SPAN);
                }
                case TIME_SPAN -> {
                    DateRange buffer = TimeSpanInput.get(screen);

                    if (buffer == null) {
                        if (BooleanSelection.get(screen, "Soll der Filter entfernt werden?", "Ja", "Nein")) {
                            filters.dateRange = null;
                        }
                    }
                    else {
                        filters.dateRange = buffer;
                    }

                    updateInfo(filters, TIME_SPAN);
                }
                case MOTOR_TYPE -> {
                    Element[] subOptions = { 
                        new Title().setText("Motor Typ"),
                        new Button().setText("Diesel").setId(0), 
                        new Button().setText("Benzin").setId(1), 
                        new Button().setText("Elektro").setId(2), 
                        new Button().setText("Hybrid").setId(3), 
                        new Button().setText("Kein Filter").setId(4)
                    };

                    UIElementList submenu = new UIElementList(subOptions);
                    KeyStroke key2 = new KeyStroke(KeyType.Unknown);

                    while (key2.getKeyType() != KeyType.Escape && key2.getKeyType() != KeyType.Enter && key.getKeyType() != KeyType.EOF) {
                        Element selected = submenu.update(screen, key2);
                        key2 = screen.readInput();

                        if (key2.getKeyType() != KeyType.Enter) {
                            continue;
                        }

                        if (selected.getId() == Element.NO_ID) {
                            break;
                        }
                        if (selected.getId() == 4) {
                            filters.motorType = null;
                        }
                        else {
                            filters.motorType = selected.getText();
                        }

                        updateInfo(filters, MOTOR_TYPE);
                    }

                }
                case TRANSMISSION -> {
                    Element[] subOptions = { 
                        new Title().setText("Getriebe").setId(0),
                        new Button().setText("Automatik").setId(1), 
                        new Button().setText("Manuell").setId(2), 
                        new Button().setText("Kein Filter").setId(3) 
                    };

                    UIElementList submenu = new UIElementList(subOptions);
                    KeyStroke key2 = new KeyStroke(KeyType.Unknown);

                    while (key2.getKeyType() != KeyType.Escape && key2.getKeyType() != KeyType.Enter && key.getKeyType() != KeyType.EOF) {
                        Element selected = submenu.update(screen, key2);
                        key2 = screen.readInput();

                        if (key2.getKeyType() != KeyType.Enter) {
                            continue;
                        }

                        if (selected.getId() == Element.NO_ID) {
                            break;
                        }
                        if (selected.getId() == 3) {
                            filters.transmissionType = null;
                        }
                        else {
                            filters.transmissionType = selected.getText();
                        }

                        updateInfo(filters, TRANSMISSION);
                    }
                }
                case RESET -> {
                    filters.reset();
                    for (int i = 0; i < 5; i++) {
                        updateInfo(filters, i);
                    }
                }
            }

        }
        }
        catch(Exception e) {
            System.err.println(e);
        }

        return;
    }
} 

