package dk.jsdfj.villageroverride;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.npc.villager.VillagerType;

import java.util.Locale;

public enum VillagerTypes {
    BIOME(null),
    DESERT(VillagerType.DESERT),
    JUNGLE(VillagerType.JUNGLE),
    PLAINS(VillagerType.PLAINS),
    SAVANNA(VillagerType.SAVANNA),
    SNOW(VillagerType.SNOW),
    SWAMP(VillagerType.SWAMP),
    TAIGA(VillagerType.TAIGA);

    private final ResourceKey<VillagerType> key;

    VillagerTypes(ResourceKey<VillagerType> key) {
        this.key = key;
    }

    public ResourceKey<VillagerType> key() {
        return key;
    }

    public Component displayName() {
        return switch (this) {
            case BIOME -> Component.translatableWithFallback("villageroverride.skin.biome", "Use villager biome");
            case SNOW -> Component.translatable("block.minecraft.snow");
            default -> Component.translatable("biome.minecraft." + name().toLowerCase(Locale.ROOT));
        };
    }
}
