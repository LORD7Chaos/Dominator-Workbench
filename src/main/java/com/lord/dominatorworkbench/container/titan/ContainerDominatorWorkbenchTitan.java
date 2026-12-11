package com.lord.dominatorworkbench.container.titan;

import com.lord.dominatorworkbench.recipes.titan.DominatorRecipesTitan;
import com.lord.dominatorworkbench.tileentity.TileEntityDominatorWorkbenchTitan;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.*;
import net.minecraft.item.ItemStack;
import com.lord.dominatorworkbench.portable.WorkbenchContainerBase;

public class ContainerDominatorWorkbenchTitan extends WorkbenchContainerBase {

    private final TileEntityDominatorWorkbenchTitan tile;
    private final EntityPlayer player;

    public ContainerDominatorWorkbenchTitan(InventoryPlayer playerInventory, TileEntityDominatorWorkbenchTitan tile) {
        super(tile);
        this.tile = tile;
        this.player = playerInventory.player;

        
        this.addSlotToContainer(new SlotCraftingDominatorTitan(player, tile, tile, 81, 214, 79) {
            @Override
            public ItemStack onTake(EntityPlayer thePlayer, ItemStack stack) {
                ItemStack result = super.onTake(thePlayer, stack);
                updateCraftingResult();
                return result;
            }
        });

        
        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 9; x++) {
                final int slotX = x;
                final int slotY = y;
                this.addSlotToContainer(new Slot(tile, x + y * 9, 14 + x * 18, 8 + y * 18) {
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
                this.addSlotToContainer(playerSlot(playerInventory, x + y * 9 + 9, 42 + x * 18, 174 + y * 18));
            }
        }

        
        for (int x = 0; x < 9; x++) {
            this.addSlotToContainer(playerSlot(playerInventory, x, 42 + x * 18, 232));
        }

        updateCraftingResult();
    }

    private void updateCraftingResult() {
        if (!tile.getWorld().isRemote) {
            InventoryCrafting craftMatrix = new InventoryCrafting(new Container() {
                @Override
                public boolean canInteractWith(EntityPlayer playerIn) { return false; }
            }, 9, 9);

            for (int i = 0; i < 81; i++) {
                craftMatrix.setInventorySlotContents(i, tile.getStackInSlot(i));
            }

            ItemStack result = DominatorRecipesTitan.findMatchingRecipe(craftMatrix, tile.getWorld());
            tile.setInventorySlotContents(81, result);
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
            if (!canFitResult(existing, 82, 118) || !mergeItemStack(existing, 82, 118, true)) return ItemStack.EMPTY;
            slot.onSlotChange(existing, original);
            slot.putStack(ItemStack.EMPTY);
            slot.onTake(playerIn, original);
            return original;
        }
        if (index < 82) {
            if (!mergeItemStack(existing, 82, 118, false)) return ItemStack.EMPTY;
        } else {
            if (!allowIngredient(existing) || !mergeItemStack(existing, 1, 82, false)) return ItemStack.EMPTY;
        }
        if (existing.getCount() == original.getCount()) return ItemStack.EMPTY;
        if (existing.isEmpty()) slot.putStack(ItemStack.EMPTY);
        else slot.onSlotChanged();
        slot.onTake(playerIn, existing);
        return original;
    }
}