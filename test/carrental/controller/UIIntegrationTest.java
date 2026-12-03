package carrental.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import carrental.backend.Car;
import carrental.backend.CarLoader;
import carrental.backend.Hash;
import carrental.backend.User;
import carrental.backend.json.UserRepository;
import carrental.ui.DetailedCarView;
import carrental.ui.LoginManager;
import carrental.ui.UserCarOverview;
import carrental.ui.UserMainPage;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen.RefreshType;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.virtual.DefaultVirtualTerminal;

/** Run through test/run.sh, which isolates JSON fixtures from the real data. */
public class UIIntegrationTest {
    private static int checks;

    public static void main(String[] args) throws Exception {
        Files.createDirectories(Path.of("data"));
        Files.writeString(Path.of("data/users.json"), """
                {"users":[{"userName":"tester","hashedPassword":"%s","role":"Admin"}]}
                """.formatted(Hash.sha256("test-password")));

        Files.writeString(Path.of("data/cars.json"),
                "{\"cars\":[{\"name\":\"Fixture car\",\"deposit\":250}]}");
        check(CarLoader.load("data/cars.json")[0].depositInEuro == 250,
                "JSON deposit is displayed correctly in car details");

        User user = UserRepository.getUser("tester");
        check(user != null && user.getRole() == User.Role.ADMIN, "Repository preserves role");
        check(user.authenticate("test-password"), "Valid password authenticates");
        check(!user.authenticate("wrong"), "Invalid retry clears authentication");
        check(UserRepository.getUser("missing") == null, "Missing user returns null");

        SessionManager session = new SessionManager();
        check(!session.isLoggedIn() && session.getCurrentUser() == null, "Session starts empty");
        check(!LoginManager.login("missing", "wrong", session), "Unknown credentials return false");
        check(!LoginManager.login("tester", "wrong", session), "Wrong password returns false");
        check(!session.isLoggedIn(), "Failed login does not start a session");
        check(LoginManager.login("tester", "test-password", session), "Valid credentials return true");
        check(session.getCurrentUser().authenticated()
                && session.getCurrentUser().getRole() == User.Role.ADMIN,
                "Session stores the authenticated backend user and role");
        check(!session.login("tester", "wrong") && session.getCurrentUser() == null,
                "Failed login clears a previous session");
        check(!session.login(null, "test-password") && !session.login("tester", null),
                "Missing credentials return false");
        session.login("tester", "test-password");
        session.logout();
        check(!session.isLoggedIn() && session.getCurrentUser() == null, "Logout clears the session");

        try (TestScreen screen = new TestScreen()) {
            screen.text("missing").key(KeyType.Enter).text("wrong").key(KeyType.Enter)
                    .key(KeyType.Escape);
            check(LoginManager.login(screen) == null, "Unknown user cannot log in");
            check(screen.saw("Benutzername oder Passwort falsch."), "Failed login displays error");
        }
        try (TestScreen screen = new TestScreen()) {
            screen.text("tester").key(KeyType.Enter).text("wrong").key(KeyType.Enter)
                    .text("test-password").key(KeyType.Enter);
            User loggedIn = LoginManager.login(screen, session);
            check(loggedIn != null && loggedIn.authenticated(), "Failed password can be retried");
            check(loggedIn == session.getCurrentUser(), "UI login updates the shared session");
            check(screen.saw("*****"), "Password input is masked");
            check(!screen.saw("test-password"), "Password never appears on screen");
        }

        Car first = new Car();
        first.name = "First car";
        Car last = new Car();
        last.name = "Last car";
        Car[] cars = { first, last };
        try (TestScreen screen = new TestScreen()) {
            screen.key(KeyType.ArrowUp).key(KeyType.Enter);
            check(UserCarOverview.selectCar(screen, cars, 0) == 1, "Last car is selectable");
        }
        try (TestScreen screen = new TestScreen()) {
            screen.key(KeyType.ArrowDown).key(KeyType.Enter).key(KeyType.Escape);
            check(UserCarOverview.selectCar(screen, new Car[0], 0) == -1, "Empty list is navigable");
        }
        try (TestScreen screen = new TestScreen()) {
            screen.key(KeyType.ArrowLeft).text("b").key(KeyType.Escape);
            DetailedCarView.show(screen, cars, 0);
            check(screen.saw("Last car"), "Details wrap to previous car");
            check(screen.saw("Backend fehlt"), "Booking does not falsely report success");
        }
        try (TestScreen screen = new TestScreen()) {
            screen.key(KeyType.EOF);
            check(UserMainPage.frontpage(screen) == MenuAction.QUIT, "EOF exits menu");
        }
        for (User.Role role : User.Role.values()) {
            try (TestScreen screen = new TestScreen()) {
                screen.key(KeyType.Escape);
                UserMainPage.frontpage(screen, role);
                check(screen.saw("Hauptmenü - " + role), "Main menu receives role " + role);
            }
        }
        try (TestScreen screen = new TestScreen()) {
            screen.text("tester").key(KeyType.Enter).text("test-password").key(KeyType.Enter)
                    .key(KeyType.Enter) // main menu -> list
                    .key(KeyType.ArrowDown).key(KeyType.Enter) // list -> last car details
                    .key(KeyType.Escape) // details -> list
                    .key(KeyType.Escape) // list -> menu
                    .key(KeyType.ArrowDown).key(KeyType.Enter) // logout
                    .key(KeyType.Escape); // exit login
            new AppController(cars, screen).run();
            check(screen.saw("FAHRZEUGDETAILS"), "Controller opens real detail view");
            check(screen.saw("Hauptmenü - Admin"), "Controller passes the authenticated role to the menu");
            check(screen.loginPages() == 2, "Logout returns to login");
            check(screen.inputConsumed(), "Controller consumes full navigation sequence");
        }
        check(AppController.nextScreen(Screen.CAR_DETAILS, MenuAction.BACK) == Screen.CAR_LIST,
                "Details back transition");
        check(AppController.nextScreen(Screen.MAIN_MENU, MenuAction.FILTER) == Screen.MAIN_MENU,
                "Unimplemented actions preserve current screen");
        System.out.println("Passed " + checks + " integration checks.");
    }

    private static void check(boolean condition, String message) {
        checks++;
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static class TestScreen extends TerminalScreen {
        private final DefaultVirtualTerminal terminal;
        private final List<String> frames = new ArrayList<>();
        private int queued;
        private int consumed;

        TestScreen() throws IOException {
            this(new DefaultVirtualTerminal(new TerminalSize(100, 40)));
        }

        private TestScreen(DefaultVirtualTerminal terminal) throws IOException {
            super(terminal);
            this.terminal = terminal;
            startScreen();
        }

        TestScreen key(KeyType type) {
            terminal.addInput(new KeyStroke(type));
            queued++;
            return this;
        }

        TestScreen text(String text) {
            for (char c : text.toCharArray()) {
                terminal.addInput(new KeyStroke(c, false, false));
                queued++;
            }
            return this;
        }

        @Override
        public KeyStroke readInput() throws IOException {
            if (consumed++ >= queued) {
                throw new AssertionError("UI requested unexpected extra input");
            }
            return super.readInput();
        }

        @Override
        public synchronized void refresh(RefreshType type) throws IOException {
            super.refresh(type);
            StringBuilder frame = new StringBuilder();
            for (int y = 0; y < getTerminalSize().getRows(); y++) {
                for (int x = 0; x < getTerminalSize().getColumns(); x++) {
                    frame.append(getBackCharacter(x, y).getCharacterString());
                }
                frame.append('\n');
            }
            frames.add(frame.toString());
        }

        boolean saw(String text) {
            return frames.stream().anyMatch(frame -> frame.contains(text));
        }

        int loginPages() {
            int pages = 0;
            boolean previousLogin = false;
            for (String frame : frames) {
                boolean login = frame.contains("CAR LEASING - ANMELDUNG");
                if (login && !previousLogin) {
                    pages++;
                }
                previousLogin = login;
            }
            return pages;
        }

        boolean inputConsumed() {
            return consumed == queued;
        }
    }
}
