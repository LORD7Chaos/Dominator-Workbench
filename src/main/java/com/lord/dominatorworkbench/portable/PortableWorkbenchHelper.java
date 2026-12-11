package com.lord.dominatorworkbench.portable;

import com.lord.dominatorworkbench.items.ItemPortableWorkbench;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;

public final class PortableWorkbenchHelper {
    private static final String INVENTORY_TAG = "PortableWorkbenchInventory";
    private final EntityPlayer owner;
    private final int slot;
    private final ItemStack workbench;
    private boolean loading;

    public PortableWorkbenchHelper(EntityPlayer owner, EnumHand hand) {
        this.owner = owner;
        this.slot = hand == EnumHand.OFF_HAND ? 40 : owner.inventory.currentItem;
        this.workbench = owner.getHeldItem(hand);
    }

    public int getSlot() { return slot; }

    public boolean isUsableBy(EntityPlayer player) {
        return player == owner && (owner.world.isRemote ||
                (!workbench.isEmpty() && workbench.getItem() instanceof ItemPortableWorkbench
                        && owner.inventory.getStackInSlot(slot) == workbench
                        && (slot == 40 || owner.inventory.currentItem == slot)));
    }

    public void load(IInventory inventory) {
        if (!workbench.hasTagCompound()) return;
        NBTTagCompound root = workbench.getTagCompound();
        if (root == null || !root.hasKey(INVENTORY_TAG, 10)) return;
        NonNullList<ItemStack> items = NonNullList.withSize(inventory.getSizeInventory(), ItemStack.EMPTY);
        ItemStackHelper.loadAllItems(root.getCompoundTag(INVENTORY_TAG), items);
        loading = true;
        try {
            for (int i = 0; i < inventory.getSizeInventory() - 1; i++) {
                inventory.setInventorySlotContents(i, items.get(i));
            }
        } finally {
            loading = false;
        }
    }

    public void save(IInventory inventory) {
        if (loading || owner.world.isRemote || workbench.isEmpty()
                || workbench.getItem() != com.lord.dominatorworkbench.DominatorWorkbenchMod.portableWorkbench) return;
        NonNullList<ItemStack> items = NonNullList.withSize(inventory.getSizeInventory() - 1, ItemStack.EMPTY);
        boolean empty = true;
        for (int i = 0; i < items.size(); i++) {
            ItemStack stack = inventory.getStackInSlot(i);
            items.set(i, stack.copy());
            if (!stack.isEmpty()) empty = false;
        }
        NBTTagCompound root = workbench.getTagCompound();
        if (empty) {
            if (root != null) {
                root.removeTag(INVENTORY_TAG);
                if (root.isEmpty()) workbench.setTagCompound(null);
            }
        } else {
            if (root == null) root = new NBTTagCompound();
            root.setTag(INVENTORY_TAG, ItemStackHelper.saveAllItems(new NBTTagCompound(), items));
            workbench.setTagCompound(root);
        }
        owner.inventory.markDirty();
    }
}
