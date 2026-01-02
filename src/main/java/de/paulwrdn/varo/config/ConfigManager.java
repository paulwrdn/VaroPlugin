package de.paulwrdn.varo.config;

import de.paulwrdn.varo.Main;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;

public class ConfigManager {

    private static final Main plugin = Main.getInstance();
    private static final Map<String, FileConfiguration> configs = new HashMap<>();
    private static final Map<String, File> files = new HashMap<>();
    private static final String CONFIGS_FOLDER = "configs";

    public static void load(ConfigKey key){
        String fileName = key.getFileName();
        File folder = new File(plugin.getDataFolder(), CONFIGS_FOLDER);

        if (!folder.exists()){
            folder.mkdirs();
        }

        File file = new File(folder, fileName);
        if (!file.exists()) {
            try (InputStream in = plugin.getResource("configs/" + key.getFileName())) {
                if (in != null) {
                    Files.copy(in, file.toPath());
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        FileConfiguration config = YamlConfiguration.loadConfiguration(file);

        configs.put(fileName, config);
        files.put(fileName, file);

        if (!config.contains(key.getPath())) {
            config.set(key.getPath(), key.getDefaultValue());
            saveFile(fileName);
        }
    }

    private static void saveFile(String fileName) {
        FileConfiguration config = configs.get(fileName);
        File file = files.get(fileName);
        if (config != null && file != null) {
            try {
                config.save(file);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static String getString(ConfigKey key) {
        load(key);
        FileConfiguration config = configs.get(key.getFileName());
        return config.getString(key.getPath(), key.getDefaultValue().toString());
    }

    public static int getInt(ConfigKey key) {
        load(key);
        FileConfiguration config = configs.get(key.getFileName());
        return config.getInt(key.getPath(), (int) key.getDefaultValue());
    }

    public static boolean getBoolean(ConfigKey key) {
        load(key);
        FileConfiguration config = configs.get(key.getFileName());
        return config.getBoolean(key.getPath(), (boolean) key.getDefaultValue());
    }

    public static void set(ConfigKey key, Object value) {
        load(key);
        FileConfiguration config = configs.get(key.getFileName());
        config.set(key.getPath(), value);
        saveFile(key.getFileName());
    }

}
