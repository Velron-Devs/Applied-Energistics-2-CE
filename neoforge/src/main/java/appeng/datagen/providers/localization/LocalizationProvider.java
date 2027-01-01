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
import appeng.core.definitions.OritechBlockType;
import appeng.core.localization.AgricultureText;
import appeng.core.localization.ButtonToolTips;
import appeng.core.localization.ChemicalText;
import appeng.core.localization.ConnectorText;
import appeng.core.localization.CraftingAssemblerText;
import appeng.core.localization.GuiText;
import appeng.core.localization.InGameTooltip;
import appeng.core.localization.ItemModText;
import appeng.core.localization.LocalizationEnum;
import appeng.core.localization.MultiplierText;
import appeng.core.localization.OritechText;
import appeng.core.localization.PlayerMessages;
import appeng.core.localization.SchematicannonText;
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
        addEnum(ConnectorText.class);
        addEnum(AgricultureText.class);
        addEnum(CraftingAssemblerText.class);
        addEnum(SchematicannonText.class);
        addEnum(OritechText.class);
        addEnum(ChemicalText.class);
        addEnum(MultiplierText.class);
        for (var type : OritechBlockType.values()) {
            add("block.ae2." + type.id(), type.englishName());
        }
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
        addJadeProviderDisplayName(AppEng.makeId("spawner"), "AE2 ME Spawner");
        addJadeProviderDisplayName(AppEng.makeId("spawner_controller"), "AE2 Spawner Controller");
        addJadeProviderDisplayName(AppEng.makeId("occultism_soul_altar"), "AE2 Soul Altar");
        addJadeProviderDisplayName(AppEng.makeId("occultism_ritual_chamber"), "AE2 Ritual Chamber");
        addJadeProviderDisplayName(AppEng.makeId("occultism_summoner"), "AE2 Summoner");
        addJadeProviderDisplayName(AppEng.makeId("occultism_spirit_machine"), "AE2 Spirit Machines");
        addJadeProviderDisplayName(AppEng.makeId("occultism_lamp_warden"), "AE2 Lamp Warden");
        addJadeProviderDisplayName(AppEng.makeId("occultism_conclave_throne"), "AE2 Conclave Throne");
        addJadeProviderDisplayName(AppEng.makeId("occultism_ethereal_cable"), "AE2 Ethereal ME Cable");
        addJadeProviderDisplayName(AppEng.makeId("oritech_addon_node"), "AE2 Oritech Addon Network");
        addJadeProviderDisplayName(AppEng.makeId("oritech_addon_status"), "AE2 Oritech Addon Status");
        addJadeProviderDisplayName(AppEng.makeId("oritech_addon_provider"), "AE2 Oritech Pattern Addon");
        addJadeProviderDisplayName(AppEng.makeId("oritech_core_node"), "AE2 Oritech Core Network");
        addJadeProviderDisplayName(AppEng.makeId("oritech_core_status"), "AE2 Oritech Core Status");
        addJadeProviderDisplayName(AppEng.makeId("oritech_core_provider"), "AE2 Oritech Pattern Core");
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
        add("tag.item.ae2.p2p_attunements.chemical_p2p_tunnel", "Attunes to Chemical P2P");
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
        add("block.ae2.spirit_geode", "Spirit Geode");
        add("block.ae2.small_spirit_quartz_bud", "Small Spirit Quartz Bud");
        add("block.ae2.medium_spirit_quartz_bud", "Medium Spirit Quartz Bud");
        add("block.ae2.large_spirit_quartz_bud", "Large Spirit Quartz Bud");
        add("block.ae2.spirit_quartz_cluster", "Spirit Quartz Cluster");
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
                "**Purpose:** crafting Anima Alloy and the Anima Press.\\\n\\\nThe Anima Chalk is made from impure white chalk, two Spirit Quartz and soul sand or soul soil, and purified in Spiritfire. Spirit Quartz is Charged Certus Quartz thrown into Spiritfire.\\\n\\\nThe ingredients go in sacrificial bowls nearby, as in any other ritual.");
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
                "**Purpose:** infusing helmets and boots.\\\n\\\nPut the piece in the golden bowl and the ingredients in sacrificial bowls nearby. It comes back with its enchantments and wear, and takes only one infusion.");
        add("book.ae2.anima_foliot.page2.text",
                "- 1 Golden Ritual Bowl, in the center\n- 8 Anima Chalk glyphs\n- 4 foundation glyphs of any color\n- 4 purple glyphs\n- 4 candles");
        add("book.ae2.anima_afrit.page0.text",
                "**Purpose:** infusing swords, axes and tools with the help of an Afrit.\\\n\\\nIt adds a ring to the Anima Circle. The piece goes in the golden bowl, and the ingredients in sacrificial bowls nearby.");
        add("book.ae2.anima_afrit.page2.text",
                "- 1 Golden Ritual Bowl, in the center\n- 32 Anima Chalk glyphs\n- 4 foundation glyphs of any color\n- 4 foundation glyphs that are not white\n- 4 purple glyphs\n- 16 lime glyphs\n- 20 orange glyphs\n- 4 red glyphs\n- 8 candles\n- 4 skeleton skulls\n- 4 Spirit Attuned Crystals");
        add("book.ae2.anima_marid.page0.text",
                "**Purpose:** crafting Solomonic Brass, and infusing chestplates and leggings with the help of a Marid.\\\n\\\nIt adds a ring to the Greater Anima Circle. The piece goes in the golden bowl, and the ingredients in sacrificial bowls nearby.");
        add("book.ae2.anima_marid.page2.text",
                "- 1 Golden Ritual Bowl, in the center\n- 56 Anima Chalk glyphs\n- 4 foundation glyphs of any color\n- 4 foundation glyphs that are not white\n- 4 purple glyphs\n- 16 lime glyphs\n- 20 orange glyphs\n- 4 red glyphs\n- 24 blue glyphs\n- 4 black glyphs\n- 8 candles\n- 4 skeleton skulls\n- 8 Spirit Attuned Crystals\n- 4 wither skeleton skulls");
        add("block.ae2.spirit_mill", "Spirit Mill");
        add("block.ae2.spirit_furnace", "Spirit Furnace");
        add("block.ae2.spirit_crystallizer", "Spirit Crystallizer");
        add("block.ae2.spirit_trader", "Spirit Trader");
        add("block.ae2.lamp_warden", "Lamp Warden");
        add("item.ae2.ascension_seal_djinni", "Ascension Seal: Djinni");
        add("item.ae2.ascension_seal_afrit", "Ascension Seal: Afrit");
        add("item.ae2.ascension_seal_marid", "Ascension Seal: Marid");
        add("block.ae2.conclave_throne", "Conclave Throne");
        add("block.ae2.conclave_stone", "Conclave Stone");
        add("block.ae2.conclave_pillar", "Conclave Pillar");
        add("item.ae2.sigil_paimon", "Sigil of Paimon");
        add("item.ae2.sigil_belial", "Sigil of Belial");
        add("item.ae2.sigil_zagan", "Sigil of Zagan");
        add("item.ae2.sigil_bune", "Sigil of Bune");
        add("item.ae2.sigil_glasya_labolas", "Sigil of Glasya-Labolas");
        add("item.ae2.sigil_marbas", "Sigil of Marbas");
        add("block.ae2.ethereal_cable", "Ethereal ME Cable");
        add("block.ae2.ethereal_cable_dense", "Dense Ethereal ME Cable");
        add("ritual.ae2.craft_ascension_seal_djinni.started",
                "Started ritual: Craft Ascension Seal: Djinni.");
        add("ritual.ae2.craft_ascension_seal_djinni.finished",
                "Finished ritual successfully: Craft Ascension Seal: Djinni.");
        add("ritual.ae2.craft_ascension_seal_djinni.interrupted",
                "Ritual interrupted: Craft Ascension Seal: Djinni.");
        add("ritual.ae2.craft_ascension_seal_djinni.conditions",
                "Not all requirements for this ritual are met.");
        add("ritual.ae2.craft_ascension_seal_afrit.started", "Started ritual: Craft Ascension Seal: Afrit.");
        add("ritual.ae2.craft_ascension_seal_afrit.finished",
                "Finished ritual successfully: Craft Ascension Seal: Afrit.");
        add("ritual.ae2.craft_ascension_seal_afrit.interrupted",
                "Ritual interrupted: Craft Ascension Seal: Afrit.");
        add("ritual.ae2.craft_ascension_seal_afrit.conditions",
                "Not all requirements for this ritual are met.");
        add("ritual.ae2.craft_ascension_seal_marid.started", "Started ritual: Craft Ascension Seal: Marid.");
        add("ritual.ae2.craft_ascension_seal_marid.finished",
                "Finished ritual successfully: Craft Ascension Seal: Marid.");
        add("ritual.ae2.craft_ascension_seal_marid.interrupted",
                "Ritual interrupted: Craft Ascension Seal: Marid.");
        add("ritual.ae2.craft_ascension_seal_marid.conditions",
                "Not all requirements for this ritual are met.");
        add("ritual.ae2.craft_conclave_throne.started", "Started ritual: Craft Conclave Throne.");
        add("ritual.ae2.craft_conclave_throne.finished",
                "Finished ritual successfully: Craft Conclave Throne.");
        add("ritual.ae2.craft_conclave_throne.interrupted", "Ritual interrupted: Craft Conclave Throne.");
        add("ritual.ae2.craft_conclave_throne.conditions", "Not all requirements for this ritual are met.");
        add("ritual.ae2.craft_sigil_paimon.started", "Started ritual: Craft Sigil of Paimon.");
        add("ritual.ae2.craft_sigil_paimon.finished", "Finished ritual successfully: Craft Sigil of Paimon.");
        add("ritual.ae2.craft_sigil_paimon.interrupted", "Ritual interrupted: Craft Sigil of Paimon.");
        add("ritual.ae2.craft_sigil_paimon.conditions", "Not all requirements for this ritual are met.");
        add("ritual.ae2.craft_sigil_belial.started", "Started ritual: Craft Sigil of Belial.");
        add("ritual.ae2.craft_sigil_belial.finished", "Finished ritual successfully: Craft Sigil of Belial.");
        add("ritual.ae2.craft_sigil_belial.interrupted", "Ritual interrupted: Craft Sigil of Belial.");
        add("ritual.ae2.craft_sigil_belial.conditions", "Not all requirements for this ritual are met.");
        add("ritual.ae2.craft_sigil_zagan.started", "Started ritual: Craft Sigil of Zagan.");
        add("ritual.ae2.craft_sigil_zagan.finished", "Finished ritual successfully: Craft Sigil of Zagan.");
        add("ritual.ae2.craft_sigil_zagan.interrupted", "Ritual interrupted: Craft Sigil of Zagan.");
        add("ritual.ae2.craft_sigil_zagan.conditions", "Not all requirements for this ritual are met.");
        add("ritual.ae2.craft_sigil_bune.started", "Started ritual: Craft Sigil of Bune.");
        add("ritual.ae2.craft_sigil_bune.finished", "Finished ritual successfully: Craft Sigil of Bune.");
        add("ritual.ae2.craft_sigil_bune.interrupted", "Ritual interrupted: Craft Sigil of Bune.");
        add("ritual.ae2.craft_sigil_bune.conditions", "Not all requirements for this ritual are met.");
        add("ritual.ae2.craft_sigil_glasya_labolas.started",
                "Started ritual: Craft Sigil of Glasya-Labolas.");
        add("ritual.ae2.craft_sigil_glasya_labolas.finished",
                "Finished ritual successfully: Craft Sigil of Glasya-Labolas.");
        add("ritual.ae2.craft_sigil_glasya_labolas.interrupted",
                "Ritual interrupted: Craft Sigil of Glasya-Labolas.");
        add("ritual.ae2.craft_sigil_glasya_labolas.conditions",
                "Not all requirements for this ritual are met.");
        add("ritual.ae2.craft_sigil_marbas.started", "Started ritual: Craft Sigil of Marbas.");
        add("ritual.ae2.craft_sigil_marbas.finished", "Finished ritual successfully: Craft Sigil of Marbas.");
        add("ritual.ae2.craft_sigil_marbas.interrupted", "Ritual interrupted: Craft Sigil of Marbas.");
        add("ritual.ae2.craft_sigil_marbas.conditions", "Not all requirements for this ritual are met.");
        add("ritual.ae2.craft_ethereal_cable.started", "Started ritual: Craft Ethereal ME Cable.");
        add("ritual.ae2.craft_ethereal_cable.finished",
                "Finished ritual successfully: Craft Ethereal ME Cable.");
        add("ritual.ae2.craft_ethereal_cable.interrupted", "Ritual interrupted: Craft Ethereal ME Cable.");
        add("ritual.ae2.craft_ethereal_cable.conditions", "Not all requirements for this ritual are met.");
        add("ritual.ae2.craft_ethereal_cable_dense.started",
                "Started ritual: Craft Dense Ethereal ME Cable.");
        add("ritual.ae2.craft_ethereal_cable_dense.finished",
                "Finished ritual successfully: Craft Dense Ethereal ME Cable.");
        add("ritual.ae2.craft_ethereal_cable_dense.interrupted",
                "Ritual interrupted: Craft Dense Ethereal ME Cable.");
        add("ritual.ae2.craft_ethereal_cable_dense.conditions",
                "Not all requirements for this ritual are met.");
        add("book.ae2.spirits.name", "Applied Energistics 2");
        add("book.ae2.spirits.intro.page0.text",
                "Occultism and the ME network of Applied Energistics 2 work together: rituals become patterns, souls become a resource of the network, and spirits work for it.\\\n\\\nThe steps are those of Occultism: [#](AA00AA)Foliot[#](), [#](AA00AA)Djinni[#](), [#](AA00AA)Afrit[#]() and [#](AA00AA)Marid[#](). Each entry opens once you have read the one before.");
        add("book.ae2.spirits.intro.page1.title", "More details");
        add("book.ae2.spirits.intro.page1.text",
                "This book shows the way and the rituals. How each machine works is in the guide of AE2: hold **G** over its item.\\\n\\\nThe rituals use circles of their own, drawn with **Anima Chalk** and the chalks of Occultism. A **Ritual Chamber** that knows the Anima line can craft them too, but infusions are always done by hand.");
        add("book.ae2.spirits.foliot.text",
                "It all starts with [Spirit Quartz](entry://ae2/spirit_quartz):\n\n- **Ritual Chamber**: a small pentacle that does rituals as patterns. Its spirit limits which ones.\n- **Mob Soul Storage Cells** of 1k and 4k.\n- **Ritual Terminal**: shows the chambers and Summoners of the network.\n\nThe quartz also makes [Anima Chalk](entry://ae2/anima_chalk).");
        add("book.ae2.spirits.djinni.text",
                "Now souls enter the network:\n\n- **Soul Altar**: harvests the souls of mobs that die near it.\n- **Soul Designator** and **Summoner**.\n\nThis step needs [Anima Alloy](entry://ae2/anima_alloy), for Anima Processors. Next are the [seal of the Djinni](entry://ae2/ascension_seal_djinni) and the first infusions.");
        add("book.ae2.spirits.afrit.text",
                "With the essence of an Afrit you can make:\n\n- The **Summoning Anchor** and the **Lamp Warden**.\n- The card **Celerity**.\n\nThe [seal of the Afrit](entry://ae2/ascension_seal_afrit) raises your machines one more step.");
        add("book.ae2.spirits.marid.text",
                "The last step needs the essence of a Marid. It gives you the card **Epiphany**, for instant rituals, and [Solomonic Brass](entry://ae2/solomonic_brass).\\\n\\\nThe brass is for the [seal of the Marid](entry://ae2/ascension_seal_marid) and the [Conclave](entry://ae2/conclave).");
        add("book.ae2.spirits.spirit_quartz.text",
                "Throw Charged Certus Quartz into [Spirit Fire](entry://getting_started/spirit_fire). Certus Quartz without a charge does not work.");
        add("book.ae2.spirits.spirit_geode.text",
                "While spirit fire burns within 3 blocks, crystals grow on its free sides as on budding amethyst. A full cluster drops Spirit Quartz.");
        add("book.ae2.spirits.anima_chalk.text",
                "Craft the impure chalk, and throw it into spirit fire. It draws the circles of these rituals, and wears out like the other chalks.");
        add("book.ae2.spirits.anima_alloy.text",
                "The ritual sacrifices a mob. In a Ritual Chamber, its soul comes from the network instead.");
        add("book.ae2.spirits.anima_press.text",
                "For the Inscriber. An iron block copies it, as with the other presses.\\\n\\\nThe **Anima Processor** is part of almost everything from here on.");
        add("book.ae2.spirits.seals.text",
                "The Soul Altar, the Summoner and the Lamp Warden start with a Foliot. Right-click one with the seals of the Djinni, the Afrit and the Marid, in that order, to raise it. It keeps its power when broken.");
        add("book.ae2.spirits.solomonic_brass.text",
                "The sacrifice is an evoker, vindicator, ravager or piglin brute. In a Ritual Chamber, its soul comes from the network instead.");
        add("book.ae2.spirits.soul_aegis.text",
                "When you would die, it spends souls of the linked network to save you, and then rests.\\\n\\\nLink it with sneak + right-click on a machine of the network.");
        add("book.ae2.spirits.spirit_mill.page0.text",
                "Crushes with the recipes of Occultism, much faster than the spirit alone. It takes what its filter asks of the network, and gives back what it makes.");
        add("book.ae2.spirits.spirit_mill.page1.title", "Its spirit");
        add("book.ae2.spirits.spirit_mill.page1.text",
                "The four spirit machines are empty at first. Right-click a tame spirit with one in your hand to catch it: a better spirit works faster.\\\n\\\nSneak + right-click the placed machine to release it.\\\n\\\nMachines that touch pass on what they make.");
        add("book.ae2.spirits.spirit_furnace.text",
                "Smelts without fuel. Next to a [Spirit Mill](entry://ae2/spirit_mill), it takes the dusts that the mill makes.");
        add("book.ae2.spirits.spirit_crystallizer.text",
                "Turns dusts into gems, with the recipes of the crystallizer spirits of Occultism.");
        add("book.ae2.spirits.spirit_trader.text",
                "Makes the trades of the spirit inside. Only a spirit with a trader's job works.");
        add("book.ae2.spirits.ethereal_cable.text",
                "A cable that only those with the Third Eye can see and touch. Its color shows whether the network is online, full or offline.");
        add("book.ae2.spirits.conclave.name", "Conclave");
        add("book.ae2.spirits.conclave.page0.text",
                "A throne on an altar of Conclave Stones and Pillars calls a demon, for a sacrifice and a tribute of souls.\\\n\\\nThree are kings. They need the greater altar:\n\n- **Paimon** crafts without patterns.\n- **Belial** gives infinite channels.\n- **Zagan** doubles raw ores.");
        add("book.ae2.spirits.conclave.page1.title", "Dukes and Presidents");
        add("book.ae2.spirits.conclave.page1.text",
                "The lesser altar is enough for them:\n\n- **Bune** has a vault without limits.\n- **Glasya-Labolas** improves the Soul Altars.\n- **Marbas** speeds up the machines next to Pattern Providers.");
        add("book.ae2.spirits.conclave.page2.title", "The tribute");
        add("book.ae2.spirits.conclave.page2.text",
                "From time to time the demon takes souls from the network. The throne shows which mob it wants next. Without those, it takes more souls of its other mobs, and without them it leaves.");
        add("book.ae2.spirits.sigils.name", "Sigils");
        add("book.ae2.spirits.sigils.text",
                "The sigil on the throne says which demon comes. Each needs a sacrifice, as Solomonic Brass does.");
        add("advancements.ae2.occultism.root", "Spirits in the Network");
        add("advancements.ae2.occultism.root.desc", "Applied Energistics 2 meets Occultism");
        add("advancements.ae2.occultism.spirit_quartz", "Cold Embers");
        add("advancements.ae2.occultism.spirit_quartz.desc", "Throw Charged Certus Quartz into spirit fire");
        add("advancements.ae2.occultism.soul_reliquary", "The Harvest Begins");
        add("advancements.ae2.occultism.soul_reliquary.desc", "Make a Soul Altar");
        add("advancements.ae2.occultism.anima_alloy", "Metal with a Soul");
        add("advancements.ae2.occultism.anima_alloy.desc", "Make Anima Alloy in a ritual");
        add("advancements.ae2.occultism.anima_processor", "A Mind of Its Own");
        add("advancements.ae2.occultism.anima_processor.desc", "Make an Anima Processor");
        add("advancements.ae2.occultism.summoner", "Who Calls Is Answered");
        add("advancements.ae2.occultism.summoner.desc", "Make a Summoner");
        add("advancements.ae2.occultism.ascension", "Ascension");
        add("advancements.ae2.occultism.ascension.desc", "Make an Ascension Seal");
        add("advancements.ae2.occultism.afrit", "Tamed Fire");
        add("advancements.ae2.occultism.afrit.desc", "Get the essence of an Afrit");
        add("advancements.ae2.occultism.summon_anchor", "Doors Everywhere");
        add("advancements.ae2.occultism.summon_anchor.desc", "Make a Summoning Anchor");
        add("advancements.ae2.occultism.marid", "From the Depths");
        add("advancements.ae2.occultism.marid.desc", "Get the essence of a Marid");
        add("advancements.ae2.occultism.mob_soul_cell", "A Sea of Souls");
        add("advancements.ae2.occultism.mob_soul_cell.desc", "Make a 64k ME Mob Soul Storage Cell");
        add("advancements.ae2.occultism.epiphany", "In the Blink of an Eye");
        add("advancements.ae2.occultism.epiphany.desc", "Make the Thaumaturgic Card: Epiphany");
        add("advancements.ae2.occultism.solomonic_brass", "The King's Metal");
        add("advancements.ae2.occultism.solomonic_brass.desc", "Make Solomonic Brass");
        add("advancements.ae2.occultism.ascension_marid", "Sealed by the Sea");
        add("advancements.ae2.occultism.ascension_marid.desc", "Make the seal of the Marid");
        add("advancements.ae2.occultism.conclave", "The Empty Seat");
        add("advancements.ae2.occultism.conclave.desc", "Make a Conclave Throne");
        add("block.ae2.me_toms_storage_connector", "ME Tom's Storage Connector");
        add("block.ae2.me_sophisticated_storage_connector", "ME Sophisticated Storage Connector");
        add("block.ae2.me_sophisticated_backpack_connector", "ME Sophisticated Backpack Connector");
        add("block.ae2.me_functional_storage_connector", "ME Functional Storage Connector");
        add("item.ae2.starlight_acceleration_card", "Starlight Acceleration Card");
        add("tooltip.ae2.astral.acceleration.speed", "Doubles machine speed. Up to two cards per machine.");
        add("tooltip.ae2.astral.acceleration.use", "Place in an upgrade slot or use on a machine.");
        add("tooltip.ae2.astral.acceleration.layout", "Starlight Acceleration Cards %s/%s  ·  ×%s");
        add("tooltip.ae2.astral.acceleration.clear",
                "Empty slots. Pasting removes all Starlight Acceleration Cards.");
        add("gui.ae2.astral.upgrade.slot", "Starlight upgrade slot");
        add("gui.ae2.astral.upgrade.insert", "Insert a Starlight Acceleration Card");
        add("gui.ae2.astral.upgrade.speed", "Current speed ×%s");
        add("gui.ae2.astral.upgrade.title", "Starlight acceleration");
        add("item.ae2.starlight_p2p_tunnel", "P2P Tunnel - Starlight");
        add("block.ae2.me_tree_beacon", "ME Tree Beacon");
        add("block.ae2.me_starlight_infuser", "ME Starlight Infuser");
        add("block.ae2.me_lumen_crystallizer", "ME Lumen Crystallizer");
        add("item.ae2.me_lumen_crystallizer", "ME Lumen Crystallizer");
        add("item.ae2.me_lumen_crystal_collector", "ME Lumen Crystal Collection Plane");
        add("message.ae2.astral.crystallizer.supplied", "Supplied one %s.");
        add("message.ae2.astral.crystallizer.supply_hint", "Right-click again to supply one catalyst.");
        add("message.ae2.astral.crystallizer.marked", "Marked %s crystallization with catalyst: %s");
        add("message.ae2.astral.crystallizer.cleared",
                "Crystallization mark cleared. An existing crystal will finish growing.");
        add("message.ae2.astral.crystallizer.catalyst",
                "Marked catalyst: %s. Sneak-right-click empty-handed to clear.");
        add("block.ae2.iridescent_attunement_altar", "Iridescent Attunement Altar");
        add("observer_provider.ae2.iridescent_attunement_altar", "Iridescent Attunement Altar");
        add("block.ae2.constellation_relay", "Constellation Relay");
        add("ae2.astral.configuration.attunementTicks", "Constellation Relay Duration");
        add("ae2.astral.configuration.attunementLumenPerCraft", "Iridescent Attunement Altar Cost (Lm)");
        add("ae2.astral.configuration.attunementLumenPerCraft.tooltip",
                "Prismatic lumen consumed on completing an attunement that used lumen. Default: 50 Lm. Pauses if insufficient; no cost if constellation and sky requirements are met throughout.");
        add("ae2.astral.configuration.lumenConsumption", "Lumen Consumption");
        add("ae2.astral.configuration.lumenConsumption.button", "Edit Costs");
        add("ae2.astral.configuration.lumenConsumption.tooltip",
                "Lumen consumed per completed operation or attunement, in Lm.");
        add("ae2.astral.configuration.autoChiselLumenPerCraft", "Automatic Starmetal Chisel Cost (Lm)");
        add("ae2.astral.configuration.autoChiselLumenPerCraft.tooltip",
                "Evorsio lumen consumed on completing an operation, in both inventory and dropped-item modes. Default: 25 Lm. Pauses if insufficient.");
        add("ae2.astral.configuration.processing", "Machine Processing Times");
        add("ae2.astral.configuration.processing.button", "Edit Times");
        add("ae2.astral.configuration.processing.tooltip",
                "Processing time in ticks. 20 ticks = 1 second. Changes apply to ongoing operations after saving.");
        add("ae2.astral.configuration.autoChiselTicks", "Automatic Chisel Time (ticks)");
        add("ae2.astral.configuration.autoChiselTicks.tooltip",
                "Time per operation in both inventory and dropped-item modes. Default: 40 ticks (2 seconds).");
        add("ae2.astral.configuration.transmutationFocalTicks", "Focal Starlight Time (ticks)");
        add("ae2.astral.configuration.transmutationFocalTicks.tooltip",
                "Transmutation time with unfocused focal-point light, directly or through P2P. Default: 1200 ticks (60 seconds).");
        add("ae2.astral.configuration.transmutationStarlightTicks", "Focused Starlight Time (ticks)");
        add("ae2.astral.configuration.transmutationStarlightTicks.tooltip",
                "Transmutation time with focused crystal or lens starlight, including through P2P. Matching focused light takes priority over focal light. Default: 200 ticks (10 seconds).");
        add("ae2.astral.configuration.transmutationOverclockTicks", "Lumen Overclock Time (ticks)");
        add("ae2.astral.configuration.transmutationOverclockTicks.tooltip",
                "Transmutation time after paying 5 Lm of Aion for overclocking. Default: 20 ticks (1 second). Insufficient lumen uses the current starlight source's time.");
        add("block.ae2.me_lumen_alchemy_array", "ME Lumen Alchemy Array");
        add("gui.ae2.astral.alchemy_array.network_offline",
                "ME offline. Nearby arrays can supply lumen. Provide Liquid Starlight and a catalyst locally.");
        add("block.ae2.me_celestial_gateway", "ME Celestial Gateway");
        add("block.ae2.spatial_return_portal", "Spatial Return Portal");
        add("gui.ae2.astral.gateway.use_star", "Use the gateway's stars to travel");
        add("gui.ae2.astral.gateway.requirements",
                "Insert a Spatial Storage Cell. Every dimension must exceed 5 blocks. Unformatted cells are formatted automatically.");
        add("gui.ae2.astral.gateway.progress", "Formatting: %s%%");
        add("gui.ae2.astral.gateway.ready", "Gateway active");
        add("gui.ae2.astral.gateway.inactive", "Check structure and sky access");
        add("gui.ae2.astral.gateway.size", "Cell dimensions: each > 5");
        add("message.ae2.astral.gateway.inactive",
                "Complete the gateway structure and meet its sky requirements first.");
        add("message.ae2.astral.gateway.size", "Each spatial dimension must be greater than 5 blocks.");
        add("message.ae2.astral.gateway.formatting", "The cell is still being formatted.");
        add("message.ae2.astral.gateway.invalid",
                "This cell has no valid spatial plot. Insert an unformatted cell to format it.");
        add("message.ae2.astral.gateway.blocked",
                "No safe portal landing is available. Leave clear space above a solid floor.");
        add("message.ae2.astral.gateway.no_return", "This return portal has no available entrance.");
        add("item.ae2.constellation_core", "Constellation Core");
        add("block.ae2.auto_starmetal_chisel", "Automatic Starmetal Chisel");
        add("gui.ae2.astral.chisel.configuration", "Settings");
        add("gui.ae2.astral.chisel.inventory", "Return to item slots");
        add("gui.ae2.astral.chisel.faces", "Face settings");
        add("gui.ae2.astral.chisel.face_controls", "Left: next · Right: previous");
        add("gui.ae2.astral.chisel.mode.hint",
                "Process materials in the item slots or nearby dropped items.");
        add("gui.ae2.astral.chisel.round_robin.hint",
                "On: switch dropped items after each operation.\nOff: keep processing the same stack.");
        add("gui.ae2.astral.chisel.auto_input.hint",
                "Pull materials from containers beside input faces.\nPipes and hoppers can still insert items when off.");
        add("gui.ae2.astral.chisel.auto_output.hint",
                "Send products to containers beside output faces.\nPipes and hoppers can still extract items when off.");
        add("gui.ae2.astral.chisel.lumen", "Evorsio: %s / %s Lm");
        add("gui.ae2.astral.chisel.processing_cost", "Per operation: %s seconds, %s Lm Evorsio");
        add("gui.ae2.astral.chisel.face_short.up", "U");
        add("gui.ae2.astral.chisel.face_short.down", "D");
        add("gui.ae2.astral.chisel.face_short.north", "N");
        add("gui.ae2.astral.chisel.face_short.south", "S");
        add("gui.ae2.astral.chisel.face_short.east", "E");
        add("gui.ae2.astral.chisel.face_short.west", "W");
        add("gui.ae2.astral.chisel.side.input_output", "Input / Output");
        add("gui.ae2.astral.chisel.side.none", "None");
        add("gui.ae2.astral.chisel.auto_input.on", "Auto input: On");
        add("gui.ae2.astral.chisel.auto_input.off", "Auto input: Off");
        add("gui.ae2.astral.chisel.auto_output.on", "Auto output: On");
        add("gui.ae2.astral.chisel.auto_output.off", "Auto output: Off");
        add("gui.ae2.astral.chisel.mode.inventory", "Mode: Item Slots");
        add("gui.ae2.astral.chisel.mode.drops", "Mode: Dropped Items");
        add("gui.ae2.astral.chisel.round_robin.on", "Take turns: On");
        add("gui.ae2.astral.chisel.round_robin.off", "Take turns: Off");
        add("gui.ae2.astral.chisel.status.no_output", "No output face set");
        add("gui.ae2.astral.chisel.status.output_blocked", "Output blocked");
        add("gui.ae2.astral.chisel.input", "Input");
        add("gui.ae2.astral.chisel.side_label", "%s: %s");
        add("gui.ae2.astral.chisel.side.disabled", "Off");
        add("gui.ae2.astral.chisel.side.input", "Input");
        add("gui.ae2.astral.chisel.side.output", "Output");
        add("gui.ae2.astral.chisel.direction.down", "Down");
        add("gui.ae2.astral.chisel.direction.up", "Up");
        add("gui.ae2.astral.chisel.direction.north", "North");
        add("gui.ae2.astral.chisel.direction.south", "South");
        add("gui.ae2.astral.chisel.direction.west", "West");
        add("gui.ae2.astral.chisel.direction.east", "East");
        add("gui.ae2.astral.chisel.status.idle", "Waiting for items");
        add("gui.ae2.astral.chisel.status.unsplittable", "Cannot split further");
        add("gui.ae2.astral.chisel.status.output_full", "Need two empty output slots");
        add("gui.ae2.astral.chisel.status.no_lumen", "Not enough Evorsio");
        add("gui.ae2.astral.chisel.status.working", "Processing");
        add("item.ae2.non_empty_annihilation_plane", "Non-Empty Annihilation Plane");
        add("tooltip.ae2.astral.non_empty_annihilation_plane",
                "Leaves blocks with no drops intact. Otherwise behaves like an Annihilation Plane.");
        add("block.ae2.altar_automation_interface", "Altar Automation Interface");
        add("message.ae2.astral.altar.working",
                "Altar job at %s, %s, %s — waiting for crafting conditions or completion");
        add("message.ae2.astral.altar.return_blocked",
                "Output buffered — waiting for space in the pattern provider");
        add("message.ae2.astral.altar.not_found", "No loaded altar within %s blocks");
        add("message.ae2.astral.altar.ready", "Nearest altar: %s, %s, %s");
        add("gui.ae2.astral.wand.title", "ME Resonating Wand");
        add("gui.ae2.astral.wand.linked", "ME network linked");
        add("gui.ae2.astral.wand.unlinked", "No ME network linked");
        add("gui.ae2.astral.wand.items", "Use ME items");
        add("gui.ae2.astral.wand.items_detail", "Off: take blocks from your inventory");
        add("gui.ae2.astral.wand.items_hint",
                "When enabled, use ME building blocks first and fill any shortage from your inventory. When disabled, use only your inventory. Fluids and recovered blocks still use the linked ME network.");
        add("gui.ae2.astral.wand.fluids", "Build fluid pools");
        add("gui.ae2.astral.wand.fluids_detail", "Fixed fluid: Liquid Starlight");
        add("gui.ae2.astral.wand.fluids_hint",
                "Fill missing infuser pools with Liquid Starlight from ME (1,000 mB per source). When disabled, leave the pools unchanged.");
        add("gui.ae2.astral.wand.replace", "Replace existing blocks");
        add("gui.ae2.astral.wand.replace_detail", "Return replaced blocks to ME");
        add("gui.ae2.astral.wand.replace_hint",
                "Recover replaceable building blocks with silk-touch drops into ME. Stops if ME cannot accept them. Protected or unbreakable blocks, containers, machines and multi-block objects are skipped.");
        add("gui.ae2.astral.wand.on", "ON");
        add("gui.ae2.astral.wand.off", "OFF");
        add("gui.ae2.astral.wand.toggle", "%s: %s");
        add("gui.ae2.astral.wand.saved", "Saved automatically · Esc to close");
        add("item.ae2.me_resonating_wand", "ME Resonating Wand");
        add("tooltip.ae2.astral.wand.unlinked", "No ME network linked");
        add("tooltip.ae2.astral.wand.linked", "ME network linked: %s at %s, %s, %s");
        add("tooltip.ae2.astral.wand.bind", "Link in a Wireless Access Point, or sneak-right-click it.");
        add("tooltip.ae2.astral.wand.configure", "Right-click air to open the configuration screen.");
        add("message.ae2.astral.wand.missing_inventory", "Insufficient inventory materials: %s (need %s).");
        add("message.ae2.astral.wand.missing_combined",
                "Insufficient ME and inventory materials: %s (need %s in total).");
        add("message.ae2.astral.wand.recovery_full",
                "ME cannot accept the replaced blocks. Construction stopped.");
        add("message.ae2.astral.wand.recovery_pending",
                "Recovery interrupted. Remaining resources are retained in the wand.");
        add("message.ae2.astral.wand.linked", "ME Resonating Wand linked to this network.");
        add("message.ae2.astral.wand.unlinked", "Link the wand to a Wireless Access Point first.");
        add("message.ae2.astral.wand.unavailable", "The linked access point is missing or unloaded.");
        add("message.ae2.astral.wand.out_of_range",
                "No active Wireless Access Point from this network is in range.");
        add("message.ae2.astral.wand.no_power",
                "The ME network has insufficient power to supply this structure.");
        add("message.ae2.astral.wand.missing",
                "Insufficient ME materials: %s (need %s; fluid amounts are in mB).");
        add("message.ae2.astral.wand.blocked",
                "Cannot build at %s, %s, %s. Clear obstacles and check building permissions.");
        add("message.ae2.astral.wand.invalid_fluid", "This fluid cannot form a source block here.");
        add("message.ae2.astral.wand.interrupted",
                "Construction interrupted. Unused materials are returned or retained in the wand.");
        add("message.ae2.astral.wand.complete", "This structure is already complete.");
        add("message.ae2.astral.wand.built", "Placed %s blocks.");
        add("guide.ae2.astral.liquid_starlight.source",
                "Drop the ingredients into a Liquid Starlight source block.");
        add("guide.ae2.astral.liquid_starlight.form",
                "Consumes the ingredients and liquid to form a new crystal cluster.");
        add("guide.ae2.astral.liquid_starlight.grow",
                "Consumes the liquid for a chance to increase crystal size by 1.");
        add("guide.ae2.astral.liquid_starlight.merge",
                "Consumes the liquid to merge the crystals, keeping some of their attributes.");
        add("guide.ae2.astral.altar.conditions", "%s · %s s");
        add("guide.ae2.astral.altar.night", "Craft at night");
        add("guide.ae2.astral.altar.any_time", "Craft at any time");
        add("guide.ae2.astral.altar.extra", "Also needed after starting:");
        add("item.ae2.lumen_cell_housing", "Lumen Cell Housing");
        add("item.ae2.lumen_storage_component_1k", "1k Lumen Storage Component");
        add("item.ae2.lumen_storage_cell_1k", "1k ME Lumen Storage Cell");
        add("keytype.ae2.astral.lumen", "Lumen");
        add("storage.ae2.astral.lumen", "External Lumen Storage");
        add("block.ae2.me_lumen_filament", "ME Lumen Filament");
        add("gui.ae2.astral.filament.current", "Request: %s");
        add("gui.ae2.astral.filament.status", "Status: %s");
        add("gui.ae2.astral.filament.buffer", "Buffer: %s Lm");
        add("gui.ae2.astral.filament.choose", "Select a lumen type");
        add("gui.ae2.astral.filament.stop", "Stop requests");
        add("gui.ae2.astral.filament.stop_hint", "Stop requesting lumen.");
        add("gui.ae2.astral.filament.previous", "Previous page");
        add("gui.ae2.astral.filament.next", "Next page");
        add("gui.ae2.astral.filament.page", "%s / %s");
        add("message.ae2.astral.filament.none", "None");
        add("message.ae2.astral.filament.unconfigured", "Select a lumen type");
        add("message.ae2.astral.filament.offline", "ME offline. Local buffer holds 500 Lm");
        add("message.ae2.astral.filament.full", "Waiting for storage space");
        add("message.ae2.astral.filament.no_source", "No available path or source");
        add("message.ae2.astral.filament.receiving", "Receiving");
        add("message.ae2.astral.filament.waiting", "Waiting to request");
        add("item.ae2.lumen_storage_cell_4k", "4k ME Lumen Storage Cell");
        add("item.ae2.lumen_storage_component_4k", "4k Lumen Storage Component");
        add("item.ae2.lumen_storage_cell_16k", "16k ME Lumen Storage Cell");
        add("item.ae2.lumen_storage_component_16k", "16k Lumen Storage Component");
        add("item.ae2.lumen_storage_cell_64k", "64k ME Lumen Storage Cell");
        add("item.ae2.lumen_storage_component_64k", "64k Lumen Storage Component");
        add("item.ae2.lumen_storage_cell_256k", "256k ME Lumen Storage Cell");
        add("item.ae2.lumen_storage_component_256k", "256k Lumen Storage Component");
        add("tooltip.ae2.astral.lumen_cell.artifact_enhanced", "Artifact enhancement: %s/%s");
        add("guide.ae2.astral.altar.fluid", "Fluid: %s mB %s");
        add("guide.ae2.astral.altar.lumen", "Lumen: %s Lm %s");
        add("gui.ae2.astral.array.network", "ME network");
        add("gui.ae2.astral.array.reserve", "Reserve");
        add("gui.ae2.astral.array.active", "In chamber: %s");
        add("gui.ae2.astral.array.network_online", "ME network connected");
        add("gui.ae2.astral.array.network_offline",
                "ME offline. Production can use local Liquid Starlight and catalysts.");
        add("gui.ae2.astral.array.catalyst_hint", "Insert a catalyst.");
        add("gui.ae2.astral.array.catalyst_for", "Catalyst for %s");
        add("gui.ae2.astral.array.catalyst_marker_hint",
                "Insert the indicated item, or enable automatic supply.");
        add("gui.ae2.astral.array.catalyst_missing", "No catalyst recipe found for the selected lumen.");
        add("gui.ae2.astral.array.export_hint", "Return surplus lumen to ME.");
        add("gui.ae2.astral.array.lumen_hint", "%s / 4000 Lm. Gold marker: reserve of %s Lm.");
        add("gui.ae2.astral.array.off", "Off");
        add("gui.ae2.astral.array.apply", "Apply");
        add("gui.ae2.astral.array.export", "Export");
        add("gui.ae2.astral.array.online", "Online");
        add("gui.ae2.astral.array.choose", "Choose lumen");
        add("block.ae2.me_lumen_array", "ME Lumen Array");
        add("gui.ae2.astral.array.offline", "Offline");
        add("gui.ae2.astral.array.filaments", "Filaments");
        add("gui.ae2.astral.array.starlight", "Starlight %s / 2000 mB");
        add("gui.ae2.astral.array.target", "Keep");
        add("gui.ae2.astral.array.stored", "Lumen %s / 4000");
        add("gui.ae2.astral.array.on", "On");
        add("gui.ae2.astral.array.filaments_hint", "Allow ME Lumen Filaments to draw lumen.");
        add("gui.ae2.astral.array.supply_hint", "Restock liquid starlight and catalysts from ME.");
        add("gui.ae2.astral.array.target_hint", "Set the reserve amount.");
        add("gui.ae2.astral.array.marker_hint", "Drag to adjust reserve.");
        add("gui.ae2.astral.array.next", "Next lumen.");
        add("gui.ae2.astral.array.previous", "Previous lumen.");
        add("gui.ae2.astral.array.apply_hint", "Apply reserve.");
        add("gui.ae2.astral.array.toggle", "%s: %s");
        add("gui.ae2.astral.array.supply", "Resupply");
        add("gui.ae2.astral.array.switching", "Waiting");
        add("gui.ae2.astral.array.switch_hint", "Waiting for old lumen and catalyst to return to ME.");
        add("block.ae2.me_chalice", "ME Chalice");
        add("gui.ae2.astral.chalice.network", "Network");
        add("gui.ae2.astral.chalice.reserve", "Reserve");
        add("gui.ae2.astral.chalice.active", "In chalice: %s");
        add("gui.ae2.astral.chalice.network_online", "ME network connected.");
        add("gui.ae2.astral.chalice.network_offline",
                "ME offline. The tank can still supply nearby devices and accept manual transfers.");
        add("gui.ae2.astral.chalice.export_hint", "Return surplus fluid to ME.");
        add("gui.ae2.astral.chalice.pull_hint", "Refill from ME to the reserve amount.");
        add("gui.ae2.astral.chalice.target_hint", "Set the reserve amount.");
        add("gui.ae2.astral.chalice.marker_hint", "Drag to adjust reserve.");
        add("gui.ae2.astral.chalice.apply_hint", "Apply reserve.");
        add("gui.ae2.astral.chalice.fluid_hint", "%s / 64000 mB. Gold marker: reserve of %s mB.");
        add("gui.ae2.astral.chalice.interaction_hint",
                "Right-click with a fluid container to transfer; empty hand to configure.");
        add("gui.ae2.astral.chalice.off", "Off");
        add("gui.ae2.astral.chalice.on", "On");
        add("gui.ae2.astral.chalice.apply", "Apply");
        add("gui.ae2.astral.chalice.export", "Export");
        add("gui.ae2.astral.chalice.pull", "Pull from ME");
        add("gui.ae2.astral.chalice.online", "Online");
        add("gui.ae2.astral.chalice.offline", "Offline");
        add("gui.ae2.astral.chalice.choose", "Choose fluid");
        add("gui.ae2.astral.chalice.filter_hint",
                "Drop a fluid; right-click with a container to mark; click empty-handed to clear.");
        add("gui.ae2.astral.chalice.empty", "Empty");
        add("gui.ae2.astral.chalice.target", "Keep");
        add("gui.ae2.astral.chalice.stored", "Fluid %s / 64000 mB");
        add("gui.ae2.astral.chalice.toggle", "%s: %s");
        add("gui.ae2.astral.chalice.switching", "Waiting");
        add("gui.ae2.astral.chalice.switch_hint", "Waiting for the old fluid to drain.");
        add("gui.ae2.astral.chalice.previous", "Previous fluid");
        add("gui.ae2.astral.chalice.next", "Next fluid");
        add("gui.ae2.astral.chalice.clear", "Clear fluid selection");
        add("gui.ae2.astral.chalice.clear_hint", "Clear the fluid selection.");
        add("item.ae2.astral_fluix_crystal", "Aberrant Crystal");
        add("block.ae2.astral_fluix_block", "Aberrant Crystal Block");
        add("block.ae2.lumen_crystal_block", "Lumen Crystal Block");
        add("block.ae2.astral_fluix_cluster", "Aberrant Crystal Cluster");
        add("item.ae2.astral_processor_press", "Aberrant Inscriber Press");
        add("item.ae2.printed_astral_processor", "Aberrant Circuit Board");
        add("item.ae2.astral_processor", "Aberrant Processor");
        add("item.ae2.lumen_processor_press", "Lumen Inscriber Press");
        add("item.ae2.printed_lumen_processor", "Lumen Circuit Board");
        add("item.ae2.lumen_processor", "Lumen Processor");
        add("block.ae2.starlight_mysterious_cube", "Starlight Mysterious Cube");
        add("block.ae2.starlight_transmutation_chamber", "Starlight Transmutation Chamber");
        add("gui.ae2.astral.transmutation.status.output_blocked", "Output slots full");
        add("gui.ae2.astral.transmutation.status.missing_inputs", "Incomplete recipe");
        add("gui.ae2.astral.transmutation.status.idle", "Waiting for items");
        add("gui.ae2.astral.transmutation.network_offline",
                "ME offline. Local processing continues without automatic ME transfers.");
        add("gui.ae2.astral.transmutation.status.offline", "ME network offline");
        add("gui.ae2.astral.transmutation.status.wrong_constellation", "Wrong constellation");
        add("gui.ae2.astral.transmutation.status.no_starlight", "Waiting for starlight");
        add("gui.ae2.astral.transmutation.progress", "%s / %s ticks");
        add("gui.ae2.astral.transmutation.local_output", "Local output");
        add("gui.ae2.astral.transmutation.output", "Output to ME");
        add("gui.ae2.astral.transmutation.network_online", "ME network online");
        add("gui.ae2.astral.transmutation.status.running", "Transmuting");
        add("gui.ae2.astral.transmutation.input", "Inputs");
        add("gui.ae2.astral.transmutation.markers", "Stock config");
        add("gui.ae2.astral.transmutation.auto_pull_on", "Auto pull: On");
        add("gui.ae2.astral.transmutation.auto_pull_off", "Auto pull: Off");
        add("gui.ae2.astral.transmutation.auto_pull_hint", "Pull items from the ME network");
        add("gui.ae2.astral.transmutation.marker_empty", "No item configured");
        add("gui.ae2.astral.transmutation.marker_stock", "Current: %s / Set: %s");
        add("gui.ae2.astral.transmutation.marker_hint",
                "Left-click with an item to set or increase the amount; right-click to decrease. Left-click with an empty cursor to clear.");
        add("gui.ae2.astral.transmutation.marker_amount_hint",
                "Middle-click to set amount; scroll ±1, Shift + scroll ±10.");
        add("gui.ae2.astral.transmutation.amount_title", "Set stock amount");
        add("gui.ae2.astral.transmutation.amount_range", "0–%s (0 clears the configuration)");
        add("gui.ae2.astral.transmutation.overclock_on", "Overclock: On");
        add("gui.ae2.astral.transmutation.overclock_off", "Overclock: Off");
        add("gui.ae2.astral.transmutation.overclock_hint", "Use Aion lumen to overclock.");
        add("gui.ae2.astral.array.redstone", "Redstone");
        add("gui.ae2.astral.array.redstone_hint",
                "When enabled, production requires a redstone signal; when disabled, redstone is ignored.");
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
        add("key.ae2.portable_chemical_cell", "Open Portable Chemical Cell");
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
