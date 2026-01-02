package de.paulwrdn.varo.inventorys.admin.hostInv;

import de.paulwrdn.varo.config.ConfigKey;
import de.paulwrdn.varo.config.ConfigManager;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class GameSettingsInventory {
    private static String name = ChatColor.GOLD + "Settings:";

    private static ItemStack teamSize;
    private static ItemStack protTime;
    private static ItemStack startTime;
    private static ItemStack finaleTime;
    private static ItemStack autoSort;
    private static ItemStack friendlyFire;

    public void open(Player player){
        Inventory inv = Bukkit.createInventory(null, 27, name);

        teamSize = new ItemStack(Material.PAPER);
        ItemMeta tsMeta = teamSize.getItemMeta();
        if (tsMeta != null) {
            tsMeta.setDisplayName("Change TeamSize");
            tsMeta.setLore(List.of("Value: " + ConfigManager.getString(ConfigKey.TEAM_SIZE)));
            teamSize.setItemMeta(tsMeta);
        }

        startTime = new ItemStack(Material.CLOCK);
        ItemMeta stMeta = startTime.getItemMeta();
        if (stMeta != null){
            stMeta.setDisplayName("Start Time");
            stMeta.setLore(List.of("Value: " + ConfigManager.getString(ConfigKey.START_TIME) + " Sekunden"));
            startTime.setItemMeta(stMeta);
        }

        protTime = new ItemStack(Material.CLOCK);
        ItemMeta ptMeta = protTime.getItemMeta();
        if (ptMeta != null) {
            ptMeta.setDisplayName("Protection Time");
            ptMeta.setLore(List.of("Value: " + ConfigManager.getString(ConfigKey.PROTECTION_TIME) + " Sekunden"));
            protTime.setItemMeta(ptMeta);
        }

        finaleTime = new ItemStack(Material.CLOCK);
        ItemMeta ftMeta = finaleTime.getItemMeta();
        if (ftMeta != null) {
            ftMeta.setDisplayName("Finale Timer");
            ftMeta.setLore(List.of("Value: " + ConfigManager.getString(ConfigKey.FINALE_TIME) + " Sekunden"));
            finaleTime.setItemMeta(ftMeta);
        }

        autoSort = new ItemStack(Material.PAPER);
        ItemMeta asMeta = autoSort.getItemMeta();
        if (asMeta != null) {
            asMeta.setDisplayName("AutoSort Enabled ");
            asMeta.setLore(List.of("Value: " + ConfigManager.getBoolean(ConfigKey.AUTO_SORT)));
            autoSort.setItemMeta(asMeta);
        }

        friendlyFire = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta ffMeta = friendlyFire.getItemMeta();
        if (ffMeta != null) {
            ffMeta.setDisplayName("Friendly Fire");
            ffMeta.setLore(List.of("Value: " + ConfigManager.getBoolean(ConfigKey.FRIENDLY_FIRE)));
            friendlyFire.setItemMeta(ffMeta);
        }


        inv.setItem(0, teamSize);
        inv.setItem(1, friendlyFire);

        inv.setItem(9, startTime);
        inv.setItem(10, protTime);
        inv.setItem(11, finaleTime);

        inv.setItem(18, autoSort);


        player.openInventory(inv);
    }

    public static String getName() {
        return name;
    }

    public static ItemStack getTeamSize() {
        return teamSize;
    }

    public static ItemStack getStartTime() {
        return startTime;
    }

    public static ItemStack getProtTime() {
        return protTime;
    }

    public static ItemStack getFinaleTime() {
        return finaleTime;
    }

    public static ItemStack getAutoSort() {
        return autoSort;
    }

    public static ItemStack getFriendlyFire() {
        return friendlyFire;
    }
}
