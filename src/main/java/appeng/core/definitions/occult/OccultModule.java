package appeng.core.definitions.occult;

import com.mojang.logging.LogUtils;

import org.slf4j.Logger;

import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.registries.RegisterEvent;

import appeng.api.AECapabilities;
import appeng.api.behaviors.GenericSlotCapacities;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.stacks.AEKeyTypes;
import appeng.helpers.occult.MemoryCardEvents;
import appeng.blockentity.occult.SoulReliquaryBlockEntity;
import appeng.api.integrations.occultism.SpiritMachineEvents;
import appeng.server.occult.DemonPreviewCommand;
import appeng.server.occult.MinerKitCommand;
import appeng.server.occult.SpiritSummonCommand;
import appeng.api.integrations.occultism.infusion.RitualInfusions;
import appeng.core.network.occult.MachineStatusPayload;
import appeng.core.network.occult.AddReliquaryFilterPayload;
import appeng.core.network.occult.AddReliquaryTagPayload;
import appeng.core.network.occult.ConclaveStatePayload;
import appeng.core.network.occult.RitualTerminalStatePayload;
import appeng.core.network.occult.SetMachineFilterPayload;
import appeng.core.network.occult.SummonRequestPayload;
import appeng.core.network.occult.SummonerStatePayload;
import appeng.api.integrations.occultism.pattern.RitualPatternDecoder;
import appeng.api.integrations.occultism.soul.SoulEvents;
import appeng.api.integrations.occultism.soul.SoulKeyType;
import appeng.api.integrations.occultism.summoner.SummonRequestKeyType;
import appeng.init.client.occult.OccultClient;

/**
 * Occultism automation, ported from Occult AE by dyvehn. Only loaded when Occultism is installed: nothing outside this
 * class may touch the rest of the package without checking {@link #isActive()} first.
 */
public final class OccultModule {
    public static final Logger LOGGER = LogUtils.getLogger();

    private OccultModule() {
    }

    /**
     * Not active next to the original Occult AE, which does the same things.
     */
    public static boolean isActive() {
        var mods = ModList.get();
        return mods.isLoaded("occultism") && !mods.isLoaded("occultae");
    }

    public static void init(IEventBus modBus, ModContainer container) {
        ModRegistry.register(modBus);
        container.registerConfig(ModConfig.Type.COMMON, Config.SPEC, "ae2-occult-common.toml");

        modBus.addListener(OccultModule::commonSetup);
        modBus.addListener(OccultModule::registerCapabilities);
        modBus.addListener(OccultModule::registerKeyTypes);
        modBus.addListener(OccultModule::registerPayloads);

        NeoForge.EVENT_BUS.addListener(DemonPreviewCommand::register);
        NeoForge.EVENT_BUS.addListener(SpiritSummonCommand::register);
        NeoForge.EVENT_BUS.addListener(MinerKitCommand::register);
        NeoForge.EVENT_BUS.register(MemoryCardEvents.class);
        NeoForge.EVENT_BUS.register(SoulReliquaryBlockEntity.class);
        NeoForge.EVENT_BUS.register(SpiritMachineEvents.class);
        NeoForge.EVENT_BUS.register(RitualInfusions.class);
        NeoForge.EVENT_BUS.register(SoulEvents.class);

        if (FMLEnvironment.dist.isClient()) {
            OccultClient.init(modBus);
        }
    }

    private static void registerPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(AddReliquaryFilterPayload.TYPE, AddReliquaryFilterPayload.STREAM_CODEC,
                AddReliquaryFilterPayload::handle);
        registrar.playToServer(SetMachineFilterPayload.TYPE, SetMachineFilterPayload.STREAM_CODEC,
                SetMachineFilterPayload::handle);
        registrar.playToServer(AddReliquaryTagPayload.TYPE, AddReliquaryTagPayload.STREAM_CODEC,
                AddReliquaryTagPayload::handle);
        registrar.playToClient(MachineStatusPayload.TYPE, MachineStatusPayload.STREAM_CODEC,
                MachineStatusPayload::handle);
        registrar.playToClient(ConclaveStatePayload.TYPE, ConclaveStatePayload.STREAM_CODEC,
                ConclaveStatePayload::handle);
        registrar.playToServer(SummonRequestPayload.TYPE, SummonRequestPayload.STREAM_CODEC,
                SummonRequestPayload::handle);
        registrar.playToClient(SummonerStatePayload.TYPE, SummonerStatePayload.STREAM_CODEC,
                SummonerStatePayload::handle);
        registrar.playToClient(RitualTerminalStatePayload.TYPE, RitualTerminalStatePayload.STREAM_CODEC,
                RitualTerminalStatePayload::handle);
    }

    private static void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> PatternDetailsHelper.registerDecoder(RitualPatternDecoder.INSTANCE));
    }

    private static void registerKeyTypes(RegisterEvent event) {
        if (event.getRegistryKey().equals(Registries.BLOCK)) {
            AEKeyTypes.register(SoulKeyType.INSTANCE);
            AEKeyTypes.register(SummonRequestKeyType.INSTANCE);
            GenericSlotCapacities.register(SummonRequestKeyType.INSTANCE, 1L);
            GenericSlotCapacities.register(SoulKeyType.INSTANCE, 64L);
        }
    }

    private static void registerCapabilities(RegisterCapabilitiesEvent event) {
        var gridHost = AECapabilities.IN_WORLD_GRID_NODE_HOST;
        event.registerBlockEntity(gridHost, ModRegistry.RITUAL_CHAMBER_BE.get(), (be, context) -> be);
        event.registerBlockEntity(gridHost, ModRegistry.SOUL_RELIQUARY_BE.get(), (be, context) -> be);
        event.registerBlockEntity(gridHost, ModRegistry.LAMP_WARDEN_BE.get(), (be, context) -> be);
        event.registerBlockEntity(gridHost, ModRegistry.SUMMONER_BE.get(), (be, context) -> be);
        event.registerBlockEntity(gridHost, ModRegistry.SOUL_DISTILLER_BE.get(), (be, context) -> be);
        event.registerBlockEntity(gridHost, ModRegistry.ETHEREAL_CABLE_BE.get(), (be, context) -> be);
        event.registerBlockEntity(gridHost, ModRegistry.SPIRIT_MILL_BE.get(), (be, context) -> be);
        event.registerBlockEntity(gridHost, ModRegistry.SPIRIT_FURNACE_BE.get(), (be, context) -> be);
        event.registerBlockEntity(gridHost, ModRegistry.SPIRIT_CRYSTALLIZER_BE.get(), (be, context) -> be);
        event.registerBlockEntity(gridHost, ModRegistry.SPIRIT_TRADER_BE.get(), (be, context) -> be);
        event.registerBlockEntity(gridHost, ModRegistry.RITUAL_TERMINAL_BE.get(), (be, context) -> be);
        event.registerBlockEntity(gridHost, ModRegistry.CONCLAVE_THRONE_BE.get(), (be, context) -> be);

        var items = Capabilities.ItemHandler.BLOCK;
        event.registerBlockEntity(items, ModRegistry.SPIRIT_MILL_BE.get(), (be, side) -> be.externalHandler());
        event.registerBlockEntity(items, ModRegistry.SPIRIT_FURNACE_BE.get(), (be, side) -> be.externalHandler());
        event.registerBlockEntity(items, ModRegistry.SPIRIT_CRYSTALLIZER_BE.get(),
                (be, side) -> be.externalHandler());
        event.registerBlockEntity(items, ModRegistry.SPIRIT_TRADER_BE.get(), (be, side) -> be.externalHandler());
        event.registerBlockEntity(items, ModRegistry.RITUAL_CHAMBER_BE.get(), (be, side) -> be.automationStorage());
        event.registerBlockEntity(items, ModRegistry.SOUL_RELIQUARY_BE.get(),
                (be, side) -> be.soulContainerInput());
    }
}
