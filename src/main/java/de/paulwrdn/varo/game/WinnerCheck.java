package de.paulwrdn.varo.game;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.teams.VaroTeam;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.scheduler.BukkitTask;

import java.util.*;
import java.util.stream.Collectors;

public class WinnerCheck implements Runnable {

    private final VaroGame varoGame;
    private final BukkitTask task;

    public WinnerCheck(VaroGame varoGame) {
        this.varoGame = varoGame;
        // Task prüft jede Sekunde
        this.task = Bukkit.getScheduler().runTaskTimer(Main.getInstance(), this, 0L, 20L);
    }

    @Override
    public void run() {

        if (!varoGame.isRunning()) {
            task.cancel();
            return;
        }

        List<VaroPlayer> alivePlayers = Main.getInstance().getPlayerHandler().getAlivePlayersInGame();

        if (alivePlayers.isEmpty()) {
            Bukkit.broadcastMessage(MessageUtil.format(ChatColor.RED + "Das Spiel ist vorbei! Niemand hat gewonnen."));
            stopCheck();
            return;
        }

        Map<VaroTeam, List<VaroPlayer>> teamMap = new HashMap<>();
        List<VaroPlayer> soloPlayers = new ArrayList<>();

        for (VaroPlayer vp : alivePlayers) {
            if (vp.getTeam() != null) {
                teamMap.computeIfAbsent(vp.getTeam(), k -> new ArrayList<>()).add(vp);
            } else {
                soloPlayers.add(vp);
            }
        }

        if (teamMap.size() == 1 && soloPlayers.isEmpty()) {
            VaroTeam winnerTeam = teamMap.keySet().iterator().next();
            String winners = winnerTeam.getMembers().stream()
                    .map(VaroPlayer::getName)
                    .collect(Collectors.joining(", "));
            Bukkit.broadcastMessage(MessageUtil.format(ChatColor.GRAY + "Das Spiel ist vorbei! Gewinner: "
                    + ChatColor.GOLD + winners
                    + ChatColor.GRAY + " (" + ChatColor.GOLD + winnerTeam.getName() + ChatColor.GRAY + ")"));
            stopCheck();
            return;
        }

        if (teamMap.isEmpty() && soloPlayers.size() == 1) {
            VaroPlayer winner = soloPlayers.get(0);
            Bukkit.broadcastMessage(MessageUtil.format(ChatColor.GRAY + "Das Spiel ist vorbei! Gewinner: " + ChatColor.GOLD + winner.getName()));
            stopCheck();
            return;
        }

    }

    private void stopCheck() {
        varoGame.end();
        task.cancel();
    }
}
