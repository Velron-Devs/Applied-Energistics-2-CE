package appeng.blockentity.occult;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.networking.GridFlags;
import appeng.api.networking.GridHelper;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridNodeListener;
import appeng.api.networking.IInWorldGridNodeHost;
import appeng.api.networking.IManagedGridNode;
import appeng.api.networking.security.IActionHost;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.storage.MEStorage;
import appeng.api.storage.StorageHelper;
import appeng.api.util.AECableType;
import appeng.helpers.occult.Ascension;
import appeng.helpers.occult.ChamberTier;
import appeng.menu.occult.MachineStatusMenu;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractGridBlockEntity extends BlockEntity implements IInWorldGridNodeHost, IActionHost {
   protected final IManagedGridNode mainNode;
   private final List<GenericStack> returnBuffer = new ArrayList<>();
   private int tickCounter;
   private boolean nodeCreationScheduled;

   protected AbstractGridBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, Set<Direction> exposedSides, double idlePower) {
      super(type, pos, state);
      this.mainNode = GridHelper.createManagedNode(this, AbstractGridBlockEntity.NodeListener.INSTANCE)
         .setFlags(new GridFlags[]{GridFlags.REQUIRE_CHANNEL})
         .setIdlePowerUsage(idlePower)
         .setInWorldNode(true)
         .setExposedOnSides(exposedSides)
         .setVisualRepresentation(state.getBlock());
   }

   protected abstract void tickWork(int var1);

   abstract List<Component> describeStatus();

   boolean statusStartsWithTitle() {
      return true;
   }

   public List<Component> jadeStatus() {
      List<Component> lines = this.describeStatus();
      lines = this.statusStartsWithTitle() && !lines.isEmpty() ? lines.subList(1, lines.size()) : lines;
      if (this.getBlockState().hasProperty(Ascension.PROPERTY)) {
         List<Component> withTier = new ArrayList<>(lines.size() + 1);
         withTier.add(Ascension.line(this.ascension()));
         withTier.addAll(lines);
         return withTier;
      } else {
         return lines;
      }
   }

   public List<Component> screenStatus() {
      List<Component> lines = this.describeStatus();
      return this.statusStartsWithTitle() && !lines.isEmpty() ? List.copyOf(lines.subList(1, lines.size())) : lines;
   }

   public MenuProvider statusMenu() {
      return new SimpleMenuProvider((id, inventory, player) -> new MachineStatusMenu(id, inventory, this), this.screenTitle());
   }

   public Component screenTitle() {
      return this.machineName();
   }

   public int screenData(int index) {
      return 0;
   }

   public boolean screenButton(Player player, int id) {
      return false;
   }

   public ChamberTier ascension() {
      return Ascension.of(this.getBlockState());
   }

   protected Component machineName() {
      Component name = this.getBlockState().getBlock().getName();
      return (Component)(this.getBlockState().hasProperty(Ascension.PROPERTY)
         ? Component.translatable("gui.ae2.ascended_name", new Object[]{name, Ascension.tierName(this.ascension())})
         : name);
   }

   public void serverTick() {
      this.tickCounter++;
      this.tickWork(this.tickCounter);
      if (!this.returnBuffer.isEmpty() && this.tickCounter % 10 == 0) {
         this.flushReturnBuffer();
      }
   }

   public void onLoad() {
      super.onLoad();
      if (this.level != null && !this.level.isClientSide && !this.nodeCreationScheduled) {
         this.nodeCreationScheduled = true;
         GridHelper.onFirstTick(this, be -> {
            if (!be.isRemoved()) {
               be.mainNode.create(be.level, be.worldPosition);
            }
         });
      }
   }

   public void setRemoved() {
      super.setRemoved();
      this.mainNode.destroy();
   }

   public void onChunkUnloaded() {
      super.onChunkUnloaded();
      this.mainNode.destroy();
   }

   public void setOwner(Player player) {
      this.mainNode.setOwningPlayer(player);
   }

   @Nullable
   public IGridNode getGridNode(Direction dir) {
      return this.mainNode.getNode();
   }

   public AECableType getCableConnectionType(Direction dir) {
      return AECableType.SMART;
   }

   @Nullable
   public IGridNode getActionableNode() {
      return this.mainNode.getNode();
   }

   public boolean isNodeActive() {
      return this.mainNode.isActive();
   }

   protected boolean consumePower(double amount) {
      IGrid grid = this.mainNode.getGrid();
      if (grid != null && !(amount <= 0.0)) {
         double available = grid.getEnergyService().extractAEPower(amount, Actionable.SIMULATE, PowerMultiplier.CONFIG);
         if (available < amount - 0.01) {
            return false;
         }

         grid.getEnergyService().extractAEPower(amount, Actionable.MODULATE, PowerMultiplier.CONFIG);
         return true;
      } else {
         return grid != null;
      }
   }

   protected void queueReturn(ItemStack stack) {
      if (!stack.isEmpty()) {
         this.queueReturn(AEItemKey.of(stack), stack.getCount());
      }
   }

   protected void queueReturn(AEKey key, long amount) {
      if (amount > 0L) {
         ListIterator<GenericStack> it = this.returnBuffer.listIterator();

         while (it.hasNext()) {
            GenericStack existing = it.next();
            if (existing.what().equals(key)) {
               it.set(new GenericStack(key, existing.amount() + amount));
               this.setChanged();
               return;
            }
         }

         this.returnBuffer.add(new GenericStack(key, amount));
         this.setChanged();
      }
   }

   protected boolean hasPendingReturns() {
      return !this.returnBuffer.isEmpty();
   }

   public void flushReturnBuffer() {
      IGrid grid = this.mainNode.getGrid();
      if (grid != null && this.mainNode.isActive()) {
         MEStorage storage = grid.getStorageService().getInventory();
         IActionSource source = IActionSource.ofMachine(this);
         ListIterator<GenericStack> it = this.returnBuffer.listIterator();

         while (it.hasNext()) {
            GenericStack stack = it.next();
            long inserted = StorageHelper.poweredInsert(grid.getEnergyService(), storage, stack.what(), stack.amount(), source);
            if (inserted >= stack.amount()) {
               it.remove();
            } else if (inserted > 0L) {
               it.set(new GenericStack(stack.what(), stack.amount() - inserted));
            }
         }

         this.setChanged();
      }
   }

   public List<GenericStack> getPendingKeys() {
      return List.copyOf(this.returnBuffer);
   }

   public List<ItemStack> getPendingReturns() {
      List<ItemStack> items = new ArrayList<>();

      for (GenericStack stack : this.returnBuffer) {
         if (stack.what() instanceof AEItemKey item) {
            items.add(item.toStack((int)Math.min(2147483647L, stack.amount())));
         }
      }

      return items;
   }

   public List<ItemStack> getDropsOnRemoval() {
      return this.getPendingReturns();
   }

   protected void addNetworkStatus(List<Component> lines) {
      lines.add(Component.translatable(this.mainNode.isActive() ? "message.ae2.status.online" : "message.ae2.status.offline"));
      if (!this.returnBuffer.isEmpty()) {
         lines.add(Component.translatable("message.ae2.status.buffer", new Object[]{this.returnBuffer.size()}));
      }
   }

   protected void saveAdditional(CompoundTag tag, Provider registries) {
      super.saveAdditional(tag, registries);
      this.mainNode.saveToNBT(tag);
      ListTag buffer = new ListTag();

      for (GenericStack stack : this.returnBuffer) {
         buffer.add(GenericStack.writeTag(registries, stack));
      }

      tag.put("returnBuffer", buffer);
   }

   protected void loadAdditional(CompoundTag tag, Provider registries) {
      super.loadAdditional(tag, registries);
      this.mainNode.loadFromNBT(tag);
      this.returnBuffer.clear();

      for (Tag entry : tag.getList("returnBuffer", 10)) {
         GenericStack stack = GenericStack.readTag(registries, (CompoundTag)entry);
         if (stack != null) {
            this.returnBuffer.add(stack);
         }
      }
   }

   protected static ListTag saveStacks(List<ItemStack> stacks, Provider registries) {
      ListTag list = new ListTag();

      for (ItemStack stack : stacks) {
         list.add(stack.save(registries));
      }

      return list;
   }

   protected static void loadStacks(ListTag list, List<ItemStack> into, Provider registries) {
      into.clear();

      for (Tag entry : list) {
         ItemStack.parse(registries, entry).ifPresent(into::add);
      }
   }

   private enum NodeListener implements IGridNodeListener<AbstractGridBlockEntity> {
      INSTANCE;

      public void onSaveChanges(AbstractGridBlockEntity be, IGridNode node) {
         be.setChanged();
      }
   }
}
