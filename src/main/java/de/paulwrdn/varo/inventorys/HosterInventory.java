package de.paulwrdn.varo.inventorys;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class HosterInventory {

    private static ItemStack seeInventoryItem;
    private static ItemStack gameManagerItem;
    private static ItemStack playerManagerItem;

    public void setPlayerInventory(Player player){

        player.getInventory().clear();

        seeInventoryItem = new ItemStack(Material.CHEST);
        ItemMeta siMeta = seeInventoryItem.getItemMeta();
        if (siMeta != null) {
            siMeta.setDisplayName(ChatColor.BLUE + "Open Inventory");
            siMeta.setUnbreakable(true);
            seeInventoryItem.setItemMeta(siMeta);
        }

        gameManagerItem = new ItemStack(Material.BOOK);
        ItemMeta gmMeta = gameManagerItem.getItemMeta();
        if (gmMeta != null){
            gmMeta.setDisplayName(ChatColor.RED + "Game Manager");
            gmMeta.setUnbreakable(true);
            gameManagerItem.setItemMeta(gmMeta);
        }

        playerManagerItem = new ItemStack(Material.COMPASS);
        ItemMeta pmMeta = playerManagerItem.getItemMeta();
        if (pmMeta != null){
            pmMeta.setDisplayName(ChatColor.DARK_GREEN + "Player Manager");
            pmMeta.setUnbreakable(true);
            playerManagerItem.setItemMeta(pmMeta);
        }

        player.getInventory().setItem(0, seeInventoryItem);
        player.getInventory().setItem(4, playerManagerItem);
        player.getInventory().setItem(8, gameManagerItem);
    }

    public static ItemStack getSeeInventoryItem() {
        return seeInventoryItem;
    }

    public static ItemStack getGameManagerItem() {
        return gameManagerItem;
    }

    public static ItemStack getPlayerManagerItem() {
        return playerManagerItem;
    }
}
