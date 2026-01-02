package de.paulwrdn.varo.command.essentials;

import de.paulwrdn.varo.util.MessageUtil;
import de.paulwrdn.varo.util.Vanish;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class VanishCommand implements CommandExecutor {

    private final Vanish vanish = new Vanish();

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (!sender.hasPermission("varo.vanish")) {
            sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
            return true;
        }

        if (!(sender instanceof Player player)) {
            sender.sendMessage(MessageUtil.format("Du musst ein Spieler sein!"));
            return true;
        }

        if (args.length == 0) {
            vanish.vanishPlayerForPlayer(player);
        } else if (args.length == 1) {
            Player target = Bukkit.getPlayer(args[0]);
            if (target != null) {
                vanish.vanishPlayerForPlayer(target);
            } else {
                player.sendMessage(MessageUtil.format("Spieler nicht gefunden!"));
            }
        } else {
            player.sendMessage(MessageUtil.format("Usage: /vanish <player>"));
        }

        return true;
    }
}
