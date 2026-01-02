package de.paulwrdn.varo.data;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.game.GameState;
import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.spawns.Spawn;
import de.paulwrdn.varo.teams.VaroTeam;

import java.util.List;
import java.util.UUID;

public class DataManager {
    private static boolean save = true;

    public static void loadAll(){
        loadPlayers();
        loadTeams();
        loadSpawns();
        loadGame();
    }

    public static void saveAll(){
        savePlayers();
        saveTeams();
        saveSpawns();
        saveGame();
    }

    public static void loadPlayers(){
        for (var op : Main.getInstance().getServer().getOfflinePlayers()){
            VaroPlayer varoPlayer = Data.getPlayerData().load(op.getUniqueId());

            if (varoPlayer != null){
                Main.getInstance().getPlayerHandler().addPlayer(op.getUniqueId(), varoPlayer);
            }
        }
    }

    public static void savePlayers(){
        for (VaroPlayer vp : Main.getInstance().getPlayerHandler().getPlayers().values()) {
            Data.getPlayerData().save(vp);
        }
    }

    public static void loadTeams(){
        for (int teamID : Data.getTeamData().getAllTeamIds()){
            VaroTeam team = Data.getTeamData().load(teamID);
            if (team != null){
                Main.getInstance().getTeamHandler().addTeam(team);
            }
        }

        for (VaroTeam team : Main.getInstance().getTeamHandler().getTeams().values()) {
            List<UUID> members = Data.getTeamData().getMembers(team.getId());
            for (UUID uuid : members){
                VaroPlayer varoPlayer = Main.getInstance().getPlayerHandler().getPlayer(uuid);
                if (varoPlayer != null) team.addMember(varoPlayer);
            }
        }
    }

    public static void saveTeams(){
        for (VaroTeam team : Main.getInstance().getTeamHandler().getTeams().values()) {
            Data.getTeamData().save(team);
        }
    }

    public static void loadSpawns(){
        for (int spawnId : Data.getSpawnData().getAllSpawnIds()) {
            Data.getSpawnData().load(spawnId);
        }
    }

    public static void saveSpawns(){
        for (Spawn spawn : Spawn.getSpawns()){
            Data.getSpawnData().save(spawn);
        }
    }

    public static void loadGame(){
        GameState gameState = Data.getGameData().load();
        Main.getVaroGame().setGameState(gameState);
    }

    public static void saveGame(){
        Data.getGameData().save(Main.getVaroGame().getGamestate());
    }

    public static boolean isSave() {
        return save;
    }

    public void setSave(boolean save) {
        this.save = save;
    }
}
