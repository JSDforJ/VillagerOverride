package dk.jsdfj.villageroverride.mixin;

import dk.jsdfj.villageroverride.VillagerOverrideScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(OptionsScreen.class)
abstract class OptionsScreenMixin {
    @ModifyArg(
            method = "init",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/layouts/HeaderAndFooterLayout;"
                    + "addToContents(Lnet/minecraft/client/gui/layouts/LayoutElement;)"
                    + "Lnet/minecraft/client/gui/layouts/LayoutElement;")
    )
    private LayoutElement villageroverride$addSettings(LayoutElement options) {
        var layout = LinearLayout.vertical().spacing(4);
        layout.defaultCellSetting().alignHorizontallyCenter();
        layout.addChild(options);
        layout.addChild(Button.builder(VillagerOverrideScreen.TITLE, button ->
                Minecraft.getInstance().gui.setScreen(new VillagerOverrideScreen((OptionsScreen) (Object) this)))
                .width(150).build());
        return layout;
    }
}
