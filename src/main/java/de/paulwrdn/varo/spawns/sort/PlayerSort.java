package de.paulwrdn.varo.spawns.sort;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.player.PlayerRole;
import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.spawns.Spawn;
import de.paulwrdn.varo.teams.VaroTeam;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;

public class PlayerSort {

    private final Map<Player, Location> toTeleport = new HashMap<>();

    public void sortPlayers() {
        var teamHandler = Main.getInstance().getTeamHandler();
        var playerHandler = Main.getInstance().getPlayerHandler();

        List<VaroTeam> teams = new ArrayList<>(teamHandler.getTeams().values());
        List<Spawn> spawns = new ArrayList<>(Spawn.getSpawns());
        List<Player> teleportQueue = new ArrayList<>();

        if (spawns.isEmpty()) {
            Bukkit.getLogger().warning(MessageUtil.format("Keine Spawns vorhanden!"));
            return;
        }

        Location worldSpawn = Bukkit.getWorlds().get(0).getSpawnLocation();

        int spawnIndex = 0;

        // ---- TEAMS ----
        for (VaroTeam team : teams) {
            for (VaroPlayer vp : team.getMembers()) {
                Player player = Bukkit.getPlayer(vp.getUuid());
                if (player == null) continue;

                if (vp.getPlayerRole() == PlayerRole.PLAYER) {
                    if (spawnIndex >= spawns.size()) {
                        Bukkit.getLogger().warning(MessageUtil.format("Nicht genug Spawns für alle Spieler!"));
                        return;
                    }

                    Spawn spawn = spawns.get(spawnIndex);
                    spawn.setPlayer(vp);
                    Location loc = spawn.getLocation();

                    toTeleport.put(player, loc);
                    spawnIndex++;
                } else {
                    // Host oder Spectator -> Worldspawn
                    toTeleport.put(player, worldSpawn);
                }

                teleportQueue.add(player);
            }
        }

        // ---- EINZELSPIELER ----
        for (VaroPlayer vp : playerHandler.getPlayers().values()) {
            if (vp.getTeam() != null) continue;

            Player player = Bukkit.getPlayer(vp.getUuid());
            if (player == null) continue;

            if (vp.getPlayerRole() == PlayerRole.PLAYER) {
                if (spawnIndex >= spawns.size()) {
                    Bukkit.getLogger().warning(MessageUtil.format("Nicht genug Spawns für alle Spieler!"));
                    return;
                }

                Spawn spawn = spawns.get(spawnIndex);
                spawn.setPlayer(vp);
                Location loc = spawn.getLocation();

                toTeleport.put(player, loc);
                spawnIndex++;
            } else {
                toTeleport.put(player, worldSpawn);
            }

            teleportQueue.add(player);
        }

        new BukkitRunnable() {
            int i = 0;

            @Override
            public void run() {
                if (i >= teleportQueue.size()) {
                    cancel();
                    toTeleport.clear();
                    Bukkit.broadcastMessage(MessageUtil.format("Alle Spieler wurden sortiert und teleportiert!"));
                    return;
                }

                Player p = teleportQueue.get(i);
                if (p != null && p.isOnline()) {
                    Location loc = toTeleport.get(p);
                    if (loc != null) {
                        p.teleport(loc);
                        p.sendMessage(MessageUtil.format("§7Du wurdest zu deinem Spawn teleportiert!"));
                    }
                }
                i++;
            }
        }.runTaskTimer(Main.getInstance(), 0, 2);
    }
}
