package de.paulwrdn.varo.game.start;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.config.ConfigKey;
import de.paulwrdn.varo.config.ConfigManager;
import de.paulwrdn.varo.timer.VaroTimer;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;

public class ProtectionTime extends VaroTimer {

    public ProtectionTime() {
        super(ConfigManager.getInt(ConfigKey.PROTECTION_TIME));
    }

    @Override
    public void start() {
        super.start();
    }

    @Override
    public void stop() {
        super.stop();
    }

    @Override
    public void tick(int secondsLeft) {
        if (secondsLeft <= 10 || secondsLeft == 30 || secondsLeft % 60 == 0) {
            Bukkit.broadcastMessage(MessageUtil.format("§7Die Protection Time endet in " + secondsLeft + " §7Sekunden!"));
        }
    }

    @Override
    public void onEnd() {
        Bukkit.broadcastMessage(MessageUtil.format("Die Protection Time ist vorbei!"));
        if (Main.getVaroGame() != null) Main.getVaroGame().setProtection(null);
    }
}
