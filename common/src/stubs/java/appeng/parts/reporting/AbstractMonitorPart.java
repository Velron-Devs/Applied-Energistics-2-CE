package appeng.parts.reporting;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.Vec3;

import appeng.api.implementations.parts.IStorageMonitorPart;
import appeng.api.parts.IPartItem;
import appeng.api.parts.IPartModel;
import appeng.api.stacks.AEKey;

public abstract class AbstractMonitorPart extends AbstractDisplayPart implements IStorageMonitorPart {
    public AbstractMonitorPart(IPartItem<?> partItem, boolean requireChannel) {
        super(partItem, requireChannel);
    }

    public boolean onUseWithoutItem(Player player, Vec3 pos) {
        throw new AssertionError();
    }

    public boolean onUseItemOn(ItemStack heldItem, Player player, InteractionHand hand, Vec3 pos) {
        throw new AssertionError();
    }

    @Nullable
    public AEKey getDisplayed() {
        throw new AssertionError();
    }

    public long getAmount() {
        throw new AssertionError();
    }

    public boolean canCraft() {
        throw new AssertionError();
    }

    public boolean isLocked() {
        throw new AssertionError();
    }

    public boolean showNetworkInfo(UseOnContext context) {
        throw new AssertionError();
    }

    protected IPartModel selectModel(IPartModel off, IPartModel on, IPartModel hasChannel, IPartModel lockedOff,
            IPartModel lockedOn, IPartModel lockedHasChannel) {
        throw new AssertionError();
    }
}
