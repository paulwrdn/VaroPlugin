package de.paulwrdn.varo.player;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.game.GameState;
import de.paulwrdn.varo.inventorys.HosterInventory;
import de.paulwrdn.varo.inventorys.PlayerLobbyInventory;
import de.paulwrdn.varo.teams.VaroTeam;
import de.paulwrdn.varo.util.MessageUtil;
import de.paulwrdn.varo.util.Vanish;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.UUID;

public class VaroPlayer {

    private final UUID uuid;
    private boolean isAlive;
    private VaroTeam team;
    private final String name;
    private Vanish vanish = new Vanish();
    //private PlayerStats stats;

    private int kills;
    private PlayerRole playerRole;

    public VaroPlayer(UUID uuid, String name) {
        this.name = name;
        this.uuid = uuid;
        this.isAlive = true;

        //this.stats = new PlayerStats(this);
        //this.stats.loadDefaults();
    }
    public VaroPlayer(UUID uuid) {
        this.uuid = uuid;
        this.isAlive = true;
        this.name = Bukkit.getOfflinePlayer(uuid).getName();

        //this.stats = new PlayerStats(this);
        //this.stats.loadDefaults();
    }

    public void delete(){
        if (team != null){
            team.removeMember(this);
        }
    }

    public void cleanUpPlayer(){
        Player player = Bukkit.getPlayer(getUuid());
        if (player == null) return;

        player.setHealth(player.getMaxHealth());
        player.setFoodLevel(20);
        player.setLevel(0);
        player.setExp(0);
        player.getInventory().setArmorContents(null);
        player.getInventory().clear();

        for (PotionEffect pe : player.getActivePotionEffects()){
            player.getActivePotionEffects().remove(pe);
        }
    }

    public UUID getUuid() {
        return uuid;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void setAlive(boolean alive) {
        isAlive = alive;
    }

    public VaroTeam getTeam() {
        return team;
    }

    public void setTeam(VaroTeam team) {
        this.team = team;
    }

    public String getName() {
        return name;
    }


    public String getTabListName(){
        if (this.getPlayerRole() == PlayerRole.HOSTER){
            return ChatColor.DARK_RED + "HOSTER" + ChatColor.GRAY + " | " + ChatColor.GRAY + this.getName();
        } else if (this.getPlayerRole() == PlayerRole.SPECTATOR){
            return ChatColor.BLUE + "SPEC" + ChatColor.GRAY + " | " + ChatColor.GRAY + this.getName();
        }else {
            if (this.getTeam() == null){
                return ChatColor.GRAY + this.getName();
            } else {
                return ChatColor.RED + this.getTeam().getName() + ChatColor.GRAY + " | " + ChatColor.GRAY + this.getName();
            }
        }
    }

    public void applyRoleEffects() {
        Player player = getBukkitPlayer();
        if (player == null) return;

        Vanish vanish = new Vanish();
        boolean isVanished = Vanish.getVanished().contains(player);

        switch(getPlayerRole()){
            case HOSTER:
                player.setGameMode(GameMode.ADVENTURE);
                player.setAllowFlight(true);
                player.setFlying(true);
                player.sendMessage(MessageUtil.format("Du bist jetzt ein Hoster!"));
                player.getInventory().clear();
                player.addPotionEffect(new PotionEffect(PotionEffectType.SATURATION, Integer.MAX_VALUE, 1));
                vanish.setVanishForPlayer(player, true); // Hoster immer gevanisht
                new HosterInventory().setPlayerInventory(player);
                break;

            case SPECTATOR:
                player.setGameMode(GameMode.SPECTATOR);
                player.addPotionEffect(new PotionEffect(PotionEffectType.SATURATION, Integer.MAX_VALUE, 1));
                player.sendMessage(MessageUtil.format("Du bist jetzt ein Spectator!"));
                if (isVanished) {
                    vanish.setVanishForPlayer(player, true);
                }
                break;

            case PLAYER:
                if (Main.getVaroGame().getGamestate() == GameState.LOBBY){
                    player.setGameMode(GameMode.ADVENTURE);
                    if (Main.getVaroGame().getProtectTime() == null){
                        new PlayerLobbyInventory().setPlayerInventory(player);
                    }
                } else {
                    player.setGameMode(GameMode.SURVIVAL);
                }

                if (isVanished) {
                    vanish.setVanishForPlayer(player, false);
                }
                player.setAllowFlight(false);
                player.setFlying(false);
                break;
        }
    }


    public Player getBukkitPlayer() {
        return Bukkit.getPlayer(this.uuid);
    }

    //public PlayerStats getStats() {
        //return stats;
    //}

    public Vanish getVanish() {
        return vanish;
    }

    public int getKills() {
        return kills;
    }

    public PlayerRole getPlayerRole() {
        return playerRole;
    }

    public void setKills(int kills) {
        this.kills = kills;
    }

    public void setPlayerRole(PlayerRole playerRole) {
        this.playerRole = playerRole;
    }

    public void addKill() {
        kills++;
    }
}
