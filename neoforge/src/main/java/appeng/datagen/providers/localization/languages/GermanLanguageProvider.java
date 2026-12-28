package appeng.datagen.providers.localization.languages;

import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.datagen.providers.localization.AE2LanguageOrder;
import appeng.datagen.providers.localization.OrderedLanguageProvider;

public class GermanLanguageProvider extends OrderedLanguageProvider {
    public GermanLanguageProvider(PackOutput output) {
        super(output, AppEng.MOD_ID, "de_de", AE2LanguageOrder.ORDER);
    }

    @Override
    protected void addTranslations() {
        // Creative tabs
        add("gui.ae2.CreativeTab", "Applied Energistics 2");
        add("gui.ae2.CreativeTabFacades", "Applied Energistics 2 - Fassaden");

        // Materials
        add("item.ae2.certus_quartz_crystal", "Certusquarzkristall");
        add("item.ae2.charged_certus_quartz_crystal", "Geladener Certusquarzkristall");
        add("item.ae2.certus_quartz_dust", "Certusquarzstaub");

        add("item.ae2.fluix_crystal", "Fluixkristall");
        add("item.ae2.fluix_dust", "Fluixstaub");
        add("item.ae2.fluix_pearl", "Fluixperle");

        add("item.ae2.silicon", "Silizium");
        add("item.ae2.sky_dust", "Himmelssteinstaub");
        add("item.ae2.ender_dust", "Enderstaub");

        add("item.ae2.matter_ball", "Materieball");
        add("item.ae2.singularity", "Singularität");
        add("item.ae2.quantum_entangled_singularity", "Quantenverschränkte Singularität");

        add("item.ae2.formation_core", "Formationskern");
        add("item.ae2.annihilation_core", "Annihilationskern");
        add("item.ae2.wireless_receiver", "Drahtlosempfänger");
        add("item.ae2.wireless_booster", "Drahtlosverstärker");

        // Inscriber presses, printed circuits and processors
        add("item.ae2.silicon_press", "Gravur-Siliziumdruck");
        add("item.ae2.logic_processor_press", "Gravur-Logikdruck");
        add("item.ae2.calculation_processor_press", "Gravur-Kalkulationsdruck");
        add("item.ae2.engineering_processor_press", "Gravur-Konstruktionsdruck");
        add("item.ae2.name_press", "Schreiber-Namensdruck");

        add("item.ae2.printed_silicon", "Gedrucktes Silizium");
        add("item.ae2.printed_logic_processor", "Gedruckter Logikschaltkreis");
        add("item.ae2.printed_calculation_processor", "Gedruckter Kalkulationsschaltkreis");
        add("item.ae2.printed_engineering_processor", "Gedruckter Konstruktionsschaltkreis");

        add("item.ae2.logic_processor", "Logikprozessor");
        add("item.ae2.calculation_processor", "Kalkulationsprozessor");
        add("item.ae2.engineering_processor", "Konstruktionsprozessor");

        // Cables
        add("item.ae2.quartz_fiber", "Quarzfaser");
        add("item.ae2.cable_anchor", "Kabelanker");
        add("item.ae2.facade", "Kabelfassade");
        add("block.ae2.cable_bus", "AE2-Kabel und/oder Bus");

        add("item.ae2.fluix_glass_cable", "Fluix ME-Glaskabel");
        add("item.ae2.black_glass_cable", "Schwarz ME-Glaskabel");
        add("item.ae2.blue_glass_cable", "Blau ME-Glaskabel");
        add("item.ae2.brown_glass_cable", "Braun ME-Glaskabel");
        add("item.ae2.cyan_glass_cable", "Türkis ME-Glaskabel");
        add("item.ae2.gray_glass_cable", "Grau ME-Glaskabel");
        add("item.ae2.green_glass_cable", "Grün ME-Glaskabel");
        add("item.ae2.light_blue_glass_cable", "Hellblau ME-Glaskabel");
        add("item.ae2.light_gray_glass_cable", "Hellgrau ME-Glaskabel");
        add("item.ae2.lime_glass_cable", "Hellgrün ME-Glaskabel");
        add("item.ae2.magenta_glass_cable", "Magenta ME-Glaskabel");
        add("item.ae2.orange_glass_cable", "Orange ME-Glaskabel");
        add("item.ae2.pink_glass_cable", "Pink ME-Glaskabel");
        add("item.ae2.purple_glass_cable", "Violett ME-Glaskabel");
        add("item.ae2.red_glass_cable", "Rot ME-Glaskabel");
        add("item.ae2.white_glass_cable", "Weiß ME-Glaskabel");
        add("item.ae2.yellow_glass_cable", "Gelb ME-Glaskabel");

        add("item.ae2.fluix_covered_cable", "Fluix Verdecktes ME-Kabel");
        add("item.ae2.black_covered_cable", "Schwarz Verdecktes ME-Kabel");
        add("item.ae2.blue_covered_cable", "Blau Verdecktes ME-Kabel");
        add("item.ae2.brown_covered_cable", "Braun Verdecktes ME-Kabel");
        add("item.ae2.cyan_covered_cable", "Türkis Verdecktes ME-Kabel");
        add("item.ae2.gray_covered_cable", "Grau Verdecktes ME-Kabel");
        add("item.ae2.green_covered_cable", "Grün Verdecktes ME-Kabel");
        add("item.ae2.light_blue_covered_cable", "Hellblau Verdecktes ME-Kabel");
        add("item.ae2.light_gray_covered_cable", "Hellgrau Verdecktes ME-Kabel");
        add("item.ae2.lime_covered_cable", "Hellgrün Verdecktes ME-Kabel");
        add("item.ae2.magenta_covered_cable", "Magenta Verdecktes ME-Kabel");
        add("item.ae2.orange_covered_cable", "Orange Verdecktes ME-Kabel");
        add("item.ae2.pink_covered_cable", "Pink Verdecktes ME-Kabel");
        add("item.ae2.purple_covered_cable", "Violett Verdecktes ME-Kabel");
        add("item.ae2.red_covered_cable", "Rot Verdecktes ME-Kabel");
        add("item.ae2.white_covered_cable", "Weiß Verdecktes ME-Kabel");
        add("item.ae2.yellow_covered_cable", "Gelb Verdecktes ME-Kabel");

        add("item.ae2.fluix_smart_cable", "Fluix Schlaues ME-Kabel");
        add("item.ae2.black_smart_cable", "Schwarz Schlaues ME-Kabel");
        add("item.ae2.blue_smart_cable", "Blau Schlaues ME-Kabel");
        add("item.ae2.brown_smart_cable", "Braun Schlaues ME-Kabel");
        add("item.ae2.cyan_smart_cable", "Türkis Schlaues ME-Kabel");
        add("item.ae2.gray_smart_cable", "Grau Schlaues ME-Kabel");
        add("item.ae2.green_smart_cable", "Grün Schlaues ME-Kabel");
        add("item.ae2.light_blue_smart_cable", "Hellblau Schlaues ME-Kabel");
        add("item.ae2.light_gray_smart_cable", "Hellgrau Schlaues ME-Kabel");
        add("item.ae2.lime_smart_cable", "Hellgrün Schlaues ME-Kabel");
        add("item.ae2.magenta_smart_cable", "Magenta Schlaues ME-Kabel");
        add("item.ae2.orange_smart_cable", "Orange Schlaues ME-Kabel");
        add("item.ae2.pink_smart_cable", "Pink Schlaues ME-Kabel");
        add("item.ae2.purple_smart_cable", "Violett Schlaues ME-Kabel");
        add("item.ae2.red_smart_cable", "Rot Schlaues ME-Kabel");
        add("item.ae2.white_smart_cable", "Weiß Schlaues ME-Kabel");
        add("item.ae2.yellow_smart_cable", "Gelb Schlaues ME-Kabel");

        add("item.ae2.fluix_covered_dense_cable", "Fluix dickes ME-Kabel");
        add("item.ae2.black_covered_dense_cable", "Schwarzes dickes ME-Kabel");
        add("item.ae2.blue_covered_dense_cable", "Blaues dickes ME-Kabel");
        add("item.ae2.brown_covered_dense_cable", "Braunes dickes ME-Kabel");
        add("item.ae2.cyan_covered_dense_cable", "Zyan dickes ME-Kabel");
        add("item.ae2.gray_covered_dense_cable", "Graues dickes ME-Kabel");
        add("item.ae2.green_covered_dense_cable", "Grünes dickes ME-Kabel");
        add("item.ae2.light_blue_covered_dense_cable", "Hellblaues dickes ME-Kabel");
        add("item.ae2.light_gray_covered_dense_cable", "Hellgraues dickes ME-Kabel");
        add("item.ae2.lime_covered_dense_cable", "Hellgrünes dickes ME-Kabel");
        add("item.ae2.magenta_covered_dense_cable", "Magenta dickes ME-Kabel");
        add("item.ae2.orange_covered_dense_cable", "Orangenes dickes ME-Kabel");
        add("item.ae2.pink_covered_dense_cable", "Pinkes dickes ME-Kabel");
        add("item.ae2.purple_covered_dense_cable", "Lila dickes ME-Kabel");
        add("item.ae2.red_covered_dense_cable", "Rotes dickes ME-Kabel");
        add("item.ae2.white_covered_dense_cable", "Weißes dickes ME-Kabel");
        add("item.ae2.yellow_covered_dense_cable", "Gelbes dickes ME-Kabel");

        add("item.ae2.fluix_smart_dense_cable", "Fluix Dichtes ME-Kabel");
        add("item.ae2.black_smart_dense_cable", "Schwarz Dichtes ME-Kabel");
        add("item.ae2.blue_smart_dense_cable", "Blau Dichtes ME-Kabel");
        add("item.ae2.brown_smart_dense_cable", "Braun Dichtes ME-Kabel");
        add("item.ae2.cyan_smart_dense_cable", "Türkis Dichtes ME-Kabel");
        add("item.ae2.gray_smart_dense_cable", "Grau Dichtes ME-Kabel");
        add("item.ae2.green_smart_dense_cable", "Grün Dichtes ME-Kabel");
        add("item.ae2.light_blue_smart_dense_cable", "Hellblau Dichtes ME-Kabel");
        add("item.ae2.light_gray_smart_dense_cable", "Hellgrau Dichtes ME-Kabel");
        add("item.ae2.lime_smart_dense_cable", "Hellgrün Dichtes ME-Kabel");
        add("item.ae2.magenta_smart_dense_cable", "Magenta Dichtes ME-Kabel");
        add("item.ae2.orange_smart_dense_cable", "Orange Dichtes ME-Kabel");
        add("item.ae2.pink_smart_dense_cable", "Pink Dichtes ME-Kabel");
        add("item.ae2.purple_smart_dense_cable", "Violett Dichtes ME-Kabel");
        add("item.ae2.red_smart_dense_cable", "Rot Dichtes ME-Kabel");
        add("item.ae2.white_smart_dense_cable", "Weiß Dichtes ME-Kabel");
        add("item.ae2.yellow_smart_dense_cable", "Gelb Dichtes ME-Kabel");

        // Cable parts
        add("item.ae2.cable_energy_acceptor", "Energieakzeptor");
        add("item.ae2.cable_interface", "ME-Schnittstelle");
        add("item.ae2.cable_pattern_provider", "ME Schablonen-Provider");

        add("item.ae2.import_bus", "ME-Importbus");
        add("item.ae2.export_bus", "ME-Exportbus");
        add("item.ae2.storage_bus", "ME-Speicherbus");
        add("item.ae2.toggle_bus", "Schaltbarer ME-Bus");
        add("item.ae2.inverted_toggle_bus", "Invertierter schaltbarer ME-Bus");

        add("item.ae2.formation_plane", "ME-Formationsfeld");
        add("item.ae2.annihilation_plane", "ME-Annihilationsfeld");

        add("item.ae2.level_emitter", "ME-Füllstandsemitter");
        add("item.ae2.energy_level_emitter", "ME Energie-Level Emitter");

        add("item.ae2.monitor", "Helles Leuchtfeld");
        add("item.ae2.semi_dark_monitor", "Leuchtfeld");
        add("item.ae2.dark_monitor", "Dunkles Leuchtfeld");
        add("item.ae2.storage_monitor", "ME-Speichermonitor");
        add("item.ae2.conversion_monitor", "ME-Konversionsmonitor");

        add("item.ae2.terminal", "ME-Konsole");
        add("item.ae2.crafting_terminal", "ME-Fertigungskonsole");
        add("item.ae2.pattern_encoding_terminal", "ME-Schablonenkonsole");
        add("item.ae2.pattern_access_terminal", "ME Schablonen-Konsole");

        add("item.ae2.me_p2p_tunnel", "ME P2P-Tunnel");
        add("item.ae2.item_p2p_tunnel", "Item P2P-Tunnel");
        add("item.ae2.fluid_p2p_tunnel", "Flüssigkeiten P2P-Tunnel");
        add("item.ae2.fe_p2p_tunnel", "FE P2P-Tunnel");
        add("item.ae2.redstone_p2p_tunnel", "Redstone P2P-Tunnel");
        add("item.ae2.light_p2p_tunnel", "Licht P2P-Tunnel");

        // Network blocks
        add("block.ae2.controller", "ME-Controller");
        add("block.ae2.drive", "ME-Laufwerk");
        add("block.ae2.chest", "ME-Truhe");
        add("block.ae2.interface", "ME-Schnittstelle");
        add("block.ae2.pattern_provider", "ME Schablonen-Provider");
        add("block.ae2.io_port", "ME-IO-Port");
        add("block.ae2.wireless_access_point", "Drahtloser ME-Zugangspunkt");

        add("block.ae2.quantum_ring", "ME-Quantentunnelring");
        add("block.ae2.quantum_link", "ME-Quantentunnelkammer");

        add("block.ae2.spatial_pylon", "Raumpylon");
        add("block.ae2.spatial_io_port", "IO-Raumport");
        add("block.ae2.spatial_anchor", "Raumanker");

        add("block.ae2.energy_acceptor", "Energieakzeptor");
        add("block.ae2.energy_cell", "Energiezelle");
        add("block.ae2.dense_energy_cell", "Dichte Energiezelle");
        add("block.ae2.creative_energy_cell", "Kreative Energiezelle");
        add("block.ae2.vibration_chamber", "Vibrationskammer");
        add("block.ae2.crystal_resonance_generator", "Kristallresonanzgenerator");

        // Crafting CPU blocks
        add("block.ae2.crafting_unit", "Fertigungseinheit");
        add("block.ae2.crafting_accelerator", "Fertigungs-Prozessoreinheit");
        add("block.ae2.crafting_monitor", "Fertigungsmonitor");
        add("block.ae2.matrix_frame", "Matrixrahmen");

        add("block.ae2.1k_crafting_storage", "1k-Fertigungsspeicher");
        add("block.ae2.4k_crafting_storage", "4k-Fertigungsspeicher");
        add("block.ae2.16k_crafting_storage", "16k-Fertigungsspeicher");
        add("block.ae2.64k_crafting_storage", "64k-Fertigungsspeicher");
        add("block.ae2.256k_crafting_storage", "256k-Fertigungsspeicher");

        // Machines
        add("block.ae2.inscriber", "Gravurmaschine");
        add("block.ae2.charger", "Ladegerät");
        add("block.ae2.crank", "Holzkurbel");
        add("block.ae2.molecular_assembler", "Molekularassembler");
        add("block.ae2.growth_accelerator", "Wachstumsbeschleuniger");
        add("block.ae2.condenser", "Materiekondensator");
        add("block.ae2.cell_workbench", "Speicherzellenwerkbank");

        // Storage components and cells
        add("item.ae2.cell_component_1k", "1k-ME-Speicherkomponente");
        add("item.ae2.cell_component_4k", "4k-ME-Speicherkomponente");
        add("item.ae2.cell_component_16k", "16k-ME-Speicherkomponente");
        add("item.ae2.cell_component_64k", "64k-ME-Speicherkomponente");
        add("item.ae2.cell_component_256k", "256k-ME-Speicherkomponente");

        add("item.ae2.item_cell_housing", "ME-Speichergehäuse");
        add("item.ae2.item_storage_cell_1k", "1k-ME-Speicherzelle");
        add("item.ae2.item_storage_cell_4k", "4k-ME-Speicherzelle");
        add("item.ae2.item_storage_cell_16k", "16k-ME-Speicherzelle");
        add("item.ae2.item_storage_cell_64k", "64k-ME-Speicherzelle");
        add("item.ae2.item_storage_cell_256k", "256k-ME-Speicherzelle");

        add("item.ae2.fluid_cell_housing", "ME-Flüssigkeitsspeicherzellengehäuse");
        add("item.ae2.fluid_storage_cell_1k", "1k-ME-Flüssigkeitsspeicherzelle");
        add("item.ae2.fluid_storage_cell_4k", "4k-ME-Flüssigkeitsspeicherzelle");
        add("item.ae2.fluid_storage_cell_16k", "16k-ME-Flüssigkeitspeicherzelle");
        add("item.ae2.fluid_storage_cell_64k", "64k-ME-Flüssigkeitspeicherzelle");
        add("item.ae2.fluid_storage_cell_256k", "256k-ME-Flüssigkeitsspeicherzelle");

        add("item.ae2.portable_item_cell_1k", "Tragbare Zelle");
        add("item.ae2.portable_item_cell_4k", "4k-Tragbare-ME-Speicherzelle");
        add("item.ae2.portable_item_cell_16k", "16k-Tragbare-ME-Speicherzelle");
        add("item.ae2.portable_item_cell_64k", "64k-Tragbare-ME-Speicherzelle");
        add("item.ae2.portable_item_cell_256k", "256k-Tragbare-ME-Speicherzelle");

        add("item.ae2.portable_fluid_cell_1k", "1k-Tragbare-ME-Speicherzelle");
        add("item.ae2.portable_fluid_cell_4k", "4k-Tragbare-ME-Flüssigkeitsspeicherzelle");
        add("item.ae2.portable_fluid_cell_16k", "16k-Tragbare-ME-Speicherzelle");
        add("item.ae2.portable_fluid_cell_64k", "64k-Tragbare-ME-Flüssigkeitsspeicherzelle");
        add("item.ae2.portable_fluid_cell_256k", "256k-Tragbare-ME-Flüssigkeitsspeicherzelle");

        add("item.ae2.spatial_cell_component_2", "2³ Raumkomponente");
        add("item.ae2.spatial_cell_component_16", "16³ Raumkomponente");
        add("item.ae2.spatial_cell_component_128", "128³ Raumkomponente");
        add("item.ae2.spatial_storage_cell_2", "2³-Raumspeicherzelle");
        add("item.ae2.spatial_storage_cell_16", "16³-Raumspeicherzelle");
        add("item.ae2.spatial_storage_cell_128", "128³-Raumspeicherzelle");

        add("item.ae2.creative_storage_cell", "Creative ME Speicherzelle");
        add("item.ae2.view_cell", "Sichtzelle");

        // Upgrade cards
        add("item.ae2.basic_card", "Basiskarte");
        add("item.ae2.advanced_card", "Fortgeschrittene Karte");

        add("item.ae2.redstone_card", "Redstone-Karte");
        add("item.ae2.capacity_card", "Kapazitätskarte");
        add("item.ae2.void_card", "Overflow Zerstörungskarte");
        add("item.ae2.fuzzy_card", "Ungenauigkeitskarte");
        add("item.ae2.speed_card", "Beschleunigungskarte");
        add("item.ae2.inverter_card", "Umkehrungskarte");
        add("item.ae2.crafting_card", "Fertigungskarte");
        add("item.ae2.equal_distribution_card", "Gleichmäßige-Verteilungskarte");
        add("item.ae2.energy_card", "Energiekarte");

        // Patterns
        add("item.ae2.blank_pattern", "Leere Schablone");
        add("item.ae2.crafting_pattern", "Fertigungsschablone");
        add("item.ae2.processing_pattern", "Verarbeitungsschablone");
        add("item.ae2.smithing_table_pattern", "Schmiedetischschablonen");
        add("item.ae2.stonecutting_pattern", "Steinsägeschablone");

        // Tools
        add("item.ae2.guide", "Anleitung");
        add("item.ae2.meteorite_compass", "Meteoritenkompass");
        add("item.ae2.memory_card", "Speicherkarte");
        add("item.ae2.network_tool", "Netzwerksonde");

        add("item.ae2.wireless_terminal", "Drahtlose Zugangskonsole");
        add("item.ae2.wireless_crafting_terminal", "Drahtlose Fertigungskonsole");

        add("item.ae2.charged_staff", "Geladener Stab");
        add("item.ae2.entropy_manipulator", "Entropiemanipulator");
        add("item.ae2.color_applicator", "Farbapplikator");
        add("item.ae2.matter_cannon", "Materiekanone");

        add("item.ae2.certus_quartz_wrench", "Certusquarzschraubenschlüssel");
        add("item.ae2.certus_quartz_cutting_knife", "Certusquarzmeißel");
        add("item.ae2.certus_quartz_sword", "Certusquarzschwert");
        add("item.ae2.certus_quartz_shovel", "Certusquarzschaufel");
        add("item.ae2.certus_quartz_pickaxe", "Certusquarzspitzhacke");
        add("item.ae2.certus_quartz_axe", "Certusquarzaxt");
        add("item.ae2.certus_quartz_hoe", "Certusquarzhacke");

        add("item.ae2.nether_quartz_wrench", "Netherquarzschraubenschlüssel");
        add("item.ae2.nether_quartz_cutting_knife", "Netherquarzmeißel");
        add("item.ae2.nether_quartz_sword", "Netherquarzschwert");
        add("item.ae2.nether_quartz_shovel", "Netherquarzschaufel");
        add("item.ae2.nether_quartz_pickaxe", "Netherquarzspitzhacke");
        add("item.ae2.nether_quartz_axe", "Netherquarzaxt");
        add("item.ae2.nether_quartz_hoe", "Netherquarzhacke");

        add("item.ae2.fluix_upgrade_smithing_template", "Fluix-Upgrade");
        add("item.ae2.fluix_sword", "Fluix Schwert");
        add("item.ae2.fluix_shovel", "Fluix Schaufel");
        add("item.ae2.fluix_pickaxe", "Fluix Spitzhacke");
        add("item.ae2.fluix_axe", "Fluix Axt");
        add("item.ae2.fluix_hoe", "Fluix Harke");

        // Paint balls
        add("item.ae2.black_paint_ball", "Schwarz Farbball");
        add("item.ae2.blue_paint_ball", "Blau Farbball");
        add("item.ae2.brown_paint_ball", "Braun Farbball");
        add("item.ae2.cyan_paint_ball", "Türkis Farbball");
        add("item.ae2.gray_paint_ball", "Grau Farbball");
        add("item.ae2.green_paint_ball", "Grün Farbball");
        add("item.ae2.light_blue_paint_ball", "Hellblau Farbball");
        add("item.ae2.light_gray_paint_ball", "Hellgrau Farbball");
        add("item.ae2.lime_paint_ball", "Hellgrün Farbball");
        add("item.ae2.magenta_paint_ball", "Magenta Farbball");
        add("item.ae2.orange_paint_ball", "Orange Farbball");
        add("item.ae2.pink_paint_ball", "Pink Farbball");
        add("item.ae2.purple_paint_ball", "Violett Farbball");
        add("item.ae2.red_paint_ball", "Rot Farbball");
        add("item.ae2.white_paint_ball", "Weiß Farbball");
        add("item.ae2.yellow_paint_ball", "Gelb Farbball");

        add("item.ae2.black_lumen_paint_ball", "Schwarz Lumen Farbball");
        add("item.ae2.blue_lumen_paint_ball", "Blau Lumen Farbball");
        add("item.ae2.brown_lumen_paint_ball", "Braun Lumen Farbball");
        add("item.ae2.cyan_lumen_paint_ball", "Türkis Lumen Farbball");
        add("item.ae2.gray_lumen_paint_ball", "Grau Lumen Farbball");
        add("item.ae2.green_lumen_paint_ball", "Grün Lumen Farbball");
        add("item.ae2.light_blue_lumen_paint_ball", "Hellblau Lumen Farbball");
        add("item.ae2.light_gray_lumen_paint_ball", "Hellgrau Lumen Farbball");
        add("item.ae2.lime_lumen_paint_ball", "Hellgrün Lumen Farbball");
        add("item.ae2.magenta_lumen_paint_ball", "Magenta Lumen Farbball");
        add("item.ae2.orange_lumen_paint_ball", "Orange Lumen Farbball");
        add("item.ae2.pink_lumen_paint_ball", "Pink Lumen Farbball");
        add("item.ae2.purple_lumen_paint_ball", "Violett Lumen Farbball");
        add("item.ae2.red_lumen_paint_ball", "Rot Lumen Farbball");
        add("item.ae2.white_lumen_paint_ball", "Weiß Lumen Farbball");
        add("item.ae2.yellow_lumen_paint_ball", "Gelb Lumen Farbball");

        // World blocks
        add("block.ae2.flawless_budding_quartz", "Makelloser Certusquarzknospenblock");
        add("block.ae2.flawed_budding_quartz", "Unreiner Certusquarzknospenblock");
        add("block.ae2.chipped_budding_quartz", "Angeschlagener Certusquarzknospenblock");
        add("block.ae2.damaged_budding_quartz", "Beschädigter Certusquarzknospenblock");

        add("block.ae2.small_quartz_bud", "Kleiner Certus Quarz Bud");
        add("block.ae2.medium_quartz_bud", "Mittlere Certusquarzknospe");
        add("block.ae2.large_quartz_bud", "Große Certusquarzknospe");
        add("block.ae2.quartz_cluster", "Certusquarzkristall");

        add("block.ae2.mysterious_cube", "Mysteriöser Würfel");
        add("block.ae2.not_so_mysterious_cube", "Nicht so mysteriöser Würfel");
        add("block.ae2.sky_stone_chest", "Himmelssteintruhe");
        add("block.ae2.smooth_sky_stone_chest", "Himmelssteinblocktruhe");
        add("block.ae2.sky_stone_tank", "Himmelssteintank");

        add("block.ae2.quartz_fixture", "Geladene Quarzleuchte");
        add("block.ae2.light_detector", "Quarzlichtsensor");
        add("block.ae2.tiny_tnt", "Mini-TNT");
        add("block.ae2.paint", "Lack");

        // Building blocks
        add("block.ae2.quartz_glass", "Quarzglas");
        add("block.ae2.quartz_vibrant_glass", "Polarisiertes Quarzglas");

        add("block.ae2.fluix_block", "Fluixblock");
        add("block.ae2.fluix_slab", "Fluixstufe");
        add("block.ae2.fluix_stairs", "Fluixtreppe");
        add("block.ae2.fluix_wall", "Fluixmauer");

        add("block.ae2.quartz_block", "Certusquarzblock");
        add("block.ae2.quartz_slab", "Certusquarzstufe");
        add("block.ae2.quartz_stairs", "Certusquarztreppe");
        add("block.ae2.quartz_wall", "Certusquarzmauer");

        add("block.ae2.cut_quartz_block", "Geschnittener Certusquarzblock");
        add("block.ae2.cut_quartz_slab", "Geschnittene Certusquarzstufe");
        add("block.ae2.cut_quartz_stairs", "Geschnittene Certusquarztreppe");
        add("block.ae2.cut_quartz_wall", "Geschnittene Certusquarzmauer");

        add("block.ae2.smooth_quartz_block", "Glatter Certusquarzblock");
        add("block.ae2.smooth_quartz_slab", "Glatte Certusquarzstufe");
        add("block.ae2.smooth_quartz_stairs", "Glatte Certusquarztreppe");
        add("block.ae2.smooth_quartz_wall", "Glatte Certusquarzmauer");

        add("block.ae2.quartz_bricks", "Certusquarzziegelsteine");
        add("block.ae2.quartz_brick_slab", "Certusquarzziegelstufe");
        add("block.ae2.quartz_brick_stairs", "Certusquarzziegeltreppe");
        add("block.ae2.quartz_brick_wall", "Certusquarziegelmauer");

        add("block.ae2.chiseled_quartz_block", "Gemeißelter Certusquarzblock");
        add("block.ae2.chiseled_quartz_slab", "Gemeißelte Certusquarzstufe");
        add("block.ae2.chiseled_quartz_stairs", "Gemeißelte Certusquarztreppe");
        add("block.ae2.chiseled_quartz_wall", "Gemeißelte Certusquarzmauer");

        add("block.ae2.quartz_pillar", "Certusquarzsäule");
        add("block.ae2.quartz_pillar_slab", "Certusquarzsäulenstufe");
        add("block.ae2.quartz_pillar_stairs", "Certusquarzsäulentreppe");
        add("block.ae2.quartz_pillar_wall", "Certusquarzsäulenmauer");

        add("block.ae2.sky_stone_block", "Himmelsstein");
        add("block.ae2.sky_stone_slab", "Himmelssteinstufe");
        add("block.ae2.sky_stone_stairs", "Himmelssteintreppe");
        add("block.ae2.sky_stone_wall", "Himmelssteinwand");

        add("block.ae2.smooth_sky_stone_block", "Himmelssteinblock");
        add("block.ae2.smooth_sky_stone_slab", "Himmelssteinblockstufe");
        add("block.ae2.smooth_sky_stone_stairs", "Himmelssteinblocktreppe");
        add("block.ae2.smooth_sky_stone_wall", "Himmelssteinblockmauer");

        add("block.ae2.sky_stone_brick", "Himmelssteinziegel");
        add("block.ae2.sky_stone_brick_slab", "Himmelssteinziegelstufe");
        add("block.ae2.sky_stone_brick_stairs", "Himmelssteinziegeltreppe");
        add("block.ae2.sky_stone_brick_wall", "Himmelssteinziegelmauer");

        add("block.ae2.sky_stone_small_brick", "Kleine Himmelssteinziegel");
        add("block.ae2.sky_stone_small_brick_slab", "Himmelssteinkleinziegelstufe");
        add("block.ae2.sky_stone_small_brick_stairs", "Himmelssteinkleinziegeltreppe");
        add("block.ae2.sky_stone_small_brick_wall", "Himmelssteinkleinziegelmauer");

        // Internal and development items
        add("item.ae2.missing_content", "Fehlender Inhalt");
        add("item.ae2.wrapped_generic_stack", "Wrapped Generic Stack");

        add("item.ae2.debug_card", "Dev.Debug-Karte");
        add("item.ae2.debug_replicator_card", "Dev.Replikator-Karte");
        add("item.ae2.debug_eraser", "Dev.Radierer");
        add("item.ae2.debug_meteorite_placer", "Dev.MeteoritenSetzer");

        add("block.ae2.debug_cube_gen", "Dev.CubeGen");
        add("block.ae2.debug_energy_gen", "Dev.EnergyGen");
        add("block.ae2.debug_item_gen", "Dev.ItemGen");
        add("block.ae2.debug_phantom_node", "Dev.PhantomNode");

        // GUI: screen titles
        add("gui.ae2.MEChest", "ME-Truhe");
        add("gui.ae2.Drive", "ME-Laufwerk");
        add("gui.ae2.Interface", "ME-Schnittstelle");
        add("gui.ae2.Interfaces", "ME-Schnittstellen");
        add("gui.ae2.CraftingInterface", "ME Schablonen-Provider");
        add("gui.ae2.IOPort", "ME-IO-Port");
        add("gui.ae2.Wireless", "Drahtloser Zugangspunkt");
        add("gui.ae2.QuantumLinkChamber", "Quanten-Tunnelkammer");

        add("gui.ae2.ImportBus", "ME-Importbus");
        add("gui.ae2.ExportBus", "ME-Exportbus");
        add("gui.ae2.IOBuses", "ME-Import-/Exportbus");
        add("gui.ae2.StorageBus", "Speicherbus");
        add("gui.ae2.FormationPlane", "ME-Formationsfeld");
        add("gui.ae2.LevelEmitter", "ME-Füllstandsemitter");
        add("gui.ae2.EnergyLevelEmitter", "ME Energie-Level Emitter");

        add("gui.ae2.ImportBusFluids", "ME-Flüssigkeitsimportbus");
        add("gui.ae2.ExportBusFluids", "ME-Flüssigkeitsexportbus");
        add("gui.ae2.StorageBusFluids", "Flüssigkeitenspeicherbus");

        add("gui.ae2.Inscriber", "Gravurdrucker");
        add("gui.ae2.MolecularAssembler", "Molekularassembler");
        add("gui.ae2.Condenser", "Materiekondensator");
        add("gui.ae2.VibrationChamber", "Vibrationskammer");
        add("gui.ae2.CellWorkbench", "Zellenwerkbank");
        add("gui.ae2.SkyChest", "Himmelssteintruhe");
        add("gui.ae2.SpatialIOPort", "IO-Raumport");
        add("gui.ae2.SpatialAnchor", "Raumanker");

        add("gui.ae2.Terminal", "Konsole");
        add("gui.ae2.CraftingTerminal", "Fertigungskonsole");
        add("gui.ae2.PatternEncoding", "Schablonen Kodierung");
        add("gui.ae2.PatternAccessTerminal", "Schablonen-Zugriffs-Konsole");
        add("gui.ae2.PatternAccessTerminalShort", "Schablonen-Z.-Konsole");
        add("gui.ae2.WirelessTerminal", "Drahtloskonsole");
        add("gui.ae2.WirelessTerminals", "Drahtlose Konsole");
        add("gui.ae2.PortableCell", "Tragbare Zelle");
        add("gui.ae2.PortableCells", "Tragbare Zellen");
        add("gui.ae2.StorageCells", "ME-Speicherzellen");

        add("gui.ae2.NetworkTool", "Netzwerksonde");
        add("gui.ae2.UpgradeToolbelt", "Upgrade-Werkzeuggürtel");
        add("gui.ae2.QuartzCuttingKnife", "Quarzmeißel");
        add("gui.ae2.QuartzTools", "Quarz Werkzeuge");
        add("gui.ae2.Priority", "Priorität");
        add("gui.ae2.PriorityInsertionHint", "Einfügung: zuerst höhere Priorität");
        add("gui.ae2.PriorityExtractionHint", "Extrahierung: zuerst niedrigere Priorität");

        // GUI: buttons and words used in several screens
        add("gui.ae2.Next", "Weiter");
        add("gui.ae2.Start", "Start");
        add("gui.ae2.Cancel", "Abbrechen");
        add("gui.ae2.Suspend", "Aussetzen");
        add("gui.ae2.Resume", "Fortsetzen");
        add("gui.ae2.Set", "Speichern");
        add("gui.ae2.Clean", "Löschen");
        add("gui.ae2.Config", "Einstellungen");
        add("gui.ae2.Yes", "Ja");
        add("gui.ae2.No", "Nein");
        add("gui.tooltips.ae2.On", "Ein");
        add("gui.tooltips.ae2.Off", "Aus");

        add("gui.ae2.And", "und");
        add("gui.ae2.Or", "oder");
        add("gui.ae2.Of", "Von");
        add("gui.ae2.With", "mit");
        add("gui.ae2.Nothing", "Nichts");
        add("gui.ae2.Empty", "Leer");
        add("gui.ae2.Blank", "Leer");
        add("gui.ae2.Deprecated", "Veraltet");
        add("gui.tooltips.ae2.NoSuchMessage", "Keine solche Nachricht");

        add("gui.ae2.Items", "Gegenstände");
        add("gui.ae2.Fluids", "Flüssigkeiten");
        add("gui.ae2.Types", "Typen");
        add("gui.ae2.Stored", "Gespeichert");
        add("gui.ae2.StoredItems", "Gespeicherte Items");
        add("gui.ae2.StoredFluids", "Gespeicherte Flüssigkeiten");
        add("gui.ae2.Stores", "Speichert");
        add("gui.tooltips.ae2.Amount", "Menge: %d");

        add("gui.ae2.SelectAmount", "Menge wählen");
        add("gui.ae2.InvalidNumber", "Gib hier eine Zahl oder Rechnung an (z.B. 5 oder 3*7)");
        add("gui.ae2.NumberNonInteger", "Muss eine ganze Zahl sein");
        add("gui.ae2.NumberLessThanMinValue", "Gib eine Zahl größer/gleich %s ein");
        add("gui.ae2.NumberGreaterThanMaxValue", "Gib eine Zahl kleiner/gleich %s ein");

        add("gui.tooltips.ae2.LeftClick", "Linksklick");
        add("gui.tooltips.ae2.RightClick", "Rechtsklick");
        add("gui.tooltips.ae2.MiddleClick", "Mittelklick");
        add("gui.tooltips.ae2.MouseButton", "Maustaste %d");
        add("gui.tooltips.ae2.SetAction", "%s: Set %s");
        add("gui.tooltips.ae2.StoreAction", "%s: Speichern %s");
        add("gui.tooltips.ae2.ModifyAmountAction", "%s: Menge ändern");
        add("gui.ae2.PressShiftForFullList", "Drücke [Shift] für eine vollständige Liste");

        add("gui.tooltips.ae2.OpenGuide", "Anleitung öffnen");
        add("gui.tooltips.ae2.OpenGuideDetail", "Hol dir Hilfe von der AE2-Anleitung");
        add("gui.tooltips.ae2.Clear", "Leeren");
        add("gui.tooltips.ae2.ClearSettings", "Config/Einstellungen löschen");

        add("gui.tooltips.ae2.DurationFormatDays", "%s Tage");
        add("gui.tooltips.ae2.DurationFormatHours", "%s Stunden");
        add("gui.tooltips.ae2.DurationFormatMinutes", "%s Minuten");
        add("gui.tooltips.ae2.DurationFormatSeconds", "%s Sekunden");
        add("gui.ae2.ETAFormat", "HH:mm:ss");

        add("gui.tooltips.ae2.SideAny", "beliebige Seite");
        add("gui.tooltips.ae2.SideTop", "oben");
        add("gui.tooltips.ae2.SideBottom", "unten");
        add("gui.tooltips.ae2.SideFront", "vorne");
        add("gui.tooltips.ae2.SideBack", "Rückseite");
        add("gui.tooltips.ae2.SideLeft", "links");
        add("gui.tooltips.ae2.SideRight", "rechts");
        add("gui.tooltips.ae2.CanInsertFrom", "Kann von %s eingeben");
        add("gui.tooltips.ae2.CanExtractFrom", "Kann von %s entnehmen");

        add("gui.ae2.units.appliedenergistics", "AE");
        add("gui.ae2.units.fe", "PN");
        add("gui.tooltips.ae2.PowerUnits", "Energieeinheiten");

        add("gui.ae2.Fluix", "Fluix");
        add("gui.ae2.Lumen", "Lumen");
        add("gui.ae2.Black", "Schwarz");
        add("gui.ae2.Blue", "Blau");
        add("gui.ae2.Brown", "Braun");
        add("gui.ae2.Cyan", "Türkis");
        add("gui.ae2.Gray", "Grau");
        add("gui.ae2.Green", "Grün");
        add("gui.ae2.LightBlue", "Hellblau");
        add("gui.ae2.LightGray", "Hellgrau");
        add("gui.ae2.Lime", "Hellgrün");
        add("gui.ae2.Magenta", "Magenta");
        add("gui.ae2.Orange", "Orange");
        add("gui.ae2.Pink", "Rosa");
        add("gui.ae2.Purple", "Violett");
        add("gui.ae2.Red", "Rot");
        add("gui.ae2.White", "Weiß");
        add("gui.ae2.Yellow", "Gelb");

        // GUI: settings buttons
        add("gui.tooltips.ae2.RedstoneMode", "Redstone-Modus");
        add("gui.tooltips.ae2.AlwaysActive", "Immer aktiv");
        add("gui.tooltips.ae2.ActiveWithoutSignal", "Aktiv ohne Signal");
        add("gui.tooltips.ae2.ActiveWithSignal", "Aktiv mit Signal");
        add("gui.tooltips.ae2.ActiveOnPulse", "Einmalig aktiv je Puls");

        add("gui.tooltips.ae2.LevelType", "Level-Typ");
        add("gui.tooltips.ae2.LevelType_Item", "Gegenstand");
        add("gui.tooltips.ae2.LevelType_Energy", "Energie");
        add("gui.tooltips.ae2.EmitLevelsBelow", "Signal, wenn Limit erreicht oder unterschritten.");
        add("gui.tooltips.ae2.EmitLevelAbove", "Signal, wenn Limit erreicht oder überschritten.");

        add("gui.tooltips.ae2.EmitterMode", "Fertigungs-Emittermodus");
        add("gui.tooltips.ae2.CraftViaRedstone", "Stoße Redstone-Signal aus, um Item zu fertigen.");
        add("gui.tooltips.ae2.EmitWhenCrafting", "Stoße Redstone-Signal aus, während das Item gefertigt wird.");

        add("gui.tooltips.ae2.Craft", "Fertigungsverhalten");
        add("gui.tooltips.ae2.CraftOnly", "Beim Export gelagerte Items nicht verwenden, nur Items fertigen.");
        add("gui.tooltips.ae2.CraftEither", "Beim Export gelagerte Items verwenden oder fertigen.");

        add("gui.tooltips.ae2.FuzzyMode", "Ungenauer Vergleich");
        add("gui.tooltips.ae2.FZIgnoreAll", "Nutze jegliche Variante");
        add("gui.tooltips.ae2.FZPercent_25", "Aufteilen bei 25%");
        add("gui.tooltips.ae2.FZPercent_50", "Aufteilen bei 50%");
        add("gui.tooltips.ae2.FZPercent_75", "Aufteilen bei 75%");
        add("gui.tooltips.ae2.FZPercent_99", "Beschädigte Gegenstände aufteilen");

        add("gui.tooltips.ae2.IOMode", "Input/Output-Modus");
        add("gui.tooltips.ae2.Read", "Nur Extrahieren");
        add("gui.tooltips.ae2.Write", "Nur Insertieren");
        add("gui.tooltips.ae2.ReadWrite", "In beide Richtungen");

        add("gui.tooltips.ae2.FilterOnExtract", "Filteroperationen");
        add("gui.tooltips.ae2.FilterOnExtractEnabled", "Beim Einfügen und Extrahieren Filtern.");
        add("gui.tooltips.ae2.FilterOnExtractDisabled", "Nur beim Einfügen filtern.");

        add("gui.tooltips.ae2.ReportInaccessibleItems", "Melde unerreichbare Items");
        add("gui.tooltips.ae2.ReportInaccessibleItemsYes",
                "Ja: Items, die nicht extrahiert werden können, werden sichtbar.");
        add("gui.tooltips.ae2.ReportInaccessibleItemsNo", "Nein: Nur extrahierbare Items werden sichtbar.");
        add("gui.tooltips.ae2.ReportInaccessibleFluids", "Zeige unerreichbare Flüssigkeiten");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsYes", "Ja: Zeige auch unzugängliche Flüssigkeiten.");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsNo", "Nein: Zeige nur zugängliche Flüssigkeiten.");

        add("gui.tooltips.ae2.PartitionStorage", "Partitionsspeicher");
        add("gui.tooltips.ae2.PartitionStorageHint", "Partition mit aktuell gespeicherten Items erstellen.");
        add("gui.ae2.CopyMode", "Kopiermodus");
        add("gui.ae2.CopyModeDesc",
                "Kontrolliert, ob der Inhalt der Konfigurationsfläche entfernt wird, wenn du die Zelle entfernst.");

        add("gui.tooltips.ae2.BlockPlacement", "Blockplatzierung");
        add("gui.tooltips.ae2.BlockPlacementYes", "Block wird als Block plaziert.");
        add("gui.tooltips.ae2.BlockPlacementNo", "Block wird als Item plaziert.");

        add("gui.tooltips.ae2.SchedulingMode", "Planungsmodus");
        add("gui.tooltips.ae2.SchedulingModeDefault",
                "Exportiere das erste Item bis das Netzwerk leer ist, probiere dann das nächste Item.");
        add("gui.tooltips.ae2.SchedulingModeRoundRobin", "Exportiere im Round-Robin-Modus.");
        add("gui.tooltips.ae2.SchedulingModeRandom", "Exportiere im Zufallsmodus.");

        add("gui.tooltips.ae2.InterfaceBlockingMode", "Blockierungsmodus");
        add("gui.tooltips.ae2.Blocking", "Nicht fertigen, wenn Zielinventar Items enthält.");
        add("gui.tooltips.ae2.NonBlocking", "Inhalt des Zielinventars ignorieren.");
        add("gui.tooltips.ae2.InterfaceCraftingMode", "Fertigungsmodus");
        add("gui.tooltips.ae2.InterfaceSetStockAmount", "Stelle zu lagernde Menge ein");

        add("gui.tooltips.ae2.LockCraftingMode", "Sperre Fertigung");
        add("gui.tooltips.ae2.LockCraftingModeNone", "Nie");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneHigh", "Mit Redstone-Signal");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneLow", "Ohne Redstone-Signal");
        add("gui.tooltips.ae2.LockCraftingUntilRedstonePulse", "Bis Redstone-Puls empfangen wurde");
        add("gui.tooltips.ae2.LockCraftingUntilResultReturned", "Bis primäres Crafting-Ergebnis zurückgegeben wurde");
        add("gui.ae2.CraftingLockIsLocked", "Herstellung ist gesperrt");
        add("gui.ae2.CraftingLockIsUnlocked", "Herstellung ist entsperrt");

        add("gui.tooltips.ae2.TransferDirection", "Transferrichtung");
        add("gui.tooltips.ae2.TransferToStorageCell", "Daten auf Speicherzelle transferieren");
        add("gui.tooltips.ae2.TransferToNetwork", "Daten ins Netzwerk transferieren");

        add("gui.tooltips.ae2.OperationMode", "Betriebsart");
        add("gui.tooltips.ae2.MoveWhenEmpty", "Auswerfen wenn leer.");
        add("gui.tooltips.ae2.MoveWhenWorkIsDone", "Auswerfen wenn fertig.");
        add("gui.tooltips.ae2.MoveWhenFull", "Auswerfen wenn voll.");

        add("gui.tooltips.ae2.CondenserOutput", "ME-Kondensator - Output");
        add("gui.tooltips.ae2.Trash", "Zerstöre Items");
        add("gui.tooltips.ae2.MatterBalls", "Zu Materiebällen kondensieren \n%s pro Ball");
        add("gui.tooltips.ae2.Singularity", "Zu Singularitäten kondensieren \n%s pro Singularität");

        add("gui.tooltips.ae2.InscriberSideness", "Automatisierungszugriffsmodus");
        add("gui.tooltips.ae2.InscriberSidenessSeparate",
                "Die Automatisierung kann auf Slot nur von spezifischen Seiten aus zugreifen. Aus dem oberen/unteren Slot können Items entnommen werden.");
        add("gui.tooltips.ae2.InscriberSidenessCombined",
                "Die Automatisierung kann auf jeden Slot von jeder Seite aus zugreifen. Aus Eingabe-Slots können keine Items entnommen werden.");
        add("gui.tooltips.ae2.AutoExport", "Auto-Export");
        add("gui.tooltips.ae2.AutoExportOn",
                "Hergestellte Items werden durch jede Ausgabeseite automatisch exportiert.");
        add("gui.tooltips.ae2.AutoExportOff", "Hergestellte Items werden nicht automatisch exportiert.");
        add("gui.tooltips.ae2.InscriberBufferSize", "Eingabeslot Stackgröße");
        add("gui.tooltips.ae2.InscriberBufferHigh", "Stapeln zu 64");
        add("gui.tooltips.ae2.InscriberBufferLow", "Stapeln zu 4");
        add("gui.tooltips.ae2.InscriberBufferVeryLow", "Stapel zu 1");

        add("gui.tooltips.ae2.OverlayMode", "Overlay Modus");
        add("gui.tooltips.ae2.OverlayModeYes", "Zeigt die geladene Fläche in der Welt.");
        add("gui.tooltips.ae2.OverlayModeNo", "Geladene Fläche wird ausgeblendet.");

        add("gui.ae2.TransparentFacades", "Transparente Fassaden");
        add("gui.ae2.TransparentFacadesHint",
                "Kontrolliert Sichtbarkeit von Fassaden, währen sich die Netzwerksonde in deiner Hotbar befindet.");

        // GUI: terminals
        add("gui.tooltips.ae2.SortBy", "Sortiere nach");
        add("gui.tooltips.ae2.ItemName", "Item-Name");
        add("gui.tooltips.ae2.NumberOfItems", "Nummer der Items");
        add("gui.tooltips.ae2.Mod", "Mod");
        add("gui.tooltips.ae2.SortOrder", "Sortierreihenfolge");
        add("gui.tooltips.ae2.Ascending", "Aufsteigend");
        add("gui.tooltips.ae2.Descending", "Absteigend");

        add("gui.tooltips.ae2.View", "Ansicht");
        add("gui.tooltips.ae2.StoredItems", "Gespeicherte Items");
        add("gui.tooltips.ae2.StoredCraftable", "Gespeichert / Herstellbar");
        add("gui.tooltips.ae2.Craftable", "Herstellbar");
        add("gui.tooltips.ae2.TypeFilter", "Filter-Typen");
        add("gui.ae2.ConfigureVisibleTypes", "Sichtbare Typen konfigurieren");
        add("gui.ae2.ConfigureImportedTypes", "Importierte Typen konfigurieren");
        add("gui.ae2.TerminalViewCellsTooltip", "Sichtzellen");

        add("gui.tooltips.ae2.TerminalStyle", "Konsolen-Stil");
        add("gui.tooltips.ae2.TerminalStyle_Small", "Kleine zentrierte Konsole");
        add("gui.tooltips.ae2.TerminalStyle_Medium", "Kleine Konsole");
        add("gui.tooltips.ae2.TerminalStyle_Tall", "Hohe zentrierte Konsole");
        add("gui.tooltips.ae2.TerminalStyle_Full", "Vollständiges Terminal");

        add("gui.ae2.TerminalSettingsTitle", "Konsolen-Einstellungen");
        add("gui.tooltips.ae2.TerminalSettings", "Konsolen-Einstellungen");
        add("gui.ae2.TerminalSettingsPinAutoCraftedItems",
                "Automatisch hergestellte Items an die erste Zeile anheften");
        add("gui.ae2.TerminalSettingsNotifyForFinishedJobs",
                "Benachrichtigung über fertige Fertigungsaufträge (erfordert Drahtlose Konsole)");
        add("gui.ae2.TerminalSettingsClearGridOnClose",
                "Automatisches leeren der Terminal Rasters beim schließen (wenn möglich)");

        add("gui.ae2.SearchPlaceholder", "Suche...");
        add("gui.ae2.SearchTooltip", "Suche in Namen");
        add("gui.ae2.SearchTooltipModId", "Nutze @ um nach einer Mod (@ae2) zu suchen");
        add("gui.ae2.SearchTooltipItemId", "Nutze \"*\" um nach ID (*cell) zu suchen");
        add("gui.ae2.SearchTooltipTag", "Benutze # um nach Tags zu suchen (#ingot)");
        add("gui.ae2.SearchTooltipToolTips", "Verwenden Sie $, um in Tooltips zu suchen ($looting)");

        add("gui.ae2.SearchSettingsTitle", "Suchleistenmodus");
        add("gui.tooltips.ae2.SearchSettingsTooltip", "Sucheinstellungen anzeigen");
        add("gui.ae2.SearchSettingsUseInternalSearch", "Benutze AE");
        add("gui.ae2.SearchSettingsUseExternalSearch", "Verwende %s");
        add("gui.ae2.SearchSettingsAutoFocus", "Auto-Fokus beim Öffnen");
        add("gui.ae2.SearchSettingsRememberSearch", "Letzte Suche merken");
        add("gui.ae2.SearchSettingsClearExternal", "Lösche %s Suche beim Öffnen");
        add("gui.ae2.SearchSettingsSyncWithExternal", "Synchronisieren mit %s Suche");
        add("gui.ae2.SearchSettingsReplaceWithExternal", "Ersetzen durch %s Suche");

        add("gui.tooltips.ae2.FilterMode", "Suchfiltermodus");
        add("gui.tooltips.ae2.FilterModeClear", "Leere bei jedem Öffnen.");
        add("gui.tooltips.ae2.FilterModeKeep", "Stelle vorherigen Suchfilter wieder her.");
        add("gui.tooltips.ae2.InventoryTweaks", "Inventory Tweaks");
        add("gui.tooltips.ae2.TrashController", "Löschung via Shift-/Space-klick.");

        add("gui.tooltips.ae2.StoredAmount", "Gespeichert: %s");
        add("gui.tooltips.ae2.RequestableAmount", "Anforderbar: %s");
        add("gui.tooltips.ae2.Serial", "Seriennummer: %d");
        add("gui.ae2.ShowingOf", "Zeige %d von %d");

        add("gui.tooltips.ae2.Stash", "Items lagern");
        add("gui.tooltips.ae2.StashDesc", "Items aus dem Fertigungsgitter in Netzwerkspeicher zurücksenden.");
        add("gui.tooltips.ae2.StashToPlayer", "Nimm Items");
        add("gui.tooltips.ae2.StashToPlayerDesc", "Sende Items aus dem Handwerksfeld in das Spieler Inventar.");

        add("gui.tooltips.ae2.InterfaceTerminalDisplayMode", "Anzeigemodus");
        add("gui.tooltips.ae2.ShowAllProviders", "Zeige alle Schablonen-Provider");
        add("gui.tooltips.ae2.ShowVisibleProviders", "Zeige sichtbare Schablonen-Provider");
        add("gui.tooltips.ae2.ShowNonFullProviders", "Zeige sichtbare Schablonen-Provider mit leeren Slots");
        add("gui.ae2.PatternAccessTerminalHint", "Zeige oder verstecke in der Schablonen-Zugriffs-Konsole.");
        add("gui.ae2.AttachedTo", "Angehängt an: %s");
        add("gui.ae2.Unattached", "Unattached");
        add("gui.ae2.AdjacentToDifferentMachines", "An verschiedene Maschinen angrenzend");

        // GUI: autocrafting
        add("gui.ae2.AutoCrafting", "Auto-Herstellen");
        add("gui.ae2.CraftingPlan", "Fertigungsplan - %s");
        add("gui.ae2.PartialPlan", "Unvollständiger Plan (fehlende Zutaten)");
        add("gui.ae2.CraftingStatus", "Fertigungsstatus");
        add("gui.ae2.CraftingCPUs", "Fertigungs-CPUs");
        add("gui.ae2.CPUs", "CPU");
        add("gui.ae2.SelectedCraftingCPU", "Fertigungs-CPU: %s");
        add("gui.ae2.NoCraftingCPUs", "Keine Fertigungs-CPUs verfügbar");
        add("gui.ae2.NoCraftingJobs", "Kein aktiver Fertigungsauftrag");
        add("gui.ae2.Automatic", "Automatisch");

        add("gui.ae2.CalculatingWait", "Berechnung, bitte warten...");
        add("gui.ae2.BytesUsed", "%s Genutzte Bytes");
        add("gui.ae2.ConfirmCraftCpuStatus", "Speicher: %s : Co-Prozessoren: %s");
        add("gui.ae2.ConfirmCraftNoCpu", "Speicher: N/A : Co-Prozessoren: N/A");

        add("gui.ae2.FromStorage", "Verfügbar: %s");
        add("gui.ae2.Missing", "Fehlend: %s");
        add("gui.ae2.ToCraft", "Zu fertigen: %s");
        add("gui.ae2.Crafting", "Fertigung: %s");
        add("gui.ae2.Scheduled", "Geplant: %s");

        add("gui.tooltips.ae2.CpuSelectionMode", "CPU Auto-Auswahlmodus");
        add("gui.tooltips.ae2.CpuSelectionModeAny", "Für Anfragen durch Spieler oder die Automatisierung");
        add("gui.tooltips.ae2.CpuSelectionModePlayersOnly", "Nur für Anfragen durch Spieler");
        add("gui.tooltips.ae2.CpuSelectionModeAutomationOnly", "Nur für Anfragen durch Automatisierung");

        add("gui.tooltips.ae2.CpuStatusStorage", "%s Speicherplatz");
        add("gui.tooltips.ae2.CpuStatusCoProcessor", "%s Co-Prozessor");
        add("gui.tooltips.ae2.CpuStatusCoProcessors", "%s Co-Prozessoren");
        add("gui.tooltips.ae2.CpuStatusCrafting", "Fertigung: %s");
        add("gui.tooltips.ae2.CpuStatusCraftedIn", "%s gefertigt in %s");

        add("gui.ae2.CraftErrorIncompletePlan", "Ein unvollständiger Plan kann nicht bestellt werden.");
        add("gui.ae2.CraftErrorMissingIngredient", "Einige Items konnten nicht aus dem Netzwerk extrahiert werden.");
        add("gui.ae2.CraftErrorCpuBusy", "Die ausgewählte CPU arbeitet bereits an einem anderen Job.");
        add("gui.ae2.CraftErrorCpuOffline", "Die ausgewählte Fertigungs-CPU ist offline.");
        add("gui.ae2.CraftErrorCpuTooSmall", "Die ausgewählte Fertigungs-CPU hat nicht genug Speicher.");
        add("gui.ae2.CraftErrorNoCpuFound", "Es sind keine Fertigungs-CPUs im Netzwerk vorhanden.");
        add("gui.ae2.CraftErrorNoSuitableCpu", "Keine der Fertigungs-CPUs ist für diesen Job geeignet.");
        add("gui.ae2.CraftErrorNoSuitableCpuBusy", "%d beschäftigt");
        add("gui.ae2.CraftErrorNoSuitableCpuOffline", "%d offline");
        add("gui.ae2.CraftErrorNoSuitableCpuTooSmall", "%d zu klein");
        add("gui.ae2.CraftErrorNoSuitableCpuExcluded", "%d ausgeschlossen");
        add("gui.ae2.CraftErrorReplan", "Neu planen");
        add("gui.ae2.CraftErrorRetry", "Wiederholen");

        add("gui.ae2.ToastCraftingJobFinishedTitle", "Automatische Herstellung abgeschlossen");
        add("gui.ae2.ToastCraftingJobFinishedText", "%d %s");

        add("gui.tooltips.ae2.CpuStatusSuspended", "Gesperrt");

        // GUI: patterns
        add("gui.ae2.Patterns", "Schablonen");
        add("gui.ae2.CraftingPattern", "Fertigungsschablone");
        add("gui.ae2.ProcessingPattern", "Fertigungsschablone");
        add("gui.ae2.SmithingTablePattern", "Schmiedetischschablonen");
        add("gui.ae2.StonecuttingPattern", "Steinsägenschablonen");
        add("gui.ae2.Encoded", "Verschlüsselt");
        add("gui.ae2.InvalidPattern", "Ungültige Schablone");

        add("gui.ae2.Crafts", "Fertigt");
        add("gui.ae2.Produces", "Kreiert");
        add("gui.ae2.PatternTooltipSubstitutions", "Ersetzt alternative Elemente");
        add("gui.ae2.PatternTooltipFluidSubstitutions", "Verwendet Flüssigkeiten direkt");

        add("gui.tooltips.ae2.Encode", "Schablone kodieren");
        add("gui.tooltips.ae2.EncodeDescription",
                "Beschreibe die aktuell kodierte Schablone oder eine Leere Schablone mit der eingegebenen Vorlage.");
        add("gui.tooltips.ae2.CycleProcessingOutput", "Outputs durchwechseln");
        add("gui.tooltips.ae2.CycleProcessingOutputTooltip", "Ändern der primären Ausgabe dieser Schablone");

        add("gui.ae2.PatternEncoding.primary_processing_result_tooltip", "Primäres Fertigungsergebnis");
        add("gui.ae2.PatternEncoding.primary_processing_result_hint",
                "Kann über das automatisierte Herstellungssystem angefordert werden.");
        add("gui.ae2.PatternEncoding.secondary_processing_result_tooltip", "Sekundäres Fertigungsergebnis");
        add("gui.ae2.PatternEncoding.secondary_processing_result_hint",
                "Kann nicht direkt über das automatisierte Herstellungssystem angefordert werden, wird aber vor gespeicherten Artikeln in mehrstufigen Rezepten verwendet werden.");

        add("gui.tooltips.ae2.SubstitutionsOn", "Ersetzung aktiviert");
        add("gui.tooltips.ae2.SubstitutionsDescEnabled", "Klicke, um alternative Items im Rezept zu verbieten.");
        add("gui.tooltips.ae2.SubstitutionsOff", "Ersetzung deaktiviert");
        add("gui.tooltips.ae2.SubstitutionsDescDisabled", "Klicke, um alternative Items im Rezept zu erlauben.");
        add("gui.tooltips.ae2.FluidSubstitutions", "Flüssigkeits-Substitutionen");
        add("gui.tooltips.ae2.FluidSubstitutionsDescEnabled",
                "Versuche Flüssigkeiten statt Items zu nutzen. Passende Zutaten sind grün markiert.");
        add("gui.tooltips.ae2.FluidSubstitutionsDescDisabled", "Nutze keine Flüssigkeiten.");

        add("gui.ae2.ReturnInventory", "Return Inventory");

        // GUI: storage cells and upgrades
        add("gui.ae2.MENetworkStorage", "ME-Netzwerkspeicher");
        add("gui.ae2.ExternalStorage", "Externer Speicher (%s)");
        add("gui.ae2.CantStoreItems", "Kann Inhalte nicht speichern!");
        add("gui.ae2.CantFitInsideStorageCell", "Dieses Element passt nicht in andere Speicherzellen");
        add("gui.ae2.IncompatibleWithCell", "Inkompatibel mit Zelle");

        add("gui.ae2.Partitioned", "Partitioniert");
        add("gui.ae2.Included", "Einschließlich");
        add("gui.ae2.Excluded", "Ausschließlich");
        add("gui.ae2.Precise", "Präzise");
        add("gui.ae2.Fuzzy", "Ungenau");

        add("gui.ae2.Unformatted", "Unformatiert");
        add("gui.ae2.SerialNumber", "Seriennummer: %s");
        add("gui.ae2.StoredSize", "Gespeicherte Größe");
        add("gui.ae2.SpatialCapacity", "Kapazität: %dx%dx%d");

        add("gui.ae2.StorageCellTooltipUpgrades", "Verbesserungen:");
        add("gui.ae2.CompatibleUpgrades", "Kompatible Upgrades:");
        add("gui.ae2.CompatibleUpgrade", "%s (%s)");
        add("gui.tooltips.ae2.SupportedBy", "Unterstützt von:");

        // GUI: network, energy, wireless and spatial IO
        add("gui.ae2.NetworkDetails", "Netzwerkdetails");
        add("gui.ae2.ChannelEnergyDrain", "Passiver Kanal Energieverbrauch: %s");
        add("gui.ae2.EnergyDrain", "Passivverbrauch: %s");
        add("gui.ae2.EnergyGenerationCapacity", "Erzeugungskapazität: %s");
        add("gui.ae2.PowerInputRate", "Energiespeisung: %s");
        add("gui.ae2.PowerUsageRate", "Energienutzung: %s");
        add("gui.ae2.StoredEnergy", "Gespeicherte Energie");
        add("gui.ae2.Installed", "Installiert: %s");
        add("gui.ae2.NoChannel", "Fehlender Kanal");
        add("gui.ae2.OutOfPower", "Nicht in Kraft");

        add("gui.ae2.Linked", "Verbunden");
        add("gui.ae2.Unlinked", "Nicht verbunden");
        add("gui.ae2.WirelessRange", "Reichweite: %s m");
        add("gui.tooltips.ae2.LinkWirelessTerminal", "Verbinde hier die \"Drahtlose Konsole\"");
        add("gui.tooltips.ae2.PlaceWirelessBooster", "Erhöhe die Reichweite mit Drahtlos Verstärkern");
        add("gui.ae2.InvalidSingularity", "Ungültige Singularität");

        add("gui.ae2.StoredPower", "Gespeicherte Energie: %s");
        add("gui.ae2.MaxPower", "Max Energie: %s");
        add("gui.ae2.RequiredPower", "Benötigte Energie: %s");
        add("gui.ae2.Efficiency", "Effizienz: %s%%");
        add("gui.ae2.SCSSize", "RSS Größe: %sx%sx%sx");
        add("gui.ae2.SCSInvalid", "RSS-Ungültig");

        add("gui.ae2.SpatialAnchorStatistics", "Netzwerk Statistiken");
        add("gui.ae2.SpatialAnchorUsedPower", "Energienutzung: %s");
        add("gui.ae2.SpatialAnchorLoadedChunks", "Geladene Chunks: %s");
        add("gui.ae2.SpatialAnchorAll", "Umfasst: %d Chunks in %d Welten");
        add("gui.ae2.SpatialAnchorAllLoaded", "Lädt: %d Chunks in %d Welten");

        // Item tooltips and recipe hints
        add("gui.ae2.MysteriousQuote", "\"Durch andere werden wir uns selbst finden.\"");
        add("gui.ae2.NotSoMysteriousQuote", "\"So weit, egal wie nahe.\"");
        add("gui.tooltips.ae2.DoesntDespawn", "Dieses Item wird nicht verschwinden.");

        add("gui.ae2.CanBeEnchanted", "Kann verzaubert werden");
        add("gui.ae2.IncreasedEnergyUseFromEnchants", "Verzauberungen erhöhen den Energieverbrauch");
        add("gui.ae2.IntrinsicEnchant", "Hat immer mindestens %s");
        add("gui.ae2.TankBucketCapacity", "Fasst bis zu %d Eimer");
        add("gui.ae2.TankAmount", "Inhalt: %d");
        add("gui.ae2.TankCapacity", "Kapazität: %d");

        add("gui.ae2.Facade", "Fassade (%s)");
        add("gui.ae2.FacadeCrafting", "Fassadenfertigung");
        add("gui.ae2.PutAFluixBlock", "Setze hier einen Fluixblock");
        add("gui.ae2.PutAQuartzTool", "Platziere hier ein(e) Quarzwaffe, oder -werkzeug");

        add("gui.ae2.P2PAttunementEnergy", "Tragbare Energiespeicher (z.B. Batterien)");
        add("gui.ae2.P2PAttunementFluid", "Tragbare Flüssigkeitsspeicher (z.B. Tanks, Eimer)");
        add("gui.ae2.OCTunnel", "OpenComputers");
        add("gui.ae2.PressureTunnel", "Druck");

        add("gui.ae2.InWorldCrafting", "AE2 In-Welt-Fertigung");
        add("gui.ae2.CertusQuartzObtain",
                "Certus Quarz wird von den verschiedenen Budding Certusquarzblöcken gezüchtet, die in Meteoren oder aus regulären Certusquarzblöcken hergestellt werden.");
        add("gui.ae2.inWorldCraftingPresses",
                "Prozessor-Drucke können durch Abbauen eines mysteriösen Würfels erhalten werden. Mysteriöse Würfel sind in der Mitte von Meteoriten, welche in der Welt verteilt sind, zu finden. Sie können leichter mit einem Meteoriten Kompass gefunden werden.");
        add("gui.ae2.inWorldSingularity",
                "Wirf zum Erschaffen 1 Singularität und 1 Enderstaub zusammen und erzeuge in Reichweite der Items eine Explosion.");
        add("gui.ae2.TransformTypeExplode", "Explodieren");
        add("gui.ae2.TransformTypeThrowInFluid", "Werfen Sie %s");

        add("gui.ae2.OfSecondOutput", "%1$d%% Chance für Nebenprodukt.");
        add("gui.ae2.NoSecondOutput", "Kein Nebenprodukt");
        add("gui.ae2.MultipleOutputs", "%1$d%% zweiter, %2$d%% dritter Output.");

        // Chat and action bar messages
        add("chat.ae2.LoadedSettings", "Geräteeinstellungen von Speicherkarte geladen.");
        add("chat.ae2.SavedSettings", "Geräteeinstellungen auf Speicherkarte kopiert.");
        add("chat.ae2.ResetSettings", "Neue Gerätekonfiguration erstellt und auf Speicherkarte kopiert.");
        add("chat.ae2.SettingCleared", "Speicherkarte geleert.");
        add("chat.ae2.InvalidMachine", "Die Konfiguration konnte nicht von einem inkompatiblen Gerät geladen werden.");
        add("chat.ae2.InvalidMachinePartiallyRestored", "Teilweise geladene Konfiguration: %s.");
        add("chat.ae2.MissingUpgrades", "Nicht genug %s, um Upgrades wiederherzustellen (Fehlende %s).");
        add("chat.ae2.MissingBlankPatterns",
                "Nicht genug leere Schablonen, um Schablonen wiederherzustellen (%s fehlen).");
        add("gui.ae2.RestoredGenericSettingConfigInv", "config inventory");
        add("gui.ae2.RestoredGenericSettingPriority", "Priorität");
        add("gui.ae2.RestoredGenericSettingSettings", "Einstellungen");
        add("gui.ae2.RestoredGenericSettingUpgrades", "Upgrades");

        add("exported_setting.ae2.exported_config_inv", "Filtern");
        add("exported_setting.ae2.exported_custom_name", "Eigener Name");
        add("exported_setting.ae2.exported_level_emitter_value", "Level Emitter Wert");
        add("exported_setting.ae2.exported_p2p_frequency", "P2P-Frequenz");
        add("exported_setting.ae2.exported_p2p_type", "P2P Type");
        add("exported_setting.ae2.exported_patterns", "Schablonen");
        add("exported_setting.ae2.exported_priority", "Priorität");
        add("exported_setting.ae2.exported_push_direction", "Push-Richtung");
        add("exported_setting.ae2.exported_settings", "Einstellungen");
        add("exported_setting.ae2.exported_upgrades", "Upgrades");

        add("chat.ae2.MaxUpgradesInstalled", "Die Aufrüstungskapazität dieser Maschine wurde erreicht.");
        add("chat.ae2.MaxUpgradesOfTypeInstalled",
                "Es können keine weiteren Verbesserungskarten dieser Art installiert werden.");
        add("chat.ae2.UnsupportedUpgrade", "Dieses Upgrade wird von dieser Maschine nicht unterstützt.");
        add("chat.ae2.OnlyEmptyCellsCanBeDisassembled", "Nur leere Speicherzellen können zerlegt werden.");
        add("chat.ae2.ChestCannotReadStorageCell", "ME-Truhe kann die Speicherzelle nicht einlesen.");
        add("chat.ae2.CraftingCpuBusy", "Diese fertige CPU ist beschäftigt!");
        add("chat.ae2.AmmoDepleted", "Munition verbraucht.");
        add("chat.ae2.isNowLocked", "Monitor ist nun gesperrt.");
        add("chat.ae2.isNowUnlocked", "Monitor ist nun entsperrt.");
        add("chat.ae2.FacadePropertySelected", "Fahren Sie jetzt durch die Eigenschaft '%s'.");
        add("chat.ae2.FacadePropertyWrapped",
                "Umwickelt auf den ersten Wert von '%s'. Sie können die Eigenschaften ändern, indem Sie die Fassade anklicken.");

        add("chat.ae2.DeviceNotLinked", "Gerät ist nicht verbunden.");
        add("chat.ae2.LinkedNetworkNotFound", "Verknüpftes Netzwerk kann nicht gefunden werden");
        add("chat.ae2.OutOfRange", "Drahtloser Zugangspunkt außer Reichweite.");
        add("chat.ae2.DeviceNotPowered", "Gerät hat zu wenig Energie");
        add("chat.ae2.MachineNotPowered", "Maschine bekommt keine Energie.");
        add("chat.ae2.CommunicationError", "Fehler beim Kommunizieren mit dem Netzwerk.");
        add("chat.ae2.UnknownHotkey", "Unbekanntes Tastenkürzel: ");
        add("ae2.permission_denied", "Du hast nicht die notwendige Zugriffsberechtigung.");

        add("chat.ae2.NoSpatialIOLevel", "Dem Raum-I/O fehlt: %s");
        add("chat.ae2.NoSpatialIOPlots", "Es gibt keine Raum- I/O Areale.");
        add("chat.ae2.NotInSpatialStorageLevel", "Muss innerhalb des Raumspeicher-Areals sein");
        add("chat.ae2.NotStorageCell", "Speicherzellenelemente implementieren die Speicherzellenschnittstelle nicht!");
        add("chat.ae2.Plot", "Areal");
        add("chat.ae2.PlotID", "Areal ID");
        add("chat.ae2.PlotNotFound", "Areal nicht gefunden: %s");
        add("chat.ae2.PlotNotFoundForCurrentPosition",
                "Es konnte kein Areal für die aktuelle Position gefunden werden.");
        add("chat.ae2.ClickToShowDetails", "Klicke, um Details anzuzeigen");
        add("chat.ae2.ClickToTeleport", "Klicke hier, um dich in das Areal zu teleportieren");
        add("chat.ae2.Origin", "Ursprung");
        add("chat.ae2.Size", "Größe");
        add("chat.ae2.Owner", "Besitzer");
        add("chat.ae2.PlayerConnected", "%s [Verbunden]");
        add("chat.ae2.PlayerDisconnected", "%s [Getrennt]");
        add("chat.ae2.MinecraftProfile", "Minecraft-Profil (%s)");
        add("chat.ae2.UnknownAE2Player", "Unbekannter AE2 Spieler (%s)");
        add("chat.ae2.Unknown", "Unbekannt");
        add("chat.ae2.RegionFile", "Regionsdatei");
        add("chat.ae2.LastTransition", "Letzter Übergang:");
        add("chat.ae2.LastTransitionUnknown", "Letzter Übergang unbekannt");
        add("chat.ae2.NoLastTransition", "Dieses Areal hat keinen bekannten Übergang.");
        add("chat.ae2.Source", "Quelle");
        add("chat.ae2.SourceLink", "%s - %s bis %s");
        add("chat.ae2.When", "Wann");

        add("chat.ae2.ChannelModeCurrent", "Aktueller Kanalmodus: %s");
        add("chat.ae2.ChannelModeSet", "Kanalmodus auf %s gesetzt. Aktualisiert %s Raster.");
        add("chat.ae2.CompassTestSection", "Abschnitt [y=%s-%s] %s: %s");
        add("chat.ae2.TestWorldNotInCreativeMode", "Befehl kann nur im Kreativmodus verwendet werden.");
        add("chat.ae2.TestWorldNotInSuperflat", "Eine Testwelt kann nur in einer Flachlandwelt aufgebaut werden!");
        add("chat.ae2.TestWorldSetupComplete", "Test-Welt-Setup abgeschlossen in %s");
        add("chat.ae2.TestWorldSetupFailed", "Test-Welt-Setup fehlgeschlagen: %s");
        add("chat.ae2.SpecialThanks", "Besonderen Dank an: %s");

        // Commands
        add("commands.ae2.usage",
                "Befehle verfügbar in Applied Energistics 2 - Verwende '/ae2 list' für eine Liste und '/ae2 help _____' für Hilfe zu einem Befehl.");
        add("commands.ae2.permissions",
                "Du hast nicht die erforderlichen Berechtigungen, um diesen Befehl auszuführen.");
        add("commands.ae2.ChunkLoggerOn", "Chunk Logging ist aktiviert");
        add("commands.ae2.ChunkLoggerOff", "Chunk Logging ist deaktiviert");

        // Jade (block information)
        add("waila.ae2.DeviceOnline", "Gerät Online");
        add("waila.ae2.DeviceOffline", "Gerät Offline");
        add("waila.ae2.DeviceMissingChannel", "Gerät ohne Kanal");
        add("waila.ae2.NetworkBooting", "Netzwerk fährt hoch");
        add("waila.ae2.Channels", "%1$d Kanäle");
        add("waila.ae2.ChannelsOf", "%1$d von %2$d Kanälen");
        add("waila.ae2.ErrorControllerConflict", "Fehler: ME-Controller Konflikt");
        add("waila.ae2.ErrorNestedP2PTunnel", "Fehler: Verschachtelter P2P-Tunnel");
        add("waila.ae2.ErrorTooManyChannels", "Fehler: Zu viele Kanäle");

        add("waila.ae2.P2PUnlinked", "Nicht verbunden");
        add("waila.ae2.P2PInputOneOutput", "Verknüpft (Eingangsseite)");
        add("waila.ae2.P2PInputManyOutputs", "Verknüpft (Eingangsseite) - %d Ausgänge");
        add("waila.ae2.P2POutput", "Verknüpft (Ausgangsseite)");
        add("waila.ae2.P2PFrequency", "Frequenz: %s");
        add("waila.ae2.P2PMECarriedChannels", "Übertragene Kanäle: %d");

        add("waila.ae2.CraftingLockedByRedstoneSignal", "Gesperrt durch Redstone-Signal");
        add("waila.ae2.CraftingLockedByLackOfRedstoneSignal", "Gesperrt durch fehlendes Redstone-Signal");
        add("waila.ae2.CraftingLockedUntilPulse", "Warte auf Redstone-Puls zum Entsperren");
        add("waila.ae2.CraftingLockedUntilResult", "Warte auf %s (%d) zum Entsperren");

        add("waila.ae2.Charged", "Zu %d%% geladen");
        add("waila.ae2.Stored", "Gespeichert: %s / %s");
        add("waila.ae2.Contains", "Enthält");
        add("waila.ae2.Crafting", "Fertigung");
        add("waila.ae2.Showing", "Zeigt");
        add("waila.ae2.Locked", "Gesperrt");
        add("waila.ae2.Unlocked", "Entsperrt");
        add("waila.ae2.Suppressed", "Unterdrückt");
        add("waila.ae2.EnchantedWith", "Verzaubert mit:");

        add("config.jade.plugin_ae2.charger", "AE2 Ladegerät");
        add("config.jade.plugin_ae2.crafting_monitor", "AE2 Fertigungsmonitor");
        add("config.jade.plugin_ae2.debug", "AE2 Debug Informationen");
        add("config.jade.plugin_ae2.grid_node_state", "AE2 Netzwerkstatus");
        add("config.jade.plugin_ae2.part_icon", "AE2 Bauteil Symbol");
        add("config.jade.plugin_ae2.part_mod_name", "AE2 Mod Name");
        add("config.jade.plugin_ae2.part_name", "AE2 Bauteil Name");
        add("config.jade.plugin_ae2.part_tooltip", "AE2 Bauteil Kurzinfo");
        add("config.jade.plugin_ae2.pattern_provider", "ME Schablonen-Provider");
        add("config.jade.plugin_ae2.power_storage", "AE2 Netzwerkstatus");

        // The One Probe (block information)
        add("theoneprobe.ae2.device_online", "Gerät Online");
        add("theoneprobe.ae2.device_offline", "Gerät Offline");
        add("theoneprobe.ae2.device_missing_channel", "Gerät ohne Kanal");
        add("theoneprobe.ae2.channels", "%1$d Kanäle");
        add("theoneprobe.ae2.channels_of", "%1$d von %2$d Kanälen");
        add("theoneprobe.ae2.nested_p2p_tunnel", "Fehler: Verschachtelter P2P-Tunnel");

        add("theoneprobe.ae2.p2p_unlinked", "Nicht verbunden");
        add("theoneprobe.ae2.p2p_input_one_output", "Verknüpft (Eingangsseite)");
        add("theoneprobe.ae2.p2p_input_many_outputs", "Verknüpft (Eingangsseite) - %d Ausgänge");
        add("theoneprobe.ae2.p2p_output", "Verknüpft (Ausgangsseite)");
        add("theoneprobe.ae2.p2p_frequency", "Frequenz: %1$s");

        add("theoneprobe.ae2.stored_energy", "%1$d / %2$d");
        add("theoneprobe.ae2.contains", "Enthält");
        add("theoneprobe.ae2.crafting", "Fertigung: %1$s");
        add("theoneprobe.ae2.showing", "Zeigt");
        add("theoneprobe.ae2.locked", "Gesperrt");
        add("theoneprobe.ae2.unlocked", "Entsperrt");

        // JEI, REI and EMI (recipe viewers)
        add("ae2.emi_integration.category_charger", "Ladegerät");
        add("ae2.emi_integration.category_condenser", "Kondensator");
        add("ae2.emi_integration.category_entropy_manipulator", "Entropiemanipulator");
        add("ae2.emi_integration.category_inscriber", "Gravurdrucker");

        add("ae2.rei_jei_integration.transform_category", "In-Welt-Umwandlung");
        add("ae2.rei_jei_integration.submerge_in", "Untertauchen in");
        add("ae2.rei_jei_integration.explosion", "Explosion");
        add("ae2.rei_jei_integration.consumed", "Verbraucht");
        add("ae2.rei_jei_integration.flowing_fluid_name", "%s (fließend)");
        add("ae2.rei_jei_integration.right_click", "Rechtsklick");
        add("ae2.rei_jei_integration.shift_right_click", "Umschalt+Rechtsklick");

        add("ae2.rei_jei_integration.charger_required_power", "%d Umdrehungen oder %d AE");
        add("ae2.rei_jei_integration.crank_description",
                "Befestige die Kurbel an einem Ladegerät, um es manuell mit Strom zu versorgen.");
        add("ae2.rei_jei_integration.entropy_manipulator_heat", "Erhitzen (%d AE)");
        add("ae2.rei_jei_integration.entropy_manipulator_cool", "Kühlen (%d AE)");

        add("ae2.rei_jei_integration.p2p_tunnel_attunement", "P2P Tunnel Verbindungen");
        add("ae2.rei_jei_integration.p2p_api_attunement", "Verbindet sich mit:");
        add("ae2.rei_jei_integration.p2p_tag_attunement", "Lässt sich mit allen gezeigten Items einstellen");

        add("ae2.rei_jei_integration.certus_quartz_growth", "Certusquarz Wachstum");
        add("ae2.rei_jei_integration.quartz_buds_grow_on_budding_quartz",
                "Quarzknospen wachsen auf Quarzknospenblöcken.");
        add("ae2.rei_jei_integration.buds_drop_dust_when_not_fully_grown",
                "Quarzknospen zerfallen zu Staub, wenn sie nicht vollständig gewachsen sind.");
        add("ae2.rei_jei_integration.fully_grown_buds_drop_crystals", "Ein ausgewachsener Quarzbud droppt Kristalle.");
        add("ae2.rei_jei_integration.fortune_applies", "Mehr mit Glück-Verzauberung");
        add("ae2.rei_jei_integration.imperfect_budding_quartz_decays",
                "Unvolkommene Quarzknospenblöcke haben eine Chance zu verfallen, wenn die Knospen wachsen.");
        add("ae2.rei_jei_integration.decay_chance", "%d%% Chance");
        add("ae2.rei_jei_integration.budding_quartz_decays_when_broken",
                "Quarzknospenblöcke werden zu Quarzblöcken, wenn sie zerstört werden.");
        add("ae2.rei_jei_integration.silk_touch_prevents_decay_for_imperfect",
                "Behutsamkeit verhindert den Verfall von unvollkommenen Quarzknospenblöcken.");
        add("ae2.rei_jei_integration.spatial_io_never_causes_any_decay", "Raum-I/O verursacht keinen Verfall.");
        add("ae2.rei_jei_integration.budding_quartz_creation_and_worldgen",
                "Quarzknospenblöcke können in Meteoriten gefunden werden, oder mit aufgeladenen Quarzkristallen im Wasser hergestellt werden.");
        add("ae2.rei_jei_integration.flawless_budding_quartz_description",
                "Makellose Quarzknospenblöcke verfallen nicht, wenn Quarzknospen wachsen. Sie sind nur in Meteoriten zu finden.");
        add("ae2.rei_jei_integration.crystal_growth_accelerators_effect",
                "Kristallwachstumsbeschleuniger beschleunigen das Wachstum des angrenzenden Quarzes.");

        add("ae2.rei_jei_integration.encode_pattern", "Schablone kodieren");
        add("ae2.rei_jei_integration.move_items", "Bewege Items");
        add("ae2.rei_jei_integration.has_encoded_ingredients", "Hervorgehobene Elemente sind bereits herstellbar");
        add("ae2.rei_jei_integration.missing_items", "Fehlende Items werden übersprungen");
        add("ae2.rei_jei_integration.will_craft", "Wird nicht verfügbare Gegenstände herstellen");
        add("ae2.rei_jei_integration.ctrl_click_to_craft",
                "STRG + Mausklick um nicht verfügbare Gegenstände herzustellen");
        add("ae2.rei_jei_integration.requires_processing_mode", "Erfordert Bearbeitungsmodus");
        add("ae2.rei_jei_integration.recipe_too_large", "Rezept größer als 3x3");
        add("ae2.rei_jei_integration.incompatible_recipe", "Inkompatibles Rezept");
        add("ae2.rei_jei_integration.missing_id", "Rezept kann nicht identifiziert werden");
        add("ae2.rei_jei_integration.no_items", "Keine kompatiblen Objekte gefunden");
        add("ae2.rei_jei_integration.no_output", "Rezept hat keinen Ausgang");

        // Advancements
        add("achievement.ae2.Root", "Applied Energistics");
        add("achievement.ae2.Root.desc",
                "Wenn eine Truhe einfach nicht reicht. Hole Kupfer, um dein AE2 Abenteuer zu starten.");
        add("achievement.ae2.Compass", "Meteoritenjäger");
        add("achievement.ae2.Compass.desc", "Fertige einen Meteoritenkompass");
        add("achievement.ae2.Presses", "Unbekannte Technologie");
        add("achievement.ae2.Presses.desc", "Finde alle Prozessorenpressen");
        add("achievement.ae2.Charger", "Zeit zum Aufladen!");
        add("achievement.ae2.Charger.desc", "Fertige ein Ladegerät");
        add("achievement.ae2.ChargedQuartz", "Schockierend");
        add("achievement.ae2.ChargedQuartz.desc", "Finde geladenen Certusquartz");
        add("achievement.ae2.Fluix", "Unnatürlich");
        add("achievement.ae2.Fluix.desc", "Stelle Fluixkristalle her");
        add("achievement.ae2.CrystalGrowthAccelerator", "Beschleuniger ist eine Untertreibung");
        add("achievement.ae2.CrystalGrowthAccelerator.desc", "Fertige einen Kristallwachstumsbeschleuniger");

        add("achievement.ae2.GlassCable", "Fluix-Energie-Verbingung");
        add("achievement.ae2.GlassCable.desc", "Fertige ME-Glaskabel");
        add("achievement.ae2.Facade", "Netzwerkästhetik");
        add("achievement.ae2.Facade.desc", "Fertige eine Kabelfassade");
        add("achievement.ae2.Controller", "Netzwerkzentrale");
        add("achievement.ae2.Controller.desc", "Fertige einen ME-Controller");
        add("achievement.ae2.Networking1", "Netzwerklehrling");
        add("achievement.ae2.Networking1.desc", "Erreiche 8 Kanäle mit Geräten in einem Netzwerk");
        add("achievement.ae2.Networking2", "Netzwerkingeneur");
        add("achievement.ae2.Networking2.desc", "Erreiche 128 Kanäle mit Geräten in einem Netzwerk");
        add("achievement.ae2.Networking3", "Netzwerkadministrator");
        add("achievement.ae2.Networking3.desc", "Erreiche 2048 Kanäle mit Geräten in einem Netzwerk");
        add("achievement.ae2.NetworkTool", "Netzwerkdiagnose");
        add("achievement.ae2.NetworkTool.desc", "Fertige eine Netzwerksonde");
        add("achievement.ae2.P2P", "Punkt-zu-Punkt-Verbindung");
        add("achievement.ae2.P2P.desc", "Fertige einen P2P-Tunnel");
        add("achievement.ae2.QNB", "Quantentunnel");
        add("achievement.ae2.QNB.desc", "Fertige einen Quantenlink");
        add("achievement.ae2.Recursive", "Rekursives Netzwerken");
        add("achievement.ae2.Recursive.desc", "Platziere eine ME-Schnittstelle auf einen Speicherbus");

        add("achievement.ae2.StorageCell", "Besser als Truhen");
        add("achievement.ae2.StorageCell.desc", "Fertige eine Speicherzelle");
        add("achievement.ae2.PortableCell", "Speichernomade");
        add("achievement.ae2.PortableCell.desc", "Fertige eine Tragbare Zelle");
        add("achievement.ae2.StorageBus", "Uneingeschränktes Potential");
        add("achievement.ae2.StorageBus.desc", "Fertige einen Speicherbus");
        add("achievement.ae2.IOPort", "Fertigungszellenshuffle");
        add("achievement.ae2.IOPort.desc", "Fertige einen ME-IO-Port");
        add("achievement.ae2.SpatialIO", "Raumkoordinaten");
        add("achievement.ae2.SpatialIO.desc", "Fertige einen IO-Raumport");
        add("achievement.ae2.SpatialIOExplorer", "Dein persönlicher Star Track");
        add("achievement.ae2.SpatialIOExplorer.desc", "Werde in einer Raumspeicherzelle gespeichert");

        add("achievement.ae2.CraftingTerminal", "Eine (viel) größere Bank");
        add("achievement.ae2.CraftingTerminal.desc", "Fertige eine Fertigungskonsole");
        add("achievement.ae2.PatternTerminal", "Handwerksmeister");
        add("achievement.ae2.PatternTerminal.desc", "Fertige eine Schablonenkonsole");
        add("achievement.ae2.CraftingCPU", "NextGen-Fertigung");
        add("achievement.ae2.CraftingCPU.desc", "Fertige eine Fertigungs-CPU");

        // Key bindings
        add("key.ae2.category", "Applied Energistics 2");
        add("key.ae2.guide", "Anleitung für Gegenstände öffnen");
        add("key.ae2.wireless_terminal", "Öffne Drahtlose Konsole");
        add("key.ae2.portable_item_cell", "Öffne Tragbare-ME-Speicherzelle");
        add("key.ae2.portable_fluid_cell", "Öffne Tragbare-ME-Flüssigkeitsspeicherzelle");
        add("key.ae2.part_placement_opposite", "Teile auf der gegenüberliegenden Seite platzieren");
        add("key.ae2.mouse_wheel_item_modifier", "Modifikator für Mausrad-Elemente");
        add("key.toggle_focus.desc", "Suchfeldfokus umschalten");

        // Entities, dimension, deaths and statistics
        add("entity.ae2.tiny_tnt_primed", "Kleines gezündetes TNT");
        add("entity.minecraft.villager.ae2.fluix_researcher", "Fluix Forscher");

        add("biome.ae2.spatial_storage", "Raumspeicher");
        add("dimension.ae2.spatial_storage", "Raumspeicher");

        add("death.attack.matter_cannon", "%1$s wurde von %2$s erschossen");
        add("death.attack.matter_cannon.item", "%1$s wurde von %2$s mit %3$s geschossen");

        add("stat.ae2.items_inserted", "Items zu ME Speicher hinzugefügt");
        add("stat.ae2.items_extracted", "Items aus ME Speicher entfernt");
    }
}
