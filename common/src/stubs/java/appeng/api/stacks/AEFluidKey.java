package appeng.api.stacks;

import java.util.List;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;

public final class AEFluidKey extends AEKey {
    public static MapCodec<AEFluidKey> MAP_CODEC;

    public static int AMOUNT_BUCKET;
    public static int AMOUNT_BLOCK;

    public static AEFluidKey of(Fluid fluid) {
        throw new AssertionError();
    }

    public static AEFluidKey of(Fluid fluid, DataComponentPatch components) {
        throw new AssertionError();
    }

    public AEKeyType getType() {
        throw new AssertionError();
    }

    public AEFluidKey dropSecondary() {
        throw new AssertionError();
    }

    public static AEFluidKey fromTag(HolderLookup.Provider registries, CompoundTag tag) {
        throw new AssertionError();
    }

    public CompoundTag toTag(HolderLookup.Provider registries) {
        throw new AssertionError();
    }

    public Object getPrimaryKey() {
        throw new AssertionError();
    }

    public ResourceLocation getId() {
        throw new AssertionError();
    }

    public void addDrops(long amount, List<ItemStack> drops, Level level, BlockPos pos) {
    }

    protected Component computeDisplayName() {
        throw new AssertionError();
    }

    public boolean isTagged(TagKey<?> tag) {
        throw new AssertionError();
    }

    public boolean hasComponents() {
        throw new AssertionError();
    }

    public DataComponentPatch getComponentsPatch() {
        throw new AssertionError();
    }

    public Fluid getFluid() {
        throw new AssertionError();
    }

    public void writeToPacket(RegistryFriendlyByteBuf data) {
    }

    public static AEFluidKey fromPacket(RegistryFriendlyByteBuf data) {
        throw new AssertionError();
    }

}
