package dk.jsdfj.villageroverride.fabric;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dk.jsdfj.villageroverride.VillagerOverrideScreen;

public final class VillagerModMenuApiImpl implements ModMenuApi {
    @Override
    public ConfigScreenFactory<VillagerOverrideScreen> getModConfigScreenFactory() {
        return VillagerOverrideScreen::new;
    }
}
