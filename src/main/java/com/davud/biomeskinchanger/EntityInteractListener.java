package com.davud.biomeskinchanger;

import org.bukkit.Material;
import org.bukkit.block.Biome;
import org.bukkit.entity.Axolotl;
import org.bukkit.entity.Cat;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Fox;
import org.bukkit.entity.Frog;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Llama;
import org.bukkit.entity.MushroomCow;
import org.bukkit.entity.Parrot;
import org.bukkit.entity.Player;
import org.bukkit.entity.Rabbit;
import org.bukkit.entity.Wolf;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.EquipmentSlot;

public class EntityInteractListener implements Listener {

    private final BiomeSkinChanger plugin;
    private final BiomeMenu menu;

    public EntityInteractListener(BiomeSkinChanger plugin, BiomeMenu menu) {
        this.plugin = plugin;
        this.menu = menu;
    }

    @EventHandler
    public void onEntityInteract(PlayerInteractEntityEvent event) {
        if (event.getHand() != EquipmentSlot.HAND) return;

        Player player = event.getPlayer();
        if (!plugin.isPlayerActive(player.getUniqueId())) return;

        if (player.getInventory().getItemInMainHand().getType() != Material.STICK) return;

        Entity entity = event.getRightClicked();
        
        // Open the menu instead of applying immediately
        menu.openMenu(player, entity);
    }

    public static boolean applyBiomeSkin(Entity entity, Biome biome) {
        boolean changed = false;

        if (entity instanceof Wolf wolf) {
            Wolf.Variant variant = getWolfVariantForBiome(biome);
            if (variant != null && wolf.getVariant() != variant) {
                wolf.setVariant(variant);
                changed = true;
            }
        } else if (entity instanceof Frog frog) {
            Frog.Variant variant = getFrogVariantForBiome(biome);
            if (variant != null && frog.getVariant() != variant) {
                frog.setVariant(variant);
                changed = true;
            }
        } else if (entity instanceof Rabbit rabbit) {
            Rabbit.Type type = getRabbitTypeForBiome(biome);
            if (type != null && rabbit.getRabbitType() != type) {
                rabbit.setRabbitType(type);
                changed = true;
            }
        } else if (entity instanceof Fox fox) {
            Fox.Type type = getFoxTypeForBiome(biome);
            if (type != null && fox.getFoxType() != type) {
                fox.setFoxType(type);
                changed = true;
            }
        } else if (entity instanceof Llama llama) {
            Llama.Color color = getLlamaColorForBiome(biome);
            if (color != null && llama.getColor() != color) {
                llama.setColor(color);
                changed = true;
            }
        } else if (entity instanceof MushroomCow mooshroom) {
            MushroomCow.Variant variant = getMushroomCowVariantForBiome(biome);
            if (variant != null && mooshroom.getVariant() != variant) {
                mooshroom.setVariant(variant);
                changed = true;
            }
        } else if (entity instanceof Parrot parrot) {
            Parrot.Variant variant = getParrotVariantForBiome(biome);
            if (variant != null && parrot.getVariant() != variant) {
                parrot.setVariant(variant);
                changed = true;
            }
        } else if (entity instanceof Axolotl axolotl) {
            Axolotl.Variant variant = getAxolotlVariantForBiome(biome);
            if (variant != null && axolotl.getVariant() != variant) {
                axolotl.setVariant(variant);
                changed = true;
            }
        } else if (entity instanceof Cat cat) {
            Cat.Type type = getCatTypeForBiome(biome);
            if (type != null && cat.getCatType() != type) {
                cat.setCatType(type);
                changed = true;
            }
        } else if (entity instanceof Horse horse) {
            Horse.Color color = getHorseColorForBiome(biome);
            if (color != null && horse.getColor() != color) {
                horse.setColor(color);
                changed = true;
            }
        } else if (entity instanceof org.bukkit.entity.Cow cow) {
            org.bukkit.entity.Cow.Variant variant = getCowVariantForBiome(biome);
            if (variant != null && cow.getVariant() != variant) {
                cow.setVariant(variant);
                changed = true;
            }
        } else if (entity instanceof org.bukkit.entity.Pig pig) {
            org.bukkit.entity.Pig.Variant variant = getPigVariantForBiome(biome);
            if (variant != null && pig.getVariant() != variant) {
                pig.setVariant(variant);
                changed = true;
            }
        } else if (entity instanceof org.bukkit.entity.Chicken chicken) {
            org.bukkit.entity.Chicken.Variant variant = getChickenVariantForBiome(biome);
            if (variant != null && chicken.getVariant() != variant) {
                chicken.setVariant(variant);
                changed = true;
            }
        }
        return changed;
    }

    private static Wolf.Variant getWolfVariantForBiome(Biome biome) {
        String name = biome.name();
        if (name.contains("TAIGA")) {
            if (name.contains("SNOWY")) return Wolf.Variant.ASHEN;
            if (name.contains("PINE")) return Wolf.Variant.BLACK;
            if (name.contains("SPRUCE")) return Wolf.Variant.CHESTNUT;
            return Wolf.Variant.PALE;
        } else if (name.contains("FOREST")) {
            return Wolf.Variant.WOODS;
        } else if (name.contains("JUNGLE")) {
            return Wolf.Variant.RUSTY;
        } else if (name.contains("SAVANNA")) {
            return Wolf.Variant.SPOTTED;
        } else if (name.contains("BADLANDS")) {
            return Wolf.Variant.STRIPED;
        } else if (name.contains("GROVE")) {
            return Wolf.Variant.SNOWY;
        }
        return Wolf.Variant.PALE;
    }

    private static Frog.Variant getFrogVariantForBiome(Biome biome) {
        String name = biome.name();
        if (name.contains("DESERT") || name.contains("BADLANDS") || name.contains("SAVANNA") || name.contains("JUNGLE")) {
            return Frog.Variant.WARM;
        } else if (name.contains("ICE") || name.contains("SNOW") || name.contains("FROZEN") || name.contains("TAIGA") || name.contains("GROVE")) {
            return Frog.Variant.COLD;
        }
        return Frog.Variant.TEMPERATE;
    }

    private static Rabbit.Type getRabbitTypeForBiome(Biome biome) {
        String name = biome.name();
        if (name.contains("DESERT")) {
            return Rabbit.Type.GOLD;
        } else if (name.contains("SNOW") || name.contains("ICE") || name.contains("FROZEN") || name.contains("GROVE")) {
            return Rabbit.Type.WHITE;
        } else if (name.contains("TAIGA")) {
            return Rabbit.Type.BROWN;
        }
        return Rabbit.Type.BROWN;
    }

    private static Fox.Type getFoxTypeForBiome(Biome biome) {
        String name = biome.name();
        if (name.contains("SNOW") || name.contains("ICE") || name.contains("FROZEN") || name.contains("GROVE")) {
            return Fox.Type.SNOW;
        }
        return Fox.Type.RED;
    }

    private static Llama.Color getLlamaColorForBiome(Biome biome) {
        String name = biome.name();
        if (name.contains("SAVANNA")) {
            return Llama.Color.BROWN;
        } else if (name.contains("MOUNTAIN") || name.contains("PEAKS") || name.contains("HILLS")) {
            return Llama.Color.GRAY;
        } else if (name.contains("SNOW") || name.contains("ICE")) {
            return Llama.Color.WHITE;
        }
        return Llama.Color.CREAMY;
    }

    private static MushroomCow.Variant getMushroomCowVariantForBiome(Biome biome) {
        String name = biome.name();
        if (name.contains("MUSHROOM")) {
            return MushroomCow.Variant.BROWN;
        }
        return MushroomCow.Variant.RED;
    }

    private static Parrot.Variant getParrotVariantForBiome(Biome biome) {
        String name = biome.name();
        if (name.contains("BAMBOO")) {
            return Parrot.Variant.GREEN;
        } else if (name.contains("JUNGLE")) {
            return Parrot.Variant.RED;
        }
        return Parrot.Variant.BLUE;
    }

    private static Axolotl.Variant getAxolotlVariantForBiome(Biome biome) {
        String name = biome.name();
        if (name.contains("LUSH")) {
            return Axolotl.Variant.LUCY;
        } else if (name.contains("DEEP")) {
            return Axolotl.Variant.BLUE;
        }
        return Axolotl.Variant.WILD;
    }

    private static Cat.Type getCatTypeForBiome(Biome biome) {
        String name = biome.name();
        if (name.contains("DESERT") || name.contains("SAVANNA")) {
            return Cat.Type.TABBY;
        } else if (name.contains("JUNGLE")) {
            return Cat.Type.CALICO;
        } else if (name.contains("SWAMP")) {
            return Cat.Type.BLACK;
        } else if (name.contains("SNOW") || name.contains("ICE")) {
            return Cat.Type.JELLIE;
        }
        return Cat.Type.RED;
    }

    private static Horse.Color getHorseColorForBiome(Biome biome) {
        String name = biome.name();
        if (name.contains("DESERT")) {
            return Horse.Color.CREAMY;
        } else if (name.contains("SNOW") || name.contains("ICE")) {
            return Horse.Color.WHITE;
        } else if (name.contains("SAVANNA")) {
            return Horse.Color.CHESTNUT;
        } else if (name.contains("DARK_FOREST")) {
            return Horse.Color.BLACK;
        }
        return Horse.Color.BROWN;
    }

    private static org.bukkit.entity.Cow.Variant getCowVariantForBiome(Biome biome) {
        String name = biome.name();
        if (name.contains("SNOW") || name.contains("ICE") || name.contains("FROZEN") || name.contains("TAIGA") || name.contains("GROVE")) {
            return org.bukkit.entity.Cow.Variant.COLD;
        } else if (name.contains("DESERT") || name.contains("SAVANNA") || name.contains("JUNGLE") || name.contains("BADLANDS")) {
            return org.bukkit.entity.Cow.Variant.WARM;
        }
        return org.bukkit.entity.Cow.Variant.TEMPERATE;
    }

    private static org.bukkit.entity.Pig.Variant getPigVariantForBiome(Biome biome) {
        String name = biome.name();
        if (name.contains("SNOW") || name.contains("ICE") || name.contains("FROZEN") || name.contains("TAIGA") || name.contains("GROVE")) {
            return org.bukkit.entity.Pig.Variant.COLD;
        } else if (name.contains("DESERT") || name.contains("SAVANNA") || name.contains("JUNGLE") || name.contains("BADLANDS")) {
            return org.bukkit.entity.Pig.Variant.WARM;
        }
        return org.bukkit.entity.Pig.Variant.TEMPERATE;
    }

    private static org.bukkit.entity.Chicken.Variant getChickenVariantForBiome(Biome biome) {
        String name = biome.name();
        if (name.contains("SNOW") || name.contains("ICE") || name.contains("FROZEN") || name.contains("TAIGA") || name.contains("GROVE")) {
            return org.bukkit.entity.Chicken.Variant.COLD;
        } else if (name.contains("DESERT") || name.contains("SAVANNA") || name.contains("JUNGLE") || name.contains("BADLANDS")) {
            return org.bukkit.entity.Chicken.Variant.WARM;
        }
        return org.bukkit.entity.Chicken.Variant.TEMPERATE;
    }
}
