package com.lord.dominatorworkbench.portable;

import com.lord.dominatorworkbench.tileentity.TileEntityDominatorWorkbenchEnhanced;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;

public class PortableTileEntityDominatorWorkbenchEnhanced extends TileEntityDominatorWorkbenchEnhanced implements PortableInventory {
    private final EntityPlayer owner;
    private final PortableWorkbenchHelper session;

    public PortableTileEntityDominatorWorkbenchEnhanced(EntityPlayer owner, EnumHand hand) {
        this.owner = owner;
        this.session = new PortableWorkbenchHelper(owner, hand);
        this.session.load(this);
    }

    @Override
    public PortableWorkbenchHelper getPortableSession() { return session; }

    @Override
    public boolean isUsableByPlayer(EntityPlayer player) { return session.isUsableBy(player); }

    @Override
    public World getWorld() { return owner.world; }

    @Override
    public void markDirty() { if (session != null) session.save(this); }
}
