package de.paulwrdn.varo.scoreboard;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.player.PlayerRole;
import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.player.VaroPlayerHandler;
import de.paulwrdn.varo.scoreboard.nametag.NameTagScoreBoard;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class VaroScoreboard extends ScoreboardBuilder{

    VaroPlayerHandler playerHandler = Main.getInstance().getPlayerHandler();
    VaroPlayer varoPlayer;
    Player player;


    public VaroScoreboard(Player player) {

        super(player, ChatColor.RED + "FAZIX ODV");
        this.player = player;

        if (playerHandler.getPlayer(player.getUniqueId()) != null){
            varoPlayer = playerHandler.getPlayer(player.getUniqueId());
        }

        if (varoPlayer == null) return;


        createScoreboard();

        NameTagScoreBoard.setNametag(
                player,
                ChatColor.RED + getNametagTeamName() + ChatColor.GRAY,
                ""
        );
    }


    @Override
    public void createScoreboard() {
        setScore(ChatColor.DARK_BLUE.toString(), 14);
        setScore(ChatColor.GRAY + "Team: ", 13);
        setScore(ChatColor.GOLD + getTeamname(), 12);
        setScore(ChatColor.DARK_AQUA.toString(), 11);
        setScore(ChatColor.GRAY + "Kills: ", 10);
        setScore(getKills(), 9);
        setScore(ChatColor.WHITE.toString(), 8);
        setScore(ChatColor.GRAY + "Scenarios: ", 7);
        setScore(ChatColor.YELLOW + "/sc", 6);
        setScore(ChatColor.BLUE.toString(), 5);
        setScore(ChatColor.GRAY + "Verbleibende Spieler: ", 4);
        setScore(ChatColor.AQUA.toString() + getPlayerCount(), 3);
        setScore(ChatColor.BLACK.toString(), 2);
        setScore(ChatColor.RED + "Fazix.net ", 1);
    }

    @Override
    public void update() {

        if (varoPlayer == null) return;

        removeScore(ChatColor.GOLD + getTeamname());
        setScore(ChatColor.GOLD + getTeamname(), 12);

        removeScore(getKills());
        setScore(getKills(), 9);


        for (int i = 1; i <= 100; i++) {
            removeScore(ChatColor.AQUA + String.valueOf(i));
        }
        setScore(ChatColor.AQUA.toString() + getPlayerCount(), 3);

        NameTagScoreBoard.setNametag(
                getPlayer(),
                ChatColor.RED + getNametagTeamName() + ChatColor.GRAY,
                ""
        );
    }

    public static void init(){
        Bukkit.getScheduler().runTaskTimer(Main.getInstance(), () -> {
            for (Player p : Bukkit.getOnlinePlayers()) {
                new VaroScoreboard(p).update();
            }
        }, 20L, 20L);
    }

    public String getTeamname(){

        if (varoPlayer.getPlayerRole() == PlayerRole.HOSTER){
            return ChatColor.DARK_RED + "HOSTER";
        } else if (varoPlayer.getPlayerRole() == PlayerRole.SPECTATOR){
            return ChatColor.BLUE + "SPECTATOR";
        }else {
            if (varoPlayer.getTeam() == null){
                return "-";
            } else {
                return "" + varoPlayer.getTeam().getName();
            }
        }
    }

    public String getKills(){
        if (varoPlayer.getTeam() != null){
            return ChatColor.GREEN.toString() + varoPlayer.getKills() + ChatColor.GRAY + " (" + ChatColor.GREEN + varoPlayer.getTeam().getTeamkills() + ChatColor.GRAY +  ")";
        } else {
            return ChatColor.GREEN.toString() + varoPlayer.getKills() + ChatColor.GRAY + " (" + ChatColor.GREEN + "-" + ChatColor.GRAY + ")";
        }
    }

    public int getPlayerCount(){
        return Main.getInstance().getPlayerHandler().getAlivePlayersInGame().size();
    }

    public Player getPlayer(){
        return player;
    }

    public String getNametagTeamName(){

        if (varoPlayer.getPlayerRole() == PlayerRole.HOSTER){
            return ChatColor.DARK_RED + "HOSTER" + ChatColor.GRAY + " | ";
        } else if (varoPlayer.getPlayerRole() == PlayerRole.SPECTATOR){
            return ChatColor.BLUE + "SPEC" + ChatColor.GRAY + " | ";
        }else {
            if (varoPlayer.getTeam() == null){
                return "";
            } else {
                return varoPlayer.getTeam().getName() + ChatColor.GRAY + " | ";
            }
        }

    }
}
