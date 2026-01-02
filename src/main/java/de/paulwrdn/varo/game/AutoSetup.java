package de.paulwrdn.varo.game;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.game.world.generator.PortalGenerator;
import de.paulwrdn.varo.spawns.Spawn;
import de.paulwrdn.varo.spawns.SpawnGenerator;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;

public class AutoSetup {

    public void setup(){

        World world = Main.getVaroGame().getVaroWorldHandler().getGameworld().getWorld();

        new PortalGenerator(world);


        if (!Spawn.getSpawns().isEmpty()){
            Bukkit.getConsoleSender().sendMessage(MessageUtil.format("Es existieren bereits Spawns "));
            return;
        }


        Material material = Material.OAK_SLAB;
        Material sideBlockMaterial = Material.GRASS_BLOCK;

        int playercount = Main.getInstance().getPlayerHandler().getAliveMember().size();

        double radius = Main.getInstance().getPlayerHandler().getAliveMember().size() * 0.85;

        Location center = world.getSpawnLocation();

        new SpawnGenerator(center, (int) radius, playercount, material, sideBlockMaterial);
    }

}
