package appeng.datagen.providers.localization.languages;

import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.datagen.providers.localization.AE2LanguageOrder;
import appeng.datagen.providers.localization.OrderedLanguageProvider;

public class HungarianLanguageProvider extends OrderedLanguageProvider {
    public HungarianLanguageProvider(PackOutput output) {
        super(output, AppEng.MOD_ID, "hu_hu", AE2LanguageOrder.ORDER);
    }

    @Override
    protected void addTranslations() {
        // Creative tabs
        add("gui.ae2.CreativeTabFacades", "Applied Energistics 2 - Fedők");

        // Materials
        add("item.ae2.certus_quartz_crystal", "Certus kvarckristály");
        add("item.ae2.charged_certus_quartz_crystal", "Töltött certus kvarckristály");
        add("item.ae2.certus_quartz_dust", "Certus kvarcpor");

        add("item.ae2.fluix_crystal", "Fluixkristály");
        add("item.ae2.fluix_dust", "Fluixpor");
        add("item.ae2.fluix_pearl", "Fluixgyöngy");

        add("item.ae2.silicon", "Szilícium");
        add("item.ae2.sky_dust", "Égi kőpor");
        add("item.ae2.ender_dust", "Enderpor");

        add("item.ae2.matter_ball", "Anyaggömb");
        add("item.ae2.singularity", "Szingularitás");
        add("item.ae2.quantum_entangled_singularity", "Kvantum-összefonódott szingularitás");

        add("item.ae2.formation_core", "Formációs mag");
        add("item.ae2.annihilation_core", "Megsemmisítési mag");
        add("item.ae2.wireless_receiver", "Vezeték nélküli vevő");
        add("item.ae2.wireless_booster", "Vezeték nélküli erősítő");

        // Inscriber presses, printed circuits and processors
        add("item.ae2.silicon_press", "Szilícium nyomtatólemez");
        add("item.ae2.logic_processor_press", "Logikai processzor nyomtatólemez");
        add("item.ae2.calculation_processor_press", "Számítási processzor nyomtatólemez");
        add("item.ae2.engineering_processor_press", "Mérnöki processzor nyomtatólemez");
        add("item.ae2.name_press", "Névprés");

        add("item.ae2.printed_silicon", "Nyomtatott szilícium");
        add("item.ae2.printed_logic_processor", "Nyomtatott logikai áramkör");
        add("item.ae2.printed_calculation_processor", "Nyomtatott számítási áramkör");
        add("item.ae2.printed_engineering_processor", "Nyomtatott mérnöki áramkör");

        add("item.ae2.logic_processor", "Logikai Processzor");
        add("item.ae2.calculation_processor", "Számítási processzor");
        add("item.ae2.engineering_processor", "Mérnöki processzor");

        // Cables
        add("item.ae2.quartz_fiber", "Kvarcszál");
        add("item.ae2.cable_anchor", "Kábel horgony");
        add("item.ae2.facade", "Kábelfedő");
        add("block.ae2.cable_bus", "AE2 kábel és/vagy busz");

        add("item.ae2.fluix_glass_cable", "Fluix ME üvegkábel");
        add("item.ae2.black_glass_cable", "Fekete ME üvegkábel");
        add("item.ae2.blue_glass_cable", "Kék ME üvegkábel");
        add("item.ae2.brown_glass_cable", "Barna ME üvegkábel");
        add("item.ae2.cyan_glass_cable", "Türkizkék ME üvegkábel");
        add("item.ae2.gray_glass_cable", "Szürke ME üvegkábel");
        add("item.ae2.green_glass_cable", "Zöld ME üvegkábel");
        add("item.ae2.light_blue_glass_cable", "Világoskék ME üvegkábel");
        add("item.ae2.light_gray_glass_cable", "Világosszürke ME üvegkábel");
        add("item.ae2.lime_glass_cable", "Világoszöld ME üvegkábel");
        add("item.ae2.magenta_glass_cable", "Bíbor ME üvegkábel");
        add("item.ae2.orange_glass_cable", "Narancs ME üvegkábel");
        add("item.ae2.pink_glass_cable", "Rózsaszín ME üvegkábel");
        add("item.ae2.purple_glass_cable", "Lila ME üvegkábel");
        add("item.ae2.red_glass_cable", "Vörös ME üvegkábel");
        add("item.ae2.white_glass_cable", "Fehér ME üvegkábel");
        add("item.ae2.yellow_glass_cable", "Sárga ME üvegkábel");

        add("item.ae2.fluix_covered_cable", "Fluix ME burkolt kábel");
        add("item.ae2.black_covered_cable", "Fekete ME burkolt kábel");
        add("item.ae2.blue_covered_cable", "Kék ME burkolt kábel");
        add("item.ae2.brown_covered_cable", "Barna ME burkolt kábel");
        add("item.ae2.cyan_covered_cable", "Türkizkék ME burkolt kábel");
        add("item.ae2.gray_covered_cable", "Szürke ME burkolt kábel");
        add("item.ae2.green_covered_cable", "Zöld ME burkolt kábel");
        add("item.ae2.light_blue_covered_cable", "Világoskék ME burkolt kábel");
        add("item.ae2.light_gray_covered_cable", "Világosszürke ME burkolt kábel");
        add("item.ae2.lime_covered_cable", "Világoszöld ME burkolt kábel");
        add("item.ae2.magenta_covered_cable", "Bíbor ME burkolt kábel");
        add("item.ae2.orange_covered_cable", "Narancs ME burkolt kábel");
        add("item.ae2.pink_covered_cable", "Rózsaszín ME burkolt kábel");
        add("item.ae2.purple_covered_cable", "Lila ME burkolt kábel");
        add("item.ae2.red_covered_cable", "Vörös ME burkolt kábel");
        add("item.ae2.white_covered_cable", "Fehér ME burkolt kábel");
        add("item.ae2.yellow_covered_cable", "Sárga ME burkolt kábel");

        add("item.ae2.fluix_smart_cable", "Fluix ME okos kábel");
        add("item.ae2.black_smart_cable", "Fekete ME okos kábel");
        add("item.ae2.blue_smart_cable", "Kék ME okos kábel");
        add("item.ae2.brown_smart_cable", "Barna ME okos kábel");
        add("item.ae2.cyan_smart_cable", "Türkizkék ME okos kábel");
        add("item.ae2.gray_smart_cable", "Szürke ME okos kábel");
        add("item.ae2.green_smart_cable", "Zöld ME okos kábel");
        add("item.ae2.light_blue_smart_cable", "Világoskék ME okos kábel");
        add("item.ae2.light_gray_smart_cable", "Világosszürke ME okos kábel");
        add("item.ae2.lime_smart_cable", "Világoszöld ME okos kábel");
        add("item.ae2.magenta_smart_cable", "Bíbor ME okos kábel");
        add("item.ae2.orange_smart_cable", "Narancs ME okos kábel");
        add("item.ae2.pink_smart_cable", "Rózsaszín ME okos kábel");
        add("item.ae2.purple_smart_cable", "Lila ME okos kábel");
        add("item.ae2.red_smart_cable", "Vörös ME okos kábel");
        add("item.ae2.white_smart_cable", "Fehér ME okos kábel");
        add("item.ae2.yellow_smart_cable", "Sárga ME okos kábel");

        add("item.ae2.fluix_covered_dense_cable", "Fluix sűrű ME burkolt kábel");
        add("item.ae2.black_covered_dense_cable", "Fekete ME sűrű burkolt kábel");
        add("item.ae2.blue_covered_dense_cable", "Kék ME sűrű burkolt kábel");
        add("item.ae2.brown_covered_dense_cable", "Barna ME sűrű burkolt kábel");
        add("item.ae2.cyan_covered_dense_cable", "Türkizkék sűrű ME burkolt kábel");
        add("item.ae2.gray_covered_dense_cable", "Szürke sűrű ME burkolt kábel");
        add("item.ae2.green_covered_dense_cable", "Zöld sűrű ME burkolt kábel");
        add("item.ae2.light_blue_covered_dense_cable", "Világoskék sűrű ME burkolt kábel");
        add("item.ae2.light_gray_covered_dense_cable", "Világosszürke sűrű ME burkolt kábel");
        add("item.ae2.lime_covered_dense_cable", "Világoszöld sűrű ME burkolt kábel");
        add("item.ae2.magenta_covered_dense_cable", "Bíbor sűrű ME burkolt kábel");
        add("item.ae2.orange_covered_dense_cable", "Narancs sűrű ME burkolt kábel");
        add("item.ae2.pink_covered_dense_cable", "Rózsaszín sűrű ME burkolt kábel");
        add("item.ae2.purple_covered_dense_cable", "Lila sűrű ME burkolt kábel");
        add("item.ae2.red_covered_dense_cable", "Vörös sűrű ME burkolt kábel");
        add("item.ae2.white_covered_dense_cable", "Fehér sűrű ME burkolt kábel");
        add("item.ae2.yellow_covered_dense_cable", "Sárga sűrű ME burkolt kábel");

        add("item.ae2.fluix_smart_dense_cable", "Fluix sűrű ME okos kábel");
        add("item.ae2.black_smart_dense_cable", "Fekete ME sűrű okos kábel");
        add("item.ae2.blue_smart_dense_cable", "Kék ME sűrű okos kábel");
        add("item.ae2.brown_smart_dense_cable", "Barna ME sűrű okos kábel");
        add("item.ae2.cyan_smart_dense_cable", "Türkizkék sűrű ME okos kábel");
        add("item.ae2.gray_smart_dense_cable", "Szürke sűrű ME okos kábel");
        add("item.ae2.green_smart_dense_cable", "Zöld sűrű ME okos kábel");
        add("item.ae2.light_blue_smart_dense_cable", "Világoskék sűrű ME okos kábel");
        add("item.ae2.light_gray_smart_dense_cable", "Világosszürke sűrű ME okos kábel");
        add("item.ae2.lime_smart_dense_cable", "Világoszöld sűrű ME okos kábel");
        add("item.ae2.magenta_smart_dense_cable", "Bíbor sűrű ME okos kábel");
        add("item.ae2.orange_smart_dense_cable", "Narancs sűrű ME okos kábel");
        add("item.ae2.pink_smart_dense_cable", "Rózsaszín sűrű ME okos kábel");
        add("item.ae2.purple_smart_dense_cable", "Lila sűrű ME okos kábel");
        add("item.ae2.red_smart_dense_cable", "Vörös sűrű ME okos kábel");
        add("item.ae2.white_smart_dense_cable", "Fehér sűrű ME okos kábel");
        add("item.ae2.yellow_smart_dense_cable", "Sárga sűrű ME okos kábel");

        // Cable parts
        add("item.ae2.cable_energy_acceptor", "Energia befogadó");
        add("item.ae2.cable_interface", "ME interfész");
        add("item.ae2.cable_pattern_provider", "ME mintaszolgáltató");

        add("item.ae2.import_bus", "ME importbusz");
        add("item.ae2.export_bus", "ME exportbusz");
        add("item.ae2.storage_bus", "ME tárolóbusz");
        add("item.ae2.toggle_bus", "ME kapcsolóbusz");
        add("item.ae2.inverted_toggle_bus", "ME fordított kapcsolóbusz");

        add("item.ae2.formation_plane", "ME formációs sík");
        add("item.ae2.annihilation_plane", "ME megsemmisítési sík");

        add("item.ae2.level_emitter", "ME szintkibocsátó");
        add("item.ae2.energy_level_emitter", "ME energia szintkibocsátó");

        add("item.ae2.monitor", "Világos megvilágított panel");
        add("item.ae2.semi_dark_monitor", "Megvilágított panel");
        add("item.ae2.dark_monitor", "Sötét megvilágított panel");
        add("item.ae2.storage_monitor", "ME tároló monitor");
        add("item.ae2.conversion_monitor", "ME konverziós monitor");

        add("item.ae2.terminal", "ME terminál");
        add("item.ae2.crafting_terminal", "ME barkácsterminál");
        add("item.ae2.pattern_encoding_terminal", "ME mintakódoló terminál");
        add("item.ae2.pattern_access_terminal", "ME mintahozzáférés terminál");

        add("item.ae2.me_p2p_tunnel", "ME P2P alagút");
        add("item.ae2.item_p2p_tunnel", "Tárgy P2P alagút");
        add("item.ae2.fluid_p2p_tunnel", "Folyadék P2P alagút");
        add("item.ae2.fe_p2p_tunnel", "Energia P2P alagút");
        add("item.ae2.redstone_p2p_tunnel", "Redstone P2P alagút");
        add("item.ae2.light_p2p_tunnel", "Fény P2P alagút");

        // Network blocks
        add("block.ae2.controller", "ME vezérlő");
        add("block.ae2.drive", "ME meghajtó");
        add("block.ae2.chest", "ME Láda");
        add("block.ae2.interface", "ME interfész");
        add("block.ae2.pattern_provider", "ME mintaszolgáltató");
        add("block.ae2.io_port", "ME IO port");
        add("block.ae2.wireless_access_point", "ME vezeték nélküli hozzáférési pont");

        add("block.ae2.quantum_ring", "ME kvantumgyűrű");
        add("block.ae2.quantum_link", "ME kvantumösszekötő kamra");

        add("block.ae2.spatial_pylon", "Tér-Pylon");
        add("block.ae2.spatial_io_port", "Tér-IO Port");
        add("block.ae2.spatial_anchor", "Térbeli horgony");

        add("block.ae2.energy_acceptor", "Energia befogadó");
        add("block.ae2.energy_cell", "Energiacella");
        add("block.ae2.dense_energy_cell", "Sűrű energiacella");
        add("block.ae2.creative_energy_cell", "Kreatív energiacella");
        add("block.ae2.vibration_chamber", "Vibrációs kamra");
        add("block.ae2.crystal_resonance_generator", "Kristály rezonancia generátor");

        // Crafting CPU blocks
        add("block.ae2.crafting_unit", "Barkácsoló egység");
        add("block.ae2.crafting_accelerator", "Barkácsoló co-processzor");
        add("block.ae2.crafting_monitor", "Barkácsmonitor");
        add("block.ae2.matrix_frame", "Mátrix keret");

        add("block.ae2.1k_crafting_storage", "1k Barkácsoló tároló");
        add("block.ae2.4k_crafting_storage", "4k Barkácsoló tároló");
        add("block.ae2.16k_crafting_storage", "16k Barkácsoló tároló");
        add("block.ae2.64k_crafting_storage", "64k Barkácsoló tároló");
        add("block.ae2.256k_crafting_storage", "256k Barkácsoló tároló");

        // Machines
        add("block.ae2.inscriber", "Karcoló");
        add("block.ae2.charger", "Töltő");
        add("block.ae2.crank", "Fa hajtókar");
        add("block.ae2.molecular_assembler", "Molekuláris összeállító");
        add("block.ae2.growth_accelerator", "Növekedés gyorsító");
        add("block.ae2.condenser", "Anyag sűrítő");
        add("block.ae2.cell_workbench", "Cella munkaasztal");

        // Storage components and cells
        add("item.ae2.cell_component_1k", "1k ME tárolókomponens");
        add("item.ae2.cell_component_4k", "4k ME tárolókomponens");
        add("item.ae2.cell_component_16k", "16k ME tárolókomponens");
        add("item.ae2.cell_component_64k", "64k ME tárolókomponens");
        add("item.ae2.cell_component_256k", "256k ME tárolókomponens");

        add("item.ae2.item_cell_housing", "ME tárgycellaburkolat (1k-256k)");
        add("item.ae2.item_storage_cell_1k", "1k ME tárgy tárolócella");
        add("item.ae2.item_storage_cell_4k", "4k ME tárgy tárolócella");
        add("item.ae2.item_storage_cell_16k", "16k ME tárgy tárolócella");
        add("item.ae2.item_storage_cell_64k", "64k ME tárgy tárolócella");
        add("item.ae2.item_storage_cell_256k", "256k ME tárgy tárolócella");

        add("item.ae2.fluid_cell_housing", "ME folyadékcella-burkolat (1k-256k)");
        add("item.ae2.fluid_storage_cell_1k", "1k ME folyadék tárolócella");
        add("item.ae2.fluid_storage_cell_4k", "4k ME folyadék tárolócella");
        add("item.ae2.fluid_storage_cell_16k", "16k ME folyadék tárolócella");
        add("item.ae2.fluid_storage_cell_64k", "64k ME folyadék tárolócella");
        add("item.ae2.fluid_storage_cell_256k", "256k ME folyadék tárolócella");

        add("item.ae2.portable_item_cell_1k", "1k Hordozható tárgycella");
        add("item.ae2.portable_item_cell_4k", "4k Hordozható tárgycella");
        add("item.ae2.portable_item_cell_16k", "16k Hordozható tárgycella");
        add("item.ae2.portable_item_cell_64k", "64k Hordozható tárgycella");
        add("item.ae2.portable_item_cell_256k", "256k Hordozható tárgycella");

        add("item.ae2.portable_fluid_cell_1k", "1k Hordozható folyadékcella");
        add("item.ae2.portable_fluid_cell_4k", "4k Hordozható folyadékcella");
        add("item.ae2.portable_fluid_cell_16k", "16k Hordozható folyadékcella");
        add("item.ae2.portable_fluid_cell_64k", "64k Hordozható folyadékcella");
        add("item.ae2.portable_fluid_cell_256k", "256k Hordozható folyadékcella");

        add("item.ae2.spatial_cell_component_2", "2³ Térbeli komponens");
        add("item.ae2.spatial_cell_component_16", "16³ Térbeli komponens");
        add("item.ae2.spatial_cell_component_128", "128³ Térbeli komponens");
        add("item.ae2.spatial_storage_cell_2", "2³ Térbeli tárolócella");
        add("item.ae2.spatial_storage_cell_16", "16³ Térbeli tárolócella");
        add("item.ae2.spatial_storage_cell_128", "128³ Térbeli tárolócella");

        add("item.ae2.creative_storage_cell", "Kreatív ME tárolócella");
        add("item.ae2.view_cell", "Nézetcella");

        // Upgrade cards
        add("item.ae2.basic_card", "Alapvető kártya");
        add("item.ae2.advanced_card", "Fejlett kártya");

        add("item.ae2.redstone_card", "Redstone kártya");
        add("item.ae2.capacity_card", "Kapacitás kártya");
        add("item.ae2.void_card", "Túlcsordulás megsemmisítő kártya");
        add("item.ae2.fuzzy_card", "Homályos kártya");
        add("item.ae2.speed_card", "Gyorsítókártya");
        add("item.ae2.inverter_card", "Fordító kártya");
        add("item.ae2.crafting_card", "Barkácskártya");
        add("item.ae2.equal_distribution_card", "Egyenletes elosztó kártya");
        add("item.ae2.energy_card", "Energiakártya");

        // Patterns
        add("item.ae2.blank_pattern", "Üres minta");
        add("item.ae2.crafting_pattern", "Barkácsoló minta");
        add("item.ae2.processing_pattern", "Feldolgozó minta");
        add("item.ae2.smithing_table_pattern", "Kovácsolóasztal minta");
        add("item.ae2.stonecutting_pattern", "Kővágó minta");

        // Tools
        add("item.ae2.guide", "Útmutató");
        add("item.ae2.meteorite_compass", "Meteor iránytű");
        add("item.ae2.memory_card", "Memóriakártya");
        add("item.ae2.network_tool", "Hálózati eszköz");

        add("item.ae2.wireless_terminal", "Vezeték nélküli terminál");
        add("item.ae2.wireless_crafting_terminal", "Vezeték nélküli barkácsterminál");

        add("item.ae2.charged_staff", "Töltött bot");
        add("item.ae2.entropy_manipulator", "Entrópia manipulátor");
        add("item.ae2.color_applicator", "Szín alkalmazó");
        add("item.ae2.matter_cannon", "Anyagágyú");

        add("item.ae2.certus_quartz_wrench", "Certus kvarccsavarkulcs");
        add("item.ae2.certus_quartz_cutting_knife", "Certus kvarc vágókés");
        add("item.ae2.certus_quartz_sword", "Certus kvarckard");
        add("item.ae2.certus_quartz_shovel", "Certus kvarcásó");
        add("item.ae2.certus_quartz_pickaxe", "Certus kvarccsákány");
        add("item.ae2.certus_quartz_axe", "Certus kvarcfejsze");
        add("item.ae2.certus_quartz_hoe", "Certus kvarckapa");

        add("item.ae2.nether_quartz_wrench", "Netherkvarc csavarkulcs");
        add("item.ae2.nether_quartz_cutting_knife", "Netherkvarc vágókés");
        add("item.ae2.nether_quartz_sword", "Netherkvarc kard");
        add("item.ae2.nether_quartz_shovel", "Netherkvarc ásó");
        add("item.ae2.nether_quartz_pickaxe", "Netherkvarc csákány");
        add("item.ae2.nether_quartz_axe", "Netherkvarc fejsze");
        add("item.ae2.nether_quartz_hoe", "Netherkvarc kapa");

        add("item.ae2.fluix_upgrade_smithing_template", "Fluix fejlesztés");
        add("item.ae2.fluix_sword", "Fluixkard");
        add("item.ae2.fluix_shovel", "Fluixásó");
        add("item.ae2.fluix_pickaxe", "Fluixcsákány");
        add("item.ae2.fluix_axe", "Fluixfejsze");
        add("item.ae2.fluix_hoe", "Fluixkapa");

        // Paint balls
        add("item.ae2.black_paint_ball", "Fekete festékgömb");
        add("item.ae2.blue_paint_ball", "Kék festékgömb");
        add("item.ae2.brown_paint_ball", "Barna festékgömb");
        add("item.ae2.cyan_paint_ball", "Türkizkék festékgömb");
        add("item.ae2.gray_paint_ball", "Szürke festékgömb");
        add("item.ae2.green_paint_ball", "Zöld festékgömb");
        add("item.ae2.light_blue_paint_ball", "Világoskék festékgömb");
        add("item.ae2.light_gray_paint_ball", "Világosszürke festékgömb");
        add("item.ae2.lime_paint_ball", "Világoszöld festékgömb");
        add("item.ae2.magenta_paint_ball", "Bíbor festékgömb");
        add("item.ae2.orange_paint_ball", "Narancs festékgömb");
        add("item.ae2.pink_paint_ball", "Rózsaszín festékgolyó");
        add("item.ae2.purple_paint_ball", "Lila festékgolyó");
        add("item.ae2.red_paint_ball", "Vörös festékgolyó");
        add("item.ae2.white_paint_ball", "Fehér festékgömb");
        add("item.ae2.yellow_paint_ball", "Sárga festékgömb");

        add("item.ae2.black_lumen_paint_ball", "Fekete fénylő festékgömb");
        add("item.ae2.blue_lumen_paint_ball", "Kék fénylő festékgömb");
        add("item.ae2.brown_lumen_paint_ball", "Barna fénylő festékgömb");
        add("item.ae2.cyan_lumen_paint_ball", "Türkizkék fénylő festékgömb");
        add("item.ae2.gray_lumen_paint_ball", "Szürke fénylő festékgömb");
        add("item.ae2.green_lumen_paint_ball", "Zöld fénylő festékgömb");
        add("item.ae2.light_blue_lumen_paint_ball", "Világoskék fénylő festékgömb");
        add("item.ae2.light_gray_lumen_paint_ball", "Világosszürke fénylő festékgömb");
        add("item.ae2.lime_lumen_paint_ball", "Világoszöld fénylő festékgömb");
        add("item.ae2.magenta_lumen_paint_ball", "Bíbor lumen festékgömb");
        add("item.ae2.orange_lumen_paint_ball", "Narancs fénylő festékgömb");
        add("item.ae2.pink_lumen_paint_ball", "Rózsaszín fénylő festékgömb");
        add("item.ae2.purple_lumen_paint_ball", "Lila fénylő festékgömb");
        add("item.ae2.red_lumen_paint_ball", "Vörös fénylő festékgömb");
        add("item.ae2.white_lumen_paint_ball", "Fehér fénylő festékgömb");
        add("item.ae2.yellow_lumen_paint_ball", "Sárga fénylő festékgömb");

        // World blocks
        add("block.ae2.flawless_budding_quartz", "Hibátlan kristályosodó kvarc");
        add("block.ae2.flawed_budding_quartz", "Hibás kristályosodó kvarc");
        add("block.ae2.chipped_budding_quartz", "Törött kristályosodó kvarc");
        add("block.ae2.damaged_budding_quartz", "Sérült kristályosodó kvarc");

        add("block.ae2.small_quartz_bud", "Kicsi kvarc darab");
        add("block.ae2.medium_quartz_bud", "Közepes kvarc darab");
        add("block.ae2.large_quartz_bud", "Nagy kvarc darab");
        add("block.ae2.quartz_cluster", "Certus kvarc-kristálycsoport");

        add("block.ae2.mysterious_cube", "Rejtélyes kocka");
        add("block.ae2.not_so_mysterious_cube", "Nem annyira rejtélyes kocka");
        add("block.ae2.sky_stone_chest", "Égboltkő láda");
        add("block.ae2.smooth_sky_stone_chest", "Égboltkő blokk láda");
        add("block.ae2.sky_stone_tank", "Égboltkő tartály");

        add("block.ae2.quartz_fixture", "Töltött kvarc test");
        add("block.ae2.light_detector", "Fény észlelő test");
        add("block.ae2.tiny_tnt", "Apró TNT");
        add("block.ae2.paint", "Festék");

        // Building blocks
        add("block.ae2.quartz_glass", "Kvarcüveg");
        add("block.ae2.quartz_vibrant_glass", "Vibráló kvarcüveg");

        add("block.ae2.fluix_block", "Fluix blokk");
        add("block.ae2.fluix_slab", "Fluix lap");
        add("block.ae2.fluix_stairs", "Fluix lépcső");
        add("block.ae2.fluix_wall", "Fluix fal");

        add("block.ae2.quartz_block", "Certus kvarc blokk");
        add("block.ae2.quartz_slab", "Certus kvarclap");
        add("block.ae2.quartz_stairs", "Certus kvarclépcső");
        add("block.ae2.quartz_wall", "Certus kvarcfal");

        add("block.ae2.cut_quartz_block", "Vágott certus kvarc blokk");
        add("block.ae2.cut_quartz_slab", "Vágott certus kvarc lap");
        add("block.ae2.cut_quartz_stairs", "Vágott certus kvarc lépcső");
        add("block.ae2.cut_quartz_wall", "Vágott certus kvarc fal");

        add("block.ae2.smooth_quartz_block", "Sima certus kvarc blokk");
        add("block.ae2.smooth_quartz_slab", "Sima certus kvarc lap");
        add("block.ae2.smooth_quartz_stairs", "Sima certus kvarc lépcső");
        add("block.ae2.smooth_quartz_wall", "Sima certus kvarc fal");

        add("block.ae2.quartz_bricks", "Certus kvarctégla");
        add("block.ae2.quartz_brick_slab", "Certus kvarctégla-lap");
        add("block.ae2.quartz_brick_stairs", "Certus kvarctégla lépcső");
        add("block.ae2.quartz_brick_wall", "Certus kvarcfal");

        add("block.ae2.chiseled_quartz_block", "Vésett certus bvarc blokk");
        add("block.ae2.chiseled_quartz_slab", "Vésett certus kvarc lap");
        add("block.ae2.chiseled_quartz_stairs", "Vésett certus kvarc lépcső");
        add("block.ae2.chiseled_quartz_wall", "Vésett certus kvarc fal");

        add("block.ae2.quartz_pillar", "Certus kvarc oszlop");
        add("block.ae2.quartz_pillar_slab", "Certus kvarc oszlop lap");
        add("block.ae2.quartz_pillar_stairs", "Certus kvarc oszlop lépcső");
        add("block.ae2.quartz_pillar_wall", "Certus kvarc oszlop fal");

        add("block.ae2.sky_stone_block", "Égboltkő");
        add("block.ae2.sky_stone_slab", "Égboltkő lap");
        add("block.ae2.sky_stone_stairs", "Égboltkő lépcső");
        add("block.ae2.sky_stone_wall", "Égboltkő fal");

        add("block.ae2.smooth_sky_stone_block", "Égboltkő blokk");
        add("block.ae2.smooth_sky_stone_slab", "Égboltkő blokk lap");
        add("block.ae2.smooth_sky_stone_stairs", "Égboltkő blokk lépcső");
        add("block.ae2.smooth_sky_stone_wall", "Égboltkő blokk fal");

        add("block.ae2.sky_stone_brick", "Égboltkőtégla");
        add("block.ae2.sky_stone_brick_slab", "Égboltkőtégla-lap");
        add("block.ae2.sky_stone_brick_stairs", "Égboltkőtégla lépcső");
        add("block.ae2.sky_stone_brick_wall", "Égboltkőtégla fal");

        add("block.ae2.sky_stone_small_brick", "Kicsi égboltkőtégla");
        add("block.ae2.sky_stone_small_brick_slab", "Kicsi égboltkőtégla-lap");
        add("block.ae2.sky_stone_small_brick_stairs", "Kicsi égboltkőtégla lépcső");
        add("block.ae2.sky_stone_small_brick_wall", "Kicsi égboltkőtégla fal");

        // Internal and development items
        add("item.ae2.missing_content", "Hiányzó tartalom");
        add("item.ae2.wrapped_generic_stack", "Becsomagolt általános halom");

        add("block.ae2.debug_item_gen", "Dev.ItermGen");

        // GUI: screen titles
        add("gui.ae2.MEChest", "ME láda");
        add("gui.ae2.Drive", "ME meghajtó");
        add("gui.ae2.Interface", "ME interfész");
        add("gui.ae2.Interfaces", "ME interfészek");
        add("gui.ae2.CraftingInterface", "ME mintaszolgáltató");
        add("gui.ae2.IOPort", "ME IO port");
        add("gui.ae2.Wireless", "Vezeték nélküli hozzáférési pont");
        add("gui.ae2.QuantumLinkChamber", "Kvantumösszekötő kamra");

        add("gui.ae2.ImportBus", "ME importbusz");
        add("gui.ae2.ExportBus", "ME exportbusz");
        add("gui.ae2.IOBuses", "ME import/export-busz");
        add("gui.ae2.StorageBus", "Tárolóbusz");
        add("gui.ae2.FormationPlane", "Formációs sík");
        add("gui.ae2.LevelEmitter", "ME szintkibocsátó");
        add("gui.ae2.EnergyLevelEmitter", "ME energia szintkibocsátó");

        add("gui.ae2.ImportBusFluids", "ME folyadék importbusz");
        add("gui.ae2.ExportBusFluids", "ME folyadék exportbusz");
        add("gui.ae2.StorageBusFluids", "Folyadék tárolóbusz");

        add("gui.ae2.Inscriber", "Karcoló");
        add("gui.ae2.MolecularAssembler", "Molekuláris összeállító");
        add("gui.ae2.Condenser", "Anyag sűrítő");
        add("gui.ae2.VibrationChamber", "Vibrációs kamra");
        add("gui.ae2.CellWorkbench", "Cella munkaasztal");
        add("gui.ae2.SkyChest", "Ékboltkő láda");
        add("gui.ae2.SpatialIOPort", "Tér-IO Port");
        add("gui.ae2.SpatialAnchor", "Térbeli horgony");

        add("gui.ae2.Terminal", "Terminál");
        add("gui.ae2.CraftingTerminal", "Barkácsterminál");
        add("gui.ae2.PatternEncoding", "Mintakódolás");
        add("gui.ae2.PatternAccessTerminal", "Mintahozzáférés terminál");
        add("gui.ae2.PatternAccessTerminalShort", "Minta h. terminál");
        add("gui.ae2.WirelessTerminal", "Vez. nélküli terminál");
        add("gui.ae2.WirelessTerminals", "Vez. nélküli terminálok");
        add("gui.ae2.PortableCell", "Hordozható cella");
        add("gui.ae2.PortableCells", "Hordozható cellák");
        add("gui.ae2.StorageCells", "ME tárolócellák");

        add("gui.ae2.NetworkTool", "Hálózati eszköz");
        add("gui.ae2.UpgradeToolbelt", "Eszközöv fejlesztés");
        add("gui.ae2.QuartzCuttingKnife", "Kvarc vágókés");
        add("gui.ae2.QuartzTools", "Kvarc eszközök");
        add("gui.ae2.Priority", "Prioritás");
        add("gui.ae2.PriorityInsertionHint", "Behelyezés: magasabb először");
        add("gui.ae2.PriorityExtractionHint", "Kivonás: alacsonyabb először");

        // GUI: buttons and words used in several screens
        add("gui.ae2.Next", "Köv.");
        add("gui.ae2.Start", "Indítás");
        add("gui.ae2.Cancel", "Mégse");
        add("gui.ae2.Suspend", "Felfüggeszt");
        add("gui.ae2.Resume", "Folytatás");
        add("gui.ae2.Set", "Beállít");
        add("gui.ae2.Clean", "Törlés");
        add("gui.ae2.Config", "Konfiguráció");
        add("gui.ae2.Yes", "Igen");
        add("gui.ae2.No", "Nem");
        add("gui.tooltips.ae2.On", "Be");
        add("gui.tooltips.ae2.Off", "Ki");

        add("gui.ae2.And", "és");
        add("gui.ae2.Or", "vagy");
        add("gui.ae2.Of", "-ból/-ből");
        add("gui.ae2.With", "az alábbiakkal");
        add("gui.ae2.Nothing", "Semmi");
        add("gui.ae2.Empty", "Üres");
        add("gui.ae2.Blank", "Üres");
        add("gui.ae2.Deprecated", "Elavult");
        add("gui.tooltips.ae2.NoSuchMessage", "Nincs ilyen üzenet");

        add("gui.ae2.Items", "Tárgyak");
        add("gui.ae2.Fluids", "Folyadékok");
        add("gui.ae2.Types", "Típus");
        add("gui.ae2.Stored", "Tárolva");
        add("gui.ae2.StoredItems", "Tárolt tárgyak");
        add("gui.ae2.StoredFluids", "Tárolt folyadékok");
        add("gui.ae2.Stores", "Tárol");
        add("gui.tooltips.ae2.Amount", "Mennyiség: %d");

        add("gui.ae2.SelectAmount", "Válassz mennyiséget");
        add("gui.ae2.NumberNonInteger", "Egész számnak kell lennie");
        add("gui.ae2.NumberLessThanMinValue", "Kérlek adj meg egy számot ami nagyobb vagy egyenlő mint %s");
        add("gui.ae2.NumberGreaterThanMaxValue", "Kérlek adj meg egy számot ami kisebb vagy egyenlő mint %s");

        add("gui.tooltips.ae2.LeftClick", "Bal kattintás");
        add("gui.tooltips.ae2.RightClick", "Jobb kattintás");
        add("gui.tooltips.ae2.MiddleClick", "Középső kattintás");
        add("gui.tooltips.ae2.MouseButton", "Egér %d");
        add("gui.tooltips.ae2.SetAction", "%s: Beállít %s");
        add("gui.tooltips.ae2.StoreAction", "%s: Tárol %s");
        add("gui.tooltips.ae2.ModifyAmountAction", "%s: mennyiség módosítása");
        add("gui.ae2.PressShiftForFullList", "Nyomd meg a [Shift]-et a teljes listáért");

        add("gui.tooltips.ae2.OpenGuide", "Útmutató megnyitása");
        add("gui.tooltips.ae2.OpenGuideDetail", "Segítségért kattints ide");
        add("gui.tooltips.ae2.Clear", "Ürítés");
        add("gui.tooltips.ae2.ClearSettings", "Beállítások konfigurálása/törlése");

        add("gui.tooltips.ae2.DurationFormatDays", "%sn");
        add("gui.tooltips.ae2.DurationFormatHours", "%só");
        add("gui.tooltips.ae2.DurationFormatMinutes", "%sp");
        add("gui.tooltips.ae2.DurationFormatSeconds", "%smp");

        add("gui.tooltips.ae2.SideAny", "bármelyik oldal");
        add("gui.tooltips.ae2.SideTop", "felül");
        add("gui.tooltips.ae2.SideBottom", "alul");
        add("gui.tooltips.ae2.SideFront", "elöl");
        add("gui.tooltips.ae2.SideBack", "hátul");
        add("gui.tooltips.ae2.SideLeft", "bal");
        add("gui.tooltips.ae2.SideRight", "jobb");
        add("gui.tooltips.ae2.CanInsertFrom", "Behelyezhető innen: %s");
        add("gui.tooltips.ae2.CanExtractFrom", "Kivonható innen: %s");

        add("gui.tooltips.ae2.PowerUnits", "Energia egységek");

        add("gui.ae2.Lumen", "Fények");
        add("gui.ae2.Black", "Fekete");
        add("gui.ae2.Blue", "Kék");
        add("gui.ae2.Brown", "Barna");
        add("gui.ae2.Cyan", "Türkizkék");
        add("gui.ae2.Gray", "Szürke");
        add("gui.ae2.Green", "Zöld");
        add("gui.ae2.LightBlue", "Világoskék");
        add("gui.ae2.LightGray", "Világosszürke");
        add("gui.ae2.Lime", "Világoszöld");
        add("gui.ae2.Magenta", "Bíbor");
        add("gui.ae2.Orange", "Narancssárga");
        add("gui.ae2.Pink", "Rózsaszín");
        add("gui.ae2.Purple", "Lila");
        add("gui.ae2.Red", "Vörös");
        add("gui.ae2.White", "Fehér");
        add("gui.ae2.Yellow", "Sárga");

        // GUI: settings buttons
        add("gui.tooltips.ae2.RedstoneMode", "Redstone mód");
        add("gui.tooltips.ae2.AlwaysActive", "Mindig aktív");
        add("gui.tooltips.ae2.ActiveWithoutSignal", "Jel nélkül aktív");
        add("gui.tooltips.ae2.ActiveWithSignal", "Jellel aktív");
        add("gui.tooltips.ae2.ActiveOnPulse", "Pulzusonként aktív");

        add("gui.tooltips.ae2.LevelType", "Szint típus");
        add("gui.tooltips.ae2.LevelType_Item", "Tárgy");
        add("gui.tooltips.ae2.LevelType_Energy", "Energia");
        add("gui.tooltips.ae2.EmitLevelsBelow", "Kibocsátás ha a szint a határérték alatt van vagy azzal egyenlő.");
        add("gui.tooltips.ae2.EmitLevelAbove", "Kibocsátás ha a szint a határérték felett van vagy azzal egyenlő.");

        add("gui.tooltips.ae2.EmitterMode", "Barkácsolás kibocsátó mód");
        add("gui.tooltips.ae2.CraftViaRedstone", "Jel kibocsátása barkácsoláshoz.");
        add("gui.tooltips.ae2.EmitWhenCrafting", "Jel kibocsatása barkácsoláskor.");

        add("gui.tooltips.ae2.Craft", "Barkácsoló viselkedés");
        add("gui.tooltips.ae2.CraftOnly", "Ne használjon tárolt tárgyakat, csak export közben barkácsoljon.");
        add("gui.tooltips.ae2.CraftEither", "Használjon tárolt tárgyakat, vagy export közben barkácsoljon.");

        add("gui.tooltips.ae2.FuzzyMode", "Megkülönböztető összehasonlítás");
        add("gui.tooltips.ae2.FZIgnoreAll", "Akármelyikkel egyező");
        add("gui.tooltips.ae2.FZPercent_25", "25% sérülésnél való elválasztás");
        add("gui.tooltips.ae2.FZPercent_50", "50% sérülésnél való elválasztás");
        add("gui.tooltips.ae2.FZPercent_75", "75% sérülésnél való elválasztás");
        add("gui.tooltips.ae2.FZPercent_99", "Sérült tételek felosztása");

        add("gui.tooltips.ae2.IOMode", "Bemenet/Kimenet mód");
        add("gui.tooltips.ae2.Read", "Csak eltávolítás");
        add("gui.tooltips.ae2.Write", "Csak behelyezés");
        add("gui.tooltips.ae2.ReadWrite", "Két irányú");

        add("gui.tooltips.ae2.FilterOnExtract", "Szűrt műveletek");
        add("gui.tooltips.ae2.FilterOnExtractEnabled", "Szűrés behelyezésnél és kivonásnál.");
        add("gui.tooltips.ae2.FilterOnExtractDisabled", "Szűrés csak behelyezésnél.");

        add("gui.tooltips.ae2.ReportInaccessibleItems", "Elérhetetlen tárgyak jelentése");
        add("gui.tooltips.ae2.ReportInaccessibleItemsYes", "Igen: A nem kivonható tárgyak is megjelennek.");
        add("gui.tooltips.ae2.ReportInaccessibleItemsNo", "Nem: Csak a kivonható tárgyak jelennek meg.");
        add("gui.tooltips.ae2.ReportInaccessibleFluids", "Elérhetetlen folyadékok jelentése");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsYes", "Igen: A nem kivonható folyadékok is megjelennek.");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsNo", "Nem: Csak a kivonható folyadékok jelennek meg.");

        add("gui.tooltips.ae2.PartitionStorage", "Tároló particionálása");
        add("gui.tooltips.ae2.PartitionStorageHint", "A jelenleg tárolt tárgyak szerint konfigurálja a particiót.");
        add("gui.ae2.CopyMode", "Másoló mód");
        add("gui.ae2.CopyModeDesc", "Befolyásolja hogy a beállítás ablakon lévő tárgyak megjelennek-e a terminálban.");

        add("gui.tooltips.ae2.BlockPlacement", "Blokk lehelyezés");
        add("gui.tooltips.ae2.BlockPlacementYes", "A blokkok blokk-ként lesznek lehelyezve.");
        add("gui.tooltips.ae2.BlockPlacementNo", "A blokkok tárgyként lesznek eldobva.");

        add("gui.tooltips.ae2.SchedulingMode", "Ütemező mód");
        add("gui.tooltips.ae2.SchedulingModeDefault",
                "Az első tárgy eltávolítása míg a hálózat üres, majd a következőké.");
        add("gui.tooltips.ae2.SchedulingModeRoundRobin", "Eltávolítás körkörösen.");
        add("gui.tooltips.ae2.SchedulingModeRandom", "Eltávolítás véletlenszerűen.");

        add("gui.tooltips.ae2.InterfaceBlockingMode", "Torlaszoló mód");
        add("gui.tooltips.ae2.Blocking", "Ne helyezzen barkácsoló tárgyakat a tárolóba ha az tartalmaz tárgyakat.");
        add("gui.tooltips.ae2.NonBlocking", "A cél tároló tartalmának figyelmen kívül hagyása.");
        add("gui.tooltips.ae2.InterfaceCraftingMode", "Barkácsoló mód");
        add("gui.tooltips.ae2.InterfaceSetStockAmount", "Készlet mennyiség beállítása");

        add("gui.tooltips.ae2.LockCraftingMode", "Barkácsolás zárolása");
        add("gui.tooltips.ae2.LockCraftingModeNone", "Soha");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneHigh", "Redstone jel esetén");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneLow", "Redstone jel hiányában");
        add("gui.tooltips.ae2.LockCraftingUntilRedstonePulse", "Amíg redstone impulzus érkezik");
        add("gui.tooltips.ae2.LockCraftingUntilResultReturned", "Amíg a fő barkácsolási eredmény vissza nem érkezik");
        add("gui.ae2.CraftingLockIsLocked", "Barkácsolás zárolva");
        add("gui.ae2.CraftingLockIsUnlocked", "Barkácsolás feloldva");

        add("gui.tooltips.ae2.TransferDirection", "Átviteli irány");
        add("gui.tooltips.ae2.TransferToStorageCell", "Tarolócella felé átvitel");
        add("gui.tooltips.ae2.TransferToNetwork", "Hálózat felé átvitel");

        add("gui.tooltips.ae2.OperationMode", "Üzemmód");
        add("gui.tooltips.ae2.MoveWhenEmpty", "Helyezze a kimenetbe mikor üres.");
        add("gui.tooltips.ae2.MoveWhenWorkIsDone", "Helyezze a kimenetbe mikor a feladat kész van.");
        add("gui.tooltips.ae2.MoveWhenFull", "Helyezze a kimenetbe mikor megtelt.");

        add("gui.tooltips.ae2.CondenserOutput", "ME Sűrítő - kimenet");
        add("gui.tooltips.ae2.Trash", "Tárgyak elpusztítása");
        add("gui.tooltips.ae2.MatterBalls", "Anyaggömbé sűrítés \n%s darabonként");
        add("gui.tooltips.ae2.Singularity", "Szingularitássá sűrítés \n%s darabonként");

        add("gui.tooltips.ae2.InscriberSideness", "Automatizálás hozzáférési mód");
        add("gui.tooltips.ae2.InscriberSidenessSeparate",
                "Automatizálás csak a megadott oldalról férhet hozzá. Felső és alsó rekeszekből ki lehet vonni.");
        add("gui.tooltips.ae2.InscriberSidenessCombined",
                "Automatizálás bármelyik oldalról hozzáférhet. Bemeneti rekeszekből nem lehet kivonni.");
        add("gui.tooltips.ae2.AutoExport", "Autó-exportálás");
        add("gui.tooltips.ae2.AutoExportOn",
                "Készített tárgyak autó-exportálva lesznek bármely kimeneti oldalon keresztül.");
        add("gui.tooltips.ae2.InscriberBufferSize", "Bemeneti rekesz tárolási mennyiség");
        add("gui.tooltips.ae2.InscriberBufferHigh", "64-ig halmoz");
        add("gui.tooltips.ae2.InscriberBufferLow", "4-ig halmoz");
        add("gui.tooltips.ae2.InscriberBufferVeryLow", "1-ig halmoz");

        add("gui.tooltips.ae2.OverlayMode", "Átfedés mód");
        add("gui.tooltips.ae2.OverlayModeYes", "A betöltött terület megjelenítése a világban.");
        add("gui.tooltips.ae2.OverlayModeNo", "A betöltött terület elrejtve.");

        add("gui.ae2.TransparentFacades", "Átlátszó Látszatok");
        add("gui.ae2.TransparentFacadesHint",
                "Irányítja a látszatok láthatóságát miközben a Hálózati Eszköz a hotbarodon van.");

        // GUI: terminals
        add("gui.tooltips.ae2.SortBy", "Rendezés");
        add("gui.tooltips.ae2.ItemName", "Tárgy neve szerint");
        add("gui.tooltips.ae2.NumberOfItems", "Tárgyak száma szerint");
        add("gui.tooltips.ae2.Mod", "Mod szerint");
        add("gui.tooltips.ae2.SortOrder", "Rendezési irány");
        add("gui.tooltips.ae2.Ascending", "Növekvő");
        add("gui.tooltips.ae2.Descending", "Csökkenő");

        add("gui.tooltips.ae2.View", "Nézet");
        add("gui.tooltips.ae2.StoredItems", "Tárolt tárgyak");
        add("gui.tooltips.ae2.StoredCraftable", "Tárolt / Barkácsolható");
        add("gui.tooltips.ae2.Craftable", "Barkácsolható");
        add("gui.tooltips.ae2.TypeFilter", "Típus szűrő");
        add("gui.ae2.ConfigureVisibleTypes", "Látható típusok beállítása");
        add("gui.ae2.ConfigureImportedTypes", "Importált típusok beállítása");
        add("gui.ae2.TerminalViewCellsTooltip", "Nézetcellák");

        add("gui.tooltips.ae2.TerminalStyle", "Terminál stílus");
        add("gui.tooltips.ae2.TerminalStyle_Small", "Kicsi középre igazított terminál");
        add("gui.tooltips.ae2.TerminalStyle_Medium", "Közepes középre igazított terminál");
        add("gui.tooltips.ae2.TerminalStyle_Tall", "Magas középre igazított terminál");
        add("gui.tooltips.ae2.TerminalStyle_Full", "Teljes-magasságú terminál");

        add("gui.ae2.TerminalSettingsTitle", "Terminál beállítások");
        add("gui.tooltips.ae2.TerminalSettings", "Terminál beállítások");
        add("gui.ae2.TerminalSettingsPinAutoCraftedItems", "Autó-barkácsolható tárgyak rögzítése az első sorban");
        add("gui.ae2.TerminalSettingsNotifyForFinishedJobs",
                "Értesítés elkészült barkácsolt tárgyakról (vezeték nélküli terminál szükséges)");
        add("gui.ae2.TerminalSettingsClearGridOnClose", "Terminál rács automatikus törlése bezáráskor (ha lehetséges)");

        add("gui.ae2.SearchPlaceholder", "Keres...");
        add("gui.ae2.SearchTooltip", "Keresés névben");
        add("gui.ae2.SearchTooltipModId", "Mod alapján kereséshez használt a @ -ot (@ae2)");
        add("gui.ae2.SearchTooltipItemId", "ID alapján kereséshez használd a * -ot (*cell)");
        add("gui.ae2.SearchTooltipTag", "Tag alapján kereséshez haználd a # -ot (#ingot)");
        add("gui.ae2.SearchTooltipToolTips", "Eszköztipp alapján kereséshez használd a $ -t ($looting)");

        add("gui.ae2.SearchSettingsTitle", "Keresési mód");
        add("gui.tooltips.ae2.SearchSettingsTooltip", "Keresési beállítások");
        add("gui.ae2.SearchSettingsUseInternalSearch", "AE Használata");
        add("gui.ae2.SearchSettingsUseExternalSearch", "%s használata");
        add("gui.ae2.SearchSettingsAutoFocus", "Megnyitáskor autó-fókusz");
        add("gui.ae2.SearchSettingsRememberSearch", "Utolsó keresés megjegyzése");
        add("gui.ae2.SearchSettingsClearExternal", "%s keresés törlése megnyitáskor");
        add("gui.ae2.SearchSettingsSyncWithExternal", "%s keresés szinkronizálása");
        add("gui.ae2.SearchSettingsReplaceWithExternal", "%s keresés felülírása");

        add("gui.tooltips.ae2.FilterMode", "Szűrés mód");
        add("gui.tooltips.ae2.FilterModeClear", "Megnyitáskor törölje.");
        add("gui.tooltips.ae2.FilterModeKeep", "Előző keresés visszaállítása.");
        add("gui.tooltips.ae2.InventoryTweaks", "Inventory Tweaks szerint");
        add("gui.tooltips.ae2.TrashController", "Törlés Shift/Szóköz+Kattintással.");

        add("gui.tooltips.ae2.StoredAmount", "Tárolt: %s");
        add("gui.tooltips.ae2.RequestableAmount", "Kérhető: %s");
        add("gui.tooltips.ae2.Serial", "Sorozatszám: %d");
        add("gui.ae2.ShowingOf", "Mutatja: %d/%d");

        add("gui.tooltips.ae2.Stash", "Tárgyak raktározása");
        add("gui.tooltips.ae2.StashDesc", "Tárgyak a hálózatba helyezi.");
        add("gui.tooltips.ae2.StashToPlayer", "Tárgyak felvétele");
        add("gui.tooltips.ae2.StashToPlayerDesc", "Tárgyakat a játékos tárolójába helyezi.");

        add("gui.tooltips.ae2.InterfaceTerminalDisplayMode", "Megjelenítési mód");
        add("gui.tooltips.ae2.ShowAllProviders", "Összes Mintaszolgáltató megjelenítése");
        add("gui.tooltips.ae2.ShowVisibleProviders", "Látható Mintaszolgáltatók megjelenítése");
        add("gui.tooltips.ae2.ShowNonFullProviders", "Nem teljes Mintaszolgáltatók megjelenítése");
        add("gui.ae2.PatternAccessTerminalHint", "Mintahozzáférés terminálokon megjelenítés vagy elrejtés.");
        add("gui.ae2.AttachedTo", "Csatolva: %s");
        add("gui.ae2.Unattached", "Nincs összekötve");
        add("gui.ae2.AdjacentToDifferentMachines", "Különböző gépek mellett");

        // GUI: autocrafting
        add("gui.ae2.AutoCrafting", "Autó-barkácsolás");
        add("gui.ae2.CraftingPlan", "Barkácsolási terv - %s");
        add("gui.ae2.PartialPlan", "Részleges terv (hiányzó összetevők)");
        add("gui.ae2.CraftingStatus", "Barkácsolási státusz");
        add("gui.ae2.CraftingCPUs", "Barkácsoló CPU-k");
        add("gui.ae2.SelectedCraftingCPU", "Barkácsoló CPU: %s");
        add("gui.ae2.NoCraftingCPUs", "Nincs elérhető barkácsoló CPU");
        add("gui.ae2.NoCraftingJobs", "Nincs aktív barkácsolási folyamat");
        add("gui.ae2.Automatic", "Automatikus");

        add("gui.ae2.CalculatingWait", "Számítás folyamatban...");
        add("gui.ae2.BytesUsed", "%s használt bájtok");
        add("gui.ae2.ConfirmCraftCpuStatus", "Tárhely: %s : Segéd CPU: %s");
        add("gui.ae2.ConfirmCraftNoCpu", "Tárhely: N/A : Segéd CPU: N/A");

        add("gui.ae2.FromStorage", "Elérhető: %s");
        add("gui.ae2.Missing", "Hiányzik: %s");
        add("gui.ae2.ToCraft", "Barkácsol: %s");
        add("gui.ae2.Crafting", "Barkácsol: %s");
        add("gui.ae2.Scheduled", "Ütemezett: %s");

        add("gui.tooltips.ae2.CpuSelectionMode", "CPU Autó-választás mód");
        add("gui.tooltips.ae2.CpuSelectionModeAny", "Játékosok vagy automatizálás által kért tárgyakhoz");
        add("gui.tooltips.ae2.CpuSelectionModePlayersOnly", "Csak játékosok által kért tárgyakhoz");
        add("gui.tooltips.ae2.CpuSelectionModeAutomationOnly", "Csak automatizálás által kért tárgyakhoz");

        add("gui.tooltips.ae2.CpuStatusStorage", "%s tároló");
        add("gui.tooltips.ae2.CpuStatusCoProcessor", "%s Segéd CPU");
        add("gui.tooltips.ae2.CpuStatusCoProcessors", "%s Segéd CPU-k");
        add("gui.tooltips.ae2.CpuStatusCrafting", "%s barkácsolása");
        add("gui.tooltips.ae2.CpuStatusCraftedIn", "%s barkácsolva %s alatt");

        add("gui.ae2.CraftErrorIncompletePlan", "Egy hiányos terv nem küldhető be.");
        add("gui.ae2.CraftErrorMissingIngredient", "Néhány összetevő nem vonható ki a hálózatból.");
        add("gui.ae2.CraftErrorCpuBusy", "A kiválasztott CPU már dolgozik egy másik feladaton.");
        add("gui.ae2.CraftErrorCpuOffline", "A kiválasztott CPU offline.");
        add("gui.ae2.CraftErrorCpuTooSmall", "A kiválasztott CPU-nak nincs elég tárolója.");
        add("gui.ae2.CraftErrorNoCpuFound", "Nincs barkácsoló CPU a hálózaton.");
        add("gui.ae2.CraftErrorNoSuitableCpu", "Nincs megfelelő barkácsoló CPU a feladathoz.");
        add("gui.ae2.CraftErrorNoSuitableCpuBusy", "%d foglalt");
        add("gui.ae2.CraftErrorNoSuitableCpuTooSmall", "%d túl kicsi");
        add("gui.ae2.CraftErrorNoSuitableCpuExcluded", "%d kihagyott");
        add("gui.ae2.CraftErrorReplan", "Újratervezés");
        add("gui.ae2.CraftErrorRetry", "Újra");

        add("gui.ae2.ToastCraftingJobFinishedTitle", "Autó-barkácsolás kész");

        // GUI: patterns
        add("gui.ae2.Patterns", "Minták");
        add("gui.ae2.CraftingPattern", "Barkácsoló minták");
        add("gui.ae2.ProcessingPattern", "Feldolgozó minták");
        add("gui.ae2.SmithingTablePattern", "Kovácsasztal minták");
        add("gui.ae2.StonecuttingPattern", "Kővágó minták");
        add("gui.ae2.Encoded", "Kódolva");
        add("gui.ae2.InvalidPattern", "Érvénytelen minta");

        add("gui.ae2.Crafts", "Barkácsol");
        add("gui.ae2.Produces", "Készít");
        add("gui.ae2.PatternTooltipSubstitutions", "Alternatív elemeket helyettesít");
        add("gui.ae2.PatternTooltipFluidSubstitutions", "Közvetlenül használ folyadékokat");

        add("gui.tooltips.ae2.Encode", "Minta kódolása");
        add("gui.tooltips.ae2.EncodeDescription",
                "A betáplált minta jelenlegi Kódolt mintára, vagy Üres mintára írása.");
        add("gui.tooltips.ae2.CycleProcessingOutput", "Kimenetek felváltása");
        add("gui.tooltips.ae2.CycleProcessingOutputTooltip", "Az elsődleges kimenet megváltoztatása ebben a mintában");

        add("gui.ae2.PatternEncoding.primary_processing_result_tooltip", "Elsődleges feldolgozási eredmény");
        add("gui.ae2.PatternEncoding.primary_processing_result_hint",
                "Kérhető az automata barkácsoló rendszeren keresztül.");
        add("gui.ae2.PatternEncoding.secondary_processing_result_tooltip", "Másodlagos feldolgozási eredmény");
        add("gui.ae2.PatternEncoding.secondary_processing_result_hint",
                "Nem kérhető az automata barkácsolási rendszeren keresztül, de a tárolt tárgyak előtt lesz felhasználva a több lépéses receptekben.");

        add("gui.tooltips.ae2.SubstitutionsOn", "Pótlékok engedélyezve");
        add("gui.tooltips.ae2.SubstitutionsDescEnabled", "Kattints a pótlékok tiltásához.");
        add("gui.tooltips.ae2.SubstitutionsOff", "Pótlékok tiltva");
        add("gui.tooltips.ae2.SubstitutionsDescDisabled", "Kattints a pótlékok engedélyezéséhez.");
        add("gui.tooltips.ae2.FluidSubstitutions", "Folyadék helyettesítések");
        add("gui.tooltips.ae2.FluidSubstitutionsDescEnabled",
                "Próbáljon folyadékokat használni a tárgyak helyett.\nHelyettesíthető összetevők zölddel vannak jelölve.");
        add("gui.tooltips.ae2.FluidSubstitutionsDescDisabled", "Ne használjon folyadékokat.");

        add("gui.ae2.ReturnInventory", "Visszatérő tároló");

        // GUI: storage cells and upgrades
        add("gui.ae2.MENetworkStorage", "ME hálózati tároló");
        add("gui.ae2.ExternalStorage", "Külső tároló (%s)");
        add("gui.ae2.CantStoreItems", "Nem lehet tárolni a tartalmat!");
        add("gui.ae2.CantFitInsideStorageCell", "Ez a tárgy nem fér bele más tárolócellákba");
        add("gui.ae2.IncompatibleWithCell", "Inkompatibilis a cellával");

        add("gui.ae2.Partitioned", "Particionált");
        add("gui.ae2.Included", "Tartalmazott");
        add("gui.ae2.Excluded", "Kihagyott");
        add("gui.ae2.Precise", "Precíz");
        add("gui.ae2.Fuzzy", "Megkülönböztető");

        add("gui.ae2.Unformatted", "Formázatlan");
        add("gui.ae2.SerialNumber", "Sorozatszám: %s");
        add("gui.ae2.StoredSize", "Tárolt méret: %dx%dx%d");
        add("gui.ae2.SpatialCapacity", "Kapacitás: %dx%dx%d");

        add("gui.ae2.StorageCellTooltipUpgrades", "Fejlesztések:");
        add("gui.ae2.CompatibleUpgrades", "Kompatibilis fejlesztések:");
        add("gui.tooltips.ae2.SupportedBy", "Támogatja:");

        // GUI: network, energy, wireless and spatial IO
        add("gui.ae2.NetworkDetails", "Hálózat részletek (%d csatorna)");
        add("gui.ae2.ChannelEnergyDrain", "Passzív fogyasztás: %s");
        add("gui.ae2.EnergyDrain", "Passzív energia igény: %s");
        add("gui.ae2.EnergyGenerationCapacity", "Energia termelési kapacitás: %s");
        add("gui.ae2.PowerInputRate", "Energia bemenet: %s");
        add("gui.ae2.PowerUsageRate", "Energia használat: %s");
        add("gui.ae2.StoredEnergy", "Tárolt energia");
        add("gui.ae2.Installed", "Telepítve: %s");
        add("gui.ae2.NoChannel", "Nincs csatorna");
        add("gui.ae2.OutOfPower", "Lemerült");

        add("gui.ae2.Linked", "Összekötve");
        add("gui.ae2.Unlinked", "Nincs összekötve");
        add("gui.ae2.WirelessRange", "Hatótáv: %s m");
        add("gui.tooltips.ae2.LinkWirelessTerminal", "Vezeték nélküli terminál összekapcsolása");
        add("gui.tooltips.ae2.PlaceWirelessBooster", "Növeld a hatótávolságot vezeték nélküli erősítőkkel");
        add("gui.ae2.InvalidSingularity", "Érvénytelen szingularitás");

        add("gui.ae2.StoredPower", "Tárolt energia: %s");
        add("gui.ae2.MaxPower", "Maximum energia: %s");
        add("gui.ae2.RequiredPower", "Szükséges energia: %s");
        add("gui.ae2.Efficiency", "Hatékonyság: %s%%");
        add("gui.ae2.SCSSize", "SCS Méret: %sx%sx%s");
        add("gui.ae2.SCSInvalid", "SCS Méret: Érvénytelen");

        add("gui.ae2.SpatialAnchorStatistics", "Hálózati statisztika");
        add("gui.ae2.SpatialAnchorUsedPower", "Energia használat: %s");
        add("gui.ae2.SpatialAnchorLoadedChunks", "Chunkok betöltve: %s");
        add("gui.ae2.SpatialAnchorAll", "Átívelés: %d chunk %d világban");
        add("gui.ae2.SpatialAnchorAllLoaded", "Betöltve: %d chunk %d világban");

        // Item tooltips and recipe hints
        add("gui.ae2.MysteriousQuote", "\"Másokon keresztül válunk önmagukká.\"");
        add("gui.ae2.NotSoMysteriousQuote", "\"Eddig, bármi közel is.\"");
        add("gui.tooltips.ae2.DoesntDespawn", "Ez a tárgy nem fog eltűnni.");

        add("gui.ae2.CanBeEnchanted", "Varázsolható");
        add("gui.ae2.IncreasedEnergyUseFromEnchants", "Varázslatok növelik az energiafogyasztást");
        add("gui.ae2.IntrinsicEnchant", "Mindig legalább %s");
        add("gui.ae2.TankBucketCapacity", "Tárolható: %d vödör");
        add("gui.ae2.TankAmount", "Mennyiség: %d");
        add("gui.ae2.TankCapacity", "Kapacitás: %d");

        add("gui.ae2.Facade", "Fedő (%s)");
        add("gui.ae2.FacadeCrafting", "Fedő barkácsolás");
        add("gui.ae2.PutAFluixBlock", "Helyezz egy Fluix blokkot ide");
        add("gui.ae2.PutAQuartzTool", "Helyezz egy Kvarc fegyvert vagy eszközt ide");

        add("gui.ae2.PressureTunnel", "Nyomás");

        add("gui.ae2.InWorldCrafting", "AE2 világbeli barkácsolás");
        add("gui.ae2.inWorldSingularity",
                "A készítéséhez dobj egy Szingularitást és egy Enderport a földre és robbantsd fel őket.");
        add("gui.ae2.TransformTypeExplode", "Robbantás");
        add("gui.ae2.TransformTypeThrowInFluid", "%s-ba dobás");

        add("gui.ae2.OfSecondOutput", "%1$d%% esély másodlagos termékre.");
        add("gui.ae2.NoSecondOutput", "Nincs másodlagos termék");
        add("gui.ae2.MultipleOutputs", "%1$d%% esély másodlagos, %2$d%% esély harmadlagos termékre.");

        // Chat and action bar messages
        add("chat.ae2.LoadedSettings", "Beállítások sikeresen beolvasva.");
        add("chat.ae2.SavedSettings", "Beállítások sikeresen mentve.");
        add("chat.ae2.ResetSettings", "Új eszköz konfiguráció létrehozva és másolva a memóriakártyára.");
        add("chat.ae2.SettingCleared", "Beállítások törölve.");
        add("chat.ae2.InvalidMachine", "Nem sikerült visszaállítani a konfigurációt egy nem kompatibilis eszközre.");
        add("chat.ae2.InvalidMachinePartiallyRestored", "Részlegesen betöltött konfiguráció: %s.");
        add("chat.ae2.MissingUpgrades", "Nincs elég %s a fejlesztések visszaállításához (hiányzik %s).");
        add("gui.ae2.RestoredGenericSettingConfigInv", "tároló beállítások");
        add("gui.ae2.RestoredGenericSettingPriority", "prioritás");
        add("gui.ae2.RestoredGenericSettingSettings", "beállítások");
        add("gui.ae2.RestoredGenericSettingUpgrades", "fejlesztések");

        add("exported_setting.ae2.exported_config_inv", "Szűrő");
        add("exported_setting.ae2.exported_custom_name", "Egyéni név");
        add("exported_setting.ae2.exported_level_emitter_value", "Szintkibocsátó érték");
        add("exported_setting.ae2.exported_p2p_frequency", "P2P frekvencia");
        add("exported_setting.ae2.exported_p2p_type", "P2P típus");
        add("exported_setting.ae2.exported_patterns", "Minták");
        add("exported_setting.ae2.exported_priority", "Prioritás");
        add("exported_setting.ae2.exported_push_direction", "Irány");
        add("exported_setting.ae2.exported_settings", "Beállítások");
        add("exported_setting.ae2.exported_upgrades", "Fejlesztések");

        add("chat.ae2.MaxUpgradesInstalled", "A gép maximális fejlesztési kapacitása elérve.");
        add("chat.ae2.MaxUpgradesOfTypeInstalled",
                "Nem lehet további fejlesztési kártyákat telepíteni ebből a típusból.");
        add("chat.ae2.UnsupportedUpgrade", "Ez a fejlesztés nem támogatott ebben a gépen.");
        add("chat.ae2.OnlyEmptyCellsCanBeDisassembled", "Csak üres tárolócellákat lehet szétszerelni.");
        add("chat.ae2.ChestCannotReadStorageCell", "Az ME láda nem tudja olvasni a tárolócellát.");
        add("chat.ae2.CraftingCpuBusy", "Ez a barkácsoló CPU elfoglalt!");
        add("chat.ae2.AmmoDepleted", "A lőszer kiürült.");
        add("chat.ae2.isNowLocked", "Monitor zárolva.");
        add("chat.ae2.isNowUnlocked", "Monitor feloldva.");
        add("chat.ae2.FacadePropertySelected", "Jelenlegi tulajdonság: '%s'.");
        add("chat.ae2.FacadePropertyWrapped",
                "A(z) '%s' első értéke körül. A tulajdonságokat a fedőre kattintva módosíthatod.");

        add("chat.ae2.DeviceNotLinked", "Az eszköz nincs összekötve.");
        add("chat.ae2.LinkedNetworkNotFound", "Az összekapcsolt hálózat nem található");
        add("chat.ae2.OutOfRange", "A vezeték nélküli hozzáférési pont hatókörön kívül van.");
        add("chat.ae2.DeviceNotPowered", "A készülék energiaszintje alacsony.");
        add("chat.ae2.MachineNotPowered", "A gép nem kap energiát.");
        add("chat.ae2.CommunicationError", "Hiba a hálózattal való kommunikáció közben.");
        add("chat.ae2.UnknownHotkey", "Ismeretlen gyorsbillentyű: ");
        add("ae2.permission_denied", "Nincs jogosultságod hozzáférni ehhez.");

        add("chat.ae2.NoSpatialIOLevel", "A térbeli I/O szint hiányzik: %s");
        add("chat.ae2.NoSpatialIOPlots", "Nincsenek térbeli I/O parcellák.");
        add("chat.ae2.NotInSpatialStorageLevel", "A térbeli tárolási szinten kell lennie.");
        add("chat.ae2.NotStorageCell", "A tárolócella tárgyai nem implementálják a tárolócella interfészt!");
        add("chat.ae2.Plot", "Parcella");
        add("chat.ae2.PlotID", "Parcella ID");
        add("chat.ae2.PlotNotFound", "Parcella nem található: %s");
        add("chat.ae2.PlotNotFoundForCurrentPosition", "Nem található parcella a jelenlegi pozícióhoz.");
        add("chat.ae2.ClickToShowDetails", "Kattints a részletek megjelenítéséhez");
        add("chat.ae2.ClickToTeleport", "Kattints a parcellába való teleportáláshoz");
        add("chat.ae2.Origin", "Eredet");
        add("chat.ae2.Size", "Méret");
        add("chat.ae2.Owner", "Tulajdonos");
        add("chat.ae2.PlayerConnected", "%s [Csatlakozott]");
        add("chat.ae2.PlayerDisconnected", "%s [Kilépett]");
        add("chat.ae2.MinecraftProfile", "Minecraft profil (%s)");
        add("chat.ae2.UnknownAE2Player", "Ismeretlen AE2 Játékos (%s)");
        add("chat.ae2.Unknown", "Ismeretlen");
        add("chat.ae2.RegionFile", "Régió fájl");
        add("chat.ae2.LastTransition", "Utolsó átmenet:");
        add("chat.ae2.LastTransitionUnknown", "Utolsó átmenet ismeretlen");
        add("chat.ae2.NoLastTransition", "Ehhez a parcellához nincs ismert utolsó átmenet.");
        add("chat.ae2.Source", "Forrás");
        add("chat.ae2.SourceLink", "%s - %s-tól %s-ig");
        add("chat.ae2.When", "Mikor");

        add("chat.ae2.ChannelModeCurrent", "Jelenlegi csatorna mód: %s");
        add("chat.ae2.ChannelModeSet", "Csatorna mód beállítva: %s. Frissítve %s hálózat.");
        add("chat.ae2.TestWorldNotInCreativeMode", "Ez a parancs csak kreatív módban használható.");
        add("chat.ae2.TestWorldNotInSuperflat", "A teszt világ csak teljesen lapos világban állítható be!");
        add("chat.ae2.TestWorldSetupComplete", "Teszt világ beállítása kész: %s");
        add("chat.ae2.TestWorldSetupFailed", "Teszt világ beállítása sikertelen: %s");
        add("chat.ae2.SpecialThanks", "Külön köszönet %s-nek");

        // Commands
        add("commands.ae2.usage",
                "Applied Energistics 2 által nyújtott parancsok - Használd az /ae2 list parancsot hogy kilistázza őket, és az /ae2 help _____ parancsot a segítséghez.");
        add("commands.ae2.permissions", "Nincs elegendő engedélyed, hogy futtasd ezt a parancsot.");
        add("commands.ae2.ChunkLoggerOn", "Chunk naplózás bekapcsolva");
        add("commands.ae2.ChunkLoggerOff", "Chunk naplózás kikapcsolva");

        // Jade (block information)
        add("waila.ae2.DeviceOnline", "Eszköz online");
        add("waila.ae2.DeviceOffline", "Eszköz offline");
        add("waila.ae2.DeviceMissingChannel", "Hiányzó csatorna");
        add("waila.ae2.NetworkBooting", "Hálózat indul");
        add("waila.ae2.Channels", "%1$d csatorna");
        add("waila.ae2.ChannelsOf", "%2$d csatornából %1$d használatban");
        add("waila.ae2.ErrorControllerConflict", "Hiba: Vezérlő konfliktus");
        add("waila.ae2.ErrorNestedP2PTunnel", "Hiba: Egymásba ágyazott P2P alagút");
        add("waila.ae2.ErrorTooManyChannels", "Hiba: Túl sok csatorna");

        add("waila.ae2.P2PUnlinked", "Nincs összekötve");
        add("waila.ae2.P2PInputOneOutput", "Összekötve (bemeneti oldal)");
        add("waila.ae2.P2PInputManyOutputs", "Összekötve (bemeneti oldal) - %d kimenetek");
        add("waila.ae2.P2POutput", "Összekötve (kimeneti oldal)");
        add("waila.ae2.P2PFrequency", "Frekvencia: %s");
        add("waila.ae2.P2PMECarriedChannels", "Átvitt csatornák: %d");

        add("waila.ae2.CraftingLockedByRedstoneSignal", "Lezárva a redstone jel miatt");
        add("waila.ae2.CraftingLockedByLackOfRedstoneSignal", "Lezárva a redstone jel hiánya miatt");
        add("waila.ae2.CraftingLockedUntilPulse", "Redstone impulzusig zárolva");
        add("waila.ae2.CraftingLockedUntilResult", "Várakozás %s (%d) feloldására");

        add("waila.ae2.Charged", "Töltés %d%%");
        add("waila.ae2.Stored", "Tárolt: %s / %s");
        add("waila.ae2.Contains", "Tartalmaz: %s");
        add("waila.ae2.Crafting", "Barkácsol: %s");
        add("waila.ae2.Showing", "Mutatott tárgy");
        add("waila.ae2.Locked", "Zárolva");
        add("waila.ae2.Unlocked", "Feloldva");
        add("waila.ae2.Suppressed", "Elnyomva");
        add("waila.ae2.EnchantedWith", "Varázslat:");

        add("config.jade.plugin_ae2.charger", "AE2 töltő");
        add("config.jade.plugin_ae2.crafting_monitor", "AE2 barkácsmonitor");
        add("config.jade.plugin_ae2.debug", "AE2 hibakeresés infó");
        add("config.jade.plugin_ae2.grid_node_state", "AE2 hálózat állapot");
        add("config.jade.plugin_ae2.part_icon", "AE2 alkatrész ikon");
        add("config.jade.plugin_ae2.part_mod_name", "AE2 mod név");
        add("config.jade.plugin_ae2.part_name", "AE2 alkatrész név");
        add("config.jade.plugin_ae2.part_tooltip", "AE2 alkatrész eszközleírás");
        add("config.jade.plugin_ae2.pattern_provider", "AE2 mintaszolgáltató");
        add("config.jade.plugin_ae2.power_storage", "AE2 energiatároló");

        // The One Probe (block information)
        add("theoneprobe.ae2.device_online", "Eszköz online");
        add("theoneprobe.ae2.device_offline", "Eszköz offline");
        add("theoneprobe.ae2.device_missing_channel", "Hiányzó csatorna");
        add("theoneprobe.ae2.channels", "%1$d csatorna");
        add("theoneprobe.ae2.channels_of", "%2$d csatornából %1$d használatban");
        add("theoneprobe.ae2.nested_p2p_tunnel", "Hiba: Egymásba ágyazott P2P alagút");

        add("theoneprobe.ae2.p2p_unlinked", "Nincs összekötve");
        add("theoneprobe.ae2.p2p_input_one_output", "Összekötve (bemeneti oldal)");
        add("theoneprobe.ae2.p2p_input_many_outputs", "Összekötve (bemeneti oldal) - %d kimenetek");
        add("theoneprobe.ae2.p2p_output", "Összekötve (kimeneti oldal)");
        add("theoneprobe.ae2.p2p_frequency", "Frekvencia: %1$s");

        add("theoneprobe.ae2.contains", "Tartalmaz");
        add("theoneprobe.ae2.crafting", "Barkácsol: %1$s");
        add("theoneprobe.ae2.showing", "Mutatott tárgy");
        add("theoneprobe.ae2.locked", "Zárolva");
        add("theoneprobe.ae2.unlocked", "Feloldva");

        // JEI, REI and EMI (recipe viewers)
        add("ae2.emi_integration.category_charger", "Töltő");
        add("ae2.emi_integration.category_inscriber", "Véső");

        add("ae2.rei_jei_integration.transform_category", "Világbeli Átalakítás");
        add("ae2.rei_jei_integration.submerge_in", "Belemerítés");
        add("ae2.rei_jei_integration.explosion", "Robbanás");
        add("ae2.rei_jei_integration.consumed", "Fogyasztott");
        add("ae2.rei_jei_integration.flowing_fluid_name", "%s (folyik)");
        add("ae2.rei_jei_integration.right_click", "Jobb kattintás");
        add("ae2.rei_jei_integration.shift_right_click", "Shift+jobb kattintás");

        add("ae2.rei_jei_integration.charger_required_power", "%d fordulat vagy %d AE");
        add("ae2.rei_jei_integration.crank_description",
                "Csatlakoztasd a hajtókart egy töltőhöz, hogy kézi energiát biztosíts neki.");
        add("ae2.rei_jei_integration.entropy_manipulator_heat", "Meleg (%d AE)");
        add("ae2.rei_jei_integration.entropy_manipulator_cool", "Hideg (%d AE)");

        add("ae2.rei_jei_integration.p2p_tunnel_attunement", "P2P alagút hangolás");
        add("ae2.rei_jei_integration.p2p_api_attunement", "Hangolás bármivel:");
        add("ae2.rei_jei_integration.p2p_tag_attunement", "Hangolás bármelyik megjelenített tárggyal");

        add("ae2.rei_jei_integration.certus_quartz_growth", "Certus kvarc növekedés");
        add("ae2.rei_jei_integration.quartz_buds_grow_on_budding_quartz", "Kvarc rügyek a rügyes kvarcon nőnek.");
        add("ae2.rei_jei_integration.buds_drop_dust_when_not_fully_grown",
                "A kvarc rügy port dob, ha nem fejlődött ki teljesen.");
        add("ae2.rei_jei_integration.fully_grown_buds_drop_crystals",
                "A teljesen kifejlett kvarc rügyek kristályokat dobnak.");
        add("ae2.rei_jei_integration.fortune_applies", "Szerencse varázslat alkalmazható");
        add("ae2.rei_jei_integration.imperfect_budding_quartz_decays",
                "Hibás kvarc rügyek romlanak ha nőnek a rügyek.");
        add("ae2.rei_jei_integration.decay_chance", "%d%% esély");
        add("ae2.rei_jei_integration.budding_quartz_decays_when_broken", "Kristályosodó kvarc romlik ha eltörik.");
        add("ae2.rei_jei_integration.silk_touch_prevents_decay_for_imperfect",
                "Gyengéd érintés megakadályozza a romlást.");
        add("ae2.rei_jei_integration.spatial_io_never_causes_any_decay", "Térbeli I/O sosem okoz romlást.");
        add("ae2.rei_jei_integration.budding_quartz_creation_and_worldgen",
                "Kristályosodó kvarc a meteoritokban található, vagy újra létrehozható töltött kvarc használatával vízben.");
        add("ae2.rei_jei_integration.crystal_growth_accelerators_effect",
                "Működő kristály növekedés gyorsítók felgyorsítják a mellettük lévő kvarc rügyek növekedését.");

        add("ae2.rei_jei_integration.encode_pattern", "Minta kódolása");
        add("ae2.rei_jei_integration.move_items", "Tárgyak mozgatása");
        add("ae2.rei_jei_integration.has_encoded_ingredients", "A kiemelt elemek már elkészíthetőek");
        add("ae2.rei_jei_integration.missing_items", "Hiányzó tárgyak kihagyva");
        add("ae2.rei_jei_integration.will_craft", "Elérhetetlen tárgyak elkészítése");
        add("ae2.rei_jei_integration.ctrl_click_to_craft", "CTRL + kattintás a nem elérhető tárgyak elkészítéséhez");
        add("ae2.rei_jei_integration.requires_processing_mode", "Feldolgozási mód szükséges");
        add("ae2.rei_jei_integration.recipe_too_large", "A recept nagyobb mint 3x3");
        add("ae2.rei_jei_integration.incompatible_recipe", "Inkompatibilis recept");
        add("ae2.rei_jei_integration.missing_id", "Recept nem azonosítható");
        add("ae2.rei_jei_integration.no_items", "Nem található kompatibilis tárgy");
        add("ae2.rei_jei_integration.no_output", "Receptnek nincs kimenete");

        // Advancements
        add("achievement.ae2.Root", "Alkalmazott Energetika");
        add("achievement.ae2.Root.desc",
                "Amikor egy láda már nem elég. Szerezz rezet hogy megkezdhesd az AE2-es kalandod.");
        add("achievement.ae2.Compass", "Meteorit Vadász");
        add("achievement.ae2.Compass.desc", "Készíts egy Meteor iránytűt");
        add("achievement.ae2.Presses", "Ismeretlen Technológia");
        add("achievement.ae2.Presses.desc", "Találj egy Processzor lenyomatot");
        add("achievement.ae2.Charger.desc", "Készíts egy Töltőt");
        add("achievement.ae2.ChargedQuartz", "Megrázó");
        add("achievement.ae2.ChargedQuartz.desc", "Találj Töltött kvarcot");
        add("achievement.ae2.Fluix", "Természetellenes");
        add("achievement.ae2.Fluix.desc", "Készíts Fluix kristályt");
        add("achievement.ae2.CrystalGrowthAccelerator", "A Gyorsító egy alábecsülés");
        add("achievement.ae2.CrystalGrowthAccelerator.desc", "Készíts egy kristály Növekedés gyorsítót");

        add("achievement.ae2.GlassCable", "Fluix Energia Kapcsolat");
        add("achievement.ae2.GlassCable.desc", "Készíts ME üvegkábelt");
        add("achievement.ae2.Facade", "Hálózati Esztétika");
        add("achievement.ae2.Facade.desc", "Készíts egy kábelfedőt");
        add("achievement.ae2.Controller", "Hálózati Kapcsolótábla");
        add("achievement.ae2.Controller.desc", "Készíts egy Vezérlőt");
        add("achievement.ae2.Networking1", "Hálózati Tanonc");
        add("achievement.ae2.Networking1.desc", "Érj el 8 csatornát egy hálózaton akármivel.");
        add("achievement.ae2.Networking2", "Hálózati Mérnök");
        add("achievement.ae2.Networking2.desc", "Érj el 128 csatornát a hálózaton akármivel.");
        add("achievement.ae2.Networking3", "Hálózat Adminisztrátor");
        add("achievement.ae2.Networking3.desc", "Érj el 2048 csatornát a hálózaton akármivel.");
        add("achievement.ae2.NetworkTool", "Hálózat Diagnosztika");
        add("achievement.ae2.NetworkTool.desc", "Készíts egy Hálózati eszközt");
        add("achievement.ae2.P2P", "Ponttól pontig hálózat");
        add("achievement.ae2.P2P.desc", "Készíts egy P2P alagutat");
        add("achievement.ae2.QNB", "Kvantum Alagutazás");
        add("achievement.ae2.QNB.desc", "Készíts egy Kvantum összeköttetést");
        add("achievement.ae2.Recursive", "Rekurzív Hálózat");
        add("achievement.ae2.Recursive.desc", "Helyezz egy Interfészt egy Tárolóbuszra.");

        add("achievement.ae2.StorageCell", "Jobb Mint A Láda");
        add("achievement.ae2.StorageCell.desc", "Készíts egy Tárolócellát");
        add("achievement.ae2.PortableCell", "Tároló Nomád");
        add("achievement.ae2.PortableCell.desc", "Készíts egy Hordozható tárolót");
        add("achievement.ae2.StorageBus", "Határtalan Potenciál");
        add("achievement.ae2.StorageBus.desc", "Készíts egy Tárolóbuszt");
        add("achievement.ae2.IOPort", "Tárolócella Keverés");
        add("achievement.ae2.IOPort.desc", "Készíts egy ME IO portot");
        add("achievement.ae2.SpatialIO", "Térbeli Koordináció");
        add("achievement.ae2.SpatialIO.desc", "Készíts egy Tér-IO portot");
        add("achievement.ae2.SpatialIOExplorer", "Ahol még ember nem járt");
        add("achievement.ae2.SpatialIOExplorer.desc", "Tárold el magad egy Térbeli tárolócellában");

        add("achievement.ae2.CraftingTerminal", "Egy (sokkal) Nagyobb Asztal");
        add("achievement.ae2.CraftingTerminal.desc", "Készíts egy Barkácsoló terminált");
        add("achievement.ae2.PatternTerminal", "Barkácsoló Maestro");
        add("achievement.ae2.PatternTerminal.desc", "Készíts egy Minta terminált");
        add("achievement.ae2.CraftingCPU", "Következő generációs barkácsolás");
        add("achievement.ae2.CraftingCPU.desc", "Készíts egy Barkácsoló egységet");

        // Key bindings
        add("key.ae2.guide", "Útmutató megnyitása");
        add("key.ae2.wireless_terminal", "Vezeték nélküli terminál megnyitása");
        add("key.ae2.portable_item_cell", "Hordozható tárgycella megnyitása");
        add("key.ae2.portable_fluid_cell", "Hordozható folyadékcella megnyitása");
        add("key.ae2.part_placement_opposite", "Alkatrészek túloldalra helyezése");
        add("key.ae2.mouse_wheel_item_modifier", "Módosító az egérgörgő tárgyakhoz");
        add("key.toggle_focus.desc", "Keresési fókusz váltása");

        // Entities, dimension, deaths and statistics
        add("entity.ae2.tiny_tnt_primed", "Apró TNT élesítve");
        add("entity.minecraft.villager.ae2.fluix_researcher", "Fluix kutató");

        add("biome.ae2.spatial_storage", "Térbeli tároló");
        add("dimension.ae2.spatial_storage", "Térbeli tároló");

        add("death.attack.matter_cannon", "%1$s játékost %2$s lelőtte");
        add("death.attack.matter_cannon.item", "%1$s játékost %2$s lelőtte ezzel: %3$s");

        add("stat.ae2.items_inserted", "Tárgyak hozzáadva ME tárolókhoz");
        add("stat.ae2.items_extracted", "Tárgyak eltávolítva ME tárolókból");
        add("achievement.ae2.Charger", "Itt az ideje tölteni!");
        add("chat.ae2.MissingBlankPatterns", "Nincs elég üres minta a minták visszaállításához (hiányzik %s).");
        add("gui.ae2.CertusQuartzObtain",
                "Certus kvarc a különböző Kristályosodó kvarc rügyekből nő, amelyeket meteoritokban találhatsz, vagy készíthetsz sima Certus kvarc blokkokból.");
        add("gui.ae2.InvalidNumber", "Kérlek adj meg egy számot vagy matematikai kifejezést, pl.: 3*4");
        add("gui.ae2.P2PAttunementEnergy", "Hordozható energia tároló (pl. akkumulátorok)");
        add("gui.ae2.P2PAttunementFluid", "Hordozható folyadék tároló (pl. tartályok, vödrök)");
        add("gui.ae2.inWorldCraftingPresses",
                "Nyomtatólemezek a rejtélyes kocka eltörésével szerezhetők be. A rejtélyes kockák a világ különböző pontjain található meteoritok közepén találhatók. A meteoritokat meteorit iránytűvel lehet megtalálni.");
        add("gui.tooltips.ae2.AutoExportOff", "Készített tárgyak nem lesznek autó-exportálva.");
    }
}
