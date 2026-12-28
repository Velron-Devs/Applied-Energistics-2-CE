package appeng.blockentity.occult;

import appeng.api.config.Actionable;
import appeng.api.crafting.IPatternDetails;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.crafting.ICraftingProvider;
import appeng.api.networking.pathing.ChannelMode;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.IStorageMounts;
import appeng.api.storage.IStorageProvider;
import appeng.api.storage.MEStorage;
import appeng.me.service.PathingService;
import appeng.core.definitions.occult.Config;
import appeng.core.definitions.occult.ModRegistry;
import appeng.me.storage.occult.BuneVault;
import appeng.helpers.occult.ConclaveAltar;
import appeng.helpers.occult.Demon;
import appeng.helpers.occult.MarbasWorkshop;
import appeng.items.occult.SigilItem;
import appeng.me.storage.occult.ZaganCrucible;
import appeng.menu.occult.ConclaveMenu;
import appeng.api.integrations.occultism.pattern.PaimonPattern;
import appeng.api.integrations.occultism.soul.SoulKey;
import appeng.api.integrations.occultism.soul.SoulPayments;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponentMap.Builder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class ConclaveThroneBlockEntity extends AbstractGridBlockEntity implements MenuProvider, ICraftingProvider, IStorageProvider {
   public static final int DEMON_CALL_PERIOD = 240;
   private static final int CHECK_INTERVAL = 20;
   private ItemStack sigil = ItemStack.EMPTY;
   @Nullable
   private Demon pact;
   @Nullable
   private Demon preview;
   private long nextTribute;
   @Nullable
   private UUID vaultId;
   private long crafts;
   private long pactSince;
   private boolean lastHolds;
   @Nullable
   private Component lastProblem;
   @Nullable
   private EntityType<?> whim;
   private final MarbasWorkshop workshop = new MarbasWorkshop();
   @Nullable
   private ZaganCrucible crucible;
   @Nullable
   private IGrid freedGrid;

   public ConclaveThroneBlockEntity(BlockPos pos, BlockState state) {
      super((BlockEntityType<?>)ModRegistry.CONCLAVE_THRONE_BE.get(), pos, state, EnumSet.allOf(Direction.class), 8.0);
      this.mainNode.addService(ICraftingProvider.class, this);
      this.mainNode.addService(IStorageProvider.class, this);
   }

   public ItemStack sigil() {
      return this.sigil;
   }

   @Nullable
   public Demon sigilDemon() {
      return this.sigil.getItem() instanceof SigilItem item ? item.demon() : null;
   }

   public boolean insertSigil(ItemStack stack) {
      if (this.sigil.isEmpty() && stack.getItem() instanceof SigilItem) {
         this.sigil = stack.split(1);
         this.changed();
         return true;
      } else {
         return false;
      }
   }

   public ItemStack takeSigil() {
      if (this.pact != null) {
         this.endPact(Component.translatable("conclave.ae2.ended.sigil"));
      }

      ItemStack taken = this.sigil;
      this.sigil = ItemStack.EMPTY;
      this.changed();
      return taken;
   }

   @Nullable
   public Demon pact() {
      return this.pact;
   }

   @Nullable
   public Demon preview() {
      return this.preview;
   }

   public void setPreview(@Nullable Demon demon) {
      this.preview = demon;
      this.changed();
   }

   @Nullable
   public Component lastProblem() {
      return this.lastProblem;
   }

   public long crafts() {
      return this.crafts;
   }

   @Nullable
   public EntityType<?> whim() {
      if (this.pact == null) {
         return null;
      } else {
         return this.whim != null && this.pact.theme().contains(this.whim) ? this.whim : this.pact.theme().getFirst();
      }
   }

   private void pickWhim(ServerLevel server) {
      this.whim = this.pact == null ? null : this.pact.theme().get(server.getRandom().nextInt(this.pact.theme().size()));
   }

   public MarbasWorkshop workshop() {
      return this.workshop;
   }

   public int ticksToTribute() {
      return this.pact != null && this.level != null ? (int)Math.max(0L, this.nextTribute - this.level.getGameTime()) : 0;
   }

   public static boolean isActive(@Nullable IGrid grid, Demon demon) {
      if (grid == null) {
         return false;
      }

      for (ConclaveThroneBlockEntity throne : grid.getMachines(ConclaveThroneBlockEntity.class)) {
         if (throne.pact == demon && throne.pactHolds()) {
            return true;
         }
      }

      return false;
   }

   public boolean pactHolds() {
      if (this.pact == null) {
         return false;
      }

      IGridNode node = this.mainNode.getNode();
      return node != null && node.meetsChannelRequirements() ? node.isPowered() : false;
   }

   private boolean cameAfter(ConclaveThroneBlockEntity other) {
      return other.pactSince < this.pactSince || other.pactSince == this.pactSince && other.worldPosition.asLong() < this.worldPosition.asLong();
   }

   @Nullable
   private Component crowding() {
      IGrid grid = this.mainNode.getGrid();
      if (grid != null && this.pact != null) {
         int kings = 0;
         int lesser = 0;

         for (ConclaveThroneBlockEntity other : grid.getMachines(ConclaveThroneBlockEntity.class)) {
            if (other != this && other.pact != null && this.cameAfter(other)) {
               if (other.pact == this.pact) {
                  return Component.translatable("conclave.ae2.ended.duplicate", new Object[]{this.pact.displayName()});
               }

               if (other.pact.rank().isKing()) {
                  kings++;
               } else {
                  lesser++;
               }
            }
         }

         boolean full = this.pact.rank().isKing() ? kings >= (Integer)Config.CONCLAVE_MAX_KINGS.get() : lesser >= (Integer)Config.CONCLAVE_MAX_LESSER.get();
         return full ? Component.translatable("conclave.ae2.ended.crowded") : null;
      } else {
         return null;
      }
   }

   @Nullable
   public Component altarProblem() {
      Demon demon = this.sigilDemon();
      return demon != null && this.level != null ? ConclaveAltar.problem(this.level, this.worldPosition, ConclaveAltar.Size.of(demon.rank())) : null;
   }

   public List<ConclaveThroneBlockEntity.Requirement> requirements() {
      Demon demon = this.sigilDemon();
      if (demon == null) {
         return List.of();
      }

      IGrid grid = this.mainNode.getGrid();
      List<ConclaveThroneBlockEntity.Requirement> list = new ArrayList<>();

      for (Entry<EntityType<?>, Integer> soul : demon.souls().entrySet()) {
         SoulKey key = SoulKey.of(soul.getKey());
         list.add(new ConclaveThroneBlockEntity.Requirement(new GenericStack(key, soul.getValue().intValue()), stored(grid, key)));
      }

      for (Entry<Item, Integer> item : demon.items().entrySet()) {
         AEItemKey key = AEItemKey.of((ItemLike)item.getKey());
         list.add(new ConclaveThroneBlockEntity.Requirement(new GenericStack(key, item.getValue().intValue()), stored(grid, key)));
      }

      return list;
   }

   private static long stored(@Nullable IGrid grid, AEKey key) {
      return grid == null ? 0L : grid.getStorageService().getCachedInventory().get(key);
   }

   @Nullable
   public Component summonProblem() {
      Demon demon = this.sigilDemon();
      if (demon == null) {
         return Component.translatable("conclave.ae2.problem.no_sigil");
      }

      if (this.pact != null) {
         return Component.translatable("conclave.ae2.problem.already", new Object[]{this.pact.displayName()});
      }

      IGrid grid = this.mainNode.getGrid();
      if (grid != null && this.mainNode.isActive()) {
         Component altar = this.altarProblem();
         if (altar != null) {
            return altar;
         }

         int kings = 0;
         int lesser = 0;

         for (ConclaveThroneBlockEntity other : grid.getMachines(ConclaveThroneBlockEntity.class)) {
            if (other != this && other.pact != null) {
               if (other.pact == demon) {
                  return Component.translatable("conclave.ae2.problem.duplicate", new Object[]{demon.displayName()});
               }

               if (other.pact.rank().isKing()) {
                  kings++;
               } else {
                  lesser++;
               }
            }
         }

         if (demon.rank().isKing() ? kings < (Integer)Config.CONCLAVE_MAX_KINGS.get() : lesser < (Integer)Config.CONCLAVE_MAX_LESSER.get()) {
            return this.requirements().stream().anyMatch(r -> !r.met()) ? Component.translatable("conclave.ae2.problem.sacrifice") : null;
         } else {
            return Component.translatable(demon.rank().isKing() ? "conclave.ae2.problem.kings" : "conclave.ae2.problem.lesser");
         }
      } else {
         return Component.translatable("message.ae2.status.offline");
      }
   }

   public boolean summon() {
      Component problem = this.summonProblem();
      IGrid grid = this.mainNode.getGrid();
      if (problem == null && grid != null && this.level instanceof ServerLevel server) {
         Demon var13 = this.sigilDemon();
         MEStorage storage = grid.getStorageService().getInventory();
         IActionSource source = IActionSource.ofMachine(this);
         ArrayList<GenericStack> taken = new ArrayList<>();

         for (ConclaveThroneBlockEntity.Requirement requirement : this.requirements()) {
            GenericStack need = requirement.need();
            long got = storage.extract(need.what(), need.amount(), Actionable.MODULATE, source);
            taken.add(new GenericStack(need.what(), got));
            if (got < need.amount()) {
               taken.forEach(stack -> this.queueReturn(stack.what(), stack.amount()));
               this.flushReturnBuffer();
               this.lastProblem = Component.translatable("conclave.ae2.problem.sacrifice");
               this.setChanged();
               return false;
            }
         }

         this.pact = var13;
         this.lastProblem = null;
         this.pickWhim(server);
         this.nextTribute = server.getGameTime() + ((Integer)Config.CONCLAVE_TRIBUTE_INTERVAL.get()).intValue();
         this.pactSince = server.getGameTime();
         if (var13 == Demon.BUNE && this.vaultId == null) {
            this.vaultId = UUID.randomUUID();
         }

         this.pactChanged();
         server.playSound(
            null, this.worldPosition, var13.rank().isKing() ? SoundEvents.WITHER_SPAWN : SoundEvents.EVOKER_PREPARE_SUMMON, SoundSource.BLOCKS, 0.8F, 0.8F
         );
         server.sendParticles(
            ParticleTypes.SOUL_FIRE_FLAME,
            this.worldPosition.getX() + 0.5,
            this.worldPosition.getY() + 1.5,
            this.worldPosition.getZ() + 0.5,
            80,
            0.8,
            0.8,
            0.8,
            0.05
         );
         return true;
      } else {
         this.lastProblem = problem;
         this.setChanged();
         return false;
      }
   }

   public void dismiss() {
      if (this.pact != null) {
         this.endPact(Component.translatable("conclave.ae2.ended.dismissed"));
      }
   }

   private void endPact(Component reason) {
      Demon ended = this.pact;
      this.pact = null;
      this.lastProblem = reason;
      this.pactChanged();
      if (ended != null && this.level instanceof ServerLevel server) {
         server.playSound(null, this.worldPosition, SoundEvents.EVOKER_CAST_SPELL, SoundSource.BLOCKS, 0.8F, 0.5F);
         server.sendParticles(
            ParticleTypes.LARGE_SMOKE,
            this.worldPosition.getX() + 0.5,
            this.worldPosition.getY() + 1.5,
            this.worldPosition.getZ() + 0.5,
            30,
            0.5,
            0.5,
            0.5,
            0.02
         );
      }
   }

   private void pactChanged() {
      ICraftingProvider.requestUpdate(this.mainNode);
      IStorageProvider.requestUpdate(this.mainNode);
      this.updateChannels();
      this.changed();
   }

   private void changed() {
      this.setChanged();
      if (this.level != null && !this.level.isClientSide) {
         this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), 2);
      }
   }

   @Override
   protected void tickWork(int tickCounter) {
      if (this.pact != null && this.level instanceof ServerLevel server) {
         if (tickCounter % 20 == 0) {
            if (this.sigilDemon() != this.pact) {
               this.endPact(Component.translatable("conclave.ae2.ended.sigil"));
               return;
            }

            if (ConclaveAltar.problem(this.level, this.worldPosition, ConclaveAltar.Size.of(this.pact.rank())) != null) {
               this.endPact(Component.translatable("conclave.ae2.ended.altar"));
               return;
            }

            Component crowded = this.crowding();
            if (crowded != null) {
               this.endPact(crowded);
               return;
            }

            boolean holds = this.pactHolds();
            if (holds != this.lastHolds) {
               this.lastHolds = holds;
               this.pactChanged();
            } else {
               this.updateChannels();
            }

            server.sendParticles(
               ParticleTypes.SOUL_FIRE_FLAME,
               this.worldPosition.getX() + 0.5,
               this.worldPosition.getY() + 1.6,
               this.worldPosition.getZ() + 0.5,
               3,
               0.3,
               0.3,
               0.3,
               0.01
            );
         }

         if (server.getGameTime() % 240L == 0L) {
            this.callSound(server);
         }

         IGrid grid = this.mainNode.getGrid();
         if (this.pact == Demon.MARBAS && grid != null && this.pactHolds()) {
            this.workshop.tick(grid, server.getServer().getTickCount());
         } else {
            this.workshop.reset();
         }

         if (server.getGameTime() >= this.nextTribute && this.pactHolds()) {
            this.collectTribute();
         }
      }
   }

   private void callSound(ServerLevel server) {
      switch (this.pact) {
         case PAIMON:
            server.playSound(null, this.worldPosition, SoundEvents.RAVAGER_ROAR, SoundSource.HOSTILE, 0.7F, 0.8F);
            server.playSound(null, this.worldPosition, SoundEvents.CAMEL_AMBIENT, SoundSource.HOSTILE, 1.0F, 0.7F);
            break;
         case BELIAL:
            server.playSound(null, this.worldPosition, SoundEvents.FIRECHARGE_USE, SoundSource.HOSTILE, 0.8F, 0.7F);
            server.playSound(null, this.worldPosition, SoundEvents.BLAZE_AMBIENT, SoundSource.HOSTILE, 0.6F, 0.6F);
            break;
         case BUNE:
            server.playSound(null, this.worldPosition, SoundEvents.ENDER_DRAGON_GROWL, SoundSource.HOSTILE, 0.35F, 1.3F);
            break;
         case GLASYA_LABOLAS:
            server.playSound(null, this.worldPosition, SoundEvents.WOLF_HOWL, SoundSource.HOSTILE, 1.0F, 0.6F);
            break;
         case MARBAS:
            server.playSound(null, this.worldPosition, SoundEvents.POLAR_BEAR_WARNING, SoundSource.HOSTILE, 1.0F, 0.5F);
            server.playSound(null, this.worldPosition, SoundEvents.ANVIL_USE, SoundSource.HOSTILE, 0.4F, 0.7F);
            break;
         case ZAGAN:
            server.playSound(null, this.worldPosition, SoundEvents.RAVAGER_AMBIENT, SoundSource.HOSTILE, 0.8F, 0.6F);
            server.playSound(null, this.worldPosition, (SoundEvent)SoundEvents.ARMOR_EQUIP_GOLD.value(), SoundSource.HOSTILE, 1.0F, 0.8F);
      }
   }

   public boolean collectTribute() {
      Demon demon = this.pact;
      EntityType<?> wanted = this.whim();
      if (!(demon != null && wanted != null && this.level instanceof ServerLevel server)) {
         return false;
      } else if (!this.payTribute(demon.tribute(), soul -> soul.entityType() == wanted)
         && !this.payTribute(2 * demon.tribute(), soul -> demon.theme().contains(soul.entityType()))) {
         this.endPact(Component.translatable("conclave.ae2.ended.tribute", new Object[]{demon.tribute(), wanted.getDescription(), 2 * demon.tribute()}));
         return false;
      } else {
         this.pickWhim(server);
         this.nextTribute = server.getGameTime() + ((Integer)Config.CONCLAVE_TRIBUTE_INTERVAL.get()).intValue();
         this.setChanged();
         return true;
      }
   }

   private boolean payTribute(int amount, Predicate<SoulKey> accepts) {
      IGrid grid = this.mainNode.getGrid();
      return grid != null && SoulPayments.take(grid, amount, IActionSource.ofMachine(this), false, accepts);
   }

   public List<IPatternDetails> getAvailablePatterns() {
      return this.pact == Demon.PAIMON && this.pactHolds() && this.level != null && !this.level.isClientSide ? PaimonPattern.all(this.level) : List.of();
   }

   public int getPatternPriority() {
      return -1000;
   }

   public boolean pushPattern(IPatternDetails details, KeyCounter[] inputHolder) {
      if (this.pact == Demon.PAIMON && this.pactHolds() && details instanceof PaimonPattern pattern && this.level != null) {
         List<ItemStack> results = pattern.craft(inputHolder, this.level);
         if (results == null) {
            return false;
         }

         results.forEach(this::queueReturn);
         this.flushReturnBuffer();
         this.crafts++;
         this.setChanged();
         return true;
      } else {
         return false;
      }
   }

   public boolean isBusy() {
      return this.pact != Demon.PAIMON || !this.pactHolds();
   }

   private void updateChannels() {
      IGrid wanted = this.pact == Demon.BELIAL && this.pactHolds() ? this.mainNode.getGrid() : null;
      if (this.freedGrid != null && this.freedGrid != wanted) {
         forceChannels(this.freedGrid, null);
         this.freedGrid = null;
      }

      if (wanted != null && this.freedGrid == null) {
         forceChannels(wanted, ChannelMode.INFINITE);
         this.freedGrid = wanted;
      }
   }

   private void releaseChannels() {
      if (this.freedGrid != null) {
         forceChannels(this.freedGrid, null);
         this.freedGrid = null;
      }
   }

   private static void forceChannels(IGrid grid, @Nullable ChannelMode mode) {
      if (grid.getPathingService() instanceof PathingService pathing) {
         pathing.setForcedChannelMode(mode);
      }
   }

   @Override
   public void setRemoved() {
      this.releaseChannels();
      super.setRemoved();
   }

   @Override
   public void onChunkUnloaded() {
      this.releaseChannels();
      super.onChunkUnloaded();
   }

   public void mountInventories(IStorageMounts mounts) {
      if (this.pact == Demon.BUNE && this.pactHolds() && this.vaultId != null && this.level instanceof ServerLevel server) {
         mounts.mount(BuneVault.get(server.getServer(), this.vaultId));
      }

      if (this.pact == Demon.ZAGAN && this.pactHolds() && this.level instanceof ServerLevel server) {
         if (this.crucible == null) {
            this.crucible = new ZaganCrucible(this, server);
         }

         mounts.mount(this.crucible, 2147483646);
      }
   }

   public long pendingAmount() {
      long total = 0L;

      for (GenericStack stack : this.getPendingKeys()) {
         total += stack.amount();
      }

      return total;
   }

   public void queueTransmuted(AEKey what, long amount) {
      this.queueReturn(what, amount);
   }

   @Nullable
   public UUID vaultId() {
      return this.vaultId;
   }

   public Component getDisplayName() {
      return this.getBlockState().getBlock().getName();
   }

   @Nullable
   public AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
      return new ConclaveMenu(containerId, inventory, this);
   }

   @Override
   List<Component> describeStatus() {
      List<Component> lines = new ArrayList<>();
      lines.add(Component.translatable("block.ae2.conclave_throne"));
      Demon demon = this.sigilDemon();
      if (this.pact != null) {
         lines.add(Component.translatable("conclave.ae2.status.pact", new Object[]{this.pact.displayName()}));
         lines.add(this.pact.boon());
         lines.add(
            Component.translatable(
               "conclave.ae2.status.tribute", new Object[]{this.pact.tribute(), this.whim().getDescription(), this.ticksToTribute() / 20}
            )
         );
         lines.add(
            Component.translatable(
               "conclave.ae2.status.tribute_theme",
               new Object[]{2 * this.pact.tribute(), ComponentUtils.formatList(this.pact.theme(), EntityType::getDescription)}
            )
         );
         if (this.pact == Demon.MARBAS) {
            lines.add(Component.translatable("conclave.ae2.status.workshop", new Object[]{this.workshop.accelerated()}));
         }

         if (this.pact == Demon.BUNE && this.vaultId != null && this.level instanceof ServerLevel server) {
            BuneVault vault = BuneVault.get(server.getServer(), this.vaultId);
            lines.add(Component.translatable("conclave.ae2.status.vault", new Object[]{vault.types(), vault.totalAmount()}));
         }
      } else if (demon != null) {
         lines.add(Component.translatable("conclave.ae2.status.sigil", new Object[]{demon.displayName()}));
         Component problem = this.summonProblem();
         lines.add((Component)(problem != null ? problem : Component.translatable("conclave.ae2.status.ready")));
      } else {
         lines.add(Component.translatable("conclave.ae2.problem.no_sigil"));
      }

      if (this.lastProblem != null && this.pact == null) {
         lines.add(this.lastProblem);
      }

      this.addNetworkStatus(lines);
      return lines;
   }

   public List<Component> windowStatus() {
      List<Component> lines = this.jadeStatus();
      return this.pact != null && lines.size() >= 2 ? List.copyOf(lines.subList(2, lines.size())) : lines;
   }

   @Override
   public List<ItemStack> getDropsOnRemoval() {
      List<ItemStack> drops = new ArrayList<>(super.getDropsOnRemoval());
      if (!this.sigil.isEmpty()) {
         drops.add(this.sigil.copy());
      }

      return drops;
   }

   protected void collectImplicitComponents(Builder components) {
      super.collectImplicitComponents(components);
      if (this.vaultId != null) {
         components.set(ModRegistry.BUNE_VAULT.get(), this.vaultId);
      }
   }

   protected void applyImplicitComponents(DataComponentInput input) {
      super.applyImplicitComponents(input);
      UUID stored = (UUID)input.get(ModRegistry.BUNE_VAULT.get());
      if (stored != null) {
         this.vaultId = stored;
      }
   }

   @Override
   protected void saveAdditional(CompoundTag tag, Provider registries) {
      super.saveAdditional(tag, registries);
      this.saveClientState(tag, registries);
      tag.putLong("nextTribute", this.nextTribute);
      tag.putLong("pactSince", this.pactSince);
      tag.putLong("crafts", this.crafts);
      if (this.whim != null) {
         tag.putString("whim", EntityType.getKey(this.whim).toString());
      }

      if (this.vaultId != null) {
         tag.putUUID("vault", this.vaultId);
      }
   }

   @Override
   protected void loadAdditional(CompoundTag tag, Provider registries) {
      super.loadAdditional(tag, registries);
      this.loadClientState(tag, registries);
      this.nextTribute = tag.getLong("nextTribute");
      this.pactSince = tag.getLong("pactSince");
      this.crafts = tag.getLong("crafts");
      this.whim = (EntityType<?>)EntityType.byString(tag.getString("whim")).orElse(null);
      this.vaultId = tag.hasUUID("vault") ? tag.getUUID("vault") : null;
   }

   private void saveClientState(CompoundTag tag, Provider registries) {
      if (!this.sigil.isEmpty()) {
         tag.put("sigil", this.sigil.save(registries));
      }

      if (this.pact != null) {
         tag.putString("pact", this.pact.id());
      }

      if (this.preview != null) {
         tag.putString("preview", this.preview.id());
      }
   }

   private void loadClientState(CompoundTag tag, Provider registries) {
      this.sigil = tag.contains("sigil") ? ItemStack.parse(registries, tag.getCompound("sigil")).orElse(ItemStack.EMPTY) : ItemStack.EMPTY;
      this.pact = null;
      this.preview = null;

      for (Demon demon : Demon.values()) {
         if (demon.id().equals(tag.getString("pact"))) {
            this.pact = demon;
         }

         if (demon.id().equals(tag.getString("preview"))) {
            this.preview = demon;
         }
      }
   }

   public CompoundTag getUpdateTag(Provider registries) {
      CompoundTag tag = super.getUpdateTag(registries);
      this.saveClientState(tag, registries);
      return tag;
   }

   public void handleUpdateTag(CompoundTag tag, Provider registries) {
      this.loadClientState(tag, registries);
   }

   @Nullable
   public Packet<ClientGamePacketListener> getUpdatePacket() {
      return ClientboundBlockEntityDataPacket.create(this);
   }

   public void onDataPacket(Connection net, ClientboundBlockEntityDataPacket packet, Provider registries) {
      this.handleUpdateTag(packet.getTag(), registries);
   }

   public record Requirement(GenericStack need, long have) {
      public boolean met() {
         return this.have >= this.need.amount();
      }
   }
}
