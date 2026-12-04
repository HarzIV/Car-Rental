package carrental;

import java.io.IOException;

import carrental.backend.Car;
import carrental.backend.CarLoader;
import carrental.backend.json.CarRepository;
import carrental.controller.AppController;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

public class Main {
    public static void main(String[] args) throws IOException {
        Car[] cars = CarLoader.load("data/cars.json");

        DefaultTerminalFactory factory = new DefaultTerminalFactory()
        .setForceTextTerminal(false)
        .setPreferTerminalEmulator(true)
        .setTerminalEmulatorTitle("Car Rental System");

        try (Screen terminalScreen = factory.createScreen()) {
            terminalScreen.startScreen();
            AppController controller = new AppController(cars, terminalScreen);
            controller.run();
        }
    }
}
