package de.paulwrdn.varo.listener;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.player.PlayerRole;
import de.paulwrdn.varo.player.VaroPlayer;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

public class PlayerInteractionListener implements Listener {

    @EventHandler
    public void onInteract(PlayerInteractEvent event){
        VaroPlayer vp = Main.getInstance().getPlayerHandler().getPlayer(event.getPlayer().getUniqueId());
        if(vp.getPlayerRole() == PlayerRole.SPECTATOR){
            event.setCancelled(true);
        }

    }
}
