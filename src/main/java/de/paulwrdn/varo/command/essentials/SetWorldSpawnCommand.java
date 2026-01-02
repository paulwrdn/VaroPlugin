package de.paulwrdn.varo.command.essentials;

import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class SetWorldSpawnCommand implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage(MessageUtil.format("Du musst ein Spieler sein!"));
            return true;
        }

        if (!player.hasPermission("varo.setup")) {
            player.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
            return true;
        }

        if (args.length != 0) {
            player.sendMessage(MessageUtil.format("/setworldspawn"));
            return true;
        }

        player.getWorld().setSpawnLocation(player.getLocation().getBlockX(), player.getLocation().getBlockY(), player.getLocation().getBlockZ());

        player.sendMessage(MessageUtil.format("Ein neuer WorldSpawn wurde gesetzt!"));

        return true;
    }
}
