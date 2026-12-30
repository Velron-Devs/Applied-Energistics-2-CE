package appeng.datagen.providers.localization;

import com.google.common.base.Preconditions;

import net.minecraft.data.DataGenerator;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import appeng.api.config.PowerUnit;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEEntities;
import appeng.core.definitions.AEItems;
import appeng.core.localization.ButtonToolTips;
import appeng.core.localization.GuiText;
import appeng.core.localization.InGameTooltip;
import appeng.core.localization.ItemModText;
import appeng.core.localization.LocalizationEnum;
import appeng.core.localization.PlayerMessages;
import appeng.integration.modules.emi.EmiText;
import appeng.integration.modules.igtooltip.TooltipIds;

/**
 * English, collected from where the texts are defined. The other languages are in the languages package.
 */
public class LocalizationProvider extends OrderedLanguageProvider {
    private boolean wasSaved = false;

    public LocalizationProvider(DataGenerator generator) {
        super(generator.getPackOutput(), AppEng.MOD_ID, "en_us", AE2LanguageOrder.ORDER);
    }

    @Override
    protected void addTranslations() {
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
        addEnum(appeng.core.localization.InfinityText.class);
        addEnum(appeng.core.localization.UploadText.class);
        addEnum(appeng.core.localization.SpawnerText.class);
        addEnum(appeng.core.localization.MachinesText.class);
        addEnum(appeng.resourcecells.ResourceText.class);
        addEnum(appeng.resourcecells.compat.soul.SoulText.class);
        addEnum(appeng.integration.modules.occultism.OccultismText.class);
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

        wasSaved = true;
    }

    private void generateJadeLocalizations() {
        addJadeProviderDisplayName(TooltipIds.DEBUG, "AE2 Debug Info");
        addJadeProviderDisplayName(TooltipIds.GRID_NODE_STATE, "AE2 Network State");
        addJadeProviderDisplayName(TooltipIds.POWER_STORAGE, "AE2 Power State");
        addJadeProviderDisplayName(TooltipIds.CRAFTING_MONITOR, "AE2 Crafting Monitor");
        addJadeProviderDisplayName(TooltipIds.PATTERN_PROVIDER, "AE2 Pattern Provider");
        addJadeProviderDisplayName(TooltipIds.CHARGER, "AE2 Charger");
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
            // Without a text of its own, it is one of Minecraft's
            if (enumConstant.getEnglishText() != null) {
                add(enumConstant.getTranslationKey(), enumConstant.getEnglishText());
            }
        }
    }

    public Component component(String key, String text) {
        add(key, text);
        return Component.translatable(key);
    }

    @Override
    public void add(String key, String text) {
        Preconditions.checkState(!wasSaved, "Cannot add more translations after they were already saved");
        super.add(key, text);
    }

    private void generateTagLocalizations() {
        add("tag.item.ae2.all_certus_quartz", "All Certus Quartz");
        add("tag.item.ae2.all_fluix", "All Fluix");
        add("tag.item.ae2.all_nether_quartz", "All Nether Quartz");
        add("tag.item.ae2.all_quartz", "All Quartz");
        add("tag.item.ae2.all_quartz_dust", "All Quartz Dusts");
        add("tag.item.ae2.blood_cell_materials", "Blood Cell Materials");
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
        add("tag.item.ae2.hyper_dense_cable", "Hyper Dense Cables");
        add("tag.item.ae2.ultra_dense_cable", "Ultra Dense Cables");
        add("tag.item.ae2.super_smart_cable", "Super Smart Cables");
        add("tag.item.ae2.hyper_smart_cable", "Hyper Smart Cables");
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
        // These only exist if the mod they are for is there, which is not the case here
        add("block.ae2.fluix_mana_pool", "Fluix Mana Pool");
        add("block.ae2.me_source_jar", "ME Source Jar");
        add("block.ae2.source_acceptor", "Source Acceptor");
        add("item.ae2.cable_source_acceptor", "Source Acceptor");
        add("item.ae2.creative_mana_storage_cell", "Creative ME Mana Cell");
        add("block.ae2.soul_collector", "Soul Collector");
        add("block.ae2.soul_broadcast", "Soul Broadcast");
        add("item.ae2.range_card", "Range Card");
        add("item.ae2.soul_card", "Soul Card");
        add("item.ae2.ender_star", "Ender Star");
        add("item.ae2.broadcast_connect_tool", "Broadcast Connect Tool");
        add("block.ae2.soul_reliquary", "Soul Altar");
        add("item.ae2.reliquary_card_range", "Altar Range Card");
        add("item.ae2.reliquary_card_amplifier", "Altar Amplifier Card");
        add("item.ae2.soul_designator", "Soul Designator");
        add("item.ae2.mob_soul_storage_cell_1k", "1k ME Mob Soul Storage Cell");
        add("item.ae2.mob_soul_storage_cell_4k", "4k ME Mob Soul Storage Cell");
        add("item.ae2.mob_soul_storage_cell_16k", "16k ME Mob Soul Storage Cell");
        add("item.ae2.mob_soul_storage_cell_64k", "64k ME Mob Soul Storage Cell");
        add("item.ae2.spirit_quartz", "Spirit Quartz");
        add("item.ae2.anima_alloy_ingot", "Anima Alloy");
        add("item.ae2.anima_press", "Inscriber Anima Press");
        add("item.ae2.printed_anima_circuit", "Printed Anima Circuit");
        add("item.ae2.anima_processor", "Anima Processor");
        add("item.ae2.chalk_anima", "Anima Chalk");
        add("item.ae2.chalk_anima_impure", "Impure Anima Chalk");
        add("block.ae2.chalk_glyph_anima", "Anima Chalk Glyph");
        add("ritual.ae2.sacrifice.anima_donors", "a common mob");
        add("ritual.ae2.craft_anima_alloy.started", "Starting the ritual: Craft Anima Alloy.");
        add("ritual.ae2.craft_anima_alloy.finished", "Ritual completed successfully: Craft Anima Alloy.");
        add("ritual.ae2.craft_anima_alloy.interrupted", "Interruption in the ritual: Craft Anima Alloy.");
        add("ritual.ae2.craft_anima_alloy.conditions", "Not all requirements for this ritual are met.");
        add("ritual.ae2.craft_anima_press.started", "Starting the ritual: Craft Anima Press.");
        add("ritual.ae2.craft_anima_press.finished", "Ritual completed successfully: Craft Anima Press.");
        add("ritual.ae2.craft_anima_press.interrupted", "Interruption in the ritual: Craft Anima Press.");
        add("ritual.ae2.craft_anima_press.conditions", "Not all requirements for this ritual are met.");
        add("multiblock.ae2.anima_djinni", "Anima Circle");
        add("book.ae2.anima_djinni.name", "Anima Circle");
        add("book.ae2.anima_djinni.description", "For rituals of Applied Energistics 2");
        add("book.ae2.anima_djinni.page0.title", "Anima Circle");
        add("book.ae2.anima_djinni.page0.text",
                "**Purpose:** crafting Anima Alloy and the Anima Press.\n\nThe Anima Chalk is made from impure white chalk, two Spirit Quartz and soul sand or soul soil, and purified in Spiritfire. Spirit Quartz is Charged Certus Quartz thrown into Spiritfire.\n\nThe ingredients go in sacrificial bowls nearby, as in any other ritual.");
        add("book.ae2.anima_djinni.page2.title", "Materials");
        add("book.ae2.anima_djinni.page2.text",
                "- 1 Golden Ritual Bowl, in the center\n- 16 Anima Chalk glyphs\n- 4 foundation glyphs of any color\n- 4 foundation glyphs that are not white\n- 4 purple glyphs\n- 16 lime glyphs\n- 4 candles\n- 4 skeleton skulls");
        add("block.ae2.ritual_chamber", "Ritual Chamber");
        add("block.ae2.ritual_chamber_foliot", "Ritual Chamber: Foliot");
        add("block.ae2.ritual_chamber_djinni", "Ritual Chamber: Djinni");
        add("block.ae2.ritual_chamber_afrit", "Ritual Chamber: Afrit");
        add("block.ae2.ritual_chamber_marid", "Ritual Chamber: Marid");
        add("item.ae2.thaumaturgic_card_celerity", "Thaumaturgic Card: Celerity");
        add("item.ae2.thaumaturgic_card_epiphany", "Thaumaturgic Card: Epiphany");
        add("block.ae2.summoner", "Summoner");
        add("block.ae2.summon_anchor", "Summoning Anchor");
        add("block.ae2.soul_emitter", "Soul Emitter");
        add("block.ae2.ritual_terminal", "Ritual Terminal");
        add("item.ae2.iesnium_alloy_ingot", "Solomonic Brass");
        add("ritual.ae2.sacrifice.conclave_offerings", "an evoker, vindicator, ravager or piglin brute");
        add("ritual.ae2.craft_iesnium_alloy.started", "Starting the ritual: Craft Solomonic Brass.");
        add("ritual.ae2.craft_iesnium_alloy.finished",
                "Ritual completed successfully: Craft Solomonic Brass.");
        add("ritual.ae2.craft_iesnium_alloy.interrupted",
                "Interruption in the ritual: Craft Solomonic Brass.");
        add("ritual.ae2.craft_iesnium_alloy.conditions", "Not all requirements for this ritual are met.");
        add("ritual.ae2.infuse.started", "The infusion begins.");
        add("ritual.ae2.infuse.finished", "The infusion is complete.");
        add("ritual.ae2.infuse.interrupted", "The infusion was interrupted.");
        add("ritual.ae2.infuse.conditions",
                "Not all requirements are met, or the item already has an infusion.");
        add("multiblock.ae2.anima_foliot", "Lesser Anima Circle");
        add("multiblock.ae2.anima_afrit", "Greater Anima Circle");
        add("multiblock.ae2.anima_marid", "Solomon's Great Circle");
        add("book.ae2.anima_foliot.page0.text",
                "**Purpose:** infusing helmets and boots.\n\nPut the piece in the golden bowl and the ingredients in sacrificial bowls nearby. It comes back with its enchantments and wear, and takes only one infusion.");
        add("book.ae2.anima_foliot.page2.text",
                "- 1 Golden Ritual Bowl, in the center\n- 8 Anima Chalk glyphs\n- 4 foundation glyphs of any color\n- 4 purple glyphs\n- 4 candles");
        add("book.ae2.anima_afrit.page0.text",
                "**Purpose:** infusing swords, axes and tools with the help of an Afrit.\n\nIt adds a ring to the Anima Circle. The piece goes in the golden bowl, and the ingredients in sacrificial bowls nearby.");
        add("book.ae2.anima_afrit.page2.text",
                "- 1 Golden Ritual Bowl, in the center\n- 32 Anima Chalk glyphs\n- 4 foundation glyphs of any color\n- 4 foundation glyphs that are not white\n- 4 purple glyphs\n- 16 lime glyphs\n- 20 orange glyphs\n- 4 red glyphs\n- 8 candles\n- 4 skeleton skulls\n- 4 Spirit Attuned Crystals");
        add("book.ae2.anima_marid.page0.text",
                "**Purpose:** crafting Solomonic Brass, and infusing chestplates and leggings with the help of a Marid.\n\nIt adds a ring to the Greater Anima Circle. The piece goes in the golden bowl, and the ingredients in sacrificial bowls nearby.");
        add("book.ae2.anima_marid.page2.text",
                "- 1 Golden Ritual Bowl, in the center\n- 56 Anima Chalk glyphs\n- 4 foundation glyphs of any color\n- 4 foundation glyphs that are not white\n- 4 purple glyphs\n- 16 lime glyphs\n- 20 orange glyphs\n- 4 red glyphs\n- 24 blue glyphs\n- 4 black glyphs\n- 8 candles\n- 4 skeleton skulls\n- 8 Spirit Attuned Crystals\n- 4 wither skeleton skulls");
        add("block.ae2.spirit_mill", "Spirit Mill");
        add("block.ae2.spirit_furnace", "Spirit Furnace");
        add("block.ae2.spirit_crystallizer", "Spirit Crystallizer");
        add("block.ae2.spirit_trader", "Spirit Trader");
        add("block.ae2.lamp_warden", "Lamp Warden");
        for (var type : java.util.List.of("Mana", "Source", "Spell")) {
            var tunnel = type.toLowerCase(java.util.Locale.ROOT) + "_p2p_tunnel";
            add("item.ae2." + tunnel, type + " P2P Tunnel");
            add("tag.item.ae2.p2p_attunements." + tunnel, "Attunes to " + type + " P2P");
        }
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
        add("key.ae2.portable_fluid_cell", "Open Portable Fluid Cell");
        add("key.ae2.portable_item_cell", "Open Portable Item Cell");
        add("key.ae2.wireless_terminal", "Open Wireless Terminal");
        add("key.ae2.wireless_pattern_encoding_terminal", "Open Wireless Pattern Encoding Terminal");
        add("key.ae2.wireless_pattern_access_terminal", "Open Wireless Pattern Access Terminal");
        add("key.ae2.wireless_filter_terminal", "Open Wireless Filter Terminal");
        add("key.ae2.wireless_drive_terminal", "Open Wireless Drive Terminal");
        add("key.ae2.wireless_restock", "Toggle Restock");
        add("key.ae2.wireless_magnet", "Cycle Magnet Card Mode");
        add("key.ae2.wireless_stow", "Stow Held Stack into ME Network");
        add("key.ae2.guide", "Open Guide for Items");
        add("key.ae2.mouse_wheel_item_modifier", "Modifier for Mouse-Wheel Items");
        add("key.ae2.part_placement_opposite", "Place Parts on Opposite Side");
        add("key.ae2.pin_entry", "Pin Terminal Entry");
        add("key.ae2.search_viewer_ingredient", "Search Terminal for Hovered Ingredient");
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
}
