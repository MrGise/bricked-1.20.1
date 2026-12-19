package net.MrGise.bricked.util;

import net.MrGise.bricked.Bricked;
import net.MrGise.bricked.content.registry.BrickedRegistries;
import net.MrGise.bricked.content.registry.values.Brick;
import net.MrGise.bricked.content.registry.values.BrickType;
import net.MrGise.bricked.content.registry.values.Palette;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class BrickUtil {
    private final String modid;

    public BrickUtil(String modid) {
        this.modid = modid;
    }

    public static Optional<Palette> getOptionalPalette(ItemStack stack) {
        List<Palette> matchingTextures = BrickedRegistries.BRICK.stream().filter(brick -> brick.matches(stack))
                .map(Brick::palette).toList();
        if (matchingTextures.size() > 1) {
            tooManyPalettesWarn(stack, matchingTextures);
        }
        return matchingTextures.stream().findFirst();
    }
    public static Palette getPalette(ItemStack stack) {
        return getOptionalPalette(stack)
                .orElseThrow(() -> new IllegalArgumentException("Brick registry doesn't exist for stack " + stack.toString()));
    }

    private static void tooManyPalettesWarn(ItemStack stack, List<Palette> palettes) {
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


    public static Identifier getTypeTexture(BrickType type) {
        Identifier typeId = BrickedRegistries.BRICK_TYPE.getId(type);
        return new Identifier(typeId.getNamespace(), "textures/gui/type/" + typeId.getPath() + ".png");
    }

    public static BrickType getTypeOf(Identifier type) {
        return BrickedRegistries.BRICK_TYPE.get(type);
    }

    public static Identifier getTypeId(BrickType type) {
        return BrickedRegistries.BRICK_TYPE.getId(type);
    }

    public String getTypeRegPrefix(BrickType type) {
        Identifier typeId = BrickedRegistries.BRICK_TYPE.getId(type);
        assert typeId != null;
        return Objects.equals(typeId.getNamespace(), this.modid) ? typeId.getPath() : typeId.getNamespace() + "/" + typeId.getPath();
    }
}
