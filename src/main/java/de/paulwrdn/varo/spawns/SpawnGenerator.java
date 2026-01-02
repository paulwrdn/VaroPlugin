package de.paulwrdn.varo.spawns;


import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.teams.VaroTeam;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;

public class SpawnGenerator {
    private final Material blockMaterial, sideBlockMaterial;

    private SpawnGenerator(Material blockMaterial, Material sideBlockMaterial) {
        this.blockMaterial = blockMaterial;
        this.sideBlockMaterial = sideBlockMaterial;
    }

    public SpawnGenerator(Location location, int radius, int amount, Material blockMaterial, Material sideBlockId) {
        this(blockMaterial, sideBlockId);

        int i = 0;
        for (Location loc : generateSpawns(location, radius, amount)) {
            i++;
            Location newLoc = loc.clone();

            new Spawn(i, setSpawnAt(newLoc));
        }
    }

    public SpawnGenerator(Location location, int radius, boolean withTeams, Material blockMaterial, Material sideBlockMaterial) {
        this(blockMaterial, sideBlockMaterial);

        Location[] locations = generateSpawns(location, radius, Main.getInstance().getPlayerHandler().getAliveMember().size());
        int i = 0;

        if (withTeams) {
            for (VaroTeam team : Main.getInstance().getTeamHandler().getTeams().values()) {
                for (VaroPlayer player : team.getMembers()) {
                    if (!player.isAlive() || i >= locations.length)
                        continue;

                    new Spawn(player, this.setSpawnAt(locations[i]));
                    i++;
                }
            }
        }

        for (VaroPlayer player : Main.getInstance().getPlayerHandler().getAliveMember()) {
            if (Spawn.getSpawn(player) != null || i >= locations.length)
                continue;

            new Spawn(player, this.setSpawnAt(locations[i]));
            i++;
        }
    }



    public Location[] generateSpawns(Location middle, double radius, int amount){
        double alpha = (2.0 * Math.PI) / amount;

        Location[] locations = new Location[amount];
        for (int i = 0; i < amount; i++) {
            double beta = alpha * i;

            double x = radius * Math.cos(beta);
            double z = radius * Math.sin(beta);

            int y = middle.getWorld().getHighestBlockYAt((int) (middle.getX() + x), (int) (middle.getZ() + z)) + 1;
            locations[i] = new Location(middle.getWorld(), middle.getX() + x, y, middle.getZ() + z);
        }

        return locations;

    }


    private Location setSpawnAt(Location location) {
        Location location0 = location;

        Bukkit.getScheduler().scheduleSyncDelayedTask(Main.getInstance(), () -> {
            location0.getBlock().setType(Material.AIR);
            location0.clone().add(0, -1, 0).getBlock().setType(Material.AIR);

            location0.clone().add(1, 0, 0).getBlock().setType(blockMaterial);
            location0.clone().add(0, 0, 1).getBlock().setType(blockMaterial);
            location0.clone().add(-1, 0, 0).getBlock().setType(blockMaterial);
            location0.clone().add(0, 0, -1).getBlock().setType(blockMaterial);

            location0.clone().add(0, -2, 0).getBlock().setType(sideBlockMaterial);
            location0.clone().add(1, -1, 0).getBlock().setType(sideBlockMaterial);
            location0.clone().add(0, -1, 1).getBlock().setType(sideBlockMaterial);
            location0.clone().add(-1, -1, 0).getBlock().setType(sideBlockMaterial);
            location0.clone().add(0, -1, -1).getBlock().setType(sideBlockMaterial);



        }, 1);

        return location0.getBlock().getLocation().add(0.5, -1, 0.5);
    }
}
