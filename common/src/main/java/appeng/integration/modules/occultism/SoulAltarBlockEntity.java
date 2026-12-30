package appeng.integration.modules.occultism;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.ids.AEComponents;
import appeng.api.inventories.ISegmentedInventory;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.GridFlags;
import appeng.api.networking.IGridNode;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.orientation.BlockOrientation;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.IUpgradeableObject;
import appeng.api.upgrades.UpgradeInventories;
import appeng.blockentity.grid.AENetworkedBlockEntity;
import appeng.core.AEConfig;
import appeng.helpers.IConfigInvHost;
import appeng.integration.modules.occultism.ascension.Ascension;
import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.integration.modules.occultism.conclave.ConclaveThroneBlockEntity;
import appeng.integration.modules.occultism.conclave.Demon;
import appeng.util.ConfigInventory;
import appeng.util.SettingsFrom;
import appeng.util.TagExpression;

/**
 * Takes the souls of the mobs that die around it into the network, whatever killed them.
 */
public class SoulAltarBlockEntity extends AENetworkedBlockEntity
        implements IUpgradeableObject, IConfigInvHost, IGridTickable {
    public static final int UPGRADE_SLOTS = 2;
    public static final int FILTER_SLOTS = 18;
    public static final int RADIUS_PER_CARD = 2;
    public static final int RADIUS_PER_SEAL = 2;
    private static final int CHECK_INTERVAL = 20;

    public enum FilterChange {
        ADDED, REMOVED, FULL, SOULLESS
    }

    // Only on the server thread
    private static final Map<Level, Set<SoulAltarBlockEntity>> LOADED = new WeakHashMap<>();

    private final IUpgradeInventory upgrades;
    private final ConfigInventory filter = ConfigInventory.configTypes(FILTER_SLOTS)
            .supportedType(MobSoulKeyType.INSTANCE)
            .slotFilter(key -> key instanceof MobSoulKey soul && MobSouls.hasSoul(soul.getEntityType()))
            .changeListener(this::saveChanges)
            .build();
    private final IActionSource source = IActionSource.ofMachine(this);
    private final Map<UUID, Long> dyingSince = new HashMap<>();
    private boolean blacklist;
    private String tagFilter = "";
    @Nullable
    private TagExpression tagExpression;
    private long harvested;
    private int radius;

    public SoulAltarBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        getMainNode().setFlags(GridFlags.REQUIRE_CHANNEL)
                .setIdlePowerUsage(4)
                .addService(IGridTickable.class, this);
        upgrades = UpgradeInventories.forMachine(getItemFromBlockEntity(), UPGRADE_SLOTS, this::onUpgradesChanged);
        radius = calculateRadius();
    }

    @Override
    public Set<Direction> getGridConnectableSides(BlockOrientation orientation) {
        return EnumSet.complementOf(EnumSet.of(Direction.UP));
    }

    private void onUpgradesChanged() {
        saveChanges();
        updateRadius();
    }

    /** A seal changes it. */
    @Override
    public void setBlockState(BlockState state) {
        super.setBlockState(state);
        if (level instanceof ServerLevel) {
            updateRadius();
        }
    }

    private void updateRadius() {
        var newRadius = calculateRadius();
        if (newRadius != radius) {
            radius = newRadius;
            markForUpdate();
        }
    }

    private int calculateRadius() {
        return AEConfig.instance().getSoulAltarRadius()
                + RADIUS_PER_CARD * upgrades.getInstalledUpgrades(OccultismContent.RANGE_CARD)
                + RADIUS_PER_SEAL * Ascension.getSeals(this)
                + (isGlasyaServing() ? AEConfig.instance().getConclaveGlasyaRadius() : 0);
    }

    private boolean isGlasyaServing() {
        return ConclaveThroneBlockEntity.isServing(getMainNode().getGrid(), Demon.GLASYA_LABOLAS);
    }

    /** The server tells the client, as it depends on the config. */
    public int getRadius() {
        return radius;
    }

    public AABB getArea() {
        return new AABB(worldPosition).inflate(radius);
    }

    public int getSoulsPerMob() {
        return (1 + upgrades.getInstalledUpgrades(OccultismContent.AMPLIFIER_CARD)) * (isGlasyaServing() ? 2 : 1);
    }

    public double getEnergyCost(EntityType<?> type) {
        if (isGlasyaServing()) {
            return 0;
        }
        var factor = Ascension.isAtLeast(this, ChamberTier.MARID) ? 0.5 : 1;
        return factor * MobSouls.getHarvestCost(type)
                * Math.pow(AEConfig.instance().getSoulAltarAmplifierEnergyFactor(),
                        upgrades.getInstalledUpgrades(OccultismContent.AMPLIFIER_CARD));
    }

    public long getHarvested() {
        return harvested;
    }

    // Harvesting

    public static void onDeath(LivingEntity mob) {
        var altars = LOADED.get(mob.level());
        if (altars == null || !(mob.level() instanceof ServerLevel level) || !MobSouls.canTakeSoul(mob)) {
            return;
        }
        altars.stream()
                .filter(altar -> !altar.isRemoved() && altar.getArea().contains(mob.position()))
                .sorted((a, b) -> Double.compare(a.distanceTo(mob), b.distanceTo(mob)))
                .anyMatch(altar -> altar.harvest(level, mob));
    }

    private double distanceTo(LivingEntity mob) {
        return worldPosition.getCenter().distanceToSqr(mob.position());
    }

    private boolean harvest(ServerLevel level, LivingEntity mob) {
        var grid = getMainNode().getGrid();
        if (grid == null || !getMainNode().isActive() || !passesFilter(mob.getType())) {
            return false;
        }
        var soul = MobSoulKey.of(mob.getType());
        // One that came from a soul only gives it back
        var amount = SoulMobs.isFromSoul(mob) ? 1 : getSoulsPerMob();
        var energy = grid.getEnergyService();
        var cost = getEnergyCost(mob.getType());
        if (!canStore(soul, amount)
                || energy.extractAEPower(cost, Actionable.SIMULATE, PowerMultiplier.CONFIG) < cost - 0.01) {
            return false;
        }
        MobSouls.markTaken(mob);
        energy.extractAEPower(cost, Actionable.MODULATE, PowerMultiplier.CONFIG);
        store(soul, amount);
        level.sendParticles(ParticleTypes.SOUL, mob.getX(), mob.getY(0.5), mob.getZ(), 12, 0.3, 0.4, 0.3, 0.02);
        level.playSound(null, worldPosition, SoundEvents.SOUL_ESCAPE.value(), SoundSource.BLOCKS, 1.0F, 1.0F);
        return true;
    }

    private boolean canStore(AEKey what, long amount) {
        var grid = getMainNode().getGrid();
        return grid != null && getMainNode().isActive() && grid.getStorageService().getInventory()
                .insert(what, amount, Actionable.SIMULATE, source) >= amount;
    }

    private void store(MobSoulKey soul, long amount) {
        harvested += getMainNode().getGrid().getStorageService().getInventory()
                .insert(soul, amount, Actionable.MODULATE, source);
        saveChanges();
    }

    /**
     * Some mods leave mobs without health that never go away. These are removed.
     */
    private void cleanStuckMobs(ServerLevel level) {
        var now = level.getGameTime();
        var stuck = new HashSet<UUID>();
        for (var mob : level.getEntitiesOfClass(LivingEntity.class, getArea(),
                mob -> mob.isDeadOrDying() && !mob.isRemoved() && MobSouls.hasSoul(mob.getType()))) {
            var since = dyingSince.computeIfAbsent(mob.getUUID(), id -> now);
            var takeable = MobSouls.canTakeSoul(mob) && passesFilter(mob.getType());
            if (now - since >= AEConfig.instance().getSoulAltarStuckMobTicks()
                    && (!takeable || harvest(level, mob))) {
                level.sendParticles(ParticleTypes.POOF, mob.getX(), mob.getY(0.5), mob.getZ(), 8, 0.2, 0.3, 0.2,
                        0.02);
                mob.discard();
            } else {
                stuck.add(mob.getUUID());
            }
        }
        dyingSince.keySet().retainAll(stuck);
    }

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(CHECK_INTERVAL, CHECK_INTERVAL, false);
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        if (level instanceof ServerLevel serverLevel && level.isLoaded(worldPosition)) {
            // The config may have changed
            updateRadius();
            if (AEConfig.instance().isSoulAltarCleaningStuckMobs()) {
                cleanStuckMobs(serverLevel);
            }
        }
        return TickRateModulation.SAME;
    }

    @Override
    public void onReady() {
        super.onReady();
        if (level instanceof ServerLevel) {
            updateRadius();
            LOADED.computeIfAbsent(level, l -> new HashSet<>()).add(this);
        }
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
        forget();
    }

    @Override
    public void onChunkUnloaded() {
        super.onChunkUnloaded();
        forget();
    }

    private void forget() {
        if (level instanceof ServerLevel) {
            var altars = LOADED.get(level);
            if (altars != null) {
                altars.remove(this);
                if (altars.isEmpty()) {
                    LOADED.remove(level);
                }
            }
        }
    }

    // Soul Gems and the like

    void absorb(Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        var contents = MobSouls.getContents(stack);
        if (contents == null || !canStore(contents.soul(), 1)) {
            player.displayClientMessage(OccultismText.AltarNoRoom.text(), true);
            return;
        }
        store(contents.soul(), 1);
        if (!player.hasInfiniteMaterials()) {
            if (stack.getCount() == 1) {
                player.setItemInHand(hand, contents.empty());
            } else {
                stack.shrink(1);
                player.getInventory().placeItemBackInInventory(contents.empty());
            }
        }
        player.level().playSound(null, worldPosition, SoundEvents.SOUL_ESCAPE.value(), SoundSource.BLOCKS, 1.0F, 1.0F);
    }

    /**
     * For pipes and the like, whose API each loader has its own of.
     */
    public boolean canAbsorb(ItemStack stack) {
        var contents = MobSouls.getContents(stack);
        if (contents == null || !canStore(contents.soul(), 1)) {
            return false;
        }
        var empty = AEItemKey.of(contents.empty());
        return empty == null || canStore(empty, 1);
    }

    /**
     * Takes one of the stack, without changing it, and puts the empty container into the network.
     */
    public boolean absorb(ItemStack stack) {
        var contents = MobSouls.getContents(stack);
        if (contents == null || !canAbsorb(stack)) {
            return false;
        }
        store(contents.soul(), 1);
        var empty = AEItemKey.of(contents.empty());
        if (empty != null) {
            getMainNode().getGrid().getStorageService().getInventory().insert(empty, 1, Actionable.MODULATE, source);
        }
        return true;
    }

    // Filter

    @Override
    public ConfigInventory getConfig() {
        return filter;
    }

    public boolean isBlacklist() {
        return blacklist;
    }

    public void setBlacklist(boolean blacklist) {
        if (blacklist != this.blacklist) {
            this.blacklist = blacklist;
            saveChanges();
        }
    }

    public String getTagFilter() {
        return tagFilter;
    }

    public void setTagFilter(String tagFilter) {
        if (tagFilter.length() > TagExpression.MAX_LENGTH) {
            tagFilter = tagFilter.substring(0, TagExpression.MAX_LENGTH);
        }
        if (!tagFilter.equals(this.tagFilter)) {
            this.tagFilter = tagFilter;
            this.tagExpression = TagExpression.parse(tagFilter);
            saveChanges();
        }
    }

    public boolean passesFilter(EntityType<?> type) {
        var hasTags = !tagFilter.isBlank();
        if (hasTags && tagExpression == null) {
            return false; // Nothing is harvested by mistake while it is malformed
        }
        var soul = MobSoulKey.of(type);
        var listed = indexInFilter(soul) != -1 || hasTags && tagExpression.matches(soul);
        return blacklist ? !listed : listed || !hasTags && filter.isEmpty();
    }

    private int indexInFilter(MobSoulKey soul) {
        for (int i = 0; i < filter.size(); i++) {
            if (soul.equals(filter.getKey(i))) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Adds the mob to the filter, or removes it if it is there.
     */
    FilterChange toggleInFilter(EntityType<?> type) {
        if (!MobSouls.hasSoul(type)) {
            return FilterChange.SOULLESS;
        }
        var soul = MobSoulKey.of(type);
        var index = indexInFilter(soul);
        if (index != -1) {
            filter.setStack(index, null);
            return FilterChange.REMOVED;
        }
        for (int i = 0; i < filter.size(); i++) {
            if (filter.getKey(i) == null) {
                filter.setStack(i, new GenericStack(soul, 1));
                return FilterChange.ADDED;
            }
        }
        return FilterChange.FULL;
    }

    @Override
    public void exportSettings(SettingsFrom mode, DataComponentMap.Builder builder, @Nullable Player player) {
        super.exportSettings(mode, builder, player);
        if (mode == SettingsFrom.MEMORY_CARD) {
            builder.set(AEComponents.EXPORTED_TAG_FILTER, tagFilter);
            builder.set(AEComponents.EXPORTED_FILTER_BLACKLIST, blacklist);
        }
    }

    @Override
    public void importSettings(SettingsFrom mode, DataComponentMap input, @Nullable Player player) {
        super.importSettings(mode, input, player);
        if (mode == SettingsFrom.MEMORY_CARD) {
            setTagFilter(input.getOrDefault(AEComponents.EXPORTED_TAG_FILTER, ""));
            setBlacklist(input.getOrDefault(AEComponents.EXPORTED_FILTER_BLACKLIST, false));
        }
    }

    // Upgrades and data

    @Override
    public IUpgradeInventory getUpgrades() {
        return upgrades;
    }

    @Nullable
    @Override
    public InternalInventory getSubInventory(ResourceLocation id) {
        return id.equals(ISegmentedInventory.UPGRADES) ? upgrades : super.getSubInventory(id);
    }

    @Override
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        super.addAdditionalDrops(level, pos, drops);
        for (var upgrade : upgrades) {
            drops.add(upgrade);
        }
    }

    @Override
    public void clearContent() {
        super.clearContent();
        upgrades.clear();
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        upgrades.writeToNBT(data, "upgrades", registries);
        filter.writeToChildTag(data, "filter", registries);
        data.putBoolean("blacklist", blacklist);
        data.putString("tagFilter", tagFilter);
        data.putLong("harvested", harvested);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        upgrades.readFromNBT(data, "upgrades", registries);
        filter.readFromChildTag(data, "filter", registries);
        blacklist = data.getBoolean("blacklist");
        tagFilter = data.getString("tagFilter");
        tagExpression = TagExpression.parse(tagFilter);
        harvested = data.getLong("harvested");
    }

    @Override
    protected void writeToStream(RegistryFriendlyByteBuf data) {
        super.writeToStream(data);
        data.writeVarInt(radius);
    }

    @Override
    protected boolean readFromStream(RegistryFriendlyByteBuf data) {
        var changed = super.readFromStream(data);
        radius = data.readVarInt();
        return changed;
    }
}
