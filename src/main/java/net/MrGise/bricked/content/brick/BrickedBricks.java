package net.MrGise.bricked.content.brick;

import net.MrGise.bricked.Bricked;
import net.MrGise.bricked.content.registry.BrickedRegistries;
import net.MrGise.bricked.content.registry.values.Brick;
import net.MrGise.bricked.content.registry.values.BrickSize;
import net.minecraft.item.Item;
import net.minecraft.registry.Registry;
import net.minecraft.registry.tag.TagKey;

public class BrickedBricks {
    public static final Brick MAROON_MEDIUM = register("maroon", BrickedItems.MAROON_BRICK, BrickSize.MEDIUM);

    public static Brick register(String name, Brick brick) {
        return Registry.register(BrickedRegistries.BRICK, name, brick);
    }
    public static Brick register(String paletteName, Item brick, BrickSize size) {
        return register(size.getName() + "/" + paletteName, new Brick(brick, Bricked.util.loc().withId(paletteName), size));
    }
    public static Brick register(String paletteName, TagKey<Item> brick, BrickSize size) {
        return register(size.getName() + "/" + paletteName, new Brick(brick, Bricked.util.loc().withId(paletteName), size));
    }

    public static void init() {
    }
}
