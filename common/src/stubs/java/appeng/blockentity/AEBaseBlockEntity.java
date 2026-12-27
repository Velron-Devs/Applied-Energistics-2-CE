package appeng.blockentity;

import java.io.IOException;
import java.util.List;

import com.google.gson.stream.JsonWriter;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.MustBeInvokedByOverriders;
import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Clearable;
import net.minecraft.world.Nameable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import it.unimi.dsi.fastutil.objects.Reference2IntMap;

import appeng.api.inventories.ISegmentedInventory;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.IGridNode;
import appeng.api.orientation.BlockOrientation;
import appeng.util.IDebugExportable;
import appeng.util.SettingsFrom;

public class AEBaseBlockEntity extends BlockEntity
        implements Nameable, ISegmentedInventory, Clearable, IDebugExportable {
    public void onChunkUnloaded() {
    }

    public void invalidateCapabilities() {
    }

    public AEBaseBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    public static void registerBlockEntityItem(BlockEntityType<?> type, Item wat) {
    }

    public final GlobalPos getGlobalPos() {
        throw new AssertionError();
    }

    public BlockEntity getBlockEntity() {
        throw new AssertionError();
    }

    protected Item getItemFromBlockEntity() {
        throw new AssertionError();
    }

    protected void onBlockChanged() {
    }

    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
    }

    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
    }

    @MustBeInvokedByOverriders
    public void onReady() {
    }

    protected void scheduleInit() {
    }

    protected boolean readFromStream(RegistryFriendlyByteBuf data) {
        throw new AssertionError();
    }

    protected void writeToStream(RegistryFriendlyByteBuf data) {
    }

    @MustBeInvokedByOverriders
    protected void saveVisualState(CompoundTag data) {
    }

    @MustBeInvokedByOverriders
    protected void loadVisualState(CompoundTag data) {
    }

    public void markForClientUpdate() {
    }

    public void markForUpdate() {
    }

    public final BlockOrientation getOrientation() {
        throw new AssertionError();
    }

    public Direction getFront() {
        throw new AssertionError();
    }

    public Direction getTop() {
        throw new AssertionError();
    }

    @ApiStatus.OverrideOnly
    protected void onOrientationChanged(BlockOrientation orientation) {
    }

    public final DataComponentMap exportSettings(SettingsFrom mode, @Nullable Player player) {
        throw new AssertionError();
    }

    @MustBeInvokedByOverriders
    public void exportSettings(SettingsFrom mode, DataComponentMap.Builder builder, @Nullable Player player) {
    }

    @MustBeInvokedByOverriders
    public void importSettings(SettingsFrom mode, DataComponentMap input, @Nullable Player player) {
    }

    @MustBeInvokedByOverriders
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
    }

    @MustBeInvokedByOverriders
    public void clearContent() {
    }

    public Component getName() {
        throw new AssertionError();
    }

    @Nullable
    public Component getCustomName() {
        throw new AssertionError();
    }

    public boolean isClientSide() {
        throw new AssertionError();
    }

    public void saveChanges() {
    }

    public void setName(String name) {
    }

    @Nullable
    @MustBeInvokedByOverriders
    public InternalInventory getSubInventory(ResourceLocation id) {
        throw new AssertionError();
    }

    public byte getQueuedForReady() {
        throw new AssertionError();
    }

    public byte getReadyInvoked() {
        throw new AssertionError();
    }

    public void setBlockState(BlockState state) {
    }

    public void debugExport(JsonWriter writer, HolderLookup.Provider registries, Reference2IntMap<Object> machineIds,
            Reference2IntMap<IGridNode> nodeIds) throws IOException {
    }
}
