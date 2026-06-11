package utils;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class JsonReader {

    private static JsonNode jsonNode;

    static {

        try {
            ObjectMapper mapper = new ObjectMapper();

            jsonNode = mapper.readTree(
                    new File("src/test/resources/testdata/booking-data.json")
            );

        } catch (Exception e) {
            throw new RuntimeException("JSON file not found", e);
        }
    }

    public static String get(String key) {
        return jsonNode.get(key).asText();
    }
}