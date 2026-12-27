package com.fortnitecraft.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class InventoryScreen extends Screen {
    private final Screen parent;
    public InventoryScreen(Screen parent) { super(Text.literal("Инвентарь")); this.parent = parent; }
    @Override protected void init() {
        addDrawableChild(ButtonWidget.builder(Text.literal("Назад"), b -> client.setScreen(parent))
            .dimensions(width / 2 - 100, height - 35, 200, 20).build());
    }
    @Override public void render(DrawContext ctx, int x, int y, float d) {
        renderBackground(ctx, x, y, d);
        ctx.drawCenteredTextWithShadow(textRenderer, "ТВОИ ПОКУПКИ", width / 2, height / 2 - 30, 0xFFFFFF);
        ctx.drawCenteredTextWithShadow(textRenderer, "Пока пусто", width / 2, height / 2, 0xAAAAAA);
        super.render(ctx, x, y, d);
    }
    @Override public boolean shouldPause() { return false; }
}
