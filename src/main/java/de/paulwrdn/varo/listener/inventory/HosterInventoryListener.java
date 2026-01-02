package de.paulwrdn.varo.listener.inventory;

import de.paulwrdn.varo.inventorys.HosterInventory;
import de.paulwrdn.varo.inventorys.admin.hostInv.GameManagerInventory;
import de.paulwrdn.varo.inventorys.admin.hostInv.PlayerManagerInventory;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class HosterInventoryListener implements Listener {

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        ItemStack item = event.getItem();

        if (item == null || item.getType().isAir()) return;

        ItemStack special = HosterInventory.getSeeInventoryItem();
        if (special == null) return;

        if (item.isSimilar(special)) {
            event.setCancelled(true);
        }

        if (item.isSimilar(HosterInventory.getGameManagerItem())){
            if (event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK){
                event.setCancelled(true);
                new GameManagerInventory().open(event.getPlayer());
            }
        }

        if (item.isSimilar(HosterInventory.getPlayerManagerItem())){
            if (event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK){
                event.setCancelled(true);
                new PlayerManagerInventory().open(event.getPlayer());
            }
        }
    }

    @EventHandler
    public void onPlayerEntityInteract(PlayerInteractEntityEvent event) {

        if (!(event.getRightClicked() instanceof Player target)) return;

        Player player = event.getPlayer();

        ItemStack item = player.getInventory().getItemInMainHand();

        if (item == null || item.getType().isAir()) return;

        ItemStack special = HosterInventory.getSeeInventoryItem();
        if (special == null) return;

        if (item.isSimilar(special)) {
            player.openInventory(target.getInventory());
        }
    }

    @EventHandler
    public void onPlayerHit(EntityDamageByEntityEvent event) {

        if (!(event.getEntity() instanceof Player victim)) return;
        if (!(event.getDamager() instanceof Player attacker)) return;

        ItemStack item = attacker.getInventory().getItemInMainHand();

        if (item == null || item.getType().isAir()) return;

        ItemStack special = HosterInventory.getSeeInventoryItem();
        if (special == null) return;

        if (item.isSimilar(special)) {
            event.setCancelled(true);
            attacker.openInventory(victim.getInventory());
        }
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        ItemStack item = event.getItemInHand();

        if (item == null || item.getType().isAir()) return;

        ItemStack special = HosterInventory.getSeeInventoryItem();
        if (special == null) return;

        if (item.isSimilar(special)) {
            event.setCancelled(true);
        }
    }
}
