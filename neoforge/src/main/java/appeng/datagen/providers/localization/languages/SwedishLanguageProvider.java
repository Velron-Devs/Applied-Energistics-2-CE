package appeng.datagen.providers.localization.languages;

import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.datagen.providers.localization.AE2LanguageOrder;
import appeng.datagen.providers.localization.OrderedLanguageProvider;

public class SwedishLanguageProvider extends OrderedLanguageProvider {
    public SwedishLanguageProvider(PackOutput output) {
        super(output, AppEng.MOD_ID, "sv_se", AE2LanguageOrder.ORDER);
    }

    @Override
    protected void addTranslations() {
        // Creative tabs
        add("gui.ae2.CreativeTab", "Tillämpad energi 2");
        add("gui.ae2.CreativeTabFacades", "Applied Energistics 2 - Fasader");

        // Materials
        add("item.ae2.certus_quartz_crystal", "Certuskvartskristall");
        add("item.ae2.charged_certus_quartz_crystal", "Uppladdad certuskvartskristall");
        add("item.ae2.certus_quartz_dust", "Certuskvartsdamm");

        add("item.ae2.fluix_crystal", "Fluixkristall");
        add("item.ae2.fluix_dust", "Fluixdamm");
        add("item.ae2.fluix_pearl", "Fluixpärla");

        add("item.ae2.silicon", "Silikon");
        add("item.ae2.sky_dust", "Himmelstensdamm");
        add("item.ae2.ender_dust", "Enderdamm");

        add("item.ae2.matter_ball", "Materiaboll");
        add("item.ae2.singularity", "Singularitet");
        add("item.ae2.quantum_entangled_singularity", "Kvantumbunden singularitet");

        add("item.ae2.formation_core", "Formationskärna");
        add("item.ae2.annihilation_core", "Annihilationskärna");
        add("item.ae2.wireless_receiver", "Trådlös mottagare");
        add("item.ae2.wireless_booster", "Trådlös förstärkning");

        // Inscriber presses, printed circuits and processors
        add("item.ae2.silicon_press", "Silikonpressform");
        add("item.ae2.logic_processor_press", "Logikpressform");
        add("item.ae2.calculation_processor_press", "Beräkningspressform");
        add("item.ae2.engineering_processor_press", "Ingenjörspressform");
        add("item.ae2.name_press", "Namnpressform");

        add("item.ae2.printed_silicon", "Pressat silikon");
        add("item.ae2.printed_logic_processor", "Pressad logikkrets");
        add("item.ae2.printed_calculation_processor", "Pressad beräkningskrets");
        add("item.ae2.printed_engineering_processor", "Pressad ingenjörskrets");

        add("item.ae2.logic_processor", "Logikprocessor");
        add("item.ae2.calculation_processor", "Beräkningsprocessor");
        add("item.ae2.engineering_processor", "Ingenjörsprocessor");

        // Cables
        add("item.ae2.quartz_fiber", "Kvartsfiber");
        add("item.ae2.cable_anchor", "Kabelankare");
        add("item.ae2.facade", "Kabelfasad");
        add("block.ae2.cable_bus", "AE2-kabel och/eller -buss");

        add("item.ae2.fluix_glass_cable", "ME-fluixglaskabel");
        add("item.ae2.black_glass_cable", "Svart ME-glaskabel");
        add("item.ae2.blue_glass_cable", "Blå ME-glaskabel");
        add("item.ae2.brown_glass_cable", "Brun ME-glaskabel");
        add("item.ae2.cyan_glass_cable", "Turkos ME-glaskabel");
        add("item.ae2.gray_glass_cable", "Grå ME-glaskabel");
        add("item.ae2.green_glass_cable", "Grön ME-glaskabel");
        add("item.ae2.light_blue_glass_cable", "Ljusblå ME-glaskabel");
        add("item.ae2.light_gray_glass_cable", "Ljusgrå ME-glaskabel");
        add("item.ae2.lime_glass_cable", "Limegrön ME-glaskabel");
        add("item.ae2.magenta_glass_cable", "Ljuslila ME-glaskabel");
        add("item.ae2.orange_glass_cable", "Orange smart ME-kabel");
        add("item.ae2.pink_glass_cable", "Rosa ME-glaskabel");
        add("item.ae2.purple_glass_cable", "Lila ME-glaskabel");
        add("item.ae2.red_glass_cable", "Röd ME-glaskabel");
        add("item.ae2.white_glass_cable", "Vit ME-glaskabel");
        add("item.ae2.yellow_glass_cable", "Gul ME-glaskabel");

        add("item.ae2.fluix_covered_cable", "Täckt ME-fluixkabel");
        add("item.ae2.black_covered_cable", "Svart täckt ME-kabel");
        add("item.ae2.blue_covered_cable", "Blå täckt ME-kabel");
        add("item.ae2.brown_covered_cable", "Brun täckt ME-kabel");
        add("item.ae2.cyan_covered_cable", "Turkos täckt ME-kabel");
        add("item.ae2.gray_covered_cable", "Grå täckt ME-kabel");
        add("item.ae2.green_covered_cable", "Grön täckt ME-kabel");
        add("item.ae2.light_blue_covered_cable", "Ljusblå täckt ME-kabel");
        add("item.ae2.light_gray_covered_cable", "Ljusgrå täckt ME-kabel");
        add("item.ae2.lime_covered_cable", "Limegrön täckt ME-kabel");
        add("item.ae2.magenta_covered_cable", "Ljuslila täckt ME-kabel");
        add("item.ae2.orange_covered_cable", "Orange täckt ME-kabel");
        add("item.ae2.pink_covered_cable", "Rosa täckt ME-kabel");
        add("item.ae2.purple_covered_cable", "Lila täckt ME-kabel");
        add("item.ae2.red_covered_cable", "Röd täckt ME-kabel");
        add("item.ae2.white_covered_cable", "Vit täckt ME-kabel");
        add("item.ae2.yellow_covered_cable", "Gul täckt ME-kabel");

        add("item.ae2.fluix_smart_cable", "Smart ME-fluixkabel");
        add("item.ae2.black_smart_cable", "Svart smart ME-kabel");
        add("item.ae2.blue_smart_cable", "Blå smart ME-kabel");
        add("item.ae2.brown_smart_cable", "Brun smart ME-kabel");
        add("item.ae2.cyan_smart_cable", "Turkos smart ME-kabel");
        add("item.ae2.gray_smart_cable", "Grå smart ME-kabel");
        add("item.ae2.green_smart_cable", "Grön smart ME-kabel");
        add("item.ae2.light_blue_smart_cable", "Ljusblå smart ME-kabel");
        add("item.ae2.light_gray_smart_cable", "Ljusgrå smart ME-kabel");
        add("item.ae2.lime_smart_cable", "Limegrön smart ME-kabel");
        add("item.ae2.magenta_smart_cable", "Ljuslila smart ME-kabel");
        add("item.ae2.orange_smart_cable", "Orange smart ME-kabel");
        add("item.ae2.pink_smart_cable", "Rosa smart ME-kabel");
        add("item.ae2.purple_smart_cable", "Lila smart ME-kabel");
        add("item.ae2.red_smart_cable", "Röd smart ME-kabel");
        add("item.ae2.white_smart_cable", "Vit smart ME-kabel");
        add("item.ae2.yellow_smart_cable", "Gul smart ME-kabel");

        add("item.ae2.fluix_covered_dense_cable", "Kompakt täckt ME-fluixkabel");
        add("item.ae2.black_covered_dense_cable", "Svart kompakt täckt ME-kabel");
        add("item.ae2.blue_covered_dense_cable", "Blå kompakt täckt ME-kabel");
        add("item.ae2.brown_covered_dense_cable", "Brun kompakt täckt ME-kabel");
        add("item.ae2.cyan_covered_dense_cable", "Turkos kompakt täckt ME-kabel");
        add("item.ae2.gray_covered_dense_cable", "Grå kompakt täckt ME-kabel");
        add("item.ae2.green_covered_dense_cable", "Grön kompakt täckt ME-kabel");
        add("item.ae2.light_blue_covered_dense_cable", "Ljusblå kompakt täckt ME-kabel");
        add("item.ae2.light_gray_covered_dense_cable", "Ljusgrå kompakt täckt ME-kabel");
        add("item.ae2.lime_covered_dense_cable", "Limegrön kompakt täckt ME-kabel");
        add("item.ae2.magenta_covered_dense_cable", "Ljuslila kompakt täckt ME-kabel");
        add("item.ae2.orange_covered_dense_cable", "Orange kompakt täckt ME-kabel");
        add("item.ae2.pink_covered_dense_cable", "Rosa kompakt täckt ME-kabel");
        add("item.ae2.purple_covered_dense_cable", "Lila kompakt täckt ME-kabel");
        add("item.ae2.red_covered_dense_cable", "Röd kompakt täckt ME-kabel");
        add("item.ae2.white_covered_dense_cable", "Vit kompakt täckt ME-kabel");
        add("item.ae2.yellow_covered_dense_cable", "Gul kompakt täckt ME-kabel");

        add("item.ae2.fluix_smart_dense_cable", "Kompakt smart ME-fluixkabel");
        add("item.ae2.black_smart_dense_cable", "Svart kompakt smart ME-kabel");
        add("item.ae2.blue_smart_dense_cable", "Blå kompakt smart ME-kabel");
        add("item.ae2.brown_smart_dense_cable", "Brun kompakt smart ME-kabel");
        add("item.ae2.cyan_smart_dense_cable", "Turkos kompakt smart ME-kabel");
        add("item.ae2.gray_smart_dense_cable", "Grå kompakt smart ME-kabel");
        add("item.ae2.green_smart_dense_cable", "Grön kompakt smart ME-kabel");
        add("item.ae2.light_blue_smart_dense_cable", "Ljusblå kompakt smart ME-kabel");
        add("item.ae2.light_gray_smart_dense_cable", "Ljusgrå kompakt smart ME-kabel");
        add("item.ae2.lime_smart_dense_cable", "Limegrön kompakt smart ME-kabel");
        add("item.ae2.magenta_smart_dense_cable", "Ljuslila kompakt smart ME-kabel");
        add("item.ae2.orange_smart_dense_cable", "Orange kompakt smart ME-kabel");
        add("item.ae2.pink_smart_dense_cable", "Rosa kompakt smart ME-kabel");
        add("item.ae2.purple_smart_dense_cable", "Lila kompakt smart ME-kabel");
        add("item.ae2.red_smart_dense_cable", "Röd kompakt smart ME-kabel");
        add("item.ae2.white_smart_dense_cable", "Vit kompakt smart ME-kabel");
        add("item.ae2.yellow_smart_dense_cable", "Gul kompakt smart ME-kabel");

        // Cable parts
        add("item.ae2.cable_energy_acceptor", "Energiaccepterare");
        add("item.ae2.cable_interface", "ME-gränssnitt");
        add("item.ae2.cable_pattern_provider", "Mönsterleverantör för ME");

        add("item.ae2.import_bus", "ME-importbuss");
        add("item.ae2.export_bus", "ME-exportbuss");
        add("item.ae2.storage_bus", "ME-lagringsbuss");
        add("item.ae2.toggle_bus", "ME-strömbrytarbuss");
        add("item.ae2.inverted_toggle_bus", "Inverterad ME-strömbrytarbuss");

        add("item.ae2.formation_plane", "ME-formationsplatta");
        add("item.ae2.annihilation_plane", "ME-annihilationsplatta");

        add("item.ae2.level_emitter", "ME-nivåavgivare");
        add("item.ae2.energy_level_emitter", "MIG energinivåutgivare");

        add("item.ae2.monitor", "Ljus upplyst panel");
        add("item.ae2.semi_dark_monitor", "Upplyst panel");
        add("item.ae2.dark_monitor", "Mörk upplyst panel");
        add("item.ae2.storage_monitor", "ME-lagringsskärm");
        add("item.ae2.conversion_monitor", "ME-omvandlingsskärm");

        add("item.ae2.terminal", "ME-terminal");
        add("item.ae2.crafting_terminal", "ME-tillverkningsterminal");
        add("item.ae2.pattern_encoding_terminal", "ME-mönsterterminal");
        add("item.ae2.pattern_access_terminal", "Mönster-åtkomstterminalen för ME");

        add("item.ae2.me_p2p_tunnel", "P2P-tunnel för ME");
        add("item.ae2.item_p2p_tunnel", "P2P-tunnel för föremål");
        add("item.ae2.fluid_p2p_tunnel", "P2P-tunnel för vätska");
        add("item.ae2.fe_p2p_tunnel", "P2P-tunnel för FE");
        add("item.ae2.redstone_p2p_tunnel", "P2P-tunnel för redstone");
        add("item.ae2.light_p2p_tunnel", "P2P-tunnel för ljus");

        // Network blocks
        add("block.ae2.controller", "ME-Styrenhet");
        add("block.ae2.drive", "ME-hårddisk");
        add("block.ae2.chest", "ME-kista");
        add("block.ae2.interface", "ME-gränssnitt");
        add("block.ae2.pattern_provider", "Mönsterleverantör för ME");
        add("block.ae2.io_port", "IO-port för ME");
        add("block.ae2.wireless_access_point", "Trådlös ME-åtkomstpunkt");

        add("block.ae2.quantum_ring", "ME-kvantumring");
        add("block.ae2.quantum_link", "ME-kvantumlänkskammare");

        add("block.ae2.spatial_pylon", "Spatial Pylon");
        add("block.ae2.spatial_io_port", "Spatial IO-port");
        add("block.ae2.spatial_anchor", "Spatial Ankare");

        add("block.ae2.energy_acceptor", "Energiaccepterare");
        add("block.ae2.energy_cell", "Energicell");
        add("block.ae2.dense_energy_cell", "Kompakt energicell");
        add("block.ae2.creative_energy_cell", "Kreativ energicell");
        add("block.ae2.vibration_chamber", "Vibrationskammare");
        add("block.ae2.crystal_resonance_generator", "Crystal Resonance Generator");

        // Crafting CPU blocks
        add("block.ae2.crafting_unit", "Tillverkningsenhet");
        add("block.ae2.crafting_accelerator", "Medbearbetande tillverkningsenhet");
        add("block.ae2.crafting_monitor", "Tillverkningsskärm");
        add("block.ae2.matrix_frame", "Matrisram");

        add("block.ae2.1k_crafting_storage", "Tillverkningslagring (1k)");
        add("block.ae2.4k_crafting_storage", "Tillverkningslagring (4k)");
        add("block.ae2.16k_crafting_storage", "Tillverkningslagring (16k)");
        add("block.ae2.64k_crafting_storage", "Tillverkningslagring (64k)");
        add("block.ae2.256k_crafting_storage", "Tillverkningslagring (256k)");

        // Machines
        add("block.ae2.inscriber", "Pressmaskin");
        add("block.ae2.charger", "Uppladdare");
        add("block.ae2.crank", "Träkrans");
        add("block.ae2.molecular_assembler", "Molekylär montör");
        add("block.ae2.growth_accelerator", "Tillväxt Accelerator");
        add("block.ae2.condenser", "Materiakondensator");
        add("block.ae2.cell_workbench", "Cellarbetsbänk");

        // Storage components and cells
        add("item.ae2.cell_component_1k", "ME-lagringskomponent (1k)");
        add("item.ae2.cell_component_4k", "ME-lagringskomponent (4k)");
        add("item.ae2.cell_component_16k", "ME-lagringskomponent (16k)");
        add("item.ae2.cell_component_64k", "ME-lagringskomponent (64k)");
        add("item.ae2.cell_component_256k", "ME-lagringskomponent (256k)");

        add("item.ae2.item_cell_housing", "ME-lagringsmagasinering");
        add("item.ae2.item_storage_cell_1k", "ME-lagringscell (1k)");
        add("item.ae2.item_storage_cell_4k", "ME-lagringscell (4k)");
        add("item.ae2.item_storage_cell_16k", "ME-lagringscell (16k)");
        add("item.ae2.item_storage_cell_64k", "ME-lagringscell (64k)");
        add("item.ae2.item_storage_cell_256k", "ME-lagringscell (256k)");

        add("item.ae2.fluid_cell_housing", "MIG Fluid Cell hölje");
        add("item.ae2.fluid_storage_cell_1k", "ME-lagringscell för vätska (1k)");
        add("item.ae2.fluid_storage_cell_4k", "ME-lagringscell för vätska (4k)");
        add("item.ae2.fluid_storage_cell_16k", "ME-lagringscell för vätska (16k)");
        add("item.ae2.fluid_storage_cell_64k", "ME-lagringscell för vätska (64k)");
        add("item.ae2.fluid_storage_cell_256k", "ME-lagringscell för vätska (256k)");

        add("item.ae2.portable_item_cell_1k", "Portabel cell");
        add("item.ae2.portable_item_cell_4k", "4k bärbar artikelcell");
        add("item.ae2.portable_item_cell_16k", "16k bärbar artikelcell");
        add("item.ae2.portable_item_cell_64k", "64k bärbar artikelcell");
        add("item.ae2.portable_item_cell_256k", "256k Bärbar artikelcell");

        add("item.ae2.portable_fluid_cell_1k", "1k bärbar vätskecell");
        add("item.ae2.portable_fluid_cell_4k", "4k bärbar vätskecell");
        add("item.ae2.portable_fluid_cell_16k", "16k bärbar vätskecell");
        add("item.ae2.portable_fluid_cell_64k", "64k bärbar vätskecell");
        add("item.ae2.portable_fluid_cell_256k", "256k bärbar vätskecell");

        add("item.ae2.spatial_cell_component_2", "2³ Spatial Komponent");
        add("item.ae2.spatial_cell_component_16", "16³ Spatial Komponent");
        add("item.ae2.spatial_cell_component_128", "128³ Spatial Komponent");
        add("item.ae2.spatial_storage_cell_2", "2³ Spatial Lagringscell");
        add("item.ae2.spatial_storage_cell_16", "16³ Spatial Lagringscell");
        add("item.ae2.spatial_storage_cell_128", "128³ Spatial Lagringscell");

        add("item.ae2.creative_storage_cell", "Kreativ ME-lagringscell");
        add("item.ae2.view_cell", "Visningscell");

        // Upgrade cards
        add("item.ae2.basic_card", "Enkelt kort");
        add("item.ae2.advanced_card", "Avancerat kort");

        add("item.ae2.redstone_card", "Redstonekort");
        add("item.ae2.capacity_card", "Kapacitetskort");
        add("item.ae2.void_card", "Overflow Destruction Card");
        add("item.ae2.fuzzy_card", "Suddigt kort");
        add("item.ae2.speed_card", "Accelereringskort");
        add("item.ae2.inverter_card", "Inverteringskort");
        add("item.ae2.crafting_card", "Tillverkningskort");
        add("item.ae2.equal_distribution_card", "Lika distributionskort");
        add("item.ae2.energy_card", "Energi kort");

        // Patterns
        add("item.ae2.blank_pattern", "Blankt mönster");
        add("item.ae2.crafting_pattern", "Tillverkningsmönster");
        add("item.ae2.processing_pattern", "Bearbetningsmönster");
        add("item.ae2.smithing_table_pattern", "Mönster för sillbord");
        add("item.ae2.stonecutting_pattern", "Stonecutting Mönster");

        // Tools
        add("item.ae2.guide", "Guide");
        add("item.ae2.meteorite_compass", "Meteoritkompass");
        add("item.ae2.memory_card", "Minneskort");
        add("item.ae2.network_tool", "Nätverksverktyg");

        add("item.ae2.wireless_terminal", "Trådlös terminal");
        add("item.ae2.wireless_crafting_terminal", "Trådlös tillverkningsterminal");

        add("item.ae2.charged_staff", "Uppladdad stav");
        add("item.ae2.entropy_manipulator", "Entropimanipulerare");
        add("item.ae2.color_applicator", "Färgpåstrykare");
        add("item.ae2.matter_cannon", "Materiakanon");

        add("item.ae2.certus_quartz_wrench", "Certuskvartsblocknyckel");
        add("item.ae2.certus_quartz_cutting_knife", "Certuskvartskniv");
        add("item.ae2.certus_quartz_sword", "Certuskvartssvärd");
        add("item.ae2.certus_quartz_shovel", "Certuskvartsspade");
        add("item.ae2.certus_quartz_pickaxe", "Certuskvartshacka");
        add("item.ae2.certus_quartz_axe", "Certuskvartsyxa");
        add("item.ae2.certus_quartz_hoe", "Certuskvartsflåhacka");

        add("item.ae2.nether_quartz_wrench", "Netherkvartsblocknyckel");
        add("item.ae2.nether_quartz_cutting_knife", "Netherkvartskniv");
        add("item.ae2.nether_quartz_sword", "Netherkvartssvärd");
        add("item.ae2.nether_quartz_shovel", "Netherkvartsspade");
        add("item.ae2.nether_quartz_pickaxe", "Netherkvartshacka");
        add("item.ae2.nether_quartz_axe", "Netherkvartsyxa");
        add("item.ae2.nether_quartz_hoe", "Netherkvartsflåhacka");

        add("item.ae2.fluix_upgrade_smithing_template", "Fluix uppgradering");
        add("item.ae2.fluix_sword", "Fluix Sword");
        add("item.ae2.fluix_shovel", "Fluix skyffel");
        add("item.ae2.fluix_pickaxe", "Fluix Pickaxe");
        add("item.ae2.fluix_axe", "Fluix Axe");
        add("item.ae2.fluix_hoe", "Fluix Hoe");

        // Paint balls
        add("item.ae2.black_paint_ball", "Svart färgboll");
        add("item.ae2.blue_paint_ball", "Blå färgboll");
        add("item.ae2.brown_paint_ball", "Brun färgboll");
        add("item.ae2.cyan_paint_ball", "Turkos färgboll");
        add("item.ae2.gray_paint_ball", "Grå färgboll");
        add("item.ae2.green_paint_ball", "Grön färgboll");
        add("item.ae2.light_blue_paint_ball", "Ljusblå färgboll");
        add("item.ae2.light_gray_paint_ball", "Ljusgrå färgboll");
        add("item.ae2.lime_paint_ball", "Limegrön färgboll");
        add("item.ae2.magenta_paint_ball", "Ljuslila färgboll");
        add("item.ae2.orange_paint_ball", "Orange färgboll");
        add("item.ae2.pink_paint_ball", "Rosa färgboll");
        add("item.ae2.purple_paint_ball", "Lila färgboll");
        add("item.ae2.red_paint_ball", "Röd färgboll");
        add("item.ae2.white_paint_ball", "Vit färgboll");
        add("item.ae2.yellow_paint_ball", "Gul färgboll");

        add("item.ae2.black_lumen_paint_ball", "Svart lumenfärgboll");
        add("item.ae2.blue_lumen_paint_ball", "Blå lumenfärgboll");
        add("item.ae2.brown_lumen_paint_ball", "Brun lumenfärgboll");
        add("item.ae2.cyan_lumen_paint_ball", "Turkos lumenfärgboll");
        add("item.ae2.gray_lumen_paint_ball", "Grå lumenfärgboll");
        add("item.ae2.green_lumen_paint_ball", "Grön lumenfärgboll");
        add("item.ae2.light_blue_lumen_paint_ball", "Ljusblå lumenfärgboll");
        add("item.ae2.light_gray_lumen_paint_ball", "Ljusgrå lumenfärgboll");
        add("item.ae2.lime_lumen_paint_ball", "Limegrön lumenfärgboll");
        add("item.ae2.magenta_lumen_paint_ball", "Ljuslila lumenfärgboll");
        add("item.ae2.orange_lumen_paint_ball", "Orange lumenfärgboll");
        add("item.ae2.pink_lumen_paint_ball", "Rosa lumenfärgboll");
        add("item.ae2.purple_lumen_paint_ball", "Lila lumenfärgboll");
        add("item.ae2.red_lumen_paint_ball", "Röd lumenfärgboll");
        add("item.ae2.white_lumen_paint_ball", "Vit lumenfärgboll");
        add("item.ae2.yellow_lumen_paint_ball", "Gul lumenfärgboll");

        // World blocks
        add("block.ae2.flawless_budding_quartz", "Flawless Budding Certus Quartz");
        add("block.ae2.flawed_budding_quartz", "Bristad Budding Certus kvarts");
        add("block.ae2.chipped_budding_quartz", "Chipped Budding Certus Quartz");
        add("block.ae2.damaged_budding_quartz", "Skadad Budding Certus kvarts");

        add("block.ae2.small_quartz_bud", "Liten Certus kvarts knopp");
        add("block.ae2.medium_quartz_bud", "Medelstor Certus kvarts knopp");
        add("block.ae2.large_quartz_bud", "Stor Certus kvarts Bud");
        add("block.ae2.quartz_cluster", "Certus kvarts kluster");

        add("block.ae2.mysterious_cube", "Mystisk Kub");
        add("block.ae2.not_so_mysterious_cube", "Inte så mystisk kub");
        add("block.ae2.sky_stone_chest", "Himmelstenskista");
        add("block.ae2.smooth_sky_stone_chest", "Himmelstensblockkista");
        add("block.ae2.sky_stone_tank", "Himmel Stentank");

        add("block.ae2.quartz_fixture", "Uppladdad kvartsfixtur");
        add("block.ae2.light_detector", "Ljusupptäckande fixtur");
        add("block.ae2.tiny_tnt", "Liten dynamit");
        add("block.ae2.paint", "Måla");

        // Building blocks
        add("block.ae2.quartz_glass", "Kvartsglas");
        add("block.ae2.quartz_vibrant_glass", "Livfullt kvartsglas");

        add("block.ae2.fluix_block", "Fluixblock");
        add("block.ae2.fluix_slab", "Fluix Slab");
        add("block.ae2.fluix_stairs", "Fluixtrappa");
        add("block.ae2.fluix_wall", "Fluix Wall");

        add("block.ae2.quartz_block", "Certuskvartsblock");
        add("block.ae2.quartz_slab", "Certus kvarts Slab");
        add("block.ae2.quartz_stairs", "Certuskvartstrappa");
        add("block.ae2.quartz_wall", "Certus kvarts vägg");

        add("block.ae2.cut_quartz_block", "Skär Certus kvarts block");
        add("block.ae2.cut_quartz_slab", "Klipp Certus Quartz Slab");
        add("block.ae2.cut_quartz_stairs", "Klipp Certus kvarts trappor");
        add("block.ae2.cut_quartz_wall", "Klipp Certus kvarts vägg");

        add("block.ae2.smooth_quartz_block", "Mjuk Certus kvarts block");
        add("block.ae2.smooth_quartz_slab", "Mjuk Certus kvarts Slab");
        add("block.ae2.smooth_quartz_stairs", "Mjuk Certus kvarts trappor");
        add("block.ae2.smooth_quartz_wall", "Mjuk Certus kvarts vägg");

        add("block.ae2.quartz_bricks", "Certus kvarts klossar");
        add("block.ae2.quartz_brick_slab", "Certus Quartz Brick Slab");
        add("block.ae2.quartz_brick_stairs", "Certus kvarts tegeltrappor");
        add("block.ae2.quartz_brick_wall", "Certus kvarts tegelvägg");

        add("block.ae2.chiseled_quartz_block", "Mejslat certuskvartsblock");
        add("block.ae2.chiseled_quartz_slab", "Utmejslade Certus kvarts Slab");
        add("block.ae2.chiseled_quartz_stairs", "Mejslad certuskvartstrappa");
        add("block.ae2.chiseled_quartz_wall", "Utmejslade Certus kvarts vägg");

        add("block.ae2.quartz_pillar", "Certuskvartspelare");
        add("block.ae2.quartz_pillar_slab", "Certus kvarts pelare Slab");
        add("block.ae2.quartz_pillar_stairs", "Certuskvartspelartrappa");
        add("block.ae2.quartz_pillar_wall", "Certus kvarts pelare vägg");

        add("block.ae2.sky_stone_block", "Himmelsten");
        add("block.ae2.sky_stone_slab", "Himmel Sten Slab");
        add("block.ae2.sky_stone_stairs", "Himmelstenstrappa");
        add("block.ae2.sky_stone_wall", "Himmel Stenvägg");

        add("block.ae2.smooth_sky_stone_block", "Himmelstensblock");
        add("block.ae2.smooth_sky_stone_slab", "Sky Stone Block Slab");
        add("block.ae2.smooth_sky_stone_stairs", "Himmelstensblocktrappa");
        add("block.ae2.smooth_sky_stone_wall", "Himmel Stenblock vägg");

        add("block.ae2.sky_stone_brick", "Himmelstenstegel");
        add("block.ae2.sky_stone_brick_slab", "Himmel Stentegel");
        add("block.ae2.sky_stone_brick_stairs", "Himmelstenstegeltrappa");
        add("block.ae2.sky_stone_brick_wall", "Himmel Stentegelvägg");

        add("block.ae2.sky_stone_small_brick", "Himmelsten med litet tegel");
        add("block.ae2.sky_stone_small_brick_slab", "Sky Stone Small Brick Slab");
        add("block.ae2.sky_stone_small_brick_stairs", "Himmelstenstrappa med litet tegel");
        add("block.ae2.sky_stone_small_brick_wall", "Himmel Sten Liten Tegelvägg");

        // Internal and development items
        add("item.ae2.missing_content", "Saknat innehåll");
        add("item.ae2.wrapped_generic_stack", "Omsluten Generisk Stack");

        add("item.ae2.debug_card", "Dev.DebugCard");
        add("item.ae2.debug_replicator_card", "Dev.Replicatorkort");
        add("item.ae2.debug_eraser", "Dev.Eraser");
        add("item.ae2.debug_meteorite_placer", "Dev.MeteoritePlacer");

        add("block.ae2.debug_cube_gen", "Dev.CubeGen");
        add("block.ae2.debug_energy_gen", "Dev.EnergiGen");
        add("block.ae2.debug_item_gen", "Dev.ItemGen");
        add("block.ae2.debug_phantom_node", "Dev.PhantomNode");

        // GUI: screen titles
        add("gui.ae2.MEChest", "ME-kista");
        add("gui.ae2.Drive", "ME-hårddisk");
        add("gui.ae2.Interface", "ME-gränssnitt");
        add("gui.ae2.Interfaces", "MIG gränssnitt");
        add("gui.ae2.CraftingInterface", "Mönsterleverantör för ME");
        add("gui.ae2.IOPort", "IO-port för ME");
        add("gui.ae2.Wireless", "Trådlös åtkomstpunkt");
        add("gui.ae2.QuantumLinkChamber", "Kvantumlänkskammare");

        add("gui.ae2.ImportBus", "ME-importbuss");
        add("gui.ae2.ExportBus", "ME-exportbuss");
        add("gui.ae2.IOBuses", "ME-import/exportbuss");
        add("gui.ae2.StorageBus", "Lagringsbuss");
        add("gui.ae2.FormationPlane", "Formation Plan");
        add("gui.ae2.LevelEmitter", "ME-nivåavgivare");
        add("gui.ae2.EnergyLevelEmitter", "MIG energinivåutgivare");

        add("gui.ae2.ImportBusFluids", "ME-importbuss för vätska");
        add("gui.ae2.ExportBusFluids", "ME-exportbuss för vätska");
        add("gui.ae2.StorageBusFluids", "Lagringsbuss för vätska");

        add("gui.ae2.Inscriber", "Pressmaskin");
        add("gui.ae2.MolecularAssembler", "Molekylmontör");
        add("gui.ae2.Condenser", "Materiakondensator");
        add("gui.ae2.VibrationChamber", "Vibrationskammare");
        add("gui.ae2.CellWorkbench", "Cellarbetsbänk");
        add("gui.ae2.SkyChest", "Himmelstenskista");
        add("gui.ae2.SpatialIOPort", "Spatial IO-Port");
        add("gui.ae2.SpatialAnchor", "Spatial Ankare");

        add("gui.ae2.Terminal", "Terminal");
        add("gui.ae2.CraftingTerminal", "Tillverkningsterminal");
        add("gui.ae2.PatternEncoding", "Mönster Kodning");
        add("gui.ae2.PatternAccessTerminal", "Mönster Access-Terminal");
        add("gui.ae2.PatternAccessTerminalShort", "Mönster A. Terminal");
        add("gui.ae2.WirelessTerminal", "Trådlös terminal");
        add("gui.ae2.WirelessTerminals", "Trådlösa terminaler");
        add("gui.ae2.PortableCell", "Portabel cell");
        add("gui.ae2.PortableCells", "Bärbara celler");
        add("gui.ae2.StorageCells", "ME-lagringsceller");

        add("gui.ae2.NetworkTool", "Nätverksverktyg");
        add("gui.ae2.UpgradeToolbelt", "Uppgradera verktygsbälte");
        add("gui.ae2.QuartzCuttingKnife", "Kvartskniv");
        add("gui.ae2.QuartzTools", "Kvarts verktyg");
        add("gui.ae2.Priority", "Prioritet");
        add("gui.ae2.PriorityInsertionHint", "Infogning: Högre prioritet först");
        add("gui.ae2.PriorityExtractionHint", "Extraktion: Lägre prioritet först");

        // GUI: buttons and words used in several screens
        add("gui.ae2.Next", "Nästa");
        add("gui.ae2.Start", "Starta");
        add("gui.ae2.Cancel", "Avbryt");
        add("gui.ae2.Suspend", "Avbryta");
        add("gui.ae2.Resume", "Fortsätt");
        add("gui.ae2.Set", "Ange");
        add("gui.ae2.Clean", "Rensa");
        add("gui.ae2.Config", "Konfiguration");
        add("gui.ae2.Yes", "Ja");
        add("gui.ae2.No", "Nej");
        add("gui.tooltips.ae2.On", "På");
        add("gui.tooltips.ae2.Off", "Av");

        add("gui.ae2.And", "och");
        add("gui.ae2.Or", "eller");
        add("gui.ae2.Of", "av");
        add("gui.ae2.With", "med");
        add("gui.ae2.Nothing", "Ingenting");
        add("gui.ae2.Empty", "Tom");
        add("gui.ae2.Blank", "Blankt");
        add("gui.ae2.Deprecated", "Föråldrade");
        add("gui.tooltips.ae2.NoSuchMessage", "Inget sådant meddelande");

        add("gui.ae2.Items", "Objekt");
        add("gui.ae2.Fluids", "Vätskor");
        add("gui.ae2.Types", "typer");
        add("gui.ae2.Stored", "Lagrad");
        add("gui.ae2.StoredItems", "Lagrade föremål");
        add("gui.ae2.StoredFluids", "Lagrad vätska");
        add("gui.ae2.Stores", "Lagrar");
        add("gui.tooltips.ae2.Amount", "Belopp: %d");

        add("gui.ae2.SelectAmount", "Välj mängd");
        add("gui.ae2.InvalidNumber", "Ange ett tal eller ett matematiskt uttryck t.ex. : 3*4");
        add("gui.ae2.NumberNonInteger", "Måste vara heltal");
        add("gui.ae2.NumberLessThanMinValue", "Ange ett tal större än eller lika med %s");
        add("gui.ae2.NumberGreaterThanMaxValue", "Ange ett tal mindre än eller lika med %s");

        add("gui.tooltips.ae2.LeftClick", "Vänsterklicka");
        add("gui.tooltips.ae2.RightClick", "Högerklicka");
        add("gui.tooltips.ae2.MiddleClick", "Middle-Click");
        add("gui.tooltips.ae2.MouseButton", "Mus %d");
        add("gui.tooltips.ae2.SetAction", "%s: Ställ in %s");
        add("gui.tooltips.ae2.StoreAction", "%s: Store %s");
        add("gui.tooltips.ae2.ModifyAmountAction", "%s: Ändra belopp");
        add("gui.ae2.PressShiftForFullList", "Tryck på [Shift] för full lista");

        add("gui.tooltips.ae2.OpenGuide", "Öppna guide");
        add("gui.tooltips.ae2.OpenGuideDetail", "Få hjälp av AE2-guiden");
        add("gui.tooltips.ae2.Clear", "Rensa");
        add("gui.tooltips.ae2.ClearSettings", "Rensa konfigurationer/inställningar");

        add("gui.tooltips.ae2.DurationFormatDays", "%sd");
        add("gui.tooltips.ae2.DurationFormatHours", "%st");
        add("gui.tooltips.ae2.DurationFormatMinutes", "%sm");
        add("gui.tooltips.ae2.DurationFormatSeconds", "%ss");
        add("gui.ae2.ETAFormat", "HH:mm:ss");

        add("gui.tooltips.ae2.SideAny", "någon sida");
        add("gui.tooltips.ae2.SideTop", "topp");
        add("gui.tooltips.ae2.SideBottom", "botten");
        add("gui.tooltips.ae2.SideFront", "främre");
        add("gui.tooltips.ae2.SideBack", "tillbaka");
        add("gui.tooltips.ae2.SideLeft", "vänster");
        add("gui.tooltips.ae2.SideRight", "höger");
        add("gui.tooltips.ae2.CanInsertFrom", "Kan infoga från %s");
        add("gui.tooltips.ae2.CanExtractFrom", "Kan extrahera från %s");

        add("gui.ae2.units.appliedenergistics", "AE");
        add("gui.ae2.units.fe", "FE");
        add("gui.tooltips.ae2.PowerUnits", "Strömenheter");

        add("gui.ae2.Fluix", "Fluix");
        add("gui.ae2.Lumen", "Lumen");
        add("gui.ae2.Black", "Svart");
        add("gui.ae2.Blue", "Blå");
        add("gui.ae2.Brown", "Brun");
        add("gui.ae2.Cyan", "Turkos");
        add("gui.ae2.Gray", "Grå");
        add("gui.ae2.Green", "Grön");
        add("gui.ae2.LightBlue", "Ljusblå");
        add("gui.ae2.LightGray", "Ljusgrå");
        add("gui.ae2.Lime", "Limegrön");
        add("gui.ae2.Magenta", "Ljuslila");
        add("gui.ae2.Orange", "Orange");
        add("gui.ae2.Pink", "Rosa");
        add("gui.ae2.Purple", "Lila");
        add("gui.ae2.Red", "Röd");
        add("gui.ae2.White", "Vit");
        add("gui.ae2.Yellow", "Gul");

        // GUI: settings buttons
        add("gui.tooltips.ae2.RedstoneMode", "Redstoneläge");
        add("gui.tooltips.ae2.AlwaysActive", "Alltid aktiv");
        add("gui.tooltips.ae2.ActiveWithoutSignal", "Aktiv utan signal");
        add("gui.tooltips.ae2.ActiveWithSignal", "Aktiv med signal");
        add("gui.tooltips.ae2.ActiveOnPulse", "Aktivera en gång per puls");

        add("gui.tooltips.ae2.LevelType", "Nivåtyp");
        add("gui.tooltips.ae2.LevelType_Item", "Föremål");
        add("gui.tooltips.ae2.LevelType_Energy", "Energi");
        add("gui.tooltips.ae2.EmitLevelsBelow", "Avge när nivåerna är under gränsen.");
        add("gui.tooltips.ae2.EmitLevelAbove", "Avge när nivåerna är ovan eller lika med gränsen.");

        add("gui.tooltips.ae2.EmitterMode", "Tillverkaravgivarläge");
        add("gui.tooltips.ae2.CraftViaRedstone", "Avge redstone för att tillverka föremål.");
        add("gui.tooltips.ae2.EmitWhenCrafting", "Avge redstone när föremål tillverkas.");

        add("gui.tooltips.ae2.Craft", "Tillverkningsbeteende");
        add("gui.tooltips.ae2.CraftOnly", "Använd inte lagrade föremål, tillverka endast föremål under export.");
        add("gui.tooltips.ae2.CraftEither", "Använd lagrade föremål eller tillverka föremål under export.");

        add("gui.tooltips.ae2.FuzzyMode", "Suddig jämförelse");
        add("gui.tooltips.ae2.FZIgnoreAll", "Matcha allting");
        add("gui.tooltips.ae2.FZPercent_25", "Fördela skada vid 25 %%");
        add("gui.tooltips.ae2.FZPercent_50", "Fördela skada vid 50 %%");
        add("gui.tooltips.ae2.FZPercent_75", "Fördela skada vid 75 %%");
        add("gui.tooltips.ae2.FZPercent_99", "Dela skadade föremål");

        add("gui.tooltips.ae2.IOMode", "In-/utmatningsläge");
        add("gui.tooltips.ae2.Read", "Extrahera bara");
        add("gui.tooltips.ae2.Write", "Infoga bara");
        add("gui.tooltips.ae2.ReadWrite", "Båda riktningar");

        add("gui.tooltips.ae2.FilterOnExtract", "Filtrerade åtgärder");
        add("gui.tooltips.ae2.FilterOnExtractEnabled", "Filtrera på insats och extrakt.");
        add("gui.tooltips.ae2.FilterOnExtractDisabled", "Filtrera endast vid insättning.");

        add("gui.tooltips.ae2.ReportInaccessibleItems", "Rapportera oåtkomliga föremål");
        add("gui.tooltips.ae2.ReportInaccessibleItemsYes", "Ja: Föremål som inte kan extraheras kommer vara synliga.");
        add("gui.tooltips.ae2.ReportInaccessibleItemsNo",
                "Nej: Endast föremål som kan extraheras kommer vara synliga.");
        add("gui.tooltips.ae2.ReportInaccessibleFluids", "Rapportera oåtkomliga vätskor");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsYes", "Ja: Vätskor som inte kan extraeras kommer vara synliga.");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsNo",
                "Nej: Endast vätskor som kan extraheras kommer att vara synliga.");

        add("gui.tooltips.ae2.PartitionStorage", "Partitionslagring");
        add("gui.tooltips.ae2.PartitionStorageHint", "Konfigurerar partitionen baserat på nuvarande lagrade föremål.");
        add("gui.ae2.CopyMode", "Kopieringsläge");
        add("gui.ae2.CopyModeDesc", "Kontrollerar om konfigurationspanelens innehållet rensas när du tar bort cellen.");

        add("gui.tooltips.ae2.BlockPlacement", "Blockplacering");
        add("gui.tooltips.ae2.BlockPlacementYes", "Blocken kommer att placeras som block.");
        add("gui.tooltips.ae2.BlockPlacementNo", "Blocken kommer att släppas som föremål.");

        add("gui.tooltips.ae2.SchedulingMode", "Schemaläge");
        add("gui.tooltips.ae2.SchedulingModeDefault",
                "Exportera det första föremålet tills nätverket är tomt, försök sedan med de nästkommande.");
        add("gui.tooltips.ae2.SchedulingModeRoundRobin", "Exportera med \"round robin\"-läget.");
        add("gui.tooltips.ae2.SchedulingModeRandom", "Exportera föremål i slumpartat läge.");

        add("gui.tooltips.ae2.InterfaceBlockingMode", "Blockeringsläge");
        add("gui.tooltips.ae2.Blocking", "Flytta inte tillverkningsföremål om utrustning innehåller föremål.");
        add("gui.tooltips.ae2.NonBlocking", "Ignorera innehållet i målutrustningen.");
        add("gui.tooltips.ae2.InterfaceCraftingMode", "Tillverkningsläge");
        add("gui.tooltips.ae2.InterfaceSetStockAmount", "Ange belopp till lager");

        add("gui.tooltips.ae2.LockCraftingMode", "Lås tillverkning");
        add("gui.tooltips.ae2.LockCraftingModeNone", "Aldrig");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneHigh", "Med rödstenssignal");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneLow", "Utan rödstenssignal");
        add("gui.tooltips.ae2.LockCraftingUntilRedstonePulse", "Tills rödstenspulsen tas emot");
        add("gui.tooltips.ae2.LockCraftingUntilResultReturned", "Tills det primära tillverkningsresultatet returneras");
        add("gui.ae2.CraftingLockIsLocked", "Tillverkningen är låst");
        add("gui.ae2.CraftingLockIsUnlocked", "Tillverkningen är upplåst");

        add("gui.tooltips.ae2.TransferDirection", "Överförningsriktning");
        add("gui.tooltips.ae2.TransferToStorageCell", "Överför data till lagringscell");
        add("gui.tooltips.ae2.TransferToNetwork", "Överför data till nätverk");

        add("gui.tooltips.ae2.OperationMode", "Operationsläge");
        add("gui.tooltips.ae2.MoveWhenEmpty", "Flytta till utmatning när den är tom.");
        add("gui.tooltips.ae2.MoveWhenWorkIsDone", "Flytta till utmatning när arbetet är färdigt.");
        add("gui.tooltips.ae2.MoveWhenFull", "Flytta till utmatning när den är full.");

        add("gui.tooltips.ae2.CondenserOutput", "ME-kondensator - Utmatning");
        add("gui.tooltips.ae2.Trash", "Förstör föremål");
        add("gui.tooltips.ae2.MatterBalls", "Kondenseras till materiabollar %s per föremål");
        add("gui.tooltips.ae2.Singularity", "Kondenseras till singulariteter %s per föremål");

        add("gui.tooltips.ae2.InscriberSideness", "Automatiskt åtkomstläge");
        add("gui.tooltips.ae2.InscriberSidenessSeparate",
                "Automatisering kan komma åt slots från specifika sidor. Top och botten slots kan extraheras från.");
        add("gui.tooltips.ae2.InscriberSidenessCombined",
                "Automatisering kan komma åt vilken plats som helst från vilken sida som helst. Inmatningsplatser kan inte extraheras från.");
        add("gui.tooltips.ae2.AutoExport", "Exportera automatiskt");
        add("gui.tooltips.ae2.AutoExportOn",
                "Producerade objekt kommer att exporteras automatiskt via alla extraktionssidor.");
        add("gui.tooltips.ae2.AutoExportOff", "Producerade objekt kommer inte att exporteras automatiskt.");
        add("gui.tooltips.ae2.InscriberBufferSize", "Input Slot Stack Storlek");
        add("gui.tooltips.ae2.InscriberBufferHigh", "Stapla till 64");
        add("gui.tooltips.ae2.InscriberBufferLow", "Stapla till 4");
        add("gui.tooltips.ae2.InscriberBufferVeryLow", "Stapla till 1");

        add("gui.tooltips.ae2.OverlayMode", "Overlay Mode");
        add("gui.tooltips.ae2.OverlayModeYes", "Visar det laddade området inom världen.");
        add("gui.tooltips.ae2.OverlayModeNo", "Laddat område är dolt.");

        add("gui.ae2.TransparentFacades", "Genomskinliga fasader");
        add("gui.ae2.TransparentFacadesHint",
                "Kontrollerar synligheten för fasader när nätverksverktyget är inuti din föremålsmeny.");

        // GUI: terminals
        add("gui.tooltips.ae2.SortBy", "Sortera efter");
        add("gui.tooltips.ae2.ItemName", "Föremålsnamn");
        add("gui.tooltips.ae2.NumberOfItems", "Antal föremål");
        add("gui.tooltips.ae2.Mod", "Mod");
        add("gui.tooltips.ae2.SortOrder", "Sorteringsordning");
        add("gui.tooltips.ae2.Ascending", "Stigande");
        add("gui.tooltips.ae2.Descending", "Fallande");

        add("gui.tooltips.ae2.View", "Visa");
        add("gui.tooltips.ae2.StoredItems", "Lagrade föremål");
        add("gui.tooltips.ae2.StoredCraftable", "Lagrade / Tillverkningsbara");
        add("gui.tooltips.ae2.Craftable", "Tillverkningsbara");
        add("gui.tooltips.ae2.TypeFilter", "Filtrera typer");
        add("gui.ae2.ConfigureVisibleTypes", "Konfigurera synliga typer");
        add("gui.ae2.ConfigureImportedTypes", "Konfigurera importerade typer");
        add("gui.ae2.TerminalViewCellsTooltip", "Visa celler");

        add("gui.tooltips.ae2.TerminalStyle", "Terminalstil");
        add("gui.tooltips.ae2.TerminalStyle_Small", "Liten centrerad terminal");
        add("gui.tooltips.ae2.TerminalStyle_Medium", "Mellanstor Centrerad Terminal");
        add("gui.tooltips.ae2.TerminalStyle_Tall", "Lång centrerad terminal");
        add("gui.tooltips.ae2.TerminalStyle_Full", "Terminal i full höjd");

        add("gui.ae2.TerminalSettingsTitle", "Terminalinställningar");
        add("gui.tooltips.ae2.TerminalSettings", "Terminalinställningar");
        add("gui.ae2.TerminalSettingsPinAutoCraftedItems", "Fäst automatiskt skapade objekt till första raden");
        add("gui.ae2.TerminalSettingsNotifyForFinishedJobs", "Meddela om färdiga jobb (kräver trådlös terminal)");
        add("gui.ae2.TerminalSettingsClearGridOnClose",
                "Rensa terminalnätet automatiskt vid stängning (om tillämpligt)");

        add("gui.ae2.SearchPlaceholder", "Sök...");
        add("gui.ae2.SearchTooltip", "Sök i namn");
        add("gui.ae2.SearchTooltipModId", "Använd @ för att söka efter mod (@ae2)");
        add("gui.ae2.SearchTooltipItemId", "Använd * för att söka med id (*cell)");
        add("gui.ae2.SearchTooltipTag", "Använd # för att söka efter taggar (#ingot)");
        add("gui.ae2.SearchTooltipToolTips", "Använd $ för att söka i verktygstips ($looting)");

        add("gui.ae2.SearchSettingsTitle", "Läge för sökfältet");
        add("gui.tooltips.ae2.SearchSettingsTooltip", "Visa sökinställningar");
        add("gui.ae2.SearchSettingsUseInternalSearch", "Använd AE");
        add("gui.ae2.SearchSettingsUseExternalSearch", "Använd %s");
        add("gui.ae2.SearchSettingsAutoFocus", "Auto-Focus på öppen");
        add("gui.ae2.SearchSettingsRememberSearch", "Kom ihåg senaste sökning");
        add("gui.ae2.SearchSettingsClearExternal", "Rensa %s sökning på öppen");
        add("gui.ae2.SearchSettingsSyncWithExternal", "Synkronisera med %s sökning");
        add("gui.ae2.SearchSettingsReplaceWithExternal", "Ersätt med %s sökning");

        add("gui.tooltips.ae2.FilterMode", "Sökfiltersläge");
        add("gui.tooltips.ae2.FilterModeClear", "Rensa vid varje öppning.");
        add("gui.tooltips.ae2.FilterModeKeep", "Återställ föregående sökfilter.");
        add("gui.tooltips.ae2.InventoryTweaks", "Utrustningsjusteringar");
        add("gui.tooltips.ae2.TrashController", "Radera genom att Shift- / mellanslagsklicka.");

        add("gui.tooltips.ae2.StoredAmount", "Lagrad: %s");
        add("gui.tooltips.ae2.RequestableAmount", "Begärbar: %s");
        add("gui.tooltips.ae2.Serial", "Serie: %d");
        add("gui.ae2.ShowingOf", "Visar %d av %d");

        add("gui.tooltips.ae2.Stash", "Lagra föremål");
        add("gui.tooltips.ae2.StashDesc", "Returnera föremål i tillverkningsrutan till nätverkslagringen.");
        add("gui.tooltips.ae2.StashToPlayer", "Ta objekt");
        add("gui.tooltips.ae2.StashToPlayerDesc",
                "Returnera objekt på tillverkningsrutorna till spelarens inventarie.");

        add("gui.tooltips.ae2.InterfaceTerminalDisplayMode", "Visa läge");
        add("gui.tooltips.ae2.ShowAllProviders", "Visa alla mönsterleverantörer");
        add("gui.tooltips.ae2.ShowVisibleProviders", "Visa synliga mönsterleverantörer");
        add("gui.tooltips.ae2.ShowNonFullProviders", "Visa synliga Mönsterleverantörer med tomma platser");
        add("gui.ae2.PatternAccessTerminalHint", "Visa eller Dölj på Mönsteråtkomstterminalen.");
        add("gui.ae2.AttachedTo", "Bifogad till: %s");
        add("gui.ae2.Unattached", "Oansluten");
        add("gui.ae2.AdjacentToDifferentMachines", "I anslutning till olika maskiner");

        // GUI: autocrafting
        add("gui.ae2.AutoCrafting", "Auto-tillverkning");
        add("gui.ae2.CraftingPlan", "Tillverkningsplan - %s");
        add("gui.ae2.PartialPlan", "Delplan (Missing Ingredients)");
        add("gui.ae2.CraftingStatus", "Tillverkningsstatus");
        add("gui.ae2.CraftingCPUs", "Tillverkning av processorer");
        add("gui.ae2.CPUs", "Processor");
        add("gui.ae2.SelectedCraftingCPU", "Tillverkningsprocessor: %s");
        add("gui.ae2.NoCraftingCPUs", "Inga tillgängliga tillverkningsprocessorer");
        add("gui.ae2.NoCraftingJobs", "Inga aktiva tillverkningsjobb");
        add("gui.ae2.Automatic", "Automatisk");

        add("gui.ae2.CalculatingWait", "Beräknar, var god vänta...");
        add("gui.ae2.BytesUsed", "%s Byte används");
        add("gui.ae2.ConfirmCraftCpuStatus", "Lagring: %s : Medprocessorer: %s");
        add("gui.ae2.ConfirmCraftNoCpu", "Lagring: N/A : Medprocessorer: N/A");

        add("gui.ae2.FromStorage", "Tillgänglig: %s");
        add("gui.ae2.Missing", "Saknas: %s");
        add("gui.ae2.ToCraft", "Att tillverka: %s");
        add("gui.ae2.Crafting", "Tillverkning: %s");
        add("gui.ae2.Scheduled", "Schemalagd: %s");

        add("gui.tooltips.ae2.CpuSelectionMode", "CPU Auto-val läge");
        add("gui.tooltips.ae2.CpuSelectionModeAny", "För förfrågningar från spelare eller automatisering");
        add("gui.tooltips.ae2.CpuSelectionModePlayersOnly", "Endast för förfrågningar från spelare");
        add("gui.tooltips.ae2.CpuSelectionModeAutomationOnly", "Endast för förfrågningar via automatisering");

        add("gui.tooltips.ae2.CpuStatusStorage", "%s Lagring");
        add("gui.tooltips.ae2.CpuStatusCoProcessor", "%s medbehandlare");
        add("gui.tooltips.ae2.CpuStatusCoProcessors", "%s Samprocessorer");
        add("gui.tooltips.ae2.CpuStatusCrafting", "Tillverkning %s");
        add("gui.tooltips.ae2.CpuStatusCraftedIn", "Tillverkade %s i %s");

        add("gui.ae2.CraftErrorIncompletePlan", "En ofullständig plan kan inte lämnas in.");
        add("gui.ae2.CraftErrorMissingIngredient", "Vissa ingredienser kunde inte extraheras från nätverket.");
        add("gui.ae2.CraftErrorCpuBusy", "Den valda CPU arbetar redan på ett annat jobb.");
        add("gui.ae2.CraftErrorCpuOffline", "Den valda processorn är offline.");
        add("gui.ae2.CraftErrorCpuTooSmall", "Den valda processorn har inte tillräckligt med lagringsutrymme.");
        add("gui.ae2.CraftErrorNoCpuFound", "Det finns inga tillverkningsprocessorer på nätverket.");
        add("gui.ae2.CraftErrorNoSuitableCpu", "Ingen av de tillverkningsprocessorer som är lämpliga för detta jobb.");
        add("gui.ae2.CraftErrorNoSuitableCpuBusy", "%d upptagen");
        add("gui.ae2.CraftErrorNoSuitableCpuOffline", "%d offline");
        add("gui.ae2.CraftErrorNoSuitableCpuTooSmall", "%d är för liten");
        add("gui.ae2.CraftErrorNoSuitableCpuExcluded", "%d exkluderad");
        add("gui.ae2.CraftErrorReplan", "Omplanera");
        add("gui.ae2.CraftErrorRetry", "Försök igen");

        add("gui.ae2.ToastCraftingJobFinishedTitle", "Auto-tillverkning slutförd");
        add("gui.ae2.ToastCraftingJobFinishedText", "%d %s");

        add("gui.tooltips.ae2.CpuStatusSuspended", "Avstängd");

        // GUI: patterns
        add("gui.ae2.Patterns", "Mönster");
        add("gui.ae2.CraftingPattern", "Tillverkning av mönster");
        add("gui.ae2.ProcessingPattern", "Bearbetar mönster");
        add("gui.ae2.SmithingTablePattern", "Mönster för sillbord");
        add("gui.ae2.StonecuttingPattern", "Stonecutting mönster");
        add("gui.ae2.Encoded", "Kodad");
        add("gui.ae2.InvalidPattern", "Ogiltigt mönster");

        add("gui.ae2.Crafts", "Tillverkar");
        add("gui.ae2.Produces", "Skapar");
        add("gui.ae2.PatternTooltipSubstitutions", "Ersätter alternativa objekt");
        add("gui.ae2.PatternTooltipFluidSubstitutions", "Använder vätskor direkt");

        add("gui.tooltips.ae2.Encode", "Kodningsmönster");
        add("gui.tooltips.ae2.EncodeDescription",
                "Skriv det angivna mönstret till det nuvarande kodade mönstret eller till tillgängliga blanka mönster.");
        add("gui.tooltips.ae2.CycleProcessingOutput", "Cykel utgångar");
        add("gui.tooltips.ae2.CycleProcessingOutputTooltip", "Ändra den primära produktionen av detta mönster");

        add("gui.ae2.PatternEncoding.primary_processing_result_tooltip", "Primär bearbetningsresultat");
        add("gui.ae2.PatternEncoding.primary_processing_result_hint",
                "Kan begäras via det automatiska tillverkningssystemet.");
        add("gui.ae2.PatternEncoding.secondary_processing_result_tooltip", "Sekundär behandling resultat");
        add("gui.ae2.PatternEncoding.secondary_processing_result_hint",
                "Kan inte direkt begäras via det automatiska tillverkningssystemet, men kommer att användas innan lagrade artiklar i flera steg recept.");

        add("gui.tooltips.ae2.SubstitutionsOn", "Ersättningar aktiverades");
        add("gui.tooltips.ae2.SubstitutionsDescEnabled", "Klicka för att förhindra alternativa föremål i receptet.");
        add("gui.tooltips.ae2.SubstitutionsOff", "Ersättningar inaktiverades");
        add("gui.tooltips.ae2.SubstitutionsDescDisabled", "Klicka för att tillåta alternativa föremål i receptet.");
        add("gui.tooltips.ae2.FluidSubstitutions", "Flytande ersättningar");
        add("gui.tooltips.ae2.FluidSubstitutionsDescEnabled",
                "Försök att använda vätskor istället för objekt.\nErsättningsbara ingredienser är markerade i grönt.");
        add("gui.tooltips.ae2.FluidSubstitutionsDescDisabled", "Använd inte vätskor.");

        add("gui.ae2.ReturnInventory", "Retur Förråd");

        // GUI: storage cells and upgrades
        add("gui.ae2.MENetworkStorage", "MIG-nätverkslagring");
        add("gui.ae2.ExternalStorage", "Extern lagring (%s)");
        add("gui.ae2.CantStoreItems", "Kan inte lagra innehåll!");
        add("gui.ae2.CantFitInsideStorageCell", "Det här objektet passar inte i andra lagringsceller");
        add("gui.ae2.IncompatibleWithCell", "Inkompatibel med cell");

        add("gui.ae2.Partitioned", "Partitionerad");
        add("gui.ae2.Included", "Inkluderad");
        add("gui.ae2.Excluded", "Exkluderad");
        add("gui.ae2.Precise", "Exakt");
        add("gui.ae2.Fuzzy", "Suddig");

        add("gui.ae2.Unformatted", "Oformaterad");
        add("gui.ae2.SerialNumber", "Serienummer: %s");
        add("gui.ae2.StoredSize", "Lagrad storlek: %dx%dx%d");
        add("gui.ae2.SpatialCapacity", "Kapacitet: %dx%dx%d");

        add("gui.ae2.StorageCellTooltipUpgrades", "Uppgradering:");
        add("gui.ae2.CompatibleUpgrades", "Kompatibla uppgraderingar:");
        add("gui.ae2.CompatibleUpgrade", "%s (%s)");
        add("gui.tooltips.ae2.SupportedBy", "Stöds av:");

        // GUI: network, energy, wireless and spatial IO
        add("gui.ae2.NetworkDetails", "Nätverksdetaljer");
        add("gui.ae2.ChannelEnergyDrain", "Kanal Passiv Drain: %s");
        add("gui.ae2.EnergyDrain", "Passiv dränering: %s");
        add("gui.ae2.EnergyGenerationCapacity", "Generationskapacitet: %s");
        add("gui.ae2.PowerInputRate", "Energigenerering: %s");
        add("gui.ae2.PowerUsageRate", "Energianvändning: %s");
        add("gui.ae2.StoredEnergy", "Lagrad energi");
        add("gui.ae2.Installed", "Installerad: %s");
        add("gui.ae2.NoChannel", "Saknad kanal");
        add("gui.ae2.OutOfPower", "Slut på kraft");

        add("gui.ae2.Linked", "Länkad");
        add("gui.ae2.Unlinked", "Olänkad");
        add("gui.ae2.WirelessRange", "Intervall: %s m");
        add("gui.tooltips.ae2.LinkWirelessTerminal", "Länk trådlösa terminaler här");
        add("gui.tooltips.ae2.PlaceWirelessBooster", "Öka räckvidden med trådlösa boosters");
        add("gui.ae2.InvalidSingularity", "Ogiltig singularitet");

        add("gui.ae2.StoredPower", "Lagrad ström: %s");
        add("gui.ae2.MaxPower", "Maximal ström: %s");
        add("gui.ae2.RequiredPower", "Nödvändig ström: %s");
        add("gui.ae2.Efficiency", "Effektivitet: %s%%");
        add("gui.ae2.SCSSize", "SCS-storlek: %sx%sx%s");
        add("gui.ae2.SCSInvalid", "SCS-storlek: Ogiltig");

        add("gui.ae2.SpatialAnchorStatistics", "Nätverksstatistik");
        add("gui.ae2.SpatialAnchorUsedPower", "Energianvändning: %s");
        add("gui.ae2.SpatialAnchorLoadedChunks", "Laddade datablock: %s");
        add("gui.ae2.SpatialAnchorAll", "Spanning: %d bitar i %d världar");
        add("gui.ae2.SpatialAnchorAllLoaded", "Laddar: %d bitar i %d världar");

        // Item tooltips and recipe hints
        add("gui.ae2.MysteriousQuote", "\"Genom andra blir vi oss själva.\"");
        add("gui.ae2.NotSoMysteriousQuote", "\"Än så länge, oavsett hur nära.\"");
        add("gui.tooltips.ae2.DoesntDespawn", "Detta föremål kommer inte försvinna.");

        add("gui.ae2.CanBeEnchanted", "Kan förtrollas");
        add("gui.ae2.IncreasedEnergyUseFromEnchants", "Förtrollningar ökar energianvändningen");
        add("gui.ae2.IntrinsicEnchant", "Alltid har minst %s");
        add("gui.ae2.TankBucketCapacity", "Kan lagra upp till %d hinkar");
        add("gui.ae2.TankAmount", "Belopp: %d");
        add("gui.ae2.TankCapacity", "Kapacitet: %d");

        add("gui.ae2.Facade", "Fasad (%s)");
        add("gui.ae2.FacadeCrafting", "Fasadtillverkning");
        add("gui.ae2.PutAFluixBlock", "Sätt ett Fluix-block här");
        add("gui.ae2.PutAQuartzTool", "Sätt ett kvarts vapen eller verktyg här");

        add("gui.ae2.P2PAttunementEnergy", "Bärbar energilagring (dvs. batterier)");
        add("gui.ae2.P2PAttunementFluid", "Bärbar vätskeförvaring (dvs tankar, skopor)");
        add("gui.ae2.OCTunnel", "OpenComputers");
        add("gui.ae2.PressureTunnel", "Tryck");

        add("gui.ae2.InWorldCrafting", "Tillverka i världen med AE2");
        add("gui.ae2.CertusQuartzObtain",
                "Certus Quartz odlas av de olika Budding Certus kvarts block, som kan hittas i meteorer, eller tillverkas av vanliga Certus kvarts block.");
        add("gui.ae2.inWorldCraftingPresses",
                "Tillverkningspressar erhålls genom att bryta en mystisk kub. Mystiska kuber är i centrum av meteoriter som finns i hela världen. De kan placeras med hjälp av en meteoritkompass.");
        add("gui.ae2.inWorldSingularity",
                "Släpp 1 singularitet samt 1 enderdamm på marken och orsaka sedan en explosion i närheten av föremålen.");
        add("gui.ae2.TransformTypeExplode", "Explodera");
        add("gui.ae2.TransformTypeThrowInFluid", "Kasta i %s");

        add("gui.ae2.OfSecondOutput", "%1$d %% chans för sekundär utmatning.");
        add("gui.ae2.NoSecondOutput", "Ingen sekundär utmatning");
        add("gui.ae2.MultipleOutputs", "%1$d %% sekundär, %2$d %% tertiär utmatning.");

        // Chat and action bar messages
        add("chat.ae2.LoadedSettings", "Läste in enhetskonfiguration från minneskortet.");
        add("chat.ae2.SavedSettings", "Kopierade nuvarande enhetskonfiguration till minneskortet.");
        add("chat.ae2.ResetSettings", "Ny enhetskonfiguration skapades och kopierades till minneskortet.");
        add("chat.ae2.SettingCleared", "Minneskortet rensades.");
        add("chat.ae2.InvalidMachine", "Kunde inte ladda konfiguration från en inkompatibel enhet.");
        add("chat.ae2.InvalidMachinePartiallyRestored", "Delvis laddad konfiguration: %s.");
        add("chat.ae2.MissingUpgrades", "Inte tillräckligt med %s för att återställa uppgraderingar (saknar %s).");
        add("chat.ae2.MissingBlankPatterns",
                "Inte tillräckligt med tomt mönster för att återställa mönster (saknar %s).");
        add("gui.ae2.RestoredGenericSettingConfigInv", "konfigurationsinventering");
        add("gui.ae2.RestoredGenericSettingPriority", "prioritet");
        add("gui.ae2.RestoredGenericSettingSettings", "inställningar");
        add("gui.ae2.RestoredGenericSettingUpgrades", "uppgraderingar");

        add("exported_setting.ae2.exported_config_inv", "Filtrera");
        add("exported_setting.ae2.exported_custom_name", "Anpassat namn");
        add("exported_setting.ae2.exported_level_emitter_value", "Nivå Emitter-värde");
        add("exported_setting.ae2.exported_p2p_frequency", "P2P-frekvens");
        add("exported_setting.ae2.exported_p2p_type", "P2P Type");
        add("exported_setting.ae2.exported_patterns", "Mönster");
        add("exported_setting.ae2.exported_priority", "Prioritet");
        add("exported_setting.ae2.exported_push_direction", "Push-riktning");
        add("exported_setting.ae2.exported_settings", "Inställningar");
        add("exported_setting.ae2.exported_upgrades", "Uppgraderingar");

        add("chat.ae2.MaxUpgradesInstalled", "Uppgraderingskapaciteten för denna maskin har uppnåtts.");
        add("chat.ae2.MaxUpgradesOfTypeInstalled", "Inga ytterligare uppgraderingskort av denna typ kan installeras.");
        add("chat.ae2.UnsupportedUpgrade", "Denna uppgradering stöds inte av denna maskin.");
        add("chat.ae2.OnlyEmptyCellsCanBeDisassembled", "Endast tomma lagringsceller kan demonteras.");
        add("chat.ae2.ChestCannotReadStorageCell", "ME-kista kan inte läsa lagringscell.");
        add("chat.ae2.CraftingCpuBusy", "Denna crafting CPU är upptagen!");
        add("chat.ae2.AmmoDepleted", "Slut på ammunition.");
        add("chat.ae2.isNowLocked", "Skärmen är nu låst.");
        add("chat.ae2.isNowUnlocked", "Skärmen är nu upplåst.");
        add("chat.ae2.FacadePropertySelected", "Cyklar nu genom egendom '%s'.");
        add("chat.ae2.FacadePropertyWrapped",
                "Omsluten till det första värdet av '%s'. Du kan ändra egenskaper genom att slå på fasaden.");

        add("chat.ae2.DeviceNotLinked", "Enheten är inte länkad.");
        add("chat.ae2.LinkedNetworkNotFound", "Det gick inte att hitta ett länkat nätverk");
        add("chat.ae2.OutOfRange", "Trådlös anslutning är utom räckhåll.");
        add("chat.ae2.DeviceNotPowered", "Enheten har för lite ström.");
        add("chat.ae2.MachineNotPowered", "Maskinen har ingen energi.");
        add("chat.ae2.CommunicationError", "Fel uppstod under kommunikation med nätverket.");
        add("chat.ae2.UnknownHotkey", "Okänd snabbtangent: ");
        add("ae2.permission_denied", "Du saknar behörighet för att komma åt detta.");

        add("chat.ae2.NoSpatialIOLevel", "Den spatiala I/O-nivån saknas: %s");
        add("chat.ae2.NoSpatialIOPlots", "Det finns inga spatiala I/O-tomter.");
        add("chat.ae2.NotInSpatialStorageLevel", "Måste vara inom den spatiala lagringsdimensionen.");
        add("chat.ae2.NotStorageCell", "Lagringscellens objekt implementerar inte lagringscellens gränssnitt!");
        add("chat.ae2.Plot", "Rita");
        add("chat.ae2.PlotID", "Tomt ID");
        add("chat.ae2.PlotNotFound", "Tomten hittades inte: %s");
        add("chat.ae2.PlotNotFoundForCurrentPosition", "Det gick inte att hitta en tomt för den aktuella positionen.");
        add("chat.ae2.ClickToShowDetails", "Klicka för att visa detaljer");
        add("chat.ae2.ClickToTeleport", "Klicka för att teleportera till tomt");
        add("chat.ae2.Origin", "Ursprung");
        add("chat.ae2.Size", "Storlek");
        add("chat.ae2.Owner", "Ägare");
        add("chat.ae2.PlayerConnected", "%s [Connected]");
        add("chat.ae2.PlayerDisconnected", "%s [Disconnected]");
        add("chat.ae2.MinecraftProfile", "Minecraft profil (%s)");
        add("chat.ae2.UnknownAE2Player", "Okänd AE2-spelare (%s)");
        add("chat.ae2.Unknown", "Okänd");
        add("chat.ae2.RegionFile", "Region fil");
        add("chat.ae2.LastTransition", "Senaste övergången:");
        add("chat.ae2.LastTransitionUnknown", "Senaste övergången okänd");
        add("chat.ae2.NoLastTransition", "Denna tomt har inte en senast känd övergång.");
        add("chat.ae2.Source", "Källa");
        add("chat.ae2.SourceLink", "%s - %s till %s");
        add("chat.ae2.When", "När");

        add("chat.ae2.ChannelModeCurrent", "Nuvarande kanalläge: %s");
        add("chat.ae2.ChannelModeSet", "Kanalläge satt till %s. Uppdaterad %s rutnät.");
        add("chat.ae2.CompassTestSection", "Avsnitt [y=%d-%d] %d: %b");
        add("chat.ae2.TestWorldNotInCreativeMode", "Kommandot kan endast användas i kreativt läge.");
        add("chat.ae2.TestWorldNotInSuperflat", "En testvärld kan bara sättas upp i en superplatt värld!");
        add("chat.ae2.TestWorldSetupComplete", "Testvärldskonfigurationen slutförd i %s");
        add("chat.ae2.TestWorldSetupFailed", "Konfigurering av testvärlden misslyckades: %s");
        add("chat.ae2.SpecialThanks", "Särskilt tack till %s");

        // Commands
        add("commands.ae2.usage",
                "Kommandon som Applied Energistics 2 tillhandahåller - använd \"/ae2 list\" för en lista och \"/ae2 help _____\" för hjälp med ett kommando.");
        add("commands.ae2.permissions", "Du har inte tillräckliga behörigheter för att köra detta kommando.");
        add("commands.ae2.ChunkLoggerOn", "Loggning av datablock har aktiverats");
        add("commands.ae2.ChunkLoggerOff", "Loggning av datablock har inaktiverats");

        // Jade (block information)
        add("waila.ae2.DeviceOnline", "Enheten är uppkopplad");
        add("waila.ae2.DeviceOffline", "Enheten är frånkopplad");
        add("waila.ae2.DeviceMissingChannel", "Enheten saknar kanal");
        add("waila.ae2.NetworkBooting", "Nätverkets uppstart");
        add("waila.ae2.Channels", "%1$d kanaler");
        add("waila.ae2.ChannelsOf", "%1$d av %2$d kanaler");
        add("waila.ae2.ErrorControllerConflict", "Fel: Styrenhetskonflikt");
        add("waila.ae2.ErrorNestedP2PTunnel", "Fel: kapslad P2P-tunnel");
        add("waila.ae2.ErrorTooManyChannels", "Fel: För många kanaler");

        add("waila.ae2.P2PUnlinked", "Olänkad");
        add("waila.ae2.P2PInputOneOutput", "Länkad (inmatningssida)");
        add("waila.ae2.P2PInputManyOutputs", "Länkad (inmatningssida) - %d utmatningar");
        add("waila.ae2.P2POutput", "Länkad (utmatningssida)");
        add("waila.ae2.P2PFrequency", "Frekvens: %s");
        add("waila.ae2.P2PMECarriedChannels", "Bär kanaler: %d");

        add("waila.ae2.CraftingLockedByRedstoneSignal", "Låst av rödstenssignal");
        add("waila.ae2.CraftingLockedByLackOfRedstoneSignal", "Låst av brist på rödstenssignal");
        add("waila.ae2.CraftingLockedUntilPulse", "Väntar på rödstenspuls för att låsa upp");
        add("waila.ae2.CraftingLockedUntilResult", "Väntar på %s (%d) för att låsa upp");

        add("waila.ae2.Charged", "%d%% laddad");
        add("waila.ae2.Stored", "Lagrad: %s / %s");
        add("waila.ae2.Contains", "Innehåller");
        add("waila.ae2.Crafting", "Tillverkning");
        add("waila.ae2.Showing", "Visas");
        add("waila.ae2.Locked", "Låst");
        add("waila.ae2.Unlocked", "Upplåst");
        add("waila.ae2.Suppressed", "Undertryckt");
        add("waila.ae2.EnchantedWith", "Förtrollad med:");

        add("config.jade.plugin_ae2.charger", "AE2 Laddare");
        add("config.jade.plugin_ae2.crafting_monitor", "Tillverkningsövervakare AE2");
        add("config.jade.plugin_ae2.debug", "AE2 Debug Info");
        add("config.jade.plugin_ae2.grid_node_state", "AE2 Nätverksstat");
        add("config.jade.plugin_ae2.part_icon", "AE2 del Ikon");
        add("config.jade.plugin_ae2.part_mod_name", "AE2 Mod Name");
        add("config.jade.plugin_ae2.part_name", "AE2 efternamn");
        add("config.jade.plugin_ae2.part_tooltip", "AE2 del verktygstips");
        add("config.jade.plugin_ae2.pattern_provider", "Mönsterleverantör för AE2");
        add("config.jade.plugin_ae2.power_storage", "AE2 Power State");

        // The One Probe (block information)
        add("theoneprobe.ae2.device_online", "Enheten är uppkopplad");
        add("theoneprobe.ae2.device_offline", "Enheten är frånkopplad");
        add("theoneprobe.ae2.device_missing_channel", "Enheten saknar kanal");
        add("theoneprobe.ae2.channels", "%1$d kanaler");
        add("theoneprobe.ae2.channels_of", "%1$d av %2$d kanaler");
        add("theoneprobe.ae2.nested_p2p_tunnel", "Fel: kapslad P2P-tunnel");

        add("theoneprobe.ae2.p2p_unlinked", "Olänkad");
        add("theoneprobe.ae2.p2p_input_one_output", "Länkad (inmatningssida)");
        add("theoneprobe.ae2.p2p_input_many_outputs", "Länkad (inmatningssida) - %d utmatningar");
        add("theoneprobe.ae2.p2p_output", "Länkad (utmatningssida)");
        add("theoneprobe.ae2.p2p_frequency", "Frekvens: %1$s");

        add("theoneprobe.ae2.stored_energy", "%1$d / %2$d");
        add("theoneprobe.ae2.contains", "Innehåller");
        add("theoneprobe.ae2.crafting", "Tillverkar: %1$s");
        add("theoneprobe.ae2.showing", "Visas");
        add("theoneprobe.ae2.locked", "Låst");
        add("theoneprobe.ae2.unlocked", "Upplåst");

        // JEI, REI and EMI (recipe viewers)
        add("ae2.emi_integration.category_charger", "Uppladdare");
        add("ae2.emi_integration.category_condenser", "Kondensare");
        add("ae2.emi_integration.category_entropy_manipulator", "Entropimanipulerare");
        add("ae2.emi_integration.category_inscriber", "Pressmaskin");

        add("ae2.rei_jei_integration.transform_category", "Omvandling i världen");
        add("ae2.rei_jei_integration.submerge_in", "Doppa om");
        add("ae2.rei_jei_integration.explosion", "Explosion");
        add("ae2.rei_jei_integration.consumed", "Konsumeras");
        add("ae2.rei_jei_integration.flowing_fluid_name", "%s (flöde)");
        add("ae2.rei_jei_integration.right_click", "Högerklicka");
        add("ae2.rei_jei_integration.shift_right_click", "Skift+Högerklicka");

        add("ae2.rei_jei_integration.charger_required_power", "%d varv eller %d AE");
        add("ae2.rei_jei_integration.crank_description", "Fäst veven på en laddare för att driva den manuellt.");
        add("ae2.rei_jei_integration.entropy_manipulator_heat", "Heat (%d AE)");
        add("ae2.rei_jei_integration.entropy_manipulator_cool", "Cool (%d AE)");

        add("ae2.rei_jei_integration.p2p_tunnel_attunement", "P2P-tunnel Attunement");
        add("ae2.rei_jei_integration.p2p_api_attunement", "Attune med valfri:");
        add("ae2.rei_jei_integration.p2p_tag_attunement", "Attunera med alla visade objekt");

        add("ae2.rei_jei_integration.certus_quartz_growth", "Certus kvarts tillväxt");
        add("ae2.rei_jei_integration.quartz_buds_grow_on_budding_quartz", "Kvarts knoppar växer på spirande kvarts.");
        add("ae2.rei_jei_integration.buds_drop_dust_when_not_fully_grown",
                "En kvarts knopp släpper damm när den inte är fullvuxen.");
        add("ae2.rei_jei_integration.fully_grown_buds_drop_crystals", "En fullvuxen kvarts knopp droppar kristaller.");
        add("ae2.rei_jei_integration.fortune_applies", "Fortune förtrollning gäller");
        add("ae2.rei_jei_integration.imperfect_budding_quartz_decays",
                "Ofullkomligt spirande kvarts har en chans att förfalla när knopparna växer.");
        add("ae2.rei_jei_integration.decay_chance", "%d%% chans");
        add("ae2.rei_jei_integration.budding_quartz_decays_when_broken", "Bundna kvarts sönderfaller när den brutits.");
        add("ae2.rei_jei_integration.silk_touch_prevents_decay_for_imperfect",
                "Silk touch förhindrar sönderfall för ofullkomligt spirande kvarts.");
        add("ae2.rei_jei_integration.spatial_io_never_causes_any_decay", "Spatial I/O orsakar aldrig något förfall.");
        add("ae2.rei_jei_integration.budding_quartz_creation_and_worldgen",
                "Budding kvarts kan hittas i meteoriter, eller regenereras med laddade kvarts i vatten.");
        add("ae2.rei_jei_integration.flawless_budding_quartz_description",
                "Flawless spirande kvarts förfaller aldrig när man odlar knoppar. Det kan bara hittas i meteoriter.");
        add("ae2.rei_jei_integration.crystal_growth_accelerators_effect",
                "Drivs kristall tillväxt acceleratorer påskynda tillväxten av angränsande knoppande kvarts.");

        add("ae2.rei_jei_integration.encode_pattern", "Koda mönster");
        add("ae2.rei_jei_integration.move_items", "Flytta objekt");
        add("ae2.rei_jei_integration.has_encoded_ingredients", "Markerade element är redan tillverkade");
        add("ae2.rei_jei_integration.missing_items", "Saknade objekt kommer att hoppas över");
        add("ae2.rei_jei_integration.will_craft", "Kommer tillverka otillgängliga objekt");
        add("ae2.rei_jei_integration.ctrl_click_to_craft", "CTRL + klicka för att tillverka otillgängliga artiklar");
        add("ae2.rei_jei_integration.requires_processing_mode", "Kräver bearbetningsläge");
        add("ae2.rei_jei_integration.recipe_too_large", "Recept större än 3x3");
        add("ae2.rei_jei_integration.incompatible_recipe", "Inkompatibelt recept");
        add("ae2.rei_jei_integration.missing_id", "Kan inte identifiera recept");
        add("ae2.rei_jei_integration.no_items", "Hittade inga kompatibla objekt");
        add("ae2.rei_jei_integration.no_output", "Recept har ingen utdata");

        // Advancements
        add("achievement.ae2.Root", "Tillämpad Energistik");
        add("achievement.ae2.Root.desc",
                "När en kista helt enkelt inte är nog. Skaffa Koppar för att starta ditt AE2-äventyr.");
        add("achievement.ae2.Compass", "Meteoritjägare");
        add("achievement.ae2.Compass.desc", "Tillverka en Meteoritkompass");
        add("achievement.ae2.Presses", "Okänd teknologi");
        add("achievement.ae2.Presses.desc", "Hitta en processorpress");
        add("achievement.ae2.Charger", "Det är Laddnings Tid!");
        add("achievement.ae2.Charger.desc", "Tillverka en Laddare");
        add("achievement.ae2.ChargedQuartz", "Chockerande");
        add("achievement.ae2.ChargedQuartz.desc", "Ladda Kvarts med en Laddare");
        add("achievement.ae2.Fluix", "Onaturligt");
        add("achievement.ae2.Fluix.desc", "Skapa Fluix kristaller");
        add("achievement.ae2.CrystalGrowthAccelerator", "Accelerering är en underdrift");
        add("achievement.ae2.CrystalGrowthAccelerator.desc", "Tillverka en kristallutvidgningsaccelerator");

        add("achievement.ae2.GlassCable", "Fluixenergianslutning");
        add("achievement.ae2.GlassCable.desc", "Tillverka en ME-glaskabel");
        add("achievement.ae2.Facade", "Nätverksestetik");
        add("achievement.ae2.Facade.desc", "Tillverka en kabelfasad");
        add("achievement.ae2.Controller", "Nätverksväxel");
        add("achievement.ae2.Controller.desc", "Tillverka en Styrenhet");
        add("achievement.ae2.Networking1", "Nätverkslärling");
        add("achievement.ae2.Networking1.desc", "Låt 8 kanaler använda enheter i ett nätverk.");
        add("achievement.ae2.Networking2", "Nätverksingenjör");
        add("achievement.ae2.Networking2.desc", "Låt 128 kanaler använda enheter i ett nätverk.");
        add("achievement.ae2.Networking3", "Nätverksadministratör");
        add("achievement.ae2.Networking3.desc", "Låt 2048 kanaler använda enheter i ett nätverk.");
        add("achievement.ae2.NetworkTool", "Nätverksdiagnostik");
        add("achievement.ae2.NetworkTool.desc", "Tillverka ett nätverksverktyg");
        add("achievement.ae2.P2P", "Punkt till Punkt-Nätverk");
        add("achievement.ae2.P2P.desc", "Tillverka en P2P-tunnel");
        add("achievement.ae2.QNB", "Kvantumtunnlar");
        add("achievement.ae2.QNB.desc", "Tillverka en kvantumlänk");
        add("achievement.ae2.Recursive", "Rekursiva Nätverk");
        add("achievement.ae2.Recursive.desc", "Placera ett gränssnitt på en lagringsbuss.");

        add("achievement.ae2.StorageCell", "Bättre än kistor");
        add("achievement.ae2.StorageCell.desc", "Tillverka en lagringscell");
        add("achievement.ae2.PortableCell", "Lagringsnomad");
        add("achievement.ae2.PortableCell.desc", "Tillverka en portabel cell");
        add("achievement.ae2.StorageBus", "Gränslös potential");
        add("achievement.ae2.StorageBus.desc", "Tillverka en lagringsbuss");
        add("achievement.ae2.IOPort", "Lagringscellstango");
        add("achievement.ae2.IOPort.desc", "Tillverka en IO-port");
        add("achievement.ae2.SpatialIO", "Koordination i Rum");
        add("achievement.ae2.SpatialIO.desc", "Tillverka en Spatial IO-Port");
        add("achievement.ae2.SpatialIOExplorer", "Att djärvt gå");
        add("achievement.ae2.SpatialIOExplorer.desc", "Bli lagrad i en spatial lagringscell");

        add("achievement.ae2.CraftingTerminal", "Ett (mycket) större bord");
        add("achievement.ae2.CraftingTerminal.desc", "Tillverka en tillverkningsterminal");
        add("achievement.ae2.PatternTerminal", "Tillverkningsmästare");
        add("achievement.ae2.PatternTerminal.desc", "Tillverka en mönsterterminal");
        add("achievement.ae2.CraftingCPU", "Nästa generationens tillverkning");
        add("achievement.ae2.CraftingCPU.desc", "Tillverka en tillverkningsenhet");

        // Key bindings
        add("key.ae2.category", "Tillämpad energi 2");
        add("key.ae2.guide", "Öppna guide för objekt");
        add("key.ae2.wireless_terminal", "Öppna trådlös terminal");
        add("key.ae2.portable_item_cell", "Öppna cellen för bärbara objekt");
        add("key.ae2.portable_fluid_cell", "Öppna bärbara vätskeceller");
        add("key.ae2.part_placement_opposite", "Placera delar på motsatta sidan");
        add("key.ae2.mouse_wheel_item_modifier", "Modifierare för mushjul");
        add("key.toggle_focus.desc", "Växla fokus för sökfältet");

        // Entities, dimension, deaths and statistics
        add("entity.ae2.tiny_tnt_primed", "Liten TNT Primerad");
        add("entity.minecraft.villager.ae2.fluix_researcher", "Fluixforskare");

        add("biome.ae2.spatial_storage", "Spatial Lagring");
        add("dimension.ae2.spatial_storage", "Spatial Lagring");

        add("death.attack.matter_cannon", "%1$s sköts av %2$s");
        add("death.attack.matter_cannon.item", "%1$s sköts av %2$s med %3$s");

        add("stat.ae2.items_inserted", "Inmatade föremål i ME-lagringar");
        add("stat.ae2.items_extracted", "Extraherade föremål från ME-lagringar");
    }
}
