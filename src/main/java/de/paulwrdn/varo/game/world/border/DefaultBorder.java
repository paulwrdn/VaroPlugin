package de.paulwrdn.varo.game.world.border;

import org.bukkit.Location;
import org.bukkit.World;

public class DefaultBorder implements VaroBorder{

    private final World world;

    public DefaultBorder (World world) {
        this.world = world;
    }


    @Override
    public double getSize() {
        return this.world.getWorldBorder().getSize();
    }

    @Override
    public void setSize(double size, long time) {
        this.world.getWorldBorder().setSize(size, time);
    }

    @Override
    public Location getCenter() {
        return this.world.getWorldBorder().getCenter();
    }

    @Override
    public void setCenter(Location location) {
        this.world.getWorldBorder().setCenter(location);
    }

    @Override
    public double getPlayerDistance(Location location) {

        Location center = world.getWorldBorder().getCenter();
        double size = getSize() / 2;

        double x = Math.abs(location.getX() - center.getX()) - size;
        double z = Math.abs(location.getZ() - center.getZ()) - size;

        if (x <= 0 || z <= 0){
            return Math.abs(Math.max(x, z));
        }

        return Math.sqrt(x * x + z * z);
    }

    @Override
    public boolean isOutside(Location location) {

        Location center = world.getWorldBorder().getCenter();
        double size = getSize() / 2;

        double x = Math.abs(location.getX() - center.getX()) - size;
        double z = Math.abs(location.getZ() - center.getZ()) - size;

        return x > 0 || z > 0;
    }
}
