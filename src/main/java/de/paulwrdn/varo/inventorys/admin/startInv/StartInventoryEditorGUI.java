package de.paulwrdn.varo.inventorys.admin.startInv;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class StartInventoryEditorGUI {

    private final StartInventoryManager manager;

    public StartInventoryEditorGUI(StartInventoryManager manager) {
        this.manager = manager;
    }

    public void open(Player player){
        Inventory inv = Bukkit.createInventory(null, 36, "§cStartinventar");

        ItemStack[] startInv = manager.getContents();
        for (int i = 0; i < 36; i++) {
            inv.setItem(i, startInv[i]);
        }

        player.openInventory(inv);
    }
}
