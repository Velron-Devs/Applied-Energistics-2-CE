package appeng.datagen.providers.localization.languages;

import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.datagen.providers.localization.AE2LanguageOrder;
import appeng.datagen.providers.localization.OrderedLanguageProvider;

public class RomanianLanguageProvider extends OrderedLanguageProvider {
    public RomanianLanguageProvider(PackOutput output) {
        super(output, AppEng.MOD_ID, "ro_ro", AE2LanguageOrder.ORDER);
    }

    @Override
    protected void addTranslations() {
        // Creative tabs
        add("gui.ae2.CreativeTab", "Energistici Aplicate 2");
        add("gui.ae2.CreativeTabFacades", "Energistici Aplicate 2 - Faţade");

        // Materials
        add("item.ae2.certus_quartz_crystal", "Cristal de Cuarţ Certus");
        add("item.ae2.charged_certus_quartz_crystal", "Cristal de Cuarţ Certus Încărcat");
        add("item.ae2.certus_quartz_dust", "Praf de Cuarţ Certus");

        add("item.ae2.fluix_crystal", "Cristal Fluix");
        add("item.ae2.fluix_dust", "Praf Fluix");
        add("item.ae2.fluix_pearl", "Perlă Fluix");

        add("item.ae2.silicon", "Silicon");
        add("item.ae2.sky_dust", "Praf de Piatra-Cerului");
        add("item.ae2.ender_dust", "Praf de Sfârșit");

        add("item.ae2.matter_ball", "Minge de Materie");
        add("item.ae2.singularity", "Singularitate");
        add("item.ae2.quantum_entangled_singularity", "Singularitate de Quantum Legată");

        add("item.ae2.formation_core", "Centru de Formaţie");
        add("item.ae2.annihilation_core", "Centru de Anihilaţie");
        add("item.ae2.wireless_receiver", "Receptor de Wireless");
        add("item.ae2.wireless_booster", "Amplificator Wireless");

        // Inscriber presses, printed circuits and processors
        add("item.ae2.silicon_press", "Presă de Silicon de Inscripţioner");
        add("item.ae2.logic_processor_press", "Presă de Logică de Inscripţioner");
        add("item.ae2.calculation_processor_press", "Presă de Calculare de Inscripţioner");
        add("item.ae2.engineering_processor_press", "Presă de Inginerie de Inscripţioner");
        add("item.ae2.name_press", "Presă de Nume de Inscripţioner");

        add("item.ae2.printed_silicon", "Silicon Imprimat");
        add("item.ae2.printed_logic_processor", "Circuit Imprimat de Logică");
        add("item.ae2.printed_calculation_processor", "Circuit Imprimat de Calculare");
        add("item.ae2.printed_engineering_processor", "Circuit Imprimat de Inginerie");

        add("item.ae2.logic_processor", "Procesor de Logică");
        add("item.ae2.calculation_processor", "Procesor de Calculare");
        add("item.ae2.engineering_processor", "Processor de Inginerie");

        // Cables
        add("item.ae2.quartz_fiber", "Fibră de Cuarţ");
        add("item.ae2.cable_anchor", "Ancoră de Cablu");
        add("item.ae2.facade", "Faţadă de Cablu");
        add("block.ae2.cable_bus", "Cabluri AE2 şi/sau Punct");

        add("item.ae2.fluix_glass_cable", "Fluix Cablu de Sticlă ME");
        add("item.ae2.black_glass_cable", "Negru Cablu de Sticlă ME");
        add("item.ae2.blue_glass_cable", "Albastru Cablu de Sticlă ME");
        add("item.ae2.brown_glass_cable", "Maro Cablu de Sticlă ME");
        add("item.ae2.cyan_glass_cable", "Turcoaz Cablu de Sticlă ME");
        add("item.ae2.gray_glass_cable", "Gri Cablu de Sticlă ME");
        add("item.ae2.green_glass_cable", "Verde Cablu de Sticlă ME");
        add("item.ae2.light_blue_glass_cable", "Albastru-Deschis Cablu de Sticlă ME");
        add("item.ae2.light_gray_glass_cable", "Gri-Deschis Cablu de Sticlă ME");
        add("item.ae2.lime_glass_cable", "Verde-Deschis Cablu de Sticlă ME");
        add("item.ae2.magenta_glass_cable", "Magenta Cablu de Sticlă ME");
        add("item.ae2.orange_glass_cable", "Portocaliu Cablu de Sticlă ME");
        add("item.ae2.pink_glass_cable", "Roz Cablu de Sticlă ME");
        add("item.ae2.purple_glass_cable", "Violet Cablu de Sticlă ME");
        add("item.ae2.red_glass_cable", "Roşu Cablu de Sticlă ME");
        add("item.ae2.white_glass_cable", "Alb Cablu de Sticlă ME");
        add("item.ae2.yellow_glass_cable", "Galben Cablu de Sticlă ME");

        add("item.ae2.fluix_covered_cable", "Fluix Cablu Acoperit ME");
        add("item.ae2.black_covered_cable", "Negru Cablu Acoperit ME");
        add("item.ae2.blue_covered_cable", "Albastru Cablu Acoperit ME");
        add("item.ae2.brown_covered_cable", "Maro Cablu Acoperit ME");
        add("item.ae2.cyan_covered_cable", "Turcoaz Cablu Acoperit ME");
        add("item.ae2.gray_covered_cable", "Gri Cablu Acoperit ME");
        add("item.ae2.green_covered_cable", "Verde Cablu Acoperit ME");
        add("item.ae2.light_blue_covered_cable", "Albastru-Deschis Cablu Acoperit ME");
        add("item.ae2.light_gray_covered_cable", "Gri-Deschis Cablu Acoperit ME");
        add("item.ae2.lime_covered_cable", "Verde-Deschis Cablu Acoperit ME");
        add("item.ae2.magenta_covered_cable", "Magenta Cablu Acoperit ME");
        add("item.ae2.orange_covered_cable", "Portocaliu Cablu Acoperit ME");
        add("item.ae2.pink_covered_cable", "Roz Cablu Acoperit ME");
        add("item.ae2.purple_covered_cable", "Violet Cablu Acoperit ME");
        add("item.ae2.red_covered_cable", "Roşu Cablu Acoperit ME");
        add("item.ae2.white_covered_cable", "Alb Cablu Acoperit ME");
        add("item.ae2.yellow_covered_cable", "Galben Cablu Acoperit ME");

        add("item.ae2.fluix_smart_cable", "Fluix Cablu Deştept ME");
        add("item.ae2.black_smart_cable", "Negru Cablu Deştept ME");
        add("item.ae2.blue_smart_cable", "Albastru Cablu Deştept ME");
        add("item.ae2.brown_smart_cable", "Maro Cablu Deştept ME");
        add("item.ae2.cyan_smart_cable", "Turcoaz Cablu Deştept ME");
        add("item.ae2.gray_smart_cable", "Gri Cablu Deştept ME");
        add("item.ae2.green_smart_cable", "Verde Cablu Deştept ME");
        add("item.ae2.light_blue_smart_cable", "Albastru-Deschis Cablu Deştept ME");
        add("item.ae2.light_gray_smart_cable", "Gri-Deschis Cablu Deştept ME");
        add("item.ae2.lime_smart_cable", "Verde-Deschis Cablu Deştept ME");
        add("item.ae2.magenta_smart_cable", "Magenta Cablu Deştept ME");
        add("item.ae2.orange_smart_cable", "Portocaliu Cablu Deştept ME");
        add("item.ae2.pink_smart_cable", "Roz Cablu Deştept ME");
        add("item.ae2.purple_smart_cable", "Violet Cablu Deştept ME");
        add("item.ae2.red_smart_cable", "Roşu Cablu Deştept ME");
        add("item.ae2.white_smart_cable", "Alb Cablu Deştept ME");
        add("item.ae2.yellow_smart_cable", "Galben Cablu Deştept ME");

        add("item.ae2.fluix_covered_dense_cable", "Cablu locuibil lichid MED");
        add("item.ae2.black_covered_dense_cable", "Cablu Liber Dense Negru");
        add("item.ae2.blue_covered_dense_cable", "Cablu locuibil MED albastru");
        add("item.ae2.brown_covered_dense_cable", "Cablu locuibil EMD maro");
        add("item.ae2.cyan_covered_dense_cable", "Cablu curat EM Dense Cyan");
        add("item.ae2.gray_covered_dense_cable", "Cablu plin plin plin de cenușie");
        add("item.ae2.green_covered_dense_cable", "EM verde Dense Cablu Liber");
        add("item.ae2.light_blue_covered_dense_cable", "Cablu plin plin plin de albastru deschis");
        add("item.ae2.light_gray_covered_dense_cable", "Cablu plin plin plin plin de Gri");
        add("item.ae2.lime_covered_dense_cable", "Cablu încărcat pe verso ME");
        add("item.ae2.magenta_covered_dense_cable", "Cablu locuibil Magenta ME");
        add("item.ae2.orange_covered_dense_cable", "Cablu plin plin plin portocaliu");
        add("item.ae2.pink_covered_dense_cable", "Cablu acoperit prin MED roz");
        add("item.ae2.purple_covered_dense_cable", "Cablu plin plin plin de plăci");
        add("item.ae2.red_covered_dense_cable", "Cablu locuibil EMD roșu");
        add("item.ae2.white_covered_dense_cable", "Cablu locuibil White ME Dense");
        add("item.ae2.yellow_covered_dense_cable", "Cablu locuibil MED galben");

        add("item.ae2.fluix_smart_dense_cable", "Fluix Cablu Dens ME");
        add("item.ae2.black_smart_dense_cable", "Negru Cablu Dens ME");
        add("item.ae2.blue_smart_dense_cable", "Albastru Cablu Dens ME");
        add("item.ae2.brown_smart_dense_cable", "Maro Cablu Dens ME");
        add("item.ae2.cyan_smart_dense_cable", "Turcoaz Cablu Dens ME");
        add("item.ae2.gray_smart_dense_cable", "Gri Cablu Dens ME");
        add("item.ae2.green_smart_dense_cable", "Verde Cablu Dens ME");
        add("item.ae2.light_blue_smart_dense_cable", "Albastru-Deschis Cablu Dens ME");
        add("item.ae2.light_gray_smart_dense_cable", "Gri-Deschis Cablu Dens ME");
        add("item.ae2.lime_smart_dense_cable", "Verde-Deschis Cablu Dens ME");
        add("item.ae2.magenta_smart_dense_cable", "Magenta Cablu Dens ME");
        add("item.ae2.orange_smart_dense_cable", "Portocaliu Cablu Dens ME");
        add("item.ae2.pink_smart_dense_cable", "Roz Cablu Dens ME");
        add("item.ae2.purple_smart_dense_cable", "Violet Cablu Dens ME");
        add("item.ae2.red_smart_dense_cable", "Roşu Cablu Dens ME");
        add("item.ae2.white_smart_dense_cable", "Alb Cablu Dens ME");
        add("item.ae2.yellow_smart_dense_cable", "Galben Cablu Dens ME");

        // Cable parts
        add("item.ae2.cable_energy_acceptor", "Acceptor de Energie");
        add("item.ae2.cable_interface", "Interfaţă ME");
        add("item.ae2.cable_pattern_provider", "Furnizor Model ME");

        add("item.ae2.import_bus", "Punct de Import ME");
        add("item.ae2.export_bus", "Punct de Export ME");
        add("item.ae2.storage_bus", "Punct de Stocare ME");
        add("item.ae2.toggle_bus", "Punct de Activare ME");
        add("item.ae2.inverted_toggle_bus", "Punct Invertat de Activare ME");

        add("item.ae2.formation_plane", "Lan de Formaţie ME");
        add("item.ae2.annihilation_plane", "Lan de Anihilaţie");

        add("item.ae2.level_emitter", "Emiţător Nivel ME");
        add("item.ae2.energy_level_emitter", "Emitentul nivelului de energie al ME");

        add("item.ae2.monitor", "Panou Iluminat Deschis");
        add("item.ae2.semi_dark_monitor", "Panou Iluminat");
        add("item.ae2.dark_monitor", "Panou Iluminat Închis");
        add("item.ae2.storage_monitor", "Monitor de Stocare ME");
        add("item.ae2.conversion_monitor", "Monitor de Conversie ME");

        add("item.ae2.terminal", "Terminal ME");
        add("item.ae2.crafting_terminal", "Terminal de Craftare ME");
        add("item.ae2.pattern_encoding_terminal", "Terminal de Model ME");
        add("item.ae2.pattern_access_terminal", "Terminalul de acces Model ME");

        add("item.ae2.me_p2p_tunnel", "ME Tunel P2P");
        add("item.ae2.item_p2p_tunnel", "de Iteme Tunel P2P");
        add("item.ae2.fluid_p2p_tunnel", "de Fluide Tunel P2P");
        add("item.ae2.fe_p2p_tunnel", "Tunelul energetic P2P");
        add("item.ae2.redstone_p2p_tunnel", "de Piatră-roşie Tunel P2P");
        add("item.ae2.light_p2p_tunnel", "Tunel ușor P2P");

        // Network blocks
        add("block.ae2.controller", "Controlator ME");
        add("block.ae2.drive", "Consolă ME");
        add("block.ae2.chest", " Cufăr ME");
        add("block.ae2.interface", "Interfaţă ME");
        add("block.ae2.pattern_provider", "Furnizor Model ME");
        add("block.ae2.io_port", "Port ME IO");
        add("block.ae2.wireless_access_point", "Punct de Acces Wireless ME");

        add("block.ae2.quantum_ring", "Inel Quantic ME");
        add("block.ae2.quantum_link", "Cameră de Legătură Quantică ME");

        add("block.ae2.spatial_pylon", "Pilon Spaţial");
        add("block.ae2.spatial_io_port", "Port Spaţial IO");
        add("block.ae2.spatial_anchor", "Ancoră spaţială");

        add("block.ae2.energy_acceptor", "Acceptor de Energie");
        add("block.ae2.energy_cell", "Celulă de Energie");
        add("block.ae2.dense_energy_cell", "Celulă de Energie Densă");
        add("block.ae2.creative_energy_cell", "Celulă de Energie Infinită");
        add("block.ae2.vibration_chamber", "Cameră de Vibraţie");
        add("block.ae2.crystal_resonance_generator", "Generator de rezonanță de cristal");

        // Crafting CPU blocks
        add("block.ae2.crafting_unit", "Unitate de Fabricare");
        add("block.ae2.crafting_accelerator", "Co-Procesor de Fabricare");
        add("block.ae2.crafting_monitor", "Monitor de Fabricare");
        add("block.ae2.matrix_frame", "Ramă de Matrix");

        add("block.ae2.1k_crafting_storage", "1k Spațiu de Fabricare");
        add("block.ae2.4k_crafting_storage", "4k Spațiu de Fabricare");
        add("block.ae2.16k_crafting_storage", "16k Spațiu de Fabricare");
        add("block.ae2.64k_crafting_storage", "64k Spațiu de Fabricare");
        add("block.ae2.256k_crafting_storage", "256k Spațiu de Fabricare");

        // Machines
        add("block.ae2.inscriber", "Inscripţioner");
        add("block.ae2.charger", "Încărcător");
        add("block.ae2.crank", "Manetă de lemn");
        add("block.ae2.molecular_assembler", "Asamblator Molecular");
        add("block.ae2.growth_accelerator", "Accelerator de creștere");
        add("block.ae2.condenser", "Condensator de Materie");
        add("block.ae2.cell_workbench", "Masă de Lucru de Celulă");

        // Storage components and cells
        add("item.ae2.cell_component_1k", "Component de Stocare ME 1k");
        add("item.ae2.cell_component_4k", "Component de Stocare ME 4k");
        add("item.ae2.cell_component_16k", "Component de Stocare ME 16k");
        add("item.ae2.cell_component_64k", "Component de Stocare ME 64k");
        add("item.ae2.cell_component_256k", "Component de Stocare ME 256k");

        add("item.ae2.item_cell_housing", "Carcasă de Stocare ME");
        add("item.ae2.item_storage_cell_1k", "Celulă de Stocare ME 1k");
        add("item.ae2.item_storage_cell_4k", "Celulă de Stocare ME 4k");
        add("item.ae2.item_storage_cell_16k", "Celulă de Stocare ME 16k");
        add("item.ae2.item_storage_cell_64k", "Celulă de Stocare ME 64k");
        add("item.ae2.item_storage_cell_256k", "Celulă de Stocare ME 256k");

        add("item.ae2.fluid_cell_housing", "Locuință ME cu celule fluide");
        add("item.ae2.fluid_storage_cell_1k", "1k ME Celulă de stocare a lichidului");
        add("item.ae2.fluid_storage_cell_4k", "4k ME Celulă de stocare a lichidului");
        add("item.ae2.fluid_storage_cell_16k", "16k ME Celulă de stocare a lichidului");
        add("item.ae2.fluid_storage_cell_64k", "64k ME Celulă de stocare a lichidului");
        add("item.ae2.fluid_storage_cell_256k", "256k ME Celulă de stocare a lichidului");

        add("item.ae2.portable_item_cell_1k", "Celulă Portabilă");
        add("item.ae2.portable_item_cell_4k", "4k celulă portabilă");
        add("item.ae2.portable_item_cell_16k", "16k celula portabilă");
        add("item.ae2.portable_item_cell_64k", "Celula obiectului portabil 64k");
        add("item.ae2.portable_item_cell_256k", "Celulă portabilă 256k");

        add("item.ae2.portable_fluid_cell_1k", "1k celulă portabilă cu lichid");
        add("item.ae2.portable_fluid_cell_4k", "4k celulă portabilă cu lichid");
        add("item.ae2.portable_fluid_cell_16k", "16k celulă portabilă cu lichid");
        add("item.ae2.portable_fluid_cell_64k", "64k celulă portabilă cu lichid");
        add("item.ae2.portable_fluid_cell_256k", "256k Celulă fluidă portabilă");

        add("item.ae2.spatial_cell_component_2", "Component Spaţial 2³");
        add("item.ae2.spatial_cell_component_16", "Component Spaţial 16³");
        add("item.ae2.spatial_cell_component_128", "Component Spaţial 128³");
        add("item.ae2.spatial_storage_cell_2", "Celulă Spaţială de Stocare 2³");
        add("item.ae2.spatial_storage_cell_16", "Celulă Spaţială de Stocare 16³");
        add("item.ae2.spatial_storage_cell_128", "128³ Celulă Spaţială de Stocare");

        add("item.ae2.view_cell", "Vizionează Celulă");

        // Upgrade cards
        add("item.ae2.basic_card", "Cartelă de Bază");
        add("item.ae2.advanced_card", "Cartelă Avansată");

        add("item.ae2.redstone_card", "Cartelă de Piatră-Roşie");
        add("item.ae2.capacity_card", "Cartelă de Capacitate");
        add("item.ae2.void_card", "Card de Distrugere Overflow");
        add("item.ae2.fuzzy_card", "Cartelă Fuzzy");
        add("item.ae2.speed_card", "Cartelă de Accelerare");
        add("item.ae2.inverter_card", "Cartelă Invertoare");
        add("item.ae2.crafting_card", "Card de Fabricare");
        add("item.ae2.equal_distribution_card", "Card de distribuție egal");
        add("item.ae2.energy_card", "Card de Energie");

        // Patterns
        add("item.ae2.blank_pattern", "Model Gol");
        add("item.ae2.crafting_pattern", "Model de fabricare");
        add("item.ae2.processing_pattern", "Procesare model");
        add("item.ae2.smithing_table_pattern", "Model Masă de Mijloc");
        add("item.ae2.stonecutting_pattern", "Model de captare");

        // Tools
        add("item.ae2.guide", "Ghid");
        add("item.ae2.meteorite_compass", "Busolă de Meteorit");
        add("item.ae2.memory_card", "Cartelă de Memorie");
        add("item.ae2.network_tool", "Unealtă de Reţea");

        add("item.ae2.wireless_terminal", "Terminal Wireless");
        add("item.ae2.wireless_crafting_terminal", "Terminalul de fabricare fără fir");

        add("item.ae2.charged_staff", "Baston Încărcat");
        add("item.ae2.entropy_manipulator", "Manipulator de Entropie");
        add("item.ae2.color_applicator", "Aplicator de culoare");
        add("item.ae2.matter_cannon", "Tun de Materie");

        add("item.ae2.certus_quartz_wrench", "Cheie de Cuarţ Certus");
        add("item.ae2.certus_quartz_cutting_knife", "Cuţit de Cuarţ Certus");
        add("item.ae2.certus_quartz_sword", "Sabie de Cuarţ Certus");
        add("item.ae2.certus_quartz_shovel", "Lopată de Cuarţ Certus");
        add("item.ae2.certus_quartz_pickaxe", "Târnăcop de Cuarţ Certus");
        add("item.ae2.certus_quartz_axe", "Topor de Cuarţ Certus");
        add("item.ae2.certus_quartz_hoe", "Sapă de Cuarţ Certus");

        add("item.ae2.nether_quartz_wrench", "Cheie de Cuarţ");
        add("item.ae2.nether_quartz_cutting_knife", "Cuţit de Cuarţ");
        add("item.ae2.nether_quartz_sword", "Sabie de Cuarţ");
        add("item.ae2.nether_quartz_shovel", "Lopată de Cuarţ");
        add("item.ae2.nether_quartz_pickaxe", "Târnăcop de Cuarţ");
        add("item.ae2.nether_quartz_axe", "Topor de Cuarţ");
        add("item.ae2.nether_quartz_hoe", "Sapă de Cuarţ");

        add("item.ae2.fluix_upgrade_smithing_template", "Îmbunătățire a fluidelor");
        add("item.ae2.fluix_sword", "Fluix Sword");
        add("item.ae2.fluix_shovel", "Lopată cu lichid");
        add("item.ae2.fluix_pickaxe", "Fluix Pickaxe");
        add("item.ae2.fluix_axe", "Fluix Axe");
        add("item.ae2.fluix_hoe", "Fluix Hoe");

        // Paint balls
        add("item.ae2.black_paint_ball", "Minge de vopsea neagră");
        add("item.ae2.blue_paint_ball", "Minge de vopsea albastră");
        add("item.ae2.brown_paint_ball", "Minge de vopsea maro");
        add("item.ae2.cyan_paint_ball", "Minge de vopsea roz");
        add("item.ae2.gray_paint_ball", "Minge de vopsea Gri");
        add("item.ae2.green_paint_ball", "Minge verde de vopsea");
        add("item.ae2.light_blue_paint_ball", "Minge de vopsea Bleu");
        add("item.ae2.light_gray_paint_ball", "Minge de vopsea gri deschis");
        add("item.ae2.lime_paint_ball", "Minge de vopsea");
        add("item.ae2.magenta_paint_ball", "Minge de vopsea Magenta");
        add("item.ae2.orange_paint_ball", "Minge de vopsea portocalie");
        add("item.ae2.pink_paint_ball", "Minge de vopsea roz");
        add("item.ae2.purple_paint_ball", "Minge de vopsea violet");
        add("item.ae2.red_paint_ball", "Minge de vopsea roșie");
        add("item.ae2.white_paint_ball", "Minge de vopsea albă");
        add("item.ae2.yellow_paint_ball", "Minge de vopsea galbenă");

        add("item.ae2.black_lumen_paint_ball", "Minge de vopsea Lumen Negru");
        add("item.ae2.blue_lumen_paint_ball", "Minge de vopsea Lumen Albastru");
        add("item.ae2.brown_lumen_paint_ball", "Minge de vopsea Lumen maro");
        add("item.ae2.cyan_lumen_paint_ball", "Minge de vopsea Lumen Turcoaz");
        add("item.ae2.gray_lumen_paint_ball", "Minge de vopsea Lumen Gri");
        add("item.ae2.green_lumen_paint_ball", "Minge de vopsea Lumen verde");
        add("item.ae2.light_blue_lumen_paint_ball", "Minge de vopsea Lumen albastru deschis");
        add("item.ae2.light_gray_lumen_paint_ball", "Minge de vopsea Lumen Gri deschis");
        add("item.ae2.lime_lumen_paint_ball", "Minge de vopsea Lumen Verde-Deschis");
        add("item.ae2.magenta_lumen_paint_ball", "Minge de vopsea Magenta Lumen");
        add("item.ae2.orange_lumen_paint_ball", "Minge de vopsea Lumen portocalie");
        add("item.ae2.pink_lumen_paint_ball", "Minge de vopsea Lumină Roz");
        add("item.ae2.purple_lumen_paint_ball", "Minge de vopsea Lumen violet");
        add("item.ae2.red_lumen_paint_ball", "Minge de vopsea Lumină Roșie");
        add("item.ae2.white_lumen_paint_ball", "Minge de vopsea alba Lumen");
        add("item.ae2.yellow_lumen_paint_ball", "Minge de vopsea Lumen galbenă");

        // World blocks
        add("block.ae2.flawless_budding_quartz", "Cristal Certus Înfloritor Perfect");
        add("block.ae2.flawed_budding_quartz", "Cristal Certus Înfloritor Imperfect");
        add("block.ae2.chipped_budding_quartz", "Cristal Certus Înfloritor Ciupit");
        add("block.ae2.damaged_budding_quartz", "Cristal Certus Înfloritor Distrus");

        add("block.ae2.small_quartz_bud", "Buzuncă mică Certus Quartz");
        add("block.ae2.medium_quartz_bud", "Bandă medie Certus Quartz");
        add("block.ae2.large_quartz_bud", "Cristal Certus Înfloritor Mare");
        add("block.ae2.quartz_cluster", "Cluster Certus Quartz");

        add("block.ae2.mysterious_cube", "Cub Misterios");
        add("block.ae2.not_so_mysterious_cube", "Nu atât de misterios Cub");
        add("block.ae2.sky_stone_chest", "Cufăr de Piatră de Cer");
        add("block.ae2.smooth_sky_stone_chest", "Cufăr de Bloc de Piatră de Cer");
        add("block.ae2.sky_stone_tank", "Tanc de Piatră a Cerului");

        add("block.ae2.quartz_fixture", "Fixtură de Cuartz Încărcat");
        add("block.ae2.light_detector", "Detectare lumini");
        add("block.ae2.tiny_tnt", "TNT Micuţ");
        add("block.ae2.paint", "Vopsea");

        // Building blocks
        add("block.ae2.quartz_glass", "Sticlă de Cuarţ");
        add("block.ae2.quartz_vibrant_glass", "Sticlă de Cuarţ Vibrantă");

        add("block.ae2.fluix_block", "Bloc de Fluix");
        add("block.ae2.fluix_slab", "Dală de Fluix");
        add("block.ae2.fluix_stairs", "Scări de Fluix");
        add("block.ae2.fluix_wall", "Perete de Fluix");

        add("block.ae2.quartz_block", "Bloc de Cuarţ Certus");
        add("block.ae2.quartz_slab", "Laborator de Quartz Certus");
        add("block.ae2.quartz_stairs", "Scări Certus Quartz");
        add("block.ae2.quartz_wall", "Zid quartz Certus");

        add("block.ae2.cut_quartz_block", "Bloc de Cristal Certus Tăiat");
        add("block.ae2.cut_quartz_slab", "Dală de Cristal Certus Tăiat");
        add("block.ae2.cut_quartz_stairs", "Scări de Cristal Certus Tăiat");
        add("block.ae2.cut_quartz_wall", "Perete de Cristal Certus Tăiat");

        add("block.ae2.smooth_quartz_block", "Bloc cu certus certus");
        add("block.ae2.smooth_quartz_slab", "Laborator fin Certus Quartz");
        add("block.ae2.smooth_quartz_stairs", "Scări Certus Quartz");
        add("block.ae2.smooth_quartz_wall", "Zid certus Quartz oth");

        add("block.ae2.quartz_bricks", "Cărămizi Certus");
        add("block.ae2.quartz_brick_slab", "Laborator de cărămidă Certus Quartz");
        add("block.ae2.quartz_brick_stairs", "Scări de cărămidă Certus");
        add("block.ae2.quartz_brick_wall", "Zid de cărămidă Certus");

        add("block.ae2.chiseled_quartz_block", "Bloc de Cuarţ Certus Sculptat");
        add("block.ae2.chiseled_quartz_slab", "Dală de Cristal Certus Sculptat");
        add("block.ae2.chiseled_quartz_stairs", "Scări de Cristal Certus Sculptat");
        add("block.ae2.chiseled_quartz_wall", "Perete de Cristal Certus Sculptat");

        add("block.ae2.quartz_pillar", "Coloană de Cuartz Certus");
        add("block.ae2.quartz_pillar_slab", "Laboratorul pilonului Certus Quartz");
        add("block.ae2.quartz_pillar_stairs", "Scări stâlp Certus Quartz");
        add("block.ae2.quartz_pillar_wall", "Zid de pilon Certus");

        add("block.ae2.sky_stone_block", "Piatră de Cer");
        add("block.ae2.sky_stone_slab", "Laborator de Piatră a Cerului");
        add("block.ae2.sky_stone_stairs", "Sky Stone Stairs");
        add("block.ae2.sky_stone_wall", "Perete de Piatră a Cerului");

        add("block.ae2.smooth_sky_stone_block", "Bloc de Piatră de Cer");
        add("block.ae2.smooth_sky_stone_slab", "Laborator de Bloc de Piatră a Cerului");
        add("block.ae2.smooth_sky_stone_stairs", "Scări din piatra cerului");
        add("block.ae2.smooth_sky_stone_wall", "Perete din piatra cerului");

        add("block.ae2.sky_stone_brick", "Cărămizi de Piatră de Cer");
        add("block.ae2.sky_stone_brick_slab", "Laborator de Cărămizi de Piatră a Cerului");
        add("block.ae2.sky_stone_brick_stairs", "Scări cu cărămizi din piatra cerului");
        add("block.ae2.sky_stone_brick_wall", "Perete de Cărămidă de Piatră a Cerului");

        add("block.ae2.sky_stone_small_brick", "Cărămizi mici de Piatră de Cer");
        add("block.ae2.sky_stone_small_brick_slab", "Laborator mic de Cărămidă din piatra cerului");
        add("block.ae2.sky_stone_small_brick_stairs", "Scări mici de cărămidă din piatra cerului");
        add("block.ae2.sky_stone_small_brick_wall", "Perete mic de cărămidă de piatră Cerul");

        // Internal and development items
        add("item.ae2.wrapped_generic_stack", "Stivă Generică înfășurată");

        add("item.ae2.debug_card", "Dev.CartelăDebug");
        add("item.ae2.debug_replicator_card", "Dev.CartelăReplicatoare");
        add("item.ae2.debug_eraser", "Eraser");
        add("item.ae2.debug_meteorite_placer", "Dispozitiv.MeteoritePlaser");

        add("block.ae2.debug_cube_gen", "Dev.CubeGen");
        add("block.ae2.debug_energy_gen", "Dev.EnergyGen");
        add("block.ae2.debug_item_gen", "Dev.ItemGen");
        add("block.ae2.debug_phantom_node", "Dev.PhantomNode");

        // GUI: screen titles
        add("gui.ae2.MEChest", "Cufăr ME");
        add("gui.ae2.Drive", "Consolă ME");
        add("gui.ae2.Interface", "Interfaţă ME");
        add("gui.ae2.Interfaces", "Interfețe ME");
        add("gui.ae2.CraftingInterface", "Furnizor Model ME");
        add("gui.ae2.IOPort", "Port IO ME");
        add("gui.ae2.Wireless", "Punct de Acces Wireless");
        add("gui.ae2.QuantumLinkChamber", "Cameră de Legătură Quantică");

        add("gui.ae2.ImportBus", "Punct de Import ME");
        add("gui.ae2.ExportBus", "Punct de Export ME");
        add("gui.ae2.IOBuses", "Punct de Import/Export ME");
        add("gui.ae2.StorageBus", "Punct de Stocare");
        add("gui.ae2.FormationPlane", "Plan de formație");
        add("gui.ae2.LevelEmitter", "Emiţător de Nivel ME");
        add("gui.ae2.EnergyLevelEmitter", "Emitentul nivelului de energie al ME");

        add("gui.ae2.ImportBusFluids", "MME Import autobuz cu lichid");
        add("gui.ae2.ExportBusFluids", "Export autobuz ME cu lichid");
        add("gui.ae2.StorageBusFluids", "Autocar de stocare a lichidelor");

        add("gui.ae2.Inscriber", "Inscripţioner");
        add("gui.ae2.MolecularAssembler", "Asamblator Molecular");
        add("gui.ae2.Condenser", "Condensator de Materie");
        add("gui.ae2.VibrationChamber", "Cameră de Vibraţie");
        add("gui.ae2.CellWorkbench", "Masă de Lucru de Celulă");
        add("gui.ae2.SkyChest", "Cufăr de Piatră de Cer");
        add("gui.ae2.SpatialIOPort", "Port Spaţial IO");
        add("gui.ae2.SpatialAnchor", "Ancoră spaţială");

        add("gui.ae2.Terminal", "Terminal");
        add("gui.ae2.CraftingTerminal", "Terminal de Craftare");
        add("gui.ae2.PatternEncoding", "Codare model");
        add("gui.ae2.PatternAccessTerminal", "Terminalul de Acces Model");
        add("gui.ae2.PatternAccessTerminalShort", "Modelul A. Terminal");
        add("gui.ae2.WirelessTerminal", "Termen Wireless");
        add("gui.ae2.WirelessTerminals", "Terminale wireless");
        add("gui.ae2.PortableCell", "Celulă Portabilă");
        add("gui.ae2.PortableCells", "Celule portabile");
        add("gui.ae2.StorageCells", "Celule de Stocare ME");

        add("gui.ae2.NetworkTool", "Unealtă de Reţea");
        add("gui.ae2.UpgradeToolbelt", "Îmbunătățește Toolbelt");
        add("gui.ae2.QuartzCuttingKnife", "Cuţit de Tăiat de Cuarţ");
        add("gui.ae2.QuartzTools", "Instrumente Quartz");
        add("gui.ae2.Priority", "Prioritate");
        add("gui.ae2.PriorityInsertionHint", "Inserare: prioritate mai mare");
        add("gui.ae2.PriorityExtractionHint", "Extracție: Prioritatea redusă prima");

        // GUI: buttons and words used in several screens
        add("gui.ae2.Next", "Următoarea");
        add("gui.ae2.Start", "Pornire");
        add("gui.ae2.Cancel", "Anulează");
        add("gui.ae2.Suspend", "Suspendă");
        add("gui.ae2.Resume", "Reluare");
        add("gui.ae2.Set", "Setează");
        add("gui.ae2.Clean", "Curăță");
        add("gui.ae2.Config", "Configuraţie");
        add("gui.ae2.Yes", "Da");
        add("gui.ae2.No", "Nr");
        add("gui.tooltips.ae2.On", "Activat");
        add("gui.tooltips.ae2.Off", "Dezactivat");

        add("gui.ae2.And", "şi");
        add("gui.ae2.Or", "sau");
        add("gui.ae2.Of", "de");
        add("gui.ae2.With", "cu");
        add("gui.ae2.Nothing", "Nimic");
        add("gui.ae2.Empty", "Golire");
        add("gui.ae2.Blank", "Gol");
        add("gui.ae2.Deprecated", "Dezaprobată");
        add("gui.tooltips.ae2.NoSuchMessage", "Niciun astfel de mesaj");

        add("gui.ae2.Items", "Articole");
        add("gui.ae2.Fluids", "Lichide");
        add("gui.ae2.Types", "Tipuri");
        add("gui.ae2.Stored", "Stocat");
        add("gui.ae2.StoredItems", "Iteme Stocate");
        add("gui.ae2.StoredFluids", "Fluide stocate");
        add("gui.ae2.Stores", "Magazine");
        add("gui.tooltips.ae2.Amount", "Cantitate: %d");

        add("gui.ae2.SelectAmount", "Selectați suma");
        add("gui.ae2.InvalidNumber", "Introduceți un număr sau o expresie matematică, de exemplu: 3*4");
        add("gui.ae2.NumberNonInteger", "Trebuie să fie număr întreg");
        add("gui.ae2.NumberLessThanMinValue", "Introduceți un număr mai mare sau egal cu %s");
        add("gui.ae2.NumberGreaterThanMaxValue", "Introduceți un număr mai mic sau egal cu %s");

        add("gui.tooltips.ae2.LeftClick", "Click stanga");
        add("gui.tooltips.ae2.RightClick", "Clic-Dreapta");
        add("gui.tooltips.ae2.MiddleClick", "Clic mijlociu");
        add("gui.tooltips.ae2.MouseButton", "Șoricel %d");
        add("gui.tooltips.ae2.SetAction", "%s: Setează %s");
        add("gui.tooltips.ae2.StoreAction", "%s: Magazin %s");
        add("gui.tooltips.ae2.ModifyAmountAction", "%s: Modificare sumă");
        add("gui.ae2.PressShiftForFullList", "Apăsați [Shift] pentru lista completă");

        add("gui.tooltips.ae2.OpenGuide", "Ghid deschis");
        add("gui.tooltips.ae2.OpenGuideDetail", "Solicitaţi ajutor de la ghidul AE2");
        add("gui.tooltips.ae2.Clear", "Şterge");
        add("gui.tooltips.ae2.ClearSettings", "Şterge Configurație/Setări");

        add("gui.tooltips.ae2.DurationFormatHours", "%sh");
        add("gui.tooltips.ae2.DurationFormatMinutes", "%sm");
        add("gui.tooltips.ae2.DurationFormatSeconds", "%ss");
        add("gui.ae2.ETAFormat", "HH:mm:ss");

        add("gui.tooltips.ae2.SideAny", "în orice parte");
        add("gui.tooltips.ae2.SideTop", "sus");
        add("gui.tooltips.ae2.SideBottom", "jos");
        add("gui.tooltips.ae2.SideFront", "faţă");
        add("gui.tooltips.ae2.SideBack", "înapoi");
        add("gui.tooltips.ae2.SideLeft", "stânga");
        add("gui.tooltips.ae2.SideRight", "dreapta");
        add("gui.tooltips.ae2.CanInsertFrom", "Poate insera de la %s");
        add("gui.tooltips.ae2.CanExtractFrom", "Poți extrage din %s");

        add("gui.ae2.units.appliedenergistics", "AE");
        add("gui.tooltips.ae2.PowerUnits", "Unitate de Energie");

        add("gui.ae2.Fluix", "Fluix");
        add("gui.ae2.Lumen", "Lumen");
        add("gui.ae2.Black", "Negru");
        add("gui.ae2.Blue", "Albastru");
        add("gui.ae2.Brown", "Maro");
        add("gui.ae2.Cyan", "Turcoaz");
        add("gui.ae2.Gray", "Gri");
        add("gui.ae2.Green", "Verde");
        add("gui.ae2.LightBlue", "Albastru-Deschis");
        add("gui.ae2.LightGray", "Gri-Deschis");
        add("gui.ae2.Lime", "Verde-Deschis");
        add("gui.ae2.Magenta", "Magenta");
        add("gui.ae2.Orange", "Portocaliu");
        add("gui.ae2.Pink", "Roz");
        add("gui.ae2.Purple", "Violet");
        add("gui.ae2.Red", "Roşu");
        add("gui.ae2.White", "Alb");
        add("gui.ae2.Yellow", "Galben");

        // GUI: settings buttons
        add("gui.tooltips.ae2.RedstoneMode", "Modul de Piatră-Roşie");
        add("gui.tooltips.ae2.AlwaysActive", "Mereu activ");
        add("gui.tooltips.ae2.ActiveWithoutSignal", "Activ fără semnal");
        add("gui.tooltips.ae2.ActiveWithSignal", "Activ cu semnal");
        add("gui.tooltips.ae2.ActiveOnPulse", "Activeaza odată per puls");

        add("gui.tooltips.ae2.LevelType", "Tip de Nivel");
        add("gui.tooltips.ae2.LevelType_Item", "Obiect");
        add("gui.tooltips.ae2.LevelType_Energy", "Energie");
        add("gui.tooltips.ae2.EmitLevelsBelow", "Emite numai când nivelele sunt sub sau egale cu limita.");
        add("gui.tooltips.ae2.EmitLevelAbove", "Emite când nivelele sunt peste sau egale cu limita.");

        add("gui.tooltips.ae2.EmitterMode", "Modul Emitter Fabricare");
        add("gui.tooltips.ae2.CraftViaRedstone", "Emite Piatra Retrasă pentru a crea obiecte.");
        add("gui.tooltips.ae2.EmitWhenCrafting", "Emite Piatra Redstone în timp ce obiectul este meșteșugit.");

        add("gui.tooltips.ae2.Craft", "Craftează iteme când necesare când se exportează.");
        add("gui.tooltips.ae2.CraftOnly",
                "A nu se utiliza articole stocate, numai articole de ambarcațiune în timpul exportului.");
        add("gui.tooltips.ae2.CraftEither",
                "Folosește articole stocate sau meșteșugește articole în timpul exportului.");

        add("gui.tooltips.ae2.FuzzyMode", "Comparaţie Fuzzy");
        add("gui.tooltips.ae2.FZIgnoreAll", "Potriveşte Oricare");
        add("gui.tooltips.ae2.FZPercent_25", "Împarte Lovitura la 25%");
        add("gui.tooltips.ae2.FZPercent_50", "Împarte Lovitura la 50%");
        add("gui.tooltips.ae2.FZPercent_75", "Împarte Lovitura la 75%");
        add("gui.tooltips.ae2.FZPercent_99", "Împarte elementele deteriorate");

        add("gui.tooltips.ae2.IOMode", "Modul de Input/Output");
        add("gui.tooltips.ae2.Read", "Doar Extrage");
        add("gui.tooltips.ae2.Write", "Doar Insertează");
        add("gui.tooltips.ae2.ReadWrite", "Bi-Direcţional");

        add("gui.tooltips.ae2.FilterOnExtract", "Operațiuni filtrate");
        add("gui.tooltips.ae2.FilterOnExtractEnabled", "Filtru la inserare și extracție.");
        add("gui.tooltips.ae2.FilterOnExtractDisabled", "Doar filtrează la inserție.");

        add("gui.tooltips.ae2.ReportInaccessibleItems", "Raportează elemente inaccesibile");
        add("gui.tooltips.ae2.ReportInaccessibleItemsYes", "Da: Elementele care nu pot fi extrase vor fi vizibile.");
        add("gui.tooltips.ae2.ReportInaccessibleItemsNo", "Nr: Doar elementele care pot fi extrase vor fi vizibile.");
        add("gui.tooltips.ae2.ReportInaccessibleFluids", "Raportează fluidele inaccesibile");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsYes", "Da: Vor fi vizibile fluidele care nu pot fi extrase.");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsNo", "Nr: Doar fluidele care pot fi extrase vor fi vizibile.");

        add("gui.tooltips.ae2.PartitionStorage", "Stocare prin Partiţie");
        add("gui.tooltips.ae2.PartitionStorageHint",
                "Configurează Partiţie bazat pe iteme stocate în momentul de faţă.");
        add("gui.ae2.CopyMode", "Mod Copie");
        add("gui.ae2.CopyModeDesc",
                "Controlează dacă conținutul panoului de configurare este golit când îndepărtați celula.");

        add("gui.tooltips.ae2.BlockPlacement", "Plasare bloc");
        add("gui.tooltips.ae2.BlockPlacementYes", "Blocurile vor fi plasate ca bloc.");
        add("gui.tooltips.ae2.BlockPlacementNo", "Blocurile vor fi aruncate ca element.");

        add("gui.tooltips.ae2.SchedulingMode", "Modul de planificare");
        add("gui.tooltips.ae2.SchedulingModeDefault",
                "Exportați primul element până când rețeaua este goală, apoi încercați următoarele.");
        add("gui.tooltips.ae2.SchedulingModeRoundRobin", "Exportă folosind modul robin.");
        add("gui.tooltips.ae2.SchedulingModeRandom", "Exportă elementele în mod aleatoriu.");

        add("gui.tooltips.ae2.InterfaceBlockingMode", "Mod de Blocare");
        add("gui.tooltips.ae2.Blocking", "Nu împinge iteme de craftare dacă inventar conține iteme.");
        add("gui.tooltips.ae2.NonBlocking", "Ignoră conținutul inventarului selectat.");
        add("gui.tooltips.ae2.InterfaceCraftingMode", "Mod de Craftare");
        add("gui.tooltips.ae2.InterfaceSetStockAmount", "Setează suma la stoc");

        add("gui.tooltips.ae2.LockCraftingMode", "Construire de blocare");
        add("gui.tooltips.ae2.LockCraftingModeNone", "Niciodată");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneHigh", "Cu semnal de piatră roșie");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneLow", "Fără semnal de piatră roșie");
        add("gui.tooltips.ae2.LockCraftingUntilRedstonePulse", "Până când pulsul de piatră roșie este primit");
        add("gui.tooltips.ae2.LockCraftingUntilResultReturned",
                "Până când rezultatul principal al meșteșugului este returnat");
        add("gui.ae2.CraftingLockIsLocked", "Fabricația este blocată");
        add("gui.ae2.CraftingLockIsUnlocked", "Fabricarea este deblocată");

        add("gui.tooltips.ae2.TransferDirection", "Transfereaza Direcţie");
        add("gui.tooltips.ae2.TransferToStorageCell", "Transfereaza informaţii la Celula de Stocare");
        add("gui.tooltips.ae2.TransferToNetwork", "Transfereaza informaţii la Reţea");

        add("gui.tooltips.ae2.OperationMode", "Modul de Operare");
        add("gui.tooltips.ae2.MoveWhenEmpty", "Trece la output când gol.");
        add("gui.tooltips.ae2.MoveWhenWorkIsDone", "Trece la output când treaba este terminată.");
        add("gui.tooltips.ae2.MoveWhenFull", "Trece la output când plin.");

        add("gui.tooltips.ae2.CondenserOutput", "Condensator ME - Output");
        add("gui.tooltips.ae2.Trash", "Distruge Iteme");
        add("gui.tooltips.ae2.MatterBalls", "Condensează în Mingi de Materie\n%s per item");
        add("gui.tooltips.ae2.Singularity", "Condensează în Singularităţi\n%s per item");

        add("gui.tooltips.ae2.InscriberSideness", "Mod de acces automat");
        add("gui.tooltips.ae2.InscriberSidenessSeparate",
                "Automatizarea poate accesa sloturi din anumite părți. Sloturile de sus și cele de jos pot fi extrase.");
        add("gui.tooltips.ae2.InscriberSidenessCombined",
                "Automatizarea poate accesa orice slot din orice parte. Sloturile de intrare nu pot fi extrase.");
        add("gui.tooltips.ae2.AutoExport", "Auto-exportare");
        add("gui.tooltips.ae2.AutoExportOn",
                "Produsele produse vor fi exportate automat prin orice parte de extracție.");
        add("gui.tooltips.ae2.AutoExportOff", "Produsele produse nu vor fi exportate automat.");
        add("gui.tooltips.ae2.InscriberBufferSize", "Mărimea cărucioarelor de intrare");
        add("gui.tooltips.ae2.InscriberBufferHigh", "Stivă la 64");
        add("gui.tooltips.ae2.InscriberBufferLow", "Stivă la 4");

        add("gui.tooltips.ae2.OverlayMode", "Overlay Mode");
        add("gui.tooltips.ae2.OverlayModeYes", "Arată zona încărcată din lume.");
        add("gui.tooltips.ae2.OverlayModeNo", "Zona încărcată este ascunsă.");

        add("gui.ae2.TransparentFacades", "Facade transparente");
        add("gui.ae2.TransparentFacadesHint",
                "Controlează vizibilitatea fațadelor în timp ce instrumentul de rețea este pe bara de instrumente.");

        // GUI: terminals
        add("gui.tooltips.ae2.SortBy", "Sorteaza cu");
        add("gui.tooltips.ae2.ItemName", "Nume de Item");
        add("gui.tooltips.ae2.NumberOfItems", "Numărul Itemelor");
        add("gui.tooltips.ae2.Mod", "Mod");
        add("gui.tooltips.ae2.SortOrder", "Sortează Ordinea");
        add("gui.tooltips.ae2.Ascending", "Crescător");
        add("gui.tooltips.ae2.Descending", "Descrescător");

        add("gui.tooltips.ae2.View", "Vizualizare");
        add("gui.tooltips.ae2.StoredItems", "Iteme de Stocare");
        add("gui.tooltips.ae2.StoredCraftable", "Stocare / Craftabile");
        add("gui.tooltips.ae2.Craftable", "Craftabil");
        add("gui.tooltips.ae2.TypeFilter", "Tipuri de filtre");
        add("gui.ae2.TerminalViewCellsTooltip", "Vezi celulele");

        add("gui.tooltips.ae2.TerminalStyle",
                "Stil de Terminalgui.tooltips.ae2.TerminalStyle_Full=Terminal de Ecran Maregui.tooltips.ae2.TerminalStyle_Tall=Terminal Centrat Maregui.tooltips.ae2.TerminalStyle_Small=Terminal Centrat Mic");
        add("gui.tooltips.ae2.TerminalStyle_Small", "Terminal centrat mic");
        add("gui.tooltips.ae2.TerminalStyle_Medium", "Terminal mediu centrat");
        add("gui.tooltips.ae2.TerminalStyle_Tall", "Terminal înalt centrat");
        add("gui.tooltips.ae2.TerminalStyle_Full", "Înălțime completă");

        add("gui.ae2.TerminalSettingsTitle", "Setări terminal");
        add("gui.tooltips.ae2.TerminalSettings", "Setări terminal");
        add("gui.ae2.TerminalSettingsPinAutoCraftedItems", "Fixează elementele auto-fabricate pe primul rând");
        add("gui.ae2.TerminalSettingsNotifyForFinishedJobs",
                "Notifică cu privire la lucrările de fabricare finalizate (necesită un terminal wireless)");
        add("gui.ae2.TerminalSettingsClearGridOnClose",
                "Curăță automat grila terminalului la închidere (dacă este cazul)");

        add("gui.ae2.SearchPlaceholder", "Caută...");
        add("gui.ae2.SearchTooltip", "Căutare în nume");
        add("gui.ae2.SearchTooltipModId", "Folosește @ pentru a căuta prin mod (@ae2)");
        add("gui.ae2.SearchTooltipItemId", "Folosește * pentru a căuta după id (*cell)");
        add("gui.ae2.SearchTooltipTag", "Folosește # pentru a căuta după etichete (#ingot)");
        add("gui.ae2.SearchTooltipToolTips", "Folosește $ pentru a căuta în tooltips ($looting)");

        add("gui.ae2.SearchSettingsTitle", "Modul de Cutie de Cercetare");
        add("gui.tooltips.ae2.SearchSettingsTooltip", "Arată setările de căutare");
        add("gui.ae2.SearchSettingsUseInternalSearch", "Foloseste AE");
        add("gui.ae2.SearchSettingsUseExternalSearch", "Foloseste %s");
        add("gui.ae2.SearchSettingsAutoFocus", "Auto-Focus pornit");
        add("gui.ae2.SearchSettingsRememberSearch", "Memorează ultima căutare");
        add("gui.ae2.SearchSettingsClearExternal", "Curăță căutarea %s la deschidere");
        add("gui.ae2.SearchSettingsSyncWithExternal", "Sincronizare cu căutarea %s");
        add("gui.ae2.SearchSettingsReplaceWithExternal", "Înlocuiește cu căutarea %s");

        add("gui.tooltips.ae2.FilterMode", "Modul Filtru Căutare");
        add("gui.tooltips.ae2.FilterModeClear", "Curăţaţi la fiecare deschidere.");
        add("gui.tooltips.ae2.FilterModeKeep", "Restabiliți filtrul de căutare anterior.");
        add("gui.tooltips.ae2.InventoryTweaks", "Reordonare Inventar");
        add("gui.tooltips.ae2.TrashController", "Ştergere via Shift / Clickarea Spaţiului.");

        add("gui.tooltips.ae2.StoredAmount", "Salvat: %s");
        add("gui.tooltips.ae2.RequestableAmount", "Solicitabil: %s");
        add("gui.tooltips.ae2.Serial", "Serial: %d");
        add("gui.ae2.ShowingOf", "Se afișează %d din %d");

        add("gui.tooltips.ae2.Stash", "Elemente magazin");
        add("gui.tooltips.ae2.StashDesc", "Elementele de returnare din rețeaua de meșteșugărit în stocarea rețelei.");
        add("gui.tooltips.ae2.StashToPlayer", "Ia Elemente");
        add("gui.tooltips.ae2.StashToPlayerDesc",
                "Întoarce-te obiectele din grila de crafting în inventarul jucătorului.");

        add("gui.tooltips.ae2.InterfaceTerminalDisplayMode", "Mod de afişare");
        add("gui.tooltips.ae2.ShowAllProviders", "Arată toţi furnizorii de model");
        add("gui.tooltips.ae2.ShowVisibleProviders", "Arată furnizorii de model vizibili");
        add("gui.tooltips.ae2.ShowNonFullProviders", "Arată furnizorii de model vizibili cu sloturi goale");
        add("gui.ae2.PatternAccessTerminalHint", "Arată sau ascunde pe Terminalul de Acces Model");
        add("gui.ae2.AttachedTo", "Atașat la: %s");
        add("gui.ae2.Unattached", "Neatașat");
        add("gui.ae2.AdjacentToDifferentMachines", "Adjacent la diferite mașini");

        // GUI: autocrafting
        add("gui.ae2.AutoCrafting", "Auto-fabricare");
        add("gui.ae2.CraftingPlan", "Plan meșteșugărit - %s");
        add("gui.ae2.PartialPlan", "Plan parțial (Missing Ingredients)");
        add("gui.ae2.CraftingStatus", "Starea meșteșugurilor");
        add("gui.ae2.CraftingCPUs", "Fabricare procesoare");
        add("gui.ae2.CPUs", "procesor");
        add("gui.ae2.SelectedCraftingCPU", "Creare CPU: %s");
        add("gui.ae2.NoCraftingCPUs", "Niciun procesor de fabricare nu este disponibil");
        add("gui.ae2.NoCraftingJobs", "Fără Job meșteșugărești activ");
        add("gui.ae2.Automatic", "Automat");

        add("gui.ae2.CalculatingWait", "Calculare Așteptați...");
        add("gui.ae2.BytesUsed", "%s Biţi Folosiţi");
        add("gui.ae2.ConfirmCraftCpuStatus", "Depozitare: %s : Procesor Bio: %s");
        add("gui.ae2.ConfirmCraftNoCpu", "Depozitare: N/A: Procesor CO: N/A");

        add("gui.ae2.FromStorage", "Disponibil: %s");
        add("gui.ae2.Missing", "Lipsă: %s");
        add("gui.ae2.ToCraft", "Pentru a meșteșugi: %s");
        add("gui.ae2.Crafting", "Fabricare: %s");
        add("gui.ae2.Scheduled", "Programat: %s");

        add("gui.tooltips.ae2.CpuSelectionMode", "Mod Auto-Selecţie CPU");
        add("gui.tooltips.ae2.CpuSelectionModeAny", "Pentru cereri din partea jucătorilor sau automatizării");
        add("gui.tooltips.ae2.CpuSelectionModePlayersOnly", "Doar pentru solicitări din partea jucătorilor");
        add("gui.tooltips.ae2.CpuSelectionModeAutomationOnly", "Numai pentru cereri automate");

        add("gui.tooltips.ae2.CpuStatusStorage", "Depozitare %s");
        add("gui.tooltips.ae2.CpuStatusCoProcessor", "%s co-procesor");
        add("gui.tooltips.ae2.CpuStatusCoProcessors", "%s co-procesoare");
        add("gui.tooltips.ae2.CpuStatusCrafting", "Fabricare %s");
        add("gui.tooltips.ae2.CpuStatusCraftedIn", "Fabricat %s în %s");

        add("gui.ae2.CraftErrorIncompletePlan", "Un plan incomplet nu poate fi prezentat.");
        add("gui.ae2.CraftErrorMissingIngredient", "Unele ingrediente nu au putut fi extrase din rețea.");
        add("gui.ae2.CraftErrorCpuBusy", "Procesorul selectat funcționează deja la un alt loc de muncă.");
        add("gui.ae2.CraftErrorCpuOffline", "Procesorul selectat este offline.");
        add("gui.ae2.CraftErrorCpuTooSmall", "Procesorul selectat nu are suficient stocare.");
        add("gui.ae2.CraftErrorNoCpuFound", "Nu există procesoare de crafting în rețea.");
        add("gui.ae2.CraftErrorNoSuitableCpu",
                "Niciunul dintre procesoarele meșteșugărești nu este potrivit pentru acest loc de muncă.");
        add("gui.ae2.CraftErrorNoSuitableCpuBusy", "%d ocupat");
        add("gui.ae2.CraftErrorNoSuitableCpuOffline", "%d offline");
        add("gui.ae2.CraftErrorNoSuitableCpuTooSmall", "%d prea mic");
        add("gui.ae2.CraftErrorNoSuitableCpuExcluded", "%d exclus");
        add("gui.ae2.CraftErrorReplan", "Replanifică");
        add("gui.ae2.CraftErrorRetry", "Reîncercați");

        add("gui.ae2.ToastCraftingJobFinishedTitle", "Auto-Fabricare finalizată");
        add("gui.ae2.ToastCraftingJobFinishedText", "%d %s");

        add("gui.tooltips.ae2.CpuStatusSuspended", "Suspendat");

        // GUI: patterns
        add("gui.ae2.Patterns", "Modele");
        add("gui.ae2.CraftingPattern", "Modelele de meșteșugărit");
        add("gui.ae2.ProcessingPattern", "Procesare modele");
        add("gui.ae2.SmithingTablePattern", "Modele tabelelor de împerechere");
        add("gui.ae2.StonecuttingPattern", "Modele de captare");
        add("gui.ae2.Encoded", "Codat");
        add("gui.ae2.InvalidPattern", "Model invalid");

        add("gui.ae2.Crafts", "Meșteșuguri");
        add("gui.ae2.Produces", "Produs");

        add("gui.tooltips.ae2.Encode", "Codare model");
        add("gui.tooltips.ae2.EncodeDescription",
                "Scrieți modelul introdus pe modelul codificat actual sau pe modelul gol disponibil.");
        add("gui.tooltips.ae2.CycleProcessingOutput", "Cicluri de ieșire");
        add("gui.tooltips.ae2.CycleProcessingOutputTooltip", "Modifică rezultatul primar al acestui model");

        add("gui.ae2.PatternEncoding.primary_processing_result_tooltip", "Rezultatul procesării primare");
        add("gui.ae2.PatternEncoding.primary_processing_result_hint",
                "Poate fi solicitată prin sistemul de ambarcațiuni automate.");
        add("gui.ae2.PatternEncoding.secondary_processing_result_tooltip", "Rezultat secundar de procesare");
        add("gui.ae2.PatternEncoding.secondary_processing_result_hint",
                "Nu poate fi solicitat direct prin sistemul automatizat de meșteșuguri, dar va fi folosit înainte de a fi stocat în rețete în mai multe etape.");

        add("gui.tooltips.ae2.SubstitutionsOn", "Substituţii Activate");
        add("gui.tooltips.ae2.SubstitutionsDescEnabled",
                "Faceți clic pentru a preveni înlocuirea articolelor în rețetă.");
        add("gui.tooltips.ae2.SubstitutionsOff", "Substituții dezactivate");
        add("gui.tooltips.ae2.SubstitutionsDescDisabled", "Click pentru a permite obiecte alternative în rețetă.");
        add("gui.tooltips.ae2.FluidSubstitutions", "Substituţii de lichide");
        add("gui.tooltips.ae2.FluidSubstitutionsDescEnabled",
                "Încercaţi să utilizaţi fluide în locul obiectelor.\nIngredientele substituabile sunt marcate cu verde.");
        add("gui.tooltips.ae2.FluidSubstitutionsDescDisabled", "Nu folosi fluide.");

        add("gui.ae2.ReturnInventory", "Inventar Returnare");

        // GUI: storage cells and upgrades
        add("gui.ae2.MENetworkStorage", "Stocare rețea ME");
        add("gui.ae2.ExternalStorage", "Stocare externă (%s)");
        add("gui.ae2.CantStoreItems", "Nu se pot Contine Magazin!");
        add("gui.ae2.CantFitInsideStorageCell", "Acest element nu se potrivește în alte celule de stocare");
        add("gui.ae2.IncompatibleWithCell", "Incompatibil cu celula");

        add("gui.ae2.Partitioned", "Partiționat");
        add("gui.ae2.Included", "Inclus");
        add("gui.ae2.Excluded", "Exclus");
        add("gui.ae2.Precise", "Precizare");
        add("gui.ae2.Fuzzy", "Fuzzy");

        add("gui.ae2.Unformatted", "Neformatat");
        add("gui.ae2.SerialNumber", "Număr serial: %s");
        add("gui.ae2.StoredSize", "Mărime Stocată");
        add("gui.ae2.SpatialCapacity", "Capacitate: %dx%dx%d");

        add("gui.ae2.StorageCellTooltipUpgrades", "Actualizări:");
        add("gui.ae2.CompatibleUpgrades", "Actualizări compatibile:");
        add("gui.ae2.CompatibleUpgrade", "%s (%s)");
        add("gui.tooltips.ae2.SupportedBy", "Suportat de:");

        // GUI: network, energy, wireless and spatial IO
        add("gui.ae2.NetworkDetails", "Detalii de Reţea");
        add("gui.ae2.ChannelEnergyDrain", "Canal de ploaie pasive: %s");
        add("gui.ae2.EnergyDrain", "Scurgere Pasivă: %s");
        add("gui.ae2.PowerInputRate", "Generare de Energie: %s");
        add("gui.ae2.PowerUsageRate", "Folosire de Energie: %s");
        add("gui.ae2.StoredEnergy", "Energie Stocată");
        add("gui.ae2.Installed", "Instalat: %s");

        add("gui.ae2.Linked", "Legat");
        add("gui.ae2.Unlinked", "Nelegat");
        add("gui.ae2.WirelessRange", "Range: %s m");
        add("gui.tooltips.ae2.LinkWirelessTerminal", "Leagă terminalele wireless aici");
        add("gui.tooltips.ae2.PlaceWirelessBooster", "Mărește raza cu stimulatori wireless");
        add("gui.ae2.InvalidSingularity", "Singularitate nevalidă");

        add("gui.ae2.StoredPower", "Energie Stocată: %s");
        add("gui.ae2.MaxPower", "Energie Maximă: %s");
        add("gui.ae2.RequiredPower", "Energie de care este nevoie: %s");
        add("gui.ae2.Efficiency", "Eficienţă: %s%%");
        add("gui.ae2.SCSSize", "Dimensiune SCS: %sx%sx%s");
        add("gui.ae2.SCSInvalid", "Dimensiune SCS: nevalidă");

        add("gui.ae2.SpatialAnchorStatistics", "Statistici reţea");
        add("gui.ae2.SpatialAnchorUsedPower", "Folosire de Energie: %s");
        add("gui.ae2.SpatialAnchorLoadedChunks", "Chunk-uri încărcate: %s");

        // Item tooltips and recipe hints
        add("gui.ae2.MysteriousQuote", "\"Prin alţii, devenim noi înşine\".");
        add("gui.ae2.NotSoMysteriousQuote", "\"Până acum, oricât de aproape\".");
        add("gui.tooltips.ae2.DoesntDespawn", "Acest obiect nu va descifra.");

        add("gui.ae2.CanBeEnchanted", "Poate fi fermecat");
        add("gui.ae2.IncreasedEnergyUseFromEnchants", "Enchantele cresc consumul de energie");
        add("gui.ae2.IntrinsicEnchant", "Întotdeauna are cel puțin %s");
        add("gui.ae2.TankBucketCapacity", "Poți depozita până la găleți %d");
        add("gui.ae2.TankAmount", "Cantitate: %d");
        add("gui.ae2.TankCapacity", "Capacitate: %d");

        add("gui.ae2.Facade", "Față (%s)");
        add("gui.ae2.FacadeCrafting", "Fabricare facade");
        add("gui.ae2.PutAFluixBlock", "Pune un bloc Fluix aici");
        add("gui.ae2.PutAQuartzTool", "Puneți o armă sau o unealtă Quartz aici");

        add("gui.ae2.P2PAttunementEnergy", "Stocarea energiei portabile (adică baterii)");
        add("gui.ae2.P2PAttunementFluid", "Depozitarea lichidului portabil (de exemplu tancuri, găleți)");
        add("gui.ae2.OCTunnel", "OpenComputere");
        add("gui.ae2.PressureTunnel", "Presiune");

        add("gui.ae2.InWorldCrafting", "AE2 în Crafting mondial");
        add("gui.ae2.CertusQuartzObtain",
                "Certus Quartz este cultivat cu diferite blocuri Budding Certus Quartz, care pot fi găsite în meteori sau fabricate din blocuri regulate de Certus Quartz.");
        add("gui.ae2.inWorldCraftingPresses",
                "Presele meșteșugărești sunt obținute prin ruperea unei Cube Misterioase. Cuburile misterioase sunt în centrul meteoritelor care pot fi găsite în întreaga lume. Pot fi localizate folosind un compas al meteoritului.");
        add("gui.ae2.inWorldSingularity",
                "Pentru a trasa 1 Singularitate şi 1 Dust de Ender şi a provoca o explozie în intervalul elementelor.");
        add("gui.ae2.TransformTypeExplode", "Explodare");
        add("gui.ae2.TransformTypeThrowInFluid", "Aruncă în %s");

        add("gui.ae2.OfSecondOutput", "%1$d%% șansă pentru a doua ieșire.");
        add("gui.ae2.NoSecondOutput", "Fără rezultate secundare");
        add("gui.ae2.MultipleOutputs", "%1$d%% al doilea, %2$d%% a treia realizare.");

        // Chat and action bar messages
        add("chat.ae2.LoadedSettings", "Setări încărcate cu succes.");
        add("chat.ae2.SavedSettings", "Setări salvate cu succes.");
        add("chat.ae2.ResetSettings", "Configurația dispozitivului nou a fost creată și copiată în cardul de memorie.");
        add("chat.ae2.SettingCleared", "Cartelă de memorie ștearsă.");
        add("chat.ae2.InvalidMachine",
                "Nu a fost posibilă încărcarea configurațiilor de la un dispozitiv incompatibil.");
        add("chat.ae2.InvalidMachinePartiallyRestored", "Configurare parțial încărcată: %s.");
        add("chat.ae2.MissingUpgrades", "Nu este suficient %s pentru a restaura upgrade-urile (lipsesc %s).");
        add("chat.ae2.MissingBlankPatterns", "Nu este suficient model gol pentru a restaura modele (lipsesc %s).");
        add("gui.ae2.RestoredGenericSettingConfigInv", "configurare inventar");
        add("gui.ae2.RestoredGenericSettingPriority", "prioritate");
        add("gui.ae2.RestoredGenericSettingSettings", "setări");
        add("gui.ae2.RestoredGenericSettingUpgrades", "upgrade-uri");

        add("exported_setting.ae2.exported_config_inv", "Filtru");
        add("exported_setting.ae2.exported_custom_name", "Nume Personalizat");
        add("exported_setting.ae2.exported_level_emitter_value", "Valoarea Emițătorului de Nivel");
        add("exported_setting.ae2.exported_p2p_frequency", "Frecvență P2P");
        add("exported_setting.ae2.exported_p2p_type", "Tip P2P");
        add("exported_setting.ae2.exported_patterns", "Modele");
        add("exported_setting.ae2.exported_priority", "Prioritate");
        add("exported_setting.ae2.exported_push_direction", "Direcție de apăsare");
        add("exported_setting.ae2.exported_settings", "Setări");
        add("exported_setting.ae2.exported_upgrades", "Îmbunătățiri");

        add("chat.ae2.MaxUpgradesInstalled", "Capacitatea de actualizare a acestui aparat a fost atinsă.");
        add("chat.ae2.MaxUpgradesOfTypeInstalled", "Nu se mai pot instala alte carduri de acest tip.");
        add("chat.ae2.UnsupportedUpgrade", "Acest upgrade nu este acceptat de această mașinărie.");
        add("chat.ae2.OnlyEmptyCellsCanBeDisassembled", "Numai celulele de stocare goale pot fi dezasamblate.");
        add("chat.ae2.ChestCannotReadStorageCell", "Cufăr ME nu poate citi celulă de stocare.");
        add("chat.ae2.CraftingCpuBusy", "Acest crafting CPU este ocupat!");
        add("chat.ae2.AmmoDepleted", "Muniţie epuizată.");
        add("chat.ae2.isNowLocked", "Monitorul este acum încuiat.");
        add("chat.ae2.isNowUnlocked", "Monitorul este acum descuiat.");
        add("chat.ae2.FacadePropertySelected", "Acum ciclizarea prin proprietate '%s'.");
        add("chat.ae2.FacadePropertyWrapped",
                "Se plimbă la prima valoare a lui '%s'. Poți schimba proprietățile prin accesarea fațadei.");

        add("chat.ae2.DeviceNotLinked", "Dispozitivul nu este conectat.");
        add("chat.ae2.LinkedNetworkNotFound", "Rețeaua asociată nu poate fi găsită");
        add("chat.ae2.OutOfRange", "Wireless Afară din Zonă");
        add("chat.ae2.DeviceNotPowered", "Mașinăria are energie puţină.");
        add("chat.ae2.MachineNotPowered", "Mașinăria nu are energie.");
        add("chat.ae2.CommunicationError", "Eroare Comunicând cu Reţeaua.");
        add("chat.ae2.UnknownHotkey", "Tasta Necunoscută: ");
        add("ae2.permission_denied", "Nu ai permisiunea pentru a accesa asta.");

        add("chat.ae2.NoSpatialIOLevel", "Nivelul spaţial I/O lipseşte: %s");
        add("chat.ae2.NoSpatialIOPlots", "Nu există parcele spațiale I/O.");
        add("chat.ae2.NotInSpatialStorageLevel", "Trebuie să se încadreze în nivelul de stocare spațială.");
        add("chat.ae2.NotStorageCell", "Elementele celulei de stocare nu implementează interfața celulară de stocare!");
        add("chat.ae2.Plot", "Loc");
        add("chat.ae2.PlotID", "ID Plot");
        add("chat.ae2.PlotNotFound", "Plot negăsit: %s");
        add("chat.ae2.PlotNotFoundForCurrentPosition", "Nu s-a putut găsi un grafic pentru poziția curentă.");
        add("chat.ae2.ClickToShowDetails", "Click pentru a afișa detaliile");
        add("chat.ae2.ClickToTeleport", "Click pentru a te teleporta la grafic");
        add("chat.ae2.Origin", "Origine");
        add("chat.ae2.Size", "Dimensiune");
        add("chat.ae2.Owner", "Proprietar");
        add("chat.ae2.PlayerConnected", "%s [Connected]");
        add("chat.ae2.PlayerDisconnected", "%s [Disconnected]");
        add("chat.ae2.MinecraftProfile", "Profilul Minecraft (%s)");
        add("chat.ae2.UnknownAE2Player", "Jucător AE2 necunoscut (%s)");
        add("chat.ae2.Unknown", "Necunoscut");
        add("chat.ae2.RegionFile", "Fișier regiune");
        add("chat.ae2.LastTransition", "Ultima tranziție:");
        add("chat.ae2.LastTransitionUnknown", "Ultima tranziție necunoscută");
        add("chat.ae2.NoLastTransition", "Acest grafic nu are o ultimă tranziție cunoscută.");
        add("chat.ae2.Source", "Sursa");
        add("chat.ae2.SourceLink", "%s - %s la %s");
        add("chat.ae2.When", "Când");

        add("chat.ae2.ChannelModeCurrent", "Mod canal curent: %s");
        add("chat.ae2.ChannelModeSet", "Mod canal setat la %s. Actualizat %s grids.");
        add("chat.ae2.CompassTestSection", "Secțiunea [y=%d-%d] %d: %b");
        add("chat.ae2.TestWorldNotInCreativeMode", "Comanda poate fi folosită doar în modul creativ.");
        add("chat.ae2.TestWorldNotInSuperflat", "O lume de testare poate fi configurată doar într-o lume Superplană!");
        add("chat.ae2.TestWorldSetupComplete", "Testul lumii a fost finalizat în %s");
        add("chat.ae2.TestWorldSetupFailed", "Configurarea lumii de testare a eșuat: %s");
        add("chat.ae2.SpecialThanks", "Mulțumiri speciale %s");

        // Commands
        add("commands.ae2.usage",
                "Comenzi furnizate de Aplicate Energistics 2 - utilizați /ae2 lista pentru o listă, și /ae2 ajuta _____ pentru ajutor cu o comandă.");
        add("commands.ae2.permissions", "Nu ai permisiuni adecvate pentru a rula această comandă.");
        add("commands.ae2.ChunkLoggerOn", "Chunk Logging este acum pornit");
        add("commands.ae2.ChunkLoggerOff", "Logarea chunk-ului este oprită acum");

        // Jade (block information)
        add("waila.ae2.DeviceOnline", "Maşinărie Pornită");
        add("waila.ae2.DeviceOffline", "Maşinărie Oprită");
        add("waila.ae2.DeviceMissingChannel", "Maşinărie îi Lipseşte Canal");
        add("waila.ae2.NetworkBooting", "Pornire rețea");
        add("waila.ae2.Channels", "Canale %1$d");
        add("waila.ae2.ChannelsOf", "%1$d din %2$d Canale");
        add("waila.ae2.ErrorControllerConflict", "Eroare: Conflict de controler");
        add("waila.ae2.ErrorNestedP2PTunnel", "Eroare: Tunel Nestat P2P");
        add("waila.ae2.ErrorTooManyChannels", "Eroare: Prea multe canale");

        add("waila.ae2.P2PUnlinked", "Nelegat");
        add("waila.ae2.P2PInputOneOutput", "Legat (intrare Side)");
        add("waila.ae2.P2PInputManyOutputs", "Legate (intrare Side) - Ieșiri %d");
        add("waila.ae2.P2POutput", "Legat (Sid Output )");
        add("waila.ae2.P2PFrequency", "Frecvenţă: %s");
        add("waila.ae2.P2PMECarriedChannels", "Canalele transportate: %d");

        add("waila.ae2.CraftingLockedByRedstoneSignal", "Blocat de semnalul de piatră roșie");
        add("waila.ae2.CraftingLockedByLackOfRedstoneSignal", "Blocat de lipsa semnalului de piatră roșie");
        add("waila.ae2.CraftingLockedUntilPulse", "Se așteaptă ca pulsul de piatră roșie să fie deblocat");
        add("waila.ae2.CraftingLockedUntilResult", "Se așteaptă deblocarea %s (%d)");

        add("waila.ae2.Charged", "%d%% încărcat");
        add("waila.ae2.Stored", "Salvat: %s / %s");
        add("waila.ae2.Contains", "Conţine");
        add("waila.ae2.Crafting", "Fabricare: %s");
        add("waila.ae2.Showing", "Arătând");
        add("waila.ae2.Locked", "Încuiat");
        add("waila.ae2.Unlocked", "Deschis");
        add("waila.ae2.EnchantedWith", "Înspăimântat cu:");

        add("config.jade.plugin_ae2.charger", "Încărcător AE2");
        add("config.jade.plugin_ae2.crafting_monitor", "Monitorizare meșteșuguri AE2");
        add("config.jade.plugin_ae2.debug", "AE2 Debug Info");
        add("config.jade.plugin_ae2.grid_node_state", "Stare rețea AE2");
        add("config.jade.plugin_ae2.part_icon", "Iconiță capitol AE2");
        add("config.jade.plugin_ae2.part_mod_name", "AE2 Mod Name");
        add("config.jade.plugin_ae2.part_name", "Numele capitolului AE2");
        add("config.jade.plugin_ae2.part_tooltip", "AE2 Piesă Tooltip");
        add("config.jade.plugin_ae2.pattern_provider", "Furnizor model AE2");
        add("config.jade.plugin_ae2.power_storage", "AE2 Stare de alimentare");

        // The One Probe (block information)
        add("theoneprobe.ae2.device_online", "Maşinărie Pornită");
        add("theoneprobe.ae2.device_offline", "Maşinărie Oprită");
        add("theoneprobe.ae2.device_missing_channel", "Maşinărie îi Lipseşte Canal");
        add("theoneprobe.ae2.channels", "Canale %1$d");
        add("theoneprobe.ae2.channels_of", "%1$d din %2$d Canale");
        add("theoneprobe.ae2.nested_p2p_tunnel", "Eroare: Tunel Nestat P2P");

        add("theoneprobe.ae2.p2p_unlinked", "Nelegat");
        add("theoneprobe.ae2.p2p_input_one_output", "Legat (intrare Side)");
        add("theoneprobe.ae2.p2p_input_many_outputs", "Legate (intrare Side) - Ieșiri %d");
        add("theoneprobe.ae2.p2p_output", "Legat (Sid Output )");
        add("theoneprobe.ae2.p2p_frequency", "Frecvenţă: %1$s");

        add("theoneprobe.ae2.stored_energy", "%1$d / %2$d");
        add("theoneprobe.ae2.contains", "Conţine");
        add("theoneprobe.ae2.crafting", "Fabricare: %1$s");
        add("theoneprobe.ae2.showing", "Arătând");
        add("theoneprobe.ae2.locked", "Încuiat");
        add("theoneprobe.ae2.unlocked", "Deschis");

        // JEI, REI and EMI (recipe viewers)
        add("ae2.emi_integration.category_charger", "Încărcător");
        add("ae2.emi_integration.category_condenser", "Condensator");
        add("ae2.emi_integration.category_entropy_manipulator", "Manipulator de Entropie");
        add("ae2.emi_integration.category_inscriber", "Inscripţioner");

        add("ae2.rei_jei_integration.transform_category", "Transformare În-Lume");
        add("ae2.rei_jei_integration.submerge_in", "Scufundat în");
        add("ae2.rei_jei_integration.explosion", "Explozie");
        add("ae2.rei_jei_integration.consumed", "Consumat");
        add("ae2.rei_jei_integration.flowing_fluid_name", "%s (curgător)");
        add("ae2.rei_jei_integration.right_click", "Clic-Dreapta");
        add("ae2.rei_jei_integration.shift_right_click", "Shift+Clic-Dreapta");

        add("ae2.rei_jei_integration.charger_required_power", "%d răsuciri sau %d AE");
        add("ae2.rei_jei_integration.crank_description",
                "Atașează maneta la un încărcător pentru a putea încărca manual.");
        add("ae2.rei_jei_integration.entropy_manipulator_heat", "Căldură (%d AE)");
        add("ae2.rei_jei_integration.entropy_manipulator_cool", "Răcoare (%d AE)");

        add("ae2.rei_jei_integration.p2p_tunnel_attunement", "Atac tunel P2P");
        add("ae2.rei_jei_integration.p2p_api_attunement", "Atașează cu orice:");
        add("ae2.rei_jei_integration.p2p_tag_attunement", "Atașează cu orice lucru afișat");

        add("ae2.rei_jei_integration.certus_quartz_growth", "Cristal Certus Crescut");
        add("ae2.rei_jei_integration.quartz_buds_grow_on_budding_quartz",
                "Florile de cristal cresc pe cristalul înfloritor.");
        add("ae2.rei_jei_integration.buds_drop_dust_when_not_fully_grown",
                "O floare de cristal aruncă cristal praf când nu este crescută complet.");
        add("ae2.rei_jei_integration.fully_grown_buds_drop_crystals",
                "O floare de cristal complet crescută aruncă cristale.");
        add("ae2.rei_jei_integration.fortune_applies", "Farmecul Noroc se aplică");
        add("ae2.rei_jei_integration.imperfect_budding_quartz_decays",
                "Cristalul înfloeitor imperfect are o șansă de a se descompune atunci când crește flori.");
        add("ae2.rei_jei_integration.decay_chance", "%d%% șansă");
        add("ae2.rei_jei_integration.budding_quartz_decays_when_broken", "Localitatea se descompune când s-a rupt.");
        add("ae2.rei_jei_integration.silk_touch_prevents_decay_for_imperfect",
                "Atingerea mătăsii previne descompunerea pentru un sfert de prieten imperfect.");
        add("ae2.rei_jei_integration.spatial_io_never_causes_any_decay",
                "Regiunea spaţială I/O nu cauzează niciodată niciun declin.");
        add("ae2.rei_jei_integration.budding_quartz_creation_and_worldgen",
                "Cristalul înfloritor poate fi găsit în meteoriți, sau poate fi regenerat folosind cristale încărcate în apă.");
        add("ae2.rei_jei_integration.flawless_budding_quartz_description",
                "Cristalul perfect nu se descompune niciodată când creste flori. Poate fi găsit doar în meteoriți.");
        add("ae2.rei_jei_integration.crystal_growth_accelerators_effect",
                "Acceleratoarele de creştere a cristalelor accelerează creşterea cristalelor înfloritoare adiacente.");

        add("ae2.rei_jei_integration.encode_pattern", "Codare matriță");
        add("ae2.rei_jei_integration.move_items", "Mută lucrurile");
        add("ae2.rei_jei_integration.has_encoded_ingredients", "Elementele evidențiate sunt deja fabricabile");
        add("ae2.rei_jei_integration.missing_items", "Lucrurile lipsă vor fi omise");
        add("ae2.rei_jei_integration.will_craft", "Va creea obiecte indisponibile");
        add("ae2.rei_jei_integration.ctrl_click_to_craft", "CTRL + click pentru a creea obiecte indisponibile");
        add("ae2.rei_jei_integration.requires_processing_mode", "Au nevoie de modul procesare");
        add("ae2.rei_jei_integration.recipe_too_large", "Rețete mai mari de 3x3");
        add("ae2.rei_jei_integration.incompatible_recipe", "Rețetă incompatibilă");
        add("ae2.rei_jei_integration.missing_id", "Rețeta nu poate fi identificată");
        add("ae2.rei_jei_integration.no_items", "Nu s-a găsit niciun lucru compatibil");
        add("ae2.rei_jei_integration.no_output", "Rețeta nu are ieșire");

        // Advancements
        add("achievement.ae2.Root", "Energetici Aplicate");
        add("achievement.ae2.Root.desc",
                "Când un cufăr pur și simplu nu este suficient. Faceți rost de cupru pentru a începe aventura AE2.");
        add("achievement.ae2.Compass", "Vânător de Meteoriți");
        add("achievement.ae2.Compass.desc", "Creează o Busolă pentru Meteoriți");
        add("achievement.ae2.Presses", "Tehnologie Necunoscută");
        add("achievement.ae2.Presses.desc", "Găsiți toate Matrițele de Procesor");
        add("achievement.ae2.Charger", "E timpul încărcării !");
        add("achievement.ae2.Charger.desc", "Creează un Încărcător");
        add("achievement.ae2.ChargedQuartz", "Șocant");
        add("achievement.ae2.ChargedQuartz.desc", "Încarcă Cristal cu un Încărcător");
        add("achievement.ae2.Fluix", "Nenatural");
        add("achievement.ae2.Fluix.desc", "Creează Cristale Fluix");
        add("achievement.ae2.CrystalGrowthAccelerator", "Accelerator este o subestimare");
        add("achievement.ae2.CrystalGrowthAccelerator.desc", "Creează un Accelerator de Creștere a Cristalelor");

        add("achievement.ae2.GlassCable", "Conexiune Fluix de Energie");
        add("achievement.ae2.GlassCable.desc", "Creează un cablu ME de sticlă");
        add("achievement.ae2.Facade", "Estetica de Rețea");
        add("achievement.ae2.Facade.desc", "Creează o fațadă de cablu");
        add("achievement.ae2.Controller", "Comutator de Rețea");
        add("achievement.ae2.Controller.desc", "Creează un Controler");
        add("achievement.ae2.Networking1", "Ucenic de Rețea");
        add("achievement.ae2.Networking1.desc", "Folosește 8 canale folosind dispozitive într-o rețea.");
        add("achievement.ae2.Networking2", "Inginer de Rețea");
        add("achievement.ae2.Networking2.desc", "Folosește 126 de canale folosind dispozitive într-o rețea.");
        add("achievement.ae2.Networking3", "Administrator de Rețea");
        add("achievement.ae2.Networking3.desc", "Folosește 2048 de canale folosind dispozitive într-o rețea.");
        add("achievement.ae2.NetworkTool", "Diagnoză Rețea");
        add("achievement.ae2.NetworkTool.desc", "Creează o Unealtă de Rețea");
        add("achievement.ae2.P2P", "Rețea Punct la Punct");
        add("achievement.ae2.P2P.desc", "Creează un tunel P2P");
        add("achievement.ae2.QNB", "Tunel Cuantic");
        add("achievement.ae2.QNB.desc", "Creează o Legătură Cuantică");
        add("achievement.ae2.Recursive", "Rețea Recursivă");
        add("achievement.ae2.Recursive.desc", "Puneți o Legătură de Stocare pe o Interfață.");

        add("achievement.ae2.StorageCell", "Mai bune decât Cuferele");
        add("achievement.ae2.StorageCell.desc", "Creează o celulă de stocare");
        add("achievement.ae2.PortableCell", "Nomadul Stocării");
        add("achievement.ae2.PortableCell.desc", "Creează o celulă portabilă");
        add("achievement.ae2.StorageBus", "Potențial Nelimitat");
        add("achievement.ae2.StorageBus.desc", "Creează o Legătură de Stocare");
        add("achievement.ae2.IOPort", "Celulă de stocare amestecată");
        add("achievement.ae2.IOPort.desc", "Creează un port IO");
        add("achievement.ae2.SpatialIO", "Coordonare spațială");
        add("achievement.ae2.SpatialIO.desc", "Creează un Port IO Spatial");
        add("achievement.ae2.SpatialIOExplorer", "Sa pornim curajos");
        add("achievement.ae2.SpatialIOExplorer.desc", "Stochează-te intr-o celulă spațială de stocare");

        add("achievement.ae2.CraftingTerminal", "O masă (mult) mai mare");
        add("achievement.ae2.CraftingTerminal.desc", "Creează un Terminal de Fabricare");
        add("achievement.ae2.PatternTerminal", "Maestrul fabricării");
        add("achievement.ae2.PatternTerminal.desc", "Creează un Terminal de Codificare Matrițe");
        add("achievement.ae2.CraftingCPU", "Fabricarea Viitorului");
        add("achievement.ae2.CraftingCPU.desc", "Creează o Unitate de Fabricare");

        // Key bindings
        add("key.ae2.category", "Energistici Aplicate 2");
        add("key.ae2.guide", "Ghid deschis pentru articole");
        add("key.ae2.wireless_terminal", "Deschide terminalul Wireless");
        add("key.ae2.portable_item_cell", "Deschide celula portabilă");
        add("key.ae2.portable_fluid_cell", "Deschide celula portabilă cu lichid");
        add("key.ae2.part_placement_opposite", "Plasează capitole pe partea opusă");
        add("key.toggle_focus.desc", "Comută focalizarea căsuței de căutare");

        // Entities, dimension, deaths and statistics
        add("entity.ae2.tiny_tnt_primed", "Mică TNT Primită");
        add("entity.minecraft.villager.ae2.fluix_researcher", "Cercetător de Fluix");

        add("biome.ae2.spatial_storage", "Stocare Spațială");
        add("dimension.ae2.spatial_storage", "Stocare Spațială");

        add("death.attack.matter_cannon", "%1$s a fost împuşcat de %2$s");
        add("death.attack.matter_cannon.item", "%1$s a fost împuşcat de %2$s folosind %3$s");

        add("stat.ae2.items_inserted", "Articole adăugate la ME Storage");
        add("stat.ae2.items_extracted", "Articole extrase din ME Depozitare");
    }
}
