package com.lord.dominatorworkbench.portable;

import com.lord.dominatorworkbench.items.ItemPortableWorkbench;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public abstract class WorkbenchContainerBase extends Container {
    private final IInventory workbenchInventory;
    private final PortableWorkbenchHelper session;

    protected WorkbenchContainerBase(IInventory inventory) {
        this.workbenchInventory = inventory;
        this.session = inventory instanceof PortableInventory ? ((PortableInventory) inventory).getPortableSession() : null;
    }

    protected Slot playerSlot(InventoryPlayer inventory, int index, int x, int y) {
        if (session != null && index == session.getSlot()) {
            return new Slot(inventory, index, x, y) {
                @Override public boolean canTakeStack(EntityPlayer player) { return false; }
                @Override public boolean isItemValid(ItemStack stack) { return false; }
            };
        }
        return new Slot(inventory, index, x, y);
    }

    private boolean isLocked(Slot slot) {
        return session != null && slot.inventory instanceof InventoryPlayer && slot.getSlotIndex() == session.getSlot();
    }

    protected boolean allowIngredient(ItemStack stack) {
        return session == null || !(stack.getItem() instanceof ItemPortableWorkbench);
    }

    protected boolean allowTransfer(EntityPlayer player, int index) {
        return index >= 0 && index < inventorySlots.size() && !isLocked(inventorySlots.get(index))
                && (session == null || session.isUsableBy(player));
    }

    @Override
    public ItemStack slotClick(int slotId, int dragType, ClickType clickType, EntityPlayer player) {
        if (session != null) {
            if (!session.isUsableBy(player)) return ItemStack.EMPTY;
            if (slotId >= 0 && slotId < inventorySlots.size() && isLocked(inventorySlots.get(slotId))) return ItemStack.EMPTY;
            if (clickType == ClickType.SWAP && dragType == session.getSlot()) return ItemStack.EMPTY;
        }
        return super.slotClick(slotId, dragType, clickType, player);
    }

    @Override
    public boolean canMergeSlot(ItemStack stack, Slot slot) {
        return slot.slotNumber != 0 && !isLocked(slot) && super.canMergeSlot(stack, slot);
    }

    @Override
    public boolean canDragIntoSlot(Slot slot) {
        return slot.slotNumber != 0 && !isLocked(slot) && super.canDragIntoSlot(slot);
    }

    protected boolean canFitResult(ItemStack stack, int start, int end) {
        int remaining = stack.getCount();
        for (int i = start; i < end; i++) {
            Slot slot = inventorySlots.get(i);
            if (isLocked(slot) || !slot.isItemValid(stack)) continue;
            ItemStack existing = slot.getStack();
            int limit = Math.min(slot.getSlotStackLimit(), stack.getMaxStackSize());
            if (existing.isEmpty()) remaining -= limit;
            else if (ItemStack.areItemsEqual(existing, stack) && ItemStack.areItemStackTagsEqual(existing, stack)) {
                remaining -= Math.max(0, limit - existing.getCount());
            }
            if (remaining <= 0) return true;
        }
        return false;
    }

    @Override
    public void onContainerClosed(EntityPlayer player) {
        super.onContainerClosed(player);
        if (session != null) session.save(workbenchInventory);
    }
}
