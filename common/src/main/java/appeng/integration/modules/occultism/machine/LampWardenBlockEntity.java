package appeng.integration.modules.occultism.machine;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import com.google.common.collect.ImmutableSet;
import com.klikli_dev.occultism.common.item.spirit.MinerSpiritItem;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import appeng.api.config.Actionable;
import appeng.api.config.FuzzyMode;
import appeng.api.networking.GridFlags;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.crafting.ICraftingLink;
import appeng.api.networking.crafting.ICraftingRequester;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.StorageHelper;
import appeng.blockentity.grid.AENetworkedBlockEntity;
import appeng.core.AEConfig;
import appeng.helpers.MultiCraftingTracker;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.OccultismHooks;
import appeng.integration.modules.occultism.ascension.Ascension;
import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.integration.modules.occultism.chamber.RitualPattern;
import appeng.util.SettingsFrom;

/**
 * Takes care of the lamps in the Dimensional Mineshafts that it touches: takes them out before they break, puts others
 * in, and has them repaired. Some of that needs seals.
 */
public class LampWardenBlockEntity extends AENetworkedBlockEntity implements IGridTickable, ICraftingRequester {
    private static final int CHECK_INTERVAL = 20;

    private final IActionSource source = IActionSource.ofMachine(this);
    /** By side. */
    private final MultiCraftingTracker crafting = new MultiCraftingTracker(this, Direction.values().length);
    /** The last lamp of each mineshaft, as new. */
    private final Map<Direction, AEItemKey> lastLamps = new EnumMap<>(Direction.class);
    /** The lamps that should be ordered. */
    private final Map<Direction, AEItemKey> wanted = new EnumMap<>(Direction.class);
    private final KeyCounter returns = new KeyCounter();
    private boolean usingBest = true;
    private long swaps;

    public LampWardenBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        getMainNode().setFlags(GridFlags.REQUIRE_CHANNEL)
                .setIdlePowerUsage(2)
                .addService(IGridTickable.class, this)
                .addService(ICraftingRequester.class, this);
    }

    /** Otherwise, each mineshaft always gets the same kind of lamp. */
    public boolean isUsingBest() {
        return usingBest && Ascension.isAtLeast(this, ChamberTier.DJINNI);
    }

    public void setUsingBest(boolean usingBest) {
        this.usingBest = usingBest;
        saveChanges();
    }

    private boolean isOrderingRepairs() {
        return Ascension.isAtLeast(this, ChamberTier.AFRIT);
    }

    public long getSwaps() {
        return swaps;
    }

    /** How many lamps it waits for. */
    public int getOrdered() {
        return wanted.size() + crafting.getRequestedJobs().size();
    }

    @Nullable
    private BlockEntity getMineshaft(Direction side) {
        var pos = worldPosition.relative(side);
        if (level == null || !level.isLoaded(pos)) {
            return null;
        }
        var blockEntity = level.getBlockEntity(pos);
        return blockEntity != null && OccultismHooks.isMineshaft(blockEntity) ? blockEntity : null;
    }

    /**
     * What is in each mineshaft that it touches. Empty if there is no lamp.
     */
    public List<ItemStack> getLamps() {
        var lamps = new ArrayList<ItemStack>();
        for (var side : Direction.values()) {
            var mineshaft = getMineshaft(side);
            if (mineshaft != null) {
                lamps.add(OccultismHooks.getLamp(mineshaft));
            }
        }
        return lamps;
    }

    // Lamps

    private static boolean isWorn(ItemStack lamp) {
        return lamp.isDamageableItem()
                && lamp.getDamageValue() >= lamp.getMaxDamage() * AEConfig.instance().getLampWardenWear();
    }

    /**
     * The lower the better.
     */
    private static int getRank(Item lamp) {
        var rank = AEConfig.instance().getLampWardenRanking()
                .indexOf(BuiltInRegistries.ITEM.getKey(lamp).toString());
        return rank < 0 ? Integer.MAX_VALUE : rank;
    }

    private static List<Item> getRankedLamps() {
        return AEConfig.instance().getLampWardenRanking().stream().map(ResourceLocation::tryParse)
                .filter(id -> id != null && BuiltInRegistries.ITEM.containsKey(id))
                .map(BuiltInRegistries.ITEM::get)
                .filter(MinerSpiritItem.class::isInstance).toList();
    }

    private static List<AEItemKey> getUsableLamps(IGrid grid, Item kind) {
        var lamps = new ArrayList<AEItemKey>();
        for (var entry : grid.getStorageService().getCachedInventory().findFuzzy(AEItemKey.of(kind),
                FuzzyMode.IGNORE_ALL)) {
            if (entry.getLongValue() > 0 && entry.getKey() instanceof AEItemKey lamp
                    && !isWorn(lamp.getReadOnlyStack())) {
                lamps.add(lamp);
            }
        }
        return lamps;
    }

    private static int countEnchantments(AEItemKey lamp) {
        return lamp.getReadOnlyStack().getEnchantments().entrySet().stream().mapToInt(Map.Entry::getValue).sum();
    }

    /**
     * @param current The lamp in there now, or empty.
     */
    @Nullable
    private AEItemKey findLamp(IGrid grid, Direction side, ItemStack current) {
        var last = lastLamps.get(side);
        var kind = current.isEmpty() ? last == null ? null : last.getItem() : current.getItem();
        var kinds = isUsingBest() || kind == null ? getRankedLamps() : List.of(kind);
        return kinds.stream().flatMap(lamp -> getUsableLamps(grid, lamp).stream())
                .min(Comparator.<AEItemKey>comparingInt(lamp -> isUsingBest() ? getRank(lamp.getItem()) : 0)
                        // Its own one, which was repaired
                        .thenComparing(lamp -> !RitualPattern.withDamage(lamp, 0).equals(last))
                        .thenComparingInt(lamp -> -countEnchantments(lamp))
                        .thenComparingInt(lamp -> lamp.getReadOnlyStack().getDamageValue()))
                .orElse(null);
    }

    private void tend(IGrid grid, Direction side, BlockEntity mineshaft) {
        var current = OccultismHooks.getLamp(mineshaft).copy();
        var worn = isWorn(current);
        if (!current.isEmpty()) {
            var asNew = RitualPattern.withDamage(AEItemKey.of(current), 0);
            lastLamps.put(side, asNew);
            if (!worn) {
                // It is back
                wanted.remove(side, asNew);
            }
        }
        var other = findLamp(grid, side, current);
        if (!current.isEmpty()) {
            var better = isUsingBest() && other != null && getRank(other.getItem()) < getRank(current.getItem());
            if (!worn && !better) {
                return;
            }
            var taken = OccultismHooks.takeLamp(mineshaft);
            if (taken.isEmpty()) {
                return;
            }
            returns.add(AEItemKey.of(taken), taken.getCount());
            swaps++;
            saveChanges();
        }
        var last = lastLamps.get(side);
        if (last != null && isOrderingRepairs() && (worn || current.isEmpty() && other == null)
                && !grid.getCraftingService().isRequesting(last)) {
            wanted.put(side, last);
        }
        if (other != null && StorageHelper.poweredExtraction(grid.getEnergyService(),
                grid.getStorageService().getInventory(), other, 1, source) > 0) {
            var rejected = OccultismHooks.insertLamp(mineshaft, other.toStack());
            if (!rejected.isEmpty()) {
                returns.add(AEItemKey.of(rejected), rejected.getCount());
            }
            saveChanges();
        }
    }

    // Autocrafting

    /**
     * Whether there are too few of that kind left in the network. One with enchantments or a name of its own is always
     * repaired.
     */
    private boolean isNeeded(IGrid grid, AEItemKey lamp) {
        var ready = getUsableLamps(grid, lamp.getItem());
        var special = countEnchantments(lamp) > 0 || lamp.getReadOnlyStack().has(DataComponents.CUSTOM_NAME);
        if (special) {
            return !ready.contains(lamp);
        }
        var stored = grid.getStorageService().getCachedInventory();
        return ready.stream().mapToLong(stored::get).sum() < AEConfig.instance().getLampWardenSpares()
                * (Ascension.isAtLeast(this, ChamberTier.MARID) ? 2 : 1);
    }

    private void order(IGrid grid) {
        var service = grid.getCraftingService();
        for (var side : Direction.values()) {
            var lamp = wanted.get(side);
            if (lamp == null) {
                continue;
            }
            if (!isNeeded(grid, lamp)) {
                wanted.remove(side);
                saveChanges();
            } else if (!service.isRequesting(lamp) && service.isCraftable(lamp)
                    && crafting.handleCrafting(side.ordinal(), lamp, 1, level, service, source)) {
                wanted.remove(side);
                saveChanges();
            }
        }
    }

    @Override
    public ImmutableSet<ICraftingLink> getRequestedJobs() {
        return crafting.getRequestedJobs();
    }

    @Override
    public long insertCraftedItems(ICraftingLink link, AEKey what, long amount, Actionable mode) {
        if (mode == Actionable.MODULATE) {
            returns.add(what, amount);
            saveChanges();
        }
        return amount;
    }

    @Override
    public void jobStateChange(ICraftingLink link) {
        crafting.jobStateChange(link);
        saveChanges();
    }

    // Ticking

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(CHECK_INTERVAL, CHECK_INTERVAL, false);
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        var grid = getMainNode().getGrid();
        if (level == null || !level.isLoaded(worldPosition) || grid == null || !getMainNode().isActive()) {
            return TickRateModulation.SAME;
        }
        returnToNetwork(grid);
        for (var side : Direction.values()) {
            var mineshaft = getMineshaft(side);
            if (mineshaft != null) {
                tend(grid, side, mineshaft);
            } else if (level.isLoaded(worldPosition.relative(side))) {
                lastLamps.remove(side);
                wanted.remove(side);
            }
        }
        returnToNetwork(grid);
        order(grid);
        return TickRateModulation.SAME;
    }

    private void returnToNetwork(IGrid grid) {
        if (returns.isEmpty()) {
            return;
        }
        var network = grid.getStorageService().getInventory();
        for (var key : List.copyOf(returns.keySet())) {
            returns.remove(key, network.insert(key, returns.get(key), Actionable.MODULATE, source));
        }
        returns.removeZeros();
        saveChanges();
    }

    // Data

    @Override
    public void addAdditionalDrops(Level level, BlockPos pos, List<ItemStack> drops) {
        super.addAdditionalDrops(level, pos, drops);
        for (var entry : returns) {
            entry.getKey().addDrops(entry.getLongValue(), drops, level, pos);
        }
    }

    @Override
    public void clearContent() {
        super.clearContent();
        returns.clear();
    }

    @Override
    public void exportSettings(SettingsFrom mode, DataComponentMap.Builder builder, @Nullable Player player) {
        super.exportSettings(mode, builder, player);
        if (mode == SettingsFrom.MEMORY_CARD) {
            builder.set(OccultismContent.LAMP_WARDEN_BEST, usingBest);
        }
    }

    @Override
    public void importSettings(SettingsFrom mode, DataComponentMap settings, @Nullable Player player) {
        super.importSettings(mode, settings, player);
        var best = settings.get(OccultismContent.LAMP_WARDEN_BEST);
        if (mode == SettingsFrom.MEMORY_CARD && best != null) {
            setUsingBest(best);
        }
    }

    private static CompoundTag saveLamps(Map<Direction, AEItemKey> lamps, HolderLookup.Provider registries) {
        var tag = new CompoundTag();
        lamps.forEach((side, lamp) -> tag.put(side.getSerializedName(), lamp.toTag(registries)));
        return tag;
    }

    private static void loadLamps(Map<Direction, AEItemKey> lamps, CompoundTag tag, HolderLookup.Provider registries) {
        lamps.clear();
        for (var side : Direction.values()) {
            var lamp = tag.contains(side.getSerializedName())
                    ? AEItemKey.fromTag(registries, tag.getCompound(side.getSerializedName()))
                    : null;
            if (lamp != null) {
                lamps.put(side, lamp);
            }
        }
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        data.putBoolean("best", usingBest);
        data.putLong("swaps", swaps);
        data.put("lastLamps", saveLamps(lastLamps, registries));
        data.put("wanted", saveLamps(wanted, registries));
        var returned = new ListTag();
        for (var entry : returns) {
            returned.add(GenericStack.writeTag(registries, new GenericStack(entry.getKey(), entry.getLongValue())));
        }
        data.put("returns", returned);
        crafting.writeToNBT(data);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        usingBest = !data.contains("best") || data.getBoolean("best");
        swaps = data.getLong("swaps");
        loadLamps(lastLamps, data.getCompound("lastLamps"), registries);
        loadLamps(wanted, data.getCompound("wanted"), registries);
        returns.clear();
        for (var tag : data.getList("returns", Tag.TAG_COMPOUND)) {
            var stack = GenericStack.readTag(registries, (CompoundTag) tag);
            if (stack != null) {
                returns.add(stack.what(), stack.amount());
            }
        }
        crafting.readFromNBT(data);
    }
}
