package de.paulwrdn.varo.command.essentials;

import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class PingCommand implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (args.length == 0) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage(MessageUtil.format("Nur Spieler können ihren eigenen Ping abfragen!"));
                return true;
            }
            player.sendMessage(MessageUtil.format("Ping: " + player.getPing()));
            return true;
        }

        if (args.length == 1) {
            Player target = Bukkit.getPlayerExact(args[0]);
            if (target == null) {
                sender.sendMessage(MessageUtil.format("Dieser Spieler existiert nicht oder ist nicht online!"));
                return true;
            }
            sender.sendMessage(MessageUtil.format("Ping von " + target.getName() + ": " + target.getPing()));
            return true;
        }

        sender.sendMessage(MessageUtil.format("/ping <Spieler>"));
        return true;
    }
}
