package appeng.blockentity.occult;

import appeng.api.networking.GridFlags;
import appeng.api.networking.GridHelper;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridNodeListener;
import appeng.api.networking.IInWorldGridNodeHost;
import appeng.api.networking.IManagedGridNode;
import appeng.api.networking.IGridNodeListener.State;
import appeng.api.parts.IPart;
import appeng.api.util.AECableType;
import appeng.block.occult.EtherealCableBlock;
import appeng.blockentity.networking.CableBusBlockEntity;
import appeng.me.helpers.IGridConnectedBlockEntity;
import appeng.core.definitions.occult.ModRegistry;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class EtherealCableBlockEntity extends BlockEntity implements IInWorldGridNodeHost {
   private static final GridFlags[] NORMAL = new GridFlags[0];
   private static final GridFlags[] DENSE = new GridFlags[]{GridFlags.DENSE_CAPACITY};
   private EtherealCableBlockEntity.Status status = EtherealCableBlockEntity.Status.OFFLINE;
   private final IManagedGridNode node;
   private boolean nodeCreationScheduled;
   private int cables;
   private int devices;
   private long maskTime;
   private boolean maskKnown;

   public EtherealCableBlockEntity(BlockPos pos, BlockState state) {
      super(ModRegistry.ETHEREAL_CABLE_BE.get(), pos, state);
      this.node = GridHelper.createManagedNode(this, EtherealCableBlockEntity.Listener.INSTANCE)
         .setFlags(state.getBlock() instanceof EtherealCableBlock block && block.dense() ? DENSE : NORMAL)
         .setInWorldNode(true)
         .setExposedOnSides(EnumSet.allOf(Direction.class))
         .setVisualRepresentation(state.getBlock());
   }

   public EtherealCableBlockEntity.Status status() {
      return this.status;
   }

   private void refreshStatus() {
      if (this.level != null && !this.level.isClientSide) {
         IGridNode current = this.node.getNode();
         EtherealCableBlockEntity.Status now = current != null && current.isActive()
            ? (current.getUsedChannels() >= current.getMaxChannels() ? EtherealCableBlockEntity.Status.FULL : EtherealCableBlockEntity.Status.ONLINE)
            : EtherealCableBlockEntity.Status.OFFLINE;
         if (now != this.status) {
            this.status = now;
            this.setChanged();
            this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), 3);
         }
      }
   }

   public boolean isDense() {
      return this.getBlockState().getBlock() instanceof EtherealCableBlock block && block.dense();
   }

   public int cableMask() {
      this.refreshMasks();
      return this.cables;
   }

   public int deviceMask() {
      this.refreshMasks();
      return this.devices;
   }

   private void refreshMasks() {
      if (this.level != null) {
         long now = this.level.getGameTime();
         if (!this.maskKnown || now != this.maskTime) {
            this.maskKnown = true;
            this.maskTime = now;
            int[] masks = neighborMasks(this.level, this.worldPosition);
            this.cables = masks[0];
            this.devices = masks[1];
         }
      }
   }

   public static int[] neighborMasks(BlockGetter level, BlockPos pos) {
      int cableBits = 0;
      int deviceBits = 0;

      for (Direction side : Direction.values()) {
         BlockPos neighbor = pos.relative(side);
         BlockEntity other = level.getBlockEntity(neighbor);
         if (other instanceof CableBusBlockEntity bus) {
            if (bus.getPart(null) != null) {
               cableBits |= 1 << side.ordinal();
            } else {
               IPart part = bus.getPart(side.getOpposite());
               if (part != null && part.getExternalFacingNode() != null) {
                  deviceBits |= 1 << side.ordinal();
               }
            }
         } else if (level.getBlockState(neighbor).getBlock() instanceof EtherealCableBlock) {
            cableBits |= 1 << side.ordinal();
         } else if (other instanceof IInWorldGridNodeHost || other instanceof IGridConnectedBlockEntity) {
            deviceBits |= 1 << side.ordinal();
         }
      }

      return new int[]{cableBits, deviceBits};
   }

   public void onLoad() {
      super.onLoad();
      if (this.level != null && !this.level.isClientSide && !this.nodeCreationScheduled) {
         this.nodeCreationScheduled = true;
         GridHelper.onFirstTick(this, be -> {
            if (!be.isRemoved()) {
               be.node.create(be.level, be.worldPosition);
            }
         });
      }
   }

   public void setRemoved() {
      super.setRemoved();
      this.node.destroy();
   }

   public void onChunkUnloaded() {
      super.onChunkUnloaded();
      this.node.destroy();
   }

   @Nullable
   public IGridNode getGridNode(Direction dir) {
      return this.node.getNode();
   }

   public AECableType getCableConnectionType(Direction dir) {
      return this.isDense() ? AECableType.DENSE_SMART : AECableType.SMART;
   }

   protected void saveAdditional(CompoundTag tag, Provider registries) {
      super.saveAdditional(tag, registries);
      this.node.saveToNBT(tag);
      tag.putInt("status", this.status.ordinal());
   }

   public CompoundTag getUpdateTag(Provider registries) {
      CompoundTag tag = new CompoundTag();
      tag.putInt("status", this.status.ordinal());
      return tag;
   }

   public Packet<ClientGamePacketListener> getUpdatePacket() {
      return ClientboundBlockEntityDataPacket.create(this);
   }

   protected void loadAdditional(CompoundTag tag, Provider registries) {
      super.loadAdditional(tag, registries);
      if (this.level == null || !this.level.isClientSide) {
         this.node.loadFromNBT(tag);
      }

      this.status = EtherealCableBlockEntity.Status.values()[Math.max(0, Math.min(EtherealCableBlockEntity.Status.values().length - 1, tag.getInt("status")))];
   }

   private enum Listener implements IGridNodeListener<EtherealCableBlockEntity> {
      INSTANCE;

      public void onSaveChanges(EtherealCableBlockEntity be, IGridNode node) {
         be.setChanged();
      }

      public void onStateChanged(EtherealCableBlockEntity be, IGridNode node, State state) {
         be.refreshStatus();
      }

      public void onGridChanged(EtherealCableBlockEntity be, IGridNode node) {
         be.refreshStatus();
      }
   }

   public enum Status {
      OFFLINE,
      ONLINE,
      FULL;
   }
}
