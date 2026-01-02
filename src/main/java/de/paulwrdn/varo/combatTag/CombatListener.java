package de.paulwrdn.varo.combatTag;

import de.paulwrdn.varo.config.ConfigKey;
import de.paulwrdn.varo.config.ConfigManager;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class CombatListener implements Listener {

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {

        Player player = event.getPlayer();

        if (CombatManager.isInCombat(player)){

            if (ConfigManager.getBoolean(ConfigKey.COMBAT_DEATH)){
                player.setHealth(0);
            }
            else if (ConfigManager.getBoolean(ConfigKey.COMBAT_STRIKE)){

            }

            Bukkit.broadcastMessage(MessageUtil.format(player.getName() + " hat sich im Kampf ausgeloggt!"));
        }
    }

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent event) {
        Player damager = null;

        if (!(event.getEntity() instanceof Player victim)) return;

        if (event.getDamager() instanceof Projectile projectile && projectile.getShooter() instanceof Player shooter){
            damager = shooter;
        } else if (event.getDamager() instanceof Player player){
            damager = player;
        }

        CombatManager.tag(victim);
        if (damager != null) CombatManager.tag(damager);

    }

}
