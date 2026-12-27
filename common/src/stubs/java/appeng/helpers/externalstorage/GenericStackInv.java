package appeng.helpers.externalstorage;

import java.util.List;
import java.util.Set;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.Component;

import appeng.api.behaviors.GenericInternalInventory;
import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.AEKeyTypes;
import appeng.api.stacks.GenericStack;
import appeng.api.storage.AEKeySlotFilter;
import appeng.api.storage.MEStorage;
import appeng.util.ConfigMenuInventory;

public class GenericStackInv implements MEStorage, GenericInternalInventory {
    protected GenericStack[] stacks;
    protected Mode mode;

    public enum Mode {
        CONFIG_TYPES, CONFIG_STACKS, STORAGE;
    }

    public GenericStackInv(@Nullable Runnable listener, int size) {
        this(listener, Mode.STORAGE, size);
    }

    public GenericStackInv(@Nullable Runnable listener, Mode mode, int size) {
        this(AEKeyTypes.getAll(), listener, mode, size);
    }

    public GenericStackInv(Set<AEKeyType> supportedKeyTypes, @Nullable Runnable listener, Mode mode, int size) {
    }

    protected void setFilter(@Nullable AEKeySlotFilter filter) {
    }

    @Nullable
    public AEKeySlotFilter getFilter() {
        throw new AssertionError();
    }

    public boolean isSupportedType(AEKeyType type) {
        throw new AssertionError();
    }

    public int size() {
        throw new AssertionError();
    }

    public boolean isEmpty() {
        throw new AssertionError();
    }

    @Nullable
    public GenericStack getStack(int slot) {
        throw new AssertionError();
    }

    @Nullable
    public AEKey getKey(int slot) {
        throw new AssertionError();
    }

    public long getAmount(int slot) {
        throw new AssertionError();
    }

    public void setStack(int slot, @Nullable GenericStack stack) {
    }

    public long insert(int slot, AEKey what, long amount, Actionable mode) {
        throw new AssertionError();
    }

    public boolean isAllowedIn(int slot, AEKey what) {
        throw new AssertionError();
    }

    public long extract(int slot, AEKey what, long amount, Actionable mode) {
        throw new AssertionError();
    }

    public long getCapacity(AEKeyType space) {
        throw new AssertionError();
    }

    public boolean canInsert() {
        throw new AssertionError();
    }

    public boolean canExtract() {
        throw new AssertionError();
    }

    public void useRegisteredCapacities() {
    }

    public long getMaxAmount(AEKey key) {
        throw new AssertionError();
    }

    public final void onChange() {
    }

    public ListTag writeToTag(HolderLookup.Provider registries) {
        throw new AssertionError();
    }

    public void writeToChildTag(CompoundTag tag, String name, HolderLookup.Provider registries) {
    }

    public void readFromTag(ListTag tag, HolderLookup.Provider registries) {
    }

    public void clear() {
    }

    public void readFromChildTag(CompoundTag tag, String name, HolderLookup.Provider registries) {
    }

    public void readFromList(List<@Nullable GenericStack> stacks) {
    }

    public List<@Nullable GenericStack> toList() {
        throw new AssertionError();
    }

    public void beginBatch() {
    }

    public void endBatch() {
    }

    public void endBatchSuppressed() {
    }

    public Mode getMode() {
        throw new AssertionError();
    }

    public ConfigMenuInventory createMenuWrapper() {
        throw new AssertionError();
    }

    public long insert(AEKey what, long amount, Actionable mode, IActionSource source) {
        throw new AssertionError();
    }

    public Component getDescription() {
        throw new AssertionError();
    }

}
