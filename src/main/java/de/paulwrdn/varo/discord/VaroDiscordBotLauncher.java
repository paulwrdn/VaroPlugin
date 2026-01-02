package de.paulwrdn.varo.discord;


import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.config.ConfigKey;
import de.paulwrdn.varo.config.ConfigManager;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

public class VaroDiscordBotLauncher {

    private VaroDiscordBot discordBot;

    public VaroDiscordBotLauncher(){
        startBot();
    }

    public void startBot() {
        if (!ConfigManager.getBoolean(ConfigKey.DISCORDBOT_ENABLED)) return;

        if (ConfigManager.getString(ConfigKey.BOT_TOKEN).equals("ENTER TOKEN HERE")) {
            Main.getInstance().getLogger().log(Level.SEVERE, "Discord Bot is disabled because of missing information in the configuration (DiscordToken or ServerID missing)");
            return;
        }

        try {
            discordBot = new VaroDiscordBot();

        } catch (Exception e) {
            discordBot = null;
            Main.getInstance().getLogger().log(Level.SEVERE, "Discord Bot is disabled because a dependency is missing!");
        }

        try {
            discordBot.connect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void disconnect (long duration, TimeUnit timeUnit) {
        if (discordBot != null) discordBot.disconnect(duration, timeUnit);
    }

    public VaroDiscordBot getDiscordBot() {
        return discordBot;
    }
}
