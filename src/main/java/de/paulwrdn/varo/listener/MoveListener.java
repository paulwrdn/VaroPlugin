package de.paulwrdn.varo.listener;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.player.PlayerRole;
import de.paulwrdn.varo.player.VaroPlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

public class MoveListener implements Listener {

    @EventHandler
    public void onMove(PlayerMoveEvent event){
        Player player = event.getPlayer();
        var game = Main.getVaroGame();

        VaroPlayer vp = Main.getInstance().getPlayerHandler().getPlayer(player.getUniqueId());

        if (vp == null){
            vp = new VaroPlayer(player.getUniqueId());
            Main.getInstance().getPlayerHandler().addPlayer(player.getUniqueId(), vp);
        }

        if(vp.getPlayerRole() == PlayerRole.SPECTATOR && event.getTo().getY() < 60){
            event.getPlayer().teleport(event.getFrom());
        }

        if (game.isStarting()) {
            event.setCancelled(true);
            return;
        }

        if (game.isFinale() && game.getVaroFinale() != null) {
            if (game.getVaroFinale().getFinaleTimer() != null && game.getVaroFinale().getFinaleTimer().isRunning()) {
                event.setCancelled(true);
                return;
            }
        }
    }

}
