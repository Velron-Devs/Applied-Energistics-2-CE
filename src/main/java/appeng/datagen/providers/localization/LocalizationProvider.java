package appeng.datagen.providers.localization;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CompletableFuture;

import com.google.common.base.Preconditions;
import com.google.gson.JsonObject;

import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.DataProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import appeng.api.config.PowerUnit;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEEntities;
import appeng.core.definitions.AEItems;
import appeng.core.localization.ButtonToolTips;
import appeng.core.localization.GuiText;
import appeng.core.localization.InGameTooltip;
import appeng.core.localization.ItemModText;
import appeng.core.localization.LocalizationEnum;
import appeng.core.localization.PlayerMessages;
import appeng.datagen.providers.IAE2DataProvider;
import appeng.integration.modules.emi.EmiText;
import appeng.integration.modules.igtooltip.TooltipIds;

public class LocalizationProvider implements IAE2DataProvider {
    private final Map<String, String> localizations = new HashMap<>();

    private final DataGenerator generator;

    private boolean wasSaved = false;

    public LocalizationProvider(DataGenerator generator) {
        this.generator = generator;
    }

    @Override
    public final CompletableFuture<?> run(CachedOutput cache) {
        for (var block : AEBlocks.getBlocks()) {
            add("block.ae2." + block.id().getPath(), block.getEnglishName());
        }
        for (var item : AEItems.getItems()) {
            add("item.ae2." + item.id().getPath(), item.getEnglishName());
        }
        for (var entry : AEEntities.ENTITY_ENGLISH_NAMES.entrySet()) {
            add("entity.ae2." + entry.getKey(), entry.getValue());
        }

        addEnum(GuiText.class);
        addEnum(appeng.core.localization.TierText.class);
        addEnum(appeng.core.localization.AgricultureText.class);
        addEnum(appeng.core.localization.MultiplierText.class);
        addEnum(appeng.resourcecells.ResourceText.class);
        // Only registered with Botania installed, which data generation does not have
        add("block.ae2.fluix_mana_pool", "Fluix Mana Pool");
        add("item.ae2.mana_p2p_tunnel", "Mana P2P Tunnel");
        for (var tier : java.util.List.of("1k", "4k", "16k", "64k", "256k")) {
            add("item.ae2.portable_mana_cell_" + tier, tier + " Portable Mana Cell");
        }
        addEnum(appeng.api.integrations.mekanism.ChemicalText.class);
        addEnum(appeng.core.localization.CraftingAssemblerText.class);
        addEnum(appeng.core.localization.ConnectorText.class);
        addEnum(appeng.core.localization.SoulCardText.class);
        addEnum(appeng.core.localization.OritechText.class);
        for (var type : appeng.core.definitions.OritechBlockType.values()) {
            add("block.ae2." + type.id(), type.englishName());
        }
        addEnum(appeng.core.localization.InfinityText.class);
        addEnum(appeng.core.localization.SpawnerText.class);
        appeng.core.localization.MachinesText.addTo(this::add);
        addEnum(appeng.core.localization.UploadText.class);
        appeng.core.localization.AstralText.addTo(this::add);
        addEnum(appeng.core.localization.SchematicannonText.class);
        addEnum(ButtonToolTips.class);
        addEnum(PlayerMessages.class);
        addEnum(InGameTooltip.class);
        addEnum(ItemModText.class);
        addEnum(EmiText.class);
        // Can't implement LocalizationEnum since it's not in the API, but PowerUnits is
        for (var powerUnit : PowerUnit.values()) {
            add(powerUnit.unlocalizedName, powerUnit.symbolName);
        }

        generateJadeLocalizations();
        generateLocalizations();
        generateTagLocalizations();

        return save(cache, localizations);
    }

    private void generateJadeLocalizations() {
        addJadeProviderDisplayName(TooltipIds.DEBUG, "AE2 Debug Info");
        addJadeProviderDisplayName(TooltipIds.GRID_NODE_STATE, "AE2 Network State");
        addJadeProviderDisplayName(TooltipIds.POWER_STORAGE, "AE2 Power State");
        addJadeProviderDisplayName(TooltipIds.CRAFTING_MONITOR, "AE2 Crafting Monitor");
        addJadeProviderDisplayName(TooltipIds.PATTERN_PROVIDER, "AE2 Pattern Provider");
        addJadeProviderDisplayName(TooltipIds.CHARGER, "AE2 Charger");
        addJadeProviderDisplayName(appeng.core.AppEng.makeId("spawner"), "AE2 ME Spawner");
        addJadeProviderDisplayName(appeng.core.AppEng.makeId("spawner_controller"), "AE2 Spawner Controller");
        addJadeProviderDisplayName(appeng.core.AppEng.makeId("oritech_addon_node"), "AE2 Oritech Addon Network");
        addJadeProviderDisplayName(appeng.core.AppEng.makeId("oritech_addon_status"), "AE2 Oritech Addon Status");
        addJadeProviderDisplayName(appeng.core.AppEng.makeId("oritech_addon_provider"), "AE2 Oritech Pattern Addon");
        addJadeProviderDisplayName(appeng.core.AppEng.makeId("oritech_core_node"), "AE2 Oritech Core Network");
        addJadeProviderDisplayName(appeng.core.AppEng.makeId("oritech_core_status"), "AE2 Oritech Core Status");
        addJadeProviderDisplayName(appeng.core.AppEng.makeId("oritech_core_provider"), "AE2 Oritech Pattern Core");
        addJadeProviderDisplayName(TooltipIds.PART_NAME, "AE2 Part Name");
        addJadeProviderDisplayName(TooltipIds.PART_ICON, "AE2 Part Icon");
        addJadeProviderDisplayName(TooltipIds.PART_MOD_NAME, "AE2 Mod Name");
        addJadeProviderDisplayName(TooltipIds.PART_TOOLTIP, "AE2 Part Tooltip");
    }

    private void addJadeProviderDisplayName(ResourceLocation providerId, String name) {
        add("config.jade.plugin_" + providerId.getNamespace() + "." + providerId.getPath(), name);
    }

    public <T extends Enum<T> & LocalizationEnum> void addEnum(Class<T> localizedEnum) {
        for (var enumConstant : localizedEnum.getEnumConstants()) {
            add(enumConstant.getTranslationKey(), enumConstant.getEnglishText());
        }
    }

    public Component component(String key, String text) {
        add(key, text);
        return Component.translatable(key);
    }

    public void add(String key, String text) {
        Preconditions.checkState(!wasSaved, "Cannot add more translations after they were already saved");
        var previous = localizations.put(key, text);
        if (previous != null) {
            throw new IllegalStateException("Localization key " + key + " is already translated to: " + previous);
        }
    }

    private void generateTagLocalizations() {
        add("tag.item.ae2.p2p_attunements.chemical_p2p_tunnel", "Chemical P2P Tunnel Attunement");
        OccultEnglish.add(this::add);

        add("tag.item.ae2.all_certus_quartz", "All Certus Quartz");
        add("tag.item.ae2.all_fluix", "All Fluix");
        add("tag.item.ae2.all_nether_quartz", "All Nether Quartz");
        add("tag.item.ae2.all_quartz", "All Quartz");
        add("tag.item.ae2.all_quartz_dust", "All Quartz Dusts");
        add("tag.item.ae2.blacklisted.annihilation_plane", "Ignored by Annihilation Planes");
        add("tag.block.ae2.blacklisted.annihilation_plane", "Ignored by Annihilation Planes");
        add("tag.fluid.ae2.blacklisted.annihilation_plane", "Ignored by Annihilation Planes");
        add("tag.block.ae2.blacklisted.spatial", "Ignored by Spatial Storage");
        add("tag.block.ae2.growth_acceleratable", "Can Be Growth Accelerated");
        add("tag.block.ae2.whitelisted.facades", "Usable as Facades");
        add("tag.item.ae2.can_remove_color", "Can Remove Color");
        add("tag.item.ae2.covered_cable", "Covered Cables");
        add("tag.item.ae2.covered_dense_cable", "Dense Covered Cables");
        add("tag.item.ae2.glass_cable", "Glass Cables");
        add("tag.item.ae2.smart_cable", "Smart Cables");
        add("tag.item.ae2.smart_dense_cable", "Dense Smart Cables");
        add("tag.item.ae2.super_dense_cable", "Super Dense Cables");
        add("tag.item.ae2.super_smart_cable", "Super Smart Cables");
        add("tag.item.ae2.hyper_dense_cable", "Hyper Dense Cables");
        add("tag.item.ae2.hyper_smart_cable", "Hyper Smart Cables");
        add("tag.item.ae2.ultra_dense_cable", "Ultra Dense Cables");
        add("tag.item.ae2.ultra_smart_cable", "Ultra Smart Cables");
        add("tag.item.ae2.illuminated_panel", "Illuminated Panels");
        add("tag.item.ae2.inscriber_presses", "Inscriber Presses");
        add("tag.item.ae2.interface", "ME Interfaces");
        add("tag.item.ae2.pattern_provider", "Pattern Providers");
        add("tag.item.ae2.knife", "Cutting Knives");
        add("tag.item.ae2.lumen_paint_balls", "Lumen Paint Balls");
        add("tag.item.ae2.paint_balls", "Paint Balls");
        add("tag.item.ae2.metal_ingots", "Metal Ingots");
        add("tag.item.ae2.no_restock", "Never Restocked");
        add("tag.item.ae2.p2p_attunements.fe_p2p_tunnel", "Attunes to FE P2P");
        add("tag.item.ae2.p2p_attunements.fluid_p2p_tunnel", "Attunes to Fluid P2P");
        add("tag.item.ae2.p2p_attunements.item_p2p_tunnel", "Attunes to Item P2P");
        add("tag.item.ae2.p2p_attunements.light_p2p_tunnel", "Attunes to Light P2P");
        add("tag.item.ae2.p2p_attunements.me_p2p_tunnel", "Attunes to ME P2P");
        add("tag.item.ae2.p2p_attunements.redstone_p2p_tunnel", "Attunes to Redstone P2P");
        add("tag.item.ae2.quartz_axe", "Quartz Axes");
        add("tag.item.ae2.quartz_hoe", "Quartz Hoes");
        add("tag.item.ae2.quartz_pickaxe", "Quartz Pickaxes");
        add("tag.item.ae2.quartz_shovel", "Quartz Shovels");
        add("tag.item.ae2.quartz_sword", "Quartz Swords");
        add("tag.item.ae2.quartz_wrench", "Quartz Wrenches");
        add("tag.item.c.dusts.certus_quartz", "Certus Quartz Dusts");
        add("tag.item.c.dusts.ender_pearl", "Ender Dusts");
        add("tag.item.c.dusts.fluix", "Fluix Dusts");
        add("tag.item.c.dusts.sky_stone", "Sky Stone Dusts");
        add("tag.item.c.gems.certus_quartz", "Certus Quartz Gems");
        add("tag.item.c.gems.fluix", "Fluix Crystals");
        add("tag.item.c.ores.certus_quartz", "Certus Quartz Ores");
        add("tag.block.c.ores.certus_quartz", "Certus Quartz Ores");
        add("tag.item.c.storage_blocks.certus_quartz", "Certus Quartz Blocks");
        add("tag.block.c.storage_blocks.certus_quartz", "Certus Quartz Blocks");
        add("tag.item.c.silicon", "Silicon");
    }

    private void generateLocalizations() {
        add("ae2.permission_denied", "You lack permission to access this.");
        add("dimension.ae2.spatial_storage", "Spatial Storage");
        add("biome.ae2.spatial_storage", "Spatial Storage");
        add("commands.ae2.ChunkLoggerOff", "Chunk Logging is now off");
        add("commands.ae2.ChunkLoggerOn", "Chunk Logging is now on");
        add("commands.ae2.permissions", "You do not have adequate permissions to run this command.");
        add("commands.ae2.usage",
                "Commands provided by Applied Energistics 2 - use /ae2 list for a list, and /ae2 help _____ for help with a command.");
        add("death.attack.matter_cannon", "%1$s was shot by %2$s");
        add("death.attack.matter_cannon.item", "%1$s was shot by %2$s using %3$s");
        add("entity.minecraft.villager.ae2.fluix_researcher", "Fluix Researcher");
        add("gui.ae2.PatternEncoding.primary_processing_result_hint",
                "Can be requested through the automated crafting system.");
        add("gui.ae2.PatternEncoding.primary_processing_result_tooltip", "Primary Processing Result");
        add("gui.ae2.PatternEncoding.secondary_processing_result_hint",
                "Can not be directly requested through the automated crafting system, but will be used before stored items in multi-step recipes.");
        add("gui.ae2.PatternEncoding.secondary_processing_result_tooltip", "Secondary Processing Result");
        add("key.ae2.category", "Applied Energistics 2");
        add("key.ae2.portable_chemical_cell", "Open Portable Chemical Cell");
        add("key.ae2.portable_fluid_cell", "Open Portable Fluid Cell");
        add("key.ae2.portable_item_cell", "Open Portable Item Cell");
        add("key.ae2.wireless_terminal", "Open Wireless Terminal");
        add("key.ae2.wireless_pattern_encoding_terminal", "Open Wireless Pattern Encoding Terminal");
        add("key.ae2.wireless_pattern_access_terminal", "Open Wireless Pattern Access Terminal");
        add("key.ae2.wireless_filter_terminal", "Open Wireless Filter Terminal");
        add("key.ae2.wireless_drive_terminal", "Open Wireless Drive Terminal");
        add("key.ae2.wireless_restock", "Toggle Restock");
        add("key.ae2.search_viewer_ingredient", "Search Terminal for Hovered Ingredient");
        add("key.ae2.wireless_magnet", "Cycle Magnet Card Mode");
        add("key.ae2.wireless_stow", "Stow Held Stack into ME Network");
        add("key.ae2.guide", "Open Guide for Items");
        add("key.ae2.mouse_wheel_item_modifier", "Modifier for Mouse-Wheel Items");
        add("key.ae2.part_placement_opposite", "Place Parts on Opposite Side");
        add("key.ae2.pin_entry", "Pin Terminal Entry");
        add("key.ae2.favorite_entry", "Mark Favorite (hold and click)");
        add("key.toggle_focus.desc", "Toggle search box focus");
        add("stat.ae2.items_extracted", "Items extracted from ME Storage");
        add("stat.ae2.items_inserted", "Items added to ME Storage");
        add("theoneprobe.ae2.channels", "%1$d Channels");
        add("theoneprobe.ae2.channels_of", "%1$d of %2$d Channels");
        add("theoneprobe.ae2.contains", "Contains");
        add("theoneprobe.ae2.crafting", "Crafting: %1$s");
        add("theoneprobe.ae2.device_missing_channel", "Device Missing Channel");
        add("theoneprobe.ae2.device_offline", "Device Offline");
        add("theoneprobe.ae2.device_online", "Device Online");
        add("theoneprobe.ae2.locked", "Locked");
        add("theoneprobe.ae2.nested_p2p_tunnel", "Error: Nested P2P Tunnel");
        add("theoneprobe.ae2.p2p_frequency", "Frequency: %1$s");
        add("theoneprobe.ae2.p2p_input_many_outputs", "Linked (Input Side) - %d Outputs");
        add("theoneprobe.ae2.p2p_input_one_output", "Linked (Input Side)");
        add("theoneprobe.ae2.p2p_output", "Linked (Output Side)");
        add("theoneprobe.ae2.p2p_unlinked", "Unlinked");
        add("theoneprobe.ae2.showing", "Showing");
        add("theoneprobe.ae2.stored_energy", "%1$d / %2$d");
        add("theoneprobe.ae2.unlocked", "Unlocked");
    }

    private CompletableFuture<?> save(CachedOutput cache, Map<String, String> localizations) {
        wasSaved = true;

        var path = this.generator.getPackOutput().getOutputFolder().resolve("assets/ae2/lang/en_us.json");

        // Dump the translation in ascending order
        var sorted = new TreeMap<>(localizations);
        var jsonLocalization = new JsonObject();
        for (var entry : sorted.entrySet()) {
            jsonLocalization.addProperty(entry.getKey(), entry.getValue());
        }

        return DataProvider.saveStable(cache, jsonLocalization, path);
    }

    @Override
    public String getName() {
        return "Localization (en_us)";
    }
}
