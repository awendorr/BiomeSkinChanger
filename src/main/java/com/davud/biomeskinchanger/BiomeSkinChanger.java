package com.davud.biomeskinchanger;

import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class BiomeSkinChanger extends JavaPlugin {

    // Store players who have the mode enabled
    private final Set<UUID> activePlayers = new HashSet<>();

    @Override
    public void onEnable() {
        BiomeMenu menu = new BiomeMenu(this);
        getServer().getPluginManager().registerEvents(menu, this);
        getCommand("changebiome").setExecutor(new SkinChangeCommand(this));
        getServer().getPluginManager().registerEvents(new EntityInteractListener(this, menu), this);
        getLogger().info("BiomeSkinChanger enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("BiomeSkinChanger disabled!");
    }

    public boolean isPlayerActive(UUID uuid) {
        return activePlayers.contains(uuid);
    }

    public void togglePlayer(UUID uuid) {
        if (activePlayers.contains(uuid)) {
            activePlayers.remove(uuid);
        } else {
            activePlayers.add(uuid);
        }
    }
}
