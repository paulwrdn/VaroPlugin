package de.paulwrdn.varo.util;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.player.VaroPlayer;
import org.bukkit.entity.Player;

import java.util.Random;

public class TeleportUtil {

    private final Random random = new Random();

    public void randomTp(Player player){
        var alivePlayers = Main.getInstance().getPlayerHandler().getAlivePlayersInGame();

        if(alivePlayers.isEmpty()) return;

        Player target;
        do {
            int number = random.nextInt(alivePlayers.size());
            target = alivePlayers.get(number).getBukkitPlayer();
        } while(target.equals(player));

        player.teleport(target);
    }

    public void teleportAll(Player target){
        var players = Main.getInstance().getPlayerHandler().getPlayers().values();

        if(players.isEmpty()) return;

        for (VaroPlayer vp : players){
            Player p = vp.getBukkitPlayer();
            if(!p.equals(target)){
                p.teleport(target);
            }
        }
    }

}
