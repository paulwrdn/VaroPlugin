package de.paulwrdn.varo.command.varo;

import de.paulwrdn.varo.spawns.sort.PlayerSort;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class SortCommand implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (!sender.hasPermission("varo.command.game")) {
            sender.sendMessage(MessageUtil.format("§cDu hast keine Berechtigung!"));
            return true;
        }

        if (args.length > 0) {
            sender.sendMessage(MessageUtil.format("§7Benutzung: /sort"));
            return true;
        }

        try {
            new PlayerSort().sortPlayers();
            sender.sendMessage(MessageUtil.format("§aDie Spieler wurden erfolgreich sortiert!"));
        } catch (Exception e) {
            sender.sendMessage(MessageUtil.format("§cFehler beim Sortieren der Spieler!"));
            e.printStackTrace();
        }

        return true;
    }
}
