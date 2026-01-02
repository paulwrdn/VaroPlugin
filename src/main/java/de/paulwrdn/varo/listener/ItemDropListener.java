package de.paulwrdn.varo.listener;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.player.VaroPlayer;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerDropItemEvent;

public class ItemDropListener implements Listener {

    @EventHandler
    public void onDrop(PlayerDropItemEvent event){

        if (!Main.getVaroGame().hasStarted()){

            VaroPlayer vp = Main.getInstance().getPlayerHandler().getPlayer(event.getPlayer().getUniqueId());

            if (vp == null) return;

            event.setCancelled(true);
        }

    }

}
