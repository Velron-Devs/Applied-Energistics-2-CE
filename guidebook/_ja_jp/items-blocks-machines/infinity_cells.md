---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: 無限セル
  icon: infinity_water_cell
  position: 415
categories:
- tools
item_ids:
- ae2:infinity_water_cell
- ae2:infinity_lava_cell
- ae2:infinity_stone_cell
- ae2:infinity_cobblestone_cell
- ae2:infinity_dirt_cell
- ae2:infinity_netherrack_cell
- ae2:infinity_andesite_cell
- ae2:infinity_diorite_cell
- ae2:infinity_granite_cell
- ae2:infinity_tuff_cell
- ae2:infinity_cobbled_deepslate_cell
- ae2:infinity_gravel_cell
- ae2:infinity_sand_cell
- ae2:infinity_red_sand_cell
- ae2:infinity_clay_cell
- ae2:infinity_basalt_cell
- ae2:infinity_blackstone_cell
- ae2:infinity_end_stone_cell
- ae2:infinity_calcite_cell
- ae2:infinity_soul_sand_cell
- ae2:infinity_moss_cell
- ae2:infinity_sky_stone_cell
- ae2:infinity_obsidian_cell
- ae2:infinity_white_cell
- ae2:infinity_light_gray_cell
- ae2:infinity_gray_cell
- ae2:infinity_black_cell
- ae2:infinity_brown_cell
- ae2:infinity_red_cell
- ae2:infinity_orange_cell
- ae2:infinity_yellow_cell
- ae2:infinity_lime_cell
- ae2:infinity_green_cell
- ae2:infinity_cyan_cell
- ae2:infinity_light_blue_cell
- ae2:infinity_blue_cell
- ae2:infinity_purple_cell
- ae2:infinity_magenta_cell
- ae2:infinity_pink_cell
---

# ME無限セル

<ItemGrid>
  <ItemIcon id="infinity_water_cell" />
  <ItemIcon id="infinity_lava_cell" />
  <ItemIcon id="infinity_stone_cell" />
  <ItemIcon id="infinity_cobblestone_cell" />
  <ItemIcon id="infinity_dirt_cell" />
  <ItemIcon id="infinity_netherrack_cell" />
  <ItemIcon id="infinity_andesite_cell" />
  <ItemIcon id="infinity_diorite_cell" />
  <ItemIcon id="infinity_granite_cell" />
  <ItemIcon id="infinity_tuff_cell" />
  <ItemIcon id="infinity_cobbled_deepslate_cell" />
  <ItemIcon id="infinity_gravel_cell" />
  <ItemIcon id="infinity_sand_cell" />
  <ItemIcon id="infinity_red_sand_cell" />
  <ItemIcon id="infinity_clay_cell" />
  <ItemIcon id="infinity_basalt_cell" />
  <ItemIcon id="infinity_blackstone_cell" />
  <ItemIcon id="infinity_end_stone_cell" />
  <ItemIcon id="infinity_calcite_cell" />
  <ItemIcon id="infinity_soul_sand_cell" />
  <ItemIcon id="infinity_moss_cell" />
  <ItemIcon id="infinity_sky_stone_cell" />
  <ItemIcon id="infinity_obsidian_cell" />
  <ItemIcon id="infinity_white_cell" />
  <ItemIcon id="infinity_light_gray_cell" />
  <ItemIcon id="infinity_gray_cell" />
  <ItemIcon id="infinity_black_cell" />
  <ItemIcon id="infinity_brown_cell" />
  <ItemIcon id="infinity_red_cell" />
  <ItemIcon id="infinity_orange_cell" />
  <ItemIcon id="infinity_yellow_cell" />
  <ItemIcon id="infinity_lime_cell" />
  <ItemIcon id="infinity_green_cell" />
  <ItemIcon id="infinity_cyan_cell" />
  <ItemIcon id="infinity_light_blue_cell" />
  <ItemIcon id="infinity_blue_cell" />
  <ItemIcon id="infinity_purple_cell" />
  <ItemIcon id="infinity_magenta_cell" />
  <ItemIcon id="infinity_pink_cell" />
</ItemGrid>

無限セルは、**決まった1種類の中身**を無制限に供給します。何も保存せず、なくなることもありません。ほかのストレージセルと同じように、
<ItemLink id="drive" />や<ItemLink id="chest" />に入れます。

* ネットワークには中身が2,147,483,647個あるように見え、取り出しても減りません。
* 同じ中身をネットワークに入れると、ほかのセルに空きがあってもこのセルに入り、**消滅します**。丸石のセルは余った丸石も消します。
* それ以外のものは受け付けません。
* 待機中、セル1つにつき8 AE/tを消費します(設定の`infinityCellPowerDrain`)。

## レシピ

ストレージコンポーネントを材料7個で囲み、下にセルの筐体を置きます。水と溶岩にはバケツと<ItemLink id="fluid_cell_housing" />を、それ以外には
<ItemLink id="item_cell_housing" />を使います。価値の高い材料ほど、大きなコンポーネントが必要です。

| コンポーネント | 材料 |
| --- | --- |
| 1k | 丸石、土、ネザーラック |
| 4k | 石、安山岩、閃緑岩、花崗岩、凝灰岩、深層岩の丸石、砂利、砂 |
| 16k | 水、赤い砂、粘土、玄武岩、ブラックストーン、エンドストーン |
| 64k | 方解石、ソウルサンド、苔ブロック、青色以外のすべての染料 |
| 256k | 溶岩、スカイストーン |
| 1M | 青色の染料、黒曜石 |
| 4M | Kivi(XyCraft World) |
| 16M | Ancient Stone(Allthemodium) |

KiviとAncient Stoneのセルは、そのMODが入っているときだけ存在します。

<Row>
  <RecipeFor id="infinity_cobblestone_cell" />
  <RecipeFor id="infinity_water_cell" />
  <RecipeFor id="infinity_obsidian_cell" />
</Row>
