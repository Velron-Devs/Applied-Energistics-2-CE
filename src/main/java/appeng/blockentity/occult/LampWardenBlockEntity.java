package appeng.blockentity.occult;

import appeng.api.config.Actionable;
import appeng.api.config.FuzzyMode;
import appeng.api.networking.IGrid;
import appeng.api.networking.crafting.CalculationStrategy;
import appeng.api.networking.crafting.ICraftingLink;
import appeng.api.networking.crafting.ICraftingPlan;
import appeng.api.networking.crafting.ICraftingRequester;
import appeng.api.networking.crafting.ICraftingSubmitResult;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.storage.MEStorage;
import appeng.api.storage.StorageHelper;
import appeng.core.definitions.occult.Config;
import appeng.core.definitions.occult.ModRegistry;
import appeng.core.definitions.occult.OccultModule;
import appeng.helpers.occult.ChamberTier;
import appeng.api.integrations.occultism.pattern.RitualPatternDetails;
import com.google.common.collect.ImmutableSet;
import com.klikli_dev.occultism.common.blockentity.DimensionalMineshaftBlockEntity;
import com.klikli_dev.occultism.common.item.spirit.MinerSpiritItem;
import it.unimi.dsi.fastutil.objects.Object2LongMap.Entry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class LampWardenBlockEntity extends AbstractGridBlockEntity implements ICraftingRequester {
   private LampWardenBlockEntity.Mode mode = LampWardenBlockEntity.Mode.BEST;
   private final Map<Direction, AEItemKey> lastLamp = new HashMap<>();
   private final Set<AEItemKey> wanted = new LinkedHashSet<>();
   private final Set<ICraftingLink> craftingLinks = new HashSet<>();
   private final Map<AEItemKey, Future<ICraftingPlan>> pendingCalculations = new HashMap<>();
   private long swaps;

   public LampWardenBlockEntity(BlockPos pos, BlockState state) {
      super((BlockEntityType<?>)ModRegistry.LAMP_WARDEN_BE.get(), pos, state, EnumSet.allOf(Direction.class), 2.0);
      this.mainNode.addService(ICraftingRequester.class, this);
   }

   public LampWardenBlockEntity.Mode mode() {
      return this.mode;
   }

   public LampWardenBlockEntity.Mode effectiveMode() {
      return this.ascension().ordinal() >= ChamberTier.DJINNI.ordinal() ? this.mode : LampWardenBlockEntity.Mode.SAME;
   }

   public boolean repairsUnlocked() {
      return this.ascension().ordinal() >= ChamberTier.AFRIT.ordinal();
   }

   @Override
   public int screenData(int index) {
      return switch (index) {
         case 0 -> this.effectiveMode().ordinal();
         case 1 -> this.ascension().ordinal() >= ChamberTier.DJINNI.ordinal() ? 1 : 0;
         default -> 0;
      };
   }

   @Override
   public boolean screenButton(Player player, int id) {
      if (id == 0 && this.screenData(1) != 0) {
         this.cycleMode();
         return true;
      } else {
         return false;
      }
   }

   public void cycleMode() {
      this.mode = this.mode == LampWardenBlockEntity.Mode.BEST ? LampWardenBlockEntity.Mode.SAME : LampWardenBlockEntity.Mode.BEST;
      this.setChanged();
   }

   public long swaps() {
      return this.swaps;
   }

   @Override
   protected void tickWork(int tickCounter) {
      this.submitFinishedCalculations();
      if (tickCounter % (Integer)Config.WARDEN_INTERVAL.get() == 0 && this.mainNode.isActive() && this.level != null) {
         for (Direction side : Direction.values()) {
            if (this.level.getBlockEntity(this.worldPosition.relative(side)) instanceof DimensionalMineshaftBlockEntity shaft) {
               this.tend(side, shaft);
            }
         }

         IGrid grid = this.mainNode.getGrid();
         if (grid != null && this.repairsUnlocked()) {
            this.requestWanted(grid);
         }
      }
   }

   private void tend(Direction side, DimensionalMineshaftBlockEntity shaft) {
      IGrid grid = this.mainNode.getGrid();
      if (grid != null && this.level != null) {
         ItemStack current = shaft.inputHandler.getStackInSlot(0);
         if (!current.isEmpty()) {
            this.lastLamp.put(side, RitualPatternDetails.repairedKey(current, this.level));
         }

         boolean worn = !current.isEmpty() && isWorn(current);
         Optional<AEItemKey> candidate = this.bestCandidate(grid, !current.isEmpty() && !worn ? current : null, side);
         if (current.isEmpty()) {
            if (candidate.isPresent()) {
               this.install(grid, shaft, candidate.get());
            } else if (this.lastLamp.containsKey(side)) {
               this.wanted.add(this.lastLamp.get(side));
            }
         } else {
            boolean upgrade = !worn
               && candidate.isPresent()
               && rank(current.getItem()) != Integer.MAX_VALUE
               && rank(candidate.get().getItem()) < rank(current.getItem());
            if (worn || upgrade) {
               ItemStack removed = shaft.inputHandler.extractItem(0, current.getCount(), false);
               this.queueReturn(removed);
               this.flushReturnBuffer();
               this.swaps++;
               this.setChanged();
               candidate.ifPresent(key -> this.install(grid, shaft, key));
               if (worn) {
                  this.wanted.add(RitualPatternDetails.repairedKey(removed, this.level));
               }
            }
         }
      }
   }

   private void install(IGrid grid, DimensionalMineshaftBlockEntity shaft, AEItemKey key) {
      MEStorage storage = grid.getStorageService().getInventory();
      IActionSource source = IActionSource.ofMachine(this);
      if (StorageHelper.poweredExtraction(grid.getEnergyService(), storage, key, 1L, source) == 1L) {
         ItemStack lamp = key.toStack();
         ItemStack rejected = shaft.inputHandler.insertItem(0, lamp, false);
         if (!rejected.isEmpty()) {
            this.queueReturn(rejected);
         }
      }
   }

   private Optional<AEItemKey> bestCandidate(IGrid grid, @Nullable ItemStack current, Direction side) {
      AEItemKey previous = this.lastLamp.get(side);
      Item sameType = current != null ? current.getItem() : (previous != null ? previous.getItem() : null);
      LampWardenBlockEntity.Mode mode = this.effectiveMode();
      List<Item> types = mode == LampWardenBlockEntity.Mode.SAME && sameType != null ? List.of(sameType) : rankedLampTypes();
      List<AEItemKey> candidates = new ArrayList<>();

      for (Item type : types) {
         for (Entry<AEKey> entry : lampsOfType(grid, type)) {
            if (entry.getKey() instanceof AEItemKey key && entry.getLongValue() > 0L && !isWorn(key.getReadOnlyStack())) {
               candidates.add(key);
            }
         }
      }

      return candidates.stream()
         .min(
            Comparator.<AEItemKey>comparingInt(keyx -> mode == LampWardenBlockEntity.Mode.SAME ? 0 : rank(keyx.getItem()))
               .thenComparing(keyx -> !this.isSameLamp(keyx, previous))
               .thenComparing(Comparator.comparingInt(LampWardenBlockEntity::enchantmentLevels).reversed())
               .thenComparingInt(keyx -> keyx.getReadOnlyStack().getDamageValue())
         );
   }

   private boolean isSameLamp(AEItemKey candidate, @Nullable AEItemKey previous) {
      return previous != null && this.level != null && RitualPatternDetails.repairedKey(candidate.getReadOnlyStack(), this.level).equals(previous);
   }

   private static int enchantmentLevels(AEItemKey key) {
      return key.getReadOnlyStack().getEnchantments().entrySet().stream().mapToInt(it.unimi.dsi.fastutil.objects.Object2IntMap.Entry::getIntValue).sum();
   }

   private static Collection<Entry<AEKey>> lampsOfType(IGrid grid, Item type) {
      return grid.getStorageService().getCachedInventory().findFuzzy(AEItemKey.of(type), FuzzyMode.IGNORE_ALL);
   }

   private static List<Item> rankedLampTypes() {
      return (Config.WARDEN_RANKING.get())
         .stream()
         .<ResourceLocation>map(ResourceLocation::tryParse)
         .filter(id -> id != null && BuiltInRegistries.ITEM.containsKey(id))
         .<Item>map(BuiltInRegistries.ITEM::get)
         .filter(item -> item instanceof MinerSpiritItem)
         .toList();
   }

   private static int rank(Item item) {
      int index = (Config.WARDEN_RANKING.get()).indexOf(BuiltInRegistries.ITEM.getKey(item).toString());
      return index < 0 ? Integer.MAX_VALUE : index;
   }

   private static boolean isWorn(ItemStack lamp) {
      return lamp.isDamageableItem() && (double)lamp.getDamageValue() / lamp.getMaxDamage() >= (Double)Config.WARDEN_WEAR_THRESHOLD.get();
   }

   private void requestWanted(IGrid grid) {
      if (this.level != null) {
         Iterator<AEItemKey> it = this.wanted.iterator();

         while (it.hasNext()) {
            AEItemKey key = it.next();
            if (!this.stillNeeded(grid, key)) {
               it.remove();
               this.setChanged();
            } else if (!this.pendingCalculations.containsKey(key) && !grid.getCraftingService().isRequesting(key) && grid.getCraftingService().isCraftable(key)
               )
             {
               this.pendingCalculations
                  .put(
                     key,
                     grid.getCraftingService()
                        .beginCraftingCalculation(this.level, () -> IActionSource.ofMachine(this), key, 1L, CalculationStrategy.REPORT_MISSING_ITEMS)
                  );
            }
         }
      }
   }

   private boolean stillNeeded(IGrid grid, AEItemKey key) {
      int spare = (Integer)Config.WARDEN_SPARE_LAMPS.get() * (this.ascension() == ChamberTier.MARID ? 2 : 1);
      if (spare <= 0) {
         return false;
      }

      boolean exact = RitualPatternDetails.needsExactRepair(key.getReadOnlyStack(), this.level);
      long ready = 0L;

      for (Entry<AEKey> entry : lampsOfType(grid, key.getItem())) {
         if (entry.getKey() instanceof AEItemKey stored && !isWorn(stored.getReadOnlyStack()) && (!exact || stored.equals(key))) {
            ready += entry.getLongValue();
         }
      }

      return ready < (exact ? 1 : spare);
   }

   private void submitFinishedCalculations() {
      if (!this.pendingCalculations.isEmpty()) {
         IGrid grid = this.mainNode.getGrid();
         Iterator<java.util.Map.Entry<AEItemKey, Future<ICraftingPlan>>> it = this.pendingCalculations.entrySet().iterator();

         while (it.hasNext()) {
            java.util.Map.Entry<AEItemKey, Future<ICraftingPlan>> entry = it.next();
            if (entry.getValue().isDone()) {
               it.remove();
               if (grid != null) {
                  try {
                     ICraftingPlan plan = entry.getValue().get();
                     if (plan.simulation()) {
                        OccultModule.LOGGER.debug("Reposição de {} impossível agora: faltam {}", entry.getKey(), plan.missingItems());
                     } else {
                        ICraftingSubmitResult result = grid.getCraftingService().submitJob(plan, this, null, false, IActionSource.ofMachine(this));
                        if (result.successful() && result.link() != null) {
                           this.craftingLinks.add(result.link());
                           this.wanted.remove(entry.getKey());
                           this.setChanged();
                        }
                     }
                  } catch (InterruptedException | ExecutionException e) {
                     OccultModule.LOGGER.warn("Falha ao calcular reposição de {}", entry.getKey(), e);
                  }
               }
            }
         }
      }
   }

   public ImmutableSet<ICraftingLink> getRequestedJobs() {
      return ImmutableSet.copyOf(this.craftingLinks);
   }

   public long insertCraftedItems(ICraftingLink link, AEKey what, long amount, Actionable mode) {
      if (mode == Actionable.MODULATE) {
         this.queueReturn(what, amount);
      }

      return amount;
   }

   public void jobStateChange(ICraftingLink link) {
      this.craftingLinks.remove(link);
      this.setChanged();
   }

   public int pendingRequests() {
      return this.craftingLinks.size() + this.wanted.size();
   }

   @Override
   boolean statusStartsWithTitle() {
      return false;
   }

   @Override
   List<Component> describeStatus() {
      List<Component> lines = new ArrayList<>();
      lines.add(Component.translatable("message.ae2.warden.title", new Object[]{this.effectiveMode().displayName()}));
      int shafts = 0;
      if (this.level != null) {
         for (Direction side : Direction.values()) {
            if (this.level.getBlockEntity(this.worldPosition.relative(side)) instanceof DimensionalMineshaftBlockEntity shaft) {
               shafts++;
               ItemStack lamp = shaft.inputHandler.getStackInSlot(0);
               lines.add(
                  lamp.isEmpty()
                     ? Component.translatable("message.ae2.warden.shaft_empty")
                     : Component.translatable(
                        "message.ae2.warden.shaft",
                        new Object[]{lamp.getHoverName(), lamp.isDamageableItem() ? 100 * lamp.getDamageValue() / lamp.getMaxDamage() : 0}
                     )
               );
            }
         }
      }

      if (shafts == 0) {
         lines.add(Component.translatable("message.ae2.warden.no_shaft"));
      }

      lines.add(Component.translatable("message.ae2.warden.stats", new Object[]{this.swaps, this.pendingRequests()}));
      this.addNetworkStatus(lines);
      return lines;
   }

   @Override
   protected void saveAdditional(CompoundTag tag, Provider registries) {
      super.saveAdditional(tag, registries);
      tag.putString("mode", this.mode.getSerializedName());
      tag.putLong("swaps", this.swaps);
      CompoundTag last = new CompoundTag();
      this.lastLamp.forEach((side, key) -> last.put(side.getSerializedName(), key.toTagGeneric(registries)));
      tag.put("lastLamp", last);
      ListTag wantedTag = new ListTag();
      this.wanted.forEach(key -> wantedTag.add(key.toTagGeneric(registries)));
      tag.put("wanted", wantedTag);
      ListTag links = new ListTag();

      for (ICraftingLink link : this.craftingLinks) {
         CompoundTag linkTag = new CompoundTag();
         link.writeToNBT(linkTag);
         links.add(linkTag);
      }

      tag.put("craftingLinks", links);
   }

   @Override
   protected void loadAdditional(CompoundTag tag, Provider registries) {
      super.loadAdditional(tag, registries);
      this.mode = "same".equals(tag.getString("mode")) ? LampWardenBlockEntity.Mode.SAME : LampWardenBlockEntity.Mode.BEST;
      this.swaps = tag.getLong("swaps");
      this.lastLamp.clear();
      CompoundTag last = tag.getCompound("lastLamp");

      for (String name : last.getAllKeys()) {
         Direction side = Direction.byName(name);
         if (side != null && AEKey.fromTagGeneric(registries, last.getCompound(name)) instanceof AEItemKey key) {
            this.lastLamp.put(side, key);
         }
      }

      this.wanted.clear();

      for (Tag entry : tag.getList("wanted", 10)) {
         if (AEKey.fromTagGeneric(registries, (CompoundTag)entry) instanceof AEItemKey key) {
            this.wanted.add(key);
         }
      }

      this.craftingLinks.clear();

      for (Tag entry : tag.getList("craftingLinks", 10)) {
         ICraftingLink link = StorageHelper.loadCraftingLink((CompoundTag)entry, this);
         if (link != null) {
            this.craftingLinks.add(link);
         }
      }
   }

   public enum Mode implements StringRepresentable {
      BEST("best"),
      SAME("same");

      private final String id;

      Mode(String id) {
         this.id = id;
      }

      public Component displayName() {
         return Component.translatable("message.ae2.warden.mode." + this.id);
      }

      public String getSerializedName() {
         return this.id;
      }
   }
}
