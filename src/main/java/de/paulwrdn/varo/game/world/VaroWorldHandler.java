package de.paulwrdn.varo.game.world;

import org.bukkit.Bukkit;
import org.bukkit.World;

import java.util.ArrayList;
import java.util.List;

public class VaroWorldHandler {

    private final VaroWorld gameworld;
    private final List<VaroWorld> worlds = new ArrayList<>();

    public VaroWorldHandler(){
        World world = Bukkit.getWorld("world");

        if (world == null) {
            throw new IllegalStateException("Die Welt 'world' existiert nicht oder ist nicht geladen!");
        }

        this.gameworld = new VaroWorld(world);

        this.worlds.add(gameworld);
    }

    public void addWorld(World world) {
        VaroWorld vworld = new VaroWorld(world);
        this.worlds.add(vworld);

    }

    public double getBorderSize() {
        return this.gameworld.getBorder().getSize();
    }

    public void setBorderSize(double size, long time, World world) {
        VaroWorld vworld = getVaroWorld(world);

        if (vworld == null) return;

        vworld.getBorder().setSize(size, time);
    }


    public VaroWorld getVaroWorld(World world) {
        for (VaroWorld vworld : worlds){
            if (vworld.getWorld().equals(world)){
                return vworld;
            }
        }
           return null;
    }

    public VaroWorld getGameworld() {
        return gameworld;
    }

    @Override
    public String toString() {
        return "VaroWorldHandler{" + "gameworld=" + gameworld.getWorld().getName() +
                ", worlds=" + worlds.stream().map(w -> w.getWorld().getName()).toList() + '}';
    }
}
