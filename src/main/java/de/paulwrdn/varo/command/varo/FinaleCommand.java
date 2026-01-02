package de.paulwrdn.varo.command.varo;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.game.VaroGame;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class FinaleCommand implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (!sender.hasPermission("varo.command.game")) {
            sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
            return true;
        }



        VaroGame game = Main.getVaroGame();
        if (game == null) {
            sender.sendMessage(MessageUtil.format("Fehler: Kein aktives Spiel gefunden!"));
            return true;
        }



        if (args.length == 0) {
            if (game.isStarting()) {
                sender.sendMessage(MessageUtil.format("Das Spiel startet gerade, Finale kann nicht gestartet werden!"));
                return true;
            }

            if (!game.hasStarted()) {
                sender.sendMessage(MessageUtil.format("Das Spiel wurde noch nicht gestartet!"));
                return true;
            }

            if (game.isFinale()) {
                sender.sendMessage(MessageUtil.format("Das Finale läuft bereits!"));
                return true;
            }

            if (game.hasEnded()) {
                sender.sendMessage(MessageUtil.format("Das Spiel ist bereits vorbei!"));
                return true;
            }

            game.startFinale();
            sender.sendMessage(MessageUtil.format("Das Finale wurde gestartet!"));
        } else if (args.length == 1) {
            if(args[0].equals("abort")) {
                if (!game.hasStarted() || game.getVaroFinale().getFinaleTimer() == null) return true;

                game.abortFinale();
            }
        }

        return true;
    }
}
