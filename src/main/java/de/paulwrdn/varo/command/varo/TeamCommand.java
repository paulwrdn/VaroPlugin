package de.paulwrdn.varo.command.varo;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.inventorys.info.TeamInfoInventory;
import de.paulwrdn.varo.player.PlayerRole;
import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.teams.VaroTeam;
import de.paulwrdn.varo.teams.VaroTeamHandler;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class TeamCommand implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(MessageUtil.format("Du musst ein Spieler sein!"));
            return true;
        }

        if (args.length == 0) {
            sendHelp(sender);
            return true;
        }

        VaroTeamHandler teamHandler = Main.getInstance().getTeamHandler();

        String sub = args[0].toLowerCase();
        switch (sub) {
            case "create" -> {
                if (!sender.hasPermission("varo.team.create")) {
                    sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
                    return true;
                }
                if (args.length < 2) {
                    sender.sendMessage(MessageUtil.format("Bitte gebe einen Teamnamen an!"));
                    return true;
                }
                String teamName = args[1];
                if (teamHandler.getTeamByName(teamName) != null) {
                    sender.sendMessage(MessageUtil.format("Dieses Team existiert bereits!"));
                    return true;
                }
                teamHandler.createTeam(teamName);
                sender.sendMessage(MessageUtil.format("Das Team " + teamName + " wurde erstellt!"));
            }
            case "add" -> {
                if (!sender.hasPermission("varo.team.add")) {
                    sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
                    return true;
                }
                if (args.length < 3) {
                    sender.sendMessage(MessageUtil.format("Bitte gebe Teamnamen und Spielername an!"));
                    return true;
                }
                String teamName = args[1];
                String targetName = args[2];
                VaroTeam team = teamHandler.getTeamByName(teamName);
                if (team == null) {
                    sender.sendMessage(MessageUtil.format("Team existiert nicht!"));
                    return true;
                }
                Player target = Bukkit.getPlayer(targetName);
                if (target == null) {
                    sender.sendMessage(MessageUtil.format("Spieler wurde nicht gefunden!"));
                    return true;
                }
                VaroPlayer vp = Main.getInstance().getPlayerHandler().getPlayer(target.getUniqueId());
                if (vp == null) {
                    sender.sendMessage(MessageUtil.format("VaroPlayer konnte nicht gefunden werden!"));
                    return true;
                }
                if (vp.getTeam() != null) {
                    sender.sendMessage(MessageUtil.format(vp.getName() + " ist bereits in einem Team (" + vp.getTeam().getName() + ")"));
                    return true;
                }

                if (vp.getPlayerRole() != PlayerRole.PLAYER) {
                    sender.sendMessage(MessageUtil.format(vp.getName() + " muss ein Spieler sein!"));
                    return true;
                }

                team.addMember(vp);
                sender.sendMessage(MessageUtil.format(vp.getName() + " wurde zu " + teamName + " hinzugefügt!"));
            }
            case "remove" -> {
                if (!sender.hasPermission("varo.team.remove")) {
                    sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
                    return true;
                }
                if (args.length < 3) {
                    sender.sendMessage(MessageUtil.format("Bitte gebe Teamnamen und Spielername an!"));
                    return true;
                }
                String teamName = args[1];
                String targetName = args[2];
                VaroTeam team = teamHandler.getTeamByName(teamName);
                if (team == null) {
                    sender.sendMessage(MessageUtil.format("Team existiert nicht!"));
                    return true;
                }
                Player target = Bukkit.getPlayer(targetName);
                if (target == null) {
                    sender.sendMessage(MessageUtil.format("Spieler wurde nicht gefunden!"));
                    return true;
                }
                VaroPlayer vp = Main.getInstance().getPlayerHandler().getPlayer(target.getUniqueId());
                if (vp == null) {
                    sender.sendMessage(MessageUtil.format("VaroPlayer konnte nicht gefunden werden!"));
                    return true;
                }
                team.removeMember(vp);
                sender.sendMessage(MessageUtil.format(vp.getName() + " wurde aus " + teamName + " entfernt!"));
            }
            case "delete" -> {
                if (!sender.hasPermission("varo.team.delete")) {
                    sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
                    return true;
                }
                if (args.length < 2) {
                    sender.sendMessage(MessageUtil.format("Bitte gebe einen Teamnamen an!"));
                    return true;
                }
                String teamName = args[1];
                VaroTeam team = teamHandler.getTeamByName(teamName);
                if (team == null) {
                    sender.sendMessage(MessageUtil.format("Team existiert nicht!"));
                    return true;
                }

                for (VaroPlayer vp : team.getMembers()){
                    team.removeMember(vp);
                }
                teamHandler.removeTeam(team.getId());
                sender.sendMessage(MessageUtil.format("Team " + teamName + " wurde entfernt!"));
            }
            case "info" -> {
                if (args.length < 2) {
                    sender.sendMessage(MessageUtil.format("Bitte gebe einen Teamnamen an!"));
                    return true;
                }
                String teamName = args[1];
                VaroTeam team = teamHandler.getTeamByName(teamName);
                if (team == null) {
                    sender.sendMessage(MessageUtil.format("Team existiert nicht!"));
                    return true;
                }

                if (sender instanceof Player senderPlayer) {
                    new TeamInfoInventory().open(senderPlayer, team);
                } else {
                    sendTeamInfo(sender, team);
                }


            }
            case "list" -> {
                if (teamHandler.getTeams().isEmpty()) {
                    sender.sendMessage(MessageUtil.format("Es existieren keine Teams."));
                    return true;
                }
                for (VaroTeam team : teamHandler.getTeams().values()) {
                    sender.sendMessage(MessageUtil.format(team.getName() + " (" + team.getMembers().size() + " Spieler)"));
                }
            }
            default -> sendHelp(sender);
        }

        return true;
    }

    private void sendHelp(CommandSender sender) {
        sender.sendMessage(MessageUtil.format(" "));
        sender.sendMessage(MessageUtil.format("/team create <teamname>"));
        sender.sendMessage(MessageUtil.format("/team delete <teamname>"));
        sender.sendMessage(MessageUtil.format("/team add <teamname> <playername>"));
        sender.sendMessage(MessageUtil.format("/team remove <teamname> <playername>"));
        sender.sendMessage(MessageUtil.format("/team info <teamname>"));
        sender.sendMessage(MessageUtil.format("/team list"));
    }

    private void sendTeamInfo(CommandSender sender, VaroTeam team) {
        sender.sendMessage(MessageUtil.format(" "));
        sender.sendMessage(MessageUtil.format("Team-Name: " + team.getName()));
        sender.sendMessage(MessageUtil.format("Team-ID: " + team.getId()));
        sender.sendMessage(MessageUtil.format("Team-Size: " + team.getTeamSize()));
        sender.sendMessage(MessageUtil.format("Team-Members:"));
        for (VaroPlayer vp : team.getMembers()) {
            sender.sendMessage(MessageUtil.format(" - " + vp.getName()));
        }
    }
}
