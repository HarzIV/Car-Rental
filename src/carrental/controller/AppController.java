package carrental.controller;

import carrental.backend.AdminService;
import carrental.backend.AuthService;
import carrental.backend.CarFilter;
import carrental.backend.CarList;
import carrental.backend.RentalService;
import carrental.ui.AdminView;
import carrental.ui.BookingView;
import carrental.ui.CarDetailView;
import carrental.ui.CarListView;
import carrental.ui.FilterView;
import carrental.ui.LoginManager;
import carrental.ui.MainMenu;

public class AppController {
    private Screen currentScreen = Screen.LOGIN;
    private CarFilter filter;
    private String selectedCarID;
    private SessionManager session;
    private AuthService auth;
    private CarList cars;
    private RentalService rentals;
    private AdminService admin;
    private LoginManager loginView;
    private MainMenu mainMenu;
    private CarListView carListView;
    private FilterView filterView;
    private CarDetailView carDetailView;
    private BookingView bookingView;
    private AdminView adminView;

    public void run() {

        while (currentScreen != Screen.EXIT) {

            switch (currentScreen) {

                case LOGIN:
                    handleLogin();
                    break;

                case MAIN_MENU:
                    handleMainMenu();
                    break;

                case CAR_LIST:
                    handleCarList();
                    break;

                default:
                    throw new IllegalStateException(
                        "Screen not implemented"
                    );
            }
        }
    }

    public void handleLogin() {

    }

    public void handleMainMenu() {

    }

    public void handleCarList() {

    }
}
