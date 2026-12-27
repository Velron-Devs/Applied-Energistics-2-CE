package appeng.api.stacks;

import java.util.List;

import com.mojang.serialization.Codec;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;

public record GenericStack(AEKey what, long amount) {
    @ApiStatus.Internal
    public static final String AMOUNT_FIELD = "#";
    public static Codec<GenericStack> CODEC;
    public static StreamCodec<RegistryFriendlyByteBuf, GenericStack> STREAM_CODEC;
    public static Codec<List<@Nullable GenericStack>> FAULT_TOLERANT_NULLABLE_LIST_CODEC;
    public static Codec<List<GenericStack>> FAULT_TOLERANT_LIST_CODEC;

    @Nullable
    public static GenericStack readBuffer(RegistryFriendlyByteBuf buffer) {
        throw new AssertionError();
    }

    public static void writeBuffer(@Nullable GenericStack stack, RegistryFriendlyByteBuf buffer) {
    }

    @Nullable
    public static GenericStack readTag(HolderLookup.Provider registries, CompoundTag tag) {
        throw new AssertionError();
    }

    public static CompoundTag writeTag(HolderLookup.Provider registries, @Nullable GenericStack stack) {
        throw new AssertionError();
    }

    @Nullable
    public static GenericStack fromItemStack(ItemStack stack) {
        throw new AssertionError();
    }

    public static long getStackSizeOrZero(@Nullable GenericStack stack) {
        throw new AssertionError();
    }

    public static ItemStack wrapInItemStack(@Nullable GenericStack stack) {
        throw new AssertionError();
    }

    public static ItemStack wrapInItemStack(AEKey what, long amount) {
        throw new AssertionError();
    }

    public static boolean isWrapped(ItemStack stack) {
        throw new AssertionError();
    }

    public static GenericStack unwrapItemStack(ItemStack stack) {
        throw new AssertionError();
    }

}
