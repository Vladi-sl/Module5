package hw;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

class ConfigurationManager {

    private static ConfigurationManager instance;

    private Map<String, String> settings = new HashMap<>();

    private ConfigurationManager() {}

    public static synchronized ConfigurationManager getInstance() {
        if (instance == null) {
            instance = new ConfigurationManager();
        }
        return instance;
    }

    public void loadFromFile(String path) {
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("=");
                if (parts.length == 2)
                    settings.put(parts[0], parts[1]);
            }

        } catch (IOException e) {
            System.out.println("Ошибка загрузки файла");
        }
    }

    public void saveToFile(String path) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {

            for (String key : settings.keySet()) {
                writer.write(key + "=" + settings.get(key));
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Ошибка сохранения файла");
        }
    }

    public void setSetting(String key, String value) {
        settings.put(key, value);
    }

    public String getSetting(String key) {
        if (!settings.containsKey(key))
            return "Настройка не найдена";

        return settings.get(key);
    }
}

public class singleton {
    public static void main(String[] args) {

        ConfigurationManager config1 = ConfigurationManager.getInstance();
        ConfigurationManager config2 = ConfigurationManager.getInstance();

        config1.setSetting("language", "ru");
        config1.setSetting("volume", "75");
        config1.setSetting("autosave", "true");
        config1.setSetting("mode", "production");

        System.out.println(config2.getSetting("language"));
        System.out.println(config2.getSetting("volume"));

        System.out.println("Один объект? " + (config1 == config2));

        config1.saveToFile("config.txt");
    }
}