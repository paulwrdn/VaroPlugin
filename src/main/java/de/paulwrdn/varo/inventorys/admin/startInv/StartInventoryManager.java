package de.paulwrdn.varo.inventorys.admin.startInv;

import de.paulwrdn.varo.Main;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.inventory.ItemStack;

import java.io.File;
import java.io.IOException;

public class StartInventoryManager {
    private final File file;
    private FileConfiguration config;

    private ItemStack[] contents = new ItemStack[36];

    public StartInventoryManager() {
        File folder = new File(Main.getInstance().getDataFolder(), "data");
        if (!folder.exists()) folder.mkdirs();

        file = new File(folder, "startinventory.yml");

        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                Bukkit.getLogger().severe("Konnte startinventory.yml nicht erstellen!");
            }
        }
        load();
    }

    public void load(){
        config = YamlConfiguration.loadConfiguration(file);
        for (int i = 0; i < contents.length; i++) {
            contents[i] = config.getItemStack("slot." + i);
            if (contents[i] == null) contents[i] = null;
        }
    }

    public void save() {
        try {
            for (int i = 0; i < contents.length; i++) {
                config.set("slot." + i, contents[i]);
            }
            config.save(file);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ItemStack[] getContents() {
        return contents;
    }

    public void setContents(ItemStack[] contents) {
        this.contents = contents;
    }


}
