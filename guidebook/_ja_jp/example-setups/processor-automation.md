---
navigation:
  parent: example-setups/example-setups-index.md
  title: プロセッサの自動化
  icon: logic_processor
---

# プロセッサ生産の自動化

[プロセッサ](../items-blocks-machines/processors.md)を自動化する方法は多数ありますが、これはその1つです。

この一般的なレイアウトは、フィルタリングできる限り、あらゆるタイプのアイテム物流パイプ、導管、ダクトなど、Modが何と呼んでいるかに関係なく、実行できます。

![処理フロー図](../assets/diagrams/processor_flow_diagram.png)

ここでは、["パイプ"サブネット](pipe-subnet.md)を使用して、AE2だけでこれを行う方法を詳しく説明します。

これは<ItemLink id="pattern_provider" />を使用するため、[自動クラフト](../ae2-mechanics/autocrafting.md)のセットアップに統合されることを意図していることに注意してください。プロセッサの製造だけを単独で自動化したい場合は、パターンプロバイダーをもう1つの樽に置き換え、上の樽に材料を直接入れてください。

これは、以前のAE2バージョンとの下位互換性があります。<ItemLink id="inscriber" />がサイド化されていても、パイプサブネットは正しい面に挿入され、正しい面から抽出されるためです。

## パターンのエンコードのコツ

多くの場合、エンコードする必要がある[パターン](../items-blocks-machines/patterns.md)は、**JEIに表示される内容**、または+ボタンをクリックしたときにJEIが出力する内容と一致しません。この場合、JEIは2つの別々のパターンを出力します。1つは印刷されたコンポーネント用、もう1つは最終組立用です。印刷されたコンポーネントパターンには[金型](../items-blocks-machines/presses.md)が含まれます。これは私たちが望んでいることではありません。セットアップではこのようなことは行われないからです。必要なのは、未加工のリソースを入力して完成したプロセッサを出力する1つのパターンです。金型はすでに刻印機内にあるため、パターンには含めないでください。

---

<GameScene zoom="4" interactive={true}>
  <ImportStructure src="../assets/assemblies/processor_automation.snbt" />

  <BoxAnnotation color="#dddddd" min="5 1 0" max="6 2 1" thickness=".05">
        (1)パターンプロバイダー: 関連する処理パターンを含むデフォルト構成です。

        <Row>
            ![論理パターン](../assets/diagrams/logic_pattern_small.png)
            ![演算パターン](../assets/diagrams/calculation_pattern_small.png)
            ![情報処理パターン](../assets/diagrams/engineering_pattern_small.png)
        </Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4.7 2 0" max="5 3 1" thickness=".05">
        (2)ストレージバス #1: デフォルトの設定で。
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4 1 0" max="4.3 2 1" thickness=".05">
        (3)エクスポートバス #1: シリコンにフィルタリングされ、加速カードが2枚入っています
        <Row><ItemImage id="silicon" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4 4 0" max="4.3 3 1" thickness=".05">
        (4)エクスポートバス #2: 金インゴットにフィルタリングされ、加速カードが2枚入っています
        <Row><ItemImage id="minecraft:gold_ingot" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4 5 0" max="4.3 4 1" thickness=".05">
        (5)エクスポートバス #3: ケルタスクォーツの水晶にフィルタリングされ、加速カードが2枚入っています
        <Row><ItemImage id="certus_quartz_crystal" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4 6 0" max="4.3 5 1" thickness=".05">
        (6)エクスポートバス #4: ダイヤモンドにフィルタリングされ、加速カードが2枚入っています
        <Row><ItemImage id="minecraft:diamond" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.3 3 0" max="2 2 1" thickness=".05">
        (7)エクスポートバス #5: レッドストーンダストにフィルタリングされ、加速カードが2枚入っています
        <Row><ItemImage id="minecraft:redstone" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4 1 0" max="3 2 1" thickness=".05">
        (8)刻印機 #1: デフォルトの設定で。シリコン基板の金型と加速カードを4枚持っています
        <Row><ItemImage id="silicon_press" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4 3 0" max="3 4 1" thickness=".05">
        (9)刻印機 #2: デフォルトの構成で。論理回路の金型と加速カードを4枚持っています
        <Row><ItemImage id="logic_processor_press" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4 4 0" max="3 5 1" thickness=".05">
        (10)刻印機 #3: デフォルトの設定で。演算回路の金型と加速カードを4枚持っています
        <Row><ItemImage id="calculation_processor_press" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4 5 0" max="3 6 1" thickness=".05">
        (11)刻印機 #4: デフォルトの設定で。情報処理回路の金型と加速カードを4枚持っています
        <Row><ItemImage id="engineering_processor_press" scale="2" /> <ItemImage id="speed_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2 2 0" max="1 3 1" thickness=".05">
        (12)刻印機 #5: デフォルトの設定で。加速カードが4枚入っています
        <ItemImage id="speed_card" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.7 2 0" max="3 1 1" thickness=".05">
        (13)インポートバス #1: デフォルトの構成で、加速カードが2枚入っています
        <ItemImage id="speed_card" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.7 4 0" max="3 3 1" thickness=".05">
        (14)インポートバス #2: デフォルトの構成で、加速カードが2枚入っています
        <ItemImage id="speed_card" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.7 5 0" max="3 4 1" thickness=".05">
        (15)インポートバス #3: デフォルトの構成で、加速カードが2枚入っています
        <ItemImage id="speed_card" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.7 6 0" max="3 5 1" thickness=".05">
        (16)インポートバス #4: デフォルトの構成で、加速カードが2枚入っています
        <ItemImage id="speed_card" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2 3 0" max="1 3.3 1" thickness=".05">
        (17)ストレージバス #2: デフォルトの設定で。
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2 1.7 0" max="1 2 1" thickness=".05">
        (18)ストレージバス #3: デフォルトの設定で。
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1 2 0" max="0.7 3 1" thickness=".05">
        (19)インポートバス #5: デフォルトの構成で、加速カードが2枚入っています
        <ItemImage id="speed_card" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="5 0.7 0" max="6 1 1" thickness=".05">
        (20)ストレージバス #4: デフォルトの設定で。
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="3.3 2.7 0.3" max="3.7 3 0.7" thickness=".05">
        クォーツファイバーは、3つの刻印機すべてに電力を供給します。刻印機はケーブルのように機能し、エネルギーを伝達します。
  </BoxAnnotation>

<DiamondAnnotation pos="7 1.5 0.5" color="#00ff00">
        メインネットワークへ
    </DiamondAnnotation>

  <IsometricCamera yaw="185" pitch="5" />
</GameScene>

## 設定

* <ItemLink id="pattern_provider" />
  (1)は、関連する<ItemLink id="processing_pattern" />とともにデフォルト構成になっています。パターンは原材料から完成したプロセッサまでを直接指定し、[金型](../items-blocks-machines/presses.md)は**含めない**ことに注意してください。

  ![論理パターン](../assets/diagrams/logic_pattern.png) ![演算パターン](../assets/diagrams/calculation_pattern.png)
  ![情報処理パターン](../assets/diagrams/engineering_pattern.png)

* <ItemLink id="storage_bus" /> (2, 17, 18, 20)はデフォルトの構成になっています。
* <ItemLink id="export_bus" /> (3–7)は、それぞれ対応する材料にフィルタリングされています。<ItemLink id="speed_card" />が2枚あります。
    <Row>
      <ItemImage id="silicon" scale="2" />
      <ItemImage id="minecraft:gold_ingot" scale="2" />
      <ItemImage id="certus_quartz_crystal" scale="2" />
      <ItemImage id="minecraft:diamond" scale="2" />
      <ItemImage id="minecraft:redstone" scale="2" />
    </Row>
* <ItemLink id="import_bus" /> (13–16, 19)はデフォルトの構成になっています。<ItemLink id="speed_card" />が2枚あります。
* <ItemLink id="inscriber" />はデフォルト設定になっています。関連する[金型](../items-blocks-machines/presses.md)と4つの<ItemLink id="speed_card" />があります。
   <Row>
     <ItemImage id="silicon_press" scale="2" />
     <ItemImage id="logic_processor_press" scale="2" />
     <ItemImage id="calculation_processor_press" scale="2" />
     <ItemImage id="engineering_processor_press" scale="2" />
   </Row>

## 仕組み

1. <ItemLink id="pattern_provider" />は材料を樽に送信します。
2. 最初の[パイプサブネット](pipe-subnet.md)(橙色)は、シリコン、レッドストーンダスト、および関連するプロセッサの材料(金のインゴット、ケルタスクォーツの水晶、またはダイヤモンド)を樽から取り出し、関連する<ItemLink id="inscriber" />に配置します。
3. 最初の4つの<ItemLink id="inscriber" />は、<ItemLink id="printed_silicon" />、<ItemLink id="printed_logic_processor" />、<ItemLink id="printed_calculation_processor" />、または<ItemLink id="printed_engineering_processor" />を作成します。
4. 2番目と3番目の[パイプサブネット](pipe-subnet.md)(緑色)は、最初の4つの<ItemLink id="inscriber" />からプリント回路を取り出し、5番目の最終組立<ItemLink id="inscriber" />に配置します
5. 5番目の<ItemLink id="inscriber" />は[プロセッサ](../items-blocks-machines/processors.md)を組み立てます。
6. 4番目の[パイプサブネット](pipe-subnet.md)(紫色)は、プロセッサをパターンプロバイダーに入れ、メインネットワークに戻します。