package appeng.api.parts;

import java.util.List;

import com.mojang.blaze3d.vertex.PoseStack;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.MustBeInvokedByOverriders;
import org.jetbrains.annotations.Nullable;

import net.minecraft.CrashReportCategory;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Clearable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;

import appeng.api.networking.IGridNode;
import appeng.api.util.AECableType;
import appeng.platform.model.ModelData;
import appeng.util.SettingsFrom;

public interface IPart extends ICustomCableConnection, Clearable {
    IPartItem<?> getPartItem();

    default void renderDynamic(float partialTicks, PoseStack poseStack, MultiBufferSource buffers, int combinedLightIn,
            int combinedOverlayIn) {
    }

    default boolean requireDynamicRender() {
        throw new AssertionError();
    }

    default boolean canConnectRedstone() {
        throw new AssertionError();
    }

    default void writeToNBT(CompoundTag data, HolderLookup.Provider registries) {
    }

    default void readFromNBT(CompoundTag data, HolderLookup.Provider registries) {
    }

    default void exportSettings(SettingsFrom mode, DataComponentMap.Builder builder) {
    }

    default void importSettings(SettingsFrom mode, DataComponentMap input, @Nullable Player player) {
    }

    default int getLightLevel() {
        throw new AssertionError();
    }

    default boolean isLadder(LivingEntity entity) {
        throw new AssertionError();
    }

    default void onNeighborChanged(BlockGetter level, BlockPos pos, BlockPos neighbor) {
    }

    default void onUpdateShape(Direction side) {
    }

    default int isProvidingStrongPower() {
        throw new AssertionError();
    }

    default int isProvidingWeakPower() {
        throw new AssertionError();
    }

    default void writeToStream(RegistryFriendlyByteBuf data) {
    }

    @ApiStatus.Experimental
    default void writeVisualStateToNBT(CompoundTag data) {
    }

    default boolean readFromStream(RegistryFriendlyByteBuf data) {
        throw new AssertionError();
    }

    @ApiStatus.Experimental
    default void readVisualStateFromNBT(CompoundTag data) {
    }

    @Nullable
    IGridNode getGridNode();

    default void onEntityCollision(Entity entity) {
    }

    default void removeFromWorld() {
    }

    default void addToWorld() {
    }

    @Nullable
    default IGridNode getExternalFacingNode() {
        throw new AssertionError();
    }

    default AECableType getExternalCableConnectionType() {
        throw new AssertionError();
    }

    void setPartHostInfo(@Nullable Direction side, IPartHost host, BlockEntity blockEntity);

    default boolean onUseWithoutItem(Player player, Vec3 pos) {
        throw new AssertionError();
    }

    default boolean onUseItemOn(ItemStack heldItem, Player player, InteractionHand hand, Vec3 pos) {
        throw new AssertionError();
    }

    default boolean onClicked(Player player, Vec3 pos) {
        throw new AssertionError();
    }

    default boolean onShiftClicked(Player player, Vec3 pos) {
        throw new AssertionError();
    }

    default void addPartDrop(List<ItemStack> drops, boolean wrenched) {
    }

    @MustBeInvokedByOverriders
    default void addAdditionalDrops(List<ItemStack> drops, boolean wrenched) {
    }

    @MustBeInvokedByOverriders
    default void clearContent() {
    }

    float getCableConnectionLength(AECableType cable);

    default void animateTick(Level level, BlockPos pos, RandomSource r) {
    }

    default void onPlacement(Player player) {
    }

    default boolean canBePlacedOn(BusSupport what) {
        throw new AssertionError();
    }

    default IPartModel getStaticModels() {
        throw new AssertionError();
    }

    default ModelData getModelData() {
        throw new AssertionError();
    }

    void getBoxes(IPartCollisionHelper bch);

    default void addEntityCrashInfo(CrashReportCategory section) {
    }

    default AECableType getDesiredConnectionType() {
        throw new AssertionError();
    }
}
