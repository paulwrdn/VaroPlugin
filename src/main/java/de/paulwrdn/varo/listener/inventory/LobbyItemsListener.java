package de.paulwrdn.varo.listener.inventory;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.inventorys.HosterInventory;
import de.paulwrdn.varo.inventorys.PlayerLobbyInventory;
import de.paulwrdn.varo.player.PlayerRole;
import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.teams.VaroTeam;
import de.paulwrdn.varo.util.MessageUtil;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class LobbyItemsListener implements Listener {

    private final Set<UUID> waitingForInput = new HashSet<>();

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {

        if (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) return;

        VaroPlayer varoPlayer = Main.getInstance().getPlayerHandler().getPlayer(event.getPlayer().getUniqueId());

        if (event.getItem() != null && event.getItem().isSimilar(PlayerLobbyInventory.getTeamCustomizeItem())){
            event.setCancelled(true);
            if (Main.getInstance().getPlayerHandler().getPlayer(event.getPlayer().getUniqueId()).getTeam() == null){
                event.getPlayer().sendMessage(MessageUtil.format("Du bist in keinem Team!"));
            } else {
                event.getPlayer().sendMessage(MessageUtil.format("§aBitte gib den neuen Teamnamen ein und drücke Enter!"));
                waitingForInput.add(event.getPlayer().getUniqueId());
            }


        }
        else if (event.getItem() != null && event.getItem().isSimilar(PlayerLobbyInventory.getTeamLeaveItem())){
            event.setCancelled(true);
            if (Main.getInstance().getPlayerHandler().getPlayer(event.getPlayer().getUniqueId()).getTeam() == null){
                event.getPlayer().sendMessage(MessageUtil.format("Du bist in keinem Team!"));
            } else {
                event.getPlayer().sendMessage(MessageUtil.format("Du hast das Team " + varoPlayer.getTeam().getName() + " verlassen!"));
                varoPlayer.getTeam().removeMember(varoPlayer);
            }
        }

    }

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();
        VaroPlayer varoPlayer = Main.getInstance().getPlayerHandler().getPlayer(event.getPlayer().getUniqueId());


        if (waitingForInput.contains(player.getUniqueId())) {

            event.setCancelled(true);

            String input = event.getMessage();

            if (input.length() <= 12){
                varoPlayer.getTeam().setName(input);
                player.sendMessage(MessageUtil.format("§aTeamname geändert auf: §e" + input));
            } else{
                player.sendMessage(MessageUtil.format("§cDer Teamname darf maximal 12 Zeichen haben!"));
            }


            waitingForInput.remove(player.getUniqueId());
        }
    }

    @EventHandler
    public void onPlayerEntityInteract(PlayerInteractEntityEvent event){

        if (!(event.getRightClicked() instanceof Player)) return;

        if (event.getPlayer().getItemInHand().isSimilar(PlayerLobbyInventory.getTeamCustomizeItem())) event.setCancelled(true);

        if (event.getPlayer().getItemInHand() != null && event.getPlayer().getItemInHand().isSimilar(PlayerLobbyInventory.getTeamCreateItem())){
            Player player = event.getPlayer();
            Player target = (Player) event.getRightClicked();

            VaroPlayer vp = Main.getInstance().getPlayerHandler().getPlayer(player.getUniqueId());

            if(vp.getPlayerRole() != PlayerRole.PLAYER) return;

            if (vp.getTeam() == null) {

                VaroTeam team = Main.getInstance().getTeamHandler().createTeam();

                team.addMember(vp);
            }

            if (Main.getInstance().getPlayerHandler().getPlayer(target.getUniqueId()).getTeam() != null) {
                player.sendMessage(MessageUtil.format("Dieser Spieler ist bereits in einem Team!"));
                return;
            }


            TextComponent message = new TextComponent(MessageUtil.format(player.getName() + " hat dich in sein Team eingeladen!"));
            message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/team add " + vp.getTeam().getName() + " " + target.getName()));
            message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("Klicke, um dem Team beizutreten").create()));

            target.spigot().sendMessage(message);
        }
    }

    @EventHandler
    public void onPlayerHit(EntityDamageByEntityEvent event){

        if (!(event.getEntity() instanceof Player victim)) return;

        Player attacker = null;

        if (event.getDamager() instanceof Player player) {
            attacker = player;
        }

        if (attacker == null) return;

        if (!attacker.getItemInHand().isSimilar(PlayerLobbyInventory.getTeamCreateItem())) return;

        event.setCancelled(true);

        VaroPlayer vp = Main.getInstance().getPlayerHandler().getPlayer(attacker.getUniqueId());

        if(vp.getPlayerRole() != PlayerRole.PLAYER) return;

        if (vp.getTeam() == null) {

            VaroTeam team = Main.getInstance().getTeamHandler().createTeam();

            team.addMember(vp);
        }

        if (Main.getInstance().getPlayerHandler().getPlayer(victim.getUniqueId()).getTeam() != null) {
            attacker.sendMessage(MessageUtil.format("Dieser Spieler ist bereits in einem Team!"));
            return;
        }

        TextComponent message = new TextComponent(MessageUtil.format(attacker.getName() + " hat dich in sein Team eingeladen!"));
        message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/team add " + vp.getTeam().getName() + " " + victim.getName()));
        message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("Klicke, um dem Team beizutreten").create()));

        victim.spigot().sendMessage(message);

    }
}
