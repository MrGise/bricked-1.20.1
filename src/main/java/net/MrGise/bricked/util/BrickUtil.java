package net.MrGise.bricked.util;

import net.MrGise.bricked.Bricked;
import net.MrGise.bricked.content.registry.BrickedRegistries;
import net.MrGise.bricked.content.registry.values.Brick;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import java.util.List;
import java.util.Optional;

public class BrickUtil {
    public static Optional<Identifier> getOptionalPalette(ItemStack stack) {
        List<Identifier> matchingTextures = BrickedRegistries.BRICK.stream().filter(brick -> brick.matches(stack))
                .map(Brick::palette).toList();
        if (matchingTextures.size() > 1) {
            tooManyPalettesWarn(stack, matchingTextures);
        }
        return matchingTextures.stream().findFirst();
    }
    public static Identifier getPalette(ItemStack stack) {
        return getOptionalPalette(stack)
                .orElseThrow(() -> new IllegalArgumentException("Brick registry doesn't exist for stack " + stack.toString()));
    }

    private static void tooManyPalettesWarn(ItemStack stack, List<Identifier> palettes) {
        Bricked.LOGGER.warn("More than one palette registries found for {}, defaulting to first find", stack);
        Bricked.LOGGER.info("All palettes found for {}: {}", stack, palettes);
    }
    private static void tooManyBricksWarn(ItemStack stack, List<Brick> bricks) {
        Bricked.LOGGER.warn("More than one brick registries found for {}, defaulting to first find", stack);
        Bricked.LOGGER.info("All bricks found for {}: {}", stack, bricks);
    }

    public static boolean isRegistered(ItemStack stack) {
        return getOptionalPalette(stack).isPresent();
    }

    public static Optional<Brick> getOptionalBrick(ItemStack stack) {
        List<Brick> matchingBricks = BrickedRegistries.BRICK.stream().filter(brick -> brick.matches(stack)).toList();
        if (matchingBricks.size() > 1) {
            tooManyBricksWarn(stack, matchingBricks);
        }
        return matchingBricks.stream().findFirst();
    }
    public static Brick getBrick(ItemStack stack) {
        return getOptionalBrick(stack)
                .orElseThrow(() -> new IllegalArgumentException("Brick registry doesn't exist for stack " + stack.toString()));
    }
}
