---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: インターフェース
  icon: interface
  position: 210
categories:
- devices
item_ids:
- ae2:interface
- ae2:cable_interface
- ae2:dense_interface
- ae2:hyperdense_interface
- ae2:quantum_interface
- ae2:interstellar_interface
- ae2:cable_dense_interface
- ae2:cable_hyperdense_interface
- ae2:cable_quantum_interface
- ae2:cable_interstellar_interface
---

# インターフェース

<Row gap="20">
<BlockImage id="interface" scale="8" />
<GameScene zoom="8" background="transparent">
  <ImportStructure src="../assets/blocks/cable_interface.snbt" />
</GameScene>
</Row>

インターフェースは、スロットに保管する内容に応じて、[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)から流体を補充したり、空にしたりする小さなチェストや流体タンクのように機能します。この処理は1ゲームティックで完了しようとするため、1ゲームティックあたり最大9スタックを出し入れできます。高速なアイテムパイプがあれば、高速な搬入/搬出手段になります。

もう1つの便利な特性は、ほとんどの流体タンクは1種類の流体しか保存できないのに対し、インターフェースは最大9種類の流体とアイテムを保存できることです。これらは本質的には、いくつかの追加機能を備えたチェスト/マルチ流体タンクであり、ネットワークから切断しておくことで、その追加機能を防ぐことができます。したがって、少量のさまざまなものを保管したいというニッチなケースでは便利です。

## インターフェースの内部動作の仕組み

前述のとおり、インターフェースは基本的にいくつかの超強力な<ItemLink id="import_bus" />と<ItemLink id="export_bus" />が取り付けられ、多数の<ItemLink id="level_emitter" />が付いたチェスト/タンクです。

<GameScene zoom="3" interactive={true}>
  <ImportStructure src="../assets/assemblies/interface_internals.snbt" />

  <BoxAnnotation color="#dddddd" min="1.3 0.3 1.3" max="9.7 1 1.7">
        要求されたストック量を制御するためのレベルエミッターの束
        <GameScene zoom="4" background="transparent">
        <ImportStructure src="../assets/blocks/level_emitter.snbt" />
        </GameScene>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1.3 4 1.3" max="9.7 4.7 1.7">
        要求されたストック量を制御するためのレベルエミッターの束
        <GameScene zoom="4" background="transparent">
        <ImportStructure src="../assets/blocks/level_emitter.snbt" />
        </GameScene>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1.3 1.3 1.3" max="9.7 2 1.7">
        1ゲームティックで1スタックを運べる超スーパーなインポートバスの集まり。
        <GameScene zoom="4" background="transparent">
        <ImportStructure src="../assets/blocks/import_bus.snbt" />
        </GameScene>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1.3 3 1.3" max="9.7 3.7 1.7">
        1ゲームティックで1スタックを運べる超スーパーなエクスポートバスの集まり。
        <GameScene zoom="4" background="transparent">
        <ImportStructure src="../assets/blocks/export_bus.snbt" />
        </GameScene>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1 2 1" max="10 3 2">
        9つの独立した内部スロット
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="15" />
</GameScene>

## 特別な相互作用

インターフェースには、他のAE2[デバイス](../ae2-mechanics/devices.md)との特別な機能もいくつかあります:

未構成のインターフェース上の<ItemLink id="storage_bus" />は、インターフェースのネットワークがストレージバスが配置されている1つの大きなチェストであるかのように、そのネットワークの[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)全体をストレージバスのネットワークに提示します。インターフェースのフィルタースロットにアイテムを保管するように設定すると、これが無効になります。

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/interface_storage.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

パターンプロバイダーは、[サブネット](../ae2-mechanics/subnetworks.md)上のインターフェースと特別なやり取りを行います。インターフェースが未構成の場合、プロバイダーはインターフェースを完全にスキップしてそのサブネットの[ストレージ](../ae2-mechanics/import-export-storage.md)に直接送信します。インターフェースをスキップしてレシピバッチで埋めず、さらに重要な点として、ストレージに空きができるまで次のバッチを挿入しません。

<GameScene zoom="6" background="transparent">
<ImportStructure src="../assets/assemblies/provider_interface_storage.snbt" />

<BoxAnnotation color="#dddddd" min="2.7 0 1" max="3 1 2">
        インターフェース(フルブロックではなく、フラットである必要があります)
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 0 0" max="1.3 1 4">
        ストレージバス
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 0 0" max="1 1 4">
        パターン提供したい場所(複数台、または1台の複数面)
  </BoxAnnotation>

<IsometricCamera yaw="185" pitch="30" />
</GameScene>

## バリエーション

インターフェースには2つの異なるバリエーションがあります:
ノーマルとフラット/[サブパーツ](../ae2-mechanics/cable-subparts.md)。これは、インベントリにアクセスできる特定の側面と、ネットワーク接続を提供する側面に影響します。

*   通常のインターフェースでは、あらゆる側面からインベントリに送信したり、インベントリから取得したり、インベントリにアクセスしたりすることができ、ほとんどのAE2マシンと同様に、あらゆる側面にネットワーク接続を提供するケーブルのように機能します。

*   フラットインターフェースは[ケーブルサブパーツ](../ae2-mechanics/cable-subparts.md)であるため、同じケーブルに複数配置でき、コンパクトなセットアップが可能になります。側面からインベントリへの送信、取得、アクセスは可能ですが、側面上でのネットワーク接続は提供されません。

クラフトグリッドでは、インターフェースを通常とフラットの間で切り替えることができます。

## 設定

インターフェースの上部のスロットは、インターフェース自体の内部に何をストックするように設定されているかを決定します。そこに何かを入れたり、JEI/REIからドラッグしたりすると、数量を設定できるレンチが表示されます。

流体コンテナ(バケツや流体タンクなど)を右クリックすると、バケツやタンクのアイテムではなく、その流体がフィルターとして設定されます。

スロットをストッキングモードに設定すると、外部マシンがそのスロットに何かを挿入することもできなくなります。

## アップグレード

インターフェースは次の[アップグレード](upgrade_cards.md)をサポートしています:

*   <ItemLink id="fuzzy_card" />はバスがダメージレベルでフィルタリングしたり、アイテムNBTを無視したりできるようにします
*   <ItemLink id="crafting_card" />を使用すると、インターフェースは[自動クラフト](../ae2-mechanics/autocrafting.md)システムにクラフトリクエストを送信して、必要なアイテムを取得できます。新しいアイテムのクラフトをリクエストする前に、可能であればストレージからアイテムを取り出します。

## 優先度

優先度は、GUIの右上にあるレンチをクリックして設定できます。優先度の高いインターフェースは、優先度の低いインターフェースよりも先にアイテムを取得します。

## 段階別のインターフェース

<Row>
  <BlockImage id="dense_interface" scale="3" />

  <BlockImage id="hyperdense_interface" scale="3" />

  <BlockImage id="quantum_interface" scale="3" />

  <BlockImage id="interstellar_interface" scale="3" />
</Row>

より多くのスロットで同じことをします。画面には18スロットずつ表示され、左側の矢印でページを切り替えます。

| インターフェース | スロット |
| --- | --- |
| 濃縮 | 36 |
| 超濃縮 | 72 |
| 量子 | 108 |
| 星間 | 144 |

## レシピ

<Recipe id="network/blocks/interfaces_interface" />

<RecipeFor id="cable_interface" />

<Recipe id="tiers/dense_interface" />

<Recipe id="tiers/hyperdense_interface" />

<Recipe id="tiers/quantum_interface" />

<Recipe id="tiers/interstellar_interface" />
