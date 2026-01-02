package de.paulwrdn.varo.inventorys;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class PlayerLobbyInventory {
    private static ItemStack teamCreateItem;
    private static ItemStack teamLeaveItem;
    private static ItemStack teamCustomizeItem;


    public void setPlayerInventory(Player player){

        player.getInventory().clear();

        teamCreateItem = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta tcMeta = teamCreateItem.getItemMeta();
        if (tcMeta != null) {
            tcMeta.setDisplayName(ChatColor.GREEN + "Create Team");
            tcMeta.setUnbreakable(true);
            teamCreateItem.setItemMeta(tcMeta);
        }

        teamCustomizeItem = new ItemStack(Material.NAME_TAG);
        ItemMeta tcmMeta = teamCustomizeItem.getItemMeta();
        if (tcmMeta != null) {
            tcmMeta.setDisplayName(ChatColor.BLUE + "Change Teamname");
            tcmMeta.setUnbreakable(true);
            teamCustomizeItem.setItemMeta(tcmMeta);
        }

        teamLeaveItem = new ItemStack(Material.REDSTONE);
        ItemMeta tlMeta = teamLeaveItem.getItemMeta();
        if (tlMeta != null) {
            tlMeta.setDisplayName(ChatColor.RED + "Leave Team");
            tlMeta.setUnbreakable(true);
            teamLeaveItem.setItemMeta(tlMeta);
        }


        player.getInventory().setItem(0, teamCreateItem);

        player.getInventory().setItem(4, teamCustomizeItem);

        player.getInventory().setItem(8, teamLeaveItem);
    }

    public static ItemStack getTeamCreateItem() {
        return teamCreateItem;
    }

    public static ItemStack getTeamLeaveItem() {
        return teamLeaveItem;
    }

    public static ItemStack getTeamCustomizeItem() {
        return teamCustomizeItem;
    }
}
