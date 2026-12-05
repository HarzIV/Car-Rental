package carrental.controller;

import java.io.IOException;
import java.util.Stack;

import com.googlecode.lanterna.input.KeyStroke;

import carrental.backend.Car;
import carrental.ui.CreateUser;
import carrental.ui.DetailedCarView;
import carrental.ui.FilterView;
import carrental.ui.LoginManager;
import carrental.ui.UserCarOverview;
import carrental.ui.UserMainPage;
import carrental.ui.menus.filters.CarTypeFilter;
import carrental.ui.menus.filters.MotorTypeFilter;
import carrental.ui.menus.filters.TransmissionFilter;

/** Links the UI screens while sharing one terminal and login session. */
public class AppController {
    private Screen currentScreen = Screen.LOGIN;
    private final SessionManager session = new SessionManager();
    private final Car[] cars;
    private final com.googlecode.lanterna.screen.Screen terminalScreen;
    private int selectedCarIndex;

    private static Stack<Screen> menuStack = new Stack<>();

    public static void pushScreen(Screen screen) {
        System.out.println("Test");
        menuStack.push(screen);
    }

    public static Screen getCurrentScreen() {
        return menuStack.peek();
    }

    public static void popScreen() {
        menuStack.pop();
    }

    private FilterView filterView = new FilterView();

    public AppController(Car[] cars, com.googlecode.lanterna.screen.Screen terminalScreen) {
        this.cars = cars;
        this.terminalScreen = terminalScreen;

        pushScreen(Screen.EXIT);
        pushScreen(Screen.LOGIN);
    }

    public void run() throws IOException {
        CarTypeFilter carTypeFilter = new CarTypeFilter();
        MotorTypeFilter motorTypeFilter = new MotorTypeFilter();
        TransmissionFilter transmissionFilter = new TransmissionFilter();

        terminalScreen.setCursorPosition(null);
        try {
            while (getCurrentScreen() != Screen.EXIT) {
                switch (getCurrentScreen()) {
                    case LOGIN -> {
                        if (LoginManager.login(terminalScreen, session) == null) {
                            pushScreen(Screen.CREATE_USER);
                        } else {
                            pushAction(MenuAction.LOGIN);
                        }
                    }
                    case MAIN_MENU -> {
                        MenuAction action = UserMainPage.frontpage(terminalScreen, session.getCurrentUser().getRole());
                        if (action == MenuAction.LOGOUT) {
                            session.logout();
                        }
                        pushAction(action);
                    }
                    case FILTERS -> {
                        filterView.show(terminalScreen);
                        KeyStroke key = terminalScreen.readInput();
                        filterView.update(key);
                    }
                    case FILTER_CAR_TYPE -> {
                        carTypeFilter.show(terminalScreen);
                        KeyStroke key = terminalScreen.readInput();
                        carTypeFilter.update(key);
                    }
                    case FILTER_MOTOR_TYPE -> {
                        motorTypeFilter.show(terminalScreen);
                        KeyStroke key = terminalScreen.readInput();
                        motorTypeFilter.update(key);
                    }
                    case FILTER_TRANSMISSION -> {
                        transmissionFilter.show(terminalScreen);
                        KeyStroke key = terminalScreen.readInput();
                        transmissionFilter.update(key);
                    }
                    case CAR_LIST -> {
                        int index = UserCarOverview.selectCar(terminalScreen, cars, selectedCarIndex);
                        if (index == UserCarOverview.BACK) {
                            pushAction(MenuAction.BACK);
                        } else if (index == UserCarOverview.OPEN_FILTER) {
                            pushAction(MenuAction.FILTER);
                        } else {
                            selectedCarIndex = index;
                            pushAction(MenuAction.DETAILS);
                        }
                    }
                    case CAR_DETAILS -> {
                        DetailedCarView.show(terminalScreen, cars, selectedCarIndex);
                        pushAction(MenuAction.BACK);
                    }
                    case CREATE_USER -> {
                        if (CreateUser.show(terminalScreen) == MenuAction.LOGIN) {
                            pushAction(MenuAction.BACK);
                        } else {
                            pushAction(MenuAction.BACK);
                        }
                    }
                    default -> throw new IllegalStateException("Screen not implemented: " + getCurrentScreen());
                }
            }
        } finally {
            session.logout();
        }
    }

    public static void pushAction(MenuAction action) {
        switch (action) {
            case LOGIN -> pushScreen(Screen.MAIN_MENU); 
            case SHOW_CARS -> pushScreen(Screen.CAR_LIST);
            case DETAILS -> pushScreen(Screen.CAR_DETAILS);
            case BACK -> popScreen();
            case FILTER -> pushScreen(Screen.FILTERS);
            case LOGOUT -> pushScreen(Screen.LOGIN);
            case QUIT -> pushScreen(Screen.EXIT);
        };
    }
}
