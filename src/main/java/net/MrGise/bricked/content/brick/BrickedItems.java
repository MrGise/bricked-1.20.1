package net.MrGise.bricked.content.brick;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.MrGise.bricked.Bricked;

public class BrickedItems {
    public static final Item MAROON_BRICK = register(new Item(new Item.Settings()), "medium/maroon");

    public static Item register(Item item, String name) {
        return Registry.register(Registries.ITEM, Bricked.id(name), item);
    }

    public static void init() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries ->
                entries.addAfter(Items.BRICK, MAROON_BRICK));
    }
}
