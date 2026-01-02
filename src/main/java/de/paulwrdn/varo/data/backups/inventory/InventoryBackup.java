package de.paulwrdn.varo.data.backups.inventory;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class InventoryBackup {

    private final File baseFolder;

    public InventoryBackup(File baseFolder) {
        this.baseFolder = baseFolder;
    }

    public void save(Player player) {
        save(player, new Date());
    }

    public void save(Player player, Date date) {

        File playerFolder = new File(baseFolder, player.getUniqueId().toString());
        if (!playerFolder.exists()) playerFolder.mkdirs();

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
        String filename = simpleDateFormat.format(date) + ".yml";

        File file = new File(playerFolder, filename);
        YamlConfiguration config = YamlConfiguration.loadConfiguration(file);

        config.set("inventory", player.getInventory().getContents());
        config.set("armor", player.getInventory().getArmorContents());
        config.set("offhand", player.getInventory().getItemInOffHand());

        try {
            config.save(file);
        } catch (IOException e){
            e.printStackTrace();
        }

    }

    public void load(Player player, File file){
        if (!file.exists()) return;

        YamlConfiguration config = YamlConfiguration.loadConfiguration(file);

        Object contentsObj = config.get("inventory");
        Object armorObj = config.get("armor");

        if (contentsObj instanceof ItemStack[] contents) {
            player.getInventory().setContents(contents);
        }

        if (armorObj instanceof ItemStack[] armor) {
            player.getInventory().setArmorContents(armor);
        }
    }

    public List<File> getBackups(Player player){
        File playerFolder = new File(baseFolder, player.getUniqueId().toString());

        if(!playerFolder.exists() || !playerFolder.isDirectory()) return List.of();

        return Arrays.stream(playerFolder.listFiles()).filter(f -> f.isFile() && f.getName().endsWith(".yml")).sorted(Comparator.comparing(File::getName).reversed()).collect(Collectors.toList());
    }
}
