package de.paulwrdn.varo.scoreboard.nametag;

import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

public class NameTagScoreBoard {

    public static void setNametag(Player player, String prefix, String suffix) {

        Scoreboard sb = player.getScoreboard();

        String teamName = "nt_" + player.getName();

        Team team = sb.getTeam(teamName);
        if (team == null) {
            team = sb.registerNewTeam(teamName);
        }

        if ((prefix + suffix).length() > 32) {
            prefix = prefix.substring(0, Math.min(prefix.length(), 16));
            suffix = suffix.substring(0, Math.min(suffix.length(), 16));
        }

        if (prefix != null) team.setPrefix(prefix);
        if (suffix != null) team.setSuffix(suffix);

        if (!team.getEntries().contains(player.getName())) {
            team.addEntry(player.getName());
        }

        player.setScoreboard(sb);
    }

    public static void removeNametag(Player player) {
        Scoreboard sb = player.getScoreboard();
        String teamName = "nt_" + player.getName();

        Team t = sb.getTeam(teamName);
        if (t != null) {
            t.unregister();
        }
    }
}
