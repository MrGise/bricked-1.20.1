package net.MrGise.bricked.content.registry.values;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class Brick {
    private final Ingredient brick;
    private final Palette palette;
    private final BrickType type;

    public Brick(Ingredient brick, Palette palette, BrickType type) {
        this.brick = brick;
        this.palette = palette;
        this.type = type;
    }
    public Brick(Item brick, Palette palette, BrickType type) {
        this(Ingredient.ofItems(brick), palette, type);
    }
    public Brick(TagKey<Item> brick, Palette palette, BrickType type) {
        this(Ingredient.fromTag(brick), palette, type);
    }

    public Ingredient brick() {
        return this.brick;
    }
    public Palette palette() {
        return this.palette;
    }
    public BrickType size() {
        return this.type;
    }

    public boolean matches(ItemStack stack) {
        return this.brick.test(stack);
    }
    public boolean isValidType(BrickType size) {
        return this.type == size;
    }
}
