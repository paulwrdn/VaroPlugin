package de.paulwrdn.varo.teams;

import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;

import java.util.*;

public class VaroTeamHandler {
    private final Map<Integer, VaroTeam> teams = new TreeMap<>();

    public VaroTeam createTeam(String name){
        int id = generateID();

        VaroTeam team = new VaroTeam(name, id);

        teams.put(id, team);

        return team;
    }

    public VaroTeam createTeam(){
        int id = generateID();

        VaroTeam team = new VaroTeam(id);

        teams.put(id, team);
        Bukkit.getConsoleSender().sendMessage(MessageUtil.format("Team " + team.getName() +" wurde erstellt!"));

        return team;
    }

    public VaroTeam getTeamByID(int id){
        return teams.get(id);
    }

    public VaroTeam getTeamByName(String name) {
        for (VaroTeam team : teams.values()) {
            if (team.getName().equalsIgnoreCase(name)) return team;
        }
        return null;
    }

    public void removeTeam(int id) {
        teams.remove(id);
    }

    public void addTeam(VaroTeam team) {
        if (team == null) return;
        int id = team.getId();
        if (!teams.containsKey(id)) {
            teams.put(id, team);
        }
    }

    public Map<Integer, VaroTeam> getTeams() {
        return Collections.unmodifiableMap(teams);
    }

    public int getTeamCount() {
        return teams.size();
    }

    public void clear() {
        teams.clear();
    }

    public int generateID(){
        int id = 1;

        while (teams.containsKey(id)) {
            id++;
        }
        return id;
    }

    public VaroTeam getTeamByPlayer(VaroPlayer player){
        for (VaroTeam vt : teams.values()){
            for (VaroPlayer vp : vt.getMembers()){
                if (player.getUuid().equals(vp.getUuid())){
                    return vt;
                }
            }
        }
        return null;
    }

}
