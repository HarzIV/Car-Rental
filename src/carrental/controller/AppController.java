package carrental.controller;

import java.io.IOException;

import com.googlecode.lanterna.input.KeyStroke;

import carrental.backend.Car;
import carrental.ui.CreateUser;
import carrental.ui.DetailedCarView;
import carrental.ui.FilterView;
import carrental.ui.LoginManager;
import carrental.ui.UserCarOverview;
import carrental.ui.UserMainPage;

/** Links the UI screens while sharing one terminal and login session. */
public class AppController {
    private Screen currentScreen = Screen.LOGIN;
    private final SessionManager session = new SessionManager();
    private final Car[] cars;
    private final com.googlecode.lanterna.screen.Screen terminalScreen;
    private int selectedCarIndex;

    private FilterView filterView = new FilterView();

    public AppController(Car[] cars, com.googlecode.lanterna.screen.Screen terminalScreen) {
        this.cars = cars;
        this.terminalScreen = terminalScreen;
    }

    public void run() throws IOException {
        terminalScreen.setCursorPosition(null);
        try {
            while (currentScreen != Screen.EXIT) {
                switch (currentScreen) {
                    case LOGIN -> {
                        if (LoginManager.login(terminalScreen, session) == null) {
                            currentScreen = Screen.CREATE_USER;
                        } else {
                            currentScreen = nextScreen(currentScreen, MenuAction.LOGIN);
                        }
                    }
                    case MAIN_MENU -> {
                        MenuAction action = UserMainPage.frontpage(terminalScreen, session.getCurrentUser().getRole());
                        if (action == MenuAction.LOGOUT) {
                            session.logout();
                        }
                        currentScreen = nextScreen(currentScreen, action);
                    }
                    case FILTERS -> {
                        while (true) {
                            filterView.show(terminalScreen);
                            KeyStroke key = terminalScreen.readInput();
                            filterView.update(key);

                            if (filterView.getMenuAction() == MenuAction.BACK) {
                                break;
                            }
                        }
                        currentScreen = nextScreen(currentScreen, MenuAction.BACK);
                    }
                    case CAR_LIST -> {
                        int index = UserCarOverview.selectCar(terminalScreen, cars, selectedCarIndex);
                        if (index == UserCarOverview.BACK) {
                            currentScreen = nextScreen(currentScreen, MenuAction.BACK);
                        } else if (index == UserCarOverview.OPEN_FILTER) {
                            currentScreen = nextScreen(currentScreen, MenuAction.FILTER);
                        } else {
                            selectedCarIndex = index;
                            currentScreen = nextScreen(currentScreen, MenuAction.DETAILS);
                        }
                    }
                    case CAR_DETAILS -> {
                        DetailedCarView.show(terminalScreen, cars, selectedCarIndex);
                        currentScreen = nextScreen(currentScreen, MenuAction.BACK);
                    }
                    case CREATE_USER -> {
                        if (CreateUser.show(terminalScreen) == MenuAction.LOGIN) {
                            currentScreen = Screen.LOGIN;
                        } else {
                            currentScreen = nextScreen(currentScreen, MenuAction.CREATE_USER);
                        }
                    }
                    default -> throw new IllegalStateException("Screen not implemented: " + currentScreen);
                }
            }
        } finally {
            session.logout();
        }
    }

    static Screen nextScreen(Screen current, MenuAction action) {
        return switch (action) {
            case LOGIN -> current == Screen.LOGIN ? Screen.MAIN_MENU : current;
            case SHOW_CARS -> current == Screen.MAIN_MENU ? Screen.CAR_LIST : current;
            case DETAILS -> current == Screen.CAR_LIST ? Screen.CAR_DETAILS : current;
            case BACK -> switch (current) {
                case FILTERS -> Screen.CAR_LIST;
                case CAR_DETAILS -> Screen.CAR_LIST;
                case CAR_LIST -> Screen.MAIN_MENU;
                case CREATE_USER -> Screen.LOGIN;
                default -> current;
            };
            case FILTER -> Screen.FILTERS;
            case LOGOUT -> Screen.LOGIN;
            case QUIT -> Screen.EXIT;
            default -> current;
        };
    }
}
