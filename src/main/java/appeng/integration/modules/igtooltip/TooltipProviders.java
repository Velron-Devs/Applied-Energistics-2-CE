package appeng.integration.modules.igtooltip;

import java.util.Locale;
import java.util.ServiceLoader;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.minecraft.resources.ResourceLocation;

import appeng.api.integrations.igtooltip.BaseClassRegistration;
import appeng.api.integrations.igtooltip.ClientRegistration;
import appeng.api.integrations.igtooltip.CommonRegistration;
import appeng.api.integrations.igtooltip.PartTooltips;
import appeng.api.integrations.igtooltip.TooltipProvider;
import appeng.api.parts.IPart;
import appeng.block.AEBaseEntityBlock;
import appeng.block.crafting.CraftingMonitorBlock;
import appeng.block.crafting.PatternProviderBlock;
import appeng.block.misc.ChargerBlock;
import appeng.block.networking.CableBusBlock;
import appeng.block.networking.CrystalResonanceGeneratorBlock;
import appeng.blockentity.AEBaseBlockEntity;
import appeng.blockentity.crafting.CraftingMonitorBlockEntity;
import appeng.blockentity.crafting.PatternProviderBlockEntity;
import appeng.blockentity.misc.ChargerBlockEntity;
import appeng.blockentity.networking.CableBusBlockEntity;
import appeng.blockentity.networking.CrystalResonanceGeneratorBlockEntity;
import appeng.core.AppEng;
import appeng.helpers.patternprovider.PatternProviderLogicHost;
import appeng.integration.modules.igtooltip.blocks.ChargerDataProvider;
import appeng.integration.modules.igtooltip.blocks.CraftingMonitorDataProvider;
import appeng.integration.modules.igtooltip.blocks.CrystalResonanceGeneratorProvider;
import appeng.integration.modules.igtooltip.blocks.GridNodeStateDataProvider;
import appeng.integration.modules.igtooltip.blocks.PatternProviderDataProvider;
import appeng.integration.modules.igtooltip.blocks.PowerStorageDataProvider;
import appeng.integration.modules.igtooltip.parts.AnnihilationPlaneDataProvider;
import appeng.integration.modules.igtooltip.parts.ChannelDataProvider;
import appeng.integration.modules.igtooltip.parts.GridNodeStateProvider;
import appeng.integration.modules.igtooltip.parts.P2PStateDataProvider;
import appeng.integration.modules.igtooltip.parts.PartHostTooltips;
import appeng.integration.modules.igtooltip.parts.StorageMonitorDataProvider;
import appeng.parts.AEBasePart;
import appeng.parts.automation.AnnihilationPlanePart;
import appeng.parts.networking.IUsedChannelProvider;
import appeng.parts.p2p.P2PTunnelPart;
import appeng.parts.reporting.AbstractMonitorPart;

public final class TooltipProviders implements TooltipProvider {

    private static final Logger LOG = LoggerFactory.getLogger(TooltipProviders.class);

    public static final ServiceLoader<TooltipProvider> LOADER = ServiceLoader.load(TooltipProvider.class,
            TooltipProviders.class.getClassLoader());

    static {
        // We just have to do this once
        PartTooltips.addBody(IUsedChannelProvider.class, new ChannelDataProvider());
        PartTooltips.addServerData(IUsedChannelProvider.class, new ChannelDataProvider());
        PartTooltips.addBody(AbstractMonitorPart.class, new StorageMonitorDataProvider());
        PartTooltips.addBody(AnnihilationPlanePart.class, new AnnihilationPlaneDataProvider());
        PartTooltips.addServerData(AnnihilationPlanePart.class, new AnnihilationPlaneDataProvider());
        PartTooltips.addBody(IPart.class, new GridNodeStateProvider());
        PartTooltips.addServerData(IPart.class, new GridNodeStateProvider());
        PartTooltips.addBody(P2PTunnelPart.class, new P2PStateDataProvider());
        PartTooltips.addServerData(P2PTunnelPart.class, new P2PStateDataProvider());
        PartTooltips.addBody(PatternProviderLogicHost.class, new PatternProviderDataProvider());
        PartTooltips.addServerData(PatternProviderLogicHost.class, new PatternProviderDataProvider());
        PartTooltips.addBody(AEBasePart.class, DebugProvider::providePartBody, DEBUG_PRIORITY);
        PartTooltips.addServerData(AEBasePart.class, DebugProvider::providePartData, DEBUG_PRIORITY);
    }

    /*
     * Jade keeps only one provider per id, picked at random on each launch. Base classes registered by other mods would
     * therefore randomly replace AE2's own lines, so they get an id of their own.
     * See https://github.com/SadBazooka/ae2tooltipfix (MIT) for the original report of this problem.
     */
    private static ResourceLocation uniqueId(ResourceLocation id, Class<?> blockEntityClass) {
        if (blockEntityClass.getName().startsWith("appeng.")) {
            return id;
        }
        var suffix = blockEntityClass.getName().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", ".");
        return id.withSuffix("/" + suffix);
    }

    public static void loadCommon(CommonRegistration registration) {
        var baseClasses = new BaseClassRegistrationImpl();

        for (var provider : TooltipProviders.LOADER) {
            provider.registerCommon(registration);
            provider.registerBlockEntityBaseClasses(baseClasses);
        }

        for (var clazz : baseClasses.getBaseClasses()) {
            LOG.debug("Registering default-data for BE {} and sub-classes", clazz);
            registration.addBlockEntityData(uniqueId(AppEng.makeId("grid_node"), clazz.blockEntity()), clazz.blockEntity(),
                    new GridNodeStateDataProvider());
            registration.addBlockEntityData(uniqueId(AppEng.makeId("power_storage"), clazz.blockEntity()), clazz.blockEntity(),
                    new PowerStorageDataProvider());
            registration.addBlockEntityData(uniqueId(AppEng.makeId("debug"), clazz.blockEntity()), clazz.blockEntity(),
                    DebugProvider::provideBlockEntityData);
        }

        for (var clazz : baseClasses.getPartHostClasses()) {
            LOG.debug("Registering part host provider for {} and sub-classes", clazz);
            registration.addBlockEntityData(
                    AppEng.makeId("base_" + clazz.blockEntity().getSimpleName().toLowerCase(Locale.ROOT)),
                    clazz.blockEntity(),
                    PartHostTooltips::provideServerData);
        }
    }

    public static void loadClient(ClientRegistration registration) {
        var baseClasses = new BaseClassRegistrationImpl();

        for (var provider : TooltipProviders.LOADER) {
            provider.registerClient(registration);
            provider.registerBlockEntityBaseClasses(baseClasses);
        }

        for (var clazz : baseClasses.getBaseClasses()) {
            LOG.debug("Registering default client providers for BE {} and sub-classes", clazz);
            registration.addBlockEntityBody(
                    clazz.blockEntity(),
                    clazz.block(),
                    uniqueId(TooltipIds.POWER_STORAGE, clazz.blockEntity()),
                    new PowerStorageDataProvider());
            registration.addBlockEntityBody(
                    clazz.blockEntity(),
                    clazz.block(),
                    uniqueId(TooltipIds.GRID_NODE_STATE, clazz.blockEntity()),
                    new GridNodeStateDataProvider());
            registration.addBlockEntityBody(
                    clazz.blockEntity(),
                    clazz.block(),
                    uniqueId(TooltipIds.DEBUG, clazz.blockEntity()),
                    DebugProvider::provideBlockEntityBody,
                    TooltipProvider.DEBUG_PRIORITY);
        }

        for (var clazz : baseClasses.getPartHostClasses()) {
            LOG.debug("Registering part host provider for {} and sub-classes", clazz);
            registration.addBlockEntityName(
                    clazz.blockEntity(),
                    clazz.block(),
                    TooltipIds.PART_NAME,
                    PartHostTooltips::getName);
            registration.addBlockEntityIcon(
                    clazz.blockEntity(),
                    clazz.block(),
                    TooltipIds.PART_ICON,
                    PartHostTooltips::getIcon);
            registration.addBlockEntityBody(
                    clazz.blockEntity(),
                    clazz.block(),
                    TooltipIds.PART_TOOLTIP,
                    PartHostTooltips::buildTooltip);
            registration.addBlockEntityModName(
                    clazz.blockEntity(),
                    clazz.block(),
                    TooltipIds.PART_MOD_NAME,
                    PartHostTooltips::getModName);
        }
    }

    @Override
    public void registerCommon(CommonRegistration registration) {
        registration.addBlockEntityData(
                AppEng.makeId("pattern_provider"),
                PatternProviderBlockEntity.class,
                new PatternProviderDataProvider());
        if (net.neoforged.fml.ModList.get().isLoaded(appeng.core.definitions.OritechBlockType.MOD_ID)) {
            appeng.api.integrations.oritech.OritechTooltips.registerCommon(registration);
        }
        registration.addBlockEntityData(
                AppEng.makeId("spawner"),
                appeng.blockentity.spawner.MESpawnerBlockEntity.class,
                new appeng.api.integrations.igtooltip.spawner.SpawnerTooltips.Spawner());
        registration.addBlockEntityData(
                AppEng.makeId("spawner_controller"),
                appeng.blockentity.spawner.SpawnerControllerBlockEntity.class,
                new appeng.api.integrations.igtooltip.spawner.SpawnerTooltips.Controller());
    }

    @Override
    public void registerClient(ClientRegistration registration) {
        registerSpawnerBodies(registration);
        if (net.neoforged.fml.ModList.get().isLoaded(appeng.core.definitions.OritechBlockType.MOD_ID)) {
            appeng.api.integrations.oritech.OritechTooltips.registerClient(registration);
        }
        registration.addBlockEntityBody(
                CrystalResonanceGeneratorBlockEntity.class,
                CrystalResonanceGeneratorBlock.class,
                TooltipIds.CHARGER,
                new CrystalResonanceGeneratorProvider());
        registration.addBlockEntityBody(
                ChargerBlockEntity.class,
                ChargerBlock.class,
                TooltipIds.CHARGER,
                new ChargerDataProvider());
        registration.addBlockEntityBody(
                CraftingMonitorBlockEntity.class,
                CraftingMonitorBlock.class,
                TooltipIds.CRAFTING_MONITOR,
                new CraftingMonitorDataProvider());
        registration.addBlockEntityBody(
                PatternProviderBlockEntity.class,
                PatternProviderBlock.class,
                TooltipIds.PATTERN_PROVIDER,
                new PatternProviderDataProvider());
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    private static void registerSpawnerBodies(ClientRegistration registration) {
        registration.addBlockEntityBody(
                appeng.blockentity.spawner.MESpawnerBlockEntity.class,
                (Class) appeng.block.spawner.SpawnerMachineBlock.class,
                AppEng.makeId("spawner"),
                new appeng.api.integrations.igtooltip.spawner.SpawnerTooltips.Spawner());
        registration.addBlockEntityBody(
                appeng.blockentity.spawner.SpawnerControllerBlockEntity.class,
                (Class) appeng.block.spawner.SpawnerMachineBlock.class,
                AppEng.makeId("spawner_controller"),
                new appeng.api.integrations.igtooltip.spawner.SpawnerTooltips.Controller());
    }

    @Override
    public void registerBlockEntityBaseClasses(BaseClassRegistration registration) {
        registration.addBaseBlockEntity(AEBaseBlockEntity.class, AEBaseEntityBlock.class);
        registration.addPartHost(CableBusBlockEntity.class, CableBusBlock.class);
    }
}
