package de.paulwrdn.varo.command.varo;

import de.paulwrdn.varo.Main;
import de.paulwrdn.varo.player.VaroPlayer;
import de.paulwrdn.varo.spawns.Spawn;
import de.paulwrdn.varo.spawns.SpawnGenerator;
import de.paulwrdn.varo.util.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class SpawnsCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {
        if (args.length == 0) {
            sender.sendMessage(MessageUtil.format("/spawns <generate/set/player/remove/list>"));
            return true;
        }
        switch (args[0].toLowerCase()) {
            case "generate":
                if (!(sender instanceof Player)) {
                    sender.sendMessage(MessageUtil.format("Du musst ein Spieler sein!"));
                    return true;
                }
                if (!sender.hasPermission("varo.spawns.generate")) {
                    sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
                    return true;
                }
                if (args.length < 3) {
                    sender.sendMessage(MessageUtil.format("/spawns§7 generate <radius>/auto <amount>/player/team"));
                    return true;
                }
                Material material = Material.OAK_SLAB;
                Material sideBlockMaterial = Material.GRASS_BLOCK;
                try {
                    Integer.valueOf(args[1]);
                } catch (Exception e) {
                    try {
                        if (args[1].equalsIgnoreCase("auto") || args[1].equalsIgnoreCase("automatic")) {
                            if (args[2].equalsIgnoreCase("player") || args[2].equalsIgnoreCase("team"))
                                args[1] = String.valueOf((int) (Main.getInstance().getPlayerHandler().getAliveMember().size() * 0.85));
                            else args[1] = String.valueOf((int) (Integer.parseInt(args[2]) * 0.85));
                        }
                    } catch (Exception e1) {
                        sender.sendMessage(MessageUtil.format("Beim Erstellen der Spawns ist ein Fehler aufgetreten! Richtige Werte angegeben?"));
                        e1.printStackTrace();
                        return true;
                    }
                }
                try {
                    if (args.length < 3) {
                        sender.sendMessage(MessageUtil.format("Zu wenige Argumente!"));
                        return true;
                    }

                    if (args[2].equalsIgnoreCase("player") || args[2].equalsIgnoreCase("team"))
                        new SpawnGenerator(((Player) sender).getLocation(), Integer.parseInt(args[1]), args[2].equalsIgnoreCase("team"), material, sideBlockMaterial);
                    else
                        new SpawnGenerator(((Player) sender).getLocation(), Integer.parseInt(args[1]), Integer.parseInt(args[2]), material, sideBlockMaterial);
                } catch (Exception e) {
                    sender.sendMessage(MessageUtil.format("Beim Erstellen der Spawns ist ein Fehler aufgetreten!"));
                    e.printStackTrace();
                    return true;
                }
                sender.sendMessage(MessageUtil.format("§7Die Spawns wurden mit der Anzahl " + args[2] + "§7, dem Radius " + args[1] + "§7, dem Block-Material " + material.toString() + " §7und dem Seitenblock-Material " + sideBlockMaterial.toString() + " §7generiert!"));
                break;

            case "set":
                if (!sender.hasPermission("varo.spawns.set")) {
                    sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
                    return true;
                }
                if (!(sender instanceof Player)) {
                    sender.sendMessage(MessageUtil.format("Not for console!"));
                    return true;
                }
                Player player = (Player) sender;
                if (args.length == 1) {
                    Spawn spawn = new Spawn(player.getLocation());
                    player.sendMessage(MessageUtil.format("Spawn " + spawn.getNumber() + " §7erfolgreich erstellt!"));
                } else if (args.length == 2) {
                    int spawnNumber = -1;
                    try {
                        spawnNumber = Integer.parseInt(args[1]);
                        if (!(spawnNumber > 0)) {
                            player.sendMessage(MessageUtil.format("Spawn Zahl muss positiv sein!"));
                            return true;
                        }
                    } catch (NumberFormatException ignored) {
                    }
                    if (spawnNumber != -1) {
                        Spawn oldSpawn = Spawn.getSpawn(spawnNumber);
                        if (oldSpawn != null) {
                            oldSpawn.delete();
                            sender.sendMessage(MessageUtil.format("Der alte Spawn mit der ID " + spawnNumber + " §7wurde entfernt, damit der neue erstellt werden kann!"));
                        }
                        Spawn spawn = new Spawn(spawnNumber, player.getLocation());
                        sender.sendMessage(MessageUtil.format("Spawn " + spawn.getNumber() + " §7gesetzt!"));
                    } else {

                        Player target = Bukkit.getPlayer(args[1]);
                        if (target == null) {
                            sender.sendMessage(MessageUtil.format("Spieler nicht gefunden!"));
                            return true;
                        }

                        VaroPlayer varoplayer = Main.getInstance().getPlayerHandler().getPlayer(target.getUniqueId());
                        if (varoplayer == null) {
                            sender.sendMessage(MessageUtil.format("Spieler oder Zahl nicht gueltig!"));
                            return true;
                        }

                        Spawn oldSpawn = Spawn.getSpawn(varoplayer);
                        if (oldSpawn != null) {
                            oldSpawn.delete();
                            sender.sendMessage(MessageUtil.format("Der alte Spawn wurde entfernt, damit der neue erstellt werden kann!"));
                        }
                        Spawn spawn = new Spawn(varoplayer, player.getLocation());
                        sender.sendMessage(MessageUtil.format("Spielerspawn " + spawn.getNumber() + " §7fuer den Spieler " + spawn.getPlayer().getName() + " §7gesetzt!"));
                    }
                } else sender.sendMessage(MessageUtil.format("/spawns set [Zahl/Spieler]"));
                break;

            case "player":
                if (!sender.hasPermission("varo.spawns.player")) {
                    sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
                    return true;
                }
                if (args.length < 3) {
                    sender.sendMessage(MessageUtil.format("/spawns§7 player <Zahl/@a> <set/remove> [Spieler]"));
                    return true;
                }
                int spawnNumber2 = -1;
                try {
                    spawnNumber2 = Integer.parseInt(args[1]);
                    if (!(spawnNumber2 > 0)) {
                        sender.sendMessage(MessageUtil.format("Spawn Zahl muss positiv sein!"));
                        return true;
                    }
                } catch (NumberFormatException e) {
                    Spawn spawn = Spawn.getSpawn(spawnNumber2);
                    if (spawn == null && (!args[1].equals("@a") && args[2].equalsIgnoreCase("set"))) {
                        sender.sendMessage(MessageUtil.format("Spawn konnte nicht gefunden werden!"));
                        return true;
                    }
                    if (args[2].equalsIgnoreCase("set")) {
                        if (args.length < 4) {
                            sender.sendMessage(MessageUtil.format("/spawns§7 player <Zahl> set [Spieler]"));
                            return true;
                        }

                        Player target = Bukkit.getPlayer(args[3]);
                        if (target == null) {
                            sender.sendMessage(MessageUtil.format("Spieler nicht gefunden!"));
                            return true;
                        }

                        VaroPlayer varoplayer = Main.getInstance().getPlayerHandler().getPlayer(target.getUniqueId());
                        if (varoplayer == null) {
                            sender.sendMessage(MessageUtil.format("Spieler oder Zahl nicht gueltig!"));
                            return true;
                        }
                        spawn.setPlayer(varoplayer);
                        sender.sendMessage(MessageUtil.format("Spieler von Spawn " + spawn.getNumber() + " §7erfolgreich auf " + spawn.getPlayer().getName() + " §7gesetzt!"));
                    } else if (args[2].equalsIgnoreCase("remove")) {
                        if (args[1].equals("@a")) {

                            // 🔥 FIX 1
                            for (Spawn spaw : new java.util.ArrayList<>(Spawn.getSpawns())) spaw.setPlayer(null);

                            sender.sendMessage(MessageUtil.format("Spieler von allen Spawns entfernt!"));
                            return true;
                        }
                        if (spawn != null) {
                            spawn.setPlayer(null);
                            sender.sendMessage(MessageUtil.format("Spieler von Spawn " + spawn.getNumber() + " §7erfolgreich entfernt!"));
                        }
                    }
                }
                break;

            case "remove":
            case "delete":
                if (!sender.hasPermission("varo.spawns.delete")) {
                    sender.sendMessage(MessageUtil.format("Du hast keine Berechtigung!"));
                    return true;
                }
                if (!(sender instanceof Player)) {
                    sender.sendMessage(MessageUtil.format("Not for console!"));
                    return true;
                }
                if (args.length != 2) {
                    sender.sendMessage(MessageUtil.format("/spawns " + args[0] + " [Zahl/Spieler/@a]"));
                    return true;
                }
                if (args[1].equalsIgnoreCase("@a")) {

                    // 🔥 FIX 2
                    for (Spawn spawn : new java.util.ArrayList<>(Spawn.getSpawns())) spawn.delete();

                    sender.sendMessage(MessageUtil.format("Alle Spawns erfolgreich entfernt!"));
                    return true;
                }
                Player player1 = (Player) sender;
                int spawnnumber = -1;
                try {
                    spawnnumber = Integer.parseInt(args[1]);
                    if (!(spawnnumber > 0)) {
                        player1.sendMessage(MessageUtil.format("Spawn Zahl muss positiv sein!"));
                        return true;
                    }
                } catch (NumberFormatException ignored) {
                }
                Spawn spawn;
                if (spawnnumber != -1) {
                    spawn = Spawn.getSpawn(spawnnumber);
                    if (spawn == null) {
                        sender.sendMessage(MessageUtil.format("Spawn mit der ID" + spawnnumber + " nicht gefunden!"));
                        return true;
                    }
                    spawn.delete();
                    sender.sendMessage(MessageUtil.format("Spawn " + spawn.getNumber() + " §7entfernt!"));
                } else {

                    Player target = Bukkit.getPlayer(args[1]);
                    if (target == null) {
                        sender.sendMessage(MessageUtil.format("Spieler nicht gefunden!"));
                        return true;
                    }

                    VaroPlayer varoplayer = Main.getInstance().getPlayerHandler().getPlayer(target.getUniqueId());
                    if (varoplayer == null) {
                        sender.sendMessage(MessageUtil.format("Spieler oder Zahl nicht gueltig!"));
                        return true;
                    }

                    spawn = Spawn.getSpawn(varoplayer);
                    if (spawn == null) {
                        sender.sendMessage(MessageUtil.format("Spawn von dem Spieler " + varoplayer.getName() + " nicht gefunden!"));
                        return true;
                    }
                    sender.sendMessage(MessageUtil.format("Spawn von " + varoplayer.getName() + " §7entfernt!"));
                }
                spawn.delete();
                break;

            case "list":
                if (Spawn.getSpawns().isEmpty()) {
                    sender.sendMessage(MessageUtil.format("Keine Spawns gefunden!"));
                    return true;
                }
                for (Spawn spawnl : Spawn.getSpawns()) {

                    if (spawnl.getLocation() == null) {
                        sender.sendMessage(MessageUtil.format("Spawn " + spawnl.getNumber() + " hat eine ungültige Location!"));
                        continue;
                    }

                    sender.sendMessage(MessageUtil.format("Spawn: " + spawnl.getNumber()));
                    sender.sendMessage(MessageUtil.format("X: " + spawnl.getLocation().getX() + ", Y: " + spawnl.getLocation().getY() + ", Z: " + spawnl.getLocation().getZ()));
                    sender.sendMessage(MessageUtil.format("Spieler: " + (spawnl.getPlayer() != null ? spawnl.getPlayer().getName() : "Keinen")));
                }
                break;
        }
        return true;
    }
}
