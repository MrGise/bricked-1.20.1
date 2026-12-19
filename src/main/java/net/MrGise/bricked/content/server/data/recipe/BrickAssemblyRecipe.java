package net.MrGise.bricked.content.server.data.recipe;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import net.MrGise.bricked.content.registry.BrickedRegistries;
import net.MrGise.bricked.content.registry.values.BrickType;
import net.MrGise.bricked.content.server.data.recipe.component.BrickIngredient;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.recipe.*;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.world.World;
import java.util.List;

public class BrickAssemblyRecipe implements Recipe<SimpleInventory> {
    private final Identifier id;
    private final ItemStack result;
    private final Ingredient base;
    private final List<BrickIngredient> ingredients;

    public BrickAssemblyRecipe(Identifier id, Ingredient base, List<BrickIngredient> ingredients, ItemStack result) {
        this.id = id;
        this.base = base;
        this.ingredients = ingredients;
        this.result = result;
    }

    @Override
    public boolean matches(SimpleInventory container, World world) {
        if (world.isClient()) return false;

        boolean match = false;

        for (int i = 0; i < this.ingredients.size(); i++) {
            match = match || this.ingredients.get(i).test(container.getStack(i));
        }

        return match;
    }

    @Override
    public ItemStack craft(SimpleInventory inventory, DynamicRegistryManager dynamicRegistryManager) {
        return result;
    }

    @Override
    public boolean fits(int i, int j) {
        return i >= 6 && j >= 2;
    }

    @Override
    public ItemStack getOutput(DynamicRegistryManager dynamicRegistryManager) {
        return null;
    }

    @Override
    public Identifier getId() {
        return this.id;
    }

    @Override
    public DefaultedList<Ingredient> getIngredients() {
        DefaultedList<Ingredient> list = DefaultedList.ofSize(this.ingredients.size() + 1);
        list.add(this.base);
        list.addAll(this.ingredients.stream().map(BrickIngredient::asIngredient).toList());
        return list;
    }

    public DefaultedList<BrickIngredient> getIngredientsB() {
        DefaultedList<BrickIngredient> list = DefaultedList.ofSize(this.ingredients.size());
        list.addAll(this.ingredients);
        return list;
    }

    public Ingredient getBase() {
        return this.base;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return Serializer.INSTANCE;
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
            ItemStack result = ShapedRecipe.outputFromJson(JsonHelper.getObject(json, "output"));

            JsonArray ingredients = JsonHelper.getArray(json, "ingredients");
            DefaultedList<BrickIngredient> inputs = DefaultedList.ofSize(16, BrickIngredient.EMPTY);

            for (int i = 0; i < inputs.size(); i++) {
                inputs.set(i, BrickIngredient.fromJson(ingredients.get(i)));
            }

            Ingredient base = Ingredient.fromJson(JsonHelper.getElement(json, "base"));

            return new BrickAssemblyRecipe(id, base, inputs, result);
        }

        @Override
        public BrickAssemblyRecipe read(Identifier id, PacketByteBuf buf) {
            DefaultedList<BrickIngredient> inputs = DefaultedList.ofSize(buf.readInt(), BrickIngredient.EMPTY);

            for (int i = 0; i < inputs.size(); i++) {
                inputs.set(i, BrickIngredient.fromPacket(buf));
            }

            Ingredient base = Ingredient.fromPacket(buf);

            ItemStack result = buf.readItemStack();
            return new BrickAssemblyRecipe(id, base, inputs, result);
        }

        @Override
        public void write(PacketByteBuf buf, BrickAssemblyRecipe recipe) {
            buf.writeInt(recipe.getIngredients().size());
            for (BrickIngredient ing : recipe.getIngredientsB()) {
                ing.write(buf);
            }
            recipe.getBase().write(buf);
            buf.writeItemStack(recipe.getOutput(null));
        }
    }

    public static BrickType getBrickType(JsonObject object) {
        String typeId = JsonHelper.getString(object, "type");
        return BrickedRegistries.BRICK_TYPE.getOrEmpty(Identifier.tryParse(typeId))
                .orElseThrow(() -> new JsonSyntaxException("Unknown brick type '" + typeId + "'"));
    }
    public static int getCount(JsonObject object) {
        return JsonHelper.getInt(object, "count");
    }
}
