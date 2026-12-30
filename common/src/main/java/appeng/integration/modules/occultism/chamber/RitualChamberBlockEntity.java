package appeng.integration.modules.occultism.chamber;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import com.klikli_dev.occultism.registry.OccultismParticles;
import com.klikli_dev.occultism.registry.OccultismSounds;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

import appeng.api.config.Actionable;
import appeng.api.config.FuzzyMode;
import appeng.api.config.PowerMultiplier;
import appeng.api.crafting.IPatternDetails;
import appeng.api.inventories.ISegmentedInventory;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.GridFlags;
import appeng.api.networking.IGridNode;
import appeng.api.networking.crafting.ICraftingProvider;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.api.upgrades.IUpgradeInventory;
import appeng.api.upgrades.IUpgradeableObject;
import appeng.api.upgrades.UpgradeInventories;
import appeng.blockentity.grid.AENetworkedInvBlockEntity;
import appeng.core.AEConfig;
import appeng.integration.modules.occultism.MobSoulKey;
import appeng.integration.modules.occultism.MobSouls;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.util.Platform;
import appeng.util.SettingsFrom;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.FilteredInternalInventory;
import appeng.util.inv.filter.AEItemFilters;
import appeng.util.inv.filter.IAEItemFilter;

/**
 * Does the rituals of the pentacles whose materials it was given, as patterns of the network.
 */
public class RitualChamberBlockEntity extends AENetworkedInvBlockEntity
        implements IUpgradeableObject, IGridTickable, ICraftingProvider {
    public static final int SLOTS = 27;
    public static final int UPGRADE_SLOTS = 2;
    public static final int EVOLUTION_TICKS = 100;
    private static final int CELERITY_FACTOR = 4;
    private static final int PATTERN_INTERVAL = 100;
    /**
     * For how long it still offers what it does with a lamp or soul that is no longer in the network, as it may be on
     * its way.
     */
    private static final int MEMORY_TICKS = 6000;

    private static final class Running {
        private final ResourceLocation recipe;
        private final GenericStack output;
        private final int total;
        private int remaining;
        private final List<GenericStack> inputs;

        private Running(ResourceLocation recipe, GenericStack output, int total, int remaining,
                List<GenericStack> inputs) {
            this.recipe = recipe;
            this.output = output;
            this.total = total;
            this.remaining = remaining;
            this.inputs = inputs;
        }
    }

    private final AppEngInternalInventory storage = new AppEngInternalInventory(this, SLOTS, 64, new IAEItemFilter() {
        @Override
        public boolean allowInsert(InternalInventory inv, int slot, ItemStack stack) {
            return level != null && ChamberRituals.get(level).isMaterial(stack, level);
        }
    });
    private final InternalInventory exposedStorage = new FilteredInternalInventory(storage, AEItemFilters.INSERT_ONLY);
    private final IUpgradeInventory upgrades;
    private final IActionSource source = IActionSource.ofMachine(this);

    /** The materials that it was given for good, which count for every pentacle that needs them. */
    private final Map<ResourceLocation, Integer> materials = new HashMap<>();
    /** Null until it was worked out from the materials, for a chamber that was just placed. */
    @Nullable
    private Map<ChamberLine, Integer> levels = new EnumMap<>(ChamberLine.class);

    private final List<Running> running = new ArrayList<>();
    private final KeyCounter returns = new KeyCounter();
    private boolean outOfEnergy;

    private List<IPatternDetails> patterns = List.of();
    private int ticksUntilPatterns;
    private final Map<AEItemKey, Long> repairedLamps = new HashMap<>();
    private final Map<MobSoulKey, Long> soulsForGems = new HashMap<>();

    // The game time at which it reaches the next tier, or -1
    private long evolutionEnd = -1;
    private List<ItemStack> evolutionItems = List.of();

    public RitualChamberBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        getMainNode().setFlags(GridFlags.REQUIRE_CHANNEL)
                .addService(IGridTickable.class, this)
                .addService(ICraftingProvider.class, this);
        upgrades = UpgradeInventories.forMachine(getItemFromBlockEntity(), UPGRADE_SLOTS, this::saveChanges);
        onTierChanged();
    }

    private void onTierChanged() {
        getMainNode().setIdlePowerUsage(1 + 2 * getTier().ordinal());
        ticksUntilPatterns = 0;
    }

    @Override
    protected void onBlockChanged() {
        super.onBlockChanged();
        onTierChanged();
    }

    public ChamberTier getTier() {
        return getBlockState().getBlock() instanceof RitualChamberBlock block ? block.getTier() : ChamberTier.EMPTY;
    }

    // Learning pentacles

    public int getLevel(ChamberLine line) {
        if (line == ChamberLine.CRAFT) {
            return getTier().ordinal();
        }
        if (levels == null) {
            levels = new EnumMap<>(ChamberLine.class);
            for (var other : ChamberLine.values()) {
                var reached = 0;
                for (var step : other.getLevels()) {
                    if (getTier().ordinal() < step.minTier().ordinal() || !hasAllMaterials(step)) {
                        break;
                    }
                    reached++;
                }
                levels.put(other, reached);
            }
        }
        return levels.getOrDefault(line, 0);
    }

    private boolean hasAllMaterials(ChamberLine.Level step) {
        var needed = getMaterials(step);
        return !needed.isEmpty() && needed.stream()
                .allMatch(material -> materials.getOrDefault(material.key(), 0) >= material.required());
    }

    private List<ChamberMaterial> getMaterials(ChamberLine.Level step) {
        return level == null ? List.of() : ChamberRituals.get(level).getMaterials(step.pentacle(), level);
    }

    @Nullable
    public ChamberLine.Level getNext(ChamberLine line) {
        var reached = getLevel(line);
        return reached < line.getLevels().size() ? line.getLevels().get(reached) : null;
    }

    /**
     * The materials for the next level of the line, or an empty list if it has none.
     */
    public List<ChamberMaterial.Progress> getProgress(ChamberLine line) {
        var next = getNext(line);
        return next == null ? List.of() : ChamberMaterial.search(getMaterials(next), materials, storage, false);
    }

    public boolean canAdvance(ChamberLine line) {
        var next = getNext(line);
        if (next == null || isEvolving() || getTier().ordinal() < next.minTier().ordinal()
                || line == ChamberLine.CRAFT && !running.isEmpty()) {
            return false;
        }
        var progress = getProgress(line);
        return !progress.isEmpty() && progress.stream().allMatch(part -> part.missing() == 0);
    }

    /**
     * Takes the materials for the next level of the line. The next tier takes a while to appear.
     */
    public boolean advance(ChamberLine line) {
        if (!(level instanceof ServerLevel server) || !canAdvance(line)) {
            return false;
        }
        var used = ChamberMaterial.search(getMaterials(getNext(line)), materials, storage, true);
        for (var part : used) {
            materials.merge(part.material().key(), part.found(), Integer::sum);
        }
        if (line == ChamberLine.CRAFT) {
            evolutionItems = used.stream().filter(part -> part.found() > 0).limit(12)
                    .map(part -> part.material().icon().toStack()).toList();
            evolutionEnd = server.getGameTime() + EVOLUTION_TICKS;
            playSound(OccultismSounds.START_RITUAL.get(), 1);
            wake();
        } else {
            // Works them out first
            var reached = getLevel(line);
            levels.put(line, reached + 1);
            ticksUntilPatterns = 0;
            playSound(SoundEvents.RESPAWN_ANCHOR_CHARGE, 1);
            server.sendParticles(OccultismParticles.SPIRIT_FIRE_FLAME.get(), worldPosition.getX() + 0.5,
                    worldPosition.getY() + 1.1, worldPosition.getZ() + 0.5, 30, 0.4, 0.2, 0.4, 0.02);
            wake();
        }
        saveChanges();
        markForUpdate();
        return true;
    }

    public boolean isEvolving() {
        return evolutionEnd >= 0;
    }

    /**
     * From 0 to 1, or -1 if it is not evolving.
     */
    public float getEvolutionProgress(float partialTick) {
        if (level == null || !isEvolving()) {
            return -1;
        }
        return Mth.clamp(1 - (evolutionEnd - level.getGameTime() - partialTick) / EVOLUTION_TICKS, 0, 1);
    }

    public List<ItemStack> getEvolutionItems() {
        return evolutionItems;
    }

    private void tickEvolution(ServerLevel level) {
        var left = evolutionEnd - level.getGameTime();
        if (left > 0) {
            var progress = getEvolutionProgress(0);
            var radius = 1.6 * (1 - progress) + 0.2;
            var angle = level.getGameTime() * (0.25 + progress * 0.8);
            for (var i = 0; i < 4; i++) {
                var a = angle + i * Math.PI / 2;
                level.sendParticles(OccultismParticles.SPIRIT_FIRE_FLAME.get(), worldPosition.getX() + 0.5
                        + Math.cos(a) * radius, worldPosition.getY() + 1.2 + progress * 0.4,
                        worldPosition.getZ() + 0.5 + Math.sin(a) * radius, 1, 0, 0, 0, 0);
            }
            if (left % 3 == 0 && !evolutionItems.isEmpty()) {
                var item = evolutionItems.get((int) (left / 3 % evolutionItems.size()));
                level.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, item), worldPosition.getX() + 0.5
                        + Math.cos(angle) * radius, worldPosition.getY() + 1.2,
                        worldPosition.getZ() + 0.5 + Math.sin(angle) * radius, 2, 0.05, 0.05, 0.05, 0.02);
            }
            if (left % 20 == 0) {
                playSound(SoundEvents.AMETHYST_BLOCK_RESONATE, 0.6F + progress);
            }
            return;
        }

        evolutionEnd = -1;
        evolutionItems = List.of();
        var next = getTier().next();
        if (next != null) {
            // The block keeps this block entity, see RitualChamberBlock.onRemove
            level.setBlockAndUpdate(worldPosition, OccultismContent.RITUAL_CHAMBERS.get(next).block()
                    .defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING,
                            getBlockState().getValue(BlockStateProperties.HORIZONTAL_FACING)));
        }
        playSound(OccultismSounds.POOF.get(), 1);
        level.sendParticles(ParticleTypes.END_ROD, worldPosition.getX() + 0.5, worldPosition.getY() + 1.1,
                worldPosition.getZ() + 0.5, 40, 0.3, 0.3, 0.3, 0.12);
        saveChanges();
        markForUpdate();
    }

    private void playSound(SoundEvent sound, float pitch) {
        level.playSound(null, worldPosition, sound, SoundSource.BLOCKS, 1, pitch);
    }

    // Patterns

    private void updatePatterns(ServerLevel level) {
        var found = new ArrayList<IPatternDetails>();
        if (getTier() != ChamberTier.EMPTY) {
            var rituals = ChamberRituals.get(level);
            var pentacles = getPentacles();
            pentacles.forEach(pentacle -> found.addAll(rituals.getRituals(pentacle)));
            if (AEConfig.instance().isRitualChamberUsingSpiritFire()) {
                found.addAll(rituals.getSpiritFire());
            }
            addRepairs(level, rituals, pentacles, found);
            if (AEConfig.instance().isRitualChamberFillingSoulGems()) {
                addSoulGems(level, found);
            }
        }
        if (!found.equals(patterns)) {
            patterns = List.copyOf(found);
            ICraftingProvider.requestUpdate(getMainNode());
        }
    }

    public Set<ResourceLocation> getPentacles() {
        var pentacles = new HashSet<ResourceLocation>();
        for (var line : ChamberLine.values()) {
            var known = Math.min(getLevel(line), line.getLevels().size());
            line.getLevels().subList(0, known).forEach(step -> pentacles.add(step.pentacle()));
        }
        return pentacles;
    }

    /**
     * A pattern for each kind of worn lamp in the network, as a lamp keeps its name and enchantments.
     */
    private void addRepairs(ServerLevel level, ChamberRituals rituals, Set<ResourceLocation> pentacles,
            List<IPatternDetails> found) {
        var grid = getMainNode().getGrid();
        if (grid == null) {
            return;
        }
        var now = level.getGameTime();
        var stored = grid.getStorageService().getCachedInventory();
        var available = rituals.getRepairs().stream()
                .filter(repair -> pentacles.contains(repair.recipe().getPentacleId())).toList();
        for (var repair : available) {
            for (var lamp : repair.lamps()) {
                for (var entry : stored.findFuzzy(AEItemKey.of(lamp), FuzzyMode.IGNORE_ALL)) {
                    if (entry.getKey() instanceof AEItemKey key && key.getReadOnlyStack().getDamageValue() > 0) {
                        repairedLamps.put(RitualPattern.withDamage(key, 0), now);
                    }
                }
            }
        }
        repairedLamps.entrySet().removeIf(entry -> now - entry.getValue() > MEMORY_TICKS
                && !grid.getCraftingService().isRequesting(entry.getKey()));
        for (var repair : available) {
            for (var lamp : repairedLamps.keySet()) {
                if (repair.lamps().contains(lamp.getItem())) {
                    found.add(RitualPattern.ofRepair(repair.id(), repair.recipe(), lamp));
                }
            }
        }
    }

    private void addSoulGems(ServerLevel level, List<IPatternDetails> found) {
        var grid = getMainNode().getGrid();
        if (grid == null) {
            return;
        }
        var now = level.getGameTime();
        for (var entry : grid.getStorageService().getCachedInventory()) {
            if (entry.getKey() instanceof MobSoulKey soul && entry.getLongValue() > 0
                    && MobSouls.hasSoul(soul.getEntityType())) {
                soulsForGems.put(soul, now);
            }
        }
        soulsForGems.entrySet().removeIf(entry -> now - entry.getValue() > MEMORY_TICKS);
        soulsForGems.keySet().forEach(soul -> found.add(RitualPattern.ofSoulGem(soul)));
    }

    @Override
    public List<IPatternDetails> getAvailablePatterns() {
        return patterns;
    }

    /**
     * The co-processors of all crafting CPUs of the network.
     */
    public int getCoProcessors() {
        var grid = getMainNode().getGrid();
        var total = 0;
        if (grid != null) {
            for (var cpu : grid.getCraftingService().getCpus()) {
                total += cpu.getCoProcessors();
            }
        }
        return total;
    }

    /**
     * How many rituals it can do at once. All chambers of the network share its co-processors.
     */
    public int getCapacity() {
        var grid = getMainNode().getGrid();
        if (grid == null || getTier() == ChamberTier.EMPTY) {
            return 0;
        }
        var free = getCoProcessors();
        for (var chamber : grid.getMachines(RitualChamberBlockEntity.class)) {
            if (chamber != this) {
                free -= chamber.running.size();
            }
        }
        var base = AEConfig.instance().getRitualChamberParallelRituals();
        return Math.max(0, base == 0 ? free : Math.min(free, base * getTier().getFactor()));
    }

    @Override
    public boolean isBusy() {
        return isEvolving() || !returns.isEmpty() || running.size() >= getCapacity();
    }

    @Override
    public boolean pushPattern(IPatternDetails details, KeyCounter[] inputHolder) {
        if (!(details instanceof RitualPattern pattern) || !patterns.contains(pattern) || level == null
                || !getMainNode().isActive() || isBusy()) {
            return false;
        }
        var ritual = pattern.getRitual();
        var config = AEConfig.instance();
        var cost = ritual == null ? config.getRitualChamberEnergyPerSpiritFire()
                : config.getRitualChamberEnergyPerRitual() * ChamberLine.getSpirit(ritual.getPentacleId()).getFactor();
        var energy = getMainNode().getGrid().getEnergyService();
        outOfEnergy = energy.extractAEPower(cost, Actionable.SIMULATE, PowerMultiplier.CONFIG) < cost - 0.01;
        if (outOfEnergy) {
            return false;
        }
        energy.extractAEPower(cost, Actionable.MODULATE, PowerMultiplier.CONFIG);

        if (ritual == null) {
            returns.add(pattern.getPrimaryOutput().what(), pattern.getPrimaryOutput().amount());
        } else {
            var inputs = new ArrayList<GenericStack>();
            for (var counter : inputHolder) {
                for (var entry : counter) {
                    inputs.add(new GenericStack(entry.getKey(), entry.getLongValue()));
                }
            }
            var ticks = getRitualTicks(ritual.getDuration());
            running.add(new Running(pattern.getRecipeId(), pattern.getPrimaryOutput(), ticks, ticks, inputs));
        }
        saveChanges();
        wake();
        return true;
    }

    public int getRitualTicks(int seconds) {
        if (upgrades.isInstalled(OccultismContent.EPIPHANY_CARD)) {
            return 1;
        }
        var ticks = seconds * 20 * AEConfig.instance().getRitualChamberDurationFactor();
        if (upgrades.isInstalled(OccultismContent.CELERITY_CARD)) {
            ticks /= CELERITY_FACTOR;
        }
        return Math.max(1, Mth.ceil(ticks));
    }

    private void tickRituals(ServerLevel level, int ticks) {
        var finished = false;
        for (var it = running.iterator(); it.hasNext();) {
            var ritual = it.next();
            ritual.remaining -= ticks;
            if (ritual.remaining <= 0) {
                it.remove();
                finish(level, ritual);
                finished = true;
            }
        }
        if (finished) {
            playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 1);
        } else if (level.getGameTime() % 20 == 0) {
            level.sendParticles(ParticleTypes.WITCH, worldPosition.getX() + 0.5, worldPosition.getY() + 1.1,
                    worldPosition.getZ() + 0.5, 3, 0.3, 0.1, 0.3, 0);
        }
        saveChanges();
    }

    private void finish(ServerLevel level, Running ritual) {
        returns.add(ritual.output.what(), ritual.output.amount());
        var pattern = ChamberRituals.get(level).decode(new RitualPattern.Encoded(ritual.recipe,
                Optional.empty()), level);
        if (pattern != null && pattern.summonsForLoot(level)) {
            // The network was promised some of it, so that much is always there
            var promised = ritual.output.amount();
            for (var drop : rollLoot(level, pattern)) {
                var key = AEItemKey.of(drop);
                if (key != null) {
                    var given = key.equals(ritual.output.what()) ? Math.min(promised, drop.getCount()) : 0;
                    promised -= given;
                    if (drop.getCount() > given) {
                        returns.add(key, drop.getCount() - given);
                    }
                }
            }
        }
    }

    private List<ItemStack> rollLoot(ServerLevel level, RitualPattern pattern) {
        var entity = pattern.getRitual().getEntityToSummon().create(level);
        if (!(entity instanceof LivingEntity mob)) {
            return List.of();
        }
        mob.setPos(worldPosition.getX() + 0.5, worldPosition.getY() + 1, worldPosition.getZ() + 0.5);
        var killer = Platform.getFakePlayer(level, null);
        var params = new LootParams.Builder(level)
                .withParameter(LootContextParams.THIS_ENTITY, mob)
                .withParameter(LootContextParams.ORIGIN, mob.position())
                .withParameter(LootContextParams.DAMAGE_SOURCE, level.damageSources().playerAttack(killer))
                .withParameter(LootContextParams.ATTACKING_ENTITY, killer)
                .withParameter(LootContextParams.DIRECT_ATTACKING_ENTITY, killer)
                .withParameter(LootContextParams.LAST_DAMAGE_PLAYER, killer)
                .create(LootContextParamSets.ENTITY);
        var loot = level.getServer().reloadableRegistries().getLootTable(mob.getLootTable()).getRandomItems(params);
        mob.discard();
        return loot;
    }

    private void returnToNetwork() {
        var grid = getMainNode().getGrid();
        if (grid == null || returns.isEmpty()) {
            return;
        }
        var network = grid.getStorageService().getInventory();
        var changed = false;
        for (var entry : List.copyOf(returns.keySet())) {
            var inserted = network.insert(entry, returns.get(entry), Actionable.MODULATE, source);
            if (inserted > 0) {
                returns.remove(entry, inserted);
                changed = true;
            }
        }
        returns.removeZeros();
        if (changed) {
            saveChanges();
        }
    }

    private void wake() {
        getMainNode().ifPresent((grid, node) -> grid.getTickManager().alertDevice(node));
    }

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(1, 20, false);
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        // A chunk that is being unloaded would be loaded again
        if (!(level instanceof ServerLevel server) || !server.isLoaded(worldPosition)) {
            return TickRateModulation.IDLE;
        }
        if (isEvolving()) {
            tickEvolution(server);
            return TickRateModulation.URGENT;
        }
        ticksUntilPatterns -= ticksSinceLastCall;
        if (ticksUntilPatterns <= 0) {
            ticksUntilPatterns = PATTERN_INTERVAL;
            updatePatterns(server);
        }
        if (getMainNode().isActive()) {
            if (!running.isEmpty()) {
                tickRituals(server, ticksSinceLastCall);
            }
            returnToNetwork();
        }
        return running.isEmpty() ? TickRateModulation.SLOWER : TickRateModulation.URGENT;
    }

    // For the screen

    public int getRunning() {
        return running.size();
    }

    public boolean isOutOfEnergy() {
        return outOfEnergy;
    }

    /**
     * Ticks left of the ritual that ends first.
     */
    public int getRemainingTicks() {
        return running.stream().mapToInt(ritual -> ritual.remaining).min().orElse(0);
    }

    public int getProgressPercent() {
        return running.stream().mapToInt(ritual -> 100 * (ritual.total - ritual.remaining) / ritual.total).max()
                .orElse(0);
    }

    // Inventories and data

    @Override
    public InternalInventory getInternalInventory() {
        return storage;
    }

    @Override
    protected InternalInventory getExposedInventoryForSide(Direction side) {
        return exposedStorage;
    }

    @Override
    public void onChangeInventory(AppEngInternalInventory inv, int slot) {
        saveChanges();
    }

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
        for (var ritual : running) {
            for (var input : ritual.inputs) {
                input.what().addDrops(input.amount(), drops, level, pos);
            }
        }
        for (var entry : returns) {
            entry.getKey().addDrops(entry.getLongValue(), drops, level, pos);
        }
    }

    @Override
    public void clearContent() {
        super.clearContent();
        upgrades.clear();
        running.clear();
        returns.clear();
    }

    @Override
    public void exportSettings(SettingsFrom mode, DataComponentMap.Builder builder, @Nullable Player player) {
        super.exportSettings(mode, builder, player);
        if (mode == SettingsFrom.DISMANTLE_ITEM && !materials.isEmpty()) {
            builder.set(OccultismContent.CHAMBER_MATERIALS, Map.copyOf(materials));
        }
    }

    @Override
    public void importSettings(SettingsFrom mode, DataComponentMap input, @Nullable Player player) {
        super.importSettings(mode, input, player);
        var given = input.get(OccultismContent.CHAMBER_MATERIALS);
        if (mode == SettingsFrom.DISMANTLE_ITEM && given != null) {
            materials.clear();
            materials.putAll(given);
            levels = null;
            ticksUntilPatterns = 0;
            saveChanges();
        }
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        upgrades.writeToNBT(data, "upgrades", registries);
        var given = new CompoundTag();
        materials.forEach((key, amount) -> given.putInt(key.toString(), amount));
        data.put("materials", given);
        if (levels != null) {
            var reached = new CompoundTag();
            levels.forEach((line, amount) -> reached.putInt(line.name(), amount));
            data.put("levels", reached);
        }
        var rituals = new ListTag();
        for (var ritual : running) {
            var tag = new CompoundTag();
            tag.putString("recipe", ritual.recipe.toString());
            tag.put("output", GenericStack.writeTag(registries, ritual.output));
            tag.putInt("total", ritual.total);
            tag.putInt("remaining", ritual.remaining);
            var inputs = new ListTag();
            ritual.inputs.forEach(input -> inputs.add(GenericStack.writeTag(registries, input)));
            tag.put("inputs", inputs);
            rituals.add(tag);
        }
        data.put("running", rituals);
        var returned = new ListTag();
        for (var entry : returns) {
            returned.add(GenericStack.writeTag(registries, new GenericStack(entry.getKey(), entry.getLongValue())));
        }
        data.put("returns", returned);
        data.putLong("evolutionEnd", evolutionEnd);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        upgrades.readFromNBT(data, "upgrades", registries);
        materials.clear();
        var given = data.getCompound("materials");
        for (var key : given.getAllKeys()) {
            var id = ResourceLocation.tryParse(key);
            if (id != null) {
                materials.put(id, given.getInt(key));
            }
        }
        levels = null;
        if (data.contains("levels", Tag.TAG_COMPOUND)) {
            var reached = data.getCompound("levels");
            levels = new EnumMap<>(ChamberLine.class);
            for (var line : ChamberLine.values()) {
                levels.put(line, Mth.clamp(reached.getInt(line.name()), 0, line.getLevels().size()));
            }
        }
        running.clear();
        for (var entry : data.getList("running", Tag.TAG_COMPOUND)) {
            var tag = (CompoundTag) entry;
            var recipe = ResourceLocation.tryParse(tag.getString("recipe"));
            var output = GenericStack.readTag(registries, tag.getCompound("output"));
            if (recipe != null && output != null) {
                running.add(new Running(recipe, output, Math.max(1, tag.getInt("total")), tag.getInt("remaining"),
                        readStacks(tag.getList("inputs", Tag.TAG_COMPOUND), registries)));
            }
        }
        returns.clear();
        for (var stack : readStacks(data.getList("returns", Tag.TAG_COMPOUND), registries)) {
            returns.add(stack.what(), stack.amount());
        }
        evolutionEnd = data.contains("evolutionEnd") ? data.getLong("evolutionEnd") : -1;
    }

    private static List<GenericStack> readStacks(ListTag list, HolderLookup.Provider registries) {
        var stacks = new ArrayList<GenericStack>();
        for (var tag : list) {
            var stack = GenericStack.readTag(registries, (CompoundTag) tag);
            if (stack != null) {
                stacks.add(stack);
            }
        }
        return stacks;
    }

    @Override
    protected void writeToStream(RegistryFriendlyByteBuf data) {
        super.writeToStream(data);
        data.writeLong(evolutionEnd);
        ItemStack.OPTIONAL_LIST_STREAM_CODEC.encode(data, evolutionItems);
    }

    @Override
    protected boolean readFromStream(RegistryFriendlyByteBuf data) {
        var changed = super.readFromStream(data);
        evolutionEnd = data.readLong();
        evolutionItems = ItemStack.OPTIONAL_LIST_STREAM_CODEC.decode(data);
        return changed;
    }
}
