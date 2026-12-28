package appeng.blockentity.occult;

import appeng.core.definitions.occult.Config;
import appeng.core.definitions.occult.ModRegistry;
import appeng.items.occult.ReliquaryCardItem;
import appeng.helpers.occult.ChamberTier;
import appeng.helpers.occult.Demon;
import appeng.menu.occult.SoulReliquaryMenu;
import appeng.api.integrations.occultism.soul.FilterEntry;
import appeng.api.integrations.occultism.soul.SoulContainers;
import appeng.api.integrations.occultism.soul.SoulCosts;
import appeng.api.integrations.occultism.soul.SoulKey;
import appeng.api.integrations.occultism.soul.SoulSummons;
import appeng.helpers.occult.MemoryCardConfigurable;
import appeng.helpers.occult.MemoryCardSupport;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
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
import net.minecraft.tags.TagKey;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.Tags.EntityTypes;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;

public class SoulReliquaryBlockEntity extends AbstractGridBlockEntity implements MenuProvider, MemoryCardConfigurable {
   public static final TagKey<EntityType<?>> SOULLESS = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("ae2", "soulless"));
   public static final int FILTER_SLOTS = 18;
   private static final Map<Level, Set<SoulReliquaryBlockEntity>> LOADED = new WeakHashMap<>();
   private long soulsCollected;
   private final List<FilterEntry> filter = new ArrayList<>();
   private boolean blacklist;
   private final IItemHandler soulContainerInput = new SoulReliquaryBlockEntity.SoulContainerInput();
   public static final int UPGRADE_SLOTS = 2;
   private final ItemStackHandler upgrades = new ItemStackHandler(2) {
      public boolean isItemValid(int slot, ItemStack stack) {
         if (stack.getItem() instanceof ReliquaryCardItem card) {
            int var6 = 0;

            for (int other = 0; other < this.getSlots(); other++) {
               if (other != slot && this.getStackInSlot(other).is(stack.getItem())) {
                  var6 += this.getStackInSlot(other).getCount();
               }
            }

            return var6 < card.effect().max();
         } else {
            return false;
         }
      }

      public int getSlotLimit(int slot) {
         return 1;
      }

      protected void onContentsChanged(int slot) {
         SoulReliquaryBlockEntity.this.setChanged();
         SoulReliquaryBlockEntity.this.syncToClient();
      }
   };
   private int clientRadius = -1;
   private int sentRadius = -1;
   private final Map<UUID, Long> dyingSince = new HashMap<>();

   public SoulReliquaryBlockEntity(BlockPos pos, BlockState state) {
      super((BlockEntityType<?>)ModRegistry.SOUL_RELIQUARY_BE.get(), pos, state, EnumSet.complementOf(EnumSet.of(Direction.UP)), 4.0);
   }

   public IItemHandler soulContainerInput() {
      return this.soulContainerInput;
   }

   public long soulsCollected() {
      return this.soulsCollected;
   }

   public ItemStackHandler upgrades() {
      return this.upgrades;
   }

   public int cardCount(ReliquaryCardItem.Effect effect) {
      int count = 0;

      for (int slot = 0; slot < this.upgrades.getSlots(); slot++) {
         if (this.upgrades.getStackInSlot(slot).getItem() instanceof ReliquaryCardItem card && card.effect() == effect) {
            count++;
         }
      }

      return Math.min(count, effect.max());
   }

   public int harvestRadius() {
      if (this.level != null && this.level.isClientSide() && this.clientRadius >= 0) {
         return this.clientRadius;
      }

      int ascended = Math.max(0, this.ascension().ordinal() - ChamberTier.FOLIOT.ordinal());
      int glasya = ConclaveThroneBlockEntity.isActive(this.mainNode.getGrid(), Demon.GLASYA_LABOLAS) ? (Integer)Config.CONCLAVE_GLASYA_RADIUS.get() : 0;
      return (Integer)Config.ALTAR_RADIUS.get() + 2 * ascended + 2 * this.cardCount(ReliquaryCardItem.Effect.RANGE) + glasya;
   }

   public AABB harvestArea() {
      return new AABB(this.worldPosition).inflate(this.harvestRadius());
   }

   public double soulCostFactor() {
      return this.ascension() == ChamberTier.MARID ? 0.5 : 1.0;
   }

   public int soulsPerKill() {
      return 1 + this.cardCount(ReliquaryCardItem.Effect.AMPLIFY);
   }

   public double amplifierEnergyFactor() {
      return Math.pow((Double)Config.ALTAR_AMPLIFIER_ENERGY.get(), this.cardCount(ReliquaryCardItem.Effect.AMPLIFY));
   }

   public static boolean isAlwaysSpared(EntityType<?> type) {
      return type == EntityType.PLAYER
         || type == EntityType.ARMOR_STAND
         || type.builtInRegistryHolder().is(EntityTypes.BOSSES)
         || type.builtInRegistryHolder().is(SOULLESS);
   }

   public static boolean yieldsSoul(LivingEntity entity) {
      return !(entity instanceof Player)
         && !(entity instanceof ArmorStand)
         && !isAlwaysSpared(entity.getType())
         && !SoulSummons.isSoulSummoned(entity)
         && !SoulSummons.isSoulTaken(entity);
   }

   public boolean canHarvest(LivingEntity entity) {
      return yieldsSoul(entity) && this.passesFilter(entity.getType());
   }

   public boolean harvest(ServerLevel server, LivingEntity victim) {
      if (this.mainNode.isActive() && this.canHarvest(victim) && this.getPendingKeys().size() <= 32) {
         boolean slaughter = ConclaveThroneBlockEntity.isActive(this.mainNode.getGrid(), Demon.GLASYA_LABOLAS);
         if (!slaughter && !this.consumePower(SoulCosts.strike(victim.getType()) * this.soulCostFactor() * this.amplifierEnergyFactor())) {
            return false;
         }

         SoulSummons.markSoulTaken(victim);
         this.collectSoul(SoulKey.of(victim.getType()), this.soulsPerKill() * (slaughter ? 2 : 1));
         server.sendParticles(ParticleTypes.SOUL, victim.getX(), victim.getY() + victim.getBbHeight() / 2.0F, victim.getZ(), 12, 0.3, 0.4, 0.3, 0.02);
         server.playSound(null, this.worldPosition, (SoundEvent)SoundEvents.SOUL_ESCAPE.value(), SoundSource.BLOCKS, 1.0F, 1.0F);
         return true;
      } else {
         return false;
      }
   }

   @SubscribeEvent(priority = EventPriority.LOWEST)
   public static void onDeath(LivingDeathEvent event) {
      LivingEntity victim = event.getEntity();
      if (!event.isCanceled() && victim.level() instanceof ServerLevel server) {
         Set<SoulReliquaryBlockEntity> altars = LOADED.get(server);
         if (altars != null && !altars.isEmpty()) {
            altars.stream()
               .filter(altar -> !altar.isRemoved() && altar.harvestArea().contains(victim.position()))
               .sorted(Comparator.comparingDouble(altar -> altar.getBlockPos().getCenter().distanceToSqr(victim.position())))
               .filter(altar -> altar.harvest(server, victim))
               .findFirst();
         }
      }
   }

   @Override
   public void onLoad() {
      super.onLoad();
      if (this.level != null && !this.level.isClientSide()) {
         LOADED.computeIfAbsent(this.level, l -> Collections.newSetFromMap(new WeakHashMap<>())).add(this);
      }
   }

   @Override
   public void setRemoved() {
      super.setRemoved();
      this.forget();
   }

   @Override
   public void onChunkUnloaded() {
      super.onChunkUnloaded();
      this.forget();
   }

   private void forget() {
      if (this.level != null) {
         Set<SoulReliquaryBlockEntity> altars = LOADED.get(this.level);
         if (altars != null) {
            altars.remove(this);
         }
      }
   }

   @Override
   protected void tickWork(int tickCounter) {
      if (tickCounter % 20 == 0) {
         if (this.harvestRadius() != this.sentRadius) {
            this.syncToClient();
         }

         if (this.level instanceof ServerLevel server && (Boolean)Config.ALTAR_CLEAN_STUCK.get()) {
            this.cleanStuckMobs(server);
         }
      }
   }

   public static boolean isStuckCandidate(LivingEntity entity) {
      return entity.isDeadOrDying() && !entity.isRemoved() && !isAlwaysSpared(entity.getType());
   }

   private void cleanStuckMobs(ServerLevel server) {
      long now = server.getGameTime();
      Set<UUID> seen = new HashSet<>();

      for (LivingEntity entity : server.getEntitiesOfClass(LivingEntity.class, this.harvestArea(), SoulReliquaryBlockEntity::isStuckCandidate)) {
         seen.add(entity.getUUID());
         long since = this.dyingSince.computeIfAbsent(entity.getUUID(), id -> now);
         if (now - since >= ((Integer)Config.ALTAR_STUCK_TICKS.get()).intValue() && (!this.canHarvest(entity) || this.harvest(server, entity))) {
            server.sendParticles(ParticleTypes.POOF, entity.getX(), entity.getY() + entity.getBbHeight() / 2.0F, entity.getZ(), 8, 0.2, 0.3, 0.2, 0.02);
            entity.discard();
            seen.remove(entity.getUUID());
         }
      }

      this.dyingSince.keySet().retainAll(seen);
   }

   public List<FilterEntry> filter() {
      return Collections.unmodifiableList(this.filter);
   }

   public boolean isBlacklist() {
      return this.blacklist;
   }

   public boolean passesFilter(EntityType<?> type) {
      boolean listed = this.filter.stream().anyMatch(entry -> entry.matches(type));
      return this.blacklist ? !listed : this.filter.isEmpty() || listed;
   }

   public SoulReliquaryBlockEntity.FilterResult addToFilter(EntityType<?> type) {
      return isAlwaysSpared(type) ? SoulReliquaryBlockEntity.FilterResult.ALWAYS_SPARED : this.add(FilterEntry.mob(type));
   }

   public SoulReliquaryBlockEntity.FilterResult addTagToFilter(TagKey<EntityType<?>> tag) {
      FilterEntry entry = FilterEntry.tag(tag);
      return entry.members().isEmpty() ? SoulReliquaryBlockEntity.FilterResult.EMPTY_TAG : this.add(entry);
   }

   private SoulReliquaryBlockEntity.FilterResult add(FilterEntry entry) {
      if (this.filter.contains(entry)) {
         return SoulReliquaryBlockEntity.FilterResult.ALREADY;
      }

      if (this.filter.size() >= 18) {
         return SoulReliquaryBlockEntity.FilterResult.FULL;
      }

      this.filter.add(entry);
      this.filterChanged();
      return SoulReliquaryBlockEntity.FilterResult.ADDED;
   }

   public boolean removeFromFilter(int index) {
      if (index >= 0 && index < this.filter.size()) {
         this.filter.remove(index);
         this.filterChanged();
         return true;
      } else {
         return false;
      }
   }

   public boolean removeFromFilter(EntityType<?> type) {
      return this.removeFromFilter(this.filter.indexOf(FilterEntry.mob(type)));
   }

   public void toggleFilterMode() {
      this.blacklist = !this.blacklist;
      this.filterChanged();
   }

   @Override
   public String settingsKind() {
      return "soul_altar";
   }

   @Override
   public void exportSettings(CompoundTag out, Provider registries) {
      this.saveFilter(out);
      MemoryCardSupport.exportUpgrades(this.upgrades, out, registries);
   }

   @Override
   public void importSettings(CompoundTag in, Provider registries, Player player) {
      this.loadFilter(in);
      MemoryCardSupport.importUpgrades(this.upgrades, in, registries, player);
      this.filterChanged();
   }

   private void filterChanged() {
      this.setChanged();
      this.syncToClient();
   }

   private void collectSoul(SoulKey soul) {
      this.collectSoul(soul, 1);
   }

   private void collectSoul(SoulKey soul, int count) {
      this.queueReturn(soul, count);
      this.soulsCollected += count;
      this.setChanged();
   }

   void syncToClient() {
      if (this.level != null && !this.level.isClientSide()) {
         this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), 2);
      }
   }

   public boolean absorbContainer(ItemStack stack) {
      return this.level != null && !this.level.isClientSide() ? SoulContainers.extract(stack).map(extraction -> {
         this.collectSoul(extraction.soul());
         this.queueReturn(extraction.emptyContainer());
         stack.shrink(1);
         return true;
      }).orElse(false) : false;
   }

   @Override
   List<Component> describeStatus() {
      List<Component> lines = new ArrayList<>();
      lines.add(Component.translatable("message.ae2.reliquary.title"));
      int side = 2 * this.harvestRadius() + 1;
      lines.add(Component.translatable("message.ae2.reliquary.area", new Object[]{side, side, side}));
      lines.add(Component.translatable("message.ae2.reliquary.souls", new Object[]{this.soulsCollected}));
      lines.add(
         Component.translatable(
            this.blacklist ? "message.ae2.reliquary.filter_blacklist" : "message.ae2.reliquary.filter_whitelist", new Object[]{this.filter.size()}
         )
      );
      this.addNetworkStatus(lines);
      return lines;
   }

   @Override
   public List<ItemStack> getDropsOnRemoval() {
      List<ItemStack> drops = new ArrayList<>(super.getDropsOnRemoval());

      for (int slot = 0; slot < this.upgrades.getSlots(); slot++) {
         if (!this.upgrades.getStackInSlot(slot).isEmpty()) {
            drops.add(this.upgrades.getStackInSlot(slot).copy());
         }
      }

      return drops;
   }

   public Component getDisplayName() {
      return this.machineName();
   }

   @Nullable
   public AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
      return new SoulReliquaryMenu(containerId, inventory, this);
   }

   @Override
   protected void saveAdditional(CompoundTag tag, Provider registries) {
      super.saveAdditional(tag, registries);
      tag.putLong("soulsCollected", this.soulsCollected);
      tag.put("upgrades", this.upgrades.serializeNBT(registries));
      this.saveFilter(tag);
   }

   @Override
   protected void loadAdditional(CompoundTag tag, Provider registries) {
      super.loadAdditional(tag, registries);
      this.soulsCollected = tag.getLong("soulsCollected");
      if (tag.contains("upgrades")) {
         ItemStackHandler old = new ItemStackHandler();
         old.deserializeNBT(registries, tag.getCompound("upgrades"));

         for (int slot = 0; slot < 2; slot++) {
            this.upgrades.setStackInSlot(slot, ItemStack.EMPTY);
         }

         int next = 0;

         for (int slot = 0; slot < old.getSlots(); slot++) {
            ItemStack stack = old.getStackInSlot(slot);
            if (!stack.isEmpty()) {
               if (next < 2 && this.upgrades.isItemValid(next, stack)) {
                  this.upgrades.setStackInSlot(next++, stack.copy());
               } else {
                  this.queueReturn(stack.copy());
               }
            }
         }
      }

      if (tag.contains("weapon")) {
         ItemStackHandler weapon = new ItemStackHandler();
         weapon.deserializeNBT(registries, tag.getCompound("weapon"));

         for (int slot = 0; slot < weapon.getSlots(); slot++) {
            if (!weapon.getStackInSlot(slot).isEmpty()) {
               this.queueReturn(weapon.getStackInSlot(slot).copy());
            }
         }
      }

      this.loadFilter(tag);
   }

   private void saveFilter(CompoundTag tag) {
      ListTag list = new ListTag();

      for (FilterEntry entry : this.filter) {
         list.add(StringTag.valueOf(entry.serialize()));
      }

      tag.put("filter", list);
      tag.putBoolean("blacklist", this.blacklist);
   }

   private void loadFilter(CompoundTag tag) {
      this.filter.clear();

      for (Tag saved : tag.getList("filter", 8)) {
         FilterEntry entry = FilterEntry.parse(saved.getAsString());
         if (entry != null && this.filter.size() < 18) {
            this.filter.add(entry);
         }
      }

      this.blacklist = tag.getBoolean("blacklist");
   }

   public CompoundTag getUpdateTag(Provider registries) {
      CompoundTag tag = super.getUpdateTag(registries);
      this.saveFilter(tag);
      this.sentRadius = this.harvestRadius();
      tag.putInt("radius", this.sentRadius);
      return tag;
   }

   public void handleUpdateTag(CompoundTag tag, Provider registries) {
      this.loadFilter(tag);
      this.clientRadius = tag.contains("radius") ? tag.getInt("radius") : -1;
   }

   @Nullable
   public Packet<ClientGamePacketListener> getUpdatePacket() {
      return ClientboundBlockEntityDataPacket.create(this);
   }

   public void onDataPacket(Connection net, ClientboundBlockEntityDataPacket packet, Provider registries) {
      this.handleUpdateTag(packet.getTag(), registries);
   }

   public enum FilterResult {
      ADDED,
      ALREADY,
      FULL,
      ALWAYS_SPARED,
      EMPTY_TAG;
   }

   private final class SoulContainerInput implements IItemHandler {
      public int getSlots() {
         return 1;
      }

      public ItemStack getStackInSlot(int slot) {
         return ItemStack.EMPTY;
      }

      public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
         if (SoulContainers.storedEntity(stack).isEmpty()) {
            return stack;
         }

         if (simulate) {
            return ItemStack.EMPTY;
         }

         ItemStack remaining = stack.copy();

         while (!remaining.isEmpty() && SoulReliquaryBlockEntity.this.absorbContainer(remaining)) {
         }

         return remaining;
      }

      public ItemStack extractItem(int slot, int amount, boolean simulate) {
         return ItemStack.EMPTY;
      }

      public int getSlotLimit(int slot) {
         return 64;
      }

      public boolean isItemValid(int slot, ItemStack stack) {
         return SoulContainers.storedEntity(stack).isPresent();
      }
   }
}
