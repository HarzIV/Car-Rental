package carrental;

import java.io.IOException;

import carrental.backend.Car;
import carrental.backend.json.CarRepository;
import carrental.controller.AppController;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

public class Main {
    public static void main(String[] args) throws IOException {
        Car[] cars = CarRepository.getCarArray();

        DefaultTerminalFactory factory = new DefaultTerminalFactory();
        factory.setForceTextTerminal(true);

        try (Screen terminalScreen = factory.createScreen()) {
            terminalScreen.startScreen();
            AppController controller = new AppController(cars, terminalScreen);
            controller.run();
        }
    }
}
