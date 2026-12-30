package appeng.server.testplots;

import java.util.ArrayList;
import java.util.List;

import com.mojang.brigadier.exceptions.CommandSyntaxException;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.TagParser;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

import appeng.api.config.Actionable;
import appeng.api.config.Settings;
import appeng.api.config.YesNo;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.ids.AEComponents;
import appeng.api.inventories.ISegmentedInventory;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.crafting.ICraftingCPU;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.StorageCells;
import appeng.blockentity.AEBaseBlockEntity;
import appeng.blockentity.crafting.CraftingBlockEntity;
import appeng.blockentity.crafting.MolecularAssemblerBlockEntity;
import appeng.blockentity.crafting.PatternProviderBlockEntity;
import appeng.blockentity.misc.AdvancedInscriberBlockEntity;
import appeng.blockentity.misc.CrystalGrowthChamberBlockEntity;
import appeng.blockentity.misc.InscriberHost;
import appeng.blockentity.misc.InterfaceBlockEntity;
import appeng.blockentity.networking.CableBusBlockEntity;
import appeng.blockentity.networking.EnergyCellBlockEntity;
import appeng.blockentity.tiers.TieredAssemblerBlockEntity;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.tiers.CraftingTier;
import appeng.core.definitions.tiers.ExtraTiers;
import appeng.items.contents.PortableCellWorkbenchMenuHost;
import appeng.items.storage.BasicStorageCell;
import appeng.items.storage.BulkCellItem;
import appeng.items.tools.PortableCellWorkbenchItem;
import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.me.cells.bulk.BulkCellInventory;
import appeng.menu.locator.MenuLocators;
import appeng.parts.storage.CellDockPart;
import appeng.parts.tiers.TieredInterfacePart;
import appeng.parts.tiers.TieredProviderPart;
import appeng.server.subcommands.TypelessCellCommand;
import appeng.server.testworld.PlotBuilder;
import appeng.server.testworld.PlotTestHelper;
import appeng.server.testworld.TestCraftingJob;
import appeng.util.SettingsFrom;

/**
 * The bigger machines from MEGA Cells.
 */
@TestPlotClass
public final class MegaTestPlots {
    private MegaTestPlots() {
    }

    /**
     * The last slots of the interface have to be stocked too, and the settings have to fit into the cable part.
     */
    @TestPlot("tiered_interface")
    public static void tieredInterface(PlotBuilder plot) {
        var block = new BlockPos(1, 0, 0);
        plot.cable(BlockPos.ZERO).part(Direction.WEST, ExtraTiers.INTERFACE_PARTS.get(CraftingTier.INTERSTELLAR));
        plot.creativeEnergyCell("0 -1 0");
        plot.block(block, ExtraTiers.INTERFACES.get(CraftingTier.INTERSTELLAR));
        plot.blockEntity("0 1 0", AEBlocks.DRIVE, drive -> drive.getInternalInventory().addItems(
                AEItems.ITEM_CELL_1K.stack()));

        plot.test(helper -> helper.startSequence()
                .thenExecuteAfter(20, () -> {
                    var grid = helper.getGrid(BlockPos.ZERO);
                    var stick = AEItemKey.of(Items.STICK);
                    helper.check(grid.getStorageService().getInventory().insert(stick, 64, Actionable.MODULATE,
                            IActionSource.empty()) == 64, "sticks didn't fit");

                    var from = (InterfaceBlockEntity) helper.getBlockEntity(block);
                    helper.check(from.getConfig().size() == 144, "wrong number of slots", block);
                    from.getConfig().setStack(143, new GenericStack(stick, 5));

                    var to = helper.getPart(BlockPos.ZERO, Direction.WEST, TieredInterfacePart.class);
                    var settings = DataComponentMap.builder();
                    from.exportSettings(SettingsFrom.MEMORY_CARD, settings, null);
                    to.importSettings(SettingsFrom.MEMORY_CARD, settings.build(),
                            helper.makeMockPlayer(GameType.SURVIVAL));
                    helper.check(to.getUpgrades().size() == 1 && from.getUpgrades().size() == 1, "no upgrade slot");
                })
                .thenWaitUntil(() -> {
                    var stick = AEItemKey.of(Items.STICK);
                    var from = (InterfaceBlockEntity) helper.getBlockEntity(block);
                    var to = helper.getPart(BlockPos.ZERO, Direction.WEST, TieredInterfacePart.class);
                    helper.check(from.getStorage().getAmount(143) == 5, "block not stocked", block);
                    helper.check(stick.equals(to.getStorage().getKey(143)) && to.getStorage().getAmount(143) == 5,
                            "part not stocked", BlockPos.ZERO);
                })
                .thenSucceed());
    }

    @TestPlot("tiered_crafting_accelerators")
    public static void tieredCraftingAccelerators(PlotBuilder plot) {
        plot.creativeEnergyCell("0 -1 0");
        plot.block("0 0 0", AEBlocks.CRAFTING_STORAGE_1K);
        plot.block("1 0 0", AEBlocks.CRAFTING_ACCELERATOR);
        for (var tier : CraftingTier.values()) {
            plot.block(new BlockPos(tier.ordinal() % 2, 0, 1 + tier.ordinal() / 2),
                    AEBlocks.TIERED_CRAFTING_ACCELERATORS.get(tier));
        }

        plot.test(helper -> helper.succeedWhen(() -> {
            var unit = (CraftingBlockEntity) helper.getBlockEntity(BlockPos.ZERO);
            helper.check(unit.getCluster() != null, "not formed");
            helper.check(unit.getCluster().getCoProcessors() == 321,
                    "wrong co-processors: " + unit.getCluster().getCoProcessors());
        }));
    }

    /**
     * The superdense cell holds eight times a dense cell, and the greater card adds eight times what a card does.
     */
    @TestPlot("mega_energy")
    public static void megaEnergy(PlotBuilder plot) {
        plot.block("0 0 0", AEBlocks.MEGA_ENERGY_CELL);

        plot.test(helper -> {
            var cell = (EnergyCellBlockEntity) helper.getBlockEntity(BlockPos.ZERO);
            helper.check(cell.getAEMaxPower() == 12_800_000, "wrong capacity: " + cell.getAEMaxPower());

            var terminal = AEItems.WIRELESS_TERMINAL.stack();
            WirelessTerminalItem item = AEItems.WIRELESS_TERMINAL.get();
            var base = item.getAEMaxPower(terminal);
            item.getUpgrades(terminal).addItems(AEItems.GREATER_ENERGY_CARD.stack());
            helper.check(item.getAEMaxPower(terminal) == base * 9,
                    "wrong terminal capacity: " + item.getAEMaxPower(terminal) + " from " + base);
            helper.succeed();
        });
    }

    /**
     * They finish as many operations at once as the inputs are enough for.
     */
    @TestPlot("parallel_inscribers")
    public static void parallelInscribers(PlotBuilder plot) {
        var blocks = List.of(AEBlocks.INSCRIBER_X8, AEBlocks.INSCRIBER_X64, AEBlocks.ADVANCED_INSCRIBER_X8,
                AEBlocks.ADVANCED_INSCRIBER_X64);
        plot.creativeEnergyCell("[0,3] -1 0");
        for (var i = 0; i < blocks.size(); i++) {
            plot.block(new BlockPos(i, 0, 0), blocks.get(i));
        }

        plot.test(helper -> {
            var expected = new int[] { 8, 64, 8, 64 };
            var amounts = new int[] { 20, 64, 20, 64 };
            var first = new int[expected.length];
            helper.startSequence()
                    .thenExecuteAfter(5, () -> {
                        for (var i = 0; i < expected.length; i++) {
                            var inv = getInscriber(helper, i).getInternalInventory();
                            inv.setItemDirect(0, AEItems.LOGIC_PROCESSOR_PRINT.stack(amounts[i]));
                            inv.setItemDirect(1, AEItems.SILICON_PRINT.stack(amounts[i]));
                            inv.setItemDirect(2, new ItemStack(Items.REDSTONE, Math.min(64, amounts[i] + 4)));
                        }
                    })
                    .thenWaitUntil(() -> {
                        for (var i = 0; i < expected.length; i++) {
                            if (first[i] == 0) {
                                first[i] = getInscriber(helper, i).getInternalInventory().getStackInSlot(3).getCount();
                            }
                        }
                        // The last batches are smaller, and nothing is lost
                        for (var i = 0; i < expected.length; i++) {
                            var inv = getInscriber(helper, i).getInternalInventory();
                            helper.check(
                                    inv.getStackInSlot(3).getCount() == amounts[i] && inv.getStackInSlot(0).isEmpty()
                                            && inv.getStackInSlot(1).isEmpty()
                                            && inv.getStackInSlot(2).getCount() == Math.min(64, amounts[i] + 4)
                                                    - amounts[i],
                                    "inscriber " + i + " made " + inv.getStackInSlot(3));
                            helper.check(first[i] == expected[i], "first batch of " + i + " made " + first[i]);
                        }
                    })
                    .thenSucceed();
        }).maxTicks(400);
    }

    private static InscriberHost getInscriber(PlotTestHelper helper, int x) {
        return (InscriberHost) helper.getBlockEntity(new BlockPos(x, 0, 0));
    }

    /**
     * The presses are unlocked in a normal inscriber and locked in an advanced one, until someone changes it.
     */
    @TestPlot("inscriber_press_locks")
    public static void inscriberPressLocks(PlotBuilder plot) {
        plot.block("0 0 0", AEBlocks.INSCRIBER);
        plot.block("1 0 0", AEBlocks.ADVANCED_INSCRIBER);
        plot.test(helper -> {
            for (var x = 0; x < 2; x++) {
                var pos = new BlockPos(x, 0, 0);
                var advanced = x == 1;
                var inscriber = getInscriber(helper, x);
                inscriber.getInternalInventory().setItemDirect(0, AEItems.SILICON_PRESS.stack());
                inscriber.getInternalInventory().setItemDirect(1, AEItems.SILICON_PRESS.stack());
                var top = ((AEBaseBlockEntity) inscriber).getTop();

                helper.check(!canTakePress(helper, pos, Direction.UP) || advanced && !inscriber.isTopLocked(),
                        "press can be taken without separate sides");
                inscriber.getConfigManager().putSetting(Settings.INSCRIBER_SEPARATE_SIDES, YesNo.YES);
                helper.check(canTakePress(helper, pos, top) != advanced, "wrong default for the top");
                helper.check(canTakePress(helper, pos, top.getOpposite()) != advanced, "wrong default for the bottom");

                inscriber.setTopLocked(!advanced);
                helper.check(canTakePress(helper, pos, top) == advanced, "top lock does nothing");
                helper.check(canTakePress(helper, pos, top.getOpposite()) != advanced, "top lock changed the bottom");
                inscriber.setBottomLocked(!advanced);
                helper.check(canTakePress(helper, pos, top.getOpposite()) == advanced, "bottom lock does nothing");

                // It is saved
                var registries = helper.getLevel().registryAccess();
                var saved = helper.getBlockEntity(pos).saveWithFullMetadata(registries);
                var loaded = (InscriberHost) BlockEntity.loadStatic(pos, inscriber.asBlockEntity().getBlockState(),
                        saved, registries);
                helper.check(loaded.isTopLocked() != advanced && loaded.isBottomLocked() != advanced,
                        "locks were not saved");
            }
            helper.succeed();
        });
    }

    private static boolean canTakePress(PlotTestHelper helper, BlockPos pos, Direction side) {
        var target = InternalInventory.wrapExternal(helper.getLevel(), helper.absolutePos(pos), side);
        return target != null && !target.simulateRemove(1, ItemStack.EMPTY, null).isEmpty();
    }

    /**
     * A MEGA Advanced Inscriber of an older version becomes an Advanced Inscriber x8, and what its other three jobs
     * held isn't lost.
     */
    @TestPlot("mega_advanced_inscriber_conversion")
    public static void megaAdvancedInscriberConversion(PlotBuilder plot) {
        plot.test(helper -> {
            var registries = helper.getLevel().registryAccess();

            var stateTag = new CompoundTag();
            stateTag.putString("Name", "ae2:mega_advanced_inscriber");
            // As in a chunk
            var state = BlockState.CODEC.parse(NbtOps.INSTANCE, stateTag).getOrThrow();
            helper.check(state.is(AEBlocks.ADVANCED_INSCRIBER_X8.block()), "block became " + state);

            var itemTag = new CompoundTag();
            itemTag.putString("id", "ae2:mega_advanced_inscriber");
            itemTag.putInt("count", 3);
            var item = ItemStack.parseOptional(registries, itemTag);
            helper.check(AEBlocks.ADVANCED_INSCRIBER_X8.is(item) && item.getCount() == 3, "item became " + item);

            var inv = new CompoundTag();
            for (var slot = 0; slot < 16; slot++) {
                var stack = slot == 0 || slot == 4 ? AEItems.SILICON_PRESS.stack()
                        : slot == 15 ? AEItems.SILICON_PRINT.stack(40) : ItemStack.EMPTY;
                inv.put("item" + slot, stack.saveOptional(registries));
            }
            var tag = new CompoundTag();
            tag.putString("id", "ae2:mega_advanced_inscriber");
            tag.put("inv", inv);
            var loaded = BlockEntity.loadStatic(BlockPos.ZERO, state, tag, registries);
            helper.check(loaded instanceof AdvancedInscriberBlockEntity, "block entity became " + loaded);
            // Once more, in the new format
            loaded = BlockEntity.loadStatic(BlockPos.ZERO, state, loaded.saveWithFullMetadata(registries), registries);
            var inscriber = (AdvancedInscriberBlockEntity) loaded;
            helper.check(AEItems.SILICON_PRESS.is(inscriber.getInternalInventory().getStackInSlot(0)), "press lost");

            var drops = new ArrayList<ItemStack>();
            inscriber.addAdditionalDrops(helper.getLevel(), BlockPos.ZERO, drops);
            helper.check(drops.stream().filter(AEItems.SILICON_PRESS::is).count() == 2, "dropped " + drops);
            helper.check(drops.stream().filter(AEItems.SILICON_PRINT::is).mapToInt(ItemStack::getCount).sum() == 40,
                    "dropped " + drops);
            helper.succeed();
        });
    }

    private static <T extends BlockEntity> T loadMega(PlotTestHelper helper, String name, CompoundTag tag,
            Class<T> type) {
        return loadMega(helper, name, tag, type, "mega_" + name);
    }

    private static <T extends BlockEntity> T loadMega(PlotTestHelper helper, String name, CompoundTag tag,
            Class<T> type, String entity) {
        var stateTag = new CompoundTag();
        stateTag.putString("Name", "ae2:mega_" + name);
        var state = BlockState.CODEC.parse(NbtOps.INSTANCE, stateTag).getOrThrow();
        helper.check(BuiltInRegistries.BLOCK.getKey(state.getBlock()).getPath().equals("dense_" + name),
                name + " became " + state);
        var itemTag = new CompoundTag();
        itemTag.putString("id", "ae2:mega_" + name);
        itemTag.putInt("count", 1);
        var item = ItemStack.parseOptional(helper.getLevel().registryAccess(), itemTag);
        helper.check(item.is(state.getBlock().asItem()), name + " item became " + item);

        tag.putString("id", "ae2:" + entity);
        var loaded = BlockEntity.loadStatic(BlockPos.ZERO, state, tag, helper.getLevel().registryAccess());
        helper.check(type.isInstance(loaded), name + " block entity became " + loaded);
        return type.cast(loaded);
    }

    /**
     * The MEGA blocks and parts of 20.2.0 become Dense ones with what they held.
     */
    @TestPlot("mega_conversion")
    public static void megaConversion(PlotBuilder plot) {
        plot.block("0 0 0", AEBlocks.INTERFACE);
        plot.block("1 0 0", AEBlocks.PATTERN_PROVIDER);
        plot.blockEntity("2 0 0", AEBlocks.CRYSTAL_GROWTH_CHAMBER, chamber -> chamber.getRow(2)
                .setItemDirect(CrystalGrowthChamberBlockEntity.OUTPUT_SLOT, AEItems.CERTUS_QUARTZ_CRYSTAL.stack(9)));
        plot.cable("0 0 1").part(Direction.WEST, ExtraTiers.INTERFACE_PARTS.get(CraftingTier.DENSE),
                part -> part.getStorage().setStack(17, new GenericStack(AEItemKey.of(Items.DIAMOND), 7)))
                .part(Direction.EAST, ExtraTiers.PROVIDER_PARTS.get(CraftingTier.DENSE));

        plot.test(helper -> {
            var registries = helper.getLevel().registryAccess();
            var diamonds = new GenericStack(AEItemKey.of(Items.DIAMOND), 7);

            var oldInterface = (InterfaceBlockEntity) helper.getBlockEntity(BlockPos.ZERO);
            oldInterface.getStorage().setStack(8, diamonds);
            var iface = loadMega(helper, "interface", oldInterface.saveWithFullMetadata(registries),
                    InterfaceBlockEntity.class);
            helper.check(iface.getConfig().size() == 36 && diamonds.equals(iface.getStorage().getStack(8)),
                    "interface lost its content");

            var pattern = PatternDetailsHelper.encodeProcessingPattern(List.of(diamonds), List.of(diamonds));
            var oldProvider = (PatternProviderBlockEntity) helper.getBlockEntity(new BlockPos(1, 0, 0));
            oldProvider.getLogic().getPatternInv().setItemDirect(8, pattern);
            var provider = loadMega(helper, "pattern_provider", oldProvider.saveWithFullMetadata(registries),
                    PatternProviderBlockEntity.class);
            helper.check(ItemStack.matches(pattern, provider.getLogic().getPatternInv().getStackInSlot(8)),
                    "provider lost its pattern");

            var chamber = loadMega(helper, "crystal_growth_chamber",
                    helper.getBlockEntity(new BlockPos(2, 0, 0)).saveWithFullMetadata(registries),
                    CrystalGrowthChamberBlockEntity.class);
            helper.check(chamber.getRowCount() == 6 && chamber.getRow(2)
                    .getStackInSlot(CrystalGrowthChamberBlockEntity.OUTPUT_SLOT).getCount() == 9, "crystals lost");

            loadMega(helper, "crafting_accelerator", new CompoundTag(), CraftingBlockEntity.class, "crafting_unit");

            // One job without its result yet, one that waits to give it
            var inv = new CompoundTag();
            inv.put("item0", new ItemStack(Items.OAK_PLANKS).save(registries));
            inv.put("item3", new ItemStack(Items.OAK_PLANKS).save(registries));
            inv.put("item19", new ItemStack(Items.STICK, 4).save(registries));
            var assemblerTag = new CompoundTag();
            assemblerTag.put("inv", inv);
            for (var i = 0; i < 4; i++) {
                var thread = new CompoundTag();
                if (i == 0) {
                    thread.put("plan", pattern.save(registries));
                }
                thread.putInt("pushDirection", Direction.EAST.ordinal());
                assemblerTag.put("thread" + i, thread);
            }
            var assembler = loadMega(helper, "molecular_assembler", assemblerTag, TieredAssemblerBlockEntity.class);
            helper.check(assembler.busyJobs() == 2, "jobs: " + assembler.busyJobs());
            var drops = new ArrayList<ItemStack>();
            assembler.addAdditionalDrops(helper.getLevel(), BlockPos.ZERO, drops);
            helper.check(drops.stream().filter(s -> s.is(Items.OAK_PLANKS)).count() == 2
                    && drops.stream().filter(s -> s.is(Items.STICK)).mapToInt(ItemStack::getCount).sum() == 4,
                    "assembler dropped " + drops);

            // The parts are saved with the id of their item
            var cablePos = new BlockPos(0, 0, 1);
            var bus = helper.getBlockEntity(cablePos);
            var saved = bus.saveWithFullMetadata(registries).toString();
            helper.check(saved.contains("cable_dense_interface") && saved.contains("cable_dense_pattern_provider"),
                    "parts not found in " + saved);
            try {
                var loaded = (CableBusBlockEntity) BlockEntity.loadStatic(cablePos, bus.getBlockState(),
                        TagParser.parseTag(saved.replace("cable_dense_", "cable_mega_")), registries);
                helper.check(loaded.getPart(Direction.WEST) instanceof TieredInterfacePart part
                        && diamonds.equals(part.getStorage().getStack(17)), "interface part lost");
                helper.check(loaded.getPart(Direction.EAST) instanceof TieredProviderPart, "provider part lost");
            } catch (CommandSyntaxException e) {
                throw new IllegalStateException(e);
            }
            helper.succeed();
        });
    }

    /**
     * Pressing uses up the circuits, and the job survives being saved.
     */
    @TestPlot("advanced_inscriber")
    public static void advancedInscriber(PlotBuilder plot) {
        plot.creativeEnergyCell("0 -1 0");
        plot.blockEntity("0 0 0", AEBlocks.ADVANCED_INSCRIBER, inscriber -> {
            var inv = inscriber.getInternalInventory();
            inv.setItemDirect(0, AEItems.LOGIC_PROCESSOR_PRINT.stack(2));
            inv.setItemDirect(1, AEItems.SILICON_PRINT.stack(2));
            inv.setItemDirect(2, new ItemStack(Items.REDSTONE, 2));
        });

        plot.test(helper -> helper.succeedWhen(() -> {
            var inscriber = (AdvancedInscriberBlockEntity) helper.getBlockEntity(BlockPos.ZERO);
            var inv = inscriber.getInternalInventory();
            helper.check(inv.getStackInSlot(0).isEmpty() && inv.getStackInSlot(1).isEmpty()
                    && inv.getStackInSlot(2).isEmpty(), "ingredients left");
            helper.check(AEItems.LOGIC_PROCESSOR.is(inv.getStackInSlot(3)) && inv.getStackInSlot(3).getCount() == 2,
                    "made " + inv.getStackInSlot(3));
        }));
    }

    /**
     * Crystals go into the network, a flawless block never wears, and a row that is only a base is renewed.
     */
    @TestPlot(value = "tiered_crystal_growth_chamber")
    public static void tieredCrystalGrowthChamber(PlotBuilder plot) {
        plot.creativeEnergyCell("0 -1 0");
        plot.blockEntity("0 0 0", ExtraTiers.GROWTH_CHAMBERS.get(CraftingTier.INTERSTELLAR), chamber -> {
            for (int i = 0; i < 3; i++) {
                chamber.getUpgrades().addItems(AEItems.SPEED_CARD.stack());
            }
            chamber.setExportToNetwork(true);
            var inv = chamber.getExposedInventoryForSide(Direction.NORTH);
            inv.addItems(new ItemStack(AEBlocks.FLAWLESS_BUDDING_QUARTZ, 6));
            inv.addItems(AEItems.CERTUS_QUARTZ_CRYSTAL_CHARGED.stack());
            chamber.getRow(23).setItemDirect(CrystalGrowthChamberBlockEntity.BASE_SLOT, AEBlocks.QUARTZ_BLOCK.stack());
        });
        plot.blockEntity("1 0 0", AEBlocks.DRIVE, drive -> drive.getInternalInventory().addItems(
                AEItems.ITEM_CELL_1K.stack()));

        plot.test(helper -> helper.succeedWhen(() -> {
            var chamber = (CrystalGrowthChamberBlockEntity) helper.getBlockEntity(BlockPos.ZERO);
            int flawless = 0;
            for (int i = 0; i < chamber.getRowCount(); i++) {
                flawless += chamber.getRow(i).getStackInSlot(0).getCount();
            }
            var crystals = helper.getGrid(BlockPos.ZERO).getStorageService().getInventory().getAvailableStacks()
                    .get(AEItemKey.of(AEItems.CERTUS_QUARTZ_CRYSTAL));
            helper.check(crystals >= 10, "only made " + crystals);
            helper.check(flawless == 6, "flawless blocks: " + flawless);
            helper.check(chamber.getRow(23).getStackInSlot(CrystalGrowthChamberBlockEntity.BASE_SLOT).isEmpty()
                    && chamber.getCatalystInventory().isEmpty(), "base not renewed");
        }));
    }

    /**
     * Upgraded machines keep their content, their settings and their cards.
     */
    @TestPlot("dense_upgrade")
    public static void denseUpgrade(PlotBuilder plot) {
        var block = new BlockPos(1, 0, 0);
        var assembler = new BlockPos(0, 0, 1);
        plot.creativeEnergyCell("0 -1 0");
        plot.cable(BlockPos.ZERO).part(Direction.WEST, AEParts.PATTERN_PROVIDER, provider -> provider.getLogic()
                .getPatternInv().addItems(PatternDetailsHelper.encodeProcessingPattern(
                        List.of(new GenericStack(AEItemKey.of(Items.OAK_PLANKS), 1)),
                        List.of(new GenericStack(AEItemKey.of(Items.BOWL), 1)))));
        plot.blockEntity(block, AEBlocks.INTERFACE, iface -> {
            iface.getStorage().setStack(8, new GenericStack(AEItemKey.of(Items.DIAMOND), 7));
            iface.getConfig().setStack(8, new GenericStack(AEItemKey.of(Items.DIAMOND), 7));
            iface.getUpgrades().addItems(AEItems.FUZZY_CARD.stack());
        });
        plot.blockEntity(assembler, AEBlocks.MOLECULAR_ASSEMBLER,
                machine -> machine.getInternalInventory().setItemDirect(9, new ItemStack(Items.STICK)));

        plot.test(helper -> helper.startSequence()
                .thenExecuteAfter(20, () -> {
                    var upgrades = AEItems.DENSE_UPGRADE.stack(3);
                    useOn(helper, upgrades, block, new Vec3(0.5, 1, 0.5));
                    useOn(helper, upgrades, BlockPos.ZERO, new Vec3(0.05, 0.5, 0.5));
                    helper.check(upgrades.getCount() == 1, "upgrades left: " + upgrades.getCount());

                    var iface = (InterfaceBlockEntity) helper.getBlockEntity(block);
                    var diamonds = new GenericStack(AEItemKey.of(Items.DIAMOND), 7);
                    helper.check(diamonds.equals(iface.getStorage().getStack(8)), "content lost", block);
                    helper.check(diamonds.equals(iface.getConfig().getStack(8)), "config lost", block);
                    helper.check(iface.getUpgrades().isInstalled(AEItems.FUZZY_CARD), "card lost", block);
                    helper.assertItemEntityNotPresent(Items.DIAMOND);

                    var machine = (MolecularAssemblerBlockEntity) helper.getBlockEntity(assembler);
                    machine.getInternalInventory().setItemDirect(9, new ItemStack(Items.STICK));
                    useOn(helper, upgrades, assembler, new Vec3(0.5, 1, 0.5));
                    helper.assertBlockPresent(AEBlocks.MOLECULAR_ASSEMBLER.block(), assembler);
                    machine.getInternalInventory().clear();
                    useOn(helper, upgrades, assembler, new Vec3(0.5, 1, 0.5));
                    helper.assertBlockPresent(ExtraTiers.ASSEMBLERS.get(CraftingTier.DENSE).block(), assembler);
                    helper.check(upgrades.isEmpty(), "not used up");
                })
                .thenWaitUntil(() -> {
                    helper.getPart(BlockPos.ZERO, Direction.WEST, TieredProviderPart.class);
                    helper.check(helper.getGrid(BlockPos.ZERO).getCraftingService()
                            .isCraftable(AEItemKey.of(Items.BOWL)), "pattern lost", BlockPos.ZERO);
                    helper.check(helper.getGrid(block) == helper.getGrid(BlockPos.ZERO), "not connected", block);
                })
                .thenSucceed());
    }

    private static void useOn(PlotTestHelper helper, ItemStack stack, BlockPos pos, Vec3 hit) {
        var absolute = helper.absolutePos(pos);
        var location = new Vec3(absolute.getX() + hit.x, absolute.getY() + hit.y, absolute.getZ() + hit.z);
        stack.useOn(new UseOnContext(helper.getLevel(), helper.makeMockPlayer(GameType.SURVIVAL),
                InteractionHand.MAIN_HAND, stack, new BlockHitResult(location, Direction.UP, absolute, false)));
    }

    /**
     * The content of a lost typeless cell can be put into a new one.
     */
    @TestPlot("typeless_cell_recovery")
    public static void typelessCellRecovery(PlotBuilder plot) {
        plot.test(helper -> {
            var what = AEItemKey.of(Items.DIAMOND);
            var lost = AEItems.TYPELESS_ITEM_CELL_1K.stack();
            StorageCells.getCellInventory(lost, null).insert(what, 100, Actionable.MODULATE, IActionSource.empty());
            var id = lost.get(AEComponents.STORAGE_CELL_UUID);
            helper.check(id != null, "no id");

            var recovered = TypelessCellCommand.recover(id);
            helper.check(recovered != null, "not recovered");
            var inv = StorageCells.getCellInventory(recovered, null);
            helper.check(inv.extract(what, 200, Actionable.MODULATE, IActionSource.empty()) == 100, "content lost");
            helper.check(TypelessCellCommand.recover(id) == null, "content still stored");
            helper.succeed();
        });
    }

    private static ItemStack bulkCell(Item filter, boolean compression) {
        var cell = AEItems.BULK_ITEM_CELL.stack();
        BulkCellItem item = AEItems.BULK_ITEM_CELL.get();
        item.getConfigInventory(cell).setStack(0, new GenericStack(AEItemKey.of(filter), 0));
        if (compression) {
            item.getUpgrades(cell).addItems(AEItems.COMPRESSION_CARD.stack());
        }
        return cell;
    }

    /**
     * Whatever form an item is put in as, it can be taken out in any other one.
     */
    @TestPlot("bulk_cell")
    public static void bulkCell(PlotBuilder plot) {
        plot.test(helper -> {
            var block = AEItemKey.of(Items.IRON_BLOCK);
            var ingot = AEItemKey.of(Items.IRON_INGOT);
            var nugget = AEItemKey.of(Items.IRON_NUGGET);
            var source = IActionSource.empty();

            var plain = StorageCells.getCellInventory(bulkCell(Items.IRON_INGOT, false), null);
            helper.check(plain.insert(nugget, 9, Actionable.MODULATE, source) == 0, "nugget without the card");
            helper.check(plain.insert(ingot, Long.MAX_VALUE, Actionable.MODULATE, source) == Long.MAX_VALUE
                    && plain.insert(ingot, Long.MAX_VALUE, Actionable.MODULATE, source) == Long.MAX_VALUE,
                    "not unlimited");

            var stack = bulkCell(Items.IRON_INGOT, true);
            var cell = StorageCells.getCellInventory(stack, null);
            cell.insert(block, 1, Actionable.MODULATE, source);
            cell.insert(nugget, 5, Actionable.MODULATE, source);
            helper.check(cell.insert(AEItemKey.of(Items.GOLD_INGOT), 1, Actionable.MODULATE, source) == 0, "gold");
            checkStacks(helper, cell.getAvailableStacks(), block, 1, ingot, 0, nugget, 5);
            helper.check(cell.extract(ingot, 2, Actionable.MODULATE, source) == 2, "no ingots");

            // 86 nuggets less the 18 taken out
            cell = StorageCells.getCellInventory(stack, null);
            checkStacks(helper, cell.getAvailableStacks(), block, 0, ingot, 7, nugget, 5);
            BulkCellInventory.cycleCutoff(stack, false);
            BulkCellInventory.cycleCutoff(stack, false);
            cell = StorageCells.getCellInventory(stack, null);
            checkStacks(helper, cell.getAvailableStacks(), block, 0, ingot, 0, nugget, 68);
            helper.check(cell.extract(block, 1, Actionable.MODULATE, source) == 0, "too many blocks");

            // Not reversible, but allowed
            cell = StorageCells.getCellInventory(bulkCell(Items.STRING, true), null);
            cell.insert(AEItemKey.of(Items.WHITE_WOOL), 1, Actionable.MODULATE, source);
            helper.check(cell.extract(AEItemKey.of(Items.STRING), 9, Actionable.MODULATE, source) == 4, "no string");
            helper.succeed();
        });
    }

    private static void checkStacks(PlotTestHelper helper, KeyCounter stacks, AEKey block, long blocks, AEKey ingot,
            long ingots, AEKey nugget, long nuggets) {
        helper.check(stacks.get(block) == blocks && stacks.get(ingot) == ingots && stacks.get(nugget) == nuggets,
                "wrong content: " + stacks.get(block) + " blocks, " + stacks.get(ingot) + " ingots, "
                        + stacks.get(nugget) + " nuggets");
    }

    /**
     * Autocrafting takes what it needs out of a bulk cell that shows only blocks.
     */
    @TestPlot("decompression_module")
    public static void decompressionModule(PlotBuilder plot) {
        plot.creativeEnergyCell("0 -1 0");
        plot.cable(BlockPos.ZERO).part(Direction.WEST, AEParts.DECOMPRESSION_MODULE);
        plot.block("0 0 1", AEBlocks.CRAFTING_STORAGE_64K);
        plot.blockEntity("0 1 0", AEBlocks.DRIVE, drive -> {
            var cell = bulkCell(Items.IRON_BLOCK, true);
            StorageCells.getCellInventory(cell, null).insert(AEItemKey.of(Items.IRON_BLOCK), 64, Actionable.MODULATE,
                    IActionSource.empty());
            drive.getInternalInventory().addItems(cell);
            drive.getInternalInventory().addItems(AEItems.ITEM_CELL_1K.stack());
        });

        plot.test(helper -> {
            var nugget = AEItemKey.of(Items.IRON_NUGGET);
            var job = new TestCraftingJob(helper, BlockPos.ZERO, nugget, 100);
            helper.startSequence()
                    .thenWaitUntil(() -> helper.check(helper.getGrid(BlockPos.ZERO).getCraftingService()
                            .isCraftable(nugget), "no pattern"))
                    .thenWaitUntil(job::tickUntilStarted)
                    .thenWaitUntil(() -> {
                        helper.check(helper.getGrid(BlockPos.ZERO).getCraftingService().getCpus().stream()
                                .noneMatch(ICraftingCPU::isBusy), "still crafting");
                        var units = helper.getGrid(BlockPos.ZERO).getStorageService().getInventory()
                                .extract(nugget, Long.MAX_VALUE, Actionable.SIMULATE, IActionSource.empty());
                        helper.check(units == 64 * 81, "nuggets in total: " + units);
                    })
                    .thenSucceed();
        });
    }

    /**
     * A docked cell belongs to the network, and drops with what it holds.
     */
    @TestPlot("cell_dock")
    public static void cellDock(PlotBuilder plot) {
        plot.creativeEnergyCell("0 -1 0");
        plot.cable(BlockPos.ZERO).part(Direction.WEST, AEParts.CELL_DOCK,
                dock -> dock.getCellSlot().addItems(AEItems.ITEM_CELL_1K.stack()));

        plot.test(helper -> helper.startSequence()
                .thenWaitUntil(() -> {
                    helper.assertGridOnline(BlockPos.ZERO);
                    var storage = helper.getGrid(BlockPos.ZERO).getStorageService().getInventory();
                    helper.check(storage.insert(AEItemKey.of(Items.STICK), 10, Actionable.MODULATE,
                            IActionSource.empty()) == 10, "nothing inserted");
                })
                .thenExecute(() -> {
                    var dock = helper.getPart(BlockPos.ZERO, Direction.WEST, CellDockPart.class);
                    var saved = new CompoundTag();
                    dock.writeToNBT(saved, helper.getLevel().registryAccess());
                    var cell = ItemStack.parseOptional(helper.getLevel().registryAccess(), saved.getCompound("cell"));
                    var sticks = StorageCells.getCellInventory(cell, null).getAvailableStacks()
                            .get(AEItemKey.of(Items.STICK));
                    helper.check(sticks == 10, "sticks in the saved cell: " + sticks);

                    var drops = new ArrayList<ItemStack>();
                    dock.addAdditionalDrops(drops, false);
                    helper.check(drops.size() == 1 && AEItems.ITEM_CELL_1K.is(drops.getFirst()), "cell not dropped");
                })
                .thenSucceed());
    }

    /**
     * What is changed in the portable workbench is still there after it was put away.
     */
    @TestPlot("portable_cell_workbench")
    public static void portableCellWorkbench(PlotBuilder plot) {
        plot.test(helper -> {
            var diamond = new GenericStack(AEItemKey.of(Items.DIAMOND), 0);
            var workbench = AEItems.PORTABLE_CELL_WORKBENCH.stack();
            var host = openWorkbench(helper, workbench);
            host.getSubInventory(ISegmentedInventory.CELLS).setItemDirect(0, AEItems.ITEM_CELL_1K.stack());
            host.getConfig().setStack(0, diamond);
            host.getUpgrades().addItems(AEItems.INVERTER_CARD.stack());

            host = openWorkbench(helper, workbench.copy());
            var cell = host.getSubInventory(ISegmentedInventory.CELLS).getStackInSlot(0);
            helper.check(AEItems.ITEM_CELL_1K.is(cell), "cell lost");
            helper.check(host.getUpgrades().isInstalled(AEItems.INVERTER_CARD), "card lost");
            helper.check(host.getConfig().getStack(0) != null, "partition of the workbench lost");
            BasicStorageCell item = AEItems.ITEM_CELL_1K.get();
            helper.check(diamond.what().equals(item.getConfigInventory(cell).getKey(0)), "partition of the cell lost");

            host.getSubInventory(ISegmentedInventory.CELLS).setItemDirect(0, ItemStack.EMPTY);
            helper.check(host.getConfig().isEmpty(), "partition not cleared with the cell");
            helper.succeed();
        });
    }

    private static PortableCellWorkbenchMenuHost openWorkbench(PlotTestHelper helper, ItemStack workbench) {
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setItemInHand(InteractionHand.MAIN_HAND, workbench);
        PortableCellWorkbenchItem item = AEItems.PORTABLE_CELL_WORKBENCH.get();
        return item.getMenuHost(player, MenuLocators.forHand(player, InteractionHand.MAIN_HAND), null);
    }
}
