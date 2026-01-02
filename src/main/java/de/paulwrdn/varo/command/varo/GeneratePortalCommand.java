package de.paulwrdn.varo.command.varo;

import de.paulwrdn.varo.game.world.generator.PortalGenerator;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class GeneratePortalCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {

        if (!(sender instanceof Player player)) return true;

        new PortalGenerator(player.getLocation()).generatePortal();

        return true;
    }
}
