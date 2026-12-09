package dk.jsdfj.villageroverride.fabric.client;

import dk.jsdfj.villageroverride.VillagerOverrideConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public final class VillageroverrideFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        VillagerOverrideConfig.load(FabricLoader.getInstance().getConfigDir());
    }
}
