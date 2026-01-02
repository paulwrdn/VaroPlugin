package de.paulwrdn.varo.discord;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.config.ConfigKey;
import de.paulwrdn.varo.config.ConfigManager;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.OnlineStatus;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.requests.GatewayIntent;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

public class VaroDiscordBot {

    private static JDA jda;

    public void connect() {
        Main.getInstance().getLogger().log(Level.INFO, "Activating discord bot...");

        JDABuilder builder = JDABuilder.create(ConfigManager.getString(ConfigKey.BOT_TOKEN), Arrays.asList(GatewayIntent.values()));
        builder.setActivity(Activity.customStatus(ConfigManager.getString(ConfigKey.CUSTOM_STATUS)));
        builder.setAutoReconnect(true);
        builder.setStatus(OnlineStatus.ONLINE);

        try{
            jda = builder.build();
            Main.getInstance().getLogger().log(Level.INFO, "Waiting for the bot to be ready...");
            jda.awaitReady();
        } catch (Throwable t) {
            t.printStackTrace();
            Main.getInstance().getLogger().log(Level.SEVERE, "Couldn't connect to Discord");
            return;
        }

        Main.getInstance().getLogger().log(Level.INFO, "DiscordBot enabled successfully!");


    }

    public void disconnect(long duration, TimeUnit timeUnit) {

        try {
            jda.shutdown();

            if (duration > 0 && timeUnit != null) {
                jda.awaitShutdown(duration, timeUnit);
            }
        } catch (InterruptedException e) {
            Main.getInstance().getLogger().log(Level.SEVERE, "Discord bot failed during shutdown!");
            try{
                jda.shutdown();
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        }

        jda = null;

    }

    public static JDA getJda() {
        return jda;
    }
}
