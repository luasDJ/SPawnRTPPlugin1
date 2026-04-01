package com.example.spawnplugin.commands;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import com.example.spawnplugin.SpawnPlugin;
import java.util.Random;

public class RtpCommand implements CommandExecutor {

    private final SpawnPlugin plugin;
    private final Random random = new Random();

    public RtpCommand(SpawnPlugin plugin) {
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

        // Generar coordenadas aleatorias entre -5000 y 5000
        int randomX = random.nextInt(10001) - 5000;
        int randomZ = random.nextInt(10001) - 5000;
        int randomY = 64;

        Location randomLocation = new Location(world, randomX, randomY, randomZ);
        randomLocation.setY(world.getHighestBlockYAt(randomX, randomZ) + 1);

        player.teleport(randomLocation);
        player.sendMessage("§aTeletransportado a coordenadas aleatorias: §bX: " + randomX + " Y: " + (int)randomLocation.getY() + " Z: " + randomZ);

        return true;
    }
}
