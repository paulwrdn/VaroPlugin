package de.paulwrdn.varo.game.world.border;

import org.bukkit.Location;

public interface VaroBorder {

    double getSize();

    void setSize(double size, long time);

    Location getCenter();

    void setCenter(Location location);

    double getPlayerDistance(Location location);

    boolean isOutside(Location location);

}
