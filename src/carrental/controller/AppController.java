/**
 * Coordinates navigation between the application's terminal screens.
 * 
 * <p> Screens are managed via a stack, one login session is shared by views 
 * and all views use the same Lanterna screen.
 */

package carrental.controller;

import java.io.IOException;
import java.util.Arrays;
import java.util.Stack;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import carrental.backend.Car;
import carrental.backend.CarFilter;
import carrental.ui.AddCars;
import carrental.ui.BlockCarView;
import carrental.ui.BookingView;
import carrental.ui.CarLeasingApp;
import carrental.ui.CreateUser;
import carrental.ui.DetailedCarView;
import carrental.ui.EmployeeStats;
import carrental.ui.FilterView;
import carrental.ui.Statistics;
import carrental.ui.UserCarOverview;
import carrental.ui.UserMainPage;

/** Links the UI screens while sharing one terminal and login session. */
public class AppController {
    private final Stack<Screen> screens = new Stack<>();
    private final SessionManager session = new SessionManager();
    private final Car[] cars;
    private Car[] visibleCars = new Car[0];
    private final com.googlecode.lanterna.screen.Screen terminalScreen;
    private int selectedCarIndex;

    /**
     * Creates a controller with the login screen as its initial view.
     * 
     * @param cars vehicles available for browsing
     * @param terminalScreen the initialized and started Lanterna screen
     */
    public AppController(Car[] cars, com.googlecode.lanterna.screen.Screen terminalScreen) {
        this.cars = cars;
        this.terminalScreen = terminalScreen;
        screens.push(Screen.LOGIN);
    }

    /**
     * Runs the navigation loop until the screen stack is empty or an
     * end-of-input event is detected.
     * 
     * <p>The current session is cleared when the loop finishes, including
     * when a view throws an exception.
     * 
     * @throws IOException if terminal input or output, or a view's file operation, fails
     */
    public void run() throws IOException {
        terminalScreen.setCursorPosition(null);
        try {
            while (!screens.isEmpty()) {

                // some screens cant be closed without this...
                KeyStroke key = terminalScreen.pollInput();
                if (key != null) {
                    if (key.getKeyType() == KeyType.EOF) {
                        break;
                    }
                }

                switch (screens.peek()) {
                    case LOGIN -> handleLogin();
                    case MAIN_MENU -> handleMainMenu();
                    case FILTERS -> handleFilters();
                    case CAR_LIST -> handleCarList();
                    case CAR_DETAILS -> handleCarDetails();
                    case BOOKING -> handleBooking();
                    case BLOCKING -> handleBlocking();
                    case CREATE_USER -> handleCreateUser();
                    case ADD_CAR -> handleAddCar();
                    case FINANCIALS -> handleFinances();
                    case SHOW_EMPLOYEES -> handleEmployeeListing();
                    case EXIT -> screens.clear();
                    default -> throw new IllegalStateException("Screen not implemented: " + screens.peek());
                }
            }
        } finally {
            session.logout();
        }
    }

    private void handleLogin() throws IOException {
        MenuAction action = CarLeasingApp.login(terminalScreen, session);
        switch (action) {
            case CREATE_USER -> screens.push(Screen.CREATE_USER);
            case SHOW_MAIN_MENU -> screens.push(Screen.MAIN_MENU);
            case QUIT -> screens.clear();
        }
    }

    private void handleMainMenu() throws IOException {
        MenuAction action = UserMainPage.frontpage(terminalScreen, session.getCurrentUser().getRole());
        switch (action) {
            case SHOW_CARS -> screens.push(Screen.CAR_LIST);
            case FILTER -> screens.push(Screen.FILTERS);
            case CREATE_USER -> screens.push(Screen.CREATE_USER);
            case ADD_CAR -> screens.push(Screen.ADD_CAR);
            case LOGOUT -> logout();
            case FINANCES -> screens.push(Screen.FINANCIALS);
            case BACK -> screens.pop();
            case QUIT -> screens.clear();
            default -> { }
        }
    }

    private void handleFilters() throws IOException {
        FilterView.show(terminalScreen);
        screens.pop();
    }

    private void handleCarList() throws IOException {
        CarFilter filter = CarFilter.getInstance();

        visibleCars = Arrays.stream(cars).filter(filter::matches).toArray(Car[]::new);

        int index = UserCarOverview.selectCar(terminalScreen, visibleCars, selectedCarIndex);

        if (index == UserCarOverview.BACK) {
            screens.pop();
        } else if (index == UserCarOverview.OPEN_FILTER) {
            screens.push(Screen.FILTERS);
        } else {
            selectedCarIndex = index;
            screens.push(Screen.CAR_DETAILS);
        }
    }

    private void handleCarDetails() throws IOException {
        MenuAction action = DetailedCarView.show(terminalScreen, visibleCars, selectedCarIndex, session.getCurrentUser());
        switch (action) {
            case BACK -> screens.pop();
            case BOOK -> screens.push(Screen.BOOKING);
            case BLOCK -> screens.push(Screen.BLOCKING);
        }
    }

    private void handleBooking() throws IOException {
        BookingView.show(terminalScreen, session.getCurrentUser().getUserName());
        screens.pop();
    }

    private void handleBlocking() throws IOException {
        BlockCarView.show(terminalScreen, session.getCurrentUser().getUserName());
        screens.pop();
    }

    private void handleCreateUser() throws IOException {
        CreateUser.show(terminalScreen, session.getCurrentUser());
        screens.pop();
    }

    private void handleAddCar() throws IOException {
        AddCars.show(terminalScreen);
        screens.pop();
    }

    /**
     * Clears the current session and resets navigation to the login screen.
     */
    private void logout() {
        session.logout();
        screens.clear();
        screens.push(Screen.LOGIN);
    }

    private void handleFinances() throws IOException {
        MenuAction action = Statistics.show(terminalScreen, session.getCurrentUser().getRole(), session.getCurrentUser().getUserName());
        if(action == MenuAction.SHOW_EMPLOYEES) {
            screens.push(Screen.SHOW_EMPLOYEES);
        }
        if(action == MenuAction.BACK) {
            screens.pop();
        }
    }

    private void handleEmployeeListing() throws IOException {
        EmployeeStats.show(terminalScreen);
        screens.pop();
    }
}
