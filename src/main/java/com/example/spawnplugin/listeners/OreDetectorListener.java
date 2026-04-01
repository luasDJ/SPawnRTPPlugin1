package com.example.spawnplugin.listeners;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import com.example.spawnplugin.SpawnPlugin;

public class OreDetectorListener implements Listener {

    private final SpawnPlugin plugin;

    public OreDetectorListener(SpawnPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        Block block = event.getBlock();
        Material blockType = block.getType();
        Player player = event.getPlayer();

        // Verificar si es un mineral
        if (isMineralBlock(blockType)) {
            String mineralName = getMineralName(blockType);
            String location = String.format("X: %d, Y: %d, Z: %d, Mundo: %s", 
                block.getX(), block.getY(), block.getZ(), block.getWorld().getName());

            // Mensaje a la consola
            plugin.getLogger().info("§6[XRAY] §r" + player.getName() + " minó " + mineralName + 
                " en las coordenadas: " + location);

            // Mensaje a los OPs en el chat
            String chatMessage = "§6[XRAY] §r§e" + player.getName() + "§r minó §b" + mineralName + 
                "§r en las coordenadas: §c" + location;
            
            for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
                if (onlinePlayer.isOp() && plugin.getAlertManager().areAlertsEnabled(onlinePlayer.getUniqueId())) {
                    onlinePlayer.sendMessage(chatMessage);
                }
            }
        }
    }

    private boolean isMineralBlock(Material material) {
        switch (material) {
            // Diamantes
            case DIAMOND_ORE:
            case DEEPSLATE_DIAMOND_ORE:
            // Hierro
            case IRON_ORE:
            case DEEPSLATE_IRON_ORE:
            // Oro
            case GOLD_ORE:
            case DEEPSLATE_GOLD_ORE:
            // Cobre
            case COPPER_ORE:
            case DEEPSLATE_COPPER_ORE:
            // Redstone
            case REDSTONE_ORE:
            case DEEPSLATE_REDSTONE_ORE:
            // Lapislázuli
            case LAPIS_ORE:
            case DEEPSLATE_LAPIS_ORE:
            // Carbón
            case COAL_ORE:
            case DEEPSLATE_COAL_ORE:
            // Esmeralda
            case EMERALD_ORE:
            // Oro del Nether
            case NETHER_GOLD_ORE:
            // Cuarzo del Nether
            case NETHER_QUARTZ_ORE:
                return true;
            default:
                return false;
        }
    }

    private String getMineralName(Material material) {
        switch (material) {
            case DIAMOND_ORE:
            case DEEPSLATE_DIAMOND_ORE:
                return "Diamante";
            case IRON_ORE:
            case DEEPSLATE_IRON_ORE:
                return "Hierro";
            case GOLD_ORE:
            case DEEPSLATE_GOLD_ORE:
                return "Oro";
            case COPPER_ORE:
            case DEEPSLATE_COPPER_ORE:
                return "Cobre";
            case REDSTONE_ORE:
            case DEEPSLATE_REDSTONE_ORE:
                return "Redstone";
            case LAPIS_ORE:
            case DEEPSLATE_LAPIS_ORE:
                return "Lapislázuli";
            case COAL_ORE:
            case DEEPSLATE_COAL_ORE:
                return "Carbón";
            case EMERALD_ORE:
                return "Esmeralda";
            case NETHER_GOLD_ORE:
                return "Oro del Nether";
            case NETHER_QUARTZ_ORE:
                return "Cuarzo del Nether";
            default:
                return "Mineral desconocido";
        }
    }
}
