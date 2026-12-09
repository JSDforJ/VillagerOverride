package dk.jsdfj.villageroverride.mixin;

import dk.jsdfj.villageroverride.VillagerOverrideConfig;
import dk.jsdfj.villageroverride.VillagerTypes;
import net.minecraft.client.renderer.entity.layers.VillagerProfessionLayer;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.npc.villager.VillagerData;
import net.minecraft.world.entity.npc.villager.VillagerType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(VillagerProfessionLayer.class)
abstract class VillagerProfessionLayerMixin {
    @Redirect(
            method = "submit",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/npc/villager/VillagerData;"
                    + "type()Lnet/minecraft/core/Holder;")
    )
    private Holder<VillagerType> villageroverride$renderType(VillagerData data) {
        VillagerTypes selection = VillagerOverrideConfig.type();
        return selection == VillagerTypes.BIOME
                ? data.type()
                : BuiltInRegistries.VILLAGER_TYPE.getOrThrow(selection.key());
    }
}
