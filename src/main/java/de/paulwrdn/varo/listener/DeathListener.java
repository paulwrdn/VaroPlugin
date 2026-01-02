package de.paulwrdn.varo.listener;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.teams.VaroTeam;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class DeathListener implements Listener {

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {

        Player victim = event.getEntity();
        Player killer = victim.getKiller();

        var handler = Main.getInstance().getPlayerHandler();


        VaroPlayer deadPlayer = handler.getPlayer(victim.getUniqueId());
        if (deadPlayer == null) {
            deadPlayer = new VaroPlayer(victim.getUniqueId());
            handler.addPlayer(victim.getUniqueId(), deadPlayer);
        }

        deadPlayer.setAlive(false);
        handler.addDeadMember(deadPlayer);

        if (killer != null) {

            VaroPlayer varoKiller = handler.getPlayer(killer.getUniqueId());
            if (varoKiller == null) {
                varoKiller = new VaroPlayer(killer.getUniqueId());
                handler.addPlayer(killer.getUniqueId(), varoKiller);
            }

            varoKiller.addKill();

            Bukkit.broadcastMessage(
                    MessageUtil.format(victim.getName() + " wurde von " + killer.getName() + " getötet!")
            );

        } else {

            Bukkit.broadcastMessage(
                    MessageUtil.format(victim.getName() + " ist gestorben!")
            );
        }

        event.setDeathMessage(null);

        VaroTeam team = deadPlayer.getTeam();

        if (team != null && team.getAliveMember().isEmpty()) {
            Bukkit.broadcastMessage(MessageUtil.format("§7Team §c" + team.getName() + " §7wurde eliminiert!"));
        }

        Bukkit.getScheduler().runTask(Main.getInstance(), () -> {
            victim.spigot().respawn();
            victim.setGameMode(GameMode.SPECTATOR);
            victim.sendMessage("§cDu bist ausgeschieden!");
        });

        Main.getVaroGame().getVaroWorldHandler().getGameworld().getWorld().playSound(event.getEntity().getLocation(), Sound.ENTITY_LIGHTNING_BOLT_THUNDER, 1.0f, 1.0f);

    }
}
