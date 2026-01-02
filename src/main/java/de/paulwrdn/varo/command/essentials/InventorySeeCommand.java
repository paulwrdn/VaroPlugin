package de.paulwrdn.varo.command.essentials;

import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.jetbrains.annotations.NotNull;

public class InventorySeeCommand implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage(MessageUtil.format("Du musst ein Spieler sein!"));
            return true;
        }

        if (!player.hasPermission("command.inventory.see")) {
            player.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
            return true;
        }

        if (args.length != 1) {
            player.sendMessage(MessageUtil.format("/invsee <Spieler>"));
            return true;
        }

        Player target = Bukkit.getPlayerExact(args[0]);
        if (target == null) {
            player.sendMessage(MessageUtil.format("Dieser Spieler existiert nicht oder ist nicht online!"));
            return true;
        }

        Inventory targetInv = target.getInventory();
        if (targetInv == null) {
            player.sendMessage(MessageUtil.format("Das Inventar dieses Spielers konnte nicht geöffnet werden!"));
            return true;
        }

        player.openInventory(targetInv);
        player.sendMessage(MessageUtil.format("Du siehst nun das Inventar von " + target.getName()));
        return true;
    }
}
