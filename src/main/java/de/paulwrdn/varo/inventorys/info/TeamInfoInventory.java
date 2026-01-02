package de.paulwrdn.varo.inventorys.info;

import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.teams.VaroTeam;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class TeamInfoInventory {

    private static String name;
    private static ItemStack kills;
    private static ItemStack id;
    private static ItemStack members;
    private static List<String> teamMembers;


    public void open(Player player, VaroTeam varoTeam) {

        if (varoTeam == null) return;

        name = varoTeam.getName();
        teamMembers = new ArrayList<>();

        Inventory inv = Bukkit.createInventory(null, 9, name);

        kills = new ItemStack(Material.DIAMOND_SWORD);
        ItemMeta kMeta = kills.getItemMeta();
        if (kMeta != null) {
            kMeta.setDisplayName("Teamkills: ");
            kMeta.setLore(List.of(varoTeam.getTeamkills() + ""));
            kills.setItemMeta(kMeta);
        }

        id = new ItemStack(Material.PAPER);
        ItemMeta idMeta = id.getItemMeta();
        if (idMeta != null) {
            idMeta.setDisplayName("TeamID: ");
            idMeta.setLore(List.of("" + varoTeam.getId()));
            id.setItemMeta(idMeta);
        }

        members = new ItemStack(Material.PLAYER_HEAD);
        ItemMeta mMeta = members.getItemMeta();
        if (mMeta != null) {
            mMeta.setDisplayName("Members: ");

            for (VaroPlayer vp : varoTeam.getMembers()) {
                teamMembers.add(vp.getName());
            }

            mMeta.setLore(teamMembers);

            members.setItemMeta(mMeta);
        }

        inv.setItem(2, id);
        inv.setItem(4, kills);
        inv.setItem(6,members);

        player.openInventory(inv);

    }

    public static String getName() {
        return name;
    }

    public static ItemStack getKills() {
        return kills;
    }

    public static ItemStack getId() {
        return id;
    }

    public static ItemStack getMembers() {
        return members;
    }

}
