package de.paulwrdn.varo.listener.inventory;

import de.paulwrdn.varo.config.ConfigKey;
import de.paulwrdn.varo.config.ConfigManager;
import de.paulwrdn.varo.inventorys.admin.hostInv.GameSettingsInventory;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.inventory.ItemStack;

import java.util.*;

public class GameSettingsInventoryListener implements Listener {

    private final Set<UUID> waitingForInput = new HashSet<>();
    private final Map<UUID, ConfigKey> choiceMap = new HashMap<>();

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        Player player = (Player) event.getWhoClicked();

        if (!event.getView().getTitle().equals(GameSettingsInventory.getName())) return;

        event.setCancelled(true);

        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || !clicked.hasItemMeta()) return;

        player.closeInventory();

        ConfigKey choice = null;

        if (clicked.isSimilar(GameSettingsInventory.getStartTime()))      choice = ConfigKey.START_TIME;
        if (clicked.isSimilar(GameSettingsInventory.getProtTime()))       choice = ConfigKey.PROTECTION_TIME;
        if (clicked.isSimilar(GameSettingsInventory.getFinaleTime()))     choice = ConfigKey.FINALE_TIME;
        if (clicked.isSimilar(GameSettingsInventory.getTeamSize()))       choice = ConfigKey.TEAM_SIZE;
        if (clicked.isSimilar(GameSettingsInventory.getAutoSort()))       choice = ConfigKey.AUTO_SORT;
        if (clicked.isSimilar(GameSettingsInventory.getFriendlyFire()))   choice = ConfigKey.FRIENDLY_FIRE;

        if (choice == null) return;

        waitingForInput.add(player.getUniqueId());
        choiceMap.put(player.getUniqueId(), choice);

        player.sendMessage(MessageUtil.format("Bitte gib einen neuen Wert ein:"));
    }

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();

        if (!waitingForInput.contains(uuid)) return;

        event.setCancelled(true);

        String input = event.getMessage();
        ConfigKey choice = choiceMap.get(uuid);

        if (choice == null) return;

        try {

            if (choice == ConfigKey.START_TIME || choice == ConfigKey.PROTECTION_TIME || choice == ConfigKey.FINALE_TIME) {

                int value = Integer.parseInt(input);

                if (value < 1 || value > 999999) {
                    player.sendMessage(MessageUtil.format("Bitte gib eine gültige Zahl (1–999999) ein."));
                    return;
                }

                ConfigManager.set(choice, input);
            }

            else if (choice == ConfigKey.TEAM_SIZE) {

                int size = Integer.parseInt(input);
                if (size < 1 || size > 4) {
                    player.sendMessage(MessageUtil.format("Bitte wähle eine Zahl zwischen 1 und 4."));
                    return;
                }

                ConfigManager.set(choice, input);
            }

            else if (choice == ConfigKey.FRIENDLY_FIRE || choice == ConfigKey.AUTO_SORT) {

                input = input.trim().toLowerCase();

                if (!input.equals("true") && !input.equals("false")) {
                    player.sendMessage(MessageUtil.format("Bitte wähle eine der Optionen: true/false"));
                    return;
                }

                boolean booleanValue = Boolean.parseBoolean(input);

                ConfigManager.set(choice, booleanValue);
            }

            player.sendMessage(MessageUtil.format("Einstellung gespeichert!"));

        } catch (NumberFormatException e) {
            player.sendMessage(MessageUtil.format("Bitte gib eine Zahl ein!"));
            return;
        }

        waitingForInput.remove(uuid);
        choiceMap.remove(uuid);
    }
}
