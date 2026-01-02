package de.paulwrdn.varo.command.varo;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.data.Data;
import de.paulwrdn.varo.data.DataManager;
import de.paulwrdn.varo.util.FileUtils;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ResetCommand implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (args.length == 0) {
            sender.sendMessage(MessageUtil.format("------ RESET ------"));
            sender.sendMessage(MessageUtil.format("1 - Reset complete plugin folder (NOT recommended!)"));
            sender.sendMessage(MessageUtil.format("2 - Reset data & backups"));
            sender.sendMessage(MessageUtil.format("3 - Delete all worlds"));
            sender.sendMessage(MessageUtil.format("4 - Reset configs"));
            return true;
        }

        resetServer(args);
        return true;
    }


    public void resetServer(String[] args) {
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.kickPlayer(ChatColor.RED + "RESET");
        }

        List<File> filesToDelete = new ArrayList<>();

        for (String arg : args) {
            int modifier;
            try {
                modifier = Integer.parseInt(arg);
            } catch (NumberFormatException e) {
                Bukkit.getConsoleSender().sendMessage(MessageUtil.format("Invalid choice: " + arg));
                continue;
            }

            switch (modifier) {
                case 1:
                    filesToDelete.add(Main.getInstance().getDataFolder());
                    break;
                case 2:
                    filesToDelete.add(new File(Main.getInstance().getDataFolder(), "data"));
                    filesToDelete.add(new File(Main.getInstance().getDataFolder(), "backups"));
                    new DataManager().setSave(false);
                    break;
                case 3:
                    for (World world : Bukkit.getWorlds()) {
                        File folder = world.getWorldFolder();
                        Bukkit.unloadWorld(world, false);
                        filesToDelete.add(folder);
                    }
                    break;
                case 4:
                    filesToDelete.add(new File(Main.getInstance().getDataFolder(), "configs"));
                    break;
                default:
                    Bukkit.getConsoleSender().sendMessage(MessageUtil.format("Choice not found!"));
                    break;
            }
        }

        Bukkit.getScheduler().runTaskLater(Main.getInstance(), () -> {
            for (File file : filesToDelete) {
                Bukkit.getConsoleSender().sendMessage("[Reset] Deleting: " + file.getAbsolutePath());
                FileUtils.deleteFile(file);
            }
            Bukkit.shutdown();
        }, 20L);
    }

}
