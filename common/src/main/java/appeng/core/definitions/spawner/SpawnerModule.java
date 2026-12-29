/*
 * Ported from ME Spawner (https://github.com/CreativeEVW/ME-Spawner) by CreativeEVW.
 * MIT License, see META-INF/licenses/MESpawner.txt.
 */

package appeng.core.definitions.spawner;

import static appeng.block.AEBaseBlock.metalProps;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import appeng.api.upgrades.Upgrades;
import appeng.block.spawner.SpawnerMachineBlock;
import appeng.blockentity.spawner.ExperienceLiquefierBlockEntity;
import appeng.blockentity.spawner.MESpawnerBlockEntity;
import appeng.blockentity.spawner.SpawnerControllerBlockEntity;
import appeng.blockentity.spawner.SpawnerMachineBlockEntity;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.DeferredBlockEntityType;
import appeng.core.definitions.ItemDefinition;
import appeng.core.localization.SpawnerText;
import appeng.items.spawner.ExperienceCrystalBlockItem;
import appeng.items.spawner.ExperienceCrystalItem;
import appeng.items.spawner.MonsterDiskItem;
import appeng.menu.spawner.ExperienceLiquefierMenu;
import appeng.menu.spawner.MESpawnerMenu;
import appeng.menu.spawner.SpawnerControllerMenu;

/**
 * The ME Spawner, the Spawner Controller, the Experience Liquefier and their items. They only need AE2, so they are
 * always registered.
 */
public final class SpawnerModule {
    public static final Supplier<LiquidBlock> EXPERIENCE_FLUID_BLOCK = AEBlocks.DR.register("experience_fluid_block",
            () -> new LiquidBlock(ExperienceFluids.FLOWING.get(), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WATER)
                    .replaceable()
                    .noCollission()
                    .strength(100f)
                    .noLootTable()
                    .liquid()
                    .pushReaction(PushReaction.DESTROY)) {
            });

    public static final BlockDefinition<SpawnerMachineBlock<MESpawnerBlockEntity>> ME_SPAWNER = machine(
            "ME Spawner", "me_spawner", () -> new SpawnerMachineBlock<>(metalProps(), () -> MESpawnerMenu.TYPE));
    public static final BlockDefinition<SpawnerMachineBlock<SpawnerControllerBlockEntity>> SPAWNER_CONTROLLER = machine(
            "Spawner Controller", "spawner_controller",
            () -> new SpawnerMachineBlock<>(metalProps(), () -> SpawnerControllerMenu.TYPE));
    public static final BlockDefinition<SpawnerMachineBlock<ExperienceLiquefierBlockEntity>> EXPERIENCE_LIQUEFIER = machine(
            "Experience Liquefier", "experience_liquefier",
            () -> new SpawnerMachineBlock<>(metalProps(), () -> ExperienceLiquefierMenu.TYPE));

    public static final ItemDefinition<ExperienceCrystalItem> EXPERIENCE_CRYSTAL = AEItems.item("Experience Crystal",
            AppEng.makeId("experience_crystal"), ExperienceCrystalItem::new);
    public static final ItemDefinition<ExperienceCrystalBlockItem> EXPERIENCE_CRYSTAL_BLOCK = AEItems.item(
            "Experience Crystal Block", AppEng.makeId("experience_crystal_block"), ExperienceCrystalBlockItem::new);

    public static final ItemDefinition<Item> EXPERIENCE_CONVERSION_CARD = card("Experience Conversion Card",
            "experience_conversion_card");
    public static final ItemDefinition<Item> EXPERIENCE_DIFFERENTIATION_CARD = card("Experience Differentiation Card",
            "experience_differentiation_card");
    public static final ItemDefinition<Item> PROBABILITY_CARD = card("Probability Card", "probability_card");
    public static final ItemDefinition<Item> LOOTING_CARD = card("Looting Card", "looting_card");
    public static final ItemDefinition<Item> COMPRESSED_LOOTING_CARD = card("Compressed Looting Card",
            "compressed_looting_card");
    public static final ItemDefinition<Item> ULTIMATE_LOOTING_CARD = card("Ultimate Looting Card",
            "ultimate_looting_card");

    /** Spawner cells and monster disks, both from 1k to 256k. */
    public static final List<ItemDefinition<Item>> SPAWNER_CELLS = new ArrayList<>();
    public static final List<ItemDefinition<MonsterDiskItem>> MONSTER_DISKS = new ArrayList<>();
    public static final List<String> SIZES = List.of("1k", "4k", "16k", "64k", "256k");

    static {
        for (var size : SIZES) {
            var multiplier = Integer.parseInt(size.substring(0, size.length() - 1));
            SPAWNER_CELLS.add(AEItems.item(multiplier + "x Spawner Cell", AppEng.makeId("spawner_cell_" + size),
                    p -> new Item(p.stacksTo(1))));
        }
        for (var size : SIZES) {
            var capacity = Integer.parseInt(size.substring(0, size.length() - 1));
            MONSTER_DISKS.add(AEItems.item(capacity + "x Monster Disk", AppEng.makeId("monster_disk_" + size),
                    p -> new MonsterDiskItem(p.stacksTo(1), capacity)));
        }
    }

    public static final DeferredBlockEntityType<MESpawnerBlockEntity> ME_SPAWNER_ENTITY = AEBlockEntities
            .create("me_spawner", MESpawnerBlockEntity.class, MESpawnerBlockEntity::new, ME_SPAWNER);
    public static final DeferredBlockEntityType<SpawnerControllerBlockEntity> SPAWNER_CONTROLLER_ENTITY = AEBlockEntities
            .create("spawner_controller", SpawnerControllerBlockEntity.class, SpawnerControllerBlockEntity::new,
                    SPAWNER_CONTROLLER);
    public static final DeferredBlockEntityType<ExperienceLiquefierBlockEntity> EXPERIENCE_LIQUEFIER_ENTITY = AEBlockEntities
            .create("experience_liquefier", ExperienceLiquefierBlockEntity.class, ExperienceLiquefierBlockEntity::new,
                    EXPERIENCE_LIQUEFIER);

    private SpawnerModule() {
    }

    private static <T extends SpawnerMachineBlockEntity> BlockDefinition<SpawnerMachineBlock<T>> machine(String name,
            String id, Supplier<SpawnerMachineBlock<T>> factory) {
        return AEBlocks.block(name, AppEng.makeId(id), factory);
    }

    private static ItemDefinition<Item> card(String name, String id) {
        return AEItems.item(name, AppEng.makeId(id), Upgrades::createUpgradeCardItem);
    }

    /**
     * Forces the registration.
     */
    public static void init() {
    }

    public static void initUpgrades() {
        var group = SpawnerText.UpgradeGroupLooting.getTranslationKey();
        for (var host : List.of(ME_SPAWNER, SPAWNER_CONTROLLER)) {
            Upgrades.add(LOOTING_CARD, host, 3, group);
            Upgrades.add(COMPRESSED_LOOTING_CARD, host, 3, group);
            Upgrades.add(ULTIMATE_LOOTING_CARD, host, 3, group);
        }
        Upgrades.add(PROBABILITY_CARD, ME_SPAWNER, 1);
        Upgrades.add(AEItems.SPEED_CARD, ME_SPAWNER, 4);

        Upgrades.add(AEItems.INVERTER_CARD, SPAWNER_CONTROLLER, 1);
        Upgrades.add(AEItems.CAPACITY_CARD, SPAWNER_CONTROLLER, 1);
        Upgrades.add(EXPERIENCE_CONVERSION_CARD, SPAWNER_CONTROLLER, 1);

        Upgrades.add(AEItems.SPEED_CARD, EXPERIENCE_LIQUEFIER, 4);
        Upgrades.add(EXPERIENCE_DIFFERENTIATION_CARD, EXPERIENCE_LIQUEFIER, 1);
    }
}
