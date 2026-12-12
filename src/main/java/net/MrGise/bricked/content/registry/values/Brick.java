package net.MrGise.bricked.content.registry.values;

import java.util.Objects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class Brick {
    private final Ingredient brick;
    private final Identifier palette;
    private final BrickSize size;
    private final String shape;

    public Brick(Ingredient brick, Identifier palette, BrickSize size) {
        this.brick = brick;
        this.palette = palette;
        this.size = size;
        this.shape = "brick";
    }
    public Brick(Item brick, Identifier palette, BrickSize size) {
        this(Ingredient.ofItems(brick), palette, size);
    }
    public Brick(TagKey<Item> brick, Identifier palette, BrickSize size) {
        this(Ingredient.fromTag(brick), palette, size);
    }

    public Ingredient brick() {
        return this.brick;
    }
    public Identifier palette() {
        return this.palette;
    }
    public BrickSize size() {
        return this.size;
    }
    public String shape() {
        return this.shape;
    }

    public boolean matches(ItemStack stack) {
        return this.brick.test(stack);
    }
    public boolean isValidSize(BrickSize size) {
        return this.size == size;
    }
    public boolean isValidShape(String shape) {
        return Objects.equals(this.shape, shape);
    }
}
