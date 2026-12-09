package carrental.backend.json;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class EmployeeRepository {
    private static final Path EMPLOYEE_PATH = Path.of("data/employees.json");
    private static final Path STATISTICS_PATH = Path.of("data/statistics.json");

    /**
     * This constructor writes a new employee in employees.json
     * Every value is set to a standard value except of the username
     * @param username
     * @throws IOException
     */
    public EmployeeRepository(String username) throws IOException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        JsonObject root = JsonParser.parseString(Files.readString(EMPLOYEE_PATH)).getAsJsonObject();
        JsonArray employees = root.getAsJsonArray("employees");

        JsonObject newEmployee = new JsonObject();
        newEmployee.addProperty("userName", username);
        newEmployee.addProperty("carsRentedOut", 0);
        newEmployee.addProperty("revenueInEuros", 0.0);

        employees.add(newEmployee);

        Files.writeString(EMPLOYEE_PATH, gson.toJson(root));
    }


    /**
     * @param username
     * @return cars rented out by the employee
     * @throws IOException
     */
    public static int getCarsRentedOut(String username) throws IOException {
        String json = Files.readString(EMPLOYEE_PATH);
        String arrayName = "employees";

        JsonObject root = JsonParser.parseString(json).getAsJsonObject();

        for (JsonElement element : root.getAsJsonArray(arrayName)) {
            JsonObject object = element.getAsJsonObject();

            if (object.has("userName")
                    && !object.get("userName").isJsonNull()
                    && object.get("userName").getAsString().equals(username)) {

                return object.get("carsRentedOut").getAsInt();
            }
        }

        return -1;
    }

    /**
     * @param username
     * @return (double) revenue made by the employee
     * @throws IOException
     */
    public static double getRevenueOfEmployee(String username) throws IOException {
        String json = Files.readString(EMPLOYEE_PATH);
        String arrayName = "employees";

        JsonObject root = JsonParser.parseString(json).getAsJsonObject();

        for (JsonElement element : root.getAsJsonArray(arrayName)) {
            JsonObject object = element.getAsJsonObject();

            if (object.has("userName")
                    && !object.get("userName").isJsonNull()
                    && object.get("userName").getAsString().equals(username)) {

                return object.get("revenueInEuros").getAsDouble();
            }
        }

        return -1.0;
    }

    /**
     * Add one to "carsRentedOut" by employee
     * @param username
     * @throws IOException
     */
    public void AddRentedCar(String username) throws IOException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        JsonObject root = JsonParser.parseString(Files.readString(EMPLOYEE_PATH)).getAsJsonObject();
        JsonArray employees = root.getAsJsonArray("employees");

        for (JsonElement element : employees) {
            JsonObject e = element.getAsJsonObject();
            if (e.get("userName").getAsString().equals(username)) {
                e.addProperty("carsRentedOut", e.get("carsRentedOut").getAsInt() + 1);
            }
        }

        Files.writeString(EMPLOYEE_PATH, gson.toJson(root));
    }

    /**
     * Adds "revenueInEuros" onto total "revenueInEuros" of employee
     * @param username username of employee
     * @param revenueInEuros desired additional revenue
     * @throws IOException
     */
    public void AddRevenue(String username, double revenueInEuros) throws IOException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        // Write employee stats
        JsonObject root = JsonParser.parseString(Files.readString(EMPLOYEE_PATH)).getAsJsonObject();
        JsonArray employees = root.getAsJsonArray("employees");

        for (JsonElement element : employees) {
            JsonObject e = element.getAsJsonObject();
            if (e.get("userName").getAsString().equals(username)) {
                e.addProperty("revenueInEuros", e.get("revenueInEuros").getAsDouble() + revenueInEuros);
            }
        }

        Files.writeString(EMPLOYEE_PATH, gson.toJson(root));

        // Update general stats
        root = JsonParser.parseString(Files.readString(STATISTICS_PATH)).getAsJsonObject();
        JsonArray stats = root.getAsJsonArray();

        for (JsonElement element : stats) {
            JsonObject e = element.getAsJsonObject();
            e.addProperty("revenueInEuros", e.get("revenueInEuros").getAsDouble() + revenueInEuros);
        }

        Files.writeString(EMPLOYEE_PATH, gson.toJson(root));
    }

    /**
     * @return every employee username
     */
    public static String[] GetEveryEmployee() throws IOException{
        List<String> temp = new ArrayList<>();

        String json = Files.readString(EMPLOYEE_PATH);
        String arrayName = "employees";

        JsonObject root = JsonParser.parseString(json).getAsJsonObject();

        for (JsonElement element : root.getAsJsonArray(arrayName)) {
            JsonObject object = element.getAsJsonObject();

            if (object.has("userName")
                    && !object.get("userName").isJsonNull()) {

                temp.add(object.get("userName").getAsString());
            }
        }

        return temp.toArray(new String[0]);
    }
}
