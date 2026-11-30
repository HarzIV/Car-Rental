package carrental.controller;

import java.io.IOException;

import carrental.backend.AdminService;
import carrental.backend.AuthService;
import carrental.backend.Car;
import carrental.backend.CarFilter;
import carrental.backend.RentalService;
import carrental.ui.AdminView;
import carrental.ui.BookingView;
import carrental.ui.CarDetailView;
import carrental.ui.FilterView;
import carrental.ui.LoginManager;
import carrental.ui.UserCarOverview;

public class AppController {
    private Screen currentScreen = Screen.CAR_LIST;
    private CarFilter filter;
    private String selectedCarID;
    private SessionManager session;
    private AuthService auth;
    private final Car[] cars;
    private final com.googlecode.lanterna.screen.Screen terminalScreen;
    private RentalService rentals;
    private AdminService admin;
    private LoginManager loginView;
    private FilterView filterView;
    private CarDetailView carDetailView;
    private BookingView bookingView;
    private AdminView adminView;

    public AppController(Car[] cars, com.googlecode.lanterna.screen.Screen terminalScreen) {
        this.cars = cars;
        this.terminalScreen = terminalScreen;
    }

    public void run() throws IOException {
        while (currentScreen != Screen.EXIT) {
            switch (currentScreen) {
                case CAR_LIST -> handleCarList();
                default -> throw new IllegalStateException("Screen not implemented: " + currentScreen);
            }
        }
    }

    private void handleCarList() throws IOException {
        UserCarOverview.ListCars(cars, terminalScreen);
        currentScreen = Screen.EXIT;
    }
}
