---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Ponto de Exportação
  icon: export_bus
  position: 220
categories:
- devices
item_ids:
- ae2:export_bus
---

# O Ponto de Exportação

<GameScene zoom="8" background="transparent">
<ImportStructure src="../assets/blocks/export_bus.snbt" />
</GameScene>

O ponto de exportação retira itens e fluidos (e o que mais houver, dependendo dos complementos) do [armazenamento da
rede](../ae2-mechanics/import-export-storage.md) e os coloca no inventário em que está encostado.

Para reduzir o lag, se o ponto de exportação não exportou nada recentemente, ele entra em uma espécie de "modo de
suspensão", em que funciona devagar. Quando consegue exportar algo, ele desperta e acelera até a velocidade máxima (4
operações por segundo).

Eles são [subpartes de cabos](../ae2-mechanics/cable-subparts.md).

## Filtro

Por padrão, o ponto não exporta nada. Itens inseridos nos espaços de filtro funcionam como uma lista de permissão,
deixando que esses itens específicos sejam exportados.

Itens e fluidos podem ser arrastados do JEI/REI para os espaços, mesmo que você não tenha nenhum deles.

Clique com o botão direito com um recipiente de fluido (como um balde ou tanque de fluido) para definir esse fluido como
filtro, em vez do item balde ou tanque.

## Melhorias

O ponto de importação aceita as seguintes [melhorias](upgrade_cards.md):

*   O <ItemLink id="capacity_card" /> aumenta o número de espaços de filtro e mostra uma configuração da ordem em que os
    itens filtrados são exportados.
*   <ItemLink id="speed_card" /> aumenta a quantidade de coisas movidas por operação
*   <ItemLink id="fuzzy_card" /> permite que o ponto filtre por nível de dano e/ou ignore o NBT dos itens
*   <ItemLink id="crafting_card" /> permite que o ponto envie requisições ao seu sistema de [fabricação
    automática](../ae2-mechanics/autocrafting.md) para obter os itens que deseja. Pode ser configurado para puxar os
    itens do armazenamento quando possível, ou para sempre fazer uma requisição para fabricar um item novo.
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
