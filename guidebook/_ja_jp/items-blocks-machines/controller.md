---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: コントローラー
  icon: controller
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:controller
---

# コントローラー

<BlockImage id="controller" p:state="online" scale="8" />

コントローラーは、[MEネットワーク](../ae2-mechanics/me-network-connections.md)のルーティングハブです。これがないと、ネットワークは「アドホック」となり、チャンネルを使用する[デバイス](../ae2-mechanics/devices.md)は合計で最大8個しか持てなくなります。

1つの[MEネットワーク](../ae2-mechanics/me-network-connections.md)に2つのコントローラーを配置することはできません。

コントローラーは、面ごとに32個の[チャンネル](../ae2-mechanics/channels.md)を提供します。

コントローラーが機能するには、コントローラーブロックごとに6 AE/tが必要です。各コントローラーブロックは8000
AEを保存できるため、大規模なネットワークでは追加のエネルギーストレージが必要になる場合があります。詳細については[エネルギー](../ae2-mechanics/energy.md)を参照してください。

マルチブロックコントローラーは、かなり自由な形で構築できます。

<GameScene zoom="2" background="transparent">
  <ImportStructure src="../assets/assemblies/controllers.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

ただし、従わなければならないルールがいくつかあります:

1.  [MEネットワーク](../ae2-mechanics/me-network-connections.md)上のすべてのコントローラーブロックを接続する必要があります。そうでない場合、ブロックは赤色に変わります。
2.  コントローラーのサイズは7x7x7以内である必要があります。それ以外の場合は赤色になります。
3.  コントローラーは、最大1つの軸に2つの隣接するブロックを持つことができます。ブロックがこのルールに違反すると、無効になり、赤色に変わります。

<GameScene zoom="2" background="transparent">
  <ImportStructure src="../assets/assemblies/controller_rules.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

すべてのルールに従って電力が供給されている限り、コントローラーは光り、色が切り替わります。

コントローラーを右クリックすると、<ItemLink id="network_tool" />と同じGUIが表示されます。

## レシピ

<RecipeFor id="controller" />
