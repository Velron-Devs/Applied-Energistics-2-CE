package appeng.datagen.providers.localization.languages;

import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.datagen.providers.localization.AE2LanguageOrder;
import appeng.datagen.providers.localization.OrderedLanguageProvider;

public class RussianLanguageProvider extends OrderedLanguageProvider {
    public RussianLanguageProvider(PackOutput output) {
        super(output, AppEng.MOD_ID, "ru_ru", AE2LanguageOrder.ORDER);
    }

    @Override
    protected void addTranslations() {
        // Creative tabs
        add("gui.ae2.CreativeTab", "Applied Energistics 2");
        add("gui.ae2.CreativeTabFacades", "Applied Energistics 2  — Фасады");

        // Materials
        add("item.ae2.certus_quartz_crystal", "Кристалл истинного кварца");
        add("item.ae2.charged_certus_quartz_crystal", "Заряженный кристалл истинного кварца");
        add("item.ae2.certus_quartz_dust", "Пыль истинного кварца");

        add("item.ae2.fluix_crystal", "Флюисовый кристалл");
        add("item.ae2.fluix_dust", "Флюисовая пыль");
        add("item.ae2.fluix_pearl", "Флюисовый жемчуг");

        add("item.ae2.silicon", "Кремний");
        add("item.ae2.sky_dust", "Пыль небесного камня");
        add("item.ae2.ender_dust", "Эндер-пыль");

        add("item.ae2.matter_ball", "Шарик материи");
        add("item.ae2.singularity", "Сингулярность");
        add("item.ae2.quantum_entangled_singularity", "Сингулярность квантовой запутанности");

        add("item.ae2.formation_core", "Ядро формирования");
        add("item.ae2.annihilation_core", "Ядро уничтожения");
        add("item.ae2.wireless_receiver", "Беспроводной приёмник");
        add("item.ae2.wireless_booster", "Беспроводной усилитель");

        // Inscriber presses, printed circuits and processors
        add("item.ae2.silicon_press", "Кремниевый пресс для высекателя");
        add("item.ae2.logic_processor_press", "Логический пресс для высекателя");
        add("item.ae2.calculation_processor_press", "Вычислительная пресс для высекателя");
        add("item.ae2.engineering_processor_press", "Инженерный пресс для высекателя");
        add("item.ae2.name_press", "Именующий пресс для высекателя");

        add("item.ae2.printed_silicon", "Печатный кремний");
        add("item.ae2.printed_logic_processor", "Печатная логическая схема");
        add("item.ae2.printed_calculation_processor", "Печатная вычислительная схема");
        add("item.ae2.printed_engineering_processor", "Печатная инженерная схема");

        add("item.ae2.logic_processor", "Логический процессор");
        add("item.ae2.calculation_processor", "Вычислительный процессор");
        add("item.ae2.engineering_processor", "Инженерный процессор");

        // Cables
        add("item.ae2.quartz_fiber", "Кварцевое волокно");
        add("item.ae2.cable_anchor", "Кабельный якорь");
        add("item.ae2.facade", "Кабельный фасад");
        add("block.ae2.cable_bus", "AE2 кабель и/или шина");

        add("item.ae2.fluix_glass_cable", "МЭ флюисовый стеклянный кабель");
        add("item.ae2.black_glass_cable", "МЭ стеклянный чёрный кабель");
        add("item.ae2.blue_glass_cable", "МЭ стеклянный синий кабель");
        add("item.ae2.brown_glass_cable", "МЭ стеклянный коричневый кабель");
        add("item.ae2.cyan_glass_cable", "МЭ стеклянный голубой кабель");
        add("item.ae2.gray_glass_cable", "МЭ стеклянный серый кабель");
        add("item.ae2.green_glass_cable", "МЭ стеклянный зелёный кабель");
        add("item.ae2.light_blue_glass_cable", "МЭ стеклянный светло-синий кабель");
        add("item.ae2.light_gray_glass_cable", "МЭ стеклянный светло-серый кабель");
        add("item.ae2.lime_glass_cable", "МЭ стеклянный лаймовый кабель");
        add("item.ae2.magenta_glass_cable", "МЭ стеклянный пурпурный кабель");
        add("item.ae2.orange_glass_cable", "МЭ стеклянный оранжевый кабель");
        add("item.ae2.pink_glass_cable", "МЭ стеклянный розовый кабель");
        add("item.ae2.purple_glass_cable", "МЭ Glass фиолетовый кабель");
        add("item.ae2.red_glass_cable", "МЭ стеклянный красный кабель");
        add("item.ae2.white_glass_cable", "МЭ стеклянный белый кабель");
        add("item.ae2.yellow_glass_cable", "МЭ стеклянный жёлтый кабель");

        add("item.ae2.fluix_covered_cable", "Флюисовый МЭ покрытый кабель");
        add("item.ae2.black_covered_cable", "Чёрный ME покрытый кабель");
        add("item.ae2.blue_covered_cable", "МЭ покрытый синий кабель");
        add("item.ae2.brown_covered_cable", "МЭ покрытый коричневый кабель");
        add("item.ae2.cyan_covered_cable", "МЭ покрытый голубой кабель");
        add("item.ae2.gray_covered_cable", "МЭ покрытый серый кабель");
        add("item.ae2.green_covered_cable", "МЭ покрытый зелёный кабель");
        add("item.ae2.light_blue_covered_cable", "МЭ покрытый светло-синий кабель");
        add("item.ae2.light_gray_covered_cable", "МЭ покрытый светло-серый кабель");
        add("item.ae2.lime_covered_cable", "МЭ покрытый лаймовый кабель");
        add("item.ae2.magenta_covered_cable", "МЭ покрытый пурпурный кабель");
        add("item.ae2.orange_covered_cable", "МЭ покрытый оранжевый кабель");
        add("item.ae2.pink_covered_cable", "Розовый МЭ Покрытый кабель");
        add("item.ae2.purple_covered_cable", "МЭ покрытый фиолетовый кабель");
        add("item.ae2.red_covered_cable", "МЭ покрытый красный кабель");
        add("item.ae2.white_covered_cable", "МЭ покрытый белый кабель");
        add("item.ae2.yellow_covered_cable", "МЭ покрытый жёлтый кабель");

        add("item.ae2.fluix_smart_cable", "Флюисовый МЭ умный кабель");
        add("item.ae2.black_smart_cable", "МЭ умный чёрный кабель");
        add("item.ae2.blue_smart_cable", "МЭ умный синий кабель");
        add("item.ae2.brown_smart_cable", "МЭ умный коричневый кабель");
        add("item.ae2.cyan_smart_cable", "МЭ умный голубой кабель");
        add("item.ae2.gray_smart_cable", "МЭ умный серый кабель");
        add("item.ae2.green_smart_cable", "МЭ умный зелёный кабель");
        add("item.ae2.light_blue_smart_cable", "МЭ умный светло-синий кабель");
        add("item.ae2.light_gray_smart_cable", "МЭ умный светло-серый кабель");
        add("item.ae2.lime_smart_cable", "МЭ умный лаймовый кабель");
        add("item.ae2.magenta_smart_cable", "МЭ умный пурпурный кабель");
        add("item.ae2.orange_smart_cable", "МЭ умный оранжевый кабель");
        add("item.ae2.pink_smart_cable", "МЭ умный розовый кабель");
        add("item.ae2.purple_smart_cable", "МЭ умный фиолетовый кабель");
        add("item.ae2.red_smart_cable", "МЭ умный красный кабель");
        add("item.ae2.white_smart_cable", "МЭ умный белый кабель");
        add("item.ae2.yellow_smart_cable", "МЭ умный жёлтый кабель");

        add("item.ae2.fluix_covered_dense_cable", "Флюисовый МЭ непрозрачный покрытый кабель");
        add("item.ae2.black_covered_dense_cable", "МЭ непрозрачный покрытый чёрный кабель");
        add("item.ae2.blue_covered_dense_cable", "МЭ непрозрачный покрытый синий кабель");
        add("item.ae2.brown_covered_dense_cable", "МЭ непрозрачный покрытый коричневый кабель");
        add("item.ae2.cyan_covered_dense_cable", "МЭ покрытый голубой кабель");
        add("item.ae2.gray_covered_dense_cable", "МЭ непрозрачный покрытый серый кабель");
        add("item.ae2.green_covered_dense_cable", "МЭ непрозрачный покрытый зелёный кабель");
        add("item.ae2.light_blue_covered_dense_cable", "МЭ непрозрачный покрытый светло-синий кабель");
        add("item.ae2.light_gray_covered_dense_cable", "МЭ непрозрачный покрытый светло-серый кабель");
        add("item.ae2.lime_covered_dense_cable", "МЭ непрозрачный покрытый лаймовый кабель");
        add("item.ae2.magenta_covered_dense_cable", "МЭ непрозрачный покрытый пурпурный кабель");
        add("item.ae2.orange_covered_dense_cable", "МЭ непрозрачный покрытый оранжевый кабель");
        add("item.ae2.pink_covered_dense_cable", "МЭ непрозрачный покрытый розовый кабель");
        add("item.ae2.purple_covered_dense_cable", "МЭ непрозрачный покрытый фиолетовый кабель");
        add("item.ae2.red_covered_dense_cable", "МЭ непрозрачный покрытый красный кабель");
        add("item.ae2.white_covered_dense_cable", "МЭ непрозрачный покрытый белый кабель");
        add("item.ae2.yellow_covered_dense_cable", "МЭ непрозрачный покрытый жёлтый кабель");

        add("item.ae2.fluix_smart_dense_cable", "Флюисовый МЭ непрозрачный умный кабель");
        add("item.ae2.black_smart_dense_cable", "МЭ непрозрачный умный чёрный кабель");
        add("item.ae2.blue_smart_dense_cable", "МЭ непрозрачный умный синий кабель");
        add("item.ae2.brown_smart_dense_cable", "МЭ непрозрачный умный коричневый кабель");
        add("item.ae2.cyan_smart_dense_cable", "МЭ умный голубой кабель");
        add("item.ae2.gray_smart_dense_cable", "МЭ непрозрачный умный серый кабель");
        add("item.ae2.green_smart_dense_cable", "МЭ непрозрачный умный зелёный кабель");
        add("item.ae2.light_blue_smart_dense_cable", "МЭ непрозрачный умный светло-синий кабель");
        add("item.ae2.light_gray_smart_dense_cable", "МЭ непрозрачный умный светло-серый кабель");
        add("item.ae2.lime_smart_dense_cable", "МЭ покрытый умный лаймовый кабель");
        add("item.ae2.magenta_smart_dense_cable", "МЭ непрозрачный умный пурпурный кабель");
        add("item.ae2.orange_smart_dense_cable", "МЭ непрозрачный умный оранжевый кабель");
        add("item.ae2.pink_smart_dense_cable", "МЭ непрозрачный умный розовый кабель");
        add("item.ae2.purple_smart_dense_cable", "МЭ непрозрачный умный фиолетовый кабель");
        add("item.ae2.red_smart_dense_cable", "МЭ непрозрачный умный красный кабель");
        add("item.ae2.white_smart_dense_cable", "МЭ покрытый умный белый кабель");
        add("item.ae2.yellow_smart_dense_cable", "МЭ непрозрачный умный жёлтый кабель");

        // Cable parts
        add("item.ae2.cable_energy_acceptor", "Приёмщик энергии");
        add("item.ae2.cable_interface", "МЭ интерфейс");
        add("item.ae2.cable_pattern_provider", "МЭ поставщик шаблонов");

        add("item.ae2.import_bus", "Мэ шина импорта");
        add("item.ae2.export_bus", "МЭ шина экспорта");
        add("item.ae2.storage_bus", "МЭ шина хранения");
        add("item.ae2.toggle_bus", "МЭ шина переключения");
        add("item.ae2.inverted_toggle_bus", "ME перевёрнутая шина переключения");

        add("item.ae2.formation_plane", "МЭ плоскость формирования");
        add("item.ae2.annihilation_plane", "МЭ плоскость уничтожения");

        add("item.ae2.level_emitter", "МЭ излучатель уровня");
        add("item.ae2.energy_level_emitter", "МЭ излучатель уровня энергии");

        add("item.ae2.monitor", "Ярко-освещённая панель");
        add("item.ae2.semi_dark_monitor", "Освещённая панель");
        add("item.ae2.dark_monitor", "Тёмная световая панель");
        add("item.ae2.storage_monitor", "МЭ монитор хранения");
        add("item.ae2.conversion_monitor", "МЭ монитор превращения");

        add("item.ae2.terminal", "МЭ терминал");
        add("item.ae2.crafting_terminal", "МЭ терминал изготовления");
        add("item.ae2.pattern_encoding_terminal", "МЭ терминал для закодированных шаблонов");
        add("item.ae2.pattern_access_terminal", "МЭ терминал доступа к шаблонам");

        add("item.ae2.me_p2p_tunnel", "МЭ P2P тоннель");
        add("item.ae2.item_p2p_tunnel", "Предметный P2P тоннель");
        add("item.ae2.fluid_p2p_tunnel", "Жидкостный P2P тоннель");
        add("item.ae2.fe_p2p_tunnel", "P2P тоннель энергии");
        add("item.ae2.redstone_p2p_tunnel", "Редстоуновый P2P тоннель");
        add("item.ae2.light_p2p_tunnel", "Светлый P2P тоннель");

        // Network blocks
        add("block.ae2.controller", "МЭ контроллер");
        add("block.ae2.drive", "МЭ накопитель");
        add("block.ae2.chest", "МЭ сундук");
        add("block.ae2.interface", "МЭ интерфейс");
        add("block.ae2.pattern_provider", "МЭ поставщик шаблонов");
        add("block.ae2.io_port", "МЭ порт ввода/вывода");
        add("block.ae2.wireless_access_point", "МЭ беспроводная точка доступа");

        add("block.ae2.quantum_ring", "МЭ квантовое кольцо");
        add("block.ae2.quantum_link", "МЭ камера квантовой связи");

        add("block.ae2.spatial_pylon", "Пространственный пилон");
        add("block.ae2.spatial_io_port", "Пространственный порт ввода/вывода");
        add("block.ae2.spatial_anchor", "Пространственный якорь");

        add("block.ae2.energy_acceptor", "Приёмщик энергии");
        add("block.ae2.energy_cell", "Энергохранилище");
        add("block.ae2.dense_energy_cell", "Плотное энергохранилище");
        add("block.ae2.creative_energy_cell", "Творческое энергохранилище");
        add("block.ae2.vibration_chamber", "Резонирующая камера");
        add("block.ae2.crystal_resonance_generator", "Кристальный резонирующий генератор");

        // Crafting CPU blocks
        add("block.ae2.crafting_unit", "Блок создания");
        add("block.ae2.crafting_accelerator", "Блок обработки создания");
        add("block.ae2.crafting_monitor", "Монитор создания");
        add("block.ae2.matrix_frame", "Каркас матрицы");

        add("block.ae2.1k_crafting_storage", "1К хранилище создания");
        add("block.ae2.4k_crafting_storage", "4К хранилище создания");
        add("block.ae2.16k_crafting_storage", "16К хранилище создания");
        add("block.ae2.64k_crafting_storage", "64К хранилище создания");
        add("block.ae2.256k_crafting_storage", "256К хранилище создания");

        // Machines
        add("block.ae2.inscriber", "Высекатель");
        add("block.ae2.charger", "Зарядник");
        add("block.ae2.crank", "Деревянная рукоять");
        add("block.ae2.molecular_assembler", "Молекулярный сборщик");
        add("block.ae2.growth_accelerator", "Ускоритель роста");
        add("block.ae2.condenser", "Конденсатор материи");
        add("block.ae2.cell_workbench", "Верстак для ячеек");

        // Storage components and cells
        add("item.ae2.cell_component_1k", "1К МЭ компонент хранения");
        add("item.ae2.cell_component_4k", "4К МЭ компонент хранения");
        add("item.ae2.cell_component_16k", "16К МЭ компонент хранения");
        add("item.ae2.cell_component_64k", "64К МЭ компонент хранения");
        add("item.ae2.cell_component_256k", "256К МЭ компонент хранения");

        add("item.ae2.item_cell_housing", "МЭ корпус для предметной ячейки");
        add("item.ae2.item_storage_cell_1k", "1К МЭ предметная ячейка хранения");
        add("item.ae2.item_storage_cell_4k", "4К МЭ предметная ячейка хранения");
        add("item.ae2.item_storage_cell_16k", "16К МЭ предметная ячейка хранения");
        add("item.ae2.item_storage_cell_64k", "64К МЭ предметная ячейка хранения");
        add("item.ae2.item_storage_cell_256k", "256К МЭ предметная ячейка хранения");

        add("item.ae2.fluid_cell_housing", "МЭ корпус для жидкостной ячейки");
        add("item.ae2.fluid_storage_cell_1k", "1К МЭ жидкостная ячейка хранения");
        add("item.ae2.fluid_storage_cell_4k", "4К МЭ жидкостная ячейка хранения");
        add("item.ae2.fluid_storage_cell_16k", "16К МЭ жидкостная ячейка хранения");
        add("item.ae2.fluid_storage_cell_64k", "64К МЭ жидкостная ячейка хранения");
        add("item.ae2.fluid_storage_cell_256k", "256К МЭ жидкостная ячейка хранения");

        add("item.ae2.portable_item_cell_1k", "1К Переносная предметная ячейка");
        add("item.ae2.portable_item_cell_4k", "4К Переносная предметная ячейка");
        add("item.ae2.portable_item_cell_16k", "16К Переносная предметная ячейка");
        add("item.ae2.portable_item_cell_64k", "64К Переносная предметная ячейка");
        add("item.ae2.portable_item_cell_256k", "256К Переносная предметная ячейка");

        add("item.ae2.portable_fluid_cell_1k", "1К Переносная жидкостная ячейка");
        add("item.ae2.portable_fluid_cell_4k", "4К Переносная жидкостная ячейка");
        add("item.ae2.portable_fluid_cell_16k", "16К Переносная жидкостная ячейка");
        add("item.ae2.portable_fluid_cell_64k", "64К Переносная жидкостная ячейка");
        add("item.ae2.portable_fluid_cell_256k", "256К Переносная жидкостная ячейка");

        add("item.ae2.spatial_cell_component_2", "2³ пространственный компонент");
        add("item.ae2.spatial_cell_component_16", "16³ пространственный компонент");
        add("item.ae2.spatial_cell_component_128", "128³ пространственный компонент");
        add("item.ae2.spatial_storage_cell_2", "2³ Пространственная ячейка хранения");
        add("item.ae2.spatial_storage_cell_16", "16³ Пространственная ячейка хранения");
        add("item.ae2.spatial_storage_cell_128", "128³ Пространственная ячейка хранения");

        add("item.ae2.creative_storage_cell", "Творческая МЭ ячейка хранения");
        add("item.ae2.view_cell", "Ячейка просмотра");

        // Upgrade cards
        add("item.ae2.basic_card", "Основа карты");
        add("item.ae2.advanced_card", "Продвинутая карта");

        add("item.ae2.redstone_card", "Редстоуновая карта");
        add("item.ae2.capacity_card", "Карта вместимости");
        add("item.ae2.void_card", "Пустотная карта");
        add("item.ae2.fuzzy_card", "Карта размытости");
        add("item.ae2.speed_card", "Карта ускорения");
        add("item.ae2.inverter_card", "Карта-инвертер");
        add("item.ae2.crafting_card", "Карта изготовления");
        add("item.ae2.equal_distribution_card", "Карта равномерного распределения");
        add("item.ae2.energy_card", "Энергетическая карта");

        // Patterns
        add("item.ae2.blank_pattern", "Пустой шаблон");
        add("item.ae2.crafting_pattern", "Шаблон изготовления");
        add("item.ae2.processing_pattern", "Шаблон обработки");
        add("item.ae2.smithing_table_pattern", "Шаблон кузнечного стола");
        add("item.ae2.stonecutting_pattern", "Шаблон камнерезного станка");

        // Tools
        add("item.ae2.guide", "Руководство");
        add("item.ae2.meteorite_compass", "Метеоритный компас");
        add("item.ae2.memory_card", "Карта памяти");
        add("item.ae2.network_tool", "Сетевой инструмент");

        add("item.ae2.wireless_terminal", "Беспроводной терминал");
        add("item.ae2.wireless_crafting_terminal", "Беспроводной терминал изготовления");

        add("item.ae2.charged_staff", "Заряженный посох");
        add("item.ae2.entropy_manipulator", "Манипулятор энтропии");
        add("item.ae2.color_applicator", "Аппликатор цвета");
        add("item.ae2.matter_cannon", "Материальная пушка");

        add("item.ae2.certus_quartz_wrench", "Гаечный ключ из истинного кварца");
        add("item.ae2.certus_quartz_cutting_knife", "Режущий нож из истинного кварца");
        add("item.ae2.certus_quartz_sword", "Меч из истинного кварца");
        add("item.ae2.certus_quartz_shovel", "Лопата из истинного кварца");
        add("item.ae2.certus_quartz_pickaxe", "Кирка из истинного кварца");
        add("item.ae2.certus_quartz_axe", "Топор из истинного кварца");
        add("item.ae2.certus_quartz_hoe", "Мотыга из истинного кварца");

        add("item.ae2.nether_quartz_wrench", "Гаечный ключ из незер-кварца");
        add("item.ae2.nether_quartz_cutting_knife", "Режущий нож из незер-кварца");
        add("item.ae2.nether_quartz_sword", "Меч из незер-кварца");
        add("item.ae2.nether_quartz_shovel", "Лопата из незер-кварца");
        add("item.ae2.nether_quartz_pickaxe", "Кирка из незер-кварца");
        add("item.ae2.nether_quartz_axe", "Топор из незер-кварца");
        add("item.ae2.nether_quartz_hoe", "Мотыга из незер-кварца");

        add("item.ae2.fluix_upgrade_smithing_template", "Токовое улучшение");
        add("item.ae2.fluix_sword", "Флюисовый меч");
        add("item.ae2.fluix_shovel", "Флюисовая лопата");
        add("item.ae2.fluix_pickaxe", "Токовая кирка");
        add("item.ae2.fluix_axe", "Токовый топор");
        add("item.ae2.fluix_hoe", "Токовая мотыга");

        // Paint balls
        add("item.ae2.black_paint_ball", "Шарик с чёрной краской");
        add("item.ae2.blue_paint_ball", "МЭ шарик с синей краской");
        add("item.ae2.brown_paint_ball", "Шарик с коричневой краской");
        add("item.ae2.cyan_paint_ball", "Шарик с голубой краской");
        add("item.ae2.gray_paint_ball", "Шарик с серой краской");
        add("item.ae2.green_paint_ball", "Шарик с зелёной краской");
        add("item.ae2.light_blue_paint_ball", "Шарик со светло-синей краской");
        add("item.ae2.light_gray_paint_ball", "Шарик со светло-серой краской");
        add("item.ae2.lime_paint_ball", "Шарик с лаймовой краской");
        add("item.ae2.magenta_paint_ball", "Шарик с пурпурной краской");
        add("item.ae2.orange_paint_ball", "Шарик с оранжевой краской");
        add("item.ae2.pink_paint_ball", "Шарик с розовой краской");
        add("item.ae2.purple_paint_ball", "Шарик с фиолетовой краской");
        add("item.ae2.red_paint_ball", "Шарик с красной краской");
        add("item.ae2.white_paint_ball", "Шарик с белой краской");
        add("item.ae2.yellow_paint_ball", "Шарик с жёлтой краской");

        add("item.ae2.black_lumen_paint_ball", "Светлый шарик с чёрной краской");
        add("item.ae2.blue_lumen_paint_ball", "МЭ шарик с синей краской");
        add("item.ae2.brown_lumen_paint_ball", "Светлый шарик с коричневой краской");
        add("item.ae2.cyan_lumen_paint_ball", "Шарик-люмен с голубой краской");
        add("item.ae2.gray_lumen_paint_ball", "Шарик-люмен с серой краской");
        add("item.ae2.green_lumen_paint_ball", "Шарик-люмен с зелёной краской");
        add("item.ae2.light_blue_lumen_paint_ball", "Шарик-люмен со светло-синей краской");
        add("item.ae2.light_gray_lumen_paint_ball", "Шарик-люмен со светло-серой краской");
        add("item.ae2.lime_lumen_paint_ball", "Шарик-люмен с лаймовой краской");
        add("item.ae2.magenta_lumen_paint_ball", "Шарик-люмен с пурпурной краской");
        add("item.ae2.orange_lumen_paint_ball", "Шарик-люмен с оранжевой краской");
        add("item.ae2.pink_lumen_paint_ball", "Шарик-люмен с розовой краской");
        add("item.ae2.purple_lumen_paint_ball", "Шарик-люмен шарик с фиолетовой краской");
        add("item.ae2.red_lumen_paint_ball", "Шарик-люмен с красной краской");
        add("item.ae2.white_lumen_paint_ball", "Шарик-люмен с белой краской");
        add("item.ae2.yellow_lumen_paint_ball", "Шарик-люмен с жёлтой краской");

        // World blocks
        add("block.ae2.flawless_budding_quartz", "Безупречный цветущий блок истинного кварца");
        add("block.ae2.flawed_budding_quartz", "Несовершенный цветущий блок истинного кварца");
        add("block.ae2.chipped_budding_quartz", "Потресканный цветущий блок истинного кварца");
        add("block.ae2.damaged_budding_quartz", "Поврежденный цветущий блок истинного кварца");

        add("block.ae2.small_quartz_bud", "Малый бутон истинного кварца");
        add("block.ae2.medium_quartz_bud", "Средний бутон истинного кварца");
        add("block.ae2.large_quartz_bud", "Большой бутон истинного кварца");
        add("block.ae2.quartz_cluster", "Кластер истинного кварца");

        add("block.ae2.mysterious_cube", "Таинственный куб");
        add("block.ae2.not_so_mysterious_cube", "Не такой уж и таинственный куб");
        add("block.ae2.sky_stone_chest", "Сундук из небесного камня");
        add("block.ae2.smooth_sky_stone_chest", "Сундук из блока небесного камня");
        add("block.ae2.sky_stone_tank", "Бак из небесного камня");

        add("block.ae2.quartz_fixture", "Арматура из заряженного кварца");
        add("block.ae2.light_detector", "Осветительная арматура обнаружения света");
        add("block.ae2.tiny_tnt", "Крохотный динамит");
        add("block.ae2.paint", "Краска");

        // Building blocks
        add("block.ae2.quartz_glass", "Кварцевое стекло");
        add("block.ae2.quartz_vibrant_glass", "Резонирующее кварцевое стекло");

        add("block.ae2.fluix_block", "Блок флюиса");
        add("block.ae2.fluix_slab", "Токовая плита");
        add("block.ae2.fluix_stairs", "Ступени из флюиса");
        add("block.ae2.fluix_wall", "Стена из флюиса");

        add("block.ae2.quartz_block", "Блок истинного кварца");
        add("block.ae2.quartz_slab", "Плиты из истинного кварца");
        add("block.ae2.quartz_stairs", "Ступени из истинного кварца");
        add("block.ae2.quartz_wall", "Стена из истинного кварца");

        add("block.ae2.cut_quartz_block", "Пиленый блок из истинного кварца");
        add("block.ae2.cut_quartz_slab", "Пиленая плита из истинного кварца");
        add("block.ae2.cut_quartz_stairs", "Пиленые ступеньки из истинного кварца");
        add("block.ae2.cut_quartz_wall", "Пиленая стена из истинного кварца");

        add("block.ae2.smooth_quartz_block", "Гладкий небесный кварц");
        add("block.ae2.smooth_quartz_slab", "Гладкие плиты из истинного кварца");
        add("block.ae2.smooth_quartz_stairs", "Ступеньки из гладкого истинного кварца");
        add("block.ae2.smooth_quartz_wall", "Резная стена из истинного кварца");

        add("block.ae2.quartz_bricks", "Кирпичи из истинного кварца");
        add("block.ae2.quartz_brick_slab", "Кирпичная плита из истинного кварца");
        add("block.ae2.quartz_brick_stairs", "Кирпичные ступени из истинного кварца");
        add("block.ae2.quartz_brick_wall", "Кирпичная стена из истинного кварца");

        add("block.ae2.chiseled_quartz_block", "Резной блок из истинного кварца");
        add("block.ae2.chiseled_quartz_slab", "Резная плита из истинного кварца");
        add("block.ae2.chiseled_quartz_stairs", "Резные ступени из истинного кварца");
        add("block.ae2.chiseled_quartz_wall", "Резная стена из истинного кварца");

        add("block.ae2.quartz_pillar", "Столб из истинного кварца");
        add("block.ae2.quartz_pillar_slab", "Колонна из истинного кварца");
        add("block.ae2.quartz_pillar_stairs", "Колонные ступени из истинного кварца");
        add("block.ae2.quartz_pillar_wall", "Колонная стена из истинного кварца");

        add("block.ae2.sky_stone_block", "Небесный камень");
        add("block.ae2.sky_stone_slab", "Небесная плита");
        add("block.ae2.sky_stone_stairs", "Ступени из небесного камня");
        add("block.ae2.sky_stone_wall", "Стена из небесного камня");

        add("block.ae2.smooth_sky_stone_block", "Блок небесного камня");
        add("block.ae2.smooth_sky_stone_slab", "Плита из блока небесного камня");
        add("block.ae2.smooth_sky_stone_stairs", "Ступени из блока небесного камня");
        add("block.ae2.smooth_sky_stone_wall", "Стена из блока небесного камня");

        add("block.ae2.sky_stone_brick", "Кирпичи из небесного камня");
        add("block.ae2.sky_stone_brick_slab", "Плита из небесного камня");
        add("block.ae2.sky_stone_brick_stairs", "Ступени из кирпича небесного камня");
        add("block.ae2.sky_stone_brick_wall", "Стена из кирпича небесного камня");

        add("block.ae2.sky_stone_small_brick", "Малые кирпичи из небесного камня");
        add("block.ae2.sky_stone_small_brick_slab", "Плиты из малого кирпича небесного камня");
        add("block.ae2.sky_stone_small_brick_stairs", "Ступени из малого кирпича небесного камня");
        add("block.ae2.sky_stone_small_brick_wall", "Стена из малого кирпича небесного камня");

        // Internal and development items
        add("item.ae2.missing_content", "Отсутствует содержимое");
        add("item.ae2.wrapped_generic_stack", "Упакованный общий стак");

        add("item.ae2.debug_card", "Карта отладки разработчика");
        add("item.ae2.debug_replicator_card", "Карта-репликатор разработчика");
        add("item.ae2.debug_eraser", "Ластик разработчика");
        add("item.ae2.debug_meteorite_placer", "Расстановщик метеорита разработчика");

        add("block.ae2.debug_cube_gen", "Генератор куба разработчика");
        add("block.ae2.debug_energy_gen", "Генератор энергии разработчика");
        add("block.ae2.debug_item_gen", "Генератор предметов разработчика");
        add("block.ae2.debug_phantom_node", "Фантомный узел разработчика");

        // GUI: screen titles
        add("gui.ae2.MEChest", "МЭ сундук");
        add("gui.ae2.Drive", "МЭ накопитель");
        add("gui.ae2.Interface", "МЭ интерфейс");
        add("gui.ae2.Interfaces", "МЭ интерфейсы");
        add("gui.ae2.CraftingInterface", "МЭ поставщик шаблона");
        add("gui.ae2.IOPort", "МЭ порт входа/выхода");
        add("gui.ae2.Wireless", "Беспроводная точка доступа");
        add("gui.ae2.QuantumLinkChamber", "Камера квантовой связи");

        add("gui.ae2.ImportBus", "МЭ шина импорта");
        add("gui.ae2.ExportBus", "МЭ шина экспорта");
        add("gui.ae2.IOBuses", "МЭ шина импорта/экспорта");
        add("gui.ae2.StorageBus", "Шина хранения");
        add("gui.ae2.FormationPlane", "Плоскость формирования");
        add("gui.ae2.LevelEmitter", "МЭ излучатель уровня");
        add("gui.ae2.EnergyLevelEmitter", "МЭ излучатель уровня энергии");

        add("gui.ae2.ImportBusFluids", "МЭ жидкостная шина импорта");
        add("gui.ae2.ExportBusFluids", "МЭ жидкостная шина экспорта");
        add("gui.ae2.StorageBusFluids", "Жидкостная шина хранения");

        add("gui.ae2.Inscriber", "Высекатель");
        add("gui.ae2.MolecularAssembler", "Молекулярный сборщик");
        add("gui.ae2.Condenser", "Конденсатор материи");
        add("gui.ae2.VibrationChamber", "Вибрационная камера");
        add("gui.ae2.CellWorkbench", "Верстак для ячеек");
        add("gui.ae2.SkyChest", "Сундук из небесного камня");
        add("gui.ae2.SpatialIOPort", "Пространственный порт ввода/вывода");
        add("gui.ae2.SpatialAnchor", "Пространственный якорь");

        add("gui.ae2.Terminal", "Терминал");
        add("gui.ae2.CraftingTerminal", "Терминал изготовления");
        add("gui.ae2.PatternEncoding", "Кодирование шаблона");
        add("gui.ae2.PatternAccessTerminal", "МЭ терминал интерфейсов");
        add("gui.ae2.PatternAccessTerminalShort", "МЭ Терминал инт.");
        add("gui.ae2.WirelessTerminal", "Беспроводной терм.");
        add("gui.ae2.WirelessTerminals", "Беспроводной терминал");
        add("gui.ae2.PortableCell", "Переносная ячейка");
        add("gui.ae2.PortableCells", "Переносные ячейки");
        add("gui.ae2.StorageCells", "МЭ ячейки хранения");

        add("gui.ae2.NetworkTool", "Сетевой инструмент");
        add("gui.ae2.UpgradeToolbelt", "Ремень инструментов для улучшений");
        add("gui.ae2.QuartzCuttingKnife", "Кварцевый режущий нож");
        add("gui.ae2.QuartzTools", "Кварцевые инструменты");
        add("gui.ae2.Priority", "Приоритет");
        add("gui.ae2.PriorityInsertionHint", "Вставка: Сначала более высокий приоритет");
        add("gui.ae2.PriorityExtractionHint", "Извлечение: Сначала более низкий приоритет");

        // GUI: buttons and words used in several screens
        add("gui.ae2.Next", "Далее");
        add("gui.ae2.Start", "Начать");
        add("gui.ae2.Cancel", "Отмена");
        add("gui.ae2.Suspend", "Приостановить");
        add("gui.ae2.Resume", "Возобновить");
        add("gui.ae2.Set", "Задать");
        add("gui.ae2.Clean", "Очистить");
        add("gui.ae2.Config", "Конфиг");
        add("gui.ae2.Yes", "Да");
        add("gui.ae2.No", "Нет");
        add("gui.tooltips.ae2.On", "Вкл.");
        add("gui.tooltips.ae2.Off", "Выкл.");

        add("gui.ae2.And", "и");
        add("gui.ae2.Or", "или");
        add("gui.ae2.Of", "из");
        add("gui.ae2.With", "с");
        add("gui.ae2.Nothing", "Ничего");
        add("gui.ae2.Empty", "Пустой");
        add("gui.ae2.Blank", "Пустой");
        add("gui.ae2.Deprecated", "Устарело");
        add("gui.tooltips.ae2.NoSuchMessage", "Нет такого сообщения");

        add("gui.ae2.Items", "Предметы");
        add("gui.ae2.Fluids", "Жидкости");
        add("gui.ae2.Types", "Видов");
        add("gui.ae2.Stored", "Хранится");
        add("gui.ae2.StoredItems", "Хранящиеся предметы");
        add("gui.ae2.StoredFluids", "Хранящиеся жидкости");
        add("gui.ae2.Stores", "Хранит");
        add("gui.tooltips.ae2.Amount", "Кол-во: %d");

        add("gui.ae2.SelectAmount", "Выбрать кол-во");
        add("gui.ae2.InvalidNumber", "Пожалуйста, введите число или математическое выражение, например: 3*4");
        add("gui.ae2.NumberNonInteger", "Должно быть целым числом");
        add("gui.ae2.NumberLessThanMinValue", "Введите число большее или равное %s");
        add("gui.ae2.NumberGreaterThanMaxValue", "Укажите число, меньше или равное %s");

        add("gui.tooltips.ae2.LeftClick", "ЛКМ");
        add("gui.tooltips.ae2.RightClick", "ПКМ");
        add("gui.tooltips.ae2.MiddleClick", "СКМ");
        add("gui.tooltips.ae2.MouseButton", "Кнопка мыши %d");
        add("gui.tooltips.ae2.SetAction", "%s: Установить %s");
        add("gui.tooltips.ae2.StoreAction", "%s: содержит %s");
        add("gui.tooltips.ae2.ModifyAmountAction", "%s: Изменить количество");
        add("gui.ae2.PressShiftForFullList", "Нажмите [Shift] для полного списка");

        add("gui.tooltips.ae2.OpenGuide", "Открыть руководство");
        add("gui.tooltips.ae2.OpenGuideDetail", "Получить помощь из руководства AE2");
        add("gui.tooltips.ae2.Clear", "Очистить");
        add("gui.tooltips.ae2.ClearSettings", "Очистить конфиг/параметры");

        add("gui.tooltips.ae2.DurationFormatDays", "%sдн.");
        add("gui.tooltips.ae2.DurationFormatHours", "%sч.");
        add("gui.tooltips.ae2.DurationFormatMinutes", "%sмин.");
        add("gui.tooltips.ae2.DurationFormatSeconds", "%sсек.");
        add("gui.ae2.ETAFormat", "HH:mm:ss");

        add("gui.tooltips.ae2.SideAny", "любая сторона");
        add("gui.tooltips.ae2.SideTop", "сверху");
        add("gui.tooltips.ae2.SideBottom", "снизу");
        add("gui.tooltips.ae2.SideFront", "спереди");
        add("gui.tooltips.ae2.SideBack", "назад");
        add("gui.tooltips.ae2.SideLeft", "слева");
        add("gui.tooltips.ae2.SideRight", "справа");
        add("gui.tooltips.ae2.CanInsertFrom", "Можно вставить из %s");
        add("gui.tooltips.ae2.CanExtractFrom", "Можно извлечь из %s");

        add("gui.ae2.units.appliedenergistics", "АЕ");
        add("gui.ae2.units.fe", "FE");
        add("gui.tooltips.ae2.PowerUnits", "Единицы энергии");

        add("gui.ae2.Fluix", "Флюисовый");
        add("gui.ae2.Lumen", "Люмен");
        add("gui.ae2.Black", "Чёрный");
        add("gui.ae2.Blue", "Синий");
        add("gui.ae2.Brown", "Коричневый");
        add("gui.ae2.Cyan", "Голубой");
        add("gui.ae2.Gray", "Серый");
        add("gui.ae2.Green", "Зелёный");
        add("gui.ae2.LightBlue", "Светло-синий");
        add("gui.ae2.LightGray", "Светло-серый");
        add("gui.ae2.Lime", "Лаймовый");
        add("gui.ae2.Magenta", "Пурпурный");
        add("gui.ae2.Orange", "Оранжевый");
        add("gui.ae2.Pink", "Розовый");
        add("gui.ae2.Purple", "Фиолетовый");
        add("gui.ae2.Red", "Красный");
        add("gui.ae2.White", "Белый");
        add("gui.ae2.Yellow", "Жёлтый");

        // GUI: settings buttons
        add("gui.tooltips.ae2.RedstoneMode", "Режим красного камня");
        add("gui.tooltips.ae2.AlwaysActive", "Всегда активен");
        add("gui.tooltips.ae2.ActiveWithoutSignal", "Активен без сигнала");
        add("gui.tooltips.ae2.ActiveWithSignal", "Активируется сигналом");
        add("gui.tooltips.ae2.ActiveOnPulse", "Активируется 1 раз за импульс");

        add("gui.tooltips.ae2.LevelType", "Тип уровня");
        add("gui.tooltips.ae2.LevelType_Item", "Предмет");
        add("gui.tooltips.ae2.LevelType_Energy", "Энергия");
        add("gui.tooltips.ae2.EmitLevelsBelow", "Излучать, когда уровни находятся ниже предела.");
        add("gui.tooltips.ae2.EmitLevelAbove", "Излучать, когда уровни находятся выше или равны пределу.");

        add("gui.tooltips.ae2.EmitterMode", "Режим излучателя изготовления");
        add("gui.tooltips.ae2.CraftViaRedstone", "Излучать сигнал красного камня для изготовления предмета.");
        add("gui.tooltips.ae2.EmitWhenCrafting", "Излучать сигнал красного камня, когда предмет изготавливается.");

        add("gui.tooltips.ae2.Craft", "Поведение изготовления");
        add("gui.tooltips.ae2.CraftOnly",
                "Не использовать имеющиеся в наличии предметы, только изготавливать предметы при экспорте.");
        add("gui.tooltips.ae2.CraftEither",
                "Использовать имеющиеся в наличии предметы, или изготавливать предметы при экспорте.");

        add("gui.tooltips.ae2.FuzzyMode", "Размытое сравнение");
        add("gui.tooltips.ae2.FZIgnoreAll", "Любое соответствие");
        add("gui.tooltips.ae2.FZPercent_25", "Разделить урон на 25%");
        add("gui.tooltips.ae2.FZPercent_50", "Разделить урон на 50%");
        add("gui.tooltips.ae2.FZPercent_75", "Разделить урон на 75%");
        add("gui.tooltips.ae2.FZPercent_99", "Разделите поврежденные предметы");

        add("gui.tooltips.ae2.IOMode", "Режим ввода/вывода");
        add("gui.tooltips.ae2.Read", "Только извлекать");
        add("gui.tooltips.ae2.Write", "Только вставка");
        add("gui.tooltips.ae2.ReadWrite", "Двусторонний");

        add("gui.tooltips.ae2.FilterOnExtract", "Отфильтрованные операции");
        add("gui.tooltips.ae2.FilterOnExtractEnabled", "Фильтровать при вставке и извлечении.");
        add("gui.tooltips.ae2.FilterOnExtractDisabled", "Фильтровать только при вставке.");

        add("gui.tooltips.ae2.ReportInaccessibleItems", "Сообщать о недоступных предметах");
        add("gui.tooltips.ae2.ReportInaccessibleItemsYes", "Да: Предметы, которые нельзя извлечь будут видимы.");
        add("gui.tooltips.ae2.ReportInaccessibleItemsNo", "Нет: Будут видимы только извлекаемые предметы.");
        add("gui.tooltips.ae2.ReportInaccessibleFluids", "Сообщать о недоступных жидкостях");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsYes", "Да: Жидкости, которые нельзя извлечь будут видимы.");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsNo", "Нет: Будут видимы только извлекаемые жидкости.");

        add("gui.tooltips.ae2.PartitionStorage", "Раздел хранилища");
        add("gui.tooltips.ae2.PartitionStorageHint", "Настраивает раздел на основе нынешних хранящихся предметов.");
        add("gui.ae2.CopyMode", "Режим копирования");
        add("gui.ae2.CopyModeDesc",
                "Контролирует, очищено ли содержимое панели конфигурации, если твоё хранилище убрано.");

        add("gui.tooltips.ae2.BlockPlacement", "Размещение блоков");
        add("gui.tooltips.ae2.BlockPlacementYes", "Блоки будут размещаться как блоки.");
        add("gui.tooltips.ae2.BlockPlacementNo", "Блоки будут выпадать как предметы.");

        add("gui.tooltips.ae2.SchedulingMode", "Режим планирования");
        add("gui.tooltips.ae2.SchedulingModeDefault",
                "Экспортировать первый предмет до тех пор, пока сеть не будет пуста, затем попробуй следующие.");
        add("gui.tooltips.ae2.SchedulingModeRoundRobin", "Экспортировать используя циклический режим.");
        add("gui.tooltips.ae2.SchedulingModeRandom", "Экспортировать предметы в случайном режиме.");

        add("gui.tooltips.ae2.InterfaceBlockingMode", "Режим блокирования");
        add("gui.tooltips.ae2.Blocking", "Не выталкивать изготавливающие предметы, если инвентарь содержит предметы.");
        add("gui.tooltips.ae2.NonBlocking", "Игнорировать содержимое целевого инвентаря.");
        add("gui.tooltips.ae2.InterfaceCraftingMode", "Режим изготовления");
        add("gui.tooltips.ae2.InterfaceSetStockAmount", "Устанавливайте уровни запасов");

        add("gui.tooltips.ae2.LockCraftingMode", "Заблокировать создание");
        add("gui.tooltips.ae2.LockCraftingModeNone", "Никогда");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneHigh", "С сигналом редстоуна");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneLow", "Без сигнала редстоуна");
        add("gui.tooltips.ae2.LockCraftingUntilRedstonePulse", "До получения импульса красного камня");
        add("gui.tooltips.ae2.LockCraftingUntilResultReturned",
                "До того, как будет возвращён основной результат создания");
        add("gui.ae2.CraftingLockIsLocked", "Создание заблокировано");
        add("gui.ae2.CraftingLockIsUnlocked", "Создание разблокировано");

        add("gui.tooltips.ae2.TransferDirection", "Направление передачи");
        add("gui.tooltips.ae2.TransferToStorageCell", "Передать данные в ячейку хранения");
        add("gui.tooltips.ae2.TransferToNetwork", "Передать данные в сеть");

        add("gui.tooltips.ae2.OperationMode", "Режим работы");
        add("gui.tooltips.ae2.MoveWhenEmpty", "Перемещать к выходу, когда пуст.");
        add("gui.tooltips.ae2.MoveWhenWorkIsDone", "Перемещать к выходу, когда работа сделана.");
        add("gui.tooltips.ae2.MoveWhenFull", "Перемещать к выходу, когда полон.");

        add("gui.tooltips.ae2.CondenserOutput", "МЭ конденсатор - Выход");
        add("gui.tooltips.ae2.Trash", "Уничтожить предметы");
        add("gui.tooltips.ae2.MatterBalls", "Конденсировать в шары материи\n%s за предмет.");
        add("gui.tooltips.ae2.Singularity", "Конденсировать в сингулярности\n%s за предмет");

        add("gui.tooltips.ae2.InscriberSideness", "Режим доступа автоматизации");
        add("gui.tooltips.ae2.InscriberSidenessSeparate",
                "Автоматизация может получать доступ к слотам с определённых сторон. Верхние и нижние слоты могут использоваться для извлечения.");
        add("gui.tooltips.ae2.InscriberSidenessCombined",
                "Автоматизация может получать доступ к любому слоту с любой стороны. Входные слоты нельзя использовать для извлечения.");
        add("gui.tooltips.ae2.AutoExport", "Авто-экспорт");
        add("gui.tooltips.ae2.AutoExportOn",
                "Произведённые предметы будут автоматически экспортироваться через любую сторону, используемую для извлечения.");
        add("gui.tooltips.ae2.AutoExportOff", "Произведенные предметы не будут автоматически экспортироваться.");
        add("gui.tooltips.ae2.InscriberBufferSize", "Размер стака для входного слота");
        add("gui.tooltips.ae2.InscriberBufferHigh", "Стак до 64");
        add("gui.tooltips.ae2.InscriberBufferLow", "Стак до 4");
        add("gui.tooltips.ae2.InscriberBufferVeryLow", "Стак до 1");

        add("gui.tooltips.ae2.OverlayMode", "Режим наложения");
        add("gui.tooltips.ae2.OverlayModeYes", "Показывает загруженную область в мире.");
        add("gui.tooltips.ae2.OverlayModeNo", "Загруженная область скрыта.");

        add("gui.ae2.TransparentFacades", "Прозрачные фасады");
        add("gui.ae2.TransparentFacadesHint",
                "Управляет видимостью фасадов, пока сетевой инструмент находится у тебя в горячей панели.");

        // GUI: terminals
        add("gui.tooltips.ae2.SortBy", "Сортировать по");
        add("gui.tooltips.ae2.ItemName", "Название предмета");
        add("gui.tooltips.ae2.NumberOfItems", "Кол-во предметов");
        add("gui.tooltips.ae2.Mod", "Мод");
        add("gui.tooltips.ae2.SortOrder", "Порядок сортировки");
        add("gui.tooltips.ae2.Ascending", "По возрастанию");
        add("gui.tooltips.ae2.Descending", "По убыванию");

        add("gui.tooltips.ae2.View", "Вид");
        add("gui.tooltips.ae2.StoredItems", "Запасено предметов");
        add("gui.tooltips.ae2.StoredCraftable", "Запасено / Изготавливаемое");
        add("gui.tooltips.ae2.Craftable", "Изготавливаемый");
        add("gui.tooltips.ae2.TypeFilter", "Типы фильтра");
        add("gui.ae2.ConfigureVisibleTypes", "Настройка видимых типов");
        add("gui.ae2.ConfigureImportedTypes", "Настройка типов импорта");
        add("gui.ae2.TerminalViewCellsTooltip", "Просмотр ячеек");

        add("gui.tooltips.ae2.TerminalStyle", "Стиль терминала");
        add("gui.tooltips.ae2.TerminalStyle_Small", "Малый центрированный терминал");
        add("gui.tooltips.ae2.TerminalStyle_Medium", "Средний центрованный терминал");
        add("gui.tooltips.ae2.TerminalStyle_Tall", "Высокий центрированный терминал");
        add("gui.tooltips.ae2.TerminalStyle_Full", "Полноразмерный терминал");

        add("gui.ae2.TerminalSettingsTitle", "Настройки терминала");
        add("gui.tooltips.ae2.TerminalSettings", "Настройки терминала");
        add("gui.ae2.TerminalSettingsPinAutoCraftedItems",
                "Закреплять автоматически созданные предметы в первую строку");
        add("gui.ae2.TerminalSettingsNotifyForFinishedJobs",
                "Уведомлять о завершенных работах по созданию (требуется беспроводной терминал)");
        add("gui.ae2.TerminalSettingsClearGridOnClose",
                "Автоматически очищать сетку терминала при закрытии (если применимо)");

        add("gui.ae2.SearchPlaceholder", "Поиск...");
        add("gui.ae2.SearchTooltip", "Поиск по названию");
        add("gui.ae2.SearchTooltipModId", "Используйте @ для поиска по моду (@ae2)");
        add("gui.ae2.SearchTooltipItemId", "Используйте * для поиска по идентификатору (*ячейка)");
        add("gui.ae2.SearchTooltipTag", "Используйте # для поиска по тегам (#ingot)");
        add("gui.ae2.SearchTooltipToolTips", "Используйте $ для поиска в подсказках ($looting)");

        add("gui.ae2.SearchSettingsTitle", "Режим поисковой строки");
        add("gui.tooltips.ae2.SearchSettingsTooltip", "Показать настройки поиска");
        add("gui.ae2.SearchSettingsUseInternalSearch", "Использовать AE");
        add("gui.ae2.SearchSettingsUseExternalSearch", "Использовать %s");
        add("gui.ae2.SearchSettingsAutoFocus", "Автофокус при открытии");
        add("gui.ae2.SearchSettingsRememberSearch", "Запомнить последний поиск");
        add("gui.ae2.SearchSettingsClearExternal", "Очистить %s поиск при открытии");
        add("gui.ae2.SearchSettingsSyncWithExternal", "Синхронизация с %s поиском");
        add("gui.ae2.SearchSettingsReplaceWithExternal", "Заменить с %s поиском");

        add("gui.tooltips.ae2.FilterMode", "Режим фильтра поиска");
        add("gui.tooltips.ae2.FilterModeClear", "Очищать при каждом открытии.");
        add("gui.tooltips.ae2.FilterModeKeep", "Возобновить предыдущий фильтр поиска.");
        add("gui.tooltips.ae2.InventoryTweaks", "Настройки инвентаря");
        add("gui.tooltips.ae2.TrashController", "Удаление через нажатие Shift / Пробел.");

        add("gui.tooltips.ae2.StoredAmount", "Хранится: %s");
        add("gui.tooltips.ae2.RequestableAmount", "Запрашиваемое количество: %s");
        add("gui.tooltips.ae2.Serial", "Серийный номер: %d");
        add("gui.ae2.ShowingOf", "Показано %d из %d");

        add("gui.tooltips.ae2.Stash", "Хранить предметы");
        add("gui.tooltips.ae2.StashDesc", "Возвращает предметы в сетку создания, в сетевое хранилище.");
        add("gui.tooltips.ae2.StashToPlayer", "Забрать предметы");
        add("gui.tooltips.ae2.StashToPlayerDesc", "Возвращает предметы из сетки создания в инвентарь игрока.");

        add("gui.tooltips.ae2.InterfaceTerminalDisplayMode", "Режим отображения");
        add("gui.tooltips.ae2.ShowAllProviders", "Отобразить все поставщики шаблонов");
        add("gui.tooltips.ae2.ShowVisibleProviders", "Отобразить видимые поставщики шаблонов");
        add("gui.tooltips.ae2.ShowNonFullProviders", "Отобразить видимые поставщики шаблонов с пустыми слотами");
        add("gui.ae2.PatternAccessTerminalHint", "Показывать или скрывать в терминале интерфейсов.");
        add("gui.ae2.AttachedTo", "Присоединён к: %s");
        add("gui.ae2.Unattached", "Не присоединён");
        add("gui.ae2.AdjacentToDifferentMachines", "Рядом с разными механизмами");

        // GUI: autocrafting
        add("gui.ae2.AutoCrafting", "Автокрафт");
        add("gui.ae2.CraftingPlan", "План изготовления - %s");
        add("gui.ae2.PartialPlan", "Частичный план (отсутствуют ингредиенты)");
        add("gui.ae2.CraftingStatus", "Статус изготовления");
        add("gui.ae2.CraftingCPUs", "ЦП изготовления");
        add("gui.ae2.CPUs", "ЦП");
        add("gui.ae2.SelectedCraftingCPU", "ЦП изготовления: %s");
        add("gui.ae2.NoCraftingCPUs", "Нет доступных ЦП изготовления");
        add("gui.ae2.NoCraftingJobs", "Нет активных заданий изготовления");
        add("gui.ae2.Automatic", "Автоматически");

        add("gui.ae2.CalculatingWait", "Вычисление, подождите...");
        add("gui.ae2.BytesUsed", "Использовано %s байт");
        add("gui.ae2.ConfirmCraftCpuStatus", "Хранилище: %s : Сопроцессоры: %s");
        add("gui.ae2.ConfirmCraftNoCpu", "Хранилище: N/A : Сопроцессоры: N/A");

        add("gui.ae2.FromStorage", "Доступно: %s");
        add("gui.ae2.Missing", "Отсутствует: %s");
        add("gui.ae2.ToCraft", "Изготовить: %s");
        add("gui.ae2.Crafting", "Изготовление: %s");
        add("gui.ae2.Scheduled", "Заплан-но: %s");

        add("gui.tooltips.ae2.CpuSelectionMode", "Режим автоматического выбора CPU");
        add("gui.tooltips.ae2.CpuSelectionModeAny", "Для запросов игроков или автоматизации");
        add("gui.tooltips.ae2.CpuSelectionModePlayersOnly", "Только для запросов игроков");
        add("gui.tooltips.ae2.CpuSelectionModeAutomationOnly", "Только для запросов автоматизации");

        add("gui.tooltips.ae2.CpuStatusStorage", "Ёмкость хранилища: %s");
        add("gui.tooltips.ae2.CpuStatusCoProcessor", "%s Со-процессор");
        add("gui.tooltips.ae2.CpuStatusCoProcessors", "%s Со-процессоры");
        add("gui.tooltips.ae2.CpuStatusCrafting", "Создание %s");
        add("gui.tooltips.ae2.CpuStatusCraftedIn", "Создано %s в %s");

        add("gui.ae2.CraftErrorIncompletePlan", "Незавершенный план не может быть представлен.");
        add("gui.ae2.CraftErrorMissingIngredient", "Некоторые ингредиенты не удалось извлечь из сети.");
        add("gui.ae2.CraftErrorCpuBusy", "Выбранный процессор уже работает над другим проектом.");
        add("gui.ae2.CraftErrorCpuOffline", "Выбранный CPU отключен.");
        add("gui.ae2.CraftErrorCpuTooSmall", "Выбранный процессор не имеет достаточного объема памяти.");
        add("gui.ae2.CraftErrorNoCpuFound", "В сети нет ЦП создания.");
        add("gui.ae2.CraftErrorNoSuitableCpu", "Ни один из производственных процессоров не подходит для этой работы.");
        add("gui.ae2.CraftErrorNoSuitableCpuBusy", "%d занят");
        add("gui.ae2.CraftErrorNoSuitableCpuOffline", "%d офлайн");
        add("gui.ae2.CraftErrorNoSuitableCpuTooSmall", "%d слишком мал");
        add("gui.ae2.CraftErrorNoSuitableCpuExcluded", "%d исключено");
        add("gui.ae2.CraftErrorReplan", "Перепланировать");
        add("gui.ae2.CraftErrorRetry", "Повторная попытка");

        add("gui.ae2.ToastCraftingJobFinishedTitle", "Автоматическое создание завершено");
        add("gui.ae2.ToastCraftingJobFinishedText", "%d %s");

        add("gui.tooltips.ae2.CpuStatusSuspended", "Приостановлен");

        // GUI: patterns
        add("gui.ae2.Patterns", "Шаблоны");
        add("gui.ae2.CraftingPattern", "Шаблоны крафта");
        add("gui.ae2.ProcessingPattern", "Шаблон обработки");
        add("gui.ae2.SmithingTablePattern", "Шаблон кузнечного стола");
        add("gui.ae2.StonecuttingPattern", "Шаблон камнереза");
        add("gui.ae2.Encoded", "Закодирован");
        add("gui.ae2.InvalidPattern", "Неверный шаблон");

        add("gui.ae2.Crafts", "Изготавливает");
        add("gui.ae2.Produces", "Производит");
        add("gui.ae2.PatternTooltipSubstitutions", "Заменяет альтернативные предметы");
        add("gui.ae2.PatternTooltipFluidSubstitutions", "Использует жидкости напрямую");

        add("gui.tooltips.ae2.Encode", "Закодировать шаблон");
        add("gui.tooltips.ae2.EncodeDescription",
                "Запишите введённый шаблон в текущий закодированный шаблон, или на пустой доступный шаблон.");
        add("gui.tooltips.ae2.CycleProcessingOutput", "Циклические выходы");
        add("gui.tooltips.ae2.CycleProcessingOutputTooltip", "Изменить первичный выход этого шаблона");

        add("gui.ae2.PatternEncoding.primary_processing_result_tooltip", "Основной результат обработки");
        add("gui.ae2.PatternEncoding.primary_processing_result_hint",
                "Может быть запрошен через автоматизированную систему изготовления.");
        add("gui.ae2.PatternEncoding.secondary_processing_result_tooltip", "Вторичный результат обработки");
        add("gui.ae2.PatternEncoding.secondary_processing_result_hint",
                "Нельзя запросить напрямую через автоматизированную систему изготовления, но будет использоваться перед запасёнными предметами в многостадийных рецептах.");

        add("gui.tooltips.ae2.SubstitutionsOn", "Замещения включены");
        add("gui.tooltips.ae2.SubstitutionsDescEnabled", "Нажмите, чтобы предотвратить замену предметов в рецепте.");
        add("gui.tooltips.ae2.SubstitutionsOff", "Замещения выключены");
        add("gui.tooltips.ae2.SubstitutionsDescDisabled",
                "Нажмите, чтобы разрешить альтернативные предметы в рецепте.");
        add("gui.tooltips.ae2.FluidSubstitutions", "Замещение жидкости");
        add("gui.tooltips.ae2.FluidSubstitutionsDescEnabled",
                "Попробуй использовать жидкости вместо предметов.\nВзаимозаменяемые ингредиенты отмечены в зелёный цвет.");
        add("gui.tooltips.ae2.FluidSubstitutionsDescDisabled", "Не использовать жидкости.");

        add("gui.ae2.ReturnInventory", "Вернуться в инвентарь");

        // GUI: storage cells and upgrades
        add("gui.ae2.MENetworkStorage", "МЭ сетевое хранилище");
        add("gui.ae2.ExternalStorage", "Внешнее хранилище (%s)");
        add("gui.ae2.CantStoreItems", "Невозможно сохранить содержимое!");
        add("gui.ae2.CantFitInsideStorageCell", "Этот предмет не помещается в другие ячейки хранения");
        add("gui.ae2.IncompatibleWithCell", "Несовместимо с ячейкой");

        add("gui.ae2.Partitioned", "Разделён");
        add("gui.ae2.Included", "Включён");
        add("gui.ae2.Excluded", "Исключено");
        add("gui.ae2.Precise", "Точная");
        add("gui.ae2.Fuzzy", "Размытое");

        add("gui.ae2.Unformatted", "Не форматированный");
        add("gui.ae2.SerialNumber", "Серийный номер: %s");
        add("gui.ae2.StoredSize", "Хранящиеся размер: %dx%dx%d");
        add("gui.ae2.SpatialCapacity", "Вместимость: %dx%dx%d");

        add("gui.ae2.StorageCellTooltipUpgrades", "Улучшения:");
        add("gui.ae2.CompatibleUpgrades", "Совместимые улучшения:");
        add("gui.ae2.CompatibleUpgrade", "%s (%s)");
        add("gui.tooltips.ae2.SupportedBy", "Поддерживается:");

        // GUI: network, energy, wireless and spatial IO
        add("gui.ae2.NetworkDetails", "Подробности сети (%d каналов)");
        add("gui.ae2.ChannelEnergyDrain", "Пассивное потребление канала: %s");
        add("gui.ae2.EnergyDrain", "Пассивное потребление: %s");
        add("gui.ae2.EnergyGenerationCapacity", "Объём генерации: %s");
        add("gui.ae2.PowerInputRate", "Генерирование энергии: %s");
        add("gui.ae2.PowerUsageRate", "Использование энергии: %s");
        add("gui.ae2.StoredEnergy", "Накопленная энергия");
        add("gui.ae2.Installed", "Установлено: %s");
        add("gui.ae2.NoChannel", "Отсутствует канал");
        add("gui.ae2.OutOfPower", "Нет питания");

        add("gui.ae2.Linked", "Сопряжён");
        add("gui.ae2.Unlinked", "Не сопряжённый");
        add("gui.ae2.WirelessRange", "Диапазон: %s метров");
        add("gui.tooltips.ae2.LinkWirelessTerminal", "Привяжите беспроводной терминал здесь");
        add("gui.tooltips.ae2.PlaceWirelessBooster", "Увеличение радиуса с помощью беспроводного улучшения");
        add("gui.ae2.InvalidSingularity", "Неверная сингулярность");

        add("gui.ae2.StoredPower", "Накопленная энергия: %s");
        add("gui.ae2.MaxPower", "Макс. энергия: %s");
        add("gui.ae2.RequiredPower", "Требуется энергии: %s");
        add("gui.ae2.Efficiency", "Эффективность: %s%%");
        add("gui.ae2.SCSSize", "SCS размер: %sx%sx%s");
        add("gui.ae2.SCSInvalid", "SCS размер: Неверный");

        add("gui.ae2.SpatialAnchorStatistics", "Статистика сети");
        add("gui.ae2.SpatialAnchorUsedPower", "Использование энергии: %s");
        add("gui.ae2.SpatialAnchorLoadedChunks", "Загружено чанков: %s");
        add("gui.ae2.SpatialAnchorAll", "Охват: %d чанков в %d мирах");
        add("gui.ae2.SpatialAnchorAllLoaded", "Загружено: %d чанков в %d мирах");

        // Item tooltips and recipe hints
        add("gui.ae2.MysteriousQuote", "\"Через других мы становимся самими собой\"");
        add("gui.ae2.NotSoMysteriousQuote", "\"Так далеко, неважно, как близко\"");
        add("gui.tooltips.ae2.DoesntDespawn", "Этот предмет не будет исчезать.");

        add("gui.ae2.CanBeEnchanted", "Можно зачаровать");
        add("gui.ae2.IncreasedEnergyUseFromEnchants", "Зачарования увеличивают расход энергии");
        add("gui.ae2.IntrinsicEnchant", "Всегда имеет не менее %s");
        add("gui.ae2.TankBucketCapacity", "Может хранить до %d ведер");
        add("gui.ae2.TankAmount", "Кол-во: %d");
        add("gui.ae2.TankCapacity", "Вместительность: %d");

        add("gui.ae2.Facade", "Фасад (%s)");
        add("gui.ae2.FacadeCrafting", "Изготовление фасадов");
        add("gui.ae2.PutAFluixBlock", "Поместите здесь флюисовый блок");
        add("gui.ae2.PutAQuartzTool", "Поместите здесь оружие или инструмент из кварца");

        add("gui.ae2.P2PAttunementEnergy", "Переносное энергетическое хранилище (т.е. Батарейки)");
        add("gui.ae2.P2PAttunementFluid", "Переносное жидкостное хранилище (т.е. Резервуары, ведра)");
        add("gui.ae2.OCTunnel", "OpenComputers");
        add("gui.ae2.PressureTunnel", "Давление");

        add("gui.ae2.InWorldCrafting", "AE2 изготовления в мире");
        add("gui.ae2.CertusQuartzObtain",
                "Истинный кварц растёт на блоках цветущего истинного кварца, которые можно найти в метеоритах или создать из обычных блоков истинного кварца.");
        add("gui.ae2.inWorldCraftingPresses",
                "Разбив загадочный куб, можно получить прессы. Загадочные Кубы находятся в центре метеоритов, которые можно найти во всем мире. Они могут быть найдены с помощью метеоритных компасов.");
        add("gui.ae2.inWorldSingularity",
                "Чтобы изготовить, брось 1 сингулярность и 1 пыль Края, и побуди взрыв в пределе диапазона предметов.");
        add("gui.ae2.TransformTypeExplode", "Взрывать");
        add("gui.ae2.TransformTypeThrowInFluid", "Бросить в %s");

        add("gui.ae2.OfSecondOutput", "Вероятность вторичного выхода : %1$d%%");
        add("gui.ae2.NoSecondOutput", "Нет вторичного выхода");
        add("gui.ae2.MultipleOutputs", "%1$d%% вторичного, %2$d%% третичного выхода.");

        // Chat and action bar messages
        add("chat.ae2.LoadedSettings", "Из карты памяти выгружена конфигурация устройства.");
        add("chat.ae2.SavedSettings", "Скопирована в карту памяти текущая конфигурация устройства.");
        add("chat.ae2.ResetSettings", "Создана и скопирована в карту памяти новая конфигурация устройства.");
        add("chat.ae2.SettingCleared", "Очищена карта памяти.");
        add("chat.ae2.InvalidMachine", "Не удалось загрузить конфигурацию с несовместимого устройства.");
        add("chat.ae2.InvalidMachinePartiallyRestored", "Частично загружена конфигурация: %s.");
        add("chat.ae2.MissingUpgrades", "Недостаточно %s для восстановления улучшений (Не хватает %s).");
        add("chat.ae2.MissingBlankPatterns", "Недостаточно пустых шаблонов для восстановления (Не хватает %s).");
        add("gui.ae2.RestoredGenericSettingConfigInv", "Настройки инвентаря");
        add("gui.ae2.RestoredGenericSettingPriority", "приоритет");
        add("gui.ae2.RestoredGenericSettingSettings", "настройки");
        add("gui.ae2.RestoredGenericSettingUpgrades", "улучшения");

        add("exported_setting.ae2.exported_config_inv", "Фильтр");
        add("exported_setting.ae2.exported_custom_name", "Название");
        add("exported_setting.ae2.exported_level_emitter_value", "Значение излучателя уровня");
        add("exported_setting.ae2.exported_p2p_frequency", "Частота P2P");
        add("exported_setting.ae2.exported_p2p_type", "Тип P2P");
        add("exported_setting.ae2.exported_patterns", "Шаблоны");
        add("exported_setting.ae2.exported_priority", "Приоритет");
        add("exported_setting.ae2.exported_push_direction", "Направление выталкивания");
        add("exported_setting.ae2.exported_settings", "Настройки");
        add("exported_setting.ae2.exported_upgrades", "Улучшения");

        add("chat.ae2.MaxUpgradesInstalled", "Достигнуто максимальное количество улучшения для этого механизма.");
        add("chat.ae2.MaxUpgradesOfTypeInstalled", "Дальнейшая установка карт улучшения данного типа невозможна.");
        add("chat.ae2.UnsupportedUpgrade", "Это улучшение не поддерживается данным механизмом.");
        add("chat.ae2.OnlyEmptyCellsCanBeDisassembled", "Разбирать можно только пустые ячейки.");
        add("chat.ae2.ChestCannotReadStorageCell", "МЭ сундук не может прочитать ячейку хранения.");
        add("chat.ae2.CraftingCpuBusy", "Этот процессор для крафта занят!");
        add("chat.ae2.AmmoDepleted", "Боеприпасы исчерпаны.");
        add("chat.ae2.isNowLocked", "Монитор теперь заблокирован.");
        add("chat.ae2.isNowUnlocked", "Монитор теперь разблокирован.");
        add("chat.ae2.FacadePropertySelected", "Теперь передвигаемся сквозь свойство '%s'.");
        add("chat.ae2.FacadePropertyWrapped", "Первое значение '%s'. Вы можете изменить свойства, выбрав фасад.");

        add("chat.ae2.DeviceNotLinked", "Устройство не сопряжено.");
        add("chat.ae2.LinkedNetworkNotFound", "Не удалось найти связанную сеть");
        add("chat.ae2.OutOfRange", "Беспроводная сеть вне досягаемости.");
        add("chat.ae2.DeviceNotPowered", "У устройства мало энергии.");
        add("chat.ae2.MachineNotPowered", "Машина без питания.");
        add("chat.ae2.CommunicationError", "Ошибка связи с сетью.");
        add("chat.ae2.UnknownHotkey", "Неизвестная горячая клавиша: ");
        add("ae2.permission_denied", "У тебя нет разрешения для доступа к этому.");

        add("chat.ae2.NoSpatialIOLevel", "Пропущен уровень пространственного ввода/вывода: %s");
        add("chat.ae2.NoSpatialIOPlots", "Нет пространственных участков ввода/вывода.");
        add("chat.ae2.NotInSpatialStorageLevel", "Должно быть в пределах уровня пространственного хранения.");
        add("chat.ae2.NotStorageCell", "Элементы ячейки хранения не реализуют интерфейс ячейки хранения!");
        add("chat.ae2.Plot", "Участок");
        add("chat.ae2.PlotID", "Идентификатор участка");
        add("chat.ae2.PlotNotFound", "Участок не найден: %s");
        add("chat.ae2.PlotNotFoundForCurrentPosition", "Не удалось найти участок для текущей позиции.");
        add("chat.ae2.ClickToShowDetails", "Нажмите, чтобы просмотреть детали");
        add("chat.ae2.ClickToTeleport", "Нажмите, чтобы телепортироваться на участок");
        add("chat.ae2.Origin", "Исходная точка");
        add("chat.ae2.Size", "Размер");
        add("chat.ae2.Owner", "Владелец");
        add("chat.ae2.PlayerConnected", "%s [Подключен]");
        add("chat.ae2.PlayerDisconnected", "%s [Отключен]");
        add("chat.ae2.MinecraftProfile", "Профиль Minecraft (%s)");
        add("chat.ae2.UnknownAE2Player", "Неизвестный игрок AE2 (%s)");
        add("chat.ae2.Unknown", "Не определен");
        add("chat.ae2.RegionFile", "Файл региона");
        add("chat.ae2.LastTransition", "Последнее перемещение:");
        add("chat.ae2.LastTransitionUnknown", "Последнее перемещение неизвестно");
        add("chat.ae2.NoLastTransition", "Этот участок не имеет последнего известного перемещения.");
        add("chat.ae2.Source", "Источник");
        add("chat.ae2.SourceLink", "%s - %s в %s");
        add("chat.ae2.When", "Когда");

        add("chat.ae2.ChannelModeCurrent", "Текущий режим канала: %s");
        add("chat.ae2.ChannelModeSet", "Режим канала установлен на %s. Обновлено %s сетей.");
        add("chat.ae2.CompassTestSection", "Выделение [y=%d-%d] %d: %b");
        add("chat.ae2.TestWorldNotInCreativeMode", "Команду можно использовать только в творческом режиме.");
        add("chat.ae2.TestWorldNotInSuperflat", "Тестовый мир может быть создан только в суперплоском мире!");
        add("chat.ae2.TestWorldSetupComplete", "Настройка тестового мира завершена в %s");
        add("chat.ae2.TestWorldSetupFailed", "Настройка тестового мира не удалась: %s");
        add("chat.ae2.SpecialThanks", "Особая благодарность %s");

        // Commands
        add("commands.ae2.usage",
                "Команды предоставляемые Applied Energistics 2 — используй /ae2 list для списка, а /ae2 help _____ для справки по командам.");
        add("commands.ae2.permissions", "У тебя нет надлежащих прав, чтобы запустить эту команду.");
        add("commands.ae2.ChunkLoggerOn", "Запись куска теперь включена");
        add("commands.ae2.ChunkLoggerOff", "Запись куска теперь выключена");

        // Jade (block information)
        add("waila.ae2.DeviceOnline", "Устройство онлайн");
        add("waila.ae2.DeviceOffline", "Устройство оффлайн");
        add("waila.ae2.DeviceMissingChannel", "Для устройства отсутствует канал");
        add("waila.ae2.NetworkBooting", "Загрузка сети");
        add("waila.ae2.Channels", "%1$d каналов");
        add("waila.ae2.ChannelsOf", "%1$d / %2$d каналов");
        add("waila.ae2.ErrorControllerConflict", "Ошибка: Конфликт контроллеров");
        add("waila.ae2.ErrorNestedP2PTunnel", "Ошибка: вложенный тоннель из точки в точку");
        add("waila.ae2.ErrorTooManyChannels", "Ошибка: Слишком много каналов");

        add("waila.ae2.P2PUnlinked", "Не сопряжённый");
        add("waila.ae2.P2PInputOneOutput", "Сопряжённый (Сторона ввода)");
        add("waila.ae2.P2PInputManyOutputs", "Сопряжённый (Сторона ввода) — %d Выходов");
        add("waila.ae2.P2POutput", "Сопряжённый (Сторона вывода)");
        add("waila.ae2.P2PFrequency", "Частота: %s");
        add("waila.ae2.P2PMECarriedChannels", "Транслируемых каналов: %d");

        add("waila.ae2.CraftingLockedByRedstoneSignal", "Заблокирован сигналом красного камня");
        add("waila.ae2.CraftingLockedByLackOfRedstoneSignal", "Заблокирован из-за отсутствия сигнала красного камня");
        add("waila.ae2.CraftingLockedUntilPulse", "Ожидание импульса красного камня для разблокировки");
        add("waila.ae2.CraftingLockedUntilResult", "Ожидание %s (%d) для разблокировки");

        add("waila.ae2.Charged", "%d%% заряжен");
        add("waila.ae2.Stored", "Хранится: %s / %s");
        add("waila.ae2.Contains", "Содержит: %s");
        add("waila.ae2.Crafting", "Изготовление: %s");
        add("waila.ae2.Showing", "Показ");
        add("waila.ae2.Locked", "Заблокировано");
        add("waila.ae2.Unlocked", "Разблокировано");
        add("waila.ae2.Suppressed", "Подавлено");
        add("waila.ae2.EnchantedWith", "Зачарования:");

        add("config.jade.plugin_ae2.charger", "Зарядное устройство AE2");
        add("config.jade.plugin_ae2.crafting_monitor", "AE2 Монитор создания");
        add("config.jade.plugin_ae2.debug", "AE2 Отладочная информация");
        add("config.jade.plugin_ae2.grid_node_state", "Состояние сети AE2");
        add("config.jade.plugin_ae2.part_icon", "Иконка части AE2");
        add("config.jade.plugin_ae2.part_mod_name", "Название мода AE2");
        add("config.jade.plugin_ae2.part_name", "Название части AE2");
        add("config.jade.plugin_ae2.part_tooltip", "AE2 часть подсказки");
        add("config.jade.plugin_ae2.pattern_provider", "МЭ поставщик шаблонов");
        add("config.jade.plugin_ae2.power_storage", "AE2 состояние питания");

        // The One Probe (block information)
        add("theoneprobe.ae2.device_online", "Устройство онлайн");
        add("theoneprobe.ae2.device_offline", "Устройство оффлайн");
        add("theoneprobe.ae2.device_missing_channel", "Для устройства отсутствует канал");
        add("theoneprobe.ae2.channels", "Каналов: %1$d");
        add("theoneprobe.ae2.channels_of", "%1$d / %2$d каналов");
        add("theoneprobe.ae2.nested_p2p_tunnel", "Ошибка: вложенный тоннель из точки в точку");

        add("theoneprobe.ae2.p2p_unlinked", "Не сопряжённый");
        add("theoneprobe.ae2.p2p_input_one_output", "Сопряжённый (Сторона ввода)");
        add("theoneprobe.ae2.p2p_input_many_outputs", "Сопряжённый (Сторона ввода) — %d Выводов");
        add("theoneprobe.ae2.p2p_output", "Сопряжённый (Сторона вывода)");
        add("theoneprobe.ae2.p2p_frequency", "Частота: %1$s");

        add("theoneprobe.ae2.stored_energy", "%1$d/%2$d");
        add("theoneprobe.ae2.contains", "Содержит");
        add("theoneprobe.ae2.crafting", "Изготовление: %1$s");
        add("theoneprobe.ae2.showing", "Показ");
        add("theoneprobe.ae2.locked", "Заблокировано");
        add("theoneprobe.ae2.unlocked", "Разблокировано");

        // JEI, REI and EMI (recipe viewers)
        add("ae2.emi_integration.category_charger", "Зарядник");
        add("ae2.emi_integration.category_condenser", "Конденсатор");
        add("ae2.emi_integration.category_entropy_manipulator", "Манипулятор энтропии");
        add("ae2.emi_integration.category_inscriber", "Высекатель");

        add("ae2.rei_jei_integration.transform_category", "Преобразование в мире");
        add("ae2.rei_jei_integration.submerge_in", "Опустить в");
        add("ae2.rei_jei_integration.explosion", "Взрыв");
        add("ae2.rei_jei_integration.consumed", "Израсходовано");
        add("ae2.rei_jei_integration.flowing_fluid_name", "%s (течёт)");
        add("ae2.rei_jei_integration.right_click", "ПКМ");
        add("ae2.rei_jei_integration.shift_right_click", "Shift+ПКМ");

        add("ae2.rei_jei_integration.charger_required_power", "%d поворотов или %d AE");
        add("ae2.rei_jei_integration.crank_description",
                "Подсоедините рукоятку к зарядному устройству, чтобы запитать его вручную.");
        add("ae2.rei_jei_integration.entropy_manipulator_heat", "Нагрев (%d AE)");
        add("ae2.rei_jei_integration.entropy_manipulator_cool", "Охлаждение (%d AE)");

        add("ae2.rei_jei_integration.p2p_tunnel_attunement", "Настройка туннеля точка-точка");
        add("ae2.rei_jei_integration.p2p_api_attunement", "Связать с любым:");
        add("ae2.rei_jei_integration.p2p_tag_attunement", "Связать с любым показанным предметом");

        add("ae2.rei_jei_integration.certus_quartz_growth", "Рост истинного кварца");
        add("ae2.rei_jei_integration.quartz_buds_grow_on_budding_quartz",
                "Кристаллы растут на цветущих блоках истинного кварца.");
        add("ae2.rei_jei_integration.buds_drop_dust_when_not_fully_grown",
                "Из кварцевого бутона выпадает пыль, если он не вырос полностью.");
        add("ae2.rei_jei_integration.fully_grown_buds_drop_crystals",
                "Полностью выросший бутон кварца роняет кристаллы.");
        add("ae2.rei_jei_integration.fortune_applies", "Применяется зачарование Удачи");
        add("ae2.rei_jei_integration.imperfect_budding_quartz_decays",
                "Несовершенный цветущий кварц может портиться при выращивании кристаллов.");
        add("ae2.rei_jei_integration.decay_chance", "Шанс %d%%");
        add("ae2.rei_jei_integration.budding_quartz_decays_when_broken",
                "Цветущий кварц распадается на кристаллы при разрушении.");
        add("ae2.rei_jei_integration.silk_touch_prevents_decay_for_imperfect",
                "Шелковое касание предотвращает распад блоков цветущего кварца.");
        add("ae2.rei_jei_integration.spatial_io_never_causes_any_decay",
                "Пространственный ввод/вывод никогда не вызывает распад.");
        add("ae2.rei_jei_integration.budding_quartz_creation_and_worldgen",
                "Цветущий кварц можно найти в метеоритах или регенерировать, использовав заряженный кварц в воде.");
        add("ae2.rei_jei_integration.flawless_budding_quartz_description",
                "Безупречный цветущий кварц никогда не разрушается при росте почек. Его можно найти только в метеоритах.");
        add("ae2.rei_jei_integration.crystal_growth_accelerators_effect",
                "Активированные ускорители роста кристаллов ускоряют рост соседних цветущих кварцев.");

        add("ae2.rei_jei_integration.encode_pattern", "Закодировать шаблон");
        add("ae2.rei_jei_integration.move_items", "Переместить предметы");
        add("ae2.rei_jei_integration.has_encoded_ingredients", "Выделенные элементы уже можно создать");
        add("ae2.rei_jei_integration.missing_items", "Отсутствующие предметы будут пропущены");
        add("ae2.rei_jei_integration.will_craft", "Будет создавать недоступные предметы");
        add("ae2.rei_jei_integration.ctrl_click_to_craft", "CTRL + клик для создания недоступных предметов");
        add("ae2.rei_jei_integration.requires_processing_mode", "Требуется режим обработки");
        add("ae2.rei_jei_integration.recipe_too_large", "Рецепт больше, чем 3x3");
        add("ae2.rei_jei_integration.incompatible_recipe", "Несовместимый рецепт");
        add("ae2.rei_jei_integration.missing_id", "Невозможно распознать рецепт");
        add("ae2.rei_jei_integration.no_items", "Совместимых предметов не найдено");
        add("ae2.rei_jei_integration.no_output", "Рецепт не имеет выхода");

        // Advancements
        add("achievement.ae2.Root", "Applied Energistics");
        add("achievement.ae2.Root.desc",
                "Когда сундука просто недостаточно. Добудьте медь, чтобы начать свое приключение в AE2.");
        add("achievement.ae2.Compass", "Охотник за метеоритами");
        add("achievement.ae2.Compass.desc", "Изготовь метеоритный компас");
        add("achievement.ae2.Presses", "Неизвестная технология");
        add("achievement.ae2.Presses.desc", "Найди все вычислительные печати");
        add("achievement.ae2.Charger", "Время подзарядки!");
        add("achievement.ae2.Charger.desc", "Изготовь зарядник");
        add("achievement.ae2.ChargedQuartz", "Потрясающий");
        add("achievement.ae2.ChargedQuartz.desc", "Заряди кварц Зарядником");
        add("achievement.ae2.Fluix", "Неестественный");
        add("achievement.ae2.Fluix.desc", "Создайте флюисовые кристаллы");
        add("achievement.ae2.CrystalGrowthAccelerator", "Ускоритель — это преуменьшение");
        add("achievement.ae2.CrystalGrowthAccelerator.desc", "Изготовь ускоритель роста кристаллов");

        add("achievement.ae2.GlassCable", "Флюисовое энергосоединение");
        add("achievement.ae2.GlassCable.desc", "Изготовь ME стеклянный кабель");
        add("achievement.ae2.Facade", "Сетевая эстетика");
        add("achievement.ae2.Facade.desc", "Изготовь кабельный фасад");
        add("achievement.ae2.Controller", "Сетевой коммуникатор");
        add("achievement.ae2.Controller.desc", "Изготовь контроллер");
        add("achievement.ae2.Networking1", "Новичок сети");
        add("achievement.ae2.Networking1.desc", "Достигни 8 каналов, используя устройства в сети.");
        add("achievement.ae2.Networking2", "Инженер сети");
        add("achievement.ae2.Networking2.desc", "Достигни 128 каналов, используя устройства в сети.");
        add("achievement.ae2.Networking3", "Администратор сети");
        add("achievement.ae2.Networking3.desc", "Достигни 2048 каналов, используя устройства в сети.");
        add("achievement.ae2.NetworkTool", "Диагностика сети");
        add("achievement.ae2.NetworkTool.desc", "Изготовь сетевой инструмент");
        add("achievement.ae2.P2P", "Сеть точка-точка");
        add("achievement.ae2.P2P.desc", "Изготовь тоннель P2P");
        add("achievement.ae2.QNB", "Квантовое туннелирование");
        add("achievement.ae2.QNB.desc", "Создай квантовое соединение");
        add("achievement.ae2.Recursive", "Рекурсивная сеть");
        add("achievement.ae2.Recursive.desc", "Расположи шину хранения в интерфейс.");

        add("achievement.ae2.StorageCell", "Лучше, чем сундуки");
        add("achievement.ae2.StorageCell.desc", "Изготовь ячейку хранения");
        add("achievement.ae2.PortableCell", "Кочевник с хранилищем");
        add("achievement.ae2.PortableCell.desc", "Изготовь переносную ячейку");
        add("achievement.ae2.StorageBus", "Безграничный потенциал");
        add("achievement.ae2.StorageBus.desc", "Изготовь шину хранения");
        add("achievement.ae2.IOPort", "Перемешивание ячеек хранения");
        add("achievement.ae2.IOPort.desc", "Изготовь порт ввода/вывода");
        add("achievement.ae2.SpatialIO", "Пространственное координирование");
        add("achievement.ae2.SpatialIO.desc", "Изготовь пространственный порт ввода/вывода.");
        add("achievement.ae2.SpatialIOExplorer", "Смело идти");
        add("achievement.ae2.SpatialIOExplorer.desc", "Храни вещи в пространственной ящике хранения.");

        add("achievement.ae2.CraftingTerminal", "(Очень) большой верстак");
        add("achievement.ae2.CraftingTerminal.desc", "Изготовь терминал изготовления");
        add("achievement.ae2.PatternTerminal", "Маэстро изготовления");
        add("achievement.ae2.PatternTerminal.desc", "Изготовь терминал закодированных шаблонов");
        add("achievement.ae2.CraftingCPU", "Создание следующего поколения");
        add("achievement.ae2.CraftingCPU.desc", "Изготовь блок изготовления");

        // Key bindings
        add("key.ae2.category", "Applied Energistics 2");
        add("key.ae2.guide", "Открыть руководство по предметам");
        add("key.ae2.wireless_terminal", "Открыть беспроводной терминал");
        add("key.ae2.portable_item_cell", "Открыть переносную предметную ячейку");
        add("key.ae2.portable_fluid_cell", "Открыть переносную жидкостную ячейку");
        add("key.ae2.part_placement_opposite", "Поместите части на противоположную сторону");
        add("key.ae2.mouse_wheel_item_modifier", "Модификатор для предметов колёсика мыши");
        add("key.toggle_focus.desc", "Переключить фокусировку на поисковую строку");

        // Entities, dimension, deaths and statistics
        add("entity.ae2.tiny_tnt_primed", "Маленький динамит");
        add("entity.minecraft.villager.ae2.fluix_researcher", "Исследователь флюкса");

        add("biome.ae2.spatial_storage", "Пространственное хранилище");
        add("dimension.ae2.spatial_storage", "Пространственное хранилище");

        add("death.attack.matter_cannon", "%1$s был застрелен %2$s");
        add("death.attack.matter_cannon.item", "%1$s был застрелен %2$s с помощью %3$s");

        add("stat.ae2.items_inserted", "Добавлено предметов в МЭ хранилище");
        add("stat.ae2.items_extracted", "Извлечено предметов из МЭ хранилища");
    }
}
