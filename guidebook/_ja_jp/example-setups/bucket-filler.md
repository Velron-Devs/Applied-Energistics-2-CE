---
navigation:
  parent: example-setups/example-setups-index.md
  title: バケツを満たす
  icon: minecraft:water_bucket
---

# バケツを満たす

[バケツを空にする](bucket-emptier.md)も参照。

これは<ItemLink id="pattern_provider" />を使用するため、[自動クラフト](../ae2-mechanics/autocrafting.md)のセットアップに統合されることを意図していることに注意してください。

時々、生活が不便で、流体そのものではなく、流体の入ったバケツが必要になることがあります。場合によっては、マシンがこれを自動的に実行してくれることもあります(Thermal ExpansionのFluid
Transposerなど)が、必ずしも便利に実行してくれるModがあるとは限りません。幸いなことに、バニラのマインクラフトには、<ItemLink id="minecraft:dispenser" />という、少し不便な方法があります。

**[パターンエンコーディングターミナル](../items-blocks-machines/terminals.md#パターンエンコーディングターミナル)の流体置換により、バケツの代わりに流体自体をクラフトレシピで使用できるため、これを行う必要がないことがよくあります。**

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/bucket_filler.snbt" />

<BoxAnnotation color="#dddddd" min="2 1 0" max="3 2 1">
        (1)パターンプロバイダー: 関連する処理パターンを使用して、「レッドストーン信号を使用」のクラフトをロックするように設定します。

        <Row>
        ![充填パターン](../assets/diagrams/water_fill_pattern_small.png)
        ![充填パターン](../assets/diagrams/lava_fill_pattern_small.png)
        </Row>
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="3 1.1 0.1" max="3.2 1.9 0.9">
        (2)インターフェース: デフォルトの設定で。
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="3.1 1.1 0.8" max="3.9 1.9 1">
        (3)ストレージバス #1: デフォルトの設定で。
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="4.05 1.05 0.8" max="4.95 1.95 1">
        (4)形成プレーン: 反転カードを使用してバケツをブラックリストにフィルタリングします。
        <Row><ItemImage id="minecraft:bucket" scale="2" /><ItemImage id="inverter_card" scale="2" /></Row>
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="3.2 2 1.2" max="3.8 2.2 1.8">
        (5)インポートバス: 反転カードを使用してバケツをブラックリストにフィルタリングします。
        <Row><ItemImage id="minecraft:bucket" scale="2" /><ItemImage id="inverter_card" scale="2" /></Row>
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="2.1 2 0.1" max="2.9 2.2 0.9">
        (6)ストレージバス #2: デフォルトの設定で。
  </BoxAnnotation>

<DiamondAnnotation pos="0 1.5 0.5" color="#00ff00">
        メインネットワークへ
    </DiamondAnnotation>

  <IsometricCamera yaw="225" pitch="45" />
</GameScene>

## 設定

* <ItemLink id="pattern_provider" />
  (1)は、関連する<ItemLink id="processing_pattern" />を使用して、「レッドストーン信号を使用」してクラフトをロックするように設定されています。
  
    ![チャージャーパターン](../assets/diagrams/water_fill_pattern.png) ![チャージャーパターン](../assets/diagrams/lava_fill_pattern.png)

* <ItemLink id="interface" /> (2)はデフォルトの設定です。
* 最初の<ItemLink id="storage_bus" /> (3)はデフォルトの設定です。
* <ItemLink id="formation_plane" /> (4)は、反転カードを使用してバケツをブラックリストにフィルタリングします。
  <Row><ItemImage id="minecraft:bucket" scale="2" /><ItemImage id="inverter_card" scale="2" /></Row>
* <ItemLink id="import_bus" /> (5)は、反転カードを使用してバケツをブラックリストにフィルタリングします。
  <Row><ItemImage id="minecraft:bucket" scale="2" /><ItemImage id="inverter_card" scale="2" /></Row>
* 2番目の<ItemLink id="storage_bus" /> (6)はデフォルトの設定です。

## 仕組み

1. <ItemLink id="pattern_provider" />は、材料を<ItemLink id="interface" />に送信します。(実際、最適化として、ストレージバスと形成プレーンをプロバイダーの面の延長であるかのように直接送信します。アイテムは実際にはインターフェースに入力されません。)
2. [パイプサブネット](pipe-subnet.md#複数の場所への提供)と<ItemLink id="formation_plane" />で説明されているメカニズムにより、バケツは<ItemLink id="minecraft:dispenser" />に行き着き、流体は形成プレーンによって配置されます。
3. <ItemLink id="minecraft:comparator" />はディスペンサー内のバケツを検出し、同時にディスペンサーに電力を供給し、<ItemLink id="pattern_provider" />をロックします。
4. ディスペンサーはバケツで流体をすくい上げ、現在ディスペンサーの中に充填されたバケツがあります。
5. <ItemLink id="import_bus" />は充填されたバケツをディスペンサーから取り出し、<ItemLink id="storage_bus" />を介してパターンプロバイダーに保存し、メインネットワークに戻します。
6. コンパレーターはディスペンサーが空であることを確認し、プロバイダーのロックを解除します。
