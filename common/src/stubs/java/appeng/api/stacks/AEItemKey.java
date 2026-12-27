package appeng.api.stacks;

import java.util.List;

import com.mojang.serialization.MapCodec;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;

import appeng.api.storage.AEKeyFilter;

public final class AEItemKey extends AEKey {
    public static MapCodec<AEItemKey> MAP_CODEC;

    @Nullable
    public static AEItemKey of(ItemStack stack) {
        throw new AssertionError();
    }

    public static boolean matches(AEKey what, ItemStack itemStack) {
        throw new AssertionError();
    }

    public static boolean is(AEKey what) {
        throw new AssertionError();
    }

    public static AEKeyFilter filter() {
        throw new AssertionError();
    }

    public AEKeyType getType() {
        throw new AssertionError();
    }

    public AEItemKey dropSecondary() {
        throw new AssertionError();
    }

    public boolean equals(Object o) {
        throw new AssertionError();
    }

    public int hashCode() {
        throw new AssertionError();
    }

    public static AEItemKey of(ItemLike item) {
        throw new AssertionError();
    }

    public boolean matches(ItemStack stack) {
        throw new AssertionError();
    }

    public boolean matches(Ingredient ingredient) {
        throw new AssertionError();
    }

    public ItemStack getReadOnlyStack() {
        throw new AssertionError();
    }

    public ItemStack toStack() {
        throw new AssertionError();
    }

    public ItemStack toStack(int count) {
        throw new AssertionError();
    }

    public Item getItem() {
        throw new AssertionError();
    }

    @Nullable
    public static AEItemKey fromTag(HolderLookup.Provider registries, CompoundTag tag) {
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

    @Nullable
    public <T> T get(DataComponentType<T> type) {
        throw new AssertionError();
    }

    public boolean hasComponents() {
        throw new AssertionError();
    }

    public boolean isDamaged() {
        throw new AssertionError();
    }

    public int getMaxStackSize() {
        throw new AssertionError();
    }

    public void writeToPacket(RegistryFriendlyByteBuf data) {
    }

    public static AEItemKey fromPacket(RegistryFriendlyByteBuf data) {
        throw new AssertionError();
    }

}
