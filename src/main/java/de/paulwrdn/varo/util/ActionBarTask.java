package de.paulwrdn.varo.util;

import de.paulwrdn.varo.Main;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class ActionBarTask extends BukkitRunnable {

    public ActionBarTask() {
        this.runTaskTimer(Main.getInstance(), 0L, 20L);
    }

    @Override
    public void run() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            double distance = calculateDistanceToBorder(player);
            ActionBarUtil.send(player, "§7Distanz zur Border: §c" + (int) distance + " §7Blöcke");
        }
    }

    private double calculateDistanceToBorder(Player player) {
        return Main.getVaroGame().getVaroWorldHandler().getGameworld().getBorder().getPlayerDistance(player.getLocation());
    }
}
