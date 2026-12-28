package appeng.datagen.providers.localization.languages;

import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.datagen.providers.localization.AE2LanguageOrder;
import appeng.datagen.providers.localization.OrderedLanguageProvider;

public class FrenchLanguageProvider extends OrderedLanguageProvider {
    public FrenchLanguageProvider(PackOutput output) {
        super(output, AppEng.MOD_ID, "fr_fr", AE2LanguageOrder.ORDER);
    }

    @Override
    protected void addTranslations() {
        // Creative tabs
        add("gui.ae2.CreativeTab", "Applied Energistics 2");
        add("gui.ae2.CreativeTabFacades", "Façades Applied Energistics 2");

        // Materials
        add("item.ae2.certus_quartz_crystal", "Cristal de Quartz Certus");
        add("item.ae2.charged_certus_quartz_crystal", "Cristal de Quartz Certus chargé");
        add("item.ae2.certus_quartz_dust", "Poussière de Quartz Certus");

        add("item.ae2.fluix_crystal", "Cristal de Fluix");
        add("item.ae2.fluix_dust", "Poussière de Fluix");
        add("item.ae2.fluix_pearl", "Perle de Fluix");

        add("item.ae2.silicon", "Silicone");
        add("item.ae2.sky_dust", "Poussière de pierre du ciel");
        add("item.ae2.ender_dust", "Poussière de l'Ender");

        add("item.ae2.matter_ball", "Bille de matière");
        add("item.ae2.singularity", "Singularité");
        add("item.ae2.quantum_entangled_singularity", "Singularité quantique intriquée");

        add("item.ae2.formation_core", "Noyau de formation");
        add("item.ae2.annihilation_core", "Noyau d'annihilation");
        add("item.ae2.wireless_receiver", "Récepteur sans-fil");
        add("item.ae2.wireless_booster", "Boosteur de signal");

        // Inscriber presses, printed circuits and processors
        add("item.ae2.silicon_press", "Matrice de presse de silicone");
        add("item.ae2.logic_processor_press", "Matrice de presse de logique");
        add("item.ae2.calculation_processor_press", "Matrice de presse de calcul");
        add("item.ae2.engineering_processor_press", "Matrice de presse d'ingénierie");
        add("item.ae2.name_press", "Matrice de presse de nommage");

        add("item.ae2.printed_silicon", "Silicone imprimé");
        add("item.ae2.printed_logic_processor", "Circuit imprimé de logique");
        add("item.ae2.printed_calculation_processor", "Circuit imprimé de calcul");
        add("item.ae2.printed_engineering_processor", "Circuit imprimé d'ingénierie");

        add("item.ae2.logic_processor", "Processeur logique");
        add("item.ae2.calculation_processor", "Processeur de calcul");
        add("item.ae2.engineering_processor", "Processeur d'ingénierie");

        // Cables
        add("item.ae2.quartz_fiber", "Fibre de Quartz");
        add("item.ae2.cable_anchor", "Ancre de câble");
        add("item.ae2.facade", "Façade de câble");
        add("block.ae2.cable_bus", "Câble et/ou bus AE2");

        add("item.ae2.fluix_glass_cable", "Câble de verre ME en fluix");
        add("item.ae2.black_glass_cable", "Câble de verre ME noir");
        add("item.ae2.blue_glass_cable", "Câble de verre ME bleu");
        add("item.ae2.brown_glass_cable", "Câble de verre ME marron");
        add("item.ae2.cyan_glass_cable", "Câble de verre ME cyan");
        add("item.ae2.gray_glass_cable", "Câble de verre ME gris");
        add("item.ae2.green_glass_cable", "Câble de verre ME vert");
        add("item.ae2.light_blue_glass_cable", "Câble de verre ME bleu clair");
        add("item.ae2.light_gray_glass_cable", "Câble de verre ME gris clair");
        add("item.ae2.lime_glass_cable", "Câble de verre ME vert citron");
        add("item.ae2.magenta_glass_cable", "Câble de verre ME magenta");
        add("item.ae2.orange_glass_cable", "Câble de verre ME orange");
        add("item.ae2.pink_glass_cable", "Câble de verre ME rose");
        add("item.ae2.purple_glass_cable", "Câble de verre ME violet");
        add("item.ae2.red_glass_cable", "Câble de verre ME rouge");
        add("item.ae2.white_glass_cable", "Câble de verre ME blanc");
        add("item.ae2.yellow_glass_cable", "Câble de verre ME jaune");

        add("item.ae2.fluix_covered_cable", "Câble couvert ME en fluix");
        add("item.ae2.black_covered_cable", "Câble couvert ME noir");
        add("item.ae2.blue_covered_cable", "Câble couvert ME bleu");
        add("item.ae2.brown_covered_cable", "Câble couvert ME marron");
        add("item.ae2.cyan_covered_cable", "Câble couvert ME cyan");
        add("item.ae2.gray_covered_cable", "Câble couvert ME gris");
        add("item.ae2.green_covered_cable", "Câble couvert ME vert");
        add("item.ae2.light_blue_covered_cable", "Câble couvert ME bleu clair");
        add("item.ae2.light_gray_covered_cable", "Câble couvert ME gris clair");
        add("item.ae2.lime_covered_cable", "Câble couvert ME vert citron");
        add("item.ae2.magenta_covered_cable", "Câble couvert ME magenta");
        add("item.ae2.orange_covered_cable", "Câble couvert ME orange");
        add("item.ae2.pink_covered_cable", "Câble couvert ME rose");
        add("item.ae2.purple_covered_cable", "Câble couvert ME violet");
        add("item.ae2.red_covered_cable", "Câble couvert ME rouge");
        add("item.ae2.white_covered_cable", "Câble couvert ME blanc");
        add("item.ae2.yellow_covered_cable", "Câble couvert ME jaune");

        add("item.ae2.fluix_smart_cable", "Câble intelligent ME en fluix");
        add("item.ae2.black_smart_cable", "Câble intelligent ME noir");
        add("item.ae2.blue_smart_cable", "Câble intelligent ME bleu");
        add("item.ae2.brown_smart_cable", "Câble intelligent ME marron");
        add("item.ae2.cyan_smart_cable", "Câble intelligent ME cyan");
        add("item.ae2.gray_smart_cable", "Câble intelligent ME gris");
        add("item.ae2.green_smart_cable", "Câble intelligent ME vert");
        add("item.ae2.light_blue_smart_cable", "Câble intelligent ME bleu clair");
        add("item.ae2.light_gray_smart_cable", "Câble intelligent ME gris clair");
        add("item.ae2.lime_smart_cable", "Câble intelligent ME vert citron");
        add("item.ae2.magenta_smart_cable", "Câble intelligent ME magenta");
        add("item.ae2.orange_smart_cable", "Câble intelligent ME orange");
        add("item.ae2.pink_smart_cable", "Câble intelligent ME rose");
        add("item.ae2.purple_smart_cable", "Câble intelligent ME violet");
        add("item.ae2.red_smart_cable", "Câble intelligent ME rouge");
        add("item.ae2.white_smart_cable", "Câble intelligent ME blanc");
        add("item.ae2.yellow_smart_cable", "Câble intelligent ME jaune");

        add("item.ae2.fluix_covered_dense_cable", "Câble Fluix dense ME couvert");
        add("item.ae2.black_covered_dense_cable", "Câble dense ME couvert noir");
        add("item.ae2.blue_covered_dense_cable", "Câble dense ME couvert bleu");
        add("item.ae2.brown_covered_dense_cable", "Câble dense ME couvert marron");
        add("item.ae2.cyan_covered_dense_cable", "Câble dense ME couvert cyan");
        add("item.ae2.gray_covered_dense_cable", "Câble dense ME couvert gris");
        add("item.ae2.green_covered_dense_cable", "Câble dense ME couvert vert");
        add("item.ae2.light_blue_covered_dense_cable", "Câble dense ME couvert bleu clair");
        add("item.ae2.light_gray_covered_dense_cable", "Câble dense ME couvert gris clair");
        add("item.ae2.lime_covered_dense_cable", "Câble dense ME couvert vert citron");
        add("item.ae2.magenta_covered_dense_cable", "Câble dense ME couvert magenta");
        add("item.ae2.orange_covered_dense_cable", "Câble dense ME couvert orange");
        add("item.ae2.pink_covered_dense_cable", "Câble dense ME couvert rose");
        add("item.ae2.purple_covered_dense_cable", "Câble dense ME couvert violet");
        add("item.ae2.red_covered_dense_cable", "Câble dense ME couvert rouge");
        add("item.ae2.white_covered_dense_cable", "Câble dense ME couvert blanc");
        add("item.ae2.yellow_covered_dense_cable", "Câble dense ME couvert jaune");

        add("item.ae2.fluix_smart_dense_cable", "Câble dense ME en fluix");
        add("item.ae2.black_smart_dense_cable", "Câble dense ME noir");
        add("item.ae2.blue_smart_dense_cable", "Câble dense ME bleu");
        add("item.ae2.brown_smart_dense_cable", "Câble dense ME marron");
        add("item.ae2.cyan_smart_dense_cable", "Câble dense ME cyan");
        add("item.ae2.gray_smart_dense_cable", "Câble dense ME gris");
        add("item.ae2.green_smart_dense_cable", "Câble dense ME vert");
        add("item.ae2.light_blue_smart_dense_cable", "Câble dense ME bleu clair");
        add("item.ae2.light_gray_smart_dense_cable", "Câble dense ME gris clair");
        add("item.ae2.lime_smart_dense_cable", "Câble dense ME vert citron");
        add("item.ae2.magenta_smart_dense_cable", "Câble dense ME magenta");
        add("item.ae2.orange_smart_dense_cable", "Câble dense ME orange");
        add("item.ae2.pink_smart_dense_cable", "Câble dense ME rose");
        add("item.ae2.purple_smart_dense_cable", "Câble dense ME violet");
        add("item.ae2.red_smart_dense_cable", "Câble dense ME rouge");
        add("item.ae2.white_smart_dense_cable", "Câble dense ME blanc");
        add("item.ae2.yellow_smart_dense_cable", "Câble dense ME jaune");

        // Cable parts
        add("item.ae2.cable_energy_acceptor", "Acceptateur énergétique");
        add("item.ae2.cable_interface", "Interface ME");
        add("item.ae2.cable_pattern_provider", "Fournisseur de patrons AE2");

        add("item.ae2.import_bus", "Bus d'import ME");
        add("item.ae2.export_bus", "Bus d'export ME");
        add("item.ae2.storage_bus", "Bus de stockage ME");
        add("item.ae2.toggle_bus", "Bus levier ME");
        add("item.ae2.inverted_toggle_bus", "Bus levier inversé ME");

        add("item.ae2.formation_plane", "Plan de matérialisation ME");
        add("item.ae2.annihilation_plane", "Plan de dématérialisation ME");

        add("item.ae2.level_emitter", "Emetteur de niveau ME");
        add("item.ae2.energy_level_emitter", "Émetteur de niveau d'énergie ME");

        add("item.ae2.monitor", "Panneau illuminé éclairé");
        add("item.ae2.semi_dark_monitor", "Panneau illuminé");
        add("item.ae2.dark_monitor", "Panneau illuminé sombre");
        add("item.ae2.storage_monitor", "Moniteur de stockage ME");
        add("item.ae2.conversion_monitor", "Moniteur de conversion ME");

        add("item.ae2.terminal", "Terminal ME");
        add("item.ae2.crafting_terminal", "Terminal de fabrication ME");
        add("item.ae2.pattern_encoding_terminal", "Terminal de modèles ME");
        add("item.ae2.pattern_access_terminal", "Terminal ME d'accès aux patrons");

        add("item.ae2.me_p2p_tunnel", "Tunnel ME P2P");
        add("item.ae2.item_p2p_tunnel", "Tunnel d'objet P2P");
        add("item.ae2.fluid_p2p_tunnel", "Tunnel de fluide P2P");
        add("item.ae2.fe_p2p_tunnel", "Tunnel de FE P2P");
        add("item.ae2.redstone_p2p_tunnel", "Tunnel de redstone P2P");
        add("item.ae2.light_p2p_tunnel", "Tunnel de lumière P2P");

        // Network blocks
        add("block.ae2.controller", "Contrôleur ME");
        add("block.ae2.drive", "Range-disque ME");
        add("block.ae2.chest", "Coffre ME");
        add("block.ae2.interface", "Interface ME");
        add("block.ae2.pattern_provider", "Fournisseur de pattern ME");
        add("block.ae2.io_port", "Port d'E/S ME");
        add("block.ae2.wireless_access_point", "Point d'accès sans-fil ME");

        add("block.ae2.quantum_ring", "Anneau quantique ME");
        add("block.ae2.quantum_link", "Chambre de lien quantique ME");

        add("block.ae2.spatial_pylon", "Pilier spatial");
        add("block.ae2.spatial_io_port", "Port d'E/S spatial");
        add("block.ae2.spatial_anchor", "Ancre spatiale");

        add("block.ae2.energy_acceptor", "Acceptateur énergétique");
        add("block.ae2.energy_cell", "Cellule énergétique");
        add("block.ae2.dense_energy_cell", "Cellule énergétique dense");
        add("block.ae2.creative_energy_cell", "Cellule énergétique en créatif");
        add("block.ae2.vibration_chamber", "Chambre de vibration");
        add("block.ae2.crystal_resonance_generator", "Générateur de résonance de cristal");

        // Crafting CPU blocks
        add("block.ae2.crafting_unit", "Unité de fabrication");
        add("block.ae2.crafting_accelerator", "Unité de co-traitement");
        add("block.ae2.crafting_monitor", "Moniteur de fabrication");
        add("block.ae2.matrix_frame", "Cadre de la matrice");

        add("block.ae2.1k_crafting_storage", "Disque 1k pour la fabrication");
        add("block.ae2.4k_crafting_storage", "Disque 4k pour la fabrication");
        add("block.ae2.16k_crafting_storage", "Disque 16k pour la fabrication");
        add("block.ae2.64k_crafting_storage", "Disque 64k pour la fabrication");
        add("block.ae2.256k_crafting_storage", "Disque 256k pour la fabrication");

        // Machines
        add("block.ae2.inscriber", "Presse");
        add("block.ae2.charger", "Chargeur");
        add("block.ae2.crank", "Manivelle en bois");
        add("block.ae2.molecular_assembler", "Assembleur moléculaire");
        add("block.ae2.growth_accelerator", "Accélérateur de croissance");
        add("block.ae2.condenser", "Condenseur de matière");
        add("block.ae2.cell_workbench", "Etabli de cellules");

        // Storage components and cells
        add("item.ae2.cell_component_1k", "Composant de stockage ME 1k");
        add("item.ae2.cell_component_4k", "Composant de stockage ME 4k");
        add("item.ae2.cell_component_16k", "Composant de stockage ME 16k");
        add("item.ae2.cell_component_64k", "Composant de stockage ME 64k");
        add("item.ae2.cell_component_256k", "Composant de stockage ME 256k");

        add("item.ae2.item_cell_housing", "Boîtier de stockage ME");
        add("item.ae2.item_storage_cell_1k", "Disque de stockage 1k");
        add("item.ae2.item_storage_cell_4k", "Disque de stockage 4k");
        add("item.ae2.item_storage_cell_16k", "Disque de stockage 16k");
        add("item.ae2.item_storage_cell_64k", "Disque de stockage 64k");
        add("item.ae2.item_storage_cell_256k", "Disque de stockage 256k");

        add("item.ae2.fluid_cell_housing", "Boîtier de cellule de fluide ME");
        add("item.ae2.fluid_storage_cell_1k", "Disque de stockage de fluide 1k");
        add("item.ae2.fluid_storage_cell_4k", "Disque de stockage de fluide 4k");
        add("item.ae2.fluid_storage_cell_16k", "Disque de stockage de fluide 16k");
        add("item.ae2.fluid_storage_cell_64k", "Disque de stockage de fluide 64k");
        add("item.ae2.fluid_storage_cell_256k", "Disque de stockage de fluide 256k");

        add("item.ae2.portable_item_cell_1k", "Disque portable");
        add("item.ae2.portable_item_cell_4k", "Disque portable 4k");
        add("item.ae2.portable_item_cell_16k", "Disque portable 16k");
        add("item.ae2.portable_item_cell_64k", "Disque portable 64k");
        add("item.ae2.portable_item_cell_256k", "Disque portable 256k");

        add("item.ae2.portable_fluid_cell_1k", "Disque de fluide portable 1k");
        add("item.ae2.portable_fluid_cell_4k", "Disque de fluide portable 4k");
        add("item.ae2.portable_fluid_cell_16k", "Disque de fluide portable 16k");
        add("item.ae2.portable_fluid_cell_64k", "Disque de fluide portable 64k");
        add("item.ae2.portable_fluid_cell_256k", "Disque de fluide portable 256k");

        add("item.ae2.spatial_cell_component_2", "Composant spatial 2³");
        add("item.ae2.spatial_cell_component_16", "Composant spatial 16³");
        add("item.ae2.spatial_cell_component_128", "Composant spatial 128³");
        add("item.ae2.spatial_storage_cell_2", "Disque spatial de 2³");
        add("item.ae2.spatial_storage_cell_16", "Disque spatial de 16³");
        add("item.ae2.spatial_storage_cell_128", "Disque spatial de 128³");

        add("item.ae2.creative_storage_cell", "Cellule de stockage Creative ME");
        add("item.ae2.view_cell", "Cellule de visualisation");

        // Upgrade cards
        add("item.ae2.basic_card", "Carte basique");
        add("item.ae2.advanced_card", "Carte avancée");

        add("item.ae2.redstone_card", "Carte de Redstone");
        add("item.ae2.capacity_card", "Carte de capacité");
        add("item.ae2.void_card", "Carte de destruction de débordement");
        add("item.ae2.fuzzy_card", "Carte brouillonne");
        add("item.ae2.speed_card", "Carte d'accélération");
        add("item.ae2.inverter_card", "Carte d'inversion");
        add("item.ae2.crafting_card", "Carte de fabrication");
        add("item.ae2.equal_distribution_card", "Carte de distribution égale");
        add("item.ae2.energy_card", "Carte d'énergie");

        // Patterns
        add("item.ae2.blank_pattern", "Modèle vide");
        add("item.ae2.crafting_pattern", "Modèle de fabrication");
        add("item.ae2.processing_pattern", "Modèle de traitement");
        add("item.ae2.smithing_table_pattern", "Patron de table de forge");
        add("item.ae2.stonecutting_pattern", "Schéma de tailleur de pierre");

        // Tools
        add("item.ae2.guide", "Guide");
        add("item.ae2.meteorite_compass", "Boussole à météorite");
        add("item.ae2.memory_card", "Carte mémoire");
        add("item.ae2.network_tool", "Outil de réseau");

        add("item.ae2.wireless_terminal", "Terminal sans-fil");
        add("item.ae2.wireless_crafting_terminal", "Terminal de fabrication sans fil");

        add("item.ae2.charged_staff", "Bâton chargé");
        add("item.ae2.entropy_manipulator", "Manipulateur entropique");
        add("item.ae2.color_applicator", "Applicateur de couleur");
        add("item.ae2.matter_cannon", "Cannon à matière");

        add("item.ae2.certus_quartz_wrench", "Clef en Quartz Certus");
        add("item.ae2.certus_quartz_cutting_knife", "Couteau en Quartz Certus");
        add("item.ae2.certus_quartz_sword", "Epée en Quartz Certus");
        add("item.ae2.certus_quartz_shovel", "Pelle en Quartz Certus");
        add("item.ae2.certus_quartz_pickaxe", "Pioche en Quartz Certus");
        add("item.ae2.certus_quartz_axe", "Hache en Quartz Certus");
        add("item.ae2.certus_quartz_hoe", "Houe en Quartz Certus");

        add("item.ae2.nether_quartz_wrench", "Clef en Quartz du Nether");
        add("item.ae2.nether_quartz_cutting_knife", "Couteau en Quartz du Nether");
        add("item.ae2.nether_quartz_sword", "Epée en Quartz du Nether");
        add("item.ae2.nether_quartz_shovel", "Pelle en Quartz du Nether");
        add("item.ae2.nether_quartz_pickaxe", "Pioche en Quartz du Nether");
        add("item.ae2.nether_quartz_axe", "Hache en Quartz du Nether");
        add("item.ae2.nether_quartz_hoe", "Houe en Quartz du Nether");

        add("item.ae2.fluix_upgrade_smithing_template", "Amélioration en Fluix");
        add("item.ae2.fluix_sword", "Épée en Fluix");
        add("item.ae2.fluix_shovel", "Pelle en Fluix");
        add("item.ae2.fluix_pickaxe", "Pioche en Fluix");
        add("item.ae2.fluix_axe", "Hache en Fluix");
        add("item.ae2.fluix_hoe", "Houe en Fluix");

        // Paint balls
        add("item.ae2.black_paint_ball", "Bille de peinture noire");
        add("item.ae2.blue_paint_ball", "Bille de peinture bleue");
        add("item.ae2.brown_paint_ball", "Bille de peinture marron");
        add("item.ae2.cyan_paint_ball", "Bille de peinture cyan");
        add("item.ae2.gray_paint_ball", "Bille de peinture grise");
        add("item.ae2.green_paint_ball", "Bille de peinture verte");
        add("item.ae2.light_blue_paint_ball", "Bille de peinture bleu clair");
        add("item.ae2.light_gray_paint_ball", "Bille de peinture grise clair");
        add("item.ae2.lime_paint_ball", "Bille de peinture verte citron");
        add("item.ae2.magenta_paint_ball", "Bille de peinture magenta");
        add("item.ae2.orange_paint_ball", "Bille de peinture orange");
        add("item.ae2.pink_paint_ball", "Bille de peinture rose");
        add("item.ae2.purple_paint_ball", "Bille de peinture violette");
        add("item.ae2.red_paint_ball", "Bille de peinture rouge");
        add("item.ae2.white_paint_ball", "Bille de peinture blanche");
        add("item.ae2.yellow_paint_ball", "Bille de peinture jaune");

        add("item.ae2.black_lumen_paint_ball", "Bille de peinture lumineuse noire");
        add("item.ae2.blue_lumen_paint_ball", "Bille de peinture lumineuse bleue");
        add("item.ae2.brown_lumen_paint_ball", "Bille de peinture lumineuse marron");
        add("item.ae2.cyan_lumen_paint_ball", "Bille de peinture lumineuse cyan");
        add("item.ae2.gray_lumen_paint_ball", "Bille de peinture lumineuse grise");
        add("item.ae2.green_lumen_paint_ball", "Bille de peinture lumineuse verte");
        add("item.ae2.light_blue_lumen_paint_ball", "Bille de peinture lumineuse bleu clair");
        add("item.ae2.light_gray_lumen_paint_ball", "Bille de peinture lumineuse grise clair");
        add("item.ae2.lime_lumen_paint_ball", "Bille de peinture lumineuse verte citron");
        add("item.ae2.magenta_lumen_paint_ball", "Bille de peinture lumineuse magenta");
        add("item.ae2.orange_lumen_paint_ball", "Bille de peinture lumineuse orange");
        add("item.ae2.pink_lumen_paint_ball", "Bille de peinture lumineuse rose");
        add("item.ae2.purple_lumen_paint_ball", "Bille de peinture lumineuse violette");
        add("item.ae2.red_lumen_paint_ball", "Bille de peinture lumineuse rouge");
        add("item.ae2.white_lumen_paint_ball", "Bille de peinture lumineuse blanche");
        add("item.ae2.yellow_lumen_paint_ball", "Bille de peinture lumineuse jaune");

        // World blocks
        add("block.ae2.flawless_budding_quartz", "Quartz Certus à bourgeons impeccable");
        add("block.ae2.flawed_budding_quartz", "Quartz Certus à bourgeons défectueux");
        add("block.ae2.chipped_budding_quartz", "Druse de quartz Certus ébréchée");
        add("block.ae2.damaged_budding_quartz", "Quartz Certus à bourgeons endommagé");

        add("block.ae2.small_quartz_bud", "Petit bourgeon de Certus Quartz");
        add("block.ae2.medium_quartz_bud", "Bourgeon moyen de Certus Quartz");
        add("block.ae2.large_quartz_bud", "Grand bourgeon de Certus Quartz");
        add("block.ae2.quartz_cluster", "Amas de Certus Quartz");

        add("block.ae2.mysterious_cube", "Cube Mystérieux");
        add("block.ae2.not_so_mysterious_cube", "Cube pas si mystérieux");
        add("block.ae2.sky_stone_chest", "Coffre de pierre de ciel");
        add("block.ae2.smooth_sky_stone_chest", "Coffre de bloc en pierre de ciel");
        add("block.ae2.sky_stone_tank", "Réservoir en Sky stone");

        add("block.ae2.quartz_fixture", "Quartz chargé à accrocher");
        add("block.ae2.light_detector", "Détecteur de lumière à accrocher");
        add("block.ae2.tiny_tnt", "Minuscule TNT");
        add("block.ae2.paint", "Peinture");

        // Building blocks
        add("block.ae2.quartz_glass", "Verre de Quartz");
        add("block.ae2.quartz_vibrant_glass", "Verre de Quartz vibrant");

        add("block.ae2.fluix_block", "Bloc de Fluix");
        add("block.ae2.fluix_slab", "Dalle de Fluix");
        add("block.ae2.fluix_stairs", "Escaliers de Fluix");
        add("block.ae2.fluix_wall", "Mur de Fluix");

        add("block.ae2.quartz_block", "Bloc de Quartz Certus");
        add("block.ae2.quartz_slab", "Dalle de Certus Quartz");
        add("block.ae2.quartz_stairs", "Escalier de Certus Quartz");
        add("block.ae2.quartz_wall", "Mur de Certus Quartz");

        add("block.ae2.cut_quartz_block", "Bloc de Quartz Certus ciselé");
        add("block.ae2.cut_quartz_slab", "Dalle de Certus Quartz ciselé");
        add("block.ae2.cut_quartz_stairs", "Escalier de Certus Quartz ciselé");
        add("block.ae2.cut_quartz_wall", "Mur de Certus Quartz ciselé");

        add("block.ae2.smooth_quartz_block", "Bloc de Certus Quartz lisse");
        add("block.ae2.smooth_quartz_slab", "Dalle de Certus Quartz lisse");
        add("block.ae2.smooth_quartz_stairs", "Escalier de Certus Quartz lisse");
        add("block.ae2.smooth_quartz_wall", "Mur de Certus Quartz lisse");

        add("block.ae2.quartz_bricks", "Briques de Certus Quartz");
        add("block.ae2.quartz_brick_slab", "Dalle de brique de Certus Quartz");
        add("block.ae2.quartz_brick_stairs", "Escaliers en brique de Certus Quartz");
        add("block.ae2.quartz_brick_wall", "Mur en brique de Certus Quartz");

        add("block.ae2.chiseled_quartz_block", "Bloc de Quartz Certus ciselé");
        add("block.ae2.chiseled_quartz_slab", "Dalle de Certus Quartz ciselé");
        add("block.ae2.chiseled_quartz_stairs", "Escalier de Quartz Certus ciselé");
        add("block.ae2.chiseled_quartz_wall", "Mur de Quartz Certus ciselé");

        add("block.ae2.quartz_pillar", "Pilier de Quartz Certus");
        add("block.ae2.quartz_pillar_slab", "Dalle de pilier de Certus Quartz");
        add("block.ae2.quartz_pillar_stairs", "Escaliers de pilier en Certus Quartz");
        add("block.ae2.quartz_pillar_wall", "Mur de pilier en Certus Quartz");

        add("block.ae2.sky_stone_block", "Pierre de ciel");
        add("block.ae2.sky_stone_slab", "Dalle de pierre de ciel");
        add("block.ae2.sky_stone_stairs", "Escaliers en Sky Stone");
        add("block.ae2.sky_stone_wall", "Mur en Sky Stone");

        add("block.ae2.smooth_sky_stone_block", "Bloc en pierre de ciel");
        add("block.ae2.smooth_sky_stone_slab", "Dalle de bloc en pierre de ciel");
        add("block.ae2.smooth_sky_stone_stairs", "Escaliers de bloc en pierre de ciel");
        add("block.ae2.smooth_sky_stone_wall", "Mur de bloc en pierre de ciel");

        add("block.ae2.sky_stone_brick", "Brique en pierre de ciel");
        add("block.ae2.sky_stone_brick_slab", "Dalle en briques de pierre de ciel");
        add("block.ae2.sky_stone_brick_stairs", "Escaliers en brique de Sky Stone");
        add("block.ae2.sky_stone_brick_wall", "Mur en brique de Sky Stone");

        add("block.ae2.sky_stone_small_brick", "Petites briques en pierre de ciel");
        add("block.ae2.sky_stone_small_brick_slab", "Dalle en petites briques de pierre de ciel");
        add("block.ae2.sky_stone_small_brick_stairs", "Escaliers en petites brique de Sky Stone");
        add("block.ae2.sky_stone_small_brick_wall", "Mur en petite brique de Sky Stone");

        // Internal and development items
        add("item.ae2.missing_content", "Contenu manquant");
        add("item.ae2.wrapped_generic_stack", "Pile générique emballée");

        add("item.ae2.debug_card", "Dev.DebugCard");
        add("item.ae2.debug_replicator_card", "Dev.CarteDeReplication");
        add("item.ae2.debug_eraser", "Dev.Gomme");
        add("item.ae2.debug_meteorite_placer", "Dev.PlaceurDeMétéorites");

        add("block.ae2.debug_cube_gen", "Dev.CubeGen");
        add("block.ae2.debug_energy_gen", "Dev.EnergyGen");
        add("block.ae2.debug_item_gen", "Dev.ItemGen");
        add("block.ae2.debug_phantom_node", "Dev.PhantomNode");

        // GUI: screen titles
        add("gui.ae2.MEChest", "Coffre ME");
        add("gui.ae2.Drive", "Range-disque ME");
        add("gui.ae2.Interface", "Interface ME");
        add("gui.ae2.Interfaces", "Interfaces ME");
        add("gui.ae2.CraftingInterface", "Fournisseur de patrons AE2");
        add("gui.ae2.IOPort", "Port d'E/S ME");
        add("gui.ae2.Wireless", "Point d'accès sans-fil");
        add("gui.ae2.QuantumLinkChamber", "Chambre de lien quantique");

        add("gui.ae2.ImportBus", "Bus d'import ME");
        add("gui.ae2.ExportBus", "Bus d'export ME");
        add("gui.ae2.IOBuses", "Bus d'import/export ME");
        add("gui.ae2.StorageBus", "Bus de stockage");
        add("gui.ae2.FormationPlane", "Plan de matérialisation ME");
        add("gui.ae2.LevelEmitter", "Emetteur de niveau ME");
        add("gui.ae2.EnergyLevelEmitter", "Émetteur de niveau d'énergie ME");

        add("gui.ae2.ImportBusFluids", "Bus d'importation de fluide ME");
        add("gui.ae2.ExportBusFluids", "Bus d'exportation liquide ME");
        add("gui.ae2.StorageBusFluids", "Bus de stockage de fluide");

        add("gui.ae2.Inscriber", "Presse");
        add("gui.ae2.MolecularAssembler", "Assembleur moléculaire");
        add("gui.ae2.Condenser", "Condenseur de matière");
        add("gui.ae2.VibrationChamber", "Chambre de vibration");
        add("gui.ae2.CellWorkbench", "Etabli de cellules");
        add("gui.ae2.SkyChest", "Coffre en pierre du ciel");
        add("gui.ae2.SpatialIOPort", "Port d'E/S spatial");
        add("gui.ae2.SpatialAnchor", "Ancre spatiale");

        add("gui.ae2.Terminal", "Terminal");
        add("gui.ae2.CraftingTerminal", "Terminal de fabrication");
        add("gui.ae2.PatternEncoding", "Encodage des patrons");
        add("gui.ae2.PatternAccessTerminal", "Terminal d'accès aux patrons");
        add("gui.ae2.PatternAccessTerminalShort", "Terminal d'acc. patrons");
        add("gui.ae2.WirelessTerminal", "Terminal sans-fil");
        add("gui.ae2.WirelessTerminals", "Terminaux sans fil");
        add("gui.ae2.PortableCell", "Cellule portable");
        add("gui.ae2.PortableCells", "Cellules portables");
        add("gui.ae2.StorageCells", "Cellules de stockage ME");

        add("gui.ae2.NetworkTool", "Outil de réseau");
        add("gui.ae2.UpgradeToolbelt", "Améliorer la ceinture d'outils");
        add("gui.ae2.QuartzCuttingKnife", "Couteau en Quartz");
        add("gui.ae2.QuartzTools", "Outils en Quartz");
        add("gui.ae2.Priority", "Priorité");
        add("gui.ae2.PriorityInsertionHint", "Insertion : Priorité supérieure en premier");
        add("gui.ae2.PriorityExtractionHint", "Extraction : Priorité inférieure en premier");

        // GUI: buttons and words used in several screens
        add("gui.ae2.Next", "Suivant");
        add("gui.ae2.Start", "Départ");
        add("gui.ae2.Cancel", "Annuler");
        add("gui.ae2.Suspend", "Suspendre");
        add("gui.ae2.Resume", "Reprendre");
        add("gui.ae2.Set", "Appliquer");
        add("gui.ae2.Clean", "Effacer");
        add("gui.ae2.Config", "Configuration");
        add("gui.ae2.Yes", "Oui");
        add("gui.ae2.No", "Non");
        add("gui.tooltips.ae2.On", "On");
        add("gui.tooltips.ae2.Off", "Off");

        add("gui.ae2.And", "et");
        add("gui.ae2.Or", "ou");
        add("gui.ae2.Of", "sur");
        add("gui.ae2.With", "avec");
        add("gui.ae2.Nothing", "Rien");
        add("gui.ae2.Empty", "Vide");
        add("gui.ae2.Blank", "Vide");
        add("gui.ae2.Deprecated", "Déprécié");
        add("gui.tooltips.ae2.NoSuchMessage", "Aucun message de ce genre");

        add("gui.ae2.Items", "Objets");
        add("gui.ae2.Fluids", "Fluides");
        add("gui.ae2.Types", "Types");
        add("gui.ae2.Stored", "Stocké");
        add("gui.ae2.StoredItems", "Eléments stockés");
        add("gui.ae2.StoredFluids", "Fluides stockés");
        add("gui.ae2.Stores", "Stocks");
        add("gui.tooltips.ae2.Amount", "Quantité : %d");

        add("gui.ae2.SelectAmount", "Sélectionnez la quantité");
        add("gui.ae2.InvalidNumber", "Veuillez entrer un nombre ou une expression mathématique, par exemple : 3*4");
        add("gui.ae2.NumberNonInteger", "Doit être un nombre entier");
        add("gui.ae2.NumberLessThanMinValue", "Veuillez saisir un nombre supérieur ou égal à %s");
        add("gui.ae2.NumberGreaterThanMaxValue", "Veuillez saisir un nombre inférieur ou égal à %s");

        add("gui.tooltips.ae2.LeftClick", "Clic-gauche");
        add("gui.tooltips.ae2.RightClick", "Clic-droit");
        add("gui.tooltips.ae2.MiddleClick", "Clic-molette");
        add("gui.tooltips.ae2.MouseButton", "Souris %d");
        add("gui.tooltips.ae2.SetAction", "%s : Configure %s");
        add("gui.tooltips.ae2.StoreAction", "%s : Stock %s");
        add("gui.tooltips.ae2.ModifyAmountAction", "%s : Modifier le montant");
        add("gui.ae2.PressShiftForFullList", "Appuyez sur [Shift] pour obtenir la liste complète");

        add("gui.tooltips.ae2.OpenGuide", "Ouvrir le guide");
        add("gui.tooltips.ae2.OpenGuideDetail", "Obtenir de l'aide grâce au guide AE2");
        add("gui.tooltips.ae2.Clear", "Effacer");
        add("gui.tooltips.ae2.ClearSettings", "Efface les paramètres");

        add("gui.tooltips.ae2.DurationFormatDays", "%sd");
        add("gui.tooltips.ae2.DurationFormatHours", "%sh");
        add("gui.tooltips.ae2.DurationFormatMinutes", "%sm");
        add("gui.tooltips.ae2.DurationFormatSeconds", "%ss");
        add("gui.ae2.ETAFormat", "HH:mm:ss");

        add("gui.tooltips.ae2.SideAny", "n'importe quel côté");
        add("gui.tooltips.ae2.SideTop", "haut");
        add("gui.tooltips.ae2.SideBottom", "bas");
        add("gui.tooltips.ae2.SideFront", "devant");
        add("gui.tooltips.ae2.SideBack", "derrière");
        add("gui.tooltips.ae2.SideLeft", "gauche");
        add("gui.tooltips.ae2.SideRight", "droite");
        add("gui.tooltips.ae2.CanInsertFrom", "Peut être insérée à partir de %s");
        add("gui.tooltips.ae2.CanExtractFrom", "Peut extraire à partir de %s");

        add("gui.ae2.units.appliedenergistics", "AE");
        add("gui.ae2.units.fe", "FR");
        add("gui.tooltips.ae2.PowerUnits", "Unités d'énergie");

        add("gui.ae2.Fluix", "Fluix");
        add("gui.ae2.Lumen", "Lumen");
        add("gui.ae2.Black", "Noir");
        add("gui.ae2.Blue", "Bleu");
        add("gui.ae2.Brown", "Marron");
        add("gui.ae2.Cyan", "Cyan");
        add("gui.ae2.Gray", "Gris");
        add("gui.ae2.Green", "Vert");
        add("gui.ae2.LightBlue", "Bleu clair");
        add("gui.ae2.LightGray", "Gris clair");
        add("gui.ae2.Lime", "Vert citron");
        add("gui.ae2.Magenta", "Magenta");
        add("gui.ae2.Orange", "Orange");
        add("gui.ae2.Pink", "Rose");
        add("gui.ae2.Purple", "Violet");
        add("gui.ae2.Red", "Rouge");
        add("gui.ae2.White", "Blanc");
        add("gui.ae2.Yellow", "Jaune");

        // GUI: settings buttons
        add("gui.tooltips.ae2.RedstoneMode", "Mode redstone");
        add("gui.tooltips.ae2.AlwaysActive", "Toujours actif");
        add("gui.tooltips.ae2.ActiveWithoutSignal", "Actif sans signal");
        add("gui.tooltips.ae2.ActiveWithSignal", "Actif avec un signal");
        add("gui.tooltips.ae2.ActiveOnPulse", "Activer une fois par impulsion");

        add("gui.tooltips.ae2.LevelType", "Type de niveau");
        add("gui.tooltips.ae2.LevelType_Item", "Objet");
        add("gui.tooltips.ae2.LevelType_Energy", "Energie");
        add("gui.tooltips.ae2.EmitLevelsBelow", "Emettre quand les niveaux sont inférieurs à la limite.");
        add("gui.tooltips.ae2.EmitLevelAbove", "Emettre quand les niveaux sont supérieurs ou égaux à la limite.");

        add("gui.tooltips.ae2.EmitterMode", "Mode d'émission de la fabrication");
        add("gui.tooltips.ae2.CraftViaRedstone", "Emettre un signal Redstone pour fabriquer l'objet.");
        add("gui.tooltips.ae2.EmitWhenCrafting",
                "Emettre un signal Redstone quand l'objet est en cours de fabrication.");

        add("gui.tooltips.ae2.Craft", "Comportement de fabrication");
        add("gui.tooltips.ae2.CraftOnly", "Ne pas utiliser les objets stockés; préférer les fabriquer pour l'export.");
        add("gui.tooltips.ae2.CraftEither", "Utiliser les éléments stockés, ou les fabriquer lors de l'export.");

        add("gui.tooltips.ae2.FuzzyMode", "Comparaison brouillon");
        add("gui.tooltips.ae2.FZIgnoreAll", "N'importe quoi");
        add("gui.tooltips.ae2.FZPercent_25", "Comparaison à 25%");
        add("gui.tooltips.ae2.FZPercent_50", "Comparaison à 50%");
        add("gui.tooltips.ae2.FZPercent_75", "Comparaison à 75%");
        add("gui.tooltips.ae2.FZPercent_99", "Diviser les objets endommagés");

        add("gui.tooltips.ae2.IOMode", "Mode d'entrée/sortie");
        add("gui.tooltips.ae2.Read", "Retrait seulement");
        add("gui.tooltips.ae2.Write", "Ajout seulement");
        add("gui.tooltips.ae2.ReadWrite", "Bidirectionnel");

        add("gui.tooltips.ae2.FilterOnExtract", "Opérations filtrées");
        add("gui.tooltips.ae2.FilterOnExtractEnabled", "Filtrer sur l'insertion et l'extraction.");
        add("gui.tooltips.ae2.FilterOnExtractDisabled", "Filtrer sur l'insertion uniquement.");

        add("gui.tooltips.ae2.ReportInaccessibleItems", "Rapport d'éléments inaccessibles");
        add("gui.tooltips.ae2.ReportInaccessibleItemsYes",
                "Oui: Les éléments ne pouvant pas être extraits seront visibles.");
        add("gui.tooltips.ae2.ReportInaccessibleItemsNo", "Non: Seuls les éléments extractibles seront visibles.");
        add("gui.tooltips.ae2.ReportInaccessibleFluids", "Signaler les fluides inaccessibles");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsYes",
                "Oui : Les fluides qui ne peuvent pas être extraits seront visibles.");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsNo", "Non: Seuls les liquides extractibles seront visibles.");

        add("gui.tooltips.ae2.PartitionStorage", "Partitionner le stockage");
        add("gui.tooltips.ae2.PartitionStorageHint",
                "Configure la partition par rapport aux objets actuellement stockés.");
        add("gui.ae2.CopyMode", "Mode copie");
        add("gui.ae2.CopyModeDesc",
                "Contrôle si le contenu du panneau de configuration est vidé quand vous retirez la cellule.");

        add("gui.tooltips.ae2.BlockPlacement", "Placement de bloc");
        add("gui.tooltips.ae2.BlockPlacementYes", "Les blocs seront placés comme un bloc.");
        add("gui.tooltips.ae2.BlockPlacementNo", "Les blocs seront jettés comme un élément.");

        add("gui.tooltips.ae2.SchedulingMode", "Mode de planification");
        add("gui.tooltips.ae2.SchedulingModeDefault",
                "Exporte le premier élément jusqu'à ce que le réseau soit vide, puis essaye les suivants.");
        add("gui.tooltips.ae2.SchedulingModeRoundRobin", "Exporte les éléments l'un après l'autre.");
        add("gui.tooltips.ae2.SchedulingModeRandom", "Exporte les éléments aléatoirement.");

        add("gui.tooltips.ae2.InterfaceBlockingMode", "Mode bloquant");
        add("gui.tooltips.ae2.Blocking", "Ne pas fabriquer d'objets si l'inventaire contient ces objets.");
        add("gui.tooltips.ae2.NonBlocking", "Ignorer le contenu de l'inventaire cible.");
        add("gui.tooltips.ae2.InterfaceCraftingMode", "Mode fabrication");
        add("gui.tooltips.ae2.InterfaceSetStockAmount", "Définir le montant à stocker");

        add("gui.tooltips.ae2.LockCraftingMode", "Verrouiller la fabrication");
        add("gui.tooltips.ae2.LockCraftingModeNone", "Jamais");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneHigh", "Avec un signal de redstone");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneLow", "Sans signal de redstone");
        add("gui.tooltips.ae2.LockCraftingUntilRedstonePulse", "Jusqu'à réception d'une impulsion de redstone");
        add("gui.tooltips.ae2.LockCraftingUntilResultReturned",
                "Jusqu'à ce que le résultat principal de fabrication soit retourné");
        add("gui.ae2.CraftingLockIsLocked", "La fabrication est verrouillée");
        add("gui.ae2.CraftingLockIsUnlocked", "La fabrication est déverrouillée");

        add("gui.tooltips.ae2.TransferDirection", "Direction du transfert");
        add("gui.tooltips.ae2.TransferToStorageCell", "Transférer les données à la cellule de stockage");
        add("gui.tooltips.ae2.TransferToNetwork", "Transférer les données au réseau");

        add("gui.tooltips.ae2.OperationMode", "Mode opération");
        add("gui.tooltips.ae2.MoveWhenEmpty", "Déplace vers la sortie dès que c'est vide.");
        add("gui.tooltips.ae2.MoveWhenWorkIsDone", "Déplace vers la sortie quand le travail est fini.");
        add("gui.tooltips.ae2.MoveWhenFull", "Déplace vers la sortie quand c'est plein.");

        add("gui.tooltips.ae2.CondenserOutput", "Sortie du condenseur ME");
        add("gui.tooltips.ae2.Trash", "Détruire les éléments");
        add("gui.tooltips.ae2.MatterBalls", "Condenser en billes de matière\n%s par élément");
        add("gui.tooltips.ae2.Singularity", "Condenser en singularités\n%s par élément");

        add("gui.tooltips.ae2.InscriberSideness", "Mode d'accès automatisation");
        add("gui.tooltips.ae2.InscriberSidenessSeparate",
                "L'automatisation peut accéder à des emplacements à partir de côtés spécifiques. Les emplacements supérieurs et inférieurs peuvent être utilisés comme des sorties.");
        add("gui.tooltips.ae2.InscriberSidenessCombined",
                "L'automatisation peut accéder à n'importe quel emplacement depuis n'importe quel côté. Les emplacements d'entrée ne peuvent pas être utilisé comme une sortie.");
        add("gui.tooltips.ae2.AutoExport", "Exportation automatique");
        add("gui.tooltips.ae2.AutoExportOn",
                "Les éléments produits seront automatiquement exportés par n'importe quel côté d'extraction.");
        add("gui.tooltips.ae2.AutoExportOff", "Les éléments produits ne seront pas exportés automatiquement.");
        add("gui.tooltips.ae2.InscriberBufferSize", "Taille de la pile d'entrée");
        add("gui.tooltips.ae2.InscriberBufferHigh", "Empiler jusqu'à 64");
        add("gui.tooltips.ae2.InscriberBufferLow", "Empiler jusqu'à 4");
        add("gui.tooltips.ae2.InscriberBufferVeryLow", "Pile à 1");

        add("gui.tooltips.ae2.OverlayMode", "Mode superposition");
        add("gui.tooltips.ae2.OverlayModeYes", "Affiche la zone chargée dans le monde.");
        add("gui.tooltips.ae2.OverlayModeNo", "La zone chargée est cachée.");

        add("gui.ae2.TransparentFacades", "Façades transparentes");
        add("gui.ae2.TransparentFacadesHint",
                "Contrôlez la visibilité des façades avec l'outil réseau dans votre main.");

        // GUI: terminals
        add("gui.tooltips.ae2.SortBy", "Trié par");
        add("gui.tooltips.ae2.ItemName", "Nom de l'objet");
        add("gui.tooltips.ae2.NumberOfItems", "Nombre d'objets");
        add("gui.tooltips.ae2.Mod", "Mod");
        add("gui.tooltips.ae2.SortOrder", "Ordre de tri");
        add("gui.tooltips.ae2.Ascending", "Croissant");
        add("gui.tooltips.ae2.Descending", "Décroissant");

        add("gui.tooltips.ae2.View", "Vue");
        add("gui.tooltips.ae2.StoredItems", "Objets stockés");
        add("gui.tooltips.ae2.StoredCraftable", "Stock / Fabriquer");
        add("gui.tooltips.ae2.Craftable", "Fabricable");
        add("gui.tooltips.ae2.TypeFilter", "Types de filtre");
        add("gui.ae2.ConfigureVisibleTypes", "Configurer les types visibles");
        add("gui.ae2.ConfigureImportedTypes", "Configurer les types importés");
        add("gui.ae2.TerminalViewCellsTooltip", "Cellules de visualisation");

        add("gui.tooltips.ae2.TerminalStyle", "Style du terminal");
        add("gui.tooltips.ae2.TerminalStyle_Small", "Petit terminal centré");
        add("gui.tooltips.ae2.TerminalStyle_Medium", "Terminal centré de taille moyenne");
        add("gui.tooltips.ae2.TerminalStyle_Tall", "Grand terminal centré");
        add("gui.tooltips.ae2.TerminalStyle_Full", "Terminal de taille complète");

        add("gui.ae2.TerminalSettingsTitle", "Paramètres du terminal");
        add("gui.tooltips.ae2.TerminalSettings", "Paramètres du terminal");
        add("gui.ae2.TerminalSettingsPinAutoCraftedItems",
                "Épingler les objets fabriqués automatiquement à la première ligne");
        add("gui.ae2.TerminalSettingsNotifyForFinishedJobs",
                "Notifier les tâches de fabrication terminées (nécessite un terminal sans fil)");
        add("gui.ae2.TerminalSettingsClearGridOnClose",
                "Effacer automatiquement la grille du terminal à la fermeture (si applicable)");

        add("gui.ae2.SearchPlaceholder", "Recherche...");
        add("gui.ae2.SearchTooltip", "Recherche par nom");
        add("gui.ae2.SearchTooltipModId", "Utilisez @ pour rechercher par mod (@ae2)");
        add("gui.ae2.SearchTooltipItemId", "Utiliser * pour rechercher par id (*cellule)");
        add("gui.ae2.SearchTooltipTag", "Utiliser # pour rechercher par tags (#ingot)");
        add("gui.ae2.SearchTooltipToolTips", "Utilisez $ pour rechercher dans les infobulles ($looting)");

        add("gui.ae2.SearchSettingsTitle", "Mode de la boite de recherche");
        add("gui.tooltips.ae2.SearchSettingsTooltip", "Afficher les paramètres de recherche");
        add("gui.ae2.SearchSettingsUseInternalSearch", "Utiliser AE");
        add("gui.ae2.SearchSettingsUseExternalSearch", "Utiliser %s");
        add("gui.ae2.SearchSettingsAutoFocus", "Focus automatique à l'ouverture");
        add("gui.ae2.SearchSettingsRememberSearch", "Se souvenir de la dernière recherche");
        add("gui.ae2.SearchSettingsClearExternal", "Effacer la recherche %s à l'ouverture");
        add("gui.ae2.SearchSettingsSyncWithExternal", "Synchroniser avec la recherche %s");
        add("gui.ae2.SearchSettingsReplaceWithExternal", "Remplacer par la recherche %s");

        add("gui.tooltips.ae2.FilterMode", "Mode de filtrage de recherche");
        add("gui.tooltips.ae2.FilterModeClear", "Effacer à chaque ouverture.");
        add("gui.tooltips.ae2.FilterModeKeep", "Restaurer le filtre de recherche précédent.");
        add("gui.tooltips.ae2.InventoryTweaks", "Inventory Tweaks");
        add("gui.tooltips.ae2.TrashController", "Effacement par Maj. / Espace-Clic.");

        add("gui.tooltips.ae2.StoredAmount", "Stocké : %s");
        add("gui.tooltips.ae2.RequestableAmount", "Demande : %s");
        add("gui.tooltips.ae2.Serial", "Série : %d");
        add("gui.ae2.ShowingOf", "Affichage de %d sûr %d");

        add("gui.tooltips.ae2.Stash", "Stocke des objets");
        add("gui.tooltips.ae2.StashDesc", "Renvoie les objets de la grille de fabrication dans le réseau.");
        add("gui.tooltips.ae2.StashToPlayer", "Prendre les objets");
        add("gui.tooltips.ae2.StashToPlayerDesc",
                "Renvoie les objets de la grille de fabrication dans l'inventaire du joueur.");

        add("gui.tooltips.ae2.InterfaceTerminalDisplayMode", "Mode d'affichage");
        add("gui.tooltips.ae2.ShowAllProviders", "Afficher tous les fournisseurs de patrons");
        add("gui.tooltips.ae2.ShowVisibleProviders", "Afficher tous les fournisseurs de patrons");
        add("gui.tooltips.ae2.ShowNonFullProviders",
                "Afficher les fournisseurs de patrons visibles avec des emplacements vides");
        add("gui.ae2.PatternAccessTerminalHint", "Afficher/Masquer sur le terminal d'accès aux patrons.");
        add("gui.ae2.AttachedTo", "Attaché à: %s");
        add("gui.ae2.Unattached", "Non attaché");
        add("gui.ae2.AdjacentToDifferentMachines", "Adjacent à d'autres machines");

        // GUI: autocrafting
        add("gui.ae2.AutoCrafting", "Fabrication automatique");
        add("gui.ae2.CraftingPlan", "Plan de fabrication - %s");
        add("gui.ae2.PartialPlan", "Plan Partiel (Ingrédients manquants)");
        add("gui.ae2.CraftingStatus", "Etat de fabrication");
        add("gui.ae2.CraftingCPUs", "Unités de fabrication");
        add("gui.ae2.CPUs", "Unités");
        add("gui.ae2.SelectedCraftingCPU", "Unité de fabrication: %s");
        add("gui.ae2.NoCraftingCPUs", "Aucune unité de fabrication n'est disponible");
        add("gui.ae2.NoCraftingJobs", "Aucune fabrication d'active");
        add("gui.ae2.Automatic", "Automatique");

        add("gui.ae2.CalculatingWait", "En cours de calcul, veuillez patienter...");
        add("gui.ae2.BytesUsed", "%s Octets utilisés");
        add("gui.ae2.ConfirmCraftCpuStatus", "Stockage: %s : Co-traitements: %s");
        add("gui.ae2.ConfirmCraftNoCpu", "Stockage: N/A : Co-traitements: N/A");

        add("gui.ae2.FromStorage", "Disponible: %s");
        add("gui.ae2.Missing", "Manquant: %s");
        add("gui.ae2.ToCraft", "A fabriquer: %s");
        add("gui.ae2.Crafting", "Fabrication: %s");
        add("gui.ae2.Scheduled", "Prévu: %s");

        add("gui.tooltips.ae2.CpuSelectionMode", "Mode de sélection automatique du processeur");
        add("gui.tooltips.ae2.CpuSelectionModeAny", "Pour les demandes de joueurs ou d'automatisation");
        add("gui.tooltips.ae2.CpuSelectionModePlayersOnly", "Uniquement pour les requêtes de joueurs");
        add("gui.tooltips.ae2.CpuSelectionModeAutomationOnly", "Uniquement pour les requêtes d'automatisation");

        add("gui.tooltips.ae2.CpuStatusStorage", "%s de stockage");
        add("gui.tooltips.ae2.CpuStatusCoProcessor", "%s co-processeurs");
        add("gui.tooltips.ae2.CpuStatusCoProcessors", "%s Co-processeurs");
        add("gui.tooltips.ae2.CpuStatusCrafting", "Fabrication de %s");
        add("gui.tooltips.ae2.CpuStatusCraftedIn", "%s fabriqué en %s");

        add("gui.ae2.CraftErrorIncompletePlan", "Un plan incomplet ne peut pas être envoyé.");
        add("gui.ae2.CraftErrorMissingIngredient", "Certains ingrédients ne peuvent pas être extraits du réseau.");
        add("gui.ae2.CraftErrorCpuBusy", "Le processeur sélectionné travaille déjà sur une autre tâche.");
        add("gui.ae2.CraftErrorCpuOffline", "Le processeur sélectionné est hors ligne.");
        add("gui.ae2.CraftErrorCpuTooSmall", "Le processeur sélectionné n'a pas assez de stockage.");
        add("gui.ae2.CraftErrorNoCpuFound", "Il n'y a pas de processeurs de fabrication sur le réseau.");
        add("gui.ae2.CraftErrorNoSuitableCpu", "Aucun des processeurs de fabrication ne convient à cette tâche.");
        add("gui.ae2.CraftErrorNoSuitableCpuBusy", "%d occupé");
        add("gui.ae2.CraftErrorNoSuitableCpuOffline", "%d hors ligne");
        add("gui.ae2.CraftErrorNoSuitableCpuTooSmall", "%d trop petit");
        add("gui.ae2.CraftErrorNoSuitableCpuExcluded", "%d exclus");
        add("gui.ae2.CraftErrorReplan", "Replanifier");
        add("gui.ae2.CraftErrorRetry", "Réessayer");

        add("gui.ae2.ToastCraftingJobFinishedTitle", "Fabrication automatique terminée");
        add("gui.ae2.ToastCraftingJobFinishedText", "%d %s");

        add("gui.tooltips.ae2.CpuStatusSuspended", "Suspendu");

        // GUI: patterns
        add("gui.ae2.Patterns", "Modèles");
        add("gui.ae2.CraftingPattern", "Patrons de fabrication");
        add("gui.ae2.ProcessingPattern", "Patrons de traitement");
        add("gui.ae2.SmithingTablePattern", "Patrons de table de forge");
        add("gui.ae2.StonecuttingPattern", "Schémas de tailleur de pierre");
        add("gui.ae2.Encoded", "Encodé");
        add("gui.ae2.InvalidPattern", "Modèle non valide");

        add("gui.ae2.Crafts", "Fabrications");
        add("gui.ae2.Produces", "Crée");
        add("gui.ae2.PatternTooltipSubstitutions", "Substitue des objets alternatifs");
        add("gui.ae2.PatternTooltipFluidSubstitutions", "Utilise des fluides directement");

        add("gui.tooltips.ae2.Encode", "Encoder un modèle");
        add("gui.tooltips.ae2.EncodeDescription",
                "Ecrit le modèle saisi à la place de l'actuel modèle ou dans un modèle vide disponible.");
        add("gui.tooltips.ae2.CycleProcessingOutput", "Résultats du cycle");
        add("gui.tooltips.ae2.CycleProcessingOutputTooltip", "Changer la sortie principale de ce pattron");

        add("gui.ae2.PatternEncoding.primary_processing_result_tooltip", "Résultat du traitement primaire");
        add("gui.ae2.PatternEncoding.primary_processing_result_hint",
                "Peut être demandé via le système de fabrication automatisé.");
        add("gui.ae2.PatternEncoding.secondary_processing_result_tooltip", "Résultat du traitement secondaire");
        add("gui.ae2.PatternEncoding.secondary_processing_result_hint",
                "Ne peut pas être demandé directement via le système de fabrication automatique, mais sera utilisé avant de stocker des objets dans des recettes en plusieurs étapes.");

        add("gui.tooltips.ae2.SubstitutionsOn", "Remplacements activés");
        add("gui.tooltips.ae2.SubstitutionsDescEnabled",
                "Cliquez pour empêcher les éléments de remplacement dans la recette.");
        add("gui.tooltips.ae2.SubstitutionsOff", "Remplacements désactivés");
        add("gui.tooltips.ae2.SubstitutionsDescDisabled",
                "Cliquez pour autoriser des éléments de remplacement dans la recette.");
        add("gui.tooltips.ae2.FluidSubstitutions", "Substitutions de liquides");
        add("gui.tooltips.ae2.FluidSubstitutionsDescEnabled",
                "Essayez d'utiliser des liquides au lieu d'objets.\nLes ingrédients substituables sont marqués en vert.");
        add("gui.tooltips.ae2.FluidSubstitutionsDescDisabled", "N'utilisez pas de fluides.");

        add("gui.ae2.ReturnInventory", "Renvoyer l'inventaire");

        // GUI: storage cells and upgrades
        add("gui.ae2.MENetworkStorage", "Stockage réseau ME");
        add("gui.ae2.ExternalStorage", "Stockage externe (%s)");
        add("gui.ae2.CantStoreItems", "Ne peut pas stocker de contenu !");
        add("gui.ae2.CantFitInsideStorageCell", "Cet élément ne tient pas dans les autres cellules de stockage");
        add("gui.ae2.IncompatibleWithCell", "Incompatible avec la cellule");

        add("gui.ae2.Partitioned", "Partitionné");
        add("gui.ae2.Included", "Inclus");
        add("gui.ae2.Excluded", "Exclus");
        add("gui.ae2.Precise", "Précis");
        add("gui.ae2.Fuzzy", "Brouillon");

        add("gui.ae2.Unformatted", "Non formaté");
        add("gui.ae2.SerialNumber", "Numéro de série : %s");
        add("gui.ae2.StoredSize", "Quantité stockée");
        add("gui.ae2.SpatialCapacity", "Capacité : %dx%dx%d");

        add("gui.ae2.StorageCellTooltipUpgrades", "Améliorations :");
        add("gui.ae2.CompatibleUpgrades", "Améliorations compatibles\u00a0:");
        add("gui.ae2.CompatibleUpgrade", "%s (%s)");
        add("gui.tooltips.ae2.SupportedBy", "Supporté par :");

        // GUI: network, energy, wireless and spatial IO
        add("gui.ae2.NetworkDetails", "Détails du réseau");
        add("gui.ae2.ChannelEnergyDrain", "Canal du drain passif : %s");
        add("gui.ae2.EnergyDrain", "Drain passif: %s");
        add("gui.ae2.EnergyGenerationCapacity", "Capacité de génération : %s");
        add("gui.ae2.PowerInputRate", "Production d'énergie: %s");
        add("gui.ae2.PowerUsageRate", "Utilisation de l'énergie: %s");
        add("gui.ae2.StoredEnergy", "Energie stockée");
        add("gui.ae2.Installed", "Installé: %s");
        add("gui.ae2.NoChannel", "Chaîne manquante");
        add("gui.ae2.OutOfPower", "Épuisement de puissance");

        add("gui.ae2.Linked", "Lié");
        add("gui.ae2.Unlinked", "Non lié");
        add("gui.ae2.WirelessRange", "Portée: %s m");
        add("gui.tooltips.ae2.LinkWirelessTerminal", "Lier les terminaux sans fil ici");
        add("gui.tooltips.ae2.PlaceWirelessBooster", "Augmentez la portée avec des Boosters sans fil");
        add("gui.ae2.InvalidSingularity", "Singularité invalide");

        add("gui.ae2.StoredPower", "Puissance stockée: %s");
        add("gui.ae2.MaxPower", "Puissance maxi: %s");
        add("gui.ae2.RequiredPower", "Puissance requise: %s");
        add("gui.ae2.Efficiency", "Efficacité: %s%%");
        add("gui.ae2.SCSSize", "Taille SCS : %sx%sx%s");
        add("gui.ae2.SCSInvalid", "Taille SCS : Invalide");

        add("gui.ae2.SpatialAnchorStatistics", "Statistiques du réseau");
        add("gui.ae2.SpatialAnchorUsedPower", "Utilisation de l'énergie: %s");
        add("gui.ae2.SpatialAnchorLoadedChunks", "Tronçons chargés : %s");
        add("gui.ae2.SpatialAnchorAll", "Espacement : %d tronçons dans les mondes %d");
        add("gui.ae2.SpatialAnchorAllLoaded", "Chargement : %d tronçons dans les mondes %d");

        // Item tooltips and recipe hints
        add("gui.ae2.MysteriousQuote", "\"A travers les autres que nous devenons nous-même\"");
        add("gui.ae2.NotSoMysteriousQuote", "\"Jusqu'à présent, peu importe à quel point il est proche.\"");
        add("gui.tooltips.ae2.DoesntDespawn", "Cet élément ne disparaitra pas.");

        add("gui.ae2.CanBeEnchanted", "Peut être enchanté");
        add("gui.ae2.IncreasedEnergyUseFromEnchants", "Enchantements augmentent la consommation d'énergie");
        add("gui.ae2.IntrinsicEnchant", "A toujours au moins %s");
        add("gui.ae2.TankBucketCapacity", "Vous pouvez stocker jusqu'à %s seaux");
        add("gui.ae2.TankAmount", "Quantité : %d");
        add("gui.ae2.TankCapacity", "Capacité : %d");

        add("gui.ae2.Facade", "Façade (%s)");
        add("gui.ae2.FacadeCrafting", "Fabrication de façade");
        add("gui.ae2.PutAFluixBlock", "Placez un bloc de Fluix ici");
        add("gui.ae2.PutAQuartzTool", "Mettez une arme ou un outil de Quartz ici");

        add("gui.ae2.P2PAttunementEnergy", "Stockage d'énergie portable (ex : piles)");
        add("gui.ae2.P2PAttunementFluid", "Stockage de fluide portable (ex. : réservoirs, seaux)");
        add("gui.ae2.OCTunnel", "OpenComputers");
        add("gui.ae2.PressureTunnel", "Pression");

        add("gui.ae2.InWorldCrafting", "AE2 dans le monde");
        add("gui.ae2.CertusQuartzObtain",
                "Le Certus Quartz est cultivé par les différents blocs de Certus Quartz Bourgeonnant qui peuvent être trouvés dans les météorites, ou fabriqués à partir de blocs de Certus Quartz ordinaires.");
        add("gui.ae2.inWorldCraftingPresses",
                "Les presses d'artisanat sont obtenues en cassant un Cube Mystérieux. Les Cubes Mystérieux sont au centre des météorites qui se trouvent dans le monde. Elles peuvent être localisées en utilisant une boussole à météorite.");
        add("gui.ae2.inWorldSingularity",
                "Pour la créer, jetez 1 Singularité et 1 poudre d'Ender puis provoquez une explosion à proximité des éléments.");
        add("gui.ae2.TransformTypeExplode", "Éclater");
        add("gui.ae2.TransformTypeThrowInFluid", "Jeter dans %s");

        add("gui.ae2.OfSecondOutput", "%1$d%% Chance pour une sortie secondaire.");
        add("gui.ae2.NoSecondOutput", "Pas de sortie secondaire");
        add("gui.ae2.MultipleOutputs", "%1$d%% seconde, %2$d%% troisième sortie.");

        // Chat and action bar messages
        add("chat.ae2.LoadedSettings", "Paramètres chargés avec succès.");
        add("chat.ae2.SavedSettings", "Paramètres sauvés avec succès.");
        add("chat.ae2.ResetSettings", "Nouvelle configuration de l'appareil créée et copiée sur la carte mémoire.");
        add("chat.ae2.SettingCleared", "Paramètres effacés.");
        add("chat.ae2.InvalidMachine", "Impossible de charger la configuration depuis un périphérique incompatible.");
        add("chat.ae2.InvalidMachinePartiallyRestored", "Configuration partiellement chargée : %s.");
        add("chat.ae2.MissingUpgrades", "Pas assez de %s pour restaurer les améliorations ( %s manquant).");
        add("chat.ae2.MissingBlankPatterns", "Pas assez de patron vide pour restaurer les patrons (%s manquant).");
        add("gui.ae2.RestoredGenericSettingConfigInv", "configuration de l'inventaire");
        add("gui.ae2.RestoredGenericSettingPriority", "priorité");
        add("gui.ae2.RestoredGenericSettingSettings", "paramètres");
        add("gui.ae2.RestoredGenericSettingUpgrades", "améliorations");

        add("exported_setting.ae2.exported_config_inv", "Filtre");
        add("exported_setting.ae2.exported_custom_name", "Nom personnalisé");
        add("exported_setting.ae2.exported_level_emitter_value", "Valeur de l'émetteur de niveau");
        add("exported_setting.ae2.exported_p2p_frequency", "Fréquence P2P");
        add("exported_setting.ae2.exported_p2p_type", "P2P Type");
        add("exported_setting.ae2.exported_patterns", "Modèles");
        add("exported_setting.ae2.exported_priority", "Priorité");
        add("exported_setting.ae2.exported_push_direction", "Direction du push");
        add("exported_setting.ae2.exported_settings", "Réglages");
        add("exported_setting.ae2.exported_upgrades", "Améliorations");

        add("chat.ae2.MaxUpgradesInstalled", "La capacité maximale d'amélioration de cette machine a été atteinte.");
        add("chat.ae2.MaxUpgradesOfTypeInstalled",
                "Aucune autre carte d'amélioration de ce type ne peut être installée.");
        add("chat.ae2.UnsupportedUpgrade", "Cette amélioration n'est pas prise en charge par cette machine.");
        add("chat.ae2.OnlyEmptyCellsCanBeDisassembled",
                "Seules les cellules de stockage vides peuvent être démontées.");
        add("chat.ae2.ChestCannotReadStorageCell", "Le coffre ME ne peut pas lire la cellule de stockage.");
        add("chat.ae2.CraftingCpuBusy", "Ce processeur d'artisanat est occupé !");
        add("chat.ae2.AmmoDepleted", "Munitions épuisées.");
        add("chat.ae2.isNowLocked", "Le moniteur est maintenant verrouillé.");
        add("chat.ae2.isNowUnlocked", "Le moniteur est maintenant déverrouillé.");
        add("chat.ae2.FacadePropertySelected", "Vélo maintenant à travers la propriété '%s'.");
        add("chat.ae2.FacadePropertyWrapped",
                "Embarqué à la première valeur de «%s». Vous pouvez changer de propriétés en frappant la façade.");

        add("chat.ae2.DeviceNotLinked", "Le dispositif n'est pas lié.");
        add("chat.ae2.LinkedNetworkNotFound", "Le réseau lié est introuvable");
        add("chat.ae2.OutOfRange", "Réseau sans-fil hors de portée.");
        add("chat.ae2.DeviceNotPowered", "Le dispositif manque de puissance.");
        add("chat.ae2.MachineNotPowered", "La machine n'est pas alimentée.");
        add("chat.ae2.CommunicationError", "Erreur de communication avec le réseau.");
        add("chat.ae2.UnknownHotkey", "Raccourci inconnu : ");
        add("ae2.permission_denied", "Vous n'avez pas la permission d'y accéder.");

        add("chat.ae2.NoSpatialIOLevel", "Le niveau d'I/O spatial est manquant : %s");
        add("chat.ae2.NoSpatialIOPlots", "Il n'y a pas de parcelles d'I/O spatiales.");
        add("chat.ae2.NotInSpatialStorageLevel", "Doit être dans le niveau de stockage spatial.");
        add("chat.ae2.NotStorageCell",
                "Les objets de stockage n'implémentent pas l'interface de la cellule de stockage !");
        add("chat.ae2.Plot", "Parcelle");
        add("chat.ae2.PlotID", "Numéro de la parcelle");
        add("chat.ae2.PlotNotFound", "Parcelle introuvable : %s");
        add("chat.ae2.PlotNotFoundForCurrentPosition", "Impossible de trouver une parcelle pour la position actuelle.");
        add("chat.ae2.ClickToShowDetails", "Cliquer pour voir les détails");
        add("chat.ae2.ClickToTeleport", "Cliquez pour vous téléporter sur le terrain");
        add("chat.ae2.Origin", "Origine");
        add("chat.ae2.Size", "Taille");
        add("chat.ae2.Owner", "Propriétaire");
        add("chat.ae2.PlayerConnected", "%s [Connecté]");
        add("chat.ae2.PlayerDisconnected", "%s [Déconnecté]");
        add("chat.ae2.MinecraftProfile", "Profil Minecraft (%s)");
        add("chat.ae2.UnknownAE2Player", "Joueur AE2 inconnu (%s)");
        add("chat.ae2.Unknown", "Inconnu");
        add("chat.ae2.RegionFile", "Fichier de région");
        add("chat.ae2.LastTransition", "Dernière transition:");
        add("chat.ae2.LastTransitionUnknown", "Dernière transition inconnue");
        add("chat.ae2.NoLastTransition", "Cette parcelle n'a pas de dernière transition connue.");
        add("chat.ae2.Source", "Source");
        add("chat.ae2.SourceLink", "%s - %s à %s");
        add("chat.ae2.When", "Quand");

        add("chat.ae2.ChannelModeCurrent", "Mode de canal actuel : %s");
        add("chat.ae2.ChannelModeSet", "Mode de canal réglé sur %s. %s Grilles mises à jour.");
        add("chat.ae2.CompassTestSection", "Section [y=%s-%s] %s : %s");
        add("chat.ae2.TestWorldNotInCreativeMode", "La commande ne peut être utilisée qu'en mode créatif.");
        add("chat.ae2.TestWorldNotInSuperflat", "Un monde de test ne peut être mis en place que dans un monde plat !");
        add("chat.ae2.TestWorldSetupComplete", "Configuration du monde de test terminée en %s");
        add("chat.ae2.TestWorldSetupFailed", "La configuration du monde de test a échoué : %s");
        add("chat.ae2.SpecialThanks", "Remerciements spéciaux à %s");

        // Commands
        add("commands.ae2.usage",
                "Commandes fournies par Applied Energistics 2 - utilisez /ae2 list pour lister et /ae2 help _____ pour l'aide sur une commande.");
        add("commands.ae2.permissions", "Vous n'avez pas les permissions adéquates pour exécuter cette commande.");
        add("commands.ae2.ChunkLoggerOn", "Le chargement des chunks est en actif");
        add("commands.ae2.ChunkLoggerOff", "Le chargement des chunks est inactif");

        // Jade (block information)
        add("waila.ae2.DeviceOnline", "Dispositif en ligne");
        add("waila.ae2.DeviceOffline", "Dispositif hors ligne");
        add("waila.ae2.DeviceMissingChannel", "Appareil sans canal");
        add("waila.ae2.NetworkBooting", "Démarrage du réseau");
        add("waila.ae2.Channels", "Canal %1$d");
        add("waila.ae2.ChannelsOf", "%1$d of %2$d Canaux");
        add("waila.ae2.ErrorControllerConflict", "Erreur : Conflit de contrôleur");
        add("waila.ae2.ErrorNestedP2PTunnel", "Erreur : Tunnel P2P imbriqué");
        add("waila.ae2.ErrorTooManyChannels", "Erreur : Trop de canaux");

        add("waila.ae2.P2PUnlinked", "Non lié");
        add("waila.ae2.P2PInputOneOutput", "Lié (côté d'entrée)");
        add("waila.ae2.P2PInputManyOutputs", "Liés (côté d'entrée) - %d sorties");
        add("waila.ae2.P2POutput", "Lié (côté de sortie)");
        add("waila.ae2.P2PFrequency", "Fréquence : %s");
        add("waila.ae2.P2PMECarriedChannels", "Canaux transportés : %d");

        add("waila.ae2.CraftingLockedByRedstoneSignal", "Verrouillé par un signal redstone");
        add("waila.ae2.CraftingLockedByLackOfRedstoneSignal", "Verrouillé par insuffisance de signal de redstone");
        add("waila.ae2.CraftingLockedUntilPulse", "En attente d'une impulsion de redstone pour déverrouiller");
        add("waila.ae2.CraftingLockedUntilResult", "En attente du déverrouillage de %s (%d)");

        add("waila.ae2.Charged", "%d%% chargé");
        add("waila.ae2.Stored", "Stocké : %s / %s");
        add("waila.ae2.Contains", "Contient");
        add("waila.ae2.Crafting", "Fabrication");
        add("waila.ae2.Showing", "Affichant");
        add("waila.ae2.Locked", "Verrouillé");
        add("waila.ae2.Unlocked", "Déverrouillé");
        add("waila.ae2.Suppressed", "Supprimé");
        add("waila.ae2.EnchantedWith", "Enchanté avec :");

        add("config.jade.plugin_ae2.charger", "Chargeur AE2");
        add("config.jade.plugin_ae2.crafting_monitor", "Moniteur de fabrication AE2");
        add("config.jade.plugin_ae2.debug", "AE2 Information de débug");
        add("config.jade.plugin_ae2.grid_node_state", "État du réseau AE2");
        add("config.jade.plugin_ae2.part_icon", "Icône de pièce AE2");
        add("config.jade.plugin_ae2.part_mod_name", "AE2 Nom du mod");
        add("config.jade.plugin_ae2.part_name", "AE2 Nom de partie");
        add("config.jade.plugin_ae2.part_tooltip", "Infobulle de pièce AE2");
        add("config.jade.plugin_ae2.pattern_provider", "Fournisseur de patrons AE2");
        add("config.jade.plugin_ae2.power_storage", "État de l'énergie AE2");

        // The One Probe (block information)
        add("theoneprobe.ae2.device_online", "Dispositif en ligne");
        add("theoneprobe.ae2.device_offline", "Dispositif hors ligne");
        add("theoneprobe.ae2.device_missing_channel", "Appareil sans canal");
        add("theoneprobe.ae2.channels", "Canaux %1$d");
        add("theoneprobe.ae2.channels_of", "%1$d of %2$d Canaux");
        add("theoneprobe.ae2.nested_p2p_tunnel", "Erreur : Tunnel P2P imbriqué");

        add("theoneprobe.ae2.p2p_unlinked", "Non lié");
        add("theoneprobe.ae2.p2p_input_one_output", "Lié (côté d'entrée)");
        add("theoneprobe.ae2.p2p_input_many_outputs", "Liés (côté d'entrée) - %d sorties");
        add("theoneprobe.ae2.p2p_output", "Lié (côté de sortie)");
        add("theoneprobe.ae2.p2p_frequency", "Fréquence : %1$s");

        add("theoneprobe.ae2.stored_energy", "%1$d / %2$d");
        add("theoneprobe.ae2.contains", "Contient");
        add("theoneprobe.ae2.crafting", "Fabrication de : %1$s");
        add("theoneprobe.ae2.showing", "Affichant");
        add("theoneprobe.ae2.locked", "Verrouillé");
        add("theoneprobe.ae2.unlocked", "Déverrouillé");

        // JEI, REI and EMI (recipe viewers)
        add("ae2.emi_integration.category_charger", "Chargeur");
        add("ae2.emi_integration.category_condenser", "Condenseur");
        add("ae2.emi_integration.category_entropy_manipulator", "Manipulateur entropique");
        add("ae2.emi_integration.category_inscriber", "Presse");

        add("ae2.rei_jei_integration.transform_category", "Transformation dans le monde");
        add("ae2.rei_jei_integration.submerge_in", "Submergé dans");
        add("ae2.rei_jei_integration.explosion", "Explosion");
        add("ae2.rei_jei_integration.consumed", "Consommé");
        add("ae2.rei_jei_integration.flowing_fluid_name", "%s (fluidité)");
        add("ae2.rei_jei_integration.right_click", "Clic-droit");
        add("ae2.rei_jei_integration.shift_right_click", "Maj + clic-droit");

        add("ae2.rei_jei_integration.charger_required_power", "%d tours ou %d AE");
        add("ae2.rei_jei_integration.crank_description",
                "Attachez la manivelle à un chargeur pour l'alimenter manuellement.");
        add("ae2.rei_jei_integration.entropy_manipulator_heat", "Chaleur (%d AE)");
        add("ae2.rei_jei_integration.entropy_manipulator_cool", "Froid (%d AE)");

        add("ae2.rei_jei_integration.p2p_tunnel_attunement", "Synchronisation des tunnels P2P");
        add("ae2.rei_jei_integration.p2p_api_attunement", "Synchroniser avec n'importe quel :");
        add("ae2.rei_jei_integration.p2p_tag_attunement", "Synchroniser avec n'importe quel objet affiché");

        add("ae2.rei_jei_integration.certus_quartz_growth", "Croissance du quartz Certus");
        add("ae2.rei_jei_integration.quartz_buds_grow_on_budding_quartz",
                "Les bourgeons de quartz poussent sur le quartz bourgeonnant.");
        add("ae2.rei_jei_integration.buds_drop_dust_when_not_fully_grown",
                "Un bourgeon de quartz laisse tomber de la poussière lorsqu'il n'est pas complètement mature.");
        add("ae2.rei_jei_integration.fully_grown_buds_drop_crystals",
                "Un bourgeon de quartz complètement mature donne des cristaux.");
        add("ae2.rei_jei_integration.fortune_applies", "L'enchantement fortune s'applique");
        add("ae2.rei_jei_integration.imperfect_budding_quartz_decays",
                "Les druses de quartz imparfaites ont une chance de se détériorer lorsque les cristaux croissent.");
        add("ae2.rei_jei_integration.decay_chance", "%d%% de chances");
        add("ae2.rei_jei_integration.budding_quartz_decays_when_broken",
                "Les druses de quartz se détériorent lorsqu'elles sont cassés.");
        add("ae2.rei_jei_integration.silk_touch_prevents_decay_for_imperfect",
                "L'enchantement toucher de soie empêche la décomposition pour le quartz bourgeonnant imparfait.");
        add("ae2.rei_jei_integration.spatial_io_never_causes_any_decay",
                "Les I/O spatiales ne provoquent jamais de désintégration.");
        add("ae2.rei_jei_integration.budding_quartz_creation_and_worldgen",
                "Les druses de quartz peuvent être trouvées dans les météorites, ou régénérées à l’aide de quartz chargé dans l’eau.");
        add("ae2.rei_jei_integration.flawless_budding_quartz_description",
                "Le quartz bourgeonnant ne se dégrade jamais quand il pousse des bourgeons. Il ne se trouve que dans les météorites.");
        add("ae2.rei_jei_integration.crystal_growth_accelerators_effect",
                "Les accélérateurs de croissance de cristal accélèrent la croissance du quartz bourgeonnant adjacent.");

        add("ae2.rei_jei_integration.encode_pattern", "Encoder un modèle");
        add("ae2.rei_jei_integration.move_items", "Déplacer les objets");
        add("ae2.rei_jei_integration.has_encoded_ingredients", "Les éléments en surbrillance sont déjà fabriquables");
        add("ae2.rei_jei_integration.missing_items", "Les objets manquants seront ignorés");
        add("ae2.rei_jei_integration.will_craft", "Fabriquera les objets indisponibles");
        add("ae2.rei_jei_integration.ctrl_click_to_craft", "CTRL + clic pour fabriquer les objets indisponibles");
        add("ae2.rei_jei_integration.requires_processing_mode", "Nécessite le mode de traitement");
        add("ae2.rei_jei_integration.recipe_too_large", "Recette supérieure à 3x3");
        add("ae2.rei_jei_integration.incompatible_recipe", "Recette incompatible");
        add("ae2.rei_jei_integration.missing_id", "Impossible d'identifier la recette");
        add("ae2.rei_jei_integration.no_items", "Aucun objet compatible trouvé");
        add("ae2.rei_jei_integration.no_output", "La recette n'a pas de sortie");

        // Advancements
        add("achievement.ae2.Root", "Applied Energistics");
        add("achievement.ae2.Root.desc",
                "Quand un coffre ne suffit plus. Récupérez du cuivre pour commencer votre aventure avec AE2.");
        add("achievement.ae2.Compass", "Chasseur de météorites");
        add("achievement.ae2.Compass.desc", "Fabriquer une boussole à météorite.");
        add("achievement.ae2.Presses", "Technologie inconnue");
        add("achievement.ae2.Presses.desc", "Trouver une matrice de presse à processeur.");
        add("achievement.ae2.Charger", "C'est le moment de charger !");
        add("achievement.ae2.Charger.desc", "Fabriquer un chargeur.");
        add("achievement.ae2.ChargedQuartz", "Electrifiant");
        add("achievement.ae2.ChargedQuartz.desc", "Trouver du Quartz chargé.");
        add("achievement.ae2.Fluix", "Artificiel");
        add("achievement.ae2.Fluix.desc", "Créez des cristaux de Fluix");
        add("achievement.ae2.CrystalGrowthAccelerator", "Accélérateur est un euphémisme");
        add("achievement.ae2.CrystalGrowthAccelerator.desc", "Fabriquer un accélérateur de croissance de cristal.");

        add("achievement.ae2.GlassCable", "Connexion d'énergie Fluix");
        add("achievement.ae2.GlassCable.desc", "Fabriquer un câble de verre ME.");
        add("achievement.ae2.Facade", "Esthétique du réseau");
        add("achievement.ae2.Facade.desc", "Fabriquer des façades de câbles.");
        add("achievement.ae2.Controller", "Tableau de distribution du réseau");
        add("achievement.ae2.Controller.desc", "Fabriquer un contrôleur.");
        add("achievement.ae2.Networking1", "Apprenti réseau");
        add("achievement.ae2.Networking1.desc", "Atteindre 8 canaux en utilisant des dispositifs sur un réseau.");
        add("achievement.ae2.Networking2", "Ingénieur réseau");
        add("achievement.ae2.Networking2.desc", "Atteindre 128 canaux en utilisant des dispositifs sur un réseau.");
        add("achievement.ae2.Networking3", "Administrateur réseau");
        add("achievement.ae2.Networking3.desc", "Atteindre 2048 canaux en utilisant des dispositifs sur un réseau.");
        add("achievement.ae2.NetworkTool", "Diagnostics réseau");
        add("achievement.ae2.NetworkTool.desc", "Fabriquer un outil réseau.");
        add("achievement.ae2.P2P", "Réseau point à point");
        add("achievement.ae2.P2P.desc", "Fabriquer un tunnel P2P.");
        add("achievement.ae2.QNB", "Ouvrir un tunnel quantique");
        add("achievement.ae2.QNB.desc", "Fabriquer un lien quantique.");
        add("achievement.ae2.Recursive", "Réseau récursif");
        add("achievement.ae2.Recursive.desc", "Placer une interface sur un bus de stockage.");

        add("achievement.ae2.StorageCell", "Mieux que des coffres");
        add("achievement.ae2.StorageCell.desc", "Fabriquer une cellule de stockage.");
        add("achievement.ae2.PortableCell", "Stockage nomade");
        add("achievement.ae2.PortableCell.desc", "Fabriquer un disque portable.");
        add("achievement.ae2.StorageBus", "Potentiel illimité");
        add("achievement.ae2.StorageBus.desc", "Fabriquer un bus de stockage.");
        add("achievement.ae2.IOPort", "Mélange de disque");
        add("achievement.ae2.IOPort.desc", "Fabriquer un port d'E/S.");
        add("achievement.ae2.SpatialIO", "Coordination spatiale");
        add("achievement.ae2.SpatialIO.desc", "Fabriquer un port d'E/S spatial.");
        add("achievement.ae2.SpatialIOExplorer", "A coeur vaillant...");
        add("achievement.ae2.SpatialIOExplorer.desc", "Etre stocké dans un disque spatial.");

        add("achievement.ae2.CraftingTerminal", "Une table (bien) plus grande");
        add("achievement.ae2.CraftingTerminal.desc", "Fabriquer un terminal de fabrication.");
        add("achievement.ae2.PatternTerminal", "Maitre fabricateur");
        add("achievement.ae2.PatternTerminal.desc", "Fabriquer un terminal de modèles.");
        add("achievement.ae2.CraftingCPU", "Fabrication de nouvelle génération");
        add("achievement.ae2.CraftingCPU.desc", "Fabriquer une unité de fabrication.");

        // Key bindings
        add("key.ae2.category", "Applied Energistics 2");
        add("key.ae2.guide", "Ouvrir le guide pour les éléments");
        add("key.ae2.wireless_terminal", "Ouvrir le terminal sans fil");
        add("key.ae2.portable_item_cell", "Ouvrir la cellule d'objets portables");
        add("key.ae2.portable_fluid_cell", "Ouvrir le disque de fluide portable");
        add("key.ae2.part_placement_opposite", "Placer des pièces sur le côté opposé");
        add("key.ae2.mouse_wheel_item_modifier", "Modificateur pour les objets de la roue de souris");
        add("key.toggle_focus.desc", "Activer/désactiver le focus de la boîte de recherche");

        // Entities, dimension, deaths and statistics
        add("entity.ae2.tiny_tnt_primed", "Petite TNT amorcée");
        add("entity.minecraft.villager.ae2.fluix_researcher", "Chercheur de Fluix");

        add("biome.ae2.spatial_storage", "Stockage spatial");
        add("dimension.ae2.spatial_storage", "Stockage spatial");

        add("death.attack.matter_cannon", "%1$s a été tiré sur %2$s");
        add("death.attack.matter_cannon.item", "%1$s a été tiré sur %2$s en utilisant %3$s");

        add("stat.ae2.items_inserted", "Eléments ajoutés aux disques ME");
        add("stat.ae2.items_extracted", "Eléments extraits des disques ME");
    }
}
