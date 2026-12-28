---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Acelerador de Crescimento
  icon: growth_accelerator
  position: 310
categories:
- machines
item_ids:
- ae2:growth_accelerator
---

# O Acelerador de Crescimento

<BlockImage id="growth_accelerator" p:powered="true" scale="8"/>

O Acelerador de Crescimento acelera enormemente [o crescimento de](../ae2-mechanics/certus-growth.md) certus ou ametista
quando colocado ao lado da drusa.

Curiosamente, ele *também* pode acelerar o crescimento de várias plantas.

Ele faz isso aplicando "ticks aleatórios" aos blocos adjacentes, além dos ticks aleatórios que acontecem naturalmente.
Em teoria, isso significa que 1 acelerador deve fazer as coisas crescerem ~90x mais rápido que o normal, e os efeitos se
somam.

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/growth_accelerator.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

A energia pode ser fornecida por cima ou por baixo, seja pelos [cabos](cables.md) do AE2, seja por cabos de energia de
outros mods. Ele aceita tanto a energia do AE2 (AE) quanto a Forge Energy (FE).

Para alimentá-lo manualmente, coloque uma <ItemLink id="crank" /> em cima ou embaixo e clique nela com o botão direito.

A parte de cima e a de baixo podem ser identificadas pelos detalhes rosa de fluix nelas.

<GameScene zoom="6" background="transparent">
<ImportStructure src="../assets/assemblies/accelerator_connections.snbt" />
<IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Receita

<RecipeFor id="growth_accelerator" />
