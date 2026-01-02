package de.paulwrdn.varo.tablist;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.player.VaroPlayer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class TablistManager {

    public void setTabList(Player player){
        player.setPlayerListHeader(ChatColor.RED.toString() + ChatColor.BOLD + "Fazix.net\n" + ChatColor.GREEN);
        player.setPlayerListFooter(ChatColor.DARK_GREEN.toString() + "\n "
                + ChatColor.LIGHT_PURPLE.toString() + " \n"
                + ChatColor.BLUE + "Discord: " + ChatColor.GRAY + "discord.gg/gr7qQDDaMF\n"
                + ChatColor.RED + "YouTube: " + ChatColor.GRAY + "youtube.com/@Fazixnet\n"
                + ChatColor.GOLD.toString()
        );
    }

    public void init() {
        Bukkit.getScheduler().runTaskTimer(Main.getInstance(), () -> {
            for (Player p : Bukkit.getOnlinePlayers()) {
                setName(p);
                setTabList(p);
            }
        }, 0L, 20L);
    }

    public void setName(Player player){
        VaroPlayer vp = Main.getInstance().getPlayerHandler().getPlayer(player.getUniqueId());

        if (vp == null) {
            player.setPlayerListName(ChatColor.GRAY + player.getName());
        }
        else {
            player.setPlayerListName(vp.getTabListName());
        }
    }

}
