package de.paulwrdn.varo.util;

import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.entity.Player;

public class ActionBarUtil {


    public static void send(Player player, String msg){
        if (player == null || msg == null) return;
        player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(msg));
    }

    public static void sendToAll(String message, Player... players) {
        if (message == null || players == null) return;
        for (Player player : players) {
            send(player, message);
        }
    }
}
