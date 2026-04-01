package com.example.spawnplugin.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import com.example.spawnplugin.SpawnPlugin;

public class OreAlertCommand implements CommandExecutor {

    private final SpawnPlugin plugin;

    public OreAlertCommand(SpawnPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cSolo los jugadores pueden usar este comando!");
            return true;
        }

        Player player = (Player) sender;

        if (!player.isOp()) {
            player.sendMessage("§cDebes ser OP para usar este comando!");
            return true;
        }

        plugin.getAlertManager().toggleAlerts(player.getUniqueId());

        if (plugin.getAlertManager().areAlertsEnabled(player.getUniqueId())) {
            player.sendMessage("§a✓ Alertas de minerales §aACTIVADAS");
        } else {
            player.sendMessage("§c✗ Alertas de minerales §cDESACTIVADAS");
        }

        return true;
    }
}
