package net.MrGise.bricked.content.server.data.recipe;

import com.google.gson.JsonObject;
import net.MrGise.bricked.content.server.data.recipe.component.BrickIngredient;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.RecipeType;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.world.World;
import java.util.List;

public class BrickAssemblyRecipe implements Recipe<SimpleInventory> {
    private final ItemStack output;
    private final List<BrickIngredient> ingredients;

    public BrickAssemblyRecipe(List<BrickIngredient> ingredients, ItemStack output) {
        this.ingredients = ingredients;
        this.output = output;
    }

    @Override
    public boolean matches(SimpleInventory container, World level) {
        if (level.isClient()) return false;

        boolean match = false;

        for (int i = 0; i < this.ingredients.size(); i++) {
            match = match || this.ingredients.get(i).test(container.getStack(i));
        }

        return match;
    }

    @Override
    public ItemStack craft(SimpleInventory inventory, DynamicRegistryManager dynamicRegistryManager) {
        return output;
    }

    @Override
    public boolean fits(int i, int j) {
        return i >= 6 && j >= 2;
    }

    @Override
    public ItemStack getOutput(DynamicRegistryManager registryAccess) {
        return output;
    }

    @Override
    public Identifier getId() {
        return null;
    }

    @Override
    public DefaultedList<Ingredient> getIngredients() {
        DefaultedList<Ingredient> list = DefaultedList.ofSize(this.ingredients.size());
        list.addAll(this.ingredients.stream().map(BrickIngredient::asIngredient).toList());
        return list;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return null;
    }

    @Override
    public RecipeType<?> getType() {
        return Type.INSTANCE;
    }

    public static class Type implements RecipeType<BrickAssemblyRecipe> {
        public static final Type INSTANCE = new Type();
        public static final String id = "brick_assembly";
    }

    public static class Serializer implements RecipeSerializer<BrickAssemblyRecipe> {
        public static final Serializer INSTANCE = new Serializer();
        public static final String id = "brick_assembly";

        @Override
        public BrickAssemblyRecipe read(Identifier id, JsonObject json) {
            return null;
        }

        @Override
        public BrickAssemblyRecipe read(Identifier id, PacketByteBuf packetByteBuf) {
            return null;
        }

        @Override
        public void write(PacketByteBuf packetByteBuf, BrickAssemblyRecipe recipe) {

        }
    }
}
