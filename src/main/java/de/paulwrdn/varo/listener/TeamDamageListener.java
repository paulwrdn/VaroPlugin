package de.paulwrdn.varo.listener;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.config.ConfigKey;
import de.paulwrdn.varo.config.ConfigManager;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class TeamDamageListener implements Listener {
    boolean teamDamage = ConfigManager.getBoolean(ConfigKey.FRIENDLY_FIRE);

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent event){

        if (!(event.getEntity() instanceof Player victim)) return;

        Player attacker = null;

        if (event.getDamager() instanceof Player player) {
            attacker = player;
        }
        else if (event.getDamager() instanceof Projectile projectile &&
                projectile.getShooter() instanceof Player player) {
            attacker = player;
        }

        if (attacker == null) return;

        if (Main.getInstance().getPlayerHandler().getPlayer(victim.getUniqueId()).getTeam().getMembers().contains(Main.getInstance().getPlayerHandler().getPlayer(attacker.getUniqueId()))){
            if (!teamDamage){
                event.setCancelled(true);
            }
        }
    }
}
