package de.paulwrdn.varo.listener.inventory;

import de.paulwrdn.varo.inventorys.admin.startInv.StartInventoryManager;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.InventoryView;

public class StartInventoryListener implements Listener {

    private final StartInventoryManager manager;

    public StartInventoryListener(StartInventoryManager manager) {
        this.manager = manager;
    }

    @EventHandler
    public void onInvClick(InventoryClickEvent event) {
        InventoryView view = event.getView();

        if (!view.getTitle().equals("§aStartinventar bearbeiten"))
            return;


        Bukkit.getScheduler().runTaskLater(
                de.paulwrdn.varo.Main.getInstance(),
                () -> saveInventory(view),
                1
        );
    }

    @EventHandler
    public void onInvClose(InventoryCloseEvent event) {
        if (!event.getView().getTitle().equals("§aStartinventar bearbeiten"))
            return;

        saveInventory(event.getView());
    }


    private void saveInventory(InventoryView view) {

        var inv = view.getTopInventory();

        var newContents = new org.bukkit.inventory.ItemStack[36];

        for (int i = 0; i < 36; i++) {
            newContents[i] = inv.getItem(i);
        }

        manager.setContents(newContents);
        manager.save();
    }
}
