package flashcards.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class JsonFileManager {
    private HashMap<String, String> flashcards;
    private final String DIRECTORY_PATH = "Talie";
    public HashMap<String, String> readFromFile (String filePath) {
        flashcards = new HashMap<>();

        try {
            // Read the existing JSON file
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode rootNode = objectMapper.readTree(new File(filePath));
            // Modify the JSON data as needed
            if (((JsonNode) rootNode).isObject()) {
                rootNode.fields().forEachRemaining(node -> {
                    String key = node.getKey();
                    String value = node.getValue().toString();
                    flashcards.put(key, value);
                });
            }
        } catch (IOException e) {
            System.err.println("Error writing to the JSON file: " + e.getMessage());
        }

        return flashcards;
    }
    public void writeToFile (String filePath, String key, String value) {
        try {
            // Read the existing JSON file
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode rootNode = objectMapper.readTree(new File(filePath));
            // Modify the JSON data as needed
            if (((JsonNode) rootNode).isObject()) {
                ObjectNode objectNode = (ObjectNode) rootNode;
                objectNode.put(key, value);
            }

            // Write the modified JSON back to the file
            objectMapper.writeValue(new File(filePath), rootNode);

            System.out.println("Data added to the existing JSON file successfully.");
        } catch (IOException e) {
            System.err.println("Error writing to the JSON file: " + e.getMessage());
        }
    }

    public String[] getDeckNames () {
        File directory = new File(DIRECTORY_PATH);

        // Get a list of all files in the directory
        String[] files = directory.list();

        // Print the names of all files
        if (files != null) {
            return files;
        } else {
            return new String[0];
        }
    }
}
