package de.paulwrdn.varo.game.world.generator;

import de.paulwrdn.varo.Main;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;

public class PortalGenerator {

    private World world;
    private Location location;

    public PortalGenerator(World world) {
        this.location = world.getSpawnLocation();
        this.world = world;
    }

    public PortalGenerator(Location location){
        this.location = location;
        this.world = Main.getVaroGame().getVaroWorldHandler().getGameworld().getWorld();
    }

    public void generatePortal(){
        Location location = world.getSpawnLocation();

        location.setY(world.getHighestBlockYAt(world.getSpawnLocation()));

        location.getBlock().setType(Material.OBSIDIAN);

        location.clone().add(1, 0, 0).getBlock().setType(Material.OBSIDIAN);
        location.clone().add(2, 0, 0).getBlock().setType(Material.OBSIDIAN);
        location.clone().add(-1, 0, 0).getBlock().setType(Material.OBSIDIAN);
        location.clone().add(-2, 0, 0).getBlock().setType(Material.OBSIDIAN);

        location.clone().add(2, 1, 0).getBlock().setType(Material.OBSIDIAN);
        location.clone().add(2, 2, 0).getBlock().setType(Material.OBSIDIAN);
        location.clone().add(2, 3, 0).getBlock().setType(Material.OBSIDIAN);
        location.clone().add(2, 4, 0).getBlock().setType(Material.OBSIDIAN);
        location.clone().add(2, 5, 0).getBlock().setType(Material.OBSIDIAN);

        location.clone().add(-2, 1, 0).getBlock().setType(Material.OBSIDIAN);
        location.clone().add(-2, 2, 0).getBlock().setType(Material.OBSIDIAN);
        location.clone().add(-2, 3, 0).getBlock().setType(Material.OBSIDIAN);
        location.clone().add(-2, 4, 0).getBlock().setType(Material.OBSIDIAN);
        location.clone().add(-2, 5, 0).getBlock().setType(Material.OBSIDIAN);

        location.clone().add(1, 5, 0).getBlock().setType(Material.OBSIDIAN);
        location.clone().add(2, 5, 0).getBlock().setType(Material.OBSIDIAN);
        location.clone().add(-1, 5, 0).getBlock().setType(Material.OBSIDIAN);
        location.clone().add(-2, 5, 0).getBlock().setType(Material.OBSIDIAN);

        location.clone().add(0, 5, 0).getBlock().setType(Material.OBSIDIAN);

        location.clone().add(0, 1, 0).getBlock().setType(Material.FIRE);

        Location newSpawnLocation = location.clone().add(0, 6, 0);

        world.setSpawnLocation(newSpawnLocation);
    }

}
