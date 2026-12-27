package appeng.parts.reporting;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import appeng.api.implementations.parts.IMonitorPart;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.parts.IPartItem;
import appeng.api.parts.IPartModel;
import appeng.parts.AEBasePart;

public abstract class AbstractReportingPart extends AEBasePart implements IMonitorPart {
    protected AbstractReportingPart(IPartItem<?> partItem, boolean requireChannel) {
        super(partItem);
    }

    public final void getBoxes(IPartCollisionHelper bch) {
    }

    public void readFromNBT(CompoundTag data, HolderLookup.Provider registries) {
    }

    public void writeToNBT(CompoundTag data, HolderLookup.Provider registries) {
    }

    public boolean onUseWithoutItem(Player player, Vec3 pos) {
        throw new AssertionError();
    }

    protected IPartModel selectModel(IPartModel offModels, IPartModel onModels, IPartModel hasChannelModels) {
        throw new AssertionError();
    }

    public abstract boolean isLightSource();
}
