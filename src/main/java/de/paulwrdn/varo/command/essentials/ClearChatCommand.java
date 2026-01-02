package de.paulwrdn.varo.command.essentials;

import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class ClearChatCommand implements CommandExecutor {
    private static final int CLEAR_LINES = 100;

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (!sender.hasPermission("chat.clear")) {
            sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
            return true;
        }

        for (Player player : Bukkit.getOnlinePlayers()) {
            for (int i = 0; i < CLEAR_LINES; i++) {
                player.sendMessage(" ");
            }
        }

        sender.sendMessage(MessageUtil.format("Der Chat wurde geleert!"));
        return true;
    }
}
