package appeng.datagen.providers.localization.languages;

import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.datagen.providers.localization.AE2LanguageOrder;
import appeng.datagen.providers.localization.OrderedLanguageProvider;

public class UkrainianLanguageProvider extends OrderedLanguageProvider {
    public UkrainianLanguageProvider(PackOutput output) {
        super(output, AppEng.MOD_ID, "uk_ua", AE2LanguageOrder.ORDER);
    }

    @Override
    protected void addTranslations() {
        // Creative tabs
        add("gui.ae2.CreativeTab", "Applied Energistics");
        add("gui.ae2.CreativeTabFacades", "Applied Energistics - фасади");

        // Materials
        add("item.ae2.certus_quartz_crystal", "Кристал істинного кварцу");
        add("item.ae2.charged_certus_quartz_crystal", "Заряджений кристал істинного кварцу");
        add("item.ae2.certus_quartz_dust", "Пил істинного кварцу");

        add("item.ae2.fluix_crystal", "Флюїксовий кристал");
        add("item.ae2.fluix_dust", "Флюїксовий пил");
        add("item.ae2.fluix_pearl", "Флюїксова перлина");

        add("item.ae2.silicon", "Кремній");
        add("item.ae2.sky_dust", "Пил небесного каменю");
        add("item.ae2.ender_dust", "Пил Енду");

        add("item.ae2.matter_ball", "М'ячик матерії");
        add("item.ae2.singularity", "Сингулярність");
        add("item.ae2.quantum_entangled_singularity", "Квантова заплутана сингулярність");

        add("item.ae2.formation_core", "Ядро формування");
        add("item.ae2.annihilation_core", "Ядро руйнування");
        add("item.ae2.wireless_receiver", "Бездротовий отримувач");
        add("item.ae2.wireless_booster", "Бездротовий прискорювач");

        // Inscriber presses, printed circuits and processors
        add("item.ae2.silicon_press", "Схема штампа для кремнієвих елементів");
        add("item.ae2.logic_processor_press", "Схема штампа для логічних елементів");
        add("item.ae2.calculation_processor_press", "Схема штампа для розрахункових елементів");
        add("item.ae2.engineering_processor_press", "Схема штампа для інженерних елементів");
        add("item.ae2.name_press", "Схема штампа для викарбовування імені");

        add("item.ae2.printed_silicon", "Друкований кремній");
        add("item.ae2.printed_logic_processor", "Друкована логічна схема");
        add("item.ae2.printed_calculation_processor", "Друкована обчислювальна схема");
        add("item.ae2.printed_engineering_processor", "Друкована інженерна схема");

        add("item.ae2.logic_processor", "Логічний процесор");
        add("item.ae2.calculation_processor", "Обчислювальний процесор");
        add("item.ae2.engineering_processor", "Інженерний процесор");

        // Cables
        add("item.ae2.quartz_fiber", "Кварцове волокно");
        add("item.ae2.cable_anchor", "Анкер для кабелю");
        add("item.ae2.facade", "Кабельний фасад");
        add("block.ae2.cable_bus", "AE2 кабель та/або шина");

        add("item.ae2.fluix_glass_cable", "Флюїксовий ME скляний кабель");
        add("item.ae2.black_glass_cable", "Чорний ME скляний кабель");
        add("item.ae2.blue_glass_cable", "Синій ME скляний кабель");
        add("item.ae2.brown_glass_cable", "Коричневий ME скляний кабель");
        add("item.ae2.cyan_glass_cable", "Бірюзовий ME скляний кабель");
        add("item.ae2.gray_glass_cable", "Сірий ME скляний кабель");
        add("item.ae2.green_glass_cable", "Зелений ME скляний кабель");
        add("item.ae2.light_blue_glass_cable", "Блакитний ME скляний кабель");
        add("item.ae2.light_gray_glass_cable", "Світло-сірий ME скляний кабель");
        add("item.ae2.lime_glass_cable", "Лаймовий ME скляний кабель");
        add("item.ae2.magenta_glass_cable", "Пурпурний ME скляний кабель");
        add("item.ae2.orange_glass_cable", "Помаранчевий ME скляний кабель");
        add("item.ae2.pink_glass_cable", "Рожевий ME скляний кабель");
        add("item.ae2.purple_glass_cable", "Фіолетовий ME скляний кабель");
        add("item.ae2.red_glass_cable", "Червоний ME скляний кабель");
        add("item.ae2.white_glass_cable", "Білий ME скляний кабель");
        add("item.ae2.yellow_glass_cable", "Жовтий ME скляний кабель");

        add("item.ae2.fluix_covered_cable", "Флюїксовий МЕ покритий кабель");
        add("item.ae2.black_covered_cable", "Чорний ME покритий кабель");
        add("item.ae2.blue_covered_cable", "Синій ME покритий кабель");
        add("item.ae2.brown_covered_cable", "Коричневий ME покритий кабель");
        add("item.ae2.cyan_covered_cable", "Бірюзовий ME покритий кабель");
        add("item.ae2.gray_covered_cable", "Сірий ME покритий кабель");
        add("item.ae2.green_covered_cable", "Зелений ME покритий кабель");
        add("item.ae2.light_blue_covered_cable", "Блакитний ME покритий кабель");
        add("item.ae2.light_gray_covered_cable", "Світло-сірий ME покритий кабель");
        add("item.ae2.lime_covered_cable", "Лаймовий ME покритий кабель");
        add("item.ae2.magenta_covered_cable", "Пурпурний ME покритий кабель");
        add("item.ae2.orange_covered_cable", "Помаранчевий ME покритий кабель");
        add("item.ae2.pink_covered_cable", "Рожевий ME покритий кабель");
        add("item.ae2.purple_covered_cable", "Фіолетовий ME покритий кабель");
        add("item.ae2.red_covered_cable", "Червоний ME покритий кабель");
        add("item.ae2.white_covered_cable", "Білий ME покритий кабель");
        add("item.ae2.yellow_covered_cable", "Жовтий ME покритий кабель");

        add("item.ae2.fluix_smart_cable", "Флюїксовий ME розумний кабель");
        add("item.ae2.black_smart_cable", "Чорний ME розумний кабель");
        add("item.ae2.blue_smart_cable", "Синій ME розумний кабель");
        add("item.ae2.brown_smart_cable", "Коричневий ME розумний кабель");
        add("item.ae2.cyan_smart_cable", "Бірюзовий ME розумний кабель");
        add("item.ae2.gray_smart_cable", "Сірий ME розумний кабель");
        add("item.ae2.green_smart_cable", "Зелений ME розумний кабель");
        add("item.ae2.light_blue_smart_cable", "Блакитний ME розумний кабель");
        add("item.ae2.light_gray_smart_cable", "Світло-сірий ME розумний кабель");
        add("item.ae2.lime_smart_cable", "Лаймовий ME розумний кабель");
        add("item.ae2.magenta_smart_cable", "Пурпурний ME розумний кабель");
        add("item.ae2.orange_smart_cable", "Помаранчевий ME розумний кабель");
        add("item.ae2.pink_smart_cable", "Рожевий ME розумний кабель");
        add("item.ae2.purple_smart_cable", "Фіолетовий ME розумний кабель");
        add("item.ae2.red_smart_cable", "Червоний ME розумний кабель");
        add("item.ae2.white_smart_cable", "Білий ME розумний кабель");
        add("item.ae2.yellow_smart_cable", "Жовтий ME розумний кабель");

        add("item.ae2.fluix_covered_dense_cable", "Флюїксовий МЕ покритий щільний кабель");
        add("item.ae2.black_covered_dense_cable", "Чорний ME покритий щільний кабель");
        add("item.ae2.blue_covered_dense_cable", "Синій ME покритий щільний кабель");
        add("item.ae2.brown_covered_dense_cable", "Коричневий ME Покритий щільний кабель");
        add("item.ae2.cyan_covered_dense_cable", "Бірюзовий ME покритий щільний кабель");
        add("item.ae2.gray_covered_dense_cable", "Сірий ME покритий щільний кабель");
        add("item.ae2.green_covered_dense_cable", "Зелений ME покритий щільний кабель");
        add("item.ae2.light_blue_covered_dense_cable", "Блакитний ME покритий щільний кабель");
        add("item.ae2.light_gray_covered_dense_cable", "Світло-сірий ME покритий щільний кабель");
        add("item.ae2.lime_covered_dense_cable", "Лаймовий ME покритий щільний кабель");
        add("item.ae2.magenta_covered_dense_cable", "Пурпурний ME покритий щільний кабель");
        add("item.ae2.orange_covered_dense_cable", "Помаранчевий ME покритий щільний кабель");
        add("item.ae2.pink_covered_dense_cable", "Рожевий ME покритий щільний кабель");
        add("item.ae2.purple_covered_dense_cable", "Фіолетовий ME покритий щільний кабель");
        add("item.ae2.red_covered_dense_cable", "Червоний ME покритий щільний кабель");
        add("item.ae2.white_covered_dense_cable", "Білий ME покритий щільний кабель");
        add("item.ae2.yellow_covered_dense_cable", "Жовтий ME покритий щільний кабель");

        add("item.ae2.fluix_smart_dense_cable", "Флюїксовий ME розумний щільний кабель");
        add("item.ae2.black_smart_dense_cable", "Чорний ME покритий щільний кабель");
        add("item.ae2.blue_smart_dense_cable", "Синій ME розумний щільний кабель");
        add("item.ae2.brown_smart_dense_cable", "Коричневий ME розумний щільний кабель");
        add("item.ae2.cyan_smart_dense_cable", "Бірюзовий ME розумний щільний кабель");
        add("item.ae2.gray_smart_dense_cable", "Сірий ME розумний щільний кабель");
        add("item.ae2.green_smart_dense_cable", "Зелений ME розумний щільний кабель");
        add("item.ae2.light_blue_smart_dense_cable", "Блакитний ME розумний щільний кабель");
        add("item.ae2.light_gray_smart_dense_cable", "Світло-сірий ME покритий щільний кабель");
        add("item.ae2.lime_smart_dense_cable", "Лаймовий ME розумний щільний кабель");
        add("item.ae2.magenta_smart_dense_cable", "Пурпурний ME розумний щільний кабель");
        add("item.ae2.orange_smart_dense_cable", "Помаранчевий ME розумний щільний кабель");
        add("item.ae2.pink_smart_dense_cable", "Рожевий ME розумний щільний кабель");
        add("item.ae2.purple_smart_dense_cable", "Фіолетовий ME розумний щільний кабель");
        add("item.ae2.red_smart_dense_cable", "Червоний ME розумний щільний кабель");
        add("item.ae2.white_smart_dense_cable", "Білий ME розумний щільний кабель");
        add("item.ae2.yellow_smart_dense_cable", "Жовтий ME розумний щільний кабель");

        // Cable parts
        add("item.ae2.cable_energy_acceptor", "Кабельний приймач енергії");
        add("item.ae2.cable_interface", "ME Кабельний інтерфейс");
        add("item.ae2.cable_pattern_provider", "ME Кабельний постачальник шаблонів");

        add("item.ae2.import_bus", "МЕ шина імпорту");
        add("item.ae2.export_bus", "ME-Шина експорту");
        add("item.ae2.storage_bus", "МЕ шина зберігання");
        add("item.ae2.toggle_bus", "МЕ шина перемикання");
        add("item.ae2.inverted_toggle_bus", "МЕ інвертована шина перемикання");

        add("item.ae2.formation_plane", "МЕ Площина формування");
        add("item.ae2.annihilation_plane", "МЕ Площина руйнування");

        add("item.ae2.level_emitter", "ME Випромінювач рівня");
        add("item.ae2.energy_level_emitter", "ME Випромінювач рівня енергії");

        add("item.ae2.monitor", "Яскрава панель");
        add("item.ae2.semi_dark_monitor", "Наполовину яскрава панель");
        add("item.ae2.dark_monitor", "Темно яскрава панель");
        add("item.ae2.storage_monitor", "ME Монітор зберігання");
        add("item.ae2.conversion_monitor", "ME Монітор перетворення");

        add("item.ae2.terminal", "ME Термінал");
        add("item.ae2.crafting_terminal", "ME Термінал створення");
        add("item.ae2.pattern_encoding_terminal", "ME Термінал кодування шаблонів");
        add("item.ae2.pattern_access_terminal", "ME Термінал доступу до шаблонів");

        add("item.ae2.me_p2p_tunnel", "ME P2P Тунель");
        add("item.ae2.item_p2p_tunnel", "Предметний P2P тунель");
        add("item.ae2.fluid_p2p_tunnel", "Рідинний P2P тунель");
        add("item.ae2.fe_p2p_tunnel", "Енергетичний P2P тунель");
        add("item.ae2.redstone_p2p_tunnel", "Редстоуновий P2P тунель");
        add("item.ae2.light_p2p_tunnel", "P2P Тунель для передачі світла");

        // Network blocks
        add("block.ae2.controller", "МE-Контролер");
        add("block.ae2.drive", "ME Привід");
        add("block.ae2.chest", "ME-Скриня");
        add("block.ae2.interface", "ME Інтерфейс");
        add("block.ae2.pattern_provider", "ME Постачальник шаблонів");
        add("block.ae2.io_port", "ME-Порт вводу/виводу");
        add("block.ae2.wireless_access_point", "ME бездротова точка доступу");

        add("block.ae2.quantum_ring", "ME-Квантове кільце");
        add("block.ae2.quantum_link", "ME-Камера квантового зв'язку");

        add("block.ae2.spatial_pylon", "Просторовий пілон");
        add("block.ae2.spatial_io_port", "Просторовий порт IO");
        add("block.ae2.spatial_anchor", "Просторовий якір");

        add("block.ae2.energy_acceptor", "Приймач енергії");
        add("block.ae2.energy_cell", "Комірка енергії");
        add("block.ae2.dense_energy_cell", "Щільна комірка енергії");
        add("block.ae2.creative_energy_cell", "Творча комірка енергії");
        add("block.ae2.vibration_chamber", "Вібраційна камера");
        add("block.ae2.crystal_resonance_generator", "Генератор кристалічного Резонансу");

        // Crafting CPU blocks
        add("block.ae2.crafting_unit", "Блок створення");
        add("block.ae2.crafting_accelerator", "Блок сумісної обробки");
        add("block.ae2.crafting_monitor", "Монітор створення");
        add("block.ae2.matrix_frame", "Каркас матриці");

        add("block.ae2.1k_crafting_storage", "1К Сховище для створення");
        add("block.ae2.4k_crafting_storage", "4К Сховище для створення");
        add("block.ae2.16k_crafting_storage", "16К Сховище для створення");
        add("block.ae2.64k_crafting_storage", "64К Сховище для створення");
        add("block.ae2.256k_crafting_storage", "256К Сховище для створення");

        // Machines
        add("block.ae2.inscriber", "Штампувальний прес");
        add("block.ae2.charger", "Зарядний пристрій");
        add("block.ae2.crank", "Дерев’яна ручка");
        add("block.ae2.molecular_assembler", "Молекулярний збирач");
        add("block.ae2.growth_accelerator", "Прискорювач росту кристалів");
        add("block.ae2.condenser", "Конденсатор матерії");
        add("block.ae2.cell_workbench", "Верстак для комірок");

        // Storage components and cells
        add("item.ae2.cell_component_1k", "1К МЕ Компонент зберігання");
        add("item.ae2.cell_component_4k", "4К МЕ Компонент зберігання");
        add("item.ae2.cell_component_16k", "16К МЕ Компонент зберігання");
        add("item.ae2.cell_component_64k", "64К МЕ Компонент зберігання");
        add("item.ae2.cell_component_256k", "256К МЕ Компонент зберігання");

        add("item.ae2.item_cell_housing", "Основа для предметної ME комірки");
        add("item.ae2.item_storage_cell_1k", "1К МЕ Комірка зберігання предметів");
        add("item.ae2.item_storage_cell_4k", "4К МЕ Комірка зберігання предметів");
        add("item.ae2.item_storage_cell_16k", "16К МЕ Комірка зберігання предметів");
        add("item.ae2.item_storage_cell_64k", "64К МЕ Комірка зберігання предметів");
        add("item.ae2.item_storage_cell_256k", "256К МЕ Комірка зберігання предметів");

        add("item.ae2.fluid_cell_housing", "Основа для рідинної ME комірки");
        add("item.ae2.fluid_storage_cell_1k", "1K МЕ Комірка зберігання рідини");
        add("item.ae2.fluid_storage_cell_4k", "4К МЕ Комірка зберігання рідини");
        add("item.ae2.fluid_storage_cell_16k", "16K МЕ Комірка зберігання рідини");
        add("item.ae2.fluid_storage_cell_64k", "64K МЕ Комірка зберігання рідини");
        add("item.ae2.fluid_storage_cell_256k", "256K МЕ Комірка зберігання рідини");

        add("item.ae2.portable_item_cell_1k", "1K ME Портативна комірка зберігання предметів");
        add("item.ae2.portable_item_cell_4k", "4K ME Портативна комірка зберігання предметів");
        add("item.ae2.portable_item_cell_16k", "16K ME Портативна комірка зберігання предметів");
        add("item.ae2.portable_item_cell_64k", "64K ME Портативна комірка зберігання предметів");
        add("item.ae2.portable_item_cell_256k", "256K ME Портативна комірка зберігання предметів");

        add("item.ae2.portable_fluid_cell_1k", "1K ME Портативна комірка зберігання рідини");
        add("item.ae2.portable_fluid_cell_4k", "4К ME Портативна комірка зберігання рідини");
        add("item.ae2.portable_fluid_cell_16k", "16К ME Портативна комірка зберігання рідини");
        add("item.ae2.portable_fluid_cell_64k", "64K ME Портативна комірка зберігання рідини");
        add("item.ae2.portable_fluid_cell_256k", "256K ME Портативна комірка зберігання рідини");

        add("item.ae2.spatial_cell_component_2", "2³ Просторовий компонент");
        add("item.ae2.spatial_cell_component_16", "16³ Просторовий компонент");
        add("item.ae2.spatial_cell_component_128", "128³ Просторовий компонент");
        add("item.ae2.spatial_storage_cell_2", "2³ комірка зберігання простору");
        add("item.ae2.spatial_storage_cell_16", "16³ комірка зберігання простору");
        add("item.ae2.spatial_storage_cell_128", "128³ комірка зберігання простору");

        add("item.ae2.creative_storage_cell", "Комірка пам'яті Creative ME");
        add("item.ae2.view_cell", "Перегляд комірки");

        // Upgrade cards
        add("item.ae2.basic_card", "Базова картка");
        add("item.ae2.advanced_card", "Просунута картка");

        add("item.ae2.redstone_card", "Картка редстоуну");
        add("item.ae2.capacity_card", "Картка ємності");
        add("item.ae2.void_card", "Картка пустоти");
        add("item.ae2.fuzzy_card", "Картка нечіткості");
        add("item.ae2.speed_card", "Картка прискорення");
        add("item.ae2.inverter_card", "Картка інвертера");
        add("item.ae2.crafting_card", "Картка створення");
        add("item.ae2.equal_distribution_card", "Картка рівного розподілу");
        add("item.ae2.energy_card", "Енергетична картка");

        // Patterns
        add("item.ae2.blank_pattern", "Пустий шаблон");
        add("item.ae2.crafting_pattern", "Шаблон створення");
        add("item.ae2.processing_pattern", "Шаблон обробки");
        add("item.ae2.smithing_table_pattern", "Шаблон ковальського стола");
        add("item.ae2.stonecutting_pattern", "Шаблон каменерізу");

        // Tools
        add("item.ae2.guide", "Довідник");
        add("item.ae2.meteorite_compass", "Метеоритний компас");
        add("item.ae2.memory_card", "Картка пам'яті");
        add("item.ae2.network_tool", "Мережевий інструмент");

        add("item.ae2.wireless_terminal", "Бездротовий термінал");
        add("item.ae2.wireless_crafting_terminal", "Бездротовий термінал створення");

        add("item.ae2.charged_staff", "Жезл заряджання");
        add("item.ae2.entropy_manipulator", "Маніпулятор ентропії");
        add("item.ae2.color_applicator", "Аплікатор кольорів");
        add("item.ae2.matter_cannon", "Матеріальна пушка");

        add("item.ae2.certus_quartz_wrench", "Гайковий ключ з істинного кварцу");
        add("item.ae2.certus_quartz_cutting_knife", "Ніж з істинного кварцу");
        add("item.ae2.certus_quartz_sword", "Меч з істинного кварцу");
        add("item.ae2.certus_quartz_shovel", "Лопата з істинного кварцу");
        add("item.ae2.certus_quartz_pickaxe", "Кайло з істинного кварцу");
        add("item.ae2.certus_quartz_axe", "Сокира з істинного кварцу");
        add("item.ae2.certus_quartz_hoe", "Мотика з істинного кварцу");

        add("item.ae2.nether_quartz_wrench", "Гайковий ключ з Незер кварцу");
        add("item.ae2.nether_quartz_cutting_knife", "Ніж з Незер кварцу");
        add("item.ae2.nether_quartz_sword", "Меч з Незер кварцу");
        add("item.ae2.nether_quartz_shovel", "Лопата з Незер кварцу");
        add("item.ae2.nether_quartz_pickaxe", "Кайло з Незер кварцу");
        add("item.ae2.nether_quartz_axe", "Сокира з Незер кварцу");
        add("item.ae2.nether_quartz_hoe", "Мотика з Незер кварцу");

        add("item.ae2.fluix_upgrade_smithing_template", "Флюїксове покращення");
        add("item.ae2.fluix_sword", "Флюїксовий меч");
        add("item.ae2.fluix_shovel", "Флюїксова лопата");
        add("item.ae2.fluix_pickaxe", "Флюїксове кайло");
        add("item.ae2.fluix_axe", "Флюїксова сокира");
        add("item.ae2.fluix_hoe", "Флюїксова мотика");

        // Paint balls
        add("item.ae2.black_paint_ball", "М'ячик з чорною фарбою");
        add("item.ae2.blue_paint_ball", "М'ячик з синьою фарбою");
        add("item.ae2.brown_paint_ball", "М'ячик коричневою фарбою");
        add("item.ae2.cyan_paint_ball", "М'ячик з бірюзовою фарбою");
        add("item.ae2.gray_paint_ball", "м'ячик з сірою фарбою");
        add("item.ae2.green_paint_ball", "М'ячик з зеленою фарбою");
        add("item.ae2.light_blue_paint_ball", "М'ячик з блакитною фарбою");
        add("item.ae2.light_gray_paint_ball", "М'ячик з світло-сірою фарбою");
        add("item.ae2.lime_paint_ball", "М'ячик з лаймовою фарбою");
        add("item.ae2.magenta_paint_ball", "М'ячик з пурпурною фарбою");
        add("item.ae2.orange_paint_ball", "М'ячик з пурпурною фарбою");
        add("item.ae2.pink_paint_ball", "М'ячик з рожевою фарбою");
        add("item.ae2.purple_paint_ball", "М'ячик з фіолетовою фарбою");
        add("item.ae2.red_paint_ball", "М'ячик з червоною фарбою");
        add("item.ae2.white_paint_ball", "М'ячик з білою фарбою");
        add("item.ae2.yellow_paint_ball", "М'ячик з жовтою фарбою");

        add("item.ae2.black_lumen_paint_ball", "Сяючий м'ячик з чорною фарбою");
        add("item.ae2.blue_lumen_paint_ball", "Сяючий м'ячик з синьою фарбою");
        add("item.ae2.brown_lumen_paint_ball", "Сяючий м'ячик коричневою фарбою");
        add("item.ae2.cyan_lumen_paint_ball", "Сяючий м'ячик з бірюзовою фарбою");
        add("item.ae2.gray_lumen_paint_ball", "Сяючий м'ячик з сірою фарбою");
        add("item.ae2.green_lumen_paint_ball", "Сяючий м'ячик з зеленою фарбою");
        add("item.ae2.light_blue_lumen_paint_ball", "Сяючий м'ячик з блакитною фарбою");
        add("item.ae2.light_gray_lumen_paint_ball", "Сяючий м'ячик з світло-сірою фарбою");
        add("item.ae2.lime_lumen_paint_ball", "Сяючий м'ячик з лаймовою фарбою");
        add("item.ae2.magenta_lumen_paint_ball", "Сяючий м'ячик з пурпурною фарбою");
        add("item.ae2.orange_lumen_paint_ball", "Сяючий м'ячик з пурпурною фарбою");
        add("item.ae2.pink_lumen_paint_ball", "Сяючий м'ячик з рожевою фарбою");
        add("item.ae2.purple_lumen_paint_ball", "Сяючий м'ячик з фіолетовою фарбою");
        add("item.ae2.red_lumen_paint_ball", "Сяючий м'ячик з червоною фарбою");
        add("item.ae2.white_lumen_paint_ball", "Сяючий м'ячик з білою фарбою");
        add("item.ae2.yellow_lumen_paint_ball", "Сяючий м'ячик з жовтою фарбою");

        // World blocks
        add("block.ae2.flawless_budding_quartz", "Бездоганний родючий істинний кварц");
        add("block.ae2.flawed_budding_quartz", "Ґанджовитий родючий істинний кварц");
        add("block.ae2.chipped_budding_quartz", "Надщерблений родючий істинний кварц");
        add("block.ae2.damaged_budding_quartz", "Пошкоджений родючий істинний кварц");

        add("block.ae2.small_quartz_bud", "Малий зародок істинного кварцу");
        add("block.ae2.medium_quartz_bud", "Середня брунька істинного кварцу");
        add("block.ae2.large_quartz_bud", "Великий зародок істинного кварцу");
        add("block.ae2.quartz_cluster", "Друза істинного кварцу");

        add("block.ae2.mysterious_cube", "Таємничий куб");
        add("block.ae2.not_so_mysterious_cube", "Недуже таємничий куб");
        add("block.ae2.sky_stone_chest", "Скриня з небесного каменю");
        add("block.ae2.smooth_sky_stone_chest", "Скриня з гладкого небесного каменю");
        add("block.ae2.sky_stone_tank", "Цистерна з небесного каменю");

        add("block.ae2.quartz_fixture", "Заряджений ліхтар");
        add("block.ae2.light_detector", "Детектор світла");
        add("block.ae2.tiny_tnt", "Крихітний динаміт");
        add("block.ae2.paint", "Фарба");

        // Building blocks
        add("block.ae2.quartz_glass", "Кварцове скло");
        add("block.ae2.quartz_vibrant_glass", "Скло вібруючого кварцу");

        add("block.ae2.fluix_block", "Блок флюїксу");
        add("block.ae2.fluix_slab", "Флюїксова плита");
        add("block.ae2.fluix_stairs", "Флюїксові сходи");
        add("block.ae2.fluix_wall", "Флюїксова стіна");

        add("block.ae2.quartz_block", "Блок істинного кварцу");
        add("block.ae2.quartz_slab", "Плита з істинного кварцу");
        add("block.ae2.quartz_stairs", "Сходи з істинного кварцу");
        add("block.ae2.quartz_wall", "Стіна з істинного кварцу");

        add("block.ae2.cut_quartz_block", "Блок з тесаного істинного кварцу");
        add("block.ae2.cut_quartz_slab", "Плита з тесаного істинного кварцу");
        add("block.ae2.cut_quartz_stairs", "Сходи з тесаного істинного кварцу");
        add("block.ae2.cut_quartz_wall", "Стіна з тесаного істинного кварцу");

        add("block.ae2.smooth_quartz_block", "Блок з гладкого істинного кварцу");
        add("block.ae2.smooth_quartz_slab", "Плита з гладкого істинного кварцу");
        add("block.ae2.smooth_quartz_stairs", "Сходи з гладкого істинного кварцу");
        add("block.ae2.smooth_quartz_wall", "Стінка з гладкого істинного кварцу");

        add("block.ae2.quartz_bricks", "Цегла з істинного кварцу");
        add("block.ae2.quartz_brick_slab", "Цегляна плита з істинного кварцу");
        add("block.ae2.quartz_brick_stairs", "Цегляні сходи з істинного кварцу");
        add("block.ae2.quartz_brick_wall", "Цегляна стіна з істинного кварцу");

        add("block.ae2.chiseled_quartz_block", "Точений істинний кварц");
        add("block.ae2.chiseled_quartz_slab", "Плита з точеного істинного кварцу");
        add("block.ae2.chiseled_quartz_stairs", "Виточені сходи з істинного кварцу");
        add("block.ae2.chiseled_quartz_wall", "Стіна з точного істинного кварцу");

        add("block.ae2.quartz_pillar", "Колона з істинного кварцу");
        add("block.ae2.quartz_pillar_slab", "Плита з колони істинного кварцу");
        add("block.ae2.quartz_pillar_stairs", "Сходи з колони істинного кварцу");
        add("block.ae2.quartz_pillar_wall", "Стіна з колони істинного кварцу");

        add("block.ae2.sky_stone_block", "Небесний камінь");
        add("block.ae2.sky_stone_slab", "Плита з небесного каменю");
        add("block.ae2.sky_stone_stairs", "Сходи з небесного каменю");
        add("block.ae2.sky_stone_wall", "Стіна з небесного каменю");

        add("block.ae2.smooth_sky_stone_block", "Блок гладкого небесного каменю");
        add("block.ae2.smooth_sky_stone_slab", "Плита з гладкого небесного каменю");
        add("block.ae2.smooth_sky_stone_stairs", "Сходи з гладкого небесного каменю");
        add("block.ae2.smooth_sky_stone_wall", "Стіна з гладкого небесного каменю");

        add("block.ae2.sky_stone_brick", "Цегла з небесного каменю");
        add("block.ae2.sky_stone_brick_slab", "Цегляна плита з небесного каменя");
        add("block.ae2.sky_stone_brick_stairs", "Цегляні сходи з небесного каменю");
        add("block.ae2.sky_stone_brick_wall", "Стіна з цегли небесного каменю");

        add("block.ae2.sky_stone_small_brick", "Дрібна цегла з небесного каменю");
        add("block.ae2.sky_stone_small_brick_slab", "Плита з дрібної небесно-кам'яної цегли");
        add("block.ae2.sky_stone_small_brick_stairs", "Сходи з дрібної цегли з небесного каменю");
        add("block.ae2.sky_stone_small_brick_wall", "Стіна з дрібної цегли з небесного каменю");

        // Internal and development items
        add("item.ae2.missing_content", "Відсутній вміст");
        add("item.ae2.wrapped_generic_stack", "Упакований спільний стос");

        add("item.ae2.debug_card", "Інструмент розробника: Карта налагодження");
        add("item.ae2.debug_replicator_card", "Інструмент розробника: Картка реплікатора");
        add("item.ae2.debug_eraser", "Інструмент розробника: Гумка");
        add("item.ae2.debug_meteorite_placer", "Інструмент розробника: Встановлювач метеоритів");

        add("block.ae2.debug_cube_gen", "Генератор кубу для розробників");
        add("block.ae2.debug_energy_gen", "Генератор енергії для розробників");
        add("block.ae2.debug_item_gen", "Генератор предметів для розробників");
        add("block.ae2.debug_phantom_node", "Фантомна нода для розробників");

        // GUI: screen titles
        add("gui.ae2.MEChest", "ME-Скриня");
        add("gui.ae2.Drive", "ME Привід");
        add("gui.ae2.Interface", "Інтерфейс");
        add("gui.ae2.Interfaces", "Інтерфейси");
        add("gui.ae2.CraftingInterface", "Постачальник шаблонів");
        add("gui.ae2.IOPort", "ME-Порт вводу/виводу");
        add("gui.ae2.Wireless", "Бездротова точка доступу");
        add("gui.ae2.QuantumLinkChamber", "Quantum Link Chamber");

        add("gui.ae2.ImportBus", "МЕ-Шина імпорту");
        add("gui.ae2.ExportBus", "ME-Шина експорту");
        add("gui.ae2.IOBuses", "МЕ-Шина імпорту/експорту");
        add("gui.ae2.StorageBus", "Шина зберігання");
        add("gui.ae2.FormationPlane", "Площина формування");
        add("gui.ae2.LevelEmitter", "ME Випромінювач рівня");
        add("gui.ae2.EnergyLevelEmitter", "ME Випромінювач рівня енергії");

        add("gui.ae2.ImportBusFluids", "ME-Шина імпорту рідини");
        add("gui.ae2.ExportBusFluids", "ME-Шина експорту рідини");
        add("gui.ae2.StorageBusFluids", "ME-Шина зберігання рідини");

        add("gui.ae2.Inscriber", "Штампувальний прес");
        add("gui.ae2.MolecularAssembler", "Молекулярний збирач");
        add("gui.ae2.Condenser", "Конденсатор матерії");
        add("gui.ae2.VibrationChamber", "Вібраційна камера");
        add("gui.ae2.CellWorkbench", "Верстак для комірок");
        add("gui.ae2.SkyChest", "Небесна скриня");
        add("gui.ae2.SpatialIOPort", "Просторовий порт IO");
        add("gui.ae2.SpatialAnchor", "Просторовий якір");

        add("gui.ae2.Terminal", "Термінал");
        add("gui.ae2.CraftingTerminal", "Термінал створення");
        add("gui.ae2.PatternEncoding", "Кодування шаблона");
        add("gui.ae2.PatternAccessTerminal", "Термінал доступу до шаблонів");
        add("gui.ae2.PatternAccessTerminalShort", "ME-Термінал доступу шаб.");
        add("gui.ae2.WirelessTerminal", "Бездротовий термін");
        add("gui.ae2.WirelessTerminals", "Бездротові термінали");
        add("gui.ae2.PortableCell", "Портативна комірка");
        add("gui.ae2.PortableCells", "Портативні комірки");
        add("gui.ae2.StorageCells", "МЕ-Комірка зберігання");

        add("gui.ae2.NetworkTool", "Мережевий інструмент");
        add("gui.ae2.UpgradeToolbelt", "Ремінь інструментів для покращення");
        add("gui.ae2.QuartzCuttingKnife", "Святковий ніж кварцу");
        add("gui.ae2.QuartzTools", "Кварцові інструменти");
        add("gui.ae2.Priority", "Пріоритет");
        add("gui.ae2.PriorityInsertionHint", "Вставлення : з вищим пріоритетом");
        add("gui.ae2.PriorityExtractionHint", "Розпакування: спочатку менший пріоритет");

        // GUI: buttons and words used in several screens
        add("gui.ae2.Next", "Далі");
        add("gui.ae2.Start", "Старт");
        add("gui.ae2.Cancel", "Скасувати");
        add("gui.ae2.Suspend", "Призупинення");
        add("gui.ae2.Resume", "Поновити");
        add("gui.ae2.Set", "Сет");
        add("gui.ae2.Clean", "Очистити");
        add("gui.ae2.Config", "Налаштування");
        add("gui.ae2.Yes", "Так");
        add("gui.ae2.No", "Ні");
        add("gui.tooltips.ae2.On", "Увімк");
        add("gui.tooltips.ae2.Off", "Вимк");

        add("gui.ae2.And", "та");
        add("gui.ae2.Or", "або");
        add("gui.ae2.Of", "з");
        add("gui.ae2.With", "з");
        add("gui.ae2.Nothing", "Нічого");
        add("gui.ae2.Empty", "Порожньо");
        add("gui.ae2.Blank", "Пустий");
        add("gui.ae2.Deprecated", "Застаріле");
        add("gui.tooltips.ae2.NoSuchMessage", "Немає такого повідомлення");

        add("gui.ae2.Items", "Предмети");
        add("gui.ae2.Fluids", "Рідини");
        add("gui.ae2.Types", "Типів");
        add("gui.ae2.Stored", "Зберігається");
        add("gui.ae2.StoredItems", "Збережені предмети");
        add("gui.ae2.StoredFluids", "Збережені рідини");
        add("gui.ae2.Stores", "Зберігає");
        add("gui.tooltips.ae2.Amount", "Кількість: %d");

        add("gui.ae2.SelectAmount", "Виберіть суму");
        add("gui.ae2.InvalidNumber", "Будь ласка, введіть число або математичний вираз, наприклад: 3*4");
        add("gui.ae2.NumberNonInteger", "Повинно бути цілим числом");
        add("gui.ae2.NumberLessThanMinValue", "Будь ласка, введіть число, що більше або дорівнює %s");
        add("gui.ae2.NumberGreaterThanMaxValue", "Будь ласка, введіть число менше або дорівнює %s");

        add("gui.tooltips.ae2.LeftClick", "ЛКМ");
        add("gui.tooltips.ae2.RightClick", "ПКМ");
        add("gui.tooltips.ae2.MiddleClick", "СКМ");
        add("gui.tooltips.ae2.MouseButton", "Миша %d");
        add("gui.tooltips.ae2.SetAction", "%s: Встановити %s");
        add("gui.tooltips.ae2.StoreAction", "%s: Зберегти %s");
        add("gui.tooltips.ae2.ModifyAmountAction", "%s: Змінити кількість");
        add("gui.ae2.PressShiftForFullList", "Натисніть [Shift] для повного переліку");

        add("gui.tooltips.ae2.OpenGuide", "Відкрити керівництво");
        add("gui.tooltips.ae2.OpenGuideDetail", "Отримати допомогу від керівництва по AE2");
        add("gui.tooltips.ae2.Clear", "Очистити");
        add("gui.tooltips.ae2.ClearSettings", "Очистити налаштування");

        add("gui.tooltips.ae2.DurationFormatDays", "%sд");
        add("gui.tooltips.ae2.DurationFormatHours", "%sг");
        add("gui.tooltips.ae2.DurationFormatMinutes", "%sм");
        add("gui.tooltips.ae2.DurationFormatSeconds", "%sс");
        add("gui.ae2.ETAFormat", "HH:mm:ss");

        add("gui.tooltips.ae2.SideAny", "з усіх боків");
        add("gui.tooltips.ae2.SideTop", "згори");
        add("gui.tooltips.ae2.SideBottom", "знизу");
        add("gui.tooltips.ae2.SideFront", "спереду");
        add("gui.tooltips.ae2.SideBack", "позаду");
        add("gui.tooltips.ae2.SideLeft", "ліворуч");
        add("gui.tooltips.ae2.SideRight", "праворуч");
        add("gui.tooltips.ae2.CanInsertFrom", "Може вставити з %s");
        add("gui.tooltips.ae2.CanExtractFrom", "Може витягти з %s");

        add("gui.ae2.units.appliedenergistics", "AE");
        add("gui.ae2.units.fe", "ПЛС");
        add("gui.tooltips.ae2.PowerUnits", "Одиниці енергії");

        add("gui.ae2.Fluix", "Флюїкс");
        add("gui.ae2.Lumen", "Сяючий");
        add("gui.ae2.Black", "Чорний");
        add("gui.ae2.Blue", "Синій");
        add("gui.ae2.Brown", "Коричневий");
        add("gui.ae2.Cyan", "Бірюзовий");
        add("gui.ae2.Gray", "Сірий");
        add("gui.ae2.Green", "Зелений");
        add("gui.ae2.LightBlue", "Блакитний");
        add("gui.ae2.LightGray", "Світло-сірий");
        add("gui.ae2.Lime", "Лаймовий");
        add("gui.ae2.Magenta", "Пурпурний");
        add("gui.ae2.Orange", "Помаранчевий");
        add("gui.ae2.Pink", "Рожевий");
        add("gui.ae2.Purple", "Пурпурний");
        add("gui.ae2.Red", "Червоний");
        add("gui.ae2.White", "Білий");
        add("gui.ae2.Yellow", "Жовтий");

        // GUI: settings buttons
        add("gui.tooltips.ae2.RedstoneMode", "Режим редстоуну");
        add("gui.tooltips.ae2.AlwaysActive", "Завжди активний");
        add("gui.tooltips.ae2.ActiveWithoutSignal", "Активний без сигналу");
        add("gui.tooltips.ae2.ActiveWithSignal", "Активується сигналом");
        add("gui.tooltips.ae2.ActiveOnPulse", "Активувати одноразово за імпульс");

        add("gui.tooltips.ae2.LevelType", "Тип рівня");
        add("gui.tooltips.ae2.LevelType_Item", "Предмет");
        add("gui.tooltips.ae2.LevelType_Energy", "Енергія");
        add("gui.tooltips.ae2.EmitLevelsBelow", "Випромінювати сигнал, коли рівні нижче ліміту.");
        add("gui.tooltips.ae2.EmitLevelAbove", "Випромінювати сигнал, коли рівні вищі або дорівнюють ліміту.");

        add("gui.tooltips.ae2.EmitterMode", "Режим випромінювача створення");
        add("gui.tooltips.ae2.CraftViaRedstone", "Випромінювати сигнал редстоуну для виготовлення предмета.");
        add("gui.tooltips.ae2.EmitWhenCrafting", "Випромінювати сигнал редстоуну, коли предмет створюється.");

        add("gui.tooltips.ae2.Craft", "Поведінка створення");
        add("gui.tooltips.ae2.CraftOnly", "Не використовувати складені предмети, створювати лише під час експорту.");
        add("gui.tooltips.ae2.CraftEither", "Використовувати складені предмети або створити під час експорту.");

        add("gui.tooltips.ae2.FuzzyMode", "Нечітке порівняння");
        add("gui.tooltips.ae2.FZIgnoreAll", "Будь-які збіги");
        add("gui.tooltips.ae2.FZPercent_25", "Розділити шкоду на 25%");
        add("gui.tooltips.ae2.FZPercent_50", "Розділити шкоду на 50%");
        add("gui.tooltips.ae2.FZPercent_75", "Розділити шкоду на 75%");
        add("gui.tooltips.ae2.FZPercent_99", "Розділити пошкоджені елементи");

        add("gui.tooltips.ae2.IOMode", "Режим входу/виходу");
        add("gui.tooltips.ae2.Read", "Лише витягувати");
        add("gui.tooltips.ae2.Write", "Тільки вставка");
        add("gui.tooltips.ae2.ReadWrite", "Двонаправлений");

        add("gui.tooltips.ae2.FilterOnExtract", "Відфільтровані операції");
        add("gui.tooltips.ae2.FilterOnExtractEnabled", "Фільтр по вставці та витягуванню.");
        add("gui.tooltips.ae2.FilterOnExtractDisabled", "Фільтр тільки по вставці.");

        add("gui.tooltips.ae2.ReportInaccessibleItems", "Повідомити про недоступні предмети");
        add("gui.tooltips.ae2.ReportInaccessibleItemsYes", "Так: предмети, які не можна витягнути будуть видимими.");
        add("gui.tooltips.ae2.ReportInaccessibleItemsNo", "Ні: Видимі лише предмети, що витягуються.");
        add("gui.tooltips.ae2.ReportInaccessibleFluids", "Повідомити про недоступні рідини");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsYes", "Так: Рідини, які неможливо витягнути, будуть видимими.");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsNo", "Ні: Видимі лише рідини, що витягуються.");

        add("gui.tooltips.ae2.PartitionStorage", "Розділ сховища");
        add("gui.tooltips.ae2.PartitionStorageHint", "Налаштовує розділ на основі збережених предметів.");
        add("gui.ae2.CopyMode", "Режим копіювання");
        add("gui.ae2.CopyModeDesc", "Визначає, чи буде очищено вміст панелі конфігурації при видаленні комірки.");

        add("gui.tooltips.ae2.BlockPlacement", "Розміщення блоків");
        add("gui.tooltips.ae2.BlockPlacementYes", "Блоки будуть розміщатись як блоки.");
        add("gui.tooltips.ae2.BlockPlacementNo", "Блоки будуть випадати як предмети.");

        add("gui.tooltips.ae2.SchedulingMode", "Режим планування");
        add("gui.tooltips.ae2.SchedulingModeDefault",
                "Експортуйте перший предмет, доки мережа не спорожніє, а потім спробуйте експортувати наступні.");
        add("gui.tooltips.ae2.SchedulingModeRoundRobin", "Експорт з використанням циклічного режиму.");
        add("gui.tooltips.ae2.SchedulingModeRandom", "Експортувати предмети у випадковому режимі.");

        add("gui.tooltips.ae2.InterfaceBlockingMode", "Режим блокування");
        add("gui.tooltips.ae2.Blocking", "Не виштовхуйте створювані предмети, якщо інвентар містить шаблон.");
        add("gui.tooltips.ae2.NonBlocking", "Ігнорувати вміст цільового інвентарю.");
        add("gui.tooltips.ae2.InterfaceCraftingMode", "Режим створення");
        add("gui.tooltips.ae2.InterfaceSetStockAmount", "Встановити рівень запасів");

        add("gui.tooltips.ae2.LockCraftingMode", "Заблокувати створення");
        add("gui.tooltips.ae2.LockCraftingModeNone", "Ніколи");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneHigh", "З сигналом редстоуну");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneLow", "Без сигналу редстоуну");
        add("gui.tooltips.ae2.LockCraftingUntilRedstonePulse", "До отримання імпульсу редстоуну");
        add("gui.tooltips.ae2.LockCraftingUntilResultReturned", "До отримання результату головного майстрування");
        add("gui.ae2.CraftingLockIsLocked", "Створення заблоковане");
        add("gui.ae2.CraftingLockIsUnlocked", "Створення розблоковано");

        add("gui.tooltips.ae2.TransferDirection", "Напрямок передачі");
        add("gui.tooltips.ae2.TransferToStorageCell", "Передати дані до комірки зберігання");
        add("gui.tooltips.ae2.TransferToNetwork", "Передати дані до мережі");

        add("gui.tooltips.ae2.OperationMode", "Режим роботи");
        add("gui.tooltips.ae2.MoveWhenEmpty", "Перемістити до виводу, коли порожній.");
        add("gui.tooltips.ae2.MoveWhenWorkIsDone", "Перемістити до виходу, коли робота виконана.");
        add("gui.tooltips.ae2.MoveWhenFull", "Перемістити до виводу, коли заповниться.");

        add("gui.tooltips.ae2.CondenserOutput", "ME-Конденсатор - Вихід");
        add("gui.tooltips.ae2.Trash", "Знищити предмети");
        add("gui.tooltips.ae2.MatterBalls", "Конденсувати в м'ячики матерії\n%s за предмет");
        add("gui.tooltips.ae2.Singularity", "Конденсувати в сингулярність\n%s за предмет");

        add("gui.tooltips.ae2.InscriberSideness", "Режим доступу до автоматизації");
        add("gui.tooltips.ae2.InscriberSidenessSeparate", "Автоматизація може мати доступ до слотів з певних сторін.");
        add("gui.tooltips.ae2.InscriberSidenessCombined",
                "Автоматизація має доступ до будь-якого слоту. Слоти для вставки не можуть бути витягнуті.");
        add("gui.tooltips.ae2.AutoExport", "Автоекспорт");
        add("gui.tooltips.ae2.AutoExportOn",
                "Вироблені предмети автоекспортуватимуть з будь-якої сторони витягування.");
        add("gui.tooltips.ae2.AutoExportOff", "Вироблені предмети не автоекспортуватимуть.");
        add("gui.tooltips.ae2.InscriberBufferSize", "Розмір складування у вхідну комірку");
        add("gui.tooltips.ae2.InscriberBufferHigh", "Складувати до 64");
        add("gui.tooltips.ae2.InscriberBufferLow", "Складувати до 4");
        add("gui.tooltips.ae2.InscriberBufferVeryLow", "Стек до 1");

        add("gui.tooltips.ae2.OverlayMode", "Режим накладення");
        add("gui.tooltips.ae2.OverlayModeYes", "Показує завантажену область у світі.");
        add("gui.tooltips.ae2.OverlayModeNo", "Завантажена область прихована.");

        add("gui.ae2.TransparentFacades", "Прозорі фасади");
        add("gui.ae2.TransparentFacadesHint",
                "Керує видимістю фасадів, коли мережевий інструмент знаходиться на панелі інструментів.");

        // GUI: terminals
        add("gui.tooltips.ae2.SortBy", "Сортувати за");
        add("gui.tooltips.ae2.ItemName", "Найменування");
        add("gui.tooltips.ae2.NumberOfItems", "Кількістю предметів");
        add("gui.tooltips.ae2.Mod", "Мод");
        add("gui.tooltips.ae2.SortOrder", "Порядок сортування");
        add("gui.tooltips.ae2.Ascending", "За зростанням");
        add("gui.tooltips.ae2.Descending", "За спаданням");

        add("gui.tooltips.ae2.View", "Вигляд");
        add("gui.tooltips.ae2.StoredItems", "Збережені предмети");
        add("gui.tooltips.ae2.StoredCraftable", "Збережені / Створювальні");
        add("gui.tooltips.ae2.Craftable", "Створювальні");
        add("gui.tooltips.ae2.TypeFilter", "Тип фільтру");
        add("gui.ae2.ConfigureVisibleTypes", "Налаштування видимих типів");
        add("gui.ae2.ConfigureImportedTypes", "Налаштування імпортованих типів");
        add("gui.ae2.TerminalViewCellsTooltip", "Перегляд комірок");

        add("gui.tooltips.ae2.TerminalStyle", "Стиль терміналу");
        add("gui.tooltips.ae2.TerminalStyle_Small", "Малий термінал");
        add("gui.tooltips.ae2.TerminalStyle_Medium", "Середній термінал");
        add("gui.tooltips.ae2.TerminalStyle_Tall", "Високий термінал");
        add("gui.tooltips.ae2.TerminalStyle_Full", "Повнорозмірний термінал");

        add("gui.ae2.TerminalSettingsTitle", "Налаштування терміналу");
        add("gui.tooltips.ae2.TerminalSettings", "Налаштування терміналу");
        add("gui.ae2.TerminalSettingsPinAutoCraftedItems", "Закріпити автоматично створені предмети до першого рядка");
        add("gui.ae2.TerminalSettingsNotifyForFinishedJobs",
                "Повідомляти про закінчення завдань майстрування (потрібен бездротовий термінал)");
        add("gui.ae2.TerminalSettingsClearGridOnClose", "Автоматично очищати сітку термінала після закриття (якщо є)");

        add("gui.ae2.SearchPlaceholder", "Пошук...");
        add("gui.ae2.SearchTooltip", "Пошук за назвою");
        add("gui.ae2.SearchTooltipModId", "Використовуйте @ для пошуку по моду (@ae2)");
        add("gui.ae2.SearchTooltipItemId", "Використовувати * для пошуку за ідентифікатором (*cell)");
        add("gui.ae2.SearchTooltipTag", "Використовуйте # для пошуку за тегами (#ingot)");
        add("gui.ae2.SearchTooltipToolTips", "Використовувати $ для пошуку в підказках ($looting)");

        add("gui.ae2.SearchSettingsTitle", "Налаштування пошуку");
        add("gui.tooltips.ae2.SearchSettingsTooltip", "Показати налаштування пошуку");
        add("gui.ae2.SearchSettingsUseInternalSearch", "Використовувати AE");
        add("gui.ae2.SearchSettingsUseExternalSearch", "Використати %s");
        add("gui.ae2.SearchSettingsAutoFocus", "Автофокус відкривається");
        add("gui.ae2.SearchSettingsRememberSearch", "Запам‘ятати останній пошук");
        add("gui.ae2.SearchSettingsClearExternal", "Очистити %s пошук при відкритті");
        add("gui.ae2.SearchSettingsSyncWithExternal", "Синхронізувати з %s пошуком");
        add("gui.ae2.SearchSettingsReplaceWithExternal", "Замінити з %s пошуком");

        add("gui.tooltips.ae2.FilterMode", "Фільтр пошуку");
        add("gui.tooltips.ae2.FilterModeClear", "Очищайте при кожному відкритті.");
        add("gui.tooltips.ae2.FilterModeKeep", "Відновити попередній фільтр пошуку.");
        add("gui.tooltips.ae2.InventoryTweaks", "Налаштування інвентарю");
        add("gui.tooltips.ae2.TrashController", "Видалення за допомогою Shift / Space.");

        add("gui.tooltips.ae2.StoredAmount", "Збережено: %s");
        add("gui.tooltips.ae2.RequestableAmount", "Запитаний: %s");
        add("gui.tooltips.ae2.Serial", "Серійний номер: %d");
        add("gui.ae2.ShowingOf", "Показано %d із %d");

        add("gui.tooltips.ae2.Stash", "Зберігати предмети");
        add("gui.tooltips.ae2.StashDesc", "Повернути предмети на сітці для створення в мережу.");
        add("gui.tooltips.ae2.StashToPlayer", "Взяти предмети");
        add("gui.tooltips.ae2.StashToPlayerDesc", "Повернути предмети на сітці для створення в інвентар гравця.");

        add("gui.tooltips.ae2.InterfaceTerminalDisplayMode", "Режим показу");
        add("gui.tooltips.ae2.ShowAllProviders", "Показати всіх провайдерів шаблонів");
        add("gui.tooltips.ae2.ShowVisibleProviders", "Показати видимих провайдерів шаблонів");
        add("gui.tooltips.ae2.ShowNonFullProviders", "Показати видимих провайдерів шаблонів з порожніми слотами");
        add("gui.ae2.PatternAccessTerminalHint", "Показувати або приховати від термінала доступу шаблонів.");
        add("gui.ae2.AttachedTo", "Прикріплено: %s");
        add("gui.ae2.Unattached", "Не прикріплений");
        add("gui.ae2.AdjacentToDifferentMachines", "Поряд з різними машинами");

        // GUI: autocrafting
        add("gui.ae2.AutoCrafting", "Автомайстрування");
        add("gui.ae2.CraftingPlan", "План створення - %s");
        add("gui.ae2.PartialPlan", "Частковий план (відсутні інгредієнти)");
        add("gui.ae2.CraftingStatus", "Статус створення");
        add("gui.ae2.CraftingCPUs", "Процесори");
        add("gui.ae2.CPUs", "ЦП");
        add("gui.ae2.SelectedCraftingCPU", "Створення ЦП: %s");
        add("gui.ae2.NoCraftingCPUs", "Процесори не доступні");
        add("gui.ae2.NoCraftingJobs", "Немає активного завдання на створення");
        add("gui.ae2.Automatic", "Автоматично");

        add("gui.ae2.CalculatingWait", "Обчислення, будь ласка, зачекайте...");
        add("gui.ae2.BytesUsed", "%s Байтів використано");
        add("gui.ae2.ConfirmCraftCpuStatus", "Сховище: %s : Співпроцесори: %s");
        add("gui.ae2.ConfirmCraftNoCpu", "Сховище: N/A : Співпроцесори: N/A");

        add("gui.ae2.FromStorage", "Доступно: %s");
        add("gui.ae2.Missing", "Відсутній: %s");
        add("gui.ae2.ToCraft", "Створити: %s");
        add("gui.ae2.Crafting", "Створення: %s");
        add("gui.ae2.Scheduled", "Заплановано: %s");

        add("gui.tooltips.ae2.CpuSelectionMode", "Режим автоматичного вибору ЦП");
        add("gui.tooltips.ae2.CpuSelectionModeAny", "Для запитів гравців або автоматизації");
        add("gui.tooltips.ae2.CpuSelectionModePlayersOnly", "Тільки для запитів гравців");
        add("gui.tooltips.ae2.CpuSelectionModeAutomationOnly", "Тільки через автоматичні запити");

        add("gui.tooltips.ae2.CpuStatusStorage", "%s Сховище");
        add("gui.tooltips.ae2.CpuStatusCoProcessor", "%s Співпроцесор");
        add("gui.tooltips.ae2.CpuStatusCoProcessors", "%s Співпроцесори");
        add("gui.tooltips.ae2.CpuStatusCrafting", "Створення %s");
        add("gui.tooltips.ae2.CpuStatusCraftedIn", "Створено %s в %s");

        add("gui.ae2.CraftErrorIncompletePlan", "Неповний план не може бути залученим.");
        add("gui.ae2.CraftErrorMissingIngredient", "Деякі інгредієнти не вдалося витягнути з мережі.");
        add("gui.ae2.CraftErrorCpuBusy", "Вибраний процесор уже працює над іншим завданням.");
        add("gui.ae2.CraftErrorCpuOffline", "Обраний процесор офлайн.");
        add("gui.ae2.CraftErrorCpuTooSmall", "Не вистачає пам'яті для процесора.");
        add("gui.ae2.CraftErrorNoCpuFound", "У мережі немає процесорів майстрування.");
        add("gui.ae2.CraftErrorNoSuitableCpu", "Жоден з процесорів майстрування не підходить для цієї роботи.");
        add("gui.ae2.CraftErrorNoSuitableCpuBusy", "%d Зайнятий");
        add("gui.ae2.CraftErrorNoSuitableCpuOffline", "%d офлайн");
        add("gui.ae2.CraftErrorNoSuitableCpuTooSmall", "%d занадто малий");
        add("gui.ae2.CraftErrorNoSuitableCpuExcluded", "%d Виключено");
        add("gui.ae2.CraftErrorReplan", "Перепланувати");
        add("gui.ae2.CraftErrorRetry", "Повторити");

        add("gui.ae2.ToastCraftingJobFinishedTitle", "Автомайстрування завершено");
        add("gui.ae2.ToastCraftingJobFinishedText", "%d %s");

        add("gui.tooltips.ae2.CpuStatusSuspended", "Призупинено");

        // GUI: patterns
        add("gui.ae2.Patterns", "Шаблони");
        add("gui.ae2.CraftingPattern", "Шаблони майстрування");
        add("gui.ae2.ProcessingPattern", "Шаблон обробки");
        add("gui.ae2.SmithingTablePattern", "Шаблон ковальського стола");
        add("gui.ae2.StonecuttingPattern", "Шаблон каменяра");
        add("gui.ae2.Encoded", "Закодований");
        add("gui.ae2.InvalidPattern", "Неприпустимий шаблон");

        add("gui.ae2.Crafts", "Створює");
        add("gui.ae2.Produces", "Виробляє");
        add("gui.ae2.PatternTooltipSubstitutions", "Замінники альтернативні елементи");
        add("gui.ae2.PatternTooltipFluidSubstitutions", "Використовує рідини напряму");

        add("gui.tooltips.ae2.Encode", "Закодувати шаблон");
        add("gui.tooltips.ae2.EncodeDescription",
                "Запишіть введений шаблон для поточного закодованого шаблону або ж залиште поле пустим.");
        add("gui.tooltips.ae2.CycleProcessingOutput", "Циклічні виходи");
        add("gui.tooltips.ae2.CycleProcessingOutputTooltip", "Змінити основний вихід цього шаблону");

        add("gui.ae2.PatternEncoding.primary_processing_result_tooltip", "Основний результат обробки");
        add("gui.ae2.PatternEncoding.primary_processing_result_hint",
                "Можна надіслати запит через систему автоматичного створення.");
        add("gui.ae2.PatternEncoding.secondary_processing_result_tooltip", "Вторинний результат обробки");
        add("gui.ae2.PatternEncoding.secondary_processing_result_hint",
                "Неможливо безпосередньо запрошувати через автоматичну систему створення, але буде використовуватися перед збереженими предметами в багатокрокових рецептах.");

        add("gui.tooltips.ae2.SubstitutionsOn", "Заміни дозволені");
        add("gui.tooltips.ae2.SubstitutionsDescEnabled", "Натисніть, щоб запобігти альтернативні предмети в рецепті.");
        add("gui.tooltips.ae2.SubstitutionsOff", "Заміни заборонені");
        add("gui.tooltips.ae2.SubstitutionsDescDisabled", "Натисніть, щоб дозволити альтернативні предмети в рецепті.");
        add("gui.tooltips.ae2.FluidSubstitutions", "Підстановки рідини");
        add("gui.tooltips.ae2.FluidSubstitutionsDescEnabled",
                "Використовувати рідини замість предметів.\\n\nЗамінні інгредієнти позначено зеленим.");
        add("gui.tooltips.ae2.FluidSubstitutionsDescDisabled", "Не використовуйте рідини.");

        add("gui.ae2.ReturnInventory", "Інвентар повернення");

        // GUI: storage cells and upgrades
        add("gui.ae2.MENetworkStorage", "ME-Мережеве сховище");
        add("gui.ae2.ExternalStorage", "Зовнішнє сховище (%s)");
        add("gui.ae2.CantStoreItems", "Неможливо зберегти зміст!");
        add("gui.ae2.CantFitInsideStorageCell", "Цей предмет не поміститься в інших клітинах зберігання");
        add("gui.ae2.IncompatibleWithCell", "Несумісне з клітиною");

        add("gui.ae2.Partitioned", "Розділений");
        add("gui.ae2.Included", "Включено");
        add("gui.ae2.Excluded", "Виключити");
        add("gui.ae2.Precise", "Точне");
        add("gui.ae2.Fuzzy", "Нечітке");

        add("gui.ae2.Unformatted", "Не форматовано");
        add("gui.ae2.SerialNumber", "Серійний номер: %s");
        add("gui.ae2.StoredSize", "Збережений розмір: %dx%dx%d");
        add("gui.ae2.SpatialCapacity", "Ємність: %dx%dx%d");

        add("gui.ae2.StorageCellTooltipUpgrades", "Модифікатори:");
        add("gui.ae2.CompatibleUpgrades", "Сумісні покращення:");
        add("gui.ae2.CompatibleUpgrade", "%s (%s)");
        add("gui.tooltips.ae2.SupportedBy", "Підтримується:");

        // GUI: network, energy, wireless and spatial IO
        add("gui.ae2.NetworkDetails", "Деталі мережі (%d каналів)");
        add("gui.ae2.ChannelEnergyDrain", "Пасивне споживання: %s");
        add("gui.ae2.EnergyDrain", "Пасивне споживання: %s");
        add("gui.ae2.EnergyGenerationCapacity", "Потужність генерації: %s");
        add("gui.ae2.PowerInputRate", "Генерування енергії: %s");
        add("gui.ae2.PowerUsageRate", "Використання енергії: %s");
        add("gui.ae2.StoredEnergy", "Накопичена енергія");
        add("gui.ae2.Installed", "Встановлено: %s");
        add("gui.ae2.NoChannel", "Відсутній канал");
        add("gui.ae2.OutOfPower", "Поза межами влади");

        add("gui.ae2.Linked", "З’єднані");
        add("gui.ae2.Unlinked", "Розірвано зв'язок");
        add("gui.ae2.WirelessRange", "Діапазон: %s m");
        add("gui.tooltips.ae2.LinkWirelessTerminal", "Прив'яжіть бездротовий термінал тут");
        add("gui.tooltips.ae2.PlaceWirelessBooster", "Збільшення діапазону за допомогою бездротового прискорювача");
        add("gui.ae2.InvalidSingularity", "Недопустима сингулярність");

        add("gui.ae2.StoredPower", "Накопичена енергія: %s");
        add("gui.ae2.MaxPower", "Макс. енергія: %s");
        add("gui.ae2.RequiredPower", "Необхідна сила: %s");
        add("gui.ae2.Efficiency", "Ефективність: %s%%");
        add("gui.ae2.SCSSize", "Розмір SCS: %sx%sx%s");
        add("gui.ae2.SCSInvalid", "Розмір SCS - недійсний:");

        add("gui.ae2.SpatialAnchorStatistics", "Статистика мережі");
        add("gui.ae2.SpatialAnchorUsedPower", "Використання енергії: %s");
        add("gui.ae2.SpatialAnchorLoadedChunks", "Завантажено чанків: %s");
        add("gui.ae2.SpatialAnchorAll", "Охоплення: %d чанків у %d світі");
        add("gui.ae2.SpatialAnchorAllLoaded", "Завантаження: %d чанків у %d світі");

        // Item tooltips and recipe hints
        add("gui.ae2.MysteriousQuote", "«Через інших ми стаємо собою»");
        add("gui.ae2.NotSoMysteriousQuote", "«Дуже далеко, не важливо наскільки»");
        add("gui.tooltips.ae2.DoesntDespawn", "Цей елемент не зникне.");

        add("gui.ae2.CanBeEnchanted", "Можна зачарувати");
        add("gui.ae2.IncreasedEnergyUseFromEnchants", "Зачарування збільшує споживання енергії");
        add("gui.ae2.IntrinsicEnchant", "Завжди має принаймні %s");
        add("gui.ae2.TankBucketCapacity", "Може зберігати до %d відер");
        add("gui.ae2.TankAmount", "Кількість: %d");
        add("gui.ae2.TankCapacity", "Ємність: %d");

        add("gui.ae2.Facade", "Фасад (%s)");
        add("gui.ae2.FacadeCrafting", "Виготовлення фасадів");
        add("gui.ae2.PutAFluixBlock", "Покладіть флюїксовий блок тут");
        add("gui.ae2.PutAQuartzTool", "Покладіть кварцові інструменти чи зброю тут");

        add("gui.ae2.P2PAttunementEnergy", "Портативне енергетичне сховище (тобто батарейки)");
        add("gui.ae2.P2PAttunementFluid", "Портативне сховище рідин (тобто цистерни, відра)");
        add("gui.ae2.OCTunnel", "OpenComputers");
        add("gui.ae2.PressureTunnel", "Тиск");

        add("gui.ae2.InWorldCrafting", "AE2 у світовому створені");
        add("gui.ae2.CertusQuartzObtain",
                "Істинний кварц вирощують за допомогою різних блоків родючого істинного кварцу, які можна знайти в метеоритах або виготовлених зі звичайних блоків істинного кварцу.");
        add("gui.ae2.inWorldCraftingPresses",
                "Шаблони для штампувального преса, отримані шляхом розбиття таємничих кубів. Таємничі куби знаходяться в центрі метеоритів, які можна знайти в усьому світі. Вони можуть знаходитися за допомогою компаса метеориту.");
        add("gui.ae2.inWorldSingularity",
                "Для того, щоб створити складіть 1 сингулярність і 1 пил ендеру та викликати вибух в межах діапазону предметів.");
        add("gui.ae2.TransformTypeExplode", "Вибух");
        add("gui.ae2.TransformTypeThrowInFluid", "Додайте %s");

        add("gui.ae2.OfSecondOutput", "%1$d%% шанс на вторинний вихід.");
        add("gui.ae2.NoSecondOutput", "Немає вторинного виходу");
        add("gui.ae2.MultipleOutputs", "%1$d%% вторинного, %2$d%% третинного виходу.");

        // Chat and action bar messages
        add("chat.ae2.LoadedSettings", "Завантажено конфігурацію пристрою з карти пам'яті.");
        add("chat.ae2.SavedSettings", "Скопійовано поточну конфігурацію пристрою до пам'яті карти.");
        add("chat.ae2.ResetSettings", "Нову конфігурацію пристрою створено та скопійовано на карту пам'яті.");
        add("chat.ae2.SettingCleared", "Карта пам'яті очищена.");
        add("chat.ae2.InvalidMachine", "Не вдалося завантажити налаштування з несумісного пристрою.");
        add("chat.ae2.InvalidMachinePartiallyRestored", "Частково завантажено конфігурацію: %s.");
        add("chat.ae2.MissingUpgrades", "Недостатньо %s для відновлення покращень (відсутній %s).");
        add("chat.ae2.MissingBlankPatterns",
                "Не достатньо порожнього шаблону для відновлення шаблонів (відсутній %s).");
        add("gui.ae2.RestoredGenericSettingConfigInv", "налаштування інвентарю");
        add("gui.ae2.RestoredGenericSettingPriority", "пріоритет");
        add("gui.ae2.RestoredGenericSettingSettings", "налаштування");
        add("gui.ae2.RestoredGenericSettingUpgrades", "модифікатори");

        add("exported_setting.ae2.exported_config_inv", "Фільтр");
        add("exported_setting.ae2.exported_custom_name", "Власне ім'я");
        add("exported_setting.ae2.exported_level_emitter_value", "Значення Емітера рівня");
        add("exported_setting.ae2.exported_p2p_frequency", "Частота P2P");
        add("exported_setting.ae2.exported_p2p_type", "P2P Type");
        add("exported_setting.ae2.exported_patterns", "Шаблони");
        add("exported_setting.ae2.exported_priority", "Пріоритет");
        add("exported_setting.ae2.exported_push_direction", "Напрямок push");
        add("exported_setting.ae2.exported_settings", "Налаштування");
        add("exported_setting.ae2.exported_upgrades", "Покращення");

        add("chat.ae2.MaxUpgradesInstalled", "Досягнуто максимальне покращення ємності для цієї машини.");
        add("chat.ae2.MaxUpgradesOfTypeInstalled", "Подальше встановлення карт покращення цього типу неможливе.");
        add("chat.ae2.UnsupportedUpgrade", "Це покращення не підтримується цією машиною.");
        add("chat.ae2.OnlyEmptyCellsCanBeDisassembled", "Тільки порожні комірки зберігання можуть бути розібрані.");
        add("chat.ae2.ChestCannotReadStorageCell", "ME скриня не може прочитати комірку зберігання.");
        add("chat.ae2.CraftingCpuBusy", "Цей процесор зайнятий для створення!");
        add("chat.ae2.AmmoDepleted", "Кулі видалені.");
        add("chat.ae2.isNowLocked", "Монітор зараз заблокований.");
        add("chat.ae2.isNowUnlocked", "Монітор зараз розблокований.");
        add("chat.ae2.FacadePropertySelected", "Зараз циклічне переміщення властивості «%s».");
        add("chat.ae2.FacadePropertyWrapped",
                "Загорнуті навколо першого значення%s'. Ви можете змінити властивості, натискаючи на фасад.");

        add("chat.ae2.DeviceNotLinked", "Пристрій не прив'язано.");
        add("chat.ae2.LinkedNetworkNotFound", "Не вдалося знайти прив'язану мережу");
        add("chat.ae2.OutOfRange", "Бездротова мережа поза зоною досяжності.");
        add("chat.ae2.DeviceNotPowered", "Недостатньо енергії для пристрою.");
        add("chat.ae2.MachineNotPowered", "У машини відсутнє живлення.");
        add("chat.ae2.CommunicationError", "Помилка з'єднання з мережею.");
        add("chat.ae2.UnknownHotkey", "Невідома гаряча клавіша: ");
        add("ae2.permission_denied", "У вас недостатньо прав для доступу до цього.");

        add("chat.ae2.NoSpatialIOLevel", "Рівень просторового входу/виходу невідомий: %s");
        add("chat.ae2.NoSpatialIOPlots", "Нема просторових ділянок входу/вихода.");
        add("chat.ae2.NotInSpatialStorageLevel", "Повинно буди у межах просторового рівня зберігання.");
        add("chat.ae2.NotStorageCell", "Елементи камери зберігання не реалізовані в інтерфейсі камери!");
        add("chat.ae2.Plot", "Ділянка");
        add("chat.ae2.PlotID", "Ідентифікатор ділянки");
        add("chat.ae2.PlotNotFound", "Ділянку не знайдено: %s");
        add("chat.ae2.PlotNotFoundForCurrentPosition", "Не вдалося знайти ділянку для поточної позиції.");
        add("chat.ae2.ClickToShowDetails", "Натисніть, щоб подивитись деталі");
        add("chat.ae2.ClickToTeleport", "Натисніть, щоб телепортуватись на ділянку");
        add("chat.ae2.Origin", "Оригінал");
        add("chat.ae2.Size", "Розмір");
        add("chat.ae2.Owner", "Власник");
        add("chat.ae2.PlayerConnected", "%s [Під'єднано]");
        add("chat.ae2.PlayerDisconnected", "%s [Роз’єднано]");
        add("chat.ae2.MinecraftProfile", "Профіль Minecraft (%s)");
        add("chat.ae2.UnknownAE2Player", "Невідомий AE2 гравець (%s)");
        add("chat.ae2.Unknown", "Невідомо");
        add("chat.ae2.RegionFile", "Файл регіону");
        add("chat.ae2.LastTransition", "Останній перехід:");
        add("chat.ae2.LastTransitionUnknown", "Останній перехід невідомий");
        add("chat.ae2.NoLastTransition", "Ця ділянка не має останніх відомих переходів.");
        add("chat.ae2.Source", "Джерело");
        add("chat.ae2.SourceLink", "%s - %s до %s");
        add("chat.ae2.When", "Коли");

        add("chat.ae2.ChannelModeCurrent", "Поточний режим каналу: %s");
        add("chat.ae2.ChannelModeSet", "Режим каналу встановлений в: %s. Оновлено %s сіток.");
        add("chat.ae2.CompassTestSection", "Секція [y=%d-%d] %d: %b");
        add("chat.ae2.TestWorldNotInCreativeMode", "Команда може використовуватися тільки у творчому режимі.");
        add("chat.ae2.TestWorldNotInSuperflat", "Тестовий світ може бути встановлений лише як надплаский!");
        add("chat.ae2.TestWorldSetupComplete", "Налаштування тестового світу завершиться через %s");
        add("chat.ae2.TestWorldSetupFailed", "Налаштування тестового світу провалено: %s");
        add("chat.ae2.SpecialThanks", "Особлива подяка %s");

        // Commands
        add("commands.ae2.usage",
                "Команди, надані Applied Energistics 2 - використовуйте список /ae2 list для списку і /ae2 help _____ для довідки з командою.");
        add("commands.ae2.permissions", "У вас немає достатніх прав для використання цієї команди.");
        add("commands.ae2.ChunkLoggerOn", "Чанк-журнал зараз ввімкнено");
        add("commands.ae2.ChunkLoggerOff", "Списання чанків вимкнено");

        // Jade (block information)
        add("waila.ae2.DeviceOnline", "Пристрій в мережі");
        add("waila.ae2.DeviceOffline", "Пристрій не в мережі");
        add("waila.ae2.DeviceMissingChannel", "Немає каналу для пристрою");
        add("waila.ae2.NetworkBooting", "Завантаження мережі");
        add("waila.ae2.Channels", "%1$d канали");
        add("waila.ae2.ChannelsOf", "%1$d з %2$d каналів");
        add("waila.ae2.ErrorControllerConflict", "Помилка: конфлікт контролерів");
        add("waila.ae2.ErrorNestedP2PTunnel", "Помилка: Вкладений P2P тунель");
        add("waila.ae2.ErrorTooManyChannels", "Помилка: Занадто багато каналів");

        add("waila.ae2.P2PUnlinked", "Зв'язок розірвано");
        add("waila.ae2.P2PInputOneOutput", "Зв'язані (вхідна сторона)");
        add("waila.ae2.P2PInputManyOutputs", "З'єднано (Вхідна сторона) - %d виходів");
        add("waila.ae2.P2POutput", "Зв'язані (Вихідна сторона)");
        add("waila.ae2.P2PFrequency", "Частота: %s");
        add("waila.ae2.P2PMECarriedChannels", "Різьблені канали: %d");

        add("waila.ae2.CraftingLockedByRedstoneSignal", "Заблоковано сигналом редстоуну");
        add("waila.ae2.CraftingLockedByLackOfRedstoneSignal", "Заблоковано через відсутність сигналу редстоуну");
        add("waila.ae2.CraftingLockedUntilPulse", "Очікування імпульсу редстоуну для розблокування");
        add("waila.ae2.CraftingLockedUntilResult", "Очікування %s (%d) для розблокування");

        add("waila.ae2.Charged", "%d%% заряджено");
        add("waila.ae2.Stored", "Зберігається: %s / %s");
        add("waila.ae2.Contains", "Містить: %s");
        add("waila.ae2.Crafting", "Створення: %s");
        add("waila.ae2.Showing", "Показ");
        add("waila.ae2.Locked", "Заблоковано");
        add("waila.ae2.Unlocked", "Розблоковано");
        add("waila.ae2.Suppressed", "Без голосу");
        add("waila.ae2.EnchantedWith", "Зачарований на:");

        add("config.jade.plugin_ae2.charger", "AE2 Зарядний пристрій");
        add("config.jade.plugin_ae2.crafting_monitor", "AE2 Монітор майстрування");
        add("config.jade.plugin_ae2.debug", "AE2 інформація налагодження");
        add("config.jade.plugin_ae2.grid_node_state", "AE2 стан мережі");
        add("config.jade.plugin_ae2.part_icon", "AE2 частина значка");
        add("config.jade.plugin_ae2.part_mod_name", "AE2 ім'я модифікації");
        add("config.jade.plugin_ae2.part_name", "AE2 частина імені");
        add("config.jade.plugin_ae2.part_tooltip", "AE2 частина підказки");
        add("config.jade.plugin_ae2.pattern_provider", "AE2 постачальник шаблонів");
        add("config.jade.plugin_ae2.power_storage", "AE2 стан живлення");

        // The One Probe (block information)
        add("theoneprobe.ae2.device_online", "Пристрій в мережі");
        add("theoneprobe.ae2.device_offline", "Пристрій не в мережі");
        add("theoneprobe.ae2.device_missing_channel", "Недостатньо каналів");
        add("theoneprobe.ae2.channels", "%1$d канали");
        add("theoneprobe.ae2.channels_of", "%1$d з %2$d каналів");
        add("theoneprobe.ae2.nested_p2p_tunnel", "Помилка: Вкладений P2P тунель");

        add("theoneprobe.ae2.p2p_unlinked", "Зв'язок розірвано");
        add("theoneprobe.ae2.p2p_input_one_output", "Зв'язані (вхідна сторона)");
        add("theoneprobe.ae2.p2p_input_many_outputs", "З'єднано (Вхідна сторона) - %d виходів");
        add("theoneprobe.ae2.p2p_output", "Зв'язані (Вихідна сторона)");
        add("theoneprobe.ae2.p2p_frequency", "Частота: %1$s");

        add("theoneprobe.ae2.stored_energy", "%1$d / %2$d");
        add("theoneprobe.ae2.contains", "Містить");
        add("theoneprobe.ae2.crafting", "Створення: %1$s");
        add("theoneprobe.ae2.showing", "Показ");
        add("theoneprobe.ae2.locked", "Заблоковано");
        add("theoneprobe.ae2.unlocked", "Розблоковано");

        // JEI, REI and EMI (recipe viewers)
        add("ae2.emi_integration.category_charger", "Зарядний пристрій");
        add("ae2.emi_integration.category_condenser", "Конденсатор");
        add("ae2.emi_integration.category_entropy_manipulator", "Маніпулятор ентропії");
        add("ae2.emi_integration.category_inscriber", "Штампувальний прес");

        add("ae2.rei_jei_integration.transform_category", "Трансформація у світі");
        add("ae2.rei_jei_integration.submerge_in", "Занурити в");
        add("ae2.rei_jei_integration.explosion", "Вибух");
        add("ae2.rei_jei_integration.consumed", "Спожито");
        add("ae2.rei_jei_integration.flowing_fluid_name", "%s (текучий)");
        add("ae2.rei_jei_integration.right_click", "ПКМ");
        add("ae2.rei_jei_integration.shift_right_click", "Shift+ПКМ");

        add("ae2.rei_jei_integration.charger_required_power", "%d поверніть ручку або використає %d");
        add("ae2.rei_jei_integration.crank_description",
                "Приєднайте ручку до зарядного пристрою, щоб заживити його вручну.");
        add("ae2.rei_jei_integration.entropy_manipulator_heat", "Нагрів (%d AE)");
        add("ae2.rei_jei_integration.entropy_manipulator_cool", "Охолодження (%d AE)");

        add("ae2.rei_jei_integration.p2p_tunnel_attunement", "Налаштування P2P тунелю");
        add("ae2.rei_jei_integration.p2p_api_attunement", "Налаштувати з будь-чим:");
        add("ae2.rei_jei_integration.p2p_tag_attunement", "Налаштувати на будь-який видимий предмет");

        add("ae2.rei_jei_integration.certus_quartz_growth", "Ріст істинного кварцу");
        add("ae2.rei_jei_integration.quartz_buds_grow_on_budding_quartz",
                "Зародки істинного кварцу ростуть на родючому істинному кварці.");
        add("ae2.rei_jei_integration.buds_drop_dust_when_not_fully_grown",
                "Брунька кварцу викидає пил коли він повністю виріс.");
        add("ae2.rei_jei_integration.fully_grown_buds_drop_crystals",
                "Повністю вирощена брунька кварцу скидає кристали.");
        add("ae2.rei_jei_integration.fortune_applies", "Зачарування удачі застосовується");
        add("ae2.rei_jei_integration.imperfect_budding_quartz_decays",
                "Недосконалий родючий кварц може псуватися при вирощуванні кристалів.");
        add("ae2.rei_jei_integration.decay_chance", "%d%% шанс");
        add("ae2.rei_jei_integration.budding_quartz_decays_when_broken",
                "Родючий істинний кварц занепадає при ламанні.");
        add("ae2.rei_jei_integration.silk_touch_prevents_decay_for_imperfect",
                "Шовковий дотик запобігає занепаду недосконалого кварцу.");
        add("ae2.rei_jei_integration.spatial_io_never_causes_any_decay",
                "Просторовий вхід/вихід ніколи не викликає занепаду.");
        add("ae2.rei_jei_integration.budding_quartz_creation_and_worldgen",
                "Бруньки кварцу можна знайти у метеоритах або відновити його, використовуючи заряджений кварц у воді.");
        add("ae2.rei_jei_integration.flawless_budding_quartz_description",
                "Бездоганний родючий кварц ніколи не псується при вирощуванні кристалів. Його можна знайти лише в метеоритах.");
        add("ae2.rei_jei_integration.crystal_growth_accelerators_effect",
                "Заживлені прискорювачі росту кристалів прискорюють ріст зародків істинного кварцу поряд.");

        add("ae2.rei_jei_integration.encode_pattern", "Кодувальний шаблон");
        add("ae2.rei_jei_integration.move_items", "Перемістити речі");
        add("ae2.rei_jei_integration.has_encoded_ingredients", "Виділені елементи вже створені");
        add("ae2.rei_jei_integration.missing_items", "Відсутні предмети буде пропущено");
        add("ae2.rei_jei_integration.will_craft", "Може створити недоступні предмети");
        add("ae2.rei_jei_integration.ctrl_click_to_craft", "CTRL + натисніть, щоб створити недоступні предмети");
        add("ae2.rei_jei_integration.requires_processing_mode", "Потребує режиму обробки");
        add("ae2.rei_jei_integration.recipe_too_large", "Рецепт більший за 3х3");
        add("ae2.rei_jei_integration.incompatible_recipe", "Несумісний рецепт");
        add("ae2.rei_jei_integration.missing_id", "Не вдалося визначити рецепт");
        add("ae2.rei_jei_integration.no_items", "Сумісних предметів не знайдено");
        add("ae2.rei_jei_integration.no_output", "Рецепт не виводиться");

        // Advancements
        add("achievement.ae2.Root", "Applied Energistics");
        add("achievement.ae2.Root.desc", "Коли скрині недостатньо. Отримайте мідь, щоб розпочати пригоду AE2.");
        add("achievement.ae2.Compass", "Метеоритний мисливець");
        add("achievement.ae2.Compass.desc", "Створіть метеоритний компас");
        add("achievement.ae2.Presses", "Невідома технологія");
        add("achievement.ae2.Presses.desc", "Знайти всі процесорні печаті");
        add("achievement.ae2.Charger", "Час заряджатись!");
        add("achievement.ae2.Charger.desc", "Створіть зарядний пристрій");
        add("achievement.ae2.ChargedQuartz", "Шок! Сенсація!");
        add("achievement.ae2.ChargedQuartz.desc", "Зарядіть кварц у заряднику");
        add("achievement.ae2.Fluix", "Неприродні");
        add("achievement.ae2.Fluix.desc", "Створіть кристали флюїксу");
        add("achievement.ae2.CrystalGrowthAccelerator", "Прискорювач це заниження");
        add("achievement.ae2.CrystalGrowthAccelerator.desc", "Створіть прискорювач росту кристалів");

        add("achievement.ae2.GlassCable", "З'єднання для передачі енергії флюїкса");
        add("achievement.ae2.GlassCable.desc", "Зробіть скляний ME-Кабель");
        add("achievement.ae2.Facade", "Мережева естетика");
        add("achievement.ae2.Facade.desc", "Створіть кабельний фасад");
        add("achievement.ae2.Controller", "Мережевий перемикач");
        add("achievement.ae2.Controller.desc", "Створіть контролер");
        add("achievement.ae2.Networking1", "Новенький у мережі");
        add("achievement.ae2.Networking1.desc", "Досягніть 8 каналів використовуючи пристрої в мережі.");
        add("achievement.ae2.Networking2", "Мережевий інженер");
        add("achievement.ae2.Networking2.desc", "Досягніть 128 каналів, використовуючи пристрої в мережі.");
        add("achievement.ae2.Networking3", "Адміністратор мережі");
        add("achievement.ae2.Networking3.desc", "Досягніть 2048 каналів, використовуючи пристрої в мережі.");
        add("achievement.ae2.NetworkTool", "Діагностика мережі");
        add("achievement.ae2.NetworkTool.desc", "Створіть мережевий інструмент");
        add("achievement.ae2.P2P", "Мережа точка-точка");
        add("achievement.ae2.P2P.desc", "Створіть P2P-тунель");
        add("achievement.ae2.QNB", "Квантове тунелювання");
        add("achievement.ae2.QNB.desc", "Створіть ME-Камеру квантового зв'язку");
        add("achievement.ae2.Recursive", "Рекурсивна мережа");
        add("achievement.ae2.Recursive.desc", "Розмістіть шину зберігання на інтерфейсі.");

        add("achievement.ae2.StorageCell", "Краще ніж скрині");
        add("achievement.ae2.StorageCell.desc", "Створіть комірку зберігання");
        add("achievement.ae2.PortableCell", "Хом'як мандрівник");
        add("achievement.ae2.PortableCell.desc", "Створіть портативне сховище");
        add("achievement.ae2.StorageBus", "Необмежений потенціал");
        add("achievement.ae2.StorageBus.desc", "Створіть шину зберігання");
        add("achievement.ae2.IOPort", "Перемішування комірок сховища");
        add("achievement.ae2.IOPort.desc", "Створіть порт вводу/виводу");
        add("achievement.ae2.SpatialIO", "Просторова координація");
        add("achievement.ae2.SpatialIO.desc", "Створіть порт просторового IO");
        add("achievement.ae2.SpatialIOExplorer", "Сміливо йти");
        add("achievement.ae2.SpatialIOExplorer.desc", "Збережіть себе в комірці зберігання простору");

        add("achievement.ae2.CraftingTerminal", "(Набагато) Більший верстак");
        add("achievement.ae2.CraftingTerminal.desc", "Створіть термінал створення");
        add("achievement.ae2.PatternTerminal", "Маестро-Конструктор");
        add("achievement.ae2.PatternTerminal.desc", "Створіть термінал кодування шаблонів");
        add("achievement.ae2.CraftingCPU", "Майстрування наступного покоління!");
        add("achievement.ae2.CraftingCPU.desc", "Створіть блок створення");

        // Key bindings
        add("key.ae2.category", "Applied Energistics");
        add("key.ae2.guide", "Відкрити керівництво для предметів");
        add("key.ae2.wireless_terminal", "Відкрити бездротовий термінал");
        add("key.ae2.portable_item_cell", "Відкрити портативну комірку предметів");
        add("key.ae2.portable_fluid_cell", "Відкрити портативну комірку рідин");
        add("key.ae2.part_placement_opposite", "Розмістити частини на бічній панелі Opposite");
        add("key.ae2.mouse_wheel_item_modifier", "Модифікатор для елементів колеса");
        add("key.toggle_focus.desc", "Перемкнути фокус на поле пошуку");

        // Entities, dimension, deaths and statistics
        add("entity.ae2.tiny_tnt_primed", "Активований крихітний динаміт");
        add("entity.minecraft.villager.ae2.fluix_researcher", "Дослідник флюїксу");

        add("biome.ae2.spatial_storage", "Просторове зберігання");
        add("dimension.ae2.spatial_storage", "Просторове зберігання");

        add("death.attack.matter_cannon", "%1$s вистрілює %2$s");
        add("death.attack.matter_cannon.item", "%1$s був застрілений %2$s за допомогою %3$s");

        add("stat.ae2.items_inserted", "Складено предметів в ME-Сховище");
        add("stat.ae2.items_extracted", "Витягнуто предметів з ME-Сховища");
    }
}
