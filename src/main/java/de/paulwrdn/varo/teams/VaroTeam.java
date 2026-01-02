package de.paulwrdn.varo.teams;

import de.paulwrdn.varo.config.ConfigKey;
import de.paulwrdn.varo.config.ConfigManager;
import de.paulwrdn.varo.player.VaroPlayer;

import java.util.ArrayList;
import java.util.List;

public class VaroTeam {
    private int id;
    private String name;
    private int teamSize;
    private final List<VaroPlayer> members;
    private int teamkills;

    public VaroTeam(String name, int id) {
        this.name = name;
        this.teamSize = ConfigManager.getInt(ConfigKey.TEAM_SIZE);
        this.members = new ArrayList<>();
        this.id = id;
        this.teamkills = 0;
    }

    public VaroTeam(int id) {
        this.name = "#" + id;
        this.teamSize = ConfigManager.getInt(ConfigKey.TEAM_SIZE);
        this.members = new ArrayList<>();
        this.id = id;
        this.teamkills = 0;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public List<VaroPlayer> getMembers() {
        return new ArrayList<>(members);
    }

    public void addMember(VaroPlayer player){

        if (members.size() >= teamSize) return;

        members.add(player);
        player.setTeam(this);
    }

    public void removeMember(VaroPlayer player){
        members.remove(player);
        player.setTeam(null);
    }

    public List<VaroPlayer> getAliveMember() {
        return members.stream()
                .filter(VaroPlayer::isAlive)
                .toList();
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }

    public int getTeamkills() {
        teamkills = generateTeamKills();
        return teamkills;
    }

    public void setTeamkills(int teamkills) {
        this.teamkills = teamkills;
    }

    public int generateTeamKills(){
        teamkills = members.stream().mapToInt(VaroPlayer::getKills).sum();
        return teamkills;
    }
}
