---
navigation:
  parent: ae2-mechanics/ae2-mechanics-index.md
  title: ネットワーク接続
  icon: fluix_glass_cable
---

# ネットワーク接続

## 「ネットワーク」とはどういう意味ですか？

「ネットワーク」とは、[ケーブル](../items-blocks-machines/cables.md)やフルブロックマシンと[デバイス](../ae2-mechanics/devices.md)のように、[チャンネル](../ae2-mechanics/channels.md)を通過できるブロックによってリンクされた[デバイス](../ae2-mechanics/devices.md)のグループです。(<ItemLink id="charger" />、<ItemLink id="interface" />、<ItemLink id="drive" />など)技術的には、1本のケーブルがネットワークになります。

## デバイスの配置に関する余談

特定のネットワーク機能を持つ[デバイス](../ae2-mechanics/devices.md)の場合([ネットワークストレージ](../ae2-mechanics/import-export-storage.md)への送信と取得を行う<ItemLink id="interface" />、ネットワークストレージの内容を読み取る<ItemLink id="level_emitter" />、ネットワークストレージである<ItemLink id="drive" />など)デバイスの物理的な位置は関係ありません。

繰り返しますが、**デバイスの物理的な位置は関係ありません**。重要なのは、デバイスがネットワークに接続されていることだけ(もちろん、どのネットワークに接続されているか)です。

## ネットワーク接続

ネットワーク内で何が接続されているかを判断する簡単な方法は、<ItemLink id="network_tool" />を使用することです。ネットワーク上のすべてのコンポーネントが表示されるので、表示すべきでないコンポーネントが表示されたり、表示されるはずのコンポーネントが表示されなかったりする場合は、問題が発生しています。

例えば、これは2つの別々のネットワークです。

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/2_networks_1.snbt" />

  <BoxAnnotation color="#915dcd" min="0 0 0" max="1 2 2">
        ネットワーク1
  </BoxAnnotation>

<BoxAnnotation color="#5CA7CD" min="2 0 0" max="3 2 2">
        ネットワーク2
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

<ItemLink id="quartz_fiber" />はネットワーク接続を提供せずに[エネルギー](../ae2-mechanics/energy.md)を共有するため、これも2つの別々のネットワークです。

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/2_networks_2.snbt" />

  <BoxAnnotation color="#915dcd" min="0 0 0" max="1 2 2">
        ネットワーク1
  </BoxAnnotation>

  <BoxAnnotation color="#5CA7CD" min="1.3 0 0" max="3 2 2">
        ネットワーク2
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

ただし、これは2つの別々のネットワークではなく、単なる1つのネットワークです。[量子ブリッジ](../items-blocks-machines/quantum_bridge.md)は、ワイヤレスの[高密度ケーブル](../items-blocks-machines/cables.md#高密度ケーブル)のように動作するため、両端は同じネットワーク上にあります。

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/actually_1_network.snbt" />

  <BoxAnnotation color="#915dcd" min="0 0 0" max="7 3 3">
        全1ネットワーク
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

これも1つのネットワークです。[ケーブル](../items-blocks-machines/cables.md)の色は、異なる色のケーブルが互いに接続されていないこと以外、ネットワーク接続とは関係ありません。すべての色は、フルーシュ(または「無色」)のケーブルに接続します。

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/actually_1_network_2.snbt" />

  <BoxAnnotation color="#915dcd" min="0 0 0" max="4 2 2">
        全1ネットワーク
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## サブネットにおける接続

[サブネットワーク](../ae2-mechanics/subnetworks.md)は、ネットワーク接続(具体的には**接続されていない**)を利用して、どの[デバイス](../ae2-mechanics/devices.md)が他のどのデバイスにアクセスできるかを制限します。

サブネットは、実際には、独立したネットワークです。

たとえば、[自動鉱石幸運化装置](../example-setups/ore-fortuner.md)を考えてみましょう。ここには3つの個別のネットワークがあり、それぞれがセットアップで特定の目的を果たします。

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/ore_fortuner.snbt" />

  <BoxAnnotation color="#915dcd" min="0 0 2" max="3 1 3">
        ネットワーク1: パイプサブネットとして機能し、インポートバスがアクセスできるものを制限して、形成プレーンを通じて鉱石ブロックを「保存」するようにします。
  </BoxAnnotation>

  <BoxAnnotation color="#5CA7CD" min="0 0 0" max="3 1 1">
        ネットワーク2:
        もう1つのパイプサブネットとして機能し、消滅プレーンがアクセスできるものを制限して、幸運で増えた鉱石をメインネットワークではなく樽に保存するようにします。また、メインネットワーク上のチャンネルを一切使用しないことも意味します。
  </BoxAnnotation>

  <BoxAnnotation color="#82CD5C" min="2 0 1" max="4 1 2">
        ネットワーク3: すべてのストレージとクラフト設備があるメインネットワーク。実際には、ここには電力を供給するためだけにあり、具体的には2つのサブネットには接続されて*いません*。
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## P2Pのコンテキストにおける接続

[P2Pトンネル](../items-blocks-machines/p2p_tunnels.md)の1つのバリエーションは、アイテムや流体、レッドストーン信号ではなく[チャンネル](channels.md)を移動しますが、何らかの理由でこれが人々を混乱させます。トンネルがマウントされているネットワークは、トンネルが伝送しているネットワークとは何の関係もありません。同じネットワークに*することもできます*が、そうする必要はなく、通常は別々です。

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/p2p_channels_network_connection.snbt" />

  <BoxAnnotation color="#915dcd" min="0 0 0" max="1.98 2 1">
        ネットワーク1: 運ばれる側のネットワーク(通常はメインネットワーク)
  </BoxAnnotation>

  <BoxAnnotation color="#5CA7CD" min="2.02 0 0" max="3.98 1 1">
        ネットワーク2: ME P2Pトンネルを動かしているネットワーク(通常はメインネットワーク*ではありません*)
  </BoxAnnotation>

  <BoxAnnotation color="#915dcd" min="4.02 0 0" max="6 1 1">
        ネットワーク1: 運ばれる側のネットワーク(通常はメインネットワーク)
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## 直感的でない接続

この場合、これは1つのネットワークにすぎません。フルブロックデバイスである<ItemLink id="pattern_provider" />はケーブルのように動作し、<ItemLink id="inscriber" />も同様の動作をするからです。したがって、ネットワーク接続はプロバイダーと刻印機を通過します。

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/pattern_provider_network_connection_1.snbt" />

  <BoxAnnotation color="#915dcd" min="0 0 0" max="4 2 2">
        全1ネットワーク
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

これを防ぐには([サブネットワーク](../ae2-mechanics/subnetworks.md)を含む多くの自動作成設定で役立ちます)、<ItemLink id="certus_quartz_wrench" />を使用してプロバイダーを右クリックして方向性を持たせることができます。その場合、チャンネルは片側を通過しません。

<Row gap="40">
<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/pattern_provider_network_connection_2.snbt" />

  <BoxAnnotation color="#915dcd" min="0 0 0" max="1.98 2 2">
        ネットワーク1
  </BoxAnnotation>

  <BoxAnnotation color="#5CA7CD" min="2.02 0 0" max="4 2 2">
        ネットワーク2
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/pattern_provider_directional_connection.snbt" />

  <BoxAnnotation color="#ee3333" min="1 .3 .3" max="1.3 .7 .7">
        ケーブルが接続されていない様子を観察する
  </BoxAnnotation>

  <IsometricCamera yaw="255" pitch="30" />
</GameScene>
</Row>

方向性のあるネットワーク接続を提供しないその他のパーツは、<ItemLink id="import_bus" />、<ItemLink id="storage_bus" />、および<ItemLink id="cable_interface" />などのほとんどの[サブパーツ](../ae2-mechanics/cable-subparts.md)[デバイス](../ae2-mechanics/devices.md)です。

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/subpart_no_connection.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>