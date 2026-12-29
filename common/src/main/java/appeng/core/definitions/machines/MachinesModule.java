/*
 * Based on Applied More Machines (https://github.com/XinXi1337/Applied_More_Machines) by XinXi.
 * MIT License, see META-INF/licenses/AppliedMoreMachines.txt.
 */
package appeng.core.definitions.machines;

import java.util.List;
import java.util.function.Supplier;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.Shapes;

import appeng.api.upgrades.Upgrades;
import appeng.block.AEBaseBlock;
import appeng.block.machines.MachineBlock;
import appeng.blockentity.machines.BrewingMachineBlockEntity;
import appeng.blockentity.machines.ContainerProtectionBlockEntity;
import appeng.blockentity.machines.EnchantingMachineBlockEntity;
import appeng.blockentity.machines.FishingMachineBlockEntity;
import appeng.core.AppEng;
import appeng.core.MachinesConfig;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.DeferredBlockEntityType;
import appeng.menu.machines.BrewingMachineMenu;
import appeng.menu.machines.ContainerProtectionMenu;
import appeng.menu.machines.EnchantingMachineMenu;
import appeng.menu.machines.FishingMachineMenu;

/**
 * The optional extra machines. Loading this class registers them, so nothing may touch it unless
 * {@link MachinesConfig#enabled()}.
 */
public final class MachinesModule {
    public static final BlockDefinition<MachineBlock<EnchantingMachineBlockEntity>> ENCHANTING_TABLE = block(
            "AE Enchanting Table", "ae_enchanting_table",
            () -> new MachineBlock<>(AEBaseBlock.metalProps().noOcclusion(), Shapes.box(0, 0, 0, 1, 0.75, 1),
                    () -> EnchantingMachineMenu.TYPE));
    public static final BlockDefinition<MachineBlock<FishingMachineBlockEntity>> FISHING_MACHINE = block(
            "AE Fishing Machine", "ae_fish",
            () -> new MachineBlock<>(AEBaseBlock.metalProps(), Shapes.block(), () -> FishingMachineMenu.TYPE));
    public static final BlockDefinition<MachineBlock<BrewingMachineBlockEntity>> BREWING_MACHINE = block(
            "AE Brewing Machine", "ae_brewing",
            () -> new MachineBlock<>(AEBaseBlock.metalProps(), Shapes.block(), () -> BrewingMachineMenu.TYPE));
    public static final BlockDefinition<MachineBlock<ContainerProtectionBlockEntity>> CONTAINER_PROTECTION = block(
            "AE Container Protection", "ae_container_protection",
            () -> new MachineBlock<>(AEBaseBlock.metalProps(), Shapes.block(), () -> ContainerProtectionMenu.TYPE));

    public static final List<BlockDefinition<?>> BLOCKS = List.of(ENCHANTING_TABLE, FISHING_MACHINE, BREWING_MACHINE,
            CONTAINER_PROTECTION);

    public static final DeferredBlockEntityType<EnchantingMachineBlockEntity> ENCHANTING_TABLE_ENTITY = AEBlockEntities
            .create("ae_enchanting_table", EnchantingMachineBlockEntity.class, EnchantingMachineBlockEntity::new,
                    ENCHANTING_TABLE);
    public static final DeferredBlockEntityType<FishingMachineBlockEntity> FISHING_MACHINE_ENTITY = AEBlockEntities
            .create("ae_fish", FishingMachineBlockEntity.class, FishingMachineBlockEntity::new, FISHING_MACHINE);
    public static final DeferredBlockEntityType<BrewingMachineBlockEntity> BREWING_MACHINE_ENTITY = AEBlockEntities
            .create("ae_brewing", BrewingMachineBlockEntity.class, BrewingMachineBlockEntity::new, BREWING_MACHINE);
    public static final DeferredBlockEntityType<ContainerProtectionBlockEntity> CONTAINER_PROTECTION_ENTITY = AEBlockEntities
            .create("ae_container_protection", ContainerProtectionBlockEntity.class,
                    ContainerProtectionBlockEntity::new, CONTAINER_PROTECTION);

    private MachinesModule() {
    }

    private static <T extends Block> BlockDefinition<T> block(String name, String id, Supplier<T> factory) {
        return AEBlocks.block(name, AppEng.makeId(id), factory);
    }

    /**
     * Forces the registration.
     */
    public static void init() {
    }

    public static void initUpgrades() {
        for (var block : List.of(FISHING_MACHINE, BREWING_MACHINE)) {
            Upgrades.add(AEItems.SPEED_CARD, block, 4);
        }
    }
}
