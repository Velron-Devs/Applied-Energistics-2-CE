---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Células Infinitas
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

# Células ME Infinitas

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

Uma célula infinita fornece **um único conteúdo fixo** sem limite. Ela não guarda nada e nunca acaba. Coloque-a em um
<ItemLink id="drive" /> ou em um <ItemLink id="chest" />, como qualquer outra célula de armazenamento.

* A rede vê 2.147.483.647 unidades do conteúdo, e retirá-lo nunca o gasta.
* O que for inserido na rede desse mesmo conteúdo vai para a célula, mesmo que haja espaço em outras, e é **destruído**.
  Uma célula de pedregulho também elimina o pedregulho que sobrar.
* A célula recusa todo o resto.
* Cada célula consome 8 AE/t em repouso (`infinityCellPowerDrain` na configuração).

## Receita

Sete unidades do material ao redor de um componente de armazenamento, com uma carcaça de célula embaixo. A água e a lava
usam baldes e uma <ItemLink id="fluid_cell_housing" />; o resto usa uma <ItemLink id="item_cell_housing" />. Quanto mais
valioso o material, maior o componente.

| Componente | Materiais |
| --- | --- |
| 1k | Pedregulho, terra, Netherrack |
| 4k | Pedra, andesito, diorito, granito, tufo, pedregulho de ardósia, cascalho, areia |
| 16k | Água, areia vermelha, argila, basalto, rocha-negra, pedra do End |
| 64k | Calcita, areia das almas, bloco de musgo, todos os corantes menos o azul |
| 256k | Lava, Pedra do Céu |
| 1M | Corante azul, obsidiana |
| 4M | Kivi (XyCraft World) |
| 16M | Ancient Stone (Allthemodium) |

As células de Kivi e de Ancient Stone só existem com o mod correspondente instalado.

<Row>
  <RecipeFor id="infinity_cobblestone_cell" />
  <RecipeFor id="infinity_water_cell" />
  <RecipeFor id="infinity_obsidian_cell" />
</Row>
