package de.paulwrdn.varo.combatTag;

import de.paulwrdn.varo.config.ConfigKey;
import de.paulwrdn.varo.config.ConfigManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class CombatManager {

    private static final Map<UUID, Long> tagged = new HashMap<>();

    public static void tag(Player player, int seconds) {
        long end = System.currentTimeMillis() + (seconds * 1000L);
        tagged.put(player.getUniqueId(), end);
    }

    public static void tag(Player player) {
        long end = System.currentTimeMillis() + (ConfigManager.getInt(ConfigKey.COMBAT_TIMER) * 1000L);
        tagged.put(player.getUniqueId(), end);
    }

    public static boolean isInCombat(Player player) {
        if (!tagged.containsKey(player.getUniqueId())) return false;

        long end = tagged.get(player.getUniqueId());

        return end <= System.currentTimeMillis();
    }

    public static void untag(UUID uuid) {
        tagged.remove(uuid);
    }

    public static void startCleanUp(JavaPlugin plugin){
        Bukkit.getScheduler().runTask(plugin, () -> {
            long now = System.currentTimeMillis();

            tagged.entrySet().removeIf(entry -> entry.getValue() <= now);
        });
    }

    public static int getSeconds(Player player) {

        if (tagged.containsKey(player.getUniqueId())) {
            long end = tagged.get(player.getUniqueId());

            long now = System.currentTimeMillis();

            if (end > now) {
                return (int) ((end - now) / 1000);
            } else {
                return -1;
            }
        } else {
            return -1;
        }


    }

}
