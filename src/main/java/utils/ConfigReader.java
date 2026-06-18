package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;
    private static final String CONFIG_FILE_PATH = "src/test/resources/config.properties";

    static {
        try {
            properties = new Properties();
            FileInputStream fis = new FileInputStream(CONFIG_FILE_PATH);
            properties.load(fis);
            fis.close();

            // Validasi API Key
            String apiKey = getProperty("api.key");
            if (apiKey == null || apiKey.isEmpty() || apiKey.equals("YOUR_API_KEY_HERE")) {
                System.out.println("⚠️  WARNING: API Key tidak ditemukan atau masih default!");
                System.out.println("⚠️  Pastikan Anda sudah mengisi api.key di config.properties");
            } else {
                System.out.println("✅ API Key ditemukan: " + apiKey.substring(0, 8) + "****");
            }

        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties file");
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getBaseUrl() {
        return getProperty("api.base.url");
    }

    public static String getApiKey() {
        return getProperty("api.key");
    }

    public static String getUsersEndpoint() {
        return "/api/users";
    }

    public static String getUserEndpoint(int userId) {
        return "/api/users/" + userId;
    }

    public static int getConnectionTimeout() {
        String timeout = getProperty("api.connection.timeout");
        return timeout != null ? Integer.parseInt(timeout) : 5000;
    }

    public static int getSocketTimeout() {
        String timeout = getProperty("api.socket.timeout");
        return timeout != null ? Integer.parseInt(timeout) : 5000;
    }
}