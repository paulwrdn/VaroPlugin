package de.paulwrdn.varo.listener;

import de.paulwrdn.varo.Main;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

public class EntityDamageListener implements Listener {

    @EventHandler
    public void onDamage(EntityDamageEvent event){

        if (!Main.getVaroGame().hasStarted()){
            event.setCancelled(true);
        }

    }

}
