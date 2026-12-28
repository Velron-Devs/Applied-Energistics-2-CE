---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Cartões de Melhoria
  icon: speed_card
  position: 410
categories:
- tools
item_ids:
- ae2:basic_card
- ae2:advanced_card
- ae2:redstone_card
- ae2:capacity_card
- ae2:void_card
- ae2:fuzzy_card
- ae2:speed_card
- ae2:inverter_card
- ae2:crafting_card
- ae2:equal_distribution_card
- ae2:energy_card
- ae2:greater_energy_card
---

# Cartões de Melhoria

<Row>
  <ItemImage id="redstone_card" scale="2" />

  <ItemImage id="capacity_card" scale="2" />

  <ItemImage id="void_card" scale="2" />

  <ItemImage id="fuzzy_card" scale="2" />

  <ItemImage id="speed_card" scale="2" />

  <ItemImage id="inverter_card" scale="2" />

  <ItemImage id="crafting_card" scale="2" />

  <ItemImage id="equal_distribution_card" scale="2" />

  <ItemImage id="energy_card" scale="2" />

  <ItemImage id="greater_energy_card" scale="2" />
</Row>

Cartões de melhoria mudam o comportamento dos [dispositivos](../ae2-mechanics/devices.md) e máquinas do AE2, aumentando
a velocidade, melhorando a capacidade de filtro, permitindo o controle por redstone etc.

## Componentes dos Cartões

<Row>
  <ItemImage id="basic_card" scale="2" />

  <ItemImage id="advanced_card" scale="2" />
</Row>

Os cartões são fabricados a partir de um cartão básico ou de um cartão avançado

<Row>
  <RecipeFor id="basic_card" />

  <RecipeFor id="advanced_card" />
</Row>

## Cartão de Redstone

<ItemImage id="redstone_card" scale="2" />

Cartões de redstone adicionam controle por redstone, com um botão na interface do dispositivo para alternar entre várias
condições de redstone.

<RecipeFor id="redstone_card" />

## Cartão de Capacidade

<ItemImage id="capacity_card" scale="2" />

Cartões de capacidade aumentam a quantidade de espaços de filtro dos pontos de importação, exportação e armazenamento, e
também dos planos de formação.

<RecipeFor id="capacity_card" />

## Cartão de Destruição de Sobras

<ItemImage id="void_card" scale="2" />

Cartões de destruição de sobras podem ser aplicados a [células de armazenamento](storage_cells.md) em uma
<ItemLink id="cell_workbench" /> e apagam os itens que chegam se a célula estiver cheia. (não deixe de
[particionar](cell_workbench.md) suas células!) Combinado com um cartão de distribuição igualitária, os itens são
destruídos se a parte da célula reservada àquele item estiver cheia, mesmo que as partes de outros itens estejam vazias.

<RecipeFor id="void_card" />

## Cartão de Imprecisão

<ItemImage id="fuzzy_card" scale="2" />

Cartões de imprecisão permitem que dispositivos e ferramentas com filtros filtrem por nível de dano e/ou ignorem o NBT
dos itens. Assim, você pode exportar todos os machados de ferro, não importa o nível de dano e os encantamentos, ou
exportar apenas espadas de diamante danificadas, e não as totalmente reparadas.

Abaixo está um exemplo de como funcionam os modos de comparação imprecisa por dano: à esquerda está a configuração do
ponto e, no topo, o item comparado.

| 25% | Picareta 10% Danificada | Picareta 30% Danificada | Picareta 80% Danificada | Picareta Totalmente Reparada |
| ---------------------- | ------------------- | ------------------- | ------------------- | ------------------- |
| Picareta Quase Quebrada | ✅ | \*\*\*\* | \*\*\*\* | \*\*\*\* |
| Picareta Completamente Reparada | \*\*\*\* | ✅ | ✅ | ✅ |

| 50% | Picareta 10% Danificada | Picareta 30% Danificada | Picareta 80% Danificada | Picareta Totalmente Reparada |
| ---------------------- | ------------------- | ------------------- | ------------------- | ------------------- |
| Picareta Quase Quebrada | ✅ | ✅ | \*\*\*\* | \*\*\*\* |
| Picareta Completamente Reparada | \*\*\*\* | \*\*\*\* | ✅ | ✅ |

| 75% | Picareta 10% Danificada | Picareta 30% Danificada | Picareta 80% Danificada | Picareta Totalmente Reparada |
| ---------------------- | ------------------- | ------------------- | ------------------- | ------------------- |
| Picareta Quase Quebrada | ✅ | ✅ | \*\*\*\* | \*\*\*\* |
| Picareta Completamente Reparada | \*\*\*\* | | ✅ | ✅ |

| 99% | Picareta 10% Danificada | Picareta 30% Danificada | Picareta 80% Danificada | Picareta Totalmente Reparada |
| ---------------------- | ------------------- | ------------------- | ------------------- | ------------------- |
| Picareta Quase Quebrada | ✅ | ✅ | ✅ | \*\*\*\* |
| Picareta Completamente Reparada | \*\*\*\* | \*\*\*\* | \*\*\*\* | ✅ |

| Ignorar | Picareta 10% Danificada | Picareta 30% Danificada | Picareta 80% Danificada | Picareta Totalmente Reparada |
| ---------------------- | ------------------- | ------------------- | ------------------- | ------------------- |
| Picareta Quase Quebrada | ✅ | ✅ | ✅ | **✅** |
| Picareta Completamente Reparada | **✅** | **✅** | **✅** | ✅ |

<RecipeFor id="fuzzy_card" />

## Cartão de Aceleração

<ItemImage id="speed_card" scale="2" />

Os cartões de aceleração deixam tudo mais rápido: os pontos de importação e de exportação movem mais itens por operação,
e os inscritores e montadores trabalham mais rápido.

<RecipeFor id="speed_card" />

## Cartão Inversor

<ItemImage id="inverter_card" scale="2" />

Cartões inversores mudam os filtros de dispositivos e ferramentas de lista de permissão para lista de bloqueio.

<RecipeFor id="inverter_card" />

## Cartão de Fabricação

<ItemImage id="crafting_card" scale="2" />

Cartões de fabricação permitem que o dispositivo envie requisições ao seu sistema de [fabricação
automática](../ae2-mechanics/autocrafting.md) para obter os itens que deseja.

<RecipeFor id="crafting_card" />

## Cartão de Distribuição Igualitária

<ItemImage id="equal_distribution_card" scale="2" />

Os cartões de distribuição igualitária podem ser aplicados a [células de armazenamento](storage_cells.md) em uma
<ItemLink id="cell_workbench" /> e dividem a célula em seções de mesmo tamanho com base no que o cartão está
[particionado](cell_workbench.md). Isso impede que um único tipo de item encha a célula toda.

<RecipeFor id="equal_distribution_card" />

## Cartão de Energia

<ItemImage id="energy_card" scale="2" />

Cartões de energia adicionam mais armazenamento de energia a certas ferramentas, como terminais portáteis, e tornam a
<ItemLink id="vibration_chamber" /> mais eficiente.

<RecipeFor id="energy_card" />

## Greater Energy Card

<ItemImage id="greater_energy_card" scale="2" />

Um cartão de energia maior adiciona tanto armazenamento de energia quanto 8 cartões de energia. Ele vai nas mesmas
ferramentas e células portáteis, mas não na <ItemLink id="vibration_chamber" />.

<RecipeFor id="greater_energy_card" />
