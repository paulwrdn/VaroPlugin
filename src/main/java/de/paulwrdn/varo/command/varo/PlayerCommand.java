package de.paulwrdn.varo.command.varo;

import de.paulwrdn.varo.Main;

import de.paulwrdn.varo.inventorys.info.PlayerInfoInventory;
import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.teams.VaroTeam;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class PlayerCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {

        if (args.length == 0) {
            sendHelp(sender);
            return true;
        }

        String subCommand = args[0].toLowerCase();
        VaroPlayer varoPlayer = null;
        Player targetPlayer = null;
        var playerHandler = Main.getInstance().getPlayerHandler();

        if (args.length > 1) {
            targetPlayer = Bukkit.getPlayer(args[1]);
            if (targetPlayer != null) {
                varoPlayer = playerHandler.getPlayer(targetPlayer.getUniqueId());
                if (varoPlayer == null) {
                    varoPlayer = new VaroPlayer(targetPlayer.getUniqueId(), targetPlayer.getName());
                    playerHandler.addPlayer(targetPlayer.getUniqueId(), varoPlayer);
                }
            }
        }

        switch (subCommand) {
            case "info":
                if (varoPlayer == null) {
                    sender.sendMessage(MessageUtil.format("Spieler nicht gefunden!"));
                    return true;
                }

                if (sender instanceof Player player) {
                    new PlayerInfoInventory().open(player, varoPlayer);
                } else {
                    getPlayerInfo(varoPlayer, sender);
                }

                break;

            case "setkills":
                if (!sender.hasPermission("varo.player.setkills")) {
                    sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
                    return true;
                }
                if (varoPlayer == null || args.length < 3) {
                    sender.sendMessage(MessageUtil.format("/player setkills <Spieler> <Kills>"));
                    return true;
                }
                try {
                    int kills = Integer.parseInt(args[2]);
                    varoPlayer.setKills(kills);
                    sender.sendMessage(MessageUtil.format("Kills von " + varoPlayer.getName() + ": " + varoPlayer.getKills()));
                } catch (NumberFormatException e) {
                    sender.sendMessage(MessageUtil.format("Bitte eine gültige Zahl angeben!"));
                }
                break;
            case "startinv":
                if (!sender.hasPermission("varo.player.setstartinv")) {
                    sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
                    return true;
                }

                if (varoPlayer == null || args.length < 2) {
                    sender.sendMessage(MessageUtil.format("/player setstartinv <Spieler>"));
                    return true;
                }

                Player player = Bukkit.getPlayer(varoPlayer.getUuid());

                if (player != null){
                    player.getInventory().setContents(Main.getInstance().getStartInventoryManager().getContents());
                    sender.sendMessage(MessageUtil.format(varoPlayer.getName() + " hat das Start Inventar erhalten!"));
                }

                break;

            case "revive":
                if (!sender.hasPermission("varo.player.revive")) {
                    sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
                    return true;
                }
                if (args.length < 2) {
                    sender.sendMessage(MessageUtil.format("/player revive <Spieler>"));
                    return true;
                }
                OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(args[1]);
                if (offlinePlayer == null) {
                    sender.sendMessage(MessageUtil.format("Spieler nicht gefunden!"));
                    return true;
                }
                UUID uuid = offlinePlayer.getUniqueId();
                varoPlayer = playerHandler.getPlayer(uuid);
                if (varoPlayer == null) {
                    varoPlayer = new VaroPlayer(uuid, offlinePlayer.getName());
                    playerHandler.addPlayer(uuid, varoPlayer);
                }
                if (varoPlayer.isAlive()) {
                    sender.sendMessage(MessageUtil.format("Spieler ist bereits am Leben."));
                    return true;
                }
                playerHandler.addAliveMember(varoPlayer);
                if (offlinePlayer.isOnline()) {
                    ((Player) offlinePlayer).sendMessage(MessageUtil.format("§aDu wurdest wiederbelebt!"));
                }
                Bukkit.broadcastMessage(MessageUtil.format(offlinePlayer.getName() + " wurde wiederbelebt!"));

                varoPlayer.applyRoleEffects();
                break;

            case "register":
                if (!sender.hasPermission("varo.player.register")) {
                    sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
                    return true;
                }
                if (varoPlayer == null && targetPlayer != null) {
                    varoPlayer = new VaroPlayer(targetPlayer.getUniqueId(), targetPlayer.getName());
                    playerHandler.addPlayer(targetPlayer.getUniqueId(), varoPlayer);
                    playerHandler.addAliveMember(varoPlayer);
                    sender.sendMessage(MessageUtil.format("Der Spieler " + varoPlayer.getName() + " wurde registriert!"));
                }
                break;

            case "delete":
                if (!sender.hasPermission("varo.player.delete")) {
                    sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
                    return true;
                }
                if (varoPlayer != null) {
                    playerHandler.getPlayers().remove(varoPlayer.getUuid());
                    playerHandler.getAliveMember().remove(varoPlayer);
                    playerHandler.getDeadMember().remove(varoPlayer);
                    if (varoPlayer.getTeam() != null) {
                        varoPlayer.getTeam().getMembers().remove(varoPlayer);
                    }
                    sender.sendMessage(MessageUtil.format("Der Spieler " + varoPlayer.getName() + " wurde erfolgreich entfernt!"));
                } else {
                    sender.sendMessage(MessageUtil.format("Spieler nicht gefunden!"));
                }
                break;

            case "list":
                getPlayerList(sender);
                break;

            default:
                sendHelp(sender);
                break;
        }
        return true;
    }

    public void getPlayerInfo(VaroPlayer player, CommandSender sender) {
        VaroTeam team = player.getTeam();
        String teamname = (team != null) ? team.getName() : "Nicht in einem Team";

        String role = (player.getPlayerRole() != null) ? player.getPlayerRole().toString() : "Keine Rolle";

        sender.sendMessage(MessageUtil.format("Name: " + player.getName()));
        sender.sendMessage(MessageUtil.format("Kills: " + player.getKills()));
        sender.sendMessage(MessageUtil.format("Team: " + teamname));
        sender.sendMessage(MessageUtil.format("Rolle: " + role));
    }

    public void getPlayerList(CommandSender sender) {
        sender.sendMessage(MessageUtil.format(" "));
        sender.sendMessage(MessageUtil.format("Lebende Spieler:"));
        for (VaroPlayer vp : Main.getInstance().getPlayerHandler().getAliveMember()) {
            sender.sendMessage(MessageUtil.format("- " + vp.getName()));
        }
        sender.sendMessage(MessageUtil.format(" "));
        sender.sendMessage(MessageUtil.format("Tote Spieler:"));
        for (VaroPlayer vp : Main.getInstance().getPlayerHandler().getDeadMember()) {
            sender.sendMessage(MessageUtil.format("- " + vp.getName()));
        }
    }

    public void sendHelp(CommandSender sender) {
        sender.sendMessage(MessageUtil.format(" "));
        sender.sendMessage(MessageUtil.format("/player info <playername>"));
        sender.sendMessage(MessageUtil.format("/player setkills <playername> <kills>"));
        sender.sendMessage(MessageUtil.format("/player revive <playername>"));
        sender.sendMessage(MessageUtil.format("/player register <playername>"));
        sender.sendMessage(MessageUtil.format("/player delete <playername>"));
        sender.sendMessage(MessageUtil.format("/player list"));
    }
}
