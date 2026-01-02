package de.paulwrdn.varo.timer;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.config.ConfigKey;
import de.paulwrdn.varo.config.ConfigManager;
import de.paulwrdn.varo.game.world.VaroWorld;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;

public class FinaleTimer extends VaroTimer {

    public FinaleTimer() {
        super(ConfigManager.getInt(ConfigKey.FINALE_TIME));
    }

    @Override
    public void tick(int secondsLeft) {
        if (secondsLeft <= 5 || secondsLeft % 10 == 0) {
            Bukkit.broadcastMessage(MessageUtil.format("§7Das Finale startet in " + secondsLeft + " §7Sekunden!"));
        }
    }

    @Override
    public void onEnd() {

        VaroWorld vWorld = Main.getVaroGame().getVaroWorldHandler().getGameworld();
        World world = vWorld.getWorld();

        Location center = world.getSpawnLocation();

        for (Player p : Bukkit.getOnlinePlayers()) {
            p.teleport(center);
        }

        vWorld.getBorder().setCenter(center);
        vWorld.getBorder().setSize(50, 5);

        Bukkit.broadcastMessage(MessageUtil.format("§cDas Finale beginnt! Border schrumpft auf §e50§c Blöcke!"));
        Main.getVaroGame().getVaroFinale().setFinaleTimer(null);
    }
}
