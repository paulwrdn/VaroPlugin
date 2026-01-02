package de.paulwrdn.varo.listener.inventory;

import de.paulwrdn.varo.inventorys.admin.hostInv.PlayerManagerInventory;
import de.paulwrdn.varo.util.TeleportUtil;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;

public class PlayerManagerInventoryListener implements Listener {

    @EventHandler
    public void onInteract(InventoryClickEvent event){
        InventoryView view = event.getView();

        if (!view.getTitle().equals(PlayerManagerInventory.getName())) return;

        event.setCancelled(true);

        ItemStack clicked = event.getCurrentItem();

        if (clicked == null || !clicked.hasItemMeta()) return;

        if (clicked.isSimilar(PlayerManagerInventory.getRandomTPItem())){
            new TeleportUtil().randomTp((Player) event.getWhoClicked());
        }
        else if (clicked.isSimilar(PlayerManagerInventory.getTpAllItem())){
            new TeleportUtil().teleportAll((Player) event.getWhoClicked());
        }
    }
}
