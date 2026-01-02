package de.paulwrdn.varo.data;

import java.io.File;

public class Data {

    private static PlayerData playerData;
    private static TeamData teamData;
    private static SpawnData spawnData;
    private static GameData gameData;

    public static void init(File pluginDataFolder){

        if (!pluginDataFolder.exists()) pluginDataFolder.mkdirs();

        File dataFolder = new File(pluginDataFolder, "data");
        if (!dataFolder.exists()) dataFolder.mkdirs();


        playerData = new PlayerData(new File(dataFolder, "players.yml"));
        teamData = new TeamData(new File(dataFolder, "teams.yml"));
        spawnData = new SpawnData(new File(dataFolder, "spawns.yml"));
        gameData = new GameData(new File(dataFolder, "game.yml"));
    }

    public static PlayerData getPlayerData() {
        return playerData;
    }

    public static TeamData getTeamData() {
        return teamData;
    }

    public static SpawnData getSpawnData() {
        return spawnData;
    }

    public static GameData getGameData() {
        return gameData;
    }
}
