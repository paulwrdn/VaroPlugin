package de.paulwrdn.varo.listener;

import de.paulwrdn.varo.Main;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

public class BlockBreakListener implements Listener {

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event){
        if (!Main.getVaroGame().hasStarted()){
            event.setCancelled(true);
        }
    }

}
