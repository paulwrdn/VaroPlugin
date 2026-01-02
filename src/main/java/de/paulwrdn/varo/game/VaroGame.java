package de.paulwrdn.varo.game;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.config.ConfigKey;
import de.paulwrdn.varo.config.ConfigManager;
import de.paulwrdn.varo.events.VaroStartEvent;
import de.paulwrdn.varo.game.finale.VaroFinale;
import de.paulwrdn.varo.game.start.ProtectionTime;
import de.paulwrdn.varo.game.start.VaroStart;
import de.paulwrdn.varo.game.world.VaroWorld;
import de.paulwrdn.varo.game.world.VaroWorldHandler;
import de.paulwrdn.varo.player.PlayerRole;
import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.spawns.Spawn;
import de.paulwrdn.varo.spawns.sort.PlayerSort;
import de.paulwrdn.varo.timer.FinaleTimer;
import de.paulwrdn.varo.timer.StartTimer;
import de.paulwrdn.varo.util.ActionBarTask;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.*;
import org.bukkit.entity.Player;

public class VaroGame {

    private GameState gamestate;
    private StartTimer startTimer;
    private VaroStart varoStart;
    private ProtectionTime protectTime;
    private VaroFinale varoFinale;

    private boolean starting = false;

    private final VaroWorldHandler varoWorldHandler;

    public VaroGame(){
        Main.setVaroGame(this
        );
        this.varoWorldHandler = new VaroWorldHandler();
    }

    public void init() {
        this.setGameState(GameState.LOBBY);
    }

    public void prepareStart() {

        if (hasStarted() || isStarting()){
            return;
        }

        starting = true;

        for (Player player : Bukkit.getOnlinePlayers()){
            VaroPlayer vp = Main.getInstance().getPlayerHandler().getPlayer(player.getUniqueId());
            if (vp != null && vp.isAlive() && vp.getPlayerRole() == PlayerRole.PLAYER) {
                player.setGameMode(GameMode.ADVENTURE);
                player.getInventory().clear();
            }
        }

        if (ConfigManager.getBoolean(ConfigKey.AUTO_SETUP)){
            new AutoSetup().setup();
        }

        if (ConfigManager.getBoolean(ConfigKey.AUTO_SORT)){
            if (Spawn.getSpawns().isEmpty()){
                Bukkit.getConsoleSender().sendMessage(MessageUtil.format("Es existieren keine Spawns!"));

                for (Player player : Bukkit.getOnlinePlayers()){
                    player.teleport(getVaroWorldHandler().getGameworld().getWorld().getSpawnLocation());
                }

            } else {
                new PlayerSort().sortPlayers();
            }

        }

        Bukkit.broadcastMessage(MessageUtil.format(ChatColor.GRAY + "Das Spiel startet in Kürze..."));
        varoStart = new VaroStart(this);
        varoStart.start();

    }

    public void start(){

        startTimer = getVaroStart().getTimer();

        if (this.startTimer != null) {
            this.startTimer.stop();
            this.startTimer = null;
        }

        this.setGameState(GameState.STARTED);

        this.starting = false;

        VaroWorld vWorld = Main.getVaroGame().getVaroWorldHandler().getGameworld();
        World world = vWorld.getWorld();

        Location center = world.getSpawnLocation();

        vWorld.getBorder().setCenter(center);
        vWorld.getBorder().setSize(1000, 0);

        Bukkit.getScheduler().runTask(Main.getInstance(), () -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                VaroPlayer vp = Main.getInstance().getPlayerHandler().getPlayer(player.getUniqueId());
                if (vp != null && vp.isAlive() && vp.getPlayerRole() == PlayerRole.PLAYER) {
                    vp.cleanUpPlayer();
                    player.setGameMode(GameMode.SURVIVAL);
                    player.getInventory().setContents(Main.getInstance().getStartInventoryManager().getContents().clone());
                }
            }
        });

        world.setGameRule(GameRule.DO_DAYLIGHT_CYCLE, true);
        world.setGameRule(GameRule.DO_MOB_SPAWNING, true);
        world.setGameRule(GameRule.DO_WEATHER_CYCLE, true);




        this.setProtection(new ProtectionTime());
        if (protectTime != null) {
            protectTime.start();
        }

        new WinnerCheck(this);
        new ActionBarTask();

        Bukkit.getPluginManager().callEvent(new VaroStartEvent());
    }

    public void abortStart() {
        if (!isStarting()) return;

        startTimer.stop();
        startTimer = null;
        this.starting = false;

        Bukkit.broadcastMessage(MessageUtil.format("Der Start wurde abgebrochen!"));
    }

    public void startFinale() {

        if (this.getGamestate() == GameState.FINALE) {
            Bukkit.broadcastMessage(MessageUtil.format(ChatColor.RED + "Das Finale läuft bereits!"));
            return;
        }

        this.setGameState(GameState.FINALE);
        varoFinale = new VaroFinale();
        varoFinale.setFinaleTimer(new FinaleTimer());
        varoFinale.start();

        Bukkit.broadcastMessage(MessageUtil.format(ChatColor.GRAY + "Das Finale hat begonnen!"));
    }

    public void abortFinale() {
        if (this.getGamestate() == GameState.FINALE || this.hasEnded() || this.hasStarted() == false) return;

        if (varoFinale.getFinaleTimer() == null) return;
        varoFinale.getFinaleTimer().stop();
        varoFinale.setFinaleTimer(null);

        this.setGameState(GameState.STARTED);

        Bukkit.broadcastMessage(MessageUtil.format("Das Finale wurde abgebrochen!"));
    }


    public void end(){
        if (gamestate == GameState.END){
            Bukkit.broadcastMessage(MessageUtil.format(ChatColor.RED + "Das Spiel wurde bereits beendet!"));
            return;
        }

        setGameState(GameState.END);

        if (startTimer != null) startTimer.stop();
    }

    public boolean isStarting() {
        return starting || (startTimer != null && startTimer.isRunning());
    }

    public boolean hasStarted(){
        return gamestate != GameState.LOBBY;
    }

    public boolean isRunning() {
        return this.gamestate == GameState.STARTED || this.gamestate == GameState.FINALE;
    }

    public GameState getGamestate() {
        return gamestate;
    }

    public void setGameState(GameState gamestate) {
        this.gamestate = gamestate;
    }

    public VaroWorldHandler getVaroWorldHandler() {
        return varoWorldHandler;
    }

    public ProtectionTime getProtectTime() {
        return protectTime;
    }

    public void setProtection(ProtectionTime protectTime) {
        this.protectTime = protectTime;
    }

    public boolean hasEnded(){
        return this.gamestate == GameState.END;
    }

    public boolean isFinale(){
        return this.getGamestate() == GameState.FINALE;
    }

    public VaroFinale getVaroFinale() {
        return varoFinale;
    }

    public VaroStart getVaroStart() {
        return varoStart;
    }
}
