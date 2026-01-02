package de.paulwrdn.varo.listener;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.data.Data;
import de.paulwrdn.varo.data.backups.inventory.InventoryBackup;
import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

import java.io.File;

public class QuitListener implements Listener {

    @EventHandler
    public void onQuit(PlayerQuitEvent event){
        Player player = event.getPlayer();

        var uuid = event.getPlayer().getUniqueId();
        var handler = Main.getInstance().getPlayerHandler();

        VaroPlayer varoPlayer = handler.getPlayer(uuid);

        if (varoPlayer == null) {
            varoPlayer = new VaroPlayer(uuid, event.getPlayer().getName());
            handler.addPlayer(uuid, varoPlayer);
        }

        Bukkit.getScheduler().runTaskAsynchronously(Main.getInstance(), () -> {
            File file = new File(Main.getInstance().getDataFolder() + "/backups/inventories", player.getUniqueId() + ".yml");
            InventoryBackup inventoryBackup = new InventoryBackup(file);
            inventoryBackup.save(player);
        });

        Data.getPlayerData().save(Main.getInstance().getPlayerHandler().getPlayer(player.getUniqueId()));

        event.setQuitMessage(MessageUtil.format(varoPlayer.getTabListName() + " hat das Spiel als " + varoPlayer.getPlayerRole().name() + " verlassen!"));
    }
}
