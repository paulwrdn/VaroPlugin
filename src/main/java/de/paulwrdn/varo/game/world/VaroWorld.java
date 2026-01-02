package de.paulwrdn.varo.game.world;

import de.paulwrdn.varo.game.world.border.DefaultBorder;
import org.bukkit.GameRule;
import org.bukkit.World;

public class VaroWorld {

    private World world;
    private DefaultBorder border;

    public VaroWorld(World world){

        if (world == null) throw new IllegalArgumentException("World darf nicht null sein!");

        this.world = world;

        world.setGameRule(GameRule.ANNOUNCE_ADVANCEMENTS, false);
        world.setTime(1200);
        world.setGameRule(GameRule.DO_DAYLIGHT_CYCLE, false);
        world.setGameRule(GameRule.DO_MOB_SPAWNING, false);
        world.setGameRule(GameRule.DO_WEATHER_CYCLE, false);

        this.border = new DefaultBorder(world);

    }

    @Override
    public String toString() {
        return "VaroWorld{" + "world=" + world.getName() + ", border=" + border + '}';
    }


    public World getWorld() {
        return world;
    }

    public DefaultBorder getBorder() {
        return border;
    }
}
