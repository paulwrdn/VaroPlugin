package de.paulwrdn.varo.inventorys.info;

import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.teams.VaroTeam;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class PlayerInfoInventory {

    private static final String name = "Player Info: ";
    private static String newName;
    private static VaroPlayer varoPlayer;
    private static ItemStack teleportTo;
    private static ItemStack kills;
    private static ItemStack team;
    private static ItemStack role;

    public void open(Player player, VaroPlayer varoPlayer) {
        this.varoPlayer = varoPlayer;
        if (varoPlayer == null) return;

        VaroTeam varoTeam = varoPlayer.getTeam();


        newName = name + varoPlayer.getName();

        Inventory inv = Bukkit.createInventory(null, 54, newName);

        teleportTo = new ItemStack(Material.EMERALD);
        ItemMeta ttMeta = teleportTo.getItemMeta();
        if (ttMeta != null) {
            ttMeta.setDisplayName("Teleport to Player");
            teleportTo.setItemMeta(ttMeta);
        }

        kills = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta kMeta = kills.getItemMeta();
        if (kMeta != null) {
            kMeta.setDisplayName("Kills");
            kMeta.setLore(List.of(varoPlayer.getKills() + ""));
            kMeta.setHideTooltip(true);
            kills.setItemMeta(kMeta);
        }

        team = new ItemStack(Material.PLAYER_HEAD);
        ItemMeta tMeta = team.getItemMeta();
        if (tMeta != null) {
            tMeta.setDisplayName("Team");
            if (varoTeam == null) {
                tMeta.setLore(List.of("Dieser Spieler ist in keinem Team!"));
            } else {
                tMeta.setLore(List.of("Name: " + varoTeam.getName()));
            }
            team.setItemMeta(tMeta);
        }

        role = new ItemStack(Material.BOOK);
        ItemMeta rMeta = role.getItemMeta();
        if (rMeta != null) {
            rMeta.setDisplayName("Role");
            rMeta.setLore(List.of(varoPlayer.getPlayerRole().name()));

            role.setItemMeta(rMeta);
        }


        inv.setItem(4, teleportTo);

        inv.setItem(28, kills);

        inv.setItem(31, role);

        inv.setItem(34, team);

        player.openInventory(inv);
    }

    public static String getName() {
        return name;
    }

    public static ItemStack getTeleportTo() {
        return teleportTo;
    }

    public static String getNewName() {
        return newName;
    }

    public static ItemStack getKills() {
        return kills;
    }

    public static ItemStack getTeam() {
        return team;
    }

    public static ItemStack getRole() {
        return role;
    }

    public static VaroPlayer getVaroPlayer() {
        return varoPlayer;
    }
}
