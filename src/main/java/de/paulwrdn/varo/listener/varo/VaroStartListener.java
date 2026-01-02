package de.paulwrdn.varo.listener.varo;

import de.paulwrdn.varo.events.VaroStartEvent;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class VaroStartListener implements Listener {

    @EventHandler
    public void onVaroStart(VaroStartEvent event){
        for (Player player : Bukkit.getOnlinePlayers()){
            player.setGameMode(GameMode.ADVENTURE);
        }

    }
}
