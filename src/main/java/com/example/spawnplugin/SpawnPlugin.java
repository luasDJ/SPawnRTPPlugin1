package com.example.spawnplugin;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.command.CommandExecutor;
import com.example.spawnplugin.commands.SpawnCommand;
import com.example.spawnplugin.commands.OreAlertCommand;
import com.example.spawnplugin.listeners.OreDetectorListener;
import com.example.spawnplugin.managers.AlertManager;

public class SpawnPlugin extends JavaPlugin {

    private AlertManager alertManager;

    @Override
    public void onEnable() {
        // Initialize managers
        alertManager = new AlertManager();
        
        // Register commands
        getCommand("spawn").setExecutor(new SpawnCommand(this));
        getCommand("orealerts").setExecutor(new OreAlertCommand(this));
        
        // Register event listeners
        getServer().getPluginManager().registerEvents(new OreDetectorListener(this), this);
        
        getLogger().info("SpawnPlugin habilitado!");
    }

    @Override
    public void onDisable() {
        getLogger().info("SpawnPlugin deshabilitado!");
    }

    public AlertManager getAlertManager() {
        return alertManager;
    }
}
