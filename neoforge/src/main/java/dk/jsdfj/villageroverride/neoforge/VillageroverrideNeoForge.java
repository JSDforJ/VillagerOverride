package dk.jsdfj.villageroverride.neoforge;

import dk.jsdfj.villageroverride.Villageroverride;
import dk.jsdfj.villageroverride.neoforge.platform.NeoforgePlatform;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = Villageroverride.MOD_ID, dist = Dist.CLIENT)
public final class VillageroverrideNeoForge {
    public VillageroverrideNeoForge(ModContainer container) {
        // Run our common setup.
        Villageroverride.init(new NeoforgePlatform());

        container.registerExtensionPoint(
                IConfigScreenFactory.class,
                (mod, parent) -> Villageroverride.getYACLConfig().build()
                        .generateScreen(parent)
        );
    }
}
