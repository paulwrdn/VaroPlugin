package de.paulwrdn.varo.listener;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.player.PlayerRole;
import de.paulwrdn.varo.player.VaroPlayer;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerLoginEvent;

public class LoginListener implements Listener {

    private boolean specJoin = true;

    @EventHandler
    public void onLogin(PlayerLoginEvent event){
        var instance = Main.getInstance();
        var handler = instance.getPlayerHandler();
        var uuid = event.getPlayer().getUniqueId();

        VaroPlayer player = handler.getPlayer(uuid);

        if (player == null){
            player = new VaroPlayer(uuid, event.getPlayer().getName());
            handler.addPlayer(uuid, player);
        }

        if (Main.getInstance().isLoading()){
            event.disallow(PlayerLoginEvent.Result.KICK_OTHER, "§cDer Server lädt gerade!");
        }

        if (player.getPlayerRole() == PlayerRole.HOSTER) return;

        if (!player.isAlive() && player.getPlayerRole() == PlayerRole.PLAYER && !specJoin){
            event.disallow(PlayerLoginEvent.Result.KICK_OTHER, "§cDu bist bereits ausgeschieden!");
        }


        if ((Main.getVaroGame().hasStarted() || Main.getVaroGame().isStarting())
                && !Main.getInstance().getPlayerHandler().getPlayers().containsKey(event.getPlayer().getUniqueId())) {

            if (player.getPlayerRole() == PlayerRole.PLAYER) {
                event.disallow(PlayerLoginEvent.Result.KICK_OTHER, "§cDas Event hat bereits gestartet!");
            }
        }

    }
}
