package de.paulwrdn.varo.listener.inventory;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.game.GameState;
import de.paulwrdn.varo.game.VaroGame;
import de.paulwrdn.varo.inventorys.admin.hostInv.GameManagerInventory;
import de.paulwrdn.varo.inventorys.admin.hostInv.GameSettingsInventory;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;

public class GameManagerInventoryListener implements Listener {

    @EventHandler
    public void onInteract(InventoryClickEvent event){

        InventoryView view = event.getView();

        if (!view.getTitle().equals(GameManagerInventory.getName())) return;

        event.setCancelled(true);

        ItemStack clicked = event.getCurrentItem();

        if (clicked == null || !clicked.hasItemMeta()) return;

        if (clicked.isSimilar(GameManagerInventory.getStartGameItem())){

            VaroGame game = Main.getVaroGame();

            if (game == null) {
                event.getWhoClicked().sendMessage(MessageUtil.format("Das Spiel konnte nicht gefunden werden!"));
                return;
            }

            if (game.isStarting()) {
                event.getWhoClicked().sendMessage(MessageUtil.format("Das Spiel startet bereits!"));
                return;
            }


            if (game.hasStarted()) {
                event.getWhoClicked().sendMessage(MessageUtil.format("Das Spiel wurde bereits gestartet!"));
                return;
            }

            game.prepareStart();
            event.getWhoClicked().sendMessage(MessageUtil.format("Spiel erfolgreich gestartet!"));
        }
        else if (clicked.isSimilar(GameManagerInventory.getStartFinaleItem())){

            VaroGame game = Main.getVaroGame();

            if (game == null) {
                event.getWhoClicked().sendMessage(MessageUtil.format("Fehler: Kein aktives Spiel gefunden!"));
                return;
            }

            if (game.isStarting()) {
                event.getWhoClicked().sendMessage(MessageUtil.format("Das Spiel startet gerade, Finale kann nicht gestartet werden!"));
                return;
            }

            if (!game.hasStarted()) {
                event.getWhoClicked().sendMessage(MessageUtil.format("Das Spiel wurde noch nicht gestartet!"));
                return;
            }

            if (game.isFinale()) {
                event.getWhoClicked().sendMessage(MessageUtil.format("Das Finale läuft bereits!"));
                return;
            }

            if (game.hasEnded()) {
                event.getWhoClicked().sendMessage(MessageUtil.format("Das Spiel ist bereits vorbei!"));
                return;
            }

            game.startFinale();
            event.getWhoClicked().sendMessage(MessageUtil.format("Das Finale wurde gestartet!"));
        }
        else if (clicked.isSimilar(GameManagerInventory.getSettingsItem())){
            event.getWhoClicked().closeInventory();
            new GameSettingsInventory().open((Player) event.getWhoClicked());
        }
        else if (clicked.isSimilar(GameManagerInventory.getAbort())){
            event.getWhoClicked().closeInventory();

            if (Main.getVaroGame().getGamestate() == GameState.LOBBY){
                Main.getVaroGame().abortStart();
            } else if (Main.getVaroGame().getGamestate() == GameState.STARTED){
                Main.getVaroGame().abortFinale();
            }
        }

    }

}
