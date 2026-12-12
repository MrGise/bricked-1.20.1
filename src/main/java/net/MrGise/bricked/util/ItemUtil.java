package net.MrGise.bricked.util;

import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;

public class ItemUtil {
    private final String modid;

    public ItemUtil(String modid) {
        this.modid = modid;
    }

    public ItemStack toStack(ItemConvertible item) {
        return item.asItem().getDefaultStack();
    }
}
