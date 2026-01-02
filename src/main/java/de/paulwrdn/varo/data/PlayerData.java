package de.paulwrdn.varo.data;

import de.paulwrdn.varo.player.PlayerRole;
import de.paulwrdn.varo.player.VaroPlayer;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

public class PlayerData {

    private final File file;
    private final YamlConfiguration config;

    public PlayerData(File file){
        this.file = file;
        this.config = YamlConfiguration.loadConfiguration(file);
    }

    public void save(VaroPlayer player) {
        String path = player.getUuid().toString();

        config.set(path + ".name", player.getName());
        config.set(path + ".kills", player.getKills());
        config.set(path + ".alive", player.isAlive());
        config.set(path + ".role", player.getPlayerRole().name());

        if (player.getTeam() != null){
            config.set(path + ".teamID", player.getTeam().getId());
        }

        saveFile();
    }

    public VaroPlayer load(UUID uuid){
        String path = uuid.toString();
        if (!config.contains(path)) return null;

        String name = config.getString(path + ".name");
        int kills = config.getInt(path + ".kills");
        boolean alive = config.getBoolean(path + ".alive");
        String roleString = config.getString(path + ".role", "PLAYER");

        VaroPlayer varoPlayer = new VaroPlayer(uuid, name);
        varoPlayer.setKills(kills);
        varoPlayer.setAlive(alive);
        varoPlayer.setPlayerRole(PlayerRole.valueOf(roleString));
        return varoPlayer;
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
