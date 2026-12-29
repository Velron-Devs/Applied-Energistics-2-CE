/*
 * Ported from ME Spawner (https://github.com/CreativeEVW/ME-Spawner) by CreativeEVW.
 * MIT License, see META-INF/licenses/MESpawner.txt.
 */

package appeng.blockentity.spawner;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.MagmaCube;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

import appeng.api.inventories.InternalInventory;
import appeng.api.stacks.AEItemKey;
import appeng.core.AEConfig;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.spawner.SpawnerModule;
import appeng.helpers.spawner.LearnedDrops;
import appeng.helpers.spawner.LootExpander;
import appeng.items.spawner.MonsterDiskItem;
import appeng.platform.LoaderHooks;
import appeng.util.Platform;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.CombinedInternalInventory;
import appeng.util.inv.filter.IAEItemFilter;

/**
 * Generates the drops of the mob picked by a spawn egg or a monster disk, without spawning it.
 */
public class MESpawnerBlockEntity extends SpawnerMachineBlockEntity {
    private static final int BASE_COOLDOWN = 200;
    private static final int MAX_FILLS = 64;

    private final AppEngInternalInventory eggSlot = new AppEngInternalInventory(this, 1, 1, new IAEItemFilter() {
        @Override
        public boolean allowInsert(InternalInventory inv, int slot, ItemStack stack) {
            return stack.getItem() instanceof SpawnEggItem || stack.getItem() instanceof MonsterDiskItem;
        }
    });
    private final AppEngInternalInventory weaponSlot = new AppEngInternalInventory(this, 1, 1, new IAEItemFilter() {
        @Override
        public boolean allowInsert(InternalInventory inv, int slot, ItemStack stack) {
            return stack.getItem() instanceof SwordItem || stack.getItem() instanceof DiggerItem;
        }
    });
    private final InternalInventory inventory = new CombinedInternalInventory(eggSlot, weaponSlot);

    private int tickCounter;
    private long lastWork;
    @Nullable
    private SpawnerControllerBlockEntity controller;

    public MESpawnerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state, 8);
    }

    @Override
    public InternalInventory getInternalInventory() {
        // Null while the superclass is being constructed
        return inventory != null ? inventory : InternalInventory.empty();
    }

    public InternalInventory getEggSlot() {
        return eggSlot;
    }

    public InternalInventory getWeaponSlot() {
        return weaponSlot;
    }

    private static int getCost() {
        return AEConfig.instance().getSpawnerEnergyCost();
    }

    private int getInterval() {
        return Math.max(1, BASE_COOLDOWN >> getUpgrades().getInstalledUpgrades(AEItems.SPEED_CARD));
    }

    /** The mobs selected by the egg or by the formed entries of the disk. */
    private List<EntityType<?>> collectTypes(ServerLevel level) {
        var types = new ArrayList<EntityType<?>>();
        var stack = eggSlot.getStackInSlot(0);
        if (stack.getItem() instanceof SpawnEggItem egg) {
            types.add(egg.getType(stack));
        } else if (stack.getItem() instanceof MonsterDiskItem disk) {
            types.addAll(disk.getFormedEntityTypes(stack, level));
        }
        return types;
    }

    @Override
    protected boolean isOnline() {
        return super.isOnline() || getAECurrentPower() >= getCost();
    }

    /** 0 = idle, 1 = working, 2 = missing power. */
    public int getStatus() {
        if (!(level instanceof ServerLevel serverLevel)) {
            return 0;
        }
        var types = collectTypes(serverLevel);
        if (types.isEmpty()) {
            return 0;
        }
        return hasPower((double) getCost() * types.size()) ? 1 : 2;
    }

    public long getPowerUsagePerTick() {
        if (!(level instanceof ServerLevel serverLevel)) {
            return 0;
        }
        var types = collectTypes(serverLevel);
        return types.isEmpty() ? 0 : Math.max(1, (long) getCost() * types.size() / getInterval());
    }

    @Override
    protected void serverTick(ServerLevel level, int ticksSinceLastCall) {
        tickCounter = Math.min(MAX_FILLS * BASE_COOLDOWN, tickCounter + ticksSinceLastCall);
        var interval = getInterval();
        var now = level.getGameTime();
        // Tick accelerators do not make the machine work more often than once per interval. The extra intervals are
        // paid
        // out as a multiplier of the next cycle instead.
        if (tickCounter < interval || lastWork != 0 && now - lastWork < interval) {
            return;
        }
        var fills = Math.min(MAX_FILLS, tickCounter / interval);
        tickCounter = 0;
        lastWork = now;

        var types = collectTypes(level);
        if (types.isEmpty()) {
            return;
        }
        var grid = activeGrid();
        if (grid == null && getOutputSides().isEmpty()) {
            return;
        }
        if (!consumePower((double) getCost() * types.size())) {
            updateOnlineState();
            return;
        }

        controller = null;
        if (grid != null && isExportToNetwork()) {
            for (var candidate : grid.getMachines(SpawnerControllerBlockEntity.class)) {
                if (candidate.isActiveController()) {
                    controller = candidate;
                    break;
                }
            }
        }

        var multiplier = getLootingMultiplier() * fills;
        var probability = getUpgrades().isInstalled(SpawnerModule.PROBABILITY_CARD.get());
        // Simulate a player killing the mobs with the weapon, so that kill conditions and its enchantments apply
        var weapon = weaponSlot.getStackInSlot(0);
        var killer = weapon.isEmpty() ? null : Platform.getFakePlayer(level, null);
        if (killer != null) {
            killer.setItemInHand(InteractionHand.MAIN_HAND, weapon.copy());
        }
        try {
            for (var type : types) {
                processType(level, type, killer, probability, multiplier);
            }
            if (!weapon.isEmpty()) {
                LoaderHooks.addSpawnerWeaponDrops(level, weapon, stack -> {
                    var key = AEItemKey.of(stack);
                    if (key != null) {
                        produce(key, (long) stack.getCount() * fills);
                    }
                });
            }
        } finally {
            if (killer != null) {
                // Others use the same fake player
                killer.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
            }
        }

        controller = null;
        updateOnlineState();
        saveChanges();
    }

    /** Products going into the network pass through the active controller, if there is one. */
    private void produce(AEItemKey key, long amount) {
        if (controller != null) {
            controller.handleProduct(key, amount);
        } else {
            output(key, amount);
        }
    }

    private LootParams buildLootParams(ServerLevel level, Entity entity, @Nullable Player killer) {
        var builder = new LootParams.Builder(level)
                .withParameter(LootContextParams.ORIGIN, worldPosition.getCenter())
                .withParameter(LootContextParams.THIS_ENTITY, entity);
        if (killer == null) {
            builder.withParameter(LootContextParams.DAMAGE_SOURCE, level.damageSources().generic());
        } else {
            builder.withParameter(LootContextParams.DAMAGE_SOURCE, level.damageSources().playerAttack(killer))
                    .withParameter(LootContextParams.LAST_DAMAGE_PLAYER, killer)
                    .withParameter(LootContextParams.ATTACKING_ENTITY, killer)
                    .withParameter(LootContextParams.DIRECT_ATTACKING_ENTITY, killer);
        }
        return builder.create(LootContextParamSets.ENTITY);
    }

    private void processType(ServerLevel level, EntityType<?> type, @Nullable Player killer, boolean probability,
            long multiplier) {
        produceSpecialDrops(type, multiplier);

        var table = level.getServer().reloadableRegistries().getLootTable(type.getDefaultLootTable());
        if (table == LootTable.EMPTY) {
            return;
        }
        var entity = type.create(level);
        if (entity == null) {
            return;
        }
        if (entity instanceof MagmaCube cube) {
            // The smallest ones drop nothing
            cube.setSize(2, true);
        }
        var params = buildLootParams(level, entity, killer);

        if (!probability) {
            for (var drop : table.getRandomItems(params)) {
                var key = AEItemKey.of(drop);
                if (key != null) {
                    produce(key, Math.max(1, drop.getCount() * multiplier));
                }
            }
            return;
        }

        // Probability card: everything the loot table can drop, plus drops learned from normal rolls
        var expanded = LootExpander.expand(level, table, params);
        expanded.forEach((key, count) -> {
            if (!LoaderHooks.isSpawnerWeaponDrop(key.getItem())) {
                produce(key, count * multiplier);
            }
        });

        var learned = LearnedDrops.get(level);
        var typeId = BuiltInRegistries.ENTITY_TYPE.getKey(type);
        learned.of(typeId).forEach((item, count) -> produce(AEItemKey.of(item), count * multiplier));
        for (var drop : table.getRandomItems(params)) {
            if (!drop.isEmpty() && !LoaderHooks.isSpawnerWeaponDrop(drop.getItem())
                    && expanded.keySet().stream().noneMatch(key -> key.getItem() == drop.getItem())) {
                learned.learn(typeId, drop.getItem(), drop.getCount());
            }
        }
    }

    /** Drops that mobs do not have in their loot tables. */
    private void produceSpecialDrops(EntityType<?> type, long multiplier) {
        if (type == EntityType.SHEEP) {
            produce(AEItemKey.of(Items.WHITE_WOOL), 2 * multiplier);
        } else if (type == EntityType.WARDEN) {
            produce(AEItemKey.of(Items.ECHO_SHARD), multiplier);
        } else if (type == EntityType.ENDER_DRAGON) {
            produce(AEItemKey.of(Items.DRAGON_EGG), multiplier);
            produceById("draconicevolution:dragon_heart", multiplier);
            produceById("draconicevolution:draconium_dust", 64 * multiplier);
        } else if (type == EntityType.WITHER) {
            produce(AEItemKey.of(Items.NETHER_STAR), multiplier);
        }

        var id = BuiltInRegistries.ENTITY_TYPE.getKey(type).toString();
        if (id.equals("draconicevolution:draconic_guardian")) {
            produceById("draconicevolution:awakened_draconium_block", multiplier);
            produceById("draconicevolution:chaos_shard", multiplier);
            produceById("draconicevolution:dragon_heart", multiplier);
        } else if (id.equals("allthemodium:piglich")) {
            produceById("allthemodium:piglich_heart", multiplier);
        }
    }

    /** Does nothing if the item's mod is missing. */
    private void produceById(String itemId, long amount) {
        BuiltInRegistries.ITEM.getOptional(ResourceLocation.parse(itemId))
                .ifPresent(item -> produce(AEItemKey.of(item), amount));
    }
}
