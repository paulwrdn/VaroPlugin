package de.paulwrdn.varo;

import de.paulwrdn.varo.combatTag.CombatListener;
import de.paulwrdn.varo.combatTag.CombatManager;
import de.paulwrdn.varo.command.essentials.*;
import de.paulwrdn.varo.command.varo.*;
import de.paulwrdn.varo.config.ConfigKey;
import de.paulwrdn.varo.config.ConfigManager;
import de.paulwrdn.varo.data.Data;
import de.paulwrdn.varo.data.DataManager;
import de.paulwrdn.varo.data.backups.inventory.InventoryBackup;
import de.paulwrdn.varo.discord.VaroDiscordBotLauncher;
import de.paulwrdn.varo.game.VaroGame;
import de.paulwrdn.varo.game.VaroGameHandler;
import de.paulwrdn.varo.command.essentials.StartInvCommand;
import de.paulwrdn.varo.inventorys.admin.startInv.StartInventoryManager;
import de.paulwrdn.varo.listener.*;
import de.paulwrdn.varo.listener.inventory.*;
import de.paulwrdn.varo.listener.varo.VaroStartListener;
import de.paulwrdn.varo.player.VaroPlayerHandler;
import de.paulwrdn.varo.scoreboard.VaroScoreboard;
import de.paulwrdn.varo.tablist.TablistManager;
import de.paulwrdn.varo.teams.VaroTeamHandler;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

public final class Main extends JavaPlugin {

    private final String version = getDescription().getVersion();

    private static Main instance;
    private final VaroPlayerHandler playerHandler = new VaroPlayerHandler();
    private final VaroTeamHandler teamHandler = new VaroTeamHandler();
    private static VaroGame varoGame;
    private VaroGameHandler varoGameHandler;
    private StartInventoryManager startInventoryManager;
    private TablistManager tablistManager;
    private boolean loading = true;

    private VaroDiscordBotLauncher botLauncher;

    @Override
    public void onEnable() {
        instance = this;

        this.getLogger().log(Level.INFO, "##################################################################################################");
        this.getLogger().log(Level.INFO, "#                                                                                                #");
        this.getLogger().log(Level.INFO, "#   #     #    ##     #####     ####        #####    #       #     #    #######   #    ##    #   #");
        this.getLogger().log(Level.INFO, "#   #     #   #  #    #    #   #    #       #    #   #       #     #   #          #    # #   #   #");
        this.getLogger().log(Level.INFO, "#   #     #  #    #   #    #   #    #       #    #   #       #     #   #          #    #  #  #   #");
        this.getLogger().log(Level.INFO, "#    #   #   ######   #####    #    #       #####    #       #     #   #   ####   #    #   # #   #");
        this.getLogger().log(Level.INFO, "#     # #    #    #   #   #    #    #       #        #       #     #   #      #   #    #    ##   #");
        this.getLogger().log(Level.INFO, "#      #     #    #   #    #    ####        #        ######   #####     ######    #    #     #   #");
        this.getLogger().log(Level.INFO, "#                                                                                                #");
        this.getLogger().log(Level.INFO, "#                                   by paulwrdn | Version " + version + "                                    #");
        this.getLogger().log(Level.INFO, "#                                                                                                #");
        this.getLogger().log(Level.INFO, "##################################################################################################");

        this.botLauncher = new VaroDiscordBotLauncher();

        this.varoGameHandler = new VaroGameHandler();
        this.tablistManager = new TablistManager();
        this.tablistManager.init();
        this.startInventoryManager = new StartInventoryManager();


        try {
            registerCommands();
            registerEvents(Bukkit.getPluginManager());

            for (ConfigKey key : ConfigKey.values()) {
                ConfigManager.load(key);
            }

            Data.init(getDataFolder());
            DataManager.loadAll();

            startAutoSave();
            startAutoInventoryBackups();

        } catch (Exception e) {
            e.printStackTrace();
            this.getLogger().log(Level.WARNING, "Stopping Plugin...");
            Bukkit.getServer().getPluginManager().disablePlugin(this);
        }


        VaroScoreboard.init();

        CombatManager.startCleanUp(this);
        this.loading = false;
    }

    @Override
    public void onDisable() {
        this.getLogger().log(Level.INFO, "Stopping Plugin...");

        if (DataManager.isSave()){
            DataManager.saveAll();
            this.getLogger().info("Data wurde gespeichert!");
        } else {
            this.getLogger().info("Data wurde nicht gespeichert!");
        }

        if (this.botLauncher != null && this.botLauncher.getDiscordBot() != null) {
            this.getLogger().log(Level.INFO, "Disconnecting bots...");
            this.botLauncher.disconnect(5, TimeUnit.SECONDS);
        }

    }

    public void registerEvents(PluginManager manager){
        manager.registerEvents(new DeathListener(), this);
        manager.registerEvents(new JoinListener(), this);
        manager.registerEvents(new LoginListener(), this);
        manager.registerEvents(new QuitListener(), this);
        manager.registerEvents(new VaroStartListener(), this);
        manager.registerEvents(new MoveListener(), this);
        manager.registerEvents(new DamageListener(), this);
        manager.registerEvents(new ExplosionListener(), this);
        manager.registerEvents(new ItemDropListener(), this);
        manager.registerEvents(new CraftListener(), this);
        manager.registerEvents(new BlockPlaceListener(), this);
        manager.registerEvents(new BlockBreakListener(), this);
        manager.registerEvents(new LobbyItemsListener(), this);
        manager.registerEvents(new StartInventoryListener(startInventoryManager), this);
        manager.registerEvents(new HosterInventoryListener(), this);
        manager.registerEvents(new TeamDamageListener(), this);
        manager.registerEvents(new GameManagerInventoryListener(), this);
        manager.registerEvents(new PlayerManagerInventoryListener(), this);
        manager.registerEvents(new CombatListener(), this);
        manager.registerEvents(new FoodLevelChangeListener(), this);
        manager.registerEvents(new EntityDamageListener(), this);
        manager.registerEvents(new GameSettingsInventoryListener(), this);
        manager.registerEvents(new PlayerInfoInventoryListener(), this);
        manager.registerEvents(new TeamInfoInventoryListener(), this);
        manager.registerEvents(new SetRoleInventoryListener(), this);
    }

    public void registerCommands(){
        this.getCommand("spawns").setExecutor(new SpawnsCommand());
        this.getCommand("player").setExecutor(new PlayerCommand());
        this.getCommand("team").setExecutor(new TeamCommand());
        this.getCommand("start").setExecutor(new StartCommand());
        this.getCommand("sort").setExecutor(new SortCommand());
        this.getCommand("finale").setExecutor(new FinaleCommand());
        this.getCommand("setrole").setExecutor(new RoleCommand());
        this.getCommand("reset").setExecutor(new ResetCommand());
        this.getCommand("combat").setExecutor(new CombatCommand());

        this.getCommand("portal").setExecutor(new GeneratePortalCommand());

        this.getCommand("invsee").setExecutor(new InventorySeeCommand());
        this.getCommand("clearchat").setExecutor(new ClearChatCommand());
        this.getCommand("ping").setExecutor(new PingCommand());
        this.getCommand("setworldspawn").setExecutor(new SetWorldSpawnCommand());
        this.getCommand("startinv").setExecutor(new StartInvCommand(getStartInventoryManager()));
        this.getCommand("vanish").setExecutor(new VanishCommand());
    }

    public void startAutoSave(){
        Bukkit.getScheduler().runTaskTimerAsynchronously(
                this,
                DataManager::saveAll,
                20 * 60 * 3,
                20 * 60 * 3
        );
    }

    public void startAutoInventoryBackups(){

        if (!ConfigManager.getBoolean(ConfigKey.INVENTORY_BACKUP_ENABLED)) return;
        Bukkit.getScheduler().runTaskTimer(
                this,
                () -> {
                    File backupFolder = new File(getDataFolder(), "backups/inventories");
                    InventoryBackup inventoryBackup = new InventoryBackup(backupFolder);

                    for (Player player : Bukkit.getOnlinePlayers()){
                        inventoryBackup.save(player);
                    }
                },
                20L * ConfigManager.getInt(ConfigKey.INVENTORY_BACKUP_TIME),
                20L * ConfigManager.getInt(ConfigKey.INVENTORY_BACKUP_TIME)
        );
    }

    public VaroPlayerHandler getPlayerHandler() {
        return playerHandler;
    }

    public VaroTeamHandler getTeamHandler() {
        return teamHandler;
    }

    public static Main getInstance() {
        return instance;
    }

    public static VaroGame getVaroGame() {
        return varoGame;
    }

    public static void setVaroGame(VaroGame varoGame) {
        Main.varoGame = varoGame;
    }

    public VaroGameHandler getVaroGameHandler() {
        return varoGameHandler;
    }

    public boolean isLoading() {
        return loading;
    }

    public TablistManager getTablistManager() {
        return tablistManager;
    }

    public StartInventoryManager getStartInventoryManager() {
        return startInventoryManager;
    }
}
