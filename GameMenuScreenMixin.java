package com.fortnitecraft.mixin;

import com.fortnitecraft.screen.HubScreen;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameMenuScreen.class)
public class GameMenuScreenMixin {
    @Inject(method = "init", at = @At("TAIL"))
    private void fortnitecraft$addHubButton(CallbackInfo ci) {
        GameMenuScreen self = (GameMenuScreen)(Object)this;
        self.addDrawableChild(ButtonWidget.builder(Text.literal("Выйти в FortniteCraft"),
            button -> MinecraftClient.getInstance().setScreen(new HubScreen()))
            .dimensions(self.width / 2 - 100, self.height / 4 + 120, 200, 20).build());
    }
}
