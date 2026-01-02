package de.paulwrdn.varo.timer;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;

public class StartTimer extends VaroTimer {

    public StartTimer(int seconds) {
        super(seconds);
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
        if (secondsLeft <= 5 || secondsLeft % 10 == 0) {
            Bukkit.broadcastMessage(MessageUtil.format("§7Das Spiel startet in " + secondsLeft + " §7Sekunden!"));
        }
    }

    @Override
    public void onEnd() {
        Main.getVaroGame().start();
    }

    public String getCountdownMin(int sec) {
        int min = sec / 60;
        return (min < 10) ? "0" + min : String.valueOf(min);
    }

    public String getCountdownSec(int sec) {
        sec = sec % 60;
        return (sec < 10) ? "0" + sec : String.valueOf(sec);
    }

    public String getFormattedTime(int totalSeconds) {
        int min = totalSeconds / 60;
        int sec = totalSeconds % 60;
        return String.format("%02d:%02d", min, sec);
    }

}
