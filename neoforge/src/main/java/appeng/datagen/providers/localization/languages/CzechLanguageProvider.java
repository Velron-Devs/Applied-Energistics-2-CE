package appeng.datagen.providers.localization.languages;

import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.datagen.providers.localization.AE2LanguageOrder;
import appeng.datagen.providers.localization.OrderedLanguageProvider;

public class CzechLanguageProvider extends OrderedLanguageProvider {
    public CzechLanguageProvider(PackOutput output) {
        super(output, AppEng.MOD_ID, "cs_cz", AE2LanguageOrder.ORDER);
    }

    @Override
    protected void addTranslations() {
        // Creative tabs
        add("gui.ae2.CreativeTab", "Použitá energie 2");
        add("gui.ae2.CreativeTabFacades", "Applied Energistics 2 - Fasády");

        // Materials
        add("item.ae2.certus_quartz_crystal", "Krystal nakloněného křemene");
        add("item.ae2.charged_certus_quartz_crystal", "Nabitý krystal nakloněného křemene");
        add("item.ae2.certus_quartz_dust", "Prach nakloněného křemene");

        add("item.ae2.fluix_crystal", "Fluixový krystal");
        add("item.ae2.fluix_dust", "Fluixový prach");
        add("item.ae2.fluix_pearl", "Fluixová perla");

        add("item.ae2.silicon", "Křemík");
        add("item.ae2.sky_dust", "Prach nebeského kamene");
        add("item.ae2.ender_dust", "Prach z Endu");

        add("item.ae2.matter_ball", "Hmotný míč");
        add("item.ae2.singularity", "Singularita");
        add("item.ae2.quantum_entangled_singularity", "Kvantová zapletená singularita");

        add("item.ae2.formation_core", "Formační jádro");
        add("item.ae2.annihilation_core", "Jádro zkázy");
        add("item.ae2.wireless_receiver", "Bezdrátový přijímač");
        add("item.ae2.wireless_booster", "Bezdrátový posilovač");

        // Inscriber presses, printed circuits and processors
        add("item.ae2.silicon_press", "Výtisk křemíkového zapisovače");
        add("item.ae2.logic_processor_press", "Výtisk logického zapisovače");
        add("item.ae2.calculation_processor_press", "Výtisk kalkulačního zapisovače");
        add("item.ae2.engineering_processor_press", "Výtisk inženýrského zapisovače");
        add("item.ae2.name_press", "Výtisk jmenového zapisovače");

        add("item.ae2.printed_silicon", "Vytisknutý křemík");
        add("item.ae2.printed_logic_processor", "Vytisknutý logický obvod");
        add("item.ae2.printed_calculation_processor", "Vytisknutý kalkulační obvod");
        add("item.ae2.printed_engineering_processor", "Vytisknutý inženýrský obvod");

        add("item.ae2.logic_processor", "Logický procesor");
        add("item.ae2.calculation_processor", "Výpočetní procesor");
        add("item.ae2.engineering_processor", "Inženýrský procesor");

        // Cables
        add("item.ae2.quartz_fiber", "Křemenné vlákno");
        add("item.ae2.cable_anchor", "Kabelová kotva");
        add("item.ae2.facade", "Kabelová fasáda");
        add("block.ae2.cable_bus", "AE2 kabel a/nebo sběrnice");

        add("item.ae2.fluix_glass_cable", "Fluix ME skleněný kabel");
        add("item.ae2.black_glass_cable", "Černá ME skleněný kabel");
        add("item.ae2.blue_glass_cable", "Modrá ME skleněný kabel");
        add("item.ae2.brown_glass_cable", "Hnědá ME skleněný kabel");
        add("item.ae2.cyan_glass_cable", "Azurová ME skleněný kabel");
        add("item.ae2.gray_glass_cable", "Šedá ME skleněný kabel");
        add("item.ae2.green_glass_cable", "Zelená ME skleněný kabel");
        add("item.ae2.light_blue_glass_cable", "Světle modrá ME skleněný kabel");
        add("item.ae2.light_gray_glass_cable", "Světle šedá ME skleněný kabel");
        add("item.ae2.lime_glass_cable", "Světle zelená ME skleněný kabel");
        add("item.ae2.magenta_glass_cable", "Purpurová ME skleněný kabel");
        add("item.ae2.orange_glass_cable", "Oranžová ME skleněný kabel");
        add("item.ae2.pink_glass_cable", "Růžová ME skleněný kabel");
        add("item.ae2.purple_glass_cable", "Fialová ME skleněný kabel");
        add("item.ae2.red_glass_cable", "Červená ME skleněný kabel");
        add("item.ae2.white_glass_cable", "Bílá ME skleněný kabel");
        add("item.ae2.yellow_glass_cable", "Žlutá ME skleněný kabel");

        add("item.ae2.fluix_covered_cable", "Fluix ME krytý kabel");
        add("item.ae2.black_covered_cable", "Černá ME krytý kabel");
        add("item.ae2.blue_covered_cable", "Modrá ME krytý kabel");
        add("item.ae2.brown_covered_cable", "Hnědá ME krytý kabel");
        add("item.ae2.cyan_covered_cable", "Azurová ME krytý kabel");
        add("item.ae2.gray_covered_cable", "Šedá ME krytý kabel");
        add("item.ae2.green_covered_cable", "Zelená ME krytý kabel");
        add("item.ae2.light_blue_covered_cable", "Světle modrá ME krytý kabel");
        add("item.ae2.light_gray_covered_cable", "Světle šedá ME krytý kabel");
        add("item.ae2.lime_covered_cable", "Světle zelená ME krytý kabel");
        add("item.ae2.magenta_covered_cable", "Purpurová ME krytý kabel");
        add("item.ae2.orange_covered_cable", "Oranžová ME krytý kabel");
        add("item.ae2.pink_covered_cable", "Růžová ME krytý kabel");
        add("item.ae2.purple_covered_cable", "Fialová ME krytý kabel");
        add("item.ae2.red_covered_cable", "Červená ME krytý kabel");
        add("item.ae2.white_covered_cable", "Bílá ME krytý kabel");
        add("item.ae2.yellow_covered_cable", "Žlutá ME krytý kabel");

        add("item.ae2.fluix_smart_cable", "Fluix ME chytrý kabel");
        add("item.ae2.black_smart_cable", "Černá ME chytrý kabel");
        add("item.ae2.blue_smart_cable", "Modrá ME chytrý kabel");
        add("item.ae2.brown_smart_cable", "Hnědá ME chytrý kabel");
        add("item.ae2.cyan_smart_cable", "Azurová ME chytrý kabel");
        add("item.ae2.gray_smart_cable", "Šedá ME chytrý kabel");
        add("item.ae2.green_smart_cable", "Zelená ME chytrý kabel");
        add("item.ae2.light_blue_smart_cable", "Světle modrá ME chytrý kabel");
        add("item.ae2.light_gray_smart_cable", "Světle šedá ME chytrý kabel");
        add("item.ae2.lime_smart_cable", "Světle zelená ME chytrý kabel");
        add("item.ae2.magenta_smart_cable", "Purpurová ME chytrý kabel");
        add("item.ae2.orange_smart_cable", "Oranžová ME chytrý kabel");
        add("item.ae2.pink_smart_cable", "Růžová ME chytrý kabel");
        add("item.ae2.purple_smart_cable", "Fialová ME chytrý kabel");
        add("item.ae2.red_smart_cable", "Červená ME chytrý kabel");
        add("item.ae2.white_smart_cable", "Bílá ME chytrý kabel");
        add("item.ae2.yellow_smart_cable", "Žlutá ME chytrý kabel");

        add("item.ae2.fluix_covered_dense_cable", "Fluix ME Dense pokrytý kabel");
        add("item.ae2.black_covered_dense_cable", "Černý ME Tense pokrytý kabel");
        add("item.ae2.blue_covered_dense_cable", "Modrý ME Dense pokrytý kabel");
        add("item.ae2.brown_covered_dense_cable", "Hnědý ME hustý krycí kabel");
        add("item.ae2.cyan_covered_dense_cable", "Azurový ME Dense pokrytý kabel");
        add("item.ae2.gray_covered_dense_cable", "Šedý ME hustý krycí kabel");
        add("item.ae2.green_covered_dense_cable", "Zelený ME Dense pokrytý kabel");
        add("item.ae2.light_blue_covered_dense_cable", "Světle modrý ME hustý krycí kabel");
        add("item.ae2.light_gray_covered_dense_cable", "Světle šedý ME hustě pokrytý kabel");
        add("item.ae2.lime_covered_dense_cable", "Lime ME Dense pokrytý kabel");
        add("item.ae2.magenta_covered_dense_cable", "Purpurová ME kapesní kapsa");
        add("item.ae2.orange_covered_dense_cable", "Oranžový ME Dense pokrytý kabel");
        add("item.ae2.pink_covered_dense_cable", "Růžový ME pokrytý kabel");
        add("item.ae2.purple_covered_dense_cable", "Fialový ME zakrytý kabel");
        add("item.ae2.red_covered_dense_cable", "Červená ME pokrytá kapsa");
        add("item.ae2.white_covered_dense_cable", "Bílý ME hustý krycí kabel");
        add("item.ae2.yellow_covered_dense_cable", "Žlutý ME hustý krycí kabel");

        add("item.ae2.fluix_smart_dense_cable", "Fluix ME silný kabel");
        add("item.ae2.black_smart_dense_cable", "Černá ME silný kabel");
        add("item.ae2.blue_smart_dense_cable", "Modrá ME silný kabel");
        add("item.ae2.brown_smart_dense_cable", "Hnědá ME silný kabel");
        add("item.ae2.cyan_smart_dense_cable", "Azurová ME silný kabel");
        add("item.ae2.gray_smart_dense_cable", "Šedá ME silný kabel");
        add("item.ae2.green_smart_dense_cable", "Zelená ME silný kabel");
        add("item.ae2.light_blue_smart_dense_cable", "Světle modrá ME silný kabel");
        add("item.ae2.light_gray_smart_dense_cable", "Světle šedá ME silný kabel");
        add("item.ae2.lime_smart_dense_cable", "Světle zelená ME silný kabel");
        add("item.ae2.magenta_smart_dense_cable", "Purpurová ME silný kabel");
        add("item.ae2.orange_smart_dense_cable", "Oranžová ME silný kabel");
        add("item.ae2.pink_smart_dense_cable", "Růžová ME silný kabel");
        add("item.ae2.purple_smart_dense_cable", "Fialová ME silný kabel");
        add("item.ae2.red_smart_dense_cable", "Červená ME silný kabel");
        add("item.ae2.white_smart_dense_cable", "Bílá ME silný kabel");
        add("item.ae2.yellow_smart_dense_cable", "Žlutá ME silný kabel");

        // Cable parts
        add("item.ae2.cable_energy_acceptor", "Energetická jednotka");
        add("item.ae2.cable_interface", "ME rozhraní");
        add("item.ae2.cable_pattern_provider", "Poskytovatel ME gesta");

        add("item.ae2.import_bus", "ME importní sběrnice");
        add("item.ae2.export_bus", "ME exportní sběrnice");
        add("item.ae2.storage_bus", "ME úložná sběrnice");
        add("item.ae2.toggle_bus", "ME přepínací sběrnice");
        add("item.ae2.inverted_toggle_bus", "ME převrácená přepínaci sběrnice");

        add("item.ae2.formation_plane", "ME formační plocha");
        add("item.ae2.annihilation_plane", "ME plocha zkázy");

        add("item.ae2.level_emitter", "ME úrovňový vysílač");
        add("item.ae2.energy_level_emitter", "Emitent pro energetickou úroveň");

        add("item.ae2.monitor", "Světlě osvětlený panel");
        add("item.ae2.semi_dark_monitor", "Osvětlený panel");
        add("item.ae2.dark_monitor", "Tmavě osvětlený panel");
        add("item.ae2.storage_monitor", "ME monitor úložiště");
        add("item.ae2.conversion_monitor", "ME konverzní monitor");

        add("item.ae2.terminal", "ME terminál");
        add("item.ae2.crafting_terminal", "ME výrobní terminál");
        add("item.ae2.pattern_encoding_terminal", "ME terminál schémat");
        add("item.ae2.pattern_access_terminal", "Přístupový terminál pro ME gesta");

        add("item.ae2.me_p2p_tunnel", "ME P2P tunel");
        add("item.ae2.item_p2p_tunnel", "Předmět P2P tunel");
        add("item.ae2.fluid_p2p_tunnel", "Tekutina P2P tunel");
        add("item.ae2.fe_p2p_tunnel", "FE P2P tunel");
        add("item.ae2.redstone_p2p_tunnel", "Rudit P2P tunel");
        add("item.ae2.light_p2p_tunnel", "Světlo P2P tunel");

        // Network blocks
        add("block.ae2.controller", "ME regulátor");
        add("block.ae2.drive", "ME jednotka");
        add("block.ae2.chest", "ME truhla");
        add("block.ae2.interface", "ME rozhraní");
        add("block.ae2.pattern_provider", "Poskytovatel ME gesta");
        add("block.ae2.io_port", "ME IO přesun");
        add("block.ae2.wireless_access_point", "ME bezdrátový přístupový bod");

        add("block.ae2.quantum_ring", "ME kvantový prsten");
        add("block.ae2.quantum_link", "ME kvantová spojovací komora");

        add("block.ae2.spatial_pylon", "Prostorový stožár");
        add("block.ae2.spatial_io_port", "Prostorový IO přesun");
        add("block.ae2.spatial_anchor", "Prostorová kotva");

        add("block.ae2.energy_acceptor", "Energetická jednotka");
        add("block.ae2.energy_cell", "Energetický článek");
        add("block.ae2.dense_energy_cell", "Pevný energetický článek");
        add("block.ae2.creative_energy_cell", "Kreativní energetický článek");
        add("block.ae2.vibration_chamber", "Vibrační komora");

        // Crafting CPU blocks
        add("block.ae2.crafting_unit", "Výrobní jednotka");
        add("block.ae2.crafting_accelerator", "Výrobní re-procesní jednotka");
        add("block.ae2.crafting_monitor", "Výrobní monitor");
        add("block.ae2.matrix_frame", "Maticový rám");

        add("block.ae2.1k_crafting_storage", "1k výrobní úložiště");
        add("block.ae2.4k_crafting_storage", "4k výrobní úložiště");
        add("block.ae2.16k_crafting_storage", "16k výrobní úložiště");
        add("block.ae2.64k_crafting_storage", "64k výrobní úložiště");
        add("block.ae2.256k_crafting_storage", "256k výrobní úložiště");

        // Machines
        add("block.ae2.inscriber", "Zapisovač");
        add("block.ae2.charger", "Nabíječ");
        add("block.ae2.crank", "Dřevená klika");
        add("block.ae2.molecular_assembler", "Molekulární sestavovač");
        add("block.ae2.growth_accelerator", "Urychlovač růstu");
        add("block.ae2.condenser", "Kondenzátor hmoty");
        add("block.ae2.cell_workbench", "Pracovní stůl pro články");

        // Storage components and cells
        add("item.ae2.cell_component_1k", "1k ME Úložný komponent");
        add("item.ae2.cell_component_4k", "4k ME Úložný komponent");
        add("item.ae2.cell_component_16k", "16k ME Úložný komponent");
        add("item.ae2.cell_component_64k", "64k ME Úložný komponent");
        add("item.ae2.cell_component_256k", "256k ME Úložný komponent");

        add("item.ae2.item_cell_housing", "ME úložné pouzdro");
        add("item.ae2.item_storage_cell_1k", "1k ME úložný článek");
        add("item.ae2.item_storage_cell_4k", "4k ME úložný článek");
        add("item.ae2.item_storage_cell_16k", "16k ME úložný článek");
        add("item.ae2.item_storage_cell_64k", "64k ME úložný článek");
        add("item.ae2.item_storage_cell_256k", "256k ME úložný článek");

        add("item.ae2.fluid_cell_housing", "ME Bydlení s kapalnými články");
        add("item.ae2.fluid_storage_cell_1k", "1k úložná buňka ME pro tekutiny");
        add("item.ae2.fluid_storage_cell_4k", "4k úložná buňka ME pro tekutiny");
        add("item.ae2.fluid_storage_cell_16k", "16k úložná buňka ME pro tekutiny");
        add("item.ae2.fluid_storage_cell_64k", "64k ME Úložiště tekutin");
        add("item.ae2.fluid_storage_cell_256k", "256k Úložná jednotka ME");

        add("item.ae2.portable_item_cell_1k", "Přenosný článek");
        add("item.ae2.portable_item_cell_4k", "4k Přenosná položka buňky");
        add("item.ae2.portable_item_cell_16k", "16k Přenosná položka buňky");
        add("item.ae2.portable_item_cell_64k", "64k Přenosná položka");
        add("item.ae2.portable_item_cell_256k", "256k Přenosná položka");

        add("item.ae2.portable_fluid_cell_1k", "1k Přenosná tekutá buňka");
        add("item.ae2.portable_fluid_cell_4k", "4k Přenosná tekutá buňka");
        add("item.ae2.portable_fluid_cell_16k", "16k Přenosná tekutá buňka");
        add("item.ae2.portable_fluid_cell_64k", "64k Přenosná tekutá buňka");
        add("item.ae2.portable_fluid_cell_256k", "256k Přenosná tekutá buňka");

        add("item.ae2.spatial_cell_component_2", "2³ Prostorový komponent");
        add("item.ae2.spatial_cell_component_16", "16³ Prostorový komponent");
        add("item.ae2.spatial_cell_component_128", "128³ Prostorový komponent");
        add("item.ae2.spatial_storage_cell_2", "2³ Prostorový úložný článek");
        add("item.ae2.spatial_storage_cell_16", "16³ Prostorový úložný článek");
        add("item.ae2.spatial_storage_cell_128", "128³ Prostorový úložný článek");

        add("item.ae2.view_cell", "Zobrazit článek");

        // Upgrade cards
        add("item.ae2.basic_card", "Běžná karta");
        add("item.ae2.advanced_card", "Pokročilá karta");

        add("item.ae2.redstone_card", "Ruditová karta");
        add("item.ae2.capacity_card", "Kapacitní karta");
        add("item.ae2.void_card", "Karta pro zničení přetečení");
        add("item.ae2.fuzzy_card", "Rozmazaná karta");
        add("item.ae2.speed_card", "Akcelerační karta");
        add("item.ae2.inverter_card", "Měničová karta");
        add("item.ae2.crafting_card", "Výrobní karta");
        add("item.ae2.equal_distribution_card", "Rovnocenná distribuční karta");
        add("item.ae2.energy_card", "Energetická karta");

        // Patterns
        add("item.ae2.blank_pattern", "Prázdné schéma");
        add("item.ae2.crafting_pattern", "Výrobní schéma");
        add("item.ae2.processing_pattern", "Procesní schéma");
        add("item.ae2.smithing_table_pattern", "Vzor Smithing tabulky");
        add("item.ae2.stonecutting_pattern", "Kamenné gesto");

        // Tools
        add("item.ae2.guide", "Průvodce");
        add("item.ae2.meteorite_compass", "Meteoritový kompas");
        add("item.ae2.memory_card", "Paměťová karta");
        add("item.ae2.network_tool", "Síťový nástroj");

        add("item.ae2.wireless_terminal", "Bezdrátový terminál");
        add("item.ae2.wireless_crafting_terminal", "Bezdrátový výrobní terminál");

        add("item.ae2.charged_staff", "Nabitá hůl");
        add("item.ae2.entropy_manipulator", "Manipulátor entropie");
        add("item.ae2.color_applicator", "Aplikátor barev");
        add("item.ae2.matter_cannon", "Hmotový kanón");

        add("item.ae2.certus_quartz_wrench", "Klíč z nakloněného křemenu");
        add("item.ae2.certus_quartz_cutting_knife", "Sekáček z nakloněného křemenu");
        add("item.ae2.certus_quartz_sword", "Meč z nakloněného křemenu");
        add("item.ae2.certus_quartz_shovel", "Lopata z nakloněného křemenu");
        add("item.ae2.certus_quartz_pickaxe", "Krumpáč z nakloněného křemenu");
        add("item.ae2.certus_quartz_axe", "Sekera z nakloněného křemenu");
        add("item.ae2.certus_quartz_hoe", "Motyka z nakloněného křemenu");

        add("item.ae2.nether_quartz_wrench", "Klíč z křemenu");
        add("item.ae2.nether_quartz_cutting_knife", "Sekáček z křemenu");
        add("item.ae2.nether_quartz_sword", "Meč z křemenu");
        add("item.ae2.nether_quartz_shovel", "Lopata z křemenu");
        add("item.ae2.nether_quartz_pickaxe", "Krumpáč z křemenu");
        add("item.ae2.nether_quartz_axe", "Sekera z křemenu");
        add("item.ae2.nether_quartz_hoe", "Motyka z křemenu");

        add("item.ae2.fluix_upgrade_smithing_template", "Vylepšit Fluix");
        add("item.ae2.fluix_sword", "Fluix Sword");
        add("item.ae2.fluix_shovel", "Fluidní lopata");
        add("item.ae2.fluix_pickaxe", "Fluix Pickaxe");
        add("item.ae2.fluix_axe", "Fluix Axe");
        add("item.ae2.fluix_hoe", "Fluix Hoe");

        // Paint balls
        add("item.ae2.black_paint_ball", "Černá Malovací míč");
        add("item.ae2.blue_paint_ball", "Modrá Malovací míč");
        add("item.ae2.brown_paint_ball", "Hnědá Malovací míč");
        add("item.ae2.cyan_paint_ball", "Azurová Malovací míč");
        add("item.ae2.gray_paint_ball", "Šedá Malovací míč");
        add("item.ae2.green_paint_ball", "Zelená Malovací míč");
        add("item.ae2.light_blue_paint_ball", "Světle modrá Malovací míč");
        add("item.ae2.light_gray_paint_ball", "Světle šedá Malovací míč");
        add("item.ae2.lime_paint_ball", "Světle zelená Malovací míč");
        add("item.ae2.magenta_paint_ball", "Purpurová Malovací míč");
        add("item.ae2.orange_paint_ball", "Oranžová Malovací míč");
        add("item.ae2.pink_paint_ball", "Růžová Malovací míč");
        add("item.ae2.purple_paint_ball", "Fialová Malovací míč");
        add("item.ae2.red_paint_ball", "Červená Malovací míč");
        add("item.ae2.white_paint_ball", "Bílá Malovací míč");
        add("item.ae2.yellow_paint_ball", "Žlutá Malovací míč");

        add("item.ae2.black_lumen_paint_ball", "Černá Lumen Malovací míč");
        add("item.ae2.blue_lumen_paint_ball", "Modrá Lumen Malovací míč");
        add("item.ae2.brown_lumen_paint_ball", "Hnědá Lumen Malovací míč");
        add("item.ae2.cyan_lumen_paint_ball", "Azurová Lumen Malovací míč");
        add("item.ae2.gray_lumen_paint_ball", "Šedá Lumen Malovací míč");
        add("item.ae2.green_lumen_paint_ball", "Zelená Lumen Malovací míč");
        add("item.ae2.light_blue_lumen_paint_ball", "Světle modrá Lumen Malovací míč");
        add("item.ae2.light_gray_lumen_paint_ball", "Světle šedá Lumen Malovací míč");
        add("item.ae2.lime_lumen_paint_ball", "Světle zelená Lumen Malovací míč");
        add("item.ae2.magenta_lumen_paint_ball", "Purpurová Lumen Malovací míč");
        add("item.ae2.orange_lumen_paint_ball", "Oranžová Lumen Malovací míč");
        add("item.ae2.pink_lumen_paint_ball", "Růžová Lumen Malovací míč");
        add("item.ae2.purple_lumen_paint_ball", "Fialová Lumen Malovací míč");
        add("item.ae2.red_lumen_paint_ball", "Červená Lumen Malovací míč");
        add("item.ae2.white_lumen_paint_ball", "Bílá Lumen Malovací míč");
        add("item.ae2.yellow_lumen_paint_ball", "Žlutá Lumen Malovací míč");

        // World blocks
        add("block.ae2.flawless_budding_quartz", "Bezchybný Budding Certus Quartz");
        add("block.ae2.flawed_budding_quartz", "Chybný Budding Certus Quartz");
        add("block.ae2.chipped_budding_quartz", "Chipped Budding Certus Quartz");
        add("block.ae2.damaged_budding_quartz", "Poškozený budding Certus Quartz");

        add("block.ae2.small_quartz_bud", "Malý Certus Quartz Bud");
        add("block.ae2.medium_quartz_bud", "Střední certifikus křemenný bud");
        add("block.ae2.large_quartz_bud", "Velký certifikus křemenný bud");
        add("block.ae2.quartz_cluster", "Certus Quartz cluster");

        add("block.ae2.mysterious_cube", "Tajemná kostka");
        add("block.ae2.not_so_mysterious_cube", "Ne tak tajemná kostka");
        add("block.ae2.sky_stone_chest", "Nebeská kamenná truhla");
        add("block.ae2.smooth_sky_stone_chest", "Nebeská kamenná bloková truhla");
        add("block.ae2.sky_stone_tank", "Kamenná nádrž nebe");

        add("block.ae2.quartz_fixture", "Nabité křemenné svítidlo");
        add("block.ae2.light_detector", "Světlé detekční svítidlo");
        add("block.ae2.tiny_tnt", "Malinké TNT");
        add("block.ae2.paint", "Barva");

        // Building blocks
        add("block.ae2.quartz_glass", "Křemenné sklo");
        add("block.ae2.quartz_vibrant_glass", "Vibrující křemenné sklo");

        add("block.ae2.fluix_block", "Fluixový blok");
        add("block.ae2.fluix_slab", "Fluixový půlblok");
        add("block.ae2.fluix_stairs", "Fluixové schody");
        add("block.ae2.fluix_wall", "Fluixová stěna");

        add("block.ae2.quartz_block", "Nakloněný křemenný blok");
        add("block.ae2.quartz_slab", "Panel s certifikem Quartz");
        add("block.ae2.quartz_stairs", "Křemenné schody Certus");
        add("block.ae2.quartz_wall", "Křemenná stěna Certus");

        add("block.ae2.cut_quartz_block", "Vyříznout certifikus křemenný blok");
        add("block.ae2.cut_quartz_slab", "Vyříznout panel s Křemenem");
        add("block.ae2.cut_quartz_stairs", "Křemenné schody Cut");
        add("block.ae2.cut_quartz_wall", "Vyříznout křemennou zeď");

        add("block.ae2.smooth_quartz_block", "Smooth Certus Quartz Block");
        add("block.ae2.smooth_quartz_slab", "Hladký certifikus Quartz panel");
        add("block.ae2.smooth_quartz_stairs", "Smooth Certus Quartz schody");
        add("block.ae2.smooth_quartz_wall", "Smooth Certus Quartz Zeď");

        add("block.ae2.quartz_bricks", "Certus křemenné cihly");
        add("block.ae2.quartz_brick_slab", "Panel certifikus Quartz cihel");
        add("block.ae2.quartz_brick_stairs", "Schody certifikus křemenných cihel");
        add("block.ae2.quartz_brick_wall", "Certus křemenná cihla");

        add("block.ae2.chiseled_quartz_block", "Opracovaný nakloněný křemenný blok");
        add("block.ae2.chiseled_quartz_slab", "Opracovaný Certus Quartz panel");
        add("block.ae2.chiseled_quartz_stairs", "Opracované schody Certus Quartz");
        add("block.ae2.chiseled_quartz_wall", "Opracovaná Certus křemenná zeď");

        add("block.ae2.quartz_pillar", "Nakloněný křemenný pilíř");
        add("block.ae2.quartz_pillar_slab", "Pilířový panel Certus Quartz");
        add("block.ae2.quartz_pillar_stairs", "Schody pilířů Certus Quartz");
        add("block.ae2.quartz_pillar_wall", "Zeď s křemenným pilířem Certus");

        add("block.ae2.sky_stone_block", "Nebeský kámen");
        add("block.ae2.sky_stone_slab", "Půlblok z nebeského kamene");
        add("block.ae2.sky_stone_stairs", "Schody z nebeského kamene");
        add("block.ae2.sky_stone_wall", "Stěna z nebeského kamene");

        add("block.ae2.smooth_sky_stone_block", "Nebeský kamenný blok");
        add("block.ae2.smooth_sky_stone_slab", "Půlblok z bloku nebeského kamene");
        add("block.ae2.smooth_sky_stone_stairs", "Schody z bloku nebeského kamene");
        add("block.ae2.smooth_sky_stone_wall", "Stěna z bloku nebeského kamene");

        add("block.ae2.sky_stone_brick", "Nebeská kamenná cihla");
        add("block.ae2.sky_stone_brick_slab", "Půlblok z nebeských kamenných cihel");
        add("block.ae2.sky_stone_brick_stairs", "Schody z nebeských kamenných cihel");
        add("block.ae2.sky_stone_brick_wall", "Kamenná zeď nebe");

        add("block.ae2.sky_stone_small_brick", "Nebeská kamenná malá cihla");
        add("block.ae2.sky_stone_small_brick_slab", "Malá cihla z kamenných věží");
        add("block.ae2.sky_stone_small_brick_stairs", "Malé cihlové schody Sky Kamenné schody");
        add("block.ae2.sky_stone_small_brick_wall", "Kamenná cihla nebe");

        // Internal and development items
        add("item.ae2.wrapped_generic_stack", "Balený obecný balíček");

        add("item.ae2.debug_card", "Dev.DebugovacíKarta");
        add("item.ae2.debug_replicator_card", "Dev.ReplikačníKarta");
        add("item.ae2.debug_eraser", "Dev.Eraser");
        add("item.ae2.debug_meteorite_placer", "MeteoritePlacer");

        add("block.ae2.debug_cube_gen", "Dev.Cubegen.");
        add("block.ae2.debug_energy_gen", "Dev.EnergyGen");
        add("block.ae2.debug_item_gen", "Dev.ItemGen");
        add("block.ae2.debug_phantom_node", "Dev.PhantomNode");

        // GUI: screen titles
        add("gui.ae2.MEChest", "ME truhla");
        add("gui.ae2.Drive", "ME jednotka");
        add("gui.ae2.Interface", "ME rozhraní");
        add("gui.ae2.Interfaces", "MEM rozhraní");
        add("gui.ae2.CraftingInterface", "Poskytovatel ME gesta");
        add("gui.ae2.IOPort", "ME IO přesun");
        add("gui.ae2.Wireless", "Bezdrátový přístupový bod");
        add("gui.ae2.QuantumLinkChamber", "Kvantová spojovací komora");

        add("gui.ae2.ImportBus", "ME importní sběrnice");
        add("gui.ae2.ExportBus", "ME exportní sběrnice");
        add("gui.ae2.IOBuses", "ME importní/exportní sběrnice");
        add("gui.ae2.StorageBus", "Sběrnice úložiště");
        add("gui.ae2.FormationPlane", "Rovina formace");
        add("gui.ae2.LevelEmitter", "ME úrovňový vysílač");
        add("gui.ae2.EnergyLevelEmitter", "Emitent pro energetickou úroveň");

        add("gui.ae2.ImportBusFluids", "ME Fluid Import autobus");
        add("gui.ae2.ExportBusFluids", "ME Fluid Export Bus");
        add("gui.ae2.StorageBusFluids", "Autobusová bedna s tekutými úložišti");

        add("gui.ae2.Inscriber", "Zapisovač");
        add("gui.ae2.MolecularAssembler", "Molekulární sestavovač");
        add("gui.ae2.Condenser", "Kondenzátor hmoty");
        add("gui.ae2.VibrationChamber", "Vibrační komora");
        add("gui.ae2.CellWorkbench", "Pracovní stůl pro články");
        add("gui.ae2.SkyChest", "Nebeská kamenná truhla");
        add("gui.ae2.SpatialIOPort", "Prostorový IO přesun");
        add("gui.ae2.SpatialAnchor", "Prostorová kotva");

        add("gui.ae2.Terminal", "Terminál");
        add("gui.ae2.CraftingTerminal", "Výrobní terminál");
        add("gui.ae2.PatternEncoding", "Kódování gesta");
        add("gui.ae2.PatternAccessTerminal", "Gesto přístupový terminál");
        add("gui.ae2.PatternAccessTerminalShort", "Vzor A. Terminál");
        add("gui.ae2.WirelessTerminal", "Bezdrátový terminál");
        add("gui.ae2.WirelessTerminals", "Bezdrátové terminály");
        add("gui.ae2.PortableCell", "Přenosný článek");
        add("gui.ae2.PortableCells", "Přenosné buňky");
        add("gui.ae2.StorageCells", "ME úložný článek");

        add("gui.ae2.NetworkTool", "Síťový nástroj");
        add("gui.ae2.UpgradeToolbelt", "Vylepšit Toolpás");
        add("gui.ae2.QuartzCuttingKnife", "Křemenný sekáček");
        add("gui.ae2.QuartzTools", "Křemenné nástroje");
        add("gui.ae2.Priority", "Priorita");
        add("gui.ae2.PriorityInsertionHint", "Vložit: Nejprve vyšší priorita");
        add("gui.ae2.PriorityExtractionHint", "Extrakce: Nejdříve nižší priorita");

        // GUI: buttons and words used in several screens
        add("gui.ae2.Next", "Další");
        add("gui.ae2.Start", "Začít");
        add("gui.ae2.Cancel", "Zrušit");
        add("gui.ae2.Suspend", "Pozastavení");
        add("gui.ae2.Resume", "Pokračovat");
        add("gui.ae2.Set", "Nastavit");
        add("gui.ae2.Clean", "Vyčistit");
        add("gui.ae2.Config", "Nastavení");
        add("gui.ae2.Yes", "Ano");
        add("gui.ae2.No", "Ne");
        add("gui.tooltips.ae2.On", "Zapnuto");
        add("gui.tooltips.ae2.Off", "Vypnuto");

        add("gui.ae2.And", "a");
        add("gui.ae2.Or", "nebo");
        add("gui.ae2.Of", "z");
        add("gui.ae2.With", "s");
        add("gui.ae2.Nothing", "Nic");
        add("gui.ae2.Empty", "Prázdný");
        add("gui.ae2.Blank", "Prázdný");
        add("gui.ae2.Deprecated", "Zastaralé");
        add("gui.tooltips.ae2.NoSuchMessage", "Žádná taková zpráva");

        add("gui.ae2.Items", "Položky");
        add("gui.ae2.Fluids", "Kapaliny");
        add("gui.ae2.Types", "Typy");
        add("gui.ae2.Stored", "Uskladněno");
        add("gui.ae2.StoredItems", "Uskladněné předměty");
        add("gui.ae2.StoredFluids", "Uložené tekutiny");
        add("gui.ae2.Stores", "Uskladňuje");
        add("gui.tooltips.ae2.Amount", "Částka: %d");

        add("gui.ae2.SelectAmount", "Vyber množství");
        add("gui.ae2.InvalidNumber", "Zadejte číslo nebo matematický výraz např.: 3*4");
        add("gui.ae2.NumberNonInteger", "Musí být celé číslo");
        add("gui.ae2.NumberLessThanMinValue", "Zadejte číslo větší nebo rovno %s");
        add("gui.ae2.NumberGreaterThanMaxValue", "Zadejte číslo menší nebo rovno %s");

        add("gui.tooltips.ae2.LeftClick", "Levým tlačítkem");
        add("gui.tooltips.ae2.RightClick", "Klikněte pravým tlačítkem");
        add("gui.tooltips.ae2.MiddleClick", "Střední kliknutí");
        add("gui.tooltips.ae2.SetAction", "%s: Sada %s");
        add("gui.tooltips.ae2.StoreAction", "%s: Obchod %s");
        add("gui.tooltips.ae2.ModifyAmountAction", "%s: Úprava částky");
        add("gui.ae2.PressShiftForFullList", "Stiskněte [Shift] pro úplný seznam");

        add("gui.tooltips.ae2.OpenGuide", "Otevřít návod");
        add("gui.tooltips.ae2.OpenGuideDetail", "Získat pomoc z průvodce AE2");
        add("gui.tooltips.ae2.Clear", "Vyčistit");
        add("gui.tooltips.ae2.ClearSettings", "Promazat konfiguraci/nastavení");

        add("gui.tooltips.ae2.DurationFormatHours", "%sh");
        add("gui.tooltips.ae2.DurationFormatSeconds", "%ss");
        add("gui.ae2.ETAFormat", "HH:mm:ss");

        add("gui.tooltips.ae2.SideAny", "jakákoliv strana");
        add("gui.tooltips.ae2.SideTop", "nahoře");
        add("gui.tooltips.ae2.SideBottom", "dole");
        add("gui.tooltips.ae2.SideFront", "přední");
        add("gui.tooltips.ae2.SideBack", "zpět");
        add("gui.tooltips.ae2.SideLeft", "vlevo");
        add("gui.tooltips.ae2.SideRight", "vpravo");
        add("gui.tooltips.ae2.CanInsertFrom", "Lze vložit z %s");
        add("gui.tooltips.ae2.CanExtractFrom", "Můžeš extrahovat z %s");

        add("gui.ae2.units.appliedenergistics", "AE");
        add("gui.tooltips.ae2.PowerUnits", "Jednotky energie");

        add("gui.ae2.Fluix", "Fluix");
        add("gui.ae2.Lumen", "Lumen");
        add("gui.ae2.Black", "Černá");
        add("gui.ae2.Blue", "Modrá");
        add("gui.ae2.Brown", "Hnědá");
        add("gui.ae2.Cyan", "Azurová");
        add("gui.ae2.Gray", "Šedá");
        add("gui.ae2.Green", "Zelená");
        add("gui.ae2.LightBlue", "Světle modrá");
        add("gui.ae2.LightGray", "Světle šedá");
        add("gui.ae2.Lime", "Světle zelená");
        add("gui.ae2.Magenta", "Purpurová");
        add("gui.ae2.Orange", "Oranžová");
        add("gui.ae2.Pink", "Růžová");
        add("gui.ae2.Purple", "Fialová");
        add("gui.ae2.Red", "Červená");
        add("gui.ae2.White", "Bílá");
        add("gui.ae2.Yellow", "Žlutá");

        // GUI: settings buttons
        add("gui.tooltips.ae2.RedstoneMode", "Ruditový mód");
        add("gui.tooltips.ae2.AlwaysActive", "Vždy aktivní");
        add("gui.tooltips.ae2.ActiveWithoutSignal", "Aktivní bez signálu");
        add("gui.tooltips.ae2.ActiveWithSignal", "Aktivní se signálem");
        add("gui.tooltips.ae2.ActiveOnPulse", "Aktivní jednou za pulz");

        add("gui.tooltips.ae2.LevelType", "Typ úrovně");
        add("gui.tooltips.ae2.LevelType_Item", "Předmět");
        add("gui.tooltips.ae2.LevelType_Energy", "Energie");
        add("gui.tooltips.ae2.EmitLevelsBelow", "Vysílá, když jsou úrovně pod, nebo odpovídají limitu.");
        add("gui.tooltips.ae2.EmitLevelAbove", "Vysílá, když jsou úrovně nad, nebo odpovídají limitu.");

        add("gui.tooltips.ae2.EmitterMode", "Mód vysílací výroby");
        add("gui.tooltips.ae2.CraftViaRedstone", "Vyšli ruditový signál pro výrobu předmětu.");
        add("gui.tooltips.ae2.EmitWhenCrafting", "Vyšle ruditový signál pokud se předmět vyrábí.");

        add("gui.tooltips.ae2.Craft", "Výrobní chování");
        add("gui.tooltips.ae2.CraftOnly", "Nepoužívá uložené předměty, pouze při exportu vyrábí předměty.");
        add("gui.tooltips.ae2.CraftEither", "Používá uložené předměty, nebo pri exportu vyrábí předměty.");

        add("gui.tooltips.ae2.FuzzyMode", "Rozmazané porovnání");
        add("gui.tooltips.ae2.FZIgnoreAll", "Odpovídá jakémukoliv");
        add("gui.tooltips.ae2.FZPercent_25", "Rozdělit poškození na 25%");
        add("gui.tooltips.ae2.FZPercent_50", "Rozdělit poškození na 50%");
        add("gui.tooltips.ae2.FZPercent_75", "Rozdělit poškození na 75%");
        add("gui.tooltips.ae2.FZPercent_99", "Rozdělit poškozené položky");

        add("gui.tooltips.ae2.IOMode", "Vstupní/Výstupní mód");
        add("gui.tooltips.ae2.Read", "Pouze extrakce");
        add("gui.tooltips.ae2.Write", "Pouze vklánání");
        add("gui.tooltips.ae2.ReadWrite", "Obousměrný");

        add("gui.tooltips.ae2.FilterOnExtract", "Filtrované operace");
        add("gui.tooltips.ae2.FilterOnExtractEnabled", "Filtrovat po vložení a extrakci.");
        add("gui.tooltips.ae2.FilterOnExtractDisabled", "Filtrovat pouze při vložení.");

        add("gui.tooltips.ae2.ReportInaccessibleItems", "Nahlásí nepřístupné předměty");
        add("gui.tooltips.ae2.ReportInaccessibleItemsYes",
                "Ano: Předměty, které nemohou být vyextraktovány budou vidět.");
        add("gui.tooltips.ae2.ReportInaccessibleItemsNo",
                "Ne: Vidět budou pouze předměty, které mohou být vyextrahovány.");
        add("gui.tooltips.ae2.ReportInaccessibleFluids", "Nahlásit nepřístupné tekutiny");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsYes", "Ano: Tekutiny, které nelze extrahovat, budou viditelné.");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsNo", "Vizuální jsou pouze extrahovatelné kapaliny.");

        add("gui.tooltips.ae2.PartitionStorage", "Úložiště oddílů");
        add("gui.tooltips.ae2.PartitionStorageHint", "Nastavuje oddíly založené na právě uložených předmětech.");
        add("gui.ae2.CopyMode", "Mód kopírování");
        add("gui.ae2.CopyModeDesc", "Nastavuje zda obsah konfiguračního panelu je smazán když odebereš článek.");

        add("gui.tooltips.ae2.BlockPlacement", "Umístění bloku");
        add("gui.tooltips.ae2.BlockPlacementYes", "Bloky budou umístěny jako blok.");
        add("gui.tooltips.ae2.BlockPlacementNo", "Bloky budou upuštěny jako položka.");

        add("gui.tooltips.ae2.SchedulingMode", "Režim plánování");
        add("gui.tooltips.ae2.SchedulingModeDefault",
                "Exportovat první položku, dokud není síť prázdná, a pak zkusit další.");
        add("gui.tooltips.ae2.SchedulingModeRoundRobin", "Exportovat pomocí robinu v režimu zaokrouhlení.");
        add("gui.tooltips.ae2.SchedulingModeRandom", "Exportovat položky v náhodném režimu.");

        add("gui.tooltips.ae2.InterfaceBlockingMode", "Blokovací mód");
        add("gui.tooltips.ae2.Blocking", "Neposouvá výrobní předměty pokud inventář obsahuje předměty.");
        add("gui.tooltips.ae2.NonBlocking", "Ignoruje obsah cílového inventáře.");
        add("gui.tooltips.ae2.InterfaceCraftingMode", "Výrobní mód");
        add("gui.tooltips.ae2.InterfaceSetStockAmount", "Nastavit množství na skladem");

        add("gui.tooltips.ae2.LockCraftingMode", "Uzamknout výrobu");
        add("gui.tooltips.ae2.LockCraftingModeNone", "Nikdy");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneHigh", "S ruditovým signálem");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneLow", "Bez ruditového signálu");
        add("gui.tooltips.ae2.LockCraftingUntilRedstonePulse", "Dokud není přijat ruditový puls");
        add("gui.tooltips.ae2.LockCraftingUntilResultReturned", "Dokud nebudou vráceny výsledky primární výroby");
        add("gui.ae2.CraftingLockIsLocked", "Výroba je uzamčena");
        add("gui.ae2.CraftingLockIsUnlocked", "Výroba je odemčena");

        add("gui.tooltips.ae2.TransferDirection", "Směr přesunu");
        add("gui.tooltips.ae2.TransferToStorageCell", "Přesunout data do úložného článku");
        add("gui.tooltips.ae2.TransferToNetwork", "Přesunout data do sítě");

        add("gui.tooltips.ae2.OperationMode", "Operační mód");
        add("gui.tooltips.ae2.MoveWhenEmpty", "Přesune na výstup pokud je prázdné.");
        add("gui.tooltips.ae2.MoveWhenWorkIsDone", "Přesune na výstup když je práce hotova.");
        add("gui.tooltips.ae2.MoveWhenFull", "Přesune na výstup pokud je plný.");

        add("gui.tooltips.ae2.CondenserOutput", "ME kondenzátor - Výstup");
        add("gui.tooltips.ae2.Trash", "Zničit předměty");
        add("gui.tooltips.ae2.MatterBalls", "Kondenzovat do hmotných míčů\n%s za předmět");
        add("gui.tooltips.ae2.Singularity", "Kondenzovat do Singularit\n%s za předmět");

        add("gui.tooltips.ae2.InscriberSideness", "Režim automatizace");
        add("gui.tooltips.ae2.InscriberSidenessSeparate",
                "Automatizace má přístup k slotům z konkrétních stran. Z nich lze extrahovat horní a dolní sloty.");
        add("gui.tooltips.ae2.InscriberSidenessCombined",
                "Automatizace může přistupovat k libovolnému slotu z libovolné strany. Vstupní sloty nelze extrahovat.");
        add("gui.tooltips.ae2.AutoExport", "Automatický export");
        add("gui.tooltips.ae2.AutoExportOn",
                "Vyrobené položky budou automaticky exportovány pomocí libovolné extrakční strany.");
        add("gui.tooltips.ae2.AutoExportOff", "Vyrobené položky nebudou automaticky exportovány.");
        add("gui.tooltips.ae2.InscriberBufferSize", "Velikost vstupního slotu");
        add("gui.tooltips.ae2.InscriberBufferHigh", "Zásobník na 64");
        add("gui.tooltips.ae2.InscriberBufferLow", "Zásobník do 4");

        add("gui.tooltips.ae2.OverlayMode", "Overlay Mode");
        add("gui.tooltips.ae2.OverlayModeYes", "Zobrazí načtenou oblast na světě.");
        add("gui.tooltips.ae2.OverlayModeNo", "Načtená oblast je skrytá.");

        add("gui.ae2.TransparentFacades", "Průhledné fasády");
        add("gui.ae2.TransparentFacadesHint",
                "Nastavuje viditelnost fasád když máš síťový nástroj ve svém panelu nástrojů.");

        // GUI: terminals
        add("gui.tooltips.ae2.SortBy", "Řadit podle");
        add("gui.tooltips.ae2.ItemName", "Jméno předmětu");
        add("gui.tooltips.ae2.NumberOfItems", "Počet předmětů");
        add("gui.tooltips.ae2.Mod", "Mód");
        add("gui.tooltips.ae2.SortOrder", "Řazení");
        add("gui.tooltips.ae2.Ascending", "Vzestupně");
        add("gui.tooltips.ae2.Descending", "sestupně");

        add("gui.tooltips.ae2.View", "Zobrazit");
        add("gui.tooltips.ae2.StoredItems", "Uložené předměty");
        add("gui.tooltips.ae2.StoredCraftable", "Uložené / Vyrobitelné");
        add("gui.tooltips.ae2.Craftable", "Vyrobitelné");
        add("gui.tooltips.ae2.TypeFilter", "Typy filtrů");
        add("gui.ae2.TerminalViewCellsTooltip", "Zobrazit buňky");

        add("gui.tooltips.ae2.TerminalStyle", "Styl terminálu");
        add("gui.tooltips.ae2.TerminalStyle_Small", "Nízko-centrovaný terminál");
        add("gui.tooltips.ae2.TerminalStyle_Medium", "Střední Czadaný terminál");
        add("gui.tooltips.ae2.TerminalStyle_Tall", "Vysoko-centrovaný terminál");
        add("gui.tooltips.ae2.TerminalStyle_Full", "Full-Height Terminal");

        add("gui.ae2.TerminalSettingsTitle", "Nastavení terminálu");
        add("gui.tooltips.ae2.TerminalSettings", "Nastavení terminálu");
        add("gui.ae2.TerminalSettingsPinAutoCraftedItems", "Připnout automaticky vyrobené předměty do prvního řádku");
        add("gui.ae2.TerminalSettingsNotifyForFinishedJobs",
                "Upozornit na dokončené pracovní pozice výroby (vyžaduje bezdrátový terminál)");
        add("gui.ae2.TerminalSettingsClearGridOnClose",
                "Automaticky vymazat koncovou mřížku při zavření (pokud existuje)");

        add("gui.ae2.SearchPlaceholder", "Hledat...");
        add("gui.ae2.SearchTooltip", "Hledat v názvu");
        add("gui.ae2.SearchTooltipModId", "Použij @ pro vyhledávání podle modů (@ae2)");
        add("gui.ae2.SearchTooltipItemId", "Použít * k vyhledávání podle id (*cell)");
        add("gui.ae2.SearchTooltipTag", "Použijte # pro vyhledávání podle štítků (#ingot)");
        add("gui.ae2.SearchTooltipToolTips", "Použij $ k hledání nápovědy ($looting)");

        add("gui.ae2.SearchSettingsTitle", "Mód vyhledávacího rámečku");
        add("gui.tooltips.ae2.SearchSettingsTooltip", "Zobrazit nastavení hledání");
        add("gui.ae2.SearchSettingsUseInternalSearch", "Použít AE");
        add("gui.ae2.SearchSettingsUseExternalSearch", "Použít %s");
        add("gui.ae2.SearchSettingsAutoFocus", "Automatické zaostření při otevření");
        add("gui.ae2.SearchSettingsRememberSearch", "Zapamatovat poslední hledání");
        add("gui.ae2.SearchSettingsClearExternal", "Vymazat hledání %s při otevření");
        add("gui.ae2.SearchSettingsSyncWithExternal", "Synchronizovat s hledáním %s");
        add("gui.ae2.SearchSettingsReplaceWithExternal", "Nahradit hledáním %s");

        add("gui.tooltips.ae2.FilterMode", "Režim filtru vyhledávání");
        add("gui.tooltips.ae2.FilterModeClear", "Vymazat při každém otevření.");
        add("gui.tooltips.ae2.FilterModeKeep", "Obnovit předchozí vyhledávací filtr.");
        add("gui.tooltips.ae2.InventoryTweaks", "Vylepšení inventáře");
        add("gui.tooltips.ae2.TrashController", "Mazání přes Shift / Klikání s mezerníkem.");

        add("gui.tooltips.ae2.StoredAmount", "Uloženo: %s");
        add("gui.tooltips.ae2.RequestableAmount", "Požadovatelné: %s");
        add("gui.tooltips.ae2.Serial", "Seriální: %d");
        add("gui.ae2.ShowingOf", "Zobrazuji %d z %d");

        add("gui.tooltips.ae2.Stash", "Ukládá předměty");
        add("gui.tooltips.ae2.StashDesc", "Navrátí předměty z výrobního pole zpět do síťového úložiště.");
        add("gui.tooltips.ae2.StashToPlayer", "Vzít předměty");
        add("gui.tooltips.ae2.StashToPlayerDesc", "Vrátí předměty z výrobní mřížky do inventáře hráčů.");

        add("gui.tooltips.ae2.InterfaceTerminalDisplayMode", "Režim zobrazení");
        add("gui.tooltips.ae2.ShowAllProviders", "Zobrazit všechny poskytovatele vzorů");
        add("gui.tooltips.ae2.ShowVisibleProviders", "Zobrazit viditelné poskytovatele vzhledu");
        add("gui.tooltips.ae2.ShowNonFullProviders", "Zobrazit viditelné poskytovatele vzhledu s prázdnými sloty");
        add("gui.ae2.PatternAccessTerminalHint", "Zobrazit nebo skrýt v přístupovém terminálu gesta.");
        add("gui.ae2.AttachedTo", "Připojeno k: %s");
        add("gui.ae2.Unattached", "Nepřipojeno");
        add("gui.ae2.AdjacentToDifferentMachines", "Připnout k různým strojům");

        // GUI: autocrafting
        add("gui.ae2.AutoCrafting", "Automatická výroba");
        add("gui.ae2.CraftingPlan", "Výrobní plán - %s");
        add("gui.ae2.PartialPlan", "Částečný plán (Missing Ingredients)");
        add("gui.ae2.CraftingStatus", "Status výroby");
        add("gui.ae2.CraftingCPUs", "Výrobní procesory");
        add("gui.ae2.CPUs", "CPU");
        add("gui.ae2.SelectedCraftingCPU", "Výrobní CPU: %s");
        add("gui.ae2.NoCraftingCPUs", "Není dostupné žádné výrobní CPU");
        add("gui.ae2.NoCraftingJobs", "Není aktivní žádná výrobní práce");
        add("gui.ae2.Automatic", "Automatické");

        add("gui.ae2.CalculatingWait", "Vypočítávám, prosím čekejte...");
        add("gui.ae2.BytesUsed", "%s Použito bitů");
        add("gui.ae2.ConfirmCraftCpuStatus", "Uskladnění: %s : Re-procesory: %s");
        add("gui.ae2.ConfirmCraftNoCpu", "Uskladnění: N/A : Re-procesory: N/A");

        add("gui.ae2.FromStorage", "Dostupné: %s");
        add("gui.ae2.Missing", "Chybějící: %s");
        add("gui.ae2.ToCraft", "Na výrobu: %s");
        add("gui.ae2.Crafting", "Výroba: %s");
        add("gui.ae2.Scheduled", "Naplánováno: %s");

        add("gui.tooltips.ae2.CpuSelectionMode", "Režim automatického výběru CPU");
        add("gui.tooltips.ae2.CpuSelectionModeAny", "Pro žádosti hráčů nebo automatizace");
        add("gui.tooltips.ae2.CpuSelectionModePlayersOnly", "Pouze pro žádosti hráčů");
        add("gui.tooltips.ae2.CpuSelectionModeAutomationOnly", "Pouze pro žádosti podle automatizace");

        add("gui.tooltips.ae2.CpuStatusStorage", "%s Úložiště");
        add("gui.tooltips.ae2.CpuStatusCoProcessor", "%s Spoluprocesor");
        add("gui.tooltips.ae2.CpuStatusCoProcessors", "%s spoluprocesory");
        add("gui.tooltips.ae2.CpuStatusCrafting", "Výroba %s");
        add("gui.tooltips.ae2.CpuStatusCraftedIn", "Vyrobeno %s v %s");

        add("gui.ae2.CraftErrorIncompletePlan", "Nelze odeslat neúplný plán.");
        add("gui.ae2.CraftErrorMissingIngredient", "Některé ingredience nelze extrahovat ze sítě.");
        add("gui.ae2.CraftErrorCpuBusy", "Vybraný CPU již pracuje na jiné pracovní pozici.");
        add("gui.ae2.CraftErrorCpuOffline", "Vybrané CPU je offline.");
        add("gui.ae2.CraftErrorCpuTooSmall", "Vybrané CPU nemá dostatek úložiště.");
        add("gui.ae2.CraftErrorNoCpuFound", "V síti nejsou žádné výrobní procesory.");
        add("gui.ae2.CraftErrorNoSuitableCpu", "Žádný z výrobních procesorů není vhodný pro tuto práci.");
        add("gui.ae2.CraftErrorNoSuitableCpuBusy", "%d zaneprázdněn");
        add("gui.ae2.CraftErrorNoSuitableCpuOffline", "%d offline");
        add("gui.ae2.CraftErrorNoSuitableCpuTooSmall", "%d příliš malé");
        add("gui.ae2.CraftErrorNoSuitableCpuExcluded", "%d vyloučeno");
        add("gui.ae2.CraftErrorReplan", "Přeplánovat");
        add("gui.ae2.CraftErrorRetry", "Opakovat");

        add("gui.ae2.ToastCraftingJobFinishedTitle", "Automatická výroba dokončena");
        add("gui.ae2.ToastCraftingJobFinishedText", "%d %s");

        add("gui.tooltips.ae2.CpuStatusSuspended", "Pozastaveno");

        // GUI: patterns
        add("gui.ae2.Patterns", "Schémata");
        add("gui.ae2.CraftingPattern", "Výrobní vzory");
        add("gui.ae2.ProcessingPattern", "Zpracovávání vzorů");
        add("gui.ae2.SmithingTablePattern", "Vzory Smithingových tabulek");
        add("gui.ae2.StonecuttingPattern", "Kamenné vzorce");
        add("gui.ae2.Encoded", "Kódované");
        add("gui.ae2.InvalidPattern", "Nesprávné schéma");

        add("gui.ae2.Crafts", "Výroby");
        add("gui.ae2.Produces", "Vytvoří");

        add("gui.tooltips.ae2.Encode", "Zakódovat schéma");
        add("gui.tooltips.ae2.EncodeDescription",
                "Zapíše vložené schéma do aktuálního schématu, nebo dostupného přázdného schématu.");
        add("gui.tooltips.ae2.CycleProcessingOutput", "Cykly výstupy");
        add("gui.tooltips.ae2.CycleProcessingOutputTooltip", "Změnit primární výstup tohoto vzorce");

        add("gui.ae2.PatternEncoding.primary_processing_result_tooltip", "Výsledek primárního zpracování");
        add("gui.ae2.PatternEncoding.primary_processing_result_hint",
                "Může být požadováno prostřednictvím automatizovaného výrobního systému.");
        add("gui.ae2.PatternEncoding.secondary_processing_result_tooltip", "Výsledek sekundárního zpracování");
        add("gui.ae2.PatternEncoding.secondary_processing_result_hint",
                "Nemohu být přímo požadován prostřednictvím automatizovaného výrobního systému, ale bude použit před uložením předmětů ve více krocích.");

        add("gui.tooltips.ae2.SubstitutionsOn", "Záměna povolena");
        add("gui.tooltips.ae2.SubstitutionsDescEnabled", "Kliknutím zabráníte alternativním položkám v receptu.");
        add("gui.tooltips.ae2.SubstitutionsOff", "Záměna zakázána");
        add("gui.tooltips.ae2.SubstitutionsDescDisabled", "Kliknutím povolíte alternativní položky v receptu.");
        add("gui.tooltips.ae2.FluidSubstitutions", "Tekuté náhrady");
        add("gui.tooltips.ae2.FluidSubstitutionsDescEnabled",
                "Pokuste se použít tekutiny namísto předmětů.\nNáhradní ingredience jsou označeny zeleně.");
        add("gui.tooltips.ae2.FluidSubstitutionsDescDisabled", "Nepoužívat tekutiny.");

        add("gui.ae2.ReturnInventory", "Inventář vratky");

        // GUI: storage cells and upgrades
        add("gui.ae2.MENetworkStorage", "ME Úložiště sítě");
        add("gui.ae2.ExternalStorage", "Externí úložiště (%s)");
        add("gui.ae2.CantStoreItems", "Obsah nelze uložit!");
        add("gui.ae2.CantFitInsideStorageCell", "Tato položka nespadá do jiných úložných polí");

        add("gui.ae2.Partitioned", "Rozděleno");
        add("gui.ae2.Included", "Včetně");
        add("gui.ae2.Excluded", "Kromě");
        add("gui.ae2.Precise", "Přesný");
        add("gui.ae2.Fuzzy", "Rozmazaný");

        add("gui.ae2.Unformatted", "Neformátované");
        add("gui.ae2.SerialNumber", "Pořadové číslo: %s");
        add("gui.ae2.StoredSize", "Uskladněná velikost");
        add("gui.ae2.SpatialCapacity", "Kapacita: %dx%dx%d");

        add("gui.ae2.StorageCellTooltipUpgrades", "Vylepšení:");
        add("gui.ae2.CompatibleUpgrades", "Kompatibilní aktualizace:");
        add("gui.ae2.CompatibleUpgrade", "%s (%s)");
        add("gui.tooltips.ae2.SupportedBy", "Podporováno:");

        // GUI: network, energy, wireless and spatial IO
        add("gui.ae2.NetworkDetails", "Detaily sítě");
        add("gui.ae2.ChannelEnergyDrain", "Pasivní zatížení kanálů: %s");
        add("gui.ae2.EnergyDrain", "Pasivní vypuštění: %s");
        add("gui.ae2.PowerInputRate", "Generace energie: %s");
        add("gui.ae2.PowerUsageRate", "Využití energie: %s");
        add("gui.ae2.StoredEnergy", "Uskladněná energie");
        add("gui.ae2.Installed", "Nainstalováno: %s");

        add("gui.ae2.Linked", "Spárovaný");
        add("gui.ae2.Unlinked", "Nespárovaný");
        add("gui.ae2.WirelessRange", "Vzdálenost: %s m");
        add("gui.tooltips.ae2.LinkWirelessTerminal", "Propojit bezdrátové terminály zde");
        add("gui.tooltips.ae2.PlaceWirelessBooster", "Zvýšit dosah s bezdrátovými přírůstky");
        add("gui.ae2.InvalidSingularity", "Neplatná singularita");

        add("gui.ae2.StoredPower", "Uložená energie: %s");
        add("gui.ae2.MaxPower", "Maximální energie: %s");
        add("gui.ae2.RequiredPower", "Potřebná energie: %s");
        add("gui.ae2.Efficiency", "Efektivita: %s%%");
        add("gui.ae2.SCSSize", "Velikost SCS: %sx%sx%s");
        add("gui.ae2.SCSInvalid", "Velikost SCS: Neplatné");

        add("gui.ae2.SpatialAnchorStatistics", "Statistiky sítě");
        add("gui.ae2.SpatialAnchorUsedPower", "Využití energie: %s");
        add("gui.ae2.SpatialAnchorLoadedChunks", "Chunk načten: %s");
        add("gui.ae2.SpatialAnchorAll", "Španělsko: %d chunků v %d světy");
        add("gui.ae2.SpatialAnchorAllLoaded", "Načítání: %d chunků v %d světech");

        // Item tooltips and recipe hints
        add("gui.ae2.MysteriousQuote", "„Prostřednictvím jiných jsme se stali sami sebe.\"");
        add("gui.ae2.NotSoMysteriousQuote", "\"Zatím je to jakkoli blízko.\"");
        add("gui.tooltips.ae2.DoesntDespawn", "Tento předmět nezmizí ze země.");

        add("gui.ae2.CanBeEnchanted", "Může být zakotven");
        add("gui.ae2.IncreasedEnergyUseFromEnchants", "Zásahy zvyšují spotřebu energie");
        add("gui.ae2.IntrinsicEnchant", "Vždy má alespoň %s");
        add("gui.ae2.TankBucketCapacity", "Můžeš ukládat až do %d Buckety");
        add("gui.ae2.TankAmount", "Částka: %d");
        add("gui.ae2.TankCapacity", "Kapacita: %d");

        add("gui.ae2.Facade", "Facade (%s)");
        add("gui.ae2.FacadeCrafting", "Výroba fasád");
        add("gui.ae2.PutAFluixBlock", "Sem vložte blok Fluix");
        add("gui.ae2.PutAQuartzTool", "Sem vložte křemennou zbraň nebo nástroj");

        add("gui.ae2.P2PAttunementEnergy", "Přenosné ukládání energie (tj. baterie)");
        add("gui.ae2.P2PAttunementFluid", "Přenosné úložiště kapalin (tj. nádrže, Buckety)");
        add("gui.ae2.OCTunnel", "OpenComputers");
        add("gui.ae2.PressureTunnel", "Tlak");

        add("gui.ae2.InWorldCrafting", "AE2 Výroba ve světě");
        add("gui.ae2.CertusQuartzObtain",
                "Certus Quartz se pěstuje různými bloky Budding Certus Quartz, které se nacházejí v metrech nebo jsou vyrobeny z běžných bloků Certus Quartz.");
        add("gui.ae2.inWorldCraftingPresses",
                "Výrobní lisy se získávají rozbitím tajemného ube. Mysteriózní Kuba se nachází v centru meteoritů, které se nacházejí po celém světě. Mohou se nacházet pomocí meteoritového kompasu.");
        add("gui.ae2.inWorldSingularity",
                "Pro výrobu vyhoď 1 Singularitu a 1 Prach z endu a vyvolej explozi v dosahu těchto předmětů.");
        add("gui.ae2.TransformTypeExplode", "Rozbít");
        add("gui.ae2.TransformTypeThrowInFluid", "Hodit %s");

        add("gui.ae2.OfSecondOutput", "%1$d%% Šance pro druhý produkt.");
        add("gui.ae2.NoSecondOutput", "Žádný druhotní produkt");
        add("gui.ae2.MultipleOutputs", "%1$d%% sekunda, %2$d%% třetí výstup.");

        // Chat and action bar messages
        add("chat.ae2.LoadedSettings", "Nastavení úspěšně načteno.");
        add("chat.ae2.SavedSettings", "Nastavení úspěšně uloženo.");
        add("chat.ae2.ResetSettings", "Nová konfigurace zařízení byla vytvořena a zkopírována na paměťovou kartu.");
        add("chat.ae2.SettingCleared", "Nastavení promazáno.");
        add("chat.ae2.MissingUpgrades", "Nedostatek %s pro obnovení aktualizací (chybí %s).");
        add("chat.ae2.MissingBlankPatterns", "Nedostatek prázdného vzoru pro obnovení vzorů (chybí %s).");
        add("gui.ae2.RestoredGenericSettingConfigInv", "konfigurační inventář");
        add("gui.ae2.RestoredGenericSettingPriority", "priorita");
        add("gui.ae2.RestoredGenericSettingSettings", "nastavení");
        add("gui.ae2.RestoredGenericSettingUpgrades", "vylepšení");

        add("exported_setting.ae2.exported_patterns", "Schémata");
        add("exported_setting.ae2.exported_priority", "Priorita");

        add("chat.ae2.MaxUpgradesInstalled", "Bylo dosaženo kapacity pro vylepšení tohoto stroje.");
        add("chat.ae2.MaxUpgradesOfTypeInstalled", "Nelze nainstalovat žádné další aktualizační karty tohoto typu.");
        add("chat.ae2.UnsupportedUpgrade", "Toto vylepšení není podporováno tímto strojem.");
        add("chat.ae2.OnlyEmptyCellsCanBeDisassembled", "Pouze prázdné úložné buňky mohou být demontovány.");
        add("chat.ae2.ChestCannotReadStorageCell", "ME truhla nemůže přečíst úložný článek.");
        add("chat.ae2.CraftingCpuBusy", "Tato výroba CPU je zaneprázdná!");
        add("chat.ae2.AmmoDepleted", "Munice vyplýtvaná.");
        add("chat.ae2.isNowLocked", "Monitor je nyní uzamčen.");
        add("chat.ae2.isNowUnlocked", "Monitor je nyní odemčen.");
        add("chat.ae2.FacadePropertySelected", "Nyní koluje vlastnost '%s'.");
        add("chat.ae2.FacadePropertyWrapped",
                "Obalen na první hodnotu '%s'. Vlastnosti můžete změnit klepnutím na fasádu.");

        add("chat.ae2.DeviceNotLinked", "Zařízení není připojeno.");
        add("chat.ae2.LinkedNetworkNotFound", "Připojená síť nebyla nalezena");
        add("chat.ae2.OutOfRange", "Bezdrátový signál je mimo dosah.");
        add("chat.ae2.DeviceNotPowered", "Zařízení je vybité.");
        add("chat.ae2.MachineNotPowered", "Stroj není napájený.");
        add("chat.ae2.CommunicationError", "Chyba při komunikaci se sítí.");
        add("chat.ae2.UnknownHotkey", "Neznámá zkratka: ");
        add("ae2.permission_denied", "Nemáte oprávnění pro přístup.");

        add("chat.ae2.NoSpatialIOLevel", "Prostorová I/O úroveň chybí: %s");
        add("chat.ae2.NoSpatialIOPlots", "Neexistují prostorové I/O zkusné plochy.");
        add("chat.ae2.NotInSpatialStorageLevel", "Musí být v rámci prostorového úložiště.");
        add("chat.ae2.NotStorageCell", "Položky úložných článků neimplementují rozhraní úložné buňky!");
        add("chat.ae2.Plot", "Pozemek");
        add("chat.ae2.PlotID", "ID pozemku");
        add("chat.ae2.PlotNotFound", "Pozemek nenalezen: %s");
        add("chat.ae2.PlotNotFoundForCurrentPosition", "Nelze najít graf aktuální pozice.");
        add("chat.ae2.ClickToShowDetails", "Kliknutím zobrazíte podrobnosti");
        add("chat.ae2.ClickToTeleport", "Klikněte pro teleportování do grafu");
        add("chat.ae2.Origin", "Původ");
        add("chat.ae2.Size", "Velikost");
        add("chat.ae2.Owner", "Vlastník");
        add("chat.ae2.PlayerConnected", "%s [Connected]");
        add("chat.ae2.PlayerDisconnected", "%s [Disconnected]");
        add("chat.ae2.MinecraftProfile", "Minecraft profil (%s)");
        add("chat.ae2.UnknownAE2Player", "Neznámý AE2 hráč (%s)");
        add("chat.ae2.Unknown", "Neznámé");
        add("chat.ae2.RegionFile", "Soubor regionu");
        add("chat.ae2.LastTransition", "Poslední přechod:");
        add("chat.ae2.LastTransitionUnknown", "Poslední přechod je neznámý");
        add("chat.ae2.NoLastTransition", "Tento graf nemá poslední známý přechod.");
        add("chat.ae2.Source", "Zdroj");
        add("chat.ae2.SourceLink", "%s – %s až %s");
        add("chat.ae2.When", "Kdy");

        add("chat.ae2.ChannelModeCurrent", "Aktuální režim kanálu: %s");
        add("chat.ae2.ChannelModeSet", "Režim kanálu byl nastaven na %s. Aktualizováno %s mřížek.");
        add("chat.ae2.CompassTestSection", "Sekce [y=%d-%d] %d: %b");
        add("chat.ae2.TestWorldNotInCreativeMode", "Příkaz lze použít pouze v kreativním režimu.");
        add("chat.ae2.TestWorldNotInSuperflat", "Testovací svět lze vytvořit pouze v Superflat světě!");
        add("chat.ae2.TestWorldSetupComplete", "Nastavení testovacího světa dokončeno v %s");
        add("chat.ae2.TestWorldSetupFailed", "Nastavení testovacího světa selhalo: %s");
        add("chat.ae2.SpecialThanks", "Zvláštní poděkování %s");

        // Commands
        add("commands.ae2.usage",
                "Příkazy poskytované módem Applied Energistics 2 - použij /ae2 list pro seznam a /ae2 help _____ pro nápovědu s příkazem.");
        add("commands.ae2.permissions", "Nemáš dostatečná oprávnění pro použití tohoto příkazu.");
        add("commands.ae2.ChunkLoggerOn", "Logování chunků je zapnuto");
        add("commands.ae2.ChunkLoggerOff", "Logování chunků je vypnuto");

        // Jade (block information)
        add("waila.ae2.DeviceOnline", "Zařízení Online");
        add("waila.ae2.DeviceOffline", "Zařízení Offline");
        add("waila.ae2.DeviceMissingChannel", "Zařízení postrádá kanál");
        add("waila.ae2.NetworkBooting", "Zavádění sítě");
        add("waila.ae2.Channels", "%1$d Kanály");
        add("waila.ae2.ChannelsOf", "%1$d of %2$d Kanály");
        add("waila.ae2.ErrorControllerConflict", "Chyba: konflikt ovladače");
        add("waila.ae2.ErrorNestedP2PTunnel", "Chyba: Vnořený tunel P2P");
        add("waila.ae2.ErrorTooManyChannels", "Chyba: Příliš mnoho kanálů");

        add("waila.ae2.P2PUnlinked", "Nespárovaný");
        add("waila.ae2.P2PInputOneOutput", "Propojeno (strana vstupu)");
        add("waila.ae2.P2PInputManyOutputs", "Propojené (vstupní strana) - %d výstupy");
        add("waila.ae2.P2POutput", "Propojeno (strana Output Sside)");
        add("waila.ae2.P2PFrequency", "Frekvence: %s");
        add("waila.ae2.P2PMECarriedChannels", "Přenosené kanály: %d");

        add("waila.ae2.CraftingLockedByRedstoneSignal", "Uzamčeno ruditovým signálem");
        add("waila.ae2.CraftingLockedByLackOfRedstoneSignal", "Uzamčeno nedostatkem ruditového signálu");
        add("waila.ae2.CraftingLockedUntilPulse", "Čekání na ruditový puls pro odemknutí");
        add("waila.ae2.CraftingLockedUntilResult", "Čekám na odemknutí %s (%d)");

        add("waila.ae2.Charged", "%d%% nabito");
        add("waila.ae2.Stored", "Uloženo: %s / %s");
        add("waila.ae2.Contains", "Obsahuje");
        add("waila.ae2.Crafting", "Výroba: %s");
        add("waila.ae2.Showing", "Zobrazuje");
        add("waila.ae2.Locked", "Zamčeno");
        add("waila.ae2.Unlocked", "Odemčeno");
        add("waila.ae2.EnchantedWith", "Kočovina s:");

        add("config.jade.plugin_ae2.charger", "Nabjíečka");
        add("config.jade.plugin_ae2.crafting_monitor", "Výrobní monitor");
        add("config.jade.plugin_ae2.debug", "AE2 Debug Info");
        add("config.jade.plugin_ae2.grid_node_state", "Stav sítě");
        add("config.jade.plugin_ae2.part_icon", "Ikona části AE2");
        add("config.jade.plugin_ae2.part_mod_name", "AE2 Mod Name");
        add("config.jade.plugin_ae2.part_name", "AE2 název části");
        add("config.jade.plugin_ae2.part_tooltip", "AE2 část nápovědy");
        add("config.jade.plugin_ae2.pattern_provider", "AE2 poskytovatel gesta");
        add("config.jade.plugin_ae2.power_storage", "AE2 stav napájení");

        // The One Probe (block information)
        add("theoneprobe.ae2.device_online", "Zařízení Online");
        add("theoneprobe.ae2.device_offline", "Zařízení Offline");
        add("theoneprobe.ae2.device_missing_channel", "Zařízení postrádá kanál");
        add("theoneprobe.ae2.channels", "%1$d Kanály");
        add("theoneprobe.ae2.channels_of", "%1$d of %2$d Kanály");
        add("theoneprobe.ae2.nested_p2p_tunnel", "Chyba: Vnořený tunel P2P");

        add("theoneprobe.ae2.p2p_unlinked", "Nespárovaný");
        add("theoneprobe.ae2.p2p_input_one_output", "Propojeno (strana vstupu)");
        add("theoneprobe.ae2.p2p_input_many_outputs", "Propojené (vstupní strana) - %d výstupy");
        add("theoneprobe.ae2.p2p_output", "Propojeno (strana Output Sside)");
        add("theoneprobe.ae2.p2p_frequency", "Frekvence: %1$s");

        add("theoneprobe.ae2.stored_energy", "%1$d / %2$d");
        add("theoneprobe.ae2.contains", "Obsahuje");
        add("theoneprobe.ae2.crafting", "Výroba: %1$s");
        add("theoneprobe.ae2.showing", "Zobrazuje");
        add("theoneprobe.ae2.locked", "Zamčeno");
        add("theoneprobe.ae2.unlocked", "Odemčeno");

        // JEI, REI and EMI (recipe viewers)
        add("ae2.emi_integration.category_charger", "Nabíječ");
        add("ae2.emi_integration.category_entropy_manipulator", "Manipulátor entropie");
        add("ae2.emi_integration.category_inscriber", "Zapisovač");

        add("ae2.rei_jei_integration.transform_category", "Transformace ve světě");
        add("ae2.rei_jei_integration.submerge_in", "Sloučit v");
        add("ae2.rei_jei_integration.explosion", "Výbuch");
        add("ae2.rei_jei_integration.consumed", "Spotřebováno");
        add("ae2.rei_jei_integration.flowing_fluid_name", "%s (teplo)");
        add("ae2.rei_jei_integration.right_click", "Pravé kliknutí");
        add("ae2.rei_jei_integration.shift_right_click", "Shift+Kliknutí pravým tlačítkem");

        add("ae2.rei_jei_integration.charger_required_power", "%d otočení nebo %d AE");
        add("ae2.rei_jei_integration.crank_description", "Připevněte kliku k nabíječce pro ruční napájení.");
        add("ae2.rei_jei_integration.entropy_manipulator_heat", "Teplo (%d AE)");
        add("ae2.rei_jei_integration.entropy_manipulator_cool", "Chlad (%d AE)");

        add("ae2.rei_jei_integration.p2p_tunnel_attunement", "P2P spojení tunelu");
        add("ae2.rei_jei_integration.p2p_api_attunement", "Připevněte jakýmkoliv způsobem:");
        add("ae2.rei_jei_integration.p2p_tag_attunement", "Připojit k libovolným zobrazeným položkám");

        add("ae2.rei_jei_integration.certus_quartz_growth", "Růst certifikovaného křemene");
        add("ae2.rei_jei_integration.quartz_buds_grow_on_budding_quartz", "Křemenné pupeny rostou na pupečníku.");
        add("ae2.rei_jei_integration.buds_drop_dust_when_not_fully_grown",
                "Křemenný bud snižuje prach v případě, že není plně vypěstován.");
        add("ae2.rei_jei_integration.fully_grown_buds_drop_crystals", "Plně pěstovaný křemenný bud kapá krystaly.");
        add("ae2.rei_jei_integration.fortune_applies", "Použije se osnovní zaklínadlo");
        add("ae2.rei_jei_integration.imperfect_budding_quartz_decays",
                "Nedokonalé upuštění křemene má šanci rozpadnout, když rostou pupeny.");
        add("ae2.rei_jei_integration.decay_chance", "%d%% šance");
        add("ae2.rei_jei_integration.budding_quartz_decays_when_broken",
                "Budování křemene se rozpadá, když je rozbito.");
        add("ae2.rei_jei_integration.silk_touch_prevents_decay_for_imperfect",
                "Hedvábný dotyk zabraňuje rozpadu nedokonalého kvartzu.");
        add("ae2.rei_jei_integration.spatial_io_never_causes_any_decay",
                "Prostorový I/O nikdy nezpůsobí žádný rozklad.");
        add("ae2.rei_jei_integration.budding_quartz_creation_and_worldgen",
                "Budování křemene lze nalézt v meteoritech, nebo lze regenerovat pomocí nabitého křemene ve vodě.");
        add("ae2.rei_jei_integration.flawless_budding_quartz_description",
                "Bezchybné upuštění křemene se při pěstování pupenů nikdy nerozpadá. Může být nalezeno pouze v meteoritách.");
        add("ae2.rei_jei_integration.crystal_growth_accelerators_effect",
                "Síla krystalových urychlovačů urychluje růst přilehlých pupečníkových kvartzů.");

        add("ae2.rei_jei_integration.encode_pattern", "Enkódovat vzor");
        add("ae2.rei_jei_integration.move_items", "Přesunout předměty");
        add("ae2.rei_jei_integration.has_encoded_ingredients", "Zvýrazněné prvky jsou již vyráběné");
        add("ae2.rei_jei_integration.missing_items", "Chybějící předměty budou přeskočeny");
        add("ae2.rei_jei_integration.will_craft", "Bude vyrábět nedostupné předměty");
        add("ae2.rei_jei_integration.ctrl_click_to_craft", "CTRL + kliknutím vyrobíte nedostupné položky");
        add("ae2.rei_jei_integration.requires_processing_mode", "Vyžaduje režim zpracování");
        add("ae2.rei_jei_integration.recipe_too_large", "Recept větší než 3x3");
        add("ae2.rei_jei_integration.incompatible_recipe", "Nekompatibilní recept");
        add("ae2.rei_jei_integration.missing_id", "Nepodařilo se identifikovat recept");
        add("ae2.rei_jei_integration.no_items", "Nebyly nalezeny žádné kompatibilní předměty");
        add("ae2.rei_jei_integration.no_output", "Recept nemá žádný výstup");

        // Advancements
        add("achievement.ae2.Root", "Applied Energistics");
        add("achievement.ae2.Root.desc",
                "Když truhla jednoduše nestačí. Získej měď pro zahájení tvého dobrodružství v AE2.");
        add("achievement.ae2.Compass", "Lovec meteoritů");
        add("achievement.ae2.Compass.desc", "Výroba Meteoritského kompasu");
        add("achievement.ae2.Presses", "Neznámá technologie");
        add("achievement.ae2.Presses.desc", "Najdi otisk procesoru");
        add("achievement.ae2.Charger", "Je čas na nabití!");
        add("achievement.ae2.Charger.desc", "Vyrob Nabíječ");
        add("achievement.ae2.ChargedQuartz", "Šokující");
        add("achievement.ae2.ChargedQuartz.desc", "Najdi Nabitý křemen");
        add("achievement.ae2.Fluix", "Nepřírodní");
        add("achievement.ae2.Fluix.desc", "Vyrob Fluixové krystaly");
        add("achievement.ae2.CrystalGrowthAccelerator", "Akcelerátor je porozumění");
        add("achievement.ae2.CrystalGrowthAccelerator.desc", "Vyrob Krystalický akcelerátor růstu");

        add("achievement.ae2.GlassCable", "Připojení Fluixové energie");
        add("achievement.ae2.GlassCable.desc", "Vyrob ME skleněný kabel");
        add("achievement.ae2.Facade", "Síťová estetika");
        add("achievement.ae2.Facade.desc", "Vyrob kabelovou fasádu");
        add("achievement.ae2.Controller", "Síťový rozvaděč");
        add("achievement.ae2.Controller.desc", "Vyrob Ovladač");
        add("achievement.ae2.Networking1", "Síťový učeň");
        add("achievement.ae2.Networking1.desc", "Dosáhni 8 kanálů za použití zařízení v síti.");
        add("achievement.ae2.Networking2", "Síťový inženýr");
        add("achievement.ae2.Networking2.desc", "Dosáhni 128 kanálů za použití zařízení v síti.");
        add("achievement.ae2.Networking3", "Síťový administrátor");
        add("achievement.ae2.Networking3.desc", "Dosáhni 2048 kanálů za použití zařízení v síti.");
        add("achievement.ae2.NetworkTool", "Síťová diagnostika");
        add("achievement.ae2.NetworkTool.desc", "Vyrob síťový nástroj");
        add("achievement.ae2.P2P", "Topologie sítí");
        add("achievement.ae2.P2P.desc", "Vyrob P2P most");
        add("achievement.ae2.QNB", "Kvantové tunelování");
        add("achievement.ae2.QNB.desc", "Vyrob kvantové spojení");
        add("achievement.ae2.Recursive", "Rekurzivní síťaření");
        add("achievement.ae2.Recursive.desc", "Umísti rozhraní na úložnou sběrnici.");

        add("achievement.ae2.StorageCell", "Lepší než truhly");
        add("achievement.ae2.StorageCell.desc", "Vyrob úložný článek");
        add("achievement.ae2.PortableCell", "Úložný Nomand");
        add("achievement.ae2.PortableCell.desc", "Vyrob přenosný článek");
        add("achievement.ae2.StorageBus", "Neomezený potenciál");
        add("achievement.ae2.StorageBus.desc", "Vyrob úložnou sběrnici");
        add("achievement.ae2.IOPort", "Promíchání úložných článků");
        add("achievement.ae2.IOPort.desc", "Vyrob IO přesun");
        add("achievement.ae2.SpatialIO", "Prostorová koordinace");
        add("achievement.ae2.SpatialIO.desc", "Vyrob prostorový IO přesun");
        add("achievement.ae2.SpatialIOExplorer", "Odvážně se tam vrhni");
        add("achievement.ae2.SpatialIOExplorer.desc", "Nech se uložit v prostorovém úložném článku");

        add("achievement.ae2.CraftingTerminal", "(Mnohem) větší stůl");
        add("achievement.ae2.CraftingTerminal.desc", "Vyrob Výrobní terminál");
        add("achievement.ae2.PatternTerminal", "Výrobní mistr");
        add("achievement.ae2.PatternTerminal.desc", "Vyrob Terminál schémat");
        add("achievement.ae2.CraftingCPU", "Výroba další generace");
        add("achievement.ae2.CraftingCPU.desc", "Vyrob výrobní jednotku");

        // Key bindings
        add("key.ae2.category", "Použitá energie 2");
        add("key.ae2.guide", "Otevřít návod pro položky");
        add("key.ae2.wireless_terminal", "Otevřít bezdrátový terminál");
        add("key.ae2.portable_item_cell", "Otevřít přenosnou položku buňky");
        add("key.ae2.portable_fluid_cell", "Otevřít přenosnou tekutou buňku");
        add("key.ae2.part_placement_opposite", "Umístit části na oponu");
        add("key.toggle_focus.desc", "Přepnout zaměření vyhledávacího pole");

        // Entities, dimension, deaths and statistics
        add("entity.ae2.tiny_tnt_primed", "Malý TNT primer");

        add("biome.ae2.spatial_storage", "Prostorové úložiště");
        add("dimension.ae2.spatial_storage", "Prostorové úložiště");

        add("death.attack.matter_cannon", "%1$s byl sestřelen %2$s");
        add("death.attack.matter_cannon.item", "%1$s byl sestřelen %2$s pomocí %3$s");

        add("stat.ae2.items_inserted", "Předměty přidány do ME úložiště");
        add("stat.ae2.items_extracted", "Předměty odebrány z ME úložiště");
    }
}
