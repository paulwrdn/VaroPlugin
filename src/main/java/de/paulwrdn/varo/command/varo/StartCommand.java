package de.paulwrdn.varo.command.varo;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.game.VaroGame;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class StartCommand implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (!sender.hasPermission("varo.command.game")) {
            sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
            return true;
        }

        VaroGame game = Main.getVaroGame();
        if (game == null) {
            sender.sendMessage(MessageUtil.format("Das Spiel konnte nicht gefunden werden!"));
            return true;
        }

        if (args.length == 0) {
            if (game.isStarting()) {
                sender.sendMessage(MessageUtil.format("Das Spiel startet bereits!"));
                return true;
            }

            if (game.hasStarted()) {
                sender.sendMessage(MessageUtil.format("Das Spiel wurde bereits gestartet!"));
                return true;
            }

            game.prepareStart();
            sender.sendMessage(MessageUtil.format("Spiel erfolgreich gestartet!"));
        } else if (args.length == 1) {
            if (args[0].equals("abort")) {
                game.abortStart();
            }
        }



        return true;
    }
}
