package de.paulwrdn.varo.listener;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.player.PlayerRole;
import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.scoreboard.VaroScoreboard;
import de.paulwrdn.varo.spawns.Spawn;
import de.paulwrdn.varo.util.MessageUtil;
import de.paulwrdn.varo.util.Vanish;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import java.util.Objects;

public class JoinListener implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent event){
        event.setJoinMessage(null);

        var plugin = Main.getInstance();
        var uuid = event.getPlayer().getUniqueId();
        var handler = plugin.getPlayerHandler();

        VaroPlayer varoPlayer = handler.getPlayer(uuid);

        if (varoPlayer == null) {
            varoPlayer = new VaroPlayer(uuid, event.getPlayer().getName());
            handler.addPlayer(uuid, varoPlayer);
        }

        varoPlayer.applyRoleEffects();

        new VaroScoreboard(event.getPlayer());

        switch (varoPlayer.getPlayerRole()){
            case PLAYER -> event.setJoinMessage(varoPlayer.getTabListName() + " ist dem Spiel beigetreten!");
            case HOSTER -> event.setJoinMessage(MessageUtil.format(varoPlayer.getTabListName() + " ist dem Spiel als Hoster beigetreten!"));
            case SPECTATOR -> event.setJoinMessage(MessageUtil.format(varoPlayer.getTabListName() + " ist dem Spiel als Spectator beigetreten!"));
        }

        if (varoPlayer.getPlayerRole() != PlayerRole.HOSTER) {
            for (Player vanishedPlayer : Vanish.getVanished()) {
                event.getPlayer().hidePlayer(plugin, vanishedPlayer);
            }
        }

        if (Main.getVaroGame().isStarting() && varoPlayer.getPlayerRole() == PlayerRole.PLAYER){
            if (Spawn.getSpawn(varoPlayer) != null){
                event.getPlayer().teleport(Objects.requireNonNull(Spawn.getSpawn(varoPlayer)).getLocation());
            } else {
                event.getPlayer().teleport(Main.getVaroGame().getVaroWorldHandler().getGameworld().getWorld().getSpawnLocation());
            }

        }

        if (!Main.getVaroGame().hasStarted()) {
            event.getPlayer().setFoodLevel(20);
        }
    }
}
