package appeng.blockentity.occult;

import appeng.api.config.Actionable;
import appeng.api.networking.IGrid;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.storage.MEStorage;
import appeng.api.storage.StorageHelper;
import appeng.block.occult.SpiritMachineBlock;
import appeng.core.definitions.occult.Config;
import appeng.core.definitions.occult.ModRegistry;
import appeng.helpers.occult.Ascension;
import appeng.items.occult.ThaumaturgicCardItem;
import appeng.helpers.occult.ChamberTier;
import appeng.menu.occult.SpiritMachineMenu;
import appeng.api.integrations.occultism.spirit.CapturedSpirit;
import appeng.helpers.occult.MemoryCardConfigurable;
import appeng.helpers.occult.MemoryCardSupport;
import appeng.items.occult.SpiritMachineItem;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.function.IntFunction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponentMap.Builder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

public abstract class SpiritMachineBlockEntity extends AbstractGridBlockEntity implements MenuProvider, MemoryCardConfigurable {
   public static final int FILTER_SLOTS = 9;
   public static final int INPUT_SLOTS = 3;
   public static final int OUTPUT_SLOTS = 3;
   public static final int UPGRADE_SLOTS = 2;
   public static final int PROBLEM_NONE = 0;
   public static final int PROBLEM_NO_INPUT = 1;
   public static final int PROBLEM_NO_POWER = 2;
   public static final int PROBLEM_OUTPUT_FULL = 3;
   public static final int PROBLEM_DISABLED = 4;
   public static final int PROBLEM_OFFLINE = 5;
   public static final int PROBLEM_NO_SPIRIT = 6;
   public static final int PROBLEM_WRONG_SPIRIT = 7;
   private static final int WORKING_LINGER = 10;
   private final ItemStackHandler filter = new ItemStackHandler(9);
   private final ItemStackHandler input = new ItemStackHandler(3) {
      protected void onContentsChanged(int slot) {
         SpiritMachineBlockEntity.this.setChanged();
      }
   };
   private final ItemStackHandler output = new ItemStackHandler(3) {
      protected void onContentsChanged(int slot) {
         SpiritMachineBlockEntity.this.setChanged();
      }
   };
   private final ItemStackHandler upgrades = new ItemStackHandler(2) {
      public boolean isItemValid(int slot, ItemStack stack) {
         if (!(stack.getItem() instanceof ThaumaturgicCardItem)) {
            return false;
         }

         for (int other = 0; other < this.getSlots(); other++) {
            if (other != slot && this.getStackInSlot(other).is(stack.getItem())) {
               return false;
            }
         }

         return true;
      }

      public int getSlotLimit(int slot) {
         return 1;
      }

      protected void onContentsChanged(int slot) {
         SpiritMachineBlockEntity.this.setChanged();
      }
   };
   private final SpiritMachineBlockEntity.ExternalHandler external = new SpiritMachineBlockEntity.ExternalHandler();
   private boolean enabled = true;
   private SpiritMachineBlockEntity.OutputMode outputMode = SpiritMachineBlockEntity.OutputMode.CHAIN;
   private int workingSlot = -1;
   private int progress;
   private int total;
   private int lingerTicks;
   private long processed;
   private int problem = 0;
   @Nullable
   private CapturedSpirit spirit;
   @Nullable
   private CapturedSpirit syncedSpirit;

   protected SpiritMachineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
      super(type, pos, state, EnumSet.allOf(Direction.class), 2.0);
   }

   @Nullable
   protected abstract SpiritMachineBlockEntity.Job jobFor(ItemStack var1);

   protected abstract int operationCount();

   protected boolean spiritSuits() {
      return true;
   }

   protected abstract double defaultSpiritTicks();

   public abstract int chainBit();

   protected abstract int chainPriority();

   protected abstract String titleKey();

   protected abstract void playEffects(ServerLevel var1, int var2);

   @Nullable
   public CapturedSpirit spirit() {
      return this.spirit;
   }

   public void setSpirit(@Nullable CapturedSpirit value) {
      this.spirit = value;
      this.resetWork();
      this.setChanged();
      this.syncSpirit();
   }

   public boolean releaseSpirit(Player player) {
      if (this.spirit != null && this.level instanceof ServerLevel server) {
         CapturedSpirit var4 = this.spirit;
         if (!SpiritMachineItem.release(server, var4, Vec3.atBottomCenterOf(this.worldPosition.above()), player)) {
            return false;
         }

         this.setSpirit(null);
         return true;
      } else {
         return false;
      }
   }

   private void syncSpirit() {
      if (this.level != null && !this.level.isClientSide && !Objects.equals(this.spirit, this.syncedSpirit)) {
         this.syncedSpirit = this.spirit;
         this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), 2);
      }
   }

   @Override
   public ChamberTier ascension() {
      return this.spirit == null ? ChamberTier.FOLIOT : this.spirit.tier();
   }

   @Override
   protected Component machineName() {
      Component name = this.getBlockState().getBlock().getName();
      return (Component)(this.spirit == null
         ? name
         : Component.translatable("gui.ae2.ascended_name", new Object[]{name, Ascension.tierName(this.spirit.tier())}));
   }

   public boolean canProcess(ItemStack stack) {
      return this.spirit != null && !stack.isEmpty() && this.jobFor(stack) != null;
   }

   public long cardSpeedup() {
      long speedup = 1L;

      for (int slot = 0; slot < this.upgrades.getSlots(); slot++) {
         if (this.upgrades.getStackInSlot(slot).getItem() instanceof ThaumaturgicCardItem card) {
            speedup *= card.effect().millSpeedup();
         }
      }

      return speedup;
   }

   protected int ticksFor(double spiritTicks) {
      return Math.max(1, (int)Math.ceil(spiritTicks / ((Double)Config.MACHINE_SPEED_MULTIPLIER.get() * this.cardSpeedup()) - 0.001));
   }

   public int operationsFor(ItemStack stack) {
      return Math.max(1, Math.min(this.operationCount() * (Integer)Config.MACHINE_ITEMS_PER_OPERATION.get(), stack.getCount()));
   }

   @Override
   protected void tickWork(int tickCounter) {
      if (this.level instanceof ServerLevel server) {
         boolean var6 = false;
         this.syncSpirit();
         if (!this.mainNode.isActive()) {
            this.problem = 5;
         } else if (this.spirit == null) {
            this.problem = 6;
         } else if (!this.spiritSuits()) {
            this.problem = 7;
         } else if (!this.enabled) {
            this.problem = 4;
         } else {
            if (tickCounter % 10 == 0 && this.outputMode != SpiritMachineBlockEntity.OutputMode.EXTERNAL) {
               this.drainOutput();
            }

            if (tickCounter % (Integer)Config.MACHINE_PULL_INTERVAL.get() == 0) {
               this.pullFromNetwork();
            }

            var6 = this.work(server);
         }

         if (var6) {
            this.lingerTicks = 10;
         } else if (this.lingerTicks > 0) {
            this.lingerTicks--;
         }

         boolean working = this.lingerTicks > 0;
         BlockState state = this.getBlockState();
         if ((Boolean)state.getValue(SpiritMachineBlock.WORKING) != working) {
            server.setBlock(this.worldPosition, (BlockState)state.setValue(SpiritMachineBlock.WORKING, working), 3);
         }
      }
   }

   private boolean work(ServerLevel server) {
      boolean advanced = false;
      int left = (Integer)Config.MACHINE_INSTANT_PER_TICK.get();

      while (this.workingSlot >= 0 || this.startWork()) {
         ItemStack stack = this.workingSlot < 3 ? this.input.getStackInSlot(this.workingSlot) : ItemStack.EMPTY;
         SpiritMachineBlockEntity.Job job = stack.isEmpty() ? null : this.jobFor(stack);
         if (job == null) {
            this.resetWork();
            break;
         }

         this.problem = 0;
         advanced = true;
         if (this.total > 1) {
            this.progress++;
            this.playEffects(server, this.progress);
            if (this.progress >= this.total) {
               this.finishWork(job, stack);
            }
            break;
         }

         this.finishWork(job, stack);
         if (server.getGameTime() % 4L == 0L && --left == (Integer)Config.MACHINE_INSTANT_PER_TICK.get() - 1) {
            this.playEffects(server, 1);
         }

         if (left <= 0) {
            break;
         }
      }

      if (advanced) {
         this.setChanged();
      }

      return advanced;
   }

   private boolean startWork() {
      for (int slot = 0; slot < 3; slot++) {
         ItemStack stack = this.input.getStackInSlot(slot);
         SpiritMachineBlockEntity.Job job = stack.isEmpty() ? null : this.jobFor(stack);
         if (job != null) {
            int operations = this.operationsFor(stack);

            for (ItemStack result : job.result().apply(operations)) {
               if (!result.isEmpty() && !this.canStore(result)) {
                  this.problem = 3;
                  return false;
               }
            }

            if (!this.consumePower((Double)Config.MACHINE_POWER_PER_ITEM.get() * operations)) {
               this.problem = 2;
               return false;
            }

            this.workingSlot = slot;
            this.progress = 0;
            this.total = this.ticksFor(job.spiritTicks());
            return true;
         }
      }

      this.problem = 1;
      return false;
   }

   private void finishWork(SpiritMachineBlockEntity.Job job, ItemStack stack) {
      int operations = this.operationsFor(stack);
      int path = chainOf(stack) | this.chainBit();
      List<ItemStack> results = job.result().apply(operations);
      this.input.extractItem(this.workingSlot, operations, false);

      for (ItemStack result : results) {
         if (!result.isEmpty()) {
            ItemStack left = result;
            if (this.outputMode == SpiritMachineBlockEntity.OutputMode.CHAIN) {
               left = this.passToNeighbors(withChain(left, path), false);
            }

            left = stripChain(left);
            if (this.outputMode != SpiritMachineBlockEntity.OutputMode.EXTERNAL && this.mainNode.isActive()) {
               left = this.insertIntoNetwork(left, Actionable.MODULATE);
            }

            left = ItemHandlerHelper.insertItemStacked(this.output, left, false);
            this.queueReturn(left);
         }
      }

      this.processed += operations;
      this.resetWork();
   }

   private void resetWork() {
      this.workingSlot = -1;
      this.progress = 0;
      this.total = 0;
   }

   private boolean canStore(ItemStack result) {
      if (this.outputMode == SpiritMachineBlockEntity.OutputMode.CHAIN && this.passToNeighbors(withChain(result, this.chainBit()), true).isEmpty()) {
         return true;
      } else {
         return this.outputMode != SpiritMachineBlockEntity.OutputMode.EXTERNAL
               && this.mainNode.isActive()
               && this.insertIntoNetwork(result, Actionable.SIMULATE).isEmpty()
            ? true
            : ItemHandlerHelper.insertItemStacked(this.output, result, true).isEmpty();
      }
   }

   public static int chainOf(ItemStack stack) {
      return (Integer)stack.getOrDefault(ModRegistry.CHAIN_PATH.get(), 0);
   }

   public static ItemStack withChain(ItemStack stack, int path) {
      ItemStack copy = stack.copy();
      if (path == 0) {
         copy.remove(ModRegistry.CHAIN_PATH.get());
      } else {
         copy.set(ModRegistry.CHAIN_PATH.get(), path);
      }

      return copy;
   }

   public static ItemStack stripChain(ItemStack stack) {
      return withChain(stack, 0);
   }

   private ItemStack passToNeighbors(ItemStack stack, boolean simulate) {
      if (this.level == null) {
         return stack;
      }

      List<SpiritMachineBlockEntity> neighbors = new ArrayList<>(3);

      for (Direction direction : Direction.values()) {
         if (this.level.getBlockEntity(this.worldPosition.relative(direction)) instanceof SpiritMachineBlockEntity other && other.chainBit() != this.chainBit()
            )
          {
            neighbors.add(other);
         }
      }

      neighbors.sort(Comparator.comparingInt(SpiritMachineBlockEntity::chainPriority));
      ItemStack left = stack;

      for (SpiritMachineBlockEntity neighbor : neighbors) {
         if (left.isEmpty()) {
            break;
         }

         left = neighbor.acceptChained(left, simulate);
      }

      return left;
   }

   private ItemStack acceptChained(ItemStack stack, boolean simulate) {
      return this.spirit != null && this.enabled && this.isNodeActive() && (chainOf(stack) & this.chainBit()) == 0 && this.jobFor(stack) != null
         ? ItemHandlerHelper.insertItemStacked(this.input, stack, simulate)
         : stack;
   }

   private ItemStack insertIntoNetwork(ItemStack stack, Actionable mode) {
      IGrid grid = this.mainNode.getGrid();
      if (grid != null && !stack.isEmpty()) {
         long inserted = StorageHelper.poweredInsert(
            grid.getEnergyService(), grid.getStorageService().getInventory(), AEItemKey.of(stack), stack.getCount(), IActionSource.ofMachine(this), mode
         );
         return inserted >= stack.getCount() ? ItemStack.EMPTY : stack.copyWithCount((int)(stack.getCount() - inserted));
      } else {
         return stack;
      }
   }

   private void pullFromNetwork() {
      IGrid grid = this.mainNode.getGrid();
      if (grid != null) {
         MEStorage storage = grid.getStorageService().getInventory();
         IActionSource source = IActionSource.ofMachine(this);

         for (int i = 0; i < 9; i++) {
            ItemStack wanted = this.filter.getStackInSlot(i);
            if (!wanted.isEmpty() && this.canProcess(wanted)) {
               ItemStack probe = wanted.copyWithCount(Math.min((Integer)Config.MACHINE_PULL_BATCH.get(), wanted.getMaxStackSize()));
               int room = probe.getCount() - ItemHandlerHelper.insertItemStacked(this.input, probe, true).getCount();
               if (room > 0) {
                  long taken = StorageHelper.poweredExtraction(grid.getEnergyService(), storage, AEItemKey.of(wanted), room, source);
                  if (taken > 0L) {
                     ItemStack left = ItemHandlerHelper.insertItemStacked(this.input, wanted.copyWithCount((int)taken), false);
                     this.queueReturn(left);
                  }
               }
            }
         }
      }
   }

   private void drainOutput() {
      IGrid grid = this.mainNode.getGrid();
      if (grid != null) {
         MEStorage storage = grid.getStorageService().getInventory();
         IActionSource source = IActionSource.ofMachine(this);

         for (int slot = 0; slot < 3; slot++) {
            ItemStack stack = this.output.getStackInSlot(slot);
            if (!stack.isEmpty()) {
               long inserted = StorageHelper.poweredInsert(grid.getEnergyService(), storage, AEItemKey.of(stack), stack.getCount(), source);
               if (inserted > 0L) {
                  this.output.extractItem(slot, (int)inserted, false);
               }
            }
         }
      }
   }

   public ItemStackHandler filter() {
      return this.filter;
   }

   public ItemStackHandler input() {
      return this.input;
   }

   public ItemStackHandler output() {
      return this.output;
   }

   public ItemStackHandler upgrades() {
      return this.upgrades;
   }

   public IItemHandler externalHandler() {
      return this.external;
   }

   public void setFilter(int slot, ItemStack stack) {
      if (slot >= 0 && slot < 9) {
         this.filter.setStackInSlot(slot, stack.isEmpty() ? ItemStack.EMPTY : stack.copyWithCount(1));
         this.setChanged();
      }
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean value) {
      this.enabled = value;
      this.setChanged();
   }

   public SpiritMachineBlockEntity.OutputMode outputMode() {
      return this.outputMode;
   }

   public void setOutputMode(SpiritMachineBlockEntity.OutputMode mode) {
      this.outputMode = mode;
      this.setChanged();
   }

   @Override
   public String settingsKind() {
      return "spirit_machine";
   }

   @Override
   public void exportSettings(CompoundTag out, Provider registries) {
      out.put("filter", this.filter.serializeNBT(registries));
      out.putString("outputMode", this.outputMode.name());
      MemoryCardSupport.exportUpgrades(this.upgrades, out, registries);
   }

   @Override
   public void importSettings(CompoundTag in, Provider registries, Player player) {
      this.filter.deserializeNBT(registries, in.getCompound("filter"));

      try {
         this.outputMode = SpiritMachineBlockEntity.OutputMode.valueOf(in.getString("outputMode"));
      } catch (IllegalArgumentException var5) {
      }

      MemoryCardSupport.importUpgrades(this.upgrades, in, registries, player);
      this.setChanged();
   }

   public int progress() {
      return this.progress;
   }

   public int totalTicks() {
      return this.total;
   }

   public long processed() {
      return this.processed;
   }

   public int problem() {
      return this.problem;
   }

   public Component speedLabel() {
      double spiritTicks = this.defaultSpiritTicks();

      for (int slot = 0; slot < 3; slot++) {
         ItemStack stack = this.input.getStackInSlot(slot);
         SpiritMachineBlockEntity.Job job = stack.isEmpty() ? null : this.jobFor(stack);
         if (job != null) {
            spiritTicks = job.spiritTicks();
            break;
         }
      }

      int ticks = this.ticksFor(spiritTicks);
      return ticks <= 1 ? Component.translatable("message.ae2.mill.instant") : Component.translatable("message.ae2.mill.ticks", new Object[]{ticks});
   }

   public boolean isWorking() {
      return this.lingerTicks > 0;
   }

   public Component getDisplayName() {
      return this.machineName();
   }

   @Nullable
   public AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
      return new SpiritMachineMenu(containerId, inventory, this);
   }

   @Override
   public List<ItemStack> getDropsOnRemoval() {
      List<ItemStack> drops = new ArrayList<>(super.getDropsOnRemoval());

      for (ItemStackHandler handler : List.of(this.input, this.output, this.upgrades)) {
         for (int slot = 0; slot < handler.getSlots(); slot++) {
            if (!handler.getStackInSlot(slot).isEmpty()) {
               drops.add(stripChain(handler.getStackInSlot(slot)));
            }
         }
      }

      return drops;
   }

   @Override
   List<Component> describeStatus() {
      List<Component> lines = new ArrayList<>();
      lines.add(Component.translatable(this.titleKey()));
      lines.add(
         this.spirit == null
            ? Component.translatable("message.ae2.mill.no_spirit")
            : Component.translatable("message.ae2.mill.spirit", new Object[]{this.spirit.displayName(), Ascension.tierName(this.spirit.tier())})
      );
      lines.add(Component.translatable("message.ae2.mill.stats", new Object[]{this.processed}));
      lines.add(
         Component.translatable(
            "message.ae2.mill.speed", new Object[]{this.speedLabel(), (Integer)Config.MACHINE_ITEMS_PER_OPERATION.get() * this.operationCount()}
         )
      );
      if (this.total > 1) {
         lines.add(Component.translatable("message.ae2.mill.progress", new Object[]{this.progress * 100 / this.total}));
      }

      if (!this.enabled) {
         lines.add(Component.translatable("message.ae2.mill.disabled"));
      }

      this.addNetworkStatus(lines);
      if (this.problem == 3) {
         lines.add(Component.translatable("message.ae2.mill.output_full"));
      } else if (this.problem == 2) {
         lines.add(Component.translatable("message.ae2.mill.no_power"));
      } else if (this.problem == 7) {
         lines.add(Component.translatable("message.ae2.mill.wrong_spirit"));
      }

      return lines;
   }

   @Override
   protected void saveAdditional(CompoundTag tag, Provider registries) {
      super.saveAdditional(tag, registries);
      tag.put("filter", this.filter.serializeNBT(registries));
      tag.put("input", this.input.serializeNBT(registries));
      tag.put("output", this.output.serializeNBT(registries));
      tag.put("upgrades", this.upgrades.serializeNBT(registries));
      tag.putBoolean("enabled", this.enabled);
      tag.putString("outputMode", this.outputMode.name());
      tag.putInt("workingSlot", this.workingSlot);
      tag.putInt("progress", this.progress);
      tag.putInt("total", this.total);
      tag.putLong("processed", this.processed);
      if (this.spirit != null) {
         CapturedSpirit.CODEC.encodeStart(NbtOps.INSTANCE, this.spirit).result().ifPresent(saved -> tag.put("spirit", saved));
      }
   }

   public CompoundTag getUpdateTag(Provider registries) {
      CompoundTag tag = new CompoundTag();
      tag.putBoolean("synced", true);
      if (this.spirit != null) {
         CapturedSpirit.CODEC.encodeStart(NbtOps.INSTANCE, this.spirit).result().ifPresent(saved -> tag.put("spirit", saved));
      }

      return tag;
   }

   public Packet<ClientGamePacketListener> getUpdatePacket() {
      return ClientboundBlockEntityDataPacket.create(this);
   }

   protected void collectImplicitComponents(Builder components) {
      super.collectImplicitComponents(components);
      if (this.spirit != null) {
         components.set(ModRegistry.CAPTURED_SPIRIT.get(), this.spirit);
      }
   }

   protected void applyImplicitComponents(DataComponentInput input) {
      super.applyImplicitComponents(input);
      this.spirit = (CapturedSpirit)input.get(ModRegistry.CAPTURED_SPIRIT.get());
      this.syncedSpirit = null;
   }

   public void removeComponentsFromTag(CompoundTag tag) {
      super.removeComponentsFromTag(tag);
      tag.remove("spirit");
   }

   @Override
   protected void loadAdditional(CompoundTag tag, Provider registries) {
      super.loadAdditional(tag, registries);
      this.filter.deserializeNBT(registries, tag.getCompound("filter"));
      this.input.deserializeNBT(registries, tag.getCompound("input"));
      this.output.deserializeNBT(registries, tag.getCompound("output"));
      this.upgrades.deserializeNBT(registries, tag.getCompound("upgrades"));
      this.enabled = !tag.contains("enabled") || tag.getBoolean("enabled");
      this.outputMode = SpiritMachineBlockEntity.OutputMode.CHAIN;
      if (tag.contains("outputMode")) {
         try {
            this.outputMode = SpiritMachineBlockEntity.OutputMode.valueOf(tag.getString("outputMode"));
         } catch (IllegalArgumentException var4) {
         }
      } else if (tag.contains("outputToNetwork") && !tag.getBoolean("outputToNetwork")) {
         this.outputMode = SpiritMachineBlockEntity.OutputMode.EXTERNAL;
      }

      this.workingSlot = tag.contains("workingSlot") ? tag.getInt("workingSlot") : -1;
      this.progress = tag.getInt("progress");
      this.total = tag.getInt("total");
      this.processed = tag.contains("processed") ? tag.getLong("processed") : tag.getLong("crushed");
      this.spirit = tag.contains("spirit") ? (CapturedSpirit)CapturedSpirit.CODEC.parse(NbtOps.INSTANCE, tag.get("spirit")).result().orElse(null) : null;
   }

   private final class ExternalHandler implements IItemHandler {
      public int getSlots() {
         return 6;
      }

      public ItemStack getStackInSlot(int slot) {
         return slot < 3 ? SpiritMachineBlockEntity.this.input.getStackInSlot(slot) : SpiritMachineBlockEntity.this.output.getStackInSlot(slot - 3);
      }

      public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
         return slot < 3
               && SpiritMachineBlockEntity.this.isNodeActive()
               && SpiritMachineBlockEntity.this.enabled
               && SpiritMachineBlockEntity.this.canProcess(stack)
            ? SpiritMachineBlockEntity.this.input.insertItem(slot, stack, simulate)
            : stack;
      }

      public ItemStack extractItem(int slot, int amount, boolean simulate) {
         return slot < 3 ? ItemStack.EMPTY : SpiritMachineBlockEntity.this.output.extractItem(slot - 3, amount, simulate);
      }

      public int getSlotLimit(int slot) {
         return slot < 3 ? SpiritMachineBlockEntity.this.input.getSlotLimit(slot) : SpiritMachineBlockEntity.this.output.getSlotLimit(slot - 3);
      }

      public boolean isItemValid(int slot, ItemStack stack) {
         return slot < 3 && SpiritMachineBlockEntity.this.canProcess(stack);
      }
   }

   protected record Job(double spiritTicks, IntFunction<List<ItemStack>> result) {
   }

   public enum OutputMode {
      CHAIN,
      NETWORK,
      EXTERNAL;

      public SpiritMachineBlockEntity.OutputMode next() {
         return values()[(this.ordinal() + 1) % values().length];
      }
   }
}
