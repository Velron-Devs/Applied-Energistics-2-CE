---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: P2Pトンネル
  icon: me_p2p_tunnel
  position: 210
categories:
- devices
item_ids:
- ae2:me_p2p_tunnel
- ae2:redstone_p2p_tunnel
- ae2:item_p2p_tunnel
- ae2:fluid_p2p_tunnel
- ae2:fe_p2p_tunnel
- ae2:light_p2p_tunnel
- ae2:mana_p2p_tunnel
- ae2:source_p2p_tunnel
- ae2:spell_p2p_tunnel
---

# ポイントツーポイントトンネル

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_tunnels.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

P2Pトンネルは、アイテム、流体、レッドストーン信号、電力、ライト、[チャンネル](../ae2-mechanics/channels.md)などを、ネットワークと直接やり取りすることなくネットワーク上で移動させる方法です。P2Pトンネルにはさまざまなバリエーションがありますが、それぞれ特定の種類のものだけを転送します。本質的には、遠く離れた2つのブロック面を直接接続するポータルのように機能します。これらは双方向ではなく、定義された入力と出力があります。

![ポータル](../assets/assemblies/p2p_portal.png)

例えば、アイテムP2Pに面したホッパーは、樽に直接接続されているかのように動作し、アイテムが流れます。

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_hopper_barrel.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

ただし、隣り合った2つの樽の間ではアイテムが転送されません。

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_barrel_barrel.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

レッドストーンP2Pのような他のバリエーションもあります。

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_redstone.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

そして、チャンネルを移動するME P2Pです。

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_channels.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## P2Pトンネルの種類と調整

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_tunnels.snbt" />
  <IsometricCamera yaw="180" pitch="90" />
</GameScene>

P2Pトンネルには多くの種類があります。ME P2Pトンネルのみ直接クラフト可能で、他のトンネルは特定のアイテムを使用して他のP2Pトンネルを右クリックすることで作成できます:
- ME P2Pトンネルは、任意の[ケーブル](../items-blocks-machines/cables.md)を右クリックすることで選択されます。
- レッドストーンP2Pトンネルは、さまざまなレッドストーンコンポーネントを右クリックすることで選択されます。
- アイテムP2Pトンネルは、チェストまたはホッパーを右クリックすることで選択されます。
- 流体P2Pトンネルは、バケツまたは瓶を右クリックすることで選択されます。
- エネルギーP2Pトンネルは、ほぼすべてのエネルギーを含むアイテムを右クリックすることで選択されます。
- ライトP2Pトンネルは、たいまつまたはグローストーンで右クリックすることで選択されます。
- Botania Revivedが導入されている場合、マナP2Pトンネルは花びらで右クリックすると選択できます。
- Ars Nouveauが導入されている場合、ソースP2Pトンネルと呪文P2Pトンネルは、ソースジェムまたは呪文書で右クリックすると選択できます。

トンネルの種類によっては、癖があるものもあります。たとえば、ME P2Pトンネルのチャンネルは他のME
P2Pトンネルを通過できず、エネルギーP2Pトンネルは、[エネルギー](../ae2-mechanics/energy.md)の消費量を増やすことで、トンネル自体を流れるFEに対して間接的に2.5%負担します。

プールは自分からマナを押し出さないため、マナP2Pトンネルの入力は、向いているプールからマナも取り出します。呪文P2Pトンネルの入力に当たった呪文は、出力の1つから飛び続けます。

## 最もよく使われるP2Pの形式

P2Pトンネルの最も一般的な使用例は、ME
P2Pトンネルを使用して[チャンネル](../ae2-mechanics/channels.md)トランスポートの密度を圧縮することです。高密度ケーブルの束の代わりに、1本の高密度ケーブルを使用して多数のチャンネルを伝送できます。

この例では、8つのME P2P入力がメインネットワークの<ItemLink id="controller" />から256チャンネル(8*32)を取得し、8つのME
P2P出力がそれらを別の場所に出力します。各P2Pトンネルの入力または出力が1つのチャンネルを占める様子を確認します。したがって、細いケーブルを通じて多数のチャンネルを伝送できます。また、P2Pトンネルは専用の[サブネットワーク](../ae2-mechanics/subnetworks.md)上にあるため、これを行うためにメインネットワークのチャンネルを消費することもありません。また、P2Pトンネルをコントローラに直接配置できる一方で、[高密度スマートケーブル](../items-blocks-machines/cables.md#スマートケーブル)を間に配置して、チャンネルをより簡単に視覚化できることにも注目してください。

<GameScene zoom="4" interactive={true}>
  <ImportStructure src="../assets/assemblies/p2p_compact_channels.snbt" />

  <BoxAnnotation color="#dddddd" min="1.3 1.3 6.3" max="2 2.7 6.7">
        クォーツファイバーはメインネットワークとP2Pサブネットワーク間でエネルギーを共有します。
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4.1 0 5.7" max="5 2.3 6.4">
        トンネル入力をコントローラーに直接接続することも、ケーブルで接続することもできます。
  </BoxAnnotation>

  <IsometricCamera yaw="225" pitch="30" />
</GameScene>

別の例([量子ブリッジ](quantum_bridge.md)での使用を含む)については、修正する気にならない以下のMSペイントの図を参照してください:

![P2Pと量子ブリッジ](../assets/diagrams/p2p_quantum_network.png)

## ネスト

ただし、これを使用して1本のケーブルで無限のチャンネルを送信することはできません。ME P2Pトンネルのチャンネルは別のME P2Pトンネルを通過しないため、再帰的にネストすることはできません。赤いケーブル上のME
P2Pトンネルの外側の層がオフラインになっていることを確認します。これはME P2Pトンネルにのみ適用され、他の種類のP2PトンネルはME
P2Pトンネルを通過できることに注意してください。レッドストーンP2Pトンネルが正常に動作していることからもわかります。

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_nesting.snbt" />
  <IsometricCamera yaw="225" pitch="30" />
</GameScene>

## リンク

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_linking_frequency.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

P2Pトンネル接続の両端は、<ItemLink id="memory_card" />を使用してリンクできます。周波数はトンネルの背面に2x2の色の配列として表示されます。
- Shiftキーを押しながら右クリックすると、新しいP2Pリンク周波数が生成されます。
- 右クリックして設定、アップグレードカード、またはリンク周波数を貼り付けます。

Shiftキーを押しながら右クリックしたトンネルが入力となり、右クリックしたトンネルが出力となります。複数の出力を持つことはできますが、ME
P2Pトンネルでは、入力に流れるチャンネルが出力間で分割されるため、チャンネルを複製することはできません。

## レシピ

<RecipeFor id="me_p2p_tunnel" />