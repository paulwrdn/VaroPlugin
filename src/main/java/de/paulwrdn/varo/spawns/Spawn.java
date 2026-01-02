package de.paulwrdn.varo.spawns;

import de.paulwrdn.varo.player.VaroPlayer;
import org.bukkit.Location;
import org.bukkit.Material;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Spawn {

    private static List<Spawn> spawns = new ArrayList<>();

    private Location location;

    private int number;

    private VaroPlayer player;

    public Spawn() {
        spawns.add(this);
    }

    public Spawn(VaroPlayer player, int number, Location location) {
        if (number == -1) {
            number = generateId();
        } else {
            Spawn spawn = getSpawn(number);
            if (spawn != null)
                spawn.remove();
        }

        this.number = number;
        this.location = location;
        this.player = player;


        spawns.add(this);
    }

    public Spawn(VaroPlayer player, Location location) {
        this(player, -1, location);
    }

    public Spawn(Location location) {
        this(null, location);
    }

    public Spawn(int number, Location location) {
        this(null, number, location);
    }

    public void remove(){
        spawns.remove(this);
    }

    private int generateId() {
        int i = spawns.size() + 1;
        while (getSpawn(i) != null)
            i++;

        return i;
    }

    public void delete() {
        if (location == null) return;

        location.getBlock().setType(Material.GRASS_BLOCK);
        location.clone().add(1, 1, 0).getBlock().setType(Material.AIR);
        location.clone().add(-1, 1, 0).getBlock().setType(Material.AIR);
        location.clone().add(0, 1, 1).getBlock().setType(Material.AIR);
        location.clone().add(0, 1, -1).getBlock().setType(Material.AIR);

        remove();
    }

    public static Spawn getSpawn(int number) {
        for (Spawn spawn : spawns) {
            if (spawn.getNumber() != number)
                continue;

            return spawn;
        }

        return null;
    }

    public static Spawn getSpawn(VaroPlayer player) {
        for (Spawn spawn : spawns) {
            if (spawn.getPlayer() == null || !spawn.getPlayer().equals(player))
                continue;

            return spawn;
        }

        return null;
    }

    public static List<Spawn> getSpawns() {
        return Collections.unmodifiableList(spawns);
    }

    public Location getLocation() {
        return location;
    }

    public int getNumber() {
        return number;
    }

    public VaroPlayer getPlayer() {
        return player;
    }

    public void setPlayer(VaroPlayer player) {
        this.player = player;
    }
}
