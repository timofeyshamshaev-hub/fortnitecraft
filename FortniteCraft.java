package com.fortnitecraft;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class FortniteCraft implements ModInitializer {
    public static final String MOD_ID = "fortnitecraft";
    public static final Block VBUCKS_ORE = Registry.register(
        Registries.BLOCK, Identifier.of(MOD_ID, "vbucks_ore"),
        new Block(AbstractBlock.Settings.copy(Blocks.DIAMOND_ORE).strength(3.0f, 3.0f))
    );
    public static final Item VBUCKS_ORE_ITEM = Registry.register(
        Registries.ITEM, Identifier.of(MOD_ID, "vbucks_ore"),
        new BlockItem(VBUCKS_ORE, new Item.Settings())
    );

    @Override
    public void onInitialize() {
        PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, entity) -> {
            if (!world.isClient && state.isOf(VBUCKS_ORE)) {
                var server = world.getServer();
                if (server != null) {
                    server.getCommandManager().executeWithPrefix(server.getCommandSource(), "scoreboard objectives add vbucks dummy");
                    server.getCommandManager().executeWithPrefix(server.getCommandSource(), "scoreboard players add " + player.getName().getString() + " vbucks 100");
                    player.sendMessage(Text.literal("+100 V-Bucks"), true);
                }
            }
        });
    }
}
