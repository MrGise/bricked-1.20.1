package net.MrGise.bricked.content.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.MrGise.bricked.Bricked;
import net.MrGise.bricked.content.block.custom.BrickStation;

public class BrickedBlocks {
    public static final Block BRICK_STATION = register(new BrickStation(AbstractBlock.Settings.copy(Blocks.SMITHING_TABLE)),
            "brick_station", true);

    public static Block register(Block block, String name, boolean registerItem) {
        Identifier id = Bricked.id(name);

        if (registerItem) {
            BlockItem item = new BlockItem(block, new Item.Settings());
            Registry.register(Registries.ITEM, id, item);
        }

        return Registry.register(Registries.BLOCK, id, block);
    }

    public static void init() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries ->
                        entries.addAfter(Blocks.SMITHING_TABLE, BRICK_STATION)
        );
    }
}
