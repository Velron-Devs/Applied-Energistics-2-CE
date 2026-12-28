package appeng.blockentity.occult;

import appeng.api.config.FuzzyMode;
import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetails.IInput;
import appeng.api.networking.IGrid;
import appeng.api.networking.crafting.ICraftingCPU;
import appeng.api.networking.crafting.ICraftingService;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.block.occult.RitualChamberBlock;
import appeng.core.definitions.occult.Config;
import appeng.core.definitions.occult.ModRegistry;
import appeng.items.occult.ThaumaturgicCardItem;
import appeng.api.integrations.occultism.chamber.ChamberMaterials;
import appeng.helpers.occult.ChamberTier;
import appeng.helpers.occult.ChamberTrack;
import appeng.helpers.occult.MaterialAllocation;
import appeng.menu.occult.RitualChamberMenu;
import appeng.api.integrations.occultism.pattern.NetworkRitualInputs;
import appeng.api.integrations.occultism.pattern.RitualCache;
import appeng.api.integrations.occultism.pattern.RitualPatternDetails;
import appeng.api.integrations.occultism.pattern.SoulGemFillPattern;
import appeng.api.integrations.occultism.pattern.SpiritFirePattern;
import appeng.api.integrations.occultism.soul.OccultaeFakePlayer;
import appeng.api.integrations.occultism.soul.SoulKey;
import appeng.api.integrations.occultism.summoner.SummonTarget;
import com.google.common.collect.UnmodifiableIterator;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import com.klikli_dev.occultism.registry.OccultismParticles;
import com.klikli_dev.occultism.registry.OccultismSounds;
import it.unimi.dsi.fastutil.objects.Object2LongMap.Entry;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.Connection;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.LootParams.Builder;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

public class RitualChamberBlockEntity extends AbstractRitualHostBlockEntity implements MenuProvider {
   public static final int STORAGE_SLOTS = 27;
   public static final int UPGRADE_SLOTS = 2;
   public static final int EVOLVE_TICKS = 100;
   private static final int MAX_EVOLVE_ICONS = 12;
   private static final long EXACT_REPAIR_MEMORY_TICKS = 6000L;
   private final Map<AEItemKey, Long> exactRepairsSeen = new LinkedHashMap<>();
   private final Map<Item, Long> wornTypesSeen = new HashMap<>();
   private final Map<EntityType<?>, Long> soulGemSeen = new LinkedHashMap<>();
   private final Map<EntityType<?>, SoulGemFillPattern> soulGemPatterns = new HashMap<>();
   private final Map<AEItemKey, Optional<RitualPatternDetails>> exactRepairPatterns = new HashMap<>();
   private final Map<ResourceLocation, Integer> embedded = new HashMap<>();
   @Nullable
   private Map<ChamberTrack, Integer> trackLevels = new EnumMap<>(ChamberTrack.class);
   private final ItemStackHandler storage = new ItemStackHandler(27) {
      public boolean isItemValid(int slot, ItemStack stack) {
         return RitualChamberBlockEntity.this.isUsefulMaterial(stack);
      }

      protected void onContentsChanged(int slot) {
         RitualChamberBlockEntity.this.setChanged();
      }
   };
   private final ItemStackHandler upgrades = new ItemStackHandler(2) {
      public boolean isItemValid(int slot, ItemStack stack) {
         if (!(stack.getItem() instanceof ThaumaturgicCardItem)) {
            return false;
         }

         int sameType = 0;

         for (int other = 0; other < this.getSlots(); other++) {
            if (other != slot && this.getStackInSlot(other).is(stack.getItem())) {
               sameType += this.getStackInSlot(other).getCount();
            }
         }

         return sameType < 1;
      }

      public int getSlotLimit(int slot) {
         return 1;
      }

      protected void onContentsChanged(int slot) {
         RitualChamberBlockEntity.this.setChanged();
      }
   };
   private final IItemHandler automationStorage = new RitualChamberBlockEntity.InsertOnlyHandler();
   private final List<RitualChamberBlockEntity.Running> running = new ArrayList<>();
   private long evolveEndTime = -1L;
   @Nullable
   private ChamberTier evolveTarget;
   private final List<ItemStack> evolveIcons = new ArrayList<>();
   private boolean transferring;

   public RitualChamberBlockEntity(BlockPos pos, BlockState state) {
      super((BlockEntityType<?>)ModRegistry.RITUAL_CHAMBER_BE.get(), pos, state, EnumSet.allOf(Direction.class), 1 + 2 * tierOf(state).ordinal());
   }

   private static ChamberTier tierOf(BlockState state) {
      return state.getBlock() instanceof RitualChamberBlock chamber ? chamber.tier() : ChamberTier.EMPTY;
   }

   public ChamberTier tier() {
      return tierOf(this.getBlockState());
   }

   public ItemStackHandler storage() {
      return this.storage;
   }

   public IItemHandler automationStorage() {
      return this.automationStorage;
   }

   public ItemStackHandler upgrades() {
      return this.upgrades;
   }

   @Nullable
   public ThaumaturgicCardItem.Effect bestCard() {
      ThaumaturgicCardItem.Effect best = null;

      for (int slot = 0; slot < this.upgrades.getSlots(); slot++) {
         if (this.upgrades.getStackInSlot(slot).getItem() instanceof ThaumaturgicCardItem card && (best == null || card.effect().speedup() > best.speedup())) {
            best = card.effect();
         }
      }

      return best;
   }

   public int ritualTicks(RitualRecipe recipe) {
      int base = Math.max(1, (int)Math.ceil(recipe.getDuration() * 20 * (Double)Config.CHAMBER_DURATION_MULTIPLIER.get()));
      ThaumaturgicCardItem.Effect card = this.bestCard();
      return card == null ? base : card.apply(base);
   }

   public List<MaterialAllocation.Line> nextTierLines() {
      ChamberTier target = this.tier().next();
      return target != null && this.level != null
         ? MaterialAllocation.allocate(ChamberMaterials.forTier(target, this.level), this.embedded, this.storage, false)
         : List.of();
   }

   public Map<ChamberMaterials.Material, Integer> missingMaterials() {
      return missingOf(this.nextTierLines());
   }

   public Map<ChamberMaterials.Material, Integer> missingForTrack(ChamberTrack track) {
      return missingOf(this.trackLines(track));
   }

   private static Map<ChamberMaterials.Material, Integer> missingOf(List<MaterialAllocation.Line> lines) {
      Map<ChamberMaterials.Material, Integer> missing = new LinkedHashMap<>();

      for (MaterialAllocation.Line line : lines) {
         if (line.missing() > 0) {
            missing.put(line.material(), line.missing());
         }
      }

      return missing;
   }

   private Map<ChamberTrack, Integer> levels() {
      if (this.trackLevels == null) {
         this.trackLevels = this.deriveTrackLevels();
      }

      return this.trackLevels;
   }

   private Map<ChamberTrack, Integer> deriveTrackLevels() {
      Map<ChamberTrack, Integer> derived = new EnumMap<>(ChamberTrack.class);
      if (this.level == null) {
         return derived;
      }

      for (ChamberTrack track : ChamberTrack.values()) {
         int reached = 0;

         for (ChamberTrack.Level step : track.levels()) {
            if (this.tier().ordinal() < step.minTier().ordinal() || !this.covers(step.pentacle())) {
               break;
            }

            reached++;
         }

         derived.put(track, reached);
      }

      return derived;
   }

   private boolean covers(ResourceLocation pentacle) {
      return ChamberMaterials.forTrackLevel(pentacle, this.level).stream().allMatch(m -> this.embedded.getOrDefault(m.key(), 0) >= m.required());
   }

   public int trackLevel(ChamberTrack track) {
      return this.levels().getOrDefault(track, 0);
   }

   public Optional<ChamberTrack.Level> nextLevel(ChamberTrack track) {
      int reached = this.trackLevel(track);
      return reached < track.levels().size() ? Optional.of(track.levels().get(reached)) : Optional.empty();
   }

   public List<MaterialAllocation.Line> trackLines(ChamberTrack track) {
      return this.nextLevel(track)
         .filter(next -> this.level != null)
         .map(next -> MaterialAllocation.allocate(ChamberMaterials.forTrackLevel(next.pentacle(), this.level), this.embedded, this.storage, false))
         .orElse(List.of());
   }

   public boolean canUpgrade(ChamberTrack track) {
      Optional<ChamberTrack.Level> next = this.nextLevel(track);
      return next.isPresent()
         && !this.isEvolving()
         && this.tier().ordinal() >= next.get().minTier().ordinal()
         && MaterialAllocation.complete(this.trackLines(track));
   }

   public boolean upgradeTrack(ChamberTrack track) {
      if (this.level != null && !this.level.isClientSide && this.canUpgrade(track)) {
         ChamberTrack.Level next = this.nextLevel(track).orElseThrow();

         for (MaterialAllocation.Line line : MaterialAllocation.allocate(
            ChamberMaterials.forTrackLevel(next.pentacle(), this.level), this.embedded, this.storage, true
         )) {
            this.embedded.merge(line.material().key(), line.fromStorage(), Integer::sum);
         }

         this.levels().put(track, this.trackLevel(track) + 1);
         this.markPatternsDirty();
         this.level.playSound(null, this.worldPosition, SoundEvents.RESPAWN_ANCHOR_CHARGE, SoundSource.BLOCKS, 1.0F, 1.0F);
         if (this.level instanceof ServerLevel server) {
            server.sendParticles(
               spiritFlame(), this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 1.1, this.worldPosition.getZ() + 0.5, 30, 0.4, 0.2, 0.4, 0.02
            );
         }

         this.setChanged();
         this.syncToClient();
         return true;
      } else {
         return false;
      }
   }

   public Set<ResourceLocation> unlockedPentacles() {
      Set<ResourceLocation> unlocked = new HashSet<>(this.tier().unlockedPentacles());

      for (ChamberTrack track : ChamberTrack.values()) {
         track.levels().subList(0, Math.min(this.trackLevel(track), track.levels().size())).forEach(step -> unlocked.add(step.pentacle()));
      }

      return unlocked;
   }

   public boolean isUsefulMaterial(ItemStack stack) {
      if (!stack.isEmpty() && this.level != null) {
         List<ChamberMaterials.Material> materials = new ArrayList<>();
         ChamberTier target = this.tier().next();
         if (target != null) {
            materials.addAll(ChamberMaterials.forTier(target, this.level));
         }

         for (ChamberTrack track : ChamberTrack.values()) {
            this.nextLevel(track).ifPresent(next -> materials.addAll(ChamberMaterials.forTrackLevel(next.pentacle(), this.level)));
         }

         return materials.stream().anyMatch(m -> m.accepts().test(stack));
      } else {
         return false;
      }
   }

   public int insertMaterial(ItemStack stack) {
      ItemStack remaining = stack.copy();

      for (int slot = 0; slot < this.storage.getSlots() && !remaining.isEmpty(); slot++) {
         remaining = this.storage.insertItem(slot, remaining, false);
      }

      int inserted = stack.getCount() - remaining.getCount();
      stack.shrink(inserted);
      return inserted;
   }

   public boolean isEvolving() {
      return this.evolveEndTime >= 0L;
   }

   public boolean canEvolve() {
      return this.tier().next() != null && !this.isEvolving() && this.running.isEmpty() && MaterialAllocation.complete(this.nextTierLines());
   }

   public boolean startEvolution() {
      if (this.level != null && !this.level.isClientSide && this.canEvolve()) {
         ChamberTier target = this.tier().next();
         List<MaterialAllocation.Line> consumed = MaterialAllocation.allocate(ChamberMaterials.forTier(target, this.level), this.embedded, this.storage, true);
         this.evolveIcons.clear();

         for (MaterialAllocation.Line line : consumed) {
            if (line.fromStorage() > 0 && this.evolveIcons.size() < 12) {
               this.evolveIcons.add(line.material().icon().copyWithCount(1));
            }

            this.embedded.merge(line.material().key(), line.fromStorage(), Integer::sum);
         }

         this.evolveTarget = target;
         this.evolveEndTime = this.level.getGameTime() + 100L;
         this.level.playSound(null, this.worldPosition, (SoundEvent)OccultismSounds.START_RITUAL.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
         this.level.playSound(null, this.worldPosition, SoundEvents.BEACON_ACTIVATE, SoundSource.BLOCKS, 0.6F, 1.4F);
         this.setChanged();
         this.syncToClient();
         return true;
      } else {
         return false;
      }
   }

   public boolean evolveInstantly() {
      if (!this.startEvolution()) {
         return false;
      }

      this.finishEvolution();
      return true;
   }

   private void tickEvolution(ServerLevel server) {
      long left = this.evolveEndTime - server.getGameTime();
      float progress = 1.0F - (float)Math.max(0L, left) / 100.0F;
      double cx = this.worldPosition.getX() + 0.5;
      double cy = this.worldPosition.getY() + 1.2;
      double cz = this.worldPosition.getZ() + 0.5;
      double radius = 1.6 * (1.0F - progress) + 0.2;
      double angle = server.getGameTime() * (0.25 + progress * 0.8);

      for (int i = 0; i < 4; i++) {
         double a = angle + i * Math.PI / 2.0;
         server.sendParticles(spiritFlame(), cx + Math.cos(a) * radius, cy + progress * 0.4, cz + Math.sin(a) * radius, 1, 0.0, 0.0, 0.0, 0.0);
      }

      if (left % 4L == 0L) {
         server.sendParticles(ae2Spark(), cx + Math.cos(-angle) * radius, cy, cz + Math.sin(-angle) * radius, 3, 0.05, 0.05, 0.05, 0.05);
      }

      if (!this.evolveIcons.isEmpty() && left % 3L == 0L) {
         ItemStack icon = this.evolveIcons.get((int)(server.getGameTime() / 3L % this.evolveIcons.size()));
         server.sendParticles(
            new ItemParticleOption(ParticleTypes.ITEM, icon), cx + Math.cos(angle) * radius, cy, cz + Math.sin(angle) * radius, 2, 0.05, 0.05, 0.05, 0.02
         );
      }

      if (left % 20L == 0L && left > 0L) {
         server.playSound(null, this.worldPosition, SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.BLOCKS, 0.8F, 0.6F + progress);
      }

      if (left <= 0L) {
         this.finishEvolution();
      }
   }

   private void finishEvolution() {
      if (this.level instanceof ServerLevel server && this.evolveTarget != null) {
         ChamberTier target = this.evolveTarget;
         this.evolveEndTime = -1L;
         this.evolveTarget = null;
         this.evolveIcons.clear();
         BlockPos pos = this.worldPosition;
         this.upgradeTo(target);
         server.playSound(null, pos, (SoundEvent)OccultismSounds.POOF.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
         server.playSound(null, pos, SoundEvents.END_PORTAL_SPAWN, SoundSource.BLOCKS, 0.5F, 1.6F);
         server.sendParticles(ParticleTypes.FLASH, pos.getX() + 0.5, pos.getY() + 1.2, pos.getZ() + 0.5, 1, 0.0, 0.0, 0.0, 0.0);
         server.sendParticles(ParticleTypes.END_ROD, pos.getX() + 0.5, pos.getY() + 1.1, pos.getZ() + 0.5, 40, 0.3, 0.3, 0.3, 0.12);
         server.sendParticles(spiritFlame(), pos.getX() + 0.5, pos.getY() + 1.1, pos.getZ() + 0.5, 40, 0.5, 0.2, 0.5, 0.04);
      }
   }

   private void upgradeTo(ChamberTier target) {
      Level lvl = this.level;
      BlockPos pos = this.worldPosition;
      CompoundTag data = this.saveWithoutMetadata(lvl.registryAccess());
      BlockState upgradedState = (BlockState)((RitualChamberBlock)ModRegistry.RITUAL_CHAMBERS.get(target).get())
         .defaultBlockState()
         .setValue(RitualChamberBlock.FACING, (Direction)this.getBlockState().getValue(RitualChamberBlock.FACING));
      this.transferring = true;
      lvl.setBlock(pos, upgradedState, 3);
      if (lvl.getBlockEntity(pos) instanceof RitualChamberBlockEntity upgraded) {
         upgraded.loadWithComponents(data, lvl.registryAccess());
         upgraded.setChanged();
         upgraded.syncToClient();
      }
   }

   private static ParticleOptions spiritFlame() {
      return (ParticleOptions)OccultismParticles.SPIRIT_FIRE_FLAME.get();
   }

   private static ParticleOptions ae2Spark() {
      ParticleType<?> type = (ParticleType<?>)BuiltInRegistries.PARTICLE_TYPE.get(ResourceLocation.fromNamespaceAndPath("ae2", "lightning"));
      return type instanceof SimpleParticleType simple ? simple : ParticleTypes.ELECTRIC_SPARK;
   }

   public int coprocessorsInNetwork() {
      IGrid grid = this.mainNode.getGrid();
      if (grid == null) {
         return 0;
      }

      int total = 0;
      UnmodifiableIterator var3 = grid.getCraftingService().getCpus().iterator();

      while (var3.hasNext()) {
         ICraftingCPU cpu = (ICraftingCPU)var3.next();
         total += cpu.getCoProcessors();
      }

      return total;
   }

   public int ritualCapacity() {
      IGrid grid = this.mainNode.getGrid();
      if (grid == null) {
         return 0;
      }

      int usedByOthers = 0;

      for (RitualChamberBlockEntity other : grid.getMachines(RitualChamberBlockEntity.class)) {
         if (other != this) {
            usedByOthers += other.runningCount();
         }
      }

      return Math.max(0, Math.min(this.tierParallelLimit(), this.coprocessorsInNetwork() - usedByOthers));
   }

   public int tierParallelLimit() {
      int base = (Integer)Config.CHAMBER_PARALLEL_BASE.get();
      return base <= 0 ? Integer.MAX_VALUE : base << Math.max(0, this.tier().ordinal() - ChamberTier.FOLIOT.ordinal());
   }

   public static int ritualPowerCost(RitualRecipe recipe) {
      return (int)Math.round((Double)Config.CHAMBER_POWER_PER_RITUAL.get() * ChamberTrack.spiritFactor(recipe.getPentacleId()));
   }

   public int runningCount() {
      return this.running.size();
   }

   @Nullable
   private RitualChamberBlockEntity.Running nextRitual() {
      RitualChamberBlockEntity.Running next = null;

      for (RitualChamberBlockEntity.Running ritual : this.running) {
         if (next == null || ritual.remaining < next.remaining) {
            next = ritual;
         }
      }

      return next;
   }

   public int nextRitualPermille() {
      RitualChamberBlockEntity.Running next = this.nextRitual();
      return next != null && next.total > 0 ? Math.max(0, Math.min(1000, (int)((next.total - next.remaining) * 1000L / next.total))) : 0;
   }

   public int nextRitualRemainingTicks() {
      RitualChamberBlockEntity.Running next = this.nextRitual();
      return next == null ? 0 : Math.max(0, next.remaining);
   }

   @Override
   protected List<IPatternDetails> computePatterns() {
      Set<ResourceLocation> unlocked = this.unlockedPentacles();
      if (!unlocked.isEmpty() && this.level != null) {
         List<IPatternDetails> patterns = new ArrayList<>();
         Set<AEItemKey> exactRepairs = this.exactRepairTargets();

         for (RecipeHolder<RitualRecipe> holder : RitualCache.chamberRecipes(this.level)) {
            if (unlocked.contains(((RitualRecipe)holder.value()).getPentacleId()) && RitualPatternDetails.isLampRepair((RitualRecipe)holder.value())) {
               for (AEItemKey repaired : exactRepairs) {
                  this.exactRepairPatterns
                     .computeIfAbsent(repaired, key -> Optional.ofNullable(RitualPatternDetails.createExactRepair(holder, this.level, key)))
                     .ifPresent(patterns::add);
               }

               for (RitualPatternDetails repair : RitualCache.repairs(holder, this.level)) {
                  if (this.wornTypesSeen.containsKey(repair.outputKey().getItem())) {
                     patterns.add(repair);
                  }
               }
            }
         }

         patterns.addAll(this.ritualPatterns(r -> unlocked.contains(r.getPentacleId())));
         if ((Boolean)Config.CHAMBER_SOUL_GEM_PATTERNS.get()) {
            for (EntityType<?> type : this.soulGemTargets()) {
               patterns.add(this.soulGemPatterns.computeIfAbsent(type, SoulGemFillPattern::create));
            }
         }

         if ((Boolean)Config.CHAMBER_SPIRIT_FIRE_PATTERNS.get()) {
            patterns.addAll(SpiritFirePattern.all(this.level));
         }

         return patterns;
      } else {
         return List.of();
      }
   }

   private Set<EntityType<?>> soulGemTargets() {
      IGrid grid = this.mainNode.getGrid();
      if (grid != null && this.level != null && this.tier() != ChamberTier.EMPTY) {
         long now = this.level.getGameTime();

         for (Entry<AEKey> entry : grid.getStorageService().getCachedInventory()) {
            if (entry.getKey() instanceof SoulKey soul && entry.getLongValue() > 0L) {
               this.soulGemSeen.put(soul.entityType(), now);
            }
         }

         this.soulGemSeen
            .entrySet()
            .removeIf(e -> now - e.getValue() > 6000L && !grid.getCraftingService().isRequesting(SoulGemFillPattern.filledGem(e.getKey())));
         this.soulGemPatterns.keySet().retainAll(this.soulGemSeen.keySet());
         return new LinkedHashSet<>(this.soulGemSeen.keySet());
      } else {
         return Set.of();
      }
   }

   private boolean pushSoulGemFill(SoulGemFillPattern fill) {
      if (this.level != null && this.mainNode.isActive() && !this.isEvolving() && this.tier() != ChamberTier.EMPTY) {
         this.queueReturn(fill.outputKey(), 1L);
         this.setChanged();
         return true;
      } else {
         return false;
      }
   }

   private boolean pushSpiritFire(SpiritFirePattern fire, KeyCounter[] inputHolder) {
      if (this.level != null && this.mainNode.isActive() && !this.isEvolving() && this.tier() != ChamberTier.EMPTY) {
         long items = 0L;
         KeyCounter[] cost = inputHolder;
         int var6 = cost.length;

         for (int var7 = 0; var7 < var6; var7++) {
            for (Entry<AEKey> entry : cost[var7]) {
               items += entry.getLongValue();
            }
         }

         double costx = (Double)Config.CHAMBER_SPIRIT_FIRE_POWER.get() * Math.max(1L, items);
         if (!this.consumePower(costx)) {
            this.lastProblem = Component.translatable("message.ae2.chamber.no_power", new Object[]{(int)Math.ceil(costx)});
            return false;
         } else {
            this.queueReturn(fire.outputKey(), fire.outputAmount() * Math.max(1L, items));
            this.setChanged();
            return true;
         }
      } else {
         return false;
      }
   }

   private Set<AEItemKey> exactRepairTargets() {
      IGrid grid = this.mainNode.getGrid();
      if (grid != null && this.level != null) {
         long now = this.level.getGameTime();

         for (Item lampType : RitualCache.repairableLampTypes(this.level)) {
            for (Entry<AEKey> entry : grid.getStorageService().getCachedInventory().findFuzzy(AEItemKey.of(lampType), FuzzyMode.IGNORE_ALL)) {
               if (entry.getKey() instanceof AEItemKey key && key.getReadOnlyStack().getDamageValue() > 0) {
                  this.wornTypesSeen.put(lampType, now);
                  if (RitualPatternDetails.needsExactRepair(key.getReadOnlyStack(), this.level)) {
                     this.exactRepairsSeen.put(RitualPatternDetails.repairedKey(key.getReadOnlyStack(), this.level), now);
                  }
               }
            }
         }

         this.exactRepairsSeen
            .entrySet()
            .removeIf(
               e -> now - e.getValue() > 6000L
                  && !grid.getCraftingService().isRequesting((AEKey)e.getKey())
                  && this.running.stream().noneMatch(r -> ((AEItemKey)e.getKey()).equals(r.output))
            );
         this.wornTypesSeen.entrySet().removeIf(e -> {
            AEItemKey fresh = RitualPatternDetails.repairedKey(new ItemStack((ItemLike)e.getKey()), this.level);
            return now - e.getValue() > 6000L && !grid.getCraftingService().isRequesting(fresh) && this.running.stream().noneMatch(r -> fresh.equals(r.output));
         });
         this.exactRepairPatterns.keySet().retainAll(this.exactRepairsSeen.keySet());
         return new LinkedHashSet<>(this.exactRepairsSeen.keySet());
      } else {
         return Set.of();
      }
   }

   public boolean isBusy() {
      return this.isEvolving() || this.running.size() >= this.ritualCapacity();
   }

   public boolean pushPattern(IPatternDetails details, KeyCounter[] inputHolder) {
      if (details instanceof SoulGemFillPattern fill) {
         return this.pushSoulGemFill(fill);
      } else if (details instanceof SpiritFirePattern fire) {
         return this.pushSpiritFire(fire, inputHolder);
      } else if (!this.isBusy() && this.level != null && this.mainNode.isActive() && details instanceof RitualPatternDetails ritual) {
         RitualRecipe recipe = (RitualRecipe)ritual.recipe().value();
         if (!this.unlockedPentacles().contains(recipe.getPentacleId())) {
            return false;
         }

         List<ItemStack> inputs = new ArrayList<>();
         KeyCounter[] cost = inputHolder;
         int total = cost.length;

         for (int var8 = 0; var8 < total; var8++) {
            for (Entry<AEKey> entry : cost[var8]) {
               if (entry.getKey() instanceof AEItemKey key) {
                  inputs.add(key.toStack((int)entry.getLongValue()));
               } else if (!(entry.getKey() instanceof SoulKey)) {
                  return false;
               }
            }
         }

         int costx = ritualPowerCost(recipe);
         if (!this.consumePower(costx)) {
            this.lastProblem = Component.translatable("message.ae2.chamber.no_power", new Object[]{costx});
            return false;
         } else {
            total = this.ritualTicks(recipe);
            this.running
               .add(new RitualChamberBlockEntity.Running(ritual.recipe().id(), ritual.outputKey(), ritual.getPrimaryOutput().amount(), total, total, inputs));
            this.lastProblem = null;
            this.setChanged();
            this.syncToClient();
            return true;
         }
      } else {
         if (this.level != null && !this.isEvolving() && this.coprocessorsInNetwork() == 0) {
            this.lastProblem = Component.translatable("message.ae2.chamber.no_coprocessors");
         }

         return false;
      }
   }

   @Override
   protected void tickRitual() {
      if (this.level instanceof ServerLevel server) {
         if (this.isEvolving()) {
            this.tickEvolution(server);
         } else if (!this.running.isEmpty()) {
            boolean finished = false;
            Iterator<RitualChamberBlockEntity.Running> it = this.running.iterator();

            while (it.hasNext()) {
               RitualChamberBlockEntity.Running ritual = it.next();
               if (--ritual.remaining % 20 == 0) {
                  server.sendParticles(
                     ParticleTypes.WITCH,
                     this.worldPosition.getX() + 0.5,
                     this.worldPosition.getY() + 1.1,
                     this.worldPosition.getZ() + 0.5,
                     3,
                     0.3,
                     0.1,
                     0.3,
                     0.0
                  );
               }

               if (ritual.remaining <= 0) {
                  this.queueReturn(ritual.output, ritual.count);
                  this.recipe(ritual.recipeId)
                     .filter(r -> RitualPatternDetails.isLootSummon(r, this.level))
                     .ifPresent(r -> this.rollSummonLoot(r, ritual).forEach(this::queueReturn));
                  it.remove();
                  finished = true;
               }
            }

            if (finished) {
               this.level.playSound(null, this.worldPosition, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 1.0F, 1.0F);
               this.setChanged();
               this.syncToClient();
               this.flushReturnBuffer();
            }
         }
      }
   }

   private List<ItemStack> rollSummonLoot(RitualRecipe recipe, RitualChamberBlockEntity.Running ritual) {
      if (this.level instanceof ServerLevel server && recipe.getEntityToSummon().create(server) instanceof LivingEntity spirit) {
         spirit.moveTo(this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 1, this.worldPosition.getZ() + 0.5);
         FakePlayer var15 = OccultaeFakePlayer.get(server);
         LootParams params = new Builder(server)
            .withParameter(LootContextParams.THIS_ENTITY, spirit)
            .withParameter(LootContextParams.ORIGIN, spirit.position())
            .withParameter(LootContextParams.DAMAGE_SOURCE, server.damageSources().playerAttack(var15))
            .withOptionalParameter(LootContextParams.ATTACKING_ENTITY, var15)
            .withOptionalParameter(LootContextParams.DIRECT_ATTACKING_ENTITY, var15)
            .withParameter(LootContextParams.LAST_DAMAGE_PLAYER, var15)
            .withLuck(var15.getLuck())
            .create(LootContextParamSets.ENTITY);
         LootTable table = server.getServer().reloadableRegistries().getLootTable(spirit.getLootTable());
         ArrayList<ItemStack> loot = new ArrayList<>(table.getRandomItems(params));
         spirit.discard();
         long alreadyDelivered = ritual.count;

         for (ItemStack stack : loot) {
            if (alreadyDelivered > 0L && stack.is(ritual.output.getItem())) {
               int deduct = (int)Math.min(alreadyDelivered, stack.getCount());
               stack.shrink(deduct);
               alreadyDelivered -= deduct;
            }
         }

         loot.removeIf(ItemStack::isEmpty);
         return loot;
      } else {
         return List.of();
      }
   }

   private Optional<RitualRecipe> recipe(ResourceLocation id) {
      return this.level == null
         ? Optional.empty()
         : this.level.getRecipeManager().byKey(id).<Recipe>map(RecipeHolder::value).filter(RitualRecipe.class::isInstance).map(RitualRecipe.class::cast);
   }

   public int remainingTicks() {
      return this.running.isEmpty() ? 0 : this.running.getFirst().remaining;
   }

   @Override
   public List<ItemStack> getDropsOnRemoval() {
      if (this.transferring) {
         return List.of();
      }

      List<ItemStack> drops = new ArrayList<>(super.getDropsOnRemoval());
      this.running.forEach(r -> drops.addAll(r.consumed));

      for (ItemStackHandler handler : List.of(this.storage, this.upgrades)) {
         for (int slot = 0; slot < handler.getSlots(); slot++) {
            if (!handler.getStackInSlot(slot).isEmpty()) {
               drops.add(handler.getStackInSlot(slot).copy());
            }
         }
      }

      return drops;
   }

   public List<RecipeHolder<RitualRecipe>> preRituals() {
      if (this.level == null) {
         return List.of();
      }

      Set<ResourceLocation> unlocked = this.unlockedPentacles();
      return RitualCache.preRituals(this.level)
         .stream()
         .filter(holder -> unlocked.contains(((RitualRecipe)holder.value()).getPentacleId()))
         .sorted(Comparator.comparing(holder -> ((RitualRecipe)holder.value()).getPentacleId().getPath()))
         .toList();
   }

   public int preRitualMissingMask(RecipeHolder<RitualRecipe> pre) {
      IGrid grid = this.mainNode.getGrid();
      return grid != null && this.level != null ? NetworkRitualInputs.plan(grid, (RitualRecipe)pre.value(), this.level).missingMask() : -1;
   }

   public int preRitualCraftableMask(RecipeHolder<RitualRecipe> pre) {
      IGrid grid = this.mainNode.getGrid();
      if (grid != null && this.level != null) {
         RitualRecipe recipe = (RitualRecipe)pre.value();
         NetworkRitualInputs.Plan plan = NetworkRitualInputs.plan(grid, recipe, this.level);
         ICraftingService crafting = grid.getCraftingService();
         List<IInput> inputs = RitualPatternDetails.ritualInputs(recipe, this.level);
         int mask = 0;

         for (int i = 0; i < inputs.size() && i < plan.keys().size() && i < 30; i++) {
            if (plan.keys().get(i) == null) {
               for (GenericStack possible : inputs.get(i).getPossibleInputs()) {
                  if (!(possible.what() instanceof SoulKey) && crafting.isCraftable(possible.what())) {
                     mask |= 1 << i;
                     break;
                  }
               }
            }
         }

         if (!plan.catalystPresent()) {
            for (ItemStack option : recipe.getItemToUse().getItems()) {
               if (crafting.isCraftable(AEItemKey.of(option))) {
                  mask |= 1073741824;
                  break;
               }
            }
         }

         return mask;
      } else {
         return 0;
      }
   }

   public boolean requestPreRitual(ResourceLocation recipeId, @Nullable Player player) {
      IGrid grid = this.mainNode.getGrid();
      if (grid != null && !this.preRituals().stream().noneMatch(h -> h.id().equals(recipeId))) {
         SummonerBlockEntity summoner = summoners(grid).stream().min(Comparator.comparingInt(SummonerBlockEntity::pendingCount)).orElse(null);
         if (summoner == null) {
            this.lastProblem = Component.translatable("message.ae2.chamber.pre_ritual_no_summoner");
            return false;
         } else {
            boolean queued = summoner.request(new SummonTarget(false, recipeId), 1, player);
            this.lastProblem = queued ? null : summoner.lastProblem();
            return queued;
         }
      } else {
         return false;
      }
   }

   public boolean hasSummoner() {
      IGrid grid = this.mainNode.getGrid();
      return grid != null && !summoners(grid).isEmpty();
   }

   private static Set<SummonerBlockEntity> summoners(IGrid grid) {
      return grid.getMachines(SummonerBlockEntity.class);
   }

   public Component getDisplayName() {
      return this.getBlockState().getBlock().getName();
   }

   @Nullable
   public AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
      return new RitualChamberMenu(containerId, inventory, this);
   }

   @Override
   boolean statusStartsWithTitle() {
      return false;
   }

   @Override
   List<Component> describeStatus() {
      List<Component> lines = new ArrayList<>();
      lines.add(Component.translatable("message.ae2.chamber.tier", new Object[]{this.tier().displayName()}));
      lines.add(
         Component.translatable("message.ae2.chamber.coprocessors", new Object[]{this.coprocessorsInNetwork(), this.running.size(), this.ritualCapacity()})
      );
      ChamberTier target = this.tier().next();
      if (target == null) {
         lines.add(Component.translatable("message.ae2.chamber.max_tier"));
      } else {
         lines.add(Component.translatable("message.ae2.chamber.needs", new Object[]{target.displayName()}));
         this.missingMaterials()
            .forEach(
               (material, left) -> lines.add(
                  Component.translatable(
                     material.chalk() ? "message.ae2.chamber.missing_chalk" : "message.ae2.chamber.missing",
                     new Object[]{left, material.icon().getHoverName()}
                  )
               )
            );
      }

      for (ChamberTrack track : ChamberTrack.values()) {
         int reached = this.trackLevel(track);
         lines.add(
            Component.translatable(
               "message.ae2.chamber.track",
               new Object[]{
                  track.displayName(),
                  reached == 0 ? Component.translatable("gui.ae2.chamber.track_none") : track.levels().get(reached - 1).displayName(),
                  reached,
                  track.levels().size()
               }
            )
         );
      }

      this.addNetworkStatus(lines);
      if (this.lastProblem != null) {
         lines.add(this.lastProblem);
      }

      return lines;
   }

   public float evolutionProgress(float partialTick) {
      if (this.level != null && this.evolveEndTime >= 0L) {
         float left = (float)this.evolveEndTime - ((float)this.level.getGameTime() + partialTick);
         return Mth.clamp(1.0F - left / 100.0F, 0.0F, 1.0F);
      } else {
         return -1.0F;
      }
   }

   public List<ItemStack> evolutionIcons() {
      return this.evolveIcons;
   }

   @Nullable
   public ChamberTier evolutionTarget() {
      return this.evolveTarget;
   }

   public AABB renderBounds() {
      return new AABB(this.worldPosition).inflate(2.0, 2.0, 2.0);
   }

   @Override
   protected void saveAdditional(CompoundTag tag, Provider registries) {
      super.saveAdditional(tag, registries);
      tag.put("materials", this.saveEmbedded());
      this.saveTracks(tag);
      tag.put("storage", this.storage.serializeNBT(registries));
      tag.put("upgrades", this.upgrades.serializeNBT(registries));
      ListTag runningTag = new ListTag();

      for (RitualChamberBlockEntity.Running ritual : this.running) {
         runningTag.add(ritual.save(registries));
      }

      tag.put("running", runningTag);
      this.saveEvolution(tag, registries);
   }

   @Override
   protected void loadAdditional(CompoundTag tag, Provider registries) {
      super.loadAdditional(tag, registries);
      this.loadEmbedded(tag.getCompound("materials"));
      this.loadTracks(tag);
      if (tag.contains("storage")) {
         this.storage.deserializeNBT(registries, tag.getCompound("storage"));
      }

      if (tag.contains("upgrades")) {
         ItemStackHandler saved = new ItemStackHandler();
         saved.deserializeNBT(registries, tag.getCompound("upgrades"));

         for (int slot = 0; slot < saved.getSlots(); slot++) {
            ItemStack card = saved.getStackInSlot(slot);
            if (slot < this.upgrades.getSlots()) {
               this.upgrades.setStackInSlot(slot, card);
            } else if (!card.isEmpty()) {
               this.queueReturn(card);
            }
         }
      }

      this.running.clear();

      for (Tag entry : tag.getList("running", 10)) {
         RitualChamberBlockEntity.Running.load((CompoundTag)entry, registries).ifPresent(this.running::add);
      }

      this.loadEvolution(tag, registries);
      if (tag.contains("preRitual")) {
         CompoundTag pre = tag.getCompound("preRitual");
         if (pre.contains("activation")) {
            ItemStack.parse(registries, pre.getCompound("activation")).ifPresent(this::queueReturn);
         }
      }
   }

   private void saveEvolution(CompoundTag tag, Provider registries) {
      if (this.evolveEndTime >= 0L && this.evolveTarget != null) {
         tag.putLong("evolveEnd", this.evolveEndTime);
         tag.putString("evolveTarget", this.evolveTarget.getSerializedName());
         tag.put("evolveIcons", saveStacks(this.evolveIcons, registries));
      }
   }

   private void loadEvolution(CompoundTag tag, Provider registries) {
      this.evolveEndTime = tag.contains("evolveEnd") ? tag.getLong("evolveEnd") : -1L;
      this.evolveTarget = null;

      for (ChamberTier tier : ChamberTier.values()) {
         if (tier.getSerializedName().equals(tag.getString("evolveTarget"))) {
            this.evolveTarget = tier;
         }
      }

      if (this.evolveTarget == null) {
         this.evolveEndTime = -1L;
      }

      loadStacks(tag.getList("evolveIcons", 10), this.evolveIcons, registries);
   }

   private CompoundTag saveEmbedded() {
      CompoundTag materials = new CompoundTag();
      this.embedded.forEach((key, count) -> materials.putInt(key.toString(), count));
      return materials;
   }

   private void loadEmbedded(CompoundTag materials) {
      this.embedded.clear();

      for (String key : materials.getAllKeys()) {
         ResourceLocation id = ResourceLocation.tryParse(key);
         if (id != null) {
            this.embedded.put(id, materials.getInt(key));
         }
      }
   }

   protected void collectImplicitComponents(net.minecraft.core.component.DataComponentMap.Builder components) {
      super.collectImplicitComponents(components);
      if (!this.embedded.isEmpty()) {
         components.set(ModRegistry.CHAMBER_MATERIALS.get(), Map.copyOf(this.embedded));
      }
   }

   protected void applyImplicitComponents(DataComponentInput input) {
      super.applyImplicitComponents(input);
      Map<ResourceLocation, Integer> stored = (Map<ResourceLocation, Integer>)input.get(ModRegistry.CHAMBER_MATERIALS.get());
      if (stored != null) {
         this.embedded.clear();
         this.embedded.putAll(stored);
         this.trackLevels = null;
      }
   }

   private void saveTracks(CompoundTag tag) {
      if (this.trackLevels != null) {
         CompoundTag tracks = new CompoundTag();
         this.trackLevels.forEach((track, reached) -> tracks.putInt(track.id(), reached));
         tag.put("tracks", tracks);
      }
   }

   private void loadTracks(CompoundTag tag) {
      if (!tag.contains("tracks")) {
         this.trackLevels = null;
      } else {
         CompoundTag tracks = tag.getCompound("tracks");
         this.trackLevels = new EnumMap<>(ChamberTrack.class);

         for (ChamberTrack track : ChamberTrack.values()) {
            this.trackLevels.put(track, Math.clamp(tracks.getInt(track.id()), 0, track.levels().size()));
         }
      }
   }

   public void removeComponentsFromTag(CompoundTag tag) {
      super.removeComponentsFromTag(tag);
      tag.remove("materials");
   }

   private void syncToClient() {
      if (this.level != null && !this.level.isClientSide) {
         this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), 2);
      }
   }

   public CompoundTag getUpdateTag(Provider registries) {
      CompoundTag tag = super.getUpdateTag(registries);
      tag.put("materials", this.saveEmbedded());
      this.levels();
      this.saveTracks(tag);
      tag.putInt("running", this.running.size());
      this.saveEvolution(tag, registries);
      return tag;
   }

   public void handleUpdateTag(CompoundTag tag, Provider registries) {
      this.loadEmbedded(tag.getCompound("materials"));
      this.loadTracks(tag);
      this.loadEvolution(tag, registries);
   }

   @Nullable
   public Packet<ClientGamePacketListener> getUpdatePacket() {
      return ClientboundBlockEntityDataPacket.create(this);
   }

   public void onDataPacket(Connection net, ClientboundBlockEntityDataPacket packet, Provider registries) {
      this.handleUpdateTag(packet.getTag(), registries);
   }

   private final class InsertOnlyHandler implements IItemHandler {
      public int getSlots() {
         return RitualChamberBlockEntity.this.storage.getSlots();
      }

      public ItemStack getStackInSlot(int slot) {
         return RitualChamberBlockEntity.this.storage.getStackInSlot(slot);
      }

      public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
         return RitualChamberBlockEntity.this.storage.insertItem(slot, stack, simulate);
      }

      public ItemStack extractItem(int slot, int amount, boolean simulate) {
         return ItemStack.EMPTY;
      }

      public int getSlotLimit(int slot) {
         return RitualChamberBlockEntity.this.storage.getSlotLimit(slot);
      }

      public boolean isItemValid(int slot, ItemStack stack) {
         return RitualChamberBlockEntity.this.storage.isItemValid(slot, stack);
      }
   }

   private static final class Running {
      final ResourceLocation recipeId;
      final AEItemKey output;
      final long count;
      final int total;
      int remaining;
      final List<ItemStack> consumed;

      Running(ResourceLocation recipeId, AEItemKey output, long count, int total, int remaining, List<ItemStack> consumed) {
         this.recipeId = recipeId;
         this.output = output;
         this.count = count;
         this.total = total;
         this.remaining = remaining;
         this.consumed = new ArrayList<>(consumed);
      }

      CompoundTag save(Provider registries) {
         CompoundTag tag = new CompoundTag();
         tag.putString("recipe", this.recipeId.toString());
         tag.put("output", this.output.toStack().save(registries));
         tag.putLong("count", this.count);
         tag.putInt("total", this.total);
         tag.putInt("remaining", this.remaining);
         tag.put("consumed", AbstractGridBlockEntity.saveStacks(this.consumed, registries));
         return tag;
      }

      static Optional<RitualChamberBlockEntity.Running> load(CompoundTag tag, Provider registries) {
         ResourceLocation id = ResourceLocation.tryParse(tag.getString("recipe"));
         Optional<ItemStack> output = ItemStack.parse(registries, tag.getCompound("output"));
         if (id != null && !output.isEmpty()) {
            List<ItemStack> consumed = new ArrayList<>();
            AbstractGridBlockEntity.loadStacks(tag.getList("consumed", 10), consumed, registries);
            return Optional.of(
               new RitualChamberBlockEntity.Running(
                  id, AEItemKey.of(output.get()), tag.getLong("count"), tag.getInt("total"), tag.getInt("remaining"), consumed
               )
            );
         } else {
            return Optional.empty();
         }
      }
   }
}
