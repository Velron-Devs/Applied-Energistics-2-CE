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

import java.util.Collection;
import java.util.Collections;
import java.util.Objects;

import org.jetbrains.annotations.Nullable;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.fabricmc.fabric.api.event.registry.RegistryAttribute;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestRegistry;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.Level;

import appeng.api.ids.AEComponents;
import appeng.api.parts.CableRenderMode;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.AEKeyTypesInternal;
import appeng.core.definitions.AEAttachmentTypes;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEEntities;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.core.definitions.CraftingAssemblers;
import appeng.core.definitions.ResourceCells;
import appeng.core.definitions.agriculture.AgricultureModule;
import appeng.core.definitions.connector.ConnectorModule;
import appeng.core.definitions.infinity.InfinityCells;
import appeng.core.definitions.machines.MachinesModule;
import appeng.core.definitions.spawner.ExperienceFluids;
import appeng.core.definitions.spawner.SpawnerModule;
import appeng.core.definitions.tiers.ExtraTiers;
import appeng.core.network.ClientboundPacket;
import appeng.core.network.InitNetwork;
import appeng.helpers.SkyStoneVariantConversion;
import appeng.hooks.ToolItemHook;
import appeng.hooks.WrenchHook;
import appeng.hooks.ticking.TickHandler;
import appeng.hotkeys.HotkeyActions;
import appeng.init.InitAdvancementTriggers;
import appeng.init.InitApiLookup;
import appeng.init.InitCauldronInteraction;
import appeng.init.InitDispenserBehavior;
import appeng.init.InitMenuTypes;
import appeng.init.InitStats;
import appeng.init.InitVillager;
import appeng.init.client.InitParticleTypes;
import appeng.init.internal.InitBlockEntityMoveStrategies;
import appeng.init.internal.InitGridLinkables;
import appeng.init.internal.InitGridServices;
import appeng.init.internal.InitP2PAttunements;
import appeng.init.internal.InitStorageCells;
import appeng.init.internal.InitUpgrades;
import appeng.init.worldgen.InitOres;
import appeng.init.worldgen.InitStructures;
import appeng.integration.modules.mekanism.MekanismContent;
import appeng.integration.modules.mekanism.MekanismIntegration;
import appeng.integration.modules.mekanism.MekanismLookups;
import appeng.integration.modules.mekanism.MekanismSupport;
import appeng.integration.modules.mekanism.multiplier.MultiplierModule;
import appeng.integration.modules.occultism.OccultismCompat;
import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.OccultismEvents;
import appeng.integration.modules.oritech.OritechCompat;
import appeng.integration.modules.oritech.OritechLookups;
import appeng.integration.modules.sophisticated.SophisticatedInit;
import appeng.items.spawner.MonsterDiskItem;
import appeng.me.storage.connector.ConnectorEvents;
import appeng.me.transceiver.TransceiverRegistry;
import appeng.platform.LoaderInfo;
import appeng.platform.network.PacketDistributor;
import appeng.recipes.AERecipeSerializers;
import appeng.recipes.AERecipeTypes;
import appeng.resourcecells.ResourceCellsSetup;
import appeng.server.AECommand;
import appeng.server.services.ChunkLoadingService;
import appeng.server.services.compass.ServerCompassService;
import appeng.server.testworld.GameTestPlotAdapter;
import appeng.sounds.AppEngSounds;
import appeng.spatial.SpatialStorageChunkGenerator;
import appeng.spatial.SpatialStorageDimensionIds;
import appeng.wireless.WirelessFeatures;

/**
 * Mod functionality that is common to both dedicated server and client.
 * <p>
 * Note that a client will still have zero or more embedded servers (although only one at a time).
 */
public abstract class AppEngBase implements AppEng {

    /**
     * While we process a player-specific part placement/cable interaction packet, we need to use that player's
     * transparent-facade mode to understand whether the player can see through facades or not.
     * <p>
     * We need to use this method since the collision shape methods do not know about the player that the shape is being
     * requested for, so they will call {@link #getCableRenderMode()} below, which then will use this field to figure
     * out which player it's for.
     */
    private final ThreadLocal<Player> partInteractionPlayer = new ThreadLocal<>();

    static AppEngBase INSTANCE;

    @Nullable
    private MinecraftServer currentServer;

    // FABRIC: NeoForge registers everything through mod-bus events. On Fabric, registration happens directly in the
    // constructor, which is called from the mod's entrypoint. The order mirrors the vanilla registry order that
    // NeoForge fires RegisterEvent in.
    public AppEngBase() {
        if (INSTANCE != null) {
            throw new IllegalStateException();
        }
        INSTANCE = this;

        AEConfig.register();

        registerRegistries();

        InitGridServices.init();
        InitBlockEntityMoveStrategies.init();

        AEParts.init();
        // The order in which these are touched is the order in the creative tab
        Objects.requireNonNull(AEBlocks.DR);
        Objects.requireNonNull(AEItems.DR);
        ResourceCells.init();
        ExtraTiers.init();
        InfinityCells.init();
        SpawnerModule.init();
        if (MachinesConfig.enabled()) {
            MachinesModule.init();
        }

        if (OccultismCompat.isActive()) {
            OccultismContent.init();
        }
        if (OritechCompat.isActive()) {
            OritechCompat.init();
        }
        CraftingAssemblers.init();
        AgricultureModule.init();
        if (MekanismSupport.isAvailable()) {
            MekanismContent.init();
        }
        MultiplierModule.init();
        if (LoaderInfo.isModLoaded("sophisticatedcore")) {
            SophisticatedInit.init();
        }
        if (ConnectorModule.init()) {
            ConnectorEvents.init();
        }

        registerSounds(BuiltInRegistries.SOUND_EVENT);
        ExperienceFluids.DR.register();
        AEBlocks.DR.register();
        AEEntities.DR.register();
        AEItems.DR.register();
        AEBlockEntities.DR.register();
        InitParticleTypes.init(BuiltInRegistries.PARTICLE_TYPE);
        InitMenuTypes.init(BuiltInRegistries.MENU);
        AERecipeTypes.DR.register();
        AERecipeSerializers.DR.register();
        InitStats.init(BuiltInRegistries.CUSTOM_STAT);
        Registry.register(BuiltInRegistries.CHUNK_GENERATOR, SpatialStorageDimensionIds.CHUNK_GENERATOR_ID,
                SpatialStorageChunkGenerator.CODEC);
        InitVillager.initPointOfInterestType(BuiltInRegistries.POINT_OF_INTEREST_TYPE);
        InitVillager.initProfession(BuiltInRegistries.VILLAGER_PROFESSION);
        InitStructures.init();
        InitStructures.STRUCTURE_PIECES.register();
        InitStructures.STRUCTURE_TYPES.register();
        AEComponents.DR.register();
        registerCreativeTabs(BuiltInRegistries.CREATIVE_MODE_TAB);
        InitAdvancementTriggers.init(BuiltInRegistries.TRIGGER_TYPES);
        registerKeyTypes(AEKeyTypesInternal.getRegistry());
        AEAttachmentTypes.register();

        ItemGroupEvents.MODIFY_ENTRIES_ALL.register(MainCreativeTab::initExternal);
        InitNetwork.init();
        if (MekanismSupport.isModLoaded()) {
            MekanismLookups.init();
        }
        InitApiLookup.init();
        if (OritechCompat.isActive()) {
            OritechLookups.init();
        }

        InitVillager.initTrades();

        TickHandler.instance().init();

        ServerLifecycleEvents.SERVER_STARTING.register(this::onServerAboutToStart);
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            // In singleplayer, the client does it
            if (server.isDedicatedServer() && server.getTickCount() % 20 == 0) {
                AEConfig.instance().reloadIfChanged();
            }
        });
        ServerLifecycleEvents.SERVER_STOPPED.register(this::serverStopped);
        ServerLifecycleEvents.SERVER_STOPPING.register(this::serverStopping);
        ServerWorldEvents.UNLOAD.register((server, level) -> ServerCompassService.onLevelUnload(level));
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            new AECommand().register(dispatcher);
        });

        UseBlockCallback.EVENT.register(WrenchHook::onPlayerUseBlock);
        UseBlockCallback.EVENT.register(ToolItemHook::onPlayerUseBlock);
        UseBlockCallback.EVENT.register(SkyStoneVariantConversion::onUseBlock);
        UseEntityCallback.EVENT
                .register((player, level, hand, entity, hitResult) -> MonsterDiskItem.onEntityInteract(player,
                        hand, entity));

        if (OccultismCompat.isActive()) {
            OccultismEvents.init();
        }

        WirelessFeatures.init();
        InitOres.init();

        HotkeyActions.init();
        MekanismContent.registerHotkeys();

        // FABRIC: There is no separate common-setup phase; everything above has already been registered.
        postRegistrationInitialization();

        // FABRIC: Replaces RegisterGameTestsEvent. Registered here rather than through Fabric's gametest entrypoint,
        // because the plots can only be generated after AE2's content is registered.
        if (System.getProperty("fabric-api.gametest") != null || "true".equals(System.getProperty("appeng.tests"))) {
            GameTestRegistry.register(GameTestPlotAdapter.class);
        }
    }

    /**
     * Runs after all mods have had time to run their registrations into registries.
     */
    public void postRegistrationInitialization() {
        // Now that item instances are available, we can initialize registries that need item instances
        InitGridLinkables.init();
        InitStorageCells.init();

        InitP2PAttunements.init();

        InitCauldronInteraction.init();
        InitDispenserBehavior.init();

        InitUpgrades.init();
        ResourceCellsSetup.init();
        if (OccultismCompat.isActive()) {
            OccultismCompat.setup();
        }
        if (OritechCompat.isActive()) {
            OritechCompat.setup();
        }
        CraftingAssemblers.setup();
        if (AgricultureModule.isActive()) {
            AgricultureModule.setup();
        }
        if (MekanismSupport.isModLoaded()) {
            MekanismIntegration.setup();
        }
        if (MultiplierModule.isActive()) {
            MultiplierModule.setup();
        }
    }

    public void registerKeyTypes(Registry<AEKeyType> registry) {
        Registry.register(registry, AEKeyType.items().getId(), AEKeyType.items());
        Registry.register(registry, AEKeyType.fluids().getId(), AEKeyType.fluids());
        ResourceCellsSetup.registerKeyTypes(registry);
        if (OccultismCompat.isActive()) {
            OccultismCompat.registerKeyTypes(registry);
        }
        if (MekanismSupport.isModLoaded()) {
            MekanismIntegration.registerKeyType(registry);
        }
    }

    public void registerSounds(Registry<SoundEvent> registry) {
        AppEngSounds.register(registry);
    }

    public void registerRegistries() {
        var registry = FabricRegistryBuilder.createSimple(AEKeyType.REGISTRY_KEY)
                .attribute(RegistryAttribute.SYNCED)
                .buildAndRegister();
        AEKeyTypesInternal.setRegistry(registry);
    }

    private void onServerAboutToStart(MinecraftServer server) {
        this.currentServer = server;
        ChunkLoadingService.getInstance().onServerAboutToStart();
    }

    private void serverStopping(MinecraftServer server) {
        ChunkLoadingService.getInstance().onServerStopping();
    }

    private void serverStopped(MinecraftServer server) {
        TickHandler.instance().shutdown();
        TransceiverRegistry.onServerStopped();
        if (this.currentServer == server) {
            this.currentServer = null;
        }
    }

    public void registerCreativeTabs(Registry<CreativeModeTab> registry) {
        MainCreativeTab.init(registry);
        FacadeCreativeTab.init(registry);
    }

    @Override
    public Collection<ServerPlayer> getPlayers() {
        var server = getCurrentServer();

        if (server != null) {
            return server.getPlayerList().getPlayers();
        }

        return Collections.emptyList();
    }

    @Override
    public void sendToAllNearExcept(Player p, double x, double y, double z,
            double dist, Level level, ClientboundPacket packet) {
        if (level instanceof ServerLevel serverLevel) {
            ServerPlayer except = null;
            if (p instanceof ServerPlayer) {
                except = (ServerPlayer) p;
            }
            PacketDistributor.sendToPlayersNear(serverLevel, except, x, y, z, dist, packet);
        }
    }

    @Override
    public void setPartInteractionPlayer(Player player) {
        this.partInteractionPlayer.set(player);
    }

    @Override
    public CableRenderMode getCableRenderMode() {
        return this.getCableRenderModeForPlayer(partInteractionPlayer.get());
    }

    @Nullable
    @Override
    public MinecraftServer getCurrentServer() {
        return currentServer;
    }

    protected final CableRenderMode getCableRenderModeForPlayer(@Nullable Player player) {
        if (player != null) {
            if (AEItems.NETWORK_TOOL.is(player.getItemInHand(InteractionHand.MAIN_HAND))
                    || AEItems.NETWORK_TOOL.is(player.getItemInHand(InteractionHand.OFF_HAND))) {
                return CableRenderMode.CABLE_VIEW;
            }
        }

        return CableRenderMode.STANDARD;
    }
}
