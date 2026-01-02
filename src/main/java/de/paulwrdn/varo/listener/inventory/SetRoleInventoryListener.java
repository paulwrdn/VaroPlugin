package de.paulwrdn.varo.listener.inventory;

import de.paulwrdn.varo.inventorys.admin.settings.SetRoleInventory;
import de.paulwrdn.varo.player.PlayerRole;
import de.paulwrdn.varo.player.VaroPlayer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;

public class SetRoleInventoryListener implements Listener {

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        InventoryView view = event.getView();

        if (!view.getTitle().equals(SetRoleInventory.getName())) {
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

        VaroPlayer varoPlayer = SetRoleInventory.getVaroPlayer();

        if (item.isSimilar(SetRoleInventory.getPlayerRole())) {
            varoPlayer.setPlayerRole(PlayerRole.PLAYER);
        } else if (item.isSimilar(SetRoleInventory.getHosterRole())){
            varoPlayer.setPlayerRole(PlayerRole.HOSTER);
        } else if (item.isSimilar(SetRoleInventory.getSpectatorRole())) {
            varoPlayer.setPlayerRole(PlayerRole.SPECTATOR);
        }


        player.closeInventory();

    }
}
