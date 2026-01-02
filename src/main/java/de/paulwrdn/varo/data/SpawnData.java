package de.paulwrdn.varo.data;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.spawns.Spawn;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

public class SpawnData {

    private final File file;
    private final YamlConfiguration config;

    public SpawnData(File file) {
        this.file = file;
        this.config = YamlConfiguration.loadConfiguration(file);
    }

    public void save(Spawn spawn){
        String path = "spawns." + spawn.getNumber();

        Location loc = spawn.getLocation();
        config.set(path + ".world", loc.getWorld().getName());
        config.set(path + ".x", loc.getX());
        config.set(path + ".y", loc.getY());
        config.set(path + ".z", loc.getZ());
        config.set(path + ".yaw", loc.getYaw());
        config.set(path + ".pitch", loc.getPitch());

        if(spawn.getPlayer() != null) {
            config.set(path + ".player", spawn.getPlayer().getUuid().toString());
        } else {
            config.set(path + ".player", null);
        }

        saveFile();
    }

    public Spawn load(int number){
        String path = "spawns." + number;
        if (!config.contains(path)) return null;

        String worldName = config.getString(path + ".world");
        double x = config.getDouble(path + ".x");
        double y = config.getDouble(path + ".y");
        double z = config.getDouble(path + ".z");
        float yaw = (float) config.getDouble(path + ".yaw");
        float pitch = (float) config.getDouble(path + ".pitch");

        Location loc = new Location(Bukkit.getWorld(worldName), x, y, z, yaw, pitch);

        UUID playerUuid = null;
        if (config.contains(path + ".player")){
            playerUuid = UUID.fromString(config.getString(path + ".player"));
        }

        VaroPlayer varoPlayer = null;
        if (playerUuid != null){
            varoPlayer = Main.getInstance().getPlayerHandler().getPlayer(playerUuid);
        }

        return new Spawn(varoPlayer, number, loc);
    }

    public void saveFile(){
        try {
            config.save(file);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
    public List<Integer> getAllSpawnIds() {
        if (!config.contains("spawns")) return List.of();

        return config.getConfigurationSection("spawns")
                .getKeys(false)
                .stream()
                .map(Integer::parseInt)
                .toList();
    }
}
