package de.paulwrdn.varo.inventorys.admin.settings;

import de.paulwrdn.varo.player.PlayerRole;
import de.paulwrdn.varo.player.VaroPlayer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class SetRoleInventory {

    private static String name;
    private static ItemStack playerRole;
    private static ItemStack hosterRole;
    private static ItemStack spectatorRole;
    private static VaroPlayer varoPlayer;

    public void open(Player player, VaroPlayer varoPlayer) {
        name = varoPlayer.getName();
        this.varoPlayer = varoPlayer;

        Inventory inv = Bukkit.createInventory(null, 9, name);

        playerRole = new ItemStack(Material.PURPLE_DYE);
        ItemMeta prMeta = playerRole.getItemMeta();
        if (prMeta != null) {
            prMeta.setDisplayName(ChatColor.DARK_PURPLE + "PLAYER");

            if (isPlayerRole(varoPlayer, PlayerRole.PLAYER)) {
                prMeta.setLore(List.of(ChatColor.GREEN + "Selected"));
            } else {
                prMeta.setLore(List.of(ChatColor.RED + "Not Selected"));
            }
            playerRole.setItemMeta(prMeta);
        }

        hosterRole = new ItemStack(Material.RED_DYE);
        ItemMeta hrMeta = hosterRole.getItemMeta();
        if (hrMeta != null) {
            hrMeta.setDisplayName(ChatColor.DARK_RED + "HOSTER");

            if (isPlayerRole(varoPlayer, PlayerRole.HOSTER)) {
                hrMeta.setLore(List.of(ChatColor.GREEN + "Selected"));
            } else {
                hrMeta.setLore(List.of(ChatColor.RED + "Not Selected"));
            }
            hosterRole.setItemMeta(hrMeta);
        }

        spectatorRole = new ItemStack(Material.BLUE_DYE);
        ItemMeta srMeta = spectatorRole.getItemMeta();
        if (srMeta != null) {
            srMeta.setDisplayName(ChatColor.BLUE + "SPECTATOR");

            if (isPlayerRole(varoPlayer, PlayerRole.SPECTATOR)) {
                srMeta.setLore(List.of(ChatColor.GREEN + "Selected"));
            } else {
                srMeta.setLore(List.of(ChatColor.RED + "Not Selected"));
            }
            spectatorRole.setItemMeta(srMeta);
        }

        inv.setItem(2, playerRole);
        inv.setItem(4, hosterRole);
        inv.setItem(6, spectatorRole);

        player.openInventory(inv);
    }

    public boolean isPlayerRole(VaroPlayer player, PlayerRole playerRole) {
        return player.getPlayerRole() == playerRole;
    }

    public static String getName() {
        return name;
    }

    public static ItemStack getPlayerRole() {
        return playerRole;
    }

    public static ItemStack getHosterRole() {
        return hosterRole;
    }

    public static ItemStack getSpectatorRole() {
        return spectatorRole;
    }

    public static VaroPlayer getVaroPlayer() {
        return varoPlayer;
    }
}
