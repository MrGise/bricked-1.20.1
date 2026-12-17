package net.MrGise.bricked.content.brick;

import net.MrGise.bricked.Bricked;
import net.MrGise.bricked.content.registry.BrickedRegistries;
import net.MrGise.bricked.content.registry.values.BrickType;
import net.minecraft.registry.Registry;

public class BrickedBrickTypes {
    public static final BrickType TINY_BRICK = register("brick/tiny", 1);
    public static final BrickType SMALL_BRICK = register("brick/small", 2);
    public static final BrickType MEDIUM_BRICK = register("brick/medium", 2);
    public static final BrickType LARGE_BRICK = register("brick/large", 2);

    public static BrickType register(String name, BrickType type) {
        return Registry.register(BrickedRegistries.BRICK_TYPE, Bricked.util.loc().withId(name), type);
    }
    public static BrickType register(String name, int size) {
        return register(name, new BrickType(size));
    }

    public static void init() {
    }
}
