package appeng.datagen.providers.localization.languages;

import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.datagen.providers.localization.AE2LanguageOrder;
import appeng.datagen.providers.localization.OrderedLanguageProvider;

public class ItalianLanguageProvider extends OrderedLanguageProvider {
    public ItalianLanguageProvider(PackOutput output) {
        super(output, AppEng.MOD_ID, "it_it", AE2LanguageOrder.ORDER);
    }

    @Override
    protected void addTranslations() {
        // Creative tabs
        add("gui.ae2.CreativeTab", "Energia Applicata 2");
        add("gui.ae2.CreativeTabFacades", "Applied Energistics 2 - Facciate");

        // Materials
        add("item.ae2.certus_quartz_crystal", "Cristallo di quarzo certus");
        add("item.ae2.charged_certus_quartz_crystal", "Cristallo di quarzo certus carico");
        add("item.ae2.certus_quartz_dust", "Polvere di quarzo certus");

        add("item.ae2.fluix_crystal", "Cristallo di Fluix");
        add("item.ae2.fluix_dust", "Polvere di Fluix");
        add("item.ae2.fluix_pearl", "Perla di Fluix");

        add("item.ae2.silicon", "Silicone");
        add("item.ae2.sky_dust", "Polvere di roccia del cielo");
        add("item.ae2.ender_dust", "Polvere d'omega");

        add("item.ae2.matter_ball", "Sfera di materia");
        add("item.ae2.singularity", "Singolarità");
        add("item.ae2.quantum_entangled_singularity", "Singolarità quantistico incrociato");

        add("item.ae2.formation_core", "Nucleo di formazione");
        add("item.ae2.annihilation_core", "Nucleo di annientamento");
        add("item.ae2.wireless_receiver", "Ricevitore wireless");
        add("item.ae2.wireless_booster", "Amplificatori wireless");

        // Inscriber presses, printed circuits and processors
        add("item.ae2.silicon_press", "Stampo di silicone per incisore");
        add("item.ae2.logic_processor_press", "Stampo di logica per incisore");
        add("item.ae2.calculation_processor_press", "Stampo di calcolo per incisore");
        add("item.ae2.engineering_processor_press", "Stampo di ingegneria per incisore");
        add("item.ae2.name_press", "Stampo di nomi per incisore");

        add("item.ae2.printed_silicon", "Silicone stampato");
        add("item.ae2.printed_logic_processor", "Circuito di logica stampato");
        add("item.ae2.printed_calculation_processor", "Circuito di calcolo stampato");
        add("item.ae2.printed_engineering_processor", "Circuito di ingegneria stampato");

        add("item.ae2.logic_processor", "Processore logico");
        add("item.ae2.calculation_processor", "Processore di calcolo");
        add("item.ae2.engineering_processor", "Processore di ingegneria");

        // Cables
        add("item.ae2.quartz_fiber", "Fibra quarzo");
        add("item.ae2.cable_anchor", "Ancoraggio per cavi");
        add("item.ae2.facade", "Facciata per cavo");
        add("block.ae2.cable_bus", "Cavo ME");

        add("item.ae2.fluix_glass_cable", "Fluix Cavo di vetro ME");
        add("item.ae2.black_glass_cable", "Nero Cavo di vetro ME");
        add("item.ae2.blue_glass_cable", "Blu Cavo di vetro ME");
        add("item.ae2.brown_glass_cable", "Marrone Cavo di vetro ME");
        add("item.ae2.cyan_glass_cable", "Ciano Cavo di vetro ME");
        add("item.ae2.gray_glass_cable", "Grigio Cavo di vetro ME");
        add("item.ae2.green_glass_cable", "Verde Cavo di vetro ME");
        add("item.ae2.light_blue_glass_cable", "Azzurro Cavo di vetro ME");
        add("item.ae2.light_gray_glass_cable", "Grigio Chiaro Cavo di vetro ME");
        add("item.ae2.lime_glass_cable", "Lime Cavo di vetro ME");
        add("item.ae2.magenta_glass_cable", "Magenta Cavo di vetro ME");
        add("item.ae2.orange_glass_cable", "Arancione Cavo di vetro ME");
        add("item.ae2.pink_glass_cable", "Rosa Cavo di vetro ME");
        add("item.ae2.purple_glass_cable", "Viola Cavo di vetro ME");
        add("item.ae2.red_glass_cable", "Rosso Cavo di vetro ME");
        add("item.ae2.white_glass_cable", "Bianco Cavo di vetro ME");
        add("item.ae2.yellow_glass_cable", "Giallo Cavo di vetro ME");

        add("item.ae2.fluix_covered_cable", "Fluix Cavo comperto ME");
        add("item.ae2.black_covered_cable", "Nero Cavo comperto ME");
        add("item.ae2.blue_covered_cable", "Blu Cavo comperto ME");
        add("item.ae2.brown_covered_cable", "Marrone Cavo comperto ME");
        add("item.ae2.cyan_covered_cable", "Ciano Cavo comperto ME");
        add("item.ae2.gray_covered_cable", "Grigio Cavo comperto ME");
        add("item.ae2.green_covered_cable", "Verde Cavo comperto ME");
        add("item.ae2.light_blue_covered_cable", "Azzurro Cavo comperto ME");
        add("item.ae2.light_gray_covered_cable", "Grigio Chiaro Cavo comperto ME");
        add("item.ae2.lime_covered_cable", "Lime Cavo comperto ME");
        add("item.ae2.magenta_covered_cable", "Magenta Cavo comperto ME");
        add("item.ae2.orange_covered_cable", "Arancione Cavo comperto ME");
        add("item.ae2.pink_covered_cable", "Rosa Cavo comperto ME");
        add("item.ae2.purple_covered_cable", "Viola Cavo comperto ME");
        add("item.ae2.red_covered_cable", "Rosso Cavo comperto ME");
        add("item.ae2.white_covered_cable", "Bianco Cavo comperto ME");
        add("item.ae2.yellow_covered_cable", "Giallo Cavo comperto ME");

        add("item.ae2.fluix_smart_cable", "Fluix Cavo intelligente ME");
        add("item.ae2.black_smart_cable", "Nero Cavo intelligente ME");
        add("item.ae2.blue_smart_cable", "Blu Cavo intelligente ME");
        add("item.ae2.brown_smart_cable", "Marrone Cavo intelligente ME");
        add("item.ae2.cyan_smart_cable", "Ciano Cavo intelligente ME");
        add("item.ae2.gray_smart_cable", "Grigio Cavo intelligente ME");
        add("item.ae2.green_smart_cable", "Verde Cavo intelligente ME");
        add("item.ae2.light_blue_smart_cable", "Azzurro Cavo intelligente ME");
        add("item.ae2.light_gray_smart_cable", "Grigio Chiaro Cavo intelligente ME");
        add("item.ae2.lime_smart_cable", "Lime Cavo intelligente ME");
        add("item.ae2.magenta_smart_cable", "Magenta Cavo intelligente ME");
        add("item.ae2.orange_smart_cable", "Arancione Cavo intelligente ME");
        add("item.ae2.pink_smart_cable", "Rosa Cavo intelligente ME");
        add("item.ae2.purple_smart_cable", "Viola Cavo intelligente ME");
        add("item.ae2.red_smart_cable", "Rosso Cavo intelligente ME");
        add("item.ae2.white_smart_cable", "Bianco Cavo intelligente ME");
        add("item.ae2.yellow_smart_cable", "Giallo Cavo intelligente ME");

        add("item.ae2.fluix_covered_dense_cable", "Fluix ME Dense Cavo Coperto");
        add("item.ae2.black_covered_dense_cable", "Cavo Coperto Con Denso Me Nero");
        add("item.ae2.blue_covered_dense_cable", "Cavo Coperto Con Denso Me Blu");
        add("item.ae2.brown_covered_dense_cable", "Marrone ME Dense Cavo Coperto");
        add("item.ae2.cyan_covered_dense_cable", "Cyan ME Dense Covered Cable");
        add("item.ae2.gray_covered_dense_cable", "Grigio ME Dense Cavo Coperto");
        add("item.ae2.green_covered_dense_cable", "Verde ME Dense Cavo Coperto");
        add("item.ae2.light_blue_covered_dense_cable", "Luce Blu ME Dense Cavo Coperto");
        add("item.ae2.light_gray_covered_dense_cable", "Grigio Chiaro ME Denso Coperto Cavo");
        add("item.ae2.lime_covered_dense_cable", "Cavo Coperto Lime ME Dense");
        add("item.ae2.magenta_covered_dense_cable", "Magenta ME Dense Cavo Coperto");
        add("item.ae2.orange_covered_dense_cable", "Arancione ME Dense Cavo Coperto");
        add("item.ae2.pink_covered_dense_cable", "Cavo Coperto Rosa Dense ME");
        add("item.ae2.purple_covered_dense_cable", "Cavo Coperto Purple Me Dense");
        add("item.ae2.red_covered_dense_cable", "Rosso ME Dense Cavo Coperto");
        add("item.ae2.white_covered_dense_cable", "Bianco ME Denso Cavo Coperto");
        add("item.ae2.yellow_covered_dense_cable", "Giallo ME Denso Cavo Coperto");

        add("item.ae2.fluix_smart_dense_cable", "Fluix Cavo denso ME");
        add("item.ae2.black_smart_dense_cable", "Nero Cavo denso ME");
        add("item.ae2.blue_smart_dense_cable", "Blu Cavo denso ME");
        add("item.ae2.brown_smart_dense_cable", "Marrone Cavo denso ME");
        add("item.ae2.cyan_smart_dense_cable", "Ciano Cavo denso ME");
        add("item.ae2.gray_smart_dense_cable", "Grigio Cavo denso ME");
        add("item.ae2.green_smart_dense_cable", "Verde Cavo denso ME");
        add("item.ae2.light_blue_smart_dense_cable", "Azzurro Cavo denso ME");
        add("item.ae2.light_gray_smart_dense_cable", "Grigio Chiaro Cavo denso ME");
        add("item.ae2.lime_smart_dense_cable", "Lime Cavo denso ME");
        add("item.ae2.magenta_smart_dense_cable", "Magenta Cavo denso ME");
        add("item.ae2.orange_smart_dense_cable", "Arancione Cavo denso ME");
        add("item.ae2.pink_smart_dense_cable", "Rosa Cavo denso ME");
        add("item.ae2.purple_smart_dense_cable", "Viola Cavo denso ME");
        add("item.ae2.red_smart_dense_cable", "Rosso Cavo denso ME");
        add("item.ae2.white_smart_dense_cable", "Bianco Cavo denso ME");
        add("item.ae2.yellow_smart_dense_cable", "Giallo Cavo denso ME");

        // Cable parts
        add("item.ae2.cable_energy_acceptor", "Accettatore di energia");
        add("item.ae2.cable_interface", "Interfaccia ME");
        add("item.ae2.cable_pattern_provider", "Fornitore Motivo ME");

        add("item.ae2.import_bus", "Bus importatore ME");
        add("item.ae2.export_bus", "Bus esportatore ME");
        add("item.ae2.storage_bus", "Bus di immagazzinaggio ME");
        add("item.ae2.toggle_bus", "Bus alternatore ME");
        add("item.ae2.inverted_toggle_bus", "Bus alternatore inverso ME");

        add("item.ae2.formation_plane", "Piano di formazione ME");
        add("item.ae2.annihilation_plane", "Piano annientatore ME");

        add("item.ae2.level_emitter", "Emettitore di pietrarossa ME");
        add("item.ae2.energy_level_emitter", "Emettitore Di Livello Di Energia Me");

        add("item.ae2.monitor", "Pannello illuminato chiaro");
        add("item.ae2.semi_dark_monitor", "Pannello illuminato");
        add("item.ae2.dark_monitor", "Pannello illuminato scuro");
        add("item.ae2.storage_monitor", "Monitor per deposito ME");
        add("item.ae2.conversion_monitor", "Monitor convertitore ME");

        add("item.ae2.terminal", "Terminale ME");
        add("item.ae2.crafting_terminal", "Terminale con banco da lavoro ME");
        add("item.ae2.pattern_encoding_terminal", "Terminale per modelli ME");
        add("item.ae2.pattern_access_terminal", "Terminale Di Accesso Pattern ME");

        add("item.ae2.me_p2p_tunnel", "Galleria P2P ME");
        add("item.ae2.item_p2p_tunnel", "Oggetto P2P Tunnel");
        add("item.ae2.fluid_p2p_tunnel", "Fluido P2P Tunnel");
        add("item.ae2.fe_p2p_tunnel", "FE P2P Tunnel");
        add("item.ae2.redstone_p2p_tunnel", "Pietrarossa P2P Tunnel");
        add("item.ae2.light_p2p_tunnel", "Luce P2P Tunnel");

        // Network blocks
        add("block.ae2.controller", "Controllore ME");
        add("block.ae2.drive", "Drive ME");
        add("block.ae2.chest", "Baule ME");
        add("block.ae2.interface", "Interfaccia ME");
        add("block.ae2.pattern_provider", "Interfaccia per modelli ME");
        add("block.ae2.io_port", "Porta IO ME");
        add("block.ae2.wireless_access_point", "Punto d'accesso wireless ME");

        add("block.ae2.quantum_ring", "Anello quantistico ME");
        add("block.ae2.quantum_link", "Camera di collegamento quantistico  ME");

        add("block.ae2.spatial_pylon", "Pilone per spazio");
        add("block.ae2.spatial_io_port", "Porta IO per spazio");
        add("block.ae2.spatial_anchor", "Ancoraggio Spaziale");

        add("block.ae2.energy_acceptor", "Accettatore di energia");
        add("block.ae2.energy_cell", "Cella di energia");
        add("block.ae2.dense_energy_cell", "Cella densa di energia");
        add("block.ae2.creative_energy_cell", "Cella creativa di energia");
        add("block.ae2.vibration_chamber", "Camera vibrante");
        add("block.ae2.crystal_resonance_generator", "Generatore Di Risonanza Cristallo");

        // Crafting CPU blocks
        add("block.ae2.crafting_unit", "Unità di fabbricazione");
        add("block.ae2.crafting_accelerator", "Unità co-processore per fabbricazione");
        add("block.ae2.crafting_monitor", "Monitor per fabbricazione");
        add("block.ae2.matrix_frame", "Struttura matrice");

        add("block.ae2.1k_crafting_storage", "Memoria di fabbricazione da 1k");
        add("block.ae2.4k_crafting_storage", "Memoria di fabbricazione da 4k");
        add("block.ae2.16k_crafting_storage", "Memoria di fabbricazione da 16k");
        add("block.ae2.64k_crafting_storage", "Memoria di fabbricazione da 64k");
        add("block.ae2.256k_crafting_storage", "Memoria di fabbricazione da 256k");

        // Machines
        add("block.ae2.inscriber", "Incisore");
        add("block.ae2.charger", "Caricatore");
        add("block.ae2.crank", "Manovella di legno");
        add("block.ae2.molecular_assembler", "Assemblatore moleculare");
        add("block.ae2.growth_accelerator", "Acceleratore di Crescita");
        add("block.ae2.condenser", "Condensatore di materia");
        add("block.ae2.cell_workbench", "Banco da lavoro per celle");

        // Storage components and cells
        add("item.ae2.cell_component_1k", "Componente per immagazzinaggio da 1k ME");
        add("item.ae2.cell_component_4k", "Componente per immagazzinaggio da 4k ME");
        add("item.ae2.cell_component_16k", "Componente per immagazzinaggio da 16k ME");
        add("item.ae2.cell_component_64k", "Componente per immagazzinaggio da 64k ME");
        add("item.ae2.cell_component_256k", "Componente per immagazzinaggio da 256k ME");

        add("item.ae2.item_cell_housing", "Custodia per cella ME");
        add("item.ae2.item_storage_cell_1k", "Cella di immagazzinaggio da 1k ME");
        add("item.ae2.item_storage_cell_4k", "Cella di immagazzinaggio da 4k ME");
        add("item.ae2.item_storage_cell_16k", "Cella di immagazzinaggio da 16k ME");
        add("item.ae2.item_storage_cell_64k", "Cella di immagazzinaggio da 64k ME");
        add("item.ae2.item_storage_cell_256k", "Cella di immagazzinaggio da 256k ME");

        add("item.ae2.fluid_cell_housing", "ME Fluid Cell Housing");
        add("item.ae2.fluid_storage_cell_1k", "1K ME Fluid Storage Cell");
        add("item.ae2.fluid_storage_cell_4k", "4K ME Fluid Storage Cell");
        add("item.ae2.fluid_storage_cell_16k", "Cellula Di Stoccaggio Fluido 16K ME");
        add("item.ae2.fluid_storage_cell_64k", "Cellula Di Stoccaggio Fluido 64K ME");
        add("item.ae2.fluid_storage_cell_256k", "Cellula Di Immagazzinamento Fluido 256K ME");

        add("item.ae2.portable_item_cell_1k", "Cella portabile");
        add("item.ae2.portable_item_cell_4k", "4K Portatile Oggetto Cella");
        add("item.ae2.portable_item_cell_16k", "Cella Di Oggetti Portatili 16K");
        add("item.ae2.portable_item_cell_64k", "Cella Di Oggetti Portatili 64K");
        add("item.ae2.portable_item_cell_256k", "256K Cella Di Oggetto Portatile");

        add("item.ae2.portable_fluid_cell_1k", "1K Cellula Fluido Portatile");
        add("item.ae2.portable_fluid_cell_4k", "4K Cellula Fluido Portatile");
        add("item.ae2.portable_fluid_cell_16k", "Cellula Fluido Portatile 16K");
        add("item.ae2.portable_fluid_cell_64k", "Cellula Fluido Portatile 64K");
        add("item.ae2.portable_fluid_cell_256k", "256K Cellula Fluido Portatile");

        add("item.ae2.spatial_cell_component_2", "Componente per spazio da 2³");
        add("item.ae2.spatial_cell_component_16", "Componente per spazio da 16³");
        add("item.ae2.spatial_cell_component_128", "Componente per spazio da 128³");
        add("item.ae2.spatial_storage_cell_2", "Cella di immagazzinaggio per spazio da 2³");
        add("item.ae2.spatial_storage_cell_16", "Cella di immagazzinaggio per spazio da 16³");
        add("item.ae2.spatial_storage_cell_128", "Cella di immagazzinaggio per spazio da 128³");

        add("item.ae2.creative_storage_cell", "Cella Di Stoccaggio Creativa ME");
        add("item.ae2.view_cell", "Cella olografica");

        // Upgrade cards
        add("item.ae2.basic_card", "Scheda base");
        add("item.ae2.advanced_card", "Scheda avanzata");

        add("item.ae2.redstone_card", "Sceda pietrarossa");
        add("item.ae2.capacity_card", "Sceda per capacità");
        add("item.ae2.void_card", "Scheda di distruzione eccessi");
        add("item.ae2.fuzzy_card", "Scheda vaga");
        add("item.ae2.speed_card", "Sceda acceleratore");
        add("item.ae2.inverter_card", "Scheda invertita");
        add("item.ae2.crafting_card", "Scheda di fabbricazione");
        add("item.ae2.equal_distribution_card", "Scheda di distribuzione equa");
        add("item.ae2.energy_card", "Scheda energetica");

        // Patterns
        add("item.ae2.blank_pattern", "Modello vuoto");
        add("item.ae2.crafting_pattern", "Modello per fabbricazione");
        add("item.ae2.processing_pattern", "Modelli in lavoro");
        add("item.ae2.smithing_table_pattern", "Smithing Table Pattern");
        add("item.ae2.stonecutting_pattern", "Modello Di Stonecutting");

        // Tools
        add("item.ae2.guide", "Guida");
        add("item.ae2.meteorite_compass", "Bussola per Meteoriti");
        add("item.ae2.memory_card", "Scheda per la memoria");
        add("item.ae2.network_tool", "Attrezzo per sistema");

        add("item.ae2.wireless_terminal", "Terminale wireless");
        add("item.ae2.wireless_crafting_terminal", "Terminale Di Creazione Wireless");

        add("item.ae2.charged_staff", "Bastone carico");
        add("item.ae2.entropy_manipulator", "Manipulatore di entropia");
        add("item.ae2.color_applicator", "Applicatore di colore");
        add("item.ae2.matter_cannon", "Cannone di materia");

        add("item.ae2.certus_quartz_wrench", "Chiave inglese di quarzo certus");
        add("item.ae2.certus_quartz_cutting_knife", "Coltello di quarzo certus");
        add("item.ae2.certus_quartz_sword", "Spada di quarzo certus");
        add("item.ae2.certus_quartz_shovel", "Pala di quarzo certus");
        add("item.ae2.certus_quartz_pickaxe", "Piccone di quarzo certus");
        add("item.ae2.certus_quartz_axe", "Ascia di quarzo certus");
        add("item.ae2.certus_quartz_hoe", "Zappa di quarzo certus");

        add("item.ae2.nether_quartz_wrench", "Chiave inglese di quarzo degli Inferi");
        add("item.ae2.nether_quartz_cutting_knife", "Coltello di quarzo degli Inferi");
        add("item.ae2.nether_quartz_sword", "Spada di quarzo degli Inferi");
        add("item.ae2.nether_quartz_shovel", "Pala di quarzo degli Inferi");
        add("item.ae2.nether_quartz_pickaxe", "Piccone di quarzo degli Inferi");
        add("item.ae2.nether_quartz_axe", "Ascia di quarzo degli Inferi");
        add("item.ae2.nether_quartz_hoe", "Zappa di quarzo degli Inferi");

        add("item.ae2.fluix_upgrade_smithing_template", "Aggiornamento Fluix");
        add("item.ae2.fluix_sword", "Fluix Sword");
        add("item.ae2.fluix_shovel", "Pala Fluix");
        add("item.ae2.fluix_pickaxe", "Fluix Pickaxe");
        add("item.ae2.fluix_axe", "Fluix Axe");
        add("item.ae2.fluix_hoe", "Fluix Hoe");

        // Paint balls
        add("item.ae2.black_paint_ball", "Nero Sfera di vernice");
        add("item.ae2.blue_paint_ball", "Blu Sfera di vernice");
        add("item.ae2.brown_paint_ball", "Marrone Sfera di vernice");
        add("item.ae2.cyan_paint_ball", "Ciano Sfera di vernice");
        add("item.ae2.gray_paint_ball", "Grigio Sfera di vernice");
        add("item.ae2.green_paint_ball", "Verde Sfera di vernice");
        add("item.ae2.light_blue_paint_ball", "Azzurro Sfera di vernice");
        add("item.ae2.light_gray_paint_ball", "Grigio Chiaro Sfera di vernice");
        add("item.ae2.lime_paint_ball", "Lime Sfera di vernice");
        add("item.ae2.magenta_paint_ball", "Magenta Sfera di vernice");
        add("item.ae2.orange_paint_ball", "Arancione Sfera di vernice");
        add("item.ae2.pink_paint_ball", "Rosa Sfera di vernice");
        add("item.ae2.purple_paint_ball", "Viola Sfera di vernice");
        add("item.ae2.red_paint_ball", "Rosso Sfera di vernice");
        add("item.ae2.white_paint_ball", "Bianco Sfera di vernice");
        add("item.ae2.yellow_paint_ball", "Giallo Sfera di vernice");

        add("item.ae2.black_lumen_paint_ball", "Nero Lumen Sfera di vernice");
        add("item.ae2.blue_lumen_paint_ball", "Blu Lumen Sfera di vernice");
        add("item.ae2.brown_lumen_paint_ball", "Marrone Lumen Sfera di vernice");
        add("item.ae2.cyan_lumen_paint_ball", "Ciano Lumen Sfera di vernice");
        add("item.ae2.gray_lumen_paint_ball", "Grigio Lumen Sfera di vernice");
        add("item.ae2.green_lumen_paint_ball", "Verde Lumen Sfera di vernice");
        add("item.ae2.light_blue_lumen_paint_ball", "Azzurro Lumen Sfera di vernice");
        add("item.ae2.light_gray_lumen_paint_ball", "Grigio Chiaro Lumen Sfera di vernice");
        add("item.ae2.lime_lumen_paint_ball", "Lime Lumen Sfera di vernice");
        add("item.ae2.magenta_lumen_paint_ball", "Magenta Lumen Sfera di vernice");
        add("item.ae2.orange_lumen_paint_ball", "Arancione Lumen Sfera di vernice");
        add("item.ae2.pink_lumen_paint_ball", "Rosa Lumen Sfera di vernice");
        add("item.ae2.purple_lumen_paint_ball", "Viola Lumen Sfera di vernice");
        add("item.ae2.red_lumen_paint_ball", "Rosso Lumen Sfera di vernice");
        add("item.ae2.white_lumen_paint_ball", "Bianco Lumen Sfera di vernice");
        add("item.ae2.yellow_lumen_paint_ball", "Giallo Lumen Sfera di vernice");

        // World blocks
        add("block.ae2.flawless_budding_quartz", "Quarzo di certus gemmante perfetto");
        add("block.ae2.flawed_budding_quartz", "Quarzo di certus gemmante imperfetto");
        add("block.ae2.chipped_budding_quartz", "Quarzo certus gemmante scheggiato");
        add("block.ae2.damaged_budding_quartz", "Quarzo di certus gemmante danneggiato");

        add("block.ae2.small_quartz_bud", "Gemma piccola di quarzo certus");
        add("block.ae2.medium_quartz_bud", "Germoglio medio di quarzo certus");
        add("block.ae2.large_quartz_bud", "Germoglio grande di quarzo certus");
        add("block.ae2.quartz_cluster", "Aggregato di quarzo certus");

        add("block.ae2.mysterious_cube", "Cubo misterioso");
        add("block.ae2.not_so_mysterious_cube", "Cubo poi non così misterioso");
        add("block.ae2.sky_stone_chest", "Baule di roccia del cielo");
        add("block.ae2.smooth_sky_stone_chest", "Baule di blocchi del cielo");
        add("block.ae2.sky_stone_tank", "Serbatoio di roccia del cielo");

        add("block.ae2.quartz_fixture", "Lanterna di quarzo carico");
        add("block.ae2.light_detector", "Lanterna rilevatore di luce");
        add("block.ae2.tiny_tnt", "Tritolo piccolo");
        add("block.ae2.paint", "Vernice");

        // Building blocks
        add("block.ae2.quartz_glass", "Vetro di quarzo");
        add("block.ae2.quartz_vibrant_glass", "Vetro di quarzo vibrante");

        add("block.ae2.fluix_block", "Blocco di fluix");
        add("block.ae2.fluix_slab", "Lastra di fluix");
        add("block.ae2.fluix_stairs", "Scalini di fluix");
        add("block.ae2.fluix_wall", "Parete di Fluix");

        add("block.ae2.quartz_block", "Blocco di quarzo certus");
        add("block.ae2.quartz_slab", "Lastra di quarzo certus");
        add("block.ae2.quartz_stairs", "Scalini di quarzo certus");
        add("block.ae2.quartz_wall", "Muretto di quarzo certus");

        add("block.ae2.cut_quartz_block", "Blocco di quarzo certus tagliato");
        add("block.ae2.cut_quartz_slab", "Lastra di quarzo certus tagliata");
        add("block.ae2.cut_quartz_stairs", "Scale di quarzo certus tagliate");
        add("block.ae2.cut_quartz_wall", "Muretto di quarzo certus tagliato");

        add("block.ae2.smooth_quartz_block", "Blocco di quarzo certus levigato");
        add("block.ae2.smooth_quartz_slab", "Lastra di quarzo certus levigato");
        add("block.ae2.smooth_quartz_stairs", "Scalini di quarzo certus levigato");
        add("block.ae2.smooth_quartz_wall", "Muretto di quarzo certus levigato");

        add("block.ae2.quartz_bricks", "Mattoni di quarzo certus");
        add("block.ae2.quartz_brick_slab", "Lastra di mattoni di quarzo certus");
        add("block.ae2.quartz_brick_stairs", "Scalini di mattoni di quarzo certus");
        add("block.ae2.quartz_brick_wall", "Muretto di mattoni di quarzo certus");

        add("block.ae2.chiseled_quartz_block", "Blocco di quarzo certus intagliato");
        add("block.ae2.chiseled_quartz_slab", "Lastra di quarzo certus cesellato");
        add("block.ae2.chiseled_quartz_stairs", "Scale di quarzo certus cesellato");
        add("block.ae2.chiseled_quartz_wall", "Muretto di quarzo certus cesellato");

        add("block.ae2.quartz_pillar", "Pilastro di quarzo certus");
        add("block.ae2.quartz_pillar_slab", "Lastra di pilastro di quarzo certus");
        add("block.ae2.quartz_pillar_stairs", "Scalini di pilastro di quarzo certus");
        add("block.ae2.quartz_pillar_wall", "Muretto di pilastro di quarzo certus");

        add("block.ae2.sky_stone_block", "Roccia del cielo");
        add("block.ae2.sky_stone_slab", "Lastra di roccia del cielo");
        add("block.ae2.sky_stone_stairs", "Scalini di roccia del cielo");
        add("block.ae2.sky_stone_wall", "Muretto di roccia del cielo");

        add("block.ae2.smooth_sky_stone_block", "Blocco di roccia del cielo");
        add("block.ae2.smooth_sky_stone_slab", "Lastra di blocco di roccia del cielo");
        add("block.ae2.smooth_sky_stone_stairs", "Scalini di blocco di roccia del cielo");
        add("block.ae2.smooth_sky_stone_wall", "Muretto di blocco di roccia del cielo");

        add("block.ae2.sky_stone_brick", "Roccia del cielo concia");
        add("block.ae2.sky_stone_brick_slab", "Lastra di mattoni di roccia del cielo");
        add("block.ae2.sky_stone_brick_stairs", "Scalini di mattoni di roccia del cielo");
        add("block.ae2.sky_stone_brick_wall", "Muretto di mattoni di roccia del cielo");

        add("block.ae2.sky_stone_small_brick", "Mattoni di roccia del cielo");
        add("block.ae2.sky_stone_small_brick_slab", "Lastra di mattoncini di roccia del cielo");
        add("block.ae2.sky_stone_small_brick_stairs", "Scalini di mattoncini di roccia del cielo");
        add("block.ae2.sky_stone_small_brick_wall", "Muretto di mattoncini di roccia del cielo");

        // Internal and development items
        add("item.ae2.missing_content", "Contenuto Mancante");
        add("item.ae2.wrapped_generic_stack", "Stack Generico Avvolto");

        add("item.ae2.debug_card", "Dev.DebugCard");
        add("item.ae2.debug_replicator_card", "Dev.ReplicatorCard");
        add("item.ae2.debug_eraser", "Dev.Gomma");
        add("item.ae2.debug_meteorite_placer", "Dev.MeteoritePlacer");

        add("block.ae2.debug_cube_gen", "Dev.CubeGen");
        add("block.ae2.debug_energy_gen", "Dev.EnergyGen");
        add("block.ae2.debug_item_gen", "Dev.ItemGen");
        add("block.ae2.debug_phantom_node", "Dev.PhantomNode");

        // GUI: screen titles
        add("gui.ae2.MEChest", "Baule ME");
        add("gui.ae2.Drive", "Drive ME");
        add("gui.ae2.Interface", "Interfaccia ME");
        add("gui.ae2.Interfaces", "Interfacce ME");
        add("gui.ae2.CraftingInterface", "Fornitore Motivo ME");
        add("gui.ae2.IOPort", "Porta IO ME");
        add("gui.ae2.Wireless", "Punto d'accesso wireless");
        add("gui.ae2.QuantumLinkChamber", "Camera di collegamento quantistico");

        add("gui.ae2.ImportBus", "Bus importatore ME");
        add("gui.ae2.ExportBus", "Bus esportatore ME");
        add("gui.ae2.IOBuses", "ME Bus importatore/esportatore");
        add("gui.ae2.StorageBus", "Bus di immagazzinaggio");
        add("gui.ae2.FormationPlane", "Piano di formazione");
        add("gui.ae2.LevelEmitter", "Emettitore di pietrarossa ME");
        add("gui.ae2.EnergyLevelEmitter", "Emettitore Di Livello Di Energia Me");

        add("gui.ae2.ImportBusFluids", "Bus importatore fluidi ME");
        add("gui.ae2.ExportBusFluids", "ME Fluid Export Bus");
        add("gui.ae2.StorageBusFluids", "Bus Di Stoccaggio Fluido");

        add("gui.ae2.Inscriber", "Incisore");
        add("gui.ae2.MolecularAssembler", "Assemblatore moleculare");
        add("gui.ae2.Condenser", "Condesatore di materia");
        add("gui.ae2.VibrationChamber", "Camera vibrante");
        add("gui.ae2.CellWorkbench", "Banco da lavoro per celle");
        add("gui.ae2.SkyChest", "Baule di roccia del cielo");
        add("gui.ae2.SpatialIOPort", "Porta IO per spazio");
        add("gui.ae2.SpatialAnchor", "Ancoraggio Spaziale");

        add("gui.ae2.Terminal", "Terminale");
        add("gui.ae2.CraftingTerminal", "Terminale con banco da lavoro");
        add("gui.ae2.PatternEncoding", "Codifica Modello");
        add("gui.ae2.PatternAccessTerminal", "Terminale di Accesso Modelli");
        add("gui.ae2.PatternAccessTerminalShort", "Terminale A. Modelli");
        add("gui.ae2.WirelessTerminal", "Terminale wireless");
        add("gui.ae2.WirelessTerminals", "Terminali Wireless");
        add("gui.ae2.PortableCell", "Cella portabile");
        add("gui.ae2.PortableCells", "Celle Portatili");
        add("gui.ae2.StorageCells", "Cella di immagazzinazione ME");

        add("gui.ae2.NetworkTool", "Attrezzo per sistema");
        add("gui.ae2.UpgradeToolbelt", "Aggiorna Cintura Strumenti");
        add("gui.ae2.QuartzCuttingKnife", "Coltello di quarzo");
        add("gui.ae2.QuartzTools", "Strumenti di quarzo");
        add("gui.ae2.Priority", "Priorità");
        add("gui.ae2.PriorityInsertionHint", "Inserimento: priorità maggiore prima");
        add("gui.ae2.PriorityExtractionHint", "Estrazione: priorità inferiore prima");

        // GUI: buttons and words used in several screens
        add("gui.ae2.Next", "Pros");
        add("gui.ae2.Start", "Inizia");
        add("gui.ae2.Cancel", "Cancella");
        add("gui.ae2.Suspend", "Sospendi");
        add("gui.ae2.Resume", "Riprendi");
        add("gui.ae2.Set", "Imposta");
        add("gui.ae2.Clean", "Pulisci");
        add("gui.ae2.Config", "Configurazioni");
        add("gui.ae2.Yes", "Si");
        add("gui.ae2.No", "No");
        add("gui.tooltips.ae2.On", "Acceso");
        add("gui.tooltips.ae2.Off", "Off");

        add("gui.ae2.And", "e");
        add("gui.ae2.Or", "o");
        add("gui.ae2.Of", "di");
        add("gui.ae2.With", "con");
        add("gui.ae2.Nothing", "Niente");
        add("gui.ae2.Empty", "Vuoto");
        add("gui.ae2.Blank", "Vuoto");
        add("gui.ae2.Deprecated", "Deprecato");
        add("gui.tooltips.ae2.NoSuchMessage", "Nessun Messaggio Simile");

        add("gui.ae2.Items", "Oggetti");
        add("gui.ae2.Fluids", "Fluidi");
        add("gui.ae2.Types", "Tipi");
        add("gui.ae2.Stored", "Immagazinato");
        add("gui.ae2.StoredItems", "Oggetti conservati");
        add("gui.ae2.StoredFluids", "Fluidi Conservati");
        add("gui.ae2.Stores", "Contiene");
        add("gui.tooltips.ae2.Amount", "Quantità: %d");

        add("gui.ae2.SelectAmount", "Seleziona quantità");
        add("gui.ae2.InvalidNumber", "Inserisci un numero o un'espressione matematica es. : 3*4");
        add("gui.ae2.NumberNonInteger", "Deve essere un numero intero");
        add("gui.ae2.NumberLessThanMinValue", "Inserisci un numero uguale o maggiore di %s");
        add("gui.ae2.NumberGreaterThanMaxValue", "Inserisci un numero uguale o minore di %s");

        add("gui.tooltips.ae2.LeftClick", "Click Sinistro");
        add("gui.tooltips.ae2.RightClick", "Click Destro");
        add("gui.tooltips.ae2.MiddleClick", "Clic Centrale");
        add("gui.tooltips.ae2.MouseButton", "%d Del Mouse");
        add("gui.tooltips.ae2.SetAction", "%s: Imposta %s");
        add("gui.tooltips.ae2.StoreAction", "%s: Negozio %s");
        add("gui.tooltips.ae2.ModifyAmountAction", "%s: Modifica Importo");
        add("gui.ae2.PressShiftForFullList", "Premi [Shift] per l'elenco completo");

        add("gui.tooltips.ae2.OpenGuide", "Apri Guida");
        add("gui.tooltips.ae2.OpenGuideDetail", "Ottieni aiuto dalla guida AE2");
        add("gui.tooltips.ae2.Clear", "Cancella");
        add("gui.tooltips.ae2.ClearSettings", "Cancella config/impostazioni");

        add("gui.tooltips.ae2.DurationFormatDays", "%sg");
        add("gui.tooltips.ae2.DurationFormatHours", "%sh");
        add("gui.tooltips.ae2.DurationFormatMinutes", "%sm");
        add("gui.tooltips.ae2.DurationFormatSeconds", "%ss");
        add("gui.ae2.ETAFormat", "HH:mm:ss");

        add("gui.tooltips.ae2.SideAny", "qualsiasi lato");
        add("gui.tooltips.ae2.SideTop", "top");
        add("gui.tooltips.ae2.SideBottom", "basso");
        add("gui.tooltips.ae2.SideFront", "frontale");
        add("gui.tooltips.ae2.SideBack", "indietro");
        add("gui.tooltips.ae2.SideLeft", "sinistra");
        add("gui.tooltips.ae2.SideRight", "destra");
        add("gui.tooltips.ae2.CanInsertFrom", "Puoi inserire da %s");
        add("gui.tooltips.ae2.CanExtractFrom", "Può estrarre da %s");

        add("gui.ae2.units.appliedenergistics", "AE");
        add("gui.ae2.units.fe", "FE");
        add("gui.tooltips.ae2.PowerUnits", "Unità di elettricità");

        add("gui.ae2.Fluix", "Fluix");
        add("gui.ae2.Lumen", "Lumen");
        add("gui.ae2.Black", "Nero");
        add("gui.ae2.Blue", "Blu");
        add("gui.ae2.Brown", "Marrone");
        add("gui.ae2.Cyan", "Ciano");
        add("gui.ae2.Gray", "Grigio");
        add("gui.ae2.Green", "Verde");
        add("gui.ae2.LightBlue", "Azzurro");
        add("gui.ae2.LightGray", "Grigio Chiaro");
        add("gui.ae2.Lime", "Lime");
        add("gui.ae2.Magenta", "Magenta");
        add("gui.ae2.Orange", "Arancione");
        add("gui.ae2.Pink", "Rosa");
        add("gui.ae2.Purple", "Viola");
        add("gui.ae2.Red", "Rosso");
        add("gui.ae2.White", "Bianco");
        add("gui.ae2.Yellow", "Giallo");

        // GUI: settings buttons
        add("gui.tooltips.ae2.RedstoneMode", "Modalità pietrarossa");
        add("gui.tooltips.ae2.AlwaysActive", "Sempre attivo");
        add("gui.tooltips.ae2.ActiveWithoutSignal", "Attivo senza segnale");
        add("gui.tooltips.ae2.ActiveWithSignal", "Attivo con segnale");
        add("gui.tooltips.ae2.ActiveOnPulse", "Attivo una volta per impulso");

        add("gui.tooltips.ae2.LevelType", "Tipo di livello");
        add("gui.tooltips.ae2.LevelType_Item", "Oggetti");
        add("gui.tooltips.ae2.LevelType_Energy", "Energia");
        add("gui.tooltips.ae2.EmitLevelsBelow", "Emetti quando il livello è minore o uguale al limite.");
        add("gui.tooltips.ae2.EmitLevelAbove", "Emetti quando il livello è sopra al limite.");

        add("gui.tooltips.ae2.EmitterMode", "Modalità pietrarossa per fabbricazione");
        add("gui.tooltips.ae2.CraftViaRedstone", "Emette pietrarossa per fabbricare oggetto.");
        add("gui.tooltips.ae2.EmitWhenCrafting", "Emette pietrarossa mentre fabbrica oggetto.");

        add("gui.tooltips.ae2.Craft", "Funzionalità fabbricazione");
        add("gui.tooltips.ae2.CraftOnly", "Non usare oggetti immagazinati, fabbricali quando esporta oggetti.");
        add("gui.tooltips.ae2.CraftEither", "Usa oggetti immagazinati, o fabbrica gli oggetti quando esporta.");

        add("gui.tooltips.ae2.FuzzyMode", "Confronto vago");
        add("gui.tooltips.ae2.FZIgnoreAll", "Abbina qualunque");
        add("gui.tooltips.ae2.FZPercent_25", "Dividi il danno al 25%");
        add("gui.tooltips.ae2.FZPercent_50", "Dividi il danno al 50%");
        add("gui.tooltips.ae2.FZPercent_75", "Dividi il danno al 75%");
        add("gui.tooltips.ae2.FZPercent_99", "Dividi Oggetti Danneggiati");

        add("gui.tooltips.ae2.IOMode", "Modalità entrata/uscita");
        add("gui.tooltips.ae2.Read", "Estrai solo");
        add("gui.tooltips.ae2.Write", "Inserisci solo");
        add("gui.tooltips.ae2.ReadWrite", "Bi-Direzionale");

        add("gui.tooltips.ae2.FilterOnExtract", "Operazioni Filtrate");
        add("gui.tooltips.ae2.FilterOnExtractEnabled", "Filtro su inserto ed estratto.");
        add("gui.tooltips.ae2.FilterOnExtractDisabled", "Filtro solo su inserimento.");

        add("gui.tooltips.ae2.ReportInaccessibleItems", "Riporta oggetti inaccessibili");
        add("gui.tooltips.ae2.ReportInaccessibleItemsYes",
                "Si: gli oggetti che non possono essere estratti sono visibili.");
        add("gui.tooltips.ae2.ReportInaccessibleItemsNo", "No: Solo oggetti estrabili sono visibili.");
        add("gui.tooltips.ae2.ReportInaccessibleFluids", "Segnala Fluidi Inaccessibili");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsYes",
                "Sì: I liquidi che non possono essere estratti saranno visibili.");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsNo", "No: Saranno visibili solo i fluidi estraibili.");

        add("gui.tooltips.ae2.PartitionStorage", "Divisione del deposito");
        add("gui.tooltips.ae2.PartitionStorageHint", "Configura divisione basato sugli oggetti depositati ora.");
        add("gui.ae2.CopyMode", "Modalità copia");
        add("gui.ae2.CopyModeDesc",
                "Controlla se il contenuto del pannello di configurazione è vuoto quando rimuovi la cella.");

        add("gui.tooltips.ae2.BlockPlacement", "Piazzamento di blocco");
        add("gui.tooltips.ae2.BlockPlacementYes", "I blocchi saranno piazzati come blocco.");
        add("gui.tooltips.ae2.BlockPlacementNo", "I blocchi saranno fatti cadere come oggetti.");

        add("gui.tooltips.ae2.SchedulingMode", "Modalità Di Pianificazione");
        add("gui.tooltips.ae2.SchedulingModeDefault",
                "Esporta il primo elemento fino a quando la rete non è vuota, quindi prova i successivi.");
        add("gui.tooltips.ae2.SchedulingModeRoundRobin", "Esporta usando la modalità robin tonda.");
        add("gui.tooltips.ae2.SchedulingModeRandom", "Esporta elementi in modalità casuale.");

        add("gui.tooltips.ae2.InterfaceBlockingMode", "Modalità bloccando");
        add("gui.tooltips.ae2.Blocking", "Non usare oggetti fabbricati se l'inventario contiene gli oggetti.");
        add("gui.tooltips.ae2.NonBlocking", "Ignora il contenuto dell'inventario.");
        add("gui.tooltips.ae2.InterfaceCraftingMode", "Modalità fabbricazione");
        add("gui.tooltips.ae2.InterfaceSetStockAmount", "Imposta l'importo a magazzino");

        add("gui.tooltips.ae2.LockCraftingMode", "Blocca Crafting");
        add("gui.tooltips.ae2.LockCraftingModeNone", "Mai");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneHigh", "Con segnale di redstone");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneLow", "Senza segnale di redstone");
        add("gui.tooltips.ae2.LockCraftingUntilRedstonePulse",
                "Fino a quando non viene ricevuto l'impulso di redstone");
        add("gui.tooltips.ae2.LockCraftingUntilResultReturned",
                "Fino a quando non viene restituito il risultato di creazione primaria");
        add("gui.ae2.CraftingLockIsLocked", "La creazione è bloccata");
        add("gui.ae2.CraftingLockIsUnlocked", "Creazione sbloccata");

        add("gui.tooltips.ae2.TransferDirection", "Trasferisci direzione");
        add("gui.tooltips.ae2.TransferToStorageCell", "Trasferisci data alla Cella di immagazzinaggio");
        add("gui.tooltips.ae2.TransferToNetwork", "Trasferisci data al Sistema");

        add("gui.tooltips.ae2.OperationMode", "Modalità operazione");
        add("gui.tooltips.ae2.MoveWhenEmpty", "Muovi a uscita quando vuoto.");
        add("gui.tooltips.ae2.MoveWhenWorkIsDone", "Muovi a uscita quando il lavoro è finito.");
        add("gui.tooltips.ae2.MoveWhenFull", "Muovi a uscita quando pieno.");

        add("gui.tooltips.ae2.CondenserOutput", "Condensatore ME - Uscita");
        add("gui.tooltips.ae2.Trash", "Distruggi oggetti");
        add("gui.tooltips.ae2.MatterBalls", "Condensa in Sfere di materia\n%s per oggetto");
        add("gui.tooltips.ae2.Singularity", "Condensa in Singolarità\n%s per oggetto");

        add("gui.tooltips.ae2.InscriberSideness", "Modalità Accesso Automazione");
        add("gui.tooltips.ae2.InscriberSidenessSeparate",
                "L'automazione può accedere a slot da lati specifici. Gli slot superiori e inferiori possono essere estratti.");
        add("gui.tooltips.ae2.InscriberSidenessCombined",
                "L'automazione può accedere a qualsiasi slot da qualsiasi lato. Gli slot di input non possono essere estratti.");
        add("gui.tooltips.ae2.AutoExport", "Esportazione automatica");
        add("gui.tooltips.ae2.AutoExportOn",
                "Gli elementi prodotti verranno esportati automaticamente attraverso qualsiasi lato di estrazione.");
        add("gui.tooltips.ae2.AutoExportOff", "Materiali prodotti non esportati automaticamente.");
        add("gui.tooltips.ae2.InscriberBufferSize", "Dimensione Stack Slot Input");
        add("gui.tooltips.ae2.InscriberBufferHigh", "Pila a 64");
        add("gui.tooltips.ae2.InscriberBufferLow", "Pila a 4");
        add("gui.tooltips.ae2.InscriberBufferVeryLow", "Pila a 1");

        add("gui.tooltips.ae2.OverlayMode", "Overlay Mode");
        add("gui.tooltips.ae2.OverlayModeYes", "Mostra l'area caricata all'interno del mondo.");
        add("gui.tooltips.ae2.OverlayModeNo", "L'area caricata è nascosta.");

        add("gui.ae2.TransparentFacades", "Facciate trasparenti");
        add("gui.ae2.TransparentFacadesHint",
                "Controlla la visibilità della facciata con un Attrezzo per sistema a portata di mano.");

        // GUI: terminals
        add("gui.tooltips.ae2.SortBy", "Ordina per");
        add("gui.tooltips.ae2.ItemName", "Nome dell'oggetto");
        add("gui.tooltips.ae2.NumberOfItems", "numero di oggetti");
        add("gui.tooltips.ae2.Mod", "Mod");
        add("gui.tooltips.ae2.SortOrder", "Modifica ordine");
        add("gui.tooltips.ae2.Ascending", "Ascendente");
        add("gui.tooltips.ae2.Descending", "Decrescente");

        add("gui.tooltips.ae2.View", "Vedi");
        add("gui.tooltips.ae2.StoredItems", "Oggetti depositati");
        add("gui.tooltips.ae2.StoredCraftable", "Immagazinati / Fabbricabili");
        add("gui.tooltips.ae2.Craftable", "Fabbricabile");
        add("gui.tooltips.ae2.TypeFilter", "Tipi Di Filtro");
        add("gui.ae2.ConfigureVisibleTypes", "Configura Tipi Visibili");
        add("gui.ae2.ConfigureImportedTypes", "Configura Tipi Importati");
        add("gui.ae2.TerminalViewCellsTooltip", "Visualizza Celle");

        add("gui.tooltips.ae2.TerminalStyle", "Stile terminale");
        add("gui.tooltips.ae2.TerminalStyle_Small", "Terminale centrato piccolo");
        add("gui.tooltips.ae2.TerminalStyle_Medium", "Terminale Centrato Medio");
        add("gui.tooltips.ae2.TerminalStyle_Tall", "Terminale centrato grande");
        add("gui.tooltips.ae2.TerminalStyle_Full", "Terminale Altezza Piena");

        add("gui.ae2.TerminalSettingsTitle", "Impostazioni Del Terminale");
        add("gui.tooltips.ae2.TerminalSettings", "Impostazioni Del Terminale");
        add("gui.ae2.TerminalSettingsPinAutoCraftedItems", "Pin oggetti auto-creati alla prima riga");
        add("gui.ae2.TerminalSettingsNotifyForFinishedJobs",
                "Notifica i lavori di creazione finiti (richiede terminale wireless)");
        add("gui.ae2.TerminalSettingsClearGridOnClose",
                "Cancella automaticamente la griglia del terminale alla chiusura (se applicabile)");

        add("gui.ae2.SearchPlaceholder", "Cerca...");
        add("gui.ae2.SearchTooltip", "Cerca nel nome");
        add("gui.ae2.SearchTooltipModId", "Usa @ per cercare mod (@ae2)");
        add("gui.ae2.SearchTooltipItemId", "Usa * per cercare per id (*cell)");
        add("gui.ae2.SearchTooltipTag", "Usa # per cercare per tag (#ingot)");
        add("gui.ae2.SearchTooltipToolTips", "Usa $ per cercare nei suggerimenti ($looting)");

        add("gui.ae2.SearchSettingsTitle", "Modalità ricerca");
        add("gui.tooltips.ae2.SearchSettingsTooltip", "Mostra Impostazioni Di Ricerca");
        add("gui.ae2.SearchSettingsUseInternalSearch", "Usa AE");
        add("gui.ae2.SearchSettingsUseExternalSearch", "Usa %s");
        add("gui.ae2.SearchSettingsAutoFocus", "Focus automatico aperto");
        add("gui.ae2.SearchSettingsRememberSearch", "Ricorda l'ultima ricerca");
        add("gui.ae2.SearchSettingsClearExternal", "Cancella ricerca %s all'apertura");
        add("gui.ae2.SearchSettingsSyncWithExternal", "Sincronizza con la ricerca %s");
        add("gui.ae2.SearchSettingsReplaceWithExternal", "Sostituisci con la ricerca %s");

        add("gui.tooltips.ae2.FilterMode", "Modalità Filtro Ricerca");
        add("gui.tooltips.ae2.FilterModeClear", "Chiaro su ogni apertura.");
        add("gui.tooltips.ae2.FilterModeKeep", "Ripristina il filtro di ricerca precedente.");
        add("gui.tooltips.ae2.InventoryTweaks", "Tweaks Inventario");
        add("gui.tooltips.ae2.TrashController", "Cancella via Shift / cliccando SPAZIO.");

        add("gui.tooltips.ae2.StoredAmount", "Archiviato: %s");
        add("gui.tooltips.ae2.RequestableAmount", "Richiestabile: %s");
        add("gui.tooltips.ae2.Serial", "Seriale: %d");
        add("gui.ae2.ShowingOf", "Mostrando %d di %d");

        add("gui.tooltips.ae2.Stash", "Oggetti immagazinati");
        add("gui.tooltips.ae2.StashDesc", "Manda gli oggetti sulla griglia di fabbricazione nel deposito del sistema.");
        add("gui.tooltips.ae2.StashToPlayer", "Prendi Oggetti");
        add("gui.tooltips.ae2.StashToPlayerDesc",
                "Restituisce gli oggetti sulla griglia di creazione all'inventario del giocatore.");

        add("gui.tooltips.ae2.InterfaceTerminalDisplayMode", "Modalità Di Visualizzazione");
        add("gui.tooltips.ae2.ShowAllProviders", "Mostra tutti i fornitori di modelli");
        add("gui.tooltips.ae2.ShowVisibleProviders", "Mostra i fornitori di modelli visibili");
        add("gui.tooltips.ae2.ShowNonFullProviders", "Mostra i fornitori di modelli visibili con slot vuoti");
        add("gui.ae2.PatternAccessTerminalHint", "Mostra o nascondi Terminale di accesso modelli.");
        add("gui.ae2.AttachedTo", "Allegato a: %s");
        add("gui.ae2.Unattached", "Scollegato");
        add("gui.ae2.AdjacentToDifferentMachines", "Adiacente a diverse macchine");

        // GUI: autocrafting
        add("gui.ae2.AutoCrafting", "Auto-Crafting");
        add("gui.ae2.CraftingPlan", "Piano di fabbricazione - %s");
        add("gui.ae2.PartialPlan", "Piano Parziale (Mancano materiali)");
        add("gui.ae2.CraftingStatus", "Stato della fabbricazione");
        add("gui.ae2.CraftingCPUs", "Cpu Di Creazione");
        add("gui.ae2.CPUs", "CPU");
        add("gui.ae2.SelectedCraftingCPU", "CPU di fabbricazione: %s");
        add("gui.ae2.NoCraftingCPUs", "Nessuna CPU di fabbricazione è disponibile");
        add("gui.ae2.NoCraftingJobs", "Nessuna fabbricazione attiva");
        add("gui.ae2.Automatic", "Automatico");

        add("gui.ae2.CalculatingWait", "Calcolando, aspettare...");
        add("gui.ae2.BytesUsed", "%s Bytes usati");
        add("gui.ae2.ConfirmCraftCpuStatus", "Deposito: %s : Co Processore: %s");
        add("gui.ae2.ConfirmCraftNoCpu", "Deposito: N/A : Co Processore: N/A");

        add("gui.ae2.FromStorage", "Avviabile: %s");
        add("gui.ae2.Missing", "Manca: %s");
        add("gui.ae2.ToCraft", "a essere fabbricato: %s");
        add("gui.ae2.Crafting", "Fabbricazione: %s");
        add("gui.ae2.Scheduled", "Programmato: %s");

        add("gui.tooltips.ae2.CpuSelectionMode", "Modalità Di Selezione Automatica Cpu");
        add("gui.tooltips.ae2.CpuSelectionModeAny", "Per richieste da parte di giocatori o automazione");
        add("gui.tooltips.ae2.CpuSelectionModePlayersOnly", "Solo per le richieste dei giocatori");
        add("gui.tooltips.ae2.CpuSelectionModeAutomationOnly", "Solo per richieste di automazione");

        add("gui.tooltips.ae2.CpuStatusStorage", "Archivio %s");
        add("gui.tooltips.ae2.CpuStatusCoProcessor", "Co-Processore %s");
        add("gui.tooltips.ae2.CpuStatusCoProcessors", "Co-processori %s");
        add("gui.tooltips.ae2.CpuStatusCrafting", "Creazione %s");
        add("gui.tooltips.ae2.CpuStatusCraftedIn", "Creato %s in %s");

        add("gui.ae2.CraftErrorIncompletePlan", "Non è possibile presentare un piano incompleto.");
        add("gui.ae2.CraftErrorMissingIngredient", "Alcuni ingredienti non possono essere estratti dalla rete.");
        add("gui.ae2.CraftErrorCpuBusy", "La CPU selezionata sta già lavorando su un altro lavoro.");
        add("gui.ae2.CraftErrorCpuOffline", "La CPU selezionata è fuori rete.");
        add("gui.ae2.CraftErrorCpuTooSmall", "La CPU selezionata non dispone di spazio sufficiente.");
        add("gui.ae2.CraftErrorNoCpuFound", "Non ci sono CPU di creazione sulla rete.");
        add("gui.ae2.CraftErrorNoSuitableCpu", "Nessuna delle CPU artigianali è adatta a questo lavoro.");
        add("gui.ae2.CraftErrorNoSuitableCpuBusy", "%d occupato");
        add("gui.ae2.CraftErrorNoSuitableCpuOffline", "%d offline");
        add("gui.ae2.CraftErrorNoSuitableCpuTooSmall", "%d troppo piccolo");
        add("gui.ae2.CraftErrorNoSuitableCpuExcluded", "%d escluso");
        add("gui.ae2.CraftErrorReplan", "Ripianifica");
        add("gui.ae2.CraftErrorRetry", "Riprova");

        add("gui.ae2.ToastCraftingJobFinishedTitle", "Auto-Creazione Completata");
        add("gui.ae2.ToastCraftingJobFinishedText", "%d %s");

        add("gui.tooltips.ae2.CpuStatusSuspended", "Sospeso");

        // GUI: patterns
        add("gui.ae2.Patterns", "Modelli");
        add("gui.ae2.CraftingPattern", "Modelli Di Creazione");
        add("gui.ae2.ProcessingPattern", "Modelli in lavoro");
        add("gui.ae2.SmithingTablePattern", "Modelli Tavolo Smithing");
        add("gui.ae2.StonecuttingPattern", "Modelli Di Stonecutting");
        add("gui.ae2.Encoded", "Codificato");
        add("gui.ae2.InvalidPattern", "Modello invalido");

        add("gui.ae2.Crafts", "Fabbrica");
        add("gui.ae2.Produces", "Crea");
        add("gui.ae2.PatternTooltipSubstitutions", "Sostituisce elementi alternativi");
        add("gui.ae2.PatternTooltipFluidSubstitutions", "Utilizza direttamente fluidi");

        add("gui.tooltips.ae2.Encode", "Codifica modello");
        add("gui.tooltips.ae2.EncodeDescription",
                "Iscrivi il modello scritto nel modello codificato corrente, o in un modello vuoto avviabile.");
        add("gui.tooltips.ae2.CycleProcessingOutput", "Output Del Ciclo");
        add("gui.tooltips.ae2.CycleProcessingOutputTooltip", "Cambia l'output primario di questo modello");

        add("gui.ae2.PatternEncoding.primary_processing_result_tooltip", "Risultato di lavorazione primario");
        add("gui.ae2.PatternEncoding.primary_processing_result_hint",
                "Può essere richiesto tramite il sistema di fabbricazione automatizzato.");
        add("gui.ae2.PatternEncoding.secondary_processing_result_tooltip", "Risultato di lavorazione secondario");
        add("gui.ae2.PatternEncoding.secondary_processing_result_hint",
                "Non può essere richiesto direttamente tramite il sistema di creazione automatica, ma sarà utilizzato prima di archiviare gli oggetti in ricette multi-passo.");

        add("gui.tooltips.ae2.SubstitutionsOn", "Sostituzione attivata");
        add("gui.tooltips.ae2.SubstitutionsDescEnabled", "Fare clic per evitare elementi alternativi nella ricetta.");
        add("gui.tooltips.ae2.SubstitutionsOff", "Sostituzione disattivata");
        add("gui.tooltips.ae2.SubstitutionsDescDisabled",
                "Fare clic per consentire elementi alternativi nella ricetta.");
        add("gui.tooltips.ae2.FluidSubstitutions", "Sostituzioni Fluide");
        add("gui.tooltips.ae2.FluidSubstitutionsDescEnabled",
                "Prova a usare fluidi al posto degli oggetti.\nGli ingredienti sostituibili sono marcati in verde.");
        add("gui.tooltips.ae2.FluidSubstitutionsDescDisabled", "Non usare fluidi.");

        add("gui.ae2.ReturnInventory", "Inventario di restituzione");

        // GUI: storage cells and upgrades
        add("gui.ae2.MENetworkStorage", "Archiviazione della rete ME");
        add("gui.ae2.ExternalStorage", "Memoria Esterna (%s)");
        add("gui.ae2.CantStoreItems", "Impossibile memorizzare i contenuti!");
        add("gui.ae2.CantFitInsideStorageCell", "Questa voce non si adatta ad altre celle di stoccaggio");
        add("gui.ae2.IncompatibleWithCell", "Incompatibile con la cella");

        add("gui.ae2.Partitioned", "Suddiviso");
        add("gui.ae2.Included", "Incluso");
        add("gui.ae2.Excluded", "Escluso");
        add("gui.ae2.Precise", "Preciso");
        add("gui.ae2.Fuzzy", "Vago");

        add("gui.ae2.Unformatted", "Non Formattato");
        add("gui.ae2.SerialNumber", "Numero Seriale: %s");
        add("gui.ae2.StoredSize", "Grandezza immagazzinata");
        add("gui.ae2.SpatialCapacity", "Capacità: %dx%dx%d");

        add("gui.ae2.StorageCellTooltipUpgrades", "Aggiornamenti:");
        add("gui.ae2.CompatibleUpgrades", "Aggiornamenti Compatibili:");
        add("gui.ae2.CompatibleUpgrade", "%s (%s)");
        add("gui.tooltips.ae2.SupportedBy", "Supportato da:");

        // GUI: network, energy, wireless and spatial IO
        add("gui.ae2.NetworkDetails", "Dettagli del sistema");
        add("gui.ae2.ChannelEnergyDrain", "Prosciugamento Passivo Del Canale: %s");
        add("gui.ae2.EnergyDrain", "Uso passivo di energia: %s");
        add("gui.ae2.EnergyGenerationCapacity", "Capacità Di Generazione: %s");
        add("gui.ae2.PowerInputRate", "Generazione di energia: %s");
        add("gui.ae2.PowerUsageRate", "Uso di energia: %s");
        add("gui.ae2.StoredEnergy", "Energia conservata");
        add("gui.ae2.Installed", "Installato: %s");
        add("gui.ae2.NoChannel", "Canale Mancante");
        add("gui.ae2.OutOfPower", "Fuori potenza");

        add("gui.ae2.Linked", "Collegato");
        add("gui.ae2.Unlinked", "Non collegato");
        add("gui.ae2.WirelessRange", "Raggio: %s m");
        add("gui.tooltips.ae2.LinkWirelessTerminal", "Collega i terminali wireless qui");
        add("gui.tooltips.ae2.PlaceWirelessBooster", "Aumenta l'intervallo con i potenziatori wireless");
        add("gui.ae2.InvalidSingularity", "Singolarità invalida");

        add("gui.ae2.StoredPower", "Energia immagazzinata: %s");
        add("gui.ae2.MaxPower", "Energia massima: %s");
        add("gui.ae2.RequiredPower", "Energia richiesta: %s");
        add("gui.ae2.Efficiency", "Efficienza: %s%%");
        add("gui.ae2.SCSSize", "Dimensione SCS: %sx%sx%s");
        add("gui.ae2.SCSInvalid", "Dimensione SCS: Non Valido");

        add("gui.ae2.SpatialAnchorStatistics", "Statistiche Di Rete");
        add("gui.ae2.SpatialAnchorUsedPower", "Uso di energia: %s");
        add("gui.ae2.SpatialAnchorLoadedChunks", "Pezzi caricati: %s");
        add("gui.ae2.SpatialAnchorAll", "Spanning: %d chunks in %d worlds");
        add("gui.ae2.SpatialAnchorAllLoaded", "Caricamento: %d chunks in %d worlds");

        // Item tooltips and recipe hints
        add("gui.ae2.MysteriousQuote", "\"Attraverso gli altri diventiamo noi stessi.\"");
        add("gui.ae2.NotSoMysteriousQuote", "\"Finora, non importa quanto vicino.\"");
        add("gui.tooltips.ae2.DoesntDespawn", "Questo oggetto non scomparirà (de-spawn).");

        add("gui.ae2.CanBeEnchanted", "Può essere incantato");
        add("gui.ae2.IncreasedEnergyUseFromEnchants", "Gli incantamenti aumentano l'uso di energia");
        add("gui.ae2.IntrinsicEnchant", "Ha sempre almeno %s");
        add("gui.ae2.TankBucketCapacity", "Può memorizzare fino ad %d secchi");
        add("gui.ae2.TankAmount", "Importo: %d");
        add("gui.ae2.TankCapacity", "Capacità: %d");

        add("gui.ae2.Facade", "Facciata (%s)");
        add("gui.ae2.FacadeCrafting", "Fabbricazione di facciate");
        add("gui.ae2.PutAFluixBlock", "Metti qui un Blocco di Fluix");
        add("gui.ae2.PutAQuartzTool", "Metti qui un'arma o uno strumento di quarzo");

        add("gui.ae2.P2PAttunementEnergy", "Stoccaggio Di Energia Portatile (Accumuli)");
        add("gui.ae2.P2PAttunementFluid", "Stoccaggio Portatile Di Fluido (Serbatoi, Secchi)");
        add("gui.ae2.OCTunnel", "OpenComputers");
        add("gui.ae2.PressureTunnel", "Pressione");

        add("gui.ae2.InWorldCrafting", "AE2 Fabbricazione nel mondo");
        add("gui.ae2.CertusQuartzObtain",
                "Il quarzo di Certus è coltivato dai vari blocchi di quarzo di Budding Certus, che possono essere trovati in meteore o realizzati con blocchi di quarzo di Certus regolari.");
        add("gui.ae2.inWorldCraftingPresses",
                "Le Presse Artigianali si ottengono rompendo un Cubo Misterioso. I misteriosi cubi sono al centro dei meteoriti che si trovano in tutto il mondo. Possono essere situati utilizzando una bussola meteorita.");
        add("gui.ae2.inWorldSingularity",
                "Per creare butta 1 Singolarità e 1 Polvere d'omega e causa un esplosione presso gli oggetti.");
        add("gui.ae2.TransformTypeExplode", "Esplode");
        add("gui.ae2.TransformTypeThrowInFluid", "Lancia in %s");

        add("gui.ae2.OfSecondOutput", "%1$d%% Cambia per output secondario.");
        add("gui.ae2.NoSecondOutput", "Nessun output secondario");
        add("gui.ae2.MultipleOutputs", "%1$d%% secondo, %2$d%% terzo output.");

        // Chat and action bar messages
        add("chat.ae2.LoadedSettings", "Impostazioni caricate con successo.");
        add("chat.ae2.SavedSettings", "Impostazioni salvate con successo.");
        add("chat.ae2.ResetSettings", "Nuova configurazione del dispositivo creata e copiata sulla scheda di memoria.");
        add("chat.ae2.SettingCleared", "Impostazioni cancellate.");
        add("chat.ae2.InvalidMachine", "Impossibile caricare la configurazione da un dispositivo incompatibile.");
        add("chat.ae2.InvalidMachinePartiallyRestored", "Configurazione parzialmente caricata: %s.");
        add("chat.ae2.MissingUpgrades", "%s mancante per ripristinare gli aggiornamenti (mancano %s).");
        add("chat.ae2.MissingBlankPatterns", "Modello vuoto mancante per ripristinare (mancano %s).");
        add("gui.ae2.RestoredGenericSettingConfigInv", "inventario di configurazione");
        add("gui.ae2.RestoredGenericSettingPriority", "priorità");
        add("gui.ae2.RestoredGenericSettingSettings", "impostazioni");
        add("gui.ae2.RestoredGenericSettingUpgrades", "aggiornamenti");

        add("exported_setting.ae2.exported_config_inv", "Filtro");
        add("exported_setting.ae2.exported_custom_name", "Nome Personalizzato");
        add("exported_setting.ae2.exported_level_emitter_value", "Valore Emettitore Di Livello");
        add("exported_setting.ae2.exported_p2p_frequency", "Frequenza P2P");
        add("exported_setting.ae2.exported_p2p_type", "P2P Type");
        add("exported_setting.ae2.exported_patterns", "Modelli");
        add("exported_setting.ae2.exported_priority", "Priorità");
        add("exported_setting.ae2.exported_push_direction", "Direzione Push");
        add("exported_setting.ae2.exported_settings", "Impostazioni");
        add("exported_setting.ae2.exported_upgrades", "Aggiornamenti");

        add("chat.ae2.MaxUpgradesInstalled", "Capacità di aggiornamento del macchinario raggiunta.");
        add("chat.ae2.MaxUpgradesOfTypeInstalled", "Non è possibile installare altre schede di questo tipo.");
        add("chat.ae2.UnsupportedUpgrade", "Aggiornamento non supportato dal macchinario.");
        add("chat.ae2.OnlyEmptyCellsCanBeDisassembled",
                "Solo le celle di archiviazione vuote possono essere smontate.");
        add("chat.ae2.ChestCannotReadStorageCell", "Baule ME non riesce a leggere cella di immagazzinaggio.");
        add("chat.ae2.CraftingCpuBusy", "Questa CPU artigianale è occupata!");
        add("chat.ae2.AmmoDepleted", "Arma scarica.");
        add("chat.ae2.isNowLocked", "Il monitor è ora bloccato.");
        add("chat.ae2.isNowUnlocked", "Il monitor è ora sbloccato.");
        add("chat.ae2.FacadePropertySelected", "Ora in bicicletta attraverso la proprietà '%s'.");
        add("chat.ae2.FacadePropertyWrapped",
                "Avvolto al primo valore di '%s'. Puoi cambiare le proprietà colpendo la facciata.");

        add("chat.ae2.DeviceNotLinked", "Dispositivo non è collegato is not linked.");
        add("chat.ae2.LinkedNetworkNotFound", "Impossibile trovare la rete collegata");
        add("chat.ae2.OutOfRange", "Wireless fuori portata.");
        add("chat.ae2.DeviceNotPowered", "Dispositivo a corto di energia.");
        add("chat.ae2.MachineNotPowered", "Macchina non alimentata.");
        add("chat.ae2.CommunicationError", "Errore nel communicare col Sistema.");
        add("chat.ae2.UnknownHotkey", "Combinazione di tasti sconosciuta: ");
        add("ae2.permission_denied", "Non hai il permesso di eseguire questa azione.");

        add("chat.ae2.NoSpatialIOLevel", "Livello dello Spatial I/O mancante: %s");
        add("chat.ae2.NoSpatialIOPlots", "Non ci sono aree per lo Spatial I/O.");
        add("chat.ae2.NotInSpatialStorageLevel", "Deve essere all'interno del livello di stoccaggio per spazio.");
        add("chat.ae2.NotStorageCell",
                "Gli elementi della cella di archiviazione non implementano l'interfaccia della cella di archiviazione!");
        add("chat.ae2.Plot", "Area");
        add("chat.ae2.PlotID", "ID Area");
        add("chat.ae2.PlotNotFound", "Area non trovata: %s");
        add("chat.ae2.PlotNotFoundForCurrentPosition", "Impossibile trovare un'area per la posizione corrente.");
        add("chat.ae2.ClickToShowDetails", "Clicca per visualizzare i dettagli");
        add("chat.ae2.ClickToTeleport", "Clicca per teletrasportarti nella trama");
        add("chat.ae2.Origin", "Origine");
        add("chat.ae2.Size", "Dimensioni");
        add("chat.ae2.Owner", "Proprietario");
        add("chat.ae2.PlayerConnected", "%s [Connesso]");
        add("chat.ae2.PlayerDisconnected", "%s [Disconnesso]");
        add("chat.ae2.MinecraftProfile", "Profilo Minecraft (%s)");
        add("chat.ae2.UnknownAE2Player", "Giocatore AE2 sconosciuto (%s)");
        add("chat.ae2.Unknown", "Sconosciuto");
        add("chat.ae2.RegionFile", "File di regione");
        add("chat.ae2.LastTransition", "Ultima Transizione:");
        add("chat.ae2.LastTransitionUnknown", "Ultima transizione sconosciuta");
        add("chat.ae2.NoLastTransition", "Questa area non ha un'ultima transizione conosciuta.");
        add("chat.ae2.Source", "Sorgente");
        add("chat.ae2.SourceLink", "%s - %s a %s");
        add("chat.ae2.When", "Quando");

        add("chat.ae2.ChannelModeCurrent", "Modalità canale corrente: %s");
        add("chat.ae2.ChannelModeSet", "Modalità canale impostata su %s. Aggiornate %s griglie.");
        add("chat.ae2.CompassTestSection", "Sezione [y=%d-%d] %d: %b");
        add("chat.ae2.TestWorldNotInCreativeMode", "Comando usabile solo in modalità creativa.");
        add("chat.ae2.TestWorldNotInSuperflat", "Un mondo di prova può essere impostato solo in un mondo superpiatto!");
        add("chat.ae2.TestWorldSetupComplete", "Configurazione del mondo di prova completata in %s");
        add("chat.ae2.TestWorldSetupFailed", "Impostazione del mondo di prova fallita: %s");
        add("chat.ae2.SpecialThanks", "Ringraziamenti speciali a %s");

        // Commands
        add("commands.ae2.usage",
                "Comandi forniti da Applied Energistics 2 - usa /ae2 list per una lista, e /ae2 help _____ per aiuto con i comandi.");
        add("commands.ae2.permissions", "Non hai il permesso di usare questo comando.");
        add("commands.ae2.ChunkLoggerOn", "Chunk Logging è ora attivato");
        add("commands.ae2.ChunkLoggerOff", "Chunk Logging è ora disattivato");

        // Jade (block information)
        add("waila.ae2.DeviceOnline", "Dispositivo online");
        add("waila.ae2.DeviceOffline", "Dispositivo offline");
        add("waila.ae2.DeviceMissingChannel", "Al dispositivo manca il canale");
        add("waila.ae2.NetworkBooting", "Avvio Di Rete");
        add("waila.ae2.Channels", "Canali %1$d");
        add("waila.ae2.ChannelsOf", "Canali %1$d di %2$d");
        add("waila.ae2.ErrorControllerConflict", "Errore: Conflitto Del Controllore");
        add("waila.ae2.ErrorNestedP2PTunnel", "Errore: Nested P2P Tunnel");
        add("waila.ae2.ErrorTooManyChannels", "Errore: Troppi Canali");

        add("waila.ae2.P2PUnlinked", "Non collegato");
        add("waila.ae2.P2PInputOneOutput", "Collegato (lato Ingresso)");
        add("waila.ae2.P2PInputManyOutputs", "Collegato (Lato Di Ingresso) - Uscite %d");
        add("waila.ae2.P2POutput", "Collegato (Lato In Uscita)");
        add("waila.ae2.P2PFrequency", "Frequenza: %s");
        add("waila.ae2.P2PMECarriedChannels", "Canali Trasportati: %d");

        add("waila.ae2.CraftingLockedByRedstoneSignal", "Bloccato dal segnale di redstone");
        add("waila.ae2.CraftingLockedByLackOfRedstoneSignal", "Bloccato dalla mancanza di segnale redstone");
        add("waila.ae2.CraftingLockedUntilPulse", "In attesa di un impulso di redstone per sbloccare");
        add("waila.ae2.CraftingLockedUntilResult", "In attesa di %s (%d) per sbloccare");

        add("waila.ae2.Charged", "%d%% caricato");
        add("waila.ae2.Stored", "Archiviato: %s / %s");
        add("waila.ae2.Contains", "Contiene");
        add("waila.ae2.Crafting", "Fabbricazione");
        add("waila.ae2.Showing", "Mostra");
        add("waila.ae2.Locked", "Bloccato");
        add("waila.ae2.Unlocked", "Sbloccato");
        add("waila.ae2.Suppressed", "Soppresso");
        add("waila.ae2.EnchantedWith", "Incantato con:");

        add("config.jade.plugin_ae2.charger", "Caricatore AE2");
        add("config.jade.plugin_ae2.crafting_monitor", "Monitor di fabbricazione AE2");
        add("config.jade.plugin_ae2.debug", "AE2 Debug Info");
        add("config.jade.plugin_ae2.grid_node_state", "Stato Rete AE2");
        add("config.jade.plugin_ae2.part_icon", "Icona Della Parte AE2");
        add("config.jade.plugin_ae2.part_mod_name", "AE2 Mod Name");
        add("config.jade.plugin_ae2.part_name", "Denominazione Della Parte AE2");
        add("config.jade.plugin_ae2.part_tooltip", "AE2 Part Tooltip");
        add("config.jade.plugin_ae2.pattern_provider", "Provider Motivo AE2");
        add("config.jade.plugin_ae2.power_storage", "Stato Del Potere Ae2");

        // The One Probe (block information)
        add("theoneprobe.ae2.device_online", "Dispositivo online");
        add("theoneprobe.ae2.device_offline", "Dispositivo offline");
        add("theoneprobe.ae2.device_missing_channel", "Al dispositivo manca il canale");
        add("theoneprobe.ae2.channels", "Canali %1$d");
        add("theoneprobe.ae2.channels_of", "Canali %1$d di %2$d");
        add("theoneprobe.ae2.nested_p2p_tunnel", "Errore: Nested P2P Tunnel");

        add("theoneprobe.ae2.p2p_unlinked", "Non collegato");
        add("theoneprobe.ae2.p2p_input_one_output", "Collegato (lato Ingresso)");
        add("theoneprobe.ae2.p2p_input_many_outputs", "Collegato (Lato Di Ingresso) - Uscite %d");
        add("theoneprobe.ae2.p2p_output", "Collegato (Lato In Uscita)");
        add("theoneprobe.ae2.p2p_frequency", "Frequenza: %1$s");

        add("theoneprobe.ae2.stored_energy", "%1$d / %2$d");
        add("theoneprobe.ae2.contains", "Contiene");
        add("theoneprobe.ae2.crafting", "Creazione: %1$s");
        add("theoneprobe.ae2.showing", "Mostra");
        add("theoneprobe.ae2.locked", "Bloccato");
        add("theoneprobe.ae2.unlocked", "Sbloccato");

        // JEI, REI and EMI (recipe viewers)
        add("ae2.emi_integration.category_charger", "Caricatore");
        add("ae2.emi_integration.category_condenser", "Condensatore");
        add("ae2.emi_integration.category_entropy_manipulator", "Manipulatore di entropia");
        add("ae2.emi_integration.category_inscriber", "Incisore");

        add("ae2.rei_jei_integration.transform_category", "Trasformazione nel mondo");
        add("ae2.rei_jei_integration.submerge_in", "Immerso in");
        add("ae2.rei_jei_integration.explosion", "Esplosione");
        add("ae2.rei_jei_integration.consumed", "Consumato");
        add("ae2.rei_jei_integration.flowing_fluid_name", "%s (decadimento)");
        add("ae2.rei_jei_integration.right_click", "Tasto destro");
        add("ae2.rei_jei_integration.shift_right_click", "Shift+Tasto destro");

        add("ae2.rei_jei_integration.charger_required_power", "%d giri oppure %d AE");
        add("ae2.rei_jei_integration.crank_description",
                "Collegare la manovella a un caricabatterie per alimentarlo manualmente.");
        add("ae2.rei_jei_integration.entropy_manipulator_heat", "Riscaldamento (%d AE)");
        add("ae2.rei_jei_integration.entropy_manipulator_cool", "Raffreddamento (%d AE)");

        add("ae2.rei_jei_integration.p2p_tunnel_attunement", "Tunnel di sincronizzazione P2P");
        add("ae2.rei_jei_integration.p2p_api_attunement", "Sintonizza con:");
        add("ae2.rei_jei_integration.p2p_tag_attunement", "Attacca con qualsiasi elemento mostrato");

        add("ae2.rei_jei_integration.certus_quartz_growth", "Crescita del quarzo certus");
        add("ae2.rei_jei_integration.quartz_buds_grow_on_budding_quartz",
                "Le gemme di quarzo crescono sul quarzo gemmante.");
        add("ae2.rei_jei_integration.buds_drop_dust_when_not_fully_grown",
                "Una gemma di quarzo diverrà polvere se rotta prematuramente.");
        add("ae2.rei_jei_integration.fully_grown_buds_drop_crystals",
                "Una gemma di quarzo completamente sviluppata darà dei cristalli se rotta.");
        add("ae2.rei_jei_integration.fortune_applies", "Si applica l'incantamento Fortuna");
        add("ae2.rei_jei_integration.imperfect_budding_quartz_decays",
                "Il quarzo gemmante Imperfetto ha una probabilità di decadere quando diventa gemma.");
        add("ae2.rei_jei_integration.decay_chance", "%d%% probabilità");
        add("ae2.rei_jei_integration.budding_quartz_decays_when_broken",
                "La germogli di quarzo decade quando è rotto.");
        add("ae2.rei_jei_integration.silk_touch_prevents_decay_for_imperfect",
                "Tocco di velluto previene il decadimento del quarzo gemmante imperfetto.");
        add("ae2.rei_jei_integration.spatial_io_never_causes_any_decay",
                "Gli I/O spaziali non causano mai alcun decadimento.");
        add("ae2.rei_jei_integration.budding_quartz_creation_and_worldgen",
                "Il quarzo gemmante può essere trovato nei meteoriti oppure può essere rigenerato usando il quarzo caricato nell'acqua.");
        add("ae2.rei_jei_integration.flawless_budding_quartz_description",
                "Il quarzo gemmante perfetto non decadrà durante la crescita dei germogli; Può essere trovato solo nei meteoriti.");
        add("ae2.rei_jei_integration.crystal_growth_accelerators_effect",
                "Gli acceleratori di crescita alimentati renderanno il processo di crescita del quarzo gemmante più rapido.");

        add("ae2.rei_jei_integration.encode_pattern", "Modello di codificazione");
        add("ae2.rei_jei_integration.move_items", "Sposta oggetti");
        add("ae2.rei_jei_integration.has_encoded_ingredients", "Gli elementi evidenziati sono già fabbricabili");
        add("ae2.rei_jei_integration.missing_items", "Gli oggetti mancanti verranno ignorati");
        add("ae2.rei_jei_integration.will_craft", "Produrrà gli oggetti mancanti");
        add("ae2.rei_jei_integration.ctrl_click_to_craft",
                "CTRL + click per produrre gli oggetti non disponibili attualmente");
        add("ae2.rei_jei_integration.requires_processing_mode", "Richiede la modalità di produzione");
        add("ae2.rei_jei_integration.recipe_too_large", "Ricetta più ampia di una 3x3");
        add("ae2.rei_jei_integration.incompatible_recipe", "Ricetta incompatibile");
        add("ae2.rei_jei_integration.missing_id", "Impossibile identificare la ricetta");
        add("ae2.rei_jei_integration.no_items", "Nessun oggetto compatibile trovato");
        add("ae2.rei_jei_integration.no_output", "La ricetta non ha nessun risultato");

        // Advancements
        add("achievement.ae2.Root", "Applied Energistics");
        add("achievement.ae2.Root.desc",
                "Quando un baule non è abbastanza, ottieni del rame per iniziare la tua avventura con l'AE2.");
        add("achievement.ae2.Compass", "Cacciatore di meteoriti");
        add("achievement.ae2.Compass.desc", "Fabbrica una Bussola per meteoriti");
        add("achievement.ae2.Presses", "Tecnologia sconosciuta");
        add("achievement.ae2.Presses.desc", "Trova un Stampo per processore");
        add("achievement.ae2.Charger", "È tempo di elettrizzarsi!");
        add("achievement.ae2.Charger.desc", "Fabbrica un Caricatore");
        add("achievement.ae2.ChargedQuartz", "Scioccante");
        add("achievement.ae2.ChargedQuartz.desc", "Trova del Quarzo carico");
        add("achievement.ae2.Fluix", "Innaturale");
        add("achievement.ae2.Fluix.desc", "Crea dei cristalli di fluix");
        add("achievement.ae2.CrystalGrowthAccelerator", "Accelerazione è un eufemismo");
        add("achievement.ae2.CrystalGrowthAccelerator.desc", "Fabbrica un Acceleratore della crescita di cristalli");

        add("achievement.ae2.GlassCable", "Connessione di corrente Fluix");
        add("achievement.ae2.GlassCable.desc", "Fabbrica Cavi di vetro ME");
        add("achievement.ae2.Facade", "Estetica del sistema");
        add("achievement.ae2.Facade.desc", "Fabbrica una Facciata per cavo");
        add("achievement.ae2.Controller", "Centralino sistemante");
        add("achievement.ae2.Controller.desc", "Fabbrica un Controllore");
        add("achievement.ae2.Networking1", "Apprendista del sistema");
        add("achievement.ae2.Networking1.desc", "Arriva a 8 canali che usano dispositivi in un sistema.");
        add("achievement.ae2.Networking2", "Geniere del sistema");
        add("achievement.ae2.Networking2.desc", "Arriva a 128 canali che usano dispositivi in un sistema.");
        add("achievement.ae2.Networking3", "Amministratore del sistema");
        add("achievement.ae2.Networking3.desc", "Arriva a 2048 canali che usano dispositivi in un sistema.");
        add("achievement.ae2.NetworkTool", "Diagnostica del sistema ");
        add("achievement.ae2.NetworkTool.desc", "Fabbrica un Attrezzo per sistema");
        add("achievement.ae2.P2P", "Posto a Posto sistemante");
        add("achievement.ae2.P2P.desc", "Fabbrica un P2P Tunnel");
        add("achievement.ae2.QNB", "Tunnel quantistico");
        add("achievement.ae2.QNB.desc", "Crea un Collegamento quantistico");
        add("achievement.ae2.Recursive", "Networkzione ricorsivo");
        add("achievement.ae2.Recursive.desc", "Piazza un'Interfaccia su un Bus di immagazzinaggio.");

        add("achievement.ae2.StorageCell", "Migliore dei bauli");
        add("achievement.ae2.StorageCell.desc", "Fabbrica una cella di immagazzinaggio");
        add("achievement.ae2.PortableCell", "Nomade magazziniere");
        add("achievement.ae2.PortableCell.desc", "Fabbrica una Cella portabile");
        add("achievement.ae2.StorageBus", "Potenziale illimitato");
        add("achievement.ae2.StorageBus.desc", "Fabbrica un Bus di immagazzinaggio");
        add("achievement.ae2.IOPort", "Mescolamento di celle di immagazzinaggio");
        add("achievement.ae2.IOPort.desc", "Fabbrica una Porta IO");
        add("achievement.ae2.SpatialIO", "Coordinazione nello spazio");
        add("achievement.ae2.SpatialIO.desc", "Fabbrica una Porta IO per spazio");
        add("achievement.ae2.SpatialIOExplorer", "Andando con audacia");
        add("achievement.ae2.SpatialIOExplorer.desc", "Immagazinati in una cella di immagazzinaggio per spazio");

        add("achievement.ae2.CraftingTerminal", "Un tavolo (molto) più grande");
        add("achievement.ae2.CraftingTerminal.desc", "Fabbrica un Terminale con banco da lavoro");
        add("achievement.ae2.PatternTerminal", "Maestro della fabbricazione");
        add("achievement.ae2.PatternTerminal.desc", "Fabbrica un Terminale per modelli");
        add("achievement.ae2.CraftingCPU", "Fabbricazione Next Gen");
        add("achievement.ae2.CraftingCPU.desc", "Fabbrica una Unità di fabbricazione");

        // Key bindings
        add("key.ae2.category", "Energia Applicata 2");
        add("key.ae2.guide", "Apri guida per gli elementi");
        add("key.ae2.wireless_terminal", "Apri Terminale Wireless");
        add("key.ae2.portable_item_cell", "Apri Cella Portatile");
        add("key.ae2.portable_fluid_cell", "Open Portable Fluid Cell");
        add("key.ae2.part_placement_opposite", "Posiziona le parti sul lato opposto");
        add("key.ae2.mouse_wheel_item_modifier", "Modificatore per elementi Mouse-Wheel");
        add("key.toggle_focus.desc", "Attiva/Disattiva focus casella di ricerca");

        // Entities, dimension, deaths and statistics
        add("entity.ae2.tiny_tnt_primed", "Tiny TNT Primed");
        add("entity.minecraft.villager.ae2.fluix_researcher", "Ricercatore Fluix");

        add("biome.ae2.spatial_storage", "Stoccaggio tridimensionale");
        add("dimension.ae2.spatial_storage", "Stoccaggio tridimensionale");

        add("death.attack.matter_cannon", "%1$s è stato colpito da %2$s");
        add("death.attack.matter_cannon.item", "%1$s è stato colpito da %2$s usando %3$s");

        add("stat.ae2.items_inserted", "Oggetti aggiunti al Deposito ME");
        add("stat.ae2.items_extracted", "Oggetti estratti dal Deposito ME");
    }
}
