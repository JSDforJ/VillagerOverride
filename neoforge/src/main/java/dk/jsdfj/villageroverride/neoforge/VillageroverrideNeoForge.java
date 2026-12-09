package dk.jsdfj.villageroverride.neoforge;

import dk.jsdfj.villageroverride.VillagerOverrideConfig;
import dk.jsdfj.villageroverride.VillagerOverrideScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = "villageroverride", dist = Dist.CLIENT)
public final class VillageroverrideNeoForge {
    public VillageroverrideNeoForge(ModContainer container) {
        VillagerOverrideConfig.load(FMLPaths.CONFIGDIR.get());
        container.registerExtensionPoint(IConfigScreenFactory.class, (mod, parent) ->
                new VillagerOverrideScreen(parent));
    }
}
