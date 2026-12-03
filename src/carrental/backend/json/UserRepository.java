package carrental.backend.json;

import java.nio.file.Files;
import java.nio.file.Path;

import com.google.gson.FormattingStyle;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import carrental.backend.Hash;
import carrental.backend.User;

/**
 * An abtraction layer for working with the users.json
 */ 
public class UserRepository {
    private static final Path USERS_JSON_PATH = Path.of("data/users.json");
    private static final FormattingStyle JSON_FORMATTING_STYLE = FormattingStyle.PRETTY.withIndent("    ");

    /**
     * Creates a new user in the users.json
     * 
     * @param userName  The username
     * @param password  The password (not hashed)
     * @param role      The role of the new user. This can be {@code User.Role.ADMIN},
     *                  {@code User.Role.EMPLOYEE} or {@code User.Role.CLIENT}
     *
     * @return  Returns {@code true} if the user was successfully created and 
     *          {@code false} if the user already exists or the JSON file was
     *          either not found or wrongly formatted.
     */
    public static boolean createUser(String userName, String password, User.Role role) {
        String hashedPassword = Hash.sha256(password);

        // creation of the new json user object
        JsonObject newUser = new JsonObject();
        newUser.addProperty("userName", userName);
        newUser.addProperty("hashedPassword", hashedPassword);
        newUser.addProperty("role", role.toString());

        try {
            // reading the JSON file
            String jsonContent = Files.readString(USERS_JSON_PATH);

            // parse
            JsonObject root = JsonParser.parseString(jsonContent).getAsJsonObject();
            JsonArray userArray = root.getAsJsonArray("users");

            for (int i = 0; i < userArray.size(); i++) {
                JsonObject user = userArray.get(i).getAsJsonObject();

                String currentUserName = user.get("userName").getAsString();
                if (currentUserName.equals(userName)) {
                    return false;
                }
            }
            
            userArray.add(newUser);

            Gson gson = new GsonBuilder().setFormattingStyle(JSON_FORMATTING_STYLE).create();

            Files.writeString(USERS_JSON_PATH, gson.toJson(root));
        }
        catch (Exception e) {
            return false;
        }

        return true;
    }

    /**
     * Searches for a user in the users.json
     * 
     * @param userName  The username
     *
     * @return  Returns a {@code User} object containing the users data if the 
     *          user was found or {@code null} if the JSON file was
     *          not found, wrongly formatted or the user wasn't found
     */
    public static User getUser(String userName) {
        User result = null;

        try {
            // reading the JSON file
            String jsonContent = Files.readString(USERS_JSON_PATH);

            // parse
            JsonArray userArray = JsonParser.parseString(jsonContent)
                                            .getAsJsonObject()
                                            .getAsJsonArray("users");

            for (int i = 0; i < userArray.size(); i++) {
                JsonObject user = userArray.get(i).getAsJsonObject();

                String currentUserName = user.get("userName").getAsString();
                if (!currentUserName.equals(userName)) {
                    // current user is not the one
                    continue;
                }

                int userID = i;
                User.Role role = User.Role.stringToEnum(user.get("role").getAsString());
                String hashedPassword = user.get("hashedPassword").getAsString();

                // assign the user
                result = new User(userName, userID, role, hashedPassword);
            }
        }
        catch (Exception e) {

        }

        return result;
    }

    /**
     * Deletes a user in the users.json
     * 
     * @param id  The users ID
     *
     * @return  Returns {@code true} if the user was successfully removed or {@code false}
     *          if the JSON file was not found, wrongly formatted or the id doesn't exist.
     */
    public static boolean deleteUser(int id) {
        try {
            // reading the JSON file
            String jsonContent = Files.readString(USERS_JSON_PATH);

            // parse
            JsonObject root = JsonParser.parseString(jsonContent).getAsJsonObject();
            JsonArray userArray = root.getAsJsonArray("users");

            if (id < userArray.size()) {
                userArray.remove(id);
                
                return false;
            }

            Gson gson = new GsonBuilder().setFormattingStyle(JSON_FORMATTING_STYLE).create();
            Files.writeString(USERS_JSON_PATH, gson.toJson(root));
        }
        catch (Exception e) {
            return false;
        }

        return true;
    }
}
