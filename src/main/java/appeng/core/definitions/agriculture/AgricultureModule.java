package appeng.core.definitions.agriculture;

import static appeng.block.AEBaseBlock.metalProps;

import java.util.Objects;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.data.loading.DatagenModLoader;

import appeng.api.upgrades.Upgrades;
import appeng.block.agriculture.ChamberBlock;
import appeng.blockentity.agriculture.BiomaterialChamberBlockEntity;
import appeng.blockentity.agriculture.CropChamberBlockEntity;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.DeferredBlockEntityType;
import appeng.core.definitions.ItemDefinition;
import appeng.init.client.agriculture.AgricultureClient;
import appeng.items.agriculture.MilkProteinItem;
import appeng.menu.agriculture.BiomaterialChamberMenu;
import appeng.menu.agriculture.CropChamberMenu;

/**
 * Crop and livestock automation for Mystical Agriculture, ported from AppliedAgriculture by CreativeEVW. Nothing is
 * registered without Mystical Agriculture (except during data generation), so every definition here is null then: check
 * {@link #isActive()} first.
 */
public final class AgricultureModule {
    public static final int UPGRADE_SLOTS = 8;

    @Nullable
    private static BlockDefinition<ChamberBlock<CropChamberBlockEntity>> cropChamber;
    @Nullable
    private static BlockDefinition<ChamberBlock<BiomaterialChamberBlockEntity>> biomaterialChamber;
    @Nullable
    private static DeferredBlockEntityType<CropChamberBlockEntity> cropChamberEntity;
    @Nullable
    private static DeferredBlockEntityType<BiomaterialChamberBlockEntity> biomaterialChamberEntity;
    @Nullable
    private static ItemDefinition<Item> amplificationCard;
    @Nullable
    private static ItemDefinition<Item> yieldSynthesisCard;
    @Nullable
    private static ItemDefinition<MilkProteinItem> milkProtein;
    @Nullable
    private static ItemDefinition<Item> fungusMixture;

    private AgricultureModule() {
    }

    /**
     * Not active next to the original AppliedAgriculture, which does the same things.
     */
    public static boolean isActive() {
        if (DatagenModLoader.isRunningDataGen()) {
            return true;
        }
        var mods = ModList.get();
        return mods.isLoaded("mysticalagriculture") && !mods.isLoaded("appliedagriculture");
    }

    public static void init(IEventBus modBus) {
        if (!isActive()) {
            return;
        }

        cropChamber = AEBlocks.block("Crop Assembly Chamber", AppEng.makeId("crop_assembly_chamber"),
                () -> new ChamberBlock<CropChamberBlockEntity>(metalProps().noOcclusion()));
        biomaterialChamber = AEBlocks.block("Biomaterial Synthesis Chamber",
                AppEng.makeId("biomaterial_synthesis_chamber"),
                () -> new ChamberBlock<BiomaterialChamberBlockEntity>(metalProps().noOcclusion()));

        amplificationCard = AEItems.item("Amplification Card", AppEng.makeId("amplification_card"),
                Upgrades::createUpgradeCardItem);
        yieldSynthesisCard = AEItems.item("Yield Synthesis Card", AppEng.makeId("yield_synthesis_card"),
                Upgrades::createUpgradeCardItem);
        milkProtein = AEItems.item("Milk Protein", AppEng.makeId("milk_protein"),
                p -> new MilkProteinItem(p.food(
                        new FoodProperties.Builder().nutrition(3).saturationModifier(0.5f).build())));
        fungusMixture = AEItems.item("Fungus Mixture", AppEng.makeId("fungus_mixture"),
                p -> new Item(p.food(
                        new FoodProperties.Builder().nutrition(6).saturationModifier(0.6f).build())));

        cropChamberEntity = AEBlockEntities.create("crop_assembly_chamber", CropChamberBlockEntity.class,
                CropChamberBlockEntity::new, cropChamber);
        biomaterialChamberEntity = AEBlockEntities.create("biomaterial_synthesis_chamber",
                BiomaterialChamberBlockEntity.class, BiomaterialChamberBlockEntity::new, biomaterialChamber);

        // Loads the classes, which queues the menu types for registration
        Objects.requireNonNull(CropChamberMenu.TYPE);
        Objects.requireNonNull(BiomaterialChamberMenu.TYPE);

        modBus.addListener((RegisterCapabilitiesEvent event) -> event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK, cropChamberEntity.get(), (be, side) -> be.waterTank()));
        modBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(() -> {
            Upgrades.add(amplificationCard, cropChamber, 6);
            Upgrades.add(AEItems.SPEED_CARD, cropChamber, 2);
            Upgrades.add(yieldSynthesisCard, biomaterialChamber, 6);
            Upgrades.add(AEItems.SPEED_CARD, biomaterialChamber, 2);
        }));
        if (FMLEnvironment.dist.isClient()) {
            AgricultureClient.register(modBus);
        }
    }

    public static BlockDefinition<ChamberBlock<CropChamberBlockEntity>> cropChamber() {
        return Objects.requireNonNull(cropChamber);
    }

    public static BlockDefinition<ChamberBlock<BiomaterialChamberBlockEntity>> biomaterialChamber() {
        return Objects.requireNonNull(biomaterialChamber);
    }

    public static DeferredBlockEntityType<CropChamberBlockEntity> cropChamberEntity() {
        return Objects.requireNonNull(cropChamberEntity);
    }

    public static DeferredBlockEntityType<BiomaterialChamberBlockEntity> biomaterialChamberEntity() {
        return Objects.requireNonNull(biomaterialChamberEntity);
    }

    public static ItemDefinition<Item> amplificationCard() {
        return Objects.requireNonNull(amplificationCard);
    }

    public static ItemDefinition<Item> yieldSynthesisCard() {
        return Objects.requireNonNull(yieldSynthesisCard);
    }

    public static ItemDefinition<MilkProteinItem> milkProtein() {
        return Objects.requireNonNull(milkProtein);
    }

    public static ItemDefinition<Item> fungusMixture() {
        return Objects.requireNonNull(fungusMixture);
    }
}
