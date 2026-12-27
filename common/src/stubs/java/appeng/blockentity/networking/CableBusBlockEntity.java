package appeng.blockentity.networking;

import java.io.IOException;

import com.google.gson.stream.JsonWriter;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import it.unimi.dsi.fastutil.objects.Reference2IntMap;

import appeng.api.networking.IGridNode;
import appeng.api.parts.IFacadeContainer;
import appeng.api.parts.IPart;
import appeng.api.parts.IPartItem;
import appeng.api.parts.SelectedPart;
import appeng.api.util.AECableType;
import appeng.api.util.AEColor;
import appeng.api.util.DimensionalBlockPos;
import appeng.blockentity.AEBaseBlockEntity;
import appeng.helpers.AEMultiBlockEntity;
import appeng.parts.CableBusContainer;

public class CableBusBlockEntity extends AEBaseBlockEntity implements AEMultiBlockEntity {
    public CableBusBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState) {
        super(blockEntityType, pos, blockState);
    }

    public IGridNode getGridNode(Direction dir) {
        throw new AssertionError();
    }

    public float getCableConnectionLength(AECableType cable) {
        throw new AssertionError();
    }

    public void markForUpdate() {
    }

    public void clearContent() {
    }

    public IFacadeContainer getFacadeContainer() {
        throw new AssertionError();
    }

    @Nullable
    public IPart getPart(@Nullable Direction side) {
        throw new AssertionError();
    }

    public boolean canAddPart(ItemStack is, Direction side) {
        throw new AssertionError();
    }

    @Nullable
    public <T extends IPart> T addPart(IPartItem<T> partItem, Direction side, @Nullable Player player) {
        throw new AssertionError();
    }

    @Nullable
    public <T extends IPart> T replacePart(IPartItem<T> partItem, @Nullable Direction side, Player owner,
            InteractionHand hand) {
        throw new AssertionError();
    }

    public void removePartFromSide(@Nullable Direction side) {
    }

    public boolean removePart(IPart part) {
        throw new AssertionError();
    }

    public DimensionalBlockPos getLocation() {
        throw new AssertionError();
    }

    public AEColor getColor() {
        throw new AssertionError();
    }

    public void clearContainer() {
    }

    public boolean isBlocked(Direction side) {
        throw new AssertionError();
    }

    public SelectedPart selectPartLocal(Vec3 pos) {
        throw new AssertionError();
    }

    public void markForSave() {
    }

    public void partChanged() {
    }

    public boolean hasRedstone() {
        throw new AssertionError();
    }

    public boolean isEmpty() {
        throw new AssertionError();
    }

    public void cleanup() {
    }

    public void notifyNeighbors() {
    }

    public void notifyNeighborNow(Direction side) {
    }

    public boolean isInWorld() {
        throw new AssertionError();
    }

    public boolean recolourBlock(Direction side, AEColor colour, Player who) {
        throw new AssertionError();
    }

    public CableBusContainer getCableBus() {
        throw new AssertionError();
    }

    public VoxelShape getCollisionShape(CollisionContext context) {
        throw new AssertionError();
    }

    public void debugExport(JsonWriter writer, HolderLookup.Provider registries, Reference2IntMap<Object> machineIds,
            Reference2IntMap<IGridNode> nodeIds) throws IOException {
    }
}
