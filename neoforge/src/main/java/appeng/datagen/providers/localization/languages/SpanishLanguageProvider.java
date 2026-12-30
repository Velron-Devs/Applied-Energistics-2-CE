package appeng.datagen.providers.localization.languages;

import java.util.List;
import java.util.Locale;

import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.datagen.providers.localization.AE2LanguageOrder;
import appeng.datagen.providers.localization.OrderedLanguageProvider;

/**
 * Spanish: the texts are those of Spain, and each other variant only lists what it says differently.
 */
public class SpanishLanguageProvider extends OrderedLanguageProvider {
    public static final String SPAIN = "es_es";
    public static final String MEXICO = "es_mx";

    private final String locale;

    public SpanishLanguageProvider(PackOutput output, String locale) {
        super(output, AppEng.MOD_ID, locale, AE2LanguageOrder.ORDER);
        this.locale = locale;
    }

    @Override
    protected void addTranslations() {
        addSpain();
        if (locale.equals(MEXICO)) {
            changeForMexico();
        }
    }

    private void addSpain() {
        // Creative tabs
        add("gui.ae2.CreativeTab", "Applied Energistics 2");
        add("gui.ae2.CreativeTabFacades", "Applied Energistics 2 - Fachadas");

        // Materials
        add("item.ae2.certus_quartz_crystal", "Cristal de cuarzo certus");
        add("item.ae2.charged_certus_quartz_crystal", "Cristal de cuarzo certus cargado");
        add("item.ae2.certus_quartz_dust", "Polvo de cuarzo certus");

        add("item.ae2.fluix_crystal", "Cristal de fluix");
        add("item.ae2.fluix_dust", "Polvo de fluix");
        add("item.ae2.fluix_pearl", "Perla de fluix");

        add("item.ae2.silicon", "Silicio");
        add("item.ae2.sky_dust", "Polvo de piedra del cielo");
        add("item.ae2.ender_dust", "Polvo de ender");

        add("item.ae2.matter_ball", "Bola de materia");
        add("item.ae2.singularity", "Singularidad");
        add("item.ae2.quantum_entangled_singularity", "Singularidad cuántica entrelazada");

        add("item.ae2.formation_core", "Núcleo de formación");
        add("item.ae2.annihilation_core", "Núcleo de aniquilación");
        add("item.ae2.wireless_receiver", "Receptor inalámbrico");
        add("item.ae2.wireless_booster", "Potenciador inalámbrico");

        // Inscriber presses, printed circuits and processors
        add("item.ae2.silicon_press", "Prensa de inscripción de silicio");
        add("item.ae2.universal_press", "Prensa de inscripción universal");
        add("item.ae2.logic_processor_press", "Prensa de inscripción lógica");
        add("item.ae2.calculation_processor_press", "Prensa de inscripción de cálculo");
        add("item.ae2.engineering_processor_press", "Prensa de inscripción de ingeniería");
        add("item.ae2.name_press", "Prensa de inscripción de nombre");

        add("item.ae2.printed_silicon", "Silicio impreso");
        add("item.ae2.printed_logic_processor", "Circuito lógico impreso");
        add("item.ae2.printed_calculation_processor", "Circuito de cálculo impreso");
        add("item.ae2.printed_engineering_processor", "Circuito de ingeniería impreso");

        add("item.ae2.logic_processor", "Procesador lógico");
        add("item.ae2.calculation_processor", "Procesador de cálculo");
        add("item.ae2.engineering_processor", "Procesador de ingeniería");

        add("item.ae2.million_processor_press", "Prensa de inscripción Million");
        add("item.ae2.billion_processor_press", "Prensa de inscripción Billion");
        add("item.ae2.trillion_processor_press", "Prensa de inscripción Trillion");
        add("item.ae2.quintillion_processor_press", "Prensa de inscripción Quintillion");

        add("item.ae2.printed_million_processor", "Circuito Million impreso");
        add("item.ae2.printed_billion_processor", "Circuito Billion impreso");
        add("item.ae2.printed_trillion_processor", "Circuito Trillion impreso");
        add("item.ae2.printed_quintillion_processor", "Circuito Quintillion impreso");

        add("item.ae2.million_processor", "Procesador Million");
        add("item.ae2.billion_processor", "Procesador Billion");
        add("item.ae2.trillion_processor", "Procesador Trillion");
        add("item.ae2.quintillion_processor", "Procesador Quintillion");

        // Cables
        add("item.ae2.quartz_fiber", "Fibra de cuarzo");
        add("item.ae2.cable_anchor", "Anclaje de cable");
        add("item.ae2.facade", "Fachada de cable");
        add("block.ae2.cable_bus", "Cable y/o bus AE2");

        add("item.ae2.fluix_glass_cable", "Cable ME de cristal de fluix");
        add("item.ae2.black_glass_cable", "Cable ME de cristal negro");
        add("item.ae2.blue_glass_cable", "Cable ME de cristal azul");
        add("item.ae2.brown_glass_cable", "Cable ME de cristal marrón");
        add("item.ae2.cyan_glass_cable", "Cable ME de cristal cian");
        add("item.ae2.gray_glass_cable", "Cable ME de cristal gris");
        add("item.ae2.green_glass_cable", "Cable ME de cristal verde");
        add("item.ae2.light_blue_glass_cable", "Cable ME de cristal azul claro");
        add("item.ae2.light_gray_glass_cable", "Cable ME de cristal gris claro");
        add("item.ae2.lime_glass_cable", "Cable ME de cristal verde lima");
        add("item.ae2.magenta_glass_cable", "Cable ME de cristal magenta");
        add("item.ae2.orange_glass_cable", "Cable ME de cristal naranja");
        add("item.ae2.pink_glass_cable", "Cable ME de cristal rosa");
        add("item.ae2.purple_glass_cable", "Cable ME de cristal morado");
        add("item.ae2.red_glass_cable", "Cable ME de cristal rojo");
        add("item.ae2.white_glass_cable", "Cable ME de cristal blanco");
        add("item.ae2.yellow_glass_cable", "Cable ME de cristal amarillo");

        add("item.ae2.fluix_covered_cable", "Cable ME cubierto de fluix");
        add("item.ae2.black_covered_cable", "Cable ME cubierto negro");
        add("item.ae2.blue_covered_cable", "Cable ME cubierto azul");
        add("item.ae2.brown_covered_cable", "Cable ME cubierto marrón");
        add("item.ae2.cyan_covered_cable", "Cable ME cubierto cian");
        add("item.ae2.gray_covered_cable", "Cable ME cubierto gris");
        add("item.ae2.green_covered_cable", "Cable ME cubierto verde");
        add("item.ae2.light_blue_covered_cable", "Cable ME cubierto azul claro");
        add("item.ae2.light_gray_covered_cable", "Cable ME cubierto gris claro");
        add("item.ae2.lime_covered_cable", "Cable ME cubierto verde lima");
        add("item.ae2.magenta_covered_cable", "Cable ME cubierto magenta");
        add("item.ae2.orange_covered_cable", "Cable ME cubierto naranja");
        add("item.ae2.pink_covered_cable", "Cable ME cubierto rosa");
        add("item.ae2.purple_covered_cable", "Cable ME cubierto morado");
        add("item.ae2.red_covered_cable", "Cable ME cubierto rojo");
        add("item.ae2.white_covered_cable", "Cable ME cubierto blanco");
        add("item.ae2.yellow_covered_cable", "Cable ME cubierto amarillo");

        add("item.ae2.fluix_smart_cable", "Cable ME inteligente de fluix");
        add("item.ae2.black_smart_cable", "Cable ME inteligente negro");
        add("item.ae2.blue_smart_cable", "Cable ME inteligente azul");
        add("item.ae2.brown_smart_cable", "Cable ME inteligente marrón");
        add("item.ae2.cyan_smart_cable", "Cable ME inteligente cian");
        add("item.ae2.gray_smart_cable", "Cable ME inteligente gris");
        add("item.ae2.green_smart_cable", "Cable ME inteligente verde");
        add("item.ae2.light_blue_smart_cable", "Cable ME inteligente azul claro");
        add("item.ae2.light_gray_smart_cable", "Cable ME inteligente gris claro");
        add("item.ae2.lime_smart_cable", "Cable ME inteligente verde lima");
        add("item.ae2.magenta_smart_cable", "Cable ME inteligente magenta");
        add("item.ae2.orange_smart_cable", "Cable ME inteligente naranja");
        add("item.ae2.pink_smart_cable", "Cable ME inteligente rosa");
        add("item.ae2.purple_smart_cable", "Cable ME inteligente morado");
        add("item.ae2.red_smart_cable", "Cable ME inteligente rojo");
        add("item.ae2.white_smart_cable", "Cable ME inteligente blanco");
        add("item.ae2.yellow_smart_cable", "Cable ME inteligente amarillo");

        add("item.ae2.fluix_covered_dense_cable", "Cable ME denso cubierto de fluix");
        add("item.ae2.black_covered_dense_cable", "Cable ME denso cubierto negro");
        add("item.ae2.blue_covered_dense_cable", "Cable ME denso cubierto azul");
        add("item.ae2.brown_covered_dense_cable", "Cable ME denso cubierto marrón");
        add("item.ae2.cyan_covered_dense_cable", "Cable ME denso cubierto cian");
        add("item.ae2.gray_covered_dense_cable", "Cable ME denso cubierto gris");
        add("item.ae2.green_covered_dense_cable", "Cable ME denso cubierto verde");
        add("item.ae2.light_blue_covered_dense_cable", "Cable ME denso cubierto azul claro");
        add("item.ae2.light_gray_covered_dense_cable", "Cable ME denso cubierto gris claro");
        add("item.ae2.lime_covered_dense_cable", "Cable ME denso cubierto verde lima");
        add("item.ae2.magenta_covered_dense_cable", "Cable ME denso cubierto magenta");
        add("item.ae2.orange_covered_dense_cable", "Cable ME denso cubierto naranja");
        add("item.ae2.pink_covered_dense_cable", "Cable ME denso cubierto rosa");
        add("item.ae2.purple_covered_dense_cable", "Cable ME denso cubierto morado");
        add("item.ae2.red_covered_dense_cable", "Cable ME denso cubierto rojo");
        add("item.ae2.white_covered_dense_cable", "Cable ME denso cubierto blanco");
        add("item.ae2.yellow_covered_dense_cable", "Cable ME denso cubierto amarillo");

        add("item.ae2.fluix_smart_dense_cable", "Cable ME denso inteligente de fluix");
        add("item.ae2.black_smart_dense_cable", "Cable ME denso inteligente negro");
        add("item.ae2.blue_smart_dense_cable", "Cable ME denso inteligente azul");
        add("item.ae2.brown_smart_dense_cable", "Cable ME denso inteligente marrón");
        add("item.ae2.cyan_smart_dense_cable", "Cable ME denso inteligente cian");
        add("item.ae2.gray_smart_dense_cable", "Cable ME denso inteligente gris");
        add("item.ae2.green_smart_dense_cable", "Cable ME denso inteligente verde");
        add("item.ae2.light_blue_smart_dense_cable", "Cable ME denso inteligente azul claro");
        add("item.ae2.light_gray_smart_dense_cable", "Cable ME denso inteligente gris claro");
        add("item.ae2.lime_smart_dense_cable", "Cable ME denso inteligente verde lima");
        add("item.ae2.magenta_smart_dense_cable", "Cable ME denso inteligente magenta");
        add("item.ae2.orange_smart_dense_cable", "Cable ME denso inteligente naranja");
        add("item.ae2.pink_smart_dense_cable", "Cable ME denso inteligente rosa");
        add("item.ae2.purple_smart_dense_cable", "Cable ME denso inteligente morado");
        add("item.ae2.red_smart_dense_cable", "Cable ME denso inteligente rojo");
        add("item.ae2.white_smart_dense_cable", "Cable ME denso inteligente blanco");
        add("item.ae2.yellow_smart_dense_cable", "Cable ME denso inteligente amarillo");

        add("item.ae2.fluix_super_dense_cable", "Cable ME superdenso de fluix");
        add("item.ae2.black_super_dense_cable", "Cable ME superdenso negro");
        add("item.ae2.blue_super_dense_cable", "Cable ME superdenso azul");
        add("item.ae2.brown_super_dense_cable", "Cable ME superdenso marrón");
        add("item.ae2.cyan_super_dense_cable", "Cable ME superdenso cian");
        add("item.ae2.gray_super_dense_cable", "Cable ME superdenso gris");
        add("item.ae2.green_super_dense_cable", "Cable ME superdenso verde");
        add("item.ae2.light_blue_super_dense_cable", "Cable ME superdenso azul claro");
        add("item.ae2.light_gray_super_dense_cable", "Cable ME superdenso gris claro");
        add("item.ae2.lime_super_dense_cable", "Cable ME superdenso verde lima");
        add("item.ae2.magenta_super_dense_cable", "Cable ME superdenso magenta");
        add("item.ae2.orange_super_dense_cable", "Cable ME superdenso naranja");
        add("item.ae2.pink_super_dense_cable", "Cable ME superdenso rosa");
        add("item.ae2.purple_super_dense_cable", "Cable ME superdenso morado");
        add("item.ae2.red_super_dense_cable", "Cable ME superdenso rojo");
        add("item.ae2.white_super_dense_cable", "Cable ME superdenso blanco");
        add("item.ae2.yellow_super_dense_cable", "Cable ME superdenso amarillo");

        add("item.ae2.fluix_hyper_dense_cable", "Cable ME hiperdenso de fluix");
        add("item.ae2.black_hyper_dense_cable", "Cable ME hiperdenso negro");
        add("item.ae2.blue_hyper_dense_cable", "Cable ME hiperdenso azul");
        add("item.ae2.brown_hyper_dense_cable", "Cable ME hiperdenso marrón");
        add("item.ae2.cyan_hyper_dense_cable", "Cable ME hiperdenso cian");
        add("item.ae2.gray_hyper_dense_cable", "Cable ME hiperdenso gris");
        add("item.ae2.green_hyper_dense_cable", "Cable ME hiperdenso verde");
        add("item.ae2.light_blue_hyper_dense_cable", "Cable ME hiperdenso azul claro");
        add("item.ae2.light_gray_hyper_dense_cable", "Cable ME hiperdenso gris claro");
        add("item.ae2.lime_hyper_dense_cable", "Cable ME hiperdenso verde lima");
        add("item.ae2.magenta_hyper_dense_cable", "Cable ME hiperdenso magenta");
        add("item.ae2.orange_hyper_dense_cable", "Cable ME hiperdenso naranja");
        add("item.ae2.pink_hyper_dense_cable", "Cable ME hiperdenso rosa");
        add("item.ae2.purple_hyper_dense_cable", "Cable ME hiperdenso morado");
        add("item.ae2.red_hyper_dense_cable", "Cable ME hiperdenso rojo");
        add("item.ae2.white_hyper_dense_cable", "Cable ME hiperdenso blanco");
        add("item.ae2.yellow_hyper_dense_cable", "Cable ME hiperdenso amarillo");

        add("item.ae2.fluix_ultra_dense_cable", "Cable ME ultradenso de fluix");
        add("item.ae2.black_ultra_dense_cable", "Cable ME ultradenso negro");
        add("item.ae2.blue_ultra_dense_cable", "Cable ME ultradenso azul");
        add("item.ae2.brown_ultra_dense_cable", "Cable ME ultradenso marrón");
        add("item.ae2.cyan_ultra_dense_cable", "Cable ME ultradenso cian");
        add("item.ae2.gray_ultra_dense_cable", "Cable ME ultradenso gris");
        add("item.ae2.green_ultra_dense_cable", "Cable ME ultradenso verde");
        add("item.ae2.light_blue_ultra_dense_cable", "Cable ME ultradenso azul claro");
        add("item.ae2.light_gray_ultra_dense_cable", "Cable ME ultradenso gris claro");
        add("item.ae2.lime_ultra_dense_cable", "Cable ME ultradenso verde lima");
        add("item.ae2.magenta_ultra_dense_cable", "Cable ME ultradenso magenta");
        add("item.ae2.orange_ultra_dense_cable", "Cable ME ultradenso naranja");
        add("item.ae2.pink_ultra_dense_cable", "Cable ME ultradenso rosa");
        add("item.ae2.purple_ultra_dense_cable", "Cable ME ultradenso morado");
        add("item.ae2.red_ultra_dense_cable", "Cable ME ultradenso rojo");
        add("item.ae2.white_ultra_dense_cable", "Cable ME ultradenso blanco");
        add("item.ae2.yellow_ultra_dense_cable", "Cable ME ultradenso amarillo");

        add("item.ae2.fluix_super_smart_cable", "Cable ME superinteligente de fluix");
        add("item.ae2.black_super_smart_cable", "Cable ME superinteligente negro");
        add("item.ae2.blue_super_smart_cable", "Cable ME superinteligente azul");
        add("item.ae2.brown_super_smart_cable", "Cable ME superinteligente marrón");
        add("item.ae2.cyan_super_smart_cable", "Cable ME superinteligente cian");
        add("item.ae2.gray_super_smart_cable", "Cable ME superinteligente gris");
        add("item.ae2.green_super_smart_cable", "Cable ME superinteligente verde");
        add("item.ae2.light_blue_super_smart_cable", "Cable ME superinteligente azul claro");
        add("item.ae2.light_gray_super_smart_cable", "Cable ME superinteligente gris claro");
        add("item.ae2.lime_super_smart_cable", "Cable ME superinteligente verde lima");
        add("item.ae2.magenta_super_smart_cable", "Cable ME superinteligente magenta");
        add("item.ae2.orange_super_smart_cable", "Cable ME superinteligente naranja");
        add("item.ae2.pink_super_smart_cable", "Cable ME superinteligente rosa");
        add("item.ae2.purple_super_smart_cable", "Cable ME superinteligente morado");
        add("item.ae2.red_super_smart_cable", "Cable ME superinteligente rojo");
        add("item.ae2.white_super_smart_cable", "Cable ME superinteligente blanco");
        add("item.ae2.yellow_super_smart_cable", "Cable ME superinteligente amarillo");

        add("item.ae2.fluix_hyper_smart_cable", "Cable ME hiperinteligente de fluix");
        add("item.ae2.black_hyper_smart_cable", "Cable ME hiperinteligente negro");
        add("item.ae2.blue_hyper_smart_cable", "Cable ME hiperinteligente azul");
        add("item.ae2.brown_hyper_smart_cable", "Cable ME hiperinteligente marrón");
        add("item.ae2.cyan_hyper_smart_cable", "Cable ME hiperinteligente cian");
        add("item.ae2.gray_hyper_smart_cable", "Cable ME hiperinteligente gris");
        add("item.ae2.green_hyper_smart_cable", "Cable ME hiperinteligente verde");
        add("item.ae2.light_blue_hyper_smart_cable", "Cable ME hiperinteligente azul claro");
        add("item.ae2.light_gray_hyper_smart_cable", "Cable ME hiperinteligente gris claro");
        add("item.ae2.lime_hyper_smart_cable", "Cable ME hiperinteligente verde lima");
        add("item.ae2.magenta_hyper_smart_cable", "Cable ME hiperinteligente magenta");
        add("item.ae2.orange_hyper_smart_cable", "Cable ME hiperinteligente naranja");
        add("item.ae2.pink_hyper_smart_cable", "Cable ME hiperinteligente rosa");
        add("item.ae2.purple_hyper_smart_cable", "Cable ME hiperinteligente morado");
        add("item.ae2.red_hyper_smart_cable", "Cable ME hiperinteligente rojo");
        add("item.ae2.white_hyper_smart_cable", "Cable ME hiperinteligente blanco");
        add("item.ae2.yellow_hyper_smart_cable", "Cable ME hiperinteligente amarillo");

        add("item.ae2.fluix_ultra_smart_cable", "Cable ME ultrainteligente de fluix");
        add("item.ae2.black_ultra_smart_cable", "Cable ME ultrainteligente negro");
        add("item.ae2.blue_ultra_smart_cable", "Cable ME ultrainteligente azul");
        add("item.ae2.brown_ultra_smart_cable", "Cable ME ultrainteligente marrón");
        add("item.ae2.cyan_ultra_smart_cable", "Cable ME ultrainteligente cian");
        add("item.ae2.gray_ultra_smart_cable", "Cable ME ultrainteligente gris");
        add("item.ae2.green_ultra_smart_cable", "Cable ME ultrainteligente verde");
        add("item.ae2.light_blue_ultra_smart_cable", "Cable ME ultrainteligente azul claro");
        add("item.ae2.light_gray_ultra_smart_cable", "Cable ME ultrainteligente gris claro");
        add("item.ae2.lime_ultra_smart_cable", "Cable ME ultrainteligente verde lima");
        add("item.ae2.magenta_ultra_smart_cable", "Cable ME ultrainteligente magenta");
        add("item.ae2.orange_ultra_smart_cable", "Cable ME ultrainteligente naranja");
        add("item.ae2.pink_ultra_smart_cable", "Cable ME ultrainteligente rosa");
        add("item.ae2.purple_ultra_smart_cable", "Cable ME ultrainteligente morado");
        add("item.ae2.red_ultra_smart_cable", "Cable ME ultrainteligente rojo");
        add("item.ae2.white_ultra_smart_cable", "Cable ME ultrainteligente blanco");
        add("item.ae2.yellow_ultra_smart_cable", "Cable ME ultrainteligente amarillo");

        // Cable parts
        add("item.ae2.cable_energy_acceptor", "Aceptador de energía");
        add("item.ae2.cable_interface", "Interfaz ME");
        add("item.ae2.cable_dense_interface", "Panel de interfaz ME densa");
        add("item.ae2.cable_hyperdense_interface", "Panel de interfaz ME hiperdensa");
        add("item.ae2.cable_quantum_interface", "Panel de interfaz ME cuántica");
        add("item.ae2.cable_interstellar_interface", "Panel de interfaz ME interestelar");
        add("item.ae2.cable_dense_pattern_provider", "Panel proveedor de patrones ME denso");
        add("item.ae2.cable_hyperdense_pattern_provider", "Panel proveedor de patrones ME hiperdenso");
        add("item.ae2.cable_quantum_pattern_provider", "Panel proveedor de patrones ME cuántico");
        add("item.ae2.cable_interstellar_pattern_provider", "Panel proveedor de patrones ME interestelar");
        add("item.ae2.cable_pattern_provider", "Proveedor de patrones ME");

        add("item.ae2.import_bus", "Bus de importación ME");
        add("item.ae2.export_bus", "Bus de exportación ME");
        add("item.ae2.storage_bus", "Bus de almacenamiento ME");
        add("item.ae2.toggle_bus", "Bus de conmutación ME");
        add("item.ae2.inverted_toggle_bus", "Bus de conmutación invertida ME");

        add("item.ae2.formation_plane", "Plano de formación ME");
        add("item.ae2.annihilation_plane", "Plano de aniquilación ME");

        add("item.ae2.level_emitter", "Emisor de nivel ME");
        add("item.ae2.energy_level_emitter", "Emisor de nivel de energía ME");

        add("item.ae2.monitor", "Panel iluminado brillante");
        add("item.ae2.semi_dark_monitor", "Panel iluminado");
        add("item.ae2.dark_monitor", "Panel iluminado oscuro");
        add("item.ae2.storage_monitor", "Monitor de almacenamiento ME");
        add("item.ae2.conversion_monitor", "Monitor de conversión ME");

        add("item.ae2.terminal", "Terminal ME");
        add("item.ae2.crafting_terminal", "Terminal de fabricación ME");
        add("item.ae2.pattern_encoding_terminal", "Terminal de codificación de patrones ME");
        add("item.ae2.pattern_access_terminal", "Terminal de acceso a patrones ME");

        add("item.ae2.me_p2p_tunnel", "Túnel punto a punto ME");
        add("item.ae2.item_p2p_tunnel", "Túnel punto a punto de objetos");
        add("item.ae2.fluid_p2p_tunnel", "Túnel punto a punto de fluidos");
        add("item.ae2.fe_p2p_tunnel", "Túnel punto a punto de energía");
        add("item.ae2.redstone_p2p_tunnel", "Túnel punto a punto de redstone");
        add("item.ae2.light_p2p_tunnel", "Túnel punto a punto de luz");
        add("item.ae2.mana_p2p_tunnel", "Túnel punto a punto de maná");
        add("item.ae2.source_p2p_tunnel", "Túnel punto a punto de Source");
        add("item.ae2.spell_p2p_tunnel", "Túnel punto a punto de hechizos");

        add("item.ae2.filter_terminal", "Terminal de filtros ME");
        add("item.ae2.drive_terminal", "Terminal de discos ME");

        // Network blocks
        add("block.ae2.controller", "Controlador ME");
        add("block.ae2.drive", "Unidad ME");
        add("block.ae2.chest", "Cofre ME");
        add("block.ae2.interface", "Interfaz ME");
        add("block.ae2.pattern_provider", "Proveedor de patrones ME");
        add("block.ae2.dense_interface", "Interfaz ME densa");
        add("block.ae2.hyperdense_interface", "Interfaz ME hiperdensa");
        add("block.ae2.quantum_interface", "Interfaz ME cuántica");
        add("block.ae2.interstellar_interface", "Interfaz ME interestelar");
        add("block.ae2.dense_pattern_provider", "Proveedor de patrones ME denso");
        add("block.ae2.hyperdense_pattern_provider", "Proveedor de patrones ME hiperdenso");
        add("block.ae2.quantum_pattern_provider", "Proveedor de patrones ME cuántico");
        add("block.ae2.interstellar_pattern_provider", "Proveedor de patrones ME interestelar");
        add("block.ae2.io_port", "Puerto de E/S ME");
        add("block.ae2.wireless_access_point", "Punto de acceso inalámbrico ME");
        add("block.ae2.wireless_transceiver", "Transceptor inalámbrico ME");

        add("block.ae2.quantum_ring", "Anillo cuántico ME");
        add("block.ae2.quantum_link", "Cámara de enlace cuántico ME");

        add("block.ae2.spatial_pylon", "Pilón espacial");
        add("block.ae2.spatial_io_port", "Puerto de E/S espacial");
        add("block.ae2.spatial_anchor", "Anclaje espacial");

        add("block.ae2.energy_acceptor", "Aceptador de energía");
        add("block.ae2.source_acceptor", "Aceptador de Source");
        add("item.ae2.cable_source_acceptor", "Aceptador de Source");
        add("block.ae2.fluix_mana_pool", "Pila de maná de fluix");
        add("block.ae2.me_source_jar", "Frasco de Fuente ME");
        add("block.ae2.soul_collector", "Recolector de almas");
        add("block.ae2.soul_broadcast", "Difusor de almas");
        add("item.ae2.range_card", "Tarjeta de alcance");
        add("item.ae2.soul_card", "Tarjeta de almas");
        add("item.ae2.ender_star", "Estrella de Ender");
        add("item.ae2.broadcast_connect_tool", "Herramienta de enlace del difusor");
        add("block.ae2.energy_cell", "Celda de energía");
        add("block.ae2.dense_energy_cell", "Celda de energía densa");
        add("block.ae2.mega_energy_cell", "Celda de energía superdensa");
        add("block.ae2.creative_energy_cell", "Celda de energía creativa");
        add("block.ae2.vibration_chamber", "Cámara de vibración");
        add("block.ae2.crystal_resonance_generator", "Generador de resonancia de cristal");

        add("block.ae2.replenisher", "Reponedor ME");

        // Crafting CPU blocks
        add("block.ae2.crafting_unit", "Unidad de fabricación");
        add("block.ae2.crafting_accelerator", "Unidad de coprocesamiento de fabricación");
        add("block.ae2.dense_crafting_accelerator", "Unidad de coprocesamiento de fabricación densa");
        add("block.ae2.hyperdense_crafting_accelerator", "Unidad de coprocesamiento de fabricación hiperdensa");
        add("block.ae2.quantum_crafting_accelerator", "Unidad de coprocesamiento de fabricación cuántica");
        add("block.ae2.interstellar_crafting_accelerator", "Unidad de coprocesamiento de fabricación interestelar");
        add("block.ae2.crafting_monitor", "Monitor de fabricación");
        add("block.ae2.matrix_frame", "Marco de matriz");

        add("block.ae2.1k_crafting_storage", "Almacenamiento de fabricación de 1k");
        add("block.ae2.4k_crafting_storage", "Almacenamiento de fabricación de 4k");
        add("block.ae2.16k_crafting_storage", "Almacenamiento de fabricación de 16k");
        add("block.ae2.64k_crafting_storage", "Almacenamiento de fabricación de 64k");
        add("block.ae2.256k_crafting_storage", "Almacenamiento de fabricación de 256k");

        addTiers("block.ae2.%s_crafting_storage", "Almacenamiento de fabricación de %s", AE2LanguageOrder.LARGE_TIERS);

        // Machines
        add("block.ae2.inscriber", "Prensador");
        add("block.ae2.inscriber_x8", "Prensador x8");
        add("block.ae2.inscriber_x64", "Prensador x64");
        add("block.ae2.advanced_inscriber", "Prensador avanzado");
        add("block.ae2.advanced_inscriber_x8", "Prensador avanzado x8");
        add("block.ae2.advanced_inscriber_x64", "Prensador avanzado x64");
        add("block.ae2.dense_molecular_assembler", "Ensamblador molecular denso");
        add("block.ae2.hyperdense_molecular_assembler", "Ensamblador molecular hiperdenso");
        add("block.ae2.quantum_molecular_assembler", "Ensamblador molecular cuántico");
        add("block.ae2.interstellar_molecular_assembler", "Ensamblador molecular interestelar");
        add("block.ae2.crystal_growth_chamber", "Cámara de crecimiento de cristales");
        add("block.ae2.dense_crystal_growth_chamber", "Cámara de cristales densa");
        add("block.ae2.hyperdense_crystal_growth_chamber", "Cámara de cristales hiperdensa");
        add("block.ae2.quantum_crystal_growth_chamber", "Cámara de cristales cuántica");
        add("block.ae2.interstellar_crystal_growth_chamber", "Cámara de cristales interestelar");
        add("block.ae2.charger", "Cargador");
        add("block.ae2.crank", "Manivela de madera");
        add("block.ae2.molecular_assembler", "Ensamblador molecular");
        add("block.ae2.growth_accelerator", "Acelerador de crecimiento");
        add("block.ae2.condenser", "Condensador de materia");
        add("block.ae2.condenser_mk1", "Condensador de materia Mk1");
        add("block.ae2.condenser_mk2", "Condensador de materia Mk2");
        add("block.ae2.condenser_mk3", "Condensador de materia Mk3");
        add("block.ae2.condenser_mk4", "Condensador de materia Mk4");
        add("block.ae2.condenser_mk5", "Condensador de materia Mk5");
        add("block.ae2.condenser_mk6", "Condensador de materia Mk6");
        add("block.ae2.condenser_mk7", "Condensador de materia Mk7");
        add("block.ae2.condenser_mk8", "Condensador de materia Mk8");
        add("block.ae2.cell_workbench", "Banco de trabajo de celdas");

        // Storage components and cells
        add("item.ae2.cell_component_1k", "Componente de almacenamiento ME de 1k");
        add("item.ae2.cell_component_4k", "Componente de almacenamiento ME de 4k");
        add("item.ae2.cell_component_16k", "Componente de almacenamiento ME de 16k");
        add("item.ae2.cell_component_64k", "Componente de almacenamiento ME de 64k");
        add("item.ae2.cell_component_256k", "Componente de almacenamiento ME de 256k");

        add("item.ae2.item_cell_housing", "Carcasa de celda de objetos ME (1k-256k)");
        add("item.ae2.item_cell_housing_m", "Carcasa de celda de objetos ME (1M-256M)");
        add("item.ae2.item_cell_housing_b", "Carcasa de celda de objetos ME (1B-256B)");
        add("item.ae2.item_cell_housing_t", "Carcasa de celda de objetos ME (1T-256T)");
        add("item.ae2.item_cell_housing_q", "Carcasa de celda de objetos ME (1Q-256Q)");
        add("item.ae2.item_storage_cell_1k", "Celda de almacenamiento de objetos ME de 1k");
        add("item.ae2.item_storage_cell_4k", "Celda de almacenamiento de objetos ME de 4k");
        add("item.ae2.item_storage_cell_16k", "Celda de almacenamiento de objetos ME de 16k");
        add("item.ae2.item_storage_cell_64k", "Celda de almacenamiento de objetos ME de 64k");
        add("item.ae2.item_storage_cell_256k", "Celda de almacenamiento de objetos ME de 256k");

        add("item.ae2.fluid_cell_housing", "Carcasa de celda de fluidos ME (1k-256k)");
        add("item.ae2.fluid_cell_housing_m", "Carcasa de celda de fluidos ME (1M-256M)");
        add("item.ae2.fluid_cell_housing_b", "Carcasa de celda de fluidos ME (1B-256B)");
        add("item.ae2.fluid_cell_housing_t", "Carcasa de celda de fluidos ME (1T-256T)");
        add("item.ae2.fluid_cell_housing_q", "Carcasa de celda de fluidos ME (1Q-256Q)");
        add("item.ae2.fluid_storage_cell_1k", "Celda de almacenamiento de fluidos ME de 1k");
        add("item.ae2.fluid_storage_cell_4k", "Celda de almacenamiento de fluidos ME de 4k");
        add("item.ae2.fluid_storage_cell_16k", "Celda de almacenamiento de fluidos ME de 16k");
        add("item.ae2.fluid_storage_cell_64k", "Celda de almacenamiento de fluidos ME de 64k");
        add("item.ae2.fluid_storage_cell_256k", "Celda de almacenamiento de fluidos ME de 256k");

        add("item.ae2.portable_item_cell_1k", "Celda de objetos portátil de 1k");
        add("item.ae2.portable_item_cell_4k", "Celda de objetos portátil de 4k");
        add("item.ae2.portable_item_cell_16k", "Celda de objetos portátil de 16k");
        add("item.ae2.portable_item_cell_64k", "Celda de objetos portátil de 64k");
        add("item.ae2.portable_item_cell_256k", "Celda de objetos portátil de 256k");

        add("item.ae2.portable_fluid_cell_1k", "Celda de fluidos portátil de 1k");
        add("item.ae2.portable_fluid_cell_4k", "Celda de fluidos portátil de 4k");
        add("item.ae2.portable_fluid_cell_16k", "Celda de fluidos portátil de 16k");
        add("item.ae2.portable_fluid_cell_64k", "Celda de fluidos portátil de 64k");
        add("item.ae2.portable_fluid_cell_256k", "Celda de fluidos portátil de 256k");

        add("item.ae2.spatial_cell_component_2", "Componente espacial de 2³");
        add("item.ae2.spatial_cell_component_16", "Componente espacial de 16³");
        add("item.ae2.spatial_cell_component_128", "Componente espacial de 128³");
        add("item.ae2.spatial_storage_cell_2", "Celda de almacenamiento espacial de 2³");
        add("item.ae2.spatial_storage_cell_16", "Celda de almacenamiento espacial de 16³");
        add("item.ae2.spatial_storage_cell_128", "Celda de almacenamiento espacial de 128³");

        add("item.ae2.creative_storage_cell", "Celda de almacenamiento ME creativa");
        add("item.ae2.creative_mana_storage_cell", "Celda de maná ME creativa");
        add("item.ae2.view_cell", "Celda de vista");

        addTiers("item.ae2.cell_component_%s", "Componente de almacenamiento ME de %s", AE2LanguageOrder.LARGE_TIERS);

        addTiers("item.ae2.item_storage_cell_%s", "Celda de almacenamiento de objetos ME de %s",
                AE2LanguageOrder.LARGE_TIERS);

        addTiers("item.ae2.fluid_storage_cell_%s", "Celda de almacenamiento de fluidos ME de %s",
                AE2LanguageOrder.LARGE_TIERS);

        addTiers("item.ae2.portable_item_cell_%s", "Celda de objetos portátil de %s", AE2LanguageOrder.LARGE_TIERS);

        addTiers("item.ae2.portable_fluid_cell_%s", "Celda de fluidos portátil de %s", AE2LanguageOrder.LARGE_TIERS);

        addTiers("item.ae2.typeless_item_storage_cell_%s", "Celda de almacenamiento de objetos sin tipos ME de %s",
                AE2LanguageOrder.ALL_TIERS);

        addTiers("item.ae2.typeless_fluid_storage_cell_%s", "Celda de almacenamiento de fluidos sin tipos ME de %s",
                AE2LanguageOrder.ALL_TIERS);

        add("item.ae2.energy_cell_housing", "Carcasa de celda de energía ME (1k-256k)");
        add("item.ae2.energy_cell_housing_m", "Carcasa de celda de energía ME (1M-256M)");
        add("item.ae2.energy_cell_housing_b", "Carcasa de celda de energía ME (1B-256B)");
        add("item.ae2.energy_cell_housing_t", "Carcasa de celda de energía ME (1T-256T)");
        add("item.ae2.energy_cell_housing_q", "Carcasa de celda de energía ME (1Q-256Q)");
        add("item.ae2.xp_cell_housing", "Carcasa de celda de experiencia ME (1k-256k)");
        add("item.ae2.xp_cell_housing_m", "Carcasa de celda de experiencia ME (1M-256M)");
        add("item.ae2.xp_cell_housing_b", "Carcasa de celda de experiencia ME (1B-256B)");
        add("item.ae2.xp_cell_housing_t", "Carcasa de celda de experiencia ME (1T-256T)");
        add("item.ae2.xp_cell_housing_q", "Carcasa de celda de experiencia ME (1Q-256Q)");
        add("item.ae2.mana_cell_housing", "Carcasa de celda de maná ME (1k-256k)");
        add("item.ae2.mana_cell_housing_m", "Carcasa de celda de maná ME (1M-256M)");
        add("item.ae2.mana_cell_housing_b", "Carcasa de celda de maná ME (1B-256B)");
        add("item.ae2.mana_cell_housing_t", "Carcasa de celda de maná ME (1T-256T)");
        add("item.ae2.mana_cell_housing_q", "Carcasa de celda de maná ME (1Q-256Q)");
        add("item.ae2.source_cell_housing", "Carcasa de celda de Source ME (1k-256k)");
        add("item.ae2.source_cell_housing_m", "Carcasa de celda de Source ME (1M-256M)");
        add("item.ae2.source_cell_housing_b", "Carcasa de celda de Source ME (1B-256B)");
        add("item.ae2.source_cell_housing_t", "Carcasa de celda de Source ME (1T-256T)");
        add("item.ae2.source_cell_housing_q", "Carcasa de celda de Source ME (1Q-256Q)");
        add("item.ae2.blood_cell_housing", "Carcasa de celda de sangre ME (1k-256k)");
        add("item.ae2.blood_cell_housing_m", "Carcasa de celda de sangre ME (1M-256M)");
        add("item.ae2.blood_cell_housing_b", "Carcasa de celda de sangre ME (1B-256B)");
        add("item.ae2.blood_cell_housing_t", "Carcasa de celda de sangre ME (1T-256T)");
        add("item.ae2.blood_cell_housing_q", "Carcasa de celda de sangre ME (1Q-256Q)");
        add("item.ae2.soul_cell_housing", "Carcasa de celda de almas ME (1k-256k)");
        add("item.ae2.soul_cell_housing_m", "Carcasa de celda de almas ME (1M-256M)");
        add("item.ae2.soul_cell_housing_b", "Carcasa de celda de almas ME (1B-256B)");
        add("item.ae2.soul_cell_housing_t", "Carcasa de celda de almas ME (1T-256T)");
        add("item.ae2.soul_cell_housing_q", "Carcasa de celda de almas ME (1Q-256Q)");

        addTiers("item.ae2.energy_storage_cell_%s", "Celda de almacenamiento de energía ME de %s",
                AE2LanguageOrder.ALL_TIERS);

        addTiers("item.ae2.xp_storage_cell_%s", "Celda de almacenamiento de experiencia ME de %s",
                AE2LanguageOrder.ALL_TIERS);

        addTiers("item.ae2.mana_storage_cell_%s", "Celda de almacenamiento de maná ME de %s",
                AE2LanguageOrder.ALL_TIERS);

        addTiers("item.ae2.source_storage_cell_%s", "Celda de almacenamiento de Source ME de %s",
                AE2LanguageOrder.ALL_TIERS);

        addTiers("item.ae2.blood_storage_cell_%s", "Celda de almacenamiento de sangre ME de %s",
                AE2LanguageOrder.ALL_TIERS);

        addTiers("item.ae2.soul_storage_cell_%s", "Celda de almacenamiento de almas ME de %s",
                AE2LanguageOrder.ALL_TIERS);

        addTiers("item.ae2.portable_mana_cell_%s", "Celda de maná portátil de %s", AE2LanguageOrder.ALL_TIERS);

        addTiers("item.ae2.portable_source_cell_%s", "Celda de Source portátil de %s", AE2LanguageOrder.ALL_TIERS);

        // Upgrade cards
        add("item.ae2.basic_card", "Tarjeta básica");
        add("item.ae2.advanced_card", "Tarjeta avanzada");

        add("item.ae2.redstone_card", "Tarjeta de redstone");
        add("item.ae2.capacity_card", "Tarjeta de capacidad");
        add("item.ae2.void_card", "Tarjeta de destrucción de desbordamiento");
        add("item.ae2.fuzzy_card", "Tarjeta difusa");
        add("item.ae2.speed_card", "Tarjeta de aceleración");
        add("item.ae2.inverter_card", "Tarjeta inversora");
        add("item.ae2.crafting_card", "Tarjeta de fabricación");
        add("item.ae2.equal_distribution_card", "Tarjeta de distribución equitativa");
        add("item.ae2.energy_card", "Tarjeta de energía");
        add("item.ae2.greater_energy_card", "Tarjeta de energía superior");
        add("item.ae2.dense_upgrade", "Mejora densa");
        add("item.ae2.bulk_cell_component", "Componente de almacenamiento a granel");
        add("item.ae2.bulk_item_cell", "Celda de almacenamiento de objetos a granel");
        add("item.ae2.compression_card", "Tarjeta de compresión");
        add("item.ae2.decompression_module", "Módulo de descompresión");
        add("item.ae2.cell_dock", "Base de celdas ME");
        add("item.ae2.portable_cell_workbench", "Banco de trabajo de celdas portátil");

        add("item.ae2.infinite_range_card", "Tarjeta de alcance infinito");
        add("item.ae2.dimensional_card", "Tarjeta dimensional");
        add("item.ae2.quantum_bridge_card", "Tarjeta de puente cuántico");
        add("item.ae2.magnet_card", "Tarjeta magnética");
        add("item.ae2.import_card", "Tarjeta de importación");
        add("item.ae2.export_card", "Tarjeta de exportación");
        add("item.ae2.feeding_card", "Tarjeta de alimentación");

        // Patterns
        add("item.ae2.blank_pattern", "Patrón en blanco");
        add("item.ae2.pattern_package", "Paquete de patrones");
        add("item.ae2.crafting_pattern", "Patrón de fabricación");
        add("item.ae2.processing_pattern", "Patrón de procesamiento");
        add("item.ae2.smithing_table_pattern", "Patrón de mesa de herrería");
        add("item.ae2.stonecutting_pattern", "Patrón de cortapiedras");

        // Tools
        add("item.ae2.guide", "Guía");
        add("item.ae2.meteorite_compass", "Brújula de meteoritos");
        add("item.ae2.memory_card", "Tarjeta de memoria");
        add("item.ae2.network_tool", "Herramienta de red");

        add("item.ae2.wireless_terminal", "Terminal inalámbrica");
        add("item.ae2.wireless_crafting_terminal", "Terminal de fabricación inalámbrica");

        add("item.ae2.charged_staff", "Bastón cargado");
        add("item.ae2.entropy_manipulator", "Manipulador de entropía");
        add("item.ae2.color_applicator", "Aplicador de color");
        add("item.ae2.matter_cannon", "Cañón de materia");

        add("item.ae2.certus_quartz_wrench", "Llave inglesa de cuarzo certus");
        add("item.ae2.certus_quartz_cutting_knife", "Cuchillo de corte de cuarzo certus");
        add("item.ae2.certus_quartz_sword", "Espada de cuarzo certus");
        add("item.ae2.certus_quartz_shovel", "Pala de cuarzo certus");
        add("item.ae2.certus_quartz_pickaxe", "Pico de cuarzo certus");
        add("item.ae2.certus_quartz_axe", "Hacha de cuarzo certus");
        add("item.ae2.certus_quartz_hoe", "Azada de cuarzo certus");

        add("item.ae2.nether_quartz_wrench", "Llave inglesa de cuarzo del Nether");
        add("item.ae2.nether_quartz_cutting_knife", "Cuchillo de corte de cuarzo del Nether");
        add("item.ae2.nether_quartz_sword", "Espada de cuarzo del Nether");
        add("item.ae2.nether_quartz_shovel", "Pala de cuarzo del Nether");
        add("item.ae2.nether_quartz_pickaxe", "Pico de cuarzo del Nether");
        add("item.ae2.nether_quartz_axe", "Hacha de cuarzo del Nether");
        add("item.ae2.nether_quartz_hoe", "Azada de cuarzo del Nether");

        add("item.ae2.fluix_upgrade_smithing_template", "Mejora de fluix");
        add("item.ae2.fluix_sword", "Espada de fluix");
        add("item.ae2.fluix_shovel", "Pala de fluix");
        add("item.ae2.fluix_pickaxe", "Pico de fluix");
        add("item.ae2.fluix_axe", "Hacha de fluix");
        add("item.ae2.fluix_hoe", "Azada de fluix");

        add("item.ae2.wireless_pattern_encoding_terminal", "Terminal inalámbrica de codificación de patrones");
        add("item.ae2.wireless_pattern_access_terminal", "Terminal inalámbrica de acceso a patrones");
        add("item.ae2.wireless_filter_terminal", "Terminal inalámbrica de filtros");
        add("item.ae2.wireless_drive_terminal", "Terminal inalámbrica de discos");
        add("item.ae2.wireless_universal_terminal", "Terminal universal inalámbrica");

        // Paint balls
        add("item.ae2.black_paint_ball", "Bola de pintura negra");
        add("item.ae2.blue_paint_ball", "Bola de pintura azul");
        add("item.ae2.brown_paint_ball", "Bola de pintura marrón");
        add("item.ae2.cyan_paint_ball", "Bola de pintura cian");
        add("item.ae2.gray_paint_ball", "Bola de pintura gris");
        add("item.ae2.green_paint_ball", "Bola de pintura verde");
        add("item.ae2.light_blue_paint_ball", "Bola de pintura azul claro");
        add("item.ae2.light_gray_paint_ball", "Bola de pintura gris claro");
        add("item.ae2.lime_paint_ball", "Bola de pintura verde lima");
        add("item.ae2.magenta_paint_ball", "Bola de pintura magenta");
        add("item.ae2.orange_paint_ball", "Bola de pintura naranja");
        add("item.ae2.pink_paint_ball", "Bola de pintura rosa");
        add("item.ae2.purple_paint_ball", "Bola de pintura morada");
        add("item.ae2.red_paint_ball", "Bola de pintura roja");
        add("item.ae2.white_paint_ball", "Bola de pintura blanca");
        add("item.ae2.yellow_paint_ball", "Bola de pintura amarilla");

        add("item.ae2.black_lumen_paint_ball", "Bola de pintura luminosa negra");
        add("item.ae2.blue_lumen_paint_ball", "Bola de pintura luminosa azul");
        add("item.ae2.brown_lumen_paint_ball", "Bola de pintura luminosa marrón");
        add("item.ae2.cyan_lumen_paint_ball", "Bola de pintura luminosa cian");
        add("item.ae2.gray_lumen_paint_ball", "Bola de pintura luminosa gris");
        add("item.ae2.green_lumen_paint_ball", "Bola de pintura luminosa verde");
        add("item.ae2.light_blue_lumen_paint_ball", "Bola de pintura luminosa azul claro");
        add("item.ae2.light_gray_lumen_paint_ball", "Bola de pintura luminosa gris claro");
        add("item.ae2.lime_lumen_paint_ball", "Bola de pintura luminosa verde lima");
        add("item.ae2.magenta_lumen_paint_ball", "Bola de pintura luminosa magenta");
        add("item.ae2.orange_lumen_paint_ball", "Bola de pintura luminosa naranja");
        add("item.ae2.pink_lumen_paint_ball", "Bola de pintura luminosa rosa");
        add("item.ae2.purple_lumen_paint_ball", "Bola de pintura luminosa morada");
        add("item.ae2.red_lumen_paint_ball", "Bola de pintura luminosa roja");
        add("item.ae2.white_lumen_paint_ball", "Bola de pintura luminosa blanca");
        add("item.ae2.yellow_lumen_paint_ball", "Bola de pintura luminosa amarilla");

        // World blocks
        add("block.ae2.flawless_budding_quartz", "Brotador de cuarzo certus impecable");
        add("block.ae2.flawed_budding_quartz", "Brotador de cuarzo certus defectuoso");
        add("block.ae2.chipped_budding_quartz", "Brotador de cuarzo certus astillado");
        add("block.ae2.damaged_budding_quartz", "Brotador de cuarzo certus dañado");

        add("block.ae2.small_quartz_bud", "Brote de cuarzo certus pequeño");
        add("block.ae2.medium_quartz_bud", "Brote de cuarzo certus mediano");
        add("block.ae2.large_quartz_bud", "Brote de cuarzo certus grande");
        add("block.ae2.quartz_cluster", "Cúmulo de cuarzo certus");

        add("block.ae2.mysterious_cube", "Cubo misterioso");
        add("block.ae2.not_so_mysterious_cube", "Cubo no tan misterioso");
        add("block.ae2.sky_stone_chest", "Cofre de piedra del cielo");
        add("block.ae2.smooth_sky_stone_chest", "Cofre de piedra del cielo lisa");
        add("block.ae2.sky_stone_tank", "Tanque de piedra del cielo");

        add("block.ae2.quartz_fixture", "Accesorio de cuarzo cargado");
        add("block.ae2.light_detector", "Accesorio de detección de luz");
        add("block.ae2.tiny_tnt", "Dinamita diminuta");
        add("block.ae2.paint", "Pintura");

        add("block.ae2.certus_quartz_ore", "Mena de cuarzo certus");
        add("block.ae2.deepslate_certus_quartz_ore", "Mena de cuarzo certus de pizarra profunda");
        add("block.ae2.charged_certus_quartz_ore", "Mena de cuarzo certus cargado");
        add("block.ae2.deepslate_charged_certus_quartz_ore", "Mena de cuarzo certus cargado de pizarra profunda");

        // Building blocks
        add("block.ae2.quartz_glass", "Cristal de cuarzo");
        add("block.ae2.quartz_vibrant_glass", "Cristal de cuarzo vibrante");

        add("block.ae2.fluix_block", "Bloque de fluix");
        add("block.ae2.fluix_slab", "Losa de fluix");
        add("block.ae2.fluix_stairs", "Escaleras de fluix");
        add("block.ae2.fluix_wall", "Muro de fluix");

        add("block.ae2.quartz_block", "Bloque de cuarzo certus");
        add("block.ae2.quartz_slab", "Losa de cuarzo certus");
        add("block.ae2.quartz_stairs", "Escaleras de cuarzo certus");
        add("block.ae2.quartz_wall", "Muro de cuarzo certus");

        add("block.ae2.cut_quartz_block", "Bloque de cuarzo certus cortado");
        add("block.ae2.cut_quartz_slab", "Losa de cuarzo certus cortado");
        add("block.ae2.cut_quartz_stairs", "Escaleras de cuarzo certus cortado");
        add("block.ae2.cut_quartz_wall", "Muro de cuarzo certus cortado");

        add("block.ae2.smooth_quartz_block", "Bloque de cuarzo certus liso");
        add("block.ae2.smooth_quartz_slab", "Losa de cuarzo certus liso");
        add("block.ae2.smooth_quartz_stairs", "Escaleras de cuarzo certus liso");
        add("block.ae2.smooth_quartz_wall", "Muro de cuarzo certus liso");

        add("block.ae2.quartz_bricks", "Ladrillos de cuarzo certus");
        add("block.ae2.quartz_brick_slab", "Losa de ladrillos de cuarzo certus");
        add("block.ae2.quartz_brick_stairs", "Escaleras de ladrillos de cuarzo certus");
        add("block.ae2.quartz_brick_wall", "Muro de ladrillos de cuarzo certus");

        add("block.ae2.chiseled_quartz_block", "Bloque de cuarzo certus cincelado");
        add("block.ae2.chiseled_quartz_slab", "Losa de cuarzo certus cincelado");
        add("block.ae2.chiseled_quartz_stairs", "Escaleras de cuarzo certus cincelado");
        add("block.ae2.chiseled_quartz_wall", "Muro de cuarzo certus cincelado");

        add("block.ae2.quartz_pillar", "Pilar de cuarzo certus");
        add("block.ae2.quartz_pillar_slab", "Losa de pilar de cuarzo certus");
        add("block.ae2.quartz_pillar_stairs", "Escaleras de pilar de cuarzo certus");
        add("block.ae2.quartz_pillar_wall", "Muro de pilar de cuarzo certus");

        add("block.ae2.sky_stone_block", "Piedra del cielo");
        add("block.ae2.sky_stone_slab", "Losa de piedra del cielo");
        add("block.ae2.sky_stone_stairs", "Escaleras de piedra del cielo");
        add("block.ae2.sky_stone_wall", "Muro de piedra del cielo");

        add("block.ae2.smooth_sky_stone_block", "Bloque de piedra del cielo lisa");
        add("block.ae2.smooth_sky_stone_slab", "Losa de piedra del cielo lisa");
        add("block.ae2.smooth_sky_stone_stairs", "Escaleras de piedra del cielo lisa");
        add("block.ae2.smooth_sky_stone_wall", "Muro de piedra del cielo lisa");

        add("block.ae2.sky_stone_brick", "Ladrillos de piedra del cielo");
        add("block.ae2.sky_stone_brick_slab", "Losa de ladrillos de piedra del cielo");
        add("block.ae2.sky_stone_brick_stairs", "Escaleras de ladrillos de piedra del cielo");
        add("block.ae2.sky_stone_brick_wall", "Muro de ladrillos de piedra del cielo");

        add("block.ae2.sky_stone_small_brick", "Ladrillos pequeños de piedra del cielo");
        add("block.ae2.sky_stone_small_brick_slab", "Losa de ladrillos pequeños de piedra del cielo");
        add("block.ae2.sky_stone_small_brick_stairs", "Escaleras de ladrillos pequeños de piedra del cielo");
        add("block.ae2.sky_stone_small_brick_wall", "Muro de ladrillos pequeños de piedra del cielo");

        // Sky stone variants
        add("block.ae2.sky_stone_cell_workbench", "Banco de trabajo de celdas de piedra del cielo");
        add("block.ae2.sky_stone_charger", "Cargador de piedra del cielo");
        add("block.ae2.sky_stone_condenser", "Condensador de materia de piedra del cielo");
        add("block.ae2.sky_stone_controller", "Controlador ME de piedra del cielo");
        add("block.ae2.sky_stone_crafting_accelerator", "Unidad de coprocesamiento de fabricación de piedra del cielo");
        add("block.ae2.sky_stone_crafting_monitor", "Monitor de fabricación de piedra del cielo");
        add("block.ae2.sky_stone_crafting_unit", "Unidad de fabricación de piedra del cielo");
        add("block.ae2.sky_stone_crank", "Manivela de madera de piedra del cielo");
        add("block.ae2.sky_stone_creative_energy_cell", "Celda de energía creativa de piedra del cielo");
        add("block.ae2.sky_stone_crystal_resonance_generator",
                "Generador de resonancia de cristal de piedra del cielo");
        add("block.ae2.sky_stone_dense_energy_cell", "Celda de energía densa de piedra del cielo");
        add("block.ae2.sky_stone_drive", "Unidad ME de piedra del cielo");
        add("block.ae2.sky_stone_energy_acceptor", "Aceptador de energía de piedra del cielo");
        add("block.ae2.sky_stone_energy_cell", "Celda de energía de piedra del cielo");
        add("block.ae2.sky_stone_growth_accelerator", "Acelerador de crecimiento de piedra del cielo");
        add("block.ae2.sky_stone_inscriber", "Prensador de piedra del cielo");
        add("block.ae2.sky_stone_interface", "Interfaz ME de piedra del cielo");
        add("block.ae2.sky_stone_io_port", "Puerto de E/S ME de piedra del cielo");
        add("block.ae2.sky_stone_me_chest", "Cofre ME de piedra del cielo");
        add("block.ae2.sky_stone_molecular_assembler", "Ensamblador molecular de piedra del cielo");
        add("block.ae2.sky_stone_pattern_provider", "Proveedor de patrones ME de piedra del cielo");
        add("block.ae2.sky_stone_quantum_ring", "Anillo cuántico ME de piedra del cielo");
        add("block.ae2.sky_stone_quartz_fixture", "Accesorio de cuarzo cargado de piedra del cielo");
        add("block.ae2.sky_stone_spatial_anchor", "Anclaje espacial de piedra del cielo");
        add("block.ae2.sky_stone_spatial_io_port", "Puerto de E/S espacial de piedra del cielo");
        add("block.ae2.sky_stone_spatial_pylon", "Pilón espacial de piedra del cielo");
        add("block.ae2.sky_stone_vibration_chamber", "Cámara de vibración de piedra del cielo");
        add("block.ae2.sky_stone_wireless_access_point", "Punto de acceso inalámbrico ME de piedra del cielo");

        addTiers("block.ae2.sky_stone_%s_crafting_storage", "Almacenamiento de fabricación de %s de piedra del cielo",
                AE2LanguageOrder.SMALL_TIERS);

        add("item.ae2.sky_stone_annihilation_plane", "Plano de aniquilación ME de piedra del cielo");
        add("item.ae2.sky_stone_cable_anchor", "Anclaje de cable de piedra del cielo");
        add("item.ae2.sky_stone_cable_energy_acceptor", "Aceptador de energía de piedra del cielo");
        add("item.ae2.sky_stone_cable_interface", "Interfaz ME de piedra del cielo");
        add("item.ae2.sky_stone_cable_pattern_provider", "Proveedor de patrones ME de piedra del cielo");
        add("item.ae2.sky_stone_conversion_monitor", "Monitor de conversión ME de piedra del cielo");
        add("item.ae2.sky_stone_crafting_terminal", "Terminal de fabricación ME de piedra del cielo");
        add("item.ae2.sky_stone_dark_monitor", "Panel iluminado oscuro de piedra del cielo");
        add("item.ae2.sky_stone_energy_level_emitter", "Emisor de nivel de energía ME de piedra del cielo");
        add("item.ae2.sky_stone_export_bus", "Bus de exportación ME de piedra del cielo");
        add("item.ae2.sky_stone_fe_p2p_tunnel", "Túnel punto a punto de energía de piedra del cielo");
        add("item.ae2.sky_stone_fluid_p2p_tunnel", "Túnel punto a punto de fluidos de piedra del cielo");
        add("item.ae2.sky_stone_formation_plane", "Plano de formación ME de piedra del cielo");
        add("item.ae2.sky_stone_import_bus", "Bus de importación ME de piedra del cielo");
        add("item.ae2.sky_stone_inverted_toggle_bus", "Bus de conmutación invertida ME de piedra del cielo");
        add("item.ae2.sky_stone_item_p2p_tunnel", "Túnel punto a punto de objetos de piedra del cielo");
        add("item.ae2.sky_stone_level_emitter", "Emisor de nivel ME de piedra del cielo");
        add("item.ae2.sky_stone_light_p2p_tunnel", "Túnel punto a punto de luz de piedra del cielo");
        add("item.ae2.sky_stone_me_p2p_tunnel", "Túnel punto a punto ME de piedra del cielo");
        add("item.ae2.sky_stone_monitor", "Panel iluminado brillante de piedra del cielo");
        add("item.ae2.sky_stone_pattern_access_terminal", "Terminal de acceso a patrones ME de piedra del cielo");
        add("item.ae2.sky_stone_pattern_encoding_terminal",
                "Terminal de codificación de patrones ME de piedra del cielo");
        add("item.ae2.sky_stone_redstone_p2p_tunnel", "Túnel punto a punto de redstone de piedra del cielo");
        add("item.ae2.sky_stone_semi_dark_monitor", "Panel iluminado de piedra del cielo");
        add("item.ae2.sky_stone_storage_bus", "Bus de almacenamiento ME de piedra del cielo");
        add("item.ae2.sky_stone_storage_monitor", "Monitor de almacenamiento ME de piedra del cielo");
        add("item.ae2.sky_stone_terminal", "Terminal ME de piedra del cielo");
        add("item.ae2.sky_stone_toggle_bus", "Bus de conmutación ME de piedra del cielo");

        // Internal and development items
        add("item.ae2.missing_content", "Contenido faltante");
        add("item.ae2.wrapped_generic_stack", "Stack genérico envuelto");

        add("item.ae2.debug_card", "Dev.DebugCard");
        add("item.ae2.debug_replicator_card", "Dev.ReplicatorCard");
        add("item.ae2.debug_eraser", "Dev.Eraser");
        add("item.ae2.debug_meteorite_placer", "Dev.MeteoritePlacer");

        add("block.ae2.debug_cube_gen", "Dev.CubeGen");
        add("block.ae2.debug_energy_gen", "Dev.EnergyGen");
        add("block.ae2.debug_item_gen", "Dev.ItemGen");
        add("block.ae2.debug_phantom_node", "Dev.PhantomNode");

        // GUI: screen titles
        add("gui.ae2.MEChest", "Cofre ME");
        add("gui.ae2.Drive", "Unidad ME");
        add("gui.ae2.Interface", "Interfaz ME");
        add("gui.ae2.Interfaces", "Interfaces ME");
        add("gui.ae2.CraftingInterface", "Proveedor de patrones ME");
        add("gui.ae2.IOPort", "Puerto de E/S ME");
        add("gui.ae2.Wireless", "Punto de acceso inalámbrico");
        add("gui.ae2.QuantumLinkChamber", "Cámara de enlace cuántico");

        add("gui.ae2.ImportBus", "Bus de importación ME");
        add("gui.ae2.ExportBus", "Bus de exportación ME");
        add("gui.ae2.IOBuses", "Bus de importación/exportación ME");
        add("gui.ae2.StorageBus", "Bus de almacenamiento");
        add("gui.ae2.FormationPlane", "Plano de formación");
        add("gui.ae2.LevelEmitter", "Emisor de nivel ME");
        add("gui.ae2.EnergyLevelEmitter", "Emisor de nivel de energía ME");

        add("gui.ae2.ImportBusFluids", "Bus de importación de fluidos ME");
        add("gui.ae2.ExportBusFluids", "Bus de exportación de fluidos ME");
        add("gui.ae2.StorageBusFluids", "Bus de almacenamiento de fluidos");

        add("gui.ae2.Inscriber", "Prensador");
        add("gui.ae2.SlotBuddingBest", "%s o %s");
        add("gui.ae2.SlotBase", "Base: %s");
        add("gui.ae2.SlotBaseHint", "%s se rompe en ella, y el catalizador la renueva");
        add("gui.ae2.SlotCatalyst", "Catalizador: %s");
        add("gui.ae2.SlotCatalystHint", "Renueva un nivel un brotador desgastado, y la base en %s");
        add("gui.ae2.DamagedRecycle", "Se rompen en %s, que el catalizador renueva");
        add("gui.ae2.DamagedKeep", "Se conservan: no crece nada de ellos, y esperan a renovarse");
        add("gui.ae2.DamagedConsume", "Se rompen y desaparecen");
        add("gui.ae2.ChargeOutput", "Salida cargada");
        add("gui.ae2.ChargeOutputOn",
                "Los cristales salen como %s, por %s AE más cada uno. Si son el catalizador, primero llenan su ranura");
        add("gui.ae2.ChargeOutputOff", "Los cristales salen como %s");
        add("gui.ae2.RefillCatalyst", "Reponer catalizador");
        add("gui.ae2.RefillCatalystOn", "Toma %s de la red ME para mantener llena la ranura del catalizador");
        add("gui.ae2.RefillCatalystOff",
                "La ranura del catalizador solo se llena a mano, con tuberías y buses, o con los cristales cargados que hace esta cámara");
        add("gui.ae2.BulkCellAmount", "Contiene: %s %s");
        add("gui.ae2.BulkCellMismatch", "El contenido no coincide con la partición y solo se puede sacar.");
        add("gui.ae2.BulkCellPartition", "Particionada para: %s");
        add("gui.ae2.BulkCellNotPartitioned", "Particiónala primero en un banco de trabajo de celdas.");
        add("gui.ae2.BulkCellRemaining", "Más: %s %s");
        add("gui.ae2.BulkCellCutoff", "Guardado como: %s");
        add("gui.ae2.BulkCellCutoffButton", "Guardar como");
        add("gui.ae2.CraftingJob", "Trabajo de fabricación %s de %s");
        add("gui.ae2.NextCraftingJob", "Siguiente trabajo de fabricación");
        add("gui.ae2.PreviousCraftingJob", "Trabajo de fabricación anterior");
        add("gui.ae2.UpgradeTitle", "Mejora:");
        add("gui.ae2.UpgradeHint",
                "Agáchate y haz clic derecho en la máquina colocada: conserva lo que contiene.");
        add("gui.ae2.UpgradeEmptyFirst", "Vacía la máquina primero: se perderían sus trabajos.");
        add("gui.ae2.TopPressLocked", "Prensa superior: bloqueada");
        add("gui.ae2.TopPressUnlocked", "Prensa superior: desbloqueada");
        add("gui.ae2.BottomPressLocked", "Prensa inferior: bloqueada");
        add("gui.ae2.BottomPressUnlocked", "Prensa inferior: desbloqueada");
        add("gui.ae2.PressLockedHint", "Las tuberías y los buses no pueden sacar esta prensa");
        add("gui.ae2.PressUnlockedHint",
                "Las tuberías y los buses pueden sacar esta prensa: por su propio lado con lados separados, o si no cuando ya no queda entrada");
        add("gui.ae2.PressUnlockedSidesHint",
                "Las tuberÃ­as y los buses pueden sacar esta prensa por su propio lado con lados separados");
        add("gui.ae2.MolecularAssembler", "Ensamblador molecular");
        add("gui.ae2.Condenser", "Condensador de materia");
        add("gui.ae2.CondenserSelectOutput", "Elegir producto");
        add("gui.ae2.CondenserRequiredPower", "Materia necesaria: %s");
        add("gui.ae2.CondenserMissingRecipe",
                "La receta %s ya no existe. No acepta nada hasta que elijas otro producto.");
        add("gui.ae2.VibrationChamber", "Cámara de vibración");
        add("gui.ae2.CellWorkbench", "Banco de trabajo de celdas");
        add("gui.ae2.SkyChest", "Cofre de piedra del cielo");
        add("gui.ae2.SpatialIOPort", "Puerto de E/S espacial");
        add("gui.ae2.SpatialAnchor", "Anclaje espacial");

        add("gui.ae2.Terminal", "Terminal");
        add("gui.ae2.CraftingTerminal", "Terminal de fabricación");
        add("gui.ae2.PatternEncoding", "Codificación de patrones");
        add("gui.ae2.PatternAccessTerminal", "Terminal de acceso a patrones");
        add("gui.ae2.PatternAccessTerminalShort", "Term. de acc. a patrones");
        add("gui.ae2.WirelessTerminal", "Terminal inalámbrica");
        add("gui.ae2.WirelessTerminals", "Terminales inalámbricas");
        add("gui.ae2.PortableCell", "Celda portátil");
        add("gui.ae2.PortableCells", "Celdas portátiles");
        add("gui.ae2.StorageCells", "Celdas de almacenamiento ME");

        add("gui.ae2.NetworkTool", "Herramienta de red");
        add("gui.ae2.UpgradeToolbelt", "Cinturón de mejoras");
        add("gui.ae2.QuartzCuttingKnife", "Cuchillo de corte de cuarzo");
        add("gui.ae2.QuartzTools", "Herramientas de cuarzo");
        add("gui.ae2.Priority", "Prioridad");
        add("gui.ae2.PriorityInsertionHint", "Inserción: Prioridad más alta primero");
        add("gui.ae2.PriorityExtractionHint", "Extracción: Prioridad más baja primero");

        add("gui.ae2.Replenisher", "Reponedor ME");
        add("gui.ae2.FilterTerminal", "Terminal de filtros");
        add("gui.ae2.DriveTerminal", "Terminal de discos");
        add("gui.ae2.WirelessSettings", "Ajustes inalámbricos");
        add("gui.ae2.WirelessMagnetFilter", "Filtro del imán");
        add("gui.ae2.WirelessTrash", "Papelera");
        add("gui.ae2.InputTagTitle", "Etiquetas de fabricación");

        // GUI: buttons and words used in several screens
        add("gui.ae2.Next", "Siguiente");
        add("gui.ae2.Start", "Iniciar");
        add("gui.ae2.Cancel", "Cancelar");
        add("gui.ae2.Suspend", "Suspender");
        add("gui.ae2.Resume", "Reanudar");
        add("gui.ae2.Set", "Establecer");
        add("gui.ae2.Clean", "Limpiar");
        add("gui.ae2.Config", "Configuración");
        add("gui.ae2.Yes", "Sí");
        add("gui.ae2.No", "No");
        add("gui.tooltips.ae2.On", "Encendido");
        add("gui.tooltips.ae2.Off", "Apagado");

        add("gui.ae2.And", "y");
        add("gui.ae2.Or", "o");
        add("gui.ae2.Of", "de");
        add("gui.ae2.With", "con");
        add("gui.ae2.Nothing", "Nada");
        add("gui.ae2.Empty", "Vacío");
        add("gui.ae2.Blank", "Vacío");
        add("gui.ae2.Deprecated", "Obsoleto");
        add("gui.tooltips.ae2.NoSuchMessage", "No existe tal mensaje");

        add("gui.ae2.Items", "Objetos");
        add("gui.ae2.Fluids", "Fluidos");
        add("gui.ae2.Types", "Tipos");
        add("gui.ae2.Stored", "Almacenado");
        add("gui.ae2.StoredItems", "Objetos almacenados");
        add("gui.ae2.StoredFluids", "Fluidos almacenados");
        add("gui.ae2.Stores", "Almacena");
        add("gui.tooltips.ae2.Amount", "Cantidad: %d");

        add("gui.ae2.SelectAmount", "Seleccionar cantidad");
        add("gui.ae2.InvalidNumber", "Por favor, introduce un número o una expresión matemática, por ejemplo: 3*4");
        add("gui.ae2.NumberNonInteger", "Debe ser un número entero");
        add("gui.ae2.NumberLessThanMinValue", "Por favor, introduce un número mayor o igual a %s");
        add("gui.ae2.NumberGreaterThanMaxValue", "Por favor, introduce un número menor o igual a %s");

        add("gui.tooltips.ae2.LeftClick", "Clic izquierdo");
        add("gui.tooltips.ae2.RightClick", "Clic derecho");
        add("gui.tooltips.ae2.MiddleClick", "Clic central");
        add("gui.tooltips.ae2.MouseButton", "Botón %d del ratón");
        add("gui.tooltips.ae2.SetAction", "%s: Establecer %s");
        add("gui.tooltips.ae2.StoreAction", "%s: Almacenar %s");
        add("gui.tooltips.ae2.ModifyAmountAction", "%s: Modificar cantidad");
        add("gui.ae2.PressShiftForFullList", "Pulsa [Shift] para ver la lista completa");

        add("gui.tooltips.ae2.OpenGuide", "Abrir guía");
        add("gui.tooltips.ae2.OpenGuideDetail", "Obtén ayuda de la guía de AE2");
        add("gui.tooltips.ae2.Clear", "Borrar");
        add("gui.tooltips.ae2.ClearSettings", "Borrar configuración/ajustes");

        add("gui.tooltips.ae2.DurationFormatDays", "%sd");
        add("gui.tooltips.ae2.DurationFormatHours", "%sh");
        add("gui.tooltips.ae2.DurationFormatMinutes", "%sm");
        add("gui.tooltips.ae2.DurationFormatSeconds", "%ss");
        add("gui.ae2.ETAFormat", "HH:mm:ss");

        add("gui.tooltips.ae2.SideAny", "cualquier lado");
        add("gui.tooltips.ae2.SideTop", "arriba");
        add("gui.tooltips.ae2.SideBottom", "abajo");
        add("gui.tooltips.ae2.SideFront", "el frente");
        add("gui.tooltips.ae2.SideBack", "atrás");
        add("gui.tooltips.ae2.SideLeft", "la izquierda");
        add("gui.tooltips.ae2.SideRight", "la derecha");
        add("gui.tooltips.ae2.CanInsertFrom", "Se puede insertar desde %s");
        add("gui.tooltips.ae2.CanExtractFrom", "Se puede extraer desde %s");

        add("gui.ae2.units.appliedenergistics", "AE");
        add("gui.ae2.units.fe", "FE");
        add("gui.tooltips.ae2.PowerUnits", "Unidades de energía");

        add("gui.ae2.Fluix", "Fluix");
        add("gui.ae2.Lumen", "Luminoso");
        add("gui.ae2.Black", "Negro");
        add("gui.ae2.Blue", "Azul");
        add("gui.ae2.Brown", "Marrón");
        add("gui.ae2.Cyan", "Cian");
        add("gui.ae2.Gray", "Gris");
        add("gui.ae2.Green", "Verde");
        add("gui.ae2.LightBlue", "Azul claro");
        add("gui.ae2.LightGray", "Gris claro");
        add("gui.ae2.Lime", "Verde lima");
        add("gui.ae2.Magenta", "Magenta");
        add("gui.ae2.Orange", "Naranja");
        add("gui.ae2.Pink", "Rosa");
        add("gui.ae2.Purple", "Morado");
        add("gui.ae2.Red", "Rojo");
        add("gui.ae2.White", "Blanco");
        add("gui.ae2.Yellow", "Amarillo");

        // GUI: settings buttons
        add("gui.tooltips.ae2.RedstoneMode", "Modo de redstone");
        add("gui.tooltips.ae2.AlwaysActive", "Siempre activo");
        add("gui.tooltips.ae2.ActiveWithoutSignal", "Activo sin señal");
        add("gui.tooltips.ae2.ActiveWithSignal", "Activo con señal");
        add("gui.tooltips.ae2.ActiveOnPulse", "Activar una vez por pulso");

        add("gui.tooltips.ae2.LevelType", "Tipo de nivel");
        add("gui.tooltips.ae2.LevelType_Item", "Objeto");
        add("gui.tooltips.ae2.LevelType_Energy", "Energía");
        add("gui.tooltips.ae2.EmitLevelsBelow", "Emitir cuando los niveles estén por debajo del límite.");
        add("gui.tooltips.ae2.EmitLevelAbove", "Emitir cuando los niveles sean iguales o superiores al límite.");

        add("gui.tooltips.ae2.EmitterMode", "Modo de emisor de fabricación");
        add("gui.tooltips.ae2.CraftViaRedstone", "Emitir redstone para fabricar el objeto.");
        add("gui.tooltips.ae2.EmitWhenCrafting", "Emitir redstone mientras el objeto se está fabricando.");

        add("gui.tooltips.ae2.Craft", "Comportamiento de fabricación");
        add("gui.tooltips.ae2.CraftOnly", "No usar objetos almacenados, solo fabricar objetos mientras se exporta.");
        add("gui.tooltips.ae2.CraftEither", "Usar objetos almacenados o fabricar objetos mientras se exporta.");

        add("gui.tooltips.ae2.FuzzyMode", "Comparación difusa");
        add("gui.tooltips.ae2.FZIgnoreAll", "Coincidir con cualquiera");
        add("gui.tooltips.ae2.FZPercent_25", "Separar por daño al 25%");
        add("gui.tooltips.ae2.FZPercent_50", "Separar por daño al 50%");
        add("gui.tooltips.ae2.FZPercent_75", "Separar por daño al 75%");
        add("gui.tooltips.ae2.FZPercent_99", "Separar objetos dañados");

        add("gui.tooltips.ae2.IOMode", "Modo de entrada/salida");
        add("gui.tooltips.ae2.Read", "Solo extraer");
        add("gui.tooltips.ae2.Write", "Solo insertar");
        add("gui.tooltips.ae2.ReadWrite", "Bidireccional");

        add("gui.tooltips.ae2.FilterOnExtract", "Operaciones filtradas");
        add("gui.tooltips.ae2.FilterOnExtractEnabled", "Filtrar en inserción y extracción.");
        add("gui.tooltips.ae2.FilterOnExtractDisabled", "Filtrar solo en inserción.");

        add("gui.tooltips.ae2.ReportInaccessibleItems", "Reportar objetos inaccesibles");
        add("gui.tooltips.ae2.ReportInaccessibleItemsYes", "Sí: Los objetos que no se pueden extraer serán visibles.");
        add("gui.tooltips.ae2.ReportInaccessibleItemsNo", "No: Solo se mostrarán los objetos extraíbles.");
        add("gui.tooltips.ae2.ReportInaccessibleFluids", "Reportar fluidos inaccesibles");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsYes", "Sí: Los fluidos que no se pueden extraer serán visibles.");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsNo", "No: Solo se mostrarán los fluidos extraíbles.");

        add("gui.tooltips.ae2.PartitionStorage", "Particionar almacenamiento");
        add("gui.tooltips.ae2.PartitionStorageHint",
                "Configura la partición según los objetos almacenados actualmente.");
        add("gui.ae2.CopyMode", "Modo de copia");
        add("gui.ae2.CopyModeDesc",
                "Controla si el contenido del panel de configuración se borra cuando retiras la celda.");

        add("gui.tooltips.ae2.BlockPlacement", "Colocación de bloques");
        add("gui.tooltips.ae2.BlockPlacementYes", "Los bloques se colocarán como bloque.");
        add("gui.tooltips.ae2.BlockPlacementNo", "Los bloques se soltarán como objeto.");

        add("gui.tooltips.ae2.SchedulingMode", "Modo de programación");
        add("gui.tooltips.ae2.SchedulingModeDefault",
                "Exporta el primer objeto hasta que la red esté vacía, luego intenta con los siguientes.");
        add("gui.tooltips.ae2.SchedulingModeRoundRobin", "Exporta los objetos por turnos.");
        add("gui.tooltips.ae2.SchedulingModeRandom", "Exporta objetos en modo aleatorio.");

        add("gui.tooltips.ae2.InterfaceBlockingMode", "Modo de bloqueo");
        add("gui.tooltips.ae2.Blocking",
                "No empujar los ingredientes de fabricación si el inventario contiene una entrada de patrón.");
        add("gui.tooltips.ae2.NonBlocking", "Ignorar el contenido del inventario de destino.");
        add("gui.tooltips.ae2.InterfaceCraftingMode", "Modo de fabricación");
        add("gui.tooltips.ae2.InterfaceSetStockAmount", "Establecer cantidad a almacenar");

        add("gui.tooltips.ae2.LockCraftingMode", "Bloquear fabricación");
        add("gui.tooltips.ae2.LockCraftingModeNone", "Nunca");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneHigh", "Con señal de redstone");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneLow", "Sin señal de redstone");
        add("gui.tooltips.ae2.LockCraftingUntilRedstonePulse", "Hasta que se reciba un pulso de redstone");
        add("gui.tooltips.ae2.LockCraftingUntilResultReturned",
                "Hasta que se devuelva el resultado primario de fabricación");
        add("gui.ae2.CraftingLockIsLocked", "Fabricación bloqueada");
        add("gui.ae2.CraftingLockIsUnlocked", "Fabricación desbloqueada");

        add("gui.tooltips.ae2.TransferDirection", "Dirección de transferencia");
        add("gui.tooltips.ae2.TransferToStorageCell", "Transferir datos a la celda de almacenamiento");
        add("gui.tooltips.ae2.TransferToNetwork", "Transferir datos a la red");

        add("gui.tooltips.ae2.OperationMode", "Modo de operación");
        add("gui.tooltips.ae2.MoveWhenEmpty", "Mover a salida cuando esté vacío.");
        add("gui.tooltips.ae2.MoveWhenWorkIsDone", "Mover a salida cuando el trabajo esté hecho.");
        add("gui.tooltips.ae2.MoveWhenFull", "Mover a salida cuando esté lleno.");

        add("gui.tooltips.ae2.CondenserOutput", "Condensador ME - Salida");
        add("gui.tooltips.ae2.Trash", "Destruir objetos");
        add("gui.tooltips.ae2.MatterBalls", "Condensar en bolas de materia\n%s por objeto");
        add("gui.tooltips.ae2.Singularity", "Condensar en singularidades\n%s por objeto");

        add("gui.tooltips.ae2.InscriberSideness", "Modo de acceso de automatización");
        add("gui.tooltips.ae2.InscriberSidenessSeparate",
                "La automatización puede acceder a ranuras desde lados específicos. Se puede extraer de las ranuras superior e inferior.");
        add("gui.tooltips.ae2.InscriberSidenessCombined",
                "La automatización puede acceder a cualquier ranura desde cualquier lado. No se puede extraer de las ranuras de entrada.");
        add("gui.tooltips.ae2.AutoExport", "Auto-exportar");
        add("gui.tooltips.ae2.AutoExportOn",
                "Los objetos producidos se auto-exportarán a través de cualquier lado de extracción.");
        add("gui.tooltips.ae2.AutoExportOff", "Los objetos producidos no se auto-exportarán.");
        add("gui.tooltips.ae2.InscriberBufferSize", "Tamaño de stack de ranuras de entrada");
        add("gui.tooltips.ae2.InscriberBufferHigh", "Stackear a 64");
        add("gui.tooltips.ae2.InscriberBufferLow", "Stackear a 4");
        add("gui.tooltips.ae2.InscriberBufferVeryLow", "Stackear a 1");

        add("gui.tooltips.ae2.OverlayMode", "Modo de superposición");
        add("gui.tooltips.ae2.OverlayModeYes", "Muestra el área cargada dentro del mundo.");
        add("gui.tooltips.ae2.OverlayModeNo", "El área cargada está oculta.");

        add("gui.ae2.TransparentFacades", "Fachadas transparentes");
        add("gui.ae2.TransparentFacadesHint",
                "Controla la visibilidad de las fachadas mientras la herramienta de red está en tu acceso rápido.");

        add("gui.tooltips.ae2.ItemId", "ID del objeto");
        add("gui.tooltips.ae2.CraftableFirst", "Fabricables primero");
        add("gui.tooltips.ae2.RecentlyChanged", "Cambiados recientemente");
        add("gui.tooltips.ae2.JeiBookmarksFirst", "Favoritos de JEI primero");
        add("gui.ae2.TagFilterPlaceholder", "Filtro por etiquetas...");
        add("gui.ae2.TagFilterTooltip",
                "Exporta todo lo que coincida con las etiquetas, por ejemplo: c:ores/* & !c:ores/coal. Operadores: | & ! ( ) *. Ignora las ranuras de filtro.");
        add("exported_setting.ae2.exported_tag_filter", "Filtro de etiquetas");
        add("gui.ae2.ReplenisherKeepExcess", "Sobrante: se queda en el reponedor");
        add("gui.ae2.ReplenisherReturnExcess", "Sobrante: vuelve a la red");
        add("gui.ae2.ReplenisherSetAmountHint", "Clic central para indicar la cantidad");

        // GUI: terminals
        add("gui.tooltips.ae2.SortBy", "Ordenar por");
        add("gui.tooltips.ae2.ItemName", "Nombre de objeto");
        add("gui.tooltips.ae2.NumberOfItems", "Número de objetos");
        add("gui.tooltips.ae2.Mod", "Mod");
        add("gui.tooltips.ae2.SortOrder", "Orden de clasificación");
        add("gui.tooltips.ae2.Ascending", "Ascendente");
        add("gui.tooltips.ae2.Descending", "Descendente");

        add("gui.tooltips.ae2.View", "Ver");
        add("gui.tooltips.ae2.StoredItems", "Objetos almacenados");
        add("gui.tooltips.ae2.StoredCraftable", "Almacenado / Fabricable");
        add("gui.tooltips.ae2.Craftable", "Fabricable");
        add("gui.tooltips.ae2.TypeFilter", "Filtrar tipos");
        add("gui.ae2.ConfigureVisibleTypes", "Configurar tipos visibles");
        add("gui.ae2.ConfigureImportedTypes", "Configurar tipos importados");
        add("gui.ae2.TerminalViewCellsTooltip", "Celdas de vista");

        add("gui.tooltips.ae2.TerminalStyle", "Estilo de terminal");
        add("gui.tooltips.ae2.TerminalStyle_Small", "Terminal centrada pequeña");
        add("gui.tooltips.ae2.TerminalStyle_Medium", "Terminal centrada mediana");
        add("gui.tooltips.ae2.TerminalStyle_Tall", "Terminal centrada alta");
        add("gui.tooltips.ae2.TerminalStyle_Full", "Terminal de altura completa");

        add("gui.ae2.TerminalSettingsTitle", "Configuración de la terminal");
        add("gui.tooltips.ae2.TerminalSettings", "Configuración de la terminal");
        add("gui.ae2.TerminalSettingsPinAutoCraftedItems",
                "Fijar objetos fabricados automáticamente en la primera fila");
        add("gui.ae2.TerminalSettingsNotifyForFinishedJobs",
                "Notificar sobre trabajos de fabricación finalizados (requiere terminal inalámbrica)");
        add("gui.ae2.TerminalSettingsClearGridOnClose",
                "Borrar automáticamente la cuadrícula de la terminal al cerrar (si es aplicable)");

        add("gui.ae2.SearchPlaceholder", "Buscar...");
        add("gui.ae2.SearchTooltip", "Buscar en nombre");
        add("gui.ae2.SearchTooltipModId", "Usa @ para buscar por mod (@ae2)");
        add("gui.ae2.SearchTooltipItemId", "Usa * para buscar por id (*cell)");
        add("gui.ae2.SearchTooltipTag", "Usa # para buscar por etiquetas (#ingot)");
        add("gui.ae2.SearchTooltipToolTips", "Usa $ para buscar en descripciones ($looting)");

        add("gui.ae2.SearchSettingsTitle", "Configuración de búsqueda");
        add("gui.tooltips.ae2.SearchSettingsTooltip", "Mostrar configuración de búsqueda");
        add("gui.ae2.SearchSettingsUseInternalSearch", "Usar AE");
        add("gui.ae2.SearchSettingsUseExternalSearch", "Usar %s");
        add("gui.ae2.SearchSettingsAutoFocus", "Auto-enfocar al abrir");
        add("gui.ae2.SearchSettingsRememberSearch", "Recordar última búsqueda");
        add("gui.ae2.SearchSettingsClearExternal", "Limpiar búsqueda de %s al abrir");
        add("gui.ae2.SearchSettingsSyncWithExternal", "Sincronizar con búsqueda de %s");
        add("gui.ae2.SearchSettingsReplaceWithExternal", "Reemplazar con búsqueda de %s");

        add("gui.tooltips.ae2.FilterMode", "Modo de filtro de búsqueda");
        add("gui.tooltips.ae2.FilterModeClear", "Borrar en cada apertura.");
        add("gui.tooltips.ae2.FilterModeKeep", "Restaurar filtro de búsqueda anterior.");
        add("gui.tooltips.ae2.InventoryTweaks", "Ajustes de inventario");
        add("gui.tooltips.ae2.TrashController", "Eliminación al pulsar Shift / Espacio.");

        add("gui.tooltips.ae2.StoredAmount", "Almacenado: %s");
        add("gui.tooltips.ae2.RequestableAmount", "Solicitable: %s");
        add("gui.tooltips.ae2.Serial", "Serie: %d");
        add("gui.ae2.ShowingOf", "Mostrando %d de %d");

        add("gui.tooltips.ae2.Stash", "Almacenar objetos");
        add("gui.tooltips.ae2.StashDesc", "Devolver objetos en la cuadrícula de fabricación al almacenamiento de red.");
        add("gui.tooltips.ae2.StashToPlayer", "Tomar objetos");
        add("gui.tooltips.ae2.StashToPlayerDesc",
                "Devolver objetos en la cuadrícula de fabricación al inventario del jugador.");

        add("gui.tooltips.ae2.InterfaceTerminalDisplayMode", "Modo de visualización");
        add("gui.tooltips.ae2.ShowAllProviders", "Mostrar todos los proveedores de patrones");
        add("gui.tooltips.ae2.ShowVisibleProviders", "Mostrar proveedores de patrones visibles");
        add("gui.tooltips.ae2.ShowNonFullProviders", "Mostrar proveedores de patrones visibles con ranuras vacías");
        add("gui.ae2.PatternAccessTerminalHint", "Mostrar u ocultar en la terminal de acceso a patrones.");
        add("gui.ae2.AttachedTo", "Adjunto a: %s");
        add("gui.ae2.Unattached", "No adjunto");
        add("gui.ae2.AdjacentToDifferentMachines", "Adyacente a diferentes máquinas");

        add("gui.ae2.TerminalSettingsDarkMode", "Usar modo oscuro");
        add("gui.ae2.TerminalPinnedEntry", "Fijado: pulsa %s o Alt + clic para quitarlo");
        add("gui.ae2.TerminalFavoriteEntry", "Favorito: %s + clic izquierdo para quitarlo");
        add("gui.ae2.StorageWarningTypesTitle", "Avisos de almacenamiento");
        add("gui.ae2.StorageWarningChoose", "Elegir avisos");
        add("gui.ae2.StorageWarningEnabled", "Avisar cuando el almacenamiento esté casi lleno");
        add("gui.ae2.StorageWarningTitle", "El almacenamiento está casi lleno");
        add("gui.ae2.StorageWarningBytes", "- %s: %s%% de espacio libre");
        add("gui.ae2.StorageWarningTypes", "- %s: %s%% de tipos libres");
        add("gui.ae2.StorageWarningIgnore", "Ignorar");

        add("gui.ae2.PatternTerminalSettingsTitle", "Ajustes de patrones");
        add("gui.ae2.TerminalSettingsRestockPatterns", "Rellenar los patrones en blanco por montones");
        add("gui.ae2.TerminalSettingsReturnPattern", "Botón para volver a dejar en blanco un patrón");
        add("gui.ae2.ReturnPattern", "Volver a dejar en blanco");
        add("gui.ae2.upload.SettingButton", "Botón para subir patrones a un proveedor");
        add("gui.ae2.upload.SettingAutoUpload", "Subir sin preguntar si solo coincide uno");
        add("gui.ae2.upload.UploadButton", "Subir el patrón a un proveedor");
        add("gui.ae2.upload.ProviderTitle", "Elegir proveedor de patrones");
        add("gui.ae2.upload.Search", "Buscar proveedor");
        add("gui.ae2.upload.NoProviders", "No hay proveedores disponibles");
        add("gui.ae2.upload.NoMatch", "Ningún proveedor coincide con la búsqueda");
        add("gui.ae2.upload.BackTooltip", "Volver a la terminal de codificación de patrones");
        add("gui.ae2.upload.AutoUpload", "Automático: %s");
        add("gui.ae2.upload.AutoUploadTooltip", "Subir sin preguntar cuando un solo proveedor coincide con la receta");
        add("gui.ae2.upload.On", "Sí");
        add("gui.ae2.upload.Off", "No");
        add("gui.ae2.upload.Uploaded", "Patrón subido a: %s");
        add("gui.ae2.upload.UploadFailed", "No se pudo subir el patrón al proveedor de patrones");
        add("gui.ae2.upload.MappingManagement", "Asociaciones");
        add("gui.ae2.upload.MappingTitle", "Asociaciones de tipos de receta");
        add("gui.ae2.upload.MappingFilter", "Filtrar");
        add("gui.ae2.upload.MappingKey", "ID o nombre del tipo de receta");
        add("gui.ae2.upload.MappingValue", "Nombre que buscar");
        add("gui.ae2.upload.MappingAdd", "Asociar");
        add("gui.ae2.upload.MappingNew", "Nueva");
        add("gui.ae2.upload.MappingSave", "Guardar");
        add("gui.ae2.upload.MappingDelete", "Borrar");
        add("gui.ae2.upload.MappingReload", "Recargar");
        add("gui.ae2.upload.MappingPage", "Página %s/%s, %s entradas");
        add("gui.ae2.upload.MappingRequired", "Hacen falta el tipo de receta y el nombre");
        add("gui.ae2.upload.MappingSaved", "Asociación guardada");
        add("gui.ae2.upload.MappingSaveFailed", "No se pudo guardar la asociación");
        add("gui.ae2.upload.MappingDeleted", "Asociación borrada");
        add("gui.ae2.upload.MappingDeleteFailed", "No se pudo borrar la asociación");
        add("gui.ae2.upload.MappingReloaded", "Asociaciones recargadas");

        add("gui.ae2.TransceiverApply", "Fijar");
        add("gui.ae2.TransceiverSender", "Modo: emisor");
        add("gui.ae2.TransceiverReceiver", "Modo: receptor");
        add("gui.ae2.TransceiverNoFrequency", "Escribe un nombre de frecuencia");
        add("gui.ae2.TransceiverNoSender", "Emisor no cargado");
        add("gui.ae2.TransceiverDuplicateSender", "Otro emisor usa este nombre");
        add("gui.ae2.TransceiverOtherDimension", "El emisor está en otra dimensión");
        add("gui.ae2.TransceiverNoReceivers", "Sin receptores enlazados");
        add("gui.ae2.TransceiverLinked", "Enlazado con el emisor");
        add("gui.ae2.TransceiverReceivers", "Receptores enlazados: %s");
        add("gui.ae2.TransceiverChannels", "Canales en uso: %s");

        // Occultism
        add("block.ae2.soul_reliquary", "Altar de almas");
        add("item.ae2.reliquary_card_range", "Tarjeta de alcance del altar");
        add("item.ae2.reliquary_card_amplifier", "Tarjeta amplificadora del altar");
        add("item.ae2.soul_designator", "Designador de almas");
        add("item.ae2.mob_soul_storage_cell_1k", "Celda de almacenamiento de almas de criaturas ME de 1k");
        add("item.ae2.mob_soul_storage_cell_4k", "Celda de almacenamiento de almas de criaturas ME de 4k");
        add("item.ae2.mob_soul_storage_cell_16k", "Celda de almacenamiento de almas de criaturas ME de 16k");
        add("item.ae2.mob_soul_storage_cell_64k", "Celda de almacenamiento de almas de criaturas ME de 64k");
        add("item.ae2.spirit_quartz", "Cuarzo espiritual");
        add("item.ae2.anima_alloy_ingot", "Aleación de ánima");
        add("item.ae2.anima_press", "Prensa de inscripción de ánima");
        add("item.ae2.printed_anima_circuit", "Circuito de ánima impreso");
        add("item.ae2.anima_processor", "Procesador de ánima");
        add("item.ae2.chalk_anima", "Tiza de ánima");
        add("item.ae2.chalk_anima_impure", "Tiza de ánima impura");
        add("block.ae2.chalk_glyph_anima", "Glifo de tiza de ánima");
        add("ritual.ae2.sacrifice.anima_donors", "una criatura común");
        add("ritual.ae2.craft_anima_alloy.started", "Empieza el ritual: crear aleación de ánima.");
        add("ritual.ae2.craft_anima_alloy.finished", "Ritual completado: crear aleación de ánima.");
        add("ritual.ae2.craft_anima_alloy.interrupted", "Ritual interrumpido: crear aleación de ánima.");
        add("ritual.ae2.craft_anima_alloy.conditions",
                "No se cumplen todos los requisitos para este ritual.");
        add("ritual.ae2.craft_anima_press.started", "Empieza el ritual: crear prensa de ánima.");
        add("ritual.ae2.craft_anima_press.finished", "Ritual completado: crear prensa de ánima.");
        add("ritual.ae2.craft_anima_press.interrupted", "Ritual interrumpido: crear prensa de ánima.");
        add("ritual.ae2.craft_anima_press.conditions",
                "No se cumplen todos los requisitos para este ritual.");
        add("multiblock.ae2.anima_djinni", "Círculo de ánima");
        add("book.ae2.anima_djinni.name", "Círculo de ánima");
        add("book.ae2.anima_djinni.description", "Para rituales de Applied Energistics 2");
        add("book.ae2.anima_djinni.page0.title", "Círculo de ánima");
        add("book.ae2.anima_djinni.page0.text",
                "**Propósito:** crear aleación de ánima y la prensa de ánima.\\\n\\\nLa tiza de ánima se hace con tiza blanca impura, dos de cuarzo espiritual y arena o tierra de almas, y se purifica en el fuego espiritual. El cuarzo espiritual es cuarzo certus cargado lanzado al fuego espiritual.\\\n\\\nLos ingredientes van en cuencos de sacrificio cercanos, como en cualquier otro ritual.");
        add("book.ae2.anima_djinni.page2.title", "Materiales");
        add("book.ae2.anima_djinni.page2.text",
                "- 1 cuenco ritual dorado, en el centro\n- 16 glifos de tiza de ánima\n- 4 glifos base de cualquier color\n- 4 glifos base que no sean blancos\n- 4 glifos morados\n- 16 glifos verde lima\n- 4 velas\n- 4 calaveras de esqueleto");
        add("gui.ae2.occultism.MobSouls", "Almas de criaturas");
        add("gui.ae2.occultism.SoulOf", "Alma de %s");
        add("gui.ae2.occultism.RangeCardHint", "+%s de radio");
        add("gui.ae2.occultism.AmplifierCardHint",
                "+1 alma por criatura, pero cada una cuesta mucha más energía");
        add("gui.ae2.occultism.AltarArea", "Área: %s×%s×%s");
        add("gui.ae2.occultism.AltarHarvested", "Almas recogidas: %s");
        add("gui.ae2.occultism.AltarNoRoom", "No hay espacio en la red para esta alma");
        add("gui.ae2.occultism.AltarOffline", "Sin canal o energía");
        add("gui.ae2.occultism.AltarFilterMode", "Modo del filtro");
        add("gui.ae2.occultism.AltarWhitelist",
                "Solo recoge las almas de las criaturas del filtro, o todas si está vacío.");
        add("gui.ae2.occultism.AltarBlacklist",
                "Recoge las almas de todas las criaturas menos las del filtro.");
        add("gui.ae2.occultism.AltarShowRange", "Mostrar alcance");
        add("gui.ae2.occultism.AltarShowRangeHint",
                "Marca con partículas el área donde las criaturas dan su alma.");
        add("gui.ae2.occultism.AltarTagTooltip",
                "También filtra las criaturas por sus etiquetas: | & ! ( ) *. Ejemplo: minecraft:undead & !minecraft:skeletons");
        add("gui.ae2.occultism.DesignatorLinked", "Enlazado al altar de almas en %s, %s, %s");
        add("gui.ae2.occultism.DesignatorNotLinked",
                "Sin enlazar: agáchate y haz clic derecho en un altar de almas");
        add("gui.ae2.occultism.DesignatorUnavailable",
                "El altar de almas ya no existe, no está cargado o está en otra dimensión");
        add("gui.ae2.occultism.DesignatorAdded", "%s: añadido al filtro");
        add("gui.ae2.occultism.DesignatorRemoved", "%s: quitado del filtro");
        add("gui.ae2.occultism.DesignatorFull", "El filtro está lleno");
        add("gui.ae2.occultism.DesignatorSoulless", "%s: no tiene un alma que recoger");
        add("gui.ae2.occultism.DesignatorTarget", "Altar de almas: %s, %s, %s");
        add("gui.ae2.occultism.DesignatorHint",
                "Clic derecho en una criatura para añadirla al filtro o quitarla");
        add("exported_setting.ae2.exported_filter_blacklist", "Modo del filtro");

        // Ritual Chamber of Occultism
        add("block.ae2.ritual_chamber", "Cámara de rituales");
        add("block.ae2.ritual_chamber_foliot", "Cámara de rituales: Foliot");
        add("block.ae2.ritual_chamber_djinni", "Cámara de rituales: Djinni");
        add("block.ae2.ritual_chamber_afrit", "Cámara de rituales: Afrit");
        add("block.ae2.ritual_chamber_marid", "Cámara de rituales: Marid");
        add("item.ae2.thaumaturgic_card_celerity", "Tarjeta taumatúrgica: Celeridad");
        add("item.ae2.thaumaturgic_card_epiphany", "Tarjeta taumatúrgica: Epifanía");
        add("gui.ae2.occultism.SpiritNone", "Vacía");
        add("gui.ae2.occultism.SpiritFoliot", "Foliot");
        add("gui.ae2.occultism.SpiritDjinni", "Djinni");
        add("gui.ae2.occultism.SpiritUnboundAfrit", "Afrit desatado");
        add("gui.ae2.occultism.SpiritAfrit", "Afrit");
        add("gui.ae2.occultism.SpiritMarid", "Marid");
        add("gui.ae2.occultism.SpiritWild", "Espíritu salvaje");
        add("gui.ae2.occultism.SpiritEldritch", "Espíritu ancestral");
        add("gui.ae2.occultism.AnimaCircle", "Círculo de ánima");
        add("gui.ae2.occultism.LineCraft", "Fabricación");
        add("gui.ae2.occultism.LinePossess", "Posesión");
        add("gui.ae2.occultism.LineContact", "Contacto");
        add("gui.ae2.occultism.LineAnima", "Ánima");
        add("gui.ae2.occultism.ChamberLine", "%s: %s/%s");
        add("gui.ae2.occultism.ChamberComplete", "Completa");
        add("gui.ae2.occultism.ChamberAdvance", "Aprender: %s");
        add("gui.ae2.occultism.ChamberSpirit", "Espíritu: %s");
        add("gui.ae2.occultism.ChamberRituals", "Rituales: %s/%s");
        add("gui.ae2.occultism.ChamberRitualsTime", "Rituales: %s/%s, %s s");
        add("gui.ae2.occultism.ChamberCoProcessors", "Coprocesadores: %s");
        add("gui.ae2.occultism.ChamberNoCoProcessors", "Sin coprocesadores");
        add("gui.ae2.occultism.ChamberNoEnergy", "Falta energía");
        add("gui.ae2.occultism.ChamberNeedsSpirit", "Requiere: %s");
        add("gui.ae2.occultism.ChamberEvolving", "Evolucionando…");
        add("gui.ae2.occultism.ChamberGlyphs", "Glifos: %s/%s");
        add("gui.ae2.occultism.ChamberGlyphsHint", "Cada glifo gasta un uso de la tiza");
        add("gui.ae2.occultism.ChamberItems", "Objetos: %s/%s");
        add("gui.ae2.occultism.ChamberUnlocks", "Desbloquea los rituales de:");
        add("gui.ae2.occultism.ChamberUnlocksMore", "… y %s más");
        add("gui.ae2.occultism.ChamberUnlocksNothing", "No desbloquea rituales que la cámara pueda hacer");
        add("gui.ae2.occultism.CelerityCardHint", "Rituales y máquinas espirituales 4 veces más rápidos");
        add("gui.ae2.occultism.EpiphanyCardHint", "Rituales instantáneos. Máquinas espirituales 8 veces más rápidas");

        // Summoner of Occultism
        add("block.ae2.summoner", "Invocador");
        add("block.ae2.summon_anchor", "Ancla de invocación");
        add("block.ae2.soul_emitter", "Emisor de almas");
        add("block.ae2.ritual_terminal", "Terminal de rituales");
        add("gui.ae2.occultism.SpiritUnboundMarid", "Marid desatado");
        add("gui.ae2.occultism.SpiritResurrected", "Espíritu resucitado");
        add("gui.ae2.occultism.LineSummon", "Invocación");
        add("gui.ae2.occultism.LineResurrect", "Resurrección");
        add("gui.ae2.occultism.Summons", "Invocaciones");
        add("gui.ae2.occultism.SummonSoul", "Invocar: %s");
        add("gui.ae2.occultism.SummonerRequest", "Invocar");
        add("gui.ae2.occultism.SummonerRequestHint",
                "Invoca esa cantidad, uno tras otro. Un pulso de redstone repite lo último que se pidió.");
        add("gui.ae2.occultism.SummonerKeep", "Mantener");
        add("gui.ae2.occultism.SummonerKeepHint",
                "Invoca otra criatura cada vez que haya cerca menos de las suyas que este número");
        add("gui.ae2.occultism.SummonerStop", "Detener");
        add("gui.ae2.occultism.SummonerStopHint",
                "Devuelve los ingredientes de la invocación en curso, y olvida la cola y las criaturas por mantener");
        add("gui.ae2.occultism.SummonerSelect", "Elige un alma o ritual");
        add("gui.ae2.occultism.SummonerEmpty", "No hay almas en la red, ni cámaras que sepan invocar");
        add("gui.ae2.occultism.SummonerEnergy", "Energía: %s AE");
        add("gui.ae2.occultism.SummonerPlaceHere", "Lugar: encima");
        add("gui.ae2.occultism.SummonerPlaceAnchor", "Lugar: ancla %s/%s");
        add("gui.ae2.occultism.SummonerPlaceHint",
                "Las anclas de invocación se enlazan con el designador de almas");
        add("gui.ae2.occultism.SummonerPlaceAt", "Ancla en %s, %s, %s");
        add("gui.ae2.occultism.SummonerIdle", "En espera");
        add("gui.ae2.occultism.SummonerWorking", "%s: %s%%");
        add("gui.ae2.occultism.SummonerQueue", "En la cola: %s");
        add("gui.ae2.occultism.SummonerKeeping", "Manteniendo: %s/%s");
        add("gui.ae2.occultism.SummonerMissing", "Falta");
        add("gui.ae2.occultism.SummonerGivenBack", "Se devuelve después");
        add("gui.ae2.occultism.SummonerStored", "En la red: %s");
        add("gui.ae2.occultism.SummonerProblemUnknown", "Esto ya no se puede invocar");
        add("gui.ae2.occultism.SummonerProblemPentacle", "Ninguna cámara de la red conoce su pentáculo");
        add("gui.ae2.occultism.SummonerProblemInputs", "Falta: %s");
        add("gui.ae2.occultism.SummonerProblemEnergy", "Falta energía: %s AE");
        add("gui.ae2.occultism.SummonerProblemSpace", "No hay espacio para la criatura");
        add("gui.ae2.occultism.SummonerProblemAnchor", "El ancla ya no está o no está cargada");
        add("gui.ae2.occultism.SummonerProblemPlayer", "Quien lo pidió tiene que estar conectado");
        add("gui.ae2.occultism.SummonerProblemQueue", "La cola está llena");
        add("gui.ae2.occultism.SummonerProblemFailed", "La invocación falló");
        add("gui.ae2.occultism.DesignatorSummoner", "Enlazado al Invocador en %s, %s, %s");
        add("gui.ae2.occultism.DesignatorSummonerTarget", "Invocador: %s, %s, %s");
        add("gui.ae2.occultism.DesignatorSummonerHint",
                "Shift + clic derecho en un ancla de invocación para usarla o dejar de usarla");
        add("gui.ae2.occultism.DesignatorNoSummoner", "Primero haz Shift + clic derecho en un Invocador");
        add("gui.ae2.occultism.DesignatorSummonerUnavailable",
                "El Invocador ya no está, no está cargado o está en otra dimensión");
        add("gui.ae2.occultism.DesignatorAnchorLinked", "El Invocador ahora usa esta ancla");
        add("gui.ae2.occultism.DesignatorAnchorUnlinked", "El Invocador ya no usa esta ancla");
        add("gui.ae2.occultism.DesignatorAnchorsFull", "El Invocador tiene demasiadas anclas");
        add("gui.ae2.occultism.EmitterAmount", "Almas en la red: %s");
        add("gui.ae2.occultism.EmitterNoMob", "Falta un alma, gema o huevo");
        add("gui.ae2.occultism.TerminalEmpty", "No hay cámaras ni invocadores en la red");
        add("gui.ae2.occultism.TerminalStop", "Detener");

        // Ritual infusions of Occultism
        add("item.ae2.iesnium_alloy_ingot", "Latón salomónico");
        add("ritual.ae2.sacrifice.conclave_offerings", "un invocador, vindicador, devastador o piglin bruto");
        add("ritual.ae2.craft_iesnium_alloy.started", "Empieza el ritual: crear latón salomónico.");
        add("ritual.ae2.craft_iesnium_alloy.finished", "Ritual completado: crear latón salomónico.");
        add("ritual.ae2.craft_iesnium_alloy.interrupted", "Ritual interrumpido: crear latón salomónico.");
        add("ritual.ae2.craft_iesnium_alloy.conditions",
                "No se cumplen todos los requisitos de este ritual.");
        add("ritual.ae2.infuse.started", "Empieza la infusión.");
        add("ritual.ae2.infuse.finished", "Infusión completada.");
        add("ritual.ae2.infuse.interrupted", "La infusión se interrumpió.");
        add("ritual.ae2.infuse.conditions",
                "No se cumplen todos los requisitos, o el objeto ya tiene una infusión.");
        add("multiblock.ae2.anima_foliot", "Círculo menor de ánima");
        add("multiblock.ae2.anima_afrit", "Círculo mayor de ánima");
        add("multiblock.ae2.anima_marid", "Gran círculo de Salomón");
        add("book.ae2.anima_foliot.page0.text",
                "**Propósito:** infundir cascos y botas.\\\n\\\nPon la pieza en el cuenco dorado y los ingredientes en cuencos de sacrificio cercanos. Vuelve con sus encantamientos y su desgaste, y solo admite una infusión.");
        add("book.ae2.anima_foliot.page2.text",
                "- 1 cuenco ritual dorado, en el centro\n- 8 glifos de tiza de ánima\n- 4 glifos base de cualquier color\n- 4 glifos morados\n- 4 velas");
        add("book.ae2.anima_afrit.page0.text",
                "**Propósito:** infundir espadas, hachas y herramientas con ayuda de un afrit.\\\n\\\nAñade un anillo al círculo de ánima. La pieza va en el cuenco dorado, y los ingredientes en cuencos de sacrificio cercanos.");
        add("book.ae2.anima_afrit.page2.text",
                "- 1 cuenco ritual dorado, en el centro\n- 32 glifos de tiza de ánima\n- 4 glifos base de cualquier color\n- 4 glifos base que no sean blancos\n- 4 glifos morados\n- 16 glifos verde lima\n- 20 glifos naranjas\n- 4 glifos rojos\n- 8 velas\n- 4 calaveras de esqueleto\n- 4 cristales espirituales armonizados");
        add("book.ae2.anima_marid.page0.text",
                "**Propósito:** crear latón salomónico, e infundir petos y grebas con ayuda de un marid.\\\n\\\nAñade un anillo al círculo mayor de ánima. La pieza va en el cuenco dorado, y los ingredientes en cuencos de sacrificio cercanos.");
        add("book.ae2.anima_marid.page2.text",
                "- 1 cuenco ritual dorado, en el centro\n- 56 glifos de tiza de ánima\n- 4 glifos base de cualquier color\n- 4 glifos base que no sean blancos\n- 4 glifos morados\n- 16 glifos verde lima\n- 20 glifos naranjas\n- 4 glifos rojos\n- 24 glifos azules\n- 4 glifos negros\n- 8 velas\n- 4 calaveras de esqueleto\n- 8 cristales espirituales armonizados\n- 4 calaveras de esqueleto del Wither");
        add("gui.ae2.occultism.GreaterAnimaCircle", "Círculo mayor de ánima");
        add("gui.ae2.occultism.SolomonCircle", "Gran círculo de Salomón");
        add("gui.ae2.occultism.InfusionResult", "Infusión: %s");
        add("gui.ae2.occultism.InfusionResultHint",
                "El objeto del cuenco dorado conserva sus encantamientos y su desgaste. Solo admite una infusión.");
        add("gui.ae2.occultism.InfusionThirdEyeHelm", "Yelmo del Tercer Ojo");
        add("gui.ae2.occultism.InfusionThirdEyeHelmHint",
                "Al llevarlo, ves el Otro Mundo sin el filtro morado");
        add("gui.ae2.occultism.InfusionEtherealBoots", "Botas etéreas");
        add("gui.ae2.occultism.InfusionEtherealBootsHint", "Al llevarlas, las caídas no hacen daño");
        add("gui.ae2.occultism.InfusionBoundTool", "Herramienta vinculada");
        add("gui.ae2.occultism.InfusionBoundToolHint", "Lo que mina va a la red");
        add("gui.ae2.occultism.InfusionAnimaBow", "Arco de ánima");
        add("gui.ae2.occultism.InfusionAnimaBowHint", "Si no llevas flechas, dispara las de la red");
        add("gui.ae2.occultism.InfusionReapingBlade", "Hoja segadora");
        add("gui.ae2.occultism.InfusionReapingBladeHint", "Las almas de las criaturas que mata van a la red");
        add("gui.ae2.occultism.InfusionSmeltingTool", "Herramienta ígnea");
        add("gui.ae2.occultism.InfusionSmeltingToolHint", "Lo que mina sale ya fundido");
        add("gui.ae2.occultism.InfusionSoulAegis", "Égida de almas");
        add("gui.ae2.occultism.InfusionSoulAegisHint",
                "Te salva de la muerte con %s almas de la red, y luego descansa");
        add("gui.ae2.occultism.InfusionGatheringGreaves", "Grebas recolectoras");
        add("gui.ae2.occultism.InfusionGatheringGreavesHint",
                "Lo que recoges va a la red, salvo si te agachas");
        add("gui.ae2.occultism.InfusionNotLinked",
                "Shift + clic derecho en cualquier máquina de una red para vincularlo");
        add("gui.ae2.occultism.InfusionTarget", "Vinculado: %s, %s, %s");
        add("gui.ae2.occultism.InfusionLinked", "Vinculado a la red de %s en %s, %s, %s");
        add("gui.ae2.occultism.InfusionSaved", "La égida gastó %s almas y te salvó");
        add("gui.ae2.occultism.InfusionResting", "Descansando: %s s");

        // Spirit machines of Occultism
        add("block.ae2.spirit_mill", "Molino espiritual");
        add("block.ae2.spirit_furnace", "Horno espiritual");
        add("block.ae2.spirit_crystallizer", "Cristalizador espiritual");
        add("block.ae2.spirit_trader", "Comerciante espiritual");
        add("block.ae2.lamp_warden", "Guardián de lámparas");
        add("gui.ae2.occultism.MachineSpiritName", "%s (%s)");
        add("gui.ae2.occultism.MachineOutputMachines", "Máquinas, luego red");
        add("gui.ae2.occultism.MachineOutputNetwork", "Solo a la red");
        add("gui.ae2.occultism.MachineOutputKeep", "Se queda aquí");
        add("gui.ae2.occultism.MachineOutputHint",
                "Adónde va lo que hace. Primero a las máquinas espirituales que la tocan y lo pueden usar, y el resto a la red; solo a la red; o se queda aquí para que lo saquen las tuberías.");
        add("gui.ae2.occultism.MachineOn", "Activa");
        add("gui.ae2.occultism.MachineOff", "Apagada");
        add("gui.ae2.occultism.MachineSpeed", "%s objetos cada %s ticks");
        add("gui.ae2.occultism.MachineSpeedInstant", "Al instante: %s objetos por tick");
        add("gui.ae2.occultism.MachineProcessed", "Objetos procesados: %s");
        add("gui.ae2.occultism.MachineWorking", "Trabajando");
        add("gui.ae2.occultism.MachineIdle", "Nada que procesar");
        add("gui.ae2.occultism.MachineNoSpirit", "No tiene espíritu");
        add("gui.ae2.occultism.MachineWrongSpirit", "Su espíritu no es comerciante");
        add("gui.ae2.occultism.MachineTurnedOff", "Apagada");
        add("gui.ae2.occultism.MachineOutputFull", "No cabe lo que hace");
        add("gui.ae2.occultism.MachineCatchHint", "Haz clic derecho en un espíritu domado para atraparlo");
        add("gui.ae2.occultism.MachineReleaseHint",
                "Shift + clic derecho en el bloque colocado para liberarlo");
        add("gui.ae2.occultism.MachineCaught", "%s ya está en la máquina");
        add("gui.ae2.occultism.MachineNotYours", "Este espíritu no es tuyo");
        add("gui.ae2.occultism.WardenBest", "Lámparas: las mejores");
        add("gui.ae2.occultism.WardenSame", "Lámparas: siempre del mismo tipo");
        add("gui.ae2.occultism.WardenModeHint",
                "Las mejores: usa la mejor lámpara de la red, aunque la actual aún no esté gastada. Del mismo tipo: cada mina conserva su tipo de lámpara.");
        add("gui.ae2.occultism.WardenNoMineshaft", "No toca ninguna mina dimensional");
        add("gui.ae2.occultism.WardenNoLamp", "Sin lámpara");
        add("gui.ae2.occultism.WardenWear", "Desgaste: %s%%");
        add("gui.ae2.occultism.WardenStats", "Cambios: %s, pedidas: %s");

        // Conclave of Occultism
        add("item.ae2.ascension_seal_djinni", "Sello de ascensión: Djinni");
        add("item.ae2.ascension_seal_afrit", "Sello de ascensión: Afrit");
        add("item.ae2.ascension_seal_marid", "Sello de ascensión: Marid");
        add("block.ae2.conclave_throne", "Trono del cónclave");
        add("block.ae2.conclave_stone", "Piedra del cónclave");
        add("block.ae2.conclave_pillar", "Pilar del cónclave");
        add("item.ae2.sigil_paimon", "Sigilo de Paimon");
        add("item.ae2.sigil_belial", "Sigilo de Belial");
        add("item.ae2.sigil_zagan", "Sigilo de Zagan");
        add("item.ae2.sigil_bune", "Sigilo de Bune");
        add("item.ae2.sigil_glasya_labolas", "Sigilo de Glasya-Labolas");
        add("item.ae2.sigil_marbas", "Sigilo de Marbas");
        add("block.ae2.ethereal_cable", "Cable ME etéreo");
        add("block.ae2.ethereal_cable_dense", "Cable ME etéreo denso");
        add("ritual.ae2.craft_ascension_seal_djinni.started",
                "Comenzando el ritual: Crear Sello de ascensión: Djinni.");
        add("ritual.ae2.craft_ascension_seal_djinni.finished",
                "Ritual completado con éxito: Crear Sello de ascensión: Djinni.");
        add("ritual.ae2.craft_ascension_seal_djinni.interrupted",
                "Interrupción en el ritual: Crear Sello de ascensión: Djinni.");
        add("ritual.ae2.craft_ascension_seal_djinni.conditions",
                "No se cumplen todos los requisitos de este ritual.");
        add("ritual.ae2.craft_ascension_seal_afrit.started",
                "Comenzando el ritual: Crear Sello de ascensión: Afrit.");
        add("ritual.ae2.craft_ascension_seal_afrit.finished",
                "Ritual completado con éxito: Crear Sello de ascensión: Afrit.");
        add("ritual.ae2.craft_ascension_seal_afrit.interrupted",
                "Interrupción en el ritual: Crear Sello de ascensión: Afrit.");
        add("ritual.ae2.craft_ascension_seal_afrit.conditions",
                "No se cumplen todos los requisitos de este ritual.");
        add("ritual.ae2.craft_ascension_seal_marid.started",
                "Comenzando el ritual: Crear Sello de ascensión: Marid.");
        add("ritual.ae2.craft_ascension_seal_marid.finished",
                "Ritual completado con éxito: Crear Sello de ascensión: Marid.");
        add("ritual.ae2.craft_ascension_seal_marid.interrupted",
                "Interrupción en el ritual: Crear Sello de ascensión: Marid.");
        add("ritual.ae2.craft_ascension_seal_marid.conditions",
                "No se cumplen todos los requisitos de este ritual.");
        add("ritual.ae2.craft_conclave_throne.started", "Comenzando el ritual: Crear Trono del cónclave.");
        add("ritual.ae2.craft_conclave_throne.finished",
                "Ritual completado con éxito: Crear Trono del cónclave.");
        add("ritual.ae2.craft_conclave_throne.interrupted",
                "Interrupción en el ritual: Crear Trono del cónclave.");
        add("ritual.ae2.craft_conclave_throne.conditions",
                "No se cumplen todos los requisitos de este ritual.");
        add("ritual.ae2.craft_sigil_paimon.started", "Comenzando el ritual: Crear Sigilo de Paimon.");
        add("ritual.ae2.craft_sigil_paimon.finished", "Ritual completado con éxito: Crear Sigilo de Paimon.");
        add("ritual.ae2.craft_sigil_paimon.interrupted",
                "Interrupción en el ritual: Crear Sigilo de Paimon.");
        add("ritual.ae2.craft_sigil_paimon.conditions", "No se cumplen todos los requisitos de este ritual.");
        add("ritual.ae2.craft_sigil_belial.started", "Comenzando el ritual: Crear Sigilo de Belial.");
        add("ritual.ae2.craft_sigil_belial.finished", "Ritual completado con éxito: Crear Sigilo de Belial.");
        add("ritual.ae2.craft_sigil_belial.interrupted",
                "Interrupción en el ritual: Crear Sigilo de Belial.");
        add("ritual.ae2.craft_sigil_belial.conditions", "No se cumplen todos los requisitos de este ritual.");
        add("ritual.ae2.craft_sigil_zagan.started", "Comenzando el ritual: Crear Sigilo de Zagan.");
        add("ritual.ae2.craft_sigil_zagan.finished", "Ritual completado con éxito: Crear Sigilo de Zagan.");
        add("ritual.ae2.craft_sigil_zagan.interrupted", "Interrupción en el ritual: Crear Sigilo de Zagan.");
        add("ritual.ae2.craft_sigil_zagan.conditions", "No se cumplen todos los requisitos de este ritual.");
        add("ritual.ae2.craft_sigil_bune.started", "Comenzando el ritual: Crear Sigilo de Bune.");
        add("ritual.ae2.craft_sigil_bune.finished", "Ritual completado con éxito: Crear Sigilo de Bune.");
        add("ritual.ae2.craft_sigil_bune.interrupted", "Interrupción en el ritual: Crear Sigilo de Bune.");
        add("ritual.ae2.craft_sigil_bune.conditions", "No se cumplen todos los requisitos de este ritual.");
        add("ritual.ae2.craft_sigil_glasya_labolas.started",
                "Comenzando el ritual: Crear Sigilo de Glasya-Labolas.");
        add("ritual.ae2.craft_sigil_glasya_labolas.finished",
                "Ritual completado con éxito: Crear Sigilo de Glasya-Labolas.");
        add("ritual.ae2.craft_sigil_glasya_labolas.interrupted",
                "Interrupción en el ritual: Crear Sigilo de Glasya-Labolas.");
        add("ritual.ae2.craft_sigil_glasya_labolas.conditions",
                "No se cumplen todos los requisitos de este ritual.");
        add("ritual.ae2.craft_sigil_marbas.started", "Comenzando el ritual: Crear Sigilo de Marbas.");
        add("ritual.ae2.craft_sigil_marbas.finished", "Ritual completado con éxito: Crear Sigilo de Marbas.");
        add("ritual.ae2.craft_sigil_marbas.interrupted",
                "Interrupción en el ritual: Crear Sigilo de Marbas.");
        add("ritual.ae2.craft_sigil_marbas.conditions", "No se cumplen todos los requisitos de este ritual.");
        add("ritual.ae2.craft_ethereal_cable.started", "Comenzando el ritual: Crear Cable ME etéreo.");
        add("ritual.ae2.craft_ethereal_cable.finished",
                "Ritual completado con éxito: Crear Cable ME etéreo.");
        add("ritual.ae2.craft_ethereal_cable.interrupted",
                "Interrupción en el ritual: Crear Cable ME etéreo.");
        add("ritual.ae2.craft_ethereal_cable.conditions",
                "No se cumplen todos los requisitos de este ritual.");
        add("ritual.ae2.craft_ethereal_cable_dense.started",
                "Comenzando el ritual: Crear Cable ME etéreo denso.");
        add("ritual.ae2.craft_ethereal_cable_dense.finished",
                "Ritual completado con éxito: Crear Cable ME etéreo denso.");
        add("ritual.ae2.craft_ethereal_cable_dense.interrupted",
                "Interrupción en el ritual: Crear Cable ME etéreo denso.");
        add("ritual.ae2.craft_ethereal_cable_dense.conditions",
                "No se cumplen todos los requisitos de este ritual.");
        add("gui.ae2.occultism.AscensionTitle", "%s (%s)");
        add("gui.ae2.occultism.AscensionTier", "Espíritu vinculado: %s");
        add("gui.ae2.occultism.AscensionDone", "%s ahora tiene el poder de un %s");
        add("gui.ae2.occultism.AscensionAlready", "Ya tiene el poder de un %s");
        add("gui.ae2.occultism.AscensionNeedsPrevious", "Primero necesita el sello del %s");
        add("gui.ae2.occultism.SealEffect", "Eleva una máquina de %s a %s");
        add("gui.ae2.occultism.SealHint",
                "Haz clic derecho en un Altar de almas, Invocador o Guardián de lámparas");
        add("gui.ae2.occultism.SummonerProblemSeal", "Para esto necesita el sello del %s");
        add("gui.ae2.occultism.SummonerAnchorSeal", "Las anclas necesitan el sello del %s");
        add("gui.ae2.occultism.WardenModeSeal", "Para elegir la mejor lámpara necesita el sello del %s");
        add("gui.ae2.occultism.DemonPaimon", "Paimon");
        add("gui.ae2.occultism.DemonBelial", "Belial");
        add("gui.ae2.occultism.DemonZagan", "Zagan");
        add("gui.ae2.occultism.DemonBune", "Bune");
        add("gui.ae2.occultism.DemonGlasya", "Glasya-Labolas");
        add("gui.ae2.occultism.DemonMarbas", "Marbas");
        add("gui.ae2.occultism.DemonPaimonBoon",
                "Fabrica todas las recetas de la mesa de trabajo sin patrones");
        add("gui.ae2.occultism.DemonBelialBoon", "La red tiene canales infinitos");
        add("gui.ae2.occultism.DemonZaganBoon",
                "El mineral en bruto que entra en la red se funde y rinde el doble");
        add("gui.ae2.occultism.DemonBuneBoon", "Una bóveda para cualquier cantidad de cualquier cosa");
        add("gui.ae2.occultism.DemonGlasyaBoon",
                "Los Altares de almas llegan más lejos, dan el doble de almas y no gastan energía");
        add("gui.ae2.occultism.DemonMarbasBoon",
                "Las máquinas junto a los proveedores de patrones trabajan el doble de rápido");
        add("gui.ae2.occultism.RankPresident", "Presidente del Infierno");
        add("gui.ae2.occultism.RankDuke", "Duque del Infierno");
        add("gui.ae2.occultism.RankKing", "Rey del Infierno");
        add("gui.ae2.occultism.ConclaveSummon", "Invocar");
        add("gui.ae2.occultism.ConclaveDismiss", "Despedir");
        add("gui.ae2.occultism.ConclaveTakeSigil", "Tomar sigilo");
        add("gui.ae2.occultism.ConclaveNoSigil", "Haz clic derecho en el trono con un sigilo");
        add("gui.ae2.occultism.ConclaveProblemFloor",
                "Al suelo de %s×%s bloques le faltan %s piedras del cónclave");
        add("gui.ae2.occultism.ConclaveProblemColumns",
                "Faltan %s de %s columnas (%s pilares del cónclave con una vela encima)");
        add("gui.ae2.occultism.ConclaveProblemDuplicate", "%s ya sirve a esta red");
        add("gui.ae2.occultism.ConclaveProblemKings", "Esta red no puede tener más reyes");
        add("gui.ae2.occultism.ConclaveProblemLesser", "Esta red no puede tener más duques y presidentes");
        add("gui.ae2.occultism.ConclaveProblemSacrifice", "La red no tiene todo el sacrificio");
        add("gui.ae2.occultism.ConclaveEndedSigil", "El pacto terminó: se tomó el sigilo");
        add("gui.ae2.occultism.ConclaveEndedAltar", "El pacto terminó: el altar está roto");
        add("gui.ae2.occultism.ConclaveEndedTribute",
                "%s se fue sin tributo: %s almas de %s, o %s de sus otras criaturas");
        add("gui.ae2.occultism.ConclaveTribute", "En %s s toma %s almas de %s");
        add("gui.ae2.occultism.ConclaveTributeTheme", "Si faltan, %s almas de: %s");
        add("gui.ae2.occultism.ConclaveWorkshop", "Máquinas aceleradas: %s");
        add("gui.ae2.occultism.ConclaveVaultTypes", "Tipos en la bóveda: %s");
        add("gui.ae2.occultism.ConclaveVault", "Bóveda de Bune");
        add("gui.ae2.occultism.ConclaveCrucible", "Crisol de Zagan");
        add("gui.ae2.occultism.ConclaveKeepsVault", "Guarda la bóveda de Bune");

        // Geode, recipe viewers, book and advancements of Occultism
        add("block.ae2.spirit_geode", "Geoda espiritual");
        add("block.ae2.small_spirit_quartz_bud", "Brote de cuarzo espiritual pequeño");
        add("block.ae2.medium_spirit_quartz_bud", "Brote de cuarzo espiritual mediano");
        add("block.ae2.large_spirit_quartz_bud", "Brote de cuarzo espiritual grande");
        add("block.ae2.spirit_quartz_cluster", "Racimo de cuarzo espiritual");
        add("gui.ae2.occultism.GeodeHint",
                "Da cuarzo espiritual si arde fuego espiritual a %s bloques o menos");
        add("gui.ae2.occultism.ViewerCategory", "Líneas de rituales");
        add("gui.ae2.occultism.ViewerTitle", "%s %s/%s: %s");
        add("gui.ae2.occultism.ViewerMinTier", "Cámara: %s o mejor");
        add("gui.ae2.occultism.ViewerAnyChamber", "Sirve cualquier cámara");
        add("gui.ae2.occultism.ViewerRituals", "Desbloquea %s rituales:");
        add("gui.ae2.occultism.ViewerRitualsMore", "%s rituales (%s sin mostrar):");
        add("gui.ae2.occultism.ViewerNoRituals", "No desbloquea rituales");
        add("gui.ae2.occultism.ViewerGlyphs", "%s glifos");
        add("gui.ae2.occultism.ViewerItems", "%s objetos");
        add("gui.ae2.occultism.ViewerAtChamber", "En la Cámara de rituales");
        add("gui.ae2.occultism.ViewerAtSummoner", "En el Invocador");
        add("gui.ae2.occultism.ViewerNotListed",
                "Ninguna Cámara de rituales de la red sabe hacer este ritual");
        add("gui.ae2.occultism.ViewerNotReady", "A la red le faltan ingredientes");
        add("book.ae2.spirits.name", "Applied Energistics 2");
        add("book.ae2.spirits.intro.page0.text",
                "Occultism y la red ME de Applied Energistics 2 trabajan juntos: los rituales son patrones, las almas son un recurso de la red y los espíritus trabajan para ella.\\\n\\\nLos pasos son los de Occultism: [#](AA00AA)Foliot[#](), [#](AA00AA)Djinni[#](), [#](AA00AA)Afrit[#]() y [#](AA00AA)Marid[#](). Cada entrada se abre cuando lees la anterior.");
        add("book.ae2.spirits.intro.page1.title", "Más detalles");
        add("book.ae2.spirits.intro.page1.text",
                "Este libro muestra el camino y los rituales. Cómo funciona cada máquina está en la guía de AE2: mantén **G** sobre su objeto.\\\n\\\nLos rituales usan círculos propios, dibujados con **Tiza de ánima** y las tizas de Occultism. Una **Cámara de rituales** que conozca la línea Ánima también puede fabricarlos, pero las infusiones siempre se hacen a mano.");
        add("book.ae2.spirits.foliot.text",
                "Todo empieza con el [Cuarzo espiritual](entry://ae2/spirit_quartz):\n\n- **Cámara de rituales**: un pentáculo pequeño que hace rituales como patrones. Su espíritu limita cuáles.\n- **Celdas de almas de criaturas** de 1k y 4k.\n- **Terminal de rituales**: muestra las cámaras e Invocadores de la red.\n\nCon el cuarzo también se hace la [Tiza de ánima](entry://ae2/anima_chalk).");
        add("book.ae2.spirits.djinni.text",
                "Ahora las almas entran en la red:\n\n- **Altar de almas**: cosecha las almas de las criaturas que mueren cerca.\n- **Designador de almas** e **Invocador**.\n\nEste paso necesita [Aleación de ánima](entry://ae2/anima_alloy), para los Procesadores de ánima. Después vienen el [sello del Djinni](entry://ae2/ascension_seal_djinni) y las primeras infusiones.");
        add("book.ae2.spirits.afrit.text",
                "Con la esencia de un Afrit puedes hacer:\n\n- El **Ancla de invocación** y el **Guardián de lámparas**.\n- La tarjeta **Celeridad**.\n\nEl [sello del Afrit](entry://ae2/ascension_seal_afrit) sube tus máquinas un paso más.");
        add("book.ae2.spirits.marid.text",
                "El último paso necesita la esencia de un Marid. Te da la tarjeta **Epifanía**, para rituales instantáneos, y el [Latón salomónico](entry://ae2/solomonic_brass).\\\n\\\nEl latón es para el [sello del Marid](entry://ae2/ascension_seal_marid) y el [Cónclave](entry://ae2/conclave).");
        add("book.ae2.spirits.spirit_quartz.text",
                "Tira cuarzo certus cargado al [fuego espiritual](entry://getting_started/spirit_fire). El cuarzo certus sin carga no sirve.");
        add("book.ae2.spirits.spirit_geode.text",
                "Mientras arda fuego espiritual a 3 bloques o menos, crecen cristales en sus lados libres como en la amatista en brote. Un racimo completo suelta cuarzo espiritual.");
        add("book.ae2.spirits.anima_chalk.text",
                "Fabrica la tiza impura y tírala al fuego espiritual. Dibuja los círculos de estos rituales y se gasta como las otras tizas.");
        add("book.ae2.spirits.anima_alloy.text",
                "El ritual sacrifica una criatura. En una Cámara de rituales, su alma sale de la red.");
        add("book.ae2.spirits.anima_press.text",
                "Para el Prensador. Un bloque de hierro la copia, como con las otras prensas.\\\n\\\nEl **Procesador de ánima** es parte de casi todo a partir de aquí.");
        add("book.ae2.spirits.seals.text",
                "El Altar de almas, el Invocador y el Guardián de lámparas empiezan con un Foliot. Haz clic derecho en uno con los sellos del Djinni, el Afrit y el Marid, en ese orden, para subirlo. Al romperlo conserva su poder.");
        add("book.ae2.spirits.solomonic_brass.text",
                "El sacrificio es un invocador, vindicador, devastador o piglin bruto. En una Cámara de rituales, su alma sale de la red.");
        add("book.ae2.spirits.soul_aegis.text",
                "Cuando vas a morir, gasta almas de la red vinculada para salvarte y después descansa.\\\n\\\nVincúlala agachándote y haciendo clic derecho en una máquina de la red.");
        add("book.ae2.spirits.spirit_mill.page0.text",
                "Tritura con las recetas de Occultism, mucho más rápido que el espíritu solo. Toma de la red lo que pide su filtro y devuelve lo que hace.");
        add("book.ae2.spirits.spirit_mill.page1.title", "Su espíritu");
        add("book.ae2.spirits.spirit_mill.page1.text",
                "Las cuatro máquinas espirituales están vacías al principio. Haz clic derecho en un espíritu domesticado con una en la mano para atraparlo: un espíritu mejor trabaja más rápido.\\\n\\\nAgáchate y haz clic derecho en la máquina colocada para soltarlo.\\\n\\\nLas máquinas que se tocan se pasan lo que hacen.");
        add("book.ae2.spirits.spirit_furnace.text",
                "Funde sin combustible. Junto a un [Molino espiritual](entry://ae2/spirit_mill), toma los polvos que hace el molino.");
        add("book.ae2.spirits.spirit_crystallizer.text",
                "Convierte polvos en gemas, con las recetas de los espíritus cristalizadores de Occultism.");
        add("book.ae2.spirits.spirit_trader.text",
                "Hace los intercambios del espíritu que tiene dentro. Solo sirve un espíritu con trabajo de comerciante.");
        add("book.ae2.spirits.ethereal_cable.text",
                "Un cable que solo ven y tocan quienes tienen el Tercer Ojo. Su color muestra si la red está en línea, llena o sin conexión.");
        add("book.ae2.spirits.conclave.name", "Cónclave");
        add("book.ae2.spirits.conclave.page0.text",
                "Un trono sobre un altar de Piedras y Pilares del cónclave llama a un demonio, a cambio de un sacrificio y un tributo de almas.\\\n\\\nTres son reyes. Necesitan el altar mayor:\n\n- **Paimon** fabrica sin patrones.\n- **Belial** da canales infinitos.\n- **Zagan** duplica el mineral en bruto.");
        add("book.ae2.spirits.conclave.page1.title", "Duques y presidentes");
        add("book.ae2.spirits.conclave.page1.text",
                "Les basta el altar menor:\n\n- **Bune** tiene una bóveda sin límites.\n- **Glasya-Labolas** mejora los Altares de almas.\n- **Marbas** acelera las máquinas junto a los Proveedores de patrones.");
        add("book.ae2.spirits.conclave.page2.title", "El tributo");
        add("book.ae2.spirits.conclave.page2.text",
                "Cada cierto tiempo el demonio toma almas de la red. El trono muestra qué criatura quiere después. Si faltan, toma más almas de sus otras criaturas, y sin ellas se va.");
        add("book.ae2.spirits.sigils.name", "Sigilos");
        add("book.ae2.spirits.sigils.text",
                "El sigilo del trono dice qué demonio viene. Cada uno necesita un sacrificio, como el Latón salomónico.");
        add("advancements.ae2.occultism.root", "Espíritus en la red");
        add("advancements.ae2.occultism.root.desc", "Applied Energistics 2 se une a Occultism");
        add("advancements.ae2.occultism.spirit_quartz", "Brasas frías");
        add("advancements.ae2.occultism.spirit_quartz.desc",
                "Tira cuarzo certus cargado al fuego espiritual");
        add("advancements.ae2.occultism.soul_reliquary", "Empieza la cosecha");
        add("advancements.ae2.occultism.soul_reliquary.desc", "Haz un Altar de almas");
        add("advancements.ae2.occultism.anima_alloy", "Metal con alma");
        add("advancements.ae2.occultism.anima_alloy.desc", "Haz Aleación de ánima en un ritual");
        add("advancements.ae2.occultism.anima_processor", "Con ideas propias");
        add("advancements.ae2.occultism.anima_processor.desc", "Haz un Procesador de ánima");
        add("advancements.ae2.occultism.summoner", "Quien llama recibe respuesta");
        add("advancements.ae2.occultism.summoner.desc", "Haz un Invocador");
        add("advancements.ae2.occultism.ascension", "Ascensión");
        add("advancements.ae2.occultism.ascension.desc", "Haz un Sello de ascensión");
        add("advancements.ae2.occultism.afrit", "Fuego domado");
        add("advancements.ae2.occultism.afrit.desc", "Consigue la esencia de un Afrit");
        add("advancements.ae2.occultism.summon_anchor", "Puertas por todas partes");
        add("advancements.ae2.occultism.summon_anchor.desc", "Haz un Ancla de invocación");
        add("advancements.ae2.occultism.marid", "Desde las profundidades");
        add("advancements.ae2.occultism.marid.desc", "Consigue la esencia de un Marid");
        add("advancements.ae2.occultism.mob_soul_cell", "Un mar de almas");
        add("advancements.ae2.occultism.mob_soul_cell.desc",
                "Haz una Celda de almacenamiento de almas de criaturas ME de 64k");
        add("advancements.ae2.occultism.epiphany", "En un abrir y cerrar de ojos");
        add("advancements.ae2.occultism.epiphany.desc", "Haz la Tarjeta taumatúrgica: Epifanía");
        add("advancements.ae2.occultism.solomonic_brass", "El metal del rey");
        add("advancements.ae2.occultism.solomonic_brass.desc", "Haz Latón salomónico");
        add("advancements.ae2.occultism.ascension_marid", "Sellado por el mar");
        add("advancements.ae2.occultism.ascension_marid.desc", "Haz el sello del Marid");
        add("advancements.ae2.occultism.conclave", "El asiento vacío");
        add("advancements.ae2.occultism.conclave.desc", "Haz un Trono del cónclave");

        // ME connectors for storage mods
        add("block.ae2.me_toms_storage_connector", "Conector ME de Tom's Storage");
        add("block.ae2.me_sophisticated_storage_connector", "Conector ME de Sophisticated Storage");
        add("block.ae2.me_sophisticated_backpack_connector", "Conector ME de Sophisticated Backpacks");
        add("block.ae2.me_functional_storage_connector", "Conector ME de Functional Storage");
        add("gui.ae2.inventory_connector.Tooltip",
                "Monta como almacenamiento ME lo que %s guarda a su alrededor. Necesita un canal.");
        add("gui.ae2.inventory_connector.Usage",
                "Ranuras usadas: %s/%s, inventarios: %s, tipos de objetos: %s");
        add("gui.ae2.inventory_connector.UsageOffline", "Sin conexión, falta energía o canal");
        add("gui.ae2.inventory_connector.Duplicates", "%s omitidos, ya conectados en otro lado");

        // Assemblers for Re:Avaritia and Extended Crafting
        add("block.ae2.assembler_sculk_table", "Ensamblador molecular de mesa de sculk");
        add("block.ae2.assembler_nether_table", "Ensamblador molecular de mesa del Nether");
        add("block.ae2.assembler_end_table", "Ensamblador molecular de mesa del End");
        add("block.ae2.assembler_extreme_table", "Ensamblador molecular de mesa extrema");
        add("block.ae2.assembler_neutron_compressor", "Ensamblador molecular de compresor de neutrones");
        add("block.ae2.assembler_basic_table", "Ensamblador molecular de mesa básica");
        add("block.ae2.assembler_advanced_table", "Ensamblador molecular de mesa avanzada");
        add("block.ae2.assembler_elite_table", "Ensamblador molecular de mesa élite");
        add("block.ae2.assembler_ultimate_table", "Ensamblador molecular de mesa definitiva");
        add("block.ae2.assembler_ender_crafter", "Ensamblador molecular de fabricador de Ender");
        add("block.ae2.assembler_flux_crafter", "Ensamblador molecular de fabricador de flujo");
        add("block.ae2.assembler_quantum_compressor", "Ensamblador molecular de compresor cuántico");
        add("block.ae2.assembler_combination_crafter", "Ensamblador molecular de núcleo de combinación");
        add("gui.ae2.crafting_assembler.UsePatterns", "Usa patrones de procesamiento");
        add("gui.ae2.crafting_assembler.PutCatalyst", "Pon el catalizador arriba");
        add("gui.ae2.crafting_assembler.UpgradeGroup", "Ensambladores de otros mods");

        // Agriculture, with Mystical Agriculture
        add("block.ae2.crop_assembly_chamber", "Cámara de ensamblaje de cultivos");
        add("block.ae2.biomaterial_synthesis_chamber", "Cámara de síntesis de biomateriales");
        add("item.ae2.amplification_card", "Tarjeta de amplificación");
        add("item.ae2.yield_synthesis_card", "Tarjeta de rendimiento de síntesis");
        add("item.ae2.milk_protein", "Proteína de leche");
        add("item.ae2.fungus_mixture", "Mezcla de hongos");
        add("gui.ae2.agriculture.StatusIdle", "Inactiva");
        add("gui.ae2.agriculture.StatusWorking", "Trabajando");
        add("gui.ae2.agriculture.StatusMissing", "Falta energía o agua");
        add("gui.ae2.agriculture.WaterCost", "Agua: 1 cubo por ciclo");
        add("gui.ae2.agriculture.PowerCost", "Energía: 200 AE por ciclo");
        add("gui.ae2.agriculture.WaterTank", "Depósito: %s/200 c");
        add("gui.ae2.agriculture.StorageMode", "Modo de almacenamiento");
        add("gui.ae2.agriculture.StoreInNetwork", "Los productos van a la red ME");
        add("gui.ae2.agriculture.PushToSides",
                "Los productos solo van a los lados elegidos; lo que no quepa se pierde");
        add("gui.ae2.agriculture.OutputSides", "Lados de salida");
        add("gui.ae2.agriculture.OpenOutputSides", "Elegir lados de salida");
        add("gui.ae2.agriculture.ClearOutputSides", "Limpiar");
        add("gui.ae2.agriculture.SideEnabled", "%s: activado");
        add("gui.ae2.agriculture.SideDisabled", "%s: desactivado");
        add("gui.ae2.agriculture.Front", "Frente");
        add("gui.ae2.agriculture.Back", "Atrás");
        add("gui.ae2.agriculture.Top", "Arriba");
        add("gui.ae2.agriculture.Bottom", "Abajo");
        add("gui.ae2.agriculture.Left", "Izquierda");
        add("gui.ae2.agriculture.Right", "Derecha");
        add("gui.ae2.agriculture.CropCategory", "Cámara de ensamblaje de cultivos");
        add("gui.ae2.agriculture.BiomaterialCategory", "Cámara de síntesis de biomateriales");
        add("gui.ae2.agriculture.NotConsumed", "La entrada no se consume");
        add("gui.ae2.agriculture.DropsAreExamples", "Los productos del cultivo son ejemplos");

        // Create
        add("item.ae2.incomplete_calculation_processor", "Procesador de cálculo incompleto");
        add("item.ae2.incomplete_engineering_processor", "Procesador de ingeniería incompleto");
        add("item.ae2.incomplete_logic_processor", "Procesador lógico incompleto");
        add("item.ae2.incomplete_basic_card", "Tarjeta básica incompleta");
        add("item.ae2.incomplete_advanced_card", "Tarjeta avanzada incompleta");
        add("item.ae2.incomplete_cell_component_1k", "Componente de almacenamiento ME de 1k incompleto");
        add("item.ae2.incomplete_cell_component_4k", "Componente de almacenamiento ME de 4k incompleto");
        add("item.ae2.incomplete_cell_component_16k", "Componente de almacenamiento ME de 16k incompleto");
        add("item.ae2.incomplete_cell_component_64k", "Componente de almacenamiento ME de 64k incompleto");
        add("item.ae2.incomplete_cell_component_256k", "Componente de almacenamiento ME de 256k incompleto");
        add("item.ae2.incomplete_spatial_cell_component_2", "Componente espacial de 2³ incompleto");
        add("item.ae2.incomplete_spatial_cell_component_16", "Componente espacial de 16³ incompleto");
        add("item.ae2.incomplete_spatial_cell_component_128", "Componente espacial de 128³ incompleto");
        add("item.ae2.incomplete_item_cell_housing", "Carcasa de celda de objetos ME incompleta");
        add("item.ae2.incomplete_fluid_cell_housing", "Carcasa de celda de fluidos ME incompleta");
        add("item.ae2.incomplete_blank_pattern", "Patrón en blanco incompleto");
        add("gui.ae2.schematicannon.TooManyMaterials",
                "Demasiados materiales para un patrón: %s (máximo %s)");

        // Oritech
        add("block.ae2.me_dock", "Muelle ME");
        add("block.ae2.me_pattern_provider_addon", "Complemento proveedor de patrones ME");
        add("block.ae2.me_interface_addon", "Complemento de interfaz ME");
        add("block.ae2.me_pattern_core", "Núcleo de patrones ME");
        add("block.ae2.me_interface_core", "Núcleo de interfaz ME");
        add("gui.ae2.oritech.NotAttached", "No está unido a ninguna máquina.");
        add("gui.ae2.oritech.NoDock", "Esta máquina no tiene ningún Muelle ME.");
        add("gui.ae2.oritech.DockOnline", "Muelle ME en línea: %s complementos conectados.");
        add("gui.ae2.oritech.DockOffline",
                "Muelle ME sin conexión: revisa la energía y los canales de la red.");
        add("gui.ae2.oritech.AutoReturn", "Devolución automática de resultados");
        add("gui.ae2.oritech.AutoReturnHint", "Lleva los resultados de la máquina de vuelta a la red.");
        add("gui.ae2.oritech.AutoReturnState", "Devolver los resultados a la red: %s");
        add("gui.ae2.oritech.On", "sí");
        add("gui.ae2.oritech.Off", "no");
        add("gui.ae2.oritech.CoreMachine", "Máquina: %s (%s, %s, %s)");
        add("gui.ae2.oritech.TooltipDock",
                "Conecta a la red los complementos ME de una máquina de Oritech.");
        add("gui.ae2.oritech.TooltipPatternAddon", "Un proveedor de patrones para una máquina de Oritech.");
        add("gui.ae2.oritech.TooltipInterfaceAddon", "Una interfaz para una máquina de Oritech.");
        add("gui.ae2.oritech.TooltipCore", "Un núcleo de máquina que se conecta a una red ME.");

        // Mekanism
        add("block.ae2.mekanistic_pattern_provider", "Proveedor de patrones ME mekanístico");
        add("item.ae2.cable_mekanistic_pattern_provider", "Panel proveedor de patrones ME mekanístico");
        add("item.ae2.chemical_p2p_tunnel", "Túnel punto a punto de químicos");
        add("tag.item.ae2.p2p_attunements.chemical_p2p_tunnel", "Sintoniza P2P de químicos");
        add("key.ae2.portable_chemical_cell", "Abrir celda de químicos portátil");
        add("gui.ae2.chemical.Chemicals", "Químicos");
        add("gui.ae2.chemical.QioFrequency", "Frecuencia QIO (%s)");
        add("gui.ae2.chemical.PatternFacesTab", "Patrón mekanístico");
        add("gui.ae2.chemical.PatternFacesTabHint",
                "Patrón de procesamiento en el que eliges por qué cara entra cada ingrediente. Lo usa el proveedor de patrones ME mekanístico.");
        add("gui.ae2.chemical.InsertionFace", "Cara de entrada: %s");
        add("gui.ae2.chemical.InsertionFaceHint", "Clic: siguiente cara. Clic derecho: cara anterior.");
        add("gui.ae2.chemical.FaceAny", "La que da al proveedor");
        add("gui.ae2.chemical.FaceDown", "Abajo");
        add("gui.ae2.chemical.FaceUp", "Arriba");
        add("gui.ae2.chemical.FaceNorth", "Norte");
        add("gui.ae2.chemical.FaceSouth", "Sur");
        add("gui.ae2.chemical.FaceWest", "Oeste");
        add("gui.ae2.chemical.FaceEast", "Este");
        add("item.ae2.chemical_cell_housing", "Carcasa de celda de químicos ME (1k-256k)");
        add("item.ae2.chemical_cell_housing_m", "Carcasa de celda de químicos ME (1M-256M)");
        add("item.ae2.chemical_cell_housing_b", "Carcasa de celda de químicos ME (1B-256B)");
        add("item.ae2.chemical_cell_housing_t", "Carcasa de celda de químicos ME (1T-256T)");
        add("item.ae2.chemical_cell_housing_q", "Carcasa de celda de químicos ME (1Q-256Q)");
        add("item.ae2.chemical_storage_cell_1k", "Celda de almacenamiento de químicos ME de 1k");
        add("item.ae2.typeless_chemical_storage_cell_1k",
                "Celda de almacenamiento de químicos sin tipos ME de 1k");
        add("item.ae2.portable_chemical_cell_1k", "Celda de químicos portátil de 1k");
        add("item.ae2.chemical_storage_cell_4k", "Celda de almacenamiento de químicos ME de 4k");
        add("item.ae2.typeless_chemical_storage_cell_4k",
                "Celda de almacenamiento de químicos sin tipos ME de 4k");
        add("item.ae2.portable_chemical_cell_4k", "Celda de químicos portátil de 4k");
        add("item.ae2.chemical_storage_cell_16k", "Celda de almacenamiento de químicos ME de 16k");
        add("item.ae2.typeless_chemical_storage_cell_16k",
                "Celda de almacenamiento de químicos sin tipos ME de 16k");
        add("item.ae2.portable_chemical_cell_16k", "Celda de químicos portátil de 16k");
        add("item.ae2.chemical_storage_cell_64k", "Celda de almacenamiento de químicos ME de 64k");
        add("item.ae2.typeless_chemical_storage_cell_64k",
                "Celda de almacenamiento de químicos sin tipos ME de 64k");
        add("item.ae2.portable_chemical_cell_64k", "Celda de químicos portátil de 64k");
        add("item.ae2.chemical_storage_cell_256k", "Celda de almacenamiento de químicos ME de 256k");
        add("item.ae2.typeless_chemical_storage_cell_256k",
                "Celda de almacenamiento de químicos sin tipos ME de 256k");
        add("item.ae2.portable_chemical_cell_256k", "Celda de químicos portátil de 256k");
        add("item.ae2.chemical_storage_cell_1m", "Celda de almacenamiento de químicos ME de 1M");
        add("item.ae2.typeless_chemical_storage_cell_1m",
                "Celda de almacenamiento de químicos sin tipos ME de 1M");
        add("item.ae2.portable_chemical_cell_1m", "Celda de químicos portátil de 1M");
        add("item.ae2.chemical_storage_cell_4m", "Celda de almacenamiento de químicos ME de 4M");
        add("item.ae2.typeless_chemical_storage_cell_4m",
                "Celda de almacenamiento de químicos sin tipos ME de 4M");
        add("item.ae2.portable_chemical_cell_4m", "Celda de químicos portátil de 4M");
        add("item.ae2.chemical_storage_cell_16m", "Celda de almacenamiento de químicos ME de 16M");
        add("item.ae2.typeless_chemical_storage_cell_16m",
                "Celda de almacenamiento de químicos sin tipos ME de 16M");
        add("item.ae2.portable_chemical_cell_16m", "Celda de químicos portátil de 16M");
        add("item.ae2.chemical_storage_cell_64m", "Celda de almacenamiento de químicos ME de 64M");
        add("item.ae2.typeless_chemical_storage_cell_64m",
                "Celda de almacenamiento de químicos sin tipos ME de 64M");
        add("item.ae2.portable_chemical_cell_64m", "Celda de químicos portátil de 64M");
        add("item.ae2.chemical_storage_cell_256m", "Celda de almacenamiento de químicos ME de 256M");
        add("item.ae2.typeless_chemical_storage_cell_256m",
                "Celda de almacenamiento de químicos sin tipos ME de 256M");
        add("item.ae2.portable_chemical_cell_256m", "Celda de químicos portátil de 256M");
        add("item.ae2.chemical_storage_cell_1b", "Celda de almacenamiento de químicos ME de 1B");
        add("item.ae2.typeless_chemical_storage_cell_1b",
                "Celda de almacenamiento de químicos sin tipos ME de 1B");
        add("item.ae2.portable_chemical_cell_1b", "Celda de químicos portátil de 1B");
        add("item.ae2.chemical_storage_cell_4b", "Celda de almacenamiento de químicos ME de 4B");
        add("item.ae2.typeless_chemical_storage_cell_4b",
                "Celda de almacenamiento de químicos sin tipos ME de 4B");
        add("item.ae2.portable_chemical_cell_4b", "Celda de químicos portátil de 4B");
        add("item.ae2.chemical_storage_cell_16b", "Celda de almacenamiento de químicos ME de 16B");
        add("item.ae2.typeless_chemical_storage_cell_16b",
                "Celda de almacenamiento de químicos sin tipos ME de 16B");
        add("item.ae2.portable_chemical_cell_16b", "Celda de químicos portátil de 16B");
        add("item.ae2.chemical_storage_cell_64b", "Celda de almacenamiento de químicos ME de 64B");
        add("item.ae2.typeless_chemical_storage_cell_64b",
                "Celda de almacenamiento de químicos sin tipos ME de 64B");
        add("item.ae2.portable_chemical_cell_64b", "Celda de químicos portátil de 64B");
        add("item.ae2.chemical_storage_cell_256b", "Celda de almacenamiento de químicos ME de 256B");
        add("item.ae2.typeless_chemical_storage_cell_256b",
                "Celda de almacenamiento de químicos sin tipos ME de 256B");
        add("item.ae2.portable_chemical_cell_256b", "Celda de químicos portátil de 256B");
        add("item.ae2.chemical_storage_cell_1t", "Celda de almacenamiento de químicos ME de 1T");
        add("item.ae2.typeless_chemical_storage_cell_1t",
                "Celda de almacenamiento de químicos sin tipos ME de 1T");
        add("item.ae2.portable_chemical_cell_1t", "Celda de químicos portátil de 1T");
        add("item.ae2.chemical_storage_cell_4t", "Celda de almacenamiento de químicos ME de 4T");
        add("item.ae2.typeless_chemical_storage_cell_4t",
                "Celda de almacenamiento de químicos sin tipos ME de 4T");
        add("item.ae2.portable_chemical_cell_4t", "Celda de químicos portátil de 4T");
        add("item.ae2.chemical_storage_cell_16t", "Celda de almacenamiento de químicos ME de 16T");
        add("item.ae2.typeless_chemical_storage_cell_16t",
                "Celda de almacenamiento de químicos sin tipos ME de 16T");
        add("item.ae2.portable_chemical_cell_16t", "Celda de químicos portátil de 16T");
        add("item.ae2.chemical_storage_cell_64t", "Celda de almacenamiento de químicos ME de 64T");
        add("item.ae2.typeless_chemical_storage_cell_64t",
                "Celda de almacenamiento de químicos sin tipos ME de 64T");
        add("item.ae2.portable_chemical_cell_64t", "Celda de químicos portátil de 64T");
        add("item.ae2.chemical_storage_cell_256t", "Celda de almacenamiento de químicos ME de 256T");
        add("item.ae2.typeless_chemical_storage_cell_256t",
                "Celda de almacenamiento de químicos sin tipos ME de 256T");
        add("item.ae2.portable_chemical_cell_256t", "Celda de químicos portátil de 256T");
        add("item.ae2.chemical_storage_cell_1q", "Celda de almacenamiento de químicos ME de 1Q");
        add("item.ae2.typeless_chemical_storage_cell_1q",
                "Celda de almacenamiento de químicos sin tipos ME de 1Q");
        add("item.ae2.portable_chemical_cell_1q", "Celda de químicos portátil de 1Q");
        add("item.ae2.chemical_storage_cell_4q", "Celda de almacenamiento de químicos ME de 4Q");
        add("item.ae2.typeless_chemical_storage_cell_4q",
                "Celda de almacenamiento de químicos sin tipos ME de 4Q");
        add("item.ae2.portable_chemical_cell_4q", "Celda de químicos portátil de 4Q");
        add("item.ae2.chemical_storage_cell_16q", "Celda de almacenamiento de químicos ME de 16Q");
        add("item.ae2.typeless_chemical_storage_cell_16q",
                "Celda de almacenamiento de químicos sin tipos ME de 16Q");
        add("item.ae2.portable_chemical_cell_16q", "Celda de químicos portátil de 16Q");
        add("item.ae2.chemical_storage_cell_64q", "Celda de almacenamiento de químicos ME de 64Q");
        add("item.ae2.typeless_chemical_storage_cell_64q",
                "Celda de almacenamiento de químicos sin tipos ME de 64Q");
        add("item.ae2.portable_chemical_cell_64q", "Celda de químicos portátil de 64Q");
        add("item.ae2.chemical_storage_cell_256q", "Celda de almacenamiento de químicos ME de 256Q");
        add("item.ae2.typeless_chemical_storage_cell_256q",
                "Celda de almacenamiento de químicos sin tipos ME de 256Q");
        add("item.ae2.portable_chemical_cell_256q", "Celda de químicos portátil de 256Q");

        // Crystal machines, with Mekanism
        add("block.ae2.crystal_multiplier", "Multiplicador de cristales");
        add("block.ae2.crystal_multiplier_advanced", "Multiplicador de cristales avanzado");
        add("block.ae2.crystal_multiplier_elite", "Multiplicador de cristales de élite");
        add("block.ae2.crystal_multiplier_ultimate", "Multiplicador de cristales definitivo");
        add("block.ae2.crystal_processing_machine", "Procesadora de cristales");
        add("block.ae2.crystal_processing_machine_advanced", "Procesadora de cristales avanzada");
        add("block.ae2.crystal_processing_machine_elite", "Procesadora de cristales de élite");
        add("block.ae2.crystal_processing_machine_ultimate", "Procesadora de cristales definitiva");
        add("block.ae2.crystal_crafting_machine", "Fabricadora de cristales");
        add("gui.ae2.multiplier.StatusIdle", "Inactiva");
        add("gui.ae2.multiplier.StatusWorking", "Trabajando");
        add("gui.ae2.multiplier.StatusNoPower", "Sin energía");
        add("gui.ae2.multiplier.StatusOutputFull", "La salida está llena");
        add("gui.ae2.multiplier.StatusNeedSeeds", "Necesita %s cristales");
        add("gui.ae2.multiplier.StatusRedstone", "Detenida por la redstone");
        add("gui.ae2.multiplier.Lanes", "Líneas en paralelo: %s");
        add("gui.ae2.multiplier.PowerDraw", "Energía: %s AE/t");
        add("gui.ae2.multiplier.Progress", "Progreso: %s%%");
        add("gui.ae2.multiplier.Seeds", "Semillas");
        add("gui.ae2.multiplier.StorageMode", "Modo de almacenamiento");
        add("gui.ae2.multiplier.StoreInNetwork", "Los productos van a la red ME");
        add("gui.ae2.multiplier.PushToSides", "Los productos van a los inventarios de al lado");
        add("gui.ae2.multiplier.RecipeLock", "Bloqueo de receta");
        add("gui.ae2.multiplier.RecipeLocked", "Solo se fabrica la receta bloqueada");
        add("gui.ae2.multiplier.RecipeUnlocked", "Fabrica lo que haya en la cuadrícula");
        add("gui.ae2.multiplier.AutoInput", "Entrada automática");
        add("gui.ae2.multiplier.AutoInputOn", "Toma ingredientes de los inventarios de al lado");
        add("gui.ae2.multiplier.AutoInputOff", "Desactivada");
        add("gui.ae2.multiplier.SlotLimit", "Objetos por hueco: %s");
        add("gui.ae2.multiplier.UpgradeGroupMultiplier", "Multiplicadores de cristales");
        add("gui.ae2.multiplier.UpgradeGroupProcessing", "Procesadoras de cristales");
        add("gui.ae2.multiplier.MultiplicationCategory", "Multiplicación de cristales");
        add("gui.ae2.multiplier.ProcessingCategory", "Procesado de cristales");
        add("gui.ae2.multiplier.SeedNotConsumed", "La semilla no se consume");
        add("gui.ae2.multiplier.PerLane", "%s cristales por línea");
        add("gui.ae2.multiplier.RecipeCost", "%s FE/t, %s ticks");

        // Draconic Evolution
        add("block.ae2.draconic_pattern_provider", "Proveedor de patrones ME dracónico");
        add("item.ae2.cable_draconic_pattern_provider", "Panel proveedor de patrones ME dracónico");

        // Astral Sorcery
        add("item.ae2.starlight_acceleration_card", "Tarjeta de aceleración estelar");
        add("tooltip.ae2.astral.acceleration.speed",
                "Duplica la velocidad de la máquina. Hasta dos tarjetas por máquina.");
        add("tooltip.ae2.astral.acceleration.use",
                "Colócala en una ranura de mejora o úsala sobre una máquina.");
        add("tooltip.ae2.astral.acceleration.layout", "Tarjetas de aceleración estelar %s/%s  ·  ×%s");
        add("tooltip.ae2.astral.acceleration.clear",
                "Ranuras vacías. Al pegar se quitan todas las tarjetas de aceleración estelar.");
        add("gui.ae2.astral.upgrade.slot", "Ranura de mejora estelar");
        add("gui.ae2.astral.upgrade.insert", "Inserta una tarjeta de aceleración estelar");
        add("gui.ae2.astral.upgrade.speed", "Velocidad actual ×%s");
        add("gui.ae2.astral.upgrade.title", "Aceleración estelar");
        add("item.ae2.starlight_p2p_tunnel", "Túnel P2P de luz estelar");
        add("block.ae2.me_tree_beacon", "Faro arbóreo ME");
        add("block.ae2.me_starlight_infuser", "Infusor de luz estelar ME");
        add("block.ae2.me_lumen_crystallizer", "Cristalizador de lumen ME");
        add("item.ae2.me_lumen_crystallizer", "Cristalizador de lumen ME");
        add("item.ae2.me_lumen_crystal_collector", "Plano recolector de cristales de lumen ME");
        add("message.ae2.astral.crystallizer.supplied", "Se ha suministrado: %s (1).");
        add("message.ae2.astral.crystallizer.supply_hint",
                "Vuelve a hacer clic derecho para suministrar un catalizador.");
        add("message.ae2.astral.crystallizer.marked", "Cristalización de %s marcada con el catalizador: %s");
        add("message.ae2.astral.crystallizer.cleared",
                "Marca de cristalización borrada. El cristal existente terminará de crecer.");
        add("message.ae2.astral.crystallizer.catalyst",
                "Catalizador marcado: %s. Clic derecho agachado y con la mano vacía para borrarlo.");
        add("block.ae2.iridescent_attunement_altar", "Altar de sintonización iridiscente");
        add("observer_provider.ae2.iridescent_attunement_altar", "Altar de sintonización iridiscente");
        add("block.ae2.constellation_relay", "Relé de constelación");
        add("ae2.astral.configuration.attunementTicks", "Duración del relé de constelación");
        add("ae2.astral.configuration.attunementLumenPerCraft",
                "Coste del altar de sintonización iridiscente (Lm)");
        add("ae2.astral.configuration.attunementLumenPerCraft.tooltip",
                "Lumen prismático consumido al completar una sintonización que usó lumen. Por defecto: 50 Lm. Se pausa si no hay suficiente; no cuesta nada si los requisitos de constelación y cielo se cumplen todo el tiempo.");
        add("ae2.astral.configuration.lumenConsumption", "Consumo de lumen");
        add("ae2.astral.configuration.lumenConsumption.button", "Editar costes");
        add("ae2.astral.configuration.lumenConsumption.tooltip",
                "Lumen consumido por cada operación o sintonización completada, en Lm.");
        add("ae2.astral.configuration.autoChiselLumenPerCraft",
                "Coste del cincel de metal estelar automático (Lm)");
        add("ae2.astral.configuration.autoChiselLumenPerCraft.tooltip",
                "Lumen Evorsio consumido al completar una operación, tanto en modo inventario como de objetos tirados. Por defecto: 25 Lm. Se pausa si no hay suficiente.");
        add("ae2.astral.configuration.processing", "Tiempos de procesado de las máquinas");
        add("ae2.astral.configuration.processing.button", "Editar tiempos");
        add("ae2.astral.configuration.processing.tooltip",
                "Tiempo de procesado en ticks. 20 ticks = 1 segundo. Los cambios se aplican a las operaciones en curso al guardar.");
        add("ae2.astral.configuration.autoChiselTicks", "Tiempo del cincel automático (ticks)");
        add("ae2.astral.configuration.autoChiselTicks.tooltip",
                "Tiempo por operación en modo inventario y de objetos tirados. Por defecto: 40 ticks (2 segundos).");
        add("ae2.astral.configuration.transmutationFocalTicks", "Tiempo con luz estelar focal (ticks)");
        add("ae2.astral.configuration.transmutationFocalTicks.tooltip",
                "Tiempo de transmutación con luz de punto focal sin enfocar, directa o por P2P. Por defecto: 1200 ticks (60 segundos).");
        add("ae2.astral.configuration.transmutationStarlightTicks",
                "Tiempo con luz estelar enfocada (ticks)");
        add("ae2.astral.configuration.transmutationStarlightTicks.tooltip",
                "Tiempo de transmutación con luz enfocada de cristal o lente, incluso por P2P. La luz enfocada que coincida tiene prioridad sobre la focal. Por defecto: 200 ticks (10 segundos).");
        add("ae2.astral.configuration.transmutationOverclockTicks", "Tiempo con sobrecarga de lumen (ticks)");
        add("ae2.astral.configuration.transmutationOverclockTicks.tooltip",
                "Tiempo de transmutación tras pagar 5 Lm de Aion para sobrecargar. Por defecto: 20 ticks (1 segundo). Si falta lumen se usa el tiempo de la fuente de luz actual.");
        add("block.ae2.me_lumen_alchemy_array", "Matriz de lumen alquímica ME");
        add("gui.ae2.astral.alchemy_array.network_offline",
                "ME desconectado. Las matrices cercanas pueden aportar lumen. Aporta luz estelar líquida y un catalizador en el sitio.");
        add("block.ae2.me_celestial_gateway", "Traslador celestial ME");
        add("block.ae2.spatial_return_portal", "Portal de regreso espacial");
        add("gui.ae2.astral.gateway.use_star", "Usa las estrellas del traslador para viajar");
        add("gui.ae2.astral.gateway.requirements",
                "Inserta una celda de almacenamiento espacial. Cada dimensión debe superar los 5 bloques. Las celdas sin formatear se formatean solas.");
        add("gui.ae2.astral.gateway.progress", "Formateando: %s%%");
        add("gui.ae2.astral.gateway.ready", "Traslador activo");
        add("gui.ae2.astral.gateway.inactive", "Falta estructura o cielo");
        add("gui.ae2.astral.gateway.size", "Cada lado, más de 5 bloques");
        add("message.ae2.astral.gateway.inactive",
                "Completa la estructura del traslador y cumple primero sus requisitos de cielo.");
        add("message.ae2.astral.gateway.size", "Cada dimensión espacial debe ser mayor de 5 bloques.");
        add("message.ae2.astral.gateway.formatting", "La celda aún se está formateando.");
        add("message.ae2.astral.gateway.invalid",
                "Esta celda no tiene una parcela espacial válida. Inserta una celda sin formatear para formatearla.");
        add("message.ae2.astral.gateway.blocked",
                "No hay un punto de llegada seguro. Deja espacio libre sobre un suelo sólido.");
        add("message.ae2.astral.gateway.no_return",
                "Este portal de regreso no tiene ninguna entrada disponible.");
        add("item.ae2.constellation_core", "Núcleo de constelaciones");
        add("block.ae2.auto_starmetal_chisel", "Cincel de metal estelar automático");
        add("gui.ae2.astral.chisel.configuration", "Ajustes");
        add("gui.ae2.astral.chisel.inventory", "Volver a las ranuras de objetos");
        add("gui.ae2.astral.chisel.faces", "Ajustes de caras");
        add("gui.ae2.astral.chisel.face_controls", "Izquierdo: siguiente · Derecho: anterior");
        add("gui.ae2.astral.chisel.mode.hint",
                "Procesa los materiales de las ranuras o los objetos tirados cercanos.");
        add("gui.ae2.astral.chisel.round_robin.hint",
                "Activado: cambia de objeto tirado tras cada operación.\nDesactivado: sigue con la misma pila.");
        add("gui.ae2.astral.chisel.auto_input.hint",
                "Extrae materiales de los contenedores junto a las caras de entrada.\nTuberías y tolvas siguen pudiendo insertar si está desactivado.");
        add("gui.ae2.astral.chisel.auto_output.hint",
                "Envía los productos a los contenedores junto a las caras de salida.\nTuberías y tolvas siguen pudiendo extraer si está desactivado.");
        add("gui.ae2.astral.chisel.lumen", "Evorsio: %s / %s Lm");
        add("gui.ae2.astral.chisel.processing_cost", "Por operación: %s segundos, %s Lm de Evorsio");
        add("gui.ae2.astral.chisel.face_short.up", "Ar");
        add("gui.ae2.astral.chisel.face_short.down", "Ab");
        add("gui.ae2.astral.chisel.face_short.north", "N");
        add("gui.ae2.astral.chisel.face_short.south", "S");
        add("gui.ae2.astral.chisel.face_short.east", "E");
        add("gui.ae2.astral.chisel.face_short.west", "O");
        add("gui.ae2.astral.chisel.side.input_output", "Entrada / Salida");
        add("gui.ae2.astral.chisel.side.none", "Ninguna");
        add("gui.ae2.astral.chisel.auto_input.on", "Entrada automática: Sí");
        add("gui.ae2.astral.chisel.auto_input.off", "Entrada automática: No");
        add("gui.ae2.astral.chisel.auto_output.on", "Salida automática: Sí");
        add("gui.ae2.astral.chisel.auto_output.off", "Salida automática: No");
        add("gui.ae2.astral.chisel.mode.inventory", "Modo: Ranuras de objetos");
        add("gui.ae2.astral.chisel.mode.drops", "Modo: Objetos tirados");
        add("gui.ae2.astral.chisel.round_robin.on", "Turnarse: Sí");
        add("gui.ae2.astral.chisel.round_robin.off", "Turnarse: No");
        add("gui.ae2.astral.chisel.status.no_output", "No hay cara de salida");
        add("gui.ae2.astral.chisel.status.output_blocked", "Salida bloqueada");
        add("gui.ae2.astral.chisel.input", "Pieza");
        add("gui.ae2.astral.chisel.side_label", "%s: %s");
        add("gui.ae2.astral.chisel.side.disabled", "No");
        add("gui.ae2.astral.chisel.side.input", "Entrada");
        add("gui.ae2.astral.chisel.side.output", "Salida");
        add("gui.ae2.astral.chisel.direction.down", "Abajo");
        add("gui.ae2.astral.chisel.direction.up", "Arriba");
        add("gui.ae2.astral.chisel.direction.north", "Norte");
        add("gui.ae2.astral.chisel.direction.south", "Sur");
        add("gui.ae2.astral.chisel.direction.west", "Oeste");
        add("gui.ae2.astral.chisel.direction.east", "Este");
        add("gui.ae2.astral.chisel.status.idle", "Esperando objetos");
        add("gui.ae2.astral.chisel.status.unsplittable", "No se puede dividir más");
        add("gui.ae2.astral.chisel.status.output_full", "Hacen falta dos ranuras de salida vacías");
        add("gui.ae2.astral.chisel.status.no_lumen", "No hay suficiente Evorsio");
        add("gui.ae2.astral.chisel.status.working", "Procesando");
        add("item.ae2.non_empty_annihilation_plane", "Plano de aniquilación selectivo");
        add("tooltip.ae2.astral.non_empty_annihilation_plane",
                "Deja intactos los bloques que no sueltan nada. Por lo demás funciona como un plano de aniquilación.");
        add("block.ae2.altar_automation_interface", "Interfaz de automatización de altar");
        add("message.ae2.astral.altar.working",
                "Trabajo del altar en %s, %s, %s: esperando las condiciones de fabricación o a que termine");
        add("message.ae2.astral.altar.return_blocked",
                "Salida retenida: esperando espacio en el proveedor de patrones");
        add("message.ae2.astral.altar.not_found", "No hay ningún altar cargado en un radio de %s bloques");
        add("message.ae2.astral.altar.ready", "Altar más cercano: %s, %s, %s");
        add("gui.ae2.astral.wand.title", "Varita resonante ME");
        add("gui.ae2.astral.wand.linked", "Red ME vinculada");
        add("gui.ae2.astral.wand.unlinked", "No hay ninguna red ME vinculada");
        add("gui.ae2.astral.wand.items", "Usar objetos del ME");
        add("gui.ae2.astral.wand.items_detail", "Desactivado: toma los bloques de tu inventario");
        add("gui.ae2.astral.wand.items_hint",
                "Activado: usa primero los bloques del ME y completa lo que falte con tu inventario. Desactivado: usa solo tu inventario. Los fluidos y los bloques recuperados siguen usando la red ME vinculada.");
        add("gui.ae2.astral.wand.fluids", "Construir estanques de fluido");
        add("gui.ae2.astral.wand.fluids_detail", "Fluido fijo: luz estelar líquida");
        add("gui.ae2.astral.wand.fluids_hint",
                "Rellena los estanques del infusor que falten con luz estelar líquida del ME (1000 mB por fuente). Desactivado: no toca los estanques.");
        add("gui.ae2.astral.wand.replace", "Sustituir bloques existentes");
        add("gui.ae2.astral.wand.replace_detail", "Devuelve al ME los bloques sustituidos");
        add("gui.ae2.astral.wand.replace_hint",
                "Recupera al ME, con toque de seda, los bloques de construcción sustituibles. Se detiene si el ME no puede aceptarlos. Se omiten los bloques protegidos o irrompibles, contenedores, máquinas y objetos de varios bloques.");
        add("gui.ae2.astral.wand.on", "SÍ");
        add("gui.ae2.astral.wand.off", "NO");
        add("gui.ae2.astral.wand.toggle", "%s: %s");
        add("gui.ae2.astral.wand.saved", "Se guarda solo · Esc para cerrar");
        add("item.ae2.me_resonating_wand", "Varita resonante ME");
        add("tooltip.ae2.astral.wand.unlinked", "No hay ninguna red ME vinculada");
        add("tooltip.ae2.astral.wand.linked", "Red ME vinculada: %s en %s, %s, %s");
        add("tooltip.ae2.astral.wand.bind",
                "Vincúlala en un punto de acceso inalámbrico, o haz clic derecho sobre él agachado.");
        add("tooltip.ae2.astral.wand.configure",
                "Clic derecho al aire para abrir la pantalla de configuración.");
        add("message.ae2.astral.wand.missing_inventory",
                "Faltan materiales en el inventario: %s (hacen falta %s).");
        add("message.ae2.astral.wand.missing_combined",
                "Faltan materiales entre el ME y el inventario: %s (hacen falta %s en total).");
        add("message.ae2.astral.wand.recovery_full",
                "El ME no puede aceptar los bloques sustituidos. Construcción detenida.");
        add("message.ae2.astral.wand.recovery_pending",
                "Recuperación interrumpida. Los recursos restantes se guardan en la varita.");
        add("message.ae2.astral.wand.linked", "Varita resonante ME vinculada a esta red.");
        add("message.ae2.astral.wand.unlinked",
                "Vincula primero la varita a un punto de acceso inalámbrico.");
        add("message.ae2.astral.wand.unavailable",
                "El punto de acceso vinculado no existe o no está cargado.");
        add("message.ae2.astral.wand.out_of_range",
                "Ningún punto de acceso inalámbrico activo de esta red está al alcance.");
        add("message.ae2.astral.wand.no_power",
                "La red ME no tiene energía suficiente para suministrar esta estructura.");
        add("message.ae2.astral.wand.missing",
                "Faltan materiales en el ME: %s (hacen falta %s; los fluidos van en mB).");
        add("message.ae2.astral.wand.blocked",
                "No se puede construir en %s, %s, %s. Quita los obstáculos y revisa los permisos de construcción.");
        add("message.ae2.astral.wand.invalid_fluid", "Este fluido no puede formar aquí un bloque fuente.");
        add("message.ae2.astral.wand.interrupted",
                "Construcción interrumpida. Los materiales sin usar se devuelven o se guardan en la varita.");
        add("message.ae2.astral.wand.complete", "Esta estructura ya está completa.");
        add("message.ae2.astral.wand.built", "Se han colocado %s bloques.");
        add("guide.ae2.astral.liquid_starlight.source",
                "Tira los ingredientes en un bloque fuente de luz estelar líquida.");
        add("guide.ae2.astral.liquid_starlight.form",
                "Consume los ingredientes y el líquido para formar un nuevo cúmulo de cristales.");
        add("guide.ae2.astral.liquid_starlight.grow",
                "Consume el líquido con una probabilidad de aumentar en 1 el tamaño del cristal.");
        add("guide.ae2.astral.liquid_starlight.merge",
                "Consume el líquido para fusionar los cristales, conservando parte de sus atributos.");
        add("guide.ae2.astral.altar.conditions", "%s · %s s");
        add("guide.ae2.astral.altar.night", "Fabricar de noche");
        add("guide.ae2.astral.altar.any_time", "Fabricar a cualquier hora");
        add("guide.ae2.astral.altar.extra", "También hace falta tras empezar:");
        add("item.ae2.lumen_cell_housing", "Carcasa de celda de lumen ME (1k-256k)");
        add("item.ae2.lumen_storage_component_1k", "Componente de almacenamiento de lumen de 1k");
        add("item.ae2.lumen_storage_cell_1k", "Celda de almacenamiento de lumen ME de 1k");
        add("keytype.ae2.astral.lumen", "Lumen");
        add("storage.ae2.astral.lumen", "Almacenamiento externo de lumen");
        add("block.ae2.me_lumen_filament", "Filamento de lumen ME");
        add("gui.ae2.astral.filament.current", "Pedido: %s");
        add("gui.ae2.astral.filament.status", "Estado: %s");
        add("gui.ae2.astral.filament.buffer", "Reserva interna: %s Lm");
        add("gui.ae2.astral.filament.choose", "Elige un tipo de lumen");
        add("gui.ae2.astral.filament.stop", "Detener pedidos");
        add("gui.ae2.astral.filament.stop_hint", "Deja de pedir lumen.");
        add("gui.ae2.astral.filament.previous", "Página anterior");
        add("gui.ae2.astral.filament.next", "Página siguiente");
        add("gui.ae2.astral.filament.page", "%s / %s");
        add("message.ae2.astral.filament.none", "Ninguno");
        add("message.ae2.astral.filament.unconfigured", "Elige un tipo de lumen");
        add("message.ae2.astral.filament.offline", "ME desconectado. La reserva local admite 500 Lm");
        add("message.ae2.astral.filament.full", "Esperando espacio de almacenamiento");
        add("message.ae2.astral.filament.no_source", "No hay camino o fuente disponible");
        add("message.ae2.astral.filament.receiving", "Recibiendo");
        add("message.ae2.astral.filament.waiting", "Esperando para pedir");
        add("item.ae2.lumen_storage_cell_4k", "Celda de almacenamiento de lumen ME de 4k");
        add("item.ae2.lumen_storage_component_4k", "Componente de almacenamiento de lumen de 4k");
        add("item.ae2.lumen_storage_cell_16k", "Celda de almacenamiento de lumen ME de 16k");
        add("item.ae2.lumen_storage_component_16k", "Componente de almacenamiento de lumen de 16k");
        add("item.ae2.lumen_storage_cell_64k", "Celda de almacenamiento de lumen ME de 64k");
        add("item.ae2.lumen_storage_component_64k", "Componente de almacenamiento de lumen de 64k");
        add("item.ae2.lumen_storage_cell_256k", "Celda de almacenamiento de lumen ME de 256k");
        add("item.ae2.lumen_storage_component_256k", "Componente de almacenamiento de lumen de 256k");
        add("tooltip.ae2.astral.lumen_cell.artifact_enhanced", "Mejora de artefacto: %s/%s");
        add("guide.ae2.astral.altar.fluid", "Fluido: %s mB %s");
        add("guide.ae2.astral.altar.lumen", "Lumen: %s Lm %s");
        add("gui.ae2.astral.array.network", "Red ME");
        add("gui.ae2.astral.array.reserve", "Reserva");
        add("gui.ae2.astral.array.active", "En la cámara: %s");
        add("gui.ae2.astral.array.network_online", "Red ME conectada");
        add("gui.ae2.astral.array.network_offline",
                "ME desconectado. La producción puede usar luz estelar líquida y catalizadores locales.");
        add("gui.ae2.astral.array.catalyst_hint", "Inserta un catalizador.");
        add("gui.ae2.astral.array.catalyst_for", "Catalizador para %s");
        add("gui.ae2.astral.array.catalyst_marker_hint",
                "Inserta el objeto indicado o activa el suministro automático.");
        add("gui.ae2.astral.array.catalyst_missing", "No hay receta de catalizador para el lumen elegido.");
        add("gui.ae2.astral.array.export_hint", "Devuelve el lumen sobrante al ME.");
        add("gui.ae2.astral.array.lumen_hint", "%s / 4000 Lm. Marca dorada: reserva de %s Lm.");
        add("gui.ae2.astral.array.off", "No");
        add("gui.ae2.astral.array.apply", "Aplicar");
        add("gui.ae2.astral.array.export", "Exportar");
        add("gui.ae2.astral.array.online", "Activa");
        add("gui.ae2.astral.array.choose", "Elegir lumen");
        add("block.ae2.me_lumen_array", "Matriz de lumen ME");
        add("gui.ae2.astral.array.offline", "Sin red");
        add("gui.ae2.astral.array.filaments", "Filamentos");
        add("gui.ae2.astral.array.starlight", "Luz estelar %s / 2000 mB");
        add("gui.ae2.astral.array.target", "Meta");
        add("gui.ae2.astral.array.stored", "Lumen %s / 4000");
        add("gui.ae2.astral.array.on", "Sí");
        add("gui.ae2.astral.array.filaments_hint", "Permite que los filamentos de lumen ME extraigan lumen.");
        add("gui.ae2.astral.array.supply_hint", "Repone luz estelar líquida y catalizadores desde el ME.");
        add("gui.ae2.astral.array.target_hint", "Fija la cantidad de reserva.");
        add("gui.ae2.astral.array.marker_hint", "Arrastra para ajustar la reserva.");
        add("gui.ae2.astral.array.next", "Lumen siguiente.");
        add("gui.ae2.astral.array.previous", "Lumen anterior.");
        add("gui.ae2.astral.array.apply_hint", "Aplicar la reserva.");
        add("gui.ae2.astral.array.toggle", "%s: %s");
        add("gui.ae2.astral.array.supply", "Reponer");
        add("gui.ae2.astral.array.switching", "Esperando");
        add("gui.ae2.astral.array.switch_hint",
                "Esperando a que el lumen y el catalizador anteriores vuelvan al ME.");
        add("block.ae2.me_chalice", "Cáliz ME");
        add("gui.ae2.astral.chalice.network", "Red");
        add("gui.ae2.astral.chalice.reserve", "Reserva");
        add("gui.ae2.astral.chalice.active", "En el cáliz: %s");
        add("gui.ae2.astral.chalice.network_online", "Red ME conectada.");
        add("gui.ae2.astral.chalice.network_offline",
                "ME desconectado. El tanque sigue abasteciendo a los aparatos cercanos y admite transferencias manuales.");
        add("gui.ae2.astral.chalice.export_hint", "Devuelve el fluido sobrante al ME.");
        add("gui.ae2.astral.chalice.pull_hint", "Rellena desde el ME hasta la cantidad de reserva.");
        add("gui.ae2.astral.chalice.target_hint", "Fija la cantidad de reserva.");
        add("gui.ae2.astral.chalice.marker_hint", "Arrastra para ajustar la reserva.");
        add("gui.ae2.astral.chalice.apply_hint", "Aplicar la reserva.");
        add("gui.ae2.astral.chalice.fluid_hint", "%s / 64000 mB. Marca dorada: reserva de %s mB.");
        add("gui.ae2.astral.chalice.interaction_hint",
                "Clic derecho con un recipiente de fluido para transferir; con la mano vacía para configurar.");
        add("gui.ae2.astral.chalice.off", "No");
        add("gui.ae2.astral.chalice.on", "Sí");
        add("gui.ae2.astral.chalice.apply", "Aplicar");
        add("gui.ae2.astral.chalice.export", "Exportar");
        add("gui.ae2.astral.chalice.pull", "Traer del ME");
        add("gui.ae2.astral.chalice.online", "Activa");
        add("gui.ae2.astral.chalice.offline", "Sin red");
        add("gui.ae2.astral.chalice.choose", "Elegir fluido");
        add("gui.ae2.astral.chalice.filter_hint",
                "Suelta un fluido; clic derecho con un recipiente para marcar; clic con la mano vacía para borrar.");
        add("gui.ae2.astral.chalice.empty", "Vacío");
        add("gui.ae2.astral.chalice.target", "Meta");
        add("gui.ae2.astral.chalice.stored", "Fluido %s / 64000 mB");
        add("gui.ae2.astral.chalice.toggle", "%s: %s");
        add("gui.ae2.astral.chalice.switching", "Esperando");
        add("gui.ae2.astral.chalice.switch_hint", "Esperando a que se vacíe el fluido anterior.");
        add("gui.ae2.astral.chalice.previous", "Fluido anterior");
        add("gui.ae2.astral.chalice.next", "Fluido siguiente");
        add("gui.ae2.astral.chalice.clear", "Borrar el fluido elegido");
        add("gui.ae2.astral.chalice.clear_hint", "Borra el fluido elegido.");
        add("item.ae2.astral_fluix_crystal", "Cristal aberrante");
        add("block.ae2.astral_fluix_block", "Bloque de cristal aberrante");
        add("block.ae2.lumen_crystal_block", "Bloque de cristal de lumen");
        add("block.ae2.astral_fluix_cluster", "Cúmulo de cristal aberrante");
        add("item.ae2.astral_processor_press", "Prensa de inscripción aberrante");
        add("item.ae2.printed_astral_processor", "Circuito aberrante impreso");
        add("item.ae2.astral_processor", "Procesador aberrante");
        add("item.ae2.lumen_processor_press", "Prensa de inscripción de lumen");
        add("item.ae2.printed_lumen_processor", "Circuito de lumen impreso");
        add("item.ae2.lumen_processor", "Procesador de lumen");
        add("block.ae2.starlight_mysterious_cube", "Cubo misterioso estelar");
        add("block.ae2.starlight_transmutation_chamber", "Cámara de transmutación estelar");
        add("gui.ae2.astral.transmutation.status.output_blocked", "Ranuras de salida llenas");
        add("gui.ae2.astral.transmutation.status.missing_inputs", "Receta incompleta");
        add("gui.ae2.astral.transmutation.status.idle", "Esperando objetos");
        add("gui.ae2.astral.transmutation.network_offline",
                "ME desconectado. El procesado local sigue sin transferencias automáticas del ME.");
        add("gui.ae2.astral.transmutation.status.offline", "Red ME desconectada");
        add("gui.ae2.astral.transmutation.status.wrong_constellation", "Constelación equivocada");
        add("gui.ae2.astral.transmutation.status.no_starlight", "Esperando luz estelar");
        add("gui.ae2.astral.transmutation.progress", "%s / %s ticks");
        add("gui.ae2.astral.transmutation.local_output", "Salida local");
        add("gui.ae2.astral.transmutation.output", "Salida al ME");
        add("gui.ae2.astral.transmutation.network_online", "Red ME conectada");
        add("gui.ae2.astral.transmutation.status.running", "Transmutando");
        add("gui.ae2.astral.transmutation.input", "Entradas");
        add("gui.ae2.astral.transmutation.markers", "Existencias");
        add("gui.ae2.astral.transmutation.auto_pull_on", "Traer del ME: Sí");
        add("gui.ae2.astral.transmutation.auto_pull_off", "Traer del ME: No");
        add("gui.ae2.astral.transmutation.auto_pull_hint", "Extrae objetos de la red ME");
        add("gui.ae2.astral.transmutation.marker_empty", "Ningún objeto configurado");
        add("gui.ae2.astral.transmutation.marker_stock", "Actual: %s / Fijado: %s");
        add("gui.ae2.astral.transmutation.marker_hint",
                "Clic izquierdo con un objeto para fijar o aumentar la cantidad; clic derecho para reducirla. Clic izquierdo con el cursor vacío para borrar.");
        add("gui.ae2.astral.transmutation.marker_amount_hint",
                "Clic central para fijar la cantidad; rueda ±1, Mayús + rueda ±10.");
        add("gui.ae2.astral.transmutation.amount_title", "Fijar cantidad en existencias");
        add("gui.ae2.astral.transmutation.amount_range", "0–%s (0 borra la configuración)");
        add("gui.ae2.astral.transmutation.overclock_on", "Sobrecarga: Sí");
        add("gui.ae2.astral.transmutation.overclock_off", "Sobrecarga: No");
        add("gui.ae2.astral.transmutation.overclock_hint", "Usa lumen Aion para sobrecargar.");
        add("gui.ae2.astral.array.redstone", "Redstone");
        add("gui.ae2.astral.array.redstone_hint",
                "Activado: la producción necesita señal de redstone; desactivado: se ignora la redstone.");

        // ME Spawner
        add("block.ae2.me_spawner", "Generador de criaturas ME");
        add("block.ae2.spawner_controller", "Controlador de generadores");
        add("block.ae2.experience_liquefier", "Licuador de experiencia");
        add("block.ae2.experience_fluid_block", "Experiencia líquida");
        add("item.ae2.experience_crystal", "Cristal de experiencia");
        add("item.ae2.experience_crystal_block", "Bloque de cristal de experiencia");
        add("item.ae2.experience_conversion_card", "Tarjeta de conversión a experiencia");
        add("item.ae2.experience_differentiation_card", "Tarjeta de diferenciación de experiencia");
        add("item.ae2.probability_card", "Tarjeta de probabilidad");
        add("item.ae2.looting_card", "Tarjeta de botín");
        add("item.ae2.compressed_looting_card", "Tarjeta de botín comprimida");
        add("item.ae2.ultimate_looting_card", "Tarjeta de botín definitiva");
        add("item.ae2.spawner_cell_1k", "Celda de generador 1x");
        add("item.ae2.spawner_cell_4k", "Celda de generador 4x");
        add("item.ae2.spawner_cell_16k", "Celda de generador 16x");
        add("item.ae2.spawner_cell_64k", "Celda de generador 64x");
        add("item.ae2.spawner_cell_256k", "Celda de generador 256x");
        add("item.ae2.monster_disk_1k", "Disco de monstruos 1x");
        add("item.ae2.monster_disk_4k", "Disco de monstruos 4x");
        add("item.ae2.monster_disk_16k", "Disco de monstruos 16x");
        add("item.ae2.monster_disk_64k", "Disco de monstruos 64x");
        add("item.ae2.monster_disk_256k", "Disco de monstruos 256x");
        add("gui.ae2.spawner.StatusIdle", "En espera");
        add("gui.ae2.spawner.StatusWorking", "Trabajando");
        add("gui.ae2.spawner.StatusNoPower", "Falta energía");
        add("gui.ae2.spawner.PowerUsage", "Consumo de energía: %s AE/t");
        add("gui.ae2.spawner.StorageMode", "Destino de los productos");
        add("gui.ae2.spawner.StorageModeNetwork", "Los productos van a la red ME.");
        add("gui.ae2.spawner.StorageModeAdjacent",
                "Los productos solo van a los contenedores adyacentes de los lados activados. Lo que no cabe se destruye.");
        add("gui.ae2.spawner.OutputSides", "Lados");
        add("gui.ae2.spawner.OutputSidesOpen", "Configurar los lados de salida");
        add("gui.ae2.spawner.SideEnabled", "Activado");
        add("gui.ae2.spawner.SideDisabled", "Desactivado");
        add("gui.ae2.spawner.ControllerConflict", "Conflicto de controladores");
        add("gui.ae2.spawner.TankAmount", "%s / %s");
        add("gui.ae2.spawner.TankEmpty", "Tanque de fluido");
        add("gui.ae2.spawner.TargetFluid", "Fluido de salida: %s (clic para cambiar)");
        add("gui.ae2.spawner.DiskStored", "Guardado: %s");
        add("gui.ae2.spawner.DiskFull", "El disco está lleno");
        add("gui.ae2.spawner.DiskRecorded", "Muertes copiadas al disco");
        add("gui.ae2.spawner.DiskTitle", "Disco de monstruos");
        add("gui.ae2.spawner.DiskMobs", "Criaturas: %s / %s");
        add("gui.ae2.spawner.DiskHealth", "Vida: %s");
        add("gui.ae2.spawner.CrystalInfo",
                "Con una Tarjeta de conversión a experiencia en el Controlador de generadores, los productos destruidos se convierten en Cristales de experiencia.");
        add("gui.ae2.spawner.UpgradeGroupLooting", "Tarjetas de botín del generador");

        add("block.ae2.ae_enchanting_table", "Mesa de encantamientos AE");
        add("block.ae2.ae_fish", "Máquina de pesca AE");
        add("block.ae2.ae_brewing", "Máquina de pociones AE");
        add("block.ae2.ae_container_protection", "Protección de contenedores AE");
        add("gui.ae2.machines.EnergyStored", "Energía: %s / %s AE");
        add("gui.ae2.machines.Offline", "Sin canal o sin energía");
        add("gui.ae2.machines.FishingFilter", "Filtro de capturas");
        add("gui.ae2.machines.FishingFish", "Solo peces");
        add("gui.ae2.machines.FishingTreasure", "Solo tesoros");
        add("gui.ae2.machines.FishingModded", "Solo objetos de mods");
        add("gui.ae2.machines.FishingSkipUnstackable", "Descartar los objetos que no se apilan");
        add("gui.ae2.machines.ClickToTurnOn", "Haz clic para activarlo");
        add("gui.ae2.machines.ClickToTurnOff", "Haz clic para desactivarlo");
        add("gui.ae2.machines.BrewingWater", "Agua");
        add("gui.ae2.machines.BrewingWaterHint", "Los frascos de cristal se llenan gratis");
        add("gui.ae2.machines.EnchantStart", "Encantar");
        add("gui.ae2.machines.EnchantCost", "Cuesta %s AE");
        add("gui.ae2.machines.EnchantProgress", "Pagados %s de %s AE");
        add("gui.ae2.machines.EnchantNothing", "Elige primero los encantamientos");
        add("gui.ae2.machines.EnchantConflict", "Incompatible con otro encantamiento");
        add("gui.ae2.machines.EnchantAtMaximum", "Ya está en el nivel más alto");
        add("gui.ae2.machines.EnchantClick",
                "Clic: un nivel más. Clic derecho: un nivel menos. Con Shift: el más alto o ninguno.");
        add("gui.ae2.machines.ProtectionThreshold", "Máximo de objetos");
        add("gui.ae2.machines.ProtectionThresholdHint", "Sufijos: k, M, G, T, P y E");
        add("gui.ae2.machines.ProtectionProtect", "Proteger: %s");
        add("gui.ae2.machines.ProtectionProtectHint",
                "No puedes romper contenedores que guarden más objetos que estos.");
        add("gui.ae2.machines.ProtectionCollect", "Recoger: %s");
        add("gui.ae2.machines.ProtectionCollectHint",
                "Con Proteger desactivado, el contenido y lo que sueltan los contenedores que rompes van a la red.");
        add("gui.ae2.machines.ProtectionOn", "Sí");
        add("gui.ae2.machines.ProtectionOff", "No");
        add("gui.ae2.machines.ProtectionActive", "Activa");
        add("gui.ae2.machines.ProtectionNotOwner", "Solo su propietario puede cambiarla");
        add("gui.ae2.machines.ProtectionRefused",
                "Este contenedor está protegido: guarda %s objetos, más de %s");
        add("gui.ae2.machines.ProtectionNoRoom", "La red no tiene espacio para el contenido de este contenedor");
        add("gui.ae2.machines.ProtectionPending",
                "La Protección de contenedores AE aún tiene objetos que no caben en la red");

        add("gui.ae2.SearchTooltipHistory", "Flecha abajo: búsquedas recientes; Tab: completar");
        add("gui.ae2.PatternAccessAddFavorite", "Añadir a favoritos");
        add("gui.ae2.PatternAccessRemoveFavorite", "Quitar de favoritos");

        add("gui.ae2.FilterTerminalFavorite", "Marcar o quitar favorito");
        add("gui.ae2.DriveTerminalBytes", "Bytes: %s / %s");
        add("gui.ae2.DriveTerminalTypes", "Tipos: %s / %s");
        add("gui.ae2.DriveTerminalFull", "Lleno");

        // GUI: autocrafting
        add("gui.ae2.AutoCrafting", "Auto-fabricación");
        add("gui.ae2.CraftingPlan", "Plan de fabricación - %s");
        add("gui.ae2.PartialPlan", "Plan parcial (ingredientes faltantes)");
        add("gui.ae2.CraftingStatus", "Estado de fabricación");
        add("gui.ae2.CraftingCPUs", "CPUs de fabricación");
        add("gui.ae2.CPUs", "CPU");
        add("gui.ae2.SelectedCraftingCPU", "CPU de fabricación: %s");
        add("gui.ae2.NoCraftingCPUs", "No hay CPUs de fabricación disponibles");
        add("gui.ae2.NoCraftingJobs", "No hay trabajos de fabricación activos");
        add("gui.ae2.Automatic", "Automático");

        add("gui.ae2.CalculatingWait", "Calculando, por favor, espera...");
        add("gui.ae2.BytesUsed", "%s bytes usados");
        add("gui.ae2.ConfirmCraftCpuStatus", "Almacenamiento: %s : Coprocesadores: %s");
        add("gui.ae2.ConfirmCraftNoCpu", "Almacenamiento: N/A : Coprocesadores: N/A");

        add("gui.ae2.FromStorage", "Disponible: %s");
        add("gui.ae2.Missing", "Faltante: %s");
        add("gui.ae2.ToCraft", "Para fabricar: %s");
        add("gui.ae2.Crafting", "Fabricando: %s");
        add("gui.ae2.Scheduled", "Programado: %s");

        add("gui.tooltips.ae2.CpuSelectionMode", "Modo de auto-selección de CPU");
        add("gui.tooltips.ae2.CpuSelectionModeAny", "Para solicitudes de jugadores o automatización");
        add("gui.tooltips.ae2.CpuSelectionModePlayersOnly", "Solo para solicitudes de jugadores");
        add("gui.tooltips.ae2.CpuSelectionModeAutomationOnly", "Solo para solicitudes de automatización");

        add("gui.tooltips.ae2.CpuStatusStorage", "%s de almacenamiento");
        add("gui.tooltips.ae2.CpuStatusCoProcessor", "%s Coprocesador");
        add("gui.tooltips.ae2.CpuStatusCoProcessors", "%s Coprocesadores");
        add("gui.tooltips.ae2.CpuStatusCrafting", "Fabricando %s");
        add("gui.tooltips.ae2.CpuStatusCraftedIn", "Se fabricó %s en %s");

        add("gui.ae2.CraftErrorIncompletePlan", "Un plan incompleto no se puede enviar.");
        add("gui.ae2.CraftErrorMissingIngredient", "Algunos ingredientes no se pudieron extraer de la red.");
        add("gui.ae2.CraftErrorCpuBusy", "La CPU seleccionada ya está trabajando en otro trabajo.");
        add("gui.ae2.CraftErrorCpuOffline", "La CPU seleccionada está desconectada.");
        add("gui.ae2.CraftErrorCpuTooSmall", "La CPU seleccionada no tiene suficiente almacenamiento.");
        add("gui.ae2.CraftErrorNoCpuFound", "No hay CPUs de fabricación en la red.");
        add("gui.ae2.CraftErrorNoSuitableCpu", "Ninguna de las CPUs de fabricación es adecuada para este trabajo.");
        add("gui.ae2.CraftErrorNoSuitableCpuBusy", "Ocupadas: %d");
        add("gui.ae2.CraftErrorNoSuitableCpuOffline", "Desconectadas: %d");
        add("gui.ae2.CraftErrorNoSuitableCpuTooSmall", "Demasiado pequeñas: %d");
        add("gui.ae2.CraftErrorNoSuitableCpuExcluded", "Excluidas: %d");
        add("gui.ae2.CraftErrorReplan", "Replanear");
        add("gui.ae2.CraftErrorRetry", "Reintentar");

        add("gui.ae2.ToastCraftingJobFinishedTitle", "Fabricación automática completa");
        add("gui.ae2.ToastCraftingJobFinishedText", "%d %s");

        add("gui.ae2.CraftForceStart", "Forzar");
        add("gui.ae2.CraftForceStartHint",
                "Mantén Shift para iniciar igualmente; la CPU esperará los ingredientes que faltan");
        add("gui.ae2.CraftExportTree", "Exportar");
        add("gui.ae2.CraftExportTreeHint", "Guardar el árbol de fabricación como imagen");
        add("gui.ae2.CraftExportTreeSaved", "Árbol de fabricación guardado en %s");
        add("gui.ae2.CraftExportTreeFailed", "No se pudo exportar el árbol de fabricación: %s");
        add("gui.ae2.UsedPercentage", "Usa %s de lo almacenado");
        add("gui.tooltips.ae2.CpuStatusSuspended", "Suspendida");

        // GUI: patterns
        add("gui.ae2.Patterns", "Patrones");
        add("gui.ae2.CraftingPattern", "Patrones de fabricación");
        add("gui.ae2.ProcessingPattern", "Patrones de procesamiento");
        add("gui.ae2.SmithingTablePattern", "Patrones de mesa de herrería");
        add("gui.ae2.StonecuttingPattern", "Patrones de cortapiedras");
        add("gui.ae2.Encoded", "Codificado");
        add("gui.ae2.InvalidPattern", "Patrón inválido");

        add("gui.ae2.Crafts", "Fabrica");
        add("gui.ae2.Produces", "Produce");
        add("gui.ae2.PatternTooltipSubstitutions", "Sustituye objetos alternativos");
        add("gui.ae2.PatternTooltipFluidSubstitutions", "Usa fluidos directamente");

        add("gui.tooltips.ae2.Encode", "Codificar patrón");
        add("gui.tooltips.ae2.EncodeDescription",
                "Escribir el patrón introducido en el patrón codificado actual, o en un patrón en blanco disponible.");
        add("gui.tooltips.ae2.CycleProcessingOutput", "Ciclar salidas");
        add("gui.tooltips.ae2.CycleProcessingOutputTooltip", "Cambiar la salida primaria de este patrón");

        add("gui.ae2.PatternEncoding.primary_processing_result_tooltip", "Resultado de procesamiento primario");
        add("gui.ae2.PatternEncoding.primary_processing_result_hint",
                "Puede ser solicitado a través del sistema de fabricación automatizado.");
        add("gui.ae2.PatternEncoding.secondary_processing_result_tooltip", "Resultado de procesamiento secundario");
        add("gui.ae2.PatternEncoding.secondary_processing_result_hint",
                "No puede ser solicitado directamente a través del sistema de fabricación automatizado, pero se utilizará antes de los objetos almacenados en recetas de múltiples pasos.");

        add("gui.tooltips.ae2.SubstitutionsOn", "Sustituciones habilitadas");
        add("gui.tooltips.ae2.SubstitutionsDescEnabled", "Haz clic para evitar objetos alternativos en la receta.");
        add("gui.tooltips.ae2.SubstitutionsOff", "Sustituciones deshabilitadas");
        add("gui.tooltips.ae2.SubstitutionsDescDisabled", "Haz clic para permitir objetos alternativos en la receta.");
        add("gui.tooltips.ae2.FluidSubstitutions", "Sustituciones de fluidos");
        add("gui.tooltips.ae2.FluidSubstitutionsDescEnabled",
                "Intentar usar fluidos en lugar de objetos.\nLos ingredientes sustituibles están marcados en verde.");
        add("gui.tooltips.ae2.FluidSubstitutionsDescDisabled", "No usar fluidos.");

        add("gui.ae2.ReturnInventory", "Inventario de retorno");
        add("gui.ae2.tiers.DenseAssembler", "Ensamblador denso");
        add("gui.ae2.tiers.HyperdenseAssembler", "Ensamblador hiperdenso");
        add("gui.ae2.tiers.QuantumAssembler", "Ensamblador cuántico");
        add("gui.ae2.tiers.InterstellarAssembler", "Ensamblador interestelar");
        add("gui.ae2.tiers.Job", "Trabajo %s de %s");
        add("gui.ae2.tiers.Busy", "En curso: %s de %s");
        add("gui.ae2.tiers.PreviousJob", "Trabajo anterior (Shift: 10)");
        add("gui.ae2.tiers.NextJob", "Trabajo siguiente (Shift: 10)");
        add("gui.ae2.tiers.NextBusyJob", "Siguiente trabajo en curso");
        add("gui.ae2.tiers.Patterns", "Patrones (%s/%s)");
        add("gui.ae2.tiers.Page", "Página %s de %s");
        add("gui.ae2.tiers.PreviousPage", "Página anterior");
        add("gui.ae2.tiers.NextPage", "Página siguiente");
        add("gui.ae2.tiers.OpenInterface", "Interfaz");
        add("gui.ae2.tiers.OpenPatterns", "Patrones");
        add("gui.ae2.tiers.LockedWhileLow", "Bloqueado: sin señal");
        add("gui.ae2.tiers.LockedWhileHigh", "Bloqueado: con señal");
        add("gui.ae2.tiers.LockedUntilPulse", "Bloqueado: espera un pulso");
        add("gui.ae2.tiers.LockedUntilResult", "Bloqueado: espera el resultado");
        add("gui.ae2.tiers.PackageCount", "Patrones: %s");
        add("gui.ae2.tiers.PackageHint", "Clic derecho para sacarlos, o Shift + clic dentro de un proveedor");
        add("gui.ae2.tiers.CondenserMultiplier", "Cada objeto condensado cuenta como %s");

        add("gui.ae2.InputTagHint", "Ctrl + clic: elegir etiqueta");
        add("gui.ae2.InputTagExact", "Solo el objeto exacto");
        add("gui.ae2.PatternTooltipTag", "Acepta la etiqueta");

        // GUI: storage cells and upgrades
        add("gui.ae2.infinity_cell.CellName", "Celda ME infinita de %s");
        add("gui.ae2.infinity_cell.Content", "Contenido: %s");
        add("gui.ae2.infinity_cell.Hint", "Suministro infinito. Lo que se inserte se destruye.");
        add("gui.ae2.MENetworkStorage", "Almacenamiento de red ME");
        add("gui.ae2.ExternalStorage", "Almacenamiento externo (%s)");
        add("gui.ae2.CantStoreItems", "¡No se pueden almacenar contenidos!");
        add("gui.ae2.CantFitInsideStorageCell", "Este objeto no cabe en otras celdas de almacenamiento");
        add("gui.ae2.IncompatibleWithCell", "Incompatible con la celda");

        add("gui.ae2.Partitioned", "Particionado");
        add("gui.ae2.Included", "Incluido");
        add("gui.ae2.Excluded", "Excluido");
        add("gui.ae2.Precise", "Preciso");
        add("gui.ae2.Fuzzy", "Difuso");

        add("gui.ae2.Unformatted", "Sin formato");
        add("gui.ae2.SerialNumber", "Número de serie: %s");
        add("gui.ae2.StoredSize", "Tamaño almacenado: %dx%dx%d");
        add("gui.ae2.SpatialCapacity", "Capacidad: %dx%dx%d");

        add("gui.ae2.StorageCellTooltipUpgrades", "Mejoras:");
        add("gui.ae2.CompatibleUpgrades", "Mejoras compatibles:");
        add("gui.ae2.CompatibleUpgrade", "%s (%s)");
        add("gui.tooltips.ae2.SupportedBy", "Soportado por:");

        add("gui.ae2.resource.ENERGY", "Energía");
        add("gui.ae2.resource.XP", "Experiencia");
        add("gui.ae2.resource.MANA", "Maná");
        add("gui.ae2.resource.SOURCE", "Source");
        add("gui.ae2.resource.BLOOD", "Sangre (LP)");
        add("gui.ae2.resource.SOUL", "Almas");
        add("gui.ae2.soul.BroadcastTarget", "Difusor de almas: %s, %s, %s");
        add("gui.ae2.soul.BroadcastDimension", "Dimensión: %s");
        add("gui.ae2.soul.BroadcastSelected", "Difusor de almas seleccionado en %s, %s, %s");
        add("gui.ae2.soul.BroadcastCleared", "Selección del difusor de almas borrada");
        add("gui.ae2.soul.BroadcastNeeded",
                "Primero selecciona un difusor de almas: haz clic derecho en él con esta herramienta");
        add("gui.ae2.soul.BroadcastMissing", "El difusor de almas seleccionado ya no existe");
        add("gui.ae2.soul.BroadcastOtherDimension", "El difusor de almas seleccionado está en otra dimensión");
        add("gui.ae2.soul.MachineConnected", "Enlazado al difusor de almas");
        add("gui.ae2.soul.MachineDisconnected", "Desenlazado del difusor de almas");
        add("gui.ae2.soul.MachineTaken", "Ya lo acelera otro difusor de almas o una tarjeta de almas");
        add("gui.ae2.soul.MachineOutOfRange", "Fuera de alcance: como mucho a %s bloques");
        add("gui.ae2.soul.MachineCannotAccelerate", "Este bloque no se puede acelerar");
        add("gui.ae2.soul.BroadcastLinkedMachines", "Máquinas: %s activas de %s");
        add("gui.ae2.soul.BroadcastRange", "Alcance: %s bloques");
        add("gui.ae2.soul.BroadcastSoulCost", "Almas/min: %s (máx. %s)");
        add("gui.ae2.soul.BroadcastMachineList", "Máquinas");
        add("gui.ae2.soul.BroadcastMachineUnloaded", "Sin cargar");
        add("gui.ae2.soul.BroadcastMachineDistance", "A %s bloques");
        add("gui.ae2.soul.BroadcastMachineHighlightHint", "Clic para resaltarla en el mundo");
        add("gui.ae2.soul.BroadcastMachineUnlinkHint", "Clic para desenlazarla");
        add("gui.ae2.soul.CollectorLasers", "Bases láser: %s");
        add("gui.ae2.soul.CollectorRange", "Alcance: %s×%s chunks");
        add("gui.ae2.soul.CollectorCollected", "Último minuto: %s almas");
        add("gui.ae2.soul.SoulCardMultiplier", "Velocidad: %s Soul Surges");
        add("gui.ae2.soul.SoulCardHint", "Clic derecho para subirla, Shift + clic derecho para bajarla");
        add("gui.ae2.resource.XP_CELL_HINT",
                "Clic derecho: guarda tu experiencia. Agachado + clic derecho: la recupera.");

        // GUI: network, energy, wireless and spatial IO
        add("gui.ae2.NetworkDetails", "Detalles de la red (%d canales)");
        add("gui.ae2.ChannelEnergyDrain", "Drenaje pasivo del canal: %s");
        add("gui.ae2.EnergyDrain", "Drenaje pasivo: %s");
        add("gui.ae2.EnergyGenerationCapacity", "Capacidad de generación: %s");
        add("gui.ae2.PowerInputRate", "Generación de energía: %s");
        add("gui.ae2.PowerUsageRate", "Uso de energía: %s");
        add("gui.ae2.StoredEnergy", "Energía almacenada");
        add("gui.ae2.Installed", "Instalado: %s");
        add("gui.ae2.NoChannel", "Canal faltante");
        add("gui.ae2.OutOfPower", "Sin energía");

        add("gui.ae2.Linked", "Vinculado");
        add("gui.ae2.Unlinked", "No vinculado");
        add("gui.ae2.WirelessRange", "Alcance: %s m");
        add("gui.tooltips.ae2.LinkWirelessTerminal", "Vincular terminales inalámbricas aquí");
        add("gui.tooltips.ae2.PlaceWirelessBooster", "Aumenta el alcance con potenciadores inalámbricos");
        add("gui.ae2.InvalidSingularity", "Singularidad inválida");

        add("gui.ae2.StoredPower", "Energía almacenada: %s");
        add("gui.ae2.MaxPower", "Energía máxima: %s");
        add("gui.ae2.RequiredPower", "Energía requerida: %s");
        add("gui.ae2.Efficiency", "Eficiencia: %s%%");
        add("gui.ae2.SCSSize", "Tamaño de la ECE: %sx%sx%s");
        add("gui.ae2.SCSInvalid", "Tamaño de la ECE: inválido");

        add("gui.ae2.SpatialAnchorStatistics", "Estadísticas de red");
        add("gui.ae2.SpatialAnchorUsedPower", "Uso de energía: %s");
        add("gui.ae2.SpatialAnchorLoadedChunks", "Chunks cargados: %s");
        add("gui.ae2.SpatialAnchorAll", "Abarcando: %d chunks en %d mundos");
        add("gui.ae2.SpatialAnchorAllLoaded", "Cargando: %d chunks en %d mundos");

        add("gui.ae2.units.eu", "EU");
        add("gui.tooltips.ae2.PlaceRangeCard", "Tarjeta de alcance infinito o dimensional");
        add("gui.ae2.WirelessRangeDimensional", "Alcance: cualquier dimensión");
        add("gui.ae2.WirelessRangeInfinite", "Alcance: ilimitado");

        add("gui.ae2.WirelessCurrentTerminal", "Terminal actual: %s");
        add("gui.ae2.WirelessSwitchTerminal", "Cambiar a %s");
        add("gui.ae2.WirelessPickBlock", "Elegir bloque");
        add("gui.ae2.WirelessCraftIfMissing", "Fabricar si falta");
        add("gui.ae2.WirelessRestock", "Reposición");
        add("gui.ae2.WirelessMagnet", "Imán");
        add("gui.ae2.WirelessMagnetFilterShort", "Imán: recoger / a la red");
        add("gui.ae2.WirelessPickupToNetwork", "Recoger a la red");
        add("gui.ae2.WirelessFilterAllow", "Modo: permitir");
        add("gui.ae2.WirelessFilterDeny", "Modo: denegar");
        add("gui.ae2.WirelessInsertAllow", "Recogida: permitir");
        add("gui.ae2.WirelessInsertDeny", "Recogida: denegar");

        add("gui.ae2.WirelessImportEnabled", "Tarjeta de importación");
        add("gui.ae2.WirelessExportEnabled", "Tarjeta de exportación");
        add("gui.ae2.WirelessFeedingEnabled", "Tarjeta de alimentación");
        add("gui.ae2.WirelessTerminalName", "Nombre");
        add("gui.ae2.WirelessTerminalRename", "Renombrar");
        add("gui.ae2.WirelessTerminalRainbow", "Arcoíris");
        add("gui.ae2.WirelessTerminalRainbowHint",
                "Funciona cuando la terminal ya se ha teñido con los 16 tintes, y mientras tenga color");
        add("gui.ae2.TransferCardImportHint", "Haz clic en las ranuras de las que importar");
        add("gui.ae2.TransferCardExportHint", "Haz clic en una ranura para elegir su número de filtro");

        // Item tooltips and recipe hints
        add("gui.ae2.MysteriousQuote", "\"A través de otros nos convertimos a nosotros mismos.\"");
        add("gui.ae2.NotSoMysteriousQuote", "\"Hasta ahora, no importa cuán cerca.\"");
        add("gui.tooltips.ae2.DoesntDespawn", "Este objeto no se desvanecerá.");

        add("gui.ae2.CanBeEnchanted", "Puede ser encantado");
        add("gui.ae2.IncreasedEnergyUseFromEnchants", "Los encantamientos aumentan el uso de energía");
        add("gui.ae2.IntrinsicEnchant", "Siempre tiene al menos %s");
        add("gui.ae2.TankBucketCapacity", "Puede almacenar hasta %d cubos");
        add("gui.ae2.TankAmount", "Cantidad: %d");
        add("gui.ae2.TankCapacity", "Capacidad: %d");

        add("gui.ae2.Facade", "Fachada (%s)");
        add("gui.ae2.FacadeCrafting", "Fabricación de fachadas");
        add("gui.ae2.PutAFluixBlock", "Pon un bloque de fluix aquí");
        add("gui.ae2.PutAQuartzTool", "Pon un arma o herramienta de cuarzo aquí");

        add("gui.ae2.P2PAttunementEnergy", "Almacenamiento de energía portátil (por ejemplo, baterías)");
        add("gui.ae2.P2PAttunementFluid", "Almacenamiento de fluidos portátil (por ejemplo, tanques, cubos)");
        add("gui.ae2.OCTunnel", "OpenComputers");
        add("gui.ae2.PressureTunnel", "Presión");

        add("gui.ae2.InWorldCrafting", "Fabricación en el mundo de AE2");
        add("gui.ae2.CertusQuartzObtain",
                "El cuarzo certus se obtiene al cultivar los diversos bloques de brotador de cuarzo certus, que se pueden encontrar en meteoritos o fabricar a partir de bloques de cuarzo certus normales.");
        add("gui.ae2.inWorldCraftingPresses",
                "Las prensas de fabricación se obtienen al romper un cubo misterioso. Los cubos misteriosos están en el centro de los meteoritos que se pueden encontrar alrededor del mundo. Se pueden localizar usando una brújula de meteoritos.");
        add("gui.ae2.inWorldSingularity",
                "Para crear, deja caer 1 singularidad y 1 polvo de ender y causa una explosión dentro del alcance de los objetos.");
        add("gui.ae2.TransformTypeExplode", "Explosión");
        add("gui.ae2.TransformTypeThrowInFluid", "Arrojar en %s");

        add("gui.ae2.OfSecondOutput", "%1$d%% de probabilidad de segunda salida.");
        add("gui.ae2.NoSecondOutput", "Sin salida secundaria");
        add("gui.ae2.MultipleOutputs", "%1$d%% segunda salida, %2$d%% tercera salida.");

        // Chat and action bar messages
        add("chat.ae2.LoadedSettings", "Configuración del dispositivo cargada desde la tarjeta de memoria.");
        add("chat.ae2.SavedSettings", "Configuración actual del dispositivo copiada a la tarjeta de memoria.");
        add("chat.ae2.ResetSettings", "Nueva configuración de dispositivo creada y copiada a la tarjeta de memoria.");
        add("chat.ae2.SettingCleared", "Tarjeta de memoria borrada.");
        add("chat.ae2.InvalidMachine", "No se pudo cargar la configuración de un dispositivo incompatible.");
        add("chat.ae2.InvalidMachinePartiallyRestored", "Configuración cargada parcialmente: %s.");
        add("chat.ae2.MissingUpgrades", "No hay suficientes %s para restaurar las mejoras (faltan %s).");
        add("chat.ae2.MissingBlankPatterns",
                "No hay suficientes patrones en blanco para restaurar los patrones (faltan %s).");
        add("gui.ae2.RestoredGenericSettingConfigInv", "inventario de configuración");
        add("gui.ae2.RestoredGenericSettingPriority", "prioridad");
        add("gui.ae2.RestoredGenericSettingSettings", "configuración");
        add("gui.ae2.RestoredGenericSettingUpgrades", "mejoras");

        add("exported_setting.ae2.exported_condenser_recipe", "Receta del condensador");
        add("exported_setting.ae2.exported_config_inv", "Filtro");
        add("exported_setting.ae2.exported_custom_name", "Nombre personalizado");
        add("exported_setting.ae2.exported_level_emitter_value", "Valor del emisor de nivel");
        add("exported_setting.ae2.exported_p2p_frequency", "Frecuencia punto a punto");
        add("exported_setting.ae2.exported_p2p_type", "Tipo punto a punto");
        add("exported_setting.ae2.exported_patterns", "Patrones");
        add("exported_setting.ae2.exported_priority", "Prioridad");
        add("exported_setting.ae2.exported_push_direction", "Dirección de empuje");
        add("exported_setting.ae2.exported_settings", "Configuración");
        add("exported_setting.ae2.exported_transceiver_link", "Frecuencia del transceptor");
        add("exported_setting.ae2.exported_upgrades", "Mejoras");

        add("chat.ae2.MaxUpgradesInstalled", "La capacidad de mejora de esta máquina ha sido alcanzada.");
        add("chat.ae2.MaxUpgradesOfTypeInstalled", "No se pueden instalar más tarjetas de mejora de este tipo.");
        add("chat.ae2.UnsupportedUpgrade", "Esta mejora no es compatible con esta máquina.");
        add("chat.ae2.OnlyEmptyCellsCanBeDisassembled",
                "Solo se pueden desensamblar las celdas de almacenamiento vacías.");
        add("chat.ae2.ChestCannotReadStorageCell", "El cofre ME no puede leer la celda de almacenamiento.");
        add("chat.ae2.CraftingCpuBusy", "¡Esta CPU de fabricación está ocupada!");
        add("chat.ae2.AmmoDepleted", "Munición agotada.");
        add("chat.ae2.isNowLocked", "El monitor ahora está bloqueado.");
        add("chat.ae2.isNowUnlocked", "El monitor ahora está desbloqueado.");
        add("chat.ae2.FacadePropertySelected", "Ahora se está recorriendo la propiedad '%s'.");
        add("chat.ae2.FacadePropertyWrapped",
                "Se ha vuelto al primer valor de '%s'. Puedes cambiar las propiedades golpeando la fachada.");

        add("chat.ae2.DeviceNotLinked", "El dispositivo no está vinculado.");
        add("chat.ae2.LinkedNetworkNotFound", "No se pudo encontrar la red vinculada");
        add("chat.ae2.OutOfRange", "Fuera de alcance inalámbrico.");
        add("chat.ae2.TransceiverNotOwner", "Solo el dueño de este transceptor inalámbrico puede usarlo.");
        add("chat.ae2.DeviceNotPowered", "El dispositivo tiene poca energía.");
        add("chat.ae2.MachineNotPowered", "La máquina no está alimentada.");
        add("chat.ae2.CommunicationError", "Error de comunicación con la red.");
        add("chat.ae2.UnknownHotkey", "Tecla de acceso rápido desconocida: ");
        add("ae2.permission_denied", "Careces de permisos para acceder a esto.");

        add("chat.ae2.NoSpatialIOLevel", "Falta el nivel de E/S espacial: %s");
        add("chat.ae2.NoSpatialIOPlots", "No hay parcelas de E/S espacial.");
        add("chat.ae2.NotInSpatialStorageLevel", "Debe estar dentro del nivel de almacenamiento espacial.");
        add("chat.ae2.NotStorageCell",
                "¡Los objetos de celda de almacenamiento no implementan la interfaz de celda de almacenamiento!");
        add("chat.ae2.Plot", "Parcela");
        add("chat.ae2.PlotID", "ID de parcela");
        add("chat.ae2.PlotNotFound", "Parcela no encontrada: %s");
        add("chat.ae2.PlotNotFoundForCurrentPosition", "No se pudo encontrar una parcela para la posición actual.");
        add("chat.ae2.ClickToShowDetails", "Haz clic para mostrar detalles");
        add("chat.ae2.ClickToTeleport", "Haz clic para teletransportarte a la parcela");
        add("chat.ae2.Origin", "Origen");
        add("chat.ae2.Size", "Tamaño");
        add("chat.ae2.Owner", "Propietario");
        add("chat.ae2.PlayerConnected", "%s [Conectado]");
        add("chat.ae2.PlayerDisconnected", "%s [Desconectado]");
        add("chat.ae2.MinecraftProfile", "Perfil de Minecraft (%s)");
        add("chat.ae2.UnknownAE2Player", "Jugador de AE2 desconocido (%s)");
        add("chat.ae2.Unknown", "Desconocido");
        add("chat.ae2.RegionFile", "Archivo de región");
        add("chat.ae2.LastTransition", "Última transición:");
        add("chat.ae2.LastTransitionUnknown", "Última transición desconocida");
        add("chat.ae2.NoLastTransition", "Esta parcela no tiene una última transición conocida.");
        add("chat.ae2.Source", "Fuente");
        add("chat.ae2.SourceLink", "%s - %s a %s");
        add("chat.ae2.When", "Cuándo");

        add("chat.ae2.ChannelModeCurrent", "Modo de canal actual: %s");
        add("chat.ae2.ChannelModeSet", "Modo de canal establecido en %s. Se actualizaron %s redes.");
        add("chat.ae2.CompassTestSection", "Sección [y=%s-%s] %s: %s");
        add("chat.ae2.TestWorldNotInCreativeMode", "El comando solo se puede usar en modo creativo.");
        add("chat.ae2.TestWorldNotInSuperflat", "¡Un mundo de prueba solo se puede configurar en un mundo superplano!");
        add("chat.ae2.TestWorldSetupComplete", "Configuración del mundo de prueba completada en %s");
        add("chat.ae2.TestWorldSetupFailed", "La configuración del mundo de prueba falló: %s");
        add("chat.ae2.SpecialThanks", "Agradecimientos especiales a %s");

        add("chat.ae2.CraftingJobFinished", "Fabricación terminada: %s x %s");
        add("chat.ae2.CraftingMissingIngredients",
                "No se puede iniciar la fabricación automática de %s en %s. Faltan: %s");
        add("chat.ae2.PickBlockNoSpace", "No hay espacio para el bloque elegido.");
        add("chat.ae2.StorageCellFull", "%s (ranura %s) de %s en %s (%s): celda llena, no quedan bytes.");
        add("chat.ae2.StorageCellTypesFull", "%s (ranura %s) de %s en %s (%s): celda llena, no quedan tipos.");

        add("chat.ae2.WirelessCurrentTerminal", "Terminal actual: %s");
        add("chat.ae2.WirelessNoSingularity", "Falta la singularidad cuántica entrelazada.");
        add("chat.ae2.WirelessNoQuantumBridge", "No se encontró el puente de red cuántico. ¿Está en chunks cargados?");
        add("chat.ae2.WirelessBridgeNotPowered", "La red del puente cuántico no tiene energía.");
        add("chat.ae2.WirelessNetworkMismatch",
                "El puente cuántico y el punto de acceso pertenecen a redes distintas.");
        add("chat.ae2.WirelessMagnetOff", "Imán: desactivado");
        add("chat.ae2.TypelessCellHoldOne", "Sostén en la mano una celda sin tipos que contenga algo.");
        add("chat.ae2.TypelessCellId", "ID de la celda: %s");
        add("chat.ae2.TypelessCellIdUnknown", "No hay contenido guardado con el ID %s");
        add("chat.ae2.TypelessCellRecovered", "%s recibió una celda con el contenido de %s");
        add("chat.ae2.WirelessMagnetInventory", "Imán: recoger al inventario");
        add("chat.ae2.WirelessMagnetNetwork", "Imán: recoger a la red");
        add("chat.ae2.WirelessMagnetPickupOnly", "Imán desactivado, recoger a la red");
        add("chat.ae2.WirelessRestockOff", "Reposición: desactivada");
        add("chat.ae2.WirelessRestockOn", "Reposición: activada");

        // Commands
        add("commands.ae2.usage",
                "Comandos proporcionados por Applied Energistics 2 - usa /ae2 list para una lista, y /ae2 help _____ para ayuda con un comando.");
        add("commands.ae2.permissions", "No tienes permisos adecuados para ejecutar este comando.");
        add("commands.ae2.ChunkLoggerOn", "El registro de chunks ahora está activado");
        add("commands.ae2.ChunkLoggerOff", "El registro de chunks ahora está desactivado");

        // Jade (block information)
        add("waila.ae2.DeviceOnline", "Dispositivo en línea");
        add("waila.ae2.DeviceOffline", "Dispositivo sin conexión");
        add("waila.ae2.DeviceMissingChannel", "Dispositivo sin canal");
        add("waila.ae2.NetworkBooting", "Red iniciándose");
        add("waila.ae2.Channels", "%1$d Canales");
        add("waila.ae2.ChannelsOf", "%1$d de %2$d Canales");
        add("waila.ae2.ErrorControllerConflict", "Error: Conflicto de controlador");
        add("waila.ae2.ErrorNestedP2PTunnel", "Error: Túnel punto a punto anidado");
        add("waila.ae2.ErrorTooManyChannels", "Error: Demasiados canales");

        add("waila.ae2.P2PUnlinked", "No vinculado");
        add("waila.ae2.P2PInputOneOutput", "Vinculado (lado de entrada)");
        add("waila.ae2.P2PInputManyOutputs", "Vinculado (lado de entrada) - %d Salidas");
        add("waila.ae2.P2POutput", "Vinculado (lado de salida)");
        add("waila.ae2.P2PFrequency", "Frecuencia: %s");
        add("waila.ae2.P2PMECarriedChannels", "Canales transportados: %d");

        add("waila.ae2.CraftingLockedByRedstoneSignal", "Bloqueado por señal de redstone");
        add("waila.ae2.CraftingLockedByLackOfRedstoneSignal", "Bloqueado por falta de señal de redstone");
        add("waila.ae2.CraftingLockedUntilPulse", "Esperando pulso de redstone para desbloquear");
        add("waila.ae2.CraftingLockedUntilResult", "Esperando %s (%d) para desbloquear");

        add("waila.ae2.Charged", "%d%% cargado");
        add("waila.ae2.Stored", "Almacenado: %s / %s");
        add("waila.ae2.Contains", "Contiene: %s");
        add("waila.ae2.Crafting", "Fabricando: %s");
        add("waila.ae2.Showing", "Mostrando");
        add("waila.ae2.Locked", "Bloqueado");
        add("waila.ae2.Unlocked", "Desbloqueado");
        add("waila.ae2.Suppressed", "Suprimido");
        add("waila.ae2.EnchantedWith", "Encantado con:");

        add("config.jade.plugin_ae2.charger", "Cargador de AE2");
        add("config.jade.plugin_ae2.crafting_monitor", "Monitor de fabricación de AE2");
        add("config.jade.plugin_ae2.debug", "Información de depuración de AE2");
        add("config.jade.plugin_ae2.grid_node_state", "Estado de red de AE2");
        add("config.jade.plugin_ae2.part_icon", "Icono de parte de AE2");
        add("config.jade.plugin_ae2.part_mod_name", "Nombre del mod de AE2");
        add("config.jade.plugin_ae2.part_name", "Nombre de parte de AE2");
        add("config.jade.plugin_ae2.part_tooltip", "Información sobre parte de AE2");
        add("config.jade.plugin_ae2.pattern_provider", "Proveedor de patrones de AE2");
        add("config.jade.plugin_ae2.power_storage", "Estado de energía de AE2");
        add("config.jade.plugin_ae2.spawner", "Generador de criaturas ME de AE2");
        add("config.jade.plugin_ae2.spawner_controller", "Controlador de generadores de AE2");
        add("config.jade.plugin_ae2.occultism_soul_altar", "Altar de almas de AE2");
        add("config.jade.plugin_ae2.occultism_ritual_chamber", "Cámara de rituales de AE2");
        add("config.jade.plugin_ae2.occultism_summoner", "Invocador de AE2");
        add("config.jade.plugin_ae2.occultism_spirit_machine", "Máquinas de espíritus de AE2");
        add("config.jade.plugin_ae2.occultism_lamp_warden", "Guardián de lámparas de AE2");
        add("config.jade.plugin_ae2.occultism_conclave_throne", "Trono del cónclave de AE2");
        add("config.jade.plugin_ae2.occultism_ethereal_cable", "Cable ME etéreo de AE2");
        add("config.jade.plugin_ae2.oritech_addon_node", "Red de complemento de Oritech de AE2");
        add("config.jade.plugin_ae2.oritech_addon_provider", "Patrones de complemento de Oritech de AE2");
        add("config.jade.plugin_ae2.oritech_addon_status", "Estado de complemento de Oritech de AE2");
        add("config.jade.plugin_ae2.oritech_core_node", "Red de núcleo de Oritech de AE2");
        add("config.jade.plugin_ae2.oritech_core_provider", "Patrones de núcleo de Oritech de AE2");
        add("config.jade.plugin_ae2.oritech_core_status", "Estado de núcleo de Oritech de AE2");

        // The One Probe (block information)
        add("theoneprobe.ae2.device_online", "Dispositivo en línea");
        add("theoneprobe.ae2.device_offline", "Dispositivo sin conexión");
        add("theoneprobe.ae2.device_missing_channel", "Dispositivo sin canal");
        add("theoneprobe.ae2.channels", "%1$d Canales");
        add("theoneprobe.ae2.channels_of", "%1$d de %2$d Canales");
        add("theoneprobe.ae2.nested_p2p_tunnel", "Error: Túnel punto a punto anidado");

        add("theoneprobe.ae2.p2p_unlinked", "No vinculado");
        add("theoneprobe.ae2.p2p_input_one_output", "Vinculado (lado de entrada)");
        add("theoneprobe.ae2.p2p_input_many_outputs", "Vinculado (lado de entrada) - %d Salidas");
        add("theoneprobe.ae2.p2p_output", "Vinculado (lado de salida)");
        add("theoneprobe.ae2.p2p_frequency", "Frecuencia: %1$s");

        add("theoneprobe.ae2.stored_energy", "%1$d / %2$d");
        add("theoneprobe.ae2.contains", "Contiene");
        add("theoneprobe.ae2.crafting", "Fabricando: %1$s");
        add("theoneprobe.ae2.showing", "Mostrando");
        add("theoneprobe.ae2.locked", "Bloqueado");
        add("theoneprobe.ae2.unlocked", "Desbloqueado");

        // JEI, REI and EMI (recipe viewers)
        add("ae2.emi_integration.category_charger", "Cargador");
        add("ae2.emi_integration.category_condenser", "Condensador");
        add("ae2.emi_integration.category_crystal_growth", "Crecimiento de cristales");
        add("ae2.emi_integration.category_entropy_manipulator", "Manipulador de entropía");
        add("ae2.emi_integration.category_inscriber", "Prensador");

        add("ae2.rei_jei_integration.transform_category", "Transformación en el mundo");
        add("ae2.rei_jei_integration.submerge_in", "Sumergir en");
        add("ae2.rei_jei_integration.explosion", "Explosión");
        add("ae2.rei_jei_integration.consumed", "Consumido");
        add("ae2.rei_jei_integration.flowing_fluid_name", "%s (fluyendo)");
        add("ae2.rei_jei_integration.right_click", "Clic derecho");
        add("ae2.rei_jei_integration.shift_right_click", "Shift + clic derecho");

        add("ae2.rei_jei_integration.charger_required_power", "%d vueltas o %d AE");
        add("ae2.rei_jei_integration.crank_description",
                "Conecta la manivela a un cargador para alimentarlo manualmente.");
        add("ae2.rei_jei_integration.entropy_manipulator_heat", "Calentar (%d AE)");
        add("ae2.rei_jei_integration.entropy_manipulator_cool", "Enfriar (%d AE)");

        add("ae2.rei_jei_integration.p2p_tunnel_attunement", "Sintonización del túnel punto a punto");
        add("ae2.rei_jei_integration.p2p_api_attunement", "Sintoniza con cualquiera:");
        add("ae2.rei_jei_integration.p2p_tag_attunement", "Sintoniza con cualquier objeto mostrado");

        add("ae2.rei_jei_integration.certus_quartz_growth", "Crecimiento de cuarzo certus");
        add("ae2.rei_jei_integration.quartz_buds_grow_on_budding_quartz",
                "Los brotes de cuarzo crecen en el brotador de cuarzo.");
        add("ae2.rei_jei_integration.buds_drop_dust_when_not_fully_grown",
                "Un brote de cuarzo suelta polvo cuando no está completamente crecido.");
        add("ae2.rei_jei_integration.fully_grown_buds_drop_crystals",
                "Un brote de cuarzo completamente crecido suelta cristales.");
        add("ae2.rei_jei_integration.fortune_applies", "Se puede aplicar el encantamiento de fortuna");
        add("ae2.rei_jei_integration.imperfect_budding_quartz_decays",
                "El brotador de cuarzo imperfecto tiene una probabilidad de descomponerse cuando crecen los brotes.");
        add("ae2.rei_jei_integration.decay_chance", "%d%% de probabilidad");
        add("ae2.rei_jei_integration.budding_quartz_decays_when_broken",
                "El brotador de cuarzo se descompone cuando se rompe.");
        add("ae2.rei_jei_integration.silk_touch_prevents_decay_for_imperfect",
                "El toque de seda evita la descomposición del brotador de cuarzo imperfecto.");
        add("ae2.rei_jei_integration.spatial_io_never_causes_any_decay", "La E/S espacial nunca causa descomposición.");
        add("ae2.rei_jei_integration.budding_quartz_creation_and_worldgen",
                "El brotador de cuarzo se puede encontrar en meteoritos, o regenerarse usando cuarzo cargado en agua.");
        add("ae2.rei_jei_integration.flawless_budding_quartz_description",
                "El brotador de cuarzo impecable nunca se descompone al crecer los brotes. Se puede encontrar en meteoritos o fabricarse.");
        add("ae2.rei_jei_integration.crystal_growth_accelerators_effect",
                "Los aceleradores de crecimiento de cristales alimentados aceleran el crecimiento del brotador de cuarzo adyacente.");

        add("ae2.rei_jei_integration.encode_pattern", "Codificar patrón");
        add("ae2.rei_jei_integration.move_items", "Mover objetos");
        add("ae2.rei_jei_integration.has_encoded_ingredients", "Los elementos resaltados ya son fabricables");
        add("ae2.rei_jei_integration.missing_items", "Se omitirán los objetos faltantes");
        add("ae2.rei_jei_integration.will_craft", "Fabricará objetos no disponibles");
        add("ae2.rei_jei_integration.ctrl_click_to_craft", "CTRL + clic para fabricar objetos no disponibles");
        add("ae2.rei_jei_integration.requires_processing_mode", "Requiere modo de procesamiento");
        add("ae2.rei_jei_integration.recipe_too_large", "Receta más grande que 3x3");
        add("ae2.rei_jei_integration.incompatible_recipe", "Receta incompatible");
        add("ae2.rei_jei_integration.missing_id", "No se puede identificar la receta");
        add("ae2.rei_jei_integration.no_items", "No se encontraron objetos compatibles");
        add("ae2.rei_jei_integration.no_output", "La receta no tiene salida");

        // Advancements
        add("achievement.ae2.Root", "Applied Energistics");
        add("achievement.ae2.Root.desc",
                "Cuando un cofre simplemente no es suficiente. Consigue cobre para comenzar tu aventura en AE2.");
        add("achievement.ae2.Compass", "Cazador de meteoritos");
        add("achievement.ae2.Compass.desc", "Crea una brújula de meteoritos");
        add("achievement.ae2.Presses", "Tecnología desconocida");
        add("achievement.ae2.Presses.desc", "Encuentra todas las prensas de procesador");
        add("achievement.ae2.Charger", "¡Es hora de cargar!");
        add("achievement.ae2.Charger.desc", "Crea un cargador");
        add("achievement.ae2.ChargedQuartz", "Electrizante");
        add("achievement.ae2.ChargedQuartz.desc", "Carga un cuarzo con un cargador");
        add("achievement.ae2.Fluix", "Antinatural");
        add("achievement.ae2.Fluix.desc", "Crea cristales de fluix");
        add("achievement.ae2.CrystalGrowthAccelerator", "Acelerador es un eufemismo");
        add("achievement.ae2.CrystalGrowthAccelerator.desc", "Crea un acelerador de crecimiento de cristales");

        add("achievement.ae2.GlassCable", "Conexión de energía de fluix");
        add("achievement.ae2.GlassCable.desc", "Crea un cable ME de cristal");
        add("achievement.ae2.Facade", "Estética de red");
        add("achievement.ae2.Facade.desc", "Crea una fachada de cable");
        add("achievement.ae2.Controller", "Central de redes");
        add("achievement.ae2.Controller.desc", "Crea un controlador");
        add("achievement.ae2.Networking1", "Aprendiz de red");
        add("achievement.ae2.Networking1.desc", "Alcanza 8 canales usando dispositivos en una red.");
        add("achievement.ae2.Networking2", "Ingeniero de red");
        add("achievement.ae2.Networking2.desc", "Alcanza 128 canales usando dispositivos en una red.");
        add("achievement.ae2.Networking3", "Administrador de red");
        add("achievement.ae2.Networking3.desc", "Alcanza 2048 canales usando dispositivos en una red.");
        add("achievement.ae2.NetworkTool", "Diagnóstico de red");
        add("achievement.ae2.NetworkTool.desc", "Crea una herramienta de red");
        add("achievement.ae2.P2P", "Redes punto a punto");
        add("achievement.ae2.P2P.desc", "Crea un túnel punto a punto");
        add("achievement.ae2.QNB", "Túnel cuántico");
        add("achievement.ae2.QNB.desc", "Crea un enlace cuántico");
        add("achievement.ae2.Recursive", "Redes recursivas");
        add("achievement.ae2.Recursive.desc", "Coloca un bus de almacenamiento en una interfaz.");

        add("achievement.ae2.StorageCell", "Mejor que los cofres");
        add("achievement.ae2.StorageCell.desc", "Crea una celda de almacenamiento");
        add("achievement.ae2.PortableCell", "Nómada de almacenamiento");
        add("achievement.ae2.PortableCell.desc", "Crea una celda portátil");
        add("achievement.ae2.StorageBus", "Potencial ilimitado");
        add("achievement.ae2.StorageBus.desc", "Crea un bus de almacenamiento");
        add("achievement.ae2.IOPort", "Intercambio de celdas de almacenamiento");
        add("achievement.ae2.IOPort.desc", "Crea un puerto de E/S");
        add("achievement.ae2.SpatialIO", "Coordinación espacial");
        add("achievement.ae2.SpatialIO.desc", "Crea un puerto de E/S espacial");
        add("achievement.ae2.SpatialIOExplorer", "Para ir audazmente");
        add("achievement.ae2.SpatialIOExplorer.desc", "Haz que te almacenen en una celda de almacenamiento espacial");

        add("achievement.ae2.CraftingTerminal", "Una mesa (mucho) más grande");
        add("achievement.ae2.CraftingTerminal.desc", "Crea una terminal de fabricación");
        add("achievement.ae2.PatternTerminal", "Maestro de la fabricación");
        add("achievement.ae2.PatternTerminal.desc", "Crea una terminal de codificación de patrones");
        add("achievement.ae2.CraftingCPU", "Próxima generación de fabricación");
        add("achievement.ae2.CraftingCPU.desc", "Crea una unidad de fabricación");

        // Key bindings
        add("key.ae2.category", "Applied Energistics 2");
        add("key.ae2.guide", "Abrir guía para objetos");
        add("key.ae2.wireless_terminal", "Abrir terminal inalámbrica");
        add("key.ae2.portable_item_cell", "Abrir celda de objetos portátil");
        add("key.ae2.portable_fluid_cell", "Abrir celda de fluidos portátil");
        add("key.ae2.part_placement_opposite", "Colocar partes en el lado opuesto");
        add("key.ae2.mouse_wheel_item_modifier", "Modificador para objetos de rueda de ratón");
        add("key.toggle_focus.desc", "Alternar el enfoque del cuadro de búsqueda");

        add("key.ae2.wireless_pattern_encoding_terminal", "Abrir terminal inalámbrica de codificación de patrones");
        add("key.ae2.wireless_pattern_access_terminal", "Abrir terminal inalámbrica de acceso a patrones");
        add("key.ae2.wireless_filter_terminal", "Abrir terminal inalámbrica de filtros");
        add("key.ae2.wireless_drive_terminal", "Abrir terminal inalámbrica de discos");
        add("key.ae2.wireless_restock", "Activar o desactivar la reposición");
        add("key.ae2.wireless_magnet", "Cambiar el modo de la tarjeta magnética");
        add("key.ae2.wireless_stow", "Guardar lo que tienes en la mano en la red ME");
        add("key.ae2.pin_entry", "Fijar entrada de la terminal");
        add("key.ae2.search_viewer_ingredient", "Buscar en la terminal el ingrediente señalado");
        add("key.ae2.favorite_entry", "Marcar favorito (mantener y hacer clic)");

        // Entities, dimension, deaths and statistics
        add("entity.ae2.tiny_tnt_primed", "Dinamita diminuta activada");
        add("entity.minecraft.villager.ae2.fluix_researcher", "Investigador de fluix");

        add("biome.ae2.spatial_storage", "Almacenamiento espacial");
        add("dimension.ae2.spatial_storage", "Almacenamiento espacial");

        add("death.attack.matter_cannon", "%1$s fue disparado por %2$s");
        add("death.attack.matter_cannon.item", "%1$s fue disparado por %2$s usando %3$s");

        add("stat.ae2.items_inserted", "Objetos añadidos al almacenamiento ME");
        add("stat.ae2.items_extracted", "Objetos extraídos del almacenamiento ME");

        // Tags
        add("tag.item.ae2.all_certus_quartz", "Todo el cuarzo certus");
        add("tag.item.ae2.all_fluix", "Todo el fluix");
        add("tag.item.ae2.all_nether_quartz", "Todo el cuarzo del Nether");
        add("tag.item.ae2.all_quartz", "Todo el cuarzo");
        add("tag.item.ae2.all_quartz_dust", "Todos los polvos de cuarzo");
        add("tag.item.ae2.blood_cell_materials", "Materiales de las celdas de sangre");
        add("tag.item.ae2.metal_ingots", "Lingotes de metal");
        add("tag.item.ae2.inscriber_presses", "Prensas de inscripción");

        add("tag.item.ae2.glass_cable", "Cables de cristal");
        add("tag.item.ae2.covered_cable", "Cables cubiertos");
        add("tag.item.ae2.smart_cable", "Cables inteligentes");
        add("tag.item.ae2.covered_dense_cable", "Cables densos cubiertos");
        add("tag.item.ae2.smart_dense_cable", "Cables densos inteligentes");
        add("tag.item.ae2.super_dense_cable", "Cables superdensos");
        add("tag.item.ae2.hyper_dense_cable", "Cables hiperdensos");
        add("tag.item.ae2.ultra_dense_cable", "Cables ultradensos");
        add("tag.item.ae2.super_smart_cable", "Cables superinteligentes");
        add("tag.item.ae2.hyper_smart_cable", "Cables hiperinteligentes");
        add("tag.item.ae2.ultra_smart_cable", "Cables ultrainteligentes");
        add("tag.item.ae2.illuminated_panel", "Paneles iluminados");
        add("tag.item.ae2.interface", "Interfaces ME");
        add("tag.item.ae2.pattern_provider", "Proveedores de patrones");

        add("tag.item.ae2.paint_balls", "Bolas de pintura");
        add("tag.item.ae2.lumen_paint_balls", "Bolas de pintura luminosas");
        add("tag.item.ae2.can_remove_color", "Puede quitar el color");
        add("tag.item.ae2.no_restock", "No se repone");
        add("tag.item.ae2.knife", "Cuchillos de corte");
        add("tag.item.ae2.quartz_axe", "Hachas de cuarzo");
        add("tag.item.ae2.quartz_hoe", "Azadas de cuarzo");
        add("tag.item.ae2.quartz_pickaxe", "Picos de cuarzo");
        add("tag.item.ae2.quartz_shovel", "Palas de cuarzo");
        add("tag.item.ae2.quartz_sword", "Espadas de cuarzo");
        add("tag.item.ae2.quartz_wrench", "Llaves de cuarzo");

        add("tag.item.ae2.p2p_attunements.me_p2p_tunnel", "Sintoniza P2P ME");
        add("tag.item.ae2.p2p_attunements.item_p2p_tunnel", "Sintoniza P2P de objetos");
        add("tag.item.ae2.p2p_attunements.fluid_p2p_tunnel", "Sintoniza P2P de fluidos");
        add("tag.item.ae2.p2p_attunements.fe_p2p_tunnel", "Sintoniza P2P de FE");
        add("tag.item.ae2.p2p_attunements.mana_p2p_tunnel", "Sintoniza P2P de maná");
        add("tag.item.ae2.p2p_attunements.source_p2p_tunnel", "Sintoniza P2P de Source");
        add("tag.item.ae2.p2p_attunements.spell_p2p_tunnel", "Sintoniza P2P de hechizos");
        add("tag.item.ae2.p2p_attunements.redstone_p2p_tunnel", "Sintoniza P2P de redstone");
        add("tag.item.ae2.p2p_attunements.light_p2p_tunnel", "Sintoniza P2P de luz");

        add("tag.item.ae2.blacklisted.annihilation_plane", "Ignorado por los planos de aniquilación");
        add("tag.block.ae2.blacklisted.annihilation_plane", "Ignorado por los planos de aniquilación");
        add("tag.fluid.ae2.blacklisted.annihilation_plane", "Ignorado por los planos de aniquilación");
        add("tag.block.ae2.blacklisted.spatial", "Ignorado por el almacenamiento espacial");
        add("tag.block.ae2.growth_acceleratable", "Se puede acelerar su crecimiento");
        add("tag.block.ae2.whitelisted.facades", "Válido como fachada");

        add("tag.item.c.dusts.certus_quartz", "Polvos de cuarzo certus");
        add("tag.item.c.dusts.ender_pearl", "Polvos de ender");
        add("tag.item.c.dusts.fluix", "Polvos de fluix");
        add("tag.item.c.dusts.sky_stone", "Polvos de piedra del cielo");
        add("tag.item.c.gems.certus_quartz", "Gemas de cuarzo certus");
        add("tag.item.c.gems.fluix", "Cristales de fluix");
        add("tag.item.c.ores.certus_quartz", "Menas de cuarzo certus");
        add("tag.block.c.ores.certus_quartz", "Menas de cuarzo certus");
        add("tag.item.c.storage_blocks.certus_quartz", "Bloques de cuarzo certus");
        add("tag.block.c.storage_blocks.certus_quartz", "Bloques de cuarzo certus");
        add("tag.item.c.silicon", "Silicio");
    }

    /**
     * The same text for each size, which goes where the {@code %s} is.
     */
    private void addTiers(String key, String text, List<String> tiers) {
        for (var tier : tiers) {
            // 16k, but 16M
            var size = tier.endsWith("k") ? tier : tier.toUpperCase(Locale.ROOT);
            add(key.formatted(tier), text.formatted(size));
        }
    }

    private void changeForMexico() {
        // Cables
        replace("item.ae2.fluix_glass_cable", "Cable ME de vidrio de fluix");
        replace("item.ae2.black_glass_cable", "Cable ME de vidrio negro");
        replace("item.ae2.blue_glass_cable", "Cable ME de vidrio azul");
        replace("item.ae2.brown_glass_cable", "Cable ME de vidrio café");
        replace("item.ae2.cyan_glass_cable", "Cable ME de vidrio cian");
        replace("item.ae2.gray_glass_cable", "Cable ME de vidrio gris");
        replace("item.ae2.green_glass_cable", "Cable ME de vidrio verde");
        replace("item.ae2.light_blue_glass_cable", "Cable ME de vidrio azul claro");
        replace("item.ae2.light_gray_glass_cable", "Cable ME de vidrio gris claro");
        replace("item.ae2.lime_glass_cable", "Cable ME de vidrio verde lima");
        replace("item.ae2.magenta_glass_cable", "Cable ME de vidrio magenta");
        replace("item.ae2.orange_glass_cable", "Cable ME de vidrio naranja");
        replace("item.ae2.pink_glass_cable", "Cable ME de vidrio rosa");
        replace("item.ae2.purple_glass_cable", "Cable ME de vidrio morado");
        replace("item.ae2.red_glass_cable", "Cable ME de vidrio rojo");
        replace("item.ae2.white_glass_cable", "Cable ME de vidrio blanco");
        replace("item.ae2.yellow_glass_cable", "Cable ME de vidrio amarillo");

        replace("item.ae2.brown_covered_cable", "Cable ME cubierto café");

        replace("item.ae2.brown_smart_cable", "Cable ME inteligente café");

        replace("item.ae2.brown_covered_dense_cable", "Cable ME denso cubierto café");

        replace("item.ae2.brown_smart_dense_cable", "Cable ME denso inteligente café");
        replace("item.ae2.brown_super_dense_cable", "Cable ME superdenso café");
        replace("item.ae2.brown_hyper_dense_cable", "Cable ME hiperdenso café");
        replace("item.ae2.brown_ultra_dense_cable", "Cable ME ultradenso café");
        replace("item.ae2.brown_super_smart_cable", "Cable ME superinteligente café");
        replace("item.ae2.brown_hyper_smart_cable", "Cable ME hiperinteligente café");
        replace("item.ae2.brown_ultra_smart_cable", "Cable ME ultrainteligente café");

        // Paint balls
        replace("item.ae2.brown_paint_ball", "Bola de pintura café");

        replace("item.ae2.brown_lumen_paint_ball", "Bola de pintura luminosa café");

        // Building blocks
        replace("block.ae2.quartz_glass", "Vidrio de cuarzo");
        replace("block.ae2.quartz_vibrant_glass", "Vidrio de cuarzo vibrante");

        replace("block.ae2.fluix_wall", "Pared de fluix");

        replace("block.ae2.quartz_wall", "Pared de cuarzo certus");

        replace("block.ae2.cut_quartz_wall", "Pared de cuarzo certus cortado");

        replace("block.ae2.smooth_quartz_wall", "Pared de cuarzo certus liso");

        replace("block.ae2.quartz_brick_wall", "Pared de ladrillos de cuarzo certus");

        replace("block.ae2.chiseled_quartz_wall", "Pared de cuarzo certus grabado");

        replace("block.ae2.quartz_pillar_wall", "Pared de pilar de cuarzo certus");

        replace("block.ae2.sky_stone_wall", "Pared de piedra del cielo");

        replace("block.ae2.smooth_sky_stone_wall", "Pared de piedra del cielo lisa");

        replace("block.ae2.sky_stone_brick_wall", "Pared de ladrillos de piedra del cielo");

        replace("block.ae2.sky_stone_small_brick_wall", "Pared de ladrillos pequeños de piedra del cielo");

        // GUI: buttons and words used in several screens
        replace("gui.ae2.Brown", "Café");

        // Item tooltips and recipe hints
        replace("gui.ae2.TankBucketCapacity", "Puede almacenar hasta %d cubetas");

        replace("gui.ae2.P2PAttunementFluid", "Almacenamiento de fluidos portátil (por ejemplo, tanques, cubetas)");

        // Other words Minecraft uses in Mexico
        replace("block.ae2.chiseled_quartz_block", "Bloque de cuarzo certus grabado");
        replace("block.ae2.chiseled_quartz_slab", "Losa de cuarzo certus grabado");
        replace("block.ae2.chiseled_quartz_stairs", "Escaleras de cuarzo certus grabado");
        replace("gui.tooltips.ae2.MouseButton", "Botón %d del mouse");
        replace("key.ae2.mouse_wheel_item_modifier", "Modificador para objetos de rueda de mouse");
        replace("achievement.ae2.GlassCable.desc", "Crea un cable ME de vidrio");
        replace("death.attack.matter_cannon", "%1$s fue disparado/a por %2$s");
        replace("death.attack.matter_cannon.item", "%1$s fue disparado/a por %2$s con su %3$s");
        replace("block.ae2.quartz_cluster", "Racimo de cuarzo certus");
        replace("block.ae2.tiny_tnt", "TNT diminuta");
        replace("entity.ae2.tiny_tnt_primed", "TNT diminuta activada");
        replace("gui.ae2.InvalidNumber", "Por favor, ingresa un número o una expresión matemática, por ejemplo: 3*4");
        replace("gui.ae2.NumberGreaterThanMaxValue", "Por favor, ingresa un número menor o igual a %s");
        replace("gui.ae2.NumberLessThanMinValue", "Por favor, ingresa un número mayor o igual a %s");
        replace("gui.tooltips.ae2.EncodeDescription",
                "Escribir el patrón ingresado en el patrón codificado actual, o en un patrón en blanco disponible.");
        replace("gui.ae2.PressShiftForFullList", "Presiona [Shift] para ver la lista completa");
        replace("gui.tooltips.ae2.TrashController", "Eliminación al presionar Shift / Espacio.");
        replace("gui.ae2.TerminalPinnedEntry", "Fijado: presiona %s o Alt + clic para quitarlo");
        replace("tag.item.ae2.glass_cable", "Cables de vidrio");
        replace("gui.ae2.machines.BrewingWaterHint", "Los frascos de vidrio se llenan gratis");
    }
}
