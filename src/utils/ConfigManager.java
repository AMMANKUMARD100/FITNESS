package utils;

import java.io.*;
import java.util.Properties;

/**
 * Configuration manager for database and application settings
 */
public class ConfigManager {
    private static final Properties properties = new Properties();
    private static final String CONFIG_FILE = "config.properties";

    static {
        loadConfig();
    }

    private static void loadConfig() {
        try {
            File configFile = new File(CONFIG_FILE);
            if (configFile.exists()) {
                try (InputStream input = new FileInputStream(configFile)) {
                    properties.load(input);
                }
            } else {
                createDefaultConfig();
            }
        } catch (IOException e) {
            createDefaultConfig();
        }
    }

    private static void createDefaultConfig() {
        properties.setProperty("db.url", "jdbc:mysql://localhost:3306/fittrack_pro?allowPublicKeyRetrieval=true&useSSL=false");
        properties.setProperty("db.user", "root");
        properties.setProperty("db.password", "root");
        properties.setProperty("app.name", "FitTrack Pro");
        properties.setProperty("app.version", "1.0.0");
        saveConfig();
    }

    public static String get(String key) {
        return properties.getProperty(key, "");
    }

    public static String get(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    public static void set(String key, String value) {
        properties.setProperty(key, value);
        saveConfig();
    }

    private static void saveConfig() {
        try (OutputStream output = new FileOutputStream(CONFIG_FILE)) {
            properties.store(output, "FitTrack Pro Configuration");
        } catch (IOException e) {
            System.err.println("Failed to save configuration: " + e.getMessage());
        }
    }
}
