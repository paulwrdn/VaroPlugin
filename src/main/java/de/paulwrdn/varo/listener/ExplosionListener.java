package de.paulwrdn.varo.listener;

import de.paulwrdn.varo.Main;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityExplodeEvent;

public class ExplosionListener implements Listener {

    @EventHandler
    public void onExplode(EntityExplodeEvent event){
        if (Main.getVaroGame().getProtectTime() != null || !Main.getVaroGame().hasStarted()){
            event.setCancelled(true);
            return;
        }
    }
}
