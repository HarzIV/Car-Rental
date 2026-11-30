package carrental;

import java.io.IOException;

import carrental.backend.Car;
import carrental.backend.CarLoader;
import carrental.controller.AppController;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

public class Main {
    public static void main(String[] args) throws IOException {
        Car[] cars = CarLoader.load("data/cars.json");

        try (Screen terminalScreen = new DefaultTerminalFactory()
                .setForceTextTerminal(true)
                .createScreen()) {
            terminalScreen.startScreen();
            AppController controller = new AppController(cars, terminalScreen);
            controller.run();
        }
    }
}
