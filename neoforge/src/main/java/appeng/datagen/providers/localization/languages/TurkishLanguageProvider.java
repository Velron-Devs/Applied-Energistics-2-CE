package appeng.datagen.providers.localization.languages;

import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.datagen.providers.localization.AE2LanguageOrder;
import appeng.datagen.providers.localization.OrderedLanguageProvider;

public class TurkishLanguageProvider extends OrderedLanguageProvider {
    public TurkishLanguageProvider(PackOutput output) {
        super(output, AppEng.MOD_ID, "tr_tr", AE2LanguageOrder.ORDER);
    }

    @Override
    protected void addTranslations() {
        // Creative tabs
        add("gui.ae2.CreativeTab", "Applied Energistics 2");
        add("gui.ae2.CreativeTabFacades", "Applied Energistics 2 - Cepheler");

        // Materials
        add("item.ae2.certus_quartz_crystal", "Sertus Kuvars Kristali");
        add("item.ae2.charged_certus_quartz_crystal", "Şarj Olmuş Sertus Kuvars Kristali");
        add("item.ae2.certus_quartz_dust", "Sertus Kuvars Tozu");

        add("item.ae2.fluix_crystal", "Fluiks Kristali");
        add("item.ae2.fluix_dust", "Fluiks Tozu");
        add("item.ae2.fluix_pearl", "Fluiks İnci");

        add("item.ae2.silicon", "Silikon");
        add("item.ae2.sky_dust", "Gökyüzü Taşı Tozu");
        add("item.ae2.ender_dust", "Ender Tozu");

        add("item.ae2.matter_ball", "Madde Topu");
        add("item.ae2.singularity", "Tekillik");
        add("item.ae2.quantum_entangled_singularity", "Kuantum Dolanıklık Tekilliği");

        add("item.ae2.formation_core", "Oluşum Çekirdeği");
        add("item.ae2.annihilation_core", "Yok Etme Çekirdeği");
        add("item.ae2.wireless_receiver", "Kablosuz Alıcı");
        add("item.ae2.wireless_booster", "Kablosuz Güçlendirici");

        // Inscriber presses, printed circuits and processors
        add("item.ae2.silicon_press", "Yazıcı Silikon Baskısı");
        add("item.ae2.logic_processor_press", "Yazıcı Mantık Baskısı");
        add("item.ae2.calculation_processor_press", "Yazıcı Hesaplama Baskısı");
        add("item.ae2.engineering_processor_press", "Yazıcı Mühendislik Baskısı");
        add("item.ae2.name_press", "Yazıcı Ad Baskısı");

        add("item.ae2.printed_silicon", "Baskılı Silikon");
        add("item.ae2.printed_logic_processor", "Baskılı Mantık Devresi");
        add("item.ae2.printed_calculation_processor", "Baskılı Hesaplama Devresi");
        add("item.ae2.printed_engineering_processor", "Baskılı Mühendislik Devresi");

        add("item.ae2.logic_processor", "Mantık İşlemcisi");
        add("item.ae2.calculation_processor", "Hesaplama İşlemcisi");
        add("item.ae2.engineering_processor", "Mühendislik İşlemcisi");

        // Cables
        add("item.ae2.quartz_fiber", "Kuvars Fiber");
        add("item.ae2.cable_anchor", "Kablo Çapası");
        add("item.ae2.facade", "Kablo Cephesi");
        add("block.ae2.cable_bus", "AE2 Kablo ve/veya Veriyolu");

        add("item.ae2.fluix_glass_cable", "Fluiks ME Cam Kablo");
        add("item.ae2.black_glass_cable", "Siyah ME Cam Kablo");
        add("item.ae2.blue_glass_cable", "Mavi ME Cam Kablo");
        add("item.ae2.brown_glass_cable", "Kahverengi ME Cam Kablo");
        add("item.ae2.cyan_glass_cable", "Camgöbeği ME Cam Kablo");
        add("item.ae2.gray_glass_cable", "Gri ME Cam Kablo");
        add("item.ae2.green_glass_cable", "Yeşil ME Cam Kablo");
        add("item.ae2.light_blue_glass_cable", "Açık Mavi ME Cam Kablo");
        add("item.ae2.light_gray_glass_cable", "Açık Gri ME Cam Kablo");
        add("item.ae2.lime_glass_cable", "Açık Yeşil ME Cam Kablo");
        add("item.ae2.magenta_glass_cable", "Eflatun ME Cam Kablo");
        add("item.ae2.orange_glass_cable", "Turuncu ME Cam Kablo");
        add("item.ae2.pink_glass_cable", "Pembe ME Cam Kablo");
        add("item.ae2.purple_glass_cable", "Mor ME Cam Kablo");
        add("item.ae2.red_glass_cable", "Kırmızı ME Cam Kablo");
        add("item.ae2.white_glass_cable", "Beyaz ME Cam Kablo");
        add("item.ae2.yellow_glass_cable", "Sarı ME Cam Kablo");

        add("item.ae2.fluix_covered_cable", "Fluix ME Kapalı Kablo");
        add("item.ae2.black_covered_cable", "Siyah ME Kapalı Kablo");
        add("item.ae2.blue_covered_cable", "Mavi ME Kapalı Kablo");
        add("item.ae2.brown_covered_cable", "Kahverengi ME Kapalı Kablo");
        add("item.ae2.cyan_covered_cable", "Camgöbeği ME Kapalı Kablo");
        add("item.ae2.gray_covered_cable", "Gri ME Kapalı Kablo");
        add("item.ae2.green_covered_cable", "Yeşil ME Kapalı Kablo");
        add("item.ae2.light_blue_covered_cable", "Açık Mavi ME Kapalı Kablo");
        add("item.ae2.light_gray_covered_cable", "Açık Gri ME Kapalı Kablo");
        add("item.ae2.lime_covered_cable", "Açık Yeşil ME Kapalı Kablo");
        add("item.ae2.magenta_covered_cable", "Eflatun ME Kapalı Kablo");
        add("item.ae2.orange_covered_cable", "Turuncu ME Kapalı Kablo");
        add("item.ae2.pink_covered_cable", "Pembe ME Kapalı Kablo");
        add("item.ae2.purple_covered_cable", "Mor ME Kapalı Kablo");
        add("item.ae2.red_covered_cable", "Kırmızı ME Kapalı Kablo");
        add("item.ae2.white_covered_cable", "Beyaz ME Kapalı Kablo");
        add("item.ae2.yellow_covered_cable", "Sarı ME Kapalı Kablo");

        add("item.ae2.fluix_smart_cable", "Fluiks ME Akıllı Kablo");
        add("item.ae2.black_smart_cable", "Siyah ME Akıllı Kablo");
        add("item.ae2.blue_smart_cable", "Mavi ME Akıllı Kablo");
        add("item.ae2.brown_smart_cable", "Kahverengi ME Akıllı Kablo");
        add("item.ae2.cyan_smart_cable", "Camgöbeği ME Akıllı Kablo");
        add("item.ae2.gray_smart_cable", "Gri ME Akıllı Kablo");
        add("item.ae2.green_smart_cable", "Yeşil ME Akıllı Kablo");
        add("item.ae2.light_blue_smart_cable", "Açık Mavi ME Akıllı Kablo");
        add("item.ae2.light_gray_smart_cable", "Açık Gri ME Akıllı Kablo");
        add("item.ae2.lime_smart_cable", "Açık Yeşil ME Akıllı Kablo");
        add("item.ae2.magenta_smart_cable", "Eflatun ME Akıllı Kablo");
        add("item.ae2.orange_smart_cable", "Turuncu ME Akıllı Kablo");
        add("item.ae2.pink_smart_cable", "Pembe ME Akıllı Kablo");
        add("item.ae2.purple_smart_cable", "Mor ME Akıllı Kablo");
        add("item.ae2.red_smart_cable", "Kırmızı ME Akıllı Kablo");
        add("item.ae2.white_smart_cable", "Beyaz ME Akıllı Kablo");
        add("item.ae2.yellow_smart_cable", "Sarı ME Akıllı Kablo");

        add("item.ae2.fluix_covered_dense_cable", "Fluiks ME Yoğun Kapalı Kablo");
        add("item.ae2.black_covered_dense_cable", "Siyah ME Yoğun Kapalı Kablo");
        add("item.ae2.blue_covered_dense_cable", "Mavi ME Yoğun Kapalı Kablo");
        add("item.ae2.brown_covered_dense_cable", "Kahverengi ME Yoğun Kapalı Kablo");
        add("item.ae2.cyan_covered_dense_cable", "Camgöbeği ME Yoğun Kapalı Kablo");
        add("item.ae2.gray_covered_dense_cable", "Gri ME Yoğun Kapalı Kablo");
        add("item.ae2.green_covered_dense_cable", "Yeşil ME Yoğun Kapalı Kablo");
        add("item.ae2.light_blue_covered_dense_cable", "Açık Mavi ME Yoğun Kapalı Kablo");
        add("item.ae2.light_gray_covered_dense_cable", "Açık Gri ME Yoğun Kapalı Kablo");
        add("item.ae2.lime_covered_dense_cable", "Açık Yeşil ME Yoğun Kapalı Kablo");
        add("item.ae2.magenta_covered_dense_cable", "Eflatun ME Yoğun Kapalı Kablo");
        add("item.ae2.orange_covered_dense_cable", "Turuncu ME Yoğun Kapalı Kablo");
        add("item.ae2.pink_covered_dense_cable", "Pembe ME Yoğun Kapalı Kablo");
        add("item.ae2.purple_covered_dense_cable", "Mor ME Yoğun Kapalı Kablo");
        add("item.ae2.red_covered_dense_cable", "Kırmızı ME Yoğun Kapalı Kablo");
        add("item.ae2.white_covered_dense_cable", "Beyaz ME Yoğun Kapalı Kablo");
        add("item.ae2.yellow_covered_dense_cable", "Sarı ME Yoğun Kapalı Kablo");

        add("item.ae2.fluix_smart_dense_cable", "Fluiks ME Yoğun Akıllı Kablo");
        add("item.ae2.black_smart_dense_cable", "Siyah ME Yoğun Akıllı Kablo");
        add("item.ae2.blue_smart_dense_cable", "Mavi ME Yoğun Akıllı Kablo");
        add("item.ae2.brown_smart_dense_cable", "Kahverengi ME Yoğun Akıllı Kablo");
        add("item.ae2.cyan_smart_dense_cable", "Camgöbeği ME Yoğun Akıllı Kablo");
        add("item.ae2.gray_smart_dense_cable", "Gri ME Yoğun Akıllı Kablo");
        add("item.ae2.green_smart_dense_cable", "Yeşil ME Yoğun Akıllı Kablo");
        add("item.ae2.light_blue_smart_dense_cable", "Açık Mavi ME Yoğun Akıllı Kablo");
        add("item.ae2.light_gray_smart_dense_cable", "Açık Gri ME Yoğun Akıllı Kablo");
        add("item.ae2.lime_smart_dense_cable", "Açık Yeşil ME Yoğun Akıllı Kablo");
        add("item.ae2.magenta_smart_dense_cable", "Eflatun ME Yoğun Akıllı Kablo");
        add("item.ae2.orange_smart_dense_cable", "Turuncu ME Yoğun Akıllı Kablo");
        add("item.ae2.pink_smart_dense_cable", "Pembe ME Yoğun Akıllı Kablo");
        add("item.ae2.purple_smart_dense_cable", "Mor ME Yoğun Akıllı Kablo");
        add("item.ae2.red_smart_dense_cable", "Kırmızı ME Yoğun Akıllı Kablo");
        add("item.ae2.white_smart_dense_cable", "Beyaz ME Yoğun Akıllı Kablo");
        add("item.ae2.yellow_smart_dense_cable", "Sarı ME Yoğun Akıllı Kablo");

        // Cable parts
        add("item.ae2.cable_energy_acceptor", "Enerji Kabul Cihazı");
        add("item.ae2.cable_interface", "ME Arayüzü");
        add("item.ae2.cable_pattern_provider", "ME Şablon Sağlayıcı");

        add("item.ae2.import_bus", "ME İçe Aktarma Veriyolu");
        add("item.ae2.export_bus", "ME Dışa Aktarma Veriyolu");
        add("item.ae2.storage_bus", "ME Depolama Veriyolu");
        add("item.ae2.toggle_bus", "ME Değiştirilebilir Veriyolu");
        add("item.ae2.inverted_toggle_bus", "ME Ters Çevrilmiş Değiştirilebilir Veriyolu");

        add("item.ae2.formation_plane", "ME Oluşum Düzlemi");
        add("item.ae2.annihilation_plane", "ME Yok Etme Düzlemi");

        add("item.ae2.level_emitter", "ME Seviye Vericisi");
        add("item.ae2.energy_level_emitter", "ME Enerji Seviyesi Vericisi");

        add("item.ae2.monitor", "Parlak Aydınlatılmış Panel");
        add("item.ae2.semi_dark_monitor", "Aydınlatılmış Panel");
        add("item.ae2.dark_monitor", "Koyu Aydınlatılmış Panel");
        add("item.ae2.storage_monitor", "ME Depolama Ekranı");
        add("item.ae2.conversion_monitor", "ME Dönüşüm Ekranı");

        add("item.ae2.terminal", "ME Terminali");
        add("item.ae2.crafting_terminal", "ME Üretim Terminali");
        add("item.ae2.pattern_encoding_terminal", "ME Şablon Kodlama Terminali");
        add("item.ae2.pattern_access_terminal", "ME Şablon Erişim Terminali");

        add("item.ae2.me_p2p_tunnel", "ME P2P Tüneli");
        add("item.ae2.item_p2p_tunnel", "Öğe P2P Tüneli");
        add("item.ae2.fluid_p2p_tunnel", "Sıvı P2P Tüneli");
        add("item.ae2.fe_p2p_tunnel", "Enerji P2P Tüneli");
        add("item.ae2.redstone_p2p_tunnel", "Redstone P2P Tüneli");
        add("item.ae2.light_p2p_tunnel", "Aydınlık P2P Tüneli");

        // Network blocks
        add("block.ae2.controller", "ME Kontrolcü");
        add("block.ae2.drive", "ME Sürücü");
        add("block.ae2.chest", "ME Sandığı");
        add("block.ae2.interface", "ME Arayüz");
        add("block.ae2.pattern_provider", "ME Şablon Sağlayıcı");
        add("block.ae2.io_port", "ME GÇ Bağlantı Noktası");
        add("block.ae2.wireless_access_point", "ME Kablosuz Erişim Noktası");

        add("block.ae2.quantum_ring", "ME Kuantum Halkası");
        add("block.ae2.quantum_link", "ME Kuantum Bağlantı Bölmesi");

        add("block.ae2.spatial_pylon", "Mekansal Dikilitaş");
        add("block.ae2.spatial_io_port", "Mekansal GÇ Bağlantı Noktası");
        add("block.ae2.spatial_anchor", "Mekansal Çapa");

        add("block.ae2.energy_acceptor", "Enerji Kabul Edici");
        add("block.ae2.energy_cell", "Enerji Hücresi");
        add("block.ae2.dense_energy_cell", "Yoğun Enerji Hücresi");
        add("block.ae2.creative_energy_cell", "Yaratıcı Mod Enerji Hücresi");
        add("block.ae2.vibration_chamber", "Titreşim Odası");
        add("block.ae2.crystal_resonance_generator", "Kristal Rezonans Jeneratörü");

        // Crafting CPU blocks
        add("block.ae2.crafting_unit", "Üretim Birimi");
        add("block.ae2.crafting_accelerator", "Üretim Eş İşlem Birimi");
        add("block.ae2.crafting_monitor", "Üretim Ekranı");
        add("block.ae2.matrix_frame", "Matris Çerçevesi");

        add("block.ae2.1k_crafting_storage", "1k Üretim Deposu");
        add("block.ae2.4k_crafting_storage", "4k Üretim Deposu");
        add("block.ae2.16k_crafting_storage", "16k Üretim Deposu");
        add("block.ae2.64k_crafting_storage", "64k Üretim Deposu");
        add("block.ae2.256k_crafting_storage", "256k Üretim Deposu");

        // Machines
        add("block.ae2.inscriber", "Yazıcı");
        add("block.ae2.charger", "Şarj Cihazı");
        add("block.ae2.crank", "Ahşap Krank");
        add("block.ae2.molecular_assembler", "Moleküler Birleştirici");
        add("block.ae2.growth_accelerator", "Büyüme Hızlandırıcı");
        add("block.ae2.condenser", "Madde Yoğunlaştırıcı");
        add("block.ae2.cell_workbench", "Hücre Çalışma Tezgahı");

        // Storage components and cells
        add("item.ae2.cell_component_1k", "1k ME Depolama Bileşeni");
        add("item.ae2.cell_component_4k", "4k ME Depolama Bileşeni");
        add("item.ae2.cell_component_16k", "16k ME Depolama Bileşeni");
        add("item.ae2.cell_component_64k", "64k ME Depolama Bileşeni");
        add("item.ae2.cell_component_256k", "256k ME Depolama Bileşeni");

        add("item.ae2.item_cell_housing", "ME Öğe Hücresi Gövdesi");
        add("item.ae2.item_storage_cell_1k", "1k ME Öğe Depolama Hücresi");
        add("item.ae2.item_storage_cell_4k", "4k ME Öğe Depolama Hücresi");
        add("item.ae2.item_storage_cell_16k", "16K ME Öğe Depolama Hücresi");
        add("item.ae2.item_storage_cell_64k", "64K ME Öğe Depolama Hücresi");
        add("item.ae2.item_storage_cell_256k", "256k ME Öğe Depolama Hücresi");

        add("item.ae2.fluid_cell_housing", "ME Sıvı Hücresi Gövdesi");
        add("item.ae2.fluid_storage_cell_1k", "1k ME Sıvı Depolama Hücresi");
        add("item.ae2.fluid_storage_cell_4k", "4k ME Sıvı Depolama Hücresi");
        add("item.ae2.fluid_storage_cell_16k", "16K ME Sıvı Depolama Hücresi");
        add("item.ae2.fluid_storage_cell_64k", "64K ME Sıvı Depolama Hücresi");
        add("item.ae2.fluid_storage_cell_256k", "256k ME Sıvı Depolama Hücresi");

        add("item.ae2.portable_item_cell_1k", "1k Taşınabilir Öğe Hücresi");
        add("item.ae2.portable_item_cell_4k", "4k Taşınabilir Öğe Hücresi");
        add("item.ae2.portable_item_cell_16k", "16k Taşınabilir Öğe Hücresi");
        add("item.ae2.portable_item_cell_64k", "64k Taşınabilir Öğe Hücresi");
        add("item.ae2.portable_item_cell_256k", "256k Taşınabilir Öğe Hücresi");

        add("item.ae2.portable_fluid_cell_1k", "1k Taşınabilir Sıvı Hücresi");
        add("item.ae2.portable_fluid_cell_4k", "4k Taşınabilir Sıvı Hücresi");
        add("item.ae2.portable_fluid_cell_16k", "16k Taşınabilir Sıvı Hücresi");
        add("item.ae2.portable_fluid_cell_64k", "64k Taşınabilir Sıvı Hücresi");
        add("item.ae2.portable_fluid_cell_256k", "256k Taşınabilir Sıvı Hücresi");

        add("item.ae2.spatial_cell_component_2", "2³ Mekansal Bileşen");
        add("item.ae2.spatial_cell_component_16", "16³ Mekansal Bileşen");
        add("item.ae2.spatial_cell_component_128", "128³ Mekansal Bileşen");
        add("item.ae2.spatial_storage_cell_2", "2³ Mekansal Depolama Hücresi");
        add("item.ae2.spatial_storage_cell_16", "16³ Mekansal Depolama Hücresi");
        add("item.ae2.spatial_storage_cell_128", "128³ Mekansal Depolama Hücresi");

        add("item.ae2.creative_storage_cell", "Yaratıcı Mod ME Depolama Hücresi");
        add("item.ae2.view_cell", "Görünüm Hücresi");

        // Upgrade cards
        add("item.ae2.basic_card", "Temel Kart");
        add("item.ae2.advanced_card", "Gelişmiş Kart");

        add("item.ae2.redstone_card", "Redstone Kartı");
        add("item.ae2.capacity_card", "Kapasite Kartı");
        add("item.ae2.void_card", "Taşma Yok Etme Kartı");
        add("item.ae2.fuzzy_card", "Bulanık Kart");
        add("item.ae2.speed_card", "Hızlandırma Kartı");
        add("item.ae2.inverter_card", "Çevirici Kart");
        add("item.ae2.crafting_card", "Üretim Kartı");
        add("item.ae2.equal_distribution_card", "Eşit Dağıtım Kartı");
        add("item.ae2.energy_card", "Enerji Kartı");

        // Patterns
        add("item.ae2.blank_pattern", "Boş Şablon");
        add("item.ae2.crafting_pattern", "Üretim Şablonu");
        add("item.ae2.processing_pattern", "İşleme Şablonu");
        add("item.ae2.smithing_table_pattern", "Demirci Masası Şablonu");
        add("item.ae2.stonecutting_pattern", "Taş Yontma Makinesi Şablonu");

        // Tools
        add("item.ae2.guide", "Kılavuz");
        add("item.ae2.meteorite_compass", "Meteor Pusulası");
        add("item.ae2.memory_card", "Hafıza Kartı");
        add("item.ae2.network_tool", "Ağ Aracı");

        add("item.ae2.wireless_terminal", "Kablosuz Terminal");
        add("item.ae2.wireless_crafting_terminal", "Kablosuz Üretim Terminali");

        add("item.ae2.charged_staff", "Yüklü Çubuk");
        add("item.ae2.entropy_manipulator", "Entropi Manipülatörü");
        add("item.ae2.color_applicator", "Renk Uygulayıcı");
        add("item.ae2.matter_cannon", "Madde Topu Atıcı");

        add("item.ae2.certus_quartz_wrench", "Sertus Kuvars İngiliz Anahtarı");
        add("item.ae2.certus_quartz_cutting_knife", "Sertus Kuvars Kesme Bıçağı");
        add("item.ae2.certus_quartz_sword", "Sertus Kuvars Kılıç");
        add("item.ae2.certus_quartz_shovel", "Sertus Kuvars Kürek");
        add("item.ae2.certus_quartz_pickaxe", "Sertus Kuvars Kazma");
        add("item.ae2.certus_quartz_axe", "Sertus Kuvars Balta");
        add("item.ae2.certus_quartz_hoe", "Sertus Kuvars Çapa");

        add("item.ae2.nether_quartz_wrench", "Nether Kuvars İngiliz Anahtarı");
        add("item.ae2.nether_quartz_cutting_knife", "Nether Kuvars Kesme Bıçağı");
        add("item.ae2.nether_quartz_sword", "Nether Kuvars Kılıç");
        add("item.ae2.nether_quartz_shovel", "Nether Kuvars Kürek");
        add("item.ae2.nether_quartz_pickaxe", "Nether Kuvars Kazma");
        add("item.ae2.nether_quartz_axe", "Nether Kuvars Balta");
        add("item.ae2.nether_quartz_hoe", "Nether Kuvars Çapa");

        add("item.ae2.fluix_upgrade_smithing_template", "Fluiks Yükseltme");
        add("item.ae2.fluix_sword", "Fluiks Kılıç");
        add("item.ae2.fluix_shovel", "Fluiks Kürek");
        add("item.ae2.fluix_pickaxe", "Fluiks Kazma");
        add("item.ae2.fluix_axe", "Fluiks Balta");
        add("item.ae2.fluix_hoe", "Fluiks Çapa");

        // Paint balls
        add("item.ae2.black_paint_ball", "Siyah Boya Topu");
        add("item.ae2.blue_paint_ball", "Mavi Boya Topu");
        add("item.ae2.brown_paint_ball", "Kahverengi Boya Topu");
        add("item.ae2.cyan_paint_ball", "Camgöbeği Boya Topu");
        add("item.ae2.gray_paint_ball", "Gri Boya Topu");
        add("item.ae2.green_paint_ball", "Yeşil Boya Topu");
        add("item.ae2.light_blue_paint_ball", "Açık Mavi Boya Topu");
        add("item.ae2.light_gray_paint_ball", "Açık Gri Boya Topu");
        add("item.ae2.lime_paint_ball", "Açık Yeşil Boya Topu");
        add("item.ae2.magenta_paint_ball", "Eflatun Boya Topu");
        add("item.ae2.orange_paint_ball", "Turuncu Boya Topu");
        add("item.ae2.pink_paint_ball", "Pembe Boya Topu");
        add("item.ae2.purple_paint_ball", "Mor Boya Topu");
        add("item.ae2.red_paint_ball", "Kırmızı Boya Topu");
        add("item.ae2.white_paint_ball", "Beyaz Boya Topu");
        add("item.ae2.yellow_paint_ball", "Sarı Boya Topu");

        add("item.ae2.black_lumen_paint_ball", "Siyah Lümen Boya Topu");
        add("item.ae2.blue_lumen_paint_ball", "Mavi Lümen Boya Topu");
        add("item.ae2.brown_lumen_paint_ball", "Kahverengi Lümen Boya Topu");
        add("item.ae2.cyan_lumen_paint_ball", "Camgöbeği Lümen Boya Topu");
        add("item.ae2.gray_lumen_paint_ball", "Gri Lümen Boya Topu");
        add("item.ae2.green_lumen_paint_ball", "Yeşil Lümen Boya Topu");
        add("item.ae2.light_blue_lumen_paint_ball", "Açık Mavi Lümen Boya Topu");
        add("item.ae2.light_gray_lumen_paint_ball", "Açık Gri Lümen Boya Topu");
        add("item.ae2.lime_lumen_paint_ball", "Açık Yeşil Lümen Boya Topu");
        add("item.ae2.magenta_lumen_paint_ball", "Eflatun Lümen Boya Topu");
        add("item.ae2.orange_lumen_paint_ball", "Turuncu Lümen Boya Topu");
        add("item.ae2.pink_lumen_paint_ball", "Pembe Lümen Boya Topu");
        add("item.ae2.purple_lumen_paint_ball", "Mor Lümen Boya Topu");
        add("item.ae2.red_lumen_paint_ball", "Kırmızı Lümen Boya Topu");
        add("item.ae2.white_lumen_paint_ball", "Beyaz Lümen Boya Topu");
        add("item.ae2.yellow_lumen_paint_ball", "Sarı Lümen Boya Topu");

        // World blocks
        add("block.ae2.flawless_budding_quartz", "Kusursuz Tomurcuklanan Sertus Kuvars");
        add("block.ae2.flawed_budding_quartz", "Kusurlu Tomurcuklanan Sertus Kuvars");
        add("block.ae2.chipped_budding_quartz", "Çentikli Çimlenmekte Olan Sertus Kuvarsı");
        add("block.ae2.damaged_budding_quartz", "Hasarlı Tomurcuklanan Sertus Kuvars");

        add("block.ae2.small_quartz_bud", "Küçük Sertus Kuvars Tomurcuğu");
        add("block.ae2.medium_quartz_bud", "Orta Sertus Kuvars Tomurcuğu");
        add("block.ae2.large_quartz_bud", "Büyük Sertus Kuvars Tomurcuğu");
        add("block.ae2.quartz_cluster", "Sertus Kuvars Kümesi");

        add("block.ae2.mysterious_cube", "Gizemli Küp");
        add("block.ae2.not_so_mysterious_cube", "O Kadar da Gizemli Olmayan Küp");
        add("block.ae2.sky_stone_chest", "Gökyüzü Taşı Sandığı");
        add("block.ae2.smooth_sky_stone_chest", "Gökyüzü Taşı Bloğu Sandık");
        add("block.ae2.sky_stone_tank", "Gökyüzü Taşı Tank");

        add("block.ae2.quartz_fixture", "Şarj Olmuş Kuvars Aksesuarı");
        add("block.ae2.light_detector", "Işık Algılayıcı Tesisat");
        add("block.ae2.tiny_tnt", "Mini TNT");
        add("block.ae2.paint", "Boyamak");

        // Building blocks
        add("block.ae2.quartz_glass", "Kuvars Cam");
        add("block.ae2.quartz_vibrant_glass", "Canlı Kuvars Camı");

        add("block.ae2.fluix_block", "Fluiks Bloğu");
        add("block.ae2.fluix_slab", "Fluiks Basamak");
        add("block.ae2.fluix_stairs", "Fluiks Merdiven");
        add("block.ae2.fluix_wall", "Fluiks Duvar");

        add("block.ae2.quartz_block", "Sertus Kuvars Bloğu");
        add("block.ae2.quartz_slab", "Sertus Kuvars Basamak");
        add("block.ae2.quartz_stairs", "Sertus Kuvars Merdiven");
        add("block.ae2.quartz_wall", "Sertus Kuvars Duvar");

        add("block.ae2.cut_quartz_block", "Kesilmiş Sertus Kuvars Bloğu");
        add("block.ae2.cut_quartz_slab", "Kesilmiş Sertus Kuvars Basamak");
        add("block.ae2.cut_quartz_stairs", "Kesilmiş Sertus Kuvars Merdiven");
        add("block.ae2.cut_quartz_wall", "Kesilmiş Sertus Kuvars Duvar");

        add("block.ae2.smooth_quartz_block", "Düz Sertus Kuvars Bloğu");
        add("block.ae2.smooth_quartz_slab", "Düz Sertus Kuvars Basamak");
        add("block.ae2.smooth_quartz_stairs", "Düz Sertus Kuvars Merdiven");
        add("block.ae2.smooth_quartz_wall", "Düz Sertus Kuvars Duvar");

        add("block.ae2.quartz_bricks", "Sertus Kuvars Tuğlası");
        add("block.ae2.quartz_brick_slab", "Sertus Kuvars Tuğla Basamak");
        add("block.ae2.quartz_brick_stairs", "Sertus Kuvars Tuğla Merdiven");
        add("block.ae2.quartz_brick_wall", "Sertus Kuvars Tuğla Duvar");

        add("block.ae2.chiseled_quartz_block", "Yontulmuş Sertus Kuvars Bloğu");
        add("block.ae2.chiseled_quartz_slab", "Yontulmuş Sertus Kuvars Basamak");
        add("block.ae2.chiseled_quartz_stairs", "Yontulmuş Sertus Kuvars Merdiven");
        add("block.ae2.chiseled_quartz_wall", "Yontulmuş Sertus Kuvars Duvar");

        add("block.ae2.quartz_pillar", "Sertus Kuvars Sütun");
        add("block.ae2.quartz_pillar_slab", "Sertus Kuvars Sütunu Basamak");
        add("block.ae2.quartz_pillar_stairs", "Sertus Kuvars Sütunu Merdiven");
        add("block.ae2.quartz_pillar_wall", "Sertus Kuvars Sütunu Duvar");

        add("block.ae2.sky_stone_block", "Gökyüzü Taşı");
        add("block.ae2.sky_stone_slab", "Gökyüzü Taşı Basamak");
        add("block.ae2.sky_stone_stairs", "Gökyüzü Taşı Merdiven");
        add("block.ae2.sky_stone_wall", "Gökyüzü Taşı Duvar");

        add("block.ae2.smooth_sky_stone_block", "Gökyüzü Taşı Bloğu");
        add("block.ae2.smooth_sky_stone_slab", "Gökyüzü Taşı Bloğu Basamak");
        add("block.ae2.smooth_sky_stone_stairs", "Gökyüzü Taşı Bloğu Merdiven");
        add("block.ae2.smooth_sky_stone_wall", "Gökyüzü Taşı Bloğu Duvar");

        add("block.ae2.sky_stone_brick", "Gökyüzü Taşı Tuğla");
        add("block.ae2.sky_stone_brick_slab", "Gökyüzü Taşı Tuğla Basamak");
        add("block.ae2.sky_stone_brick_stairs", "Gökyüzü Taşı Tuğla Merdiven");
        add("block.ae2.sky_stone_brick_wall", "Göktaşı Tuğla Duvar");

        add("block.ae2.sky_stone_small_brick", "Gökyüzü Taşı Ufak Tuğla");
        add("block.ae2.sky_stone_small_brick_slab", "Gökyüzü Taşı Ufak Tuğla Basamak");
        add("block.ae2.sky_stone_small_brick_stairs", "Gökyüzü Taşı Ufak Tuğla Merdiven");
        add("block.ae2.sky_stone_small_brick_wall", "Gökyüzü Taşı Ufak Tuğla Duvar");

        // Internal and development items
        add("item.ae2.missing_content", "Eksik İçerik");
        add("item.ae2.wrapped_generic_stack", "Sarı ME Kaplı Kablo");

        add("item.ae2.debug_card", "Geliştirici.HataAyıklamaKartı");
        add("item.ae2.debug_replicator_card", "Geliştirici.ÇoğaltıcıKart");
        add("item.ae2.debug_eraser", "Geliştirici.Silgi");
        add("item.ae2.debug_meteorite_placer", "Geliştirici.MeteorYerleştirici");

        add("block.ae2.debug_cube_gen", "Geliştirici.KüpÜretici");
        add("block.ae2.debug_energy_gen", "Geliştirici.EnerjiÜretici");
        add("block.ae2.debug_item_gen", "Geliştirici.ÖğeÜretici");
        add("block.ae2.debug_phantom_node", "Geliştirici.KabusDüğüm");

        // GUI: screen titles
        add("gui.ae2.MEChest", "ME Sandık");
        add("gui.ae2.Drive", "ME Sürücü");
        add("gui.ae2.Interface", "ME Arayüzü");
        add("gui.ae2.Interfaces", "ME Arayüzleri");
        add("gui.ae2.CraftingInterface", "ME Şablon Sağlayıcı");
        add("gui.ae2.IOPort", "ME GÇ Bağlantı Noktası");
        add("gui.ae2.Wireless", "Kablosuz Erişim Noktası");
        add("gui.ae2.QuantumLinkChamber", "Kuantum Bağlantı Odası");

        add("gui.ae2.ImportBus", "ME İçe Aktarma Veriyolu");
        add("gui.ae2.ExportBus", "ME Dışa Aktarma Veriyolu");
        add("gui.ae2.IOBuses", "ME İçe/Dışa Aktarma Veriyolu");
        add("gui.ae2.StorageBus", "Depolama Veriyolu");
        add("gui.ae2.FormationPlane", "Oluşum Düzlemi");
        add("gui.ae2.LevelEmitter", "ME Seviye Vericisi");
        add("gui.ae2.EnergyLevelEmitter", "ME Enerji Seviyesi Vericisi");

        add("gui.ae2.ImportBusFluids", "ME Sıvı İçe Aktarma Veriyolu");
        add("gui.ae2.ExportBusFluids", "ME Sıvı Dışa Aktarma Veriyolu");
        add("gui.ae2.StorageBusFluids", "Sıvı Depolama Veriyolu");

        add("gui.ae2.Inscriber", "Yazıcı");
        add("gui.ae2.MolecularAssembler", "Moleküler Birleştirici");
        add("gui.ae2.Condenser", "Madde Yoğunlaştırıcı");
        add("gui.ae2.VibrationChamber", "Titreşim Odası");
        add("gui.ae2.CellWorkbench", "Hücre Çalışma Tezgahı");
        add("gui.ae2.SkyChest", "Gökyüzü Taşı Sandık");
        add("gui.ae2.SpatialIOPort", "Mekansal GÇ Bağlantı Noktası");
        add("gui.ae2.SpatialAnchor", "Mekansal Çapa");

        add("gui.ae2.Terminal", "Terminal");
        add("gui.ae2.CraftingTerminal", "Üretim Terminali");
        add("gui.ae2.PatternEncoding", "Şablon Kodlama");
        add("gui.ae2.PatternAccessTerminal", "Şablon Erişim Terminali");
        add("gui.ae2.PatternAccessTerminalShort", "Şablon Erişim T.");
        add("gui.ae2.WirelessTerminal", "Kablosuz Term");
        add("gui.ae2.WirelessTerminals", "Kablosuz Terminaller");
        add("gui.ae2.PortableCell", "Taşınabilir Hücre");
        add("gui.ae2.PortableCells", "Taşınabilir Hücreler");
        add("gui.ae2.StorageCells", "ME Depolama Hücreleri");

        add("gui.ae2.NetworkTool", "Ağ Aracı");
        add("gui.ae2.UpgradeToolbelt", "Araç Kuşağını Yükselt");
        add("gui.ae2.QuartzCuttingKnife", "Kuvars Kesme Bıçağı");
        add("gui.ae2.QuartzTools", "Kuvars Araçları");
        add("gui.ae2.Priority", "Öncelik");
        add("gui.ae2.PriorityInsertionHint", "Ekleme: Yüksek öncelik önce");
        add("gui.ae2.PriorityExtractionHint", "Çıkarma: Düşük öncelik önce");

        // GUI: buttons and words used in several screens
        add("gui.ae2.Next", "Sonraki");
        add("gui.ae2.Start", "Başlat");
        add("gui.ae2.Cancel", "İptal Et");
        add("gui.ae2.Suspend", "Askıya al");
        add("gui.ae2.Resume", "Devam et");
        add("gui.ae2.Set", "Ayarla");
        add("gui.ae2.Clean", "Temiz");
        add("gui.ae2.Config", "Yapılandırma");
        add("gui.ae2.Yes", "Evet");
        add("gui.ae2.No", "Hayır");
        add("gui.tooltips.ae2.On", "Açık");
        add("gui.tooltips.ae2.Off", "Kapalı");

        add("gui.ae2.And", "ve");
        add("gui.ae2.Or", "veya");
        add("gui.ae2.Of", "of");
        add("gui.ae2.With", "ile");
        add("gui.ae2.Nothing", "Hiçbir Şey");
        add("gui.ae2.Empty", "Boş");
        add("gui.ae2.Blank", "Boş");
        add("gui.ae2.Deprecated", "Artık Kullanılmıyor");
        add("gui.tooltips.ae2.NoSuchMessage", "Böyle bir mesaj yok");

        add("gui.ae2.Items", "Öğeler");
        add("gui.ae2.Fluids", "Sıvılar");
        add("gui.ae2.Types", "Türler");
        add("gui.ae2.Stored", "Depolanan");
        add("gui.ae2.StoredItems", "Depolanan Öğeler");
        add("gui.ae2.StoredFluids", "Depolanan Sıvılar");
        add("gui.ae2.Stores", "Mağazalar");
        add("gui.tooltips.ae2.Amount", "Miktar: %d");

        add("gui.ae2.SelectAmount", "Miktarı Seç");
        add("gui.ae2.InvalidNumber", "Lütfen bir sayı veya matematiksel ifade girin örneğin: 3*4");
        add("gui.ae2.NumberNonInteger", "Tam sayı olmalıdır");
        add("gui.ae2.NumberLessThanMinValue", "Lütfen %s'ye eşit veya daha büyük bir sayı girin");
        add("gui.ae2.NumberGreaterThanMaxValue", "Lütfen %s'ye eşit veya daha küçük bir sayı girin");

        add("gui.tooltips.ae2.LeftClick", "Sol-Tık");
        add("gui.tooltips.ae2.RightClick", "Sağ-Tık");
        add("gui.tooltips.ae2.MiddleClick", "Orta-Tık");
        add("gui.tooltips.ae2.MouseButton", "Fare %d");
        add("gui.tooltips.ae2.SetAction", "%s: %s Ayarla");
        add("gui.tooltips.ae2.StoreAction", "%s: %s Depola");
        add("gui.tooltips.ae2.ModifyAmountAction", "%s: Miktarı Değiştir");
        add("gui.ae2.PressShiftForFullList", "Tam liste için [Shift] tuşuna basın");

        add("gui.tooltips.ae2.OpenGuide", "Kılavuzu Aç");
        add("gui.tooltips.ae2.OpenGuideDetail", "AE2 kılavuzundan yardım alın");
        add("gui.tooltips.ae2.Clear", "Temizle");
        add("gui.tooltips.ae2.ClearSettings", "Yapılandırmayı/Ayarları Temizle");

        add("gui.tooltips.ae2.DurationFormatDays", "%sg");
        add("gui.tooltips.ae2.DurationFormatHours", "%ss");
        add("gui.tooltips.ae2.DurationFormatMinutes", "%sd");
        add("gui.tooltips.ae2.DurationFormatSeconds", "%ssn");
        add("gui.ae2.ETAFormat", "HH:mm:ss");

        add("gui.tooltips.ae2.SideAny", "herhangi bir taraf");
        add("gui.tooltips.ae2.SideTop", "üst");
        add("gui.tooltips.ae2.SideBottom", "alt");
        add("gui.tooltips.ae2.SideFront", "ön");
        add("gui.tooltips.ae2.SideBack", "arka");
        add("gui.tooltips.ae2.SideLeft", "sol");
        add("gui.tooltips.ae2.SideRight", "sağ");
        add("gui.tooltips.ae2.CanInsertFrom", "%s'den girdi yapabilir");
        add("gui.tooltips.ae2.CanExtractFrom", "%s'den çıkarabilir");

        add("gui.ae2.units.appliedenergistics", "AE");
        add("gui.ae2.units.fe", "FE");
        add("gui.tooltips.ae2.PowerUnits", "Güç Birimleri");

        add("gui.ae2.Fluix", "Fluiks");
        add("gui.ae2.Lumen", "Lümen");
        add("gui.ae2.Black", "Siyah");
        add("gui.ae2.Blue", "Mavi");
        add("gui.ae2.Brown", "Kahverengi");
        add("gui.ae2.Cyan", "Camgöbeği");
        add("gui.ae2.Gray", "Gri");
        add("gui.ae2.Green", "Yeşil");
        add("gui.ae2.LightBlue", "Açık Mavi");
        add("gui.ae2.LightGray", "Açık Gri");
        add("gui.ae2.Lime", "Açık Yeşil");
        add("gui.ae2.Magenta", "Eflatun");
        add("gui.ae2.Orange", "Turuncu");
        add("gui.ae2.Pink", "Pembe");
        add("gui.ae2.Purple", "Mor");
        add("gui.ae2.Red", "Kırmızı");
        add("gui.ae2.White", "Beyaz");
        add("gui.ae2.Yellow", "Sarı");

        // GUI: settings buttons
        add("gui.tooltips.ae2.RedstoneMode", "Redstone Modu");
        add("gui.tooltips.ae2.AlwaysActive", "Her zaman etkin");
        add("gui.tooltips.ae2.ActiveWithoutSignal", "Sinyalsiz etkinleştir");
        add("gui.tooltips.ae2.ActiveWithSignal", "Sinyalle etkinleştir");
        add("gui.tooltips.ae2.ActiveOnPulse", "Darbe başına bir kez etkinleştir");

        add("gui.tooltips.ae2.LevelType", "Seviye Türü");
        add("gui.tooltips.ae2.LevelType_Item", "Öğe");
        add("gui.tooltips.ae2.LevelType_Energy", "Enerji");
        add("gui.tooltips.ae2.EmitLevelsBelow", "Düzeyler sınırın altında olduğunda Redstone yay.");
        add("gui.tooltips.ae2.EmitLevelAbove", "Düzeyler sınırın üzerinde veya eşit olduğunda Redstone yay.");

        add("gui.tooltips.ae2.EmitterMode", "Üretim Yayıcı Modu");
        add("gui.tooltips.ae2.CraftViaRedstone", "Öğe işlemek için Redstone yay.");
        add("gui.tooltips.ae2.EmitWhenCrafting", "Öğe işlenirken Redstone yay.");

        add("gui.tooltips.ae2.Craft", "Üretim Davranışı");
        add("gui.tooltips.ae2.CraftOnly", "Stoktaki öğeleri kullanmayın, sadece öğeleri dışa aktarırken işleyin.");
        add("gui.tooltips.ae2.CraftEither", "Stoktaki öğeleri kullanın veya dışa aktarırken öğeleri işleyin.");

        add("gui.tooltips.ae2.FuzzyMode", "Bulanık Karşılaştırma");
        add("gui.tooltips.ae2.FZIgnoreAll", "Herhangi Biriyle Eşleş");
        add("gui.tooltips.ae2.FZPercent_25", "%25'te Hasarı Böl");
        add("gui.tooltips.ae2.FZPercent_50", "%50'de Hasarı Böl");
        add("gui.tooltips.ae2.FZPercent_75", "%75'te Hasarı Böl");
        add("gui.tooltips.ae2.FZPercent_99", "Hasarlı Öğeleri Böl");

        add("gui.tooltips.ae2.IOMode", "Girdi/Çıktı Modu");
        add("gui.tooltips.ae2.Read", "Sadece Çıkar");
        add("gui.tooltips.ae2.Write", "Yalnızca Ekle");
        add("gui.tooltips.ae2.ReadWrite", "Çift Yönlü");

        add("gui.tooltips.ae2.FilterOnExtract", "Filtreli İşlemler");
        add("gui.tooltips.ae2.FilterOnExtractEnabled", "Ekleme ve çıkarma için filtrele.");
        add("gui.tooltips.ae2.FilterOnExtractDisabled", "Sadece ekleme için filtrele.");

        add("gui.tooltips.ae2.ReportInaccessibleItems", "Erişilemeyen Öğeleri Bildir");
        add("gui.tooltips.ae2.ReportInaccessibleItemsYes", "Evet: Çıkarılamayan öğeler görünecek.");
        add("gui.tooltips.ae2.ReportInaccessibleItemsNo", "Hayır: Sadece çıkarılabilir öğeler görünecek.");
        add("gui.tooltips.ae2.ReportInaccessibleFluids", "Erişilemeyen Sıvıları Bildir");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsYes", "Evet: Çıkarılamayan sıvılar görünecek.");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsNo", "Hayır: Sadece çıkarılabilir sıvılar görünecek.");

        add("gui.tooltips.ae2.PartitionStorage", "Bölümleme Depolama");
        add("gui.tooltips.ae2.PartitionStorageHint", "Şu anda depolanan öğelere göre bölümlemeyi yapılandırır.");
        add("gui.ae2.CopyMode", "Kopyalama Modu");
        add("gui.ae2.CopyModeDesc",
                "Hücreyi kaldırdığınızda yapılandırma bölmesinin içeriğinin temizlenip temizlenmeyeceğini kontrol eder.");

        add("gui.tooltips.ae2.BlockPlacement", "Blok Yerleşimi");
        add("gui.tooltips.ae2.BlockPlacementYes", "Bloklar blok olarak yerleştirilecek.");
        add("gui.tooltips.ae2.BlockPlacementNo", "Bloklar öğe olarak düşecek.");

        add("gui.tooltips.ae2.SchedulingMode", "Zamanlama Modu");
        add("gui.tooltips.ae2.SchedulingModeDefault",
                "Ağa ilk öğeyi tamamen boşalana kadar dışa aktarın, sonra bir sonrakini deneyin.");
        add("gui.tooltips.ae2.SchedulingModeRoundRobin", "Yuvarlak döngü modunda öğeleri dışa aktarın.");
        add("gui.tooltips.ae2.SchedulingModeRandom", "Rastgele modda öğeleri dışa aktarın.");

        add("gui.tooltips.ae2.InterfaceBlockingMode", "Kilitli Mod");
        add("gui.tooltips.ae2.Blocking", "Envanterde bir şablon girişi varsa üretim bileşenlerini itme.");
        add("gui.tooltips.ae2.NonBlocking", "Hedef envanterin içeriğini dikkate almayın.");
        add("gui.tooltips.ae2.InterfaceCraftingMode", "Üretim Modu");
        add("gui.tooltips.ae2.InterfaceSetStockAmount", "Depolanacak miktarı ayarla");

        add("gui.tooltips.ae2.LockCraftingMode", "Üretimi Kilitle");
        add("gui.tooltips.ae2.LockCraftingModeNone", "Asla");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneHigh", "Redstone sinyali ile");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneLow", "Redstone sinyali olmadan");
        add("gui.tooltips.ae2.LockCraftingUntilRedstonePulse", "Redstone sinyali alınana kadar");
        add("gui.tooltips.ae2.LockCraftingUntilResultReturned", "Ana üretim sonucu geri dönene kadar");
        add("gui.ae2.CraftingLockIsLocked", "Üretim kilidi aktif");
        add("gui.ae2.CraftingLockIsUnlocked", "Üretim kilidi açık");

        add("gui.tooltips.ae2.TransferDirection", "Transfer Yönü");
        add("gui.tooltips.ae2.TransferToStorageCell", "Depolama Hücresine veri aktar");
        add("gui.tooltips.ae2.TransferToNetwork", "Ağa veri aktar");

        add("gui.tooltips.ae2.OperationMode", "Operasyon Modu");
        add("gui.tooltips.ae2.MoveWhenEmpty", "Boş olduğunda çıktıya taşı.");
        add("gui.tooltips.ae2.MoveWhenWorkIsDone", "İş bittiğinde çıktıya taşı.");
        add("gui.tooltips.ae2.MoveWhenFull", "Dolu olduğunda çıktıya taşı.");

        add("gui.tooltips.ae2.CondenserOutput", "ME Yoğunlaştırıcı - Çıktı");
        add("gui.tooltips.ae2.Trash", "Öğeleri Yok Et");
        add("gui.tooltips.ae2.MatterBalls", "Madde Toplarına Yoğunlaştır\nÖğe başına %s");
        add("gui.tooltips.ae2.Singularity", "Tekilliklere Yoğunlaştırın\nÖğe başına %s");

        add("gui.tooltips.ae2.InscriberSideness", "Otomasyon Erişim Modu");
        add("gui.tooltips.ae2.InscriberSidenessSeparate",
                "Otomasyon belirli taraflardan yuvalara erişebilir. Üst ve alt yuvalardan çıkarılabilir.");
        add("gui.tooltips.ae2.InscriberSidenessCombined",
                "Otomasyon herhangi bir yuvaya herhangi bir yandan erişebilir. Giriş yuvaları çıkarılamaz.");
        add("gui.tooltips.ae2.AutoExport", "Oto-Dışa Aktarım");
        add("gui.tooltips.ae2.AutoExportOn",
                "Üretilen öğeler herhangi bir çıkarma tarafından otomatik olarak dışa aktarılacaktır.");
        add("gui.tooltips.ae2.AutoExportOff", "Üretilen öğeler otomatik olarak dışa aktarılmayacak.");
        add("gui.tooltips.ae2.InscriberBufferSize", "Giriş Yuvası İstif Boyutu");
        add("gui.tooltips.ae2.InscriberBufferHigh", "64'e kadar istif");
        add("gui.tooltips.ae2.InscriberBufferLow", "4'e kadar istif");
        add("gui.tooltips.ae2.InscriberBufferVeryLow", "1'e istifle");

        add("gui.tooltips.ae2.OverlayMode", "Kaplama Modu");
        add("gui.tooltips.ae2.OverlayModeYes", "Dünyadaki yüklenen alanı gösterir.");
        add("gui.tooltips.ae2.OverlayModeNo", "Yüklenen alan gizli.");

        add("gui.ae2.TransparentFacades", "Şeffaf Cepheler");
        add("gui.ae2.TransparentFacadesHint",
                "Şebeke aracı araç çubuğunuzdayken cephelerin görünürlüğünü kontrol eder.");

        // GUI: terminals
        add("gui.tooltips.ae2.SortBy", "Sıralama Ölçütü");
        add("gui.tooltips.ae2.ItemName", "Öğe adı");
        add("gui.tooltips.ae2.NumberOfItems", "Öğe Sayısı");
        add("gui.tooltips.ae2.Mod", "Mod");
        add("gui.tooltips.ae2.SortOrder", "Sıralama Düzeni");
        add("gui.tooltips.ae2.Ascending", "Artan");
        add("gui.tooltips.ae2.Descending", "Azalan");

        add("gui.tooltips.ae2.View", "Görünüm");
        add("gui.tooltips.ae2.StoredItems", "Depolanmış Öğeler");
        add("gui.tooltips.ae2.StoredCraftable", "Depolandı / Üretilebilir");
        add("gui.tooltips.ae2.Craftable", "Üretilebilir");
        add("gui.tooltips.ae2.TypeFilter", "Filtre Türleri");
        add("gui.ae2.ConfigureVisibleTypes", "Görünür Türleri Yapılandır");
        add("gui.ae2.ConfigureImportedTypes", "İçe Aktarılan Türleri Yapılandır");
        add("gui.ae2.TerminalViewCellsTooltip", "Görüntüleme Hücreleri");

        add("gui.tooltips.ae2.TerminalStyle", "Terminal Stili");
        add("gui.tooltips.ae2.TerminalStyle_Small", "Küçük Ortalanmış Terminal");
        add("gui.tooltips.ae2.TerminalStyle_Medium", "Orta Merkezli Terminal");
        add("gui.tooltips.ae2.TerminalStyle_Tall", "Uzun Ortalanmış Terminal");
        add("gui.tooltips.ae2.TerminalStyle_Full", "Tam Yükseklik Terminali");

        add("gui.ae2.TerminalSettingsTitle", "Terminal Ayarları");
        add("gui.tooltips.ae2.TerminalSettings", "Terminal Ayarları");
        add("gui.ae2.TerminalSettingsPinAutoCraftedItems", "Otomatik üretilen öğeleri ilk sıraya sabitle");
        add("gui.ae2.TerminalSettingsNotifyForFinishedJobs",
                "Tamamlanan üretim işleri hakkında bildirimde bulun (kablosuz terminal gerektirir)");
        add("gui.ae2.TerminalSettingsClearGridOnClose",
                "Kapatıldığında terminal ızgarasını otomatik olarak temizle (uygulanabilirse)");

        add("gui.ae2.SearchPlaceholder", "Ara...");
        add("gui.ae2.SearchTooltip", "Ad'a Göre Ara");
        add("gui.ae2.SearchTooltipModId", "Mod ile arama yapmak için @ kullan (@ae2)");
        add("gui.ae2.SearchTooltipItemId", "ID ile arama yapmak için * kullan (*cell)");
        add("gui.ae2.SearchTooltipTag", "Etiketlere göre arama yapmak için # kullanın (#ingot)");
        add("gui.ae2.SearchTooltipToolTips", "Araç ipuçlarında arama yapmak için $ kullanın ($looting)");

        add("gui.ae2.SearchSettingsTitle", "Arama Ayarları");
        add("gui.tooltips.ae2.SearchSettingsTooltip", "Arama Ayarlarını Göster");
        add("gui.ae2.SearchSettingsUseInternalSearch", "AE kullan");
        add("gui.ae2.SearchSettingsUseExternalSearch", "%s kullan");
        add("gui.ae2.SearchSettingsAutoFocus", "Açılışta otomatik olarak odaklan");
        add("gui.ae2.SearchSettingsRememberSearch", "Son aramayı hatırla");
        add("gui.ae2.SearchSettingsClearExternal", "Açıldığında %s aramasını temizle");
        add("gui.ae2.SearchSettingsSyncWithExternal", "%s aramasıyla senkronize et");
        add("gui.ae2.SearchSettingsReplaceWithExternal", "%s aramasıyla değiştir");

        add("gui.tooltips.ae2.FilterMode", "Arama Filtre Modu");
        add("gui.tooltips.ae2.FilterModeClear", "Her açılışta temizle.");
        add("gui.tooltips.ae2.FilterModeKeep", "Önceki arama filtresini geri yükle.");
        add("gui.tooltips.ae2.InventoryTweaks", "Envanter İyileştirmeleri");
        add("gui.tooltips.ae2.TrashController", "Shift / Space tıklamasıyla silme işlemi.");

        add("gui.tooltips.ae2.StoredAmount", "Depolandı: %s");
        add("gui.tooltips.ae2.RequestableAmount", "İstenebilir: %s");
        add("gui.tooltips.ae2.Serial", "Seri: %d");
        add("gui.ae2.ShowingOf", "%d/%d gösteriliyor");

        add("gui.tooltips.ae2.Stash", "Öğeleri Depola");
        add("gui.tooltips.ae2.StashDesc", "Üretim ızgarasındaki öğeleri ağ deposuna geri döndürün.");
        add("gui.tooltips.ae2.StashToPlayer", "Öğeleri Al");
        add("gui.tooltips.ae2.StashToPlayerDesc", "Üretim ızgarasındaki öğeleri oyuncu envanterine geri döndür.");

        add("gui.tooltips.ae2.InterfaceTerminalDisplayMode", "Görüntüleme Modu");
        add("gui.tooltips.ae2.ShowAllProviders", "Tüm Şablon Sağlayıcıları Göster");
        add("gui.tooltips.ae2.ShowVisibleProviders", "Görünür Şablon Sağlayıcıları Göster");
        add("gui.tooltips.ae2.ShowNonFullProviders", "Boş yuvaları olan şablon sağlayıcıları göster");
        add("gui.ae2.PatternAccessTerminalHint", "Şablon Erişim Terminalinde göster veya gizle.");
        add("gui.ae2.AttachedTo", "Bağlı: %s");
        add("gui.ae2.Unattached", "Bağlantısız");
        add("gui.ae2.AdjacentToDifferentMachines", "Farklı Makinelere Bitişik");

        // GUI: autocrafting
        add("gui.ae2.AutoCrafting", "Oto-Üretim");
        add("gui.ae2.CraftingPlan", "Üretim Planı - %s");
        add("gui.ae2.PartialPlan", "Kısmi Plan (Eksik Malzemeler)");
        add("gui.ae2.CraftingStatus", "Üretim Durumu");
        add("gui.ae2.CraftingCPUs", "Üretim CPU'ları");
        add("gui.ae2.CPUs", "CPU");
        add("gui.ae2.SelectedCraftingCPU", "Üretim CPU'su: %s");
        add("gui.ae2.NoCraftingCPUs", "Mevcut Üretim CPU'su Yok");
        add("gui.ae2.NoCraftingJobs", "Aktif Üretim İşi Yok");
        add("gui.ae2.Automatic", "Otomatik");

        add("gui.ae2.CalculatingWait", "Hesaplanıyor Lütfen Bekleyin...");
        add("gui.ae2.BytesUsed", "%s Bayt Kullanıldı");
        add("gui.ae2.ConfirmCraftCpuStatus", "Depo: %s : Eş İşlemciler: %s");
        add("gui.ae2.ConfirmCraftNoCpu", "Depo: N\\/A : Eş İşlemciler: N\\/A");

        add("gui.ae2.FromStorage", "Kullanılabilir: %s");
        add("gui.ae2.Missing", "Eksik: %s");
        add("gui.ae2.ToCraft", "Üretmek İçin: %s");
        add("gui.ae2.Crafting", "Üretiliyor: %s");
        add("gui.ae2.Scheduled", "Planlandı: %s");

        add("gui.tooltips.ae2.CpuSelectionMode", "CPU Otomatik Seçim Modu");
        add("gui.tooltips.ae2.CpuSelectionModeAny", "Oyuncu veya otomasyon istekleri için");
        add("gui.tooltips.ae2.CpuSelectionModePlayersOnly", "Sadece oyuncu istekleri için");
        add("gui.tooltips.ae2.CpuSelectionModeAutomationOnly", "Sadece otomasyon istekleri için");

        add("gui.tooltips.ae2.CpuStatusStorage", "%s Depolama");
        add("gui.tooltips.ae2.CpuStatusCoProcessor", "%s Eş İşlemci");
        add("gui.tooltips.ae2.CpuStatusCoProcessors", "%s Eş İşlemciler");
        add("gui.tooltips.ae2.CpuStatusCrafting", "%s Üretiliyor");
        add("gui.tooltips.ae2.CpuStatusCraftedIn", "%s %s içinde üretildi");

        add("gui.ae2.CraftErrorIncompletePlan", "Eksik plan gönderilemez.");
        add("gui.ae2.CraftErrorMissingIngredient", "Bazı malzemeler ağdan çıkarılamadı.");
        add("gui.ae2.CraftErrorCpuBusy", "Seçilen CPU başka bir işte çalışıyor.");
        add("gui.ae2.CraftErrorCpuOffline", "Seçilen CPU çevrim dışı.");
        add("gui.ae2.CraftErrorCpuTooSmall", "Seçilen CPU yeterli depolama alanına sahip değil.");
        add("gui.ae2.CraftErrorNoCpuFound", "Ağda hiçbir üretim CPU'su yok.");
        add("gui.ae2.CraftErrorNoSuitableCpu", "Üretim CPU'larının hiçbiri bu iş için uygun değil.");
        add("gui.ae2.CraftErrorNoSuitableCpuBusy", "%d meşgul");
        add("gui.ae2.CraftErrorNoSuitableCpuOffline", "%d çevrimdışı");
        add("gui.ae2.CraftErrorNoSuitableCpuTooSmall", "%d çok küçük");
        add("gui.ae2.CraftErrorNoSuitableCpuExcluded", "%d hariç tutuldu");
        add("gui.ae2.CraftErrorReplan", "Yeniden planla");
        add("gui.ae2.CraftErrorRetry", "Tekrar dene");

        add("gui.ae2.ToastCraftingJobFinishedTitle", "Otomatik Üretim Tamamlandı");
        add("gui.ae2.ToastCraftingJobFinishedText", "%d %s");

        // GUI: patterns
        add("gui.ae2.Patterns", "Şablonlar");
        add("gui.ae2.CraftingPattern", "Üretim Şablonları");
        add("gui.ae2.ProcessingPattern", "İşleme Şablonları");
        add("gui.ae2.SmithingTablePattern", "Demirci Masası Şablonları");
        add("gui.ae2.StonecuttingPattern", "Taş Yontma Makinesi Şablonları");
        add("gui.ae2.Encoded", "Kodlanmış");
        add("gui.ae2.InvalidPattern", "Geçersiz Şablon");

        add("gui.ae2.Crafts", "Üretimler");
        add("gui.ae2.Produces", "Üretir");
        add("gui.ae2.PatternTooltipSubstitutions", "Alternatif eşyaları ikame eder");
        add("gui.ae2.PatternTooltipFluidSubstitutions", "Sıvıları doğrudan kullanır");

        add("gui.tooltips.ae2.Encode", "Şablonu Kodla");
        add("gui.tooltips.ae2.EncodeDescription",
                "Girilen şablonu mevcut kodlanmış şablona veya boş bir şablona yazın.");
        add("gui.tooltips.ae2.CycleProcessingOutput", "Çıktıları Dönüştür");
        add("gui.tooltips.ae2.CycleProcessingOutputTooltip", "Bu şablonun birincil çıktısını değiştir");

        add("gui.ae2.PatternEncoding.primary_processing_result_tooltip", "Birincil İşlem Sonucu");
        add("gui.ae2.PatternEncoding.primary_processing_result_hint",
                "Otomatik üretim sistemi üzerinden talep edilebilir.");
        add("gui.ae2.PatternEncoding.secondary_processing_result_tooltip", "İkincil İşlem Sonucu");
        add("gui.ae2.PatternEncoding.secondary_processing_result_hint",
                "Otomatik üretim sistemi üzerinden doğrudan talep edilemez, ancak çok adımlı tariflerde depolanan öğelerden önce kullanılacaktır.");

        add("gui.tooltips.ae2.SubstitutionsOn", "İkame Etkin");
        add("gui.tooltips.ae2.SubstitutionsDescEnabled", "Tarifte alternatif öğeleri önlemek için tıklayın.");
        add("gui.tooltips.ae2.SubstitutionsOff", "İkame Devre Dışı");
        add("gui.tooltips.ae2.SubstitutionsDescDisabled", "Tarifte alternatif öğelere izin vermek için tıklayın.");
        add("gui.tooltips.ae2.FluidSubstitutions", "Sıvı Değişimleri");
        add("gui.tooltips.ae2.FluidSubstitutionsDescEnabled",
                "Öğeler yerine sıvıları kullanmaya çalışın.\nDeğiştirilebilir bileşenler yeşil renkte işaretlenmiştir.");
        add("gui.tooltips.ae2.FluidSubstitutionsDescDisabled", "Sıvıları kullanmayın.");

        add("gui.ae2.ReturnInventory", "Dönüş Envanteri");

        // GUI: storage cells and upgrades
        add("gui.ae2.MENetworkStorage", "ME Ağ Depolaması");
        add("gui.ae2.ExternalStorage", "Harici Depo (%s)");
        add("gui.ae2.CantStoreItems", "İçerikler Depolanamaz!");
        add("gui.ae2.CantFitInsideStorageCell", "Bu öğe diğer depolama hücrelerine sığmaz");
        add("gui.ae2.IncompatibleWithCell", "Hücre ile uyumsuz");

        add("gui.ae2.Partitioned", "Bölümlenmiş");
        add("gui.ae2.Included", "Dahil Edilmiş");
        add("gui.ae2.Excluded", "Hariç Tutulan");
        add("gui.ae2.Precise", "Hassas");
        add("gui.ae2.Fuzzy", "Bulanık");

        add("gui.ae2.Unformatted", "Biçimlendirilmemiş");
        add("gui.ae2.SerialNumber", "Seri Numarası: %s");
        add("gui.ae2.StoredSize", "Depolanan Boyut: %dx%dx%d");
        add("gui.ae2.SpatialCapacity", "Kapasite: %dx%dx%d");

        add("gui.ae2.StorageCellTooltipUpgrades", "Yükseltmeler:");
        add("gui.ae2.CompatibleUpgrades", "Uyumlu Yükseltmeler:");
        add("gui.ae2.CompatibleUpgrade", "%s (%s)");
        add("gui.tooltips.ae2.SupportedBy", "Tarafından desteklenmektedir:");

        // GUI: network, energy, wireless and spatial IO
        add("gui.ae2.NetworkDetails", "Ağ Detayları (%d Kanal)");
        add("gui.ae2.ChannelEnergyDrain", "Kanal Pasif Boşaltım: %s");
        add("gui.ae2.EnergyDrain", "Pasif Boşaltım: %s");
        add("gui.ae2.EnergyGenerationCapacity", "Üretim Kapasitesi: %s");
        add("gui.ae2.PowerInputRate", "Enerji Üretimi: %s");
        add("gui.ae2.PowerUsageRate", "Enerji Tüketimi: %s");
        add("gui.ae2.StoredEnergy", "Depolanan Enerji");
        add("gui.ae2.Installed", "Yüklendi: %s");
        add("gui.ae2.NoChannel", "Eksik Kanal");
        add("gui.ae2.OutOfPower", "Güç Tükenmiş");

        add("gui.ae2.Linked", "Bağlı");
        add("gui.ae2.Unlinked", "Bağlantı Kesildi");
        add("gui.ae2.WirelessRange", "Menzil: %s m");
        add("gui.tooltips.ae2.LinkWirelessTerminal", "Kablosuz Terminalleri buraya bağlayın");
        add("gui.tooltips.ae2.PlaceWirelessBooster", "Kablosuz Yükselticiler ile menzili artırın");
        add("gui.ae2.InvalidSingularity", "Geçersiz Tekillik");

        add("gui.ae2.StoredPower", "Depolanan Güç: %s");
        add("gui.ae2.MaxPower", "Maksimum Güç: %s");
        add("gui.ae2.RequiredPower", "Gereken Güç: %s");
        add("gui.ae2.Efficiency", "Verimlilik: %s%%");
        add("gui.ae2.SCSSize", "SCS Boyutu: %sx%sx%s");
        add("gui.ae2.SCSInvalid", "SCS Boyutu: Geçersiz");

        add("gui.ae2.SpatialAnchorStatistics", "Ağ İstatistikleri");
        add("gui.ae2.SpatialAnchorUsedPower", "Enerji Kullanımı: %s");
        add("gui.ae2.SpatialAnchorLoadedChunks", "Yüklü Yığınlar: %s");
        add("gui.ae2.SpatialAnchorAll", "Aşama: %d yığın %d dünyada");
        add("gui.ae2.SpatialAnchorAllLoaded", "Yükleniyor: %d yığın %d dünyada");

        // Item tooltips and recipe hints
        add("gui.ae2.MysteriousQuote", "\"Başkaları aracılığıyla kendimiz oluyoruz.\"");
        add("gui.ae2.NotSoMysteriousQuote", "\"Ne kadar yakın olursa olsun, o kadar uzak.\"");
        add("gui.tooltips.ae2.DoesntDespawn", "Bu öğe yok olmayacak.");

        add("gui.ae2.CanBeEnchanted", "Büyülenebilir");
        add("gui.ae2.IncreasedEnergyUseFromEnchants", "Büyüler enerji kullanımını artırır");
        add("gui.ae2.IntrinsicEnchant", "Her zaman en az %s var");
        add("gui.ae2.TankBucketCapacity", "En fazla %d kova depolayabilir");
        add("gui.ae2.TankAmount", "Miktar: %d");
        add("gui.ae2.TankCapacity", "Kapasite: %d");

        add("gui.ae2.Facade", "Cephe (%s)");
        add("gui.ae2.FacadeCrafting", "Cephe Üretimi");
        add("gui.ae2.PutAFluixBlock", "Buraya bir Fluiks Bloğu koyun");
        add("gui.ae2.PutAQuartzTool", "Buraya bir Kuvars silahı veya aracı koyun");

        add("gui.ae2.P2PAttunementEnergy", "Taşınabilir Enerji Deposu (örn. Piller)");
        add("gui.ae2.P2PAttunementFluid", "Taşınabilir Sıvı Deposu (örn. Tanklar, Kovalar)");
        add("gui.ae2.OCTunnel", "OpenComputers");
        add("gui.ae2.PressureTunnel", "Basınç");

        add("gui.ae2.InWorldCrafting", "AE2 In World Crafting");
        add("gui.ae2.CertusQuartzObtain",
                "Sertus Kuvars, meteorlarda bulunabilen veya normal Sertus Kuvars bloklarından üretilen çeşitli Tomurcuklanan Sertus Kuvars blokları tarafından yetiştirilir.");
        add("gui.ae2.inWorldCraftingPresses",
                "Crafting Presses, Gizemli Küp kırılarak elde edilir. Gizemli Küpler, dünya genelinde meteorların merkezinde bulunabilir. Bir meteor pusulası kullanarak yerleri tespit edilebilir.");
        add("gui.ae2.inWorldSingularity",
                "1 Adet Tekillik ve 1 Adet Ender Tozunu bırak ve öğelerin menzili içinde bir patlamaya neden ol.");
        add("gui.ae2.TransformTypeExplode", "Patlamak");
        add("gui.ae2.TransformTypeThrowInFluid", "%s içine atın");

        add("gui.ae2.OfSecondOutput", "%1$d%% İkincil Çıktı Şansı.");
        add("gui.ae2.NoSecondOutput", "İkincil Çıktı Yok");
        add("gui.ae2.MultipleOutputs", "%1$d%% ikinci çıktı, %2$d%% üçüncü çıktı.");

        // Chat and action bar messages
        add("chat.ae2.LoadedSettings", "Cihaz ayarları hafıza kartından yüklendi.");
        add("chat.ae2.SavedSettings", "Geçerli cihaz yapılandırması hafıza kartına kopyalandı.");
        add("chat.ae2.ResetSettings", "Yeni cihaz yapılandırması oluşturuldu ve hafıza kartına kopyalandı.");
        add("chat.ae2.SettingCleared", "Hafıza kartı temizlendi.");
        add("chat.ae2.InvalidMachine", "Uyumsuz bir cihazdan yapılandırma yüklenemedi.");
        add("chat.ae2.InvalidMachinePartiallyRestored", "Kısmen yüklenmiş yapılandırma: %s.");
        add("chat.ae2.MissingUpgrades", "Yükseltmeleri geri yüklemek için yeterli %s yok (eksik %s).");
        add("chat.ae2.MissingBlankPatterns", "Şablonları geri yüklemek için yeterli boş şablon yok (eksik %s).");
        add("gui.ae2.RestoredGenericSettingConfigInv", "envanter yapılandırma");
        add("gui.ae2.RestoredGenericSettingPriority", "öncelik");
        add("gui.ae2.RestoredGenericSettingSettings", "ayarlar");
        add("gui.ae2.RestoredGenericSettingUpgrades", "yükseltmeler");

        add("exported_setting.ae2.exported_config_inv", "Filtre");
        add("exported_setting.ae2.exported_custom_name", "Özel Ad");
        add("exported_setting.ae2.exported_level_emitter_value", "Seviye Verici Değeri");
        add("exported_setting.ae2.exported_p2p_frequency", "P2P Frekansı");
        add("exported_setting.ae2.exported_p2p_type", "P2P Türü");
        add("exported_setting.ae2.exported_patterns", "Şablonlar");
        add("exported_setting.ae2.exported_priority", "Öncelik");
        add("exported_setting.ae2.exported_push_direction", "İtiş Yönü");
        add("exported_setting.ae2.exported_settings", "Ayarlar");
        add("exported_setting.ae2.exported_upgrades", "Yükseltmeler");

        add("chat.ae2.MaxUpgradesInstalled", "Bu makinenin yükseltme kapasitesine ulaşılmış.");
        add("chat.ae2.MaxUpgradesOfTypeInstalled", "Bu türden daha fazla yükseltme kartı takılamaz.");
        add("chat.ae2.UnsupportedUpgrade", "Bu yükseltme bu makine tarafından desteklenmiyor.");
        add("chat.ae2.OnlyEmptyCellsCanBeDisassembled", "Sadece boş depolama hücreleri sökülebilir.");
        add("chat.ae2.ChestCannotReadStorageCell", "ME Sandığı depolama hücresini okuyamıyor.");
        add("chat.ae2.CraftingCpuBusy", "Bu zanaat CPU'su çok meşgul!");
        add("chat.ae2.AmmoDepleted", "Cephane Tükendi.");
        add("chat.ae2.isNowLocked", "Ekran şimdi Kilitli.");
        add("chat.ae2.isNowUnlocked", "Ekran şimdi Kilidi Açık.");
        add("chat.ae2.FacadePropertySelected", "Şimdi '%s' özelliği üzerinden dönüyor.");
        add("chat.ae2.FacadePropertyWrapped",
                "'%s'nin ilk değerine sarılır. Cepheye vurarak özellikleri değiştirebilirsiniz.");

        add("chat.ae2.DeviceNotLinked", "Cihaz bağlı değil.");
        add("chat.ae2.LinkedNetworkNotFound", "Bağlantılı ağ bulunamadı");
        add("chat.ae2.OutOfRange", "Kablosuz Menzilin Dışında.");
        add("chat.ae2.DeviceNotPowered", "Cihazın gücü düşük.");
        add("chat.ae2.MachineNotPowered", "Makine gücü yok.");
        add("chat.ae2.CommunicationError", "Ağ ile İletişim Hatası.");
        add("chat.ae2.UnknownHotkey", "Bilinmeyen Kısayol: ");
        add("ae2.permission_denied", "Bu alana erişim izniniz yok.");

        add("chat.ae2.NoSpatialIOLevel", "Mekansal I/O seviyesi eksik: %s");
        add("chat.ae2.NoSpatialIOPlots", "Mekansal I/O arazisi yok.");
        add("chat.ae2.NotInSpatialStorageLevel", "Mekansal depolama seviyesinde olmalısınız.");
        add("chat.ae2.NotStorageCell", "Depolama hücresi öğeleri depolama hücresi arayüzünü gerçekleştirmiyor!");
        add("chat.ae2.Plot", "Arazi");
        add("chat.ae2.PlotID", "Arsa ID");
        add("chat.ae2.PlotNotFound", "Arsa bulunamadı: %s");
        add("chat.ae2.PlotNotFoundForCurrentPosition", "Mevcut konum için arsa bulunamadı.");
        add("chat.ae2.ClickToShowDetails", "Detayları göster");
        add("chat.ae2.ClickToTeleport", "Araziye ışınlanmak için tıklayın");
        add("chat.ae2.Origin", "Menşei");
        add("chat.ae2.Size", "Boyut");
        add("chat.ae2.Owner", "Sahibi");
        add("chat.ae2.PlayerConnected", "%s [Bağlı]");
        add("chat.ae2.PlayerDisconnected", "%s [Bağlantı Kesildi]");
        add("chat.ae2.MinecraftProfile", "Minecraft profili (%s)");
        add("chat.ae2.UnknownAE2Player", "Bilinmeyen AE2 Oyuncusu (%s)");
        add("chat.ae2.Unknown", "Bilinmeyen");
        add("chat.ae2.RegionFile", "Bölge dosyası");
        add("chat.ae2.LastTransition", "Son Geçiş:");
        add("chat.ae2.LastTransitionUnknown", "Son Geçiş bilinmiyor");
        add("chat.ae2.NoLastTransition", "Bu arazi için bilinen son geçiş yok.");
        add("chat.ae2.Source", "Kaynak");
        add("chat.ae2.SourceLink", "%s - %s'den %s'ye");
        add("chat.ae2.When", "Ne zaman");

        add("chat.ae2.ChannelModeCurrent", "Mevcut kanal modu: %s");
        add("chat.ae2.ChannelModeSet", "Kanal modu %s olarak ayarlandı. Güncellenen ağlar: %s.");
        add("chat.ae2.CompassTestSection", "[y=%s-%s] Bölümü %s: %s");
        add("chat.ae2.TestWorldNotInCreativeMode", "Komut yalnızca yaratıcı modda kullanılabilir.");
        add("chat.ae2.TestWorldNotInSuperflat", "Bir test dünyası sadece Süperdüz dünyasında kurulabilir!");
        add("chat.ae2.TestWorldSetupComplete", "Test dünya kurulumu %s tamamlandı");
        add("chat.ae2.TestWorldSetupFailed", "Test dünya kurulumu başarısız oldu: %s");
        add("chat.ae2.SpecialThanks", "%s'ye özel teşekkürler");

        // Commands
        add("commands.ae2.usage",
                "Applied Energistics 2 tarafından sağlanan komutlar - bir liste için /ae2 list kullanın ve bir komut ile ilgili yardım için /ae2 help _____ kullanın.");
        add("commands.ae2.permissions", "Bu komutu çalıştırmak için yeterli izne sahip değilsiniz.");
        add("commands.ae2.ChunkLoggerOn", "Yığın Kaydı şimdi açık");
        add("commands.ae2.ChunkLoggerOff", "Yığın Kaydı şimdi kapalı");

        // Jade (block information)
        add("waila.ae2.DeviceOnline", "Cihaz Çevrimiçi");
        add("waila.ae2.DeviceOffline", "Cihaz Çevrimdışı");
        add("waila.ae2.DeviceMissingChannel", "Cihaz Kanal Eksik");
        add("waila.ae2.NetworkBooting", "Ağ Başlatılıyor");
        add("waila.ae2.Channels", "%1$d Kanal");
        add("waila.ae2.ChannelsOf", "%1$d / %2$d Kanal");
        add("waila.ae2.ErrorControllerConflict", "Hata: Kontrolör Çakışması");
        add("waila.ae2.ErrorNestedP2PTunnel", "Hata: İç İçe P2P Tüneli");
        add("waila.ae2.ErrorTooManyChannels", "Hata: Çok Fazla Kanal Bağlı");

        add("waila.ae2.P2PUnlinked", "Bağlı Değil");
        add("waila.ae2.P2PInputOneOutput", "Bağlı (Giriş Tarafı)");
        add("waila.ae2.P2PInputManyOutputs", "Bağlı (Giriş Tarafı) - %d Çıkışlı");
        add("waila.ae2.P2POutput", "Bağlı (Çıkış Tarafı)");
        add("waila.ae2.P2PFrequency", "Frekans: %s");
        add("waila.ae2.P2PMECarriedChannels", "Taşınan Kanallar: %d");

        add("waila.ae2.CraftingLockedByRedstoneSignal", "Redstone sinyali tarafından kilitli");
        add("waila.ae2.CraftingLockedByLackOfRedstoneSignal", "Redstone sinyali eksikliği nedeniyle kilitli");
        add("waila.ae2.CraftingLockedUntilPulse", "Kilit açmak için redstone darbesi bekleniyor");
        add("waila.ae2.CraftingLockedUntilResult", "Kilidin açılması için %s (%d) bekleniyor");

        add("waila.ae2.Charged", "%%%d şarjlı");
        add("waila.ae2.Stored", "Depolanan: %s / %s");
        add("waila.ae2.Contains", "İçerik: %s");
        add("waila.ae2.Crafting", "Üretiliyor: %s");
        add("waila.ae2.Showing", "Gösteriliyor");
        add("waila.ae2.Locked", "Kilitli");
        add("waila.ae2.Unlocked", "Kilidi Açılmış");
        add("waila.ae2.Suppressed", "Baskılandı");
        add("waila.ae2.EnchantedWith", "Büyülenmiş:");

        add("config.jade.plugin_ae2.charger", "AE2 Şarj Cihazı");
        add("config.jade.plugin_ae2.crafting_monitor", "AE2 Üretim Ekranı");
        add("config.jade.plugin_ae2.debug", "AE2 Hata Ayıklama Bilgisi");
        add("config.jade.plugin_ae2.grid_node_state", "AE2 Ağ Durumu");
        add("config.jade.plugin_ae2.part_icon", "AE2 Parça Simgesi");
        add("config.jade.plugin_ae2.part_mod_name", "AE2 Mod Adı");
        add("config.jade.plugin_ae2.part_name", "AE2 Parça Adı");
        add("config.jade.plugin_ae2.part_tooltip", "AE2 Parça İpucu");
        add("config.jade.plugin_ae2.pattern_provider", "AE2 Şablon Sağlayıcı");
        add("config.jade.plugin_ae2.power_storage", "AE2 Enerji Durumu");

        // The One Probe (block information)
        add("theoneprobe.ae2.device_online", "Cihaz Çevrimiçi");
        add("theoneprobe.ae2.device_offline", "Cihaz Çevrimdışı");
        add("theoneprobe.ae2.device_missing_channel", "Cihaz Kanal Eksik");
        add("theoneprobe.ae2.channels", "%1$d Kanallar");
        add("theoneprobe.ae2.channels_of", "%1$d / %2$d Kanallar");
        add("theoneprobe.ae2.nested_p2p_tunnel", "Hata: İç İçe P2P Tüneli");

        add("theoneprobe.ae2.p2p_unlinked", "Bağlı Değil");
        add("theoneprobe.ae2.p2p_input_one_output", "Bağlantılı (Giriş Tarafı)");
        add("theoneprobe.ae2.p2p_input_many_outputs", "Bağlı (Giriş Tarafı) - %d Çıkışlar");
        add("theoneprobe.ae2.p2p_output", "Bağlı (Çıkış Tarafı)");
        add("theoneprobe.ae2.p2p_frequency", "Frekans: %1$s");

        add("theoneprobe.ae2.stored_energy", "%1$d / %2$d");
        add("theoneprobe.ae2.contains", "İçerik");
        add("theoneprobe.ae2.crafting", "Üretiliyor: %1$s");
        add("theoneprobe.ae2.showing", "Gösteriliyor");
        add("theoneprobe.ae2.locked", "Kilitli");
        add("theoneprobe.ae2.unlocked", "Kilidi Açılmış");

        // JEI, REI and EMI (recipe viewers)
        add("ae2.emi_integration.category_charger", "Şarj Cihazı");
        add("ae2.emi_integration.category_condenser", "Yoğunlaştırıcı");
        add("ae2.emi_integration.category_entropy_manipulator", "Entropi Manipülatörü");
        add("ae2.emi_integration.category_inscriber", "Yazıcı");

        add("ae2.rei_jei_integration.transform_category", "Dünyada Dönüşüm");
        add("ae2.rei_jei_integration.submerge_in", "Daldırmak");
        add("ae2.rei_jei_integration.explosion", "Patlama");
        add("ae2.rei_jei_integration.consumed", "Tüketilen");
        add("ae2.rei_jei_integration.flowing_fluid_name", "%s (akar)");
        add("ae2.rei_jei_integration.right_click", "Sağ-Tıkla");
        add("ae2.rei_jei_integration.shift_right_click", "Shift+Sağ-Tıkla");

        add("ae2.rei_jei_integration.charger_required_power", "%d dönüş veya %d AE");
        add("ae2.rei_jei_integration.crank_description",
                "Crank'i bir şarj cihazına bağlayarak manuel olarak güç verin.");
        add("ae2.rei_jei_integration.entropy_manipulator_heat", "Isıt (%d AE)");
        add("ae2.rei_jei_integration.entropy_manipulator_cool", "Soğut (%d AE)");

        add("ae2.rei_jei_integration.p2p_tunnel_attunement", "P2P Tünel Uyarlaması");
        add("ae2.rei_jei_integration.p2p_api_attunement", "Şunlarla uyarlayın:");
        add("ae2.rei_jei_integration.p2p_tag_attunement", "Gösterilen herhangi bir öğe ile uyarlayın");

        add("ae2.rei_jei_integration.certus_quartz_growth", "Sertus Kuvarsı Büyümesi");
        add("ae2.rei_jei_integration.quartz_buds_grow_on_budding_quartz",
                "Kuvars tomurcukları, tomurcuklanan kuvars üzerinde büyür.");
        add("ae2.rei_jei_integration.buds_drop_dust_when_not_fully_grown",
                "Tam olarak büyümemiş kuvars tomurcuğu, toz düşürür.");
        add("ae2.rei_jei_integration.fully_grown_buds_drop_crystals",
                "Tamamen büyümüş kuvars tomurcuğu, kristal düşürür.");
        add("ae2.rei_jei_integration.fortune_applies", "Şans büyüklüdür uygulanır");
        add("ae2.rei_jei_integration.imperfect_budding_quartz_decays",
                "Kusursuz olmayan tomurcuklanan kuvars, tomurcuklar büyüdüğünde çürüme şansı vardır.");
        add("ae2.rei_jei_integration.decay_chance", "%d%% şans");
        add("ae2.rei_jei_integration.budding_quartz_decays_when_broken", "Kırıldığında tomurcuklanan kuvars çürür.");
        add("ae2.rei_jei_integration.silk_touch_prevents_decay_for_imperfect",
                "İpeksi dokunuş, kusurlu tomurcuklanan kuvarsın çürümesini engeller.");
        add("ae2.rei_jei_integration.spatial_io_never_causes_any_decay",
                "Mekansal I/O asla herhangi bir çürüme yapmaz.");
        add("ae2.rei_jei_integration.budding_quartz_creation_and_worldgen",
                "Meteorlar içinde ya da şarj edilmiş kuvarsı su içinde yeniden oluşturarak tomurcuklanan kuvarsı bulabilirsiniz.");
        add("ae2.rei_jei_integration.flawless_budding_quartz_description",
                "Kusursuz tomurcuklanan kuvars, tomurcuklar büyüdüğünde asla çürümez. Sadece meteorlar içinde bulunabilir.");
        add("ae2.rei_jei_integration.crystal_growth_accelerators_effect",
                "Güçlendirilmiş kristal büyüme hızlandırıcılar, bitişikteki tomurcuklanan kuvarsın büyümesini hızlandırır.");

        add("ae2.rei_jei_integration.encode_pattern", "Şablonu kodla");
        add("ae2.rei_jei_integration.move_items", "Öğeleri taşı");
        add("ae2.rei_jei_integration.has_encoded_ingredients", "Vurgulanan öğeler zaten üretilebilir");
        add("ae2.rei_jei_integration.missing_items", "Eksik öğeler atlanacak");
        add("ae2.rei_jei_integration.will_craft", "Mevcut olmayan öğeler üretilecek");
        add("ae2.rei_jei_integration.ctrl_click_to_craft", "CTRL + Tıkla ile mevcut olmayan öğeleri üret");
        add("ae2.rei_jei_integration.requires_processing_mode", "İşleme modunu gerektirir");
        add("ae2.rei_jei_integration.recipe_too_large", "Tarif 3x3'ten büyük");
        add("ae2.rei_jei_integration.incompatible_recipe", "Uyumsuz tarif");
        add("ae2.rei_jei_integration.missing_id", "Tarif tanımlanamıyor");
        add("ae2.rei_jei_integration.no_items", "Uygun öğe bulunamadı");
        add("ae2.rei_jei_integration.no_output", "Tarifte çıktı yok");

        // Advancements
        add("achievement.ae2.Root", "Applied Energistics");
        add("achievement.ae2.Root.desc", "Bir sandık yetmediğinde. AE2 maceranıza başlamak için Bakır edinin.");
        add("achievement.ae2.Compass", "Meteor Avcısı");
        add("achievement.ae2.Compass.desc", "Bir Meteor Pusulası Üret");
        add("achievement.ae2.Presses", "Bilinmeyen Teknoloji");
        add("achievement.ae2.Presses.desc", "Tüm İşlemci Baskılarını Bul");
        add("achievement.ae2.Charger", "Şarj Zamanı!");
        add("achievement.ae2.Charger.desc", "Bir Şarj Cihazı Üret");
        add("achievement.ae2.ChargedQuartz", "Şok Edici");
        add("achievement.ae2.ChargedQuartz.desc", "Kuvars'ı Bir Şarj Cihazı ile Şarj Et");
        add("achievement.ae2.Fluix", "Doğal Olmayan");
        add("achievement.ae2.Fluix.desc", "Fluix Kristalleri Oluştur");
        add("achievement.ae2.CrystalGrowthAccelerator", "Hızlandırıcı Bir Yetersizliktir");
        add("achievement.ae2.CrystalGrowthAccelerator.desc", "Bir Kristal Büyüme Hızlandırıcı Üret");

        add("achievement.ae2.GlassCable", "Fluix Enerji Bağlantısı");
        add("achievement.ae2.GlassCable.desc", "ME Cam Kablo Üret");
        add("achievement.ae2.Facade", "Ağ Estetiği");
        add("achievement.ae2.Facade.desc", "Bir Kablo Cephesi Üret");
        add("achievement.ae2.Controller", "Ağ Anahtarlama Merkezi");
        add("achievement.ae2.Controller.desc", "Bir Kontrol Cihazı Üret");
        add("achievement.ae2.Networking1", "Ağ Çırağı");
        add("achievement.ae2.Networking1.desc", "Bir ağ üzerinde cihazlar kullanarak 8 kanala ulaş.");
        add("achievement.ae2.Networking2", "Ağ Mühendisi");
        add("achievement.ae2.Networking2.desc", "Bir ağ üzerinde cihazlar kullanarak 128 kanala ulaş.");
        add("achievement.ae2.Networking3", "Ağ Yöneticisi");
        add("achievement.ae2.Networking3.desc", "Bir ağ üzerinde cihazlar kullanarak 2048 kanala ulaş.");
        add("achievement.ae2.NetworkTool", "Ağ Tanılama");
        add("achievement.ae2.NetworkTool.desc", "Bir Ağ Aracı Üret");
        add("achievement.ae2.P2P", "Nokta Nokta Ağ");
        add("achievement.ae2.P2P.desc", "Bir P2P Tüneli Üret");
        add("achievement.ae2.QNB", "Kuantum Tünelleme");
        add("achievement.ae2.QNB.desc", "Bir Kuantum Bağlantısı Üret");
        add("achievement.ae2.Recursive", "Özyinelemeli Ağ");
        add("achievement.ae2.Recursive.desc", "Bir Arayüze, Depolama Veriyolu Yerleştirin.");

        add("achievement.ae2.StorageCell", "Sandıklardan Daha İyi");
        add("achievement.ae2.StorageCell.desc", "Depolama Hücresi Üret");
        add("achievement.ae2.PortableCell", "Depo Göçebesi");
        add("achievement.ae2.PortableCell.desc", "Taşınabilir Hücre Üret");
        add("achievement.ae2.StorageBus", "Sınırsız Potansiyel");
        add("achievement.ae2.StorageBus.desc", "Bir Depolama Veriyolu Üret");
        add("achievement.ae2.IOPort", "Depolama Hücresi Değişimi");
        add("achievement.ae2.IOPort.desc", "Bir GÇ Bağlantı Noktası Üret");
        add("achievement.ae2.SpatialIO", "Mekansal Koordinasyon");
        add("achievement.ae2.SpatialIO.desc", "Bir Mekansal GÇ Bağlantı Noktası Üret");
        add("achievement.ae2.SpatialIOExplorer", "Cesurca Gitmek");
        add("achievement.ae2.SpatialIOExplorer.desc", "Mekansal bir depolama hücresine kaydedilin");

        add("achievement.ae2.CraftingTerminal", "(Çok) Daha Büyük Bir Masa");
        add("achievement.ae2.CraftingTerminal.desc", "Bir Zanaat Terminali Üret");
        add("achievement.ae2.PatternTerminal", "Üretim Ustası");
        add("achievement.ae2.PatternTerminal.desc", "Bir Şablon Kodlama Terminali Üret");
        add("achievement.ae2.CraftingCPU", "Yeni Nesil Zanaat");
        add("achievement.ae2.CraftingCPU.desc", "Bir Zanaat Ünitesi Üret");

        // Key bindings
        add("key.ae2.category", "Applied Energistics 2");
        add("key.ae2.guide", "Öğeler için Kılavuzu Aç");
        add("key.ae2.wireless_terminal", "Kablosuz Terminali Aç");
        add("key.ae2.portable_item_cell", "Taşınabilir Öğe Hücresini Aç");
        add("key.ae2.portable_fluid_cell", "Taşınabilir Sıvı Hücresini Aç");
        add("key.ae2.part_placement_opposite", "Parçaları Karşı Tarafa Yerleştirin");
        add("key.ae2.mouse_wheel_item_modifier", "Fare Tekerleği Eşyaları için Değiştirici");
        add("key.toggle_focus.desc", "Arama kutusu odağını değiştir");

        // Entities, dimension, deaths and statistics
        add("entity.ae2.tiny_tnt_primed", "Mini TNT Hazır");
        add("entity.minecraft.villager.ae2.fluix_researcher", "Fluix Araştırmacısı");

        add("biome.ae2.spatial_storage", "Mekansal Depolama");
        add("dimension.ae2.spatial_storage", "Mekansal Depolama");

        add("death.attack.matter_cannon", "%1$s, %2$s tarafından vuruldu");
        add("death.attack.matter_cannon.item", "%1$s, %2$s tarafından %3$s kullanılarak vuruldu");

        add("stat.ae2.items_inserted", "ME Deposu'na eklenen öğeler");
        add("stat.ae2.items_extracted", "ME Deposu'ndan çıkarılan öğeler");
    }
}
