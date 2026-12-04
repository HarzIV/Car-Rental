package carrental.ui;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import carrental.backend.CarFilter;
import carrental.backend.DateRange;
import carrental.backend.PriceRange;
import carrental.controller.MenuAction;
import carrental.ui.containers.UIElementList;
import carrental.ui.elements.Option;
import carrental.ui.elements.Selector;
import carrental.ui.elements.Seperator;
import carrental.ui.elements.StaticText;
import carrental.ui.elements.Tuple;
import carrental.ui.elements.UIElement;
import carrental.ui.menus.BooleanSelection;
import carrental.ui.menus.PriceSpanInput;
import carrental.ui.menus.Selection;
import carrental.ui.menus.TimeSpanInput;

public class FilterView extends UIElementList {
    private UIElement carTypeFilterInfo;
    private UIElement priceSpanFilterInfo;
    private UIElement dateSpanFilterInfo;
    private UIElement motorTypeFilterInfo;
    private UIElement transmissionFilterInfo;

    public FilterView() {
        carTypeFilterInfo = new StaticText()
            .setText("Kein Filter")
            .setTextColor(TextColor.ANSI.BLACK_BRIGHT);

        priceSpanFilterInfo = new StaticText()
            .setText("Kein Filter")
            .setTextColor(TextColor.ANSI.BLACK_BRIGHT);

        dateSpanFilterInfo = new StaticText()
            .setText("Kein Filter")
            .setTextColor(TextColor.ANSI.BLACK_BRIGHT);

        motorTypeFilterInfo = new StaticText()
            .setText("Kein Filter")
            .setTextColor(TextColor.ANSI.BLACK_BRIGHT);

        transmissionFilterInfo = new StaticText()
            .setText("Kein Filter")
            .setTextColor(TextColor.ANSI.BLACK_BRIGHT);


        setElements(
            new StaticText()
                .setText("Filter einstellen")
                .setModifier(SGR.BOLD)
                .setPadding(-2),
                
            new Tuple(
                new Option()
                    .setText("Auto Typ")
                    .setMenuAction(MenuAction.FILTER_CAR_TYPE),

                carTypeFilterInfo
            ).setOffset(18),

            new Tuple(
                new Option()
                    .setText("Preisspanne")
                    .setMenuAction(MenuAction.FILTER_PRICE_RANGE),

                priceSpanFilterInfo
            ).setOffset(18),

            new Tuple(
                new Option()
                    .setText("Zeitraum")
                    .setMenuAction(MenuAction.FILTER_DATE_RANGE),

                dateSpanFilterInfo
            ).setOffset(18),

            new Tuple(
                new Option()
                    .setText("Motor Typ")
                    .setMenuAction(MenuAction.FILTER_MOTOR_TYPE),

                motorTypeFilterInfo
            ).setOffset(18),

            new Tuple(
                new Option()
                    .setText("Getriebe")
                    .setMenuAction(MenuAction.FILTER_TRANSMISSION),

                transmissionFilterInfo
            ).setOffset(18),

            new Option()
                .setText("Alle zurücksetzen")
                .setMenuAction(MenuAction.FILTER_RESET_ALL),

            new Option()
                .setText("Zurück")
                .setMenuAction(MenuAction.BACK)

        );
    }
    
    @Override
    public void onMenuAction(MenuAction action) {
        switch (action) {
            case FILTER_CAR_TYPE -> {
                //menu.push()
            }

            case FILTER_PRICE_RANGE -> {

            }

            case FILTER_DATE_RANGE -> {

            }

            case FILTER_MOTOR_TYPE -> {

            }

            case FILTER_TRANSMISSION -> {

            }

            case FILTER_RESET_ALL -> {

            }

            case BACK -> {
                
            }
        }
    }












    private static String[] options = { 
        "Auto Typ", 
        "Preisspanne", 
        "Zeitspanne", 
        "Motor Typ",
        "Getriebe",
        "Alle Zurücksetzen",
        "Zurück"
    };

    private static String[] additionalInfo = { 
        "Kein Filter", 
        "Kein Filter", 
        "Kein Filter", 
        "Kein Filter",
        "Kein Filter",
        "",
        ""
    };

    private static final int CAR_TYPE = 0;
    private static final int PRICE_SPAN = 1;
    private static final int TIME_SPAN = 2;
    private static final int MOTOR_TYPE = 3;
    private static final int TRANSMISSION = 4;
    private static final int RESET = 5;

    private static void updateInfo(CarFilter filters, int which) {
        switch (which) {
            case CAR_TYPE -> {
                
            }
            case PRICE_SPAN -> {
                if (filters.priceRange == null) {
                    additionalInfo[PRICE_SPAN] = "Kein Filter";
                }
                else {
                    additionalInfo[PRICE_SPAN] = filters.priceRange.toString();
                }
            }
            case TIME_SPAN -> {
                if (filters.dateRange == null) {
                    additionalInfo[TIME_SPAN] = "Kein Filter";
                }
                else {
                    additionalInfo[TIME_SPAN] = filters.dateRange.toString();
                }
            }
            case MOTOR_TYPE -> {
                if (filters.motorType.equals("")) {
                    additionalInfo[MOTOR_TYPE] = "Kein Filter";
                }
                else {
                    additionalInfo[MOTOR_TYPE] = filters.motorType;
                }
            }
            case TRANSMISSION -> {
                if (filters.transmissionType.equals("")) {
                    additionalInfo[TRANSMISSION] = "Kein Filter";
                }
                else {
                    additionalInfo[TRANSMISSION] = filters.transmissionType;
                }
            }
        }
    }

    public static void sho2w(Screen screen) {
        int selection = 0;

        CarFilter filters = CarFilter.getInstance();
        filters.dateRange = null;

        while (selection != Selection.NO_SELECTION && selection != options.length - 1) {
            selection = Selection.select(screen, "Filter einstellen", options, additionalInfo);

            switch (selection) {
                case CAR_TYPE -> {
                    String[] subOptions = { "Zurück" };

                    Selection.select(screen, "Kategorie", subOptions, null);
                }
                case PRICE_SPAN -> {
                    PriceRange buffer = PriceSpanInput.select(screen);

                    if (buffer == null) {
                        if (BooleanSelection.select(screen, "Soll der Filter entfernt werden?", "Ja", "Nein")) {
                            filters.priceRange = null;
                        }
                    }
                    else {
                        filters.priceRange = buffer;
                    }

                    updateInfo(filters, PRICE_SPAN);
                }
                case TIME_SPAN -> {
                    DateRange buffer = TimeSpanInput.select(screen);

                    if (buffer == null) {
                        if (BooleanSelection.select(screen, "Soll der Filter entfernt werden?", "Ja", "Nein")) {
                            filters.dateRange = null;
                        }
                    }
                    else {
                        filters.dateRange = buffer;
                    }

                    updateInfo(filters, TIME_SPAN);
                }
                case MOTOR_TYPE -> {
                    String[] subOptions = { "Diesel", "Benzin", "Elektro", "Hybrid", "Kein Filter" };

                    int index = Selection.select(screen, "Motor Typ", subOptions, null);

                    if (index == Selection.NO_SELECTION) {
                        break;
                    }
                    if (index == subOptions.length - 1) {
                        filters.motorType = null;
                    }
                    else {
                        filters.motorType = subOptions[index];
                    }

                    updateInfo(filters, MOTOR_TYPE);
                }
                case TRANSMISSION -> {
                    String[] subOptions = { "Automatik", "Manuell", "Kein Filter" };

                    int index = Selection.select(screen, "Getriebe", subOptions, null);

                    if (index == Selection.NO_SELECTION) {
                        break;
                    }
                    if (index == subOptions.length - 1) {
                        filters.transmissionType = null;
                    }
                    else {
                        filters.transmissionType = subOptions[index];
                    }

                    updateInfo(filters, TRANSMISSION);
                }
                case RESET -> {
                    filters.reset();
                    for (int i = 0; i < additionalInfo.length; i++) {
                        updateInfo(filters, i);
                    }
                }
            }
        }

        return;
    }
} 

