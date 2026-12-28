---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Carregador
  icon: charger
  position: 310
categories:
- machines
item_ids:
- ae2:charger
---

# O Carregador

<BlockImage id="charger" scale="8" />

O Carregador permite carregar ferramentas compatíveis e <ItemLink id="certus_quartz_crystal" />.

A energia pode ser fornecida por cima ou por baixo, seja pelos [cabos](cables.md) do AE2, seja por cabos de energia de
outros mods. Ele aceita tanto a energia do AE2 (AE) quanto a Forge Energy (FE). Os itens podem ser inseridos ou
removidos de qualquer lado. Apenas os resultados podem ser retirados, então não é preciso usar filtros para evitar que
cristais de certus sejam retirados no lugar do certus carregado. Pode ser girado com uma
<ItemLink id="certus_quartz_wrench" /> para facilitar a automação.

Pode ser usado para criar <ItemLink id="charged_certus_quartz_crystal" /> a partir de
<ItemLink id="certus_quartz_crystal" />, e <ItemLink id="meteorite_compass" /> a partir de
<ItemLink id="minecraft:compass" />.

Para alimentá-lo manualmente, coloque uma <ItemLink id="crank" /> em cima ou embaixo e clique nela com o botão direito
até o item ficar carregado.

Também atua como estação de trabalho para o [Pesquisador de Fluix](fluix_researcher.md).

## Automação Simples

Por exemplo, a possibilidade de girar permite semiautomatizar os carregadores assim:

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/charger_hopper.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Receita

<RecipeFor id="charger" />
