package de.paulwrdn.varo.game;

import de.paulwrdn.varo.Main;

public class VaroGameHandler {

    public VaroGameHandler() {

        if (Main.getVaroGame() == null)
            new VaroGame().init();
    }
}
