package net.MrGise.bricked.content.server.data.recipe.component;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import net.MrGise.bricked.content.registry.BrickedRegistries;
import net.MrGise.bricked.content.registry.values.Brick;
import net.MrGise.bricked.content.registry.values.BrickType;
import net.MrGise.bricked.content.server.data.recipe.BrickAssemblyRecipe;
import net.MrGise.bricked.util.BrickUtil;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.JsonHelper;

import java.util.Arrays;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class BrickIngredient {
    public static BrickIngredient EMPTY = new BrickIngredient(null, 0);

    private final BrickType type;
    private final int count;

    public BrickIngredient(BrickType type, int count) {
        this.type = type;
        this.count = count;
    }

    public static BrickIngredient fromPacket(PacketByteBuf buf) {
        return new BrickIngredient(BrickUtil.getTypeOf(buf.readIdentifier()), buf.readInt());
    }

    public boolean test(ItemStack stack) {
        Brick stackBrick = BrickUtil.getBrick(stack);
        return BrickUtil.isRegistered(stack) && stack.getCount() >= this.count && stackBrick.isValidType(this.type);
    }

    public Ingredient asIngredient() {
        ItemStack[] validItems = BrickedRegistries.BRICK.stream().filter(brick -> brick.isValidType(this.type))
                .flatMap(brick -> Arrays.stream(brick.brick().getMatchingStacks()))
                .map(stack -> {
                    ItemStack copy = stack.copy();
                    copy.setCount(this.count);
                    return copy;
                }).toArray(ItemStack[]::new);
        return Ingredient.ofStacks(validItems);
    }

    public static BrickIngredient fromJson(JsonElement element) {
        if (element != null && !element.isJsonNull()) {
            if (element.isJsonObject()) {
                return fromJsonObject(element.getAsJsonObject());
            } else {
                throw new JsonSyntaxException("Expected brick ingredient to be a singular object");
            }
        } else {
            throw new JsonSyntaxException("Brick ingredient cannot be null");
        }
    }

    private static BrickIngredient fromJsonObject(JsonObject object) {
        if (object.has("type") && object.has("count")) {
            BrickType type = BrickAssemblyRecipe.getBrickType(object);
            int count = BrickAssemblyRecipe.getCount(object);
            return new BrickIngredient(type, count);
        } else {
            throw new JsonSyntaxException("A brick ingredient has to have both a type and a count");
        }
    }

    public void write(PacketByteBuf buf) {
        buf.writeIdentifier(BrickUtil.getTypeId(this.type));
        buf.writeInt(this.count);
    }
}
