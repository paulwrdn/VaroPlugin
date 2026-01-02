package de.paulwrdn.varo.data;

import de.paulwrdn.varo.teams.VaroTeam;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class TeamData {

    private final File file;
    private final YamlConfiguration config;

    public TeamData(File file) {
        this.file = file;
        this.config = YamlConfiguration.loadConfiguration(file);
    }

    public void save(VaroTeam team){
        String path ="teams." + team.getId();

        config.set(path + ".name", team.getName());
        config.set(path + ".size", team.getTeamSize());
        config.set(path + ".kills", team.getTeamkills());

        List<String> members = team.getMembers().stream().map(vp -> vp.getUuid().toString()).collect(Collectors.toList());

        config.set(path + ".members", members);

        saveFile();
    }

    public VaroTeam load(int id){
        String path = "teams." + id;

        if (!config.contains(path)) return null;

        VaroTeam team = new VaroTeam(config.getString(path + ".name"), id);

        team.setTeamSize(config.getInt(path + ".size"));
        team.setTeamkills(config.getInt(path + ".kills"));

        return team;
    }

    public void saveFile(){
        try {
            config.save(file);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Integer> getAllTeamIds() {
        if (!config.contains("teams")) return List.of();
        return config.getConfigurationSection("teams").getKeys(false).stream()
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    public List<UUID> getMembers(int teamId) {
        String path = "teams." + teamId + ".members";
        if (!config.contains(path)) return List.of();
        return config.getStringList(path).stream()
                .map(UUID::fromString)
                .collect(Collectors.toList());
    }
}
