package com.fortnitecraft.screen;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class HubScreen extends Screen {
    private Vec3d savedPosition;
    private float savedYaw, savedPitch;
    private boolean wasHidden;
    public HubScreen() { super(Text.literal("FortniteCraft")); }

    @Override
    protected void init() {
        int cx = width / 2;
        addDrawableChild(ButtonWidget.builder(Text.literal("МАГАЗИН"), b -> client.setScreen(new ShopScreen(this)))
            .dimensions(cx - 100, height / 2 - 45, 200, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("ИНВЕНТАРЬ"), b -> client.setScreen(new InventoryScreen(this)))
            .dimensions(cx - 100, height / 2 - 18, 200, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("ИГРАТЬ"), b -> client.setScreen(new ReturnScreen(this)))
            .dimensions(cx - 100, height / 2 + 9, 200, 20).build());
    }

    @Override
    public void tick() {
        if (client.player != null && !wasHidden) {
            savedPosition = client.player.getPos();
            savedYaw = client.player.getYaw();
            savedPitch = client.player.getPitch();
            client.player.setInvisible(true);
            wasHidden = true;
        }
    }

    public void returnToWorld(boolean spawn) {
        if (client.player != null) {
            client.player.setInvisible(false);
            if (spawn && client.world != null) {
                BlockPos p = client.world.getSpawnPos();
                client.player.requestTeleport(p.getX() + 0.5, p.getY(), p.getZ() + 0.5);
            } else if (savedPosition != null) {
                client.player.requestTeleport(savedPosition.x, savedPosition.y, savedPosition.z);
                client.player.setYaw(savedYaw);
                client.player.setPitch(savedPitch);
            }
        }
        client.setScreen(null);
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx, mouseX, mouseY, delta);
        ctx.drawCenteredTextWithShadow(textRenderer, "FORTNITECRAFT", width / 2, height / 2 - 100, 0x55FFFF);
        ctx.drawCenteredTextWithShadow(textRenderer, "V-Bucks: баланс мира", width / 2, height / 2 - 75, 0xFFFFFF);
        super.render(ctx, mouseX, mouseY, delta);
    }
    @Override public boolean shouldPause() { return false; }
}
