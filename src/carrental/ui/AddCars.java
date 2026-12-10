package carrental.ui;
import java.io.IOException;

import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.input.KeyStroke;

import carrental.backend.json.CarRepository;
import carrental.ui.menus.BasicMenu;
import carrental.ui.element.Input;
import carrental.ui.element.IntegerInput;
import carrental.ui.element.Title;
import carrental.ui.element.Element;
import carrental.ui.element.FloatingPointInput;
import carrental.ui.element.Button;
import carrental.ui.element.Text;

public class AddCars {
    private static final String[] inputNames = {
        "Mindestalter:               ",
        "Marke:                      ",
        "Kategorie:                  ",
        "Verbrauch pro 100km         ",
        "Kaution:                    ",
        "Türen:                      ",
        "Leistung in HP:             ",
        "Maximale Kilometer pro Tag: ",
        "Motor:                      ",
        "Name:                       ",
        "Nummernschild:              ",
        "Preis pro Tag:              ",
        "Sitze:                      ",
        "Getriebe:                   ",
    };

    private static enum InputType {
        StringInput,
        IntegerInput,
        FloatingPointInput
    }

    private static final InputType[] inputTypes = {
        InputType.IntegerInput,
        InputType.StringInput,
        InputType.StringInput,
        InputType.FloatingPointInput,
        InputType.FloatingPointInput,
        InputType.IntegerInput,
        InputType.IntegerInput,
        InputType.IntegerInput,
        InputType.StringInput,
        InputType.StringInput,
        InputType.StringInput,
        InputType.FloatingPointInput,
        InputType.IntegerInput,
        InputType.StringInput,
    };

    private static final String[] buttonNames = {
        "Neues Auto speichern",
        "Zurücksetzen",
        "Zurück"
    };

    /**
     * Clears all inputs in the given array, by setting them to ""
     * @param inputs
     */
    private static void clearInputs(Input[] inputs) {
        for (Input input : inputs) {
            input.setInput("");
        }
    }

    /**
     * Show the UI page to add cars.
     * @param screen
     * @throws IOException
     */
    public static void show(Screen screen) throws IOException {
        Element title = new Title().setText("Create new Car");
        
        // Create all inputs
        Input[] inputs = new Input[inputNames.length];
        for (int i = 0; i < inputNames.length; i++) {
            String name = inputNames[i];
            switch (inputTypes[i]) {
                case StringInput -> {
                    inputs[i] = new Input().setText(name);
                }
                case IntegerInput -> {
                    inputs[i] = new IntegerInput().setText(name);
                }
                case FloatingPointInput -> {
                    inputs[i] = new FloatingPointInput().setText(name);
                }
            }
        }

        // Create all options
        Button[] buttons = new Button[buttonNames.length];
        for (int i = 0; i < buttonNames.length; i++) {
            String name = buttonNames[i];
            Button button = new Button().setText(name);
            buttons[i] = button;
        }

        // Add all elements
        BasicMenu menu = new BasicMenu(title);
        menu.addElements(inputs);
        menu.addElements(new Text()); // Empty line to visually seperate the buttons, from the rest
        menu.addElements(buttons);

        KeyStroke key = new KeyStroke(KeyType.Unknown);

        while (menu.isOpen()) {
            menu.draw(screen);

            key = screen.readInput();
            Element element = menu.update(key);

            if (key.getKeyType() != KeyType.Enter) {
                continue;
            }

            // When user presses save car
            if (element == buttons[0]) {
                try {
                    boolean success = CarRepository.createCar(
                        Integer.parseInt(inputs[0].getInput()),
                        inputs[1].getInput(),
                        inputs[2].getInput(),
                        Double.parseDouble(inputs[3].getInput()),
                        Double.parseDouble(inputs[4].getInput()),
                        Integer.parseInt(inputs[5].getInput()),
                        Integer.parseInt(inputs[6].getInput()),
                        Integer.parseInt(inputs[7].getInput()),
                        inputs[8].getInput(),
                        inputs[9].getInput(),
                        inputs[10].getInput(),
                        Double.parseDouble(inputs[11].getInput()),
                        Integer.parseInt(inputs[12].getInput()),
                        inputs[13].getInput());

                    if (success) {
                        clearInputs(inputs);
                    }
                } catch (Exception e) {
                    // Do nothing as this is caused by an input having the wrong format
                }
            }
            // Reset Inputs
            else if (element == buttons[1]) {
                clearInputs(inputs);
            }
             // Go back
            else if (element == buttons[2]) {
                menu.close();
            }
        }

        return;
    }
}
