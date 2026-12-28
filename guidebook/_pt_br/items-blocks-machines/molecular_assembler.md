---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Montador Molecular
  icon: molecular_assembler
  position: 310
categories:
- machines
item_ids:
- ae2:molecular_assembler
- ae2:mega_molecular_assembler
---

# O Montador Molecular

<BlockImage id="molecular_assembler" scale="8" />

O montador molecular recebe itens e executa a operação definida por um <ItemLink id="pattern_provider" /> adjacente, ou
pelo <ItemLink id="crafting_pattern" />, <ItemLink id="smithing_table_pattern" /> ou
<ItemLink id="stonecutting_pattern" /> inserido, e então envia o resultado para os inventários adjacentes.

Este montador tem um padrão de fabricação que especifica a receita 1 tronco de carvalho = 4 tábuas de carvalho. Quando
troncos de carvalho entram pelo funil de cima, o montador fabrica e cospe tábuas de carvalho no funil de baixo.

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/standalone_assembler.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## O Uso Principal do Montador Molecular

No entanto, o principal uso dele é ao lado de um <ItemLink id="pattern_provider" />. Os provedores de padrões têm um
comportamento especial neste caso, e enviam aos montadores adjacentes informações sobre o padrão em questão junto com os
ingredientes. Como os montadores ejetam automaticamente o resultado das fabricações nos inventários adjacentes (e,
portanto, nos espaços de retorno do provedor de padrões), um montador em um provedor de padrões é tudo o que você
precisa para automatizar padrões de fabricação.

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/assembler_tower.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Melhorias

O Montador Molecular aceita as seguintes [melhorias](upgrade_cards.md):

*   <ItemLink id="speed_card" />

## Receita

<RecipeFor id="molecular_assembler" />

## Observação

O Optifine quebra a função de "enviar para inventários adjacentes", então a maioria das montagens de fabricação com
montadores não funciona.

# O MEGA Molecular Assembler

<BlockImage id="mega_molecular_assembler" scale="6" />

Faz 4 trabalhos ao mesmo tempo. Ele só os recebe de <ItemLink id="pattern_provider" /> e não tem espaço para um padrão.
Os cartões de aceleração nele valem para todos os trabalhos.

<RecipeFor id="mega_molecular_assembler" />
