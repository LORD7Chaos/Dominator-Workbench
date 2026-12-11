package com.lord.dominatorworkbench.container.universe;

import com.lord.dominatorworkbench.recipes.universe.DominatorRecipesUniverse;
import com.lord.dominatorworkbench.tileentity.TileEntityDominatorWorkbenchUniverse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.*;
import net.minecraft.item.ItemStack;
import com.lord.dominatorworkbench.portable.WorkbenchContainerBase;

public class ContainerDominatorWorkbenchUniverse extends WorkbenchContainerBase {

    private final TileEntityDominatorWorkbenchUniverse tile;
    private final EntityPlayer player;

    public ContainerDominatorWorkbenchUniverse(InventoryPlayer playerInventory, TileEntityDominatorWorkbenchUniverse tile) {
        super(tile);
        this.tile = tile;
        this.player = playerInventory.player;

        this.addSlotToContainer(new SlotCraftingDominatorUniverse(player, tile, tile, 225, 318, 134) {
            @Override
            public ItemStack onTake(EntityPlayer thePlayer, ItemStack stack) {
                ItemStack result = super.onTake(thePlayer, stack);
                updateCraftingResult();
                return result;
            }
        });

        for (int y = 0; y < 15; y++) {
            for (int x = 0; x < 15; x++) {
                this.addSlotToContainer(new Slot(tile, x + y * 15, 12 + x * 18, 8 + y * 18) {
                    @Override
                    public boolean isItemValid(ItemStack stack) {
                        return allowIngredient(stack) && super.isItemValid(stack);
                    }

                    @Override
                    public void onSlotChanged() {
                        super.onSlotChanged();
                        updateCraftingResult();
                    }
                });
            }
        }

        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 9; x++) {
                this.addSlotToContainer(playerSlot(playerInventory, x + y * 9 + 9, 93 + x * 18, 282 + y * 18));
            }
        }

        for (int x = 0; x < 9; x++) {
            this.addSlotToContainer(playerSlot(playerInventory, x, 93 + x * 18, 340));
        }

        updateCraftingResult();
    }

    private void updateCraftingResult() {
        if (!tile.getWorld().isRemote) {
            InventoryCrafting craftMatrix = new InventoryCrafting(new Container() {
                @Override
                public boolean canInteractWith(EntityPlayer playerIn) {
                    return false;
                }
            }, 15, 15);

            for (int i = 0; i < 225; i++) {
                craftMatrix.setInventorySlotContents(i, tile.getStackInSlot(i));
            }

            ItemStack result = DominatorRecipesUniverse.findMatchingRecipe(craftMatrix, tile.getWorld());
            tile.setInventorySlotContents(225, result);
            detectAndSendChanges();
        }
    }

    @Override
    public void onCraftMatrixChanged(IInventory inventoryIn) {
        updateCraftingResult();
        super.onCraftMatrixChanged(inventoryIn);
    }

    @Override
    public boolean canInteractWith(EntityPlayer playerIn) {
        return tile.isUsableByPlayer(playerIn);
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer playerIn, int index) {
        if (!allowTransfer(playerIn, index)) return ItemStack.EMPTY;
        Slot slot = inventorySlots.get(index);
        if (!slot.getHasStack()) return ItemStack.EMPTY;
        ItemStack existing = slot.getStack();
        ItemStack original = existing.copy();
        if (index == 0) {
            if (!canFitResult(existing, 226, 262) || !mergeItemStack(existing, 226, 262, true)) return ItemStack.EMPTY;
            slot.onSlotChange(existing, original);
            slot.putStack(ItemStack.EMPTY);
            slot.onTake(playerIn, original);
            return original;
        }
        if (index < 226) {
            if (!mergeItemStack(existing, 226, 262, false)) return ItemStack.EMPTY;
        } else {
            if (!allowIngredient(existing) || !mergeItemStack(existing, 1, 226, false)) return ItemStack.EMPTY;
        }
        if (existing.getCount() == original.getCount()) return ItemStack.EMPTY;
        if (existing.isEmpty()) slot.putStack(ItemStack.EMPTY);
        else slot.onSlotChanged();
        slot.onTake(playerIn, existing);
        return original;
    }
}