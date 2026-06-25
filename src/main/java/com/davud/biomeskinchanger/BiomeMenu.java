package com.davud.biomeskinchanger;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.block.Biome;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BiomeMenu implements Listener {

    private final BiomeSkinChanger plugin;
    private final Map<UUID, Entity> pendingEntities = new HashMap<>();

    public BiomeMenu(BiomeSkinChanger plugin) {
        this.plugin = plugin;
    }

    public void openMenu(Player player, Entity entity) {
        pendingEntities.put(player.getUniqueId(), entity);

        Inventory inv = Bukkit.createInventory(null, 27, "Biyom Secimi");

        inv.setItem(10, createItem(Material.SNOWBALL, ChatColor.AQUA + "Kuzey/Kar Biyomu", Biome.SNOWY_TAIGA.name()));
        inv.setItem(11, createItem(Material.SAND, ChatColor.YELLOW + "Col/Sicak Biyom", Biome.DESERT.name()));
        inv.setItem(12, createItem(Material.GRASS_BLOCK, ChatColor.GREEN + "Ova/Iliman Biyom", Biome.PLAINS.name()));
        inv.setItem(13, createItem(Material.JUNGLE_SAPLING, ChatColor.DARK_GREEN + "Orman (Jungle)", Biome.JUNGLE.name()));
        inv.setItem(14, createItem(Material.ACACIA_SAPLING, ChatColor.GOLD + "Savana", Biome.SAVANNA.name()));
        inv.setItem(15, createItem(Material.RED_MUSHROOM, ChatColor.RED + "Mantar Adasi", Biome.MUSHROOM_FIELDS.name()));
        inv.setItem(16, createItem(Material.LILY_PAD, ChatColor.DARK_AQUA + "Bataklik", Biome.SWAMP.name()));

        inv.setItem(21, createItem(Material.MOSS_BLOCK, ChatColor.DARK_GREEN + "Gür Magara (Lush)", Biome.LUSH_CAVES.name()));
        inv.setItem(22, createItem(Material.DEEPSLATE, ChatColor.DARK_GRAY + "Derin Karanlik", Biome.DEEP_DARK.name()));
        inv.setItem(23, createItem(Material.SPRUCE_SAPLING, ChatColor.DARK_GREEN + "Tayga (Taiga)", Biome.TAIGA.name()));

        player.openInventory(inv);
    }

    private ItemStack createItem(Material mat, String name, String biomeName) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(name);
            meta.setLocalizedName(biomeName); // Hidden data to store the biome
            item.setItemMeta(meta);
        }
        return item;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!event.getView().getTitle().contains("Biyom Secimi")) return;
        event.setCancelled(true);

        if (!(event.getWhoClicked() instanceof Player player)) return;

        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || clicked.getType() == Material.AIR) return;

        int slot = event.getRawSlot();
        Biome biome = null;

        switch (slot) {
            case 10: biome = Biome.SNOWY_TAIGA; break;
            case 11: biome = Biome.DESERT; break;
            case 12: biome = Biome.PLAINS; break;
            case 13: biome = Biome.JUNGLE; break;
            case 14: biome = Biome.SAVANNA; break;
            case 15: biome = Biome.MUSHROOM_FIELDS; break;
            case 16: biome = Biome.SWAMP; break;
            case 21: biome = Biome.LUSH_CAVES; break;
            case 22: biome = Biome.DEEP_DARK; break;
            case 23: biome = Biome.TAIGA; break;
        }

        if (biome == null) return;

        Entity target = pendingEntities.get(player.getUniqueId());
        if (target != null && target.isValid()) {
            boolean changed = EntityInteractListener.applyBiomeSkin(target, biome);
            if (changed) {
                player.sendMessage("§aHayvanin skini biyoma gore guncellendi: §e" + biome.name());
            } else {
                player.sendMessage("§eBu hayvanin skini sectiginiz biyoma gore degisemiyor veya zaten ayni.");
            }
        } else {
            player.sendMessage("§cHayvan bulunamadi veya silinmis.");
        }

        pendingEntities.remove(player.getUniqueId());
        player.closeInventory();
    }
}
