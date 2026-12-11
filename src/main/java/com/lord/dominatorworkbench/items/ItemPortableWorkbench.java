package com.lord.dominatorworkbench.items;

import com.lord.dominatorworkbench.DominatorWorkbenchMod;
import com.lord.dominatorworkbench.gui.GuiHandler;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;

public class ItemPortableWorkbench extends Item {
    private static final String[] NAMES = {"basic", "enhanced", "master", "titan", "dominator", "omega", "universe"};

    public ItemPortableWorkbench() {
        setRegistryName(DominatorWorkbenchMod.MODID, "portable_workbench");
        setTranslationKey("portable_workbench");
        setHasSubtypes(true);
        setMaxDamage(0);
        setMaxStackSize(1);
        setCreativeTab(DominatorWorkbenchMod.dominatorWorkbenchTab);
    }

    @Override
    public int getMetadata(int damage) {
        return Math.max(0, Math.min(6, damage));
    }

    @Override
    public String getTranslationKey(ItemStack stack) {
        return "item.portable_workbench." + NAMES[Math.max(0, Math.min(6, stack.getMetadata()))];
    }

    @Override
    public void getSubItems(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (tab == DominatorWorkbenchMod.dominatorWorkbenchTab || tab == CreativeTabs.SEARCH) {
            for (int tier = 0; tier < 7; tier++) {
                items.add(new ItemStack(this, 1, tier));
            }
        }
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.getHeldItem(hand);
        int tier = Math.max(0, Math.min(6, stack.getMetadata()));
        if (!world.isRemote) {
            player.openGui(DominatorWorkbenchMod.instance, GuiHandler.PORTABLE_WORKBENCH_GUI_START + tier, world,
                    hand == EnumHand.OFF_HAND ? 1 : 0, 0, 0);
        }
        return new ActionResult<>(EnumActionResult.SUCCESS, stack);
    }
}
