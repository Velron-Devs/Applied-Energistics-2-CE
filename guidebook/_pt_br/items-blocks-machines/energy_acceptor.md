---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Aceitador de Energia
  icon: energy_acceptor
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:energy_acceptor
- ae2:cable_energy_acceptor
---

# O Aceitador de Energia

<Row gap="20">
<BlockImage id="energy_acceptor" scale="8" /> 

<GameScene zoom="8" background="transparent">
  <ImportStructure src="../assets/blocks/cable_energy_acceptor.snbt" />
</GameScene>
</Row>

O aceitador de energia converte formas comuns de energia de outros mods de tecnologia na forma de
[energia](../ae2-mechanics/energy.md) interna do AE2, o AE. Embora o <ItemLink id="controller" /> também possa fazer
isso, as faces do controlador são valiosas, então muitas vezes é melhor usar um aceitador de energia.

As proporções de conversão da Forge Energy e da Techreborn Energy são

*   2 FE = 1 AE (Forge)
*   1 E = 2 AE (Fabric)

A velocidade da conversão depende totalmente de quanto AE sua rede consegue armazenar, por motivos explicados [nesta
página](../ae2-mechanics/energy.md).

## Variantes

Os aceitadores de energia vêm em 2 variantes: normal e plana/[subparte](../ae2-mechanics/cable-subparts.md). Isso
permite deixar algumas montagens mais compactas.

Os aceitadores de energia podem ser convertidos entre normal e plano em uma grade de fabricação.

## Receita

<RecipeFor id="energy_acceptor" />

<RecipeFor id="cable_energy_acceptor" />