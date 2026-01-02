//package de.paulwrdn.varo.player.stats;
//
//import de.paulwrdn.varo.config.ConfigKey;
//import de.paulwrdn.varo.config.ConfigManager;
//import de.paulwrdn.varo.player.PlayerRole;
//import de.paulwrdn.varo.player.VaroPlayer;
//import org.bukkit.Location;
//
//import java.time.LocalDate;
//
//public class PlayerStats {
//
//    private VaroPlayer owner;
//
//    private PlayerRole playerRole;
//    private Location lastLocation;
//
//    private int sessions;
//    private int sessionsPlayed;
//    private int sessionsTime;
//    private int onlineTime;
//    private int kills;
//    private LocalDate sessionsDate;
//    private int sessionTimeLeft;
//
//    public PlayerStats(VaroPlayer varoPlayer) {
//        this.owner = varoPlayer;
//        loadDefaults();
//    }
//
//    public void addKill() {
//        this.kills++;
//    }
//
//    public void addSessionsPlayed() {
//        this.sessionsPlayed++;
//    }
//
//    public void loadDefaults() {
//        this.kills = 0;
//        this.sessions = ConfigManager.getInt(ConfigKey.SESSIONS_DAY);
//        this.sessionsPlayed = 0;
//        this.sessionsDate = LocalDate.now();
//        this.playerRole = PlayerRole.PLAYER;
//
//        this.sessionTimeLeft = ConfigManager.getInt(ConfigKey.SESSION_TIME) * 60;
//
//        removeTeam();
//    }
//
//    public String[] getStats() {
//        return new String[] {
//                "Stats von: " + owner.getName(),
//                "Kills: " + kills,
//                "Sessions: " + sessions,
//                "SessionsPlayer" + sessionsPlayed,
//                "Role: " + playerRole.name()
//        };
//    }
//
//    public void removeTeam() {
//        if (this.owner.getTeam() !=null ) {
//            this.owner.getTeam().removeMember(owner);
//        }
//    }
//
//    private void resetSessionsPerDay() {
//        LocalDate today = LocalDate.now();
//
//        if (!today.equals(sessionsDate)) {
//            this.sessionsPlayed = 0;
//            this.sessionsDate = today;
//        }
//
//    }
//
//    public boolean canStartSession() {
//        resetSessionsPerDay();
//        return sessionsPlayed < sessions;
//    }
//
//    public void startSession() {
//        resetSessionsPerDay();
//        sessionsPlayed ++;
//    }
//
//    public void endSession() {
//
//    }
//
//    public VaroPlayer getOwner() {
//        return owner;
//    }
//
//    public void setSessionsPlayed(int sessionsPlayed) {
//        this.sessionsPlayed = sessionsPlayed;
//    }
//
//    public PlayerRole getPlayerRole() {
//        return playerRole;
//    }
//
//    public Location getLastLocation() {
//        return lastLocation;
//    }
//
//    public int getSessions() {
//        return sessions;
//    }
//
//    public int getSessionsPlayed() {
//        resetSessionsPerDay();
//        return sessionsPlayed;
//    }
//
//    public int getSessionsTime() {
//        return sessionsTime;
//    }
//
//    public int getOnlineTime() {
//        return onlineTime;
//    }
//
//    public int getKills() {
//        return kills;
//    }
//
//    public void setKills(int kills) {
//        this.kills = kills;
//    }
//
//    public void setPlayerRole(PlayerRole playerRole) {
//        this.playerRole = playerRole;
//        this.owner.applyRoleEffects();
//
//    }
//
//
//}
