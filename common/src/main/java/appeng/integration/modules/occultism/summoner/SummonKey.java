package appeng.integration.modules.occultism.summoner;

import java.util.List;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.integration.modules.occultism.OccultismText;

/**
 * Lets the network craft a summon. It is only the result of the job: no storage ever gets one.
 */
public final class SummonKey extends AEKey {
    static final MapCodec<SummonKey> MAP_CODEC = SummonTarget.MAP_CODEC.xmap(SummonKey::new, SummonKey::getTarget);

    private final SummonTarget target;

    public SummonKey(SummonTarget target) {
        this.target = target;
    }

    public SummonTarget getTarget() {
        return target;
    }

    @Override
    public AEKeyType getType() {
        return SummonKeyType.INSTANCE;
    }

    @Override
    public AEKey dropSecondary() {
        return this;
    }

    @Override
    public CompoundTag toTag(HolderLookup.Provider registries) {
        return target.save();
    }

    @Override
    public Object getPrimaryKey() {
        // Compared by identity, so all of them share one
        return SummonKeyType.INSTANCE;
    }

    @Override
    public ResourceLocation getId() {
        return target.id();
    }

    @Override
    public void writeToPacket(RegistryFriendlyByteBuf data) {
        SummonTarget.STREAM_CODEC.encode(data, target);
    }

    @Override
    protected Component computeDisplayName() {
        return target.soul() ? OccultismText.SummonSoul.text(target.getDisplayName()) : target.getDisplayName();
    }

    @Override
    public void addDrops(long amount, List<ItemStack> drops, Level level, BlockPos pos) {
    }

    @Override
    public boolean hasComponents() {
        return false;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SummonKey key && key.target.equals(target);
    }

    @Override
    public int hashCode() {
        return target.hashCode();
    }

    @Override
    public String toString() {
        return "SummonKey[" + target + "]";
    }
}
