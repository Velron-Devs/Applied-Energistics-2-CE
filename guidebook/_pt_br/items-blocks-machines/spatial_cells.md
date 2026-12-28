---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Células Espaciais
  icon: spatial_storage_cell_128
  position: 410
categories:
- tools
item_ids:
- ae2:spatial_storage_cell_2
- ae2:spatial_storage_cell_16
- ae2:spatial_storage_cell_128
- ae2:spatial_cell_component_2
- ae2:spatial_cell_component_16
- ae2:spatial_cell_component_128
---

# Células de Armazenamento Espacial

  <Row>
    <ItemImage id="spatial_storage_cell_2" scale="4" />

    <ItemImage id="spatial_storage_cell_16" scale="4" />

    <ItemImage id="spatial_storage_cell_128" scale="4" />
  </Row>

As células de armazenamento espacial são usadas para [armazenar volumes físicos do
espaço](../ae2-mechanics/spatial-io.md). Elas são usadas em um <ItemLink id="spatial_io_port" />.

Diferente das [Células de Armazenamento](../items-blocks-machines/storage_cells.md), as células espaciais não podem ser
reformatadas.

Repetindo: **VOCÊ NÃO PODE RESETAR, REFORMATAR NEM REDIMENSIONAR UMA CÉLULA ESPACIAL DEPOIS QUE ELA FOI USADA.** Faça
uma nova célula se quiser usar dimensões diferentes.


## Receitas

  <Row>
    <Recipe id="network/cells/spatial_storage_cell_2_cubed_storage" />

    <Recipe id="network/cells/spatial_storage_cell_16_cubed_storage" />

    <Recipe id="network/cells/spatial_storage_cell_128_cubed_storage" />
  </Row>

# Cápsulas

As células podem ser feitas com um componente espacial e uma cápsula, ou com a receita da cápsula em volta de um
componente espacial:

<Row>
  <Recipe id="network/cells/spatial_storage_cell_2_cubed" />

  <Recipe id="network/cells/spatial_storage_cell_2_cubed_storage" />
</Row>

As cápsulas sozinhas são fabricadas assim:

  <RecipeFor id="item_cell_housing" />

# Componentes Espaciais

Componentes espaciais são o núcleo das células de armazenamento espacial. Cada nível aumenta em um fator de 8 as
dimensões do volume que pode ser armazenado.

  <Row>
    <RecipeFor id="spatial_cell_component_2" />

    <RecipeFor id="spatial_cell_component_16" />

    <RecipeFor id="spatial_cell_component_128" />
  </Row>