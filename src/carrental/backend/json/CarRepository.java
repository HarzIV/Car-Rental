package carrental.backend.json;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import com.google.gson.FormattingStyle;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import carrental.backend.DateRange;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;

import javax.management.relation.Role;

import carrental.backend.Car;


public class CarRepository {
    private static final Path CARS_JSON_PATH = Path.of("data/cars.json");
    private static final Path CAR_AVAILABILTIY = Path.of("data/availability.json");

    private static final FormattingStyle JSON_FORMATTING_STYLE = FormattingStyle.PRETTY.withIndent("    ");

    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private static final String DEFAULT_BOOKING_REASON = "booked";
    private static final Path STATISTICS_PATH = Path.of("data/statistics.json");
    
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
     *         Returns an empty array when there are no cars in cars.json.
     */
    public static Car[] getCarArray() {
        Car[] carArray = {};

        try {
            String jsonContent = Files.readString(CARS_JSON_PATH);

            // Parse
            JsonObject root = JsonParser.parseString(jsonContent).getAsJsonObject();
            JsonArray jsonCarArray = root.getAsJsonArray("cars");

            carArray = new Car[jsonCarArray.size()];

            // Get all cars out of the json file, convert them into Car objects and add them
            // to carArray
            for (int i = 0; i < jsonCarArray.size(); i++) {
                JsonObject carObject = jsonCarArray.get(i).getAsJsonObject();
                Car car = new Car(carObject);
                carArray[i] = car;
            }
        } catch (Exception e) {

        }
        return carArray;
    }

    /**
     * Returns the availabiliy - current time is handeled by this method
     * 
     * @param car
     * @param role
     * @return If car is available currently or not
     */
    public static boolean checkIfCarisCurrentlyAvailable(Car car) throws IOException {
        Instant timeOfCheck = Instant.now();

        return checkIfCarisCurrentlyAvailable(car, timeOfCheck);
    }

    /**
     * Returns the availabiliy - Use this for checks in the future only
     * 
     * @param car
     * @param role
     * @param timeOfCheck
     * @return If car is available currently or not
     */
    public static boolean checkIfCarisCurrentlyAvailable(Car car, Instant timeOfCheck) throws IOException {
        String plate = car.numberPlate;

        String json = Files.readString(CAR_AVAILABILTIY);
        String arrayName = "notAvailable";

        JsonObject root = JsonParser.parseString(json).getAsJsonObject();

        for (JsonElement element : root.getAsJsonArray(arrayName)) {
            JsonObject object = element.getAsJsonObject();

            if (object.has("numberPlate")
                    && !object.get("numberPlate").isJsonNull()
                    && object.get("numberPlate").getAsString().equals(plate)) {

                // Store unavailability dates
                String from = object.get("from").getAsString();
                String to = object.get("to").getAsString();

                // Convert them to Instant for comparision
                Instant unavailableFrom = LocalDate.parse(from, TIME_FORMAT).atStartOfDay(ZoneId.of("Europe/Berlin"))
                        .toInstant();
                Instant unavailableTo = LocalDate.parse(to, TIME_FORMAT).atStartOfDay(ZoneId.of("Europe/Berlin"))
                        .toInstant();

                // If the time of check is between from and to
                if (!timeOfCheck.isBefore(unavailableFrom) && timeOfCheck.isBefore(unavailableTo)) {
                    return false;
                } else {
                    continue;
                }
            }
        }

        return true;
    }

    /**
     * Checks if a String array contains a certain String as a member.
     * 
     * @param array  Array to search in
     * @param member String to search for
     * @return Returns {@code true} if the array contains the member and
     *         {@code false} if it doesn't
     */
    private static boolean contains(String[] array, String member) {
        boolean isIn = false;

        for (String instance : array) {
            if (member.equals(instance)) {
                isIn = true;
                break;
            } else if (instance == null) {
                break;
            }
        }

        return isIn;
    }

    /**
     * Finds all different instances of the specified category.
     * 
     * @param category The category for with the method should check in the JSON
     *                 file
     * @return Returns an empty array if there are no instances of that category.
     *         Other
     *         it return an array filled with all the instances.
     */
    private static String[] getInstancesOfCaterogry(String category) {
        String[] instances = {};

        try {
            String jsonContent = Files.readString(CARS_JSON_PATH);

            // Parse
            JsonObject root = JsonParser.parseString(jsonContent).getAsJsonObject();
            JsonArray jsonCarArray = root.getAsJsonArray("cars");

            instances = new String[jsonCarArray.size()];

            // Loop over car array and save every new instance of the category
            int instanceCount = 0;
            for (int i = 0; i < jsonCarArray.size(); i++) {
                JsonObject carObject = jsonCarArray.get(i).getAsJsonObject();
                String currentInstance = carObject.get(category).getAsString();

                if (!contains(instances, currentInstance)) {
                    instances[instanceCount] = currentInstance;
                    instanceCount++;
                }
            }

            // Cut off null section
            instances = Arrays.copyOf(instances, instanceCount);
        } catch (Exception e) {

        }
        return instances;
    }

    /**
     * @return Returns all different categorys of cars.
     */
    public static String[] getCarCategorys() {
        return getInstancesOfCaterogry("category");
    }

    /**
     * @return Returns all different types of motors.
     */
    public static String[] getMotorTypes() {
        return getInstancesOfCaterogry("motor");
    }

    /**
     * @return Returns all different types of transmissions.
     */
    public static String[] getTransmissionTypes() {
        return getInstancesOfCaterogry("transmission");
    }

    /**
     * Books a car if it's still available in {@code daterange} time.
     * 
     * @param numberplate
     * @param username
     * @param daterange
     * @param totalPrice
     * @return if it worked or not
     * @throws IOException
     */
    public static boolean bookCar(Car carObject, String username, DateRange daterange, double totalPrice)
            throws IOException {
        JsonObject newTimespan = new JsonObject();
        // Numberplate
        // from Array
        // to Array
        // reason Array
        // Username Array

        if (!isCarAvailable(carObject, daterange)) {
            return false;
        }

        String numberplate = carObject.numberPlate;

        if (!isCarInList(numberplate)) {
            JsonObject newCar = new JsonObject();
            newCar.addProperty("numberPlate", numberplate);
            newCar.add("timeSpans", new JsonArray());

            try {
                // reading the JSON file
                String jsonContent = Files.readString(CAR_AVAILABILTIY);

                // parse
                JsonObject root = JsonParser.parseString(jsonContent).getAsJsonObject();
                JsonArray unavailabilityArray = root.getAsJsonArray("notAvailable");

                unavailabilityArray.add(newCar);

                Gson gson = new GsonBuilder().setFormattingStyle(JSON_FORMATTING_STYLE).create();

                Files.writeString(CAR_AVAILABILTIY, gson.toJson(root));
            } catch (Exception e) {
                return false;
            }
        }

        newTimespan.addProperty("from", daterange.start().toString());
        newTimespan.addProperty("to", daterange.end().toString());
        newTimespan.addProperty("reason", DEFAULT_BOOKING_REASON);
        newTimespan.addProperty("userName", username);

        // Write to availability.json
        try {
            // reading the JSON file
            String jsonContent = Files.readString(CAR_AVAILABILTIY);

            // parse
            JsonObject root = JsonParser.parseString(jsonContent).getAsJsonObject();
            JsonArray notAvailable = root.getAsJsonArray("notAvailable");

            JsonArray timeSpans = null;
            for (JsonElement element : notAvailable) {
                JsonObject car = element.getAsJsonObject();
                if (car.get("numberPlate").getAsString().equals(numberplate)) {
                    timeSpans = car.getAsJsonArray("timeSpans");
                    break;
                }
            }

            timeSpans.add(newTimespan);

            Gson gson = new GsonBuilder().setFormattingStyle(JSON_FORMATTING_STYLE).create();

            Files.writeString(CAR_AVAILABILTIY, gson.toJson(root));

            // Update statistics.json

            JsonObject financial_root = JsonParser.parseString(Files.readString(STATISTICS_PATH)).getAsJsonObject();

            JsonObject financial = financial_root.getAsJsonArray("financial").get(0).getAsJsonObject();

            double revenue = financial.get("revenueInEuros").getAsDouble();
            financial.addProperty("revenueInEuros", revenue + totalPrice);

            Files.writeString(STATISTICS_PATH, new GsonBuilder().setPrettyPrinting().create().toJson(financial_root));

            // Log book
            String log = """
                    Das Auto %s wurde vom %s bis %s von %s gebucht. Preis: %.2f € insgesamt.
                    """.formatted(
                    numberplate,
                    daterange.start().format(TIME_FORMAT),
                    daterange.end().format(TIME_FORMAT),
                    username,
                    totalPrice);
            LogBookingActivity(log);

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Blocks a car if for {@code daterange} time.
     * 
     * @param numberplate
     * @param username
     * @param daterange
     * @param reason
     * @return if it worked or not
     * @throws IOException
     */
    public static boolean blockCar(String numberplate, String username, DateRange daterange, String reason) throws IOException {
        JsonObject newTimespan = new JsonObject();

        if (!isCarInList(numberplate)) {
            JsonObject newCar = new JsonObject();
            newCar.addProperty("numberPlate", numberplate);
            newCar.add("timeSpans", new JsonArray());

            try {
                // reading the JSON file
                String jsonContent = Files.readString(CAR_AVAILABILTIY);

                // parse
                JsonObject root = JsonParser.parseString(jsonContent).getAsJsonObject();
                JsonArray unavailabilityArray = root.getAsJsonArray("notAvailable");

                unavailabilityArray.add(newCar);

                Gson gson = new GsonBuilder().setFormattingStyle(JSON_FORMATTING_STYLE).create();

                Files.writeString(CAR_AVAILABILTIY, gson.toJson(root));
            } catch (Exception e) {
                return false;
            }
        }

        newTimespan.addProperty("from", daterange.start().toString());
        newTimespan.addProperty("to", daterange.end().toString());
        newTimespan.addProperty("reason", reason);
        newTimespan.addProperty("userName", username);

        // Write to availability.json
        try {
            // reading the JSON file
            String jsonContent = Files.readString(CAR_AVAILABILTIY);

            // parse
            JsonObject root = JsonParser.parseString(jsonContent).getAsJsonObject();
            JsonArray notAvailable = root.getAsJsonArray("notAvailable");

            JsonArray timeSpans = null;
            for (JsonElement element : notAvailable) {
                JsonObject car = element.getAsJsonObject();
                if (car.get("numberPlate").getAsString().equals(numberplate)) {
                    timeSpans = car.getAsJsonArray("timeSpans");
                    break;
                }
            }

            timeSpans.add(newTimespan);

            Gson gson = new GsonBuilder().setFormattingStyle(JSON_FORMATTING_STYLE).create();

            Files.writeString(CAR_AVAILABILTIY, gson.toJson(root));

            // Update statistics.json

            JsonObject financial_root = JsonParser.parseString(Files.readString(STATISTICS_PATH)).getAsJsonObject();

            JsonObject financial = financial_root.getAsJsonArray("financial").get(0).getAsJsonObject();

            Files.writeString(STATISTICS_PATH, new GsonBuilder().setPrettyPrinting().create().toJson(financial_root));

            // Log book
            String log = """
                    Das Auto %s wurde vom %s bis %s von %s gesperrt. Grund: %s.
                    """.formatted(
                    numberplate,
                    daterange.start().format(TIME_FORMAT),
                    daterange.end().format(TIME_FORMAT),
                    username,
                    reason);
            LogBookingActivity(log);

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private static void LogBookingActivity(String logEntry) throws IOException {
        JsonObject root = JsonParser.parseString(Files.readString(CAR_AVAILABILTIY)).getAsJsonObject();

        JsonArray oldLog = root.has("log") ? root.getAsJsonArray("log") : new JsonArray();

        JsonArray newLog = new JsonArray();
        newLog.add(logEntry);
        newLog.addAll(oldLog);

        root.add("log", newLog);

        Files.writeString(CAR_AVAILABILTIY,
                new GsonBuilder().setFormattingStyle(JSON_FORMATTING_STYLE).create().toJson(root));
    }

    public static String getBookingActivityLog() throws IOException {
        JsonObject root = JsonParser.parseString(Files.readString(CAR_AVAILABILTIY)).getAsJsonObject();

        if (!root.has("log") || root.getAsJsonArray("log").size() == 0) {
            return "Keine Buchungen vorhanden.";
        }

        JsonArray log = root.getAsJsonArray("log");
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < log.size(); i++) {
            sb.append(i + 1)
                    .append(". ")
                    .append(log.get(i).getAsString().strip())
                    .append(System.lineSeparator());
        }

        return sb.toString();
    }

    private static boolean isCarInList(String plate) throws IOException {
        String json = Files.readString(CAR_AVAILABILTIY);
        String arrayName = "notAvailable";

        JsonObject root = JsonParser.parseString(json).getAsJsonObject();

        for (JsonElement element : root.getAsJsonArray(arrayName)) {
            JsonObject object = element.getAsJsonObject();

            if (object.has("numberPlate")
                    && !object.get("numberPlate").isJsonNull()
                    && object.get("numberPlate").getAsString().equals(plate)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Get all days on which a specific car is unavailable.
     * @param car The car for which to check
     * @return Returns array containing all unavailable days LocalDate
     * @throws IOException
     */
    public static LocalDate[] getUnavailableDays(Car car) {
        ArrayList<LocalDate> unavailableDays = new ArrayList<>();
        
        try {
            String availabilityFile = Files.readString(CAR_AVAILABILTIY);
            JsonObject root = JsonParser.parseString(availabilityFile).getAsJsonObject();

            for (JsonElement element : root.getAsJsonArray("notAvailable")) {
                JsonObject object = element.getAsJsonObject();
    
                if (object.get("numberPlate").getAsString().equals(car.numberPlate)) {
                    JsonArray timeSpans = object.getAsJsonArray("timeSpans");
                    
                    for (JsonElement timeSpan : timeSpans) {
                        System.out.println("here");
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
                        LocalDate from = LocalDate.parse(timeSpan.getAsJsonObject().get("from").getAsString(), formatter);
                        LocalDate to = LocalDate.parse(timeSpan.getAsJsonObject().get("to").getAsString(), formatter);
    
                        // need to execute at leas once, incase the car is only unavailable to on day
                        do {
                            unavailableDays.add(from);
                            from = from.plusDays(1);
    
                        } while(!from.isEqual(to));
                        // Add last day
                        unavailableDays.add(to);
                    }
    
                    // Break out of the loop because the car has been found
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }


        return unavailableDays.toArray(new LocalDate[unavailableDays.size()]);
    }

    /**
     * Checks if a car is available for the specified range.
     * @param car
     * @param dateRange
     * @return Returns {@code true} if the car is available and {@code false} if it is not available.
     */
    public static boolean isCarAvailable(Car car, DateRange dateRange) {
        LocalDate[] unavailableDays = getUnavailableDays(car);
        
        for (LocalDate date : unavailableDays) {
            if (!date.isBefore(dateRange.start()) && !date.isAfter(dateRange.end())) {
                return false;
            }
        }

        return true;
    }
}
