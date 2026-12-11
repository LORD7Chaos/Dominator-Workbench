package com.lord.dominatorworkbench.gui;

import com.lord.dominatorworkbench.automation.GuiAutoWorkbench;
import com.lord.dominatorworkbench.automation.TileAutoWorkbench;
import com.lord.dominatorworkbench.container.basic.ContainerDominatorWorkbenchBasic;
import com.lord.dominatorworkbench.container.dominator.ContainerDominatorWorkbench;
import com.lord.dominatorworkbench.container.enhanced.ContainerDominatorWorkbenchEnhanced;
import com.lord.dominatorworkbench.container.master.ContainerDominatorWorkbenchMaster;
import com.lord.dominatorworkbench.container.omega.ContainerDominatorWorkbenchOmega;
import com.lord.dominatorworkbench.container.titan.ContainerDominatorWorkbenchTitan;
import com.lord.dominatorworkbench.container.universe.ContainerDominatorWorkbenchUniverse;
import com.lord.dominatorworkbench.portable.*;
import com.lord.dominatorworkbench.tileentity.*;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import com.lord.dominatorworkbench.items.ItemPortableWorkbench;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler {

    public static final int DOMINATOR_WORKBENCH_BASIC_GUI = 0;
    public static final int DOMINATOR_WORKBENCH_ENHANCED_GUI = 1;
    public static final int DOMINATOR_WORKBENCH_MASTER_GUI = 2;
    public static final int DOMINATOR_WORKBENCH_TITAN_GUI = 3;
    public static final int DOMINATOR_WORKBENCH_GUI = 4;
    public static final int DOMINATOR_WORKBENCH_OMEGA_GUI = 5;
    public static final int DOMINATOR_WORKBENCH_UNIVERSE_GUI = 6;
    public static final int PORTABLE_WORKBENCH_GUI_START = 200;

    @Override
    public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        if (ID >= PORTABLE_WORKBENCH_GUI_START && ID < PORTABLE_WORKBENCH_GUI_START + 7) {
            return getPortableServerGuiElement(ID, player, x);
        }

        BlockPos pos = new BlockPos(x, y, z);
        TileEntity te = world.getTileEntity(pos);

        if (ID >= 100 && ID <= 106 && te instanceof TileAutoWorkbench
                && ((TileAutoWorkbench) te).getTier() == ID - 100) {
            return new com.lord.dominatorworkbench.automation.ContainerAutoWorkbench(player.inventory, (TileAutoWorkbench) te);
        }
        switch (ID) {
            case DOMINATOR_WORKBENCH_BASIC_GUI:
                if (te instanceof TileEntityDominatorWorkbenchBasic) {
                    return new ContainerDominatorWorkbenchBasic(player.inventory, (TileEntityDominatorWorkbenchBasic) te);
                }
                break;
            case DOMINATOR_WORKBENCH_ENHANCED_GUI:
                if (te instanceof TileEntityDominatorWorkbenchEnhanced) {
                    return new ContainerDominatorWorkbenchEnhanced(player.inventory, (TileEntityDominatorWorkbenchEnhanced) te);
                }
                break;
            case DOMINATOR_WORKBENCH_MASTER_GUI:
                if (te instanceof TileEntityDominatorWorkbenchMaster) {
                    return new ContainerDominatorWorkbenchMaster(player.inventory, (TileEntityDominatorWorkbenchMaster) te);
                }
                break;
            case DOMINATOR_WORKBENCH_TITAN_GUI:
                if (te instanceof TileEntityDominatorWorkbenchTitan) {
                    return new ContainerDominatorWorkbenchTitan(player.inventory, (TileEntityDominatorWorkbenchTitan) te);
                }
                break;
            case DOMINATOR_WORKBENCH_GUI:
                if (te instanceof TileEntityDominatorWorkbench) {
                    return new ContainerDominatorWorkbench(player.inventory, (TileEntityDominatorWorkbench) te);
                }
                break;
            case DOMINATOR_WORKBENCH_OMEGA_GUI:
                if (te instanceof TileEntityDominatorWorkbenchOmega) {
                    return new ContainerDominatorWorkbenchOmega(player.inventory, (TileEntityDominatorWorkbenchOmega) te);
                }
                break;
            case DOMINATOR_WORKBENCH_UNIVERSE_GUI:
                if (te instanceof TileEntityDominatorWorkbenchUniverse) {
                    return new ContainerDominatorWorkbenchUniverse(player.inventory, (TileEntityDominatorWorkbenchUniverse) te);
                }
                break;
        }
        return null;
    }

    @Override
    public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        if (ID >= PORTABLE_WORKBENCH_GUI_START && ID < PORTABLE_WORKBENCH_GUI_START + 7) {
            return getPortableClientGuiElement(ID, player, x);
        }

        BlockPos pos = new BlockPos(x, y, z);
        TileEntity te = world.getTileEntity(pos);

        if (ID >= 100 && ID <= 106 && te instanceof TileAutoWorkbench
                && ((TileAutoWorkbench) te).getTier() == ID - 100) {
            return new GuiAutoWorkbench(player.inventory, (TileAutoWorkbench) te);
        }
        switch (ID) {
            case DOMINATOR_WORKBENCH_BASIC_GUI:
                if (te instanceof TileEntityDominatorWorkbenchBasic) {
                    return new GuiDominatorWorkbenchBasic(player.inventory, (TileEntityDominatorWorkbenchBasic) te);
                }
                break;
            case DOMINATOR_WORKBENCH_ENHANCED_GUI:
                if (te instanceof TileEntityDominatorWorkbenchEnhanced) {
                    return new GuiDominatorWorkbenchEnhanced(player.inventory, (TileEntityDominatorWorkbenchEnhanced) te);
                }
                break;
            case DOMINATOR_WORKBENCH_MASTER_GUI:
                if (te instanceof TileEntityDominatorWorkbenchMaster) {
                    return new GuiDominatorWorkbenchMaster(player.inventory, (TileEntityDominatorWorkbenchMaster) te);
                }
                break;
            case DOMINATOR_WORKBENCH_TITAN_GUI:
                if (te instanceof TileEntityDominatorWorkbenchTitan) {
                    return new GuiDominatorWorkbenchTitan(player.inventory, (TileEntityDominatorWorkbenchTitan) te);
                }
                break;
            case DOMINATOR_WORKBENCH_GUI:
                if (te instanceof TileEntityDominatorWorkbench) {
                    return new GuiDominatorWorkbench(player.inventory, (TileEntityDominatorWorkbench) te);
                }
                break;
            case DOMINATOR_WORKBENCH_OMEGA_GUI:
                if (te instanceof TileEntityDominatorWorkbenchOmega) {
                    return new GuiDominatorWorkbenchOmega(player.inventory, (TileEntityDominatorWorkbenchOmega) te);
                }
                break;
            case DOMINATOR_WORKBENCH_UNIVERSE_GUI:
                if (te instanceof TileEntityDominatorWorkbenchUniverse) {
                    return new GuiDominatorWorkbenchUniverse(player.inventory, (TileEntityDominatorWorkbenchUniverse) te);
                }
                break;
        }
        return null;
    }

    private EnumHand getHand(int x) {
        return x == 1 ? EnumHand.OFF_HAND : EnumHand.MAIN_HAND;
    }

    private Object getPortableServerGuiElement(int ID, EntityPlayer player, int x) {
        EnumHand hand = getHand(x);
        ItemStack held = player.getHeldItem(hand);
        if (held.isEmpty() || !(held.getItem() instanceof ItemPortableWorkbench)
                || held.getMetadata() != ID - PORTABLE_WORKBENCH_GUI_START) return null;
        switch (ID - PORTABLE_WORKBENCH_GUI_START) {
            case 0:
                return new ContainerDominatorWorkbenchBasic(player.inventory, new PortableTileEntityDominatorWorkbenchBasic(player, hand));
            case 1:
                return new ContainerDominatorWorkbenchEnhanced(player.inventory, new PortableTileEntityDominatorWorkbenchEnhanced(player, hand));
            case 2:
                return new ContainerDominatorWorkbenchMaster(player.inventory, new PortableTileEntityDominatorWorkbenchMaster(player, hand));
            case 3:
                return new ContainerDominatorWorkbenchTitan(player.inventory, new PortableTileEntityDominatorWorkbenchTitan(player, hand));
            case 4:
                return new ContainerDominatorWorkbench(player.inventory, new PortableTileEntityDominatorWorkbench(player, hand));
            case 5:
                return new ContainerDominatorWorkbenchOmega(player.inventory, new PortableTileEntityDominatorWorkbenchOmega(player, hand));
            case 6:
                return new ContainerDominatorWorkbenchUniverse(player.inventory, new PortableTileEntityDominatorWorkbenchUniverse(player, hand));
            default:
                return null;
        }
    }

    private Object getPortableClientGuiElement(int ID, EntityPlayer player, int x) {
        EnumHand hand = getHand(x);
        ItemStack held = player.getHeldItem(hand);
        if (held.isEmpty() || !(held.getItem() instanceof ItemPortableWorkbench)
                || held.getMetadata() != ID - PORTABLE_WORKBENCH_GUI_START) return null;
        switch (ID - PORTABLE_WORKBENCH_GUI_START) {
            case 0:
                return new GuiDominatorWorkbenchBasic(player.inventory, new PortableTileEntityDominatorWorkbenchBasic(player, hand));
            case 1:
                return new GuiDominatorWorkbenchEnhanced(player.inventory, new PortableTileEntityDominatorWorkbenchEnhanced(player, hand));
            case 2:
                return new GuiDominatorWorkbenchMaster(player.inventory, new PortableTileEntityDominatorWorkbenchMaster(player, hand));
            case 3:
                return new GuiDominatorWorkbenchTitan(player.inventory, new PortableTileEntityDominatorWorkbenchTitan(player, hand));
            case 4:
                return new GuiDominatorWorkbench(player.inventory, new PortableTileEntityDominatorWorkbench(player, hand));
            case 5:
                return new GuiDominatorWorkbenchOmega(player.inventory, new PortableTileEntityDominatorWorkbenchOmega(player, hand));
            case 6:
                return new GuiDominatorWorkbenchUniverse(player.inventory, new PortableTileEntityDominatorWorkbenchUniverse(player, hand));
            default:
                return null;
        }
    }
}
