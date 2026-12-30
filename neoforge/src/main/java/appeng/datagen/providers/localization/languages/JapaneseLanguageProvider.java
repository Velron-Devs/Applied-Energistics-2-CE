package appeng.datagen.providers.localization.languages;

import net.minecraft.data.PackOutput;

import appeng.core.AppEng;
import appeng.datagen.providers.localization.AE2LanguageOrder;
import appeng.datagen.providers.localization.OrderedLanguageProvider;

public class JapaneseLanguageProvider extends OrderedLanguageProvider {
    public JapaneseLanguageProvider(PackOutput output) {
        super(output, AppEng.MOD_ID, "ja_jp", AE2LanguageOrder.ORDER);
    }

    @Override
    protected void addTranslations() {
        // Creative tabs
        add("gui.ae2.CreativeTab", "Applied Energistics 2");
        add("gui.ae2.CreativeTabFacades", "Applied Energistics 2 - 外装");

        // Materials
        add("item.ae2.certus_quartz_crystal", "ケルタスクォーツの水晶");
        add("item.ae2.charged_certus_quartz_crystal", "チャージ済みケルタスクォーツの水晶");
        add("item.ae2.certus_quartz_dust", "ケルタスクォーツダスト");

        add("item.ae2.fluix_crystal", "フルーシュの水晶");
        add("item.ae2.fluix_dust", "フルーシュダスト");
        add("item.ae2.fluix_pearl", "フルーシュパール");

        add("item.ae2.silicon", "シリコン");
        add("item.ae2.sky_dust", "スカイストーンダスト");
        add("item.ae2.ender_dust", "エンダーダスト");

        add("item.ae2.matter_ball", "マターボール");
        add("item.ae2.singularity", "シンギュラリティ");
        add("item.ae2.quantum_entangled_singularity", "量子もつれシンギュラリティ");

        add("item.ae2.formation_core", "形成コア");
        add("item.ae2.annihilation_core", "消滅コア");
        add("item.ae2.wireless_receiver", "無線受信機");
        add("item.ae2.wireless_booster", "無線ブースター");

        // Inscriber presses, printed circuits and processors
        add("item.ae2.silicon_press", "シリコン基盤の金型");
        add("item.ae2.logic_processor_press", "論理回路の金型");
        add("item.ae2.calculation_processor_press", "演算回路の金型");
        add("item.ae2.engineering_processor_press", "情報処理回路の金型");
        add("item.ae2.name_press", "名称の金型");

        add("item.ae2.printed_silicon", "シリコン基板");
        add("item.ae2.printed_logic_processor", "論理回路");
        add("item.ae2.printed_calculation_processor", "演算回路");
        add("item.ae2.printed_engineering_processor", "情報処理回路");

        add("item.ae2.logic_processor", "論理プロセッサ");
        add("item.ae2.calculation_processor", "演算プロセッサ");
        add("item.ae2.engineering_processor", "情報処理プロセッサ");

        // Cables
        add("item.ae2.quartz_fiber", "クォーツファイバー");
        add("item.ae2.cable_anchor", "ケーブルアンカー");
        add("item.ae2.facade", "外装ケーブル");
        add("block.ae2.cable_bus", "AE2ケーブルまたはバス");

        add("item.ae2.fluix_glass_cable", "フルーシュのMEガラスケーブル");
        add("item.ae2.black_glass_cable", "黒色のMEガラスケーブル");
        add("item.ae2.blue_glass_cable", "青色のMEガラスケーブル");
        add("item.ae2.brown_glass_cable", "茶色のMEガラスケーブル");
        add("item.ae2.cyan_glass_cable", "青緑色のMEガラスケーブル");
        add("item.ae2.gray_glass_cable", "灰色のMEガラスケーブル");
        add("item.ae2.green_glass_cable", "緑色のMEガラスケーブル");
        add("item.ae2.light_blue_glass_cable", "空色のMEガラスケーブル");
        add("item.ae2.light_gray_glass_cable", "薄灰色のMEガラスケーブル");
        add("item.ae2.lime_glass_cable", "黄緑色のMEガラスケーブル");
        add("item.ae2.magenta_glass_cable", "赤紫色のMEガラスケーブル");
        add("item.ae2.orange_glass_cable", "橙色のMEガラスケーブル");
        add("item.ae2.pink_glass_cable", "桃色のMEガラスケーブル");
        add("item.ae2.purple_glass_cable", "紫色のMEガラスケーブル");
        add("item.ae2.red_glass_cable", "赤色のMEガラスケーブル");
        add("item.ae2.white_glass_cable", "白色のMEガラスケーブル");
        add("item.ae2.yellow_glass_cable", "黄色のMEガラスケーブル");

        add("item.ae2.fluix_covered_cable", "フルーシュのMEカバーケーブル");
        add("item.ae2.black_covered_cable", "黒色のMEカバーケーブル");
        add("item.ae2.blue_covered_cable", "青色のMEカバーケーブル");
        add("item.ae2.brown_covered_cable", "茶色のMEカバーケーブル");
        add("item.ae2.cyan_covered_cable", "青緑色のMEカバーケーブル");
        add("item.ae2.gray_covered_cable", "灰色のMEカバーケーブル");
        add("item.ae2.green_covered_cable", "緑色のMEカバーケーブル");
        add("item.ae2.light_blue_covered_cable", "空色のMEカバーケーブル");
        add("item.ae2.light_gray_covered_cable", "薄灰色のMEカバーケーブル");
        add("item.ae2.lime_covered_cable", "黄緑色のMEカバーケーブル");
        add("item.ae2.magenta_covered_cable", "赤紫色のMEカバーケーブル");
        add("item.ae2.orange_covered_cable", "橙色のMEカバーケーブル");
        add("item.ae2.pink_covered_cable", "桃色のMEカバーケーブル");
        add("item.ae2.purple_covered_cable", "紫色のMEカバーケーブル");
        add("item.ae2.red_covered_cable", "赤色のMEカバーケーブル");
        add("item.ae2.white_covered_cable", "白色のMEカバーケーブル");
        add("item.ae2.yellow_covered_cable", "黄色のMEカバーケーブル");

        add("item.ae2.fluix_smart_cable", "フルーシュのMEスマートケーブル");
        add("item.ae2.black_smart_cable", "黒色のMEスマートケーブル");
        add("item.ae2.blue_smart_cable", "青色のMEスマートケーブル");
        add("item.ae2.brown_smart_cable", "茶色のMEスマートケーブル");
        add("item.ae2.cyan_smart_cable", "青緑色のMEスマートケーブル");
        add("item.ae2.gray_smart_cable", "灰色のMEスマートケーブル");
        add("item.ae2.green_smart_cable", "緑色のMEスマートケーブル");
        add("item.ae2.light_blue_smart_cable", "空色のMEスマートケーブル");
        add("item.ae2.light_gray_smart_cable", "薄灰色のMEスマートケーブル");
        add("item.ae2.lime_smart_cable", "黄緑色のMEスマートケーブル");
        add("item.ae2.magenta_smart_cable", "赤紫色のMEスマートケーブル");
        add("item.ae2.orange_smart_cable", "橙色のMEスマートケーブル");
        add("item.ae2.pink_smart_cable", "桃色のMEスマートケーブル");
        add("item.ae2.purple_smart_cable", "紫色のMEスマートケーブル");
        add("item.ae2.red_smart_cable", "赤色のMEスマートケーブル");
        add("item.ae2.white_smart_cable", "白色のMEスマートケーブル");
        add("item.ae2.yellow_smart_cable", "黄色のMEスマートケーブル");

        add("item.ae2.fluix_covered_dense_cable", "フルーシュのME高密度カバーケーブル");
        add("item.ae2.black_covered_dense_cable", "黒色のME高密度カバーケーブル");
        add("item.ae2.blue_covered_dense_cable", "青色のME高密度カバーケーブル");
        add("item.ae2.brown_covered_dense_cable", "茶色のME高密度カバーケーブル");
        add("item.ae2.cyan_covered_dense_cable", "青緑色のME高密度カバーケーブル");
        add("item.ae2.gray_covered_dense_cable", "灰色のME高密度カバーケーブル");
        add("item.ae2.green_covered_dense_cable", "緑色のME高密度カバーケーブル");
        add("item.ae2.light_blue_covered_dense_cable", "空色のME高密度カバーケーブル");
        add("item.ae2.light_gray_covered_dense_cable", "薄灰色のME高密度カバーケーブル");
        add("item.ae2.lime_covered_dense_cable", "黄緑色のME高密度カバーケーブル");
        add("item.ae2.magenta_covered_dense_cable", "赤紫色のME高密度カバーケーブル");
        add("item.ae2.orange_covered_dense_cable", "橙色のME高密度カバーケーブル");
        add("item.ae2.pink_covered_dense_cable", "桃色のME高密度カバーケーブル");
        add("item.ae2.purple_covered_dense_cable", "紫色のME高密度カバーケーブル");
        add("item.ae2.red_covered_dense_cable", "赤色のME高密度カバーケーブル");
        add("item.ae2.white_covered_dense_cable", "白色のME高密度カバーケーブル");
        add("item.ae2.yellow_covered_dense_cable", "黄色のME高密度カバーケーブル");

        add("item.ae2.fluix_smart_dense_cable", "フルーシュのME高密度スマートケーブル");
        add("item.ae2.black_smart_dense_cable", "黒色のME高密度スマートケーブル");
        add("item.ae2.blue_smart_dense_cable", "青色のME高密度スマートケーブル");
        add("item.ae2.brown_smart_dense_cable", "茶色のME高密度スマートケーブル");
        add("item.ae2.cyan_smart_dense_cable", "青緑色のME高密度スマートケーブル");
        add("item.ae2.gray_smart_dense_cable", "灰色のME高密度スマートケーブル");
        add("item.ae2.green_smart_dense_cable", "緑色のME高密度スマートケーブル");
        add("item.ae2.light_blue_smart_dense_cable", "空色のME高密度スマートケーブル");
        add("item.ae2.light_gray_smart_dense_cable", "薄灰色のME高密度スマートケーブル");
        add("item.ae2.lime_smart_dense_cable", "黄緑色のME高密度スマートケーブル");
        add("item.ae2.magenta_smart_dense_cable", "赤紫色のME高密度スマートケーブル");
        add("item.ae2.orange_smart_dense_cable", "橙色のME高密度スマートケーブル");
        add("item.ae2.pink_smart_dense_cable", "桃色のME高密度スマートケーブル");
        add("item.ae2.purple_smart_dense_cable", "紫色のME高密度スマートケーブル");
        add("item.ae2.red_smart_dense_cable", "赤色のME高密度スマートケーブル");
        add("item.ae2.white_smart_dense_cable", "白色のME高密度スマートケーブル");
        add("item.ae2.yellow_smart_dense_cable", "黄色のME高密度スマートケーブル");

        // Cable parts
        add("item.ae2.cable_energy_acceptor", "エネルギーアクセプター");
        add("item.ae2.cable_interface", "MEインターフェース");
        add("item.ae2.cable_pattern_provider", "MEパターンプロバイダー");

        add("item.ae2.import_bus", "MEインポートバス");
        add("item.ae2.export_bus", "MEエクスポートバス");
        add("item.ae2.storage_bus", "MEストレージバス");
        add("item.ae2.toggle_bus", "MEトグルバス");
        add("item.ae2.inverted_toggle_bus", "ME反転トグルバス");

        add("item.ae2.formation_plane", "ME形成プレーン");
        add("item.ae2.annihilation_plane", "ME消滅プレーン");

        add("item.ae2.level_emitter", "MEレベルエミッター");
        add("item.ae2.energy_level_emitter", "MEエネルギーレベルエミッター");

        add("item.ae2.monitor", "明るい照明パネル");
        add("item.ae2.semi_dark_monitor", "照明パネル");
        add("item.ae2.dark_monitor", "暗い照明パネル");
        add("item.ae2.storage_monitor", "MEストレージモニター");
        add("item.ae2.conversion_monitor", "ME変換モニター");

        add("item.ae2.terminal", "MEターミナル");
        add("item.ae2.crafting_terminal", "MEクラフトターミナル");
        add("item.ae2.pattern_encoding_terminal", "MEパターンエンコーディングターミナル");
        add("item.ae2.pattern_access_terminal", "MEパターンアクセスターミナル");

        add("item.ae2.me_p2p_tunnel", "ME P2Pトンネル");
        add("item.ae2.item_p2p_tunnel", "アイテムP2Pトンネル");
        add("item.ae2.fluid_p2p_tunnel", "流体P2Pトンネル");
        add("item.ae2.fe_p2p_tunnel", "エネルギーP2Pトンネル");
        add("item.ae2.redstone_p2p_tunnel", "レッドストーンP2Pトンネル");
        add("item.ae2.light_p2p_tunnel", "ライトP2Pトンネル");

        // Network blocks
        add("block.ae2.controller", "MEコントローラー");
        add("block.ae2.drive", "MEドライブ");
        add("block.ae2.chest", "MEチェスト");
        add("block.ae2.interface", "MEインターフェース");
        add("block.ae2.pattern_provider", "MEパターンプロバイダー");
        add("block.ae2.io_port", "ME入出力ポート");
        add("block.ae2.wireless_access_point", "ME無線アクセスポイント");
        add("block.ae2.wireless_transceiver", "ME無線トランシーバー");

        add("block.ae2.quantum_ring", "ME量子リング");
        add("block.ae2.quantum_link", "ME量子リンク室");

        add("block.ae2.spatial_pylon", "空間標識");
        add("block.ae2.spatial_io_port", "空間入出力ポート");
        add("block.ae2.spatial_anchor", "空間アンカー");

        add("block.ae2.energy_acceptor", "エネルギーアクセプター");
        add("block.ae2.energy_cell", "エネルギーセル");
        add("block.ae2.dense_energy_cell", "濃縮エネルギーセル");
        add("block.ae2.creative_energy_cell", "クリエイティブエネルギーセル");
        add("block.ae2.vibration_chamber", "火力発電機");
        add("block.ae2.crystal_resonance_generator", "水晶共振発電機");

        // Crafting CPU blocks
        add("block.ae2.crafting_unit", "クラフトユニット");
        add("block.ae2.crafting_accelerator", "並列クラフトユニット");
        add("block.ae2.crafting_monitor", "クラフトモニター");
        add("block.ae2.matrix_frame", "マトリックスフレーム");

        add("block.ae2.1k_crafting_storage", "1k クラフトストレージ");
        add("block.ae2.4k_crafting_storage", "4k クラフトストレージ");
        add("block.ae2.16k_crafting_storage", "16k クラフトストレージ");
        add("block.ae2.64k_crafting_storage", "64k クラフトストレージ");
        add("block.ae2.256k_crafting_storage", "256k クラフトストレージ");

        // Machines
        add("block.ae2.inscriber", "刻印機");
        add("block.ae2.charger", "チャージャー");
        add("block.ae2.crank", "木のクランク");
        add("block.ae2.molecular_assembler", "分子組立機");
        add("block.ae2.growth_accelerator", "成長加速器");
        add("block.ae2.condenser", "マターコンデンサー");
        add("block.ae2.cell_workbench", "セル作業台");

        // Storage components and cells
        add("item.ae2.cell_component_1k", "1k MEストレージコンポーネント");
        add("item.ae2.cell_component_4k", "4k MEストレージコンポーネント");
        add("item.ae2.cell_component_16k", "16k MEストレージコンポーネント");
        add("item.ae2.cell_component_64k", "64k MEストレージコンポーネント");
        add("item.ae2.cell_component_256k", "256k MEストレージコンポーネント");

        add("item.ae2.item_cell_housing", "MEアイテムセル筐体");
        add("item.ae2.item_storage_cell_1k", "1k MEアイテムストレージセル");
        add("item.ae2.item_storage_cell_4k", "4k MEアイテムストレージセル");
        add("item.ae2.item_storage_cell_16k", "16k MEアイテムストレージセル");
        add("item.ae2.item_storage_cell_64k", "64k MEアイテムストレージセル");
        add("item.ae2.item_storage_cell_256k", "256k MEアイテムストレージセル");

        add("item.ae2.fluid_cell_housing", "ME流体セル筐体");
        add("item.ae2.fluid_storage_cell_1k", "1k ME流体ストレージセル");
        add("item.ae2.fluid_storage_cell_4k", "4k ME流体ストレージセル");
        add("item.ae2.fluid_storage_cell_16k", "16k ME流体ストレージセル");
        add("item.ae2.fluid_storage_cell_64k", "64k ME流体ストレージセル");
        add("item.ae2.fluid_storage_cell_256k", "256k ME流体ストレージセル");

        add("item.ae2.portable_item_cell_1k", "ポータブルセル");
        add("item.ae2.portable_item_cell_4k", "4k ポータブルアイテムセル");
        add("item.ae2.portable_item_cell_16k", "16k ポータブルアイテムセル");
        add("item.ae2.portable_item_cell_64k", "64k ポータブルアイテムセル");
        add("item.ae2.portable_item_cell_256k", "256k ポータブルアイテムセル");

        add("item.ae2.portable_fluid_cell_1k", "1k ポータブル流体セル");
        add("item.ae2.portable_fluid_cell_4k", "4k ポータブル流体セル");
        add("item.ae2.portable_fluid_cell_16k", "16k ポータブル流体セル");
        add("item.ae2.portable_fluid_cell_64k", "64k ポータブル流体セル");
        add("item.ae2.portable_fluid_cell_256k", "256k ポータブル流体セル");

        add("item.ae2.spatial_cell_component_2", "2³ 空間コンポーネント");
        add("item.ae2.spatial_cell_component_16", "16³ 空間コンポーネント");
        add("item.ae2.spatial_cell_component_128", "128³ 空間コンポーネント");
        add("item.ae2.spatial_storage_cell_2", "2³ 空間ストレージセル");
        add("item.ae2.spatial_storage_cell_16", "16³ 空間ストレージセル");
        add("item.ae2.spatial_storage_cell_128", "128³ 空間ストレージセル");

        add("item.ae2.creative_storage_cell", "クリエイティブMEストレージセル");
        add("item.ae2.view_cell", "表示セル");

        // Upgrade cards
        add("item.ae2.basic_card", "基本カード");
        add("item.ae2.advanced_card", "上級カード");

        add("item.ae2.redstone_card", "レッドストーンカード");
        add("item.ae2.capacity_card", "容量カード");
        add("item.ae2.void_card", "オーバーフロー破棄カード");
        add("item.ae2.fuzzy_card", "ファジーカード");
        add("item.ae2.speed_card", "加速カード");
        add("item.ae2.inverter_card", "反転カード");
        add("item.ae2.crafting_card", "クラフトカード");
        add("item.ae2.equal_distribution_card", "等分配カード");
        add("item.ae2.energy_card", "エネルギーカード");

        // Patterns
        add("item.ae2.blank_pattern", "空のパターン");
        add("item.ae2.crafting_pattern", "クラフトパターン");
        add("item.ae2.processing_pattern", "処理パターン");
        add("item.ae2.smithing_table_pattern", "鍛冶台パターン");
        add("item.ae2.stonecutting_pattern", "石切台パターン");

        // Tools
        add("item.ae2.guide", "ガイド");
        add("item.ae2.meteorite_compass", "隕石コンパス");
        add("item.ae2.memory_card", "メモリーカード");
        add("item.ae2.network_tool", "ネットワークツール");

        add("item.ae2.wireless_terminal", "無線ターミナル");
        add("item.ae2.wireless_crafting_terminal", "無線クラフトターミナル");

        add("item.ae2.charged_staff", "チャージ済みのスタッフ");
        add("item.ae2.entropy_manipulator", "エントロピーマニュピレーター");
        add("item.ae2.color_applicator", "染料塗布器");
        add("item.ae2.matter_cannon", "マターキャノン");

        add("item.ae2.certus_quartz_wrench", "ケルタスクォーツのレンチ");
        add("item.ae2.certus_quartz_cutting_knife", "ケルタスクォーツのナイフ");
        add("item.ae2.certus_quartz_sword", "ケルタスクォーツの剣");
        add("item.ae2.certus_quartz_shovel", "ケルタスクォーツのシャベル");
        add("item.ae2.certus_quartz_pickaxe", "ケルタスクォーツのピッケル");
        add("item.ae2.certus_quartz_axe", "ケルタスクォーツの斧");
        add("item.ae2.certus_quartz_hoe", "ケルタスクォーツのクワ");

        add("item.ae2.nether_quartz_wrench", "ネザークォーツのレンチ");
        add("item.ae2.nether_quartz_cutting_knife", "ネザークォーツのナイフ");
        add("item.ae2.nether_quartz_sword", "ネザークォーツの剣");
        add("item.ae2.nether_quartz_shovel", "ネザークォーツのシャベル");
        add("item.ae2.nether_quartz_pickaxe", "ネザークォーツのピッケル");
        add("item.ae2.nether_quartz_axe", "ネザークォーツの斧");
        add("item.ae2.nether_quartz_hoe", "ネザークォーツのクワ");

        add("item.ae2.fluix_upgrade_smithing_template", "フルーシュ強化");
        add("item.ae2.fluix_sword", "フルーシュの剣");
        add("item.ae2.fluix_shovel", "フルーシュのシャベル");
        add("item.ae2.fluix_pickaxe", "フルーシュのツルハシ");
        add("item.ae2.fluix_axe", "フルーシュの斧");
        add("item.ae2.fluix_hoe", "フルーシュのクワ");

        // Paint balls
        add("item.ae2.black_paint_ball", "黒色のペイントボール");
        add("item.ae2.blue_paint_ball", "青色のペイントボール");
        add("item.ae2.brown_paint_ball", "茶色のペイントボール");
        add("item.ae2.cyan_paint_ball", "青緑色のペイントボール");
        add("item.ae2.gray_paint_ball", "灰色のペイントボール");
        add("item.ae2.green_paint_ball", "緑色のペイントボール");
        add("item.ae2.light_blue_paint_ball", "空色のペイントボール");
        add("item.ae2.light_gray_paint_ball", "薄灰色のペイントボール");
        add("item.ae2.lime_paint_ball", "黄緑色のペイントボール");
        add("item.ae2.magenta_paint_ball", "赤紫色のペイントボール");
        add("item.ae2.orange_paint_ball", "橙色のペイントボール");
        add("item.ae2.pink_paint_ball", "桃色のペイントボール");
        add("item.ae2.purple_paint_ball", "紫色のペイントボール");
        add("item.ae2.red_paint_ball", "赤色のペイントボール");
        add("item.ae2.white_paint_ball", "白色のペイントボール");
        add("item.ae2.yellow_paint_ball", "黄色のペイントボール");

        add("item.ae2.black_lumen_paint_ball", "黒色の輝くペイントボール");
        add("item.ae2.blue_lumen_paint_ball", "青色の輝くペイントボール");
        add("item.ae2.brown_lumen_paint_ball", "茶色の輝くペイントボール");
        add("item.ae2.cyan_lumen_paint_ball", "青緑色の輝くペイントボール");
        add("item.ae2.gray_lumen_paint_ball", "灰色の輝くペイントボール");
        add("item.ae2.green_lumen_paint_ball", "緑色の輝くペイントボール");
        add("item.ae2.light_blue_lumen_paint_ball", "空色の輝くペイントボール");
        add("item.ae2.light_gray_lumen_paint_ball", "薄灰色の輝くペイントボール");
        add("item.ae2.lime_lumen_paint_ball", "黄緑色の輝くペイントボール");
        add("item.ae2.magenta_lumen_paint_ball", "赤紫色の輝くペイントボール");
        add("item.ae2.orange_lumen_paint_ball", "橙色の輝くペイントボール");
        add("item.ae2.pink_lumen_paint_ball", "桃色の輝くペイントボール");
        add("item.ae2.purple_lumen_paint_ball", "紫色の輝くペイントボール");
        add("item.ae2.red_lumen_paint_ball", "赤色の輝くペイントボール");
        add("item.ae2.white_lumen_paint_ball", "白色の輝くペイントボール");
        add("item.ae2.yellow_lumen_paint_ball", "黄色の輝くペイントボール");

        // World blocks
        add("block.ae2.flawless_budding_quartz", "完璧な芽生えたケルタスクォーツ");
        add("block.ae2.flawed_budding_quartz", "傷ついた芽生えたケルタスクォーツ");
        add("block.ae2.chipped_budding_quartz", "欠けた芽生えたケルタスクォーツ");
        add("block.ae2.damaged_budding_quartz", "壊れかけの芽生えたケルタスクォーツ");

        add("block.ae2.small_quartz_bud", "小さなケルタスクォーツの芽");
        add("block.ae2.medium_quartz_bud", "中くらいのケルタスクォーツの芽");
        add("block.ae2.large_quartz_bud", "大きなケルタスクォーツの芽");
        add("block.ae2.quartz_cluster", "ケルタスクォーツの塊");

        add("block.ae2.mysterious_cube", "神秘的なキューブ");
        add("block.ae2.not_so_mysterious_cube", "そんなに不思議じゃないキューブ");
        add("block.ae2.sky_stone_chest", "スカイストーンチェスト");
        add("block.ae2.smooth_sky_stone_chest", "スカイストーンブロックチェスト");
        add("block.ae2.sky_stone_tank", "スカイストーンのタンク");

        add("block.ae2.quartz_fixture", "チャージ済みケルタスクォーツ電灯");
        add("block.ae2.light_detector", "光検知器");
        add("block.ae2.tiny_tnt", "極小TNT");
        add("block.ae2.paint", "ペイント");

        // Building blocks
        add("block.ae2.quartz_glass", "クォーツガラス");
        add("block.ae2.quartz_vibrant_glass", "彩光クォーツガラス");

        add("block.ae2.fluix_block", "フルーシュブロック");
        add("block.ae2.fluix_slab", "フルーシュのハーフブロック");
        add("block.ae2.fluix_stairs", "フルーシュの階段");
        add("block.ae2.fluix_wall", "フルーシュの塀");

        add("block.ae2.quartz_block", "ケルタスクォーツブロック");
        add("block.ae2.quartz_slab", "ケルタスクォーツのハーフブロック");
        add("block.ae2.quartz_stairs", "ケルタスクォーツの階段");
        add("block.ae2.quartz_wall", "ケルタスクォーツの塀");

        add("block.ae2.cut_quartz_block", "切り込み入りのケルタスクォーツブロック");
        add("block.ae2.cut_quartz_slab", "切り込み入りのケルタスクォーツのハーフブロック");
        add("block.ae2.cut_quartz_stairs", "切り込み入りのケルタスクォーツの階段");
        add("block.ae2.cut_quartz_wall", "切り込み入りのケルタスクォーツの塀");

        add("block.ae2.smooth_quartz_block", "滑らかなケルタスクォーツブロック");
        add("block.ae2.smooth_quartz_slab", "滑らかなケルタスクォーツのハーフブロック");
        add("block.ae2.smooth_quartz_stairs", "滑らかなケルタスクォーツの階段");
        add("block.ae2.smooth_quartz_wall", "滑らかなケルタスクォーツの塀");

        add("block.ae2.quartz_bricks", "ケルタスクォーツレンガ");
        add("block.ae2.quartz_brick_slab", "ケルタスクォーツレンガのハーフブロック");
        add("block.ae2.quartz_brick_stairs", "ケルタスクォーツレンガの階段");
        add("block.ae2.quartz_brick_wall", "ケルタスクォーツレンガの塀");

        add("block.ae2.chiseled_quartz_block", "模様入りのケルタスクォーツブロック");
        add("block.ae2.chiseled_quartz_slab", "模様入りのケルタスクォーツのハーフブロック");
        add("block.ae2.chiseled_quartz_stairs", "模様入りのケルタスクォーツの階段");
        add("block.ae2.chiseled_quartz_wall", "模様入りのケルタスクォーツの塀");

        add("block.ae2.quartz_pillar", "ケルタスクォーツの柱ブロック");
        add("block.ae2.quartz_pillar_slab", "ケルタスクォーツの柱のハーフブロック");
        add("block.ae2.quartz_pillar_stairs", "ケルタスクォーツの柱の階段");
        add("block.ae2.quartz_pillar_wall", "ケルタスクォーツの柱の塀");

        add("block.ae2.sky_stone_block", "スカイストーン");
        add("block.ae2.sky_stone_slab", "スカイストーンのハーフブロック");
        add("block.ae2.sky_stone_stairs", "スカイストーンの階段");
        add("block.ae2.sky_stone_wall", "スカイストーンの塀");

        add("block.ae2.smooth_sky_stone_block", "スカイストーンブロック");
        add("block.ae2.smooth_sky_stone_slab", "スカイストーンブロックのハーフブロック");
        add("block.ae2.smooth_sky_stone_stairs", "スカイストーンブロックの階段");
        add("block.ae2.smooth_sky_stone_wall", "スカイストーンブロックの塀");

        add("block.ae2.sky_stone_brick", "スカイストーンレンガ");
        add("block.ae2.sky_stone_brick_slab", "スカイストーンレンガのハーフブロック");
        add("block.ae2.sky_stone_brick_stairs", "スカイストーンレンガの階段");
        add("block.ae2.sky_stone_brick_wall", "スカイストーンレンガの塀");

        add("block.ae2.sky_stone_small_brick", "スカイストーン小レンガ");
        add("block.ae2.sky_stone_small_brick_slab", "スカイストーン小レンガのハーフブロック");
        add("block.ae2.sky_stone_small_brick_stairs", "スカイストーン小レンガの階段");
        add("block.ae2.sky_stone_small_brick_wall", "スカイストーン小レンガの塀");

        // Internal and development items
        add("item.ae2.missing_content", "コンテンツがありません");
        add("item.ae2.wrapped_generic_stack", "ラップされた汎用スタック");

        add("item.ae2.debug_card", "[開発用] デバッグカード");
        add("item.ae2.debug_replicator_card", "[開発用] レプリケーターカード");
        add("item.ae2.debug_eraser", "[開発用] イレーサー");
        add("item.ae2.debug_meteorite_placer", "[開発用] 隕石プレーサー");

        add("block.ae2.debug_cube_gen", "[開発用] キューブジェネレーター");
        add("block.ae2.debug_energy_gen", "開発用エネルギージェネレーター");
        add("block.ae2.debug_item_gen", "[開発用] アイテムジェネレーター");
        add("block.ae2.debug_phantom_node", "[開発用] ファントムノード");

        // GUI: screen titles
        add("gui.ae2.MEChest", "MEチェスト");
        add("gui.ae2.Drive", "MEドライブ");
        add("gui.ae2.Interface", "MEインターフェース");
        add("gui.ae2.Interfaces", "MEインターフェース");
        add("gui.ae2.CraftingInterface", "MEパターンプロバイダー");
        add("gui.ae2.IOPort", "ME入出力ポート");
        add("gui.ae2.Wireless", "無線アクセスポイント");
        add("gui.ae2.QuantumLinkChamber", "量子リンク室");

        add("gui.ae2.ImportBus", "MEインポートバス");
        add("gui.ae2.ExportBus", "MEエクスポートバス");
        add("gui.ae2.IOBuses", "MEインポート/エクスポートバス");
        add("gui.ae2.StorageBus", "ストレージバス");
        add("gui.ae2.FormationPlane", "形成プレーン");
        add("gui.ae2.LevelEmitter", "MEレベルエミッター");
        add("gui.ae2.EnergyLevelEmitter", "MEエネルギーレベルエミッター");

        add("gui.ae2.ImportBusFluids", "ME流体インポートバス");
        add("gui.ae2.ExportBusFluids", "ME流体エクスポートバス");
        add("gui.ae2.StorageBusFluids", "流体ストレージバス");

        add("gui.ae2.Inscriber", "刻印機");
        add("gui.ae2.MolecularAssembler", "分子組立機");
        add("gui.ae2.Condenser", "マターコンデンサー");
        add("gui.ae2.CondenserSelectOutput", "出力を選択");
        add("gui.ae2.CondenserRequiredPower", "必要な物質: %s");
        add("gui.ae2.CondenserMissingRecipe",
                "レシピ%sはもう存在しません。別の出力を選ぶまで何も受け付けません。");
        add("gui.ae2.VibrationChamber", "火力発電機");
        add("gui.ae2.CellWorkbench", "セル作業台");
        add("gui.ae2.SkyChest", "スカイストーンチェスト");
        add("gui.ae2.SpatialIOPort", "空間入出力ポート");
        add("gui.ae2.SpatialAnchor", "空間アンカー");

        add("gui.ae2.Terminal", "ターミナル");
        add("gui.ae2.CraftingTerminal", "クラフトターミナル");
        add("gui.ae2.PatternEncoding", "パターンエンコーディング");
        add("gui.ae2.PatternAccessTerminal", "パターンアクセスターミナル");
        add("gui.ae2.PatternAccessTerminalShort", "パターンAのターミナル");
        add("gui.ae2.WirelessTerminal", "無線ターミナル");
        add("gui.ae2.WirelessTerminals", "無線ターミナル");
        add("gui.ae2.PortableCell", "ポータブルセル");
        add("gui.ae2.PortableCells", "ポータブルセル");
        add("gui.ae2.StorageCells", "MEストレージセル");

        add("gui.ae2.NetworkTool", "ネットワークツール");
        add("gui.ae2.UpgradeToolbelt", "ツールベルトをアップグレード");
        add("gui.ae2.QuartzCuttingKnife", "クォーツナイフ");
        add("gui.ae2.QuartzTools", "クォーツの道具");
        add("gui.ae2.Priority", "優先度");
        add("gui.ae2.PriorityInsertionHint", "挿入: 優先度の高い順");
        add("gui.ae2.PriorityExtractionHint", "取り出し: 優先度の低い順");

        // GUI: buttons and words used in several screens
        add("gui.ae2.Next", "次");
        add("gui.ae2.Start", "スタート");
        add("gui.ae2.Cancel", "キャンセル");
        add("gui.ae2.Suspend", "中断");
        add("gui.ae2.Resume", "再開");
        add("gui.ae2.Set", "設定");
        add("gui.ae2.Clean", "消去");
        add("gui.ae2.Config", "コンフィグ");
        add("gui.ae2.Yes", "はい");
        add("gui.ae2.No", "いいえ");
        add("gui.tooltips.ae2.On", "オン");
        add("gui.tooltips.ae2.Off", "オフ");

        add("gui.ae2.And", "と");
        add("gui.ae2.Or", "または");
        add("gui.ae2.Of", "の");
        add("gui.ae2.With", "と");
        add("gui.ae2.Nothing", "無し");
        add("gui.ae2.Empty", "空");
        add("gui.ae2.Blank", "空");
        add("gui.ae2.Deprecated", "非推奨");
        add("gui.tooltips.ae2.NoSuchMessage", "そのようなメッセージはありません");

        add("gui.ae2.Items", "アイテム");
        add("gui.ae2.Fluids", "流体");
        add("gui.ae2.Types", "タイプ");
        add("gui.ae2.Stored", "保管済み");
        add("gui.ae2.StoredItems", "保管済みアイテム");
        add("gui.ae2.StoredFluids", "保管済み流体");
        add("gui.ae2.Stores", "保管");
        add("gui.tooltips.ae2.Amount", "数量: %d");

        add("gui.ae2.SelectAmount", "数量を選択");
        add("gui.ae2.InvalidNumber", "数値または数式を入力してください。例: 3*4");
        add("gui.ae2.NumberNonInteger", "整数でなければなりません");
        add("gui.ae2.NumberLessThanMinValue", "%s以上の数値を入力してください");
        add("gui.ae2.NumberGreaterThanMaxValue", "%s以下の数値を入力してください");

        add("gui.tooltips.ae2.LeftClick", "左クリック");
        add("gui.tooltips.ae2.RightClick", "右クリック");
        add("gui.tooltips.ae2.MiddleClick", "中クリック");
        add("gui.tooltips.ae2.MouseButton", "マウス %d");
        add("gui.tooltips.ae2.SetAction", "%s: %sを設定");
        add("gui.tooltips.ae2.StoreAction", "%s: %sを格納");
        add("gui.tooltips.ae2.ModifyAmountAction", "%s: 数量の変更");
        add("gui.ae2.PressShiftForFullList", "[Shift] を押して全リストを表示");

        add("gui.tooltips.ae2.OpenGuide", "ガイドを開く");
        add("gui.tooltips.ae2.OpenGuideDetail", "AE2ガイドからヘルプを入手");
        add("gui.tooltips.ae2.Clear", "消去");
        add("gui.tooltips.ae2.ClearSettings", "設定の削除");

        add("gui.tooltips.ae2.DurationFormatDays", "%s日");
        add("gui.tooltips.ae2.DurationFormatHours", "%s時間");
        add("gui.tooltips.ae2.DurationFormatMinutes", "%s分");
        add("gui.tooltips.ae2.DurationFormatSeconds", "%s秒");
        add("gui.ae2.ETAFormat", "HH:mm:ss");

        add("gui.tooltips.ae2.SideAny", "どの辺でも");
        add("gui.tooltips.ae2.SideTop", "上");
        add("gui.tooltips.ae2.SideBottom", "下");
        add("gui.tooltips.ae2.SideFront", "前");
        add("gui.tooltips.ae2.SideBack", "後");
        add("gui.tooltips.ae2.SideLeft", "左");
        add("gui.tooltips.ae2.SideRight", "右");
        add("gui.tooltips.ae2.CanInsertFrom", "%sから挿入可能");
        add("gui.tooltips.ae2.CanExtractFrom", "%sから抽出可能");

        add("gui.ae2.units.appliedenergistics", "AE");
        add("gui.ae2.units.fe", "FE");
        add("gui.tooltips.ae2.PowerUnits", "電力ユニット");

        add("gui.ae2.Fluix", "フルーシュ");
        add("gui.ae2.Lumen", "ルーメン");
        add("gui.ae2.Black", "黒色");
        add("gui.ae2.Blue", "青色");
        add("gui.ae2.Brown", "茶色");
        add("gui.ae2.Cyan", "空色");
        add("gui.ae2.Gray", "灰色");
        add("gui.ae2.Green", "緑色");
        add("gui.ae2.LightBlue", "空色");
        add("gui.ae2.LightGray", "薄灰色");
        add("gui.ae2.Lime", "黄緑色");
        add("gui.ae2.Magenta", "赤紫色");
        add("gui.ae2.Orange", "橙色");
        add("gui.ae2.Pink", "桃色");
        add("gui.ae2.Purple", "紫色");
        add("gui.ae2.Red", "赤色");
        add("gui.ae2.White", "白色");
        add("gui.ae2.Yellow", "黄色");

        // GUI: settings buttons
        add("gui.tooltips.ae2.RedstoneMode", "レッドストーンモード");
        add("gui.tooltips.ae2.AlwaysActive", "常に有効");
        add("gui.tooltips.ae2.ActiveWithoutSignal", "信号無しで有効");
        add("gui.tooltips.ae2.ActiveWithSignal", "信号有りで有効");
        add("gui.tooltips.ae2.ActiveOnPulse", "信号ごとに1回有効");

        add("gui.tooltips.ae2.LevelType", "レベルタイプ");
        add("gui.tooltips.ae2.LevelType_Item", "アイテム");
        add("gui.tooltips.ae2.LevelType_Energy", "エネルギー");
        add("gui.tooltips.ae2.EmitLevelsBelow", "レベルが制限以下の場合に放出します。");
        add("gui.tooltips.ae2.EmitLevelAbove", "レベルが制限以上の場合に放出します。");

        add("gui.tooltips.ae2.EmitterMode", "クラフトエミッターモード");
        add("gui.tooltips.ae2.CraftViaRedstone", "アイテムをクラフトしたときレッドストーン出力。");
        add("gui.tooltips.ae2.EmitWhenCrafting", "アイテムのクラフト中にレッドストーンを放出します。");

        add("gui.tooltips.ae2.Craft", "クラフト動作");
        add("gui.tooltips.ae2.CraftOnly", "エクスポート中は、ストックされたアイテムを使用せず、クラフトアイテムのみを使用してください。");
        add("gui.tooltips.ae2.CraftEither", "エクスポート中にストックされたアイテムまたはクラフトアイテムを使用します。");

        add("gui.tooltips.ae2.FuzzyMode", "ファジー比較");
        add("gui.tooltips.ae2.FZIgnoreAll", "いずれかに一致");
        add("gui.tooltips.ae2.FZPercent_25", "ダメージを25%に分割");
        add("gui.tooltips.ae2.FZPercent_50", "ダメージを50%に分割");
        add("gui.tooltips.ae2.FZPercent_75", "ダメージを75%に分割");
        add("gui.tooltips.ae2.FZPercent_99", "壊れたアイテムを分割");

        add("gui.tooltips.ae2.IOMode", "入力/出力モード");
        add("gui.tooltips.ae2.Read", "抽出のみ");
        add("gui.tooltips.ae2.Write", "挿入のみ");
        add("gui.tooltips.ae2.ReadWrite", "双方向");

        add("gui.tooltips.ae2.FilterOnExtract", "フィルタされた操作");
        add("gui.tooltips.ae2.FilterOnExtractEnabled", "挿入と抽出をフィルタリングします。");
        add("gui.tooltips.ae2.FilterOnExtractDisabled", "挿入時のみフィルタリングします。");

        add("gui.tooltips.ae2.ReportInaccessibleItems", "アクセスできないアイテムの報告");
        add("gui.tooltips.ae2.ReportInaccessibleItemsYes", "はい: 抽出できないアイテムが表示されます。");
        add("gui.tooltips.ae2.ReportInaccessibleItemsNo", "いいえ: 抽出可能なアイテムのみが表示されます。");
        add("gui.tooltips.ae2.ReportInaccessibleFluids", "アクセスできない流体の報告");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsYes", "はい: 抽出できない流体が表示されます。");
        add("gui.tooltips.ae2.ReportInaccessibleFluidsNo", "いいえ: 抽出可能な流体のみが表示されます。");

        add("gui.tooltips.ae2.PartitionStorage", "パーティションストレージ");
        add("gui.tooltips.ae2.PartitionStorageHint", "現在保存されているアイテムに基づいてパーティションを構成します。");
        add("gui.ae2.CopyMode", "コピーモード");
        add("gui.ae2.CopyModeDesc", "セルを削除するときに構成ペインの内容をクリアするかどうかをコントロールします。");

        add("gui.tooltips.ae2.BlockPlacement", "ブロックの設置");
        add("gui.tooltips.ae2.BlockPlacementYes", "ブロックとして設置されます。");
        add("gui.tooltips.ae2.BlockPlacementNo", "アイテムとしてドロップします。");

        add("gui.tooltips.ae2.SchedulingMode", "スケジュールモード");
        add("gui.tooltips.ae2.SchedulingModeDefault", "ネットワークが空になるまで最初のアイテムを出力し、次のアイテムを試します。");
        add("gui.tooltips.ae2.SchedulingModeRoundRobin", "エクスポートにラウンドロビンモードを使います。");
        add("gui.tooltips.ae2.SchedulingModeRandom", "エクスポートにランダムモードを使います。");

        add("gui.tooltips.ae2.InterfaceBlockingMode", "ブロックモード");
        add("gui.tooltips.ae2.Blocking", "インベントリにアイテムが含まれている場合、クラフトアイテムを送信しないでください。");
        add("gui.tooltips.ae2.NonBlocking", "ターゲットインベントリの内容を無視します。");
        add("gui.tooltips.ae2.InterfaceCraftingMode", "クラフトモード");
        add("gui.tooltips.ae2.InterfaceSetStockAmount", "ストック数を設定");

        add("gui.tooltips.ae2.LockCraftingMode", "クラフトをロック");
        add("gui.tooltips.ae2.LockCraftingModeNone", "一切なし");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneHigh", "レッドストーン信号あり");
        add("gui.tooltips.ae2.LockCraftingWhileRedstoneLow", "レッドストーン信号なし");
        add("gui.tooltips.ae2.LockCraftingUntilRedstonePulse", "レッドストーン信号が受信されるまで");
        add("gui.tooltips.ae2.LockCraftingUntilResultReturned", "一次クラフト結果が出るまで");
        add("gui.ae2.CraftingLockIsLocked", "クラフトはロックされています");
        add("gui.ae2.CraftingLockIsUnlocked", "クラフトがアンロックされました");

        add("gui.tooltips.ae2.TransferDirection", "転送方向");
        add("gui.tooltips.ae2.TransferToStorageCell", "ストレージセルへのデータ転送");
        add("gui.tooltips.ae2.TransferToNetwork", "ネットワークへのデータ転送");

        add("gui.tooltips.ae2.OperationMode", "演算モード");
        add("gui.tooltips.ae2.MoveWhenEmpty", "空の場合は出力に移行します。");
        add("gui.tooltips.ae2.MoveWhenWorkIsDone", "作業が完了したら出力に移行します。");
        add("gui.tooltips.ae2.MoveWhenFull", "いっぱいになったら出力に移行します。");

        add("gui.tooltips.ae2.CondenserOutput", "MEコンデンサー - 出力");
        add("gui.tooltips.ae2.Trash", "アイテムを消去");
        add("gui.tooltips.ae2.MatterBalls", "マターボールへの凝縮\\nアイテムごとに%s個");
        add("gui.tooltips.ae2.Singularity", "シンギュラリティへの凝縮\nアイテムごとに%s個");

        add("gui.tooltips.ae2.InscriberSideness", "自動化アクセスモード");
        add("gui.tooltips.ae2.InscriberSidenessSeparate", "自動化は特定の側面からスロットにアクセスできます。上部と下部のスロットは抽出できます。");
        add("gui.tooltips.ae2.InscriberSidenessCombined", "自動化はどの辺からでも任意のスロットにアクセスできます。入力スロットは抽出できません。");
        add("gui.tooltips.ae2.AutoExport", "自動エクスポート");
        add("gui.tooltips.ae2.AutoExportOn", "生産されたアイテムは、任意の抽出側を通じて自動的にエクスポートされます。");
        add("gui.tooltips.ae2.AutoExportOff", "生成されたアイテムは自動エクスポートされません。");
        add("gui.tooltips.ae2.InscriberBufferSize", "入力スロットスタックサイズ");
        add("gui.tooltips.ae2.InscriberBufferHigh", "64までスタック");
        add("gui.tooltips.ae2.InscriberBufferLow", "4までスタック");
        add("gui.tooltips.ae2.InscriberBufferVeryLow", "1までスタック");

        add("gui.tooltips.ae2.OverlayMode", "オーバーレイモード");
        add("gui.tooltips.ae2.OverlayModeYes", "ワールド内に読み込まれた領域を表示します。");
        add("gui.tooltips.ae2.OverlayModeNo", "読み込まれた領域は非表示になります。");

        add("gui.ae2.TransparentFacades", "透明な外装");
        add("gui.ae2.TransparentFacadesHint", "ネットワークツールが手持ちにあるときに、外装の可視性を制御します。");

        // GUI: terminals
        add("gui.tooltips.ae2.SortBy", "並び替え");
        add("gui.tooltips.ae2.ItemName", "アイテム名");
        add("gui.tooltips.ae2.NumberOfItems", "アイテムの数");
        add("gui.tooltips.ae2.Mod", "Mod");
        add("gui.tooltips.ae2.SortOrder", "ソート順");
        add("gui.tooltips.ae2.Ascending", "昇順");
        add("gui.tooltips.ae2.Descending", "降順");

        add("gui.tooltips.ae2.View", "表示");
        add("gui.tooltips.ae2.StoredItems", "保管済みアイテム");
        add("gui.tooltips.ae2.StoredCraftable", "保管済み / クラフト可能");
        add("gui.tooltips.ae2.Craftable", "クラフト可能");
        add("gui.tooltips.ae2.TypeFilter", "フィルタータイプ");
        add("gui.ae2.ConfigureVisibleTypes", "表示されるタイプを設定");
        add("gui.ae2.ConfigureImportedTypes", "インポートされたタイプの設定");
        add("gui.ae2.TerminalViewCellsTooltip", "表示セル");

        add("gui.tooltips.ae2.TerminalStyle", "ターミナルスタイル");
        add("gui.tooltips.ae2.TerminalStyle_Small", "ウインドウターミナル小");
        add("gui.tooltips.ae2.TerminalStyle_Medium", "中");
        add("gui.tooltips.ae2.TerminalStyle_Tall", "ウインドウターミナル大");
        add("gui.tooltips.ae2.TerminalStyle_Full", "最大");

        add("gui.ae2.TerminalSettingsTitle", "ターミナル設定");
        add("gui.tooltips.ae2.TerminalSettings", "ターミナル設定");
        add("gui.ae2.TerminalSettingsPinAutoCraftedItems", "自動クラフトアイテムを最初の列にピンで固定する");
        add("gui.ae2.TerminalSettingsNotifyForFinishedJobs", "完了したクラフトを通知する(無線ターミナルが必要)");
        add("gui.ae2.TerminalSettingsClearGridOnClose", "終了時にターミナルグリッドを自動的に消去する(該当する場合)");

        add("gui.ae2.SearchPlaceholder", "検索...");
        add("gui.ae2.SearchTooltip", "名前で検索");
        add("gui.ae2.SearchTooltipModId", "@を使ってMod名で検索する (@ae2)");
        add("gui.ae2.SearchTooltipItemId", "*を使ってID名で検索する (*cell)");
        add("gui.ae2.SearchTooltipTag", "#を使ってタグで検索する (#ingot)");
        add("gui.ae2.SearchTooltipToolTips", "$を使ってツールチップを検索する ($looting)");

        add("gui.ae2.SearchSettingsTitle", "検索設定");
        add("gui.tooltips.ae2.SearchSettingsTooltip", "検索設定を表示");
        add("gui.ae2.SearchSettingsUseInternalSearch", "AEを使用");
        add("gui.ae2.SearchSettingsUseExternalSearch", "%sを使用");
        add("gui.ae2.SearchSettingsAutoFocus", "開いた時に自動フォーカス");
        add("gui.ae2.SearchSettingsRememberSearch", "最後の検索を記憶");
        add("gui.ae2.SearchSettingsClearExternal", "開いた時に%sの検索をクリア");
        add("gui.ae2.SearchSettingsSyncWithExternal", "%sの検索と同期");
        add("gui.ae2.SearchSettingsReplaceWithExternal", "%sの検索に置換");

        add("gui.tooltips.ae2.FilterMode", "検索フィルターモード");
        add("gui.tooltips.ae2.FilterModeClear", "開いたときに消去します。");
        add("gui.tooltips.ae2.FilterModeKeep", "以前の検索フィルターを復元します。");
        add("gui.tooltips.ae2.InventoryTweaks", "インベントリの調整");
        add("gui.tooltips.ae2.TrashController", "Shift / スペースによる削除です。");

        add("gui.tooltips.ae2.StoredAmount", "蓄電量: %s");
        add("gui.tooltips.ae2.RequestableAmount", "要求可能: %s");
        add("gui.tooltips.ae2.Serial", "シリアル: %d");
        add("gui.ae2.ShowingOf", "%2$d件中%1$d件を表示中");

        add("gui.tooltips.ae2.Stash", "保管済みアイテム");
        add("gui.tooltips.ae2.StashDesc", "クラフトグリッド上のアイテムをネットワークストレージに戻します。");
        add("gui.tooltips.ae2.StashToPlayer", "アイテムを取得");
        add("gui.tooltips.ae2.StashToPlayerDesc", "クラフトグリッドのアイテムをプレイヤーのインベントリに戻す。");

        add("gui.tooltips.ae2.InterfaceTerminalDisplayMode", "表示モード");
        add("gui.tooltips.ae2.ShowAllProviders", "すべてのパターンプロバイダーを表示");
        add("gui.tooltips.ae2.ShowVisibleProviders", "見えるパターンプロバイダーを表示");
        add("gui.tooltips.ae2.ShowNonFullProviders", "空のスロットを持つ見えるパターンプロバイダーを表示");
        add("gui.ae2.PatternAccessTerminalHint", "パターンアクセスターミナルでの表示/非表示");
        add("gui.ae2.AttachedTo", "アタッチ: %s");
        add("gui.ae2.Unattached", "添付なし");
        add("gui.ae2.AdjacentToDifferentMachines", "異なるマシンに隣接しています");

        add("gui.ae2.StorageWarningTypesTitle", "ストレージの警告");
        add("gui.ae2.StorageWarningChoose", "警告を選ぶ");
        add("gui.ae2.StorageWarningEnabled", "ストレージの空きが少ないときに警告する");
        add("gui.ae2.StorageWarningTitle", "ストレージの空きが少なくなっています");
        add("gui.ae2.StorageWarningBytes", "- %s: 容量の空き %s%%");
        add("gui.ae2.StorageWarningTypes", "- %s: タイプの空き %s%%");
        add("gui.ae2.StorageWarningIgnore", "無視");

        add("gui.ae2.PatternTerminalSettingsTitle", "パターン設定");
        add("gui.ae2.TerminalSettingsRestockPatterns", "空のパターンをスタック単位で補充する");
        add("gui.ae2.TerminalSettingsReturnPattern", "パターンを空に戻すボタン");
        add("gui.ae2.ReturnPattern", "空のパターンに戻す");
        add("gui.ae2.upload.SettingButton", "パターンをプロバイダーに送るボタン");
        add("gui.ae2.upload.SettingAutoUpload", "一致が1つだけなら確認せずに送る");
        add("gui.ae2.upload.UploadButton", "パターンをプロバイダーに送る");
        add("gui.ae2.upload.ProviderTitle", "パターンプロバイダーを選択");
        add("gui.ae2.upload.Search", "プロバイダーを検索");
        add("gui.ae2.upload.NoProviders", "利用可能なプロバイダーがありません");
        add("gui.ae2.upload.NoMatch", "検索に一致するプロバイダーがありません");
        add("gui.ae2.upload.BackTooltip", "パターンエンコーディングターミナルに戻る");
        add("gui.ae2.upload.AutoUpload", "自動: %s");
        add("gui.ae2.upload.AutoUploadTooltip", "レシピに一致するプロバイダーが1つだけなら確認せずに送る");
        add("gui.ae2.upload.On", "オン");
        add("gui.ae2.upload.Off", "オフ");
        add("gui.ae2.upload.Uploaded", "パターンの送り先: %s");
        add("gui.ae2.upload.UploadFailed", "パターンをパターンプロバイダーに送れませんでした");
        add("gui.ae2.upload.MappingManagement", "対応付け");
        add("gui.ae2.upload.MappingTitle", "レシピタイプの対応付け");
        add("gui.ae2.upload.MappingFilter", "絞り込み");
        add("gui.ae2.upload.MappingKey", "レシピタイプのIDまたは名前");
        add("gui.ae2.upload.MappingValue", "検索する名前");
        add("gui.ae2.upload.MappingAdd", "対応付ける");
        add("gui.ae2.upload.MappingNew", "新規");
        add("gui.ae2.upload.MappingSave", "保存");
        add("gui.ae2.upload.MappingDelete", "削除");
        add("gui.ae2.upload.MappingReload", "再読み込み");
        add("gui.ae2.upload.MappingPage", "%s/%s ページ、%s 件");
        add("gui.ae2.upload.MappingRequired", "レシピタイプと名前が必要です");
        add("gui.ae2.upload.MappingSaved", "対応付けを保存しました");
        add("gui.ae2.upload.MappingSaveFailed", "対応付けを保存できませんでした");
        add("gui.ae2.upload.MappingDeleted", "対応付けを削除しました");
        add("gui.ae2.upload.MappingDeleteFailed", "対応付けを削除できませんでした");
        add("gui.ae2.upload.MappingReloaded", "対応付けを再読み込みしました");

        add("gui.ae2.TransceiverApply", "設定");
        add("gui.ae2.TransceiverSender", "モード: 送信機");
        add("gui.ae2.TransceiverReceiver", "モード: 受信機");
        add("gui.ae2.TransceiverNoFrequency", "周波数の名前を入力してください");
        add("gui.ae2.TransceiverNoSender", "送信機が読み込まれていません");
        add("gui.ae2.TransceiverDuplicateSender", "別の送信機がこの名前を使用中です");
        add("gui.ae2.TransceiverOtherDimension", "送信機は別のディメンションにあります");
        add("gui.ae2.TransceiverNoReceivers", "リンクした受信機はありません");
        add("gui.ae2.TransceiverLinked", "送信機とリンク中");
        add("gui.ae2.TransceiverReceivers", "リンクした受信機: %s");
        add("gui.ae2.TransceiverChannels", "使用中のチャンネル: %s");

        // Occultism
        add("block.ae2.soul_reliquary", "魂の祭壇");
        add("item.ae2.reliquary_card_range", "祭壇範囲カード");
        add("item.ae2.reliquary_card_amplifier", "祭壇増幅カード");
        add("item.ae2.soul_designator", "魂の指定器");
        add("item.ae2.mob_soul_storage_cell_1k", "1k MEモブの魂ストレージセル");
        add("item.ae2.mob_soul_storage_cell_4k", "4k MEモブの魂ストレージセル");
        add("item.ae2.mob_soul_storage_cell_16k", "16k MEモブの魂ストレージセル");
        add("item.ae2.mob_soul_storage_cell_64k", "64k MEモブの魂ストレージセル");
        add("item.ae2.spirit_quartz", "妖霊クォーツ");
        add("item.ae2.anima_alloy_ingot", "アニマ合金");
        add("item.ae2.anima_press", "アニマ回路の金型");
        add("item.ae2.printed_anima_circuit", "アニマ回路");
        add("item.ae2.anima_processor", "アニマプロセッサ");
        add("item.ae2.chalk_anima", "アニマのチョーク");
        add("item.ae2.chalk_anima_impure", "不純なアニマのチョーク");
        add("block.ae2.chalk_glyph_anima", "アニマのチョークのグリフ");
        add("ritual.ae2.sacrifice.anima_donors", "一般的なモブ");
        add("ritual.ae2.craft_anima_alloy.started", "儀式が開始されました：アニマ合金のクラフト");
        add("ritual.ae2.craft_anima_alloy.finished", "儀式が完了しました：アニマ合金のクラフト");
        add("ritual.ae2.craft_anima_alloy.interrupted", "儀式が中断されました：アニマ合金のクラフト");
        add("ritual.ae2.craft_anima_alloy.conditions", "儀式に必要な条件が満たされていません");
        add("ritual.ae2.craft_anima_press.started", "儀式が開始されました：アニマ回路の金型のクラフト");
        add("ritual.ae2.craft_anima_press.finished", "儀式が完了しました：アニマ回路の金型のクラフト");
        add("ritual.ae2.craft_anima_press.interrupted", "儀式が中断されました：アニマ回路の金型のクラフト");
        add("ritual.ae2.craft_anima_press.conditions", "儀式に必要な条件が満たされていません");
        add("multiblock.ae2.anima_djinni", "アニマの円");
        add("book.ae2.anima_djinni.name", "アニマの円");
        add("book.ae2.anima_djinni.description", "Applied Energistics 2の儀式用");
        add("book.ae2.anima_djinni.page0.title", "アニマの円");
        add("book.ae2.anima_djinni.page0.text",
                "**目的：** アニマ合金とアニマ回路の金型のクラフト。\\\n\\\nアニマのチョークは、不純な白色のチョーク、妖霊クォーツ2個、ソウルサンドまたはソウルソイルから作り、妖霊の炎で浄化します。妖霊クォーツは、チャージ済みケルタスクォーツの水晶を妖霊の炎に投げ込むと得られます。\\\n\\\n材料は、他の儀式と同じように近くの供物の鉢に入れます。");
        add("book.ae2.anima_djinni.page2.title", "材料");
        add("book.ae2.anima_djinni.page2.text",
                "- 中央に金の儀式の鉢 1個\n- アニマのチョークのグリフ 16個\n- 任意の色の基礎グリフ 4個\n- 白色以外の基礎グリフ 4個\n- 紫色のグリフ 4個\n- 黄緑色のグリフ 16個\n- ろうそく 4本\n- スケルトンの頭蓋骨 4個");
        add("gui.ae2.occultism.MobSouls", "モブの魂");
        add("gui.ae2.occultism.SoulOf", "%sの魂");
        add("gui.ae2.occultism.RangeCardHint", "半径 +%s");
        add("gui.ae2.occultism.AmplifierCardHint", "モブごとに魂 +1。ただし消費エネルギーが大幅に増えます");
        add("gui.ae2.occultism.AltarArea", "範囲: %s×%s×%s");
        add("gui.ae2.occultism.AltarHarvested", "収穫した魂: %s");
        add("gui.ae2.occultism.AltarNoRoom", "ネットワークにこの魂の空きがありません");
        add("gui.ae2.occultism.AltarOffline", "チャンネルまたは電力がありません");
        add("gui.ae2.occultism.AltarFilterMode", "フィルターモード");
        add("gui.ae2.occultism.AltarWhitelist", "フィルターにあるモブの魂だけを収穫します。空の場合はすべて収穫します。");
        add("gui.ae2.occultism.AltarBlacklist", "フィルターにあるモブ以外のすべての魂を収穫します。");
        add("gui.ae2.occultism.AltarShowRange", "範囲を表示");
        add("gui.ae2.occultism.AltarShowRangeHint", "モブが魂を落とす範囲をパーティクルで示します。");
        add("gui.ae2.occultism.AltarTagTooltip",
                "モブをタグでも絞り込みます: | & ! ( ) *。例: minecraft:undead & !minecraft:skeletons");
        add("gui.ae2.occultism.DesignatorLinked", "%s, %s, %s の魂の祭壇にリンクしました");
        add("gui.ae2.occultism.DesignatorNotLinked", "未リンク: スニークしながら魂の祭壇を右クリック");
        add("gui.ae2.occultism.DesignatorUnavailable", "魂の祭壇がないか、読み込まれていないか、別のディメンションにあります");
        add("gui.ae2.occultism.DesignatorAdded", "%sをフィルターに追加しました");
        add("gui.ae2.occultism.DesignatorRemoved", "%sをフィルターから削除しました");
        add("gui.ae2.occultism.DesignatorFull", "フィルターがいっぱいです");
        add("gui.ae2.occultism.DesignatorSoulless", "%sには収穫できる魂がありません");
        add("gui.ae2.occultism.DesignatorTarget", "魂の祭壇: %s, %s, %s");
        add("gui.ae2.occultism.DesignatorHint", "モブを右クリックでフィルターに追加、または削除");
        add("exported_setting.ae2.exported_filter_blacklist", "フィルターモード");

        // Ritual Chamber of Occultism
        add("block.ae2.ritual_chamber", "儀式の間");
        add("block.ae2.ritual_chamber_foliot", "儀式の間: フォリオット");
        add("block.ae2.ritual_chamber_djinni", "儀式の間: ジン");
        add("block.ae2.ritual_chamber_afrit", "儀式の間: アフリート");
        add("block.ae2.ritual_chamber_marid", "儀式の間: マリッド");
        add("item.ae2.thaumaturgic_card_celerity", "魔術カード: 迅速");
        add("item.ae2.thaumaturgic_card_epiphany", "魔術カード: 顕現");
        add("gui.ae2.occultism.SpiritNone", "なし");
        add("gui.ae2.occultism.SpiritFoliot", "フォリオット");
        add("gui.ae2.occultism.SpiritDjinni", "ジン");
        add("gui.ae2.occultism.SpiritUnboundAfrit", "未束縛のアフリート");
        add("gui.ae2.occultism.SpiritAfrit", "アフリート");
        add("gui.ae2.occultism.SpiritMarid", "マリッド");
        add("gui.ae2.occultism.SpiritWild", "野生の妖霊");
        add("gui.ae2.occultism.SpiritEldritch", "異界の妖霊");
        add("gui.ae2.occultism.AnimaCircle", "アニマの円");
        add("gui.ae2.occultism.LineCraft", "作成");
        add("gui.ae2.occultism.LinePossess", "憑依");
        add("gui.ae2.occultism.LineContact", "交信");
        add("gui.ae2.occultism.LineAnima", "アニマ");
        add("gui.ae2.occultism.ChamberLine", "%s: %s/%s");
        add("gui.ae2.occultism.ChamberComplete", "完了");
        add("gui.ae2.occultism.ChamberAdvance", "習得: %s");
        add("gui.ae2.occultism.ChamberSpirit", "妖霊: %s");
        add("gui.ae2.occultism.ChamberRituals", "儀式: %s/%s");
        add("gui.ae2.occultism.ChamberRitualsTime", "儀式: %s/%s、%s 秒");
        add("gui.ae2.occultism.ChamberCoProcessors", "コプロセッサ: %s");
        add("gui.ae2.occultism.ChamberNoCoProcessors", "コプロセッサなし");
        add("gui.ae2.occultism.ChamberNoEnergy", "エネルギー不足");
        add("gui.ae2.occultism.ChamberNeedsSpirit", "必要: %s");
        add("gui.ae2.occultism.ChamberEvolving", "進化中…");
        add("gui.ae2.occultism.ChamberGlyphs", "グリフ: %s/%s");
        add("gui.ae2.occultism.ChamberGlyphsHint", "グリフ1つにつきチョークを1回分使う");
        add("gui.ae2.occultism.ChamberItems", "アイテム: %s/%s");
        add("gui.ae2.occultism.ChamberUnlocks", "次の儀式を解放:");
        add("gui.ae2.occultism.ChamberUnlocksMore", "… ほか %s 件");
        add("gui.ae2.occultism.ChamberUnlocksNothing", "この部屋で行える儀式は解放されない");
        add("gui.ae2.occultism.CelerityCardHint", "儀式と妖霊の機械が4倍速くなる");
        add("gui.ae2.occultism.EpiphanyCardHint", "儀式が一瞬で終わる。妖霊の機械は8倍速くなる");

        // Summoner of Occultism
        add("block.ae2.summoner", "召喚機");
        add("block.ae2.summon_anchor", "召喚アンカー");
        add("block.ae2.soul_emitter", "魂エミッター");
        add("block.ae2.ritual_terminal", "儀式ターミナル");
        add("gui.ae2.occultism.SpiritUnboundMarid", "未束縛のマリッド");
        add("gui.ae2.occultism.SpiritResurrected", "復活した妖霊");
        add("gui.ae2.occultism.LineSummon", "召喚");
        add("gui.ae2.occultism.LineResurrect", "復活");
        add("gui.ae2.occultism.Summons", "召喚");
        add("gui.ae2.occultism.SummonSoul", "%sを召喚");
        add("gui.ae2.occultism.SummonerRequest", "召喚");
        add("gui.ae2.occultism.SummonerRequestHint", "この数だけ順番に召喚します。レッドストーンパルスで最後の依頼を繰り返します。");
        add("gui.ae2.occultism.SummonerKeep", "維持");
        add("gui.ae2.occultism.SummonerKeepHint", "近くにいる自分のモブがこの数より少なくなるたびに召喚します");
        add("gui.ae2.occultism.SummonerStop", "停止");
        add("gui.ae2.occultism.SummonerStopHint", "進行中の召喚の材料を返し、待ち列と維持するモブを取り消します");
        add("gui.ae2.occultism.SummonerSelect", "魂か儀式を選択");
        add("gui.ae2.occultism.SummonerEmpty", "ネットワークに魂も、召喚を知る儀式の間もありません");
        add("gui.ae2.occultism.SummonerEnergy", "エネルギー: %s AE");
        add("gui.ae2.occultism.SummonerPlaceHere", "場所: 上");
        add("gui.ae2.occultism.SummonerPlaceAnchor", "場所: アンカー %s/%s");
        add("gui.ae2.occultism.SummonerPlaceHint", "召喚アンカーは魂の指定器でリンクします");
        add("gui.ae2.occultism.SummonerPlaceAt", "%s, %s, %s のアンカー");
        add("gui.ae2.occultism.SummonerIdle", "待機中");
        add("gui.ae2.occultism.SummonerWorking", "%s: %s%%");
        add("gui.ae2.occultism.SummonerQueue", "待ち: %s");
        add("gui.ae2.occultism.SummonerKeeping", "維持中: %s/%s");
        add("gui.ae2.occultism.SummonerMissing", "不足");
        add("gui.ae2.occultism.SummonerGivenBack", "後で返却されます");
        add("gui.ae2.occultism.SummonerStored", "ネットワーク内: %s");
        add("gui.ae2.occultism.SummonerProblemUnknown", "これはもう召喚できません");
        add("gui.ae2.occultism.SummonerProblemPentacle", "この魔法陣を知る儀式の間がありません");
        add("gui.ae2.occultism.SummonerProblemInputs", "不足: %s");
        add("gui.ae2.occultism.SummonerProblemEnergy", "エネルギー不足: %s AE");
        add("gui.ae2.occultism.SummonerProblemSpace", "出現する空間がありません");
        add("gui.ae2.occultism.SummonerProblemAnchor", "アンカーがないか、読み込まれていません");
        add("gui.ae2.occultism.SummonerProblemPlayer", "依頼したプレイヤーがオンラインである必要があります");
        add("gui.ae2.occultism.SummonerProblemQueue", "待ち列がいっぱいです");
        add("gui.ae2.occultism.SummonerProblemFailed", "召喚に失敗しました");
        add("gui.ae2.occultism.DesignatorSummoner", "%s, %s, %s の召喚機にリンクしました");
        add("gui.ae2.occultism.DesignatorSummonerTarget", "召喚機: %s, %s, %s");
        add("gui.ae2.occultism.DesignatorSummonerHint", "スニークしながら召喚アンカーを右クリックで使用、または使用をやめる");
        add("gui.ae2.occultism.DesignatorNoSummoner", "先にスニークしながら召喚機を右クリックしてください");
        add("gui.ae2.occultism.DesignatorSummonerUnavailable", "召喚機がないか、読み込まれていないか、別のディメンションにあります");
        add("gui.ae2.occultism.DesignatorAnchorLinked", "召喚機がこのアンカーを使用します");
        add("gui.ae2.occultism.DesignatorAnchorUnlinked", "召喚機はこのアンカーを使用しなくなりました");
        add("gui.ae2.occultism.DesignatorAnchorsFull", "召喚機のアンカーが多すぎます");
        add("gui.ae2.occultism.EmitterAmount", "ネットワーク内の魂: %s");
        add("gui.ae2.occultism.EmitterNoMob", "魂、魂の宝石、スポーンエッグを入れる");
        add("gui.ae2.occultism.TerminalEmpty", "ネットワークに儀式の間も召喚機もありません");
        add("gui.ae2.occultism.TerminalStop", "停止");

        // Ritual infusions of Occultism
        add("item.ae2.iesnium_alloy_ingot", "ソロモンの真鍮");
        add("ritual.ae2.sacrifice.conclave_offerings", "エヴォーカー、ヴィンディケーター、ラヴェジャー、またはピグリンブルート");
        add("ritual.ae2.craft_iesnium_alloy.started", "儀式が開始されました：ソロモンの真鍮のクラフト。");
        add("ritual.ae2.craft_iesnium_alloy.finished", "儀式が完了しました：ソロモンの真鍮のクラフト。");
        add("ritual.ae2.craft_iesnium_alloy.interrupted", "儀式が中断されました：ソロモンの真鍮のクラフト。");
        add("ritual.ae2.craft_iesnium_alloy.conditions", "儀式に必要な条件が満たされていません。");
        add("ritual.ae2.infuse.started", "注入の儀式が開始されました。");
        add("ritual.ae2.infuse.finished", "注入の儀式が完了しました。");
        add("ritual.ae2.infuse.interrupted", "注入の儀式が中断されました。");
        add("ritual.ae2.infuse.conditions", "必要な条件が満たされていないか、アイテムがすでに注入されています。");
        add("multiblock.ae2.anima_foliot", "小さなアニマの円");
        add("multiblock.ae2.anima_afrit", "大きなアニマの円");
        add("multiblock.ae2.anima_marid", "ソロモンの大円");
        add("book.ae2.anima_foliot.page0.text",
                "**目的：** ヘルメットとブーツへの注入。\\\n\\\n装備を金の鉢に、材料を近くの供物の鉢に入れます。エンチャントと耐久値はそのまま戻り、注入は1つだけ付けられます。");
        add("book.ae2.anima_foliot.page2.text",
                "- 中央に金の儀式の鉢 1個\n- アニマのチョークのグリフ 8個\n- 任意の色の基礎グリフ 4個\n- 紫色のグリフ 4個\n- ろうそく 4本");
        add("book.ae2.anima_afrit.page0.text",
                "**目的：** アフリートの力による剣、斧、道具への注入。\\\n\\\nアニマの円に輪を1つ加えたものです。装備は金の鉢に、材料は近くの供物の鉢に入れます。");
        add("book.ae2.anima_afrit.page2.text",
                "- 中央に金の儀式の鉢 1個\n- アニマのチョークのグリフ 32個\n- 任意の色の基礎グリフ 4個\n- 白色以外の基礎グリフ 4個\n- 紫色のグリフ 4個\n- 黄緑色のグリフ 16個\n- 橙色のグリフ 20個\n- 赤色のグリフ 4個\n- ろうそく 8本\n- スケルトンの頭蓋骨 4個\n- 妖霊同調クリスタル 4個");
        add("book.ae2.anima_marid.page0.text",
                "**目的：** ソロモンの真鍮のクラフトと、マリッドの力によるチェストプレートとレギンスへの注入。\\\n\\\n大きなアニマの円に輪を1つ加えたものです。装備は金の鉢に、材料は近くの供物の鉢に入れます。");
        add("book.ae2.anima_marid.page2.text",
                "- 中央に金の儀式の鉢 1個\n- アニマのチョークのグリフ 56個\n- 任意の色の基礎グリフ 4個\n- 白色以外の基礎グリフ 4個\n- 紫色のグリフ 4個\n- 黄緑色のグリフ 16個\n- 橙色のグリフ 20個\n- 赤色のグリフ 4個\n- 青色のグリフ 24個\n- 黒色のグリフ 4個\n- ろうそく 8本\n- スケルトンの頭蓋骨 4個\n- 妖霊同調クリスタル 8個\n- ウィザースケルトンの頭蓋骨 4個");
        add("gui.ae2.occultism.GreaterAnimaCircle", "大きなアニマの円");
        add("gui.ae2.occultism.SolomonCircle", "ソロモンの大円");
        add("gui.ae2.occultism.InfusionResult", "注入：%s");
        add("gui.ae2.occultism.InfusionResultHint", "金の鉢のアイテムは、エンチャントと耐久値を保ちます。注入は1つだけです。");
        add("gui.ae2.occultism.InfusionThirdEyeHelm", "第三の眼の兜");
        add("gui.ae2.occultism.InfusionThirdEyeHelmHint", "装備中、紫のフィルターなしで異界が見えます");
        add("gui.ae2.occultism.InfusionEtherealBoots", "エーテルのブーツ");
        add("gui.ae2.occultism.InfusionEtherealBootsHint", "装備中、落下ダメージを受けません");
        add("gui.ae2.occultism.InfusionBoundTool", "束縛の道具");
        add("gui.ae2.occultism.InfusionBoundToolHint", "採掘したものがネットワークに入ります");
        add("gui.ae2.occultism.InfusionAnimaBow", "アニマの弓");
        add("gui.ae2.occultism.InfusionAnimaBowHint", "矢を持っていないとき、ネットワークの矢を放ちます");
        add("gui.ae2.occultism.InfusionReapingBlade", "魂刈りの刃");
        add("gui.ae2.occultism.InfusionReapingBladeHint", "倒したモブの魂がネットワークに入ります");
        add("gui.ae2.occultism.InfusionSmeltingTool", "業火の道具");
        add("gui.ae2.occultism.InfusionSmeltingToolHint", "採掘したものが製錬されて出てきます");
        add("gui.ae2.occultism.InfusionSoulAegis", "魂の盾");
        add("gui.ae2.occultism.InfusionSoulAegisHint", "ネットワークの魂%s個で死から救い、その後休息します");
        add("gui.ae2.occultism.InfusionGatheringGreaves", "収集のレギンス");
        add("gui.ae2.occultism.InfusionGatheringGreavesHint", "拾ったものがネットワークに入ります（スニーク中を除く）");
        add("gui.ae2.occultism.InfusionNotLinked", "ネットワークの機械をスニーク＋右クリックでリンク");
        add("gui.ae2.occultism.InfusionTarget", "リンク先：%s, %s, %s");
        add("gui.ae2.occultism.InfusionLinked", "%s（%s, %s, %s）のネットワークにリンクしました");
        add("gui.ae2.occultism.InfusionSaved", "魂の盾が魂を%s個使い、あなたを救いました");
        add("gui.ae2.occultism.InfusionResting", "休息中：%s秒");

        // Spirit machines of Occultism
        add("block.ae2.spirit_mill", "妖霊の粉砕機");
        add("block.ae2.spirit_furnace", "妖霊のかまど");
        add("block.ae2.spirit_crystallizer", "妖霊の結晶化装置");
        add("block.ae2.spirit_trader", "妖霊の取引所");
        add("block.ae2.lamp_warden", "ランプの番人");
        add("gui.ae2.occultism.MachineSpiritName", "%s（%s）");
        add("gui.ae2.occultism.MachineOutputMachines", "機械、次にネットワーク");
        add("gui.ae2.occultism.MachineOutputNetwork", "ネットワークのみ");
        add("gui.ae2.occultism.MachineOutputKeep", "ここに残す");
        add("gui.ae2.occultism.MachineOutputHint",
                "作ったものの行き先。隣接する妖霊の機械のうち使えるものに先に渡して残りをネットワークへ送るか、ネットワークだけに送るか、パイプで取り出せるようここに残します。");
        add("gui.ae2.occultism.MachineOn", "オン");
        add("gui.ae2.occultism.MachineOff", "オフ");
        add("gui.ae2.occultism.MachineSpeed", "%2$sティックごとに%1$s個");
        add("gui.ae2.occultism.MachineSpeedInstant", "瞬時: 1ティックに%s個");
        add("gui.ae2.occultism.MachineProcessed", "処理したアイテム: %s");
        add("gui.ae2.occultism.MachineWorking", "作業中");
        add("gui.ae2.occultism.MachineIdle", "処理するものがありません");
        add("gui.ae2.occultism.MachineNoSpirit", "妖霊がいません");
        add("gui.ae2.occultism.MachineWrongSpirit", "この妖霊は取引をしません");
        add("gui.ae2.occultism.MachineTurnedOff", "停止中");
        add("gui.ae2.occultism.MachineOutputFull", "作ったものの置き場がありません");
        add("gui.ae2.occultism.MachineCatchHint", "手なずけた妖霊を右クリックすると捕まえます");
        add("gui.ae2.occultism.MachineReleaseHint", "設置したブロックをスニーク＋右クリックすると解放します");
        add("gui.ae2.occultism.MachineCaught", "%sが機械に入りました");
        add("gui.ae2.occultism.MachineNotYours", "この妖霊はあなたのものではありません");
        add("gui.ae2.occultism.WardenBest", "ランプ: 最も良いもの");
        add("gui.ae2.occultism.WardenSame", "ランプ: 常に同じ種類");
        add("gui.ae2.occultism.WardenModeHint",
                "最も良いもの: 今のランプがまだ使えても、ネットワークで最も良いランプに替えます。同じ種類: 各坑道のランプの種類を変えません。");
        add("gui.ae2.occultism.WardenNoMineshaft", "隣接する異次元坑道がありません");
        add("gui.ae2.occultism.WardenNoLamp", "ランプなし");
        add("gui.ae2.occultism.WardenWear", "消耗: %s%%");
        add("gui.ae2.occultism.WardenStats", "交換: %s、注文中: %s");

        // Conclave of Occultism
        add("item.ae2.ascension_seal_djinni", "昇格の印章：ジン");
        add("item.ae2.ascension_seal_afrit", "昇格の印章：アフリート");
        add("item.ae2.ascension_seal_marid", "昇格の印章：マリッド");
        add("block.ae2.conclave_throne", "コンクラーベの玉座");
        add("block.ae2.conclave_stone", "コンクラーベの石");
        add("block.ae2.conclave_pillar", "コンクラーベの柱");
        add("item.ae2.sigil_paimon", "パイモンの印");
        add("item.ae2.sigil_belial", "ベリアルの印");
        add("item.ae2.sigil_zagan", "ザガンの印");
        add("item.ae2.sigil_bune", "ブネの印");
        add("item.ae2.sigil_glasya_labolas", "グラシャ＝ラボラスの印");
        add("item.ae2.sigil_marbas", "マルバスの印");
        add("block.ae2.ethereal_cable", "幽体MEケーブル");
        add("block.ae2.ethereal_cable_dense", "高密度幽体MEケーブル");
        add("ritual.ae2.craft_ascension_seal_djinni.started", "儀式が開始されました：昇格の印章：ジンのクラフト");
        add("ritual.ae2.craft_ascension_seal_djinni.finished", "儀式が完了しました：昇格の印章：ジンのクラフト");
        add("ritual.ae2.craft_ascension_seal_djinni.interrupted", "儀式が中断されました：昇格の印章：ジンのクラフト");
        add("ritual.ae2.craft_ascension_seal_djinni.conditions", "この儀式の条件がすべて満たされていません。");
        add("ritual.ae2.craft_ascension_seal_afrit.started", "儀式が開始されました：昇格の印章：アフリートのクラフト");
        add("ritual.ae2.craft_ascension_seal_afrit.finished", "儀式が完了しました：昇格の印章：アフリートのクラフト");
        add("ritual.ae2.craft_ascension_seal_afrit.interrupted", "儀式が中断されました：昇格の印章：アフリートのクラフト");
        add("ritual.ae2.craft_ascension_seal_afrit.conditions", "この儀式の条件がすべて満たされていません。");
        add("ritual.ae2.craft_ascension_seal_marid.started", "儀式が開始されました：昇格の印章：マリッドのクラフト");
        add("ritual.ae2.craft_ascension_seal_marid.finished", "儀式が完了しました：昇格の印章：マリッドのクラフト");
        add("ritual.ae2.craft_ascension_seal_marid.interrupted", "儀式が中断されました：昇格の印章：マリッドのクラフト");
        add("ritual.ae2.craft_ascension_seal_marid.conditions", "この儀式の条件がすべて満たされていません。");
        add("ritual.ae2.craft_conclave_throne.started", "儀式が開始されました：コンクラーベの玉座のクラフト");
        add("ritual.ae2.craft_conclave_throne.finished", "儀式が完了しました：コンクラーベの玉座のクラフト");
        add("ritual.ae2.craft_conclave_throne.interrupted", "儀式が中断されました：コンクラーベの玉座のクラフト");
        add("ritual.ae2.craft_conclave_throne.conditions", "この儀式の条件がすべて満たされていません。");
        add("ritual.ae2.craft_sigil_paimon.started", "儀式が開始されました：パイモンの印のクラフト");
        add("ritual.ae2.craft_sigil_paimon.finished", "儀式が完了しました：パイモンの印のクラフト");
        add("ritual.ae2.craft_sigil_paimon.interrupted", "儀式が中断されました：パイモンの印のクラフト");
        add("ritual.ae2.craft_sigil_paimon.conditions", "この儀式の条件がすべて満たされていません。");
        add("ritual.ae2.craft_sigil_belial.started", "儀式が開始されました：ベリアルの印のクラフト");
        add("ritual.ae2.craft_sigil_belial.finished", "儀式が完了しました：ベリアルの印のクラフト");
        add("ritual.ae2.craft_sigil_belial.interrupted", "儀式が中断されました：ベリアルの印のクラフト");
        add("ritual.ae2.craft_sigil_belial.conditions", "この儀式の条件がすべて満たされていません。");
        add("ritual.ae2.craft_sigil_zagan.started", "儀式が開始されました：ザガンの印のクラフト");
        add("ritual.ae2.craft_sigil_zagan.finished", "儀式が完了しました：ザガンの印のクラフト");
        add("ritual.ae2.craft_sigil_zagan.interrupted", "儀式が中断されました：ザガンの印のクラフト");
        add("ritual.ae2.craft_sigil_zagan.conditions", "この儀式の条件がすべて満たされていません。");
        add("ritual.ae2.craft_sigil_bune.started", "儀式が開始されました：ブネの印のクラフト");
        add("ritual.ae2.craft_sigil_bune.finished", "儀式が完了しました：ブネの印のクラフト");
        add("ritual.ae2.craft_sigil_bune.interrupted", "儀式が中断されました：ブネの印のクラフト");
        add("ritual.ae2.craft_sigil_bune.conditions", "この儀式の条件がすべて満たされていません。");
        add("ritual.ae2.craft_sigil_glasya_labolas.started", "儀式が開始されました：グラシャ＝ラボラスの印のクラフト");
        add("ritual.ae2.craft_sigil_glasya_labolas.finished", "儀式が完了しました：グラシャ＝ラボラスの印のクラフト");
        add("ritual.ae2.craft_sigil_glasya_labolas.interrupted", "儀式が中断されました：グラシャ＝ラボラスの印のクラフト");
        add("ritual.ae2.craft_sigil_glasya_labolas.conditions", "この儀式の条件がすべて満たされていません。");
        add("ritual.ae2.craft_sigil_marbas.started", "儀式が開始されました：マルバスの印のクラフト");
        add("ritual.ae2.craft_sigil_marbas.finished", "儀式が完了しました：マルバスの印のクラフト");
        add("ritual.ae2.craft_sigil_marbas.interrupted", "儀式が中断されました：マルバスの印のクラフト");
        add("ritual.ae2.craft_sigil_marbas.conditions", "この儀式の条件がすべて満たされていません。");
        add("ritual.ae2.craft_ethereal_cable.started", "儀式が開始されました：幽体MEケーブルのクラフト");
        add("ritual.ae2.craft_ethereal_cable.finished", "儀式が完了しました：幽体MEケーブルのクラフト");
        add("ritual.ae2.craft_ethereal_cable.interrupted", "儀式が中断されました：幽体MEケーブルのクラフト");
        add("ritual.ae2.craft_ethereal_cable.conditions", "この儀式の条件がすべて満たされていません。");
        add("ritual.ae2.craft_ethereal_cable_dense.started", "儀式が開始されました：高密度幽体MEケーブルのクラフト");
        add("ritual.ae2.craft_ethereal_cable_dense.finished", "儀式が完了しました：高密度幽体MEケーブルのクラフト");
        add("ritual.ae2.craft_ethereal_cable_dense.interrupted", "儀式が中断されました：高密度幽体MEケーブルのクラフト");
        add("ritual.ae2.craft_ethereal_cable_dense.conditions", "この儀式の条件がすべて満たされていません。");
        add("gui.ae2.occultism.AscensionTitle", "%s（%s）");
        add("gui.ae2.occultism.AscensionTier", "宿る妖霊：%s");
        add("gui.ae2.occultism.AscensionDone", "%sが%sの力を得ました");
        add("gui.ae2.occultism.AscensionAlready", "すでに%sの力を持っています");
        add("gui.ae2.occultism.AscensionNeedsPrevious", "先に%sの印章が必要です");
        add("gui.ae2.occultism.SealEffect", "機械を%sから%sに昇格させる");
        add("gui.ae2.occultism.SealHint", "魂の祭壇、召喚機、ランプの番人を右クリック");
        add("gui.ae2.occultism.SummonerProblemSeal", "これには%sの印章が必要です");
        add("gui.ae2.occultism.SummonerAnchorSeal", "アンカーには%sの印章が必要です");
        add("gui.ae2.occultism.WardenModeSeal", "最良のランプを選ぶには%sの印章が必要です");
        add("gui.ae2.occultism.DemonPaimon", "パイモン");
        add("gui.ae2.occultism.DemonBelial", "ベリアル");
        add("gui.ae2.occultism.DemonZagan", "ザガン");
        add("gui.ae2.occultism.DemonBune", "ブネ");
        add("gui.ae2.occultism.DemonGlasya", "グラシャ＝ラボラス");
        add("gui.ae2.occultism.DemonMarbas", "マルバス");
        add("gui.ae2.occultism.DemonPaimonBoon", "作業台のレシピをすべてパターンなしで作る");
        add("gui.ae2.occultism.DemonBelialBoon", "ネットワークのチャンネルが無限になる");
        add("gui.ae2.occultism.DemonZaganBoon", "ネットワークに入る原石を精錬して2倍にする");
        add("gui.ae2.occultism.DemonBuneBoon", "何でもいくらでも入る宝物庫");
        add("gui.ae2.occultism.DemonGlasyaBoon", "魂の祭壇の範囲が広がり、魂が2倍になり、エネルギーを使わない");
        add("gui.ae2.occultism.DemonMarbasBoon", "パターンプロバイダーに隣接する機械が2倍速で動く");
        add("gui.ae2.occultism.RankPresident", "地獄の総裁");
        add("gui.ae2.occultism.RankDuke", "地獄の公爵");
        add("gui.ae2.occultism.RankKing", "地獄の王");
        add("gui.ae2.occultism.ConclaveSummon", "召喚する");
        add("gui.ae2.occultism.ConclaveDismiss", "帰らせる");
        add("gui.ae2.occultism.ConclaveTakeSigil", "印を取る");
        add("gui.ae2.occultism.ConclaveNoSigil", "印を持って玉座を右クリック");
        add("gui.ae2.occultism.ConclaveProblemFloor", "%s×%sブロックの床にコンクラーベの石が%s個足りません");
        add("gui.ae2.occultism.ConclaveProblemColumns", "柱が%s/%s本足りません（コンクラーベの柱%s個の上にろうそく）");
        add("gui.ae2.occultism.ConclaveProblemDuplicate", "%sはすでにこのネットワークに仕えています");
        add("gui.ae2.occultism.ConclaveProblemKings", "このネットワークにはこれ以上王を呼べません");
        add("gui.ae2.occultism.ConclaveProblemLesser", "このネットワークにはこれ以上公爵や総裁を呼べません");
        add("gui.ae2.occultism.ConclaveProblemSacrifice", "生贄がネットワークに揃っていません");
        add("gui.ae2.occultism.ConclaveEndedSigil", "契約終了：印が取られました");
        add("gui.ae2.occultism.ConclaveEndedAltar", "契約終了：祭壇が壊れました");
        add("gui.ae2.occultism.ConclaveEndedTribute", "%sは貢ぎ物がなく去りました：%s個の%sの魂、または他の対象の魂%s個");
        add("gui.ae2.occultism.ConclaveTribute", "%s秒後に魂を%s個取ります：%s");
        add("gui.ae2.occultism.ConclaveTributeTheme", "足りなければ魂を%s個：%s");
        add("gui.ae2.occultism.ConclaveWorkshop", "加速中の機械：%s");
        add("gui.ae2.occultism.ConclaveVaultTypes", "宝物庫の種類：%s");
        add("gui.ae2.occultism.ConclaveVault", "ブネの宝物庫");
        add("gui.ae2.occultism.ConclaveCrucible", "ザガンのるつぼ");
        add("gui.ae2.occultism.ConclaveKeepsVault", "ブネの宝物庫を保持");

        // Geode, recipe viewers, book and advancements of Occultism
        add("block.ae2.spirit_geode", "妖霊のジオード");
        add("block.ae2.small_spirit_quartz_bud", "小さな妖霊クォーツの芽");
        add("block.ae2.medium_spirit_quartz_bud", "中くらいの妖霊クォーツの芽");
        add("block.ae2.large_spirit_quartz_bud", "大きな妖霊クォーツの芽");
        add("block.ae2.spirit_quartz_cluster", "妖霊クォーツの塊");
        add("gui.ae2.occultism.GeodeHint", "%sブロック以内で妖霊の炎が燃えていると、妖霊クォーツが育ちます");
        add("gui.ae2.occultism.ViewerCategory", "儀式の間の系統");
        add("gui.ae2.occultism.ViewerTitle", "%s %s/%s：%s");
        add("gui.ae2.occultism.ViewerMinTier", "必要な儀式の間：%s以上");
        add("gui.ae2.occultism.ViewerAnyChamber", "どの儀式の間でも習得できます");
        add("gui.ae2.occultism.ViewerRituals", "%s個の儀式を解放：");
        add("gui.ae2.occultism.ViewerRitualsMore", "儀式%s個（%s個は非表示）：");
        add("gui.ae2.occultism.ViewerNoRituals", "解放される儀式なし");
        add("gui.ae2.occultism.ViewerGlyphs", "グリフ%s個");
        add("gui.ae2.occultism.ViewerItems", "アイテム%s個");
        add("gui.ae2.occultism.ViewerAtChamber", "儀式の間で行います");
        add("gui.ae2.occultism.ViewerAtSummoner", "召喚機で行います");
        add("gui.ae2.occultism.ViewerNotListed", "この儀式を知る儀式の間がネットワークにありません");
        add("gui.ae2.occultism.ViewerNotReady", "ネットワークに材料が足りません");
        add("book.ae2.spirits.name", "Applied Energistics 2");
        add("book.ae2.spirits.intro.page0.text",
                "OccultismとApplied Energistics 2のMEネットワークが力を合わせます。儀式はパターンに、魂はネットワークの資源になり、妖霊がネットワークのために働きます。\\\n\\\n段階はOccultismと同じ、[#](AA00AA)フォリオット[#]()、[#](AA00AA)ジン[#]()、[#](AA00AA)アフリート[#]()、[#](AA00AA)マリッド[#]()です。各項目は、前の項目を読むと開きます。");
        add("book.ae2.spirits.intro.page1.title", "詳しくは");
        add("book.ae2.spirits.intro.page1.text",
                "この本は道筋と儀式を示します。機械の使い方はAE2のガイドにあります。アイテムの上で**G**を長押ししてください。\\\n\\\n儀式には、**アニマのチョーク**とOccultismのチョークで描く専用の円を使います。アニマの系統を習得した**儀式の間**でも作成できますが、注入は必ず手で行います。");
        add("book.ae2.spirits.foliot.text",
                "すべては[妖霊クォーツ](entry://ae2/spirit_quartz)から始まります。\n\n- **儀式の間**：儀式をパターンとして行う小さな五芒星。できる儀式は宿る妖霊によります。\n- 1kと4kの**モブの魂ストレージセル**。\n- **儀式ターミナル**：ネットワークの儀式の間と召喚機を表示します。\n\nクォーツからは[アニマのチョーク](entry://ae2/anima_chalk)も作れます。");
        add("book.ae2.spirits.djinni.text",
                "ここから魂がネットワークに入ります。\n\n- **魂の祭壇**：近くで死んだモブの魂を収穫します。\n- **魂の指定器**と**召喚機**。\n\nこの段階では、アニマプロセッサのために[アニマ合金](entry://ae2/anima_alloy)が必要です。次は[ジンの印章](entry://ae2/ascension_seal_djinni)と最初の注入です。");
        add("book.ae2.spirits.afrit.text",
                "アフリートのエッセンスから作れるもの：\n\n- **召喚アンカー**と**ランプの番人**。\n- **迅速**のカード。\n\n[アフリートの印章](entry://ae2/ascension_seal_afrit)は、機械をもう一段階引き上げます。");
        add("book.ae2.spirits.marid.text",
                "最後の段階にはマリッドのエッセンスが必要です。儀式を一瞬で終える**顕現**のカードと、[ソロモンの真鍮](entry://ae2/solomonic_brass)が手に入ります。\\\n\\\n真鍮は[マリッドの印章](entry://ae2/ascension_seal_marid)と[コンクラーベ](entry://ae2/conclave)に使います。");
        add("book.ae2.spirits.spirit_quartz.text",
                "チャージ済みケルタスクォーツを[妖霊の炎](entry://getting_started/spirit_fire)に投げ入れます。チャージされていないものは使えません。");
        add("book.ae2.spirits.spirit_geode.text",
                "3ブロック以内で妖霊の炎が燃えている間、芽生えたアメジストのように空いた面に結晶が育ちます。育ちきった塊は妖霊クォーツを落とします。");
        add("book.ae2.spirits.anima_chalk.text",
                "不純なチョークを作り、妖霊の炎に投げ入れます。これらの儀式の円を描くチョークで、他のチョークと同じように消耗します。");
        add("book.ae2.spirits.anima_alloy.text", "この儀式ではモブを1体捧げます。儀式の間では、代わりにネットワークの魂を使います。");
        add("book.ae2.spirits.anima_press.text",
                "刻印機で使います。他の金型と同じく、鉄ブロックで複製できます。\\\n\\\nここから先は、ほとんどのものに**アニマプロセッサ**を使います。");
        add("book.ae2.spirits.seals.text",
                "魂の祭壇、召喚機、ランプの番人はフォリオットから始まります。ジン、アフリート、マリッドの印章の順に右クリックすると強化されます。壊しても力は残ります。");
        add("book.ae2.spirits.solomonic_brass.text",
                "エヴォーカー、ヴィンディケーター、ラヴェジャー、ピグリンブルートのいずれかを捧げます。儀式の間では、代わりにネットワークの魂を使います。");
        add("book.ae2.spirits.soul_aegis.text",
                "死にそうになると、リンクしたネットワークの魂を使ってあなたを救い、その後休息します。\\\n\\\nネットワークの機械をスニーク＋右クリックするとリンクします。");
        add("book.ae2.spirits.spirit_mill.page0.text",
                "Occultismのレシピで、妖霊だけよりずっと速く粉砕します。フィルターのものをネットワークから取り出し、できたものを戻します。");
        add("book.ae2.spirits.spirit_mill.page1.title", "宿る妖霊");
        add("book.ae2.spirits.spirit_mill.page1.text",
                "4種類の妖霊の機械は、最初は空です。手に持って手なずけた妖霊を右クリックすると捕まえられ、上位の妖霊ほど速く働きます。\\\n\\\n設置した機械をスニーク＋右クリックすると解放します。\\\n\\\n隣り合う機械は、できたものを受け渡します。");
        add("book.ae2.spirits.spirit_furnace.text",
                "燃料なしで製錬します。[妖霊の粉砕機](entry://ae2/spirit_mill)の隣に置くと、できた粉を受け取ります。");
        add("book.ae2.spirits.spirit_crystallizer.text", "Occultismの結晶化の妖霊のレシピで、粉を宝石に変えます。");
        add("book.ae2.spirits.spirit_trader.text", "中の妖霊の取引を行います。商人の仕事を持つ妖霊だけが働きます。");
        add("book.ae2.spirits.ethereal_cable.text",
                "第三の眼を持つ者だけが見て触れるケーブルです。色でネットワークの状態（オンライン、満杯、オフライン）がわかります。");
        add("book.ae2.spirits.conclave.name", "コンクラーベ");
        add("book.ae2.spirits.conclave.page0.text",
                "コンクラーベの石と柱でできた祭壇の玉座は、生贄と魂の貢ぎ物と引き換えに悪魔を呼びます。\\\n\\\n3柱は王で、大きな祭壇が必要です。\n\n- **パイモン**はパターンなしでクラフトします。\n- **ベリアル**は無限のチャンネルを与えます。\n- **ザガン**は原石を2倍にします。");
        add("book.ae2.spirits.conclave.page1.title", "公爵と総裁");
        add("book.ae2.spirits.conclave.page1.text",
                "小さな祭壇で足ります。\n\n- **ブネ**は限りのない宝物庫を持ちます。\n- **グラシャ＝ラボラス**は魂の祭壇を強化します。\n- **マルバス**はパターンプロバイダーの隣の機械を加速します。");
        add("book.ae2.spirits.conclave.page2.title", "貢ぎ物");
        add("book.ae2.spirits.conclave.page2.text",
                "悪魔は時々、ネットワークから魂を取ります。次に求めるモブは玉座に表示されます。足りないときは他のモブの魂を多めに取り、それもなければ去ります。");
        add("book.ae2.spirits.sigils.name", "悪魔の印");
        add("book.ae2.spirits.sigils.text", "玉座の印で、どの悪魔が来るかが決まります。ソロモンの真鍮と同じく、それぞれ生贄が必要です。");
        add("advancements.ae2.occultism.root", "ネットワークの妖霊");
        add("advancements.ae2.occultism.root.desc", "Applied Energistics 2とOccultismの出会い");
        add("advancements.ae2.occultism.spirit_quartz", "冷たい残り火");
        add("advancements.ae2.occultism.spirit_quartz.desc", "チャージ済みケルタスクォーツを妖霊の炎に投げ入れる");
        add("advancements.ae2.occultism.soul_reliquary", "収穫の始まり");
        add("advancements.ae2.occultism.soul_reliquary.desc", "魂の祭壇を作る");
        add("advancements.ae2.occultism.anima_alloy", "魂を持つ金属");
        add("advancements.ae2.occultism.anima_alloy.desc", "儀式でアニマ合金を作る");
        add("advancements.ae2.occultism.anima_processor", "自らの意思");
        add("advancements.ae2.occultism.anima_processor.desc", "アニマプロセッサを作る");
        add("advancements.ae2.occultism.summoner", "呼べば応える");
        add("advancements.ae2.occultism.summoner.desc", "召喚機を作る");
        add("advancements.ae2.occultism.ascension", "昇格");
        add("advancements.ae2.occultism.ascension.desc", "昇格の印章を作る");
        add("advancements.ae2.occultism.afrit", "飼いならされた炎");
        add("advancements.ae2.occultism.afrit.desc", "アフリートのエッセンスを手に入れる");
        add("advancements.ae2.occultism.summon_anchor", "どこにでも扉を");
        add("advancements.ae2.occultism.summon_anchor.desc", "召喚アンカーを作る");
        add("advancements.ae2.occultism.marid", "深淵より");
        add("advancements.ae2.occultism.marid.desc", "マリッドのエッセンスを手に入れる");
        add("advancements.ae2.occultism.mob_soul_cell", "魂の海");
        add("advancements.ae2.occultism.mob_soul_cell.desc", "64k MEモブの魂ストレージセルを作る");
        add("advancements.ae2.occultism.epiphany", "瞬く間に");
        add("advancements.ae2.occultism.epiphany.desc", "魔術カード: 顕現を作る");
        add("advancements.ae2.occultism.solomonic_brass", "王の金属");
        add("advancements.ae2.occultism.solomonic_brass.desc", "ソロモンの真鍮を作る");
        add("advancements.ae2.occultism.ascension_marid", "海の封印");
        add("advancements.ae2.occultism.ascension_marid.desc", "マリッドの印章を作る");
        add("advancements.ae2.occultism.conclave", "空の玉座");
        add("advancements.ae2.occultism.conclave.desc", "コンクラーベの玉座を作る");

        // ME connectors for storage mods
        add("block.ae2.me_toms_storage_connector", "MEコネクター (Tom's Storage)");
        add("block.ae2.me_sophisticated_storage_connector", "MEコネクター (Sophisticated Storage)");
        add("block.ae2.me_sophisticated_backpack_connector", "MEコネクター (Sophisticated Backpacks)");
        add("block.ae2.me_functional_storage_connector", "MEコネクター (Functional Storage)");
        add("gui.ae2.inventory_connector.Tooltip",
                "周囲にある%sのストレージをMEストレージとしてマウントする。チャンネルが1つ必要。");
        add("gui.ae2.inventory_connector.Usage",
                "使用スロット: %s/%s、インベントリ: %s、アイテムの種類: %s");
        add("gui.ae2.inventory_connector.UsageOffline",
                "オフライン: 電力またはチャンネルがありません");
        add("gui.ae2.inventory_connector.Duplicates", "%s個は別の場所で接続済みのため除外");

        // Assemblers for Re:Avaritia and Extended Crafting
        add("block.ae2.assembler_sculk_table", "分子組立機 (スカルクの作業台)");
        add("block.ae2.assembler_nether_table", "分子組立機 (ネザーの作業台)");
        add("block.ae2.assembler_end_table", "分子組立機 (エンドの作業台)");
        add("block.ae2.assembler_extreme_table", "分子組立機 (究極の作業台)");
        add("block.ae2.assembler_neutron_compressor", "分子組立機 (中性子圧縮機)");
        add("block.ae2.assembler_basic_table", "分子組立機 (基本の作業台)");
        add("block.ae2.assembler_advanced_table", "分子組立機 (発展の作業台)");
        add("block.ae2.assembler_elite_table", "分子組立機 (精鋭の作業台)");
        add("block.ae2.assembler_ultimate_table", "分子組立機 (最終の作業台)");
        add("block.ae2.assembler_ender_crafter", "分子組立機 (エンダークラフター)");
        add("block.ae2.assembler_flux_crafter", "分子組立機 (フラックスクラフター)");
        add("block.ae2.assembler_quantum_compressor", "分子組立機 (量子圧縮機)");
        add("block.ae2.assembler_combination_crafter",
                "分子組立機 (コンビネーションクラフター)");
        add("gui.ae2.crafting_assembler.UsePatterns", "加工パターンを使用");
        add("gui.ae2.crafting_assembler.PutCatalyst", "触媒は上のスロットへ");
        add("gui.ae2.crafting_assembler.UpgradeGroup", "他のMod用の組立機");

        // Agriculture, with Mystical Agriculture
        add("block.ae2.crop_assembly_chamber", "作物組立室");
        add("block.ae2.biomaterial_synthesis_chamber", "生体素材合成室");
        add("item.ae2.amplification_card", "増幅カード");
        add("item.ae2.yield_synthesis_card", "合成収量カード");
        add("item.ae2.milk_protein", "乳タンパク質");
        add("item.ae2.fungus_mixture", "キノコミックス");
        add("gui.ae2.agriculture.StatusIdle", "待機中");
        add("gui.ae2.agriculture.StatusWorking", "稼働中");
        add("gui.ae2.agriculture.StatusMissing", "エネルギーか水が不足");
        add("gui.ae2.agriculture.WaterCost", "水: 1サイクルにバケツ1杯");
        add("gui.ae2.agriculture.PowerCost", "エネルギー: 1サイクルに200 AE");
        add("gui.ae2.agriculture.WaterTank", "水タンク: %s/200 B");
        add("gui.ae2.agriculture.StorageMode", "保管モード");
        add("gui.ae2.agriculture.StoreInNetwork", "生産物はMEネットワークに入る");
        add("gui.ae2.agriculture.PushToSides",
                "生産物は選んだ面にだけ搬出され、入りきらない分は失われる");
        add("gui.ae2.agriculture.OutputSides", "搬出面");
        add("gui.ae2.agriculture.OpenOutputSides", "搬出面を選ぶ");
        add("gui.ae2.agriculture.ClearOutputSides", "クリア");
        add("gui.ae2.agriculture.SideEnabled", "%s: 有効");
        add("gui.ae2.agriculture.SideDisabled", "%s: 無効");
        add("gui.ae2.agriculture.Front", "前");
        add("gui.ae2.agriculture.Back", "後ろ");
        add("gui.ae2.agriculture.Top", "上");
        add("gui.ae2.agriculture.Bottom", "下");
        add("gui.ae2.agriculture.Left", "左");
        add("gui.ae2.agriculture.Right", "右");
        add("gui.ae2.agriculture.CropCategory", "作物組立室");
        add("gui.ae2.agriculture.BiomaterialCategory", "生体素材合成室");
        add("gui.ae2.agriculture.NotConsumed", "素材は消費されない");
        add("gui.ae2.agriculture.DropsAreExamples", "作物のドロップは一例");

        // Create
        add("item.ae2.incomplete_calculation_processor", "未完成の演算プロセッサ");
        add("item.ae2.incomplete_engineering_processor", "未完成の情報処理プロセッサ");
        add("item.ae2.incomplete_logic_processor", "未完成の論理プロセッサ");
        add("item.ae2.incomplete_basic_card", "未完成の基本カード");
        add("item.ae2.incomplete_advanced_card", "未完成の上級カード");
        add("item.ae2.incomplete_cell_component_1k", "未完成の1k MEストレージコンポーネント");
        add("item.ae2.incomplete_cell_component_4k", "未完成の4k MEストレージコンポーネント");
        add("item.ae2.incomplete_cell_component_16k",
                "未完成の16k MEストレージコンポーネント");
        add("item.ae2.incomplete_cell_component_64k",
                "未完成の64k MEストレージコンポーネント");
        add("item.ae2.incomplete_cell_component_256k",
                "未完成の256k MEストレージコンポーネント");
        add("item.ae2.incomplete_spatial_cell_component_2", "未完成の2³空間コンポーネント");
        add("item.ae2.incomplete_spatial_cell_component_16", "未完成の16³空間コンポーネント");
        add("item.ae2.incomplete_spatial_cell_component_128", "未完成の128³空間コンポーネント");
        add("item.ae2.incomplete_item_cell_housing", "未完成のMEアイテムセル筐体");
        add("item.ae2.incomplete_fluid_cell_housing", "未完成のME流体セル筐体");
        add("item.ae2.incomplete_blank_pattern", "未完成の空のパターン");
        add("gui.ae2.schematicannon.TooManyMaterials",
                "1つのパターンには材料が多すぎます: %s (最大 %s)");

        // Oritech
        add("block.ae2.me_dock", "MEドック");
        add("block.ae2.me_pattern_provider_addon", "MEパターンプロバイダーアドオン");
        add("block.ae2.me_interface_addon", "MEインターフェースアドオン");
        add("block.ae2.me_pattern_core", "MEパターンコア");
        add("block.ae2.me_interface_core", "MEインターフェースコア");
        add("gui.ae2.oritech.NotAttached", "機械に接続されていません。");
        add("gui.ae2.oritech.NoDock", "この機械にはMEドックがありません。");
        add("gui.ae2.oritech.DockOnline",
                "MEドックはオンラインです: アドオン%s個が接続されています。");
        add("gui.ae2.oritech.DockOffline",
                "MEドックはオフラインです: ネットワークの電力とチャンネルを確認してください。");
        add("gui.ae2.oritech.AutoReturn", "成果物の自動返却");
        add("gui.ae2.oritech.AutoReturnHint", "機械の成果物をネットワークに戻します。");
        add("gui.ae2.oritech.AutoReturnState", "成果物をネットワークに戻す: %s");
        add("gui.ae2.oritech.On", "オン");
        add("gui.ae2.oritech.Off", "オフ");
        add("gui.ae2.oritech.CoreMachine", "機械: %s (%s, %s, %s)");
        add("gui.ae2.oritech.TooltipDock",
                "Oritechの機械のMEアドオンをネットワークに接続します。");
        add("gui.ae2.oritech.TooltipPatternAddon",
                "Oritechの機械用のパターンプロバイダーです。");
        add("gui.ae2.oritech.TooltipInterfaceAddon",
                "Oritechの機械用のインターフェースです。");
        add("gui.ae2.oritech.TooltipCore", "MEネットワークに接続する機械コアです。");

        // Mekanism
        add("block.ae2.mekanistic_pattern_provider",
                "MEメカニスティックパターンプロバイダー");
        add("item.ae2.cable_mekanistic_pattern_provider",
                "MEメカニスティックパターンプロバイダーパネル");
        add("item.ae2.chemical_p2p_tunnel", "化学物質P2Pトンネル");
        add("tag.item.ae2.p2p_attunements.chemical_p2p_tunnel", "化学物質P2Pに同調");
        add("key.ae2.portable_chemical_cell", "ポータブル化学物質セルを開く");
        add("gui.ae2.chemical.Chemicals", "化学物質");
        add("gui.ae2.chemical.QioFrequency", "QIO周波数 (%s)");
        add("gui.ae2.chemical.PatternFacesTab", "メカニスティックパターン");
        add("gui.ae2.chemical.PatternFacesTabHint",
                "材料ごとに搬入する面を選べる処理パターンです。MEメカニスティックパターンプロバイダーで使います。");
        add("gui.ae2.chemical.InsertionFace", "搬入面: %s");
        add("gui.ae2.chemical.InsertionFaceHint", "クリック: 次の面。右クリック: 前の面。");
        add("gui.ae2.chemical.FaceAny", "プロバイダー側の面");
        add("gui.ae2.chemical.FaceDown", "下");
        add("gui.ae2.chemical.FaceUp", "上");
        add("gui.ae2.chemical.FaceNorth", "北");
        add("gui.ae2.chemical.FaceSouth", "南");
        add("gui.ae2.chemical.FaceWest", "西");
        add("gui.ae2.chemical.FaceEast", "東");
        add("item.ae2.chemical_cell_housing", "ME化学物質セル筐体 (1k-256k)");
        add("item.ae2.chemical_cell_housing_m", "ME化学物質セル筐体 (1M-256M)");
        add("item.ae2.chemical_cell_housing_b", "ME化学物質セル筐体 (1B-256B)");
        add("item.ae2.chemical_cell_housing_t", "ME化学物質セル筐体 (1T-256T)");
        add("item.ae2.chemical_cell_housing_q", "ME化学物質セル筐体 (1Q-256Q)");
        add("item.ae2.chemical_storage_cell_1k", "1k ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_1k", "1k ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_1k", "1k ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_4k", "4k ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_4k", "4k ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_4k", "4k ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_16k", "16k ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_16k",
                "16k ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_16k", "16k ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_64k", "64k ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_64k",
                "64k ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_64k", "64k ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_256k", "256k ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_256k",
                "256k ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_256k", "256k ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_1m", "1M ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_1m", "1M ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_1m", "1M ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_4m", "4M ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_4m", "4M ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_4m", "4M ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_16m", "16M ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_16m",
                "16M ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_16m", "16M ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_64m", "64M ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_64m",
                "64M ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_64m", "64M ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_256m", "256M ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_256m",
                "256M ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_256m", "256M ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_1b", "1B ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_1b", "1B ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_1b", "1B ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_4b", "4B ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_4b", "4B ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_4b", "4B ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_16b", "16B ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_16b",
                "16B ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_16b", "16B ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_64b", "64B ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_64b",
                "64B ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_64b", "64B ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_256b", "256B ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_256b",
                "256B ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_256b", "256B ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_1t", "1T ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_1t", "1T ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_1t", "1T ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_4t", "4T ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_4t", "4T ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_4t", "4T ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_16t", "16T ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_16t",
                "16T ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_16t", "16T ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_64t", "64T ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_64t",
                "64T ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_64t", "64T ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_256t", "256T ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_256t",
                "256T ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_256t", "256T ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_1q", "1Q ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_1q", "1Q ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_1q", "1Q ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_4q", "4Q ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_4q", "4Q ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_4q", "4Q ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_16q", "16Q ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_16q",
                "16Q ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_16q", "16Q ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_64q", "64Q ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_64q",
                "64Q ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_64q", "64Q ポータブル化学物質セル");
        add("item.ae2.chemical_storage_cell_256q", "256Q ME化学物質ストレージセル");
        add("item.ae2.typeless_chemical_storage_cell_256q",
                "256Q ME無種別化学物質ストレージセル");
        add("item.ae2.portable_chemical_cell_256q", "256Q ポータブル化学物質セル");

        // Crystal machines, with Mekanism
        add("block.ae2.crystal_multiplier", "クリスタル増殖機");
        add("block.ae2.crystal_multiplier_advanced", "発展クリスタル増殖機");
        add("block.ae2.crystal_multiplier_elite", "精鋭クリスタル増殖機");
        add("block.ae2.crystal_multiplier_ultimate", "究極クリスタル増殖機");
        add("block.ae2.crystal_processing_machine", "クリスタル加工機");
        add("block.ae2.crystal_processing_machine_advanced", "発展クリスタル加工機");
        add("block.ae2.crystal_processing_machine_elite", "精鋭クリスタル加工機");
        add("block.ae2.crystal_processing_machine_ultimate", "究極クリスタル加工機");
        add("block.ae2.crystal_crafting_machine", "クリスタルクラフト機");
        add("gui.ae2.multiplier.StatusIdle", "待機中");
        add("gui.ae2.multiplier.StatusWorking", "稼働中");
        add("gui.ae2.multiplier.StatusNoPower", "エネルギー不足");
        add("gui.ae2.multiplier.StatusOutputFull", "出力が満杯");
        add("gui.ae2.multiplier.StatusNeedSeeds", "結晶が%s個必要");
        add("gui.ae2.multiplier.StatusRedstone", "レッドストーンで停止中");
        add("gui.ae2.multiplier.Lanes", "並列数: %s");
        add("gui.ae2.multiplier.PowerDraw", "エネルギー: %s AE/t");
        add("gui.ae2.multiplier.Progress", "進行度: %s%%");
        add("gui.ae2.multiplier.Seeds", "種結晶");
        add("gui.ae2.multiplier.StorageMode", "保管モード");
        add("gui.ae2.multiplier.StoreInNetwork", "生産物はMEネットワークに入る");
        add("gui.ae2.multiplier.PushToSides", "生産物は隣接するインベントリに搬出される");
        add("gui.ae2.multiplier.RecipeLock", "レシピ固定");
        add("gui.ae2.multiplier.RecipeLocked", "固定したレシピだけをクラフトする");
        add("gui.ae2.multiplier.RecipeUnlocked", "グリッドにあるものをクラフトする");
        add("gui.ae2.multiplier.AutoInput", "自動搬入");
        add("gui.ae2.multiplier.AutoInputOn", "隣接するインベントリから材料を取り出す");
        add("gui.ae2.multiplier.AutoInputOff", "オフ");
        add("gui.ae2.multiplier.SlotLimit", "スロットあたりの個数: %s");
        add("gui.ae2.multiplier.UpgradeGroupMultiplier", "クリスタル増殖機");
        add("gui.ae2.multiplier.UpgradeGroupProcessing", "クリスタル加工機");
        add("gui.ae2.multiplier.MultiplicationCategory", "クリスタル増殖");
        add("gui.ae2.multiplier.ProcessingCategory", "クリスタル加工");
        add("gui.ae2.multiplier.SeedNotConsumed", "種結晶は消費されない");
        add("gui.ae2.multiplier.PerLane", "並列1つにつき結晶%s個");
        add("gui.ae2.multiplier.RecipeCost", "%s FE/t、%sティック");

        // Draconic Evolution
        add("block.ae2.draconic_pattern_provider", "MEドラコニックパターンプロバイダー");
        add("item.ae2.cable_draconic_pattern_provider",
                "MEドラコニックパターンプロバイダーパネル");

        // Astral Sorcery
        add("item.ae2.starlight_acceleration_card", "星光加速カード");
        add("tooltip.ae2.astral.acceleration.speed",
                "機械の速度を2倍にする。機械1台につき2枚まで。");
        add("tooltip.ae2.astral.acceleration.use",
                "アップグレードスロットに入れるか、機械に使用する。");
        add("tooltip.ae2.astral.acceleration.layout", "星光加速カード %s/%s  ·  ×%s");
        add("tooltip.ae2.astral.acceleration.clear",
                "空のスロット。貼り付けると星光加速カードがすべて外れます。");
        add("gui.ae2.astral.upgrade.slot", "星光アップグレードスロット");
        add("gui.ae2.astral.upgrade.insert", "星光加速カードを入れてください");
        add("gui.ae2.astral.upgrade.speed", "現在の速度 ×%s");
        add("gui.ae2.astral.upgrade.title", "星光加速");
        add("item.ae2.starlight_p2p_tunnel", "星光P2Pトンネル");
        add("block.ae2.me_tree_beacon", "MEツリービーコン");
        add("block.ae2.me_starlight_infuser", "ME星光注入器");
        add("block.ae2.me_lumen_crystallizer", "MEルーメン結晶化装置");
        add("item.ae2.me_lumen_crystallizer", "MEルーメン結晶化装置");
        add("item.ae2.me_lumen_crystal_collector", "MEルーメンクリスタル回収プレーン");
        add("message.ae2.astral.crystallizer.supplied", "%sを1個入れました。");
        add("message.ae2.astral.crystallizer.supply_hint",
                "もう一度右クリックすると触媒を1個入れます。");
        add("message.ae2.astral.crystallizer.marked", "%sの結晶化を指定しました。触媒: %s");
        add("message.ae2.astral.crystallizer.cleared",
                "結晶化の指定を解除しました。すでにある結晶は成長を終えます。");
        add("message.ae2.astral.crystallizer.catalyst",
                "指定した触媒: %s。素手でスニーク右クリックすると解除します。");
        add("block.ae2.iridescent_attunement_altar", "虹色の同調祭壇");
        add("observer_provider.ae2.iridescent_attunement_altar", "虹色の同調祭壇");
        add("block.ae2.constellation_relay", "星座の中継台");
        add("ae2.astral.configuration.attunementTicks", "星座の中継台の所要時間");
        add("ae2.astral.configuration.attunementLumenPerCraft", "虹色の同調祭壇の消費量 (Lm)");
        add("ae2.astral.configuration.attunementLumenPerCraft.tooltip",
                "ルーメンを使った同調が完了したときに消費するプリズムのルーメン。既定値: 50 Lm。足りないと一時停止します。星座と空の条件をずっと満たしていれば消費しません。");
        add("ae2.astral.configuration.lumenConsumption", "ルーメンの消費量");
        add("ae2.astral.configuration.lumenConsumption.button", "消費量を編集");
        add("ae2.astral.configuration.lumenConsumption.tooltip",
                "1回の処理または同調の完了ごとに消費するルーメン (Lm)。");
        add("ae2.astral.configuration.autoChiselLumenPerCraft",
                "自動スターメタルノミの消費量 (Lm)");
        add("ae2.astral.configuration.autoChiselLumenPerCraft.tooltip",
                "処理の完了時に消費するEvorsioのルーメン。インベントリモードと落ちているアイテムのモードに共通。既定値: 25 Lm。足りないと一時停止します。");
        add("ae2.astral.configuration.processing", "機械の処理時間");
        add("ae2.astral.configuration.processing.button", "時間を編集");
        add("ae2.astral.configuration.processing.tooltip",
                "処理時間 (tick)。20 tick = 1秒。保存すると進行中の処理にも反映されます。");
        add("ae2.astral.configuration.autoChiselTicks", "自動ノミの時間 (tick)");
        add("ae2.astral.configuration.autoChiselTicks.tooltip",
                "インベントリモードと落ちているアイテムのモードでの1回の処理時間。既定値: 40 tick (2秒)。");
        add("ae2.astral.configuration.transmutationFocalTicks", "焦点星光での時間 (tick)");
        add("ae2.astral.configuration.transmutationFocalTicks.tooltip",
                "集束していない焦点の光での変成時間。直接でもP2P経由でも同じ。既定値: 1200 tick (60秒)。");
        add("ae2.astral.configuration.transmutationStarlightTicks", "集束星光での時間 (tick)");
        add("ae2.astral.configuration.transmutationStarlightTicks.tooltip",
                "クリスタルやレンズで集束した星光での変成時間。P2P経由も含みます。条件に合う集束光は焦点の光より優先されます。既定値: 200 tick (10秒)。");
        add("ae2.astral.configuration.transmutationOverclockTicks",
                "ルーメンでのオーバークロック時間 (tick)");
        add("ae2.astral.configuration.transmutationOverclockTicks.tooltip",
                "オーバークロックにAionを5 Lm支払ったときの変成時間。既定値: 20 tick (1秒)。ルーメンが足りないと、現在の星光の時間になります。");
        add("block.ae2.me_lumen_alchemy_array", "MEルーメン錬金アレイ");
        add("gui.ae2.astral.alchemy_array.network_offline",
                "MEオフライン。近くのアレイがルーメンを供給できます。液体星光と触媒は直接入れてください。");
        add("block.ae2.me_celestial_gateway", "ME天空の門");
        add("block.ae2.spatial_return_portal", "空間帰還ポータル");
        add("gui.ae2.astral.gateway.use_star", "門の星を使って移動してください");
        add("gui.ae2.astral.gateway.requirements",
                "空間ストレージセルを入れてください。各辺が5ブロックより大きい必要があります。未フォーマットのセルは自動でフォーマットされます。");
        add("gui.ae2.astral.gateway.progress", "フォーマット中: %s%%");
        add("gui.ae2.astral.gateway.ready", "門は稼働中");
        add("gui.ae2.astral.gateway.inactive", "構造と空への通り道を確認してください");
        add("gui.ae2.astral.gateway.size", "セルの大きさ: 各辺 > 5");
        add("message.ae2.astral.gateway.inactive",
                "先に門の構造を完成させ、空の条件を満たしてください。");
        add("message.ae2.astral.gateway.size",
                "空間の各辺は5ブロックより大きい必要があります。");
        add("message.ae2.astral.gateway.formatting", "セルはまだフォーマット中です。");
        add("message.ae2.astral.gateway.invalid",
                "このセルには有効な空間区画がありません。未フォーマットのセルを入れるとフォーマットされます。");
        add("message.ae2.astral.gateway.blocked",
                "安全な到着地点がありません。固い床の上に空間を空けてください。");
        add("message.ae2.astral.gateway.no_return",
                "この帰還ポータルには使える入口がありません。");
        add("item.ae2.constellation_core", "星座のコア");
        add("block.ae2.auto_starmetal_chisel", "自動スターメタルノミ");
        add("gui.ae2.astral.chisel.configuration", "設定");
        add("gui.ae2.astral.chisel.inventory", "アイテムスロットに戻る");
        add("gui.ae2.astral.chisel.faces", "面の設定");
        add("gui.ae2.astral.chisel.face_controls", "左: 次へ · 右: 前へ");
        add("gui.ae2.astral.chisel.mode.hint",
                "スロット内の素材か、近くに落ちているアイテムを処理します。");
        add("gui.ae2.astral.chisel.round_robin.hint",
                "オン: 処理ごとに落ちているアイテムを切り替えます。\nオフ: 同じスタックを処理し続けます。");
        add("gui.ae2.astral.chisel.auto_input.hint",
                "入力面に隣接するコンテナから素材を取り出します。\nオフでもパイプやホッパーからは入れられます。");
        add("gui.ae2.astral.chisel.auto_output.hint",
                "出力面に隣接するコンテナに完成品を送ります。\nオフでもパイプやホッパーで取り出せます。");
        add("gui.ae2.astral.chisel.lumen", "Evorsio: %s / %s Lm");
        add("gui.ae2.astral.chisel.processing_cost", "1回の処理: %s秒、Evorsio %s Lm");
        add("gui.ae2.astral.chisel.face_short.up", "上");
        add("gui.ae2.astral.chisel.face_short.down", "下");
        add("gui.ae2.astral.chisel.face_short.north", "北");
        add("gui.ae2.astral.chisel.face_short.south", "南");
        add("gui.ae2.astral.chisel.face_short.east", "東");
        add("gui.ae2.astral.chisel.face_short.west", "西");
        add("gui.ae2.astral.chisel.side.input_output", "入力 / 出力");
        add("gui.ae2.astral.chisel.side.none", "なし");
        add("gui.ae2.astral.chisel.auto_input.on", "自動入力: オン");
        add("gui.ae2.astral.chisel.auto_input.off", "自動入力: オフ");
        add("gui.ae2.astral.chisel.auto_output.on", "自動出力: オン");
        add("gui.ae2.astral.chisel.auto_output.off", "自動出力: オフ");
        add("gui.ae2.astral.chisel.mode.inventory", "モード: スロット");
        add("gui.ae2.astral.chisel.mode.drops", "モード: 落ちているアイテム");
        add("gui.ae2.astral.chisel.round_robin.on", "交互に処理: オン");
        add("gui.ae2.astral.chisel.round_robin.off", "交互に処理: オフ");
        add("gui.ae2.astral.chisel.status.no_output", "出力面が未設定です");
        add("gui.ae2.astral.chisel.status.output_blocked", "出力が詰まっています");
        add("gui.ae2.astral.chisel.input", "入力");
        add("gui.ae2.astral.chisel.side_label", "%s: %s");
        add("gui.ae2.astral.chisel.side.disabled", "オフ");
        add("gui.ae2.astral.chisel.side.input", "入力");
        add("gui.ae2.astral.chisel.side.output", "出力");
        add("gui.ae2.astral.chisel.direction.down", "下");
        add("gui.ae2.astral.chisel.direction.up", "上");
        add("gui.ae2.astral.chisel.direction.north", "北");
        add("gui.ae2.astral.chisel.direction.south", "南");
        add("gui.ae2.astral.chisel.direction.west", "西");
        add("gui.ae2.astral.chisel.direction.east", "東");
        add("gui.ae2.astral.chisel.status.idle", "アイテム待ち");
        add("gui.ae2.astral.chisel.status.unsplittable", "これ以上分割できません");
        add("gui.ae2.astral.chisel.status.output_full", "空の出力スロットが2つ必要です");
        add("gui.ae2.astral.chisel.status.no_lumen", "Evorsioが足りません");
        add("gui.ae2.astral.chisel.status.working", "処理中");
        add("item.ae2.non_empty_annihilation_plane", "ドロップ選別消滅プレーン");
        add("tooltip.ae2.astral.non_empty_annihilation_plane",
                "何も落とさないブロックは壊しません。それ以外は消滅プレーンと同じです。");
        add("block.ae2.altar_automation_interface", "祭壇自動化インターフェース");
        add("message.ae2.astral.altar.working",
                "%s, %s, %s の祭壇で作業中: クラフト条件か完了を待っています");
        add("message.ae2.astral.altar.return_blocked",
                "完成品を保管中: パターンプロバイダーの空きを待っています");
        add("message.ae2.astral.altar.not_found",
                "%sブロック以内に読み込まれた祭壇がありません");
        add("message.ae2.astral.altar.ready", "最も近い祭壇: %s, %s, %s");
        add("gui.ae2.astral.wand.title", "ME共鳴の杖");
        add("gui.ae2.astral.wand.linked", "MEネットワークに接続済み");
        add("gui.ae2.astral.wand.unlinked", "MEネットワークに未接続");
        add("gui.ae2.astral.wand.items", "MEのアイテムを使う");
        add("gui.ae2.astral.wand.items_detail", "オフ: インベントリのブロックを使います");
        add("gui.ae2.astral.wand.items_hint",
                "オンのときは、まずMEの建築ブロックを使い、足りない分をインベントリから補います。オフのときはインベントリだけを使います。液体と回収したブロックは、常に接続先のMEネットワークを使います。");
        add("gui.ae2.astral.wand.fluids", "液体のプールを作る");
        add("gui.ae2.astral.wand.fluids_detail", "液体は固定: 液体星光");
        add("gui.ae2.astral.wand.fluids_hint",
                "注入器の足りないプールを、MEの液体星光で満たします (水源1つにつき1,000 mB)。オフのときはプールに触れません。");
        add("gui.ae2.astral.wand.replace", "既存のブロックを置き換える");
        add("gui.ae2.astral.wand.replace_detail", "置き換えたブロックをMEに戻します");
        add("gui.ae2.astral.wand.replace_hint",
                "置き換えられる建築ブロックを、シルクタッチのドロップとしてMEに回収します。MEに入らないと停止します。保護されたブロック、壊せないブロック、コンテナ、機械、複数ブロックのものは対象外です。");
        add("gui.ae2.astral.wand.on", "オン");
        add("gui.ae2.astral.wand.off", "オフ");
        add("gui.ae2.astral.wand.toggle", "%s: %s");
        add("gui.ae2.astral.wand.saved", "自動で保存 · Escで閉じる");
        add("item.ae2.me_resonating_wand", "ME共鳴の杖");
        add("tooltip.ae2.astral.wand.unlinked", "MEネットワークに未接続");
        add("tooltip.ae2.astral.wand.linked", "接続先のMEネットワーク: %s の %s, %s, %s");
        add("tooltip.ae2.astral.wand.bind",
                "ME無線アクセスポイントの中で接続するか、スニーク右クリックしてください。");
        add("tooltip.ae2.astral.wand.configure",
                "空中で右クリックすると設定画面を開きます。");
        add("message.ae2.astral.wand.missing_inventory",
                "インベントリの素材が足りません: %s (必要数 %s)。");
        add("message.ae2.astral.wand.missing_combined",
                "MEとインベントリの素材が足りません: %s (合計 %s 必要)。");
        add("message.ae2.astral.wand.recovery_full",
                "置き換えたブロックがMEに入りません。建築を中止しました。");
        add("message.ae2.astral.wand.recovery_pending",
                "回収が中断されました。残りの資源は杖の中に保管されています。");
        add("message.ae2.astral.wand.linked",
                "ME共鳴の杖をこのネットワークに接続しました。");
        add("message.ae2.astral.wand.unlinked",
                "先に杖をME無線アクセスポイントに接続してください。");
        add("message.ae2.astral.wand.unavailable",
                "接続先のアクセスポイントがないか、読み込まれていません。");
        add("message.ae2.astral.wand.out_of_range",
                "このネットワークの稼働中のME無線アクセスポイントが範囲内にありません。");
        add("message.ae2.astral.wand.no_power",
                "MEネットワークのエネルギーが足りず、この構造を供給できません。");
        add("message.ae2.astral.wand.missing",
                "MEの素材が足りません: %s (必要数 %s、液体の量はmB)。");
        add("message.ae2.astral.wand.blocked",
                "%s, %s, %s に建築できません。障害物を取り除き、建築の権限を確認してください。");
        add("message.ae2.astral.wand.invalid_fluid",
                "この液体はここでは水源になりません。");
        add("message.ae2.astral.wand.interrupted",
                "建築が中断されました。使わなかった素材は返却されるか、杖の中に保管されます。");
        add("message.ae2.astral.wand.complete", "この構造はすでに完成しています。");
        add("message.ae2.astral.wand.built", "%s個のブロックを設置しました。");
        add("guide.ae2.astral.liquid_starlight.source",
                "液体星光の源に材料を投げ入れます。");
        add("guide.ae2.astral.liquid_starlight.form",
                "材料と液体を消費して、新しい結晶の塊を作ります。");
        add("guide.ae2.astral.liquid_starlight.grow",
                "液体を消費し、一定の確率で結晶の大きさが1増えます。");
        add("guide.ae2.astral.liquid_starlight.merge",
                "液体を消費して結晶を融合します。性質の一部は残ります。");
        add("guide.ae2.astral.altar.conditions", "%s · %s秒");
        add("guide.ae2.astral.altar.night", "夜にクラフト");
        add("guide.ae2.astral.altar.any_time", "いつでもクラフト可能");
        add("guide.ae2.astral.altar.extra", "開始後にさらに必要:");
        add("item.ae2.lumen_cell_housing", "ルーメンセル筐体");
        add("item.ae2.lumen_storage_component_1k", "1k ルーメンストレージコンポーネント");
        add("item.ae2.lumen_storage_cell_1k", "1k MEルーメンストレージセル");
        add("keytype.ae2.astral.lumen", "ルーメン");
        add("storage.ae2.astral.lumen", "外部ルーメンストレージ");
        add("block.ae2.me_lumen_filament", "MEルーメンフィラメント");
        add("gui.ae2.astral.filament.current", "要求: %s");
        add("gui.ae2.astral.filament.status", "状態: %s");
        add("gui.ae2.astral.filament.buffer", "内部保管: %s Lm");
        add("gui.ae2.astral.filament.choose", "ルーメンの種類を選択");
        add("gui.ae2.astral.filament.stop", "要求を停止");
        add("gui.ae2.astral.filament.stop_hint", "ルーメンの要求をやめます。");
        add("gui.ae2.astral.filament.previous", "前のページ");
        add("gui.ae2.astral.filament.next", "次のページ");
        add("gui.ae2.astral.filament.page", "%s / %s");
        add("message.ae2.astral.filament.none", "なし");
        add("message.ae2.astral.filament.unconfigured", "ルーメンの種類を選択");
        add("message.ae2.astral.filament.offline",
                "MEオフライン。内部に500 Lmまで保管できます");
        add("message.ae2.astral.filament.full", "ストレージの空き待ち");
        add("message.ae2.astral.filament.no_source", "使える経路か供給元がありません");
        add("message.ae2.astral.filament.receiving", "受け取り中");
        add("message.ae2.astral.filament.waiting", "要求待ち");
        add("item.ae2.lumen_storage_cell_4k", "4k MEルーメンストレージセル");
        add("item.ae2.lumen_storage_component_4k", "4k ルーメンストレージコンポーネント");
        add("item.ae2.lumen_storage_cell_16k", "16k MEルーメンストレージセル");
        add("item.ae2.lumen_storage_component_16k", "16k ルーメンストレージコンポーネント");
        add("item.ae2.lumen_storage_cell_64k", "64k MEルーメンストレージセル");
        add("item.ae2.lumen_storage_component_64k", "64k ルーメンストレージコンポーネント");
        add("item.ae2.lumen_storage_cell_256k", "256k MEルーメンストレージセル");
        add("item.ae2.lumen_storage_component_256k", "256k ルーメンストレージコンポーネント");
        add("tooltip.ae2.astral.lumen_cell.artifact_enhanced",
                "アーティファクトによる強化: %s/%s");
        add("guide.ae2.astral.altar.fluid", "液体: %s mB %s");
        add("guide.ae2.astral.altar.lumen", "ルーメン: %s Lm %s");
        add("gui.ae2.astral.array.network", "MEネットワーク");
        add("gui.ae2.astral.array.reserve", "保有量");
        add("gui.ae2.astral.array.active", "内部: %s");
        add("gui.ae2.astral.array.network_online", "MEネットワークに接続中");
        add("gui.ae2.astral.array.network_offline",
                "MEオフライン。直接入れた液体星光と触媒で生産できます。");
        add("gui.ae2.astral.array.catalyst_hint", "触媒を入れてください。");
        add("gui.ae2.astral.array.catalyst_for", "%sの触媒");
        add("gui.ae2.astral.array.catalyst_marker_hint",
                "表示されたアイテムを入れるか、自動補給をオンにしてください。");
        add("gui.ae2.astral.array.catalyst_missing",
                "選択したルーメンの触媒レシピがありません。");
        add("gui.ae2.astral.array.export_hint", "余ったルーメンをMEに戻します。");
        add("gui.ae2.astral.array.lumen_hint", "%s / 4000 Lm。金色の印: %s Lmを保有。");
        add("gui.ae2.astral.array.off", "オフ");
        add("gui.ae2.astral.array.apply", "適用");
        add("gui.ae2.astral.array.export", "搬出");
        add("gui.ae2.astral.array.online", "オンライン");
        add("gui.ae2.astral.array.choose", "ルーメンを選択");
        add("block.ae2.me_lumen_array", "MEルーメンアレイ");
        add("gui.ae2.astral.array.offline", "オフライン");
        add("gui.ae2.astral.array.filaments", "フィラメント");
        add("gui.ae2.astral.array.starlight", "星光 %s / 2000 mB");
        add("gui.ae2.astral.array.target", "保有");
        add("gui.ae2.astral.array.stored", "ルーメン %s / 4000");
        add("gui.ae2.astral.array.on", "オン");
        add("gui.ae2.astral.array.filaments_hint",
                "MEルーメンフィラメントがルーメンを取り出せるようにします。");
        add("gui.ae2.astral.array.supply_hint", "液体星光と触媒をMEから補給します。");
        add("gui.ae2.astral.array.target_hint", "保有量を設定します。");
        add("gui.ae2.astral.array.marker_hint", "ドラッグして保有量を調整します。");
        add("gui.ae2.astral.array.next", "次のルーメン。");
        add("gui.ae2.astral.array.previous", "前のルーメン。");
        add("gui.ae2.astral.array.apply_hint", "保有量を適用します。");
        add("gui.ae2.astral.array.toggle", "%s: %s");
        add("gui.ae2.astral.array.supply", "補給");
        add("gui.ae2.astral.array.switching", "待機中");
        add("gui.ae2.astral.array.switch_hint",
                "前のルーメンと触媒がMEに戻るのを待っています。");
        add("block.ae2.me_chalice", "ME聖杯");
        add("gui.ae2.astral.chalice.network", "ネットワーク");
        add("gui.ae2.astral.chalice.reserve", "保有量");
        add("gui.ae2.astral.chalice.active", "聖杯の中: %s");
        add("gui.ae2.astral.chalice.network_online", "MEネットワークに接続中。");
        add("gui.ae2.astral.chalice.network_offline",
                "MEオフライン。タンクは近くの装置への供給と手動での出し入れを続けられます。");
        add("gui.ae2.astral.chalice.export_hint", "余った液体をMEに戻します。");
        add("gui.ae2.astral.chalice.pull_hint", "保有量までMEから補充します。");
        add("gui.ae2.astral.chalice.target_hint", "保有量を設定します。");
        add("gui.ae2.astral.chalice.marker_hint", "ドラッグして保有量を調整します。");
        add("gui.ae2.astral.chalice.apply_hint", "保有量を適用します。");
        add("gui.ae2.astral.chalice.fluid_hint", "%s / 64000 mB。金色の印: %s mBを保有。");
        add("gui.ae2.astral.chalice.interaction_hint",
                "液体容器で右クリックすると出し入れ、素手なら設定。");
        add("gui.ae2.astral.chalice.off", "オフ");
        add("gui.ae2.astral.chalice.on", "オン");
        add("gui.ae2.astral.chalice.apply", "適用");
        add("gui.ae2.astral.chalice.export", "搬出");
        add("gui.ae2.astral.chalice.pull", "MEから補充");
        add("gui.ae2.astral.chalice.online", "オンライン");
        add("gui.ae2.astral.chalice.offline", "オフライン");
        add("gui.ae2.astral.chalice.choose", "液体を選択");
        add("gui.ae2.astral.chalice.filter_hint",
                "液体をドロップ、容器で右クリックして指定、素手でクリックして解除。");
        add("gui.ae2.astral.chalice.empty", "空");
        add("gui.ae2.astral.chalice.target", "保有");
        add("gui.ae2.astral.chalice.stored", "液体 %s / 64000 mB");
        add("gui.ae2.astral.chalice.toggle", "%s: %s");
        add("gui.ae2.astral.chalice.switching", "待機中");
        add("gui.ae2.astral.chalice.switch_hint", "前の液体が空になるのを待っています。");
        add("gui.ae2.astral.chalice.previous", "前の液体");
        add("gui.ae2.astral.chalice.next", "次の液体");
        add("gui.ae2.astral.chalice.clear", "液体の選択を解除");
        add("gui.ae2.astral.chalice.clear_hint", "液体の選択を解除します。");
        add("item.ae2.astral_fluix_crystal", "異質なクリスタル");
        add("block.ae2.astral_fluix_block", "異質なクリスタルブロック");
        add("block.ae2.lumen_crystal_block", "ルーメンクリスタルブロック");
        add("block.ae2.astral_fluix_cluster", "異質なクリスタルの塊");
        add("item.ae2.astral_processor_press", "異質な回路の金型");
        add("item.ae2.printed_astral_processor", "異質な回路");
        add("item.ae2.astral_processor", "異質なプロセッサ");
        add("item.ae2.lumen_processor_press", "ルーメン回路の金型");
        add("item.ae2.printed_lumen_processor", "ルーメン回路");
        add("item.ae2.lumen_processor", "ルーメンプロセッサ");
        add("block.ae2.starlight_mysterious_cube", "星光の謎の立方体");
        add("block.ae2.starlight_transmutation_chamber", "星光変成室");
        add("gui.ae2.astral.transmutation.status.output_blocked", "出力スロットが満杯です");
        add("gui.ae2.astral.transmutation.status.missing_inputs", "レシピの材料が足りません");
        add("gui.ae2.astral.transmutation.status.idle", "アイテム待ち");
        add("gui.ae2.astral.transmutation.network_offline",
                "MEオフライン。MEとの自動搬送なしで処理を続けます。");
        add("gui.ae2.astral.transmutation.status.offline", "MEネットワークがオフラインです");
        add("gui.ae2.astral.transmutation.status.wrong_constellation", "星座が違います");
        add("gui.ae2.astral.transmutation.status.no_starlight", "星光待ち");
        add("gui.ae2.astral.transmutation.progress", "%s / %s tick");
        add("gui.ae2.astral.transmutation.local_output", "内部に出力");
        add("gui.ae2.astral.transmutation.output", "MEに出力");
        add("gui.ae2.astral.transmutation.network_online", "MEネットワークはオンラインです");
        add("gui.ae2.astral.transmutation.status.running", "変成中");
        add("gui.ae2.astral.transmutation.input", "入力");
        add("gui.ae2.astral.transmutation.markers", "在庫の設定");
        add("gui.ae2.astral.transmutation.auto_pull_on", "自動補充: オン");
        add("gui.ae2.astral.transmutation.auto_pull_off", "自動補充: オフ");
        add("gui.ae2.astral.transmutation.auto_pull_hint",
                "MEネットワークからアイテムを取り出します");
        add("gui.ae2.astral.transmutation.marker_empty", "アイテム未設定");
        add("gui.ae2.astral.transmutation.marker_stock", "現在: %s / 設定: %s");
        add("gui.ae2.astral.transmutation.marker_hint",
                "アイテムを持って左クリックで設定または増加、右クリックで減少。何も持たずに左クリックで解除。");
        add("gui.ae2.astral.transmutation.marker_amount_hint",
                "中クリックで数を設定。スクロールで±1、Shift + スクロールで±10。");
        add("gui.ae2.astral.transmutation.amount_title", "在庫数を設定");
        add("gui.ae2.astral.transmutation.amount_range", "0–%s (0で設定を解除)");
        add("gui.ae2.astral.transmutation.overclock_on", "オーバークロック: オン");
        add("gui.ae2.astral.transmutation.overclock_off", "オーバークロック: オフ");
        add("gui.ae2.astral.transmutation.overclock_hint",
                "Aionのルーメンでオーバークロックします。");
        add("gui.ae2.astral.array.redstone", "レッドストーン");
        add("gui.ae2.astral.array.redstone_hint",
                "オンのときは生産にレッドストーン信号が必要です。オフのときは無視します。");

        // Tiers of the crafting machines
        add("block.ae2.dense_molecular_assembler", "濃縮分子組立機");
        add("block.ae2.dense_pattern_provider", "ME濃縮パターンプロバイダー");
        add("item.ae2.cable_dense_pattern_provider", "ME濃縮パターンプロバイダーパネル");
        add("block.ae2.dense_interface", "ME濃縮インターフェース");
        add("item.ae2.cable_dense_interface", "ME濃縮インターフェースパネル");
        add("block.ae2.dense_crafting_accelerator", "濃縮並列クラフトユニット");
        add("block.ae2.dense_crystal_growth_chamber", "濃縮クリスタル成長チャンバー");
        add("block.ae2.hyperdense_molecular_assembler", "超濃縮分子組立機");
        add("block.ae2.hyperdense_pattern_provider", "ME超濃縮パターンプロバイダー");
        add("item.ae2.cable_hyperdense_pattern_provider", "ME超濃縮パターンプロバイダーパネル");
        add("block.ae2.hyperdense_interface", "ME超濃縮インターフェース");
        add("item.ae2.cable_hyperdense_interface", "ME超濃縮インターフェースパネル");
        add("block.ae2.hyperdense_crafting_accelerator", "超濃縮並列クラフトユニット");
        add("block.ae2.hyperdense_crystal_growth_chamber", "超濃縮クリスタル成長チャンバー");
        add("block.ae2.quantum_molecular_assembler", "量子分子組立機");
        add("block.ae2.quantum_pattern_provider", "ME量子パターンプロバイダー");
        add("item.ae2.cable_quantum_pattern_provider", "ME量子パターンプロバイダーパネル");
        add("block.ae2.quantum_interface", "ME量子インターフェース");
        add("item.ae2.cable_quantum_interface", "ME量子インターフェースパネル");
        add("block.ae2.quantum_crafting_accelerator", "量子並列クラフトユニット");
        add("block.ae2.quantum_crystal_growth_chamber", "量子クリスタル成長チャンバー");
        add("block.ae2.interstellar_molecular_assembler", "星間分子組立機");
        add("block.ae2.interstellar_pattern_provider", "ME星間パターンプロバイダー");
        add("item.ae2.cable_interstellar_pattern_provider", "ME星間パターンプロバイダーパネル");
        add("block.ae2.interstellar_interface", "ME星間インターフェース");
        add("item.ae2.cable_interstellar_interface", "ME星間インターフェースパネル");
        add("block.ae2.interstellar_crafting_accelerator", "星間並列クラフトユニット");
        add("block.ae2.interstellar_crystal_growth_chamber", "星間クリスタル成長チャンバー");
        add("block.ae2.crystal_growth_chamber", "クリスタル成長チャンバー");
        add("item.ae2.dense_upgrade", "濃縮アップグレード");
        add("gui.ae2.tiers.Page", "%s / %s ページ");
        add("gui.ae2.tiers.PreviousPage", "前のページ");
        add("gui.ae2.tiers.NextPage", "次のページ");

        // ME Spawner
        add("block.ae2.me_spawner", "MEスポナー");
        add("block.ae2.spawner_controller", "スポナーコントローラー");
        add("block.ae2.experience_liquefier", "経験値液化機");
        add("block.ae2.experience_fluid_block", "液体経験値");
        add("item.ae2.experience_crystal", "経験値クリスタル");
        add("item.ae2.experience_crystal_block", "経験値クリスタルブロック");
        add("item.ae2.experience_conversion_card", "経験値変換カード");
        add("item.ae2.experience_differentiation_card", "経験値分化カード");
        add("item.ae2.probability_card", "確率カード");
        add("item.ae2.looting_card", "ドロップ増加カード");
        add("item.ae2.compressed_looting_card", "圧縮ドロップ増加カード");
        add("item.ae2.ultimate_looting_card", "究極ドロップ増加カード");
        add("item.ae2.spawner_cell_1k", "スポナーセル 1x");
        add("item.ae2.spawner_cell_4k", "スポナーセル 4x");
        add("item.ae2.spawner_cell_16k", "スポナーセル 16x");
        add("item.ae2.spawner_cell_64k", "スポナーセル 64x");
        add("item.ae2.spawner_cell_256k", "スポナーセル 256x");
        add("item.ae2.monster_disk_1k", "モンスターディスク 1x");
        add("item.ae2.monster_disk_4k", "モンスターディスク 4x");
        add("item.ae2.monster_disk_16k", "モンスターディスク 16x");
        add("item.ae2.monster_disk_64k", "モンスターディスク 64x");
        add("item.ae2.monster_disk_256k", "モンスターディスク 256x");
        add("gui.ae2.spawner.StatusIdle", "待機中");
        add("gui.ae2.spawner.StatusWorking", "稼働中");
        add("gui.ae2.spawner.StatusNoPower", "エネルギー不足");
        add("gui.ae2.spawner.PowerUsage", "消費電力: %s AE/t");
        add("gui.ae2.spawner.StorageMode", "生成物の搬出先");
        add("gui.ae2.spawner.StorageModeNetwork", "生成物はMEネットワークに送られます。");
        add("gui.ae2.spawner.StorageModeAdjacent", "生成物は有効な面に隣接するコンテナにのみ送られます。入りきらない分は破棄されます。");
        add("gui.ae2.spawner.OutputSides", "搬出面");
        add("gui.ae2.spawner.OutputSidesOpen", "搬出面を設定");
        add("gui.ae2.spawner.SideEnabled", "有効");
        add("gui.ae2.spawner.SideDisabled", "無効");
        add("gui.ae2.spawner.ControllerConflict", "コントローラーが競合しています");
        add("gui.ae2.spawner.TankAmount", "%s / %s");
        add("gui.ae2.spawner.TankEmpty", "液体タンク");
        add("gui.ae2.spawner.TargetFluid", "出力する液体: %s (クリックで切り替え)");
        add("gui.ae2.spawner.DiskStored", "保存しました: %s");
        add("gui.ae2.spawner.DiskFull", "ディスクがいっぱいです");
        add("gui.ae2.spawner.DiskRecorded", "討伐数をディスクに記録しました");
        add("gui.ae2.spawner.DiskTitle", "モンスターディスク");
        add("gui.ae2.spawner.DiskMobs", "モブ: %s / %s");
        add("gui.ae2.spawner.DiskHealth", "体力: %s");
        add("gui.ae2.spawner.CrystalInfo", "スポナーコントローラーに経験値変換カードを入れると、破棄される生成物が経験値クリスタルに変わります。");
        add("gui.ae2.spawner.UpgradeGroupLooting", "スポナーのドロップ増加カード");

        add("block.ae2.ae_enchanting_table", "AEエンチャントテーブル");
        add("block.ae2.ae_fish", "AE釣り機");
        add("block.ae2.ae_brewing", "AE醸造機");
        add("block.ae2.ae_container_protection", "AEコンテナ保護装置");
        add("block.ae2.inscriber_x8", "刻印機 x8");
        add("block.ae2.inscriber_x64", "刻印機 x64");
        add("gui.ae2.machines.EnergyStored", "エネルギー: %s / %s AE");
        add("gui.ae2.machines.Offline", "チャンネルまたは電力がありません");
        add("gui.ae2.machines.FishingFilter", "釣果フィルター");
        add("gui.ae2.machines.FishingFish", "魚のみ");
        add("gui.ae2.machines.FishingTreasure", "宝物のみ");
        add("gui.ae2.machines.FishingModded", "MODのアイテムのみ");
        add("gui.ae2.machines.FishingSkipUnstackable", "スタックできないアイテムを除外");
        add("gui.ae2.machines.ClickToTurnOn", "クリックで有効化");
        add("gui.ae2.machines.ClickToTurnOff", "クリックで無効化");
        add("gui.ae2.machines.BrewingWater", "水");
        add("gui.ae2.machines.BrewingWaterHint", "ガラス瓶には無料で水が入ります");
        add("gui.ae2.machines.EnchantStart", "エンチャント");
        add("gui.ae2.machines.EnchantCost", "コスト: %s AE");
        add("gui.ae2.machines.EnchantProgress", "%s / %s AE 支払い済み");
        add("gui.ae2.machines.EnchantNothing", "先にエンチャントを選んでください");
        add("gui.ae2.machines.EnchantConflict", "他のエンチャントと競合しています");
        add("gui.ae2.machines.EnchantAtMaximum", "すでに最大レベルです");
        add("gui.ae2.machines.EnchantClick",
                "クリック: レベルを1上げる。右クリック: レベルを1下げる。Shift併用: 最大またはなし。");
        add("gui.ae2.machines.ProtectionThreshold", "破壊を許可するアイテム数");
        add("gui.ae2.machines.ProtectionThresholdHint", "接尾辞: k、M、G、T、P、E");
        add("gui.ae2.machines.ProtectionProtect", "保護: %s");
        add("gui.ae2.machines.ProtectionProtectHint",
                "これより多くのアイテムが入ったコンテナは破壊できません。");
        add("gui.ae2.machines.ProtectionCollect", "回収: %s");
        add("gui.ae2.machines.ProtectionCollectHint",
                "保護がオフの間、破壊したコンテナの中身とドロップはネットワークに入ります。");
        add("gui.ae2.machines.ProtectionOn", "オン");
        add("gui.ae2.machines.ProtectionOff", "オフ");
        add("gui.ae2.machines.ProtectionActive", "稼働中");
        add("gui.ae2.machines.ProtectionNotOwner", "変更できるのは所有者だけです");
        add("gui.ae2.machines.ProtectionRefused",
                "このコンテナは保護されています: アイテム数 %s(上限 %s)");
        add("gui.ae2.machines.ProtectionNoRoom",
                "ネットワークにこのコンテナの中身が入る空きがありません");
        add("gui.ae2.machines.ProtectionPending",
                "AEコンテナ保護装置に、ネットワークに入りきらないアイテムが残っています");

        // GUI: autocrafting
        add("gui.ae2.AutoCrafting", "自動クラフト");
        add("gui.ae2.CraftingPlan", "クラフト計画 - %s");
        add("gui.ae2.PartialPlan", "不完全な計画(材料が不足しています)");
        add("gui.ae2.CraftingStatus", "クラフト状況");
        add("gui.ae2.CraftingCPUs", "クラフトCPU");
        add("gui.ae2.CPUs", "CPU");
        add("gui.ae2.SelectedCraftingCPU", "クラフトCPU: %s");
        add("gui.ae2.NoCraftingCPUs", "クラフトCPUが有効ではありません");
        add("gui.ae2.NoCraftingJobs", "有効なクラフトジョブはありません");
        add("gui.ae2.Automatic", "自動");

        add("gui.ae2.CalculatingWait", "計算中 しばらくお待ち下さい...");
        add("gui.ae2.BytesUsed", "%s バイト使用済み");
        add("gui.ae2.ConfirmCraftCpuStatus", "ストレージ: %s : 並列プロセッサ: %s");
        add("gui.ae2.ConfirmCraftNoCpu", "ストレージ: N/A : 並列プロセッサ: N/A");

        add("gui.ae2.FromStorage", "有効: %s");
        add("gui.ae2.Missing", "不足: %s");
        add("gui.ae2.ToCraft", "クラフトへ: %s");
        add("gui.ae2.Crafting", "クラフト: %s");
        add("gui.ae2.Scheduled", "予約済み: %s");

        add("gui.tooltips.ae2.CpuSelectionMode", "CPU自動選択モード");
        add("gui.tooltips.ae2.CpuSelectionModeAny", "プレイヤーまたは自動化のリクエストに対応");
        add("gui.tooltips.ae2.CpuSelectionModePlayersOnly", "プレイヤーのリクエストのみ");
        add("gui.tooltips.ae2.CpuSelectionModeAutomationOnly", "自動化によるリクエストのみ");

        add("gui.tooltips.ae2.CpuStatusStorage", "%s ストレージ");
        add("gui.tooltips.ae2.CpuStatusCoProcessor", "%s 並列プロセッサ");
        add("gui.tooltips.ae2.CpuStatusCoProcessors", "%s 並列プロセッサ");
        add("gui.tooltips.ae2.CpuStatusCrafting", "%sをクラフト中");
        add("gui.tooltips.ae2.CpuStatusCraftedIn", "%s 個を %s でクラフト");

        add("gui.ae2.CraftErrorIncompletePlan", "不完全な計画は提出できません。");
        add("gui.ae2.CraftErrorMissingIngredient", "ネットワークから一部の成分を抽出できませんでした。");
        add("gui.ae2.CraftErrorCpuBusy", "選択したCPUはすでに他のジョブで使用されています。");
        add("gui.ae2.CraftErrorCpuOffline", "選択したCPUはオフラインです。");
        add("gui.ae2.CraftErrorCpuTooSmall", "選択したCPUのストレージが不足しています。");
        add("gui.ae2.CraftErrorNoCpuFound", "ネットワーク上にクラフトCPUがありません。");
        add("gui.ae2.CraftErrorNoSuitableCpu", "このジョブに適したクラフトCPUはありません。");
        add("gui.ae2.CraftErrorNoSuitableCpuBusy", "%dがビジー");
        add("gui.ae2.CraftErrorNoSuitableCpuOffline", "%dがオフライン");
        add("gui.ae2.CraftErrorNoSuitableCpuTooSmall", "%dが小さすぎる");
        add("gui.ae2.CraftErrorNoSuitableCpuExcluded", "%dが除外済み");
        add("gui.ae2.CraftErrorReplan", "再計画");
        add("gui.ae2.CraftErrorRetry", "再試行");

        add("gui.ae2.ToastCraftingJobFinishedTitle", "自動クラフトが完了しました");
        add("gui.ae2.ToastCraftingJobFinishedText", "%d %s");

        add("gui.tooltips.ae2.CpuStatusSuspended", "保留中");

        // GUI: patterns
        add("gui.ae2.Patterns", "パターン");
        add("gui.ae2.CraftingPattern", "クラフトパターン");
        add("gui.ae2.ProcessingPattern", "処理パターン");
        add("gui.ae2.SmithingTablePattern", "鍛冶台パターン");
        add("gui.ae2.StonecuttingPattern", "石切台パターン");
        add("gui.ae2.Encoded", "エンコード済み");
        add("gui.ae2.InvalidPattern", "無効なパターン");

        add("gui.ae2.Crafts", "クラフト");
        add("gui.ae2.Produces", "クリエイト");
        add("gui.ae2.PatternTooltipSubstitutions", "代替アイテムを代用");
        add("gui.ae2.PatternTooltipFluidSubstitutions", "直接流体を使用");

        add("gui.tooltips.ae2.Encode", "エンコードパターン");
        add("gui.tooltips.ae2.EncodeDescription", "入力したパターンを現在のエンコードされたパターン、または利用可能な空のパターンに書き込みます。");
        add("gui.tooltips.ae2.CycleProcessingOutput", "サイクル出力");
        add("gui.tooltips.ae2.CycleProcessingOutputTooltip", "このパターンのプライマリ出力を変更する");

        add("gui.ae2.PatternEncoding.primary_processing_result_tooltip", "一次処理結果");
        add("gui.ae2.PatternEncoding.primary_processing_result_hint", "自動クラフトシステムでリクエストできます。");
        add("gui.ae2.PatternEncoding.secondary_processing_result_tooltip", "二次処理結果");
        add("gui.ae2.PatternEncoding.secondary_processing_result_hint",
                "自動クラフトシステムを通じて直接リクエストすることはできませんが、複数ステップのレシピでは保存されたアイテムの前に使用されます。");

        add("gui.tooltips.ae2.SubstitutionsOn", "置換有効");
        add("gui.tooltips.ae2.SubstitutionsDescEnabled", "クリックでレシピの代替アイテムの使用を許可しない");
        add("gui.tooltips.ae2.SubstitutionsOff", "置換無効");
        add("gui.tooltips.ae2.SubstitutionsDescDisabled", "クリックでレシピの代替アイテムの使用を許可する");
        add("gui.tooltips.ae2.FluidSubstitutions", "流体置換");
        add("gui.tooltips.ae2.FluidSubstitutionsDescEnabled", "アイテムの代わりに流体を使用してみてください。\n代用可能な材料は緑色でマークされています。");
        add("gui.tooltips.ae2.FluidSubstitutionsDescDisabled", "流体を使用しません。");

        add("gui.ae2.ReturnInventory", "インベントリを返す");

        // GUI: storage cells and upgrades
        add("gui.ae2.MENetworkStorage", "MEネットワークストレージ");
        add("gui.ae2.ExternalStorage", "外部ストレージ (%s)");
        add("gui.ae2.CantStoreItems", "コンテンツを保存できません！");
        add("gui.ae2.CantFitInsideStorageCell", "このアイテムは他のストレージセルに収まりません");
        add("gui.ae2.IncompatibleWithCell", "セルと互換性がありません");

        add("gui.ae2.Partitioned", "仕切られた");
        add("gui.ae2.Included", "付属済み");
        add("gui.ae2.Excluded", "除外済み");
        add("gui.ae2.Precise", "正確");
        add("gui.ae2.Fuzzy", "あいまい");

        add("gui.ae2.Unformatted", "書式なし");
        add("gui.ae2.SerialNumber", "シリアル番号: %s");
        add("gui.ae2.StoredSize", "保管済みサイズ: %dx%dx%d");
        add("gui.ae2.SpatialCapacity", "容量: %dx%dx%d");

        add("gui.ae2.StorageCellTooltipUpgrades", "アップグレード:");
        add("gui.ae2.CompatibleUpgrades", "互換性のあるアップグレード:");
        add("gui.ae2.CompatibleUpgrade", "%s (%s)");
        add("gui.tooltips.ae2.SupportedBy", "対応:");

        // GUI: network, energy, wireless and spatial IO
        add("gui.ae2.NetworkDetails", "ネットワークの詳細 (%dチャンネル)");
        add("gui.ae2.ChannelEnergyDrain", "チャンネル受動排出: %s");
        add("gui.ae2.EnergyDrain", "受動排出: %s");
        add("gui.ae2.EnergyGenerationCapacity", "生成能力: %s");
        add("gui.ae2.PowerInputRate", "エネルギー充電率: %s");
        add("gui.ae2.PowerUsageRate", "エネルギー使用率: %s");
        add("gui.ae2.StoredEnergy", "蓄積エネルギー");
        add("gui.ae2.Installed", "インストール済み: %s");
        add("gui.ae2.NoChannel", "チャンネルがありません");
        add("gui.ae2.OutOfPower", "電力不足");

        add("gui.ae2.Linked", "リンク済み");
        add("gui.ae2.Unlinked", "リンクされてない");
        add("gui.ae2.WirelessRange", "範囲: %sm");
        add("gui.ae2.WirelessTerminalName", "名前");
        add("gui.ae2.WirelessTerminalRename", "名前を変更");
        add("gui.ae2.WirelessTerminalRainbow", "虹色");
        add("gui.ae2.WirelessTerminalRainbowHint",
                "16色すべての染料で染めたことがあり、色が付いているターミナルで使えます");
        add("gui.tooltips.ae2.LinkWirelessTerminal", "無線ターミナルをここにリンク");
        add("gui.tooltips.ae2.PlaceWirelessBooster", "無線ブースターで範囲を拡大");
        add("gui.ae2.InvalidSingularity", "無効なシンギュラリティ");

        add("gui.ae2.StoredPower", "充電済み電力: %s");
        add("gui.ae2.MaxPower", "最大電力: %s");
        add("gui.ae2.RequiredPower", "必要な電力: %s");
        add("gui.ae2.Efficiency", "効率: %s%%");
        add("gui.ae2.SCSSize", "SCSサイズ: %sx%sx%s");
        add("gui.ae2.SCSInvalid", "SCSサイズ: 無効");

        add("gui.ae2.SpatialAnchorStatistics", "ネットワーク統計");
        add("gui.ae2.SpatialAnchorUsedPower", "エネルギー使用率: %s");
        add("gui.ae2.SpatialAnchorLoadedChunks", "読込済みチャンク数: %s");
        add("gui.ae2.SpatialAnchorAll", "スパニング中: %2$dつのワールドに%1$dつのチャンク");
        add("gui.ae2.SpatialAnchorAllLoaded", "読み込み中: %2$dつのワールドに%1$dつのチャンク");

        // Item tooltips and recipe hints
        add("gui.ae2.MysteriousQuote", "「他者を通して自分自身になる。」");
        add("gui.ae2.NotSoMysteriousQuote", "「ここまで、どんなに近くても。」");
        add("gui.tooltips.ae2.DoesntDespawn", "このアイテムはデスポーンしません。");

        add("gui.ae2.CanBeEnchanted", "エンチャント可能");
        add("gui.ae2.IncreasedEnergyUseFromEnchants", "エンチャントはエネルギー消費量を増やします");
        add("gui.ae2.IntrinsicEnchant", "常に少なくとも%sがあります");
        add("gui.ae2.TankBucketCapacity", "最大%d個のバケツを保存できます");
        add("gui.ae2.TankAmount", "数量: %d");
        add("gui.ae2.TankCapacity", "容量: %d");

        add("gui.ae2.Facade", "外装 (%s)");
        add("gui.ae2.FacadeCrafting", "外装クラフト中");
        add("gui.ae2.PutAFluixBlock", "ここにフルーシュブロックを設置する");
        add("gui.ae2.PutAQuartzTool", "ここにクォーツの武器または道具を設置する");

        add("gui.ae2.P2PAttunementEnergy", "ポータブルエネルギーストレージ(バッテリーなど)");
        add("gui.ae2.P2PAttunementFluid", "ポータブル流体ストレージ(タンク、バケツなど)");
        add("gui.ae2.OCTunnel", "OpenComputers");
        add("gui.ae2.PressureTunnel", "圧力");

        add("gui.ae2.InWorldCrafting", "AE2のワールド内のクラフト");
        add("gui.ae2.CertusQuartzObtain",
                "ケルタスクォーツは、隕石から採取する、またはクラフトすることで入手できる芽生えたケルタスクォーツブロックに生えます。");
        add("gui.ae2.inWorldCraftingPresses",
                "クラフトの金型は神秘的なキューブを破壊することで入手できます。ワールドの至る所にある隕石の中心に神秘的なキューブがあります。それらは隕石コンパスを使用して見つけることができます。");
        add("gui.ae2.inWorldSingularity", "作成するにはシンギュラリティ1つとエンダーダスト1つを置いて、爆発に巻き込ませてください。");
        add("gui.ae2.TransformTypeExplode", "爆発");
        add("gui.ae2.TransformTypeThrowInFluid", "%sに投げる");

        add("gui.ae2.OfSecondOutput", "2番目の出力率 %1$d%%。");
        add("gui.ae2.NoSecondOutput", "2番目の出力無し");
        add("gui.ae2.MultipleOutputs", "2番目 %1$d%%、3番目の出力率 %2$d%%。");

        // Chat and action bar messages
        add("chat.ae2.LoadedSettings", "メモリーカードからデバイス構成を読み込みました。");
        add("chat.ae2.SavedSettings", "現在のデバイス構成をメモリーカードにコピーしました。");
        add("chat.ae2.ResetSettings", "新しいデバイス構成が作成され、メモリーカードにコピーされました。");
        add("chat.ae2.SettingCleared", "メモリーカードを消去しました。");
        add("chat.ae2.InvalidMachine", "互換性のないデバイスから設定を読み込めませんでした。");
        add("chat.ae2.InvalidMachinePartiallyRestored", "部分的に読み込まれた設定: %s.");
        add("chat.ae2.MissingUpgrades", "アップグレードを復元するために%s(%s)が足りません。");
        add("chat.ae2.MissingBlankPatterns", "パターンを復元するのに十分な空白パターン(%s)がありません。");
        add("gui.ae2.RestoredGenericSettingConfigInv", "コンフィグインベントリ");
        add("gui.ae2.RestoredGenericSettingPriority", "優先度");
        add("gui.ae2.RestoredGenericSettingSettings", "設定");
        add("gui.ae2.RestoredGenericSettingUpgrades", "アップグレード");

        add("exported_setting.ae2.exported_condenser_recipe", "コンデンサーのレシピ");
        add("exported_setting.ae2.exported_config_inv", "フィルター");
        add("exported_setting.ae2.exported_custom_name", "カスタム名");
        add("exported_setting.ae2.exported_level_emitter_value", "レベルエミッター値");
        add("exported_setting.ae2.exported_p2p_frequency", "P2P周波数");
        add("exported_setting.ae2.exported_p2p_type", "P2Pタイプ");
        add("exported_setting.ae2.exported_patterns", "パターン");
        add("exported_setting.ae2.exported_priority", "優先度");
        add("exported_setting.ae2.exported_push_direction", "送信方向");
        add("exported_setting.ae2.exported_settings", "設定");
        add("exported_setting.ae2.exported_transceiver_link", "トランシーバーの周波数");
        add("exported_setting.ae2.exported_upgrades", "アップグレード");

        add("chat.ae2.MaxUpgradesInstalled", "このマシンのアップグレード容量に達しました。");
        add("chat.ae2.MaxUpgradesOfTypeInstalled", "これ以上このタイプのアップグレードカードをインストールできません。");
        add("chat.ae2.UnsupportedUpgrade", "このアップグレードはこのマシンではサポートされていません。");
        add("chat.ae2.OnlyEmptyCellsCanBeDisassembled", "分解できるのは空のストレージセルのみです。");
        add("chat.ae2.ChestCannotReadStorageCell", "MEチェストがストレージセルを読み込めません。");
        add("chat.ae2.CraftingCpuBusy", "このクラフトCPUはビジー状態です！");
        add("chat.ae2.AmmoDepleted", "弾薬がなくなりました。");
        add("chat.ae2.isNowLocked", "モニターはロックされました。");
        add("chat.ae2.isNowUnlocked", "モニターのロックが解除されました。");
        add("chat.ae2.FacadePropertySelected", "現在、プロパティ'%s'を循環しています。");
        add("chat.ae2.FacadePropertyWrapped", "'%s' の最初の値に覆い隠されされました。外装を押すことでプロパティを変更できます。");

        add("chat.ae2.DeviceNotLinked", "デバイスはリンクされていません。");
        add("chat.ae2.LinkedNetworkNotFound", "リンクされたネットワークが見つかりません");
        add("chat.ae2.OutOfRange", "無線が範囲外です。");
        add("chat.ae2.TransceiverNotOwner", "この無線トランシーバーは所有者だけが使用できます。");
        add("chat.ae2.DeviceNotPowered", "デバイスの電力が低下しています。");
        add("chat.ae2.MachineNotPowered", "マシンの電源が入っていません。");
        add("chat.ae2.CommunicationError", "ネットワークとの通信中にエラーが発生しました。");
        add("chat.ae2.UnknownHotkey", "不明なホットキー: ");
        add("ae2.permission_denied", "アクセスする権限がありません。");

        add("chat.ae2.NoSpatialIOLevel", "空間入出力レベルが不足しています: %s");
        add("chat.ae2.NoSpatialIOPlots", "空間入出力プロットはありません。");
        add("chat.ae2.NotInSpatialStorageLevel", "空間ストレージレベル内に収める必要があります。");
        add("chat.ae2.NotStorageCell", "ストレージセルアイテムはストレージセルインターフェースを実装していません！");
        add("chat.ae2.Plot", "プロット");
        add("chat.ae2.PlotID", "プロットID");
        add("chat.ae2.PlotNotFound", "プロットが見つかりません: %s");
        add("chat.ae2.PlotNotFoundForCurrentPosition", "現在の位置のプロットが見つかりませんでした。");
        add("chat.ae2.ClickToShowDetails", "クリックして詳細表示");
        add("chat.ae2.ClickToTeleport", "クリックしてプロットにテレポート");
        add("chat.ae2.Origin", "原点");
        add("chat.ae2.Size", "サイズ");
        add("chat.ae2.Owner", "所有者");
        add("chat.ae2.PlayerConnected", "%s [接続されています]");
        add("chat.ae2.PlayerDisconnected", "%s [切断中]");
        add("chat.ae2.MinecraftProfile", "マインクラフトプロファイル (%s)");
        add("chat.ae2.UnknownAE2Player", "不明なAE2プレイヤー (%s)");
        add("chat.ae2.Unknown", "不明");
        add("chat.ae2.RegionFile", "リージョンファイル");
        add("chat.ae2.LastTransition", "最終遷移:");
        add("chat.ae2.LastTransitionUnknown", "最終遷移は不明");
        add("chat.ae2.NoLastTransition", "このプロットには最後に認識された遷移がありません。");
        add("chat.ae2.Source", "起点");
        add("chat.ae2.SourceLink", "%s - %s から %s");
        add("chat.ae2.When", "日時");

        add("chat.ae2.ChannelModeCurrent", "現在のチャンネルモード: %s");
        add("chat.ae2.ChannelModeSet", "チャンネルモードが%sに設定されました。%s個のグリッドが更新されました。");
        add("chat.ae2.CompassTestSection", "セクション [y=%s-%s] %s: %s");
        add("chat.ae2.TestWorldNotInCreativeMode", "コマンドはクリエイティブモードでのみ使用できます。");
        add("chat.ae2.TestWorldNotInSuperflat", "テストワールドはスーパーフラットワールドでのみ設定できます。");
        add("chat.ae2.TestWorldSetupComplete", "テストワールドのセットアップが %sで完了しました");
        add("chat.ae2.TestWorldSetupFailed", "テストワールドのセットアップに失敗しました: %s");
        add("chat.ae2.SpecialThanks", "スペシャルサンクス: %s");

        // Commands
        add("commands.ae2.usage", "Applied Energistics 2によるコマンド - /ae2 list でリストを表示、/ae2 help _____ でヘルプを表示。");
        add("commands.ae2.permissions", "このコマンドを実行するための権限がありません。");
        add("commands.ae2.ChunkLoggerOn", "チャンクロギング: オン");
        add("commands.ae2.ChunkLoggerOff", "チャンクロギング: オフ");

        // Jade (block information)
        add("waila.ae2.DeviceOnline", "デバイスオンライン");
        add("waila.ae2.DeviceOffline", "デバイスオフライン");
        add("waila.ae2.DeviceMissingChannel", "デバイスのチャンネル未探知");
        add("waila.ae2.NetworkBooting", "ネットワーク起動中");
        add("waila.ae2.Channels", "%1$dチャンネル");
        add("waila.ae2.ChannelsOf", "%1$d / %2$dチャンネル");
        add("waila.ae2.ErrorControllerConflict", "エラー: コントローラーの競合");
        add("waila.ae2.ErrorNestedP2PTunnel", "エラー: ネストされたP2Pトンネル");
        add("waila.ae2.ErrorTooManyChannels", "エラー: チャンネルが多すぎます");

        add("waila.ae2.P2PUnlinked", "リンクされてない");
        add("waila.ae2.P2PInputOneOutput", "リンク済み(入力側)");
        add("waila.ae2.P2PInputManyOutputs", "リンク済み(入力側) - 出力: %d");
        add("waila.ae2.P2POutput", "リンク済み(出力側)");
        add("waila.ae2.P2PFrequency", "周波数: %s");
        add("waila.ae2.P2PMECarriedChannels", "配送済みチャンネル: %d");

        add("waila.ae2.CraftingLockedByRedstoneSignal", "レッドストーン信号でロックされました");
        add("waila.ae2.CraftingLockedByLackOfRedstoneSignal", "レッドストーン信号不足によりロックされています");
        add("waila.ae2.CraftingLockedUntilPulse", "レッドストーン信号のロック解除を待機中");
        add("waila.ae2.CraftingLockedUntilResult", "%s(%d)のロック解除を待機中");

        add("waila.ae2.Charged", "%d%% チャージ済み");
        add("waila.ae2.Stored", "保管済み: %s / %s");
        add("waila.ae2.Contains", "含まれるもの: %s");
        add("waila.ae2.Crafting", "クラフト中: %s");
        add("waila.ae2.Showing", "表示中");
        add("waila.ae2.Locked", "ロックされた");
        add("waila.ae2.Unlocked", "解錠された");
        add("waila.ae2.Suppressed", "抑制されました");
        add("waila.ae2.EnchantedWith", "エンチャント対象:");

        add("config.jade.plugin_ae2.charger", "AE2チャージャー");
        add("config.jade.plugin_ae2.crafting_monitor", "AE2クラフトモニター");
        add("config.jade.plugin_ae2.debug", "AE2デバッグ情報");
        add("config.jade.plugin_ae2.grid_node_state", "AE2ネットワーク状態");
        add("config.jade.plugin_ae2.part_icon", "AE2パートアイコン");
        add("config.jade.plugin_ae2.part_mod_name", "AE2 MOD名");
        add("config.jade.plugin_ae2.part_name", "AE2パーツ名");
        add("config.jade.plugin_ae2.part_tooltip", "AE2パーツツールチップ");
        add("config.jade.plugin_ae2.pattern_provider", "AE2パターンプロバイダー");
        add("config.jade.plugin_ae2.power_storage", "AE2電力状態");
        add("config.jade.plugin_ae2.spawner", "AE2 MEスポナー");
        add("config.jade.plugin_ae2.spawner_controller", "AE2 スポナーコントローラー");
        add("config.jade.plugin_ae2.occultism_soul_altar", "AE2 魂の祭壇");
        add("config.jade.plugin_ae2.occultism_ritual_chamber", "AE2 儀式の間");
        add("config.jade.plugin_ae2.occultism_summoner", "AE2 召喚機");
        add("config.jade.plugin_ae2.occultism_spirit_machine", "AE2 妖霊の機械");
        add("config.jade.plugin_ae2.occultism_lamp_warden", "AE2 ランプの番人");
        add("config.jade.plugin_ae2.occultism_conclave_throne", "AE2 コンクラーベの玉座");
        add("config.jade.plugin_ae2.occultism_ethereal_cable", "AE2 幽体MEケーブル");
        add("config.jade.plugin_ae2.oritech_addon_node", "AE2 Oritechアドオンのネットワーク");
        add("config.jade.plugin_ae2.oritech_addon_provider", "AE2 Oritechアドオンのパターン");
        add("config.jade.plugin_ae2.oritech_addon_status", "AE2 Oritechアドオンの状態");
        add("config.jade.plugin_ae2.oritech_core_node", "AE2 Oritechコアのネットワーク");
        add("config.jade.plugin_ae2.oritech_core_provider", "AE2 Oritechコアのパターン");
        add("config.jade.plugin_ae2.oritech_core_status", "AE2 Oritechコアの状態");

        // The One Probe (block information)
        add("theoneprobe.ae2.device_online", "デバイスオンライン");
        add("theoneprobe.ae2.device_offline", "デバイスオフライン");
        add("theoneprobe.ae2.device_missing_channel", "デバイスのチャンネル未探知");
        add("theoneprobe.ae2.channels", "%1$dチャンネル");
        add("theoneprobe.ae2.channels_of", "%1$d / %2$dチャンネル");
        add("theoneprobe.ae2.nested_p2p_tunnel", "エラー: ネストされたP2Pトンネル");

        add("theoneprobe.ae2.p2p_unlinked", "リンクされてない");
        add("theoneprobe.ae2.p2p_input_one_output", "リンク済み(入力側)");
        add("theoneprobe.ae2.p2p_input_many_outputs", "リンク済み(入力側) - 出力: %d");
        add("theoneprobe.ae2.p2p_output", "リンク済み(出力側)");
        add("theoneprobe.ae2.p2p_frequency", "周波数: %1$s");

        add("theoneprobe.ae2.stored_energy", "%1$d / %2$d");
        add("theoneprobe.ae2.contains", "含まれる");
        add("theoneprobe.ae2.crafting", "クラフト中: %1$s");
        add("theoneprobe.ae2.showing", "表示中");
        add("theoneprobe.ae2.locked", "ロックされた");
        add("theoneprobe.ae2.unlocked", "解錠された");

        // JEI, REI and EMI (recipe viewers)
        add("ae2.emi_integration.category_charger", "チャージャー");
        add("ae2.emi_integration.category_condenser", "コンデンサー");
        add("ae2.emi_integration.category_entropy_manipulator", "エントロピーマニュピレーター");
        add("ae2.emi_integration.category_inscriber", "刻印機");

        add("ae2.rei_jei_integration.transform_category", "ワールド内での変換");
        add("ae2.rei_jei_integration.submerge_in", "浸す");
        add("ae2.rei_jei_integration.explosion", "爆発");
        add("ae2.rei_jei_integration.consumed", "消費");
        add("ae2.rei_jei_integration.flowing_fluid_name", "%s (フローリング)");
        add("ae2.rei_jei_integration.right_click", "右クリック");
        add("ae2.rei_jei_integration.shift_right_click", "Shift+右クリック");

        add("ae2.rei_jei_integration.charger_required_power", "%d回転または%dAE");
        add("ae2.rei_jei_integration.crank_description", "手動で給電するにはチャージャーへクランクを接続します。");
        add("ae2.rei_jei_integration.entropy_manipulator_heat", "加熱 (%d AE)");
        add("ae2.rei_jei_integration.entropy_manipulator_cool", "冷却 (%d AE)");

        add("ae2.rei_jei_integration.p2p_tunnel_attunement", "P2Pトンネルの同調");
        add("ae2.rei_jei_integration.p2p_api_attunement", "あらゆるものに適合します:");
        add("ae2.rei_jei_integration.p2p_tag_attunement", "表示された任意のアイテムに適合します");

        add("ae2.rei_jei_integration.certus_quartz_growth", "ケルタスクォーツの成長度");
        add("ae2.rei_jei_integration.quartz_buds_grow_on_budding_quartz", "クォーツの芽は芽生えたクォーツで成長します。");
        add("ae2.rei_jei_integration.buds_drop_dust_when_not_fully_grown", "クォーツの芽は完全に成長していない場合、ダストを落とします。");
        add("ae2.rei_jei_integration.fully_grown_buds_drop_crystals", "完全に成長したクォーツの芽は水晶をドロップします。");
        add("ae2.rei_jei_integration.fortune_applies", "幸運のエンチャントが適用されます");
        add("ae2.rei_jei_integration.imperfect_budding_quartz_decays", "不完全な芽生えたクォーツは、芽が成長すると劣化する可能性があります。");
        add("ae2.rei_jei_integration.decay_chance", "%d%%の確率");
        add("ae2.rei_jei_integration.budding_quartz_decays_when_broken", "芽生えたクォーツは破壊すると劣化します。");
        add("ae2.rei_jei_integration.silk_touch_prevents_decay_for_imperfect", "シルクタッチは不完全な芽生えたクォーツの劣化を防ぎます。");
        add("ae2.rei_jei_integration.spatial_io_never_causes_any_decay", "空間入出力によって劣化が発生することはありません。");
        add("ae2.rei_jei_integration.budding_quartz_creation_and_worldgen",
                "芽生えたクォーツは隕石で見つけられるほか、水中でチャージ済みクォーツを使用して再生成できます。");
        add("ae2.rei_jei_integration.flawless_budding_quartz_description",
                "芽が成長しても、完璧な芽生えたクォーツは決して劣化しません。これは隕石の中でのみ見つけることができます。");
        add("ae2.rei_jei_integration.crystal_growth_accelerators_effect", "電力を供給した水晶成長加速器は、隣接する芽生えたクォーツの成長を加速させます。");

        add("ae2.rei_jei_integration.encode_pattern", "エンコードパターン");
        add("ae2.rei_jei_integration.move_items", "アイテムを移動");
        add("ae2.rei_jei_integration.has_encoded_ingredients", "ハイライトされた要素はすでにクラフト可能");
        add("ae2.rei_jei_integration.missing_items", "不足しているアイテムはスキップされます");
        add("ae2.rei_jei_integration.will_craft", "使用できないアイテムをクラフトします");
        add("ae2.rei_jei_integration.ctrl_click_to_craft", "使用不可アイテムをクラフトするにはCTRLを押しながらクリック");
        add("ae2.rei_jei_integration.requires_processing_mode", "処理モードが必要です");
        add("ae2.rei_jei_integration.recipe_too_large", "レシピが3x3より大きいです");
        add("ae2.rei_jei_integration.incompatible_recipe", "互換性のないレシピ");
        add("ae2.rei_jei_integration.missing_id", "レシピを特定できません");
        add("ae2.rei_jei_integration.no_items", "互換性のあるアイテムが見つかりませんでした");
        add("ae2.rei_jei_integration.no_output", "レシピには出力がありません");

        // Advancements
        add("achievement.ae2.Root", "Applied Energistics");
        add("achievement.ae2.Root.desc", "チェストだけでは物足りないとき、銅を獲得してAE2の冒険を始めよう。");
        add("achievement.ae2.Compass", "隕石ハンター");
        add("achievement.ae2.Compass.desc", "隕石コンパスをクラフトする");
        add("achievement.ae2.Presses", "未知の技術");
        add("achievement.ae2.Presses.desc", "金型を見つける");
        add("achievement.ae2.Charger", "充電の時間だ！");
        add("achievement.ae2.Charger.desc", "チャージャーをクラフトする");
        add("achievement.ae2.ChargedQuartz", "衝撃的な出会い");
        add("achievement.ae2.ChargedQuartz.desc", "チャージャーでクォーツを充電する");
        add("achievement.ae2.Fluix", "不自然");
        add("achievement.ae2.Fluix.desc", "フルーシュの水晶を作成");
        add("achievement.ae2.CrystalGrowthAccelerator", "ゆっくりな加速器");
        add("achievement.ae2.CrystalGrowthAccelerator.desc", "水晶成長加速器をクラフトする");

        add("achievement.ae2.GlassCable", "フルーシュエネルギー接続");
        add("achievement.ae2.GlassCable.desc", "MEガラスケーブルをクラフトする");
        add("achievement.ae2.Facade", "ネットワークの美学");
        add("achievement.ae2.Facade.desc", "外装ケーブルをクラフトする");
        add("achievement.ae2.Controller", "ネットワーク配電盤");
        add("achievement.ae2.Controller.desc", "コントローラーをクラフトする");
        add("achievement.ae2.Networking1", "ネットワーク見習い");
        add("achievement.ae2.Networking1.desc", "ネットワークにデバイスを使って8つのチャンネルを繋ぐ。");
        add("achievement.ae2.Networking2", "ネットワークエンジニア");
        add("achievement.ae2.Networking2.desc", "ネットワークにデバイスを使って128のチャンネルを繋ぐ。");
        add("achievement.ae2.Networking3", "ネットワーク管理者");
        add("achievement.ae2.Networking3.desc", "ネットワークにデバイスを使って2048のチャンネルを繋ぐ。");
        add("achievement.ae2.NetworkTool", "ネットワーク診断");
        add("achievement.ae2.NetworkTool.desc", "ネットワークツールをクラフトする");
        add("achievement.ae2.P2P", "ポイント・トゥ・ポイント・ネットワーク");
        add("achievement.ae2.P2P.desc", "P2Pトンネルをクラフトする");
        add("achievement.ae2.QNB", "量子トンネル");
        add("achievement.ae2.QNB.desc", "量子リンクをクラフトする");
        add("achievement.ae2.Recursive", "再帰的ネットワーク");
        add("achievement.ae2.Recursive.desc", "ストレージバスにインターフェースを設置する。");

        add("achievement.ae2.StorageCell", "チェストよりも優れてる");
        add("achievement.ae2.StorageCell.desc", "ストレージセルをクラフトする");
        add("achievement.ae2.PortableCell", "ストレージ放浪者");
        add("achievement.ae2.PortableCell.desc", "ポータブルセルをクラフトする");
        add("achievement.ae2.StorageBus", "無限の可能性");
        add("achievement.ae2.StorageBus.desc", "ストレージバスをクラフトする");
        add("achievement.ae2.IOPort", "ストレージセルシャッフル");
        add("achievement.ae2.IOPort.desc", "入出力ポートをクラフトする");
        add("achievement.ae2.SpatialIO", "空間座標");
        add("achievement.ae2.SpatialIO.desc", "空間入出力ポートをクラフトする");
        add("achievement.ae2.SpatialIOExplorer", "大胆に");
        add("achievement.ae2.SpatialIOExplorer.desc", "空間ストレージセルに保管する");

        add("achievement.ae2.CraftingTerminal", "(マジで)でかいテーブル");
        add("achievement.ae2.CraftingTerminal.desc", "クラフトターミナルをクラフトする");
        add("achievement.ae2.PatternTerminal", "クラフトの巨匠");
        add("achievement.ae2.PatternTerminal.desc", "パターンターミナルをクラフトする");
        add("achievement.ae2.CraftingCPU", "次世代クラフト");
        add("achievement.ae2.CraftingCPU.desc", "クラフトユニットをクラフトする");

        // Key bindings
        add("key.ae2.category", "Applied Energistics 2");
        add("key.ae2.guide", "アイテムのガイドを開く");
        add("key.ae2.wireless_terminal", "無線ターミナルを開く");
        add("key.ae2.portable_item_cell", "ポータブルアイテムセルを開く");
        add("key.ae2.portable_fluid_cell", "ポータブル流体セルを開く");
        add("key.ae2.part_placement_opposite", "反対側にパーツを置く");
        add("key.ae2.mouse_wheel_item_modifier", "マウスホイールアイテムの追加オプション");
        add("key.ae2.search_viewer_ingredient", "カーソル位置の材料をターミナルで検索");
        add("key.toggle_focus.desc", "検索ボックスのフォーカスの切り替え");

        // Entities, dimension, deaths and statistics
        add("entity.ae2.tiny_tnt_primed", "極小TNTが起爆");
        add("entity.minecraft.villager.ae2.fluix_researcher", "フルーシュ研究員");

        add("biome.ae2.spatial_storage", "空間ストレージ");
        add("dimension.ae2.spatial_storage", "空間ストレージ");

        add("death.attack.matter_cannon", "%1$sは%2$sに撃たれた");
        add("death.attack.matter_cannon.item", "%1$sは%3$sで%2$sに撃たれた");

        add("stat.ae2.items_inserted", "アイテムをMEストレージへ追加した回数");
        add("stat.ae2.items_extracted", "アイテムをMEストレージから取り出した回数");
    }
}
