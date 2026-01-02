package de.paulwrdn.varo.listener;

import de.paulwrdn.varo.Main;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

public class DamageListener implements Listener {

    @EventHandler
    public void onDamage(EntityDamageEvent event){

        Entity entity = event.getEntity();
        if (!(entity instanceof Player)) return;

        Player player = (Player) event.getEntity();

        if (Main.getVaroGame().hasEnded()) return;


        if (!Main.getVaroGame().hasStarted() || Main.getVaroGame().getProtectTime() != null){
            event.setCancelled(true);
            return;
        }

    }
}
