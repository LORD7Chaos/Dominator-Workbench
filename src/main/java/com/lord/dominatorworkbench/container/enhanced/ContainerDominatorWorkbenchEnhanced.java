package com.lord.dominatorworkbench.container.enhanced;

import com.lord.dominatorworkbench.recipes.enhanced.DominatorRecipesEnhanced;
import com.lord.dominatorworkbench.tileentity.TileEntityDominatorWorkbenchEnhanced;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.*;
import net.minecraft.item.ItemStack;
import com.lord.dominatorworkbench.portable.WorkbenchContainerBase;

public class ContainerDominatorWorkbenchEnhanced extends WorkbenchContainerBase {

    private final TileEntityDominatorWorkbenchEnhanced tile;
    private final EntityPlayer player;

    public ContainerDominatorWorkbenchEnhanced(InventoryPlayer playerInventory, TileEntityDominatorWorkbenchEnhanced tile) {
        super(tile);
        this.tile = tile;
        this.player = playerInventory.player;

        
        this.addSlotToContainer(new SlotCraftingDominatorEnhanced(player, tile, tile, 25, 142, 54) {
            @Override
            public ItemStack onTake(EntityPlayer thePlayer, ItemStack stack) {
                ItemStack result = super.onTake(thePlayer, stack);
                updateCraftingResult();
                return result;
            }
        });

        
        for (int y = 0; y < 5; y++) {
            for (int x = 0; x < 5; x++) {
                final int slotX = x;
                final int slotY = y;
                this.addSlotToContainer(new Slot(tile, x + y * 5, 14 + x * 18, 18 + y * 18) {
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
                this.addSlotToContainer(playerSlot(playerInventory, x + y * 9 + 9, 8 + x * 18, 124 + y * 18));
            }
        }

        
        for (int x = 0; x < 9; x++) {
            this.addSlotToContainer(playerSlot(playerInventory, x, 8 + x * 18, 182));
        }

        updateCraftingResult();
    }

    private void updateCraftingResult() {
        if (!tile.getWorld().isRemote) {
            InventoryCrafting craftMatrix = new InventoryCrafting(new Container() {
                @Override
                public boolean canInteractWith(EntityPlayer playerIn) { return false; }
            }, 5, 5);

            for (int i = 0; i < 25; i++) {
                craftMatrix.setInventorySlotContents(i, tile.getStackInSlot(i));
            }

            ItemStack result = DominatorRecipesEnhanced.findMatchingRecipe(craftMatrix, tile.getWorld());
            tile.setInventorySlotContents(25, result);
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
            if (!canFitResult(existing, 26, 62) || !mergeItemStack(existing, 26, 62, true)) return ItemStack.EMPTY;
            slot.onSlotChange(existing, original);
            slot.putStack(ItemStack.EMPTY);
            slot.onTake(playerIn, original);
            return original;
        }
        if (index < 26) {
            if (!mergeItemStack(existing, 26, 62, false)) return ItemStack.EMPTY;
        } else {
            if (!allowIngredient(existing) || !mergeItemStack(existing, 1, 26, false)) return ItemStack.EMPTY;
        }
        if (existing.getCount() == original.getCount()) return ItemStack.EMPTY;
        if (existing.isEmpty()) slot.putStack(ItemStack.EMPTY);
        else slot.onSlotChanged();
        slot.onTake(playerIn, existing);
        return original;
    }
}