package appeng.parts.astral;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.level.BlockEvent;

import hellfirepvp.astralsorcery.common.block.tile.LumenCrystalClusterBlock;
import hellfirepvp.astralsorcery.common.lib.BlocksAS;
import hellfirepvp.astralsorcery.common.tile.TileLumenCrystalCluster;

import appeng.api.config.Actionable;
import appeng.api.networking.GridFlags;
import appeng.api.networking.IGridNode;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.parts.IPartCollisionHelper;
import appeng.api.parts.IPartItem;
import appeng.api.parts.IPartModel;
import appeng.api.parts.PartModels;
import appeng.api.stacks.AEItemKey;
import appeng.api.storage.MEStorage;
import appeng.core.AppEng;
import appeng.core.definitions.astral.AstralContent;
import appeng.helpers.astral.MachineMemoryCard;
import appeng.helpers.astral.MachineUpgrades;
import appeng.menu.astral.UpgradeMenu;
import appeng.parts.AEBasePart;
import appeng.parts.PartModel;
import appeng.util.Platform;
import appeng.util.SettingsFrom;

public final class MELumenCrystalCollectorPart extends AEBasePart implements IGridTickable {
    private final MachineUpgrades upgrades = new MachineUpgrades(() -> {
        if (getHost() != null)
            getHost().markForSave();
    });

    public MachineUpgrades upgrades() {
        return upgrades;
    }

    private static final IPartModel MODEL = new PartModel(ResourceLocation.fromNamespaceAndPath(
            AppEng.MOD_ID, "part/me_lumen_crystal_collector"));
    private final List<ItemStack> pendingDrops = new ArrayList<>();
    private int collectionProgress;

    public MELumenCrystalCollectorPart(IPartItem<?> partItem) {
        super(partItem);
        getMainNode().setFlags(GridFlags.REQUIRE_CHANNEL).setIdlePowerUsage(2)
                .addService(IGridTickable.class, this);
    }

    public static void registerModels() {
        getModels().forEach(model -> PartModels.registerModels(model.getModels()));
    }

    @appeng.items.parts.PartModels
    public static List<IPartModel> getModels() {
        return List.of(MODEL);
    }

    @Override
    public IPartModel getStaticModels() {
        return MODEL;
    }

    @Override
    public void getBoxes(IPartCollisionHelper helper) {
        helper.addBox(1, 1, 14, 15, 15, 16);
        helper.addBox(4, 4, 13, 12, 12, 14);
    }

    public BlockPos getCollectionTarget() {
        var side = Objects.requireNonNull(getSide(), "Collector must be attached to a cable face");
        return getBlockEntity().getBlockPos().relative(side);
    }

    @Override
    public boolean onUseItemOn(ItemStack stack, Player player, InteractionHand hand, Vec3 pos) {
        if (stack.is(AstralContent.STARLIGHT_ACCELERATION_CARD.get()))
            return UpgradeMenu.openPart(player, this, upgrades);
        return super.onUseItemOn(stack, player, hand, pos);
    }

    @Override
    public boolean onUseWithoutItem(Player player, Vec3 pos) {
        if (player.isSpectator() || !player.getMainHandItem().isEmpty())
            return false;
        if (player.isShiftKeyDown())
            return UpgradeMenu.openPart(player, this, upgrades);
        if (!isClientSide() && !pendingDrops.isEmpty()) {
            for (var stack : pendingDrops)
                player.getInventory().placeItemBackInInventory(stack);
            pendingDrops.clear();
            getHost().markForSave();
        }
        return true;
    }

    @Override
    public TickingRequest getTickingRequest(IGridNode node) {
        return new TickingRequest(1, 5, false);
    }

    @Override
    public TickRateModulation tickingRequest(IGridNode node, int ticksSinceLastCall) {
        // Keep the original five-tick polling rate when no cards are installed.
        int speed = upgrades.speed();
        if (speed == 1) {
            collectionProgress = 0;
            serverTick();
            return TickRateModulation.IDLE;
        }
        // Carry fractional intervals forward: two cards give four attempts every five ticks.
        collectionProgress += speed;
        if (collectionProgress >= 5) {
            collectionProgress -= 5;
            serverTick();
        }
        return TickRateModulation.URGENT;
    }

    public void serverTick() {
        if (!(getLevel() instanceof ServerLevel level))
            return;
        var grid = getMainNode().isOnline() ? getMainNode().getGrid() : null;
        var storage = grid == null ? null : grid.getStorageService().getInventory();
        var source = IActionSource.ofMachine(this);
        if (!pendingDrops.isEmpty()) {
            if (storage != null) {
                if (flushDrops(storage, source))
                    getHost().markForSave();
                return;
            }
            if (pendingDrops.size() != 1
                    || pendingDrops.getFirst().getCount() >= pendingDrops.getFirst().getMaxStackSize())
                return;
        }

        var target = getCollectionTarget();
        if (!level.hasChunk(target.getX() >> 4, target.getZ() >> 4))
            return;
        var state = level.getBlockState(target);
        if (!state.is(BlocksAS.LUMEN_CRYSTAL_CLUSTER.get())
                || state.getValue(LumenCrystalClusterBlock.STAGE) <= 0
                || !(level.getBlockEntity(target) instanceof TileLumenCrystalCluster cluster))
            return;
        var node = getMainNode().getNode();
        if (node == null)
            return;
        var player = Platform.getFakePlayer(level, node.getOwningPlayerProfileId());
        if (!level.mayInteract(player, target)
                || NeoForge.EVENT_BUS.post(new BlockEvent.BreakEvent(level, target, state, player)).isCanceled())
            return;
        // Protection/event handlers may have changed the block; only harvest the exact cluster we checked.
        if (level.getBlockState(target) != state || level.getBlockEntity(target) != cluster)
            return;

        // The native loot table copies the crystal's lumen component. Never synthesize untyped items.
        var drops = Block.getDrops(state, level, target, cluster, player, ItemStack.EMPTY).stream()
                .filter(stack -> !stack.isEmpty()).map(ItemStack::copy).toList();
        if (drops.isEmpty())
            return;
        if (storage == null) {
            if (!canBuffer(drops))
                return;
        } else if (!canStoreAll(storage, source, drops))
            return;
        if (!level.setBlock(target, state.setValue(LumenCrystalClusterBlock.STAGE,
                state.getValue(LumenCrystalClusterBlock.STAGE) - 1), Block.UPDATE_ALL))
            return;

        // Commit loot once. If storage acceptance changed since simulation, retain the remainder across saves/drops.
        if (pendingDrops.isEmpty())
            pendingDrops.addAll(drops);
        else
            pendingDrops.getFirst().grow(drops.getFirst().getCount());
        getHost().markForSave();
        if (storage != null && flushDrops(storage, source))
            getHost().markForSave();
        level.levelEvent(2001, target, Block.getId(state));
    }

    // One local stack. Preserve the exact crystal type and leave the next growth stage untouched when full.
    private boolean canBuffer(List<ItemStack> drops) {
        if (drops.size() != 1)
            return false;
        var drop = drops.getFirst();
        if (pendingDrops.isEmpty())
            return drop.getCount() <= drop.getMaxStackSize();
        var stored = pendingDrops.getFirst();
        return ItemStack.isSameItemSameComponents(stored, drop)
                && drop.getCount() <= stored.getMaxStackSize() - stored.getCount();
    }

    private static boolean canStoreAll(MEStorage storage, IActionSource source, List<ItemStack> drops) {
        var totals = new LinkedHashMap<AEItemKey, Long>();
        for (var stack : drops)
            totals.merge(AEItemKey.of(stack), (long) stack.getCount(), Long::sum);
        for (var entry : totals.entrySet()) {
            if (storage.insert(entry.getKey(), entry.getValue(), Actionable.SIMULATE, source) < entry.getValue())
                return false;
        }
        return true;
    }

    private boolean flushDrops(MEStorage storage, IActionSource source) {
        boolean changed = false;
        var iterator = pendingDrops.iterator();
        while (iterator.hasNext()) {
            var stack = iterator.next();
            int inserted = (int) storage.insert(AEItemKey.of(stack), stack.getCount(), Actionable.MODULATE, source);
            if (inserted > 0) {
                stack.shrink(inserted);
                changed = true;
            }
            if (stack.isEmpty())
                iterator.remove();
        }
        return changed;
    }

    private CompoundTag saveDrops(HolderLookup.Provider registries) {
        var data = new CompoundTag();
        var drops = new ListTag();
        pendingDrops.forEach(stack -> drops.add(stack.save(registries)));
        data.put("outputs", drops);
        return data;
    }

    private void loadDrops(CompoundTag data, HolderLookup.Provider registries) {
        pendingDrops.clear();
        for (var element : data.getList("outputs", Tag.TAG_COMPOUND)) {
            var stack = ItemStack.parseOptional(registries, (CompoundTag) element);
            if (!stack.isEmpty())
                pendingDrops.add(stack);
        }
    }

    @Override
    public void writeToNBT(CompoundTag data, HolderLookup.Provider registries) {
        super.writeToNBT(data, registries);
        upgrades.save(data, registries);
        data.put("collector", saveDrops(registries));
    }

    @Override
    public void readFromNBT(CompoundTag data, HolderLookup.Provider registries) {
        super.readFromNBT(data, registries);
        upgrades.load(data, registries);
        loadDrops(data.getCompound("collector"), registries);
    }

    @Override
    public void exportSettings(SettingsFrom mode, DataComponentMap.Builder output) {
        super.exportSettings(mode, output);
        if (mode == SettingsFrom.MEMORY_CARD)
            MachineMemoryCard.exportUpgrades(output, upgrades);
        if (mode == SettingsFrom.DISMANTLE_ITEM && getLevel() != null) {
            var data = new CompoundTag();
            data.put("collector", saveDrops(getLevel().registryAccess()));
            output.set(DataComponents.CUSTOM_DATA, CustomData.of(data));
        }
    }

    @Override
    public void importSettings(SettingsFrom mode, DataComponentMap input, Player player) {
        super.importSettings(mode, input, player);
        if (mode == SettingsFrom.MEMORY_CARD)
            MachineMemoryCard.importUpgrades(input, upgrades, player);
        var settings = input.get(DataComponents.CUSTOM_DATA);
        if (mode == SettingsFrom.DISMANTLE_ITEM && settings != null && getLevel() != null) {
            loadDrops(settings.copyTag().getCompound("collector"), getLevel().registryAccess());
            getHost().markForSave();
        }
    }

    @Override
    public void addAdditionalDrops(List<ItemStack> drops, boolean wrenched) {
        super.addAdditionalDrops(drops, wrenched);
        upgrades.addDrops(drops);
    }

    @Override
    public void clearContent() {
        super.clearContent();
        upgrades.clearContent();
    }
}
