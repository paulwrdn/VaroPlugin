package de.paulwrdn.varo.util;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.player.PlayerRole;
import de.paulwrdn.varo.player.VaroPlayer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.util.HashSet;
import java.util.Set;

public class Vanish {

    private static final Set<Player> vanished = new HashSet<>();

    public void setVanishForPlayer(Player player, boolean hide) {
        Plugin plugin = Main.getInstance();

        if (hide) {
            for (Player p : Bukkit.getOnlinePlayers()) {
                VaroPlayer vp = Main.getInstance().getPlayerHandler().getPlayer(p.getUniqueId());
                if (vp.getPlayerRole() != PlayerRole.HOSTER) {
                    p.hidePlayer(plugin, player);
                }
            }
            vanished.add(player);
        } else {
            for (Player p : Bukkit.getOnlinePlayers()) {
                p.showPlayer(plugin, player);
            }
            vanished.remove(player);
        }
    }

    public void vanishPlayerForPlayer(Player player) {
        setVanishForPlayer(player, !vanished.contains(player));
    }

    public void vanishPlayerForAll(Player player) {
        Plugin plugin = Main.getInstance();

        if (vanished.contains(player)) {
            for (Player p : Bukkit.getOnlinePlayers()) {
                p.showPlayer(plugin, player);
            }
            vanished.remove(player);
        } else {
            for (Player p : Bukkit.getOnlinePlayers()) {
                p.hidePlayer(plugin, player);
            }
            vanished.add(player);
        }
    }

    public static Set<Player> getVanished() {
        return vanished;
    }
}
