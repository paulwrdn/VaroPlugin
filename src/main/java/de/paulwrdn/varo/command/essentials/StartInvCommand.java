package de.paulwrdn.varo.command.essentials;

import de.paulwrdn.varo.inventorys.admin.startInv.StartInventoryEditorGUI;
import de.paulwrdn.varo.inventorys.admin.startInv.StartInventoryManager;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;


public class StartInvCommand implements CommandExecutor {

    private final StartInventoryManager manager;
    private final StartInventoryEditorGUI gui;

    public StartInvCommand(StartInventoryManager manager) {
        this.manager = manager;
        this.gui = new StartInventoryEditorGUI(manager);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage(MessageUtil.format("Du musst ein Spieler sein!"));
            return true;
        }

        if (!player.hasPermission("varo.command.startinv")) {
            player.sendMessage(MessageUtil.format("§cDu hast keine Berechtigung!"));
            return true;
        }

        try {
            gui.open(player);
        } catch (Exception e) {
            player.sendMessage(MessageUtil.format("§cFehler beim Öffnen des Startinventars!"));
            e.printStackTrace();
        }
        return true;
    }
}
