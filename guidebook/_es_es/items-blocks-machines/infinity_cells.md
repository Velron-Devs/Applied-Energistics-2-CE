---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Celdas infinitas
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

# Celdas ME infinitas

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

Una celda infinita suministra **un único contenido fijo** sin límite. No guarda nada y nunca se agota. Se coloca en una
<ItemLink id="drive" /> o en un <ItemLink id="chest" /> como cualquier otra celda de almacenamiento.

* La red ve 2.147.483.647 unidades del contenido y sacarlo nunca lo gasta.
* Lo que se inserte en la red de ese mismo contenido va a la celda, aunque haya sitio en otras, y se
  **destruye**. Una celda de adoquín también elimina el adoquín que te sobre.
* La celda rechaza todo lo demás.
* Cada celda consume 8 AE/t en reposo (`infinityCellPowerDrain` en la configuración).

## Receta

Siete unidades del material alrededor de un componente de almacenamiento, con una carcasa de celda debajo. El agua y la
lava usan cubos y una <ItemLink id="fluid_cell_housing" />; el resto usa una <ItemLink id="item_cell_housing" />. Cuanto
más valioso es el material, más grande es el componente.

| Componente | Materiales |
| --- | --- |
| 1k | Adoquín, tierra, netherrack |
| 4k | Piedra, andesita, diorita, granito, toba, pizarra profunda adoquinada, grava, arena |
| 16k | Agua, arena roja, arcilla, basalto, piedra negra, piedra del End |
| 64k | Calcita, arena de almas, bloque de musgo, todos los tintes menos el azul |
| 256k | Lava, piedra del cielo |
| 1M | Tinte azul, obsidiana |
| 4M | Kivi (XyCraft World) |
| 16M | Piedra antigua (Allthemodium) |

Las celdas de Kivi y de Piedra antigua solo existen con su mod instalado.

<Row>
  <RecipeFor id="infinity_cobblestone_cell" />
  <RecipeFor id="infinity_water_cell" />
  <RecipeFor id="infinity_obsidian_cell" />
</Row>
