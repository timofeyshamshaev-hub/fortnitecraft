package com.fortnitecraft.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class ShopScreen extends Screen {
    private final Screen parent;
    private long openedAt = System.currentTimeMillis();
    private static final String[][] ITEMS = {
        {"Recon Scout", "800"}, {"Aura-style Outfit", "800"}, {"Legendary Outfit", "2000"},
        {"Pickaxe", "800"}, {"Emote", "500"}, {"Wrap", "300"}
    };
    public ShopScreen(Screen parent) { super(Text.literal("Магазин")); this.parent = parent; }
    @Override protected void init() {
        int cx = width / 2, y = 55;
        for (String[] item : ITEMS) {
            final String name = item[0]; final int price = Integer.parseInt(item[1]);
            addDrawableChild(ButtonWidget.builder(Text.literal(name + " — " + price + " V-Bucks (демо)"),
                b -> client.player.sendMessage(Text.literal("Предмет пока демонстрационный: " + name), false))
                .dimensions(cx - 145, y, 290, 20).build());
            y += 25;
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("Назад"), b -> client.setScreen(parent))
            .dimensions(cx - 100, height - 35, 200, 20).build());
    }
    @Override public void render(DrawContext ctx, int x, int y, float d) {
        renderBackground(ctx, x, y, d);
        ctx.drawCenteredTextWithShadow(textRenderer, "FORTNITE ITEM SHOP", width / 2, 25, 0x55FFFF);
        long left = Math.max(0, 1800 - (System.currentTimeMillis() - openedAt) / 1000);
        ctx.drawCenteredTextWithShadow(textRenderer, "Обновление через " + (left / 60) + ":" + String.format("%02d", left % 60),
            width / 2, 40, 0xFFFFFF);
        super.render(ctx, x, y, d);
    }
    @Override public boolean shouldPause() { return false; }
}
