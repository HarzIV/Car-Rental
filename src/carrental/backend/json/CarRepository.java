package carrental.backend.json;

import java.nio.file.Files;
import java.nio.file.Path;

import com.google.gson.FormattingStyle;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

// import carrental.backend.Hash;
import carrental.backend.Car;
// import carrental.backend.Hash;

public class CarRepository {
    private static final Path CARS_JSON_PATH = Path.of("data/cars.json");
    private static final FormattingStyle JSON_FORMATTING_STYLE = FormattingStyle.PRETTY.withIndent("    ");

    /**
     * Creates a new car in the Cars.json file. This way when a car is created,
     * it will be saved and can't accidentally be forgotten.
     * 
     * @return Returns {@code true} if the car was successfully created and
     *         {@code false} if a car with that license plate already exists
     *         or if there was a JSON error.
     */
    public static boolean createCar(int ageRequirement,
            String brand,
            String category,
            double consumptionPer100km,
            double deposit,
            int doors,
            int forceInHorsePower,
            int kilometerPerDay,
            String motor,
            String name,
            String numberPlate,
            double pricePerDayInEuro,
            int seats,
            String transmission) {
        try {
            // Read the JSON file
            String jsonContent = Files.readString(CARS_JSON_PATH);

            // Parse
            JsonObject root = JsonParser.parseString(jsonContent).getAsJsonObject();
            JsonArray carArray = root.getAsJsonArray("cars");

            // Check if the license plate already exists
            for (int i = 0; i < carArray.size(); i++) {
                JsonObject car = carArray.get(i).getAsJsonObject();

                String currentUserName = car.get("numberPlate").getAsString();
                if (currentUserName.equals(numberPlate)) {
                    return false;
                }
            }

            // Create new json car object
            JsonObject newCar = new JsonObject();
            newCar.addProperty("ageRequirement", ageRequirement); 
            newCar.addProperty("brand", brand); 
            newCar.addProperty("category", category); 
            newCar.addProperty("consumptionPer100km", consumptionPer100km); 
            newCar.addProperty("deposit", deposit); 
            newCar.addProperty("doors", doors); 
            newCar.addProperty("forceInHorsePower", forceInHorsePower); 
            newCar.addProperty("kilometerPerDay", kilometerPerDay); 
            newCar.addProperty("motor", motor); 
            newCar.addProperty("name", name); 
            newCar.addProperty("numberPlate", numberPlate); 
            newCar.addProperty("pricePerDayInEuro", pricePerDayInEuro); 
            newCar.addProperty("seats", seats); 
            newCar.addProperty("transmission", transmission); 

            carArray.add(newCar);

            Gson gson = new GsonBuilder().setFormattingStyle(JSON_FORMATTING_STYLE).create();

            Files.writeString(CARS_JSON_PATH, gson.toJson(root));
        } catch (Exception e) {
            return false;
        }

        return true;
    }

    /**
     * Parses the cars.json file for all cars.
     * 
     * @return Returns an array containing all cars in cars.json as a Car object.
     */
    public static Car[] getCarArray() {
        Car[] carArray = null;

        try {
            String jsonContent = Files.readString(CARS_JSON_PATH);

            // Parse
            JsonObject root = JsonParser.parseString(jsonContent).getAsJsonObject();
            JsonArray jsonCarArray = root.getAsJsonArray("cars");

            carArray = new Car[jsonCarArray.size()];

            // Get all cars out of the json file, convert them into Car objects and add them to carArray
            for (int i = 0; i < jsonCarArray.size(); i++) {
                JsonObject carObject = jsonCarArray.get(i).getAsJsonObject();
                Car car = new Car(carObject);
                carArray[i] = car;
            }
        }
        catch (Exception e) {

        }
        return carArray;
    }
}
