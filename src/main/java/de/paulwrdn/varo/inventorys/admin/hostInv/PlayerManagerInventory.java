package de.paulwrdn.varo.inventorys.admin.hostInv;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class PlayerManagerInventory {
    private static final String name = "Player Manager";
    private static ItemStack randomTPItem;
    private static ItemStack tpAllItem;
    private static ItemStack playerListItem;


    public void open(Player player){
        Inventory inv = Bukkit.createInventory(null, 9,name);

        randomTPItem = new ItemStack(Material.ENDER_PEARL);
        ItemMeta rtpMeta = randomTPItem.getItemMeta();
        if (rtpMeta != null){
            rtpMeta.setDisplayName("Random Teleport!");
            rtpMeta.setUnbreakable(true);
            randomTPItem.setItemMeta(rtpMeta);
        }

        tpAllItem = new ItemStack(Material.ENDER_EYE);
        ItemMeta tpaMeta = tpAllItem.getItemMeta();
        if (tpaMeta != null){
            tpaMeta.setDisplayName("Teleport all");
            tpaMeta.setUnbreakable(true);
            tpAllItem.setItemMeta(tpaMeta);
        }

        playerListItem = new ItemStack(Material.ENDER_CHEST);
        ItemMeta plMeta = playerListItem.getItemMeta();
        if (plMeta != null){
            plMeta.setDisplayName("Player List");
            plMeta.setUnbreakable(true);
            playerListItem.setItemMeta(plMeta);
        }

        inv.setItem(2, randomTPItem);
        inv.setItem(6, tpAllItem);


        player.openInventory(inv);
    }

    public static String getName() {
        return name;
    }

    public static ItemStack getRandomTPItem() {
        return randomTPItem;
    }

    public static ItemStack getTpAllItem() {
        return tpAllItem;
    }

    public static ItemStack getPlayerListItem() {
        return playerListItem;
    }
}
