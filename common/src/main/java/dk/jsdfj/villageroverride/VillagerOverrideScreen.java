package dk.jsdfj.villageroverride;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

public final class VillagerOverrideScreen extends Screen {
    public static final Component TITLE = Component.translatableWithFallback("villageroverride.title", "Villager Override");

    private final Screen parent;
    private VillagerTypes selectedType = VillagerOverrideConfig.type();
    private boolean saveFailed;

    public VillagerOverrideScreen(Screen parent) {
        super(TITLE);
        this.parent = parent;
    }

    @Override
    protected void init() {
        int x = (width - 210) / 2;
        int y = height / 2;
        var skin = CycleButton.builder(VillagerTypes::displayName, VillagerTypes.BIOME)
                .withValues(VillagerTypes.values())
                .create(x, y - 22, 210, 20, Component.translatableWithFallback("villageroverride.skin", "Villager skin"),
                        (button, value) -> selectedType = value);
        skin.setValue(selectedType);
        addRenderableWidget(skin);
        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> {
            saveFailed = !VillagerOverrideConfig.save(selectedType);
            if (!saveFailed) {
                onClose();
            }
        }).bounds(x, y + 6, 210, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
        graphics.centeredText(font, title, width / 2, height / 2 - 48, 0xFFFFFFFF);
        if (saveFailed) {
            graphics.centeredText(font, Component.translatableWithFallback("villageroverride.save_failed", "Could not save Villager Override settings."),
                    width / 2, height / 2 + 36, 0xFFFF5555);
        }
    }

    @Override
    public void onClose() {
        minecraft.gui.setScreen(parent);
    }
}
