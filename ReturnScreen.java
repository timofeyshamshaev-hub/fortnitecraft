package com.fortnitecraft.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class ReturnScreen extends Screen {
    private final HubScreen hub;
    public ReturnScreen(HubScreen hub) { super(Text.literal("Вернуться в мир")); this.hub = hub; }
    @Override protected void init() {
        int cx = width / 2;
        addDrawableChild(ButtonWidget.builder(Text.literal("Вернуться туда, где вышел"), b -> hub.returnToWorld(false))
            .dimensions(cx - 120, height / 2 - 15, 240, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Появиться на спавне"), b -> hub.returnToWorld(true))
            .dimensions(cx - 120, height / 2 + 15, 240, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Назад"), b -> client.setScreen(hub))
            .dimensions(cx - 100, height / 2 + 50, 200, 20).build());
    }
    @Override public void render(DrawContext ctx, int x, int y, float d) {
        renderBackground(ctx, x, y, d);
        ctx.drawCenteredTextWithShadow(textRenderer, "Куда отправиться?", width / 2, height / 2 - 55, 0xFFFFFF);
        super.render(ctx, x, y, d);
    }
    @Override public boolean shouldPause() { return false; }
}
