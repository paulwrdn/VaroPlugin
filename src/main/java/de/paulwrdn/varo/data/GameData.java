package de.paulwrdn.varo.data;

import de.paulwrdn.varo.game.GameState;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

public class GameData {

    private final File file;
    private final YamlConfiguration config;

    public GameData(File file){
        this.file = file;
        this.config = YamlConfiguration.loadConfiguration(file);
    }

    public void save(GameState state){
        config.set("gamestate", state.name());
        saveFile();
    }

    public GameState load(){
        if (!config.contains("gamestate")) return GameState.LOBBY;
        return GameState.valueOf(config.getString("gamestate"));
    }

    public void saveFile(){
        try {
            config.save(file);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}
