---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: 外装
  icon: facade
  icon_components:
    "ae2:facade_item": "minecraft:stone"
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:facade
---

# 外装

外装を使うと、拠点の見た目をすっきりさせることができます。どちらの太さのケーブルも覆うことができ、さまざまな種類のブロックから作れます。

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/facades_1.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

外装はケーブルのすべての面を覆えますが、[サブパーツ](../ae2-mechanics/cable-subparts.md)とケーブルの接続部は外装から突き出ます。

<GameScene zoom="6"  interactive={true}>
  <ImportStructure src="../assets/assemblies/facades_2.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

これらを賢く活用して基地の美観を向上させたり、各面に異なるテクスチャを持つブロックを作成したりしましょう。

<GameScene zoom="4" interactive={true}>
  <ImportStructure src="../assets/assemblies/facades_3.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## 外装を隠す

どちらかの手に<a href="network_tool.md">ネットワークツール</a>を持っている間、外装は非表示になります。

最初に外装を削除しなくても、隠れた外装の背後にあるブロックと対話できます。

## レシピ

見た目を使いたいブロックを、4つの<ItemLink id="cable_anchor" />の中央に置きます。

![外装レシピ](../assets/diagrams/facade_recipe.png)
