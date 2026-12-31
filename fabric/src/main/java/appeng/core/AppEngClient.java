/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2021, TeamAppliedEnergistics, All rights reserved.
 *
 * Applied Energistics 2 is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Applied Energistics 2 is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Applied Energistics 2.  If not, see <http://www.gnu.org/licenses/lgpl>.
 */

package appeng.core;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import java.util.Set;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.DimensionRenderingRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.TooltipComponentCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.event.client.player.ClientPickBlockGatherCallback;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import guideme.Guide;
import guideme.GuidesCommon;
import guideme.PageAnchor;
import guideme.compiler.TagCompiler;
import guideme.scene.ImplicitAnnotationStrategy;

import appeng.api.parts.CableRenderMode;
import appeng.blockentity.networking.CableBusTESR;
import appeng.client.ClassicTextures;
import appeng.client.ClientWorldData;
import appeng.client.EffectType;
import appeng.client.Hotkeys;
import appeng.client.RestockCounterOverlay;
import appeng.client.commands.ClientCommands;
import appeng.client.gui.me.common.PendingCraftingJobs;
import appeng.client.gui.me.common.PinnedKeys;
import appeng.client.gui.me.wireless.WirelessTerminalControls;
import appeng.client.gui.style.StyleManager;
import appeng.client.guidebook.ConfigValueTagExtension;
import appeng.client.guidebook.PartAnnotationStrategy;
import appeng.client.render.EncodedPatternClientTooltipComponent;
import appeng.client.render.SkyStoneModels;
import appeng.client.render.StorageCellClientTooltipComponent;
import appeng.client.render.crafting.CraftingMonitorRenderer;
import appeng.client.render.crafting.MolecularAssemblerRenderer;
import appeng.client.render.effects.CraftingFx;
import appeng.client.render.effects.EnergyFx;
import appeng.client.render.effects.EnergyParticleData;
import appeng.client.render.effects.LightningArcFX;
import appeng.client.render.effects.LightningFX;
import appeng.client.render.effects.MatterCannonFX;
import appeng.client.render.effects.ParticleTypes;
import appeng.client.render.effects.VibrantFX;
import appeng.client.render.machines.EnchantingMachineRenderer;
import appeng.client.render.overlay.OverlayManager;
import appeng.client.render.tesr.AdvancedInscriberTESR;
import appeng.client.render.tesr.ChargerBlockEntityRenderer;
import appeng.client.render.tesr.ChestBlockEntityRenderer;
import appeng.client.render.tesr.CrankRenderer;
import appeng.client.render.tesr.DriveLedBlockEntityRenderer;
import appeng.client.render.tesr.InscriberTESR;
import appeng.client.render.tesr.SkyChestTESR;
import appeng.client.render.tesr.SkyStoneTankBlockEntityRenderer;
import appeng.core.definitions.AEAttachmentTypes;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEEntities;
import appeng.core.definitions.CraftingAssemblers;
import appeng.core.definitions.agriculture.AgricultureModule;
import appeng.core.definitions.machines.MachinesModule;
import appeng.core.network.InitNetwork;
import appeng.core.network.ServerboundPacket;
import appeng.core.network.serverbound.MouseWheelPacket;
import appeng.core.network.serverbound.UpdateHoldingCtrlPacket;
import appeng.crafting.pattern.EncodedPatternTooltipComponent;
import appeng.entity.TinyTNTPrimedRenderer;
import appeng.helpers.IMouseWheelItem;
import appeng.hooks.BlockAttackHook;
import appeng.hooks.ICustomPickBlock;
import appeng.hooks.MouseWheelScrolled;
import appeng.hooks.RenderBlockOutlineHook;
import appeng.init.client.InitAdditionalModels;
import appeng.init.client.InitBlockColors;
import appeng.init.client.InitBuiltInModels;
import appeng.init.client.InitEntityLayerDefinitions;
import appeng.init.client.InitItemColors;
import appeng.init.client.InitItemModelsProperties;
import appeng.init.client.InitRenderTypes;
import appeng.init.client.InitScreens;
import appeng.init.client.InitStackRenderHandlers;
import appeng.init.client.agriculture.AgricultureClient;
import appeng.init.client.crafting.CraftingAssemblerClient;
import appeng.integration.modules.mekanism.MekanismClient;
import appeng.integration.modules.mekanism.MekanismSupport;
import appeng.integration.modules.mekanism.multiplier.MultiplierModule;
import appeng.integration.modules.occultism.OccultismCompat;
import appeng.integration.modules.occultism.client.OccultismClientEvents;
import appeng.integration.modules.sophisticated.client.SophisticatedClientInit;
import appeng.items.storage.StorageCellTooltipComponent;
import appeng.platform.LoaderClientHooks;
import appeng.platform.LoaderInfo;
import appeng.platform.network.PacketDistributor;
import appeng.siteexport.AESiteExporter;
import appeng.spatial.SpatialStorageDimensionIds;
import appeng.spatial.SpatialStorageSkyProperties;
import appeng.util.Platform;

/**
 * Client-specific functionality.
 * <p>
 * FABRIC: Constructed from {@link AppEngClientStartup}. Everything that upstream registers through NeoForge mod-bus and
 * game-bus events is registered directly with the corresponding Fabric API in the constructor.
 */
@Environment(EnvType.CLIENT)
public class AppEngClient extends AppEngBase {
    private static final ResourceLocation CLASSIC_TEXTURES = AppEng.makeId(ClassicTextures.NAME);

    private static final Logger LOG = LoggerFactory.getLogger(AppEngClient.class);

    private static AppEngClient INSTANCE;

    /**
     * Last known cable render mode. Used to update all rendered blocks once at the end of the tick when the mode is
     * changed.
     */
    private CableRenderMode prevCableRenderMode = CableRenderMode.STANDARD;

    /**
     * This modifier key has to be held to activate mouse wheel items.
     */
    public static final KeyMapping MOUSE_WHEEL_ITEM_MODIFIER = new KeyMapping(
            "key.ae2.mouse_wheel_item_modifier", InputConstants.Type.KEYSYM,
            InputConstants.KEY_LSHIFT, "key.ae2.category");

    public static final KeyMapping PART_PLACEMENT_OPPOSITE = new KeyMapping(
            "key.ae2.part_placement_opposite", InputConstants.Type.KEYSYM,
            InputConstants.KEY_LCONTROL, "key.ae2.category");

    /**
     * Pins or unpins the terminal entry under the mouse cursor.
     */
    public static final KeyMapping PIN_ENTRY = new KeyMapping(
            "key.ae2.pin_entry", InputConstants.Type.KEYSYM,
            InputConstants.KEY_F, "key.ae2.category");

    /**
     * Searches the terminal for the ingredient under the mouse cursor in the recipe viewer.
     */
    public static final KeyMapping SEARCH_VIEWER_INGREDIENT = new KeyMapping(
            "key.ae2.search_viewer_ingredient", InputConstants.Type.KEYSYM,
            InputConstants.KEY_F, "key.ae2.category");

    public static final KeyMapping FAVORITE_ENTRY = new KeyMapping(
            "key.ae2.favorite_entry", InputConstants.Type.KEYSYM,
            InputConstants.KEY_LCONTROL, "key.ae2.category");

    static {
        LoaderClientHooks.setKeys(Set.of(MOUSE_WHEEL_ITEM_MODIFIER, PART_PLACEMENT_OPPOSITE),
                Set.of(PIN_ENTRY, SEARCH_VIEWER_INGREDIENT, FAVORITE_ENTRY));
    }

    private final Guide guide;

    private int configCheckTicks;

    public AppEngClient() {
        super();
        InitBuiltInModels.init();

        InitNetwork.initClient();

        this.registerClientCommands();
        this.registerClientTooltipComponents();
        this.registerParticleFactories();
        InitAdditionalModels.init();
        SkyStoneModels.init();
        this.registerBlockColors();
        this.registerItemColors();
        this.registerEntityRenderers();
        this.registerEntityLayerDefinitions();
        this.registerHotkeys();
        this.registerDimensionSpecialEffects();
        InitScreens.init(MenuScreens::register);
        InitRenderTypes.init();
        if (OccultismCompat.isActive()) {
            OccultismClientEvents.init();
        }
        if (LoaderInfo.isModLoaded("sophisticatedcore")) {
            SophisticatedClientInit.init();
        }
        if (!CraftingAssemblers.blocks().isEmpty()) {
            CraftingAssemblerClient.init();
        }
        if (AgricultureModule.isActive()) {
            AgricultureClient.init();
        }
        if (MekanismSupport.isAvailable()) {
            MekanismClient.initChemicals();
        }
        if (MultiplierModule.isActive()) {
            MekanismClient.initMachines();
        }
        InitItemModelsProperties.init();
        HudRenderCallback.EVENT.register(RestockCounterOverlay::render);

        BlockAttackHook.install();
        RenderBlockOutlineHook.install();
        guide = createGuide();

        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            updateCableRenderMode();
        });

        ClientLifecycleEvents.CLIENT_STARTED.register(this::clientSetup);

        INSTANCE = this;

        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
            RestockCounterOverlay.clear();
            PendingCraftingJobs.clearPendingJobs();
            PinnedKeys.clearPinnedKeys();
            ClientWorldData.load(handler.registryAccess());
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            tickPinnedKeys(client);
            if (++configCheckTicks % 20 == 0) {
                AEConfig.instance().reloadIfChanged();
            }
            Hotkeys.checkHotkeys();
            ctrlEvent();
            ClassicTextures.tick(CLASSIC_TEXTURES.toString());
        });
        ResourceManagerHelper.registerBuiltinResourcePack(CLASSIC_TEXTURES,
                FabricLoader.getInstance().getModContainer(AppEng.MOD_ID).orElseThrow(), ClassicTextures.TITLE,
                ResourcePackActivationType.NORMAL);

        ClientPickBlockGatherCallback.EVENT.register(this::onPickBlock);
    }

    private void registerDimensionSpecialEffects() {
        DimensionRenderingRegistry.registerDimensionEffects(
                SpatialStorageDimensionIds.DIMENSION_TYPE_ID.location(),
                SpatialStorageSkyProperties.INSTANCE);
        SpatialStorageSkyProperties.registerRenderers();
    }

    private void registerClientCommands() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            LiteralArgumentBuilder<FabricClientCommandSource> builder = ClientCommandManager.literal("ae2client");
            if (AEConfig.instance().isDebugToolsEnabled()) {
                for (var commandBuilder : ClientCommands.DEBUG_COMMANDS) {
                    commandBuilder.build(builder);
                }
            }
            dispatcher.register(builder);
        });
    }

    private Guide createGuide() {

        return Guide.builder(AppEng.makeId("guide"))
                .folder("ae2guide")
                .extension(ImplicitAnnotationStrategy.EXTENSION_POINT, new PartAnnotationStrategy())
                .extension(TagCompiler.EXTENSION_POINT, new ConfigValueTagExtension())
                .build();
    }

    private void tickPinnedKeys(Minecraft minecraft) {
        // Only prune pinned keys when no screen is currently open
        if (minecraft.screen == null) {
            PinnedKeys.prune();
        }
    }

    @Override
    public Level getClientLevel() {
        return Minecraft.getInstance().level;
    }

    @Override
    public void registerHotkey(String id) {
        Hotkeys.registerHotkey(id);
    }

    private void registerHotkeys() {
        KeyBindingHelper.registerKeyBinding(MOUSE_WHEEL_ITEM_MODIFIER);
        KeyBindingHelper.registerKeyBinding(PART_PLACEMENT_OPPOSITE);
        KeyBindingHelper.registerKeyBinding(PIN_ENTRY);
        KeyBindingHelper.registerKeyBinding(SEARCH_VIEWER_INGREDIENT);
        KeyBindingHelper.registerKeyBinding(FAVORITE_ENTRY);
        Hotkeys.finalizeRegistration(KeyBindingHelper::registerKeyBinding);
    }

    public static AppEngClient instance() {
        return Objects.requireNonNull(INSTANCE, "AppEngClient is not initialized");
    }

    public void registerParticleFactories() {
        var registry = ParticleFactoryRegistry.getInstance();
        registry.register(ParticleTypes.CRAFTING, CraftingFx.Factory::new);
        registry.register(ParticleTypes.ENERGY, EnergyFx.Factory::new);
        registry.register(ParticleTypes.LIGHTNING_ARC, LightningArcFX.Factory::new);
        registry.register(ParticleTypes.LIGHTNING, LightningFX.Factory::new);
        registry.register(ParticleTypes.MATTER_CANNON, MatterCannonFX.Factory::new);
        registry.register(ParticleTypes.VIBRANT, VibrantFX.Factory::new);
    }

    public void registerBlockColors() {
        InitBlockColors.init(ColorProviderRegistry.BLOCK::register);
    }

    public void registerItemColors() {
        InitItemColors.register(ColorProviderRegistry.ITEM::register);
    }

    private void registerClientTooltipComponents() {
        TooltipComponentCallback.EVENT.register(data -> {
            if (data instanceof StorageCellTooltipComponent cellTooltipComponent) {
                return new StorageCellClientTooltipComponent(cellTooltipComponent);
            } else if (data instanceof EncodedPatternTooltipComponent patternTooltipComponent) {
                return new EncodedPatternClientTooltipComponent(patternTooltipComponent);
            }
            return null;
        });
    }

    private void clientSetup(Minecraft minecraft) {
        // Without an options file, the game does not do this on its own
        KeyMapping.resetMapping();

        try {
            postClientSetup(minecraft);
        } catch (Throwable e) {
            LOG.error("AE2 failed postClientSetup", e);
            throw new RuntimeException(e);
        }

        MouseWheelScrolled.EVENT.register(this::wheelEvent);
        MouseWheelScrolled.EVENT.register(WirelessTerminalControls::onMouseScroll);
        // FABRIC: END matches NeoForge's AFTER_LEVEL stage. LAST runs while the camera rotation is still on the
        // model-view stack, and the overlay applies the rotation itself.
        WorldRenderEvents.END.register(OverlayManager.getInstance()::renderWorldLastEvent);
    }

    private void registerEntityRenderers() {
        EntityRendererRegistry.register(AEEntities.TINY_TNT_PRIMED.get(), TinyTNTPrimedRenderer::new);

        BlockEntityRenderers.register(AEBlockEntities.CRANK.get(), CrankRenderer::new);
        BlockEntityRenderers.register(AEBlockEntities.INSCRIBER.get(), InscriberTESR::new);
        BlockEntityRenderers.register(AEBlockEntities.ADVANCED_INSCRIBER.get(), AdvancedInscriberTESR::new);
        if (MachinesConfig.enabled()) {
            BlockEntityRenderers.register(MachinesModule.ENCHANTING_TABLE_ENTITY.get(), EnchantingMachineRenderer::new);
        }
        BlockEntityRenderers.register(AEBlockEntities.SKY_CHEST.get(), SkyChestTESR::new);
        BlockEntityRenderers.register(AEBlockEntities.CHARGER.get(), ChargerBlockEntityRenderer.FACTORY);
        BlockEntityRenderers.register(AEBlockEntities.DRIVE.get(), DriveLedBlockEntityRenderer::new);
        BlockEntityRenderers.register(AEBlockEntities.ME_CHEST.get(), ChestBlockEntityRenderer::new);
        BlockEntityRenderers.register(AEBlockEntities.CRAFTING_MONITOR.get(), CraftingMonitorRenderer::new);
        BlockEntityRenderers.register(AEBlockEntities.MOLECULAR_ASSEMBLER.get(), MolecularAssemblerRenderer::new);
        BlockEntityRenderers.register(AEBlockEntities.CABLE_BUS.get(), CableBusTESR::new);
        BlockEntityRenderers.register(AEBlockEntities.SKY_STONE_TANK.get(), SkyStoneTankBlockEntityRenderer::new);
    }

    private void registerEntityLayerDefinitions() {
        InitEntityLayerDefinitions.init((modelLayerLocation, layerDefinition) -> {
            EntityModelLayerRegistry.registerModelLayer(modelLayerLocation, () -> layerDefinition);
        });
    }

    /**
     * Called when other mods have finished initializing and the client is now available.
     */
    private void postClientSetup(Minecraft minecraft) {
        StyleManager.initialize(minecraft.getResourceManager());
        InitStackRenderHandlers.init();

        // Only activate the site exporter when we're not running a release version, since it'll
        // replace blocks around spawn.
        if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
            // Automatically run the export once the client has started and then exit
            if (Boolean.getBoolean("appeng.runGuideExportAndExit")) {
                Path outputFolder = Paths.get(System.getProperty("appeng.guideExportFolder"));

                new AESiteExporter(minecraft, outputFolder, guide)
                        .exportOnNextTickAndExit();
            }
        }
    }

    private boolean wheelEvent(double scrollDeltaY) {
        if (scrollDeltaY == 0) {
            return false;
        }

        final Minecraft mc = Minecraft.getInstance();
        final Player player = mc.player;
        if (player != null && LoaderClientHooks.isHeld(MOUSE_WHEEL_ITEM_MODIFIER)) {
            var mainHand = player.getItemInHand(InteractionHand.MAIN_HAND)
                    .getItem() instanceof IMouseWheelItem;
            var offHand = player.getItemInHand(InteractionHand.OFF_HAND).getItem() instanceof IMouseWheelItem;

            if (mainHand || offHand) {
                ServerboundPacket message = new MouseWheelPacket(scrollDeltaY > 0);
                PacketDistributor.sendToServer(message);
                return true;
            }
        }
        return false;
    }

    /**
     * FABRIC: Upstream reacts to the key event for {@link #PART_PLACEMENT_OPPOSITE}. Fabric has no key event, so the
     * key state is polled once per tick instead.
     */
    private void ctrlEvent() {
        var player = Minecraft.getInstance().player;

        if (player != null) {
            var isDown = LoaderClientHooks.isHeld(PART_PLACEMENT_OPPOSITE);
            var previousIsDown = player.getAttachedOrElse(AEAttachmentTypes.HOLDING_CTRL, false);
            if (previousIsDown != isDown) {
                player.setAttached(AEAttachmentTypes.HOLDING_CTRL, isDown);
                PacketDistributor.sendToServer(new UpdateHoldingCtrlPacket(isDown));
            }
        }
    }

    /**
     * FABRIC: Replaces NeoForge's IBlockExtension#getCloneItemStack for blocks implementing {@link ICustomPickBlock}.
     */
    private ItemStack onPickBlock(Player player, HitResult hitResult) {
        if (hitResult instanceof BlockHitResult blockHitResult) {
            var level = player.level();
            var blockPos = blockHitResult.getBlockPos();
            var blockState = level.getBlockState(blockPos);

            if (blockState.getBlock() instanceof ICustomPickBlock customPickBlock) {
                return customPickBlock.getCloneItemStack(blockState, hitResult, level, blockPos, player);
            }
        }
        return ItemStack.EMPTY;
    }

    public boolean shouldAddParticles(RandomSource r) {
        return switch (Minecraft.getInstance().options.particles().get()) {
            case ALL -> true;
            case DECREASED -> r.nextBoolean();
            case MINIMAL -> false;
        };
    }

    @Override
    public HitResult getCurrentMouseOver() {
        return Minecraft.getInstance().hitResult;
    }

    // FIXME: Instead of doing a custom packet and this dispatcher, we can use the
    // vanilla particle system
    @Override
    public void spawnEffect(EffectType effect, Level level, double posX, double posY,
            double posZ, Object o) {
        if (AEConfig.instance().isEnableEffects()) {
            switch (effect) {
                case Vibrant:
                    this.spawnVibrant(level, posX, posY, posZ);
                    return;
                case Energy:
                    this.spawnEnergy(level, posX, posY, posZ);
                    return;
                case Lightning:
                    this.spawnLightning(level, posX, posY, posZ);
                    return;
                default:
            }
        }
    }

    private void spawnVibrant(Level level, double x, double y, double z) {
        if (AppEngClient.instance().shouldAddParticles(level.getRandom())) {
            final double d0 = (level.getRandom().nextFloat() - 0.5F) * 0.26D;
            final double d1 = (level.getRandom().nextFloat() - 0.5F) * 0.26D;
            final double d2 = (level.getRandom().nextFloat() - 0.5F) * 0.26D;

            Minecraft.getInstance().particleEngine.createParticle(ParticleTypes.VIBRANT, x + d0, y + d1, z + d2, 0.0D,
                    0.0D,
                    0.0D);
        }
    }

    private void spawnEnergy(Level level, double posX, double posY, double posZ) {
        var random = level.getRandom();
        final float x = (float) (Math.abs(random.nextInt()) % 100 * 0.01 - 0.5) * 0.7f;
        final float y = (float) (Math.abs(random.nextInt()) % 100 * 0.01 - 0.5) * 0.7f;
        final float z = (float) (Math.abs(random.nextInt()) % 100 * 0.01 - 0.5) * 0.7f;

        Minecraft.getInstance().particleEngine.createParticle(EnergyParticleData.FOR_BLOCK, posX + x, posY + y,
                posZ + z,
                -x * 0.1, -y * 0.1, -z * 0.1);
    }

    private void spawnLightning(Level level, double posX, double posY, double posZ) {
        Minecraft.getInstance().particleEngine.createParticle(ParticleTypes.LIGHTNING, posX, posY + 0.3f, posZ, 0.0f,
                0.0f,
                0.0f);
    }

    private void updateCableRenderMode() {
        var currentMode = getCableRenderMode();

        // Handle changes to the cable-rendering mode
        if (currentMode == this.prevCableRenderMode) {
            return;
        }

        this.prevCableRenderMode = currentMode;

        var mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) {
            return;
        }

        // Invalidate all sections that contain a cable bus within view distance
        // This should asynchronously update the chunk meshes and as part of that use the new facade render mode
        var viewDistance = (int) Math.ceil(mc.levelRenderer.getLastViewDistance());
        ChunkPos.rangeClosed(mc.player.chunkPosition(), viewDistance).forEach(chunkPos -> {
            var chunk = mc.level.getChunkSource().getChunkNow(chunkPos.x, chunkPos.z);
            if (chunk != null) {
                for (var i = 0; i < chunk.getSectionsCount(); i++) {
                    var section = chunk.getSection(i);
                    if (section.maybeHas(state -> state.is(AEBlocks.CABLE_BUS.block()))) {
                        mc.levelRenderer.setSectionDirty(chunkPos.x, chunk.getSectionYFromSectionIndex(i), chunkPos.z);
                    }
                }
            }
        });
    }

    @Override
    public CableRenderMode getCableRenderMode() {
        if (Platform.isServer()) {
            return super.getCableRenderMode();
        }

        var mc = Minecraft.getInstance();
        if (mc.player == null) {
            return CableRenderMode.STANDARD;
        }

        return this.getCableRenderModeForPlayer(mc.player);
    }

    @Override
    public void openGuideAtAnchor(PageAnchor anchor) {
        GuidesCommon.openGuide(Minecraft.getInstance().player, guide.getId(), anchor);
    }

    public Guide getGuide() {
        return guide;
    }
}
