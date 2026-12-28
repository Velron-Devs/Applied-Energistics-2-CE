---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Fachadas
  icon: facade
  icon_components:
    "ae2:facade_item": "minecraft:stone"
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:facade
---

# Fachadas

Fachadas podem ser usadas para deixar a sua base com um visual mais limpo. Elas podem cobrir os dois tamanhos de cabo e
podem ser feitas de muitos tipos de bloco.

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/facades_1.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Embora as fachadas possam cobrir todos os lados de um cabo, as [subpartes](../ae2-mechanics/cable-subparts.md) e as
conexões dos cabos ainda podem atravessá-las.

<GameScene zoom="6"  interactive={true}>
  <ImportStructure src="../assets/assemblies/facades_2.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Use-as com criatividade para melhorar a estética da sua base ou para fazer blocos com texturas diferentes em cada lado.

<GameScene zoom="4" interactive={true}>
  <ImportStructure src="../assets/assemblies/facades_3.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Escondendo fachadas

As fachadas ficam escondidas enquanto você segura uma <a href="network_tool.md">ferramenta de rede</a> em qualquer uma
das mãos.

Você pode interagir com blocos atrás de fachadas ocultas sem ter que remover as fachadas primeiro.

## Receita

Coloque o bloco cuja textura você quer no meio de 4 unidades de <ItemLink id="cable_anchor" />.

![Receita de fachada](../assets/diagrams/facade_recipe.png)
