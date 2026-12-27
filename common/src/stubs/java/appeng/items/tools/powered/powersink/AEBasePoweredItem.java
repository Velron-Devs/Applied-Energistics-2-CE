package appeng.items.tools.powered.powersink;

import java.util.List;
import java.util.function.DoubleSupplier;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import appeng.api.config.AccessRestriction;
import appeng.api.config.Actionable;
import appeng.api.implementations.items.IAEItemPowerStorage;
import appeng.items.AEBaseItem;

public abstract class AEBasePoweredItem extends AEBaseItem implements IAEItemPowerStorage {
    public AEBasePoweredItem(DoubleSupplier powerCapacity, Properties props) {
        super(props);
    }

    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines,
            TooltipFlag advancedTooltips) {
    }

    public void addToMainCreativeTab(CreativeModeTab.ItemDisplayParameters parameters, CreativeModeTab.Output output) {
    }

    public double injectAEPower(ItemStack stack, double amount, Actionable mode) {
        throw new AssertionError();
    }

    public double extractAEPower(ItemStack stack, double amount, Actionable mode) {
        throw new AssertionError();
    }

    public double getAEMaxPower(ItemStack stack) {
        throw new AssertionError();
    }

    protected final void setAEMaxPowerMultiplier(ItemStack stack, int multiplier) {
    }

    public double getAECurrentPower(ItemStack is) {
        throw new AssertionError();
    }

    public AccessRestriction getPowerFlow(ItemStack is) {
        throw new AssertionError();
    }
}
