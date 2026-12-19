package net.MrGise.bricked.content.server.data.recipe;

import net.MrGise.bricked.Bricked;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class BrickedRecipes {
    public static void register() {
        Registry.register(Registries.RECIPE_SERIALIZER, Bricked.util.loc().withId(BrickAssemblyRecipe.Serializer.id),
                BrickAssemblyRecipe.Serializer.INSTANCE);
        Registry.register(Registries.RECIPE_TYPE, Bricked.util.loc().withId(BrickAssemblyRecipe.Type.id),
                BrickAssemblyRecipe.Type.INSTANCE);
    }
}
