package appeng.blockentity.occult;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.crafting.IPatternDetails;
import appeng.api.networking.IGrid;
import appeng.api.networking.crafting.ICraftingProvider;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.IStorageMounts;
import appeng.api.storage.IStorageProvider;
import appeng.api.storage.MEStorage;
import appeng.core.definitions.occult.Config;
import appeng.core.definitions.occult.ModRegistry;
import appeng.core.definitions.occult.OccultModule;
import appeng.helpers.occult.Ascension;
import appeng.items.occult.ThaumaturgicCardItem;
import appeng.helpers.occult.ChamberTier;
import appeng.helpers.occult.ChamberTrack;
import appeng.menu.occult.SummonerMenu;
import appeng.api.integrations.occultism.pattern.NetworkRitualInputs;
import appeng.api.integrations.occultism.pattern.RitualCache;
import appeng.api.integrations.occultism.pattern.RitualPatternDetails;
import appeng.api.integrations.occultism.pattern.SummonRequestPattern;
import appeng.api.integrations.occultism.soul.OccultaeFakePlayer;
import appeng.api.integrations.occultism.soul.SoulCosts;
import appeng.api.integrations.occultism.soul.SoulKey;
import appeng.api.integrations.occultism.soul.SoulSummons;
import appeng.api.integrations.occultism.summoner.SummonRequestKey;
import appeng.api.integrations.occultism.summoner.SummonTarget;
import appeng.api.integrations.occultism.summoner.SummonerEntry;
import com.klikli_dev.occultism.crafting.recipe.RitualRecipe;
import it.unimi.dsi.fastutil.objects.Object2LongMap.Entry;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

public class SummonerBlockEntity extends AbstractGridBlockEntity implements MenuProvider, ICraftingProvider, IStorageProvider {
   public static final int MAX_COUNT = 64;
   private static final int KEEP_MAX_FAILURES = 3;
   public static final int KEEP_MAX = 32;
   private final Deque<SummonerBlockEntity.Request> queue = new ArrayDeque<>();
   @Nullable
   private SummonerBlockEntity.Request last;
   @Nullable
   private SummonTarget current;
   @Nullable
   private UUID currentPlayer;
   private ItemStack currentActivation = ItemStack.EMPTY;
   private List<GenericStack> currentRefunds = List.of();
   private final List<BlockPos> linkedAnchors = new ArrayList<>();
   public static final int MAX_ANCHORS = 16;
   @Nullable
   private BlockPos selectedAnchor;
   @Nullable
   private BlockPos currentAnchor;
   private int remainingTicks;
   private int totalTicks;
   private boolean powered;
   @Nullable
   private SummonTarget keepTarget;
   private int keepCount;
   @Nullable
   private UUID keepPlayer;
   private int keepFailures;
   public static final int UPGRADE_SLOTS = 2;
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
         SummonerBlockEntity.this.setChanged();
      }
   };
   private int powerRetry;
   @Nullable
   private Component lastProblem;
   private List<IPatternDetails> requestPatterns = List.of();
   private long nextRequestCheck;
   private static final int REQUEST_RETRY_TICKS = 10;
   private boolean requestPatternsDirty = true;

   public SummonerBlockEntity(BlockPos pos, BlockState state) {
      super((BlockEntityType<?>)ModRegistry.SUMMONER_BE.get(), pos, state, EnumSet.complementOf(EnumSet.of(Direction.UP)), 4.0);
      this.mainNode.addService(ICraftingProvider.class, this);
      this.mainNode.addService(IStorageProvider.class, this);
   }

   private List<SummonTarget> requestTargets() {
      IGrid grid = this.mainNode.getGrid();
      if (grid != null && this.level != null && this.mainNode.isActive()) {
         List<SummonTarget> targets = new ArrayList<>();

         for (Entry<AEKey> entry : grid.getStorageService().getCachedInventory()) {
            if (entry.getKey() instanceof SoulKey soul && entry.getLongValue() > 0L && !SoulReliquaryBlockEntity.isAlwaysSpared(soul.entityType())) {
               targets.add(new SummonTarget(true, EntityType.getKey(soul.entityType())));
            }
         }

         Set<ResourceLocation> pentacles = networkPentacles(grid);
         int tier = this.ascension().ordinal();

         for (RecipeHolder<RitualRecipe> holder : RitualCache.summonerRecipes(this.level)) {
            if (pentacles.contains(((RitualRecipe)holder.value()).getPentacleId())
               && ChamberTrack.spiritTier(((RitualRecipe)holder.value()).getPentacleId()).ordinal() <= tier) {
               targets.add(new SummonTarget(false, holder.id()));
            }
         }

         targets.sort(Comparator.<SummonTarget, Boolean>comparing(t -> !t.soul()).thenComparing(t -> t.id().toString()));
         return targets;
      } else {
         return List.of();
      }
   }

   private void refreshRequestPatterns() {
      List<IPatternDetails> found = new ArrayList<>();

      for (SummonTarget target : this.requestTargets()) {
         found.add(SummonRequestPattern.create(target));
      }

      if (!found.equals(this.requestPatterns)) {
         this.requestPatterns = List.copyOf(found);
         ICraftingProvider.requestUpdate(this.mainNode);
      }
   }

   public List<IPatternDetails> getAvailablePatterns() {
      return this.requestPatterns;
   }

   public boolean pushPattern(IPatternDetails details, KeyCounter[] inputs) {
      if (!(details instanceof SummonRequestPattern pattern && !this.isBusy() && this.mainNode.isActive())) {
         return false;
      } else if (this.level != null && this.level.getGameTime() >= this.nextRequestCheck) {
         SummonTarget target = pattern.target();
         IGrid grid = this.mainNode.getGrid();
         if (grid == null) {
            return false;
         }

         this.nextRequestCheck = this.level.getGameTime() + 10L;
         if (target.soul()) {
            if (grid.getStorageService().getCachedInventory().get(SoulKey.of((EntityType<?>)BuiltInRegistries.ENTITY_TYPE.get(target.id()))) <= 0L) {
               this.lastProblem = Component.translatable(
                  "message.ae2.summoner.no_soul", new Object[]{((EntityType)BuiltInRegistries.ENTITY_TYPE.get(target.id())).getDescription()}
               );
               return false;
            }
         } else {
            Optional<RitualRecipe> recipe = this.recipe(target.id());
            if (recipe.isEmpty() || NetworkRitualInputs.plan(grid, recipe.get(), this.level).missingMask() != 0) {
               return false;
            }
         }

         if (!this.request(target, 1, null)) {
            return false;
         }

         this.nextRequestCheck = 0L;
         this.queueReturn(pattern.outputKey(), 1L);
         return true;
      } else {
         return false;
      }
   }

   public boolean isBusy() {
      return this.queue.size() >= this.queueLimit();
   }

   public void mountInventories(IStorageMounts mounts) {
      mounts.mount(SummonerBlockEntity.RequestSink.INSTANCE, Integer.MAX_VALUE);
   }

   public boolean request(SummonTarget target, int count, @Nullable Player player) {
      return this.enqueue(target, count, player == null ? null : player.getUUID());
   }

   private boolean enqueue(SummonTarget target, int count, @Nullable UUID player) {
      Component problem = this.validate(target);
      if (problem == null && this.queue.size() >= this.queueLimit()) {
         problem = Component.translatable("message.ae2.summoner.queue_full");
      }

      if (problem != null) {
         this.lastProblem = problem;
         this.setChanged();
         return false;
      } else {
         SummonerBlockEntity.Request request = new SummonerBlockEntity.Request(target, Math.clamp(count, 1, 64), player);
         this.queue.addLast(request);
         this.last = request;
         this.lastProblem = null;
         this.setChanged();
         return true;
      }
   }

   public void setPowered(boolean powered) {
      if (powered && !this.powered && this.last != null) {
         this.enqueue(this.last.target(), this.last.remaining(), this.last.player());
      }

      if (this.powered != powered) {
         this.powered = powered;
         this.setChanged();
      }
   }

   public int queueSize() {
      return this.queue.size();
   }

   public void clearQueue() {
      this.queue.clear();
      this.setChanged();
   }

   public int queueLimit() {
      return 4 << Ascension.steps(this.ascension());
   }

   public int keepLimit() {
      return Math.min(32, 4 << Ascension.steps(this.ascension()));
   }

   public boolean anchorsUnlocked() {
      return this.ascension().ordinal() >= ChamberTier.AFRIT.ordinal();
   }

   public List<BlockPos> availableAnchors() {
      return this.level != null && this.anchorsUnlocked()
         ? this.linkedAnchors
            .stream()
            .filter(pos -> this.level.isLoaded(pos) && this.level.getBlockState(pos).is((Block)ModRegistry.SUMMON_ANCHOR.get()))
            .toList()
         : List.of();
   }

   public List<BlockPos> linkedAnchors() {
      return List.copyOf(this.linkedAnchors);
   }

   public boolean linkAnchor(BlockPos anchor) {
      if (this.level != null
         && !this.level.isClientSide
         && this.anchorsUnlocked()
         && this.level.getBlockState(anchor).is((Block)ModRegistry.SUMMON_ANCHOR.get())) {
         if (!this.linkedAnchors.contains(anchor)) {
            if (this.linkedAnchors.size() >= 16) {
               return false;
            }

            this.linkedAnchors.add(anchor.immutable());
         }

         this.setSelectedAnchor(anchor.immutable());
         return true;
      } else {
         return false;
      }
   }

   public void unlinkAnchor(BlockPos anchor) {
      this.linkedAnchors.remove(anchor);
      if (anchor.equals(this.selectedAnchor)) {
         this.selectedAnchor = null;
      }

      this.lastProblem = null;
      this.setChanged();
   }

   private void pruneAnchors() {
      if (this.level != null
         && this.linkedAnchors.removeIf(pos -> this.level.isLoaded(pos) && !this.level.getBlockState(pos).is((Block)ModRegistry.SUMMON_ANCHOR.get()))) {
         if (this.selectedAnchor != null && !this.linkedAnchors.contains(this.selectedAnchor)) {
            this.selectedAnchor = null;
         }

         this.setChanged();
      }
   }

   @Nullable
   public BlockPos selectedAnchor() {
      return this.selectedAnchor;
   }

   public void setSelectedAnchor(@Nullable BlockPos anchor) {
      if (this.level != null && !this.level.isClientSide) {
         this.selectedAnchor = anchor;
         this.lastProblem = null;
         this.setChanged();
      }
   }

   public void cycleAnchor() {
      if (this.level != null && !this.level.isClientSide) {
         List<BlockPos> anchors = this.availableAnchors();
         int currentIndex = anchors.indexOf(this.selectedAnchor);
         this.selectedAnchor = currentIndex >= anchors.size() - 1 ? null : anchors.get(currentIndex + 1);
         this.lastProblem = null;
         this.setChanged();
      }
   }

   @Nullable
   private Component validate(SummonTarget target) {
      if (this.level == null) {
         return Component.translatable("message.ae2.summoner.unknown");
      }

      if (this.selectedAnchor != null && !this.availableAnchors().contains(this.selectedAnchor)) {
         return Component.translatable("message.ae2.summoner.anchor_unavailable");
      }

      if (target.soul()) {
         if (!BuiltInRegistries.ENTITY_TYPE.containsKey(target.id())) {
            return Component.translatable("message.ae2.summoner.unknown");
         } else {
            return SoulReliquaryBlockEntity.isAlwaysSpared((EntityType<?>)BuiltInRegistries.ENTITY_TYPE.get(target.id()))
               ? Component.translatable("message.ae2.summoner.forbidden")
               : null;
         }
      } else {
         Optional<RitualRecipe> recipe = this.recipe(target.id());
         if (!recipe.isEmpty() && RitualPatternDetails.isSummonerRitual(recipe.get(), this.level)) {
            IGrid grid = this.mainNode.getGrid();
            if (grid != null && networkPentacles(grid).contains(recipe.get().getPentacleId())) {
               ChamberTier spirit = ChamberTrack.spiritTier(recipe.get().getPentacleId());
               return spirit.ordinal() > this.ascension().ordinal()
                  ? Component.translatable("message.ae2.summoner.needs_seal", new Object[]{Ascension.tierName(spirit)})
                  : null;
            } else {
               return Component.translatable("message.ae2.summoner.no_pentacle");
            }
         } else {
            return Component.translatable("message.ae2.summoner.unknown");
         }
      }
   }

   private Optional<RitualRecipe> recipe(ResourceLocation id) {
      return this.level == null
         ? Optional.empty()
         : this.level.getRecipeManager().byKey(id).<Recipe>map(RecipeHolder::value).filter(RitualRecipe.class::isInstance).map(RitualRecipe.class::cast);
   }

   public static Set<ResourceLocation> networkPentacles(IGrid grid) {
      Set<ResourceLocation> pentacles = new HashSet<>();

      for (RitualChamberBlockEntity chamber : grid.getMachines(RitualChamberBlockEntity.class)) {
         pentacles.addAll(chamber.unlockedPentacles());
      }

      return pentacles;
   }

   @Override
   protected void tickWork(int tickCounter) {
      if (this.level instanceof ServerLevel server) {
         if (tickCounter % 100 == 0 && this.current == null) {
            this.pruneAnchors();
         }

         if (this.requestPatternsDirty || tickCounter % (Integer)Config.PATTERN_SCAN_INTERVAL.get() == 0) {
            this.requestPatternsDirty = false;
            this.refreshRequestPatterns();
         }

         if (this.current != null) {
            if (--this.remainingTicks % 10 == 0) {
               BlockPos top = this.worldPosition.above();
               server.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, top.getX() + 0.5, top.getY() + 0.1, top.getZ() + 0.5, 4, 0.35, 0.05, 0.35, 0.01);
            }

            if (this.remainingTicks <= 0) {
               this.complete(server);
            }
         } else {
            if (this.keepCount > 0
               && tickCounter % (Integer)Config.SUMMONER_KEEP_INTERVAL.get() == 0
               && this.mainNode.isActive()
               && this.queue.stream().noneMatch(SummonerBlockEntity.Request::keep)
               && this.aliveCount() < this.keepCount) {
               this.queue.addLast(new SummonerBlockEntity.Request(this.keepTarget, 1, this.keepPlayer, true));
               this.setChanged();
            }

            if (!this.queue.isEmpty() && this.mainNode.isActive() && --this.powerRetry <= 0) {
               this.startNext();
            }
         }
      }
   }

   private void startNext() {
      SummonerBlockEntity.Request head = this.queue.pollFirst();
      IGrid grid = this.mainNode.getGrid();
      if (head != null && grid != null) {
         Component problem = this.validate(head.target());
         if (problem == null) {
            int cost = this.powerCost(head.target());
            if (!hasPower(grid, cost)) {
               this.queue.addFirst(head);
               this.lastProblem = Component.translatable("message.ae2.summoner.no_power", new Object[]{cost});
               this.powerRetry = 20;
               this.setChanged();
               return;
            }

            problem = head.target().soul() ? this.startSoul(grid, head) : this.startRitual(grid, head);
            if (problem == null) {
               grid.getEnergyService().extractAEPower(cost, Actionable.MODULATE, PowerMultiplier.CONFIG);
            }
         }

         if (problem != null) {
            this.lastProblem = problem;
            if (head.keep() && ++this.keepFailures >= 3) {
               this.keepCount = 0;
               this.lastProblem = Component.translatable("message.ae2.summoner.keep_stopped", new Object[]{problem});
            }
         } else {
            this.lastProblem = null;
            if (head.keep()) {
               this.keepFailures = 0;
            }

            if (head.remaining() > 1) {
               this.queue.addFirst(new SummonerBlockEntity.Request(head.target(), head.remaining() - 1, head.player()));
            }
         }

         this.setChanged();
      }
   }

   @Nullable
   private Component startSoul(IGrid grid, SummonerBlockEntity.Request request) {
      EntityType<?> type = (EntityType<?>)BuiltInRegistries.ENTITY_TYPE.get(request.target().id());
      long taken = grid.getStorageService().getInventory().extract(SoulKey.of(type), 1L, Actionable.MODULATE, IActionSource.ofMachine(this));
      if (taken < 1L) {
         return Component.translatable("message.ae2.summoner.no_soul", new Object[]{type.getDescription()});
      }

      this.begin(request, ItemStack.EMPTY, (Integer)Config.SUMMONER_SOUL_TICKS.get(), List.of(new GenericStack(SoulKey.of(type), 1L)));
      return null;
   }

   @Nullable
   private Component startRitual(IGrid grid, SummonerBlockEntity.Request request) {
      RitualRecipe recipe = this.recipe(request.target().id()).orElseThrow();
      NetworkRitualInputs.Plan plan = NetworkRitualInputs.plan(grid, recipe, this.level);
      if (!plan.ready()) {
         return Component.translatable("message.ae2.summoner.missing", new Object[]{this.displayName(request.target())});
      }

      if (isFamiliar(recipe) && this.onlinePlayer(request.player()) == null) {
         return Component.translatable("message.ae2.summoner.needs_player", new Object[]{this.displayName(request.target())});
      }

      Optional<ItemStack> activation = NetworkRitualInputs.extract(
         grid, plan, IActionSource.ofMachine(this), stack -> this.queueReturn(stack.what(), stack.amount())
      );
      if (activation.isEmpty()) {
         return Component.translatable("message.ae2.summoner.missing", new Object[]{this.displayName(request.target())});
      }

      List<GenericStack> refunds = plan.keys().stream().map(key -> new GenericStack(key, 1L)).toList();
      this.begin(request, activation.get(), Math.max(1, (int)Math.ceil(recipe.getDuration() * 20 * (Double)Config.SUMMONER_DURATION_MULTIPLIER.get())), refunds);
      return null;
   }

   public int powerCost(SummonTarget target) {
      if (target.soul()) {
         return BuiltInRegistries.ENTITY_TYPE.containsKey(target.id())
            ? (int)Math.round(SoulCosts.summon((EntityType<?>)BuiltInRegistries.ENTITY_TYPE.get(target.id())))
            : (int)Math.round((Double)Config.SUMMONER_POWER_PER_SOUL.get());
      }

      int factor = this.recipe(target.id()).map(r -> ChamberTrack.spiritFactor(r.getPentacleId())).orElse(1);
      return (int)Math.round((Double)Config.SUMMONER_POWER_PER_RITUAL.get() * factor);
   }

   private static boolean hasPower(IGrid grid, int cost) {
      return cost <= 0 || grid.getEnergyService().extractAEPower(cost, Actionable.SIMULATE, PowerMultiplier.CONFIG) >= cost - 0.01;
   }

   private static boolean isFamiliar(RitualRecipe recipe) {
      String type = recipe.getRitualType().getPath();
      return type.equals("summon_tamed") || type.equals("summon_with_chance_of_chicken_tamed");
   }

   private void begin(SummonerBlockEntity.Request request, ItemStack activation, int ticks, List<GenericStack> refunds) {
      ThaumaturgicCardItem.Effect card = this.bestCard();
      int base = this.ascension() == ChamberTier.MARID ? Math.max(1, ticks / 2) : ticks;
      int duration = card == null ? base : card.apply(base);
      this.current = request.target();
      this.currentPlayer = request.player();
      this.currentActivation = activation;
      this.currentRefunds = List.copyOf(refunds);
      this.currentAnchor = this.selectedAnchor;
      this.remainingTicks = duration;
      this.totalTicks = duration;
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

   public boolean installCard(ItemStack stack, Player player) {
      for (int slot = 0; slot < this.upgrades.getSlots(); slot++) {
         if (this.upgrades.getStackInSlot(slot).isEmpty() && this.upgrades.isItemValid(slot, stack)) {
            this.upgrades.setStackInSlot(slot, stack.copyWithCount(1));
            stack.shrink(1);
            player.displayClientMessage(
               Component.translatable("message.ae2.summoner.card_installed", new Object[]{this.upgrades.getStackInSlot(slot).getHoverName()}), true
            );
            return true;
         }
      }

      player.displayClientMessage(Component.translatable("message.ae2.summoner.card_refused"), true);
      return false;
   }

   public boolean removeCard(int slot, Player player) {
      if (slot >= 0 && slot < this.upgrades.getSlots() && !this.upgrades.getStackInSlot(slot).isEmpty()) {
         ItemStack card = this.upgrades.extractItem(slot, 1, false);
         if (!player.getInventory().add(card)) {
            player.drop(card, false);
         }

         return true;
      } else {
         return false;
      }
   }

   public boolean cancelCurrent() {
      if (this.level != null && !this.level.isClientSide && this.current != null) {
         SummonTarget cancelled = this.current;
         if (this.currentRefunds.isEmpty()) {
            if (cancelled.soul()) {
               this.queueReturn(SoulKey.of((EntityType<?>)BuiltInRegistries.ENTITY_TYPE.get(cancelled.id())), 1L);
            } else if (!this.currentActivation.isEmpty()) {
               this.queueReturn(this.currentActivation);
            }
         } else {
            this.currentRefunds.forEach(stack -> this.queueReturn(stack.what(), stack.amount()));
         }

         this.current = null;
         this.currentPlayer = null;
         this.currentActivation = ItemStack.EMPTY;
         this.currentRefunds = List.of();
         this.currentAnchor = null;
         this.remainingTicks = 0;
         this.totalTicks = 0;
         this.lastProblem = Component.translatable("message.ae2.summoner.cancelled");
         this.setChanged();
         this.flushReturnBuffer();
         return true;
      } else {
         return false;
      }
   }

   private void complete(ServerLevel server) {
      SummonTarget target = this.current;
      if (target != null) {
         BlockPos anchor = this.currentAnchor;
         if (anchor != null && !this.availableAnchors().contains(anchor)) {
            this.cancelCurrent();
            this.lastProblem = Component.translatable("message.ae2.summoner.anchor_lost");
            this.setChanged();
         } else {
            if (anchor != null) {
               EntityType<?> summonType = target.soul()
                  ? (EntityType)BuiltInRegistries.ENTITY_TYPE.get(target.id())
                  : this.recipe(target.id()).<EntityType<?>>map(RitualRecipe::getEntityToSummon).orElse(null);
               if (summonType != null && !hasSpawnSpace(server, summonType, anchor.above())) {
                  this.cancelCurrent();
                  this.lastProblem = Component.translatable("message.ae2.summoner.anchor_blocked");
                  this.setChanged();
                  return;
               }
            }

            ItemStack activation = this.currentActivation;
            UUID player = this.currentPlayer;
            this.current = null;
            this.currentActivation = ItemStack.EMPTY;
            this.currentPlayer = null;
            this.currentRefunds = List.of();
            this.currentAnchor = null;
            this.setChanged();
            BlockPos spawn = anchor == null ? this.worldPosition.above() : anchor.above();
            boolean soulSpawned = false;

            try {
               if (target.soul()) {
                  Entity spawned = spawnFromSoul(server, (EntityType<?>)BuiltInRegistries.ENTITY_TYPE.get(target.id()), spawn, anchor != null);
                  soulSpawned = spawned != null;
                  if (spawned == null) {
                     throw new IllegalStateException("spawn rejected for " + target.id());
                  }

                  SoulSummons.markOwner(spawned, this.worldPosition);
               } else {
                  RitualRecipe recipe = this.recipe(target.id()).orElseThrow();
                  ServerPlayer caster = this.onlinePlayer(player);
                  AABB around = new AABB(spawn).inflate(8.0);
                  Set<UUID> before = new HashSet<>();
                  server.getEntitiesOfClass(LivingEntity.class, around).forEach(ex -> before.add(ex.getUUID()));
                  recipe.getRitual().finish(server, spawn, null, (ServerPlayer)(caster != null ? caster : OccultaeFakePlayer.get(server)), activation);
                  server.getEntitiesOfClass(LivingEntity.class, around, ex -> !before.contains(ex.getUUID()) && !(ex instanceof Player))
                     .forEach(ex -> SoulSummons.markOwner(ex, this.worldPosition));
                  if (!activation.isEmpty()) {
                     this.queueReturn(activation);
                  }
               }

               server.playSound(null, spawn, SoundEvents.EVOKER_CAST_SPELL, SoundSource.BLOCKS, 0.8F, 1.1F);
            } catch (RuntimeException e) {
               OccultModule.LOGGER.warn("Invocação de {} falhou", target.id(), e);
               this.lastProblem = Component.translatable("message.ae2.summoner.failed", new Object[]{this.displayName(target)});
               if (target.soul() && !soulSpawned) {
                  this.queueReturn(SoulKey.of((EntityType<?>)BuiltInRegistries.ENTITY_TYPE.get(target.id())), 1L);
               } else if (!activation.isEmpty()) {
                  this.queueReturn(activation);
               }
            }

            this.flushReturnBuffer();
         }
      }
   }

   private static boolean hasSpawnSpace(ServerLevel server, EntityType<?> type, BlockPos spawn) {
      Entity preview = type.create(server);
      if (preview == null) {
         return false;
      }

      preview.moveTo(spawn.getX() + 0.5, spawn.getY(), spawn.getZ() + 0.5, 0.0F, 0.0F);
      boolean clear = server.noCollision(preview);
      preview.discard();
      return clear;
   }

   @Nullable
   private static Entity spawnFromSoul(ServerLevel server, EntityType<?> type, BlockPos spawn, boolean requireClearSpace) {
      Entity entity = type.create(server);
      if (entity == null) {
         throw new IllegalStateException("não foi possível criar " + EntityType.getKey(type));
      }

      entity.moveTo(spawn.getX() + 0.5, spawn.getY(), spawn.getZ() + 0.5, server.random.nextFloat() * 360.0F, 0.0F);
      if (requireClearSpace && !server.noCollision(entity)) {
         entity.discard();
         return null;
      }

      if (entity instanceof Mob mob) {
         EventHooks.finalizeMobSpawn(mob, server, server.getCurrentDifficultyAt(spawn), MobSpawnType.MOB_SUMMONED, null);
      }

      SoulSummons.mark(entity);
      if (!server.addFreshEntity(entity)) {
         return null;
      }

      try {
         server.sendParticles(ParticleTypes.SOUL, entity.getX(), entity.getY() + entity.getBbHeight() / 2.0F, entity.getZ(), 12, 0.3, 0.4, 0.3, 0.02);
      } catch (RuntimeException e) {
         OccultModule.LOGGER.debug("Could not emit soul particles for {}", EntityType.getKey(type), e);
      }

      return entity;
   }

   public boolean setKeep(SummonTarget target, int count, @Nullable Player player) {
      Component problem = this.validate(target);
      if (problem != null) {
         this.lastProblem = problem;
         this.setChanged();
         return false;
      } else {
         this.keepTarget = target;
         this.keepCount = Math.clamp(count, 1, this.keepLimit());
         this.keepPlayer = player == null ? null : player.getUUID();
         this.keepFailures = 0;
         this.lastProblem = null;
         this.setChanged();
         return true;
      }
   }

   public void stopKeep() {
      this.keepCount = 0;
      this.queue.removeIf(SummonerBlockEntity.Request::keep);
      this.setChanged();
   }

   public int keepCount() {
      return this.keepCount;
   }

   @Nullable
   public SummonTarget keepTarget() {
      return this.keepCount > 0 ? this.keepTarget : null;
   }

   public AABB keepArea() {
      int radius = (Integer)Config.SUMMONER_KEEP_RADIUS.get();
      BlockPos center = this.selectedAnchor != null ? this.selectedAnchor : this.worldPosition;
      return new AABB(center.above()).inflate(radius, 2.0, radius);
   }

   public int aliveCount() {
      return this.level == null
         ? 0
         : this.level.getEntitiesOfClass(LivingEntity.class, this.keepArea(), e -> e.isAlive() && SoulSummons.isOwnedBy(e, this.worldPosition)).size();
   }

   @Nullable
   private ServerPlayer onlinePlayer(@Nullable UUID id) {
      return id != null && this.level instanceof ServerLevel server ? server.getServer().getPlayerList().getPlayer(id) : null;
   }

   public List<SummonerEntry> entries() {
      IGrid grid = this.mainNode.getGrid();
      if (grid != null && this.level != null) {
         List<SummonerEntry> souls = new ArrayList<>();

         for (Entry<AEKey> entry : grid.getStorageService().getCachedInventory()) {
            if (entry.getKey() instanceof SoulKey soul && entry.getLongValue() > 0L) {
               SummonTarget target = new SummonTarget(true, EntityType.getKey(soul.entityType()));
               souls.add(new SummonerEntry(target, entry.getLongValue(), 0, this.powerCost(target)));
            }
         }

         souls.sort(Comparator.comparing(e -> e.target().id().toString()));
         List<SummonerEntry> entries = new ArrayList<>(souls);
         Set<ResourceLocation> pentacles = networkPentacles(grid);
         int tier = this.ascension().ordinal();

         for (RecipeHolder<RitualRecipe> holder : RitualCache.summonerRecipes(this.level)) {
            if (pentacles.contains(((RitualRecipe)holder.value()).getPentacleId())
               && ChamberTrack.spiritTier(((RitualRecipe)holder.value()).getPentacleId()).ordinal() <= tier) {
               int missing = NetworkRitualInputs.plan(grid, (RitualRecipe)holder.value(), this.level).missingMask();
               SummonTarget target = new SummonTarget(false, holder.id());
               entries.add(new SummonerEntry(target, 0L, missing, this.powerCost(target)));
            }
         }

         return entries;
      } else {
         return List.of();
      }
   }

   public Component displayName(SummonTarget target) {
      return target.soul()
         ? ((EntityType)BuiltInRegistries.ENTITY_TYPE.get(target.id())).getDescription()
         : this.recipe(target.id()).map(r -> r.getResultItem(this.level.registryAccess()).getHoverName()).orElse(Component.literal(target.id().toString()));
   }

   @Nullable
   public SummonTarget current() {
      return this.current;
   }

   public int progressPercent() {
      return this.current != null && this.totalTicks > 0 ? 100 * (this.totalTicks - this.remainingTicks) / this.totalTicks : -1;
   }

   public int pendingCount() {
      return this.queue.stream().mapToInt(SummonerBlockEntity.Request::remaining).sum() + (this.current != null ? 1 : 0);
   }

   @Nullable
   public Component lastProblem() {
      return this.lastProblem;
   }

   public Component getDisplayName() {
      return this.machineName();
   }

   @Nullable
   public AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
      return new SummonerMenu(containerId, inventory, this);
   }

   @Override
   List<Component> describeStatus() {
      List<Component> lines = new ArrayList<>();
      lines.add(Component.translatable("message.ae2.summoner.title"));
      lines.add(
         this.current != null
            ? Component.translatable("message.ae2.summoner.busy", new Object[]{this.displayName(this.current), this.progressPercent()})
            : Component.translatable("message.ae2.summoner.idle")
      );
      lines.add(Component.translatable("message.ae2.summoner.queued", new Object[]{this.pendingCount()}));
      this.addNetworkStatus(lines);
      if (this.lastProblem != null) {
         lines.add(this.lastProblem);
      }

      return lines;
   }

   @Override
   public List<ItemStack> getDropsOnRemoval() {
      if (this.current != null) {
         this.cancelCurrent();
      }

      List<ItemStack> drops = new ArrayList<>(super.getDropsOnRemoval());
      if (!this.currentActivation.isEmpty()) {
         drops.add(this.currentActivation.copy());
         this.currentActivation = ItemStack.EMPTY;
      }

      for (int slot = 0; slot < this.upgrades.getSlots(); slot++) {
         if (!this.upgrades.getStackInSlot(slot).isEmpty()) {
            drops.add(this.upgrades.getStackInSlot(slot).copy());
         }
      }

      return drops;
   }

   @Override
   protected void saveAdditional(CompoundTag tag, Provider registries) {
      super.saveAdditional(tag, registries);
      tag.put("upgrades", this.upgrades.serializeNBT(registries));
      ListTag list = new ListTag();
      this.queue.forEach(request -> list.add(request.save()));
      tag.put("queue", list);
      if (this.last != null) {
         tag.put("last", this.last.save());
      }

      tag.putLongArray("linkedAnchors", this.linkedAnchors.stream().mapToLong(BlockPos::asLong).toArray());
      if (this.selectedAnchor != null) {
         tag.putLong("selectedAnchor", this.selectedAnchor.asLong());
      }

      if (this.current != null) {
         CompoundTag running = this.current.save();
         running.putInt("remaining", this.remainingTicks);
         running.putInt("total", this.totalTicks);
         if (this.currentPlayer != null) {
            running.putUUID("player", this.currentPlayer);
         }

         if (this.currentAnchor != null) {
            running.putLong("anchor", this.currentAnchor.asLong());
         }

         if (!this.currentActivation.isEmpty()) {
            running.put("activation", this.currentActivation.save(registries));
         }

         ListTag refunds = new ListTag();

         for (GenericStack stack : this.currentRefunds) {
            refunds.add(GenericStack.writeTag(registries, stack));
         }

         running.put("refunds", refunds);
         tag.put("current", running);
      }

      tag.putBoolean("powered", this.powered);
      if (this.keepTarget != null) {
         CompoundTag keep = this.keepTarget.save();
         keep.putInt("count", this.keepCount);
         keep.putInt("failures", this.keepFailures);
         if (this.keepPlayer != null) {
            keep.putUUID("player", this.keepPlayer);
         }

         tag.put("keep", keep);
      }
   }

   @Override
   protected void loadAdditional(CompoundTag tag, Provider registries) {
      super.loadAdditional(tag, registries);
      if (tag.contains("upgrades")) {
         this.upgrades.deserializeNBT(registries, tag.getCompound("upgrades"));
      }

      this.queue.clear();

      for (Tag entry : tag.getList("queue", 10)) {
         SummonerBlockEntity.Request request = SummonerBlockEntity.Request.load((CompoundTag)entry);
         if (request != null) {
            this.queue.addLast(request);
         }
      }

      this.last = tag.contains("last") ? SummonerBlockEntity.Request.load(tag.getCompound("last")) : null;
      this.linkedAnchors.clear();

      for (long anchor : tag.getLongArray("linkedAnchors")) {
         this.linkedAnchors.add(BlockPos.of(anchor));
      }

      this.selectedAnchor = tag.contains("selectedAnchor") ? BlockPos.of(tag.getLong("selectedAnchor")) : null;
      if (this.selectedAnchor != null && !this.linkedAnchors.contains(this.selectedAnchor)) {
         this.linkedAnchors.add(this.selectedAnchor);
      }

      this.current = null;
      this.currentActivation = ItemStack.EMPTY;
      this.currentRefunds = List.of();
      this.currentAnchor = null;
      if (tag.contains("current")) {
         CompoundTag running = tag.getCompound("current");
         this.current = SummonTarget.load(running);
         this.remainingTicks = running.getInt("remaining");
         this.totalTicks = running.getInt("total");
         this.currentPlayer = running.hasUUID("player") ? running.getUUID("player") : null;
         this.currentAnchor = running.contains("anchor") ? BlockPos.of(running.getLong("anchor")) : null;
         this.currentActivation = running.contains("activation")
            ? ItemStack.parse(registries, running.getCompound("activation")).orElse(ItemStack.EMPTY)
            : ItemStack.EMPTY;
         List<GenericStack> refunds = new ArrayList<>();

         for (Tag entry : running.getList("refunds", 10)) {
            GenericStack stack = GenericStack.readTag(registries, (CompoundTag)entry);
            if (stack != null) {
               refunds.add(stack);
            }
         }

         this.currentRefunds = List.copyOf(refunds);
      }

      this.powered = tag.getBoolean("powered");
      this.keepTarget = null;
      this.keepCount = 0;
      if (tag.contains("keep")) {
         CompoundTag keep = tag.getCompound("keep");
         this.keepTarget = SummonTarget.load(keep);
         this.keepCount = this.keepTarget == null ? 0 : keep.getInt("count");
         this.keepFailures = keep.getInt("failures");
         this.keepPlayer = keep.hasUUID("player") ? keep.getUUID("player") : null;
      }
   }

   private record Request(SummonTarget target, int remaining, @Nullable UUID player, boolean keep) {
      Request(SummonTarget target, int remaining, @Nullable UUID player) {
         this(target, remaining, player, false);
      }

      CompoundTag save() {
         CompoundTag tag = this.target.save();
         tag.putInt("remaining", this.remaining);
         if (this.player != null) {
            tag.putUUID("player", this.player);
         }

         tag.putBoolean("keep", this.keep);
         return tag;
      }

      @Nullable
      static SummonerBlockEntity.Request load(CompoundTag tag) {
         SummonTarget target = SummonTarget.load(tag);
         return target == null
            ? null
            : new SummonerBlockEntity.Request(target, tag.getInt("remaining"), tag.hasUUID("player") ? tag.getUUID("player") : null, tag.getBoolean("keep"));
      }
   }

   private static final class RequestSink implements MEStorage {
      static final SummonerBlockEntity.RequestSink INSTANCE = new SummonerBlockEntity.RequestSink();

      public boolean isPreferredStorageFor(AEKey input, IActionSource source) {
         return input instanceof SummonRequestKey;
      }

      public long insert(AEKey what, long amount, Actionable mode, IActionSource source) {
         return what instanceof SummonRequestKey ? amount : 0L;
      }

      public Component getDescription() {
         return Component.translatable("key_type.ae2.summon_request");
      }
   }
}
