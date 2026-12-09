package carrental.backend.json;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class AdminRepository {
    private static final Path STATISTICS_PATH = Path.of("data/statistics.json");

    /**
     * @return (double) total revenue made by the company
     * @throws IOException
     */
    public static double getTotalRevenue() throws IOException {
        String json = Files.readString(STATISTICS_PATH);
        String arrayName = "financial";

        JsonObject root = JsonParser.parseString(json).getAsJsonObject();

        for (JsonElement element : root.getAsJsonArray(arrayName)) {
            JsonObject object = element.getAsJsonObject();
            return object.get("revenueInEuros").getAsDouble();
        }

        return -1.0;
    }

    /**
     * @return (double) total expenditures
     * @throws IOException
     */
    public static double getTotalExpenditures() throws IOException {
        String json = Files.readString(STATISTICS_PATH);
        String arrayName = "financial";

        JsonObject root = JsonParser.parseString(json).getAsJsonObject();

        for (JsonElement element : root.getAsJsonArray(arrayName)) {
            JsonObject object = element.getAsJsonObject();
            return object.get("expendituresInEuros").getAsDouble();
        }

        return -1.0;
    }
}
