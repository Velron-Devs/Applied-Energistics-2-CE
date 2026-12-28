---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: 量子ブリッジ
  icon: quantum_ring
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:quantum_link
- ae2:quantum_ring
---

# 量子ネットワークブリッジ

![形成された量子ネットワークブリッジ](../assets/diagrams/quantum_bridge_demonstration.png)

量子ネットワークブリッジは、[ネットワーク](../ae2-mechanics/me-network-connections.md)を無限の距離、さらにはディメンション間にまで拡張できます。ケーブルが各面にどのように接続されているかに関係なく、合計32チャンネルを伝送でき、本質的にはワイヤレス[高密度ケーブル](cables.md#高密度ケーブル)のように機能します。

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/quantum_bridge_internal_structure_1.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/quantum_bridge_internal_structure_2.snbt" />

  <BoxAnnotation color="#33dd33" min="1 1 1" max="6 2 3">
        2つのエンドポイント間の仮想ケーブル
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

なお、**両側がゲームに読み込まれている必要がある**ため、両側が遠く離れている場合は<ItemLink id="spatial_anchor" />などのチャンクローダーを使う必要があります。

# 量子リング

<BlockImage id="quantum_ring" scale="8" />

これらのブロックを8つ、<ItemLink id="quantum_link" />の周りに配置すると、量子ネットワークブリッジが作成されます。<ItemLink id="quantum_link" />に隣接する4つの<ItemLink id="quantum_ring" />ブロックのみがネットワーク接続を受け入れます。4つのコーナーブロックはケーブルに接続できません。

## レシピ

<RecipeFor id="quantum_ring" />

# 量子リンク室

<BlockImage id="quantum_link" scale="8" />

<ItemLink id="quantum_ring" />で囲まれたこれらのブロックの1つにより、量子ネットワークブリッジが作成されます。このブロックはケーブルに接続せず、フルブリッジが作成されたネットワークの一部としてのみ登録されます。

このブロックのインベントリには、<ItemLink id="quantum_entangled_singularity" />を1つだけ保持でき、自動化でアクセスできます。

## レシピ

<RecipeFor id="quantum_link" />
