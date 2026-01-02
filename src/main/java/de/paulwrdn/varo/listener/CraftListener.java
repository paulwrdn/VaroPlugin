package de.paulwrdn.varo.listener;

import de.paulwrdn.varo.Main;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.CraftItemEvent;

public class CraftListener implements Listener {

    @EventHandler
    public void onCraft(CraftItemEvent event){
        if (!Main.getVaroGame().hasStarted()){
            event.setCancelled(true);
        }
    }

}
