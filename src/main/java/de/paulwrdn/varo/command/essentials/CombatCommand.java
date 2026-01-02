package de.paulwrdn.varo.command.essentials;

import de.paulwrdn.varo.combatTag.CombatManager;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class CombatCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {

        if (args.length == 0) {
            if (!(sender instanceof Player player)) return true;

            int remaining = CombatManager.getSeconds(player);

            if (remaining == -1) {
                player.sendMessage(MessageUtil.format("Du bist gerade nicht im Combat!"));
            } else {
                player.sendMessage(MessageUtil.format("Du bist gerade im Combat!"));
                player.sendMessage(MessageUtil.format("Verbleibende Zeit: " + remaining + " Sekunden"));
            }
        } else if (args.length == 1){

            if (!sender.hasPermission("varo.combat.others")){
                sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung dazu!"));

                return true;
            }

            Player selected = Bukkit.getPlayer(args[0]);

            if (selected == null) {
                sender.sendMessage(MessageUtil.format("Dieser Spieler existiert nicht!"));
                return true;
            }

            int remaining = CombatManager.getSeconds(selected);

            if (remaining == -1) {
                sender.sendMessage(MessageUtil.format("Der Spieler " + selected.getName() +  " ist gerade nicht im Combat!"));
            } else {
                sender.sendMessage(MessageUtil.format("Der Spieler " + selected.getName() +  " ist gerade im Combat!"));
                sender.sendMessage(MessageUtil.format("Verbleibende Zeit: " + remaining + " Sekunden"));
            }
        }

        return true;
    }
}
