package de.paulwrdn.varo.timer;

import de.paulwrdn.varo.Main;
import org.bukkit.Bukkit;

public abstract class VaroTimer{

    protected int seconds;
    private int taskid;
    private boolean running;

    public VaroTimer(int seconds) {
        this.seconds = seconds;
        this.running = false;
    }

    public void start(){
        if (running) return;
        running = true;

        taskid = Bukkit.getScheduler().scheduleSyncRepeatingTask(Main.getInstance(), new Runnable() {
            @Override
            public void run() {
                if (seconds <= 0){
                    stop();
                    onEnd();
                    return;
                }
                tick(seconds);
                seconds--;
            }
        }, 20L, 20L);
    }

    public void stop(){
        if (!running) return;
        running = false;

        Bukkit.getScheduler().cancelTask(taskid);
        taskid = -1;
    }

    public void reset() {

        if (running){
            stop();
        }

    }

    public int getSeconds() {
        return seconds;
    }

    public void setSeconds(int seconds) {
        this.seconds = seconds;
    }

    public boolean isRunning() {
        return running;
    }

    public void setRunning(boolean running) {
        this.running = running;
    }

    public abstract void tick(int secondsLeft);

    public abstract void onEnd();


}