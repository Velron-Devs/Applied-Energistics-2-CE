package appeng.playtest;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

import com.klikli_dev.modonomicon.api.ModonomiconAPI;
import com.klikli_dev.occultism.common.block.ChalkGlyphBlock;
import com.mojang.blaze3d.platform.InputConstants;

import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.wispforest.accessories.api.AccessoriesCapability;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.itemgroup.v1.FabricCreativeInventoryScreen;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.ContainerEventHandler;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.advancements.AdvancementsScreen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.tutorial.TutorialSteps;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.presets.WorldPresets;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.Vec3;

import dev.arakiel.curiosfabric.api.CuriosApi;
import dev.emi.trinkets.api.TrinketItem;
import mekanism.api.MekanismAPI;

import appeng.api.config.Actionable;
import appeng.api.events.AEEvents;
import appeng.api.features.HotkeyAction;
import appeng.api.ids.AEComponents;
import appeng.api.ids.AECreativeTabIds;
import appeng.api.parts.IPartHost;
import appeng.api.parts.IPartItem;
import appeng.api.parts.PartHelper;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.api.storage.StorageCells;
import appeng.api.util.AEColor;
import appeng.api.util.DimensionalBlockPos;
import appeng.blockentity.agriculture.BiomaterialChamberBlockEntity;
import appeng.blockentity.agriculture.CropChamberBlockEntity;
import appeng.blockentity.crafting.CraftingAssemblerBlockEntity;
import appeng.blockentity.machines.BrewingMachineBlockEntity;
import appeng.blockentity.machines.ContainerProtectionBlockEntity;
import appeng.blockentity.machines.EnchantingMachineBlockEntity;
import appeng.blockentity.machines.FishingMachineBlockEntity;
import appeng.blockentity.misc.CondenserBlockEntity;
import appeng.blockentity.networking.CableBusBlockEntity;
import appeng.blockentity.networking.WirelessTransceiverBlockEntity;
import appeng.blockentity.spawner.ExperienceLiquefierBlockEntity;
import appeng.blockentity.spawner.MESpawnerBlockEntity;
import appeng.blockentity.spawner.SpawnerControllerBlockEntity;
import appeng.blockentity.storage.DriveBlockEntity;
import appeng.blockentity.storage.MEChestBlockEntity;
import appeng.blockentity.tiers.TieredAssemblerBlockEntity;
import appeng.blockentity.tiers.TieredProviderBlockEntity;
import appeng.client.config.ConfigScreen;
import appeng.client.gui.me.common.MEStorageScreen;
import appeng.client.gui.me.common.TerminalSettingsScreen;
import appeng.client.gui.me.wireless.WirelessSettingsScreen;
import appeng.client.gui.spawner.MonsterDiskScreen;
import appeng.client.gui.upload.RecipeSearchKey;
import appeng.client.gui.widgets.IconButton;
import appeng.client.render.overlay.IOverlayDataSource;
import appeng.client.render.overlay.OverlayManager;
import appeng.core.AEConfig;
import appeng.core.AppEng;
import appeng.core.AppEngClient;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.CraftingAssemblers;
import appeng.core.definitions.SkyStoneVariants;
import appeng.core.definitions.agriculture.AgricultureModule;
import appeng.core.definitions.spawner.ExperienceFluids;
import appeng.core.definitions.spawner.SpawnerModule;
import appeng.core.localization.GuiText;
import appeng.core.localization.SpawnerText;
import appeng.core.localization.UploadText;
import appeng.crafting.CraftingEvent;
import appeng.entity.TinyTNTPrimedEntity;
import appeng.helpers.WirelessTerminalMenuHost;
import appeng.helpers.machines.FishingLoot;
import appeng.hotkeys.HotkeyActions;
import appeng.integration.abstraction.ItemListMod;
import appeng.integration.modules.accessories.WornItems;
import appeng.integration.modules.jei.transfer.JeiRecipeCategories;
import appeng.integration.modules.mekanism.ChemicalCells;
import appeng.integration.modules.mekanism.ChemicalKey;
import appeng.integration.modules.mekanism.MekanismContent;
import appeng.integration.modules.mekanism.MekanismSupport;
import appeng.integration.modules.mekanism.MekanisticPatternProviderBlockEntity;
import appeng.integration.modules.mekanism.multiplier.CrystalCraftingBlockEntity;
import appeng.integration.modules.mekanism.multiplier.CrystalMultiplierBlockEntity;
import appeng.integration.modules.mekanism.multiplier.CrystalProcessingBlockEntity;
import appeng.integration.modules.mekanism.multiplier.MultiplierModule;
import appeng.integration.modules.mekanism.multiplier.MultiplierTier;
import appeng.integration.modules.occultism.MobSoulKey;
import appeng.integration.modules.occultism.OccultismCompat;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.SoulAltarBlockEntity;
import appeng.integration.modules.occultism.SpiritGeodeBlock;
import appeng.integration.modules.occultism.ascension.Ascension;
import appeng.integration.modules.occultism.chamber.ChamberLine;
import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.integration.modules.occultism.chamber.RitualChamberBlockEntity;
import appeng.integration.modules.occultism.client.AltarRangeView;
import appeng.integration.modules.occultism.client.SummonerScreen;
import appeng.integration.modules.occultism.conclave.ConclaveAltar;
import appeng.integration.modules.occultism.conclave.ConclaveThroneBlockEntity;
import appeng.integration.modules.occultism.conclave.Demon;
import appeng.integration.modules.occultism.infusion.RitualInfusion;
import appeng.integration.modules.occultism.machine.CapturedSpirit;
import appeng.integration.modules.occultism.machine.LampWardenBlockEntity;
import appeng.integration.modules.occultism.machine.SpiritMachineBlockEntity;
import appeng.integration.modules.occultism.machine.SpiritMachineKind;
import appeng.integration.modules.occultism.summoner.RitualTerminalBlockEntity;
import appeng.integration.modules.occultism.summoner.SoulEmitterBlockEntity;
import appeng.integration.modules.occultism.summoner.SummonTarget;
import appeng.integration.modules.occultism.summoner.SummonerBlockEntity;
import appeng.items.parts.FacadeItem;
import appeng.items.tools.powered.PortableCellItem;
import appeng.items.tools.powered.UniversalTerminalItem;
import appeng.me.helpers.BaseActionSource;
import appeng.menu.MenuOpener;
import appeng.menu.SlotSemantics;
import appeng.menu.implementations.QuartzKnifeMenu;
import appeng.menu.locator.MenuLocators;
import appeng.menu.me.common.MEStorageMenu;
import appeng.parts.encoding.PatternEncodingTerminalPart;
import appeng.parts.reporting.CraftingTerminalPart;
import appeng.platform.LoaderClientHooks;
import appeng.platform.LoaderInfo;
import appeng.resourcecells.ResourceIngredients;
import appeng.server.testworld.Plot;
import appeng.server.testworld.TestWorldGenerator;

/**
 * FABRIC: Scripted client playtest of the 1.21.1 port, the same script as the 26.x ports' client game test. Fabric API
 * for 1.21.1 has no client game test API, so this mod drives the client itself from a script thread. Creates a creative
 * flat world, builds a showcase network and some of AE2's own test plots, takes screenshots and opens a few GUIs, then
 * quits.
 * <p>
 * Run with {@code ./gradlew runPlaytest}; screenshots end up in build/playtest/screenshots. Not part of the mod jar.
 */
public class Ae2Playtest implements ClientModInitializer {
    private static final Logger LOG = LoggerFactory.getLogger("AE2 playtest");

    private static final String[] PLOTS = {
            "fe_controller",
            "subnet",
            "channel_assignment_test",
            "tiered_cables",
            "tiered_pattern_providers",
            "pattern_upload",
            "tiered_molecular_assemblers",
            "tiered_condensers",
            "condenser_recipes",
            "me_spawner",
            "spawner_controller",
            "experience_liquefier",
            "ae_enchanting_table",
            "ae_fish",
            "ae_brewing",
            "ae_container_protection",
            "parallel_inscribers",
            "infinity_cell_drives",
            "storage_warning_network",
            "wireless_transceiver",
            "p2p_items",
            "simple_qnb_link",
            "crafting_terminal_fill_grid_moves_misplaced_items",
            "insert_item_into_mechest",
            "energy_overlay",
            "spatial_entity_storage",
    };

    private static final AtomicInteger TICKS = new AtomicInteger();
    private static int screenshotIndex;

    @Override
    public void onInitializeClient() {
        if (!Boolean.getBoolean("ae2.playtest")) {
            return;
        }
        ClientTickEvents.END_CLIENT_TICK.register(mc -> TICKS.incrementAndGet());
        var thread = new Thread(() -> {
            try {
                run();
                LOG.info("Playtest finished");
            } catch (Throwable t) {
                LOG.error("Playtest failed", t);
            } finally {
                onClient(mc -> {
                    mc.stop();
                    return null;
                });
            }
        }, "AE2 playtest");
        thread.setDaemon(true);
        thread.start();
    }

    private static void run() {
        // Wait for the game to finish loading
        waitFor(() -> onClient(mc -> mc.getOverlay() == null && mc.screen != null));
        onClient(mc -> {
            mc.options.pauseOnLostFocus = false;
            var settings = new LevelSettings("playtest", GameType.CREATIVE, false, Difficulty.PEACEFUL, true,
                    new GameRules(), WorldDataConfiguration.DEFAULT);
            mc.createWorldOpenFlows().createFreshLevel("playtest-" + System.currentTimeMillis(), settings,
                    new WorldOptions(0, false, false),
                    registries -> registries.registryOrThrow(Registries.WORLD_PRESET)
                            .getHolderOrThrow(WorldPresets.FLAT).value().createWorldDimensions(),
                    new TitleScreen());
            return null;
        });
        waitFor(() -> onClient(mc -> mc.player != null && mc.level != null && mc.screen == null
                && mc.getSingleplayerServer() != null
                && !mc.getSingleplayerServer().getPlayerList().getPlayers().isEmpty()));
        command("time set day");
        command("weather clear");
        waitTicks(40);

        // Hand-built showcase: all cable types, parts, facades, a crafting CPU and a drive with cells
        onServer(Ae2Playtest::buildShowcase);
        waitTicks(100);
        if (step("showcase")) {
            showcaseScreenshots();
        }
        if (step("area_overlay")) {
            areaOverlay();
        }
        if (step("terminal")) {
            terminal();
        }
        if (step("drive")) {
            drive();
        }
        if (step("creative_tab")) {
            creativeTab();
        }
        if (step("settings")) {
            settings();
        }
        if (step("sky_stone")) {
            skyStone();
        }
        if (step("wireless")) {
            wireless();
        }
        if (step("knife")) {
            knife();
        }
        if (step("config")) {
            config();
        }
        if (step("worn") && (FabricLoader.getInstance().isModLoaded("curiosfabric")
                || FabricLoader.getInstance().isModLoaded("trinkets")
                || FabricLoader.getInstance().isModLoaded("accessories"))) {
            worn();
        }
        if (step("keys")) {
            keys();
        }
        if (step("events")) {
            events();
        }
        if (step("probe") && FabricLoader.getInstance().isModLoaded("theoneprobe")) {
            probe();
        }
        if (step("resources") && FabricLoader.getInstance().isModLoaded("jei")) {
            resources();
        }
        if (step("recipes") && FabricLoader.getInstance().isModLoaded("jei")) {
            recipes();
        }
        if (step("occultism") && OccultismCompat.isActive()) {
            occultism();
        }
        if (step("extended_crafting") && !CraftingAssemblers.blocks().isEmpty()) {
            extendedCrafting();
        }
        if (step("agriculture") && AgricultureModule.isActive()) {
            agriculture();
        }
        if (step("mekanism") && MekanismSupport.isModLoaded()) {
            mekanism();
        }
        if (step("mekanism_occultism") && MekanismSupport.isModLoaded()) {
            mekanismOccultism();
        }
        for (var plot : PLOTS) {
            if (step("plots") || step(plot)) {
                plot(plot);
            }
        }
    }

    private static void showcaseScreenshots() {
        screenshot("showcase_front");
        onServer(srv -> lookFrom(srv, 0.5, 4.5, -3.5, 0, 45));
        waitTicks(40);
        screenshot("showcase_above");
        onServer(srv -> lookFrom(srv, 4.5, 1.6, -2.2, 20, 10));
        waitTicks(40);
        screenshot("showcase_closeup_parts");
        onServer(srv -> lookFrom(srv, -3.5, 2.0, -2.0, 0, 30));
        waitTicks(40);
        screenshot("showcase_closeup_facades");
    }

    /**
     * Area overlay (as shown by the spatial anchor), drawn around the showcase chunks.
     */
    private static void areaOverlay() {
        onServer(srv -> lookFrom(srv, 0.5, 20, -40, 0, 25));
        waitTicks(40);
        var overlay = onClient(Ae2Playtest::showAreaOverlay);
        waitTicks(10);
        screenshot("area_overlay");
        onClient(mc -> {
            OverlayManager.getInstance().removeHandlers(overlay);
            return null;
        });
        waitTicks(10);
        screenshot("area_overlay_removed");
    }

    /**
     * Fills the network and looks at it through the ME terminal.
     */
    private static void terminal() {
        onServer(Ae2Playtest::fillShowcaseNetwork);
        var terminalPos = onServer(srv -> new BlockPos(0, srv.overworld().getMinBuildHeight() + 4, 0));
        onServer(srv -> lookFrom(srv, 0.5, 0.1, -1.6, 0, 0));
        waitTicks(20);
        rightClick(terminalPos);
        screenshot("gui_terminal_with_items");
        closeScreen();
    }

    /**
     * The drive on top of the controller (upstream 1.21.1 has no drive test plot).
     */
    private static void drive() {
        var drivePos = onServer(srv -> new BlockPos(-6, srv.overworld().getMinBuildHeight() + 5, 0));
        onServer(srv -> lookFrom(srv, -5.5, 1.1, -1.6, 0, 0));
        waitTicks(20);
        rightClick(drivePos);
        screenshot("gui_drive");
        closeScreen();
    }

    /**
     * The tab of the mod, page by page.
     */
    private static void creativeTab() {
        onClient(mc -> {
            var screen = new CreativeModeInventoryScreen(mc.player, mc.player.connection.enabledFeatures(), false);
            mc.setScreen(screen);
            ((FabricCreativeInventoryScreen) screen)
                    .setSelectedItemGroup(BuiltInRegistries.CREATIVE_MODE_TAB.getOrThrow(AECreativeTabIds.MAIN));
            return null;
        });
        waitTicks(10);
        for (var page = 0; page < 24; page++) {
            screenshot("creative_tab_" + page);
            onClient(mc -> {
                for (var row = 0; row < 5; row++) {
                    mc.screen.mouseScrolled(mc.screen.width / 2.0, mc.screen.height / 2.0, 0, -1);
                }
                return null;
            });
            waitTicks(2);
        }
        closeScreen();
    }

    /**
     * The settings of a terminal, in Spanish too, as its texts are longer.
     */
    private static void settings() {
        for (var language : List.of("es_es", "en_us")) {
            onClient(mc -> {
                mc.options.languageCode = language;
                mc.getLanguageManager().setSelected(language);
                return mc.reloadResourcePacks();
            });
            waitFor(() -> onClient(mc -> mc.getOverlay() == null));
            var terminalPos = onServer(srv -> new BlockPos(0, srv.overworld().getMinBuildHeight() + 4, 0));
            onServer(srv -> lookFrom(srv, 0.5, 0.1, -1.6, 0, 0));
            waitTicks(20);
            rightClick(terminalPos);
            onClient(mc -> {
                // As its button does: it also hides the slots of the terminal
                var terminal = (MEStorageScreen<?>) mc.screen;
                terminal.switchToScreen(new TerminalSettingsScreen<>(terminal));
                return null;
            });
            waitTicks(10);
            screenshot("gui_terminal_settings_" + language);
            closeScreen();
        }
    }

    /**
     * Every sky stone variant, with its regular variant below it: blocks in the world, all of them as items.
     */
    private static void skyStone() {
        onServer(srv -> {
            var level = srv.overworld();
            var y = level.getMinBuildHeight() + 4;
            var x = -12;
            for (var variant : SkyStoneVariants.getVariants()) {
                if (variant.base().asItem() instanceof BlockItem base
                        && variant.skyStone().asItem() instanceof BlockItem skyStone) {
                    level.setBlockAndUpdate(new BlockPos(x, y, -20), base.getBlock().defaultBlockState());
                    level.setBlockAndUpdate(new BlockPos(x, y + 1, -20), skyStone.getBlock().defaultBlockState());
                    x++;
                }
            }
            var parts = SkyStoneVariants.getVariants().stream()
                    .filter(variant -> variant.base().asItem() instanceof IPartItem<?>).toList();
            for (var i = 0; i < parts.size(); i++) {
                var pos = new BlockPos(-12 + i, y + 3, -20);
                PartHelper.setPart(level, pos, null, null, AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT));
                PartHelper.setPart(level, pos, Direction.NORTH, null, (IPartItem<?>) parts.get(i).skyStone().asItem());
                PartHelper.setPart(level, pos.above(), null, null, AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT));
                PartHelper.setPart(level, pos.above(), Direction.NORTH, null,
                        (IPartItem<?>) parts.get(i).base().asItem());
            }
            return lookFrom(srv, 0, 1.6, -31, 0, 0);
        });
        waitTicks(60);
        screenshot("sky_stone");
        onServer(srv -> lookFrom(srv, -7, 1.2, -25, 0, 0));
        waitTicks(40);
        screenshot("sky_stone_closeup");
        command("gamemode survival @a");

        onServer(srv -> {
            var slot = 9;
            for (var variant : SkyStoneVariants.getVariants()) {
                if (slot < 36) {
                    player(srv).getInventory().setItem(slot++, new ItemStack(variant.skyStone()));
                }
            }
            return null;
        });
        waitTicks(10);
        onClient(mc -> {
            mc.setScreen(new InventoryScreen(mc.player));
            return null;
        });
        waitTicks(10);
        screenshot("sky_stone_items");
        command("gamemode creative @a");
        closeScreen();
        onServer(srv -> {
            player(srv).getInventory().clearContent();
            return null;
        });
    }

    /**
     * Opens every wireless terminal, linked to an access point of the showcase network.
     */
    private static void wireless() {
        onServer(Ae2Playtest::fillShowcaseNetwork);
        var accessPoint = onServer(srv -> {
            var level = srv.overworld();
            var pos = new BlockPos(-5, level.getMinBuildHeight() + 5, 0);
            level.setBlockAndUpdate(pos, AEBlocks.WIRELESS_ACCESS_POINT.block().defaultBlockState()
                    .setValue(BlockStateProperties.FACING, Direction.UP));
            lookFrom(srv, -5, 1.6, -4, 0, 10);
            return GlobalPos.of(level.dimension(), pos);
        });
        waitTicks(40);
        for (var terminal : List.of(AEItems.WIRELESS_CRAFTING_TERMINAL, AEItems.WIRELESS_PATTERN_ENCODING_TERMINAL,
                AEItems.WIRELESS_PATTERN_ACCESS_TERMINAL, AEItems.WIRELESS_FILTER_TERMINAL,
                AEItems.WIRELESS_DRIVE_TERMINAL, AEItems.WIRELESS_UNIVERSAL_TERMINAL)) {
            onServer(srv -> {
                var stack = terminal.stack();
                if (terminal.asItem() instanceof UniversalTerminalItem) {
                    // The crafting and the pattern encoding terminal in one
                    stack.set(AEComponents.WIRELESS_UNIVERSAL_TERMINALS, 0b11);
                }
                stack.set(AEComponents.WIRELESS_LINK_TARGET, accessPoint);
                // The filter terminal stays without a color
                var color = terminal == AEItems.WIRELESS_CRAFTING_TERMINAL ? DyeColor.RED
                        : terminal == AEItems.WIRELESS_PATTERN_ENCODING_TERMINAL ? DyeColor.BLACK
                                : terminal == AEItems.WIRELESS_PATTERN_ACCESS_TERMINAL ? DyeColor.YELLOW
                                        : terminal == AEItems.WIRELESS_DRIVE_TERMINAL ? DyeColor.LIME
                                                : terminal == AEItems.WIRELESS_UNIVERSAL_TERMINAL ? DyeColor.BLUE
                                                        : null;
                if (color != null) {
                    stack.set(DataComponents.DYED_COLOR,
                            new DyedItemColor(color.getTextureDiffuseColor() & 0xFFFFFF, true));
                }
                player(srv).getInventory().add(stack.copy());
                terminal.asItem().injectAEPower(stack, Double.MAX_VALUE, Actionable.MODULATE);
                player(srv).setItemInHand(InteractionHand.MAIN_HAND, stack);
                return null;
            });
            waitTicks(10);
            onClient(mc -> mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND));
            waitTicks(40);
            screenshot("gui_" + terminal.id().getPath());
            if (terminal == AEItems.WIRELESS_CRAFTING_TERMINAL) {
                onClient(mc -> {
                    var screen = (MEStorageScreen<?>) mc.screen;
                    screen.switchToScreen(new WirelessSettingsScreen<>(screen,
                            (WirelessTerminalMenuHost<?>) screen.getMenu().getHost()));
                    return null;
                });
                waitTicks(10);
                screenshot("gui_wireless_settings");
            }
            closeScreen();
        }
    }

    /**
     * The cutting knife wears out when a player crafts with it in survival, but not in creative.
     */
    private static void knife() {
        for (var mode : List.of(GameType.SURVIVAL, GameType.CREATIVE)) {
            var damage = onServer(srv -> {
                var player = player(srv);
                player.setGameMode(mode);
                var menu = player.inventoryMenu;
                menu.getSlot(1).set(AEItems.CERTUS_QUARTZ_KNIFE.stack());
                menu.getSlot(2).set(new ItemStack(Items.IRON_INGOT));
                var crafted = menu.getSlot(0).getItem().copy();
                menu.clicked(0, 0, ClickType.PICKUP, player);
                var knife = menu.getSlot(1).getItem();
                LOG.info("Crafted {} in {}, and {} remains with damage {}", crafted, mode, knife,
                        knife.getDamageValue());
                menu.setCarried(ItemStack.EMPTY);
                menu.getSlot(1).set(ItemStack.EMPTY);
                return crafted.isEmpty() || knife.isEmpty() ? -1 : knife.getDamageValue();
            });
            check(damage == (mode == GameType.SURVIVAL ? 1 : 0), "knife in " + mode);
        }
    }

    /**
     * The config screen: changes a value with the mouse and saves it, and does not accept a wrong number.
     */
    private static void config() {
        var before = AEConfig.instance().isUseColoredCraftingStatus();
        onClient(mc -> {
            mc.setScreen(new ConfigScreen(null));
            return null;
        });
        waitTicks(5);
        screenshot("config");
        for (var file : List.of("Common", "Client")) {
            clickButton(file);
            waitTicks(5);
            screenshot("config_" + file.toLowerCase(Locale.ROOT));
            clickButton("Cancel");
        }

        clickButton("Client");
        var row = "Use Colored Crafting Status";
        onClient(mc -> {
            var button = findWidget(mc.screen, widget -> widget instanceof CycleButton<?> cycle
                    && cycle.createDefaultNarrationMessage().getString().contains(row));
            ((CycleButton<?>) button).onPress();
            return null;
        });
        clickButton("Done");
        check(AEConfig.instance().isUseColoredCraftingStatus() != before, "config value changed");
        AEConfig.instance().reload();
        check(AEConfig.instance().isUseColoredCraftingStatus() != before, "config value saved");

        clickButton("Client");
        onClient(mc -> {
            var box = (EditBox) findWidget(mc.screen, widget -> widget instanceof EditBox);
            var done = findWidget(mc.screen, widget -> widget.getMessage().getString().equals("Done"));
            check(done.active, "every value in the config is valid");
            var text = box.getValue();
            box.setValue("10000000000");
            check(!done.active, "a wrong number is refused");
            box.setValue(text);
            var button = findWidget(mc.screen, widget -> widget instanceof CycleButton<?> cycle
                    && cycle.createDefaultNarrationMessage().getString().contains(row));
            ((CycleButton<?>) button).onPress();
            return null;
        });
        clickButton("Done");
        check(AEConfig.instance().isUseColoredCraftingStatus() == before, "config value restored");
        clickButton("Common");
        check(onClient(mc -> findWidget(mc.screen, w -> w.getMessage().getString().equals("Done")).active),
                "every common value is valid");
        closeScreen();
    }

    /**
     * Wears a wireless terminal in a slot of Trinkets or Accessories, and opens it from there.
     */
    private static void worn() {
        onServer(srv -> {
            var player = player(srv);
            player.getInventory().clearContent();
            var stack = AEItems.PORTABLE_ITEM_CELL1K.stack();
            AEItems.PORTABLE_ITEM_CELL1K.asItem().injectAEPower(stack, Double.MAX_VALUE, Actionable.MODULATE);
            player.setItemInHand(InteractionHand.MAIN_HAND, stack);
            return null;
        });
        waitTicks(10);
        // Using it opens it, so put it in the slot as the mod's own screen does
        onServer(srv -> {
            var player = player(srv);
            wear(player, player.getMainHandItem().copy());
            player.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
            return null;
        });
        waitTicks(20);
        var onServer = onServer(srv -> wornSlot(player(srv)));
        var onClient = onClient(mc -> wornSlot(mc.player));
        LOG.info("Worn slot: {} on the server, {} on the client", onServer, onClient);
        check(onServer >= 0 && onServer.equals(onClient), "worn on both sides");
        check(onServer(srv -> HotkeyActions.REGISTRY.get(HotkeyAction.PORTABLE_ITEM_CELL).stream()
                .anyMatch(action -> action.run(player(srv)))), "hotkey opens it");
        waitTicks(20);
        check(onClient(mc -> mc.screen instanceof AbstractContainerScreen<?>), "screen opened");
        screenshot("worn_portable_cell");
        closeScreen();
    }

    private static void wear(ServerPlayer player, ItemStack stack) {
        if (FabricLoader.getInstance().isModLoaded("curiosfabric")) {
            var curios = CuriosApi.getCuriosInventory(player).orElseThrow();
            var slot = curios.getCurios().values().iterator().next();
            check(slot.getStacks().isItemValid(0, stack), "fits in Curios");
            slot.getStacks().setStackInSlot(0, stack);
        } else if (FabricLoader.getInstance().isModLoaded("accessories")) {
            check(AccessoriesCapability.get(player).attemptToEquipAccessory(stack) != null, "fits in Accessories");
        } else {
            check(TrinketItem.equipItem(player, stack), "fits in Trinkets");
        }
    }

    private static int wornSlot(Player player) {
        var worn = WornItems.get(player);
        for (int i = 0; i < worn.size(); i++) {
            if (worn.get(i).is(AEItems.PORTABLE_ITEM_CELL1K.asItem())) {
                return i;
            }
        }
        return -1;
    }

    /**
     * AE2's modifier keys leave their keys to the game, and an edited config file is read again.
     */
    private static void keys() {
        onClient(mc -> {
            for (var mapping : List.of(mc.options.keyShift, mc.options.keySprint, mc.options.keySwapOffhand)) {
                var key = mapping.getDefaultKey();
                KeyMapping.set(key, true);
                check(mapping.isDown(), mapping.getName() + " still works");
                KeyMapping.set(key, false);
            }
            KeyMapping.releaseAll();
            check(!AppEngClient.PIN_ENTRY.same(mc.options.keySwapOffhand), "pinning is no conflict");
            check(!LoaderClientHooks.isHeld(AppEngClient.MOUSE_WHEEL_ITEM_MODIFIER), "nobody holds shift");
            return null;
        });

        var before = AEConfig.instance().isUseColoredCraftingStatus();
        var file = LoaderInfo.getConfigDir().resolve("ae2-client.toml");
        for (var value : List.of(!before, before)) {
            try {
                var text = Files.readString(file);
                var edited = text.replace("useColoredCraftingStatus = " + !value,
                        "useColoredCraftingStatus = " + value);
                check(!text.equals(edited), "the config file has the option");
                Files.writeString(file, edited);
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
            waitTicks(45);
            check(AEConfig.instance().isUseColoredCraftingStatus() == value, "edited config file is used");
        }
    }

    /**
     * What AE2 tells other mods.
     */
    private static void events() {
        var told = new ArrayList<String>();
        AEEvents.ITEM_CRAFTED.register(
                (player, crafted, grid) -> told.add("crafted " + crafted.getItemHolder().getRegisteredName()));
        AEEvents.TOOL_BROKEN
                .register((player, before) -> told.add("broke " + before.getItemHolder().getRegisteredName()));
        AEEvents.TINY_TNT_DETONATE.register((level, explosion, entities) -> {
            told.add("exploded near " + entities.stream().filter(Pig.class::isInstance).count());
            entities.removeIf(entity -> entity.getTags().contains("protected"));
        });
        onServer(srv -> {
            var level = srv.overworld();
            var player = player(srv);
            CraftingEvent.fireAutoCraftingEvent(level, null, new ItemStack(Items.STICK), new SimpleContainer(9));

            player.setGameMode(GameType.SURVIVAL);
            var knife = AEItems.CERTUS_QUARTZ_KNIFE.stack();
            knife.setDamageValue(knife.getMaxDamage() - 1);
            player.setItemInHand(InteractionHand.MAIN_HAND, knife);
            check(MenuOpener.open(QuartzKnifeMenu.TYPE, player,
                    MenuLocators.forHand(player, InteractionHand.MAIN_HAND)),
                    "knife opened");
            var menu = (QuartzKnifeMenu) player.containerMenu;
            menu.setName("playtest");
            menu.getSlots(SlotSemantics.MACHINE_INPUT).get(0).set(new ItemStack(Items.IRON_INGOT));
            menu.getSlots(SlotSemantics.MACHINE_OUTPUT).get(0).remove(1);
            check(player.getMainHandItem().isEmpty(), "knife is gone");
            player.closeContainer();
            player.setGameMode(GameType.CREATIVE);

            var pos = new Vec3(30.5, level.getMinBuildHeight() + 4, 0.5);
            var pigs = new ArrayList<Pig>();
            for (var tag : List.of("protected", "hurt")) {
                var pig = EntityType.PIG.create(level);
                pig.setPos(pos);
                pig.addTag(tag);
                level.addFreshEntity(pig);
                pigs.add(pig);
            }
            var tnt = new TinyTNTPrimedEntity(level, pos.x, pos.y, pos.z, player);
            level.addFreshEntity(tnt);
            tnt.explode();
            tnt.discard();
            check(pigs.get(0).getHealth() == pigs.get(0).getMaxHealth(), "a listener protects an entity");
            check(pigs.get(1).getHealth() < pigs.get(1).getMaxHealth(), "the others are hurt");
            return null;
        });
        LOG.info("Told: {}", told);
        check(told.equals(List.of("crafted minecraft:stick", "broke " + AEItems.CERTUS_QUARTZ_KNIFE.id(),
                "exploded near 2")), "every event once");
        closeScreen();
    }

    /**
     * AE2's information in The One Probe.
     */
    private static void probe() {
        onServer(srv -> {
            var probe = BuiltInRegistries.ITEM.get(ResourceLocation.parse("theoneprobe:creativeprobe"));
            player(srv).setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(probe));
            return lookFrom(srv, -5.5, 1.1, -1.6, 0, 0);
        });
        waitTicks(60);
        screenshot("probe_drive");
        onServer(srv -> lookFrom(srv, 0.5, 0.1, -1.6, 0, 0));
        waitTicks(60);
        screenshot("probe_terminal");
    }

    private static AbstractWidget findWidget(ContainerEventHandler parent, Predicate<AbstractWidget> filter) {
        for (var child : parent.children()) {
            if (child instanceof AbstractWidget widget && filter.test(widget)) {
                return widget;
            }
            if (child instanceof ContainerEventHandler container) {
                var found = findWidget(container, filter);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    private static void clickButton(String text) {
        onClient(mc -> {
            var widget = findWidget(mc.screen, button -> button.getMessage().getString().equals(text));
            check(widget != null, "button " + text);
            ((Button) widget).onPress();
            return null;
        });
        waitTicks(5);
    }

    private static void check(boolean condition, String what) {
        if (!condition) {
            throw new IllegalStateException("Check failed: " + what);
        }
        LOG.info("Check passed: {}", what);
    }

    /**
     * Resources such as energy are in JEI's list, next to the items.
     */
    private static void resources() {
        check(JeiPlaytestPlugin.getResources().equals(ResourceIngredients.getAll()), "resources in JEI");
        onClient(mc -> {
            JeiPlaytestPlugin.search("energy");
            mc.setScreen(new InventoryScreen(mc.player));
            return null;
        });
        waitTicks(20);
        screenshot("jei_resources");
        onClient(mc -> {
            JeiPlaytestPlugin.search("");
            return null;
        });
        closeScreen();
    }

    /**
     * Every kind of recipe AE2 adds to JEI.
     */
    private static void recipes() {
        for (var type : JeiPlaytestPlugin.getTypes()) {
            onClient(mc -> {
                mc.setScreen(new InventoryScreen(mc.player));
                JeiPlaytestPlugin.open(type);
                return null;
            });
            waitTicks(20);
            screenshot("recipes_" + type.getUid().getPath());
            closeScreen();
        }
    }

    private static void plot(String plot) {

        var startPos = onServer(srv -> buildPlot(srv, plot));
        waitTicks(100);
        screenshot("plot_" + plot);

        if (plot.equals("infinity_cell_drives")) {
            onServer(srv -> player(srv).teleportTo(srv.overworld(), startPos.getX() + 2.5, startPos.getY(),
                    startPos.getZ() - 1.8, Set.of(), 0, 25));
            waitTicks(40);
            screenshot("plot_infinity_cells_closeup");
        }

        if (plot.equals("tiered_cables")) {
            onServer(srv -> player(srv).teleportTo(srv.overworld(), startPos.getX() + 8.5, startPos.getY() + 3.5,
                    startPos.getZ() + 3.2, Set.of(), 0, 80));
            waitTicks(40);
            screenshot("plot_tiered_cables_closeup");
        }

        if (plot.equals("tiered_pattern_providers")) {
            openGuiAt(startPos, be -> be instanceof TieredProviderBlockEntity, "gui_tiered_pattern_provider");
        } else if (plot.equals("tiered_molecular_assemblers")) {
            openGuiAt(startPos, be -> be instanceof TieredAssemblerBlockEntity, "gui_tiered_assembler");
        }

        if (plot.equals("condenser_recipes")) {
            condenser(startPos);
        }

        if (plot.equals("me_spawner")) {
            spawner(startPos);
        } else if (plot.equals("spawner_controller")) {
            openGuiAt(startPos, SpawnerControllerBlockEntity.class::isInstance, "gui_spawner_controller");
        } else if (plot.equals("experience_liquefier")) {
            liquefier(startPos);
        }

        machines(plot, startPos);

        if (plot.equals("wireless_transceiver")) {
            transceiver(startPos);
        }

        if (plot.equals("pattern_upload")) {
            patternUpload(startPos);
        }

        if (plot.equals("storage_warning_network")) {
            storageWarning(startPos);
        }

        if (plot.startsWith("crafting_terminal")) {
            openGuiAt(startPos, be -> be instanceof CableBusBlockEntity cb && hasCraftingTerminal(cb),
                    "gui_crafting_terminal");
        } else if (plot.equals("insert_item_into_mechest")) {
            openGuiAt(startPos, be -> be instanceof MEChestBlockEntity, "gui_me_chest");
            // A title that does not fit is cut with an ellipsis before the button to its right
            openGuiAt(startPos, be -> {
                if (be instanceof MEChestBlockEntity chest) {
                    chest.setName("A name that is much too long to fit in this screen");
                    return true;
                }
                return false;
            }, "gui_me_chest_long_title");
        }
    }

    private static final List<ItemLike> SPAWNER_ITEMS = List.of(SpawnerModule.LOOTING_CARD,
            SpawnerModule.COMPRESSED_LOOTING_CARD, SpawnerModule.ULTIMATE_LOOTING_CARD, SpawnerModule.PROBABILITY_CARD,
            SpawnerModule.EXPERIENCE_CONVERSION_CARD, SpawnerModule.EXPERIENCE_DIFFERENTIATION_CARD,
            SpawnerModule.ME_SPAWNER, SpawnerModule.SPAWNER_CONTROLLER, SpawnerModule.EXPERIENCE_LIQUEFIER);

    private static void spawner(BlockPos startPos) {
        // To see the textures of the items in the inventory
        onServer(srv -> {
            var inventory = player(srv).getInventory();
            var slot = 9;
            for (var item : BuiltInRegistries.ITEM) {
                if (item.getClass().getPackageName().startsWith("appeng.items.spawner")
                        || SpawnerModule.SPAWNER_CELLS.stream().anyMatch(cell -> cell.asItem() == item)
                        || SPAWNER_ITEMS.stream().anyMatch(def -> def.asItem() == item)) {
                    if (slot < 36) {
                        inventory.setItem(slot++, new ItemStack(item));
                    }
                }
            }
            return null;
        });
        openGuiAt(startPos, be -> {
            if (be instanceof MESpawnerBlockEntity spawner) {
                spawner.getEggSlot().setItemDirect(0, new ItemStack(Items.BLAZE_SPAWN_EGG));
                spawner.getWeaponSlot().setItemDirect(0, new ItemStack(Items.IRON_SWORD));
                spawner.toggleExportToNetwork();
                return true;
            }
            return false;
        }, "gui_me_spawner", () -> {
            onClient(mc -> {
                for (var child : mc.screen.children()) {
                    if (child instanceof IconButton button && button.visible
                            && button.getTooltipMessage().contains(SpawnerText.OutputSidesOpen.text())) {
                        button.onPress();
                        break;
                    }
                }
                return null;
            });
            waitTicks(10);
            screenshot("gui_spawner_output_sides");
        });
        onClient(mc -> {
            var entries = new HashMap<ResourceLocation, Integer>();
            entries.put(ResourceLocation.withDefaultNamespace("blaze"), 1_000_000);
            entries.put(ResourceLocation.withDefaultNamespace("warden"), 1);
            entries.put(ResourceLocation.withDefaultNamespace("cow"), 40);
            MonsterDiskScreen.open(entries, 16);
            return null;
        });
        waitTicks(10);
        screenshot("gui_monster_disk");
        closeScreen();
    }

    private static void machines(String plot, BlockPos startPos) {
        switch (plot) {
            case "ae_enchanting_table" -> openGuiAt(startPos, be -> {
                if (be instanceof EnchantingMachineBlockEntity table) {
                    table.getInput().setItemDirect(0, new ItemStack(Items.DIAMOND_SWORD));
                    table.setTarget(ResourceLocation.withDefaultNamespace("fire_aspect"), 2);
                    table.setTarget(ResourceLocation.withDefaultNamespace("bane_of_arthropods"), 3);
                    return true;
                }
                return false;
            }, "gui_ae_enchanting_table");
            case "ae_fish" -> openGuiAt(startPos, be -> {
                if (be instanceof FishingMachineBlockEntity machine) {
                    machine.setAutoExport(true);
                    machine.setMode(FishingLoot.Mode.FISH);
                    machine.getOutput().setItemDirect(0, new ItemStack(Items.COD, 12));
                    machine.getOutputSides().clear();
                    machine.getRod().setItemDirect(0, new ItemStack(Items.FISHING_ROD));
                    return true;
                }
                return false;
            }, "gui_ae_fish", () -> {
                waitTicks(110);
                screenshot("gui_ae_fish_working");
            });
            case "ae_brewing" -> openGuiAt(startPos, be -> {
                if (be instanceof BrewingMachineBlockEntity machine) {
                    for (var i = 0; i < 3; i++) {
                        machine.getInput().setItemDirect(i,
                                PotionContents.createItemStack(Items.POTION, Potions.WATER));
                    }
                    machine.getInput().setItemDirect(3, new ItemStack(Items.NETHER_WART));
                    return true;
                }
                return false;
            }, "gui_ae_brewing", () -> {
                waitTicks(150);
                screenshot("gui_ae_brewing_working");
            });
            case "ae_container_protection" -> openGuiAt(startPos, be -> {
                if (be instanceof ContainerProtectionBlockEntity machine) {
                    machine.setOwner(player(machine.getLevel().getServer()));
                    return true;
                }
                return false;
            }, "gui_ae_container_protection");
            case "parallel_inscribers" -> {
                openGuiAt(startPos, be -> be.getBlockState().is(AEBlocks.INSCRIBER_X8.block()), "gui_inscriber_x8");
                openGuiAt(startPos, be -> be.getBlockState().is(AEBlocks.ADVANCED_INSCRIBER_X64.block()),
                        "gui_advanced_inscriber_x64");
            }
            default -> {
            }
        }
    }

    private static void liquefier(BlockPos startPos) {
        openGuiAt(startPos, be -> {
            if (be instanceof ExperienceLiquefierBlockEntity liquefier) {
                liquefier.getInputInventory().setItemDirect(0, SpawnerModule.EXPERIENCE_CRYSTAL_BLOCK.stack(1500));
                liquefier.getUpgrades().addItems(SpawnerModule.EXPERIENCE_DIFFERENTIATION_CARD.stack());
                liquefier.getStorage().setStack(ExperienceLiquefierBlockEntity.TANK_SLOT,
                        new GenericStack(AEFluidKey.of(ExperienceFluids.SOURCE.get()), 12 * AEFluidKey.AMOUNT_BUCKET));
                liquefier.toggleExportToNetwork();
                liquefier.getOutputSides().clear();
                return true;
            }
            return false;
        }, "gui_experience_liquefier");
        // The fluid as a block
        onServer(srv -> {
            srv.overworld().setBlockAndUpdate(player(srv).blockPosition().offset(0, 0, -4),
                    SpawnerModule.EXPERIENCE_FLUID_BLOCK.get().defaultBlockState());
            player(srv).teleportTo(srv.overworld(), player(srv).getX(), player(srv).getY() + 1.5,
                    player(srv).getZ() - 1,
                    Set.of(), 180, 45);
            return null;
        });
        waitTicks(40);
        screenshot("experience_fluid");
    }

    /**
     * Picks a recipe of a data pack from the list of the matter condenser.
     */
    private static void condenser(BlockPos startPos) {
        var pos = new AtomicReference<BlockPos>();
        openGuiAt(startPos, be -> {
            if (be instanceof CondenserBlockEntity condenser) {
                pos.set(condenser.getBlockPos());
                condenser.getSelection().select(ResourceLocation.parse("ae2_playtest:condenser_nether_star"));
                return true;
            }
            return false;
        }, "gui_condenser");
        rightClick(pos.get());
        clickButton(">");
        screenshot("gui_condenser_outputs");
        closeScreen();

        if (FabricLoader.getInstance().isModLoaded("jei")) {
            onClient(mc -> {
                mc.setScreen(new InventoryScreen(mc.player));
                JeiPlaytestPlugin.openRecipesFor(new ItemStack(Items.NETHER_STAR));
                return null;
            });
            waitTicks(20);
            screenshot("recipes_condenser_data_pack");
            closeScreen();
        }
    }

    /**
     * Steps to run, from
     * {@code -PplaytestSteps=showcase,area_overlay,terminal,drive,sky_stone,wireless,knife,config,worn,events,keys,probe,resources,recipes,plots,<plot id>}.
     * All by default.
     */
    /**
     * Mob souls and the Soul Altar. Needs -Pruntime_occultism=true.
     */
    private static void extendedCrafting() {
        var origin = onServer(srv -> {
            var level = srv.overworld();
            var pos = new BlockPos(60, level.getMinBuildHeight() + 5, 80);
            var x = 0;
            for (var block : CraftingAssemblers.blocks().values()) {
                level.setBlockAndUpdate(pos.offset(x, -1, 0), AEBlocks.CREATIVE_ENERGY_CELL.block()
                        .defaultBlockState());
                level.setBlockAndUpdate(pos.offset(x++, 0, 0), block.block().defaultBlockState());
            }
            player(srv).teleportTo(level, pos.getX() + 4.5, pos.getY() + 1, pos.getZ() - 4, Set.of(), 0, 25);
            return pos;
        });
        waitTicks(60);
        screenshot("extended_crafting_assemblers");
        openGuiAt(origin, be -> be instanceof CraftingAssemblerBlockEntity assembler
                && assembler.machine().hasCatalyst(), "gui_assembler_quantum_compressor");
        openGuiAt(origin, be -> be instanceof CraftingAssemblerBlockEntity assembler
                && !assembler.machine().hasCatalyst(), "gui_assembler_basic_table");
    }

    /** Chemicals in a terminal, the blocks and screens, and the pages in JEI. */
    private static void mekanism() {
        var origin = onServer(srv -> {
            var level = srv.overworld();
            var pos = new BlockPos(60, level.getMinBuildHeight() + 4, 120);
            var plot = new Plot(AppEng.makeId("playtest_mekanism"));
            plot.creativeEnergyCell("0 0 0");
            plot.cable("1 0 0");
            plot.part("1 0 0", Direction.NORTH, AEParts.TERMINAL);
            plot.block("2 0 0", AEBlocks.DRIVE);
            plot.block("3 0 0", MekanismContent.providerBlock());
            plot.cable("4 0 0");
            plot.part("4 0 0", Direction.NORTH, MekanismContent.providerPart());
            plot.cable("4 1 0");
            plot.part("4 1 0", Direction.NORTH, MekanismContent.p2pTunnel());
            plot.block("5 0 0", MultiplierModule.crafter());
            for (int i = 0; i < 4; i++) {
                plot.block(new BlockPos(i, 1, 1), MultiplierModule.multipliers().get(i));
                plot.block(new BlockPos(i, 2, 1), MultiplierModule.processors().get(i));
            }
            plot.build(level, player(srv), pos);
            var cells = ((DriveBlockEntity) level.getBlockEntity(pos.offset(2, 0, 0))).getInternalInventory();
            ChemicalCells.cells().stream().limit(10).forEach(cell -> cells.addItems(cell.typelessCell().stack()));
            var chemicals = StorageCells.getCellInventory(cells.getStackInSlot(4), null);
            var amount = 500L;
            for (var chemical : MekanismAPI.CHEMICAL_REGISTRY) {
                var key = ChemicalKey.of(chemical);
                if (key != null) {
                    chemicals.insert(key, amount, Actionable.MODULATE, new BaseActionSource());
                    amount += 750;
                }
            }
            chemicals.persist();
            var inventory = player(srv).getInventory();
            inventory.clearContent();
            for (var cell : ChemicalCells.cells()) {
                inventory.add(cell.portableCell().stack());
            }
            return pos;
        });
        waitTicks(60);
        onServer(srv -> {
            player(srv).teleportTo(srv.overworld(), origin.getX() + 2.5, origin.getY() + 1, origin.getZ() - 3.5,
                    Set.of(), 0, 10);
            return null;
        });
        waitTicks(40);
        screenshot("mekanism_blocks");
        onServer(srv -> lookFrom(srv, origin.getX() + 1.5, 0.1, origin.getZ() - 1.6, 0, 0));
        waitTicks(20);
        rightClick(origin.offset(1, 0, 0));
        screenshot("gui_terminal_with_chemicals");
        closeScreen();
        openGuiAt(origin, be -> be instanceof DriveBlockEntity, "gui_drive_chemical_cells");
        openGuiAt(origin, be -> be instanceof MekanisticPatternProviderBlockEntity, "gui_mekanistic_provider");
        openGuiAt(origin, be -> {
            if (!(be instanceof CrystalCraftingBlockEntity machine)) {
                return false;
            }
            machine.grid().setItemDirect(4, new ItemStack(Items.OAK_LOG));
            return true;
        }, "gui_crystal_crafting");
        // Those behind are only reached with the ones in front gone
        onServer(srv -> {
            for (int x = 0; x <= 5; x++) {
                srv.overworld().setBlockAndUpdate(origin.offset(x, 0, 0), Blocks.AIR.defaultBlockState());
                srv.overworld().setBlockAndUpdate(origin.offset(x, 1, 0), Blocks.AIR.defaultBlockState());
            }
            return null;
        });
        openGuiAt(origin, be -> {
            if (!(be instanceof CrystalMultiplierBlockEntity machine) || machine.tier() != MultiplierTier.ULTIMATE) {
                return false;
            }
            machine.getInternalInventory().setItemDirect(0, AEItems.FLUIX_CRYSTAL.stack(64));
            return true;
        }, "gui_crystal_multiplier");
        openGuiAt(origin, be -> {
            if (!(be instanceof CrystalProcessingBlockEntity machine) || machine.tier() != MultiplierTier.BASIC) {
                return false;
            }
            machine.getInternalInventory().setItemDirect(0, new ItemStack(Items.GOLD_INGOT, 16));
            return true;
        }, "gui_crystal_processing");
        onServer(srv -> {
            var stack = ChemicalCells.cells().get(4).portableCell().stack();
            ((PortableCellItem) stack.getItem()).injectAEPower(stack, 100000, Actionable.MODULATE);
            StorageCells.getCellInventory(stack, null).insert(
                    ChemicalKey.of(MekanismAPI.CHEMICAL_REGISTRY
                            .get(ResourceLocation.fromNamespaceAndPath("mekanism", "hydrogen"))),
                    1234567, Actionable.MODULATE, new BaseActionSource());
            player(srv).getInventory().selected = 0;
            player(srv).setItemInHand(InteractionHand.MAIN_HAND, stack);
            player(srv).teleportTo(srv.overworld(), origin.getX() + 2.5, origin.getY() + 1, origin.getZ() - 12,
                    Set.of(),
                    180, 0);
            return null;
        });
        onClient(mc -> {
            mc.player.getInventory().selected = 0;
            return null;
        });
        waitTicks(20);
        onClient(mc -> {
            KeyMapping.click(InputConstants.Type.MOUSE.getOrCreate(GLFW.GLFW_MOUSE_BUTTON_RIGHT));
            return null;
        });
        waitTicks(40);
        screenshot("gui_portable_chemical_cell");
        closeScreen();
        if (FabricLoader.getInstance().isModLoaded("jei")) {
            for (var name : List.of("crystal_multiplication", "crystal_processing")) {
                onClient(mc -> {
                    mc.setScreen(new InventoryScreen(mc.player));
                    return null;
                });
                waitTicks(20);
                onClient(mc -> {
                    JeiPlaytestPlugin.getTypes().stream().filter(type -> type.getUid().getPath().equals(name))
                            .forEach(JeiPlaytestPlugin::open);
                    return null;
                });
                waitTicks(20);
                screenshot("jei_" + name);
                closeScreen();
            }
        }
    }

    /** Each mod opens its menus in its own way: see mixins.mekanismoccultism. */
    private static void mekanismOccultism() {
        var origin = onServer(srv -> {
            var level = srv.overworld();
            var pos = new BlockPos(60, level.getMinBuildHeight() + 5, 160);
            level.setBlockAndUpdate(pos, BuiltInRegistries.BLOCK
                    .get(ResourceLocation.fromNamespaceAndPath("mekanism", "personal_barrel")).defaultBlockState());
            level.setBlockAndUpdate(pos.offset(-2, 0, 0), BuiltInRegistries.BLOCK
                    .get(ResourceLocation.fromNamespaceAndPath("mekanism", "basic_chemical_tank")).defaultBlockState());
            level.setBlockAndUpdate(pos.offset(2, 0, 0), BuiltInRegistries.BLOCK
                    .get(ResourceLocation.fromNamespaceAndPath("occultism", "storage_controller")).defaultBlockState());
            return pos;
        });
        onServer(srv -> {
            player(srv).teleportTo(srv.overworld(), origin.getX() + 1.5, origin.getY() + 1, origin.getZ() - 3, Set.of(),
                    0, 25);
            return null;
        });
        waitTicks(40);
        screenshot("mekanism_occultism_blocks");
        openGuiAt(origin, be -> be.getBlockPos().equals(origin), "gui_personal_barrel");
        openGuiAt(origin, be -> be.getBlockPos().equals(origin.offset(-2, 0, 0)), "gui_chemical_tank");
        openGuiAt(origin, be -> be.getBlockPos().equals(origin.offset(2, 0, 0)), "gui_storage_actuator");
    }

    private static void agriculture() {
        var origin = onServer(srv -> new BlockPos(60, srv.overworld().getMinBuildHeight() + 5, 40));
        onServer(srv -> {
            var level = srv.overworld();
            player(srv).teleportTo(level, origin.getX() + 1.5, origin.getY() + 1, origin.getZ() - 2.5, Set.of(), 0, 25);
            for (var x = 0; x <= 3; x++) {
                level.setBlockAndUpdate(origin.offset(x, -1, 0), AEBlocks.CREATIVE_ENERGY_CELL.block()
                        .defaultBlockState());
            }
            level.setBlockAndUpdate(origin, AgricultureModule.cropChamber().block().defaultBlockState());
            level.setBlockAndUpdate(origin.offset(2, 0, 0),
                    AgricultureModule.biomaterialChamber().block().defaultBlockState());
            return null;
        });
        waitTicks(60);
        openGuiAt(origin, be -> {
            if (!(be instanceof CropChamberBlockEntity chamber)) {
                return false;
            }
            chamber.waterTank().insert(0, AEFluidKey.of(Fluids.WATER), 20L * AEFluidKey.AMOUNT_BUCKET,
                    Actionable.MODULATE);
            chamber.template().setItemDirect(0, new ItemStack(BuiltInRegistries.ITEM
                    .get(ResourceLocation.fromNamespaceAndPath("mysticalagriculture", "diamond_seeds"))));
            chamber.getUpgrades().addItems(AgricultureModule.amplificationCard().stack());
            chamber.getUpgrades().addItems(AEItems.SPEED_CARD.stack());
            return true;
        }, "gui_crop_assembly_chamber");
        openGuiAt(origin.offset(2, 0, 0), be -> {
            if (!(be instanceof BiomaterialChamberBlockEntity chamber)) {
                return false;
            }
            chamber.template().setItemDirect(0, new ItemStack(Items.MOOSHROOM_SPAWN_EGG));
            chamber.setPushesToSides(true);
            return true;
        }, "gui_biomaterial_synthesis_chamber");
        onServer(srv -> {
            player(srv).teleportTo(srv.overworld(), origin.getX() + 1.5, origin.getY() + 1, origin.getZ() - 2.5,
                    Set.of(), 0, 25);
            return null;
        });
        waitTicks(40);
        screenshot("agriculture_chambers");
        onServer(srv -> {
            player(srv).teleportTo(srv.overworld(), origin.getX() + 0.5, origin.getY() + 0.1, origin.getZ() - 1.3,
                    Set.of(), 0, 45);
            return null;
        });
        waitTicks(20);
        screenshot("agriculture_chamber_close");
        if (FabricLoader.getInstance().isModLoaded("jei")) {
            for (var name : List.of("crop_assembly_chamber", "biomaterial_synthesis_chamber")) {
                onClient(mc -> {
                    mc.setScreen(new InventoryScreen(mc.player));
                    return null;
                });
                waitTicks(20);
                onClient(mc -> {
                    JeiPlaytestPlugin.getTypes().stream().filter(type -> type.getUid().getPath().equals(name))
                            .forEach(JeiPlaytestPlugin::open);
                    return null;
                });
                waitTicks(20);
                screenshot("jei_" + name);
                closeScreen();
            }
        }
    }

    private static void occultism() {
        var origin = onServer(srv -> {
            var level = srv.overworld();
            var pos = new BlockPos(60, level.getMinBuildHeight() + 4, 0);
            var plot = new Plot(AppEng.makeId("playtest_occultism"));
            plot.creativeEnergyCell("1 0 0");
            plot.block("0 0 0", OccultismContent.SOUL_ALTAR);
            plot.cable("2 0 0");
            plot.part("2 0 0", Direction.NORTH, AEParts.TERMINAL);
            plot.block("3 0 0", AEBlocks.DRIVE);
            plot.block("5 0 0", AEBlocks.CRAFTING_STORAGE_64K);
            plot.block("5 1 0", AEBlocks.CRAFTING_ACCELERATOR);
            plot.block("4 0 0", OccultismContent.RITUAL_CHAMBERS.get(ChamberTier.EMPTY));
            for (var tier : ChamberTier.values()) {
                plot.block(new BlockPos(tier.ordinal(), 1, 1), OccultismContent.RITUAL_CHAMBERS.get(tier));
            }
            plot.block("6 0 0", OccultismContent.SUMMONER);
            plot.block("7 0 0", OccultismContent.SOUL_EMITTER);
            plot.block("8 0 0", OccultismContent.SUMMON_ANCHOR);
            plot.block("7 1 0", OccultismContent.RITUAL_TERMINAL);
            plot.build(level, player(srv), pos);
            for (int i = 0; i < 14; i++) {
                level.setBlockAndUpdate(pos.offset(-1 - i % 5, 0, -i / 5), OccultismContent.ANIMA_GLYPH.get()
                        .defaultBlockState().setValue(ChalkGlyphBlock.SIGN, i));
            }
            var cells = ((DriveBlockEntity) level.getBlockEntity(pos.offset(3, 0, 0))).getInternalInventory();
            OccultismContent.CELLS.values().forEach(cell -> cells.addItems(cell.stack()));
            var souls = StorageCells.getCellInventory(cells.getStackInSlot(0), null);
            for (var type : List.of(EntityType.PIG, EntityType.ZOMBIE, EntityType.VILLAGER, EntityType.ENDERMAN,
                    EntityType.GHAST, EntityType.BEE, EntityType.HORSE, EntityType.SLIME, EntityType.SPIDER,
                    EntityType.SQUID, EntityType.IRON_GOLEM, EntityType.WARDEN)) {
                souls.insert(MobSoulKey.of(type), 1 + type.toString().length(), Actionable.MODULATE,
                        new BaseActionSource());
            }
            souls.persist();
            var inventory = player(srv).getInventory();
            inventory.clearContent();
            var slot = 9;
            for (var item : BuiltInRegistries.ITEM) {
                var id = BuiltInRegistries.ITEM.getKey(item);
                if (id.getNamespace().equals(AppEng.MOD_ID) && id.getPath()
                        .matches(
                                ".*(anima|soul_reliquary|reliquary_card|soul_designator|ritual_chamber|thaumaturgic_card|mob_soul|spirit_quartz|summoner|summon_anchor|soul_emitter|ritual_terminal|iesnium_alloy).*")) {
                    inventory.setItem(slot++, new ItemStack(item));
                }
            }
            return pos;
        });
        waitTicks(60);
        onServer(srv -> {
            player(srv).teleportTo(srv.overworld(), origin.getX() + 0.5, origin.getY() + 2, origin.getZ() - 4,
                    Set.of(), 0, 35);
            return null;
        });
        waitTicks(20);
        screenshot("occultism");

        openGuiAt(origin, be -> {
            if (be instanceof SoulAltarBlockEntity altar) {
                altar.getConfig().setStack(0, new GenericStack(MobSoulKey.of(EntityType.PIG), 1));
                altar.getConfig().setStack(1, new GenericStack(MobSoulKey.of(EntityType.ZOMBIE), 1));
                altar.setTagFilter("minecraft:undead & !minecraft:skeletons");
                altar.getUpgrades().addItems(OccultismContent.RANGE_CARD.stack());
                return true;
            }
            return false;
        }, "gui_soul_altar", () -> onClient(mc -> {
            AltarRangeView.setShown(origin, true);
            return null;
        }));
        onServer(srv -> {
            player(srv).teleportTo(srv.overworld(), origin.getX() + 0.5, origin.getY() + 6, origin.getZ() - 14,
                    Set.of(), 0, 25);
            return null;
        });
        waitTicks(40);
        screenshot("occultism_range");
        onClient(mc -> {
            AltarRangeView.setShown(origin, false);
            return null;
        });

        onServer(srv -> {
            player(srv).teleportTo(srv.overworld(), origin.getX() + 2.5, origin.getY() + 0.1, origin.getZ() - 1.6,
                    Set.of(), 0, 0);
            return null;
        });
        waitTicks(20);
        rightClick(origin.offset(2, 0, 0));
        screenshot("gui_mob_souls_terminal");
        closeScreen();

        onServer(srv -> {
            player(srv).teleportTo(srv.overworld(), origin.getX() + 2.5, origin.getY() + 1, origin.getZ() - 3,
                    Set.of(), 0, 10);
            return null;
        });
        waitTicks(20);
        screenshot("ritual_chambers");
        var chamberPos = origin.offset(4, 0, 0);
        openGuiAt(chamberPos, be -> {
            if (!(be instanceof RitualChamberBlockEntity chamber)) {
                return false;
            }
            for (var part : chamber.getProgress(ChamberLine.CRAFT)) {
                var icon = part.material().icon().toStack();
                chamber.getInternalInventory().addItems(part.material().chalk() ? icon : icon.copyWithCount(3));
            }
            return true;
        }, "gui_ritual_chamber");
        openGuiAt(chamberPos.offset(-2, 1, 1), be -> be instanceof RitualChamberBlockEntity chamber
                && chamber.getTier() == ChamberTier.DJINNI
                && chamber.getUpgrades().addItems(OccultismContent.CELERITY_CARD.stack()).isEmpty(),
                "gui_ritual_chamber_djinni");
        openGuiAt(chamberPos, be -> {
            if (!(be instanceof RitualChamberBlockEntity chamber)) {
                return false;
            }
            for (var part : chamber.getProgress(ChamberLine.SUMMON)) {
                var icon = part.material().icon().toStack();
                for (var i = 0; i < 3; i++) {
                    chamber.getInternalInventory()
                            .addItems(part.material().chalk() ? icon.copy() : icon.copyWithCount(4));
                }
            }
            chamber.advance(ChamberLine.CRAFT);
            return true;
        }, "gui_ritual_chamber_evolving");
        waitTicks(120);
        onServer(srv -> {
            if (srv.overworld().getBlockEntity(chamberPos) instanceof RitualChamberBlockEntity chamber) {
                chamber.advance(ChamberLine.SUMMON);
            }
            if (srv.overworld().getBlockEntity(origin.offset(6, 0, 0)) instanceof SummonerBlockEntity summoner) {
                summoner.keep(SummonTarget.ofSoul(EntityType.PIG), 2, null);
            }
            return null;
        });
        openGuiAt(origin.offset(6, 0, 0), be -> be instanceof SummonerBlockEntity summoner
                && summoner.toggleAnchor(origin.offset(8, 0, 0)), "gui_summoner", () -> {
                    waitTicks(30);
                    onClient(mc -> {
                        var screen = (SummonerScreen) mc.screen;
                        var entries = screen.getMenu().entries.list();
                        var last = Math.min(entries.size(), 36) - 1;
                        screen.mouseClicked(screen.getGuiLeft() + 16 + last % 9 * 18,
                                screen.getGuiTop() + 27 + last / 9 * 18,
                                0);
                        return null;
                    });
                    waitTicks(5);
                    screenshot("gui_summoner_selected");
                });
        openGuiAt(origin.offset(7, 0, 0), be -> {
            if (be instanceof SoulEmitterBlockEntity emitter) {
                emitter.getConfig().setStack(0, new GenericStack(MobSoulKey.of(EntityType.PIG), 1));
                return true;
            }
            return false;
        }, "gui_soul_emitter");
        openGuiAt(origin.offset(7, 1, 0), be -> be instanceof RitualTerminalBlockEntity, "gui_ritual_terminal");
        onServer(srv -> {
            player(srv).teleportTo(srv.overworld(), origin.getX() + 7.5, origin.getY() + 1.5, origin.getZ() - 4,
                    Set.of(),
                    0, 20);
            return null;
        });
        waitTicks(20);
        screenshot("summoner");
        infusions(origin);
        spiritMachines(origin.offset(0, 0, 60));
        conclave(origin.offset(0, 0, 120));
        spiritViewers(origin.offset(0, 0, 120));
    }

    /**
     * What the tooltip mod, JEI, the Dictionary of Spirits and the advancements show, and the Spirit Geode.
     */
    private static void spiritViewers(BlockPos origin) {
        for (var machine : List.of("altar", "summoner", "warden")) {
            var x = 50 + 2 * List.of("altar", "summoner", "warden").indexOf(machine);
            onServer(srv -> {
                player(srv).teleportTo(srv.overworld(), origin.getX() + x + 0.5, origin.getY(), origin.getZ() - 2,
                        Set.of(), 0, 5);
                return null;
            });
            waitTicks(30);
            screenshot("tooltip_" + machine);
        }

        var geode = origin.offset(60, 0, 0);
        onServer(srv -> {
            var level = srv.overworld();
            level.setBlockAndUpdate(geode.below(), Blocks.SOUL_SAND.defaultBlockState());
            level.setBlockAndUpdate(geode, OccultismContent.SPIRIT_GEODE.block().defaultBlockState());
            var stage = 0;
            for (var side : List.of(Direction.UP, Direction.NORTH, Direction.WEST, Direction.EAST)) {
                for (var i = stage++; i < OccultismContent.SPIRIT_QUARTZ_STAGES.size(); i++) {
                    SpiritGeodeBlock.grow(level, geode, side);
                }
            }
            player(srv).teleportTo(level, geode.getX() + 2, geode.getY() + 1, geode.getZ() - 1.5, Set.of(), 50, 40);
            return null;
        });
        waitTicks(40);
        screenshot("spirit_geode");

        if (FabricLoader.getInstance().isModLoaded("jei")) {
            for (var stack : List.of(OccultismContent.ANIMA_ALLOY.stack(), OccultismContent.SPIRIT_QUARTZ.stack())) {
                onClient(mc -> {
                    mc.setScreen(new InventoryScreen(mc.player));
                    JeiPlaytestPlugin.openRecipesFor(stack);
                    return null;
                });
                waitTicks(20);
                screenshot("recipes_" + BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath());
                closeScreen();
            }
            onClient(mc -> {
                mc.setScreen(new InventoryScreen(mc.player));
                JeiPlaytestPlugin.getTypes().stream().filter(type -> type.getUid().getPath().equals("chamber_levels"))
                        .forEach(JeiPlaytestPlugin::open);
                return null;
            });
            waitTicks(20);
            screenshot("recipes_chamber_levels");
            closeScreen();
        }

        onServer(srv -> {
            BookPlaytest.unlockAll(player(srv));
            return null;
        });
        waitTicks(20);
        onClient(mc -> {
            BookPlaytest.openCategory();
            return null;
        });
        waitTicks(20);
        screenshot("book_category");
        closeScreen();
        for (var entry : List.of("intro", "foliot", "conclave", "spirit_mill", "ascension_seal_djinni", "anima_alloy",
                "spirit_quartz")) {
            onClient(mc -> {
                BookPlaytest.openEntry(entry, 0);
                return null;
            });
            waitTicks(10);
            screenshot("book_" + entry);
            onClient(mc -> {
                mc.setScreen(null);
                return null;
            });
        }

        command("advancement grant @a from ae2:occultism/root");
        waitTicks(10);
        onClient(mc -> {
            var advancements = mc.getConnection().getAdvancements();
            advancements.setSelectedTab(advancements.get(AppEng.makeId("occultism/root")), true);
            mc.setScreen(new AdvancementsScreen(advancements));
            return null;
        });
        waitTicks(10);
        screenshot("advancements");
        closeScreen();
    }

    private static void spiritMachines(BlockPos origin) {
        onServer(srv -> {
            var level = srv.overworld();
            var plot = new Plot(AppEng.makeId("playtest_spirit_machines"));
            for (var kind : SpiritMachineKind.values()) {
                plot.block(new BlockPos(kind.ordinal(), 0, 0), OccultismContent.SPIRIT_MACHINES.get(kind));
            }
            plot.creativeEnergyCell("4 0 0");
            plot.block("4 1 0", AEBlocks.DRIVE);
            plot.block("5 0 0", OccultismContent.LAMP_WARDEN);
            plot.block("6 0 0", BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("occultism",
                    "dimensional_mineshaft")));
            plot.block("5 1 0", BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("occultism",
                    "dimensional_mineshaft")));
            plot.build(level, player(srv), origin);
            var cells = ((DriveBlockEntity) level.getBlockEntity(origin.offset(4, 1, 0))).getInternalInventory();
            cells.addItems(AEItems.ITEM_CELL_64K.stack());
            var storage = StorageCells.getCellInventory(cells.getStackInSlot(0), null);
            storage.insert(AEItemKey.of(Items.COBBLESTONE), 100000, Actionable.MODULATE, new BaseActionSource());
            var lamp = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("occultism",
                    "miner_marid_master")));
            lamp.setDamageValue(lamp.getMaxDamage() / 3);
            storage.insert(AEItemKey.of(lamp), 1, Actionable.MODULATE, new BaseActionSource());
            storage.persist();
            var tiers = List.of(ChamberTier.FOLIOT, ChamberTier.DJINNI, ChamberTier.AFRIT, ChamberTier.MARID);
            for (var kind : SpiritMachineKind.values()) {
                if (level.getBlockEntity(origin.offset(kind.ordinal(), 0, 0)) instanceof SpiritMachineBlockEntity be) {
                    be.setSpirit(CapturedSpirit.of(tiers.get(kind.ordinal()), ""));
                    if (kind == SpiritMachineKind.FURNACE) {
                        be.getConfig().setStack(0, new GenericStack(AEItemKey.of(Items.COBBLESTONE), 1));
                        be.setOutputMode(SpiritMachineBlockEntity.Output.NETWORK);
                    }
                }
            }
            player(srv).teleportTo(level, origin.getX() + 2, origin.getY() + 1, origin.getZ() - 3, Set.of(), 0, 25);
            return null;
        });
        waitTicks(80);
        screenshot("spirit_machines");
        openGuiAt(origin, be -> be instanceof SpiritMachineBlockEntity machine
                && machine.getKind() == SpiritMachineKind.FURNACE, "gui_spirit_furnace");
        openGuiAt(origin, be -> be instanceof SpiritMachineBlockEntity machine
                && machine.getKind() == SpiritMachineKind.TRADER, "gui_spirit_trader");
        openGuiAt(origin, LampWardenBlockEntity.class::isInstance, "gui_lamp_warden");
    }

    /**
     * The six demons, the seals on the machines, and the ethereal cables with the Third Eye.
     */
    private static void conclave(BlockPos origin) {
        onServer(srv -> {
            var level = srv.overworld();
            var plot = new Plot(AppEng.makeId("playtest_conclave"));
            for (var demon : Demon.values()) {
                var throne = new BlockPos(demon.ordinal() * 8, 0, 0);
                var altar = ConclaveAltar.of(demon);
                for (var pos : BlockPos.betweenClosed(throne.offset(-altar.getRadius(), -1, -altar.getRadius()),
                        throne.offset(altar.getRadius(), -1, altar.getRadius()))) {
                    plot.block(pos.immutable(), OccultismContent.CONCLAVE_STONE);
                }
                for (var column : altar.getColumns()) {
                    for (var y = 0; y < altar.getColumnHeight(); y++) {
                        plot.block(throne.offset(column).above(y), OccultismContent.CONCLAVE_PILLAR);
                    }
                    plot.blockState(throne.offset(column).above(altar.getColumnHeight()),
                            Blocks.PURPLE_CANDLE.defaultBlockState().setValue(CandleBlock.LIT, true));
                }
                plot.block(throne, OccultismContent.CONCLAVE_THRONE);
                plot.creativeEnergyCell(throne.south());
            }
            var x = 50;
            for (var tier : List.of(ChamberTier.FOLIOT, ChamberTier.DJINNI, ChamberTier.AFRIT, ChamberTier.MARID)) {
                var y = tier.ordinal() - 1;
                plot.blockState(new BlockPos(x, y, 0), OccultismContent.SOUL_ALTAR.block().defaultBlockState()
                        .setValue(Ascension.PROPERTY, tier));
                plot.blockState(new BlockPos(x + 2, y, 0), OccultismContent.SUMMONER.block().defaultBlockState()
                        .setValue(Ascension.PROPERTY, tier));
                plot.blockState(new BlockPos(x + 4, y, 0), OccultismContent.LAMP_WARDEN.block().defaultBlockState()
                        .setValue(Ascension.PROPERTY, tier));
            }
            for (var i = 0; i < 4; i++) {
                plot.block(new BlockPos(x + 6 + i, 0, 0), OccultismContent.ETHEREAL_CABLE);
                plot.block(new BlockPos(x + 6 + i, 2, 0), OccultismContent.DENSE_ETHEREAL_CABLE);
            }
            plot.block(new BlockPos(x + 7, 1, 0), AEBlocks.INTERFACE);
            plot.creativeEnergyCell(new BlockPos(x + 9, 1, 0));
            plot.build(level, player(srv), origin);
            for (var demon : Demon.values()) {
                if (level.getBlockEntity(
                        origin.offset(demon.ordinal() * 8, 0, 0)) instanceof ConclaveThroneBlockEntity throne) {
                    var data = throne.saveWithoutMetadata(level.registryAccess());
                    data.put("sigil", OccultismContent.SIGILS.get(demon).stack().save(level.registryAccess()));
                    data.putString("pact", demon.getId());
                    data.putLong("nextTribute", level.getGameTime() + 100000);
                    data.putString("whim", EntityType.getKey(demon.getTheme().getFirst()).toString());
                    throne.loadTag(data, level.registryAccess());
                    throne.markForUpdate();
                }
            }
            return null;
        });
        for (var demon : Demon.values()) {
            onServer(srv -> {
                player(srv).teleportTo(srv.overworld(), origin.getX() + demon.ordinal() * 8 + 3, origin.getY() + 1.5,
                        origin.getZ() - 4.5, Set.of(), 27, 5);
                return null;
            });
            waitTicks(45);
            screenshot("conclave_" + demon.getId());
        }
        var bune = origin.offset(Demon.BUNE.ordinal() * 8, 0, 0);
        openGuiAt(origin, be -> be instanceof ConclaveThroneBlockEntity && be.getBlockPos().equals(bune),
                "gui_conclave_pact");
        onServer(srv -> {
            if (srv.overworld().getBlockEntity(bune) instanceof ConclaveThroneBlockEntity throne) {
                throne.dismiss();
            }
            return null;
        });
        waitTicks(5);
        openGuiAt(origin, be -> be instanceof ConclaveThroneBlockEntity && be.getBlockPos().equals(bune),
                "gui_conclave_sigil");
        onServer(srv -> {
            player(srv).addEffect(new MobEffectInstance(BuiltInRegistries.MOB_EFFECT
                    .getHolder(ResourceLocation.fromNamespaceAndPath("occultism", "third_eye")).orElseThrow(), 2000));
            player(srv).teleportTo(srv.overworld(), origin.getX() + 55, origin.getY() + 1, origin.getZ() - 5, Set.of(),
                    0, 5);
            return null;
        });
        waitTicks(60);
        screenshot("ascension_and_cables");
        onServer(srv -> {
            player(srv).removeAllEffects();
            return null;
        });
        waitTicks(40);
        screenshot("cables_without_eye");
    }

    /**
     * The tooltips of all infusions, and the Otherworld with and without the filter of the Third Eye.
     */
    private static void infusions(BlockPos origin) {
        var gear = Map.of(RitualInfusion.THIRD_EYE_HELM, Items.IRON_HELMET, RitualInfusion.ETHEREAL_BOOTS,
                Items.IRON_BOOTS, RitualInfusion.BOUND_TOOL, Items.IRON_PICKAXE, RitualInfusion.ANIMA_BOW, Items.BOW,
                RitualInfusion.REAPING_BLADE, Items.IRON_SWORD, RitualInfusion.SMELTING_TOOL, Items.IRON_SHOVEL,
                RitualInfusion.SOUL_AEGIS, Items.IRON_CHESTPLATE, RitualInfusion.GATHERING_GREAVES,
                Items.IRON_LEGGINGS);
        for (var column : List.of(0, 1)) {
            onClient(mc -> {
                mc.setScreen(new Screen(Component.empty()) {
                    @Override
                    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
                        super.render(graphics, mouseX, mouseY, partialTick);
                        for (var infusion : RitualInfusion.values()) {
                            if (infusion.ordinal() % 2 != column) {
                                continue;
                            }
                            var stack = infusion.applyTo(new ItemStack(gear.get(infusion)));
                            if (infusion.ordinal() % 2 == 1) {
                                stack.set(RitualInfusion.LINK, GlobalPos.of(mc.level.dimension(), origin));
                            }
                            var y = 20 + infusion.ordinal() / 2 * 55;
                            graphics.renderComponentTooltip(font,
                                    getTooltipFromItem(mc, stack).stream().limit(5).toList(),
                                    0, y);
                        }
                        graphics.renderItem(OccultismContent.SOLOMONIC_BRASS.stack(), width - 20, 2);
                    }
                });
                return null;
            });
            waitTicks(10);
            screenshot("infusion_tooltips_" + column);
            closeScreen();
        }
        command("gamemode survival @a");

        for (var helm : List.of(true, false)) {
            onServer(srv -> {
                var player = player(srv);
                player.removeAllEffects();
                player.setNoGravity(true);
                if (helm) {
                    ModonomiconAPI.get().getMultiblock(AppEng.makeId("anima_marid")).place(srv.overworld(),
                            origin.offset(7, 0, -18), Rotation.NONE);
                    player.setItemSlot(EquipmentSlot.HEAD,
                            RitualInfusion.THIRD_EYE_HELM.applyTo(new ItemStack(Items.IRON_HELMET)));
                } else {
                    player.setItemSlot(EquipmentSlot.HEAD, ItemStack.EMPTY);
                    player.addEffect(new MobEffectInstance(BuiltInRegistries.MOB_EFFECT
                            .getHolder(ResourceLocation.fromNamespaceAndPath("occultism", "third_eye")).orElseThrow(),
                            600));
                }
                player.teleportTo(srv.overworld(), origin.getX() + 7.5, origin.getY() + 12, origin.getZ() - 31,
                        Set.of(), 0, 45);
                return null;
            });
            waitTicks(50);
            screenshot(helm ? "third_eye_helm" : "third_eye_datura");
            onClient(mc -> {
                mc.setScreen(new InventoryScreen(mc.player));
                return null;
            });
            waitTicks(10);
            screenshot(helm ? "third_eye_helm_inventory" : "third_eye_datura_inventory");
            closeScreen();
        }
        onServer(srv -> {
            player(srv).removeAllEffects();
            player(srv).setNoGravity(false);
            return null;
        });
    }

    private static boolean step(String name) {
        var steps = System.getProperty("ae2.playtest.steps", "").trim();
        return steps.isEmpty() || Set.of(steps.split(",")).contains(name);
    }

    private static IOverlayDataSource showAreaOverlay(Minecraft minecraft) {
        var level = minecraft.level;
        var pos = new BlockPos(0, level.getMinBuildHeight() + 4, 0);
        var source = new IOverlayDataSource() {
            @Override
            public Set<ChunkPos> getOverlayChunks() {
                return Set.of(new ChunkPos(0, 0), new ChunkPos(-1, 0), new ChunkPos(0, -1), new ChunkPos(-1, -1),
                        new ChunkPos(1, 0));
            }

            @Override
            public BlockEntity getOverlayBlockEntity() {
                return level.getBlockEntity(pos);
            }

            @Override
            public DimensionalBlockPos getOverlaySourceLocation() {
                return new DimensionalBlockPos(level, pos);
            }

            @Override
            public int getOverlayColor() {
                return 0x80FF6020;
            }
        };
        OverlayManager.getInstance().showArea(source);
        return source;
    }

    private static Object lookFrom(MinecraftServer server, double x, double dy, double z, float yaw, float pitch) {
        var level = server.overworld();
        var player = player(server);
        player.teleportTo(level, x, level.getMinBuildHeight() + 4 + dy, z, Set.of(), yaw, pitch);
        return Boolean.TRUE;
    }

    private static Object buildShowcase(MinecraftServer server) {
        var level = server.overworld();
        int y = level.getMinBuildHeight() + 4;
        for (int x = -10; x <= 10; x++) {
            for (int z = -8; z <= 8; z++) {
                level.setBlockAndUpdate(new BlockPos(x, y - 1, z), Blocks.SMOOTH_STONE.defaultBlockState());
                for (int dy = 0; dy < 6; dy++) {
                    level.setBlockAndUpdate(new BlockPos(x, y + dy, z), Blocks.AIR.defaultBlockState());
                }
            }
        }
        level.setBlockAndUpdate(new BlockPos(-7, y, 0), AEBlocks.CREATIVE_ENERGY_CELL.block().defaultBlockState());
        level.setBlockAndUpdate(new BlockPos(-6, y, 0), AEBlocks.CONTROLLER.block().defaultBlockState());

        // Cables: glass (fluix), covered (red), smart (blue), dense smart (fluix), dense covered (green)
        for (int x = -5; x <= 7; x++) {
            var pos = new BlockPos(x, y, 0);
            IPartItem<?> cable;
            if (x <= -3 || x == -1) {
                // Fluix (uncolored) cables connect to every color; differently colored cables do not connect
                cable = AEParts.GLASS_CABLE.item(AEColor.TRANSPARENT);
            } else if (x <= -2) {
                cable = AEParts.COVERED_CABLE.item(AEColor.RED);
            } else if (x <= 2) {
                cable = AEParts.SMART_CABLE.item(AEColor.BLUE);
            } else if (x <= 5) {
                cable = AEParts.SMART_DENSE_CABLE.item(AEColor.TRANSPARENT);
            } else {
                cable = AEParts.COVERED_DENSE_CABLE.item(AEColor.GREEN);
            }
            PartHelper.setPart(level, pos, null, null, cable);
        }
        PartHelper.setPart(level, new BlockPos(0, y, 0), Direction.NORTH, null, AEParts.TERMINAL.get());
        PartHelper.setPart(level, new BlockPos(1, y, 0), Direction.NORTH, null, AEParts.CRAFTING_TERMINAL.get());
        PartHelper.setPart(level, new BlockPos(2, y, 0), Direction.UP, null, AEParts.LEVEL_EMITTER.get());
        PartHelper.setPart(level, new BlockPos(-1, y, 0), Direction.NORTH, null, AEParts.IMPORT_BUS.get());
        PartHelper.setPart(level, new BlockPos(-2, y, 0), Direction.NORTH, null, AEParts.STORAGE_BUS.get());
        PartHelper.setPart(level, new BlockPos(4, y, 0), Direction.NORTH, null, AEParts.ANNIHILATION_PLANE.get());
        PartHelper.setPart(level, new BlockPos(3, y, 0), Direction.NORTH, null, AEParts.ME_P2P_TUNNEL.get());

        // Facades
        addFacade(level, new BlockPos(-4, y, 0), Direction.UP, new ItemStack(Blocks.STONE_BRICKS));
        addFacade(level, new BlockPos(-3, y, 0), Direction.NORTH, new ItemStack(Blocks.GLASS));
        addFacade(level, new BlockPos(-5, y, 0), Direction.NORTH, new ItemStack(Blocks.OAK_PLANKS));

        // Drive with cells on top of the controller
        level.setBlockAndUpdate(new BlockPos(-6, y + 1, 0), AEBlocks.DRIVE.block().defaultBlockState());
        if (level.getBlockEntity(new BlockPos(-6, y + 1, 0)) instanceof DriveBlockEntity drive) {
            drive.getInternalInventory().setItemDirect(0, AEItems.ITEM_CELL_1K.stack());
            drive.getInternalInventory().setItemDirect(1, AEItems.FLUID_CELL_4K.stack());
        }

        // 2x2x2 crafting CPU behind the dense cable
        for (int dx = 0; dx < 2; dx++) {
            for (int dy = 0; dy < 2; dy++) {
                for (int dz = 1; dz < 3; dz++) {
                    var block = dx == 0 && dy == 1 ? AEBlocks.CRAFTING_MONITOR.block()
                            : dx == 1 && dy == 0 ? AEBlocks.CRAFTING_STORAGE_1K.block()
                                    : AEBlocks.CRAFTING_UNIT.block();
                    level.setBlockAndUpdate(new BlockPos(4 + dx, y + dy, dz), block.defaultBlockState());
                }
            }
        }
        lookFrom(server, 0.5, 1.6, -4.5, 0, 15);
        var player = player(server);
        player.getAbilities().flying = true;
        player.onUpdateAbilities();
        return Boolean.TRUE;
    }

    private static Object fillShowcaseNetwork(MinecraftServer server) {
        var level = server.overworld();
        var node = appeng.api.networking.GridHelper.getNodeHost(level,
                new BlockPos(0, level.getMinBuildHeight() + 4, 0));
        if (node == null) {
            return Boolean.FALSE;
        }
        var gridNode = node.getGridNode(null);
        if (gridNode == null) {
            return Boolean.FALSE;
        }
        var storage = gridNode.getGrid().getStorageService().getInventory();
        var source = new appeng.me.helpers.BaseActionSource();
        storage.insert(appeng.api.stacks.AEItemKey.of(net.minecraft.world.item.Items.DIAMOND), 640,
                appeng.api.config.Actionable.MODULATE, source);
        storage.insert(appeng.api.stacks.AEItemKey.of(net.minecraft.world.item.Items.IRON_INGOT), 1234,
                appeng.api.config.Actionable.MODULATE, source);
        storage.insert(appeng.api.stacks.AEItemKey.of(net.minecraft.world.item.Items.REDSTONE), 77,
                appeng.api.config.Actionable.MODULATE, source);
        storage.insert(appeng.api.stacks.AEItemKey.of(AEItems.CERTUS_QUARTZ_CRYSTAL.asItem()), 12,
                appeng.api.config.Actionable.MODULATE, source);
        storage.insert(appeng.api.stacks.AEFluidKey.of(net.minecraft.world.level.material.Fluids.WATER),
                5L * appeng.api.stacks.AEFluidKey.AMOUNT_BUCKET, appeng.api.config.Actionable.MODULATE, source);
        storage.insert(appeng.api.stacks.AEFluidKey.of(net.minecraft.world.level.material.Fluids.LAVA),
                2L * appeng.api.stacks.AEFluidKey.AMOUNT_BUCKET, appeng.api.config.Actionable.MODULATE, source);
        return Boolean.TRUE;
    }

    private static void addFacade(ServerLevel level, BlockPos pos, Direction side, ItemStack textureItem) {
        var facadeItem = AEItems.FACADE.get();
        var facadeStack = facadeItem.createFacadeForItem(textureItem, false);
        var facade = FacadeItem.createFacade(facadeStack, side);
        if (facade != null && level.getBlockEntity(pos) instanceof IPartHost host) {
            host.getFacadeContainer().addFacade(facade);
            host.markForUpdate();
        }
    }

    /**
     * A transceiver without power, one with it and a linked pair, and the screens of a sender and of a receiver.
     */
    private static void transceiver(BlockPos origin) {
        var found = onServer(srv -> {
            var level = srv.overworld();
            var player = player(srv);
            var transceivers = new ArrayList<BlockPos>();
            for (var pos : BlockPos.betweenClosed(origin.offset(-2, -2, -2), origin.offset(40, 8, 40))) {
                if (level.getBlockEntity(pos) instanceof WirelessTransceiverBlockEntity transceiver) {
                    transceiver.setOwner(player);
                    transceiver.configure(transceivers.isEmpty(), transceivers.size() == 2 ? "" : "Main base");
                    transceivers.add(pos.immutable());
                }
            }
            var middle = transceivers.get(1);
            player.teleportTo(level, middle.getX() + 0.5, middle.getY() + 1.5, middle.getZ() - 5, Set.of(), 0, 25);
            return transceivers;
        });
        waitTicks(60);
        screenshot("transceivers");
        for (var i = 0; i < 2; i++) {
            var pos = found.get(i);
            onServer(srv -> {
                player(srv).teleportTo(srv.overworld(), pos.getX() + 0.5, pos.getY() + 0.1, pos.getZ() - 1.6, Set.of(),
                        0, 0);
                return null;
            });
            waitTicks(20);
            rightClick(pos);
            screenshot(i == 0 ? "gui_transceiver_sender" : "gui_transceiver_receiver");
            closeScreen();
        }
    }

    /**
     * The warning in front of the terminal, the terminal behind it and the choice of warnings.
     */
    private static void storageWarning(BlockPos origin) {
        onClient(mc -> {
            mc.options.languageCode = "es_es";
            mc.getLanguageManager().setSelected("es_es");
            return mc.reloadResourcePacks();
        });
        waitFor(() -> onClient(mc -> mc.getOverlay() == null));
        var terminal = onServer(srv -> {
            var level = srv.overworld();
            for (var pos : BlockPos.betweenClosed(origin.offset(-2, -2, -2), origin.offset(40, 8, 40))) {
                if (level.getBlockEntity(pos) instanceof CableBusBlockEntity) {
                    player(srv).teleportTo(level, pos.getX() + 0.5, pos.getY() + 0.1, pos.getZ() - 1.6, Set.of(), 0, 0);
                    return pos.immutable();
                }
            }
            throw new IllegalStateException("No terminal");
        });
        waitTicks(20);
        rightClick(terminal);
        screenshot("gui_storage_warning");
        pressButton(GuiText.StorageWarningChoose.text());
        screenshot("gui_storage_warning_types");
        closeScreen();
        rightClick(terminal);
        pressButton(GuiText.StorageWarningIgnore.text());
        screenshot("gui_storage_warning_terminal");
        onClient(mc -> {
            var screen = (MEStorageScreen<?>) mc.screen;
            openSettings(screen);
            // The tutorial would cover the tabs
            mc.options.tutorialStep = TutorialSteps.NONE;
            mc.getTutorial().setStep(TutorialSteps.NONE);
            mc.getToasts().clear();
            return null;
        });
        waitTicks(10);
        screenshot("gui_storage_warning_settings");
        pressButton(GuiText.StorageWarningTypesTitle.text());
        screenshot("gui_storage_warning_types_from_settings");
        closeScreen();
    }

    /**
     * The pattern terminal, its settings, the choice of provider and the upload without asking.
     */
    private static void patternUpload(BlockPos origin) {
        onClient(mc -> {
            mc.options.languageCode = "es_es";
            mc.getLanguageManager().setSelected("es_es");
            return mc.reloadResourcePacks();
        });
        waitFor(() -> onClient(mc -> mc.getOverlay() == null));
        var terminal = onServer(srv -> {
            var level = srv.overworld();
            for (var pos : BlockPos.betweenClosed(origin.offset(-2, -2, -2), origin.offset(40, 8, 40))) {
                if (level.getBlockEntity(pos) instanceof CableBusBlockEntity bus
                        && bus.getPart(Direction.NORTH) instanceof PatternEncodingTerminalPart) {
                    player(srv).teleportTo(level, pos.getX() + 0.5, pos.getY() - 0.9, pos.getZ() - 1.6, Set.of(), 0, 0);
                    return pos.immutable();
                }
            }
            throw new IllegalStateException("No terminal");
        });
        waitTicks(20);
        rightClick(terminal);
        screenshot("gui_pattern_upload_terminal");
        onClient(mc -> {
            // The tutorial would cover the tabs
            mc.options.tutorialStep = TutorialSteps.NONE;
            mc.getTutorial().setStep(TutorialSteps.NONE);
            mc.getToasts().clear();
            openSettings((MEStorageScreen<?>) mc.screen);
            return null;
        });
        waitTicks(10);
        screenshot("gui_pattern_upload_settings_tabs");
        pressButton(GuiText.PatternTerminalSettingsTitle.text());
        screenshot("gui_pattern_upload_settings");
        closeScreen();

        rightClick(terminal);
        pressButton(UploadText.UploadButton.text());
        screenshot("gui_pattern_upload_providers");
        pressButton(UploadText.MappingManagement.text());
        screenshot("gui_pattern_upload_mappings");
        closeScreen();

        // The category of a recipe encoded from JEI, which no provider is named after
        rightClick(terminal);
        onClient(mc -> {
            JeiRecipeCategories.record(mc.level.getRecipeManager().getAllRecipesFor(RecipeType.SMELTING).getFirst());
            return null;
        });
        pressButton(UploadText.UploadButton.text());
        screenshot("gui_pattern_upload_jei_category");
        closeScreen();

        // F over the first item of the JEI list
        rightClick(terminal);
        onClient(mc -> {
            var window = mc.getWindow();
            for (var y = 60; y < 90; y += 5) {
                for (var x = window.getGuiScaledWidth() - 1; x > window.getGuiScaledWidth() * 2 / 3; x -= 5) {
                    setMouse(mc, x * window.getGuiScale(), y * window.getGuiScale());
                    if (ItemListMod.getHoveredIngredientName() != null) {
                        mc.screen.keyPressed(GLFW.GLFW_KEY_F, 0, 0);
                        mc.screen.charTyped('f', 0);
                        return null;
                    }
                }
            }
            throw new IllegalStateException("No item under the mouse");
        });
        waitTicks(10);
        screenshot("gui_pattern_upload_search_key");
        closeScreen();

        // As if the recipe was encoded from a recipe viewer
        rightClick(terminal);
        onClient(mc -> {
            RecipeSearchKey.record(null, "furnace");
            return null;
        });
        pressButton(UploadText.UploadButton.text());
        screenshot("gui_pattern_upload_auto");
        closeScreen();
        waitTicks(5);
        screenshot("gui_pattern_upload_auto_message");
    }

    /**
     * Where the game thinks the mouse is, without moving the one of the user.
     */
    private static void setMouse(Minecraft mc, double x, double y) {
        try {
            for (var entry : Map.of("xpos", x, "ypos", y).entrySet()) {
                var field = MouseHandler.class.getDeclaredField(entry.getKey());
                field.setAccessible(true);
                field.setDouble(mc.mouseHandler, entry.getValue());
            }
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    private static <C extends MEStorageMenu> void openSettings(MEStorageScreen<C> screen) {
        screen.switchToScreen(new TerminalSettingsScreen<>(screen));
    }

    private static void pressButton(Component message) {
        onClient(mc -> {
            for (var child : mc.screen.children()) {
                if (child instanceof Button button && button.getMessage().equals(message)) {
                    button.onPress();
                    return null;
                }
            }
            throw new IllegalStateException("No button " + message.getString());
        });
        waitTicks(10);
    }

    private static boolean hasCraftingTerminal(CableBusBlockEntity cableBus) {
        for (var side : Direction.values()) {
            if (cableBus.getPart(side) instanceof CraftingTerminalPart) {
                return true;
            }
        }
        return false;
    }

    /**
     * Builds a plot around the world origin and moves the player to look at it from above.
     */
    private static BlockPos buildPlot(MinecraftServer server, String plot) {
        var level = server.overworld();
        var player = player(server);
        var origin = new BlockPos(0, level.getMinBuildHeight() + 4, 0);
        var generator = new TestWorldGenerator(level, player, origin, AppEng.makeId(plot));
        generator.generate();
        var start = generator.getSuitableStartPos();
        player.getAbilities().flying = true;
        player.onUpdateAbilities();
        player.teleportTo(level, start.getX() + 0.5, start.getY() + 5, start.getZ() - 3, Set.of(), 0, 35);
        return origin;
    }

    /**
     * Finds a block entity near the plot, moves the player next to it, right-clicks it and screenshots the GUI.
     */
    private static void openGuiAt(BlockPos origin, Predicate<BlockEntity> filter, String screenshot) {
        openGuiAt(origin, filter, screenshot, () -> {
        });
    }

    private static void openGuiAt(BlockPos origin, Predicate<BlockEntity> filter, String screenshot,
            Runnable whileOpen) {
        var target = onServer(srv -> {
            var level = srv.overworld();
            for (var pos : BlockPos.betweenClosed(origin.offset(-2, -2, -2), origin.offset(40, 8, 40))) {
                var be = level.getBlockEntity(pos);
                if (be != null && filter.test(be)) {
                    var player = player(srv);
                    player.teleportTo(level, pos.getX() + 0.5, pos.getY() + 0.1, pos.getZ() - 1.6, Set.of(), 0, 0);
                    return pos.immutable();
                }
            }
            return null;
        });
        if (target == null) {
            screenshot(screenshot + "_not_found");
            return;
        }
        waitTicks(20);
        rightClick(target);
        screenshot(screenshot);
        whileOpen.run();
        closeScreen();
    }

    /**
     * Turns the client player to face the block and presses the use key, like a player would.
     */
    private static void rightClick(BlockPos pos) {
        onClient(mc -> {
            mc.player.lookAt(EntityAnchorArgument.Anchor.EYES, Vec3.atCenterOf(pos));
            return null;
        });
        waitTicks(5);
        onClient(mc -> {
            KeyMapping.click(InputConstants.Type.MOUSE.getOrCreate(GLFW.GLFW_MOUSE_BUTTON_RIGHT));
            return null;
        });
        waitTicks(40);
    }

    private static void closeScreen() {
        onClient(mc -> {
            if (mc.player != null && mc.screen != null) {
                mc.player.closeContainer();
            }
            mc.setScreen(null);
            return null;
        });
        waitTicks(5);
    }

    private static void command(String command) {
        onServer(srv -> {
            srv.getCommands().performPrefixedCommand(srv.createCommandSourceStack(), command);
            return null;
        });
    }

    private static void screenshot(String name) {
        var fileName = String.format("%04d_%s.png", screenshotIndex++, name);
        onClient(mc -> {
            Screenshot.grab(new File(mc.gameDirectory.getAbsolutePath()), fileName, mc.getMainRenderTarget(),
                    message -> LOG.info("{}", message.getString()));
            return null;
        });
        waitTicks(2);
    }

    private static ServerPlayer player(MinecraftServer server) {
        return server.getPlayerList().getPlayers().getFirst();
    }

    private static void waitTicks(int ticks) {
        int target = TICKS.get() + ticks;
        waitFor(() -> TICKS.get() >= target);
    }

    private static void waitFor(Supplier<Boolean> condition) {
        long deadline = System.currentTimeMillis() + 300_000;
        while (!condition.get()) {
            if (System.currentTimeMillis() > deadline) {
                throw new IllegalStateException("Timed out waiting for the game");
            }
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private static <T> T onClient(Function<Minecraft, T> action) {
        var mc = Minecraft.getInstance();
        return mc.submit(() -> action.apply(mc)).join();
    }

    private static <T> T onServer(Function<MinecraftServer, T> action) {
        var server = onClient(Minecraft::getSingleplayerServer);
        return server.submit(() -> action.apply(server)).join();
    }
}
