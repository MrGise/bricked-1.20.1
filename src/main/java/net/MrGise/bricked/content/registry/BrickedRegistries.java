package net.MrGise.bricked.content.registry;

import net.MrGise.bricked.Bricked;
import net.MrGise.bricked.content.registry.values.Brick;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.fabricmc.fabric.api.event.registry.RegistryAttribute;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;

public class BrickedRegistries {
    public static final RegistryKey<Registry<Brick>> BRICK_KEY = RegistryKey.ofRegistry(Bricked.util.loc().withId("brick"));

    public static final Registry<Brick> BRICK = FabricRegistryBuilder.createSimple(BRICK_KEY)
            .attribute(RegistryAttribute.SYNCED).buildAndRegister();
}
