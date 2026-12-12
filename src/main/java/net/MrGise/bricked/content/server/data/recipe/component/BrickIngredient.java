package net.MrGise.bricked.content.server.data.recipe.component;

import net.MrGise.bricked.content.registry.BrickedRegistries;
import net.MrGise.bricked.content.registry.values.Brick;
import net.MrGise.bricked.content.registry.values.BrickSize;
import net.MrGise.bricked.util.BrickUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Ingredient;
import java.util.Arrays;

public class BrickIngredient {
    private final int count;
    private final BrickSize size;
    private final String shape;

    public BrickIngredient(int count, BrickSize size, String shape) {
        this.count = count;
        this.size = size;
        this.shape = shape;
    }

    public boolean test(ItemStack stack) {
        Brick stackBrick = BrickUtil.getBrick(stack);
        return BrickUtil.isRegistered(stack) && stack.getCount() >= this.count && stackBrick.isValidSize(this.size) && stackBrick.isValidShape(this.shape);
    }

    public Ingredient asIngredient() {
        ItemStack[] validItems = BrickedRegistries.BRICK.stream().filter(brick -> brick.isValidSize(this.size) && brick.isValidShape(this.shape))
                .flatMap(brick -> Arrays.stream(brick.brick().getMatchingStacks()))
                .map(stack -> {
                    ItemStack copy = stack.copy();
                    copy.setCount(this.count);
                    return copy;
                }).toArray(ItemStack[]::new);
        return Ingredient.ofStacks(validItems);
    }
}
