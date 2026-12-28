---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Ponto de Importação
  icon: import_bus
  position: 220
categories:
- devices
item_ids:
- ae2:import_bus
---

# O Ponto de Importação

<GameScene zoom="8" background="transparent">
<ImportStructure src="../assets/blocks/import_bus.snbt" />
</GameScene>

O ponto de importação retira itens e fluidos (e o que mais houver, dependendo dos complementos) do inventário em que
está encostado e os coloca no [armazenamento da rede](../ae2-mechanics/import-export-storage.md).

Para reduzir o lag, se o ponto de importação não importou nada recentemente, ele entra em uma espécie de "modo de
suspensão", em que funciona devagar. Quando consegue importar algo, ele desperta e acelera até a velocidade máxima (4
operações por segundo).

Eles são [subpartes de cabos](../ae2-mechanics/cable-subparts.md).

## Filtro

Por padrão, o ponto importa qualquer coisa a que tiver acesso. Itens colocados nos espaços de filtro dele funcionam como
lista de permissão, e só esses itens específicos são importados.

Itens e fluidos podem ser arrastados do JEI/REI para os espaços, mesmo que você não tenha nenhum deles.

Clique com o botão direito com um recipiente de fluido (como um balde ou tanque de fluido) para definir esse fluido como
filtro, em vez do item balde ou tanque.

## Melhorias

O ponto de importação aceita as seguintes [melhorias](upgrade_cards.md):

*   <ItemLink id="capacity_card" /> aumenta a quantidade de espaços de filtro
*   <ItemLink id="speed_card" /> aumenta a quantidade de coisas movidas por operação
*   <ItemLink id="fuzzy_card" /> permite que o ponto filtre por nível de dano e/ou ignore o NBT dos itens
*   <ItemLink id="inverter_card" /> muda o filtro de lista de permissão para lista de bloqueio
*   <ItemLink id="redstone_card" /> adiciona controle por redstone, permitindo funcionar com sinal alto, com sinal baixo
    ou uma vez por pulso

## Velocidades

| Cartões de Aceleração | Itens Movidos por Operação |
|:-------------------|:--------------------------|
| 0 | 1 |
| 1 | 8 |
| 2 | 32 |
| 3 | 64 |
| 4 | 96 |

## Receita

<RecipeFor id="import_bus" />
