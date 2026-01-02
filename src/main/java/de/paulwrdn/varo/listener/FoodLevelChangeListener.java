package de.paulwrdn.varo.listener;

import de.paulwrdn.varo.Main;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.FoodLevelChangeEvent;

public class FoodLevelChangeListener implements Listener {

    @EventHandler
    public void onFoodLevelChange(FoodLevelChangeEvent event) {
        if (!Main.getVaroGame().hasStarted()) {
            event.setCancelled(true);
        }
    }

}
