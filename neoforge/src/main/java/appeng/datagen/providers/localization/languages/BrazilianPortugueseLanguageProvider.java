package appeng.datagen.providers.localization.languages;

import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.datagen.providers.localization.AE2LanguageOrder;
import appeng.datagen.providers.localization.OrderedLanguageProvider;

public class BrazilianPortugueseLanguageProvider extends OrderedLanguageProvider {
    public BrazilianPortugueseLanguageProvider(PackOutput output) {
        super(output, AppEng.MOD_ID, "pt_br", AE2LanguageOrder.ORDER);
    }

    @Override
    protected void addTranslations() {
        // Creative tabs
        add("gui.ae2.CreativeTab", "Applied Energistics 2");
        add("gui.ae2.CreativeTabFacades", "Applied Energistics 2 - Fachadas");

        // Materials
        add("item.ae2.certus_quartz_crystal", "Cristal de Quartzo Certus");
        add("item.ae2.charged_certus_quartz_crystal", "Cristal Carregado de Quartzo Certus");
        add("item.ae2.certus_quartz_dust", "Pó de Quartzo Certus");

        add("item.ae2.fluix_crystal", "Cristal de Fluix");
        add("item.ae2.fluix_dust", "Pó de Fluix");
        add("item.ae2.fluix_pearl", "Pérola de Fluix");

        add("item.ae2.silicon", "Silício");
        add("item.ae2.sky_dust", "Pó de Pedra do Céu");
        add("item.ae2.ender_dust", "Pó do Fim");

        add("item.ae2.matter_ball", "Bola de Matéria");
        add("item.ae2.singularity", "Singularidade");
        add("item.ae2.quantum_entangled_singularity", "Singularidade Quanticamente Entrelaçada");

        add("item.ae2.formation_core", "Núcleo de Formação");
        add("item.ae2.annihilation_core", "Núcleo de Aniquilação");
        add("item.ae2.wireless_receiver", "Receptor Sem Fio");
        add("item.ae2.wireless_booster", "Amplificador de Alcance Sem Fio");

        // Inscriber presses, printed circuits and processors
        add("item.ae2.silicon_press", "Prensa Inscitora de Silício");
        add("item.ae2.logic_processor_press", "Prensa Inscritora Lógica");
        add("item.ae2.calculation_processor_press", "Prensa Inscritora de Cálculo");
        add("item.ae2.engineering_processor_press", "Prensa Inscritora de Engenharia");
        add("item.ae2.name_press", "Prensa Inscritora de Nome");

        add("item.ae2.printed_silicon", "Circuito Impresso de Silício");
        add("item.ae2.printed_logic_processor", "Circuito Impresso Lógico");
        add("item.ae2.printed_calculation_processor", "Circuito Impresso de Cálculo");
        add("item.ae2.printed_engineering_processor", "Circuito Impresso de Engenharia");

        add("item.ae2.logic_processor", "Processador Lógico");
        add("item.ae2.calculation_processor", "Processador de Cálculo");
        add("item.ae2.engineering_processor", "Processador de Engenharia");

        // Cables
        add("item.ae2.quartz_fiber", "Fibra de Quartzo");
        add("item.ae2.cable_anchor", "Âncora para Cabos ME");
        add("item.ae2.facade", "Fachada de Cabos");
        add("block.ae2.cable_bus", "Pontos e/ou Cabos ME");

        add("item.ae2.fluix_glass_cable", "Cabo ME Fluix");
        add("item.ae2.black_glass_cable", "Cabo ME Preto");
        add("item.ae2.blue_glass_cable", "Cabo ME Azul");
        add("item.ae2.brown_glass_cable", "Cabo ME Marrom");
        add("item.ae2.cyan_glass_cable", "Cabo ME Ciano");
        add("item.ae2.gray_glass_cable", "Cabo ME Cinza");
        add("item.ae2.green_glass_cable", "Cabo ME Verde");
        add("item.ae2.light_blue_glass_cable", "Cabo ME Azul Claro");
        add("item.ae2.light_gray_glass_cable", "Cabo ME Cinza Claro");
        add("item.ae2.lime_glass_cable", "Cabo ME Verde Limão");
        add("item.ae2.magenta_glass_cable", "Cabo ME Magenta");
        add("item.ae2.orange_glass_cable", "Cabo ME Laranja");
        add("item.ae2.pink_glass_cable", "Cabo ME Rosa");
        add("item.ae2.purple_glass_cable", "Cabo ME Roxo");
        add("item.ae2.red_glass_cable", "Cabo ME Vermelho");
        add("item.ae2.white_glass_cable", "Cabo ME Branco");
        add("item.ae2.yellow_glass_cable", "Cabo ME Amarelo");

        add("item.ae2.fluix_covered_cable", "Cabo ME Coberto Fluix");
        add("item.ae2.black_covered_cable", "Cabo ME Coberto Preto");
        add("item.ae2.blue_covered_cable", "Cabo ME Coberto Azul");
        add("item.ae2.brown_covered_cable", "Cabo ME Coberto Marrom");
        add("item.ae2.cyan_covered_cable", "Cabo ME Coberto Ciano");
        add("item.ae2.gray_covered_cable", "Cabo ME Coberto Cinza");
        add("item.ae2.green_covered_cable", "Cabo ME Coberto Verde");
        add("item.ae2.light_blue_covered_cable", "Cabo Coberto Azul Claro");
        add("item.ae2.light_gray_covered_cable", "Cabo ME Coberto Cinza Claro");
        add("item.ae2.lime_covered_cable", "Cabo ME Coberto Verde Limão");
        add("item.ae2.magenta_covered_cable", "Cabo ME Coberto Magenta");
        add("item.ae2.orange_covered_cable", "Cabo ME Coberto Laranja");
        add("item.ae2.pink_covered_cable", "Cabo ME Coberto Rosa");
        add("item.ae2.purple_covered_cable", "Cabo ME Coberto Roxo");
        add("item.ae2.red_covered_cable", "Cabo ME Coberto Vermelho");
        add("item.ae2.white_covered_cable", "Cabo ME Coberto Branco");
        add("item.ae2.yellow_covered_cable", "Cabo ME Coberto Amarelo");

        add("item.ae2.fluix_smart_cable", "Cabo ME Inteligente Fluix");
        add("item.ae2.black_smart_cable", "Cabo ME Inteligente Preto");
        add("item.ae2.blue_smart_cable", "Cabo ME Inteligente Azul");
        add("item.ae2.brown_smart_cable", "Cabo ME Inteligente Marrom");
        add("item.ae2.cyan_smart_cable", "Cabo ME Inteligente Ciano");
        add("item.ae2.gray_smart_cable", "Cabo ME Inteligente Cinza");
        add("item.ae2.green_smart_cable", "Cabo ME Inteligente Verde");
        add("item.ae2.light_blue_smart_cable", "Cabo ME Inteligente Azul Claro");
        add("item.ae2.light_gray_smart_cable", "Cabo ME Inteligente Cinza Claro");
        add("item.ae2.lime_smart_cable", "Cabo ME Inteligente Verde Limão");
        add("item.ae2.magenta_smart_cable", "Cabo ME Inteligente Magenta");
        add("item.ae2.orange_smart_cable", "Cabo ME Inteligente Laranja");
        add("item.ae2.pink_smart_cable", "Cabo ME Inteligente Rosa");
        add("item.ae2.purple_smart_cable", "Cabo ME Inteligente Roxo");
        add("item.ae2.red_smart_cable", "Cabo ME Inteligente Vermelho");
        add("item.ae2.white_smart_cable", "Cabo ME Inteligente Branco");
        add("item.ae2.yellow_smart_cable", "Cabo ME Inteligente Amarelo");

        add("item.ae2.fluix_covered_dense_cable", "Cabo ME Denso Coberto Fluix");
        add("item.ae2.black_covered_dense_cable", "Cabo ME Denso Coberto Preto");
        add("item.ae2.blue_covered_dense_cable", "Cabo ME Denso Coberto Azul");
        add("item.ae2.brown_covered_dense_cable", "Cabo ME Denso Coberto Marrom");
        add("item.ae2.cyan_covered_dense_cable", "Cabo ME Denso Coberto Ciano");
        add("item.ae2.gray_covered_dense_cable", "Cabo ME Denso Coberto Cinza");
        add("item.ae2.green_covered_dense_cable", "Cabo ME Denso Coberto Verde");
        add("item.ae2.light_blue_covered_dense_cable", "Cabo ME Denso Coberto Azul Claro");
        add("item.ae2.light_gray_covered_dense_cable", "Cabo ME Denso Coberto Cinza Claro");
        add("item.ae2.lime_covered_dense_cable", "Cabo ME Denso Coberto Verde Limão");
        add("item.ae2.magenta_covered_dense_cable", "Cabo ME Denso Coberto Magenta");
        add("item.ae2.orange_covered_dense_cable", "Cabo ME Denso Coberto Laranja");
        add("item.ae2.pink_covered_dense_cable", "Cabo ME Denso Coberto Rosa");
        add("item.ae2.purple_covered_dense_cable", "Cabo ME Denso Coberto Roxo");
        add("item.ae2.red_covered_dense_cable", "Cabo ME Denso Coberto Vermelho");
        add("item.ae2.white_covered_dense_cable", "Cabo ME Denso Coberto Branco");
        add("item.ae2.yellow_covered_dense_cable", "Cabo ME Denso Coberto Amarelo");

        add("item.ae2.fluix_smart_dense_cable", "Cabo ME Denso Inteligente Fluix");
        add("item.ae2.black_smart_dense_cable", "Cabo ME Denso Inteligente Preto");
        add("item.ae2.blue_smart_dense_cable", "Cabo ME Denso Inteligente Azul");
        add("item.ae2.brown_smart_dense_cable", "Cabo ME Denso Inteligente Marrom");
        add("item.ae2.cyan_smart_dense_cable", "Cabo ME Denso Inteligente Ciano");
        add("item.ae2.gray_smart_dense_cable", "Cabo ME Denso Inteligente Cinza");
        add("item.ae2.green_smart_dense_cable", "Cabo ME Denso Inteligente Verde");
        add("item.ae2.light_blue_smart_dense_cable", "Cabo ME Denso Inteligente Azul Claro");
        add("item.ae2.light_gray_smart_dense_cable", "Cabo ME Denso Inteligente Cinza Claro");
        add("item.ae2.lime_smart_dense_cable", "Cabo ME Denso Inteligente Verde Limão");
        add("item.ae2.magenta_smart_dense_cable", "Cabo ME Denso Inteligente Magenta");
        add("item.ae2.orange_smart_dense_cable", "Cabo ME Denso Inteligente Laranja");
        add("item.ae2.pink_smart_dense_cable", "Cabo ME Denso Inteligente Rosa");
        add("item.ae2.purple_smart_dense_cable", "Cabo ME Denso Inteligente Roxo");
        add("item.ae2.red_smart_dense_cable", "Cabo ME Denso Inteligente Vermelho");
        add("item.ae2.white_smart_dense_cable", "Cabo ME Denso Inteligente Branco");
        add("item.ae2.yellow_smart_dense_cable", "Cabo ME Denso Inteligente Amarelo");

        // Cable parts
        add("item.ae2.cable_energy_acceptor", "Aceitador de Energia");
        add("item.ae2.cable_interface", "Interface");
        add("item.ae2.cable_pattern_provider", "Provedor de Padrões");

        add("item.ae2.import_bus", "Ponto de Importação");
        add("item.ae2.export_bus", "Ponto de Exportação");
        add("item.ae2.storage_bus", "Ponto de Armazenamento");
        add("item.ae2.toggle_bus", "Ponto Interruptor");
        add("item.ae2.inverted_toggle_bus", "Ponto Interruptor Invertido");

        add("item.ae2.formation_plane", "Plano de Formação");
        add("item.ae2.annihilation_plane", "Plano de Aniquilação");

        add("item.ae2.level_emitter", "Emissor de Nível");
        add("item.ae2.energy_level_emitter", "Emissor de Nível de Energia");

        add("item.ae2.monitor", "Painel Iluminado Brilhante");
        add("item.ae2.semi_dark_monitor", "Painel Iluminado");
        add("item.ae2.dark_monitor", "Painel Iluminado Escuro");
        add("item.ae2.storage_monitor", "Monitor de Armazenamento");
        add("item.ae2.conversion_monitor", "Monitor de Conversão ME");

        add("item.ae2.terminal", "Terminal");
        add("item.ae2.crafting_terminal", "Terminal de Fabricação");
        add("item.ae2.pattern_encoding_terminal", "Terminal de Codificação de Padrões");
        add("item.ae2.pattern_access_terminal", "Terminal de Acesso aos Padrões");

        add("item.ae2.me_p2p_tunnel", "Túnel P2P para Canais ME");
        add("item.ae2.item_p2p_tunnel", "Túnel P2P para Itens");
        add("item.ae2.fluid_p2p_tunnel", "Túnel P2P para Fluidos");
        add("item.ae2.fe_p2p_tunnel", "Túnel P2P para Energia");
        add("item.ae2.redstone_p2p_tunnel", "Túnel P2P para Redstone");
        add("item.ae2.light_p2p_tunnel", "Túnel P2P para Luz");

        // Network blocks
        add("block.ae2.controller", "Controlador ME");
        add("block.ae2.drive", "Gabinete ME");
        add("block.ae2.chest", "Baú ME");
        add("block.ae2.interface", "Interface");
        add("block.ae2.pattern_provider", "Provedor de Padrões");
        add("block.ae2.io_port", "Porto de Entrada/Saída para Itens e Fluidos");
        add("block.ae2.wireless_access_point", "Ponto de Acesso Sem Fio");
        add("block.ae2.wireless_transceiver", "Transceptor Sem Fio ME");

        add("block.ae2.quantum_ring", "Anel Quântico ME");
        add("block.ae2.quantum_link", "Câmara de Ligação Quântica ME");

        add("block.ae2.spatial_pylon", "Pilão Espacial");
        add("block.ae2.spatial_io_port", "Porto de Entrada/Saída Espacial");
        add("block.ae2.spatial_anchor", "Âncora Espacial");

        add("block.ae2.energy_acceptor", "Aceitador de Energia");
        add("block.ae2.energy_cell", "Célula de Energia");
        add("block.ae2.dense_energy_cell", "Célula Densa de Energia");
        add("block.ae2.creative_energy_cell", "Célula Criativa de Energia");
        add("block.ae2.vibration_chamber", "Câmara de Vibração");
        add("block.ae2.crystal_resonance_generator", "Gerador de Ressonância Cristalina");

        // Crafting CPU blocks
        add("block.ae2.crafting_unit", "Unidade de fabricação");
        add("block.ae2.crafting_accelerator", "Unidade de Co Processamento de Fabricação");
        add("block.ae2.crafting_monitor", "Monitor de Fabricação");
        add("block.ae2.matrix_frame", "Armação de Matriz");

        add("block.ae2.1k_crafting_storage", "Unidade de fabricação 1k");
        add("block.ae2.4k_crafting_storage", "Unidade de fabricação 4k");
        add("block.ae2.16k_crafting_storage", "Unidade de fabricação 16k");
        add("block.ae2.64k_crafting_storage", "Unidade de fabricação 64k");
        add("block.ae2.256k_crafting_storage", "Armazenamento de Fabricação de 256k");

        // Machines
        add("block.ae2.inscriber", "Inscritor");
        add("block.ae2.charger", "Carregador");
        add("block.ae2.crank", "Manivela de madeira");
        add("block.ae2.molecular_assembler", "Montador Molecular");
        add("block.ae2.growth_accelerator", "Acelerador de Crescimento");
        add("block.ae2.condenser", "Condensador de Matéria");
        add("block.ae2.cell_workbench", "Bancada de Células");

        // Storage components and cells
        add("item.ae2.cell_component_1k", "Componente de Armazenamento de 1k");
        add("item.ae2.cell_component_4k", "Componente de Armazenamento de 4k");
        add("item.ae2.cell_component_16k", "Componente de Armazenamento de 16k");
        add("item.ae2.cell_component_64k", "Componente de Armazenamento de 64k");
        add("item.ae2.cell_component_256k", "Componente de Armazenamento de 256k");

        add("item.ae2.item_cell_housing", "Cápsula para Células de Armazenamento de Itens");
        add("item.ae2.item_storage_cell_1k", "Célula de Armazenamento de 1k para Itens");
        add("item.ae2.item_storage_cell_4k", "Célula de Armazenamento de 4k para Itens");
        add("item.ae2.item_storage_cell_16k", "Célula de Armazenamento de 16k para Itens");
        add("item.ae2.item_storage_cell_64k", "Célula de 64k de Armazenamento para Itens");
        add("item.ae2.item_storage_cell_256k", "Célula de Armazenamento de 256k para Itens");

        add("item.ae2.fluid_cell_housing", "Cápsula para Células de Armazenamento de Fluidos");
        add("item.ae2.fluid_storage_cell_1k", "Célula de Armazenamento de 1k para Fluidos");
        add("item.ae2.fluid_storage_cell_4k", "Célula de Armazenamento de 4k para Fluidos");
        add("item.ae2.fluid_storage_cell_16k", "Célula de Armazenamento de 16k para Fluidos");
        add("item.ae2.fluid_storage_cell_64k", "Célula de Armazenamento de 64k para Fluidos");
        add("item.ae2.fluid_storage_cell_256k", "Célula de Armazenamento de 256k para Fluidos");

        add("item.ae2.portable_item_cell_1k", "Célula de Armazenamento Portátil de 1k para Itens");
        add("item.ae2.portable_item_cell_4k", "Célula de Armazenamento Portátil de 4k para Itens");
        add("item.ae2.portable_item_cell_16k", "Célula de Armazenamento Portátil de 16k para Itens");
        add("item.ae2.portable_item_cell_64k", "Célula de Armazenamento Portátil de 64k para Itens");
        add("item.ae2.portable_item_cell_256k", "Célula de Armazenamento Portátil de 256k para Itens");

        add("item.ae2.portable_fluid_cell_1k", "Célula de Armazenamento Portátil de 1k para Fluidos");
        add("item.ae2.portable_fluid_cell_4k", "Célula de Armazenamento Portátil de 4k para Fluidos");
        add("item.ae2.portable_fluid_cell_16k", "Célula de Armazenamento Portátil de 16k para Fluidos");
        add("item.ae2.portable_fluid_cell_64k", "Célula de Armazenamento Portátil de 64k para Fluidos");
        add("item.ae2.portable_fluid_cell_256k", "Célula de Armazenamento Portátil de 256k para Fluidos");

        add("item.ae2.spatial_cell_component_2", "Componente Espacial de 2³");
        add("item.ae2.spatial_cell_component_16", "Componente Espacial de 16³");
        add("item.ae2.spatial_cell_component_128", "Componente Espacial de 128³");
        add("item.ae2.spatial_storage_cell_2", "Célula de Armazenamento Espacial 2³");
        add("item.ae2.spatial_storage_cell_16", "Célula de Armazenamento Espacial 16³");
        add("item.ae2.spatial_storage_cell_128", "Célula de Armazenamento Espacial 128³");

        add("item.ae2.creative_storage_cell", "Célula de Armazenamento Criativa");
        add("item.ae2.view_cell", "Célula de Visualização");

        // Upgrade cards
        add("item.ae2.basic_card", "Cartão Básico");
        add("item.ae2.advanced_card", "Cartão Avançado");

        add("item.ae2.redstone_card", "Cartão de Redstone");
        add("item.ae2.capacity_card", "Cartão de Capacidade");
        add("item.ae2.void_card", "Cartão de Destruição de Sobras");
        add("item.ae2.fuzzy_card", "Cartão de Imprecisão");
        add("item.ae2.speed_card", "Cartão de Aceleração");
        add("item.ae2.inverter_card", "Cartão Inversor");
        add("item.ae2.crafting_card", "Cartão de Fabricação");
        add("item.ae2.equal_distribution_card", "Cartão de Distribuição Igualitária");
        add("item.ae2.energy_card", "Cartão de Energia");

        // Patterns
        add("item.ae2.blank_pattern", "Padrão em Branco");
        add("item.ae2.crafting_pattern", "Padrão de Fabricação");
        add("item.ae2.processing_pattern", "Padrão de Processamento");
        add("item.ae2.smithing_table_pattern", "Padrão de Ferraria");
        add("item.ae2.stonecutting_pattern", "Padrão de Alvenaria");

        // Tools
        add("item.ae2.guide", "Manual");
        add("item.ae2.meteorite_compass", "Bússola de Meteoritos");
        add("item.ae2.memory_card", "Cartão de Memória");
        add("item.ae2.network_tool", "Ferramenta de Rede");

        add("item.ae2.wireless_terminal", "Terminal Sem Fio");
        add("item.ae2.wireless_crafting_terminal", "Terminal de Fabricação Sem Fio");

        add("item.ae2.charged_staff", "Cajado Carregado");
        add("item.ae2.entropy_manipulator", "Manipulador de Entropia");
        add("item.ae2.color_applicator", "Aplicador de Cor");
        add("item.ae2.matter_cannon", "Canhão de Matéria");

        add("item.ae2.certus_quartz_wrench", "Chave de Quartzo Certus");
        add("item.ae2.certus_quartz_cutting_knife", "Faca de Quartzo Certus");
        add("item.ae2.certus_quartz_sword", "Espada de Quartzo Certus");
        add("item.ae2.certus_quartz_shovel", "Pá de Quartzo Certus");
        add("item.ae2.certus_quartz_pickaxe", "Picareta de Quartzo Certus");
        add("item.ae2.certus_quartz_axe", "Machado de Quartzo Certus");
        add("item.ae2.certus_quartz_hoe", "Enxada de Quartzo Certus");

        add("item.ae2.nether_quartz_wrench", "Chave de Quartzo do Nether");
        add("item.ae2.nether_quartz_cutting_knife", "Faca de Quartzo do Nether");
        add("item.ae2.nether_quartz_sword", "Espada de Quarzo do Nether");
        add("item.ae2.nether_quartz_shovel", "Pá de Quartzo do Nether");
        add("item.ae2.nether_quartz_pickaxe", "Picareta de Quartzo do Nether");
        add("item.ae2.nether_quartz_axe", "Machado de Quartzo do Nether");
        add("item.ae2.nether_quartz_hoe", "Enxada de Quartzo do Nether");

        add("item.ae2.fluix_upgrade_smithing_template", "Melhoria de Fluix");
        add("item.ae2.fluix_sword", "Espada de Fluix");
        add("item.ae2.fluix_shovel", "Pá de Fluix");
        add("item.ae2.fluix_pickaxe", "Picareta de Fluix");
        add("item.ae2.fluix_axe", "Machado de Fluix");
        add("item.ae2.fluix_hoe", "Enxada de Fluix");

        // Paint balls
        add("item.ae2.black_paint_ball", "Bola de Tinta Preta");
        add("item.ae2.blue_paint_ball", "Bola de Tinta Azul");
        add("item.ae2.brown_paint_ball", "Bola de Tinta Marrom");
        add("item.ae2.cyan_paint_ball", "Bola de Tinta Ciano");
        add("item.ae2.gray_paint_ball", "Bola de Tinta Cinza");
        add("item.ae2.green_paint_ball", "Bola de Tinta Verde");
        add("item.ae2.light_blue_paint_ball", "Bola de Tinta Azul Claro");
        add("item.ae2.light_gray_paint_ball", "Bola de Tinta Cinza Claro");
        add("item.ae2.lime_paint_ball", "Bola de Tinta Verde Limão");
        add("item.ae2.magenta_paint_ball", "Bola de Tinta Magenta");
        add("item.ae2.orange_paint_ball", "Bola de Tinta Laranja");
        add("item.ae2.pink_paint_ball", "Bola de Tinta Rosa");
        add("item.ae2.purple_paint_ball", "Bola de Tinta Roxa");
        add("item.ae2.red_paint_ball", "Bola de Tinta Vermelha");
        add("item.ae2.white_paint_ball", "Bola de Tinta Branca");
        add("item.ae2.yellow_paint_ball", "Bola de Tinta Amarela");

        add("item.ae2.black_lumen_paint_ball", "Bola de Tinta Luminosa Preta");
        add("item.ae2.blue_lumen_paint_ball", "Bola de Tinta Luminosa Azul");
        add("item.ae2.brown_lumen_paint_ball", "Bola de Tinta Luminosa Marrom");
        add("item.ae2.cyan_lumen_paint_ball", "Bola de Tinta Luminosa Ciano");
        add("item.ae2.gray_lumen_paint_ball", "Bola de Tinta Luminosa Cinza");
        add("item.ae2.green_lumen_paint_ball", "Bola de Tinta Luminosa Verde");
        add("item.ae2.light_blue_lumen_paint_ball", "Bola de Tinta Luminosa Azul Claro");
        add("item.ae2.light_gray_lumen_paint_ball", "Bola de Tinta Luminosa Cinza Claro");
        add("item.ae2.lime_lumen_paint_ball", "Bola de Tinta Luminosa Verde Limão");
        add("item.ae2.magenta_lumen_paint_ball", "Bola de Tinta Luminosa Magenta");
        add("item.ae2.orange_lumen_paint_ball", "Bola de Tinta Luminosa Laranja");
        add("item.ae2.pink_lumen_paint_ball", "Bola de Tinta Luminosa Rosa");
        add("item.ae2.purple_lumen_paint_ball", "Bola de Tinta Luminosa Roxa");
        add("item.ae2.red_lumen_paint_ball", "Bola de Tinta Luminosa Vermelha");
        add("item.ae2.white_lumen_paint_ball", "Bola de Tinta Luminosa Branca");
        add("item.ae2.yellow_lumen_paint_ball", "Bola de Tinta Luminosa Amarela");

        // World blocks
        add("block.ae2.flawless_budding_quartz", "Drusa de Quartzo Certus Infalível");
        add("block.ae2.flawed_budding_quartz", "Drusa de Quartzo Certus Imperfeita");
        add("block.ae2.chipped_budding_quartz", "Drusa de Quartzo Certus Barata");
        add("block.ae2.damaged_budding_quartz", "Drusa de Quartzo Certus Danificada");

        add("block.ae2.small_quartz_bud", "Cristal de Quartzo Certus Pequeno");
        add("block.ae2.medium_quartz_bud", "Cristal de Quartzo Certus Médio");
        add("block.ae2.large_quartz_bud", "Cristal de Quartzo Certus Grande");
        add("block.ae2.quartz_cluster", "Agregado de Quartzo Certus");

        add("block.ae2.mysterious_cube", "Cubo Misterioso");
        add("block.ae2.not_so_mysterious_cube", "Cubo Não Tão Misterioso");
        add("block.ae2.sky_stone_chest", "Baú de Pedra do Céu");
        add("block.ae2.smooth_sky_stone_chest", "Baú de Pedra do Céu Lisa");
        add("block.ae2.sky_stone_tank", "Tanque de Pedra do Céu");

        add("block.ae2.quartz_fixture", "Luminária de Quartzo Carregado");
        add("block.ae2.light_detector", "Dispositivo de Detecção de Luz");
        add("block.ae2.tiny_tnt", "TNT Minúscula");
        add("block.ae2.paint", "Tinta");

        // Building blocks
        add("block.ae2.quartz_glass", "Vidro de Quartzo");
        add("block.ae2.quartz_vibrant_glass", "Vidro Vibrante de Quartzo");

        add("block.ae2.fluix_block", "Bloco de Fluix");
        add("block.ae2.fluix_slab", "Laje de Fluix");
        add("block.ae2.fluix_stairs", "Escadas de Fluix");
        add("block.ae2.fluix_wall", "Muro de Fluix");

        add("block.ae2.quartz_block", "Bloco de Quartzo Certus");
        add("block.ae2.quartz_slab", "Laje de Quartzo Certus");
        add("block.ae2.quartz_stairs", "Escadas de Quartzo Certus");
        add("block.ae2.quartz_wall", "Muro de Quartzo Certus");

        add("block.ae2.cut_quartz_block", "Bloco de Quartzo Certus Lapidado");
        add("block.ae2.cut_quartz_slab", "Laje de Quartzo Certus Lapidado");
        add("block.ae2.cut_quartz_stairs", "Escadas de Quartzo Certus Lapidado");
        add("block.ae2.cut_quartz_wall", "Muro de Quartzo Certus Lapidado");

        add("block.ae2.smooth_quartz_block", "Bloco de Quartzo Certus Liso");
        add("block.ae2.smooth_quartz_slab", "Laje de Quartzo Certus Liso");
        add("block.ae2.smooth_quartz_stairs", "Escadas de Quartzo Certus Liso");
        add("block.ae2.smooth_quartz_wall", "Muro de Quartzo Certus Liso");

        add("block.ae2.quartz_bricks", "Bloco de Tijolos de Quartzo Certus");
        add("block.ae2.quartz_brick_slab", "Laje de Tijolos de Quartzo Certus");
        add("block.ae2.quartz_brick_stairs", "Escadas de Tijolos de Quartzo Certus");
        add("block.ae2.quartz_brick_wall", "Muro de Tijolos de Quartzo Certus");

        add("block.ae2.chiseled_quartz_block", "Bloco de Quartzo Certus Talhado");
        add("block.ae2.chiseled_quartz_slab", "Laje de Quartzo Certus Talhado");
        add("block.ae2.chiseled_quartz_stairs", "Escadas de Quartzo Certus Talhado");
        add("block.ae2.chiseled_quartz_wall", "Muro de Quartzo Certus Talhado");

        add("block.ae2.quartz_pillar", "Pilar de Quartzo Certus");
        add("block.ae2.quartz_pillar_slab", "Laje de Pilar de Quartzo Certus");
        add("block.ae2.quartz_pillar_stairs", "Escadas de Pilar de Quartzo Certus");
        add("block.ae2.quartz_pillar_wall", "Muro de Pilar de Quartzo Certus");

        add("block.ae2.sky_stone_block", "Pedra do Céu");
        add("block.ae2.sky_stone_slab", "Laje de Pedra do Céu");
        add("block.ae2.sky_stone_stairs", "Escadas de Pedra do Céu");
        add("block.ae2.sky_stone_wall", "Muro de Pedra do Céu");

        add("block.ae2.smooth_sky_stone_block", "Pedra do Céu Lisa");
        add("block.ae2.smooth_sky_stone_slab", "Laje de Pedra do Céu Lisa");
        add("block.ae2.smooth_sky_stone_stairs", "Escadas de Pedra do Céu Lisa");
        add("block.ae2.smooth_sky_stone_wall", "Muro de Pedra do Céu Lisa");

        add("block.ae2.sky_stone_brick", "Tijolos de Pedra do Céu");
        add("block.ae2.sky_stone_brick_slab", "Laje de Tijolos de Pedra do Céu");
        add("block.ae2.sky_stone_brick_stairs", "Escadas de Tijolos de Pedra do Céu");
        add("block.ae2.sky_stone_brick_wall", "Muro de Tijolos de Pedra do Céu");

        add("block.ae2.sky_stone_small_brick", "Tijolos Pequenos de Pedra do Céu");
        add("block.ae2.sky_stone_small_brick_slab", "Laje de Tijolos Pequenos de Pedra do Céu");
        add("block.ae2.sky_stone_small_brick_stairs", "Escadas de Tijolos Pequenos de Pedra do Céu");
        add("block.ae2.sky_stone_small_brick_wall", "Muro de Tijolos Pequenos de Pedra do Céu");

        // Internal and development items
        add("item.ae2.missing_content", "Conteúdo em falta");
        add("item.ae2.wrapped_generic_stack", "Embrulho Genérico Empilhado");

        add("item.ae2.debug_card", "Cartão Depurador para Desenvolvedores");
        add("item.ae2.debug_replicator_card", "Cartão Replicador para Desenvolvedores");
        add("item.ae2.debug_eraser", "Borracha para Desenvolvedores");
        add("item.ae2.debug_meteorite_placer", "Posicionador de Meteoritos para Desenvolvedores");

        add("block.ae2.debug_cube_gen", "Gerador de Cubo para Desenvolvedores");
        add("block.ae2.debug_energy_gen", "Gerador de Energia para Desenvolvedores");
        add("block.ae2.debug_item_gen", "Gerador de Itens para Desenvolvedores");
        add("block.ae2.debug_phantom_node", "Node Fantasma para Desenvolvedores");

        // GUI: screen titles
        add("gui.ae2.MEChest", "Baú ME");
        add("gui.ae2.Drive", "Gabinete ME");
        add("gui.ae2.Interface", "Interface");
        add("gui.ae2.Interfaces", "Interfaces");
        add("gui.ae2.CraftingInterface", "Provedor de Padrões");
        add("gui.ae2.IOPort", "Porto de E/S para Itens e Fluidos");
        add("gui.ae2.Wireless", "Ponto de Acesso Sem Fio");
        add("gui.ae2.QuantumLinkChamber", "Câmara de Ligação Quântica");

        add("gui.ae2.ImportBus", "Ponto de Importação");
        add("gui.ae2.ExportBus", "Ponto de Exportação");
        add("gui.ae2.IOBuses", "Ponto de Importação/Exportação");
        add("gui.ae2.StorageBus", "Ponto de Armazenamento");
        add("gui.ae2.FormationPlane", "Plano de Formação");
        add("gui.ae2.LevelEmitter", "Emissor de Nível");
        add("gui.ae2.EnergyLevelEmitter", "Emissor de Nível de Energia");

        add("gui.ae2.ImportBusFluids", "Ponto de Importação de Fluidos");
        add("gui.ae2.ExportBusFluids", "Ponto de Exportação de Fluidos");
        add("gui.ae2.StorageBusFluids", "Ponto de Armazenamento de Fluidos");

        add("gui.ae2.Inscriber", "Inscritor");
        add("gui.ae2.MolecularAssembler", "Montador Molecular");
        add("gui.ae2.Condenser", "Condensador de Matéria");
        add("gui.ae2.CondenserSelectOutput", "Escolher produto");
        add("gui.ae2.CondenserRequiredPower", "Matéria necessária: %s");
        add("gui.ae2.CondenserMissingRecipe",
                "A receita %s não existe mais. Nada é aceito até você escolher outro produto.");
        add("gui.ae2.VibrationChamber", "Câmara de Vibração");
        add("gui.ae2.CellWorkbench", "Bancada de Células");
        add("gui.ae2.SkyChest", "Baú de Pedra do Céu");
        add("gui.ae2.SpatialIOPort", "Porto de E/S Espacial");
        add("gui.ae2.SpatialAnchor", "Âncora Espacial");

        add("gui.ae2.Terminal", "Terminal");
        add("gui.ae2.CraftingTerminal", "Terminal de Fabricação");
        add("gui.ae2.PatternEncoding", "Codificação de Padrões");
        add("gui.ae2.PatternAccessTerminal", "Terminal de Acesso aos Padrões");
        add("gui.ae2.PatternAccessTerminalShort", "Term. de Acesso");
        add("gui.ae2.WirelessTerminal", "Term. Sem Fio");
        add("gui.ae2.WirelessTerminals", "Terminais Sem Fio");
        add("gui.ae2.PortableCell", "Célula Portátil");
        add("gui.ae2.PortableCells", "Células Portáteis");
        add("gui.ae2.StorageCells", "Células de Armazenamento");

        add("gui.ae2.NetworkTool", "Ferramenta de Rede");
        add("gui.ae2.UpgradeToolbelt", "Cinto de Melhorias");
        add("gui.ae2.QuartzCuttingKnife", "Faca de Quartzo");
        add("gui.ae2.QuartzTools", "Ferramentas de Quartzo");
        add("gui.ae2.Priority", "Prioridade");
        add("gui.ae2.PriorityInsertionHint", "Inserção: Prioridade maior primeiro");
        add("gui.ae2.PriorityExtractionHint", "Extração: Prioridade menor primeiro");

        // GUI: buttons and words used in several screens
        add("gui.ae2.Next", "Próximo");
        add("gui.ae2.Start", "Começar");
        add("gui.ae2.Cancel", "Cancelar");
        add("gui.ae2.Suspend", "Suspender");
        add("gui.ae2.Resume", "Retomar");
        add("gui.ae2.Set", "Definir");
        add("gui.ae2.Clean", "Limpar");
        add("gui.ae2.Config", "Config.");
        add("gui.ae2.Yes", "Sim");
        add("gui.ae2.No", "Não");
        add("gui.tooltips.ae2.On", "Ligado");
        add("gui.tooltips.ae2.Off", "Desligado");

        add("gui.ae2.And", "e");
        add("gui.ae2.Or", "ou");
        add("gui.ae2.Of", "de");
        add("gui.ae2.With", "com");
        add("gui.ae2.Nothing", "Nada");
        add("gui.ae2.Empty", "Vazio");
        add("gui.ae2.Blank", "Em Branco");
        add("gui.ae2.Deprecated", "Descontinuado");
        add("gui.tooltips.ae2.NoSuchMessage", "Não existe tal mensagem");

        add("gui.ae2.Items", "Itens");
        add("gui.ae2.Fluids", "Fluidos");
        add("gui.ae2.Types", "Tipos");
        add("gui.ae2.Stored", "Armazenado");
        add("gui.ae2.StoredItems", "Itens Armazenados");
        add("gui.ae2.StoredFluids", "Fluidos Armazenados");
        add("gui.ae2.Stores", "Guarda");
        add("gui.tooltips.ae2.Amount", "Quantidade: %d");

        add("gui.ae2.SelectAmount", "Selecione Quantia");
        add("gui.ae2.InvalidNumber", "Por favor, insira um número ou uma expressão matemática, por exemplo: 3*4");
        add("gui.ae2.NumberNonInteger", "Deve ser um número inteiro");
        add("gui.ae2.NumberLessThanMinValue", "Por favor, insira um número maior ou igual a %s");
        add("gui.ae2.NumberGreaterThanMaxValue", "Por favor, insira um número menor ou igual a %s");

        add("gui.tooltips.ae2.LeftClick", "Clique-Esquerdo");
        add("gui.tooltips.ae2.RightClick", "Clique-Direito");
        add("gui.tooltips.ae2.MiddleClick", "Clique-Botão-Meio");
        add("gui.tooltips.ae2.MouseButton", "Mouse %d");
        add("gui.tooltips.ae2.SetAction", "%s: Configurar %s");
        add("gui.tooltips.ae2.StoreAction", "%s: Armazenar %s");
        add("gui.tooltips.ae2.ModifyAmountAction", "%s: Modificar Quantidade");
        add("gui.ae2.PressShiftForFullList", "Pressione [Shift] para ver a lista completa");

        add("gui.tooltips.ae2.OpenGuide", "Abrir o guia");
        add("gui.tooltips.ae2.OpenGuideDetail", "Obter ajuda do guia AE2");
        add("gui.tooltips.ae2.Clear", "Limpar");
        add("gui.tooltips.ae2.ClearSettings", "Limpar Configurações");

        add("gui.tooltips.ae2.DurationFormatDays", "%sd");
        add("gui.tooltips.ae2.DurationFormatHours", "%sh");
        add("gui.tooltips.ae2.DurationFormatMinutes", "%smin");
        add("gui.tooltips.ae2.DurationFormatSeconds", "%ss");
        add("gui.ae2.ETAFormat", "HH:mm:ss");

        add("gui.tooltips.ae2.SideAny", "qualquer lado");
        add("gui.tooltips.ae2.SideTop", "encima");
        add("gui.tooltips.ae2.SideBottom", "embaixo");
        add("gui.tooltips.ae2.SideFront", "frente");
        add("gui.tooltips.ae2.SideBack", "atrás");
        add("gui.tooltips.ae2.SideLeft", "esquerda");
        add("gui.tooltips.ae2.SideRight", "direita");
        add("gui.tooltips.ae2.CanInsertFrom", "Pode inserir de %s");
        add("gui.tooltips.ae2.CanExtractFrom", "Pode extrair de %s");

        add("gui.ae2.units.appliedenergistics", "AE");
        add("gui.ae2.units.fe", "FE");
        add("gui.tooltips.ae2.PowerUnits", "Unidades de Energia");

        add("gui.ae2.Fluix", "Fluix");
        add("gui.ae2.Lumen", "Luminoso");
        add("gui.ae2.Black", "Preto");
        add("gui.ae2.Blue", "Azul");
        add("gui.ae2.Brown", "Marrom");
        add("gui.ae2.Cyan", "Ciano");
        add("gui.ae2.Gray", "Cinza");
        add("gui.ae2.Green", "Verde");
        add("gui.ae2.LightBlue", "Azul Claro");
        add("gui.ae2.LightGray", "Cinza Claro");
        add("gui.ae2.Lime", "Verde Limão");
        add("gui.ae2.Magenta", "Magenta");
        add("gui.ae2.Orange", "Laranja");
        add("gui.ae2.Pink", "Rosa");
        add("gui.ae2.Purple", "Roxo");
        add("gui.ae2.Red", "Vermelho");
        add("gui.ae2.White", "Branco");
        add("gui.ae2.Yellow", "Amarelo");

        // GUI: settings buttons
        add("gui.tooltips.ae2.RedstoneMode", "Modo de Redstone");
        add("gui.tooltips.ae2.AlwaysActive", "Sempre ativo");
        add("gui.tooltips.ae2.ActiveWithoutSignal", "Ativo sem sinal");
        add("gui.tooltips.ae2.ActiveWithSignal", "Ativo com sinal");
        add("gui.tooltips.ae2.ActiveOnPulse", "Ativar uma vez por pulso");

        add("gui.tooltips.ae2.LevelType", "Tipo de Nível");
        add("gui.tooltips.ae2.LevelType_Item", "Item");
        add("gui.tooltips.ae2.LevelType_Energy", "Energia");
        add("gui.tooltips.ae2.EmitLevelsBelow", "Emitir quando níveis estão abaixo do limite.");
        add("gui.tooltips.ae2.EmitLevelAbove", "Emitir quando níveis são iguais ou estão acima do limite.");

        add("gui.tooltips.ae2.EmitterMode", "Modo de Fabricação Emissor");
        add("gui.tooltips.ae2.CraftViaRedstone", "Emite sinal de Redstone para fabricar um item.");
        add("gui.tooltips.ae2.EmitWhenCrafting", "Emite sinal enquanto o item está sendo fabricado.");

        add("gui.tooltips.ae2.Craft", "Comportamento de Fabricação");
        add("gui.tooltips.ae2.CraftOnly", "Não usa itens guardados, usa apenas novos itens fabricados para exportar.");
        add("gui.tooltips.ae2.CraftEither", "Usa itens guardados ou fabrica novos itens para exportar.");

        add("gui.tooltips.ae2.FuzzyMode", "Comparação Imprecisa");
        add("gui.tooltips.ae2.FZIgnoreAll", "Qualquer um");
        add("gui.tooltips.ae2.FZPercent_25", "Separar com 25% de Dano");
        add("gui.tooltips.ae2.FZPercent_50", "Separar com 50% de Dano");
        add("gui.tooltips.ae2.FZPercent_75", "Separar com 75% de Dano");
        add("gui.tooltips.ae2.FZPercent_99", "Separar Itens Danificados");

        add("gui.tooltips.ae2.IOMode", "Modo de Entrada/Saída");
        add("gui.tooltips.ae2.Read", "Extrair Apenas");
        add("gui.tooltips.ae2.Write", "Inserir Apenas");
        add("gui.tooltips.ae2.ReadWrite", "Bi-Direcional");

        add("gui.tooltips.ae2.FilterOnExtract", "Operações Filtradas");
        add("gui.tooltips.ae2.FilterOnExtractEnabled", "Filtrar na inserção e na extração.");
        add("gui.tooltips.ae2.FilterOnExtractDisabled", "Filtrar apenas na inserção.");

        add("gui.tooltips.ae2.ReportInaccessibleItems", "Reportar Itens Inacessíveis");
        add("gui.tooltips.ae2.ReportInaccessibleItemsYes", "Sim, itens não extraíveis continuarão visíveis.");
        add("gui.tooltips.ae2.ReportInaccessibleItemsNo", "Não, apenas itens extraíveis estarão visíveis.");
        add("gui.tooltips.ae2.ReportInaccessibleFluids", "Reportar Fluidos Inacessíveis");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsYes", "Sim, fluidos não extraíveis continuarão visíveis.");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsNo", "Não, apenas fluidos extraíveis estarão visíveis.");

        add("gui.tooltips.ae2.PartitionStorage", "Armazenamento de Partição");
        add("gui.tooltips.ae2.PartitionStorageHint", "Configura a Partição baseado em itens atualmente armazenados.");
        add("gui.ae2.CopyMode", "Modo de Cópia");
        add("gui.ae2.CopyModeDesc",
                "Controla se o conteúdo do painel de configuração é limpo quando você remove a célula.");

        add("gui.tooltips.ae2.BlockPlacement", "Posicionamento de Blocos");
        add("gui.tooltips.ae2.BlockPlacementYes", "Blocos serão posicionados como blocos.");
        add("gui.tooltips.ae2.BlockPlacementNo", "Blocos serão jogados como itens.");

        add("gui.tooltips.ae2.SchedulingMode", "Modo de Comportamento da Fila");
        add("gui.tooltips.ae2.SchedulingModeDefault",
                "Exportar o primeiro item até que a rede esteja vazia, e depois tentar o próximo.");
        add("gui.tooltips.ae2.SchedulingModeRoundRobin", "Exportar itens em revezamento.");
        add("gui.tooltips.ae2.SchedulingModeRandom", "Exportar itens de modo aleatório.");

        add("gui.tooltips.ae2.InterfaceBlockingMode", "Modo de Bloqueio");
        add("gui.tooltips.ae2.Blocking",
                "Não empurra os ingredientes da receita se o inventário já contém algum ingrediente do Padrão de Processamento.");
        add("gui.tooltips.ae2.NonBlocking", "Ignora o conteúdo do inventário alvo.");
        add("gui.tooltips.ae2.InterfaceCraftingMode", "Modo de Fabricação");
        add("gui.tooltips.ae2.InterfaceSetStockAmount", "Definir quantidade para o estoque");

        add("gui.tooltips.ae2.LockCraftingMode", "Travar processamento");
        add("gui.tooltips.ae2.LockCraftingModeNone", "Nunca");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneHigh", "Com sinal de redstone");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneLow", "Sem sinal de redstone");
        add("gui.tooltips.ae2.LockCraftingUntilRedstonePulse", "Até um pulso de redstone ser recebido");
        add("gui.tooltips.ae2.LockCraftingUntilResultReturned", "Até um resultado de processamento ser retornado");
        add("gui.ae2.CraftingLockIsLocked", "O processamento está travado");
        add("gui.ae2.CraftingLockIsUnlocked", "O processamento está destravado");

        add("gui.tooltips.ae2.TransferDirection", "Direção de Transferência");
        add("gui.tooltips.ae2.TransferToStorageCell", "Transferir dados à Celula de Armazenamento");
        add("gui.tooltips.ae2.TransferToNetwork", "Transferir dados à rede");

        add("gui.tooltips.ae2.OperationMode", "Modo de Operação");
        add("gui.tooltips.ae2.MoveWhenEmpty", "Mover pra saída quando vazio.");
        add("gui.tooltips.ae2.MoveWhenWorkIsDone", "Mover pra saída quanto o processo terminar.");
        add("gui.tooltips.ae2.MoveWhenFull", "Mover pra saída quando cheio.");

        add("gui.tooltips.ae2.CondenserOutput", "Condensador - Saída");
        add("gui.tooltips.ae2.Trash", "Destruir Itens");
        add("gui.tooltips.ae2.MatterBalls", "Condensar em Bolas de Matéria\n%s por item");
        add("gui.tooltips.ae2.Singularity", "Condensar em Singularidades\n%s por item");

        add("gui.tooltips.ae2.InscriberSideness", "Modo de Acesso por Automações");
        add("gui.tooltips.ae2.InscriberSidenessSeparate",
                "Automações podem acessar um slot apenas por um lado específico. Itens nos slots de entrada superior e inferior podem ser extraídos.");
        add("gui.tooltips.ae2.InscriberSidenessCombined",
                "Automações podem acessar qualquer slot por qualquer lado. Itens nos slots de entrada não podem ser extraídos.");
        add("gui.tooltips.ae2.AutoExport", "Exportação Automática");
        add("gui.tooltips.ae2.AutoExportOn", "Itens produzidos serão exportados automaticamente por qualquer lado.");
        add("gui.tooltips.ae2.AutoExportOff", "Itens produzidos não serão exportados automaticamente.");
        add("gui.tooltips.ae2.InscriberBufferSize", "Tamanho do slot de entrada");
        add("gui.tooltips.ae2.InscriberBufferHigh", "Empilhar até 64");
        add("gui.tooltips.ae2.InscriberBufferLow", "Empilhar até 4");
        add("gui.tooltips.ae2.InscriberBufferVeryLow", "Empilhar até 1");

        add("gui.tooltips.ae2.OverlayMode", "Modo de Destaque");
        add("gui.tooltips.ae2.OverlayModeYes", "Mostra a área carregada no mundo.");
        add("gui.tooltips.ae2.OverlayModeNo", "A área carregada está oculta.");

        add("gui.ae2.TransparentFacades", "Fachadas Transparentes");
        add("gui.ae2.TransparentFacadesHint",
                "Controla a visibilidade de fachadas quando a ferramenta de rede estiver na sua hotbar.");

        // GUI: terminals
        add("gui.tooltips.ae2.SortBy", "Ordenar Por");
        add("gui.tooltips.ae2.ItemName", "Nome do item");
        add("gui.tooltips.ae2.NumberOfItems", "Número de Itens");
        add("gui.tooltips.ae2.Mod", "Mod");
        add("gui.tooltips.ae2.SortOrder", "Ordem de Organização");
        add("gui.tooltips.ae2.Ascending", "Crescente");
        add("gui.tooltips.ae2.Descending", "Decrescente");

        add("gui.tooltips.ae2.View", "Ver");
        add("gui.tooltips.ae2.StoredItems", "Itens Armazenados");
        add("gui.tooltips.ae2.StoredCraftable", "Armazenados / Fabricáveis");
        add("gui.tooltips.ae2.Craftable", "Fabricável");
        add("gui.tooltips.ae2.TypeFilter", "Tipos de Filtro");
        add("gui.ae2.ConfigureVisibleTypes", "Configurar Tipos Visíveis");
        add("gui.ae2.ConfigureImportedTypes", "Configurar Tipos Importados");
        add("gui.ae2.TerminalViewCellsTooltip", "Células de Visualização");

        add("gui.tooltips.ae2.TerminalStyle", "Estilo do Terminal");
        add("gui.tooltips.ae2.TerminalStyle_Small", "Terminal Pequeno e Centralizado");
        add("gui.tooltips.ae2.TerminalStyle_Medium", "Terminal Médio e Centralizado");
        add("gui.tooltips.ae2.TerminalStyle_Tall", "Terminal Alto e Centralizado");
        add("gui.tooltips.ae2.TerminalStyle_Full", "Terminal Máximo");

        add("gui.ae2.TerminalSettingsTitle", "Configurações do Terminal");
        add("gui.tooltips.ae2.TerminalSettings", "Configurações do Terminal");
        add("gui.ae2.TerminalSettingsPinAutoCraftedItems", "Fixar itens fabricados por requisição no topo");
        add("gui.ae2.TerminalSettingsNotifyForFinishedJobs",
                "Notificar ao concluir fabricação (requer Terminal Sem Fio)");
        add("gui.ae2.TerminalSettingsClearGridOnClose", "Limpar a grade de fabricação ao fechar (se aplicável)");

        add("gui.ae2.SearchPlaceholder", "Pesquisar...");
        add("gui.ae2.SearchTooltip", "Pesquisar no Nome");
        add("gui.ae2.SearchTooltipModId", "Use @ para pesquisar por mod (@ae2)");
        add("gui.ae2.SearchTooltipItemId", "Use * para pesquisar por id (*cell)");
        add("gui.ae2.SearchTooltipTag", "Use # para pesquisar por tags (#ingot)");
        add("gui.ae2.SearchTooltipToolTips", "Use $ para pesquisar em dicas de ferramenta ($looting)");

        add("gui.ae2.SearchSettingsTitle", "Configurações de Pesquisa");
        add("gui.tooltips.ae2.SearchSettingsTooltip", "Exibir Configurações de Pesquisa");
        add("gui.ae2.SearchSettingsUseInternalSearch", "Usar AE");
        add("gui.ae2.SearchSettingsUseExternalSearch", "Usar %s");
        add("gui.ae2.SearchSettingsAutoFocus", "Auto Foco ao abrir");
        add("gui.ae2.SearchSettingsRememberSearch", "Lembrar última pesquisa");
        add("gui.ae2.SearchSettingsClearExternal", "Limpar pesquisa do %s ao abrir");
        add("gui.ae2.SearchSettingsSyncWithExternal", "Sincronizar à pesquisa do %s");
        add("gui.ae2.SearchSettingsReplaceWithExternal", "Substituir por pesquisa do %s");

        add("gui.tooltips.ae2.FilterMode", "Modo do Filtro de Pesquisa");
        add("gui.tooltips.ae2.FilterModeClear", "Limpa em cada abertura.");
        add("gui.tooltips.ae2.FilterModeKeep", "Lembra da pesquisa anterior.");
        add("gui.tooltips.ae2.InventoryTweaks", "Organização de Inventário");
        add("gui.tooltips.ae2.TrashController", "Deleção via Shift / Espaço + Clique.");

        add("gui.tooltips.ae2.StoredAmount", "Armazenado: %s");
        add("gui.tooltips.ae2.RequestableAmount", "Requisitável: %s");
        add("gui.tooltips.ae2.Serial", "Serie: %d");
        add("gui.ae2.ShowingOf", "Mostrando %d de %d");

        add("gui.tooltips.ae2.Stash", "Armazenar Itens");
        add("gui.tooltips.ae2.StashDesc", "Retorna itens na grade de fabricação ao armazenamento.");
        add("gui.tooltips.ae2.StashToPlayer", "Pegar Itens");
        add("gui.tooltips.ae2.StashToPlayerDesc", "Retorna itens na grade de fabricação ao inventário do jogador.");

        add("gui.tooltips.ae2.InterfaceTerminalDisplayMode", "Modo de Exibição");
        add("gui.tooltips.ae2.ShowAllProviders", "Mostrar todos os Provedores de Padrões");
        add("gui.tooltips.ae2.ShowVisibleProviders", "Mostrar todos os Provedores de Padrão visíveis");
        add("gui.tooltips.ae2.ShowNonFullProviders",
                "Mostrar apenas Provedores de Padrões visíveis e com espaços vazios");
        add("gui.ae2.PatternAccessTerminalHint", "Mostrar ou Esconder no Terminal de Acesso aos Padrões.");
        add("gui.ae2.AttachedTo", "Conectado a: %s");
        add("gui.ae2.Unattached", "Desconectado");
        add("gui.ae2.AdjacentToDifferentMachines", "Adjacente a máquinas diferentes");

        add("gui.ae2.TerminalSettingsDarkMode", "Usar modo escuro");

        add("gui.ae2.StorageWarningTypesTitle", "Avisos de armazenamento");
        add("gui.ae2.StorageWarningChoose", "Escolher avisos");
        add("gui.ae2.StorageWarningEnabled", "Avisar quando o armazenamento estiver quase cheio");
        add("gui.ae2.StorageWarningTitle", "O armazenamento está quase cheio");
        add("gui.ae2.StorageWarningBytes", "- %s: %s%% de espaço livre");
        add("gui.ae2.StorageWarningTypes", "- %s: %s%% de tipos livres");
        add("gui.ae2.StorageWarningIgnore", "Ignorar");

        add("gui.ae2.PatternTerminalSettingsTitle", "Configurações de padrões");
        add("gui.ae2.TerminalSettingsRestockPatterns", "Repor padrões em branco em pilhas");
        add("gui.ae2.TerminalSettingsReturnPattern", "Botão para voltar o padrão a em branco");
        add("gui.ae2.ReturnPattern", "Voltar a padrão em branco");
        add("gui.ae2.upload.SettingButton", "Botão para enviar padrões a um provedor");
        add("gui.ae2.upload.SettingAutoUpload", "Enviar sem perguntar se só um corresponder");
        add("gui.ae2.upload.UploadButton", "Enviar o padrão a um provedor");
        add("gui.ae2.upload.ProviderTitle", "Escolher provedor de padrões");
        add("gui.ae2.upload.Search", "Pesquisar provedor");
        add("gui.ae2.upload.NoProviders", "Nenhum provedor disponível");
        add("gui.ae2.upload.NoMatch", "Nenhum provedor corresponde à pesquisa");
        add("gui.ae2.upload.BackTooltip", "Voltar ao terminal de codificação de padrões");
        add("gui.ae2.upload.AutoUpload", "Automático: %s");
        add("gui.ae2.upload.AutoUploadTooltip", "Enviar sem perguntar quando só um provedor corresponder à receita");
        add("gui.ae2.upload.On", "Sim");
        add("gui.ae2.upload.Off", "Não");
        add("gui.ae2.upload.Uploaded", "Padrão enviado a: %s");
        add("gui.ae2.upload.UploadFailed", "Não foi possível enviar o padrão ao provedor de padrões");
        add("gui.ae2.upload.MappingManagement", "Associações");
        add("gui.ae2.upload.MappingTitle", "Associações de tipos de receita");
        add("gui.ae2.upload.MappingFilter", "Filtrar");
        add("gui.ae2.upload.MappingKey", "ID ou nome do tipo de receita");
        add("gui.ae2.upload.MappingValue", "Nome a pesquisar");
        add("gui.ae2.upload.MappingAdd", "Associar");
        add("gui.ae2.upload.MappingNew", "Nova");
        add("gui.ae2.upload.MappingSave", "Salvar");
        add("gui.ae2.upload.MappingDelete", "Excluir");
        add("gui.ae2.upload.MappingReload", "Recarregar");
        add("gui.ae2.upload.MappingPage", "Página %s/%s, %s entradas");
        add("gui.ae2.upload.MappingRequired", "São necessários o tipo de receita e o nome");
        add("gui.ae2.upload.MappingSaved", "Associação salva");
        add("gui.ae2.upload.MappingSaveFailed", "Não foi possível salvar a associação");
        add("gui.ae2.upload.MappingDeleted", "Associação excluída");
        add("gui.ae2.upload.MappingDeleteFailed", "Não foi possível excluir a associação");
        add("gui.ae2.upload.MappingReloaded", "Associações recarregadas");

        add("gui.ae2.TransceiverApply", "Definir");
        add("gui.ae2.TransceiverSender", "Modo: emissor");
        add("gui.ae2.TransceiverReceiver", "Modo: receptor");
        add("gui.ae2.TransceiverNoFrequency", "Digite um nome de frequência");
        add("gui.ae2.TransceiverNoSender", "Emissor não carregado");
        add("gui.ae2.TransceiverDuplicateSender", "Outro emissor usa este nome");
        add("gui.ae2.TransceiverOtherDimension", "O emissor está em outra dimensão");
        add("gui.ae2.TransceiverNoReceivers", "Nenhum receptor vinculado");
        add("gui.ae2.TransceiverLinked", "Vinculado ao emissor");
        add("gui.ae2.TransceiverReceivers", "Receptores vinculados: %s");
        add("gui.ae2.TransceiverChannels", "Canais em uso: %s");

        // Occultism
        add("block.ae2.soul_reliquary", "Altar de Almas");
        add("item.ae2.reliquary_card_range", "Cartão de Alcance do Altar");
        add("item.ae2.reliquary_card_amplifier", "Cartão Amplificador do Altar");
        add("item.ae2.soul_designator", "Designador de Almas");
        add("item.ae2.mob_soul_storage_cell_1k", "Célula de Armazenamento de 1k para Almas de Criaturas");
        add("item.ae2.mob_soul_storage_cell_4k", "Célula de Armazenamento de 4k para Almas de Criaturas");
        add("item.ae2.mob_soul_storage_cell_16k", "Célula de Armazenamento de 16k para Almas de Criaturas");
        add("item.ae2.mob_soul_storage_cell_64k", "Célula de Armazenamento de 64k para Almas de Criaturas");
        add("item.ae2.spirit_quartz", "Quartzo Espiritual");
        add("item.ae2.anima_alloy_ingot", "Liga de Anima");
        add("item.ae2.anima_press", "Prensa Inscritora de Anima");
        add("item.ae2.printed_anima_circuit", "Circuito Impresso de Anima");
        add("item.ae2.anima_processor", "Processador de Anima");
        add("item.ae2.chalk_anima", "Giz de Anima");
        add("item.ae2.chalk_anima_impure", "Giz de Anima Impuro");
        add("block.ae2.chalk_glyph_anima", "Glifo de Giz de Anima");
        add("ritual.ae2.sacrifice.anima_donors", "uma criatura comum");
        add("ritual.ae2.craft_anima_alloy.started", "Iniciando o ritual: Criar Liga de Anima.");
        add("ritual.ae2.craft_anima_alloy.finished", "Ritual concluído com sucesso: Criar Liga de Anima.");
        add("ritual.ae2.craft_anima_alloy.interrupted", "Interrupção no ritual: Criar Liga de Anima.");
        add("ritual.ae2.craft_anima_alloy.conditions",
                "Nem todos os requisitos para este ritual foram atendidos.");
        add("ritual.ae2.craft_anima_press.started", "Iniciando o ritual: Criar Prensa de Anima.");
        add("ritual.ae2.craft_anima_press.finished", "Ritual concluído com sucesso: Criar Prensa de Anima.");
        add("ritual.ae2.craft_anima_press.interrupted", "Interrupção no ritual: Criar Prensa de Anima.");
        add("ritual.ae2.craft_anima_press.conditions",
                "Nem todos os requisitos para este ritual foram atendidos.");
        add("multiblock.ae2.anima_djinni", "Círculo de Anima");
        add("book.ae2.anima_djinni.name", "Círculo de Anima");
        add("book.ae2.anima_djinni.description", "Para rituais do Applied Energistics 2");
        add("book.ae2.anima_djinni.page0.title", "Círculo de Anima");
        add("book.ae2.anima_djinni.page0.text",
                "**Propósito:** criar Liga de Anima e a Prensa de Anima.\\\n\\\nO Giz de Anima é feito com giz branco impuro, dois Quartzos Espirituais e areia ou terra das almas, e purificado no Fogo Espiritual. O Quartzo Espiritual é Quartzo Certus Carregado jogado no Fogo Espiritual.\\\n\\\nOs ingredientes vão em tigelas de sacrifício próximas, como em qualquer outro ritual.");
        add("book.ae2.anima_djinni.page2.title", "Materiais");
        add("book.ae2.anima_djinni.page2.text",
                "- 1 Tigela Ritualística Dourada, no centro\n- 16 glifos de Giz de Anima\n- 4 glifos de base de qualquer cor\n- 4 glifos de base que não sejam brancos\n- 4 glifos roxos\n- 16 glifos verde-limão\n- 4 velas\n- 4 crânios de esqueleto");
        add("gui.ae2.occultism.MobSouls", "Almas de Criaturas");
        add("gui.ae2.occultism.SoulOf", "Alma de %s");
        add("gui.ae2.occultism.RangeCardHint", "+%s de raio");
        add("gui.ae2.occultism.AmplifierCardHint",
                "+1 alma por criatura, mas cada uma custa muito mais energia");
        add("gui.ae2.occultism.AltarArea", "Área: %s×%s×%s");
        add("gui.ae2.occultism.AltarHarvested", "Almas colhidas: %s");
        add("gui.ae2.occultism.AltarNoRoom", "A rede não tem espaço para esta alma");
        add("gui.ae2.occultism.AltarOffline", "Sem canal ou energia");
        add("gui.ae2.occultism.AltarFilterMode", "Modo do Filtro");
        add("gui.ae2.occultism.AltarWhitelist",
                "Colhe apenas as almas das criaturas do filtro, ou todas se ele estiver vazio.");
        add("gui.ae2.occultism.AltarBlacklist", "Colhe as almas de todas as criaturas, menos as do filtro.");
        add("gui.ae2.occultism.AltarShowRange", "Mostrar Alcance");
        add("gui.ae2.occultism.AltarShowRangeHint",
                "Marca com partículas a área onde as criaturas dão sua alma.");
        add("gui.ae2.occultism.AltarTagTooltip",
                "Também filtra as criaturas pelas suas tags: | & ! ( ) *. Exemplo: minecraft:undead & !minecraft:skeletons");
        add("gui.ae2.occultism.DesignatorLinked", "Vinculado ao Altar de Almas em %s, %s, %s");
        add("gui.ae2.occultism.DesignatorNotLinked",
                "Sem vínculo: agache e clique com o botão direito em um Altar de Almas");
        add("gui.ae2.occultism.DesignatorUnavailable",
                "O Altar de Almas não existe mais, não está carregado ou está em outra dimensão");
        add("gui.ae2.occultism.DesignatorAdded", "%s: adicionado ao filtro");
        add("gui.ae2.occultism.DesignatorRemoved", "%s: removido do filtro");
        add("gui.ae2.occultism.DesignatorFull", "O filtro está cheio");
        add("gui.ae2.occultism.DesignatorSoulless", "%s: não tem alma para colher");
        add("gui.ae2.occultism.DesignatorTarget", "Altar de Almas: %s, %s, %s");
        add("gui.ae2.occultism.DesignatorHint",
                "Clique com o botão direito em uma criatura para adicioná-la ao filtro ou removê-la");
        add("exported_setting.ae2.exported_filter_blacklist", "Modo do Filtro");

        // Ritual Chamber of Occultism
        add("block.ae2.ritual_chamber", "Câmara de Rituais");
        add("block.ae2.ritual_chamber_foliot", "Câmara de Rituais: Foliot");
        add("block.ae2.ritual_chamber_djinni", "Câmara de Rituais: Djinni");
        add("block.ae2.ritual_chamber_afrit", "Câmara de Rituais: Afrit");
        add("block.ae2.ritual_chamber_marid", "Câmara de Rituais: Marid");
        add("item.ae2.thaumaturgic_card_celerity", "Cartão Taumatúrgico: Celeridade");
        add("item.ae2.thaumaturgic_card_epiphany", "Cartão Taumatúrgico: Epifania");
        add("gui.ae2.occultism.SpiritNone", "Vazia");
        add("gui.ae2.occultism.SpiritFoliot", "Foliot");
        add("gui.ae2.occultism.SpiritDjinni", "Djinni");
        add("gui.ae2.occultism.SpiritUnboundAfrit", "Afrit Desvinculado");
        add("gui.ae2.occultism.SpiritAfrit", "Afrit");
        add("gui.ae2.occultism.SpiritMarid", "Marid");
        add("gui.ae2.occultism.SpiritWild", "Espírito selvagem");
        add("gui.ae2.occultism.SpiritEldritch", "Espírito ancestral");
        add("gui.ae2.occultism.AnimaCircle", "Círculo de Anima");
        add("gui.ae2.occultism.LineCraft", "Criação");
        add("gui.ae2.occultism.LinePossess", "Possessão");
        add("gui.ae2.occultism.LineContact", "Contato");
        add("gui.ae2.occultism.LineAnima", "Anima");
        add("gui.ae2.occultism.ChamberLine", "%s: %s/%s");
        add("gui.ae2.occultism.ChamberComplete", "Completa");
        add("gui.ae2.occultism.ChamberAdvance", "Aprender: %s");
        add("gui.ae2.occultism.ChamberSpirit", "Espírito: %s");
        add("gui.ae2.occultism.ChamberRituals", "Rituais: %s/%s");
        add("gui.ae2.occultism.ChamberRitualsTime", "Rituais: %s/%s, %s s");
        add("gui.ae2.occultism.ChamberCoProcessors", "Coprocessadores: %s");
        add("gui.ae2.occultism.ChamberNoCoProcessors", "Sem coprocessadores");
        add("gui.ae2.occultism.ChamberNoEnergy", "Falta energia");
        add("gui.ae2.occultism.ChamberNeedsSpirit", "Requer: %s");
        add("gui.ae2.occultism.ChamberEvolving", "Evoluindo…");
        add("gui.ae2.occultism.ChamberGlyphs", "Glifos: %s/%s");
        add("gui.ae2.occultism.ChamberGlyphsHint", "Cada glifo gasta um uso do giz");
        add("gui.ae2.occultism.ChamberItems", "Itens: %s/%s");
        add("gui.ae2.occultism.ChamberUnlocks", "Desbloqueia os rituais de:");
        add("gui.ae2.occultism.ChamberUnlocksMore", "… e mais %s");
        add("gui.ae2.occultism.ChamberUnlocksNothing", "Não desbloqueia rituais que a câmara possa fazer");
        add("gui.ae2.occultism.CelerityCardHint", "Rituais e máquinas espirituais 4 vezes mais rápidos");
        add("gui.ae2.occultism.EpiphanyCardHint", "Rituais instantâneos. Máquinas espirituais 8 vezes mais rápidas");

        // Summoner of Occultism
        add("block.ae2.summoner", "Invocador");
        add("block.ae2.summon_anchor", "Âncora de Invocação");
        add("block.ae2.soul_emitter", "Emissor de Almas");
        add("block.ae2.ritual_terminal", "Terminal de Rituais");
        add("gui.ae2.occultism.SpiritUnboundMarid", "Marid Desvinculado");
        add("gui.ae2.occultism.SpiritResurrected", "Espírito Ressuscitado");
        add("gui.ae2.occultism.LineSummon", "Invocação");
        add("gui.ae2.occultism.LineResurrect", "Ressurreição");
        add("gui.ae2.occultism.Summons", "Invocações");
        add("gui.ae2.occultism.SummonSoul", "Invocar: %s");
        add("gui.ae2.occultism.SummonerRequest", "Invocar");
        add("gui.ae2.occultism.SummonerRequestHint",
                "Invoca essa quantidade, um depois do outro. Um pulso de redstone repete o último pedido.");
        add("gui.ae2.occultism.SummonerKeep", "Manter");
        add("gui.ae2.occultism.SummonerKeepHint",
                "Invoca outra criatura sempre que houver por perto menos das suas do que este número");
        add("gui.ae2.occultism.SummonerStop", "Parar");
        add("gui.ae2.occultism.SummonerStopHint",
                "Devolve os ingredientes da invocação atual, e esquece a fila e as criaturas a manter");
        add("gui.ae2.occultism.SummonerSelect", "Escolha uma alma ou ritual");
        add("gui.ae2.occultism.SummonerEmpty", "Não há almas na rede, nem câmaras que saibam invocar");
        add("gui.ae2.occultism.SummonerEnergy", "Energia: %s AE");
        add("gui.ae2.occultism.SummonerPlaceHere", "Lugar: acima");
        add("gui.ae2.occultism.SummonerPlaceAnchor", "Lugar: âncora %s/%s");
        add("gui.ae2.occultism.SummonerPlaceHint",
                "As Âncoras de Invocação são vinculadas com o Designador de Almas");
        add("gui.ae2.occultism.SummonerPlaceAt", "Âncora em %s, %s, %s");
        add("gui.ae2.occultism.SummonerIdle", "Parado");
        add("gui.ae2.occultism.SummonerWorking", "%s: %s%%");
        add("gui.ae2.occultism.SummonerQueue", "Na fila: %s");
        add("gui.ae2.occultism.SummonerKeeping", "Mantendo: %s/%s");
        add("gui.ae2.occultism.SummonerMissing", "Falta");
        add("gui.ae2.occultism.SummonerGivenBack", "Devolvido depois");
        add("gui.ae2.occultism.SummonerStored", "Na rede: %s");
        add("gui.ae2.occultism.SummonerProblemUnknown", "Isto não pode mais ser invocado");
        add("gui.ae2.occultism.SummonerProblemPentacle", "Nenhuma câmara da rede conhece seu pentáculo");
        add("gui.ae2.occultism.SummonerProblemInputs", "Falta: %s");
        add("gui.ae2.occultism.SummonerProblemEnergy", "Falta energia: %s AE");
        add("gui.ae2.occultism.SummonerProblemSpace", "Não há espaço para a criatura");
        add("gui.ae2.occultism.SummonerProblemAnchor", "A âncora sumiu ou não está carregada");
        add("gui.ae2.occultism.SummonerProblemPlayer", "Quem pediu precisa estar conectado");
        add("gui.ae2.occultism.SummonerProblemQueue", "A fila está cheia");
        add("gui.ae2.occultism.SummonerProblemFailed", "A invocação falhou");
        add("gui.ae2.occultism.DesignatorSummoner", "Vinculado ao Invocador em %s, %s, %s");
        add("gui.ae2.occultism.DesignatorSummonerTarget", "Invocador: %s, %s, %s");
        add("gui.ae2.occultism.DesignatorSummonerHint",
                "Agache + clique direito em uma Âncora de Invocação para usá-la ou deixar de usá-la");
        add("gui.ae2.occultism.DesignatorNoSummoner", "Primeiro agache + clique direito em um Invocador");
        add("gui.ae2.occultism.DesignatorSummonerUnavailable",
                "O Invocador sumiu, não está carregado ou está em outra dimensão");
        add("gui.ae2.occultism.DesignatorAnchorLinked", "O Invocador agora usa esta âncora");
        add("gui.ae2.occultism.DesignatorAnchorUnlinked", "O Invocador não usa mais esta âncora");
        add("gui.ae2.occultism.DesignatorAnchorsFull", "O Invocador tem âncoras demais");
        add("gui.ae2.occultism.EmitterAmount", "Almas na rede: %s");
        add("gui.ae2.occultism.EmitterNoMob", "Falta uma alma, gema ou ovo");
        add("gui.ae2.occultism.TerminalEmpty", "Não há câmaras nem invocadores na rede");
        add("gui.ae2.occultism.TerminalStop", "Parar");

        // Ritual infusions of Occultism
        add("item.ae2.iesnium_alloy_ingot", "Latão Salomônico");
        add("ritual.ae2.sacrifice.conclave_offerings",
                "um invocador, vingador, devastador ou piglin bárbaro");
        add("ritual.ae2.craft_iesnium_alloy.started", "Iniciando o ritual: Criar Latão Salomônico.");
        add("ritual.ae2.craft_iesnium_alloy.finished",
                "Ritual concluído com sucesso: Criar Latão Salomônico.");
        add("ritual.ae2.craft_iesnium_alloy.interrupted", "Interrupção no ritual: Criar Latão Salomônico.");
        add("ritual.ae2.craft_iesnium_alloy.conditions",
                "Nem todos os requisitos deste ritual foram atendidos.");
        add("ritual.ae2.infuse.started", "A infusão começou.");
        add("ritual.ae2.infuse.finished", "A infusão foi concluída.");
        add("ritual.ae2.infuse.interrupted", "A infusão foi interrompida.");
        add("ritual.ae2.infuse.conditions",
                "Nem todos os requisitos foram atendidos, ou o item já tem uma infusão.");
        add("multiblock.ae2.anima_foliot", "Círculo Menor de Anima");
        add("multiblock.ae2.anima_afrit", "Círculo Maior de Anima");
        add("multiblock.ae2.anima_marid", "Grande Círculo de Salomão");
        add("book.ae2.anima_foliot.page0.text",
                "**Propósito:** infundir capacetes e botas.\\\n\\\nColoque a peça na tigela dourada e os ingredientes em tigelas de sacrifício próximas. Ela volta com seus encantamentos e desgaste, e aceita apenas uma infusão.");
        add("book.ae2.anima_foliot.page2.text",
                "- 1 Tigela Ritualística Dourada, no centro\n- 8 glifos de Giz de Anima\n- 4 glifos de base de qualquer cor\n- 4 glifos roxos\n- 4 velas");
        add("book.ae2.anima_afrit.page0.text",
                "**Propósito:** infundir espadas, machados e ferramentas com a ajuda de um Afrit.\\\n\\\nAdiciona um anel ao Círculo de Anima. A peça vai na tigela dourada, e os ingredientes em tigelas de sacrifício próximas.");
        add("book.ae2.anima_afrit.page2.text",
                "- 1 Tigela Ritualística Dourada, no centro\n- 32 glifos de Giz de Anima\n- 4 glifos de base de qualquer cor\n- 4 glifos de base que não sejam brancos\n- 4 glifos roxos\n- 16 glifos verde-limão\n- 20 glifos laranja\n- 4 glifos vermelhos\n- 8 velas\n- 4 crânios de esqueleto\n- 4 Cristais Sintonizados com Espírito");
        add("book.ae2.anima_marid.page0.text",
                "**Propósito:** criar Latão Salomônico, e infundir peitorais e calças com a ajuda de um Marid.\\\n\\\nAdiciona um anel ao Círculo Maior de Anima. A peça vai na tigela dourada, e os ingredientes em tigelas de sacrifício próximas.");
        add("book.ae2.anima_marid.page2.text",
                "- 1 Tigela Ritualística Dourada, no centro\n- 56 glifos de Giz de Anima\n- 4 glifos de base de qualquer cor\n- 4 glifos de base que não sejam brancos\n- 4 glifos roxos\n- 16 glifos verde-limão\n- 20 glifos laranja\n- 4 glifos vermelhos\n- 24 glifos azuis\n- 4 glifos pretos\n- 8 velas\n- 4 crânios de esqueleto\n- 8 Cristais Sintonizados com Espírito\n- 4 crânios de esqueleto wither");
        add("gui.ae2.occultism.GreaterAnimaCircle", "Círculo Maior de Anima");
        add("gui.ae2.occultism.SolomonCircle", "Grande Círculo de Salomão");
        add("gui.ae2.occultism.InfusionResult", "Infusão: %s");
        add("gui.ae2.occultism.InfusionResultHint",
                "O item da tigela dourada mantém seus encantamentos e desgaste. Aceita apenas uma infusão.");
        add("gui.ae2.occultism.InfusionThirdEyeHelm", "Elmo do Terceiro Olho");
        add("gui.ae2.occultism.InfusionThirdEyeHelmHint",
                "Ao usá-lo, você vê o Outro Mundo sem o filtro roxo");
        add("gui.ae2.occultism.InfusionEtherealBoots", "Botas Etéreas");
        add("gui.ae2.occultism.InfusionEtherealBootsHint", "Ao usá-las, quedas não causam dano");
        add("gui.ae2.occultism.InfusionBoundTool", "Ferramenta Vinculada");
        add("gui.ae2.occultism.InfusionBoundToolHint", "O que ela minera vai para a rede");
        add("gui.ae2.occultism.InfusionAnimaBow", "Arco de Anima");
        add("gui.ae2.occultism.InfusionAnimaBowHint", "Sem flechas suas, dispara as da rede");
        add("gui.ae2.occultism.InfusionReapingBlade", "Lâmina Ceifadora");
        add("gui.ae2.occultism.InfusionReapingBladeHint",
                "As almas das criaturas que ela mata vão para a rede");
        add("gui.ae2.occultism.InfusionSmeltingTool", "Ferramenta Ígnea");
        add("gui.ae2.occultism.InfusionSmeltingToolHint", "O que ela minera já sai fundido");
        add("gui.ae2.occultism.InfusionSoulAegis", "Égide de Almas");
        add("gui.ae2.occultism.InfusionSoulAegisHint",
                "Salva você da morte com %s almas da rede, e depois descansa");
        add("gui.ae2.occultism.InfusionGatheringGreaves", "Grevas Coletoras");
        add("gui.ae2.occultism.InfusionGatheringGreavesHint",
                "O que você coleta vai para a rede, a menos que se agache");
        add("gui.ae2.occultism.InfusionNotLinked",
                "Shift + clique direito em qualquer máquina de uma rede para vincular");
        add("gui.ae2.occultism.InfusionTarget", "Vinculado: %s, %s, %s");
        add("gui.ae2.occultism.InfusionLinked", "Vinculado à rede de %s em %s, %s, %s");
        add("gui.ae2.occultism.InfusionSaved", "A Égide gastou %s almas e salvou você");
        add("gui.ae2.occultism.InfusionResting", "Descansando: %s s");

        // Spirit machines of Occultism
        add("block.ae2.spirit_mill", "Moinho Espiritual");
        add("block.ae2.spirit_furnace", "Fornalha Espiritual");
        add("block.ae2.spirit_crystallizer", "Cristalizador Espiritual");
        add("block.ae2.spirit_trader", "Mercador Espiritual");
        add("block.ae2.lamp_warden", "Guardião de Lâmpadas");
        add("gui.ae2.occultism.MachineSpiritName", "%s (%s)");
        add("gui.ae2.occultism.MachineOutputMachines", "Máquinas, depois rede");
        add("gui.ae2.occultism.MachineOutputNetwork", "Só para a rede");
        add("gui.ae2.occultism.MachineOutputKeep", "Fica aqui");
        add("gui.ae2.occultism.MachineOutputHint",
                "Para onde vai o que ela faz. Primeiro para as máquinas espirituais que a tocam e podem usá-lo, e o resto para a rede; só para a rede; ou fica aqui para os canos retirarem.");
        add("gui.ae2.occultism.MachineOn", "Ligada");
        add("gui.ae2.occultism.MachineOff", "Parada");
        add("gui.ae2.occultism.MachineSpeed", "%s itens a cada %s ticks");
        add("gui.ae2.occultism.MachineSpeedInstant", "Instantânea: %s itens por tick");
        add("gui.ae2.occultism.MachineProcessed", "Itens processados: %s");
        add("gui.ae2.occultism.MachineWorking", "Trabalhando");
        add("gui.ae2.occultism.MachineIdle", "Nada para processar");
        add("gui.ae2.occultism.MachineNoSpirit", "Está sem espírito");
        add("gui.ae2.occultism.MachineWrongSpirit", "Seu espírito não é mercador");
        add("gui.ae2.occultism.MachineTurnedOff", "Desligada");
        add("gui.ae2.occultism.MachineOutputFull", "Não há espaço para o que ela faz");
        add("gui.ae2.occultism.MachineCatchHint",
                "Clique com o botão direito em um espírito domesticado para capturá-lo");
        add("gui.ae2.occultism.MachineReleaseHint",
                "Agache + clique direito no bloco colocado para libertá-lo");
        add("gui.ae2.occultism.MachineCaught", "%s agora está na máquina");
        add("gui.ae2.occultism.MachineNotYours", "Este espírito não é seu");
        add("gui.ae2.occultism.WardenBest", "Lâmpadas: as melhores");
        add("gui.ae2.occultism.WardenSame", "Lâmpadas: sempre do mesmo tipo");
        add("gui.ae2.occultism.WardenModeHint",
                "As melhores: usa a melhor lâmpada da rede, mesmo que a atual não esteja gasta. Do mesmo tipo: cada poço de mina mantém seu tipo de lâmpada.");
        add("gui.ae2.occultism.WardenNoMineshaft", "Nenhum Poço de Mina Dimensional encosta nele");
        add("gui.ae2.occultism.WardenNoLamp", "Sem lâmpada");
        add("gui.ae2.occultism.WardenWear", "Desgaste: %s%%");
        add("gui.ae2.occultism.WardenStats", "Trocas: %s, pedidas: %s");

        // Conclave of Occultism
        add("item.ae2.ascension_seal_djinni", "Selo de Ascensão: Djinni");
        add("item.ae2.ascension_seal_afrit", "Selo de Ascensão: Afrit");
        add("item.ae2.ascension_seal_marid", "Selo de Ascensão: Marid");
        add("block.ae2.conclave_throne", "Trono do Conclave");
        add("block.ae2.conclave_stone", "Pedra do Conclave");
        add("block.ae2.conclave_pillar", "Pilar do Conclave");
        add("item.ae2.sigil_paimon", "Sigilo de Paimon");
        add("item.ae2.sigil_belial", "Sigilo de Belial");
        add("item.ae2.sigil_zagan", "Sigilo de Zagan");
        add("item.ae2.sigil_bune", "Sigilo de Bune");
        add("item.ae2.sigil_glasya_labolas", "Sigilo de Glasya-Labolas");
        add("item.ae2.sigil_marbas", "Sigilo de Marbas");
        add("block.ae2.ethereal_cable", "Cabo ME Etéreo");
        add("block.ae2.ethereal_cable_dense", "Cabo ME Etéreo Denso");
        add("ritual.ae2.craft_ascension_seal_djinni.started",
                "Iniciando o ritual: Criar Selo de Ascensão: Djinni.");
        add("ritual.ae2.craft_ascension_seal_djinni.finished",
                "Ritual concluído com sucesso: Criar Selo de Ascensão: Djinni.");
        add("ritual.ae2.craft_ascension_seal_djinni.interrupted",
                "Interrupção no ritual: Criar Selo de Ascensão: Djinni.");
        add("ritual.ae2.craft_ascension_seal_djinni.conditions",
                "Nem todas as condições deste ritual foram cumpridas.");
        add("ritual.ae2.craft_ascension_seal_afrit.started",
                "Iniciando o ritual: Criar Selo de Ascensão: Afrit.");
        add("ritual.ae2.craft_ascension_seal_afrit.finished",
                "Ritual concluído com sucesso: Criar Selo de Ascensão: Afrit.");
        add("ritual.ae2.craft_ascension_seal_afrit.interrupted",
                "Interrupção no ritual: Criar Selo de Ascensão: Afrit.");
        add("ritual.ae2.craft_ascension_seal_afrit.conditions",
                "Nem todas as condições deste ritual foram cumpridas.");
        add("ritual.ae2.craft_ascension_seal_marid.started",
                "Iniciando o ritual: Criar Selo de Ascensão: Marid.");
        add("ritual.ae2.craft_ascension_seal_marid.finished",
                "Ritual concluído com sucesso: Criar Selo de Ascensão: Marid.");
        add("ritual.ae2.craft_ascension_seal_marid.interrupted",
                "Interrupção no ritual: Criar Selo de Ascensão: Marid.");
        add("ritual.ae2.craft_ascension_seal_marid.conditions",
                "Nem todas as condições deste ritual foram cumpridas.");
        add("ritual.ae2.craft_conclave_throne.started", "Iniciando o ritual: Criar Trono do Conclave.");
        add("ritual.ae2.craft_conclave_throne.finished",
                "Ritual concluído com sucesso: Criar Trono do Conclave.");
        add("ritual.ae2.craft_conclave_throne.interrupted",
                "Interrupção no ritual: Criar Trono do Conclave.");
        add("ritual.ae2.craft_conclave_throne.conditions",
                "Nem todas as condições deste ritual foram cumpridas.");
        add("ritual.ae2.craft_sigil_paimon.started", "Iniciando o ritual: Criar Sigilo de Paimon.");
        add("ritual.ae2.craft_sigil_paimon.finished",
                "Ritual concluído com sucesso: Criar Sigilo de Paimon.");
        add("ritual.ae2.craft_sigil_paimon.interrupted", "Interrupção no ritual: Criar Sigilo de Paimon.");
        add("ritual.ae2.craft_sigil_paimon.conditions",
                "Nem todas as condições deste ritual foram cumpridas.");
        add("ritual.ae2.craft_sigil_belial.started", "Iniciando o ritual: Criar Sigilo de Belial.");
        add("ritual.ae2.craft_sigil_belial.finished",
                "Ritual concluído com sucesso: Criar Sigilo de Belial.");
        add("ritual.ae2.craft_sigil_belial.interrupted", "Interrupção no ritual: Criar Sigilo de Belial.");
        add("ritual.ae2.craft_sigil_belial.conditions",
                "Nem todas as condições deste ritual foram cumpridas.");
        add("ritual.ae2.craft_sigil_zagan.started", "Iniciando o ritual: Criar Sigilo de Zagan.");
        add("ritual.ae2.craft_sigil_zagan.finished", "Ritual concluído com sucesso: Criar Sigilo de Zagan.");
        add("ritual.ae2.craft_sigil_zagan.interrupted", "Interrupção no ritual: Criar Sigilo de Zagan.");
        add("ritual.ae2.craft_sigil_zagan.conditions",
                "Nem todas as condições deste ritual foram cumpridas.");
        add("ritual.ae2.craft_sigil_bune.started", "Iniciando o ritual: Criar Sigilo de Bune.");
        add("ritual.ae2.craft_sigil_bune.finished", "Ritual concluído com sucesso: Criar Sigilo de Bune.");
        add("ritual.ae2.craft_sigil_bune.interrupted", "Interrupção no ritual: Criar Sigilo de Bune.");
        add("ritual.ae2.craft_sigil_bune.conditions", "Nem todas as condições deste ritual foram cumpridas.");
        add("ritual.ae2.craft_sigil_glasya_labolas.started",
                "Iniciando o ritual: Criar Sigilo de Glasya-Labolas.");
        add("ritual.ae2.craft_sigil_glasya_labolas.finished",
                "Ritual concluído com sucesso: Criar Sigilo de Glasya-Labolas.");
        add("ritual.ae2.craft_sigil_glasya_labolas.interrupted",
                "Interrupção no ritual: Criar Sigilo de Glasya-Labolas.");
        add("ritual.ae2.craft_sigil_glasya_labolas.conditions",
                "Nem todas as condições deste ritual foram cumpridas.");
        add("ritual.ae2.craft_sigil_marbas.started", "Iniciando o ritual: Criar Sigilo de Marbas.");
        add("ritual.ae2.craft_sigil_marbas.finished",
                "Ritual concluído com sucesso: Criar Sigilo de Marbas.");
        add("ritual.ae2.craft_sigil_marbas.interrupted", "Interrupção no ritual: Criar Sigilo de Marbas.");
        add("ritual.ae2.craft_sigil_marbas.conditions",
                "Nem todas as condições deste ritual foram cumpridas.");
        add("ritual.ae2.craft_ethereal_cable.started", "Iniciando o ritual: Criar Cabo ME Etéreo.");
        add("ritual.ae2.craft_ethereal_cable.finished",
                "Ritual concluído com sucesso: Criar Cabo ME Etéreo.");
        add("ritual.ae2.craft_ethereal_cable.interrupted", "Interrupção no ritual: Criar Cabo ME Etéreo.");
        add("ritual.ae2.craft_ethereal_cable.conditions",
                "Nem todas as condições deste ritual foram cumpridas.");
        add("ritual.ae2.craft_ethereal_cable_dense.started",
                "Iniciando o ritual: Criar Cabo ME Etéreo Denso.");
        add("ritual.ae2.craft_ethereal_cable_dense.finished",
                "Ritual concluído com sucesso: Criar Cabo ME Etéreo Denso.");
        add("ritual.ae2.craft_ethereal_cable_dense.interrupted",
                "Interrupção no ritual: Criar Cabo ME Etéreo Denso.");
        add("ritual.ae2.craft_ethereal_cable_dense.conditions",
                "Nem todas as condições deste ritual foram cumpridas.");
        add("gui.ae2.occultism.AscensionTitle", "%s (%s)");
        add("gui.ae2.occultism.AscensionTier", "Espírito vinculado: %s");
        add("gui.ae2.occultism.AscensionDone", "%s agora tem o poder de um %s");
        add("gui.ae2.occultism.AscensionAlready", "Já tem o poder de um %s");
        add("gui.ae2.occultism.AscensionNeedsPrevious", "Primeiro precisa do selo do %s");
        add("gui.ae2.occultism.SealEffect", "Eleva uma máquina de %s a %s");
        add("gui.ae2.occultism.SealHint",
                "Clique com o botão direito em um Altar de Almas, Invocador ou Guardião de Lâmpadas");
        add("gui.ae2.occultism.SummonerProblemSeal", "Isto precisa do selo do %s");
        add("gui.ae2.occultism.SummonerAnchorSeal", "As âncoras precisam do selo do %s");
        add("gui.ae2.occultism.WardenModeSeal", "Para escolher a melhor lâmpada precisa do selo do %s");
        add("gui.ae2.occultism.DemonPaimon", "Paimon");
        add("gui.ae2.occultism.DemonBelial", "Belial");
        add("gui.ae2.occultism.DemonZagan", "Zagan");
        add("gui.ae2.occultism.DemonBune", "Bune");
        add("gui.ae2.occultism.DemonGlasya", "Glasya-Labolas");
        add("gui.ae2.occultism.DemonMarbas", "Marbas");
        add("gui.ae2.occultism.DemonPaimonBoon", "Fabrica todas as receitas da bancada sem padrões");
        add("gui.ae2.occultism.DemonBelialBoon", "A rede tem canais infinitos");
        add("gui.ae2.occultism.DemonZaganBoon",
                "O minério bruto que entra na rede é fundido e rende o dobro");
        add("gui.ae2.occultism.DemonBuneBoon", "Um cofre para qualquer quantidade de qualquer coisa");
        add("gui.ae2.occultism.DemonGlasyaBoon",
                "Os Altares de Almas alcançam mais longe, dão o dobro de almas e não gastam energia");
        add("gui.ae2.occultism.DemonMarbasBoon",
                "As máquinas ao lado dos provedores de padrões trabalham duas vezes mais rápido");
        add("gui.ae2.occultism.RankPresident", "Presidente do Inferno");
        add("gui.ae2.occultism.RankDuke", "Duque do Inferno");
        add("gui.ae2.occultism.RankKing", "Rei do Inferno");
        add("gui.ae2.occultism.ConclaveSummon", "Invocar");
        add("gui.ae2.occultism.ConclaveDismiss", "Dispensar");
        add("gui.ae2.occultism.ConclaveTakeSigil", "Tirar sigilo");
        add("gui.ae2.occultism.ConclaveNoSigil", "Clique com o botão direito no trono com um sigilo");
        add("gui.ae2.occultism.ConclaveProblemFloor", "Ao piso de %s×%s blocos faltam %s pedras do conclave");
        add("gui.ae2.occultism.ConclaveProblemColumns",
                "Faltam %s de %s colunas (%s pilares do conclave com uma vela em cima)");
        add("gui.ae2.occultism.ConclaveProblemDuplicate", "%s já serve a esta rede");
        add("gui.ae2.occultism.ConclaveProblemKings", "Esta rede não pode ter mais reis");
        add("gui.ae2.occultism.ConclaveProblemLesser", "Esta rede não pode ter mais duques e presidentes");
        add("gui.ae2.occultism.ConclaveProblemSacrifice", "A rede não tem todo o sacrifício");
        add("gui.ae2.occultism.ConclaveEndedSigil", "O pacto terminou: o sigilo foi tirado");
        add("gui.ae2.occultism.ConclaveEndedAltar", "O pacto terminou: o altar está quebrado");
        add("gui.ae2.occultism.ConclaveEndedTribute",
                "%s foi embora sem tributo: %s almas de %s, ou %s de suas outras criaturas");
        add("gui.ae2.occultism.ConclaveTribute", "Em %s s toma %s almas de %s");
        add("gui.ae2.occultism.ConclaveTributeTheme", "Sem elas, %s almas de: %s");
        add("gui.ae2.occultism.ConclaveWorkshop", "Máquinas aceleradas: %s");
        add("gui.ae2.occultism.ConclaveVaultTypes", "Tipos no cofre: %s");
        add("gui.ae2.occultism.ConclaveVault", "Cofre de Bune");
        add("gui.ae2.occultism.ConclaveCrucible", "Cadinho de Zagan");
        add("gui.ae2.occultism.ConclaveKeepsVault", "Guarda o cofre de Bune");

        // Geode, recipe viewers, book and advancements of Occultism
        add("block.ae2.spirit_geode", "Geodo Espiritual");
        add("block.ae2.small_spirit_quartz_bud", "Broto de Quartzo Espiritual Pequeno");
        add("block.ae2.medium_spirit_quartz_bud", "Broto de Quartzo Espiritual Médio");
        add("block.ae2.large_spirit_quartz_bud", "Broto de Quartzo Espiritual Grande");
        add("block.ae2.spirit_quartz_cluster", "Aglomerado de Quartzo Espiritual");
        add("gui.ae2.occultism.GeodeHint",
                "Faz crescer Quartzo Espiritual enquanto houver fogo espiritual a até %s blocos");
        add("gui.ae2.occultism.ViewerCategory", "Linhas de rituais");
        add("gui.ae2.occultism.ViewerTitle", "%s %s/%s: %s");
        add("gui.ae2.occultism.ViewerMinTier", "Câmara: %s ou melhor");
        add("gui.ae2.occultism.ViewerAnyChamber", "Qualquer câmara serve");
        add("gui.ae2.occultism.ViewerRituals", "Desbloqueia %s rituais:");
        add("gui.ae2.occultism.ViewerRitualsMore", "%s rituais (%s não aparecem):");
        add("gui.ae2.occultism.ViewerNoRituals", "Não desbloqueia rituais");
        add("gui.ae2.occultism.ViewerGlyphs", "%s glifos");
        add("gui.ae2.occultism.ViewerItems", "%s itens");
        add("gui.ae2.occultism.ViewerAtChamber", "Na Câmara de Rituais");
        add("gui.ae2.occultism.ViewerAtSummoner", "No Invocador");
        add("gui.ae2.occultism.ViewerNotListed", "Nenhuma Câmara de Rituais da rede sabe fazer este ritual");
        add("gui.ae2.occultism.ViewerNotReady", "Faltam ingredientes na rede");
        add("book.ae2.spirits.name", "Applied Energistics 2");
        add("book.ae2.spirits.intro.page0.text",
                "Occultism e a rede ME do Applied Energistics 2 trabalham juntos: os rituais viram padrões, as almas viram um recurso da rede e os espíritos trabalham para ela.\\\n\\\nOs passos são os do Occultism: [#](AA00AA)Foliot[#](), [#](AA00AA)Djinni[#](), [#](AA00AA)Afrit[#]() e [#](AA00AA)Marid[#](). Cada entrada abre depois que você lê a anterior.");
        add("book.ae2.spirits.intro.page1.title", "Mais detalhes");
        add("book.ae2.spirits.intro.page1.text",
                "Este livro mostra o caminho e os rituais. Como cada máquina funciona está no guia do AE2: segure **G** sobre o item.\\\n\\\nOs rituais usam círculos próprios, desenhados com **Giz de Anima** e os gizes do Occultism. Uma **Câmara de Rituais** que conheça a linha Anima também pode fabricá-los, mas as infusões são sempre feitas à mão.");
        add("book.ae2.spirits.foliot.text",
                "Tudo começa com o [Quartzo Espiritual](entry://ae2/spirit_quartz):\n\n- **Câmara de Rituais**: um pequeno pentáculo que faz rituais como padrões. O espírito dela limita quais.\n- **Células de Almas de Criaturas** de 1k e 4k.\n- **Terminal de Rituais**: mostra as câmaras e os Invocadores da rede.\n\nO quartzo também faz o [Giz de Anima](entry://ae2/anima_chalk).");
        add("book.ae2.spirits.djinni.text",
                "Agora as almas entram na rede:\n\n- **Altar de Almas**: colhe as almas das criaturas que morrem por perto.\n- **Designador de Almas** e **Invocador**.\n\nEste passo precisa de [Liga de Anima](entry://ae2/anima_alloy), para os Processadores de Anima. Depois vêm o [selo do Djinni](entry://ae2/ascension_seal_djinni) e as primeiras infusões.");
        add("book.ae2.spirits.afrit.text",
                "Com a essência de um Afrit você pode fazer:\n\n- A **Âncora de Invocação** e o **Guardião de Lâmpadas**.\n- O cartão **Celeridade**.\n\nO [selo do Afrit](entry://ae2/ascension_seal_afrit) eleva suas máquinas mais um passo.");
        add("book.ae2.spirits.marid.text",
                "O último passo precisa da essência de um Marid. Ele dá o cartão **Epifania**, para rituais instantâneos, e o [Latão Salomônico](entry://ae2/solomonic_brass).\\\n\\\nO latão é para o [selo do Marid](entry://ae2/ascension_seal_marid) e o [Conclave](entry://ae2/conclave).");
        add("book.ae2.spirits.spirit_quartz.text",
                "Jogue Quartzo Certus Carregado no [fogo espiritual](entry://getting_started/spirit_fire). Quartzo Certus sem carga não serve.");
        add("book.ae2.spirits.spirit_geode.text",
                "Enquanto houver fogo espiritual a até 3 blocos, cristais crescem nos lados livres como na ametista germinante. Um aglomerado completo solta Quartzo Espiritual.");
        add("book.ae2.spirits.anima_chalk.text",
                "Fabrique o giz impuro e jogue-o no fogo espiritual. Ele desenha os círculos destes rituais e se gasta como os outros gizes.");
        add("book.ae2.spirits.anima_alloy.text",
                "O ritual sacrifica uma criatura. Em uma Câmara de Rituais, a alma dela vem da rede.");
        add("book.ae2.spirits.anima_press.text",
                "Para o Inscritor. Um bloco de ferro a copia, como nas outras prensas.\\\n\\\nO **Processador de Anima** faz parte de quase tudo daqui em diante.");
        add("book.ae2.spirits.seals.text",
                "O Altar de Almas, o Invocador e o Guardião de Lâmpadas começam com um Foliot. Clique com o botão direito em um deles com os selos do Djinni, do Afrit e do Marid, nessa ordem, para elevá-lo. Ele mantém o poder quando é quebrado.");
        add("book.ae2.spirits.solomonic_brass.text",
                "O sacrifício é um invocador, vingador, devastador ou piglin bárbaro. Em uma Câmara de Rituais, a alma dele vem da rede.");
        add("book.ae2.spirits.soul_aegis.text",
                "Quando você ia morrer, ela gasta almas da rede vinculada para salvar você e depois descansa.\\\n\\\nVincule-a agachando e clicando com o botão direito em uma máquina da rede.");
        add("book.ae2.spirits.spirit_mill.page0.text",
                "Tritura com as receitas do Occultism, muito mais rápido que o espírito sozinho. Pega da rede o que o filtro pede e devolve o que faz.");
        add("book.ae2.spirits.spirit_mill.page1.title", "O espírito");
        add("book.ae2.spirits.spirit_mill.page1.text",
                "As quatro máquinas espirituais começam vazias. Clique com o botão direito em um espírito domesticado com uma na mão para capturá-lo: um espírito melhor trabalha mais rápido.\\\n\\\nAgache e clique com o botão direito na máquina colocada para soltá-lo.\\\n\\\nMáquinas que se tocam passam adiante o que fazem.");
        add("book.ae2.spirits.spirit_furnace.text",
                "Funde sem combustível. Ao lado de um [Moinho Espiritual](entry://ae2/spirit_mill), pega os pós que o moinho faz.");
        add("book.ae2.spirits.spirit_crystallizer.text",
                "Transforma pós em gemas, com as receitas dos espíritos cristalizadores do Occultism.");
        add("book.ae2.spirits.spirit_trader.text",
                "Faz as trocas do espírito que está dentro. Só serve um espírito com trabalho de mercador.");
        add("book.ae2.spirits.ethereal_cable.text",
                "Um cabo que só quem tem o Terceiro Olho vê e toca. A cor mostra se a rede está on-line, cheia ou off-line.");
        add("book.ae2.spirits.conclave.name", "Conclave");
        add("book.ae2.spirits.conclave.page0.text",
                "Um trono sobre um altar de Pedras e Pilares do Conclave chama um demônio, em troca de um sacrifício e um tributo de almas.\\\n\\\nTrês são reis. Eles precisam do altar maior:\n\n- **Paimon** fabrica sem padrões.\n- **Belial** dá canais infinitos.\n- **Zagan** dobra o minério bruto.");
        add("book.ae2.spirits.conclave.page1.title", "Duques e Presidentes");
        add("book.ae2.spirits.conclave.page1.text",
                "O altar menor basta para eles:\n\n- **Bune** tem um cofre sem limites.\n- **Glasya-Labolas** melhora os Altares de Almas.\n- **Marbas** acelera as máquinas ao lado dos Provedores de Padrões.");
        add("book.ae2.spirits.conclave.page2.title", "O tributo");
        add("book.ae2.spirits.conclave.page2.text",
                "De tempos em tempos o demônio pega almas da rede. O trono mostra qual criatura ele quer em seguida. Sem elas, ele pega mais almas das suas outras criaturas, e sem essas vai embora.");
        add("book.ae2.spirits.sigils.name", "Sigilos");
        add("book.ae2.spirits.sigils.text",
                "O sigilo no trono diz qual demônio vem. Cada um precisa de um sacrifício, como o Latão Salomônico.");
        add("advancements.ae2.occultism.root", "Espíritos na Rede");
        add("advancements.ae2.occultism.root.desc", "Applied Energistics 2 encontra o Occultism");
        add("advancements.ae2.occultism.spirit_quartz", "Brasas Frias");
        add("advancements.ae2.occultism.spirit_quartz.desc",
                "Jogue Quartzo Certus Carregado no fogo espiritual");
        add("advancements.ae2.occultism.soul_reliquary", "A Colheita Começa");
        add("advancements.ae2.occultism.soul_reliquary.desc", "Faça um Altar de Almas");
        add("advancements.ae2.occultism.anima_alloy", "Metal com Alma");
        add("advancements.ae2.occultism.anima_alloy.desc", "Faça Liga de Anima em um ritual");
        add("advancements.ae2.occultism.anima_processor", "Com Vontade Própria");
        add("advancements.ae2.occultism.anima_processor.desc", "Faça um Processador de Anima");
        add("advancements.ae2.occultism.summoner", "Quem Chama É Atendido");
        add("advancements.ae2.occultism.summoner.desc", "Faça um Invocador");
        add("advancements.ae2.occultism.ascension", "Ascensão");
        add("advancements.ae2.occultism.ascension.desc", "Faça um Selo de Ascensão");
        add("advancements.ae2.occultism.afrit", "Fogo Domado");
        add("advancements.ae2.occultism.afrit.desc", "Consiga a essência de um Afrit");
        add("advancements.ae2.occultism.summon_anchor", "Portas por Toda Parte");
        add("advancements.ae2.occultism.summon_anchor.desc", "Faça uma Âncora de Invocação");
        add("advancements.ae2.occultism.marid", "Das Profundezas");
        add("advancements.ae2.occultism.marid.desc", "Consiga a essência de um Marid");
        add("advancements.ae2.occultism.mob_soul_cell", "Um Mar de Almas");
        add("advancements.ae2.occultism.mob_soul_cell.desc",
                "Faça uma Célula de Armazenamento de 64k para Almas de Criaturas");
        add("advancements.ae2.occultism.epiphany", "Em um Piscar de Olhos");
        add("advancements.ae2.occultism.epiphany.desc", "Faça o Cartão Taumatúrgico: Epifania");
        add("advancements.ae2.occultism.solomonic_brass", "O Metal do Rei");
        add("advancements.ae2.occultism.solomonic_brass.desc", "Faça Latão Salomônico");
        add("advancements.ae2.occultism.ascension_marid", "Selado pelo Mar");
        add("advancements.ae2.occultism.ascension_marid.desc", "Faça o selo do Marid");
        add("advancements.ae2.occultism.conclave", "O Assento Vazio");
        add("advancements.ae2.occultism.conclave.desc", "Faça um Trono do Conclave");

        // ME connectors for storage mods
        add("block.ae2.me_toms_storage_connector", "Conector ME do Tom's Storage");
        add("block.ae2.me_sophisticated_storage_connector", "Conector ME do Sophisticated Storage");
        add("block.ae2.me_sophisticated_backpack_connector", "Conector ME do Sophisticated Backpacks");
        add("block.ae2.me_functional_storage_connector", "Conector ME do Functional Storage");
        add("gui.ae2.inventory_connector.Tooltip",
                "Monta o armazenamento de %s ao redor como armazenamento ME. Precisa de um canal.");
        add("gui.ae2.inventory_connector.Usage",
                "Espaços usados: %s/%s, inventários: %s, tipos de itens: %s");
        add("gui.ae2.inventory_connector.UsageOffline", "Desconectado, sem energia ou canal");
        add("gui.ae2.inventory_connector.Duplicates", "%s ignorados, já conectados em outro lugar");

        // Assemblers for Re:Avaritia and Extended Crafting
        add("block.ae2.assembler_sculk_table", "Montador Molecular da Mesa de Sculk");
        add("block.ae2.assembler_nether_table", "Montador Molecular da Mesa do Nether");
        add("block.ae2.assembler_end_table", "Montador Molecular da Mesa do End");
        add("block.ae2.assembler_extreme_table", "Montador Molecular da Mesa Extrema");
        add("block.ae2.assembler_neutron_compressor", "Montador Molecular do Compressor de Nêutrons");
        add("block.ae2.assembler_basic_table", "Montador Molecular da Mesa Básica");
        add("block.ae2.assembler_advanced_table", "Montador Molecular da Mesa Avançada");
        add("block.ae2.assembler_elite_table", "Montador Molecular da Mesa de Elite");
        add("block.ae2.assembler_ultimate_table", "Montador Molecular da Mesa Suprema");
        add("block.ae2.assembler_ender_crafter", "Montador Molecular do Fabricador de Ender");
        add("block.ae2.assembler_flux_crafter", "Montador Molecular do Fabricador de Fluxo");
        add("block.ae2.assembler_quantum_compressor", "Montador Molecular do Compressor Quântico");
        add("block.ae2.assembler_combination_crafter", "Montador Molecular do Núcleo de Combinação");
        add("gui.ae2.crafting_assembler.UsePatterns", "Use padrões de processamento");
        add("gui.ae2.crafting_assembler.PutCatalyst", "Coloque o catalisador em cima");
        add("gui.ae2.crafting_assembler.UpgradeGroup", "Montadores para outros mods");

        // Agriculture, with Mystical Agriculture
        add("block.ae2.crop_assembly_chamber", "Câmara de Montagem de Plantações");
        add("block.ae2.biomaterial_synthesis_chamber", "Câmara de Síntese de Biomateriais");
        add("item.ae2.amplification_card", "Cartão de Amplificação");
        add("item.ae2.yield_synthesis_card", "Cartão de Rendimento de Síntese");
        add("item.ae2.milk_protein", "Proteína do Leite");
        add("item.ae2.fungus_mixture", "Mistura de Fungos");
        add("gui.ae2.agriculture.StatusIdle", "Inativa");
        add("gui.ae2.agriculture.StatusWorking", "Trabalhando");
        add("gui.ae2.agriculture.StatusMissing", "Falta energia ou água");
        add("gui.ae2.agriculture.WaterCost", "Água: 1 balde por ciclo");
        add("gui.ae2.agriculture.PowerCost", "Energia: 200 AE por ciclo");
        add("gui.ae2.agriculture.WaterTank", "Tanque: %s/200 b");
        add("gui.ae2.agriculture.StorageMode", "Modo de armazenamento");
        add("gui.ae2.agriculture.StoreInNetwork", "Os produtos vão para a rede ME");
        add("gui.ae2.agriculture.PushToSides",
                "Os produtos só vão para os lados escolhidos; o que não couber se perde");
        add("gui.ae2.agriculture.OutputSides", "Lados de saída");
        add("gui.ae2.agriculture.OpenOutputSides", "Escolher lados de saída");
        add("gui.ae2.agriculture.ClearOutputSides", "Limpar");
        add("gui.ae2.agriculture.SideEnabled", "%s: ativado");
        add("gui.ae2.agriculture.SideDisabled", "%s: desativado");
        add("gui.ae2.agriculture.Front", "Frente");
        add("gui.ae2.agriculture.Back", "Trás");
        add("gui.ae2.agriculture.Top", "Cima");
        add("gui.ae2.agriculture.Bottom", "Baixo");
        add("gui.ae2.agriculture.Left", "Esquerda");
        add("gui.ae2.agriculture.Right", "Direita");
        add("gui.ae2.agriculture.CropCategory", "Câmara de Montagem de Plantações");
        add("gui.ae2.agriculture.BiomaterialCategory", "Câmara de Síntese de Biomateriais");
        add("gui.ae2.agriculture.NotConsumed", "A entrada não é consumida");
        add("gui.ae2.agriculture.DropsAreExamples", "Os produtos da plantação são exemplos");

        // Create
        add("item.ae2.incomplete_calculation_processor", "Processador de Cálculo Incompleto");
        add("item.ae2.incomplete_engineering_processor", "Processador de Engenharia Incompleto");
        add("item.ae2.incomplete_logic_processor", "Processador Lógico Incompleto");
        add("item.ae2.incomplete_basic_card", "Cartão Básico Incompleto");
        add("item.ae2.incomplete_advanced_card", "Cartão Avançado Incompleto");
        add("item.ae2.incomplete_cell_component_1k", "Componente de Armazenamento de 1k Incompleto");
        add("item.ae2.incomplete_cell_component_4k", "Componente de Armazenamento de 4k Incompleto");
        add("item.ae2.incomplete_cell_component_16k", "Componente de Armazenamento de 16k Incompleto");
        add("item.ae2.incomplete_cell_component_64k", "Componente de Armazenamento de 64k Incompleto");
        add("item.ae2.incomplete_cell_component_256k", "Componente de Armazenamento de 256k Incompleto");
        add("item.ae2.incomplete_spatial_cell_component_2", "Componente Espacial de 2³ Incompleto");
        add("item.ae2.incomplete_spatial_cell_component_16", "Componente Espacial de 16³ Incompleto");
        add("item.ae2.incomplete_spatial_cell_component_128", "Componente Espacial de 128³ Incompleto");
        add("item.ae2.incomplete_item_cell_housing", "Cápsula para Células de Armazenamento de Itens Incompleta");
        add("item.ae2.incomplete_fluid_cell_housing", "Cápsula para Células de Armazenamento de Fluidos Incompleta");
        add("item.ae2.incomplete_blank_pattern", "Padrão em Branco Incompleto");
        add("gui.ae2.schematicannon.TooManyMaterials", "Materiais demais para um padrão: %s (máximo %s)");

        // Oritech
        add("block.ae2.me_dock", "Doca ME");
        add("block.ae2.me_pattern_provider_addon", "Complemento Provedor de Padrões ME");
        add("block.ae2.me_interface_addon", "Complemento de Interface ME");
        add("block.ae2.me_pattern_core", "Núcleo de Padrões ME");
        add("block.ae2.me_interface_core", "Núcleo de Interface ME");
        add("gui.ae2.oritech.NotAttached", "Não está ligado a nenhuma máquina.");
        add("gui.ae2.oritech.NoDock", "Esta máquina não tem nenhuma Doca ME.");
        add("gui.ae2.oritech.DockOnline", "Doca ME online: %s complementos conectados.");
        add("gui.ae2.oritech.DockOffline", "Doca ME offline: verifique a energia e os canais da rede.");
        add("gui.ae2.oritech.AutoReturn", "Devolução Automática de Resultados");
        add("gui.ae2.oritech.AutoReturnHint", "Leva os resultados da máquina de volta para a rede.");
        add("gui.ae2.oritech.AutoReturnState", "Devolver os resultados à rede: %s");
        add("gui.ae2.oritech.On", "sim");
        add("gui.ae2.oritech.Off", "não");
        add("gui.ae2.oritech.CoreMachine", "Máquina: %s (%s, %s, %s)");
        add("gui.ae2.oritech.TooltipDock", "Conecta à rede os complementos ME de uma máquina do Oritech.");
        add("gui.ae2.oritech.TooltipPatternAddon", "Um provedor de padrões para uma máquina do Oritech.");
        add("gui.ae2.oritech.TooltipInterfaceAddon", "Uma interface para uma máquina do Oritech.");
        add("gui.ae2.oritech.TooltipCore", "Um núcleo de máquina que se conecta a uma rede ME.");

        // Mekanism
        add("block.ae2.mekanistic_pattern_provider", "Provedor de Padrões Mekanístico");
        add("item.ae2.cable_mekanistic_pattern_provider", "Painel Provedor de Padrões Mekanístico");
        add("item.ae2.chemical_p2p_tunnel", "Túnel P2P de Químicos");
        add("tag.item.ae2.p2p_attunements.chemical_p2p_tunnel", "Sintoniza com P2P de Químicos");
        add("key.ae2.portable_chemical_cell", "Abrir Célula Portátil para Químicos");
        add("gui.ae2.chemical.Chemicals", "Químicos");
        add("gui.ae2.chemical.QioFrequency", "Frequência QIO (%s)");
        add("gui.ae2.chemical.PatternFacesTab", "Padrão Mekanístico");
        add("gui.ae2.chemical.PatternFacesTabHint",
                "Padrão de processamento em que você escolhe por qual face entra cada ingrediente. É usado pelo Provedor de Padrões Mekanístico.");
        add("gui.ae2.chemical.InsertionFace", "Face de entrada: %s");
        add("gui.ae2.chemical.InsertionFaceHint", "Clique: próxima face. Clique direito: face anterior.");
        add("gui.ae2.chemical.FaceAny", "A que dá para o provedor");
        add("gui.ae2.chemical.FaceDown", "Baixo");
        add("gui.ae2.chemical.FaceUp", "Cima");
        add("gui.ae2.chemical.FaceNorth", "Norte");
        add("gui.ae2.chemical.FaceSouth", "Sul");
        add("gui.ae2.chemical.FaceWest", "Oeste");
        add("gui.ae2.chemical.FaceEast", "Leste");
        add("item.ae2.chemical_cell_housing",
                "Cápsula para Células de Armazenamento de Químicos (1k-256k)");
        add("item.ae2.chemical_cell_housing_m",
                "Cápsula para Células de Armazenamento de Químicos (1M-256M)");
        add("item.ae2.chemical_cell_housing_b",
                "Cápsula para Células de Armazenamento de Químicos (1B-256B)");
        add("item.ae2.chemical_cell_housing_t",
                "Cápsula para Células de Armazenamento de Químicos (1T-256T)");
        add("item.ae2.chemical_cell_housing_q",
                "Cápsula para Células de Armazenamento de Químicos (1Q-256Q)");
        add("item.ae2.chemical_storage_cell_1k", "Célula de Armazenamento de 1k para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_1k",
                "Célula de Armazenamento Sem Tipos de 1k para Químicos");
        add("item.ae2.portable_chemical_cell_1k", "Célula de Armazenamento Portátil de 1k para Químicos");
        add("item.ae2.chemical_storage_cell_4k", "Célula de Armazenamento de 4k para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_4k",
                "Célula de Armazenamento Sem Tipos de 4k para Químicos");
        add("item.ae2.portable_chemical_cell_4k", "Célula de Armazenamento Portátil de 4k para Químicos");
        add("item.ae2.chemical_storage_cell_16k", "Célula de Armazenamento de 16k para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_16k",
                "Célula de Armazenamento Sem Tipos de 16k para Químicos");
        add("item.ae2.portable_chemical_cell_16k",
                "Célula de Armazenamento Portátil de 16k para Químicos");
        add("item.ae2.chemical_storage_cell_64k", "Célula de Armazenamento de 64k para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_64k",
                "Célula de Armazenamento Sem Tipos de 64k para Químicos");
        add("item.ae2.portable_chemical_cell_64k",
                "Célula de Armazenamento Portátil de 64k para Químicos");
        add("item.ae2.chemical_storage_cell_256k", "Célula de Armazenamento de 256k para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_256k",
                "Célula de Armazenamento Sem Tipos de 256k para Químicos");
        add("item.ae2.portable_chemical_cell_256k",
                "Célula de Armazenamento Portátil de 256k para Químicos");
        add("item.ae2.chemical_storage_cell_1m", "Célula de Armazenamento de 1M para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_1m",
                "Célula de Armazenamento Sem Tipos de 1M para Químicos");
        add("item.ae2.portable_chemical_cell_1m", "Célula de Armazenamento Portátil de 1M para Químicos");
        add("item.ae2.chemical_storage_cell_4m", "Célula de Armazenamento de 4M para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_4m",
                "Célula de Armazenamento Sem Tipos de 4M para Químicos");
        add("item.ae2.portable_chemical_cell_4m", "Célula de Armazenamento Portátil de 4M para Químicos");
        add("item.ae2.chemical_storage_cell_16m", "Célula de Armazenamento de 16M para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_16m",
                "Célula de Armazenamento Sem Tipos de 16M para Químicos");
        add("item.ae2.portable_chemical_cell_16m",
                "Célula de Armazenamento Portátil de 16M para Químicos");
        add("item.ae2.chemical_storage_cell_64m", "Célula de Armazenamento de 64M para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_64m",
                "Célula de Armazenamento Sem Tipos de 64M para Químicos");
        add("item.ae2.portable_chemical_cell_64m",
                "Célula de Armazenamento Portátil de 64M para Químicos");
        add("item.ae2.chemical_storage_cell_256m", "Célula de Armazenamento de 256M para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_256m",
                "Célula de Armazenamento Sem Tipos de 256M para Químicos");
        add("item.ae2.portable_chemical_cell_256m",
                "Célula de Armazenamento Portátil de 256M para Químicos");
        add("item.ae2.chemical_storage_cell_1b", "Célula de Armazenamento de 1B para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_1b",
                "Célula de Armazenamento Sem Tipos de 1B para Químicos");
        add("item.ae2.portable_chemical_cell_1b", "Célula de Armazenamento Portátil de 1B para Químicos");
        add("item.ae2.chemical_storage_cell_4b", "Célula de Armazenamento de 4B para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_4b",
                "Célula de Armazenamento Sem Tipos de 4B para Químicos");
        add("item.ae2.portable_chemical_cell_4b", "Célula de Armazenamento Portátil de 4B para Químicos");
        add("item.ae2.chemical_storage_cell_16b", "Célula de Armazenamento de 16B para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_16b",
                "Célula de Armazenamento Sem Tipos de 16B para Químicos");
        add("item.ae2.portable_chemical_cell_16b",
                "Célula de Armazenamento Portátil de 16B para Químicos");
        add("item.ae2.chemical_storage_cell_64b", "Célula de Armazenamento de 64B para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_64b",
                "Célula de Armazenamento Sem Tipos de 64B para Químicos");
        add("item.ae2.portable_chemical_cell_64b",
                "Célula de Armazenamento Portátil de 64B para Químicos");
        add("item.ae2.chemical_storage_cell_256b", "Célula de Armazenamento de 256B para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_256b",
                "Célula de Armazenamento Sem Tipos de 256B para Químicos");
        add("item.ae2.portable_chemical_cell_256b",
                "Célula de Armazenamento Portátil de 256B para Químicos");
        add("item.ae2.chemical_storage_cell_1t", "Célula de Armazenamento de 1T para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_1t",
                "Célula de Armazenamento Sem Tipos de 1T para Químicos");
        add("item.ae2.portable_chemical_cell_1t", "Célula de Armazenamento Portátil de 1T para Químicos");
        add("item.ae2.chemical_storage_cell_4t", "Célula de Armazenamento de 4T para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_4t",
                "Célula de Armazenamento Sem Tipos de 4T para Químicos");
        add("item.ae2.portable_chemical_cell_4t", "Célula de Armazenamento Portátil de 4T para Químicos");
        add("item.ae2.chemical_storage_cell_16t", "Célula de Armazenamento de 16T para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_16t",
                "Célula de Armazenamento Sem Tipos de 16T para Químicos");
        add("item.ae2.portable_chemical_cell_16t",
                "Célula de Armazenamento Portátil de 16T para Químicos");
        add("item.ae2.chemical_storage_cell_64t", "Célula de Armazenamento de 64T para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_64t",
                "Célula de Armazenamento Sem Tipos de 64T para Químicos");
        add("item.ae2.portable_chemical_cell_64t",
                "Célula de Armazenamento Portátil de 64T para Químicos");
        add("item.ae2.chemical_storage_cell_256t", "Célula de Armazenamento de 256T para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_256t",
                "Célula de Armazenamento Sem Tipos de 256T para Químicos");
        add("item.ae2.portable_chemical_cell_256t",
                "Célula de Armazenamento Portátil de 256T para Químicos");
        add("item.ae2.chemical_storage_cell_1q", "Célula de Armazenamento de 1Q para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_1q",
                "Célula de Armazenamento Sem Tipos de 1Q para Químicos");
        add("item.ae2.portable_chemical_cell_1q", "Célula de Armazenamento Portátil de 1Q para Químicos");
        add("item.ae2.chemical_storage_cell_4q", "Célula de Armazenamento de 4Q para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_4q",
                "Célula de Armazenamento Sem Tipos de 4Q para Químicos");
        add("item.ae2.portable_chemical_cell_4q", "Célula de Armazenamento Portátil de 4Q para Químicos");
        add("item.ae2.chemical_storage_cell_16q", "Célula de Armazenamento de 16Q para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_16q",
                "Célula de Armazenamento Sem Tipos de 16Q para Químicos");
        add("item.ae2.portable_chemical_cell_16q",
                "Célula de Armazenamento Portátil de 16Q para Químicos");
        add("item.ae2.chemical_storage_cell_64q", "Célula de Armazenamento de 64Q para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_64q",
                "Célula de Armazenamento Sem Tipos de 64Q para Químicos");
        add("item.ae2.portable_chemical_cell_64q",
                "Célula de Armazenamento Portátil de 64Q para Químicos");
        add("item.ae2.chemical_storage_cell_256q", "Célula de Armazenamento de 256Q para Químicos");
        add("item.ae2.typeless_chemical_storage_cell_256q",
                "Célula de Armazenamento Sem Tipos de 256Q para Químicos");
        add("item.ae2.portable_chemical_cell_256q",
                "Célula de Armazenamento Portátil de 256Q para Químicos");

        // Crystal machines, with Mekanism
        add("block.ae2.crystal_multiplier", "Multiplicador de Cristais");
        add("block.ae2.crystal_multiplier_advanced", "Multiplicador de Cristais Avançado");
        add("block.ae2.crystal_multiplier_elite", "Multiplicador de Cristais de Elite");
        add("block.ae2.crystal_multiplier_ultimate", "Multiplicador de Cristais Supremo");
        add("block.ae2.crystal_processing_machine", "Processadora de Cristais");
        add("block.ae2.crystal_processing_machine_advanced", "Processadora de Cristais Avançada");
        add("block.ae2.crystal_processing_machine_elite", "Processadora de Cristais de Elite");
        add("block.ae2.crystal_processing_machine_ultimate", "Processadora de Cristais Suprema");
        add("block.ae2.crystal_crafting_machine", "Fabricadora de Cristais");
        add("gui.ae2.multiplier.StatusIdle", "Inativa");
        add("gui.ae2.multiplier.StatusWorking", "Trabalhando");
        add("gui.ae2.multiplier.StatusNoPower", "Sem energia");
        add("gui.ae2.multiplier.StatusOutputFull", "A saída está cheia");
        add("gui.ae2.multiplier.StatusNeedSeeds", "Precisa de %s cristais");
        add("gui.ae2.multiplier.StatusRedstone", "Parada pela redstone");
        add("gui.ae2.multiplier.Lanes", "Linhas em paralelo: %s");
        add("gui.ae2.multiplier.PowerDraw", "Energia: %s AE/t");
        add("gui.ae2.multiplier.Progress", "Progresso: %s%%");
        add("gui.ae2.multiplier.Seeds", "Sementes");
        add("gui.ae2.multiplier.StorageMode", "Modo de armazenamento");
        add("gui.ae2.multiplier.StoreInNetwork", "Os produtos vão para a rede ME");
        add("gui.ae2.multiplier.PushToSides", "Os produtos vão para os inventários ao lado");
        add("gui.ae2.multiplier.RecipeLock", "Bloqueio de receita");
        add("gui.ae2.multiplier.RecipeLocked", "Só fabrica a receita bloqueada");
        add("gui.ae2.multiplier.RecipeUnlocked", "Fabrica o que houver na grade");
        add("gui.ae2.multiplier.AutoInput", "Entrada automática");
        add("gui.ae2.multiplier.AutoInputOn", "Pega ingredientes dos inventários ao lado");
        add("gui.ae2.multiplier.AutoInputOff", "Desativada");
        add("gui.ae2.multiplier.SlotLimit", "Itens por slot: %s");
        add("gui.ae2.multiplier.UpgradeGroupMultiplier", "Multiplicadores de Cristais");
        add("gui.ae2.multiplier.UpgradeGroupProcessing", "Processadoras de Cristais");
        add("gui.ae2.multiplier.MultiplicationCategory", "Multiplicação de Cristais");
        add("gui.ae2.multiplier.ProcessingCategory", "Processamento de Cristais");
        add("gui.ae2.multiplier.SeedNotConsumed", "A semente não é consumida");
        add("gui.ae2.multiplier.PerLane", "%s cristais por linha");
        add("gui.ae2.multiplier.RecipeCost", "%s FE/t, %s ticks");

        // Draconic Evolution
        add("block.ae2.draconic_pattern_provider", "Provedor de Padrões Dracônico");
        add("item.ae2.cable_draconic_pattern_provider", "Painel Provedor de Padrões Dracônico");

        // Astral Sorcery
        add("item.ae2.starlight_acceleration_card", "Cartão de Aceleração Estelar");
        add("tooltip.ae2.astral.acceleration.speed",
                "Dobra a velocidade da máquina. Até dois cartões por máquina.");
        add("tooltip.ae2.astral.acceleration.use",
                "Coloque em um espaço de melhoria ou use em uma máquina.");
        add("tooltip.ae2.astral.acceleration.layout", "Cartões de Aceleração Estelar %s/%s  ·  ×%s");
        add("tooltip.ae2.astral.acceleration.clear",
                "Espaços vazios. Colar remove todos os Cartões de Aceleração Estelar.");
        add("gui.ae2.astral.upgrade.slot", "Espaço de melhoria estelar");
        add("gui.ae2.astral.upgrade.insert", "Insira um Cartão de Aceleração Estelar");
        add("gui.ae2.astral.upgrade.speed", "Velocidade atual ×%s");
        add("gui.ae2.astral.upgrade.title", "Aceleração estelar");
        add("item.ae2.starlight_p2p_tunnel", "Túnel P2P de Luz Estelar");
        add("block.ae2.me_tree_beacon", "Sinalizador de Árvores ME");
        add("block.ae2.me_starlight_infuser", "Infusor de Luz Estelar ME");
        add("block.ae2.me_lumen_crystallizer", "Cristalizador de Lúmen ME");
        add("item.ae2.me_lumen_crystallizer", "Cristalizador de Lúmen ME");
        add("item.ae2.me_lumen_crystal_collector", "Plano Coletor de Cristais de Lúmen ME");
        add("message.ae2.astral.crystallizer.supplied", "Fornecido: %s (1).");
        add("message.ae2.astral.crystallizer.supply_hint",
                "Clique com o botão direito de novo para fornecer um catalisador.");
        add("message.ae2.astral.crystallizer.marked", "Cristalização de %s marcada com o catalisador: %s");
        add("message.ae2.astral.crystallizer.cleared",
                "Marca de cristalização removida. O cristal existente terminará de crescer.");
        add("message.ae2.astral.crystallizer.catalyst",
                "Catalisador marcado: %s. Agache e clique com o botão direito de mão vazia para remover.");
        add("block.ae2.iridescent_attunement_altar", "Altar de Sintonização Iridescente");
        add("observer_provider.ae2.iridescent_attunement_altar", "Altar de Sintonização Iridescente");
        add("block.ae2.constellation_relay", "Relé de Constelação");
        add("ae2.astral.configuration.attunementTicks", "Duração do Relé de Constelação");
        add("ae2.astral.configuration.attunementLumenPerCraft",
                "Custo do Altar de Sintonização Iridescente (Lm)");
        add("ae2.astral.configuration.attunementLumenPerCraft.tooltip",
                "Lúmen prismático consumido ao concluir uma sintonização que usou lúmen. Padrão: 50 Lm. Pausa se não houver o bastante; não custa nada se os requisitos de constelação e céu forem cumpridos o tempo todo.");
        add("ae2.astral.configuration.lumenConsumption", "Consumo de Lúmen");
        add("ae2.astral.configuration.lumenConsumption.button", "Editar custos");
        add("ae2.astral.configuration.lumenConsumption.tooltip",
                "Lúmen consumido por operação ou sintonização concluída, em Lm.");
        add("ae2.astral.configuration.autoChiselLumenPerCraft",
                "Custo do Cinzel de Metal Estelar Automático (Lm)");
        add("ae2.astral.configuration.autoChiselLumenPerCraft.tooltip",
                "Lúmen Evorsio consumido ao concluir uma operação, tanto no modo de inventário quanto no de itens largados. Padrão: 25 Lm. Pausa se não houver o bastante.");
        add("ae2.astral.configuration.processing", "Tempos de processamento das máquinas");
        add("ae2.astral.configuration.processing.button", "Editar tempos");
        add("ae2.astral.configuration.processing.tooltip",
                "Tempo de processamento em ticks. 20 ticks = 1 segundo. As mudanças valem para as operações em andamento depois de salvar.");
        add("ae2.astral.configuration.autoChiselTicks", "Tempo do cinzel automático (ticks)");
        add("ae2.astral.configuration.autoChiselTicks.tooltip",
                "Tempo por operação nos modos de inventário e de itens largados. Padrão: 40 ticks (2 segundos).");
        add("ae2.astral.configuration.transmutationFocalTicks", "Tempo com luz estelar focal (ticks)");
        add("ae2.astral.configuration.transmutationFocalTicks.tooltip",
                "Tempo de transmutação com a luz não focada de um ponto focal, direta ou por P2P. Padrão: 1200 ticks (60 segundos).");
        add("ae2.astral.configuration.transmutationStarlightTicks", "Tempo com luz estelar focada (ticks)");
        add("ae2.astral.configuration.transmutationStarlightTicks.tooltip",
                "Tempo de transmutação com a luz focada de cristal ou lente, inclusive por P2P. A luz focada que corresponder tem prioridade sobre a focal. Padrão: 200 ticks (10 segundos).");
        add("ae2.astral.configuration.transmutationOverclockTicks", "Tempo com sobrecarga de lúmen (ticks)");
        add("ae2.astral.configuration.transmutationOverclockTicks.tooltip",
                "Tempo de transmutação após pagar 5 Lm de Aion pela sobrecarga. Padrão: 20 ticks (1 segundo). Sem lúmen suficiente, vale o tempo da fonte de luz atual.");
        add("block.ae2.me_lumen_alchemy_array", "Matriz Alquímica de Lúmen ME");
        add("gui.ae2.astral.alchemy_array.network_offline",
                "ME desconectado. Matrizes próximas podem fornecer lúmen. Forneça luz estelar líquida e um catalisador no local.");
        add("block.ae2.me_celestial_gateway", "Portal Celestial ME");
        add("block.ae2.spatial_return_portal", "Portal de Retorno Espacial");
        add("gui.ae2.astral.gateway.use_star", "Use as estrelas do portal para viajar");
        add("gui.ae2.astral.gateway.requirements",
                "Insira uma célula de armazenamento espacial. Cada dimensão deve passar de 5 blocos. Células não formatadas são formatadas sozinhas.");
        add("gui.ae2.astral.gateway.progress", "Formatando: %s%%");
        add("gui.ae2.astral.gateway.ready", "Portal ativo");
        add("gui.ae2.astral.gateway.inactive", "Falta estrutura ou céu");
        add("gui.ae2.astral.gateway.size", "Cada lado, mais de 5 blocos");
        add("message.ae2.astral.gateway.inactive",
                "Complete a estrutura do portal e cumpra primeiro os requisitos de céu.");
        add("message.ae2.astral.gateway.size", "Cada dimensão espacial deve ser maior que 5 blocos.");
        add("message.ae2.astral.gateway.formatting", "A célula ainda está sendo formatada.");
        add("message.ae2.astral.gateway.invalid",
                "Esta célula não tem um lote espacial válido. Insira uma célula não formatada para formatá-la.");
        add("message.ae2.astral.gateway.blocked",
                "Não há um ponto de chegada seguro. Deixe espaço livre acima de um piso sólido.");
        add("message.ae2.astral.gateway.no_return",
                "Este portal de retorno não tem nenhuma entrada disponível.");
        add("item.ae2.constellation_core", "Núcleo de Constelação");
        add("block.ae2.auto_starmetal_chisel", "Cinzel de Metal Estelar Automático");
        add("gui.ae2.astral.chisel.configuration", "Configurações");
        add("gui.ae2.astral.chisel.inventory", "Voltar aos espaços de itens");
        add("gui.ae2.astral.chisel.faces", "Configurar faces");
        add("gui.ae2.astral.chisel.face_controls", "Esquerdo: próximo · Direito: anterior");
        add("gui.ae2.astral.chisel.mode.hint",
                "Processa os materiais dos espaços ou os itens largados por perto.");
        add("gui.ae2.astral.chisel.round_robin.hint",
                "Ligado: troca de item largado após cada operação.\nDesligado: continua com a mesma pilha.");
        add("gui.ae2.astral.chisel.auto_input.hint",
                "Puxa materiais dos recipientes ao lado das faces de entrada.\nTubos e funis ainda podem inserir quando desligado.");
        add("gui.ae2.astral.chisel.auto_output.hint",
                "Envia os produtos aos recipientes ao lado das faces de saída.\nTubos e funis ainda podem extrair quando desligado.");
        add("gui.ae2.astral.chisel.lumen", "Evorsio: %s / %s Lm");
        add("gui.ae2.astral.chisel.processing_cost", "Por operação: %s segundos, %s Lm de Evorsio");
        add("gui.ae2.astral.chisel.face_short.up", "C");
        add("gui.ae2.astral.chisel.face_short.down", "B");
        add("gui.ae2.astral.chisel.face_short.north", "N");
        add("gui.ae2.astral.chisel.face_short.south", "S");
        add("gui.ae2.astral.chisel.face_short.east", "L");
        add("gui.ae2.astral.chisel.face_short.west", "O");
        add("gui.ae2.astral.chisel.side.input_output", "Entrada / Saída");
        add("gui.ae2.astral.chisel.side.none", "Nenhuma");
        add("gui.ae2.astral.chisel.auto_input.on", "Entrada automática: Sim");
        add("gui.ae2.astral.chisel.auto_input.off", "Entrada automática: Não");
        add("gui.ae2.astral.chisel.auto_output.on", "Saída automática: Sim");
        add("gui.ae2.astral.chisel.auto_output.off", "Saída automática: Não");
        add("gui.ae2.astral.chisel.mode.inventory", "Modo: Espaços de itens");
        add("gui.ae2.astral.chisel.mode.drops", "Modo: Itens largados");
        add("gui.ae2.astral.chisel.round_robin.on", "Revezar: Sim");
        add("gui.ae2.astral.chisel.round_robin.off", "Revezar: Não");
        add("gui.ae2.astral.chisel.status.no_output", "Nenhuma face de saída");
        add("gui.ae2.astral.chisel.status.output_blocked", "Saída bloqueada");
        add("gui.ae2.astral.chisel.input", "Item");
        add("gui.ae2.astral.chisel.side_label", "%s: %s");
        add("gui.ae2.astral.chisel.side.disabled", "Não");
        add("gui.ae2.astral.chisel.side.input", "Entrada");
        add("gui.ae2.astral.chisel.side.output", "Saída");
        add("gui.ae2.astral.chisel.direction.down", "Baixo");
        add("gui.ae2.astral.chisel.direction.up", "Cima");
        add("gui.ae2.astral.chisel.direction.north", "Norte");
        add("gui.ae2.astral.chisel.direction.south", "Sul");
        add("gui.ae2.astral.chisel.direction.west", "Oeste");
        add("gui.ae2.astral.chisel.direction.east", "Leste");
        add("gui.ae2.astral.chisel.status.idle", "Aguardando itens");
        add("gui.ae2.astral.chisel.status.unsplittable", "Não pode ser dividido mais");
        add("gui.ae2.astral.chisel.status.output_full", "São necessários dois espaços de saída vazios");
        add("gui.ae2.astral.chisel.status.no_lumen", "Evorsio insuficiente");
        add("gui.ae2.astral.chisel.status.working", "Processando");
        add("item.ae2.non_empty_annihilation_plane", "Plano de Aniquilação Não Vazio");
        add("tooltip.ae2.astral.non_empty_annihilation_plane",
                "Deixa intactos os blocos que não soltam nada. No resto, funciona como um Plano de Aniquilação.");
        add("block.ae2.altar_automation_interface", "Interface de Automação de Altar");
        add("message.ae2.astral.altar.working",
                "Trabalho do altar em %s, %s, %s: aguardando as condições de fabricação ou a conclusão");
        add("message.ae2.astral.altar.return_blocked",
                "Saída retida: aguardando espaço no Provedor de Padrões");
        add("message.ae2.astral.altar.not_found", "Nenhum altar carregado em um raio de %s blocos");
        add("message.ae2.astral.altar.ready", "Altar mais próximo: %s, %s, %s");
        add("gui.ae2.astral.wand.title", "Varinha Ressonante ME");
        add("gui.ae2.astral.wand.linked", "Rede ME vinculada");
        add("gui.ae2.astral.wand.unlinked", "Nenhuma rede ME vinculada");
        add("gui.ae2.astral.wand.items", "Usar itens do ME");
        add("gui.ae2.astral.wand.items_detail", "Desligado: usa os blocos do seu inventário");
        add("gui.ae2.astral.wand.items_hint",
                "Ligado: usa primeiro os blocos do ME e completa o que faltar com o seu inventário. Desligado: usa só o seu inventário. Fluidos e blocos recuperados continuam usando a rede ME vinculada.");
        add("gui.ae2.astral.wand.fluids", "Construir poças de fluido");
        add("gui.ae2.astral.wand.fluids_detail", "Fluido fixo: luz estelar líquida");
        add("gui.ae2.astral.wand.fluids_hint",
                "Preenche as poças que faltam no infusor com luz estelar líquida do ME (1.000 mB por fonte). Desligado: não mexe nas poças.");
        add("gui.ae2.astral.wand.replace", "Substituir blocos existentes");
        add("gui.ae2.astral.wand.replace_detail", "Devolve ao ME os blocos substituídos");
        add("gui.ae2.astral.wand.replace_hint",
                "Recupera para o ME, com Toque Suave, os blocos de construção substituíveis. Para se o ME não puder aceitá-los. Blocos protegidos ou inquebráveis, recipientes, máquinas e objetos de vários blocos são ignorados.");
        add("gui.ae2.astral.wand.on", "SIM");
        add("gui.ae2.astral.wand.off", "NÃO");
        add("gui.ae2.astral.wand.toggle", "%s: %s");
        add("gui.ae2.astral.wand.saved", "Salvo automaticamente · Esc para fechar");
        add("item.ae2.me_resonating_wand", "Varinha Ressonante ME");
        add("tooltip.ae2.astral.wand.unlinked", "Nenhuma rede ME vinculada");
        add("tooltip.ae2.astral.wand.linked", "Rede ME vinculada: %s em %s, %s, %s");
        add("tooltip.ae2.astral.wand.bind",
                "Vincule em um Ponto de Acesso Sem Fio ou agache e clique nele com o botão direito.");
        add("tooltip.ae2.astral.wand.configure",
                "Clique com o botão direito no ar para abrir a tela de configuração.");
        add("message.ae2.astral.wand.missing_inventory",
                "Faltam materiais no inventário: %s (precisa de %s).");
        add("message.ae2.astral.wand.missing_combined",
                "Faltam materiais no ME e no inventário: %s (precisa de %s no total).");
        add("message.ae2.astral.wand.recovery_full",
                "O ME não pode aceitar os blocos substituídos. Construção interrompida.");
        add("message.ae2.astral.wand.recovery_pending",
                "Recuperação interrompida. Os recursos restantes ficam guardados na varinha.");
        add("message.ae2.astral.wand.linked", "Varinha Ressonante ME vinculada a esta rede.");
        add("message.ae2.astral.wand.unlinked", "Vincule primeiro a varinha a um Ponto de Acesso Sem Fio.");
        add("message.ae2.astral.wand.unavailable",
                "O ponto de acesso vinculado não existe ou não está carregado.");
        add("message.ae2.astral.wand.out_of_range",
                "Nenhum Ponto de Acesso Sem Fio ativo desta rede está ao alcance.");
        add("message.ae2.astral.wand.no_power",
                "A rede ME não tem energia suficiente para fornecer esta estrutura.");
        add("message.ae2.astral.wand.missing", "Faltam materiais no ME: %s (precisa de %s; fluidos em mB).");
        add("message.ae2.astral.wand.blocked",
                "Não é possível construir em %s, %s, %s. Remova os obstáculos e verifique as permissões de construção.");
        add("message.ae2.astral.wand.invalid_fluid", "Este fluido não pode formar um bloco fonte aqui.");
        add("message.ae2.astral.wand.interrupted",
                "Construção interrompida. Os materiais não usados são devolvidos ou ficam guardados na varinha.");
        add("message.ae2.astral.wand.complete", "Esta estrutura já está completa.");
        add("message.ae2.astral.wand.built", "%s blocos colocados.");
        add("guide.ae2.astral.liquid_starlight.source",
                "Jogue os ingredientes em um bloco fonte de luz estelar líquida.");
        add("guide.ae2.astral.liquid_starlight.form",
                "Consome os ingredientes e o líquido para formar um novo agregado de cristais.");
        add("guide.ae2.astral.liquid_starlight.grow",
                "Consome o líquido com uma chance de aumentar o tamanho do cristal em 1.");
        add("guide.ae2.astral.liquid_starlight.merge",
                "Consome o líquido para fundir os cristais, mantendo parte dos seus atributos.");
        add("guide.ae2.astral.altar.conditions", "%s · %s s");
        add("guide.ae2.astral.altar.night", "Fabricar à noite");
        add("guide.ae2.astral.altar.any_time", "Fabricar a qualquer hora");
        add("guide.ae2.astral.altar.extra", "Também necessário após começar:");
        add("item.ae2.lumen_cell_housing", "Cápsula para Células de Lúmen");
        add("item.ae2.lumen_storage_component_1k", "Componente de Armazenamento de Lúmen de 1k");
        add("item.ae2.lumen_storage_cell_1k", "Célula de Armazenamento de 1k para Lúmen");
        add("keytype.ae2.astral.lumen", "Lúmen");
        add("storage.ae2.astral.lumen", "Armazenamento externo de lúmen");
        add("block.ae2.me_lumen_filament", "Filamento de Lúmen ME");
        add("gui.ae2.astral.filament.current", "Pedido: %s");
        add("gui.ae2.astral.filament.status", "Estado: %s");
        add("gui.ae2.astral.filament.buffer", "Reserva interna: %s Lm");
        add("gui.ae2.astral.filament.choose", "Escolha um tipo de lúmen");
        add("gui.ae2.astral.filament.stop", "Parar pedidos");
        add("gui.ae2.astral.filament.stop_hint", "Para de pedir lúmen.");
        add("gui.ae2.astral.filament.previous", "Página anterior");
        add("gui.ae2.astral.filament.next", "Próxima página");
        add("gui.ae2.astral.filament.page", "%s / %s");
        add("message.ae2.astral.filament.none", "Nenhum");
        add("message.ae2.astral.filament.unconfigured", "Escolha um tipo de lúmen");
        add("message.ae2.astral.filament.offline", "ME desconectado. A reserva local guarda 500 Lm");
        add("message.ae2.astral.filament.full", "Aguardando espaço de armazenamento");
        add("message.ae2.astral.filament.no_source", "Nenhum caminho ou fonte disponível");
        add("message.ae2.astral.filament.receiving", "Recebendo");
        add("message.ae2.astral.filament.waiting", "Aguardando para pedir");
        add("item.ae2.lumen_storage_cell_4k", "Célula de Armazenamento de 4k para Lúmen");
        add("item.ae2.lumen_storage_component_4k", "Componente de Armazenamento de Lúmen de 4k");
        add("item.ae2.lumen_storage_cell_16k", "Célula de Armazenamento de 16k para Lúmen");
        add("item.ae2.lumen_storage_component_16k", "Componente de Armazenamento de Lúmen de 16k");
        add("item.ae2.lumen_storage_cell_64k", "Célula de Armazenamento de 64k para Lúmen");
        add("item.ae2.lumen_storage_component_64k", "Componente de Armazenamento de Lúmen de 64k");
        add("item.ae2.lumen_storage_cell_256k", "Célula de Armazenamento de 256k para Lúmen");
        add("item.ae2.lumen_storage_component_256k", "Componente de Armazenamento de Lúmen de 256k");
        add("tooltip.ae2.astral.lumen_cell.artifact_enhanced", "Aprimoramento por artefato: %s/%s");
        add("guide.ae2.astral.altar.fluid", "Fluido: %s mB %s");
        add("guide.ae2.astral.altar.lumen", "Lúmen: %s Lm %s");
        add("gui.ae2.astral.array.network", "Rede ME");
        add("gui.ae2.astral.array.reserve", "Reserva");
        add("gui.ae2.astral.array.active", "Na câmara: %s");
        add("gui.ae2.astral.array.network_online", "Rede ME conectada");
        add("gui.ae2.astral.array.network_offline",
                "ME desconectado. A produção pode usar luz estelar líquida e catalisadores locais.");
        add("gui.ae2.astral.array.catalyst_hint", "Insira um catalisador.");
        add("gui.ae2.astral.array.catalyst_for", "Catalisador para %s");
        add("gui.ae2.astral.array.catalyst_marker_hint",
                "Insira o item indicado ou ative o fornecimento automático.");
        add("gui.ae2.astral.array.catalyst_missing",
                "Nenhuma receita de catalisador para o lúmen escolhido.");
        add("gui.ae2.astral.array.export_hint", "Devolve o lúmen excedente ao ME.");
        add("gui.ae2.astral.array.lumen_hint", "%s / 4000 Lm. Marca dourada: reserva de %s Lm.");
        add("gui.ae2.astral.array.off", "Não");
        add("gui.ae2.astral.array.apply", "Aplicar");
        add("gui.ae2.astral.array.export", "Exportar");
        add("gui.ae2.astral.array.online", "Ativa");
        add("gui.ae2.astral.array.choose", "Escolher lúmen");
        add("block.ae2.me_lumen_array", "Matriz de Lúmen ME");
        add("gui.ae2.astral.array.offline", "Sem rede");
        add("gui.ae2.astral.array.filaments", "Filamentos");
        add("gui.ae2.astral.array.starlight", "Luz estelar %s / 2000 mB");
        add("gui.ae2.astral.array.target", "Meta");
        add("gui.ae2.astral.array.stored", "Lúmen %s / 4000");
        add("gui.ae2.astral.array.on", "Sim");
        add("gui.ae2.astral.array.filaments_hint", "Permite que os Filamentos de Lúmen ME retirem lúmen.");
        add("gui.ae2.astral.array.supply_hint",
                "Repõe luz estelar líquida e catalisadores a partir do ME.");
        add("gui.ae2.astral.array.target_hint", "Define a quantidade de reserva.");
        add("gui.ae2.astral.array.marker_hint", "Arraste para ajustar a reserva.");
        add("gui.ae2.astral.array.next", "Próximo lúmen.");
        add("gui.ae2.astral.array.previous", "Lúmen anterior.");
        add("gui.ae2.astral.array.apply_hint", "Aplica a reserva.");
        add("gui.ae2.astral.array.toggle", "%s: %s");
        add("gui.ae2.astral.array.supply", "Repor");
        add("gui.ae2.astral.array.switching", "Aguardando");
        add("gui.ae2.astral.array.switch_hint",
                "Aguardando o lúmen e o catalisador antigos voltarem ao ME.");
        add("block.ae2.me_chalice", "Cálice ME");
        add("gui.ae2.astral.chalice.network", "Rede");
        add("gui.ae2.astral.chalice.reserve", "Reserva");
        add("gui.ae2.astral.chalice.active", "No cálice: %s");
        add("gui.ae2.astral.chalice.network_online", "Rede ME conectada.");
        add("gui.ae2.astral.chalice.network_offline",
                "ME desconectado. O tanque ainda abastece os aparelhos próximos e aceita transferências manuais.");
        add("gui.ae2.astral.chalice.export_hint", "Devolve o fluido excedente ao ME.");
        add("gui.ae2.astral.chalice.pull_hint", "Reabastece do ME até a quantidade de reserva.");
        add("gui.ae2.astral.chalice.target_hint", "Define a quantidade de reserva.");
        add("gui.ae2.astral.chalice.marker_hint", "Arraste para ajustar a reserva.");
        add("gui.ae2.astral.chalice.apply_hint", "Aplica a reserva.");
        add("gui.ae2.astral.chalice.fluid_hint", "%s / 64000 mB. Marca dourada: reserva de %s mB.");
        add("gui.ae2.astral.chalice.interaction_hint",
                "Clique com o botão direito com um recipiente de fluido para transferir; de mão vazia para configurar.");
        add("gui.ae2.astral.chalice.off", "Não");
        add("gui.ae2.astral.chalice.on", "Sim");
        add("gui.ae2.astral.chalice.apply", "Aplicar");
        add("gui.ae2.astral.chalice.export", "Exportar");
        add("gui.ae2.astral.chalice.pull", "Puxar do ME");
        add("gui.ae2.astral.chalice.online", "Ativa");
        add("gui.ae2.astral.chalice.offline", "Sem rede");
        add("gui.ae2.astral.chalice.choose", "Escolher fluido");
        add("gui.ae2.astral.chalice.filter_hint",
                "Solte um fluido; clique com o botão direito com um recipiente para marcar; clique de mão vazia para limpar.");
        add("gui.ae2.astral.chalice.empty", "Vazio");
        add("gui.ae2.astral.chalice.target", "Meta");
        add("gui.ae2.astral.chalice.stored", "Fluido %s / 64000 mB");
        add("gui.ae2.astral.chalice.toggle", "%s: %s");
        add("gui.ae2.astral.chalice.switching", "Aguardando");
        add("gui.ae2.astral.chalice.switch_hint", "Aguardando o fluido antigo se esvaziar.");
        add("gui.ae2.astral.chalice.previous", "Fluido anterior");
        add("gui.ae2.astral.chalice.next", "Próximo fluido");
        add("gui.ae2.astral.chalice.clear", "Limpar o fluido escolhido");
        add("gui.ae2.astral.chalice.clear_hint", "Limpa o fluido escolhido.");
        add("item.ae2.astral_fluix_crystal", "Cristal Aberrante");
        add("block.ae2.astral_fluix_block", "Bloco de Cristal Aberrante");
        add("block.ae2.lumen_crystal_block", "Bloco de Cristal de Lúmen");
        add("block.ae2.astral_fluix_cluster", "Agregado de Cristal Aberrante");
        add("item.ae2.astral_processor_press", "Prensa Inscritora Aberrante");
        add("item.ae2.printed_astral_processor", "Circuito Impresso Aberrante");
        add("item.ae2.astral_processor", "Processador Aberrante");
        add("item.ae2.lumen_processor_press", "Prensa Inscritora de Lúmen");
        add("item.ae2.printed_lumen_processor", "Circuito Impresso de Lúmen");
        add("item.ae2.lumen_processor", "Processador de Lúmen");
        add("block.ae2.starlight_mysterious_cube", "Cubo Misterioso Estelar");
        add("block.ae2.starlight_transmutation_chamber", "Câmara de Transmutação Estelar");
        add("gui.ae2.astral.transmutation.status.output_blocked", "Espaços de saída cheios");
        add("gui.ae2.astral.transmutation.status.missing_inputs", "Receita incompleta");
        add("gui.ae2.astral.transmutation.status.idle", "Aguardando itens");
        add("gui.ae2.astral.transmutation.network_offline",
                "ME desconectado. O processamento local continua sem transferências automáticas do ME.");
        add("gui.ae2.astral.transmutation.status.offline", "Rede ME desconectada");
        add("gui.ae2.astral.transmutation.status.wrong_constellation", "Constelação errada");
        add("gui.ae2.astral.transmutation.status.no_starlight", "Aguardando luz estelar");
        add("gui.ae2.astral.transmutation.progress", "%s / %s ticks");
        add("gui.ae2.astral.transmutation.local_output", "Saída local");
        add("gui.ae2.astral.transmutation.output", "Saída para o ME");
        add("gui.ae2.astral.transmutation.network_online", "Rede ME conectada");
        add("gui.ae2.astral.transmutation.status.running", "Transmutando");
        add("gui.ae2.astral.transmutation.input", "Entradas");
        add("gui.ae2.astral.transmutation.markers", "Estoque");
        add("gui.ae2.astral.transmutation.auto_pull_on", "Puxar do ME: Sim");
        add("gui.ae2.astral.transmutation.auto_pull_off", "Puxar do ME: Não");
        add("gui.ae2.astral.transmutation.auto_pull_hint", "Puxa itens da rede ME");
        add("gui.ae2.astral.transmutation.marker_empty", "Nenhum item configurado");
        add("gui.ae2.astral.transmutation.marker_stock", "Atual: %s / Definido: %s");
        add("gui.ae2.astral.transmutation.marker_hint",
                "Clique esquerdo com um item para definir ou aumentar a quantidade; clique direito para diminuir. Clique esquerdo com o cursor vazio para limpar.");
        add("gui.ae2.astral.transmutation.marker_amount_hint",
                "Clique do meio para definir a quantidade; rolagem ±1, Shift + rolagem ±10.");
        add("gui.ae2.astral.transmutation.amount_title", "Definir quantidade em estoque");
        add("gui.ae2.astral.transmutation.amount_range", "0–%s (0 limpa a configuração)");
        add("gui.ae2.astral.transmutation.overclock_on", "Sobrecarga: Sim");
        add("gui.ae2.astral.transmutation.overclock_off", "Sobrecarga: Não");
        add("gui.ae2.astral.transmutation.overclock_hint", "Usa lúmen Aion para sobrecarregar.");
        add("gui.ae2.astral.array.redstone", "Redstone");
        add("gui.ae2.astral.array.redstone_hint",
                "Ligado: a produção precisa de um sinal de redstone; desligado: a redstone é ignorada.");

        // Tiers of the crafting machines
        add("block.ae2.dense_molecular_assembler", "Montador Molecular Denso");
        add("block.ae2.dense_pattern_provider", "Provedor de Padrões Denso");
        add("item.ae2.cable_dense_pattern_provider", "Painel Provedor de Padrões Denso");
        add("block.ae2.dense_interface", "Interface Densa");
        add("item.ae2.cable_dense_interface", "Painel de Interface Densa");
        add("block.ae2.dense_crafting_accelerator", "Unidade de Co Processamento de Fabricação Densa");
        add("block.ae2.dense_crystal_growth_chamber", "Câmara de Cristais Densa");
        add("block.ae2.hyperdense_molecular_assembler", "Montador Molecular Hiperdenso");
        add("block.ae2.hyperdense_pattern_provider", "Provedor de Padrões Hiperdenso");
        add("item.ae2.cable_hyperdense_pattern_provider", "Painel Provedor de Padrões Hiperdenso");
        add("block.ae2.hyperdense_interface", "Interface Hiperdensa");
        add("item.ae2.cable_hyperdense_interface", "Painel de Interface Hiperdensa");
        add("block.ae2.hyperdense_crafting_accelerator", "Unidade de Co Processamento de Fabricação Hiperdensa");
        add("block.ae2.hyperdense_crystal_growth_chamber", "Câmara de Cristais Hiperdensa");
        add("block.ae2.quantum_molecular_assembler", "Montador Molecular Quântico");
        add("block.ae2.quantum_pattern_provider", "Provedor de Padrões Quântico");
        add("item.ae2.cable_quantum_pattern_provider", "Painel Provedor de Padrões Quântico");
        add("block.ae2.quantum_interface", "Interface Quântica");
        add("item.ae2.cable_quantum_interface", "Painel de Interface Quântica");
        add("block.ae2.quantum_crafting_accelerator", "Unidade de Co Processamento de Fabricação Quântica");
        add("block.ae2.quantum_crystal_growth_chamber", "Câmara de Cristais Quântica");
        add("block.ae2.interstellar_molecular_assembler", "Montador Molecular Interestelar");
        add("block.ae2.interstellar_pattern_provider", "Provedor de Padrões Interestelar");
        add("item.ae2.cable_interstellar_pattern_provider", "Painel Provedor de Padrões Interestelar");
        add("block.ae2.interstellar_interface", "Interface Interestelar");
        add("item.ae2.cable_interstellar_interface", "Painel de Interface Interestelar");
        add("block.ae2.interstellar_crafting_accelerator", "Unidade de Co Processamento de Fabricação Interestelar");
        add("block.ae2.interstellar_crystal_growth_chamber", "Câmara de Cristais Interestelar");
        add("block.ae2.crystal_growth_chamber", "Câmara de Crescimento de Cristais");
        add("item.ae2.dense_upgrade", "Melhoria Densa");
        add("gui.ae2.tiers.Page", "Página %s de %s");
        add("gui.ae2.tiers.PreviousPage", "Página anterior");
        add("gui.ae2.tiers.NextPage", "Próxima página");

        // ME Spawner
        add("block.ae2.me_spawner", "Gerador de Criaturas ME");
        add("block.ae2.spawner_controller", "Controlador de Geradores");
        add("block.ae2.experience_liquefier", "Liquefator de Experiência");
        add("block.ae2.experience_fluid_block", "Experiência Líquida");
        add("item.ae2.experience_crystal", "Cristal de Experiência");
        add("item.ae2.experience_crystal_block", "Bloco de Cristal de Experiência");
        add("item.ae2.experience_conversion_card", "Cartão de Conversão em Experiência");
        add("item.ae2.experience_differentiation_card", "Cartão de Diferenciação de Experiência");
        add("item.ae2.probability_card", "Cartão de Probabilidade");
        add("item.ae2.looting_card", "Cartão de Pilhagem");
        add("item.ae2.compressed_looting_card", "Cartão de Pilhagem Comprimido");
        add("item.ae2.ultimate_looting_card", "Cartão de Pilhagem Supremo");
        add("item.ae2.spawner_cell_1k", "Célula de Gerador 1x");
        add("item.ae2.spawner_cell_4k", "Célula de Gerador 4x");
        add("item.ae2.spawner_cell_16k", "Célula de Gerador 16x");
        add("item.ae2.spawner_cell_64k", "Célula de Gerador 64x");
        add("item.ae2.spawner_cell_256k", "Célula de Gerador 256x");
        add("item.ae2.monster_disk_1k", "Disco de Monstros 1x");
        add("item.ae2.monster_disk_4k", "Disco de Monstros 4x");
        add("item.ae2.monster_disk_16k", "Disco de Monstros 16x");
        add("item.ae2.monster_disk_64k", "Disco de Monstros 64x");
        add("item.ae2.monster_disk_256k", "Disco de Monstros 256x");
        add("gui.ae2.spawner.StatusIdle", "Ocioso");
        add("gui.ae2.spawner.StatusWorking", "Trabalhando");
        add("gui.ae2.spawner.StatusNoPower", "Falta energia");
        add("gui.ae2.spawner.PowerUsage", "Consumo de energia: %s AE/t");
        add("gui.ae2.spawner.StorageMode", "Destino dos produtos");
        add("gui.ae2.spawner.StorageModeNetwork", "Os produtos vão para a rede ME.");
        add("gui.ae2.spawner.StorageModeAdjacent",
                "Os produtos só vão para os recipientes adjacentes dos lados ativados. O que não couber é destruído.");
        add("gui.ae2.spawner.OutputSides", "Lados");
        add("gui.ae2.spawner.OutputSidesOpen", "Configurar os lados de saída");
        add("gui.ae2.spawner.SideEnabled", "Ativado");
        add("gui.ae2.spawner.SideDisabled", "Desativado");
        add("gui.ae2.spawner.ControllerConflict", "Conflito de controladores");
        add("gui.ae2.spawner.TankAmount", "%s / %s");
        add("gui.ae2.spawner.TankEmpty", "Tanque de fluido");
        add("gui.ae2.spawner.TargetFluid", "Fluido de saída: %s (clique para trocar)");
        add("gui.ae2.spawner.DiskStored", "Guardado: %s");
        add("gui.ae2.spawner.DiskFull", "O disco está cheio");
        add("gui.ae2.spawner.DiskRecorded", "Mortes copiadas para o disco");
        add("gui.ae2.spawner.DiskTitle", "Disco de Monstros");
        add("gui.ae2.spawner.DiskMobs", "Criaturas: %s / %s");
        add("gui.ae2.spawner.DiskHealth", "Vida: %s");
        add("gui.ae2.spawner.CrystalInfo",
                "Com um Cartão de Conversão em Experiência no Controlador de Geradores, os produtos destruídos viram Cristais de Experiência.");
        add("gui.ae2.spawner.UpgradeGroupLooting", "Cartões de pilhagem do gerador");

        add("block.ae2.ae_enchanting_table", "Mesa de Encantamentos AE");
        add("block.ae2.ae_fish", "Máquina de Pesca AE");
        add("block.ae2.ae_brewing", "Máquina de Poções AE");
        add("block.ae2.ae_container_protection", "Proteção de Recipientes AE");
        add("block.ae2.inscriber_x8", "Inscritor x8");
        add("block.ae2.inscriber_x64", "Inscritor x64");
        add("gui.ae2.machines.EnergyStored", "Energia: %s / %s AE");
        add("gui.ae2.machines.Offline", "Sem canal ou sem energia");
        add("gui.ae2.machines.FishingFilter", "Filtro de Capturas");
        add("gui.ae2.machines.FishingFish", "Apenas peixes");
        add("gui.ae2.machines.FishingTreasure", "Apenas tesouros");
        add("gui.ae2.machines.FishingModded", "Apenas itens de mods");
        add("gui.ae2.machines.FishingSkipUnstackable", "Descartar itens que não empilham");
        add("gui.ae2.machines.ClickToTurnOn", "Clique para ativar");
        add("gui.ae2.machines.ClickToTurnOff", "Clique para desativar");
        add("gui.ae2.machines.BrewingWater", "Água");
        add("gui.ae2.machines.BrewingWaterHint", "Frascos de vidro são enchidos de graça");
        add("gui.ae2.machines.EnchantStart", "Encantar");
        add("gui.ae2.machines.EnchantCost", "Custa %s AE");
        add("gui.ae2.machines.EnchantProgress", "Pagos %s de %s AE");
        add("gui.ae2.machines.EnchantNothing", "Escolha os encantamentos primeiro");
        add("gui.ae2.machines.EnchantConflict", "Incompatível com outro encantamento");
        add("gui.ae2.machines.EnchantAtMaximum", "Já está no nível máximo");
        add("gui.ae2.machines.EnchantClick",
                "Clique: um nível a mais. Clique direito: um nível a menos. Com Shift: o máximo ou nenhum.");
        add("gui.ae2.machines.ProtectionThreshold", "Máximo de itens");
        add("gui.ae2.machines.ProtectionThresholdHint", "Sufixos: k, M, G, T, P e E");
        add("gui.ae2.machines.ProtectionProtect", "Proteger: %s");
        add("gui.ae2.machines.ProtectionProtectHint",
                "Você não pode quebrar recipientes que guardam mais itens do que isto.");
        add("gui.ae2.machines.ProtectionCollect", "Coletar: %s");
        add("gui.ae2.machines.ProtectionCollectHint",
                "Com Proteger desligado, o conteúdo e os drops dos recipientes que você quebra vão para a rede.");
        add("gui.ae2.machines.ProtectionOn", "Sim");
        add("gui.ae2.machines.ProtectionOff", "Não");
        add("gui.ae2.machines.ProtectionActive", "Ativa");
        add("gui.ae2.machines.ProtectionNotOwner", "Só o dono pode alterá-la");
        add("gui.ae2.machines.ProtectionRefused", "Este recipiente está protegido: guarda %s itens, mais de %s");
        add("gui.ae2.machines.ProtectionNoRoom", "A rede não tem espaço para o conteúdo deste recipiente");
        add("gui.ae2.machines.ProtectionPending",
                "A Proteção de Recipientes AE ainda tem itens que não cabem na rede");

        // GUI: autocrafting
        add("gui.ae2.AutoCrafting", "Fabricação Automática");
        add("gui.ae2.CraftingPlan", "Plano de Fabricação: %s");
        add("gui.ae2.PartialPlan", "Plano parcial (Ingredientes faltando)");
        add("gui.ae2.CraftingStatus", "Estado da Fabricação");
        add("gui.ae2.CraftingCPUs", "CPUs de Fabricação");
        add("gui.ae2.CPUs", "CPU");
        add("gui.ae2.SelectedCraftingCPU", "CPU de Fabricação: %s");
        add("gui.ae2.NoCraftingCPUs", "Sem CPUs de Fabricação Disponíveis");
        add("gui.ae2.NoCraftingJobs", "Nenhum Processo de Fabricação Ativo");
        add("gui.ae2.Automatic", "Automático");

        add("gui.ae2.CalculatingWait", "Calculando, por favor aguarde...");
        add("gui.ae2.BytesUsed", "%s Bytes Usados");
        add("gui.ae2.ConfirmCraftCpuStatus", "Armazenamento: %s : Co-Processadores: %s");
        add("gui.ae2.ConfirmCraftNoCpu", "Armazenamento: N/A : Co-Processadores: N/A");

        add("gui.ae2.FromStorage", "Disponível: %s");
        add("gui.ae2.Missing", "Faltando: %s");
        add("gui.ae2.ToCraft", "Para Fabricar: %s");
        add("gui.ae2.Crafting", "Fabricando: %s");
        add("gui.ae2.Scheduled", "Na Fila: %s");

        add("gui.tooltips.ae2.CpuSelectionMode", "Modo de Seleção Automática de CPU");
        add("gui.tooltips.ae2.CpuSelectionModeAny", "Para requisições feitas por jogadores ou automação");
        add("gui.tooltips.ae2.CpuSelectionModePlayersOnly", "Somente para requisições feitas por jogadores");
        add("gui.tooltips.ae2.CpuSelectionModeAutomationOnly", "Somente para requisições feitas por automação");

        add("gui.tooltips.ae2.CpuStatusStorage", "Armazenamento de %s");
        add("gui.tooltips.ae2.CpuStatusCoProcessor", "%s Co-Processador");
        add("gui.tooltips.ae2.CpuStatusCoProcessors", "%s Co-Processadores");
        add("gui.tooltips.ae2.CpuStatusCrafting", "Fabricando %s");
        add("gui.tooltips.ae2.CpuStatusCraftedIn", "Fabricado %s em %s");

        add("gui.ae2.CraftErrorIncompletePlan", "Um plano incompleto não pode ser submetido.");
        add("gui.ae2.CraftErrorMissingIngredient", "Alguns ingredientes não puderam ser extraídos da rede.");
        add("gui.ae2.CraftErrorCpuBusy", "A CPU selecionada já está ocupada com outra tarefa.");
        add("gui.ae2.CraftErrorCpuOffline", "A CPU selecionada está offline.");
        add("gui.ae2.CraftErrorCpuTooSmall", "A CPU selecionada não tem armazenamento suficiente.");
        add("gui.ae2.CraftErrorNoCpuFound", "Não existem CPUs de Fabricação na rede.");
        add("gui.ae2.CraftErrorNoSuitableCpu", "Nenhuma das CPUs de Fabricação são adequadas para esta tarefa.");
        add("gui.ae2.CraftErrorNoSuitableCpuBusy", "%d ocupadas");
        add("gui.ae2.CraftErrorNoSuitableCpuOffline", "%d offline");
        add("gui.ae2.CraftErrorNoSuitableCpuTooSmall", "%d muito pequenas");
        add("gui.ae2.CraftErrorNoSuitableCpuExcluded", "%d excluídas");
        add("gui.ae2.CraftErrorReplan", "Replanejar");
        add("gui.ae2.CraftErrorRetry", "Retentar");

        add("gui.ae2.ToastCraftingJobFinishedTitle", "Fabricação Automática Completa");
        add("gui.ae2.ToastCraftingJobFinishedText", "%d %s");

        add("gui.tooltips.ae2.CpuStatusSuspended", "Suspenso");

        // GUI: patterns
        add("gui.ae2.Patterns", "Padrões");
        add("gui.ae2.CraftingPattern", "Padrões de Fabricação");
        add("gui.ae2.ProcessingPattern", "Padrões de Processamento");
        add("gui.ae2.SmithingTablePattern", "Padrões de Ferraria");
        add("gui.ae2.StonecuttingPattern", "Padrões de Alvenaria");
        add("gui.ae2.Encoded", "Codificado");
        add("gui.ae2.InvalidPattern", "Padrão Inválido");

        add("gui.ae2.Crafts", "Receitas");
        add("gui.ae2.Produces", "Cria");
        add("gui.ae2.PatternTooltipSubstitutions", "Substitui com itens alternativos");
        add("gui.ae2.PatternTooltipFluidSubstitutions", "Usa fluidos diretamente");

        add("gui.tooltips.ae2.Encode", "Codificar Padrão");
        add("gui.tooltips.ae2.EncodeDescription",
                "Escreve o padrão entrado ao padrão codificado atual, ou a um padrão em branco disponível.");
        add("gui.tooltips.ae2.CycleProcessingOutput", "Alternar Saídas");
        add("gui.tooltips.ae2.CycleProcessingOutputTooltip", "Altera a saída primária deste padrão");

        add("gui.ae2.PatternEncoding.primary_processing_result_tooltip", "Resultado de processamento primário");
        add("gui.ae2.PatternEncoding.primary_processing_result_hint",
                "Pode ser requisitado através do sistema de fabricação automatizado.");
        add("gui.ae2.PatternEncoding.secondary_processing_result_tooltip", "Resultado de processamento secundário");
        add("gui.ae2.PatternEncoding.secondary_processing_result_hint",
                "Não pode ser requisitado diretamente através do sistema de fabricação automatizado, mas em receitas de várias etapas será usado antes dos itens armazenados.");

        add("gui.tooltips.ae2.SubstitutionsOn", "Substituições Ativadas");
        add("gui.tooltips.ae2.SubstitutionsDescEnabled", "Clique para proibir o uso de itens alternativos na receita.");
        add("gui.tooltips.ae2.SubstitutionsOff", "Substituições Desativadas");
        add("gui.tooltips.ae2.SubstitutionsDescDisabled",
                "Clique para permitir o uso de itens alternativos na receita.");
        add("gui.tooltips.ae2.FluidSubstitutions", "Substituições com Fluidos");
        add("gui.tooltips.ae2.FluidSubstitutionsDescEnabled",
                "Tente usar fluidos ao invés de itens.\nIngredientes substituíveis estão marcados de verde.");
        add("gui.tooltips.ae2.FluidSubstitutionsDescDisabled", "Não use fluidos.");

        add("gui.ae2.ReturnInventory", "Inventário de Retorno");

        // GUI: storage cells and upgrades
        add("gui.ae2.MENetworkStorage", "Armazenamento da Rede");
        add("gui.ae2.ExternalStorage", "Armazenamento Externo (%s)");
        add("gui.ae2.CantStoreItems", "Armazenamento cheio!");
        add("gui.ae2.CantFitInsideStorageCell", "Este item não pode ser guardado em outras células de armazenamento");
        add("gui.ae2.IncompatibleWithCell", "Incompatível com a célula");

        add("gui.ae2.Partitioned", "Particionado");
        add("gui.ae2.Included", "Incluído");
        add("gui.ae2.Excluded", "Excluído");
        add("gui.ae2.Precise", "Preciso");
        add("gui.ae2.Fuzzy", "Impreciso");

        add("gui.ae2.Unformatted", "Não formatado");
        add("gui.ae2.SerialNumber", "Número de Série: %s");
        add("gui.ae2.StoredSize", "Tamanho Armazenado: %dx%dx%d");
        add("gui.ae2.SpatialCapacity", "Capacidade: %dx%dx%d");

        add("gui.ae2.StorageCellTooltipUpgrades", "Melhorias:");
        add("gui.ae2.CompatibleUpgrades", "Cartões de Melhoria Compatíveis:");
        add("gui.ae2.CompatibleUpgrade", "%s (%s)");
        add("gui.tooltips.ae2.SupportedBy", "Compatível com:");

        // GUI: network, energy, wireless and spatial IO
        add("gui.ae2.NetworkDetails", "Detalhes da Rede (%d Canais)");
        add("gui.ae2.ChannelEnergyDrain", "Drenagem Passiva dos Canais: %s");
        add("gui.ae2.EnergyDrain", "Drenagem Passiva: %s");
        add("gui.ae2.EnergyGenerationCapacity", "Capacidade de Geração: %s");
        add("gui.ae2.PowerInputRate", "Geração de Energia: %s");
        add("gui.ae2.PowerUsageRate", "Uso de Energia: %s");
        add("gui.ae2.StoredEnergy", "Energia Armazenada");
        add("gui.ae2.Installed", "Instalado: %s");
        add("gui.ae2.NoChannel", "Canal não encontrado");
        add("gui.ae2.OutOfPower", "Sem Energia");

        add("gui.ae2.Linked", "Conectado");
        add("gui.ae2.Unlinked", "Desconectado");
        add("gui.ae2.WirelessRange", "Alcance: %s m");
        add("gui.ae2.WirelessTerminalName", "Nome");
        add("gui.ae2.WirelessTerminalRename", "Renomear");
        add("gui.ae2.WirelessTerminalRainbow", "Arco-íris");
        add("gui.ae2.WirelessTerminalRainbowHint",
                "Funciona quando o terminal já foi tingido com os 16 corantes, e enquanto tiver cor");
        add("gui.tooltips.ae2.LinkWirelessTerminal", "Vincule Terminais Sem Fio aqui");
        add("gui.tooltips.ae2.PlaceWirelessBooster", "Aumentar o alcance com Amplificadores Sem Fio");
        add("gui.ae2.InvalidSingularity", "Singularidade inválida");

        add("gui.ae2.StoredPower", "Energia Armazenada: %s");
        add("gui.ae2.MaxPower", "Energia Máxima: %s");
        add("gui.ae2.RequiredPower", "Energia Requerida: %s");
        add("gui.ae2.Efficiency", "Eficiência: %s%%");
        add("gui.ae2.SCSSize", "Tamanho: %sx%sx%s");
        add("gui.ae2.SCSInvalid", "Tamanho Inválido");

        add("gui.ae2.SpatialAnchorStatistics", "Estatísticas da Rede");
        add("gui.ae2.SpatialAnchorUsedPower", "Uso de Energia: %s");
        add("gui.ae2.SpatialAnchorLoadedChunks", "Chunks carregadas: %s");
        add("gui.ae2.SpatialAnchorAll", "Abrangendo: %d chunks em %d mundos");
        add("gui.ae2.SpatialAnchorAllLoaded", "Carregando: %d chunks em %d mundos");

        // Item tooltips and recipe hints
        add("gui.ae2.MysteriousQuote", "\"Através dos outros, nos tornamos a nós mesmos.\"");
        add("gui.ae2.NotSoMysteriousQuote", "\"Até agora, não importa o quão próximo.\"");
        add("gui.tooltips.ae2.DoesntDespawn", "Esse item não vai sumir.");

        add("gui.ae2.CanBeEnchanted", "Pode ser encantado");
        add("gui.ae2.IncreasedEnergyUseFromEnchants", "Encantamentos aumentam o uso de energia");
        add("gui.ae2.IntrinsicEnchant", "Sempre tem pelo menos %s");
        add("gui.ae2.TankBucketCapacity", "Pode armazenar até %d baldes");
        add("gui.ae2.TankAmount", "Quantidade: %d");
        add("gui.ae2.TankCapacity", "Capacidade: %d");

        add("gui.ae2.Facade", "Fachada (%s)");
        add("gui.ae2.FacadeCrafting", "Receita de Fachada");
        add("gui.ae2.PutAFluixBlock", "Coloque um bloco de fluix aqui");
        add("gui.ae2.PutAQuartzTool", "Coloque uma arma ou ferramenta de quartzo aqui");

        add("gui.ae2.P2PAttunementEnergy", "Armazenamento Portátil de Energia (ex: Baterias)");
        add("gui.ae2.P2PAttunementFluid", "Armazenamento Portátil de Fluidos (ex: Tanques, Baldes)");
        add("gui.ae2.OCTunnel", "OpenComputers");
        add("gui.ae2.PressureTunnel", "Pressão");

        add("gui.ae2.InWorldCrafting", "Receita no Mundo AE2");
        add("gui.ae2.CertusQuartzObtain",
                "Quartzo Certus cresce a partir de qualquer variação da Drusa de Quartzo Certus, elas podem ser encontradas no interior de meteoritos ou fabricadas com Blocos de Quartzo Certus.");
        add("gui.ae2.inWorldCraftingPresses",
                "Prensas de Processador são obtidas ao quebrar um Cubo Misterioso. Cubos Misteriosos ficam no centro de meteoritos que podem ser encontrados pelo mundo usando uma Bússola de Meteoritos.");
        add("gui.ae2.inWorldSingularity",
                "Para criar jogue 1 Singularidade e 1 Pó do Fim e cause uma explosão no alcance dos itens.");
        add("gui.ae2.TransformTypeExplode", "Explodir");
        add("gui.ae2.TransformTypeThrowInFluid", "Jogue em %s");

        add("gui.ae2.OfSecondOutput", "%1$d%% de Chance de Saída Secundária.");
        add("gui.ae2.NoSecondOutput", "Sem Saída Secundária");
        add("gui.ae2.MultipleOutputs", "%1$d%% de Chance de Saída Secundária e %2$d%% de Saída Terciária.");

        // Chat and action bar messages
        add("chat.ae2.LoadedSettings", "Configuração de dispositivo carregada a partir do Cartão de Memória.");
        add("chat.ae2.SavedSettings", "Configurações atuais do dispositivo copiadas ao Cartão de Memória.");
        add("chat.ae2.ResetSettings", "Criada nova configuração de dispositivo e copiada ao Cartão de Memória.");
        add("chat.ae2.SettingCleared", "Cartão de Memória limpo.");
        add("chat.ae2.InvalidMachine", "Não foi possível carregar a configuração de um dispositivo incompatível.");
        add("chat.ae2.InvalidMachinePartiallyRestored", "Configuração parcialmente carregada: %s.");
        add("chat.ae2.MissingUpgrades", "Não há %s suficientes para restaurar as melhorias (faltando %s).");
        add("chat.ae2.MissingBlankPatterns",
                "Não há padrões em branco suficientes para restaurar os padrões (faltando %s).");
        add("gui.ae2.RestoredGenericSettingConfigInv", "inventário de configuração");
        add("gui.ae2.RestoredGenericSettingPriority", "prioridade");
        add("gui.ae2.RestoredGenericSettingSettings", "configurações");
        add("gui.ae2.RestoredGenericSettingUpgrades", "melhorias");

        add("exported_setting.ae2.exported_condenser_recipe", "Receita do condensador");
        add("exported_setting.ae2.exported_config_inv", "Filtro");
        add("exported_setting.ae2.exported_custom_name", "Nome personalizado");
        add("exported_setting.ae2.exported_level_emitter_value", "Valor do Emissor de Nível");
        add("exported_setting.ae2.exported_p2p_frequency", "Frequência P2P");
        add("exported_setting.ae2.exported_p2p_type", "Tipo de P2P");
        add("exported_setting.ae2.exported_patterns", "Padrões");
        add("exported_setting.ae2.exported_priority", "Prioridade");
        add("exported_setting.ae2.exported_push_direction", "Direção para ejetar");
        add("exported_setting.ae2.exported_settings", "Confirgurações");
        add("exported_setting.ae2.exported_transceiver_link", "Frequência do transceptor");
        add("exported_setting.ae2.exported_upgrades", "Melhorias");

        add("chat.ae2.MaxUpgradesInstalled", "A capacidade máxima de Cartões de Melhoria desta máquina foi atingida.");
        add("chat.ae2.MaxUpgradesOfTypeInstalled", "Não é possível instalar mais Cartões de Melhoria deste tipo.");
        add("chat.ae2.UnsupportedUpgrade", "Este Cartão de Melhoria não é compatível com esta máquina.");
        add("chat.ae2.OnlyEmptyCellsCanBeDisassembled",
                "Somente Células de Armazenamento vazias podem ser desmontadas.");
        add("chat.ae2.ChestCannotReadStorageCell", "Baú ME não consegue ler a Célula de Armazenamento.");
        add("chat.ae2.CraftingCpuBusy", "Esta crafting CPU está ocupada!");
        add("chat.ae2.AmmoDepleted", "Munição esgotada.");
        add("chat.ae2.isNowLocked", "O monitor agora está Bloqueado.");
        add("chat.ae2.isNowUnlocked", "O monitor agora está Desbloqueado.");
        add("chat.ae2.FacadePropertySelected", "Agora pedalando através da propriedade '%s'.");
        add("chat.ae2.FacadePropertyWrapped",
                "Envolvido ao primeiro valor de '%s'. Você pode alterar propriedades tocando na fachada.");

        add("chat.ae2.DeviceNotLinked", "Dispositivo não conectado.");
        add("chat.ae2.LinkedNetworkNotFound", "Rede vinculada não foi encontrada");
        add("chat.ae2.OutOfRange", "Fora de alcance do sinal sem fio.");
        add("chat.ae2.TransceiverNotOwner", "Só o dono deste transceptor sem fio pode usá-lo.");
        add("chat.ae2.DeviceNotPowered", "Dispositivo está com baixa energia.");
        add("chat.ae2.MachineNotPowered", "Máquina não está sendo alimentada.");
        add("chat.ae2.CommunicationError", "Erro ao comunicar com a rede.");
        add("chat.ae2.UnknownHotkey", "Atalho Desconhecido: ");
        add("ae2.permission_denied", "Você não tem permissão para acessar isso.");

        add("chat.ae2.NoSpatialIOLevel", "O nível do armazenamento espacial esta faltando: %s");
        add("chat.ae2.NoSpatialIOPlots", "Não há terrenos de armazenamento espacial.");
        add("chat.ae2.NotInSpatialStorageLevel", "É necessário estar no nível de armazenamento espacial.");
        add("chat.ae2.NotStorageCell", "Itens de célula de armazenamento não implementam a interface de célula!");
        add("chat.ae2.Plot", "Terreno");
        add("chat.ae2.PlotID", "ID do Terreno");
        add("chat.ae2.PlotNotFound", "Terreno não encontrado: %s");
        add("chat.ae2.PlotNotFoundForCurrentPosition", "Não foi possível encontrar um terreno para a posição atual.");
        add("chat.ae2.ClickToShowDetails", "Clique para exibir detalhes");
        add("chat.ae2.ClickToTeleport", "Clique para teletransportar para o terreno");
        add("chat.ae2.Origin", "Origem");
        add("chat.ae2.Size", "Tamanho");
        add("chat.ae2.Owner", "Proprietário");
        add("chat.ae2.PlayerConnected", "%s [Conectado]");
        add("chat.ae2.PlayerDisconnected", "%s [Desconectado]");
        add("chat.ae2.MinecraftProfile", "Perfil do Minecraft (%s)");
        add("chat.ae2.UnknownAE2Player", "Jogador AE2 desconhecido (%s)");
        add("chat.ae2.Unknown", "Desconhecido");
        add("chat.ae2.RegionFile", "Arquivo de Região");
        add("chat.ae2.LastTransition", "Última transição:");
        add("chat.ae2.LastTransitionUnknown", "Última transição desconhecida");
        add("chat.ae2.NoLastTransition", "Este terreno não tem uma última transição conhecida.");
        add("chat.ae2.Source", "Fonte");
        add("chat.ae2.SourceLink", "%s - %s para %s");
        add("chat.ae2.When", "Quando");

        add("chat.ae2.ChannelModeCurrent", "Modo de canais atual: %s");
        add("chat.ae2.ChannelModeSet", "Modo de canais definido para %s. %s ligações foram atualizadas.");
        add("chat.ae2.CompassTestSection", "Seção [y=%s-%s] %s: %s");
        add("chat.ae2.TestWorldNotInCreativeMode", "O comando só pode ser usado no modo criativo.");
        add("chat.ae2.TestWorldNotInSuperflat", "Um mundo de testes só pode ser montado num mundo Superplano!");
        add("chat.ae2.TestWorldSetupComplete", "Configuração do mundo de teste concluída em %s");
        add("chat.ae2.TestWorldSetupFailed", "Falha ao configurar o mundo de teste: %s");
        add("chat.ae2.SpecialThanks", "Agradecimentos especiais a %s");

        // Commands
        add("commands.ae2.usage",
                "Comandos providenciados pelo Applied Energistics 2 - use /ae2 list para uma lista, e /ae2 help _____ para ajuda com certo comando.");
        add("commands.ae2.permissions", "Você não tem a permissão adequada para executar esse comando.");
        add("commands.ae2.ChunkLoggerOn", "O registro de chunks agora está ligado.");
        add("commands.ae2.ChunkLoggerOff", "O registro de chunks agora está desligado.");

        // Jade (block information)
        add("waila.ae2.DeviceOnline", "Dispositivo Ligado");
        add("waila.ae2.DeviceOffline", "Dispositivo Desligado");
        add("waila.ae2.DeviceMissingChannel", "Dispositivo Sem Canal");
        add("waila.ae2.NetworkBooting", "Iniciando a Rede");
        add("waila.ae2.Channels", "%1$d Canais");
        add("waila.ae2.ChannelsOf", "%1$d de %2$d Canais");
        add("waila.ae2.ErrorControllerConflict", "Erro: Conflito de Controlador");
        add("waila.ae2.ErrorNestedP2PTunnel", "Erro: Túnel P2P Nested");
        add("waila.ae2.ErrorTooManyChannels", "Erro: Muitos Canais");

        add("waila.ae2.P2PUnlinked", "Desconectado");
        add("waila.ae2.P2PInputOneOutput", "Conectado (Lado de Entrada)");
        add("waila.ae2.P2PInputManyOutputs", "Conectado (Lado de Entrada) - %d Saídas");
        add("waila.ae2.P2POutput", "Conectado (Lado de Saída)");
        add("waila.ae2.P2PFrequency", "Frequência: %s");
        add("waila.ae2.P2PMECarriedChannels", "Canais Transmitidos: %d");

        add("waila.ae2.CraftingLockedByRedstoneSignal", "Travado por sinal de redstone");
        add("waila.ae2.CraftingLockedByLackOfRedstoneSignal", "Travado por falta de sinal de redstone");
        add("waila.ae2.CraftingLockedUntilPulse", "Aguardando por pulso de redstone para destravar");
        add("waila.ae2.CraftingLockedUntilResult", "Aguardando por %s (%d) para destravar");

        add("waila.ae2.Charged", "%d%% carregado");
        add("waila.ae2.Stored", "Armazenado: %s / %s");
        add("waila.ae2.Contains", "Contém: %s");
        add("waila.ae2.Crafting", "Fabricando: %s");
        add("waila.ae2.Showing", "Mostrando");
        add("waila.ae2.Locked", "Trancado");
        add("waila.ae2.Unlocked", "Destrancado");
        add("waila.ae2.Suppressed", "Suprimido");
        add("waila.ae2.EnchantedWith", "Encantado com:");

        add("config.jade.plugin_ae2.charger", "Carregamento AE2");
        add("config.jade.plugin_ae2.crafting_monitor", "Monitor de Fabricação AE2");
        add("config.jade.plugin_ae2.debug", "Informação de Depuração AE2");
        add("config.jade.plugin_ae2.grid_node_state", "Estado da Rede AE2");
        add("config.jade.plugin_ae2.part_icon", "Ícone de Peça AE2");
        add("config.jade.plugin_ae2.part_mod_name", "Nome de Mod AE2");
        add("config.jade.plugin_ae2.part_name", "Nome de Peça AE2");
        add("config.jade.plugin_ae2.part_tooltip", "Descrição de Peça AE2");
        add("config.jade.plugin_ae2.pattern_provider", "Provedor de Padrões");
        add("config.jade.plugin_ae2.power_storage", "Estado de Carga AE2");
        add("config.jade.plugin_ae2.spawner", "Gerador de Criaturas ME AE2");
        add("config.jade.plugin_ae2.spawner_controller", "Controlador de Geradores AE2");
        add("config.jade.plugin_ae2.occultism_soul_altar", "Altar de Almas AE2");
        add("config.jade.plugin_ae2.occultism_ritual_chamber", "Câmara de Rituais AE2");
        add("config.jade.plugin_ae2.occultism_summoner", "Invocador AE2");
        add("config.jade.plugin_ae2.occultism_spirit_machine", "Máquinas de Espíritos AE2");
        add("config.jade.plugin_ae2.occultism_lamp_warden", "Guardião de Lâmpadas AE2");
        add("config.jade.plugin_ae2.occultism_conclave_throne", "Trono do Conclave AE2");
        add("config.jade.plugin_ae2.occultism_ethereal_cable", "Cabo ME Etéreo AE2");
        add("config.jade.plugin_ae2.oritech_addon_node", "Rede de Complemento do Oritech AE2");
        add("config.jade.plugin_ae2.oritech_addon_provider", "Padrões de Complemento do Oritech AE2");
        add("config.jade.plugin_ae2.oritech_addon_status", "Estado de Complemento do Oritech AE2");
        add("config.jade.plugin_ae2.oritech_core_node", "Rede de Núcleo do Oritech AE2");
        add("config.jade.plugin_ae2.oritech_core_provider", "Padrões de Núcleo do Oritech AE2");
        add("config.jade.plugin_ae2.oritech_core_status", "Estado de Núcleo do Oritech AE2");

        // The One Probe (block information)
        add("theoneprobe.ae2.device_online", "Dispositivo Ligado");
        add("theoneprobe.ae2.device_offline", "Dispositivo Desligado");
        add("theoneprobe.ae2.device_missing_channel", "Dispositivo Sem Canal");
        add("theoneprobe.ae2.channels", "%1$d Canais");
        add("theoneprobe.ae2.channels_of", "%1$d de %2$d Canais");
        add("theoneprobe.ae2.nested_p2p_tunnel", "Erro: Túnel P2P Nested");

        add("theoneprobe.ae2.p2p_unlinked", "Desconectado");
        add("theoneprobe.ae2.p2p_input_one_output", "Conectado (Lado de Entrada)");
        add("theoneprobe.ae2.p2p_input_many_outputs", "Conectado (Lado de Entrada) - %d Saídas");
        add("theoneprobe.ae2.p2p_output", "Conectado (Lado de Saída)");
        add("theoneprobe.ae2.p2p_frequency", "Frequência: %1$s");

        add("theoneprobe.ae2.stored_energy", "%1$d / %2$d");
        add("theoneprobe.ae2.contains", "Contém");
        add("theoneprobe.ae2.crafting", "Fabricando: %1$s");
        add("theoneprobe.ae2.showing", "Mostrando");
        add("theoneprobe.ae2.locked", "Trancado");
        add("theoneprobe.ae2.unlocked", "Destrancado");

        // JEI, REI and EMI (recipe viewers)
        add("ae2.emi_integration.category_charger", "Carregador");
        add("ae2.emi_integration.category_condenser", "Condensador");
        add("ae2.emi_integration.category_entropy_manipulator", "Manipulador de Entropia");
        add("ae2.emi_integration.category_inscriber", "Inscritor");

        add("ae2.rei_jei_integration.transform_category", "Transformação no Mundo");
        add("ae2.rei_jei_integration.submerge_in", "Submersão");
        add("ae2.rei_jei_integration.explosion", "Explosão");
        add("ae2.rei_jei_integration.consumed", "Consumido");
        add("ae2.rei_jei_integration.flowing_fluid_name", "%s (fluindo)");
        add("ae2.rei_jei_integration.right_click", "Clique-Direito");
        add("ae2.rei_jei_integration.shift_right_click", "Shift + Clique-Direito");

        add("ae2.rei_jei_integration.charger_required_power", "%d voltas ou %d AE");
        add("ae2.rei_jei_integration.crank_description",
                "Encaixe a manivela em um carregador para alimentá-lo manualmente.");
        add("ae2.rei_jei_integration.entropy_manipulator_heat", "Esquentar (%d AE)");
        add("ae2.rei_jei_integration.entropy_manipulator_cool", "Esfriar (%d AE)");

        add("ae2.rei_jei_integration.p2p_tunnel_attunement", "Sintonização de Túnel P2P");
        add("ae2.rei_jei_integration.p2p_api_attunement", "Sintonize com qualquer:");
        add("ae2.rei_jei_integration.p2p_tag_attunement", "Sintonize com qualquer item mostrado");

        add("ae2.rei_jei_integration.certus_quartz_growth", "Crescimento de Quartzo Certus");
        add("ae2.rei_jei_integration.quartz_buds_grow_on_budding_quartz",
                "Cristais de Quartzo crescem em Drusas de Quartzo.");
        add("ae2.rei_jei_integration.buds_drop_dust_when_not_fully_grown",
                "Cristais de Quartzo dropam apenas pó se não completamente crescidos.");
        add("ae2.rei_jei_integration.fully_grown_buds_drop_crystals",
                "Cristais de Quartzo dropam Quartzo se completamente crescidos.");
        add("ae2.rei_jei_integration.fortune_applies", "É afetado pelo encantamento de Fortuna");
        add("ae2.rei_jei_integration.imperfect_budding_quartz_decays",
                "As Drusas de Quartzo que não são Infalíveis tem a chance decair com o crescimento.");
        add("ae2.rei_jei_integration.decay_chance", "%d%% de chance");
        add("ae2.rei_jei_integration.budding_quartz_decays_when_broken",
                "A Drusa de Quartzo Certus decaí quando quebrada.");
        add("ae2.rei_jei_integration.silk_touch_prevents_decay_for_imperfect",
                "Toque Suave previne o decaimento da Drusa de Quartzo Certus não Infalível.");
        add("ae2.rei_jei_integration.spatial_io_never_causes_any_decay",
                "O armazenamento espacial nunca causa decaimento.");
        add("ae2.rei_jei_integration.budding_quartz_creation_and_worldgen",
                "Drusas de Quartzo são achadas em meteoritos ou criadas com Quartzo Carregado na água.");
        add("ae2.rei_jei_integration.flawless_budding_quartz_description",
                "A Drusa de Quartzo Certus Infalível nunca decai, mas só é encontrada em meteoritos.");
        add("ae2.rei_jei_integration.crystal_growth_accelerators_effect",
                "Aceleradores de Crescimento de Cristais aceleram o progresso de Drusas adjacentes.");

        add("ae2.rei_jei_integration.encode_pattern", "Codificar Padrão");
        add("ae2.rei_jei_integration.move_items", "Mover itens");
        add("ae2.rei_jei_integration.has_encoded_ingredients", "Elementos destacados já foram codificados");
        add("ae2.rei_jei_integration.missing_items", "Itens que faltam serão ignorados");
        add("ae2.rei_jei_integration.will_craft", "Irá fabricar itens indisponíveis");
        add("ae2.rei_jei_integration.ctrl_click_to_craft", "Ctrl + Clique para fabricar itens indisponíveis");
        add("ae2.rei_jei_integration.requires_processing_mode", "Requer modo de processamento");
        add("ae2.rei_jei_integration.recipe_too_large", "Receita maior do que 3x3");
        add("ae2.rei_jei_integration.incompatible_recipe", "Receita incompatível");
        add("ae2.rei_jei_integration.missing_id", "Não foi possível identificar a receita");
        add("ae2.rei_jei_integration.no_items", "Itens compatíveis não foram encontrados");
        add("ae2.rei_jei_integration.no_output", "A receita não possui saída");

        // Advancements
        add("achievement.ae2.Root", "Energistica Aplicada");
        add("achievement.ae2.Root.desc",
                "Quando baús simplesmente não são suficientes, adquira Cobre para iniciar sua aventura com o AE2.");
        add("achievement.ae2.Compass", "Caçador de Meteoritos");
        add("achievement.ae2.Compass.desc", "Faça uma Bússola de Meteoritos");
        add("achievement.ae2.Presses", "Tecnologia Desconhecida");
        add("achievement.ae2.Presses.desc", "Encontre todas as Prensas de Processador");
        add("achievement.ae2.Charger", "Um momento chocante!");
        add("achievement.ae2.Charger.desc", "Fabrique um Carregador");
        add("achievement.ae2.ChargedQuartz", "Chocante");
        add("achievement.ae2.ChargedQuartz.desc", "Energize Quartzo com um Carregador");
        add("achievement.ae2.Fluix", "Antinatural");
        add("achievement.ae2.Fluix.desc", "Crie Cristais de Fluix");
        add("achievement.ae2.CrystalGrowthAccelerator", "Acelerador é um eufemismo");
        add("achievement.ae2.CrystalGrowthAccelerator.desc", "Faça um Acelerador de Crescimento de Cristais");

        add("achievement.ae2.GlassCable", "Conexão de Energia Fluix");
        add("achievement.ae2.GlassCable.desc", "Faça um Cabo ME");
        add("achievement.ae2.Facade", "Estética de Rede");
        add("achievement.ae2.Facade.desc", "Faça uma Fachada de Cabo ME");
        add("achievement.ae2.Controller", "Quadro de Distribuição de Rede");
        add("achievement.ae2.Controller.desc", "Faça um Controlador");
        add("achievement.ae2.Networking1", "Estagiário de Redes");
        add("achievement.ae2.Networking1.desc", "Esgote 8 canais usando dispositivos em uma mesma rede");
        add("achievement.ae2.Networking2", "Engenheiro de Redes");
        add("achievement.ae2.Networking2.desc", "Esgote 128 canais usando dispositivos em uma mesma rede");
        add("achievement.ae2.Networking3", "Administrador de Redes");
        add("achievement.ae2.Networking3.desc", "Esgote 2048 canais usando dispositivos em uma mesma rede");
        add("achievement.ae2.NetworkTool", "Diagnóstico de Rede");
        add("achievement.ae2.NetworkTool.desc", "Faça uma Ferramenta de Rede");
        add("achievement.ae2.P2P", "Redes Ponto-a-Ponto");
        add("achievement.ae2.P2P.desc", "Faça um Tunel P2P");
        add("achievement.ae2.QNB", "Tunelamento Quântico");
        add("achievement.ae2.QNB.desc", "Faça uma Ligação Quântica");
        add("achievement.ae2.Recursive", "Rede Recursiva");
        add("achievement.ae2.Recursive.desc", "Coloque uma Interface do lado de um Ponto de Armazenamento");

        add("achievement.ae2.StorageCell", "Melhor que Baús");
        add("achievement.ae2.StorageCell.desc", "Faça uma Célula de Armazenamento");
        add("achievement.ae2.PortableCell", "Armazenamento Nômade");
        add("achievement.ae2.PortableCell.desc", "Faça uma Célula de Armazenamento Portátil");
        add("achievement.ae2.StorageBus", "Potencial Sem Limites");
        add("achievement.ae2.StorageBus.desc", "Faça um Ponto de Armazenamento");
        add("achievement.ae2.IOPort", "Embaralhamento de Células de Armazenamento");
        add("achievement.ae2.IOPort.desc", "Faça um Porto de Entrada/Saída para Itens e Fluidos");
        add("achievement.ae2.SpatialIO", "Coordenação Espacial");
        add("achievement.ae2.SpatialIO.desc", "Faça um Porto de Entrada/Saída Espacial");
        add("achievement.ae2.SpatialIOExplorer", "Aqui tem coragem");
        add("achievement.ae2.SpatialIOExplorer.desc", "Seja armazenado em uma Célula de Armazenamento Espacial");

        add("achievement.ae2.CraftingTerminal", "Uma Bancada (Muito) Maior");
        add("achievement.ae2.CraftingTerminal.desc", "Faça um Terminal de Fabricação");
        add("achievement.ae2.PatternTerminal", "Maestro da Fabricação");
        add("achievement.ae2.PatternTerminal.desc", "Faça um Terminal de Codificação de Padrões");
        add("achievement.ae2.CraftingCPU", "Tecnologia da Nova Geração");
        add("achievement.ae2.CraftingCPU.desc", "Faça uma Unidade de Fabricação");

        // Key bindings
        add("key.ae2.category", "Applied Energistics 2");
        add("key.ae2.guide", "Abrir Guia para Itens");
        add("key.ae2.wireless_terminal", "Abrir Terminal Sem Fio");
        add("key.ae2.portable_item_cell", "Abrir Célula Portátil para Itens");
        add("key.ae2.portable_fluid_cell", "Abrir Célula Portátil para Fluidos");
        add("key.ae2.part_placement_opposite", "Coloque partes no lado oposto");
        add("key.ae2.mouse_wheel_item_modifier", "Modificador da Roda Mouse");
        add("key.ae2.search_viewer_ingredient", "Pesquisar no terminal o ingrediente apontado");
        add("key.toggle_focus.desc", "Alternar foco da barra de pesquisa");

        // Entities, dimension, deaths and statistics
        add("entity.ae2.tiny_tnt_primed", "TNT Minúscula acionada");
        add("entity.minecraft.villager.ae2.fluix_researcher", "Pesquisador de Fluix");

        add("biome.ae2.spatial_storage", "Armazenamento Espacial");
        add("dimension.ae2.spatial_storage", "Armazenamento Espacial");

        add("death.attack.matter_cannon", "%1$s foi atingido por %2$s");
        add("death.attack.matter_cannon.item", "%1$s foi atingido por %2$s usando %3$s");

        add("stat.ae2.items_inserted", "Itens adicionados ao Armazenamento");
        add("stat.ae2.items_extracted", "Itens extraídos do Armazenamento");
    }
}
