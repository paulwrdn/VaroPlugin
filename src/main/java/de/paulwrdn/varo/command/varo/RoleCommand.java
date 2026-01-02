package de.paulwrdn.varo.command.varo;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.inventorys.admin.settings.SetRoleInventory;
import de.paulwrdn.varo.player.PlayerRole;
import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class RoleCommand implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (!sender.hasPermission("player.command.setrole")) {
            sender.sendMessage(MessageUtil.format("§cDu hast nicht die Berechtigung für diesen Command!"));
            return true;
        }

        if (args.length != 2 && args.length != 1) {
            sender.sendMessage(MessageUtil.format("§7Benutzung: /setrole <Spieler> <PLAYER | HOSTER | SPECTATOR>"));
            return true;
        }

        String targetName = args[0];
        Player bukkitPlayer = Bukkit.getPlayer(targetName);
        if (bukkitPlayer == null) {
            sender.sendMessage(MessageUtil.format("§cSpieler §e" + targetName + " §cnicht gefunden!"));
            return true;
        }

        VaroPlayer varoPlayer = Main.getInstance().getPlayerHandler().getPlayer(bukkitPlayer.getUniqueId());
        if (varoPlayer == null) {
            sender.sendMessage(MessageUtil.format("§cSpielerdaten für §e" + targetName + " §ckonnten nicht gefunden werden!"));
            return true;
        }

        if (args.length == 1 && sender instanceof Player player){
            new SetRoleInventory().open(player, varoPlayer);
            return true;
        } else {

            String roleName = args[1].toUpperCase();


            PlayerRole newRole;
            switch (roleName) {
                case "PLAYER" -> newRole = PlayerRole.PLAYER;
                case "HOSTER" -> newRole = PlayerRole.HOSTER;
                case "SPECTATOR" -> newRole = PlayerRole.SPECTATOR;
                default -> {
                    sender.sendMessage(MessageUtil.format("§cUngültige Rolle! Verfügbare Rollen: PLAYER, HOSTER, SPECTATOR"));
                    return true;
                }
            }

            varoPlayer.setPlayerRole(newRole);
            sender.sendMessage(MessageUtil.format("§aRolle von §e" + targetName + " §aauf §e" + newRole + " §agesetzt!"));
            return true;
        }

    }
}