package de.paulwrdn.varo.inventorys.admin.hostInv;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class GameManagerInventory {
    private static ItemStack startGameItem;
    private static ItemStack startFinaleItem;
    private static ItemStack abort;
    private static ItemStack settingsItem;
    private static final String name = "§cGame Manager";

    public void open(Player player){
        Inventory inv = Bukkit.createInventory(null, 9, name);

        startGameItem = new ItemStack(Material.GREEN_BANNER);
        ItemMeta sgMeta = startGameItem.getItemMeta();
        if (sgMeta != null){
            sgMeta.setDisplayName(ChatColor.GREEN + "Start Game");
            startGameItem.setItemMeta(sgMeta);
        }

        startFinaleItem = new ItemStack(Material.GRAY_BANNER);
        ItemMeta sfMeta = startFinaleItem.getItemMeta();
        if (sfMeta != null){
            sfMeta.setDisplayName(ChatColor.DARK_GRAY + "Start Finale");
            startFinaleItem.setItemMeta(sfMeta);
        }

        abort = new ItemStack(Material.RED_BANNER);
        ItemMeta abMeta = abort.getItemMeta();
        if (abMeta != null){
            abMeta.setDisplayName(ChatColor.RED + "Abort Timer");
            abort.setItemMeta(abMeta);
        }

        settingsItem = new ItemStack(Material.REDSTONE_TORCH);
        ItemMeta setMeta = settingsItem.getItemMeta();
        if (setMeta != null){
            setMeta.setDisplayName(ChatColor.BLUE + "Settings");
            settingsItem.setItemMeta(setMeta);
        }


        inv.setItem(1, startGameItem);
        inv.setItem(3, startFinaleItem);
        inv.setItem(5, abort);
        inv.setItem(7, settingsItem);

        player.openInventory(inv);
    }

    public static ItemStack getStartGameItem() {
        return startGameItem;
    }

    public static ItemStack getStartFinaleItem() {
        return startFinaleItem;
    }

    public static String getName() {
        return name;
    }

    public static ItemStack getSettingsItem() {
        return settingsItem;
    }

    public static ItemStack getAbort() {
        return abort;
    }
}
