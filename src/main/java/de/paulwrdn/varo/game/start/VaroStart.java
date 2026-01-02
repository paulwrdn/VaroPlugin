package de.paulwrdn.varo.game.start;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.config.ConfigKey;
import de.paulwrdn.varo.config.ConfigManager;
import de.paulwrdn.varo.events.VaroStartEvent;
import de.paulwrdn.varo.game.VaroGame;
import de.paulwrdn.varo.player.PlayerRole;
import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.timer.StartTimer;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;

public class VaroStart {

    private final int startcountdown;
    private final StartTimer timer;
    private final VaroGame game;

    public VaroStart(VaroGame game){
        this.startcountdown = ConfigManager.getInt(ConfigKey.START_TIME);
        this.timer = new StartTimer(startcountdown);
        this.game = game;
    }

    public void start(){
        Bukkit.getPluginManager().callEvent(new VaroStartEvent());
        timer.start();

        if (timer.getSeconds() == 1){
            for (VaroPlayer vp : Main.getInstance().getPlayerHandler().getAliveMember()) {
                if (vp.getPlayerRole() != PlayerRole.PLAYER) continue;

                Player player = Bukkit.getPlayer(vp.getUuid());
                if (player == null) continue;

                player.setGameMode(GameMode.SURVIVAL);
                vp.cleanUpPlayer();
            }
        }

        if (timer.getSeconds() == 0){
            this.game.start();
            return;
        }
    }

    public void cancelStart(){
        timer.stop();
        timer.setSeconds(startcountdown);
        Bukkit.broadcastMessage(MessageUtil.format(ChatColor.RED + "Der Start wurde abgebrochen!"));
    }

    public StartTimer getTimer() {
        return timer;
    }
}
