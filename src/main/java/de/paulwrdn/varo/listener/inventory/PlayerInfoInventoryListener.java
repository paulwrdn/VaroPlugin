package de.paulwrdn.varo.listener.inventory;

import de.paulwrdn.varo.inventorys.info.PlayerInfoInventory;
import de.paulwrdn.varo.inventorys.info.TeamInfoInventory;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;

public class PlayerInfoInventoryListener implements Listener {

    @EventHandler
    public void onClick(InventoryClickEvent event) {

        InventoryView view = event.getView();

        if (!view.getTitle().equals(PlayerInfoInventory.getNewName())) {
            return;
        }

        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }

        event.setCancelled(true);

        ItemStack item = event.getCurrentItem();
        if (item == null || !item.hasItemMeta()) {
            return;
        }

        var varoPlayer = PlayerInfoInventory.getVaroPlayer();

        if (item.isSimilar(PlayerInfoInventory.getTeleportTo())) {
            if (varoPlayer.getBukkitPlayer() != null) {
                player.teleport(varoPlayer.getBukkitPlayer());
            }

        } else if (item.isSimilar(PlayerInfoInventory.getTeam())) {
            var varoTeam = varoPlayer.getTeam();
            if (varoTeam != null) new TeamInfoInventory().open(player, varoPlayer.getTeam());

        }
    }
}
