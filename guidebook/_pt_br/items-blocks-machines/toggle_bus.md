---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Ponto Interruptor
  icon: toggle_bus
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:toggle_bus
- ae2:inverted_toggle_bus
---

# O Ponto Interruptor

<GameScene zoom="8" background="transparent">
<ImportStructure src="../assets/assemblies/toggle_bus.snbt" />
<IsometricCamera yaw="195" pitch="30" />
</GameScene>

Um ponto que funciona de forma parecida com <ItemLink id="fluix_glass_cable" /> ou outros cabos, mas que permite ligar e
desligar a conexão por redstone. Isso permite cortar uma parte de uma [Rede
ME](../ae2-mechanics/me-network-connections.md).

Enquanto a peça habilita a conexão ao receber um sinal de redstone, o <ItemLink id="inverted_toggle_bus" /> faz o
contrário e desativa a conexão.

Vale notar que alternar esses pontos pode fazer a rede reiniciar e recalcular os dispositivos conectados.

Eles são [subpartes de cabos](../ae2-mechanics/cable-subparts.md).

## Receitas

<RecipeFor id="toggle_bus" />

<RecipeFor id="inverted_toggle_bus" />
