package net.MrGise.bricked.content.brick;

import net.MrGise.bricked.Bricked;
import net.MrGise.bricked.content.registry.BrickedRegistries;
import net.MrGise.bricked.content.registry.values.Brick;
import net.MrGise.bricked.content.registry.values.BrickType;
import net.MrGise.bricked.content.registry.values.Palette;
import net.minecraft.item.Item;
import net.minecraft.registry.Registry;
import net.minecraft.registry.tag.TagKey;

public class BrickedBricks {
    public static final Brick MAROON_MEDIUM = register(BrickedPalettes.MAROON, BrickedItems.MAROON_BRICK, BrickedBrickTypes.MEDIUM_BRICK);

    public static Brick register(String name, Brick brick) {
        return Registry.register(BrickedRegistries.BRICK, name, brick);
    }
    public static Brick register(Palette palette, Item brick, BrickType type) {
        return register(BrickedRegistries.BRICK_TYPE.getKey(type) + "/" + palette.getName(), new Brick(brick, palette, type));
    }
    public static Brick register(Palette palette, TagKey<Item> brick, BrickType type) {
        return register(BrickedRegistries.BRICK_TYPE.getKey(type) + "/" + palette.getName(), new Brick(brick, palette, type));
    }

    public static void init() {
    }
}
