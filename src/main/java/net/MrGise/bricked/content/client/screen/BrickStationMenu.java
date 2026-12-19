package net.MrGise.bricked.content.client.screen;

import net.MrGise.bricked.content.block.BrickedBlocks;
import net.MrGise.bricked.content.server.data.recipe.BrickAssemblyRecipe;
import net.MrGise.bricked.util.BrickUtil;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.Property;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.screen.slot.Slot;
import java.util.ArrayList;
import java.util.List;

public class BrickStationMenu extends ScreenHandler {
    private final Inventory input;
    private final CraftingResultInventory output = new CraftingResultInventory();
    private final ScreenHandlerContext access;
    private final int col1 = 6;
    private final int row1 = 14;
    private final int rowDiff = 31;
    private final int colDiff = 19;
    private final int colDiffMid = 33;
    private final int playerInvOffX = 20;
    private final int playerInvOffY = 118;
    private final int slotSize = 18;
    private List<BrickAssemblyRecipe> recipes;
    private final Property selectedRecipeIndex;

    public BrickStationMenu(int i, PlayerInventory inventory) {
        this(i, inventory, ScreenHandlerContext.EMPTY);
    }

    public BrickStationMenu(int id, PlayerInventory inventory, ScreenHandlerContext access) {
        super(BrickedMenuTypes.BRICK_STATION , id);
        this.selectedRecipeIndex = Property.create();
        this.recipes = new ArrayList<>();
        this.access = access;
        input = new SimpleInventory(7) {
            @Override
            public void markDirty() {
                super.markDirty();
                BrickStationMenu.this.onContentChanged(this);
            }
        };
        checkSize(this.input, 16);

        int colNum = 6;
        int index = 0;
        for (int i = 0; i < colNum; i++) {
            int u = col1 + i * colDiff;
            if (i >= colNum / 2) u = col1 + ((i - 1) * colDiff) + colDiffMid;
            int v = row1;
            if (i < 3) for (int j = 0; j < switch (i) {
                case 0 -> 5;
                case 1 -> 3;
                default -> throw new IllegalStateException("Unexpected value: " + i);
            }; j++) {
                v += j * rowDiff;
                this.addSlot(new Slot(this.input, index, u, v));
                index++;
            }
            else for (int j = 2; j < 5; j++) {
                v += j * rowDiff;
                this.addSlot(new Slot(this.input, index, u, v));
                index++;
            }
        }

        this.addSlot(new Slot(this.input, 16, 36, 15));

        this.addSlot(new ResultSlot(this.output, 0, 163, 33));

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new BrickSlot(inventory, col + row * 9 + 9, playerInvOffX + col * slotSize, playerInvOffY + row * slotSize));
            }
        }

        for (int col = 0; col < 9; col++) {
            this.addSlot(new BrickSlot(inventory, col, playerInvOffX + col * slotSize, 178));
        }

    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int index) {
        ItemStack stack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot != null && slot.hasStack()) {
            ItemStack slotStack = slot.getStack();
            stack = slotStack.copy();
            int resultSlotIndex = this.input.size() + 1;
            int invStartIndex = this.input.size();

            if (index == resultSlotIndex) {
                if (!this.insertItem(slotStack, invStartIndex, this.slots.size(), false)) {
                    return ItemStack.EMPTY;
                }
                slot.onQuickTransfer(slotStack, stack);
            } else if (index < resultSlotIndex) {
                if (!this.insertItem(slotStack, invStartIndex, this.slots.size(), false)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.insertItem(slotStack, 0, resultSlotIndex, false)) {
                return ItemStack.EMPTY;
            }

            if (slotStack.isEmpty()) {
                slot.setStack(ItemStack.EMPTY);
            } else {
                slot.markDirty();
            }

            slot.onTakeItem(player, slotStack);
        }
        return stack;
    }

    @Override
    public void onContentChanged(Inventory inventory) {
        super.onContentChanged(inventory);
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return canUse(this.access, player, BrickedBlocks.BRICK_STATION);
    }

    @Override
    public void onClosed(PlayerEntity player) {
        super.onClosed(player);
        this.access.run(((level, pos) -> this.dropInventory(player, this.input)));
    }

    private class ResultSlot extends Slot {
        public ResultSlot(Inventory inventory, int index, int x, int y) {
            super(inventory, index, x, y);
        }

        @Override
        public boolean canInsert(ItemStack itemStack) {
            return false;
        }
    }

    public class BrickSlot extends Slot {
        public BrickSlot(Inventory inventory, int index, int x, int y) {
            super(inventory, index, x, y);
        }

        @Override
        public boolean canInsert(ItemStack itemStack) {
            return BrickUtil.isRegistered(itemStack);
        }
    }

    public int getRecipeNum() {
        return this.recipes.size();
    }
}
