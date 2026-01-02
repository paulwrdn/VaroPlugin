package de.paulwrdn.varo.config;

public enum ConfigKey {

    //---Teams---
    TEAM_SIZE("teams.yml", "teamsize", 2),
    FRIENDLY_FIRE("teams.yml", "friendly_fire", false),

    //---DISCORD---
    DISCORDBOT_ENABLED("discord.yml", "bot.enabled", true),
    BOT_TOKEN("discord.yml", "bot.token", "ENTER TOKEN HERE"),
    CUSTOM_STATUS("discord.yml", "status", "Playing Varo"),

    //---GAME---
    START_TIME("game.yml", "start_time", 30),
    PROTECTION_TIME("game.yml", "protection_time", 120),
    AUTO_SORT("game.yml", "auto_sort", false),
    AUTO_SETUP("game.yml", "auto_setup", false),
    FINALE_TIME("game.yml", "finale_time", 15),
    LOBBY_INVENTORY("game.yml", "lobby_inventory", true),
    COMBAT_TIMER("game.yml", "combat_tag.timer", 15),
    COMBAT_DEATH("game.yml", "combat_tag.death", true),
    COMBAT_STRIKE("game.yml", "combat_tag.strike", false),

    //---MAIN---
    PREFIX("settings.yml", "prefix" ,"§cFazix |"),

    //---TABLIST---

    //---DATA---
    INVENTORY_BACKUP_TIME("data.yml", "inv_backup.time", 300),
    INVENTORY_BACKUP_ENABLED("data.yml", "inv_backup.enabled", true),

    //--PLAYER--
    SESSIONS_DAY("player.yml", "sessions.perDay", 2),
    SESSION_TIME("player.yml", "sessions.time", 15);

    private final String fileName;
    private final String path;
    private final Object defaultValue;

    ConfigKey(String fileName, String path, Object defaultValue) {
        this.fileName = fileName;
        this.path = path;
        this.defaultValue = defaultValue;
    }

    public String getFileName() {
        return fileName;
    }

    public String getPath() {
        return path;
    }

    public Object getDefaultValue() {
        return defaultValue;
    }
}
