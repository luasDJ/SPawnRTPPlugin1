package com.example.spawnplugin.commands;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import com.example.spawnplugin.SpawnPlugin;

public class SpawnCommand implements CommandExecutor {

    private final SpawnPlugin plugin;

    public SpawnCommand(SpawnPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Solo los jugadores pueden usar este comando!");
            return true;
        }

        Player player = (Player) sender;
        World world = Bukkit.getWorld("world");

        if (world == null) {
            player.sendMessage("§cError: No se encontró el mundo 'world'");
            return true;
        }

        Location spawnLocation = new Location(world, -3.581, 67.0625, 56.516);
        player.teleport(spawnLocation);
        player.sendMessage("§aTeletransportado al spawn!");

        return true;
    }
}
