package com.davud.biomeskinchanger;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class SkinChangeCommand implements CommandExecutor {

    private final BiomeSkinChanger plugin;

    public SkinChangeCommand(BiomeSkinChanger plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Sadece oyuncular bu komutu kullanabilir.");
            return true;
        }

        if (!player.hasPermission("biomeskinchanger.use")) {
            player.sendMessage(ChatColor.RED + "Bunun icin yetkiniz yok.");
            return true;
        }

        plugin.togglePlayer(player.getUniqueId());

        if (plugin.isPlayerActive(player.getUniqueId())) {
            player.sendMessage(ChatColor.GREEN + "Biome Skin Changer modu AKTIF. Bir hayvana cubuk (stick) ile sag tiklayin.");
        } else {
            player.sendMessage(ChatColor.RED + "Biome Skin Changer modu DEVRE DISI.");
        }

        return true;
    }
}
