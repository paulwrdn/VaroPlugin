package de.paulwrdn.varo.game.finale;

import de.paulwrdn.varo.timer.FinaleTimer;

public class VaroFinale {
    private FinaleTimer finaleTimer;

    public void start() {
        if (finaleTimer != null) finaleTimer.start();
    }

    public FinaleTimer getFinaleTimer() {
        return finaleTimer;
    }

    public void setFinaleTimer(FinaleTimer finaleTimer) {
        this.finaleTimer = finaleTimer;
    }

    public boolean isRunning() {
        return finaleTimer != null && finaleTimer.isRunning();
    }
}
