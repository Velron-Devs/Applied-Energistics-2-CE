---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Células de Armazenamento
  icon: item_storage_cell_1k
  position: 410
categories:
- tools
item_ids:
- ae2:item_cell_housing
- ae2:fluid_cell_housing
- ae2:cell_component_1k
- ae2:cell_component_4k
- ae2:cell_component_16k
- ae2:cell_component_64k
- ae2:cell_component_256k
- ae2:item_storage_cell_1k
- ae2:item_storage_cell_4k
- ae2:item_storage_cell_16k
- ae2:item_storage_cell_64k
- ae2:item_storage_cell_256k
- ae2:fluid_storage_cell_1k
- ae2:fluid_storage_cell_4k
- ae2:fluid_storage_cell_16k
- ae2:fluid_storage_cell_64k
- ae2:fluid_storage_cell_256k
---

# Células de Armazenamento

<Column>
  <Row>
    <ItemImage id="item_storage_cell_1k" scale="4" />

    <ItemImage id="item_storage_cell_4k" scale="4" />

    <ItemImage id="item_storage_cell_16k" scale="4" />

    <ItemImage id="item_storage_cell_64k" scale="4" />

    <ItemImage id="item_storage_cell_256k" scale="4" />
  </Row>

  <Row>
    <ItemImage id="fluid_storage_cell_1k" scale="4" />

    <ItemImage id="fluid_storage_cell_4k" scale="4" />

    <ItemImage id="fluid_storage_cell_16k" scale="4" />

    <ItemImage id="fluid_storage_cell_64k" scale="4" />

    <ItemImage id="fluid_storage_cell_256k" scale="4" />
  </Row>
</Column>

As células de armazenamento são um dos principais métodos de armazenamento no Applied Energistics. Elas vão em um
<ItemLink id="drive" /> ou em um <ItemLink id="chest" />.

Veja [Bytes e Tipos](../ae2-mechanics/bytes-and-types.md) para uma explicação das suas capacidades em bytes e tipos.

Se a célula estiver vazia, o componente de armazenamento pode ser removido da cápsula usando shift + botão direito com a
célula na mão.

<Row>
    <Recipe id="upgrade/item_storage_cell_1k_to_4k" />

    Você pode melhorar as células de armazenamento para níveis superiores combinando-as com componentes de armazenamento
    de nível mais alto em uma grade de fabricação. Seu conteúdo será mantido e o componente de nível inferior será
    devolvido.
</Row>

## Capacidade de Armazenamento com Quantidades de Tipos Variadas

O [custo inicial dos tipos](../ae2-mechanics/bytes-and-types.md) é tal que uma célula com 1 tipo pode guardar 2x o que
guarda uma célula com todos os 63 tipos em uso.

| Célula | Capacidade Total da Célula Com 1 Tipo Em Uso | Capacidade Total da Célula Com 63 Tipos Em Uso |
| ---------------------------------------- | ----------------------------------------: | ------------------------------------------: |
| <ItemLink id="item_storage_cell_1k" /> | 8,128 | 4,160 |
| <ItemLink id="item_storage_cell_4k" /> | 32,512 | 16,640 |
| <ItemLink id="item_storage_cell_16k" /> | 130,048 | 66,560 |
| <ItemLink id="item_storage_cell_64k" /> | 520,192 | 266,240 |
| <ItemLink id="item_storage_cell_256k" /> | 2,080,768 | 1,064,960 |


## Particionando

As células podem ser filtradas para aceitar apenas certos itens, assim como o <ItemLink id="storage_bus" /> pode ser
filtrado. Isso é feito em uma <ItemLink id="cell_workbench" />.

Você pode arrastar itens do JEI/REI para os espaços, mesmo que não tenha nenhum deles.

## Melhorias

As células de armazenamento aceitam as seguintes [melhorias](upgrade_cards.md), inseridas por meio de uma
<ItemLink id="cell_workbench" />:

*   <ItemLink id="fuzzy_card" /> (não disponível em células de fluidos) permite que a célula seja particionada por nível
    de dano e/ou ignore o NBT dos itens
*   <ItemLink id="inverter_card" /> muda o filtro de lista de permissão para lista de bloqueio
*   <ItemLink id="equal_distribution_card" /> reserva a mesma quantidade de bytes da célula para cada tipo, para que um
    único tipo não encha a célula inteira
*   <ItemLink id="void_card" /> destrói os itens inseridos se a célula estiver cheia (ou o espaço reservado para aquele
    tipo específico, no caso de um cartão de distribuição igualitária), útil para impedir que as fazendas entupam. Não
    se esqueça de particionar isto!
*   As células portáteis aceitam <ItemLink id="energy_card" /> para aumentar a capacidade da bateria

## Coloração

As células portáteis de itens e de fluidos podem ser coloridas como a armadura de couro, fabricando-as junto com
corantes.

# Cápsulas

As células podem ser feitas com um componente de armazenamento e uma cápsula, ou com a receita da cápsula em volta de um
componente de armazenamento:

<Row>
  <Recipe id="network/cells/item_storage_cell_1k" />

  <Recipe id="network/cells/item_storage_cell_1k_storage" />
</Row>

As cápsulas sozinhas são fabricadas assim:

<Row>
  <RecipeFor id="item_cell_housing" />

  <RecipeFor id="fluid_cell_housing" />
</Row>

# Componentes de Armazenamento

Os componentes de armazenamento são o núcleo de todas as células do AE2 e determinam a capacidade delas. Cada nível
aumenta a capacidade em 4x e custa 3 do nível anterior.

<Column>
  <Row>
    <RecipeFor id="cell_component_1k" />

    <RecipeFor id="cell_component_4k" />

    <RecipeFor id="cell_component_16k" />
  </Row>

  <Row>
    <RecipeFor id="cell_component_64k" />

    <RecipeFor id="cell_component_256k" />
  </Row>
</Column>

# Células de Armazenamento de Itens

Células de armazenamento de itens podem conter até 63 tipos distintos de itens e estão disponíveis em todas as
capacidades padrão.

<Column>
  <Row>
    <Recipe id="network/cells/item_storage_cell_1k_storage" />

    <Recipe id="network/cells/item_storage_cell_4k_storage" />

    <Recipe id="network/cells/item_storage_cell_16k_storage" />
  </Row>

  <Row>
    <Recipe id="network/cells/item_storage_cell_64k_storage" />

    <Recipe id="network/cells/item_storage_cell_256k_storage" />
  </Row>
</Column>

## Armazenamento Portátil de Itens

Elas funcionam como um pequeno <ItemLink id="chest" /> no seu bolso, ou como um tipo de mochila. Elas podem ser
carregadas em um <ItemLink id="charger" />

Ao contrário das células de armazenamento comuns, estas *reduzem* a capacidade de tipos conforme a capacidade em bytes
aumenta, e têm metade da capacidade total em bytes.

Além dos cartões de melhoria que todas as células aceitam, estas também aceitam <ItemLink id="energy_card" /> para
melhorar suas baterias internas.

<Column>
  <Row>
    <RecipeFor id="portable_item_cell_1k" />

    <RecipeFor id="portable_item_cell_4k" />

    <RecipeFor id="portable_item_cell_16k" />
  </Row>

  <Row>
    <RecipeFor id="portable_item_cell_64k" />

    <RecipeFor id="portable_item_cell_256k" />
  </Row>
</Column>

# Células de Armazenamento de Fluidos

As células de armazenamento de fluidos podem conter até 5 tipos diferentes de fluidos e estão disponíveis em todas as
capacidades padrão.

<Column>
  <Row>
    <Recipe id="network/cells/fluid_storage_cell_1k_storage" />

    <Recipe id="network/cells/fluid_storage_cell_4k_storage" />

    <Recipe id="network/cells/fluid_storage_cell_16k_storage" />
  </Row>

  <Row>
    <Recipe id="network/cells/fluid_storage_cell_64k_storage" />

    <Recipe id="network/cells/fluid_storage_cell_256k_storage" />
  </Row>
</Column>

## Armazenamento Portátil de Fluidos

Elas funcionam como um pequeno <ItemLink id="chest" /> no seu bolso, ou como um tipo de mochila. Elas podem ser
carregadas em um <ItemLink id="charger" />

Ao contrário das células de armazenamento comuns, estas *reduzem* a capacidade de tipos conforme a capacidade em bytes
aumenta, e têm metade da capacidade total em bytes.

Além dos cartões de melhoria que todas as células aceitam, estas também aceitam <ItemLink id="energy_card" /> para
melhorar suas baterias internas.

<Column>
  <Row>
    <RecipeFor id="portable_fluid_cell_1k" />

    <RecipeFor id="portable_fluid_cell_4k" />

    <RecipeFor id="portable_fluid_cell_16k" />
  </Row>

  <Row>
    <RecipeFor id="portable_fluid_cell_64k" />

    <RecipeFor id="portable_fluid_cell_256k" />
  </Row>
</Column>

# Célula de Armazenamento Criativa

<Row>
  <ItemImage id="creative_storage_cell" scale="2" />
</Row>

Células criativas **não fornecem armazenamento infinito**. Em vez disso, elas funcionam como fontes e sumidouros
infinitos do item ou fluido para o qual você as [particionar](cell_workbench.md).
