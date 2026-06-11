package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    static {

        try {
            properties = new Properties();

            FileInputStream fis =
                    new FileInputStream("src/test/resources/config/application.properties");

            properties.load(fis);

        } catch (Exception e) {
            throw new RuntimeException("Config file not found", e);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}