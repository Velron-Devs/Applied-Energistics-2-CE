---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Infinity Cells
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

# ME Infinity Cells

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

An infinity cell supplies **one fixed content** without limit. It stores nothing and never runs out. It goes into an
<ItemLink id="drive" /> or an <ItemLink id="chest" /> like any other storage cell.

* The network sees 2,147,483,647 units of the content and extracting never uses any of it up.
* Anything of that same content inserted into the network goes into the cell, even if other cells have room, and is
  **destroyed**. A cobblestone cell also voids your spare cobblestone.
* The cell rejects everything else.
* Each cell drains 8 AE/t while idle (`infinityCellPowerDrain` in the config).

## Recipe

Seven of the material around a storage component, with a cell housing below. For water and lava, use buckets and a
<ItemLink id="fluid_cell_housing" />; everything else uses an <ItemLink id="item_cell_housing" />. The more valuable the
material, the larger the storage component.

| Component | Materials |
| --- | --- |
| 1k | Cobblestone, dirt, netherrack |
| 4k | Stone, andesite, diorite, granite, tuff, cobbled deepslate, gravel, sand |
| 16k | Water, red sand, clay, basalt, blackstone, end stone |
| 64k | Calcite, soul sand, moss block, every dye except blue |
| 256k | Lava, sky stone |
| 1M | Blue dye, obsidian |
| 4M | Kivi (XyCraft World) |
| 16M | Ancient stone (Allthemodium) |

The Kivi and Ancient Stone cells only exist with their mod installed.

<Row>
  <RecipeFor id="infinity_cobblestone_cell" />
  <RecipeFor id="infinity_water_cell" />
  <RecipeFor id="infinity_obsidian_cell" />
</Row>
