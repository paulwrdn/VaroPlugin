package de.paulwrdn.varo.player;

import java.util.*;
import java.util.stream.Collectors;

public class VaroPlayerHandler {

    private Set<VaroPlayer> dead;
    private Set<VaroPlayer> alive;
    private final Map<UUID, VaroPlayer> players;

    public VaroPlayerHandler() {
        dead = new HashSet<>();
        alive = new HashSet<>();
        players = new HashMap<>();
    }

    public void addDeadMember(VaroPlayer player){
        if (player == null) return;
        player.setAlive(false);
        dead.add(player);
        alive.remove(player);
    }

    public void addAliveMember(VaroPlayer player){
        if (player == null) return;
        player.setAlive(true);
        alive.add(player);
        dead.remove(player);
    }

    public Set<VaroPlayer> getDeadMember() {
        return new HashSet<>(dead);
    }

    public List<VaroPlayer> getAliveMember() {
        return new ArrayList<>(
                players.values()
                        .stream()
                        .filter(VaroPlayer::isAlive)
                        .toList()
        );
    }

    public Map<UUID, VaroPlayer> getPlayers() {
        return players;
    }

    public void addPlayer(UUID uuid, VaroPlayer player){
        if (!players.containsKey(uuid)) {
            players.put(uuid, player);
            addAliveMember(player);
        }
    }

    public boolean exists(UUID uuid) {
        return players.containsKey(uuid);
    }

    public VaroPlayer getPlayer(UUID uuid){
        return players.get(uuid);
    }

    public List<VaroPlayer> getAlivePlayersInGame() {
        return getAliveMember().stream()
                .filter(vp -> vp.getPlayerRole() == PlayerRole.PLAYER)
                .collect(Collectors.toList());
    }
    public List<VaroPlayer> getDeadPlayersInGame() {
        return getDeadMember().stream()
                .filter(vp -> vp.getPlayerRole() == PlayerRole.PLAYER)
                .collect(Collectors.toList());
    }


}
