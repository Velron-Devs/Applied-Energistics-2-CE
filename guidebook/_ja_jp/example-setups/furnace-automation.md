---
navigation:
  parent: example-setups/example-setups-index.md
  title: かまどの自動化
  icon: minecraft:furnace
---

# かまどの自動化

これは<ItemLink id="pattern_provider" />を使用するため、[自動クラフト](../ae2-mechanics/autocrafting.md)のセットアップに統合されることを意図していることに注意してください。かまど単体で自動化したいだけの場合は、ホッパーやチェストなどを使用します。

<ItemLink id="minecraft:furnace" />の自動化は、[チャージャー](../example-setups/charger-automation.md)のようなより単純なマシンの自動化よりも少し複雑です。かまどには2つの別々の側面からの入力と、3つ目の側面からの抽出が必要です。精錬するアイテムは上面に送信し、燃料は側面に送信し、結果は下面から取得されます。

これは、上部の<ItemLink id="pattern_provider" />、側面の<ItemLink id="export_bus" />で燃料を継続的に送り込み、下部の<ItemLink id="import_bus" />で結果をネットワークにインポートすることで実行できます。ただし、これは3つの[チャンネル](../ae2-mechanics/channels.md)を使用します。

たった1つのチャンネルでこれを行う方法は次のとおりです:

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/furnace_automation.snbt" />

<BoxAnnotation color="#dddddd" min="1 0 0" max="2 1 1">
        (1)パターンプロバイダー: ケルタスクォーツレンチを使用した方向バリエーションと関連する処理パターンです。

        ![鉄のパターン](../assets/diagrams/furnace_pattern_small.png)
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 1 0" max="2 1.3 1">
        (2)インターフェース: デフォルトの設定で。
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 1 0" max="1.3 2 1">
        (3)ストレージバス#1: 石炭にフィルタリングします。
        <ItemImage id="minecraft:coal" scale="2" />
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 2 0" max="1 2.3 1">
        (4)ストレージバス＃2: 反転カードを使用して石炭をブラックリストにフィルタリングします。
        <Row><ItemImage id="minecraft:coal" scale="2" /><ItemImage id="inverter_card" scale="2" /></Row>
  </BoxAnnotation>

<DiamondAnnotation pos="4 0.5 0.5" color="#00ff00">
        メインネットワークへ
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## 設定

* <ItemLink id="pattern_provider" />
  (1)は、関連する<ItemLink id="processing_pattern" />とともにデフォルト設定になっています。<ItemLink id="certus_quartz_wrench" />を使用することで方向性を持たせることができます。

  ![鉄のパターン](../assets/diagrams/furnace_pattern.png)

* <ItemLink id="interface" /> (2)はデフォルトの設定です。
* 最初の<ItemLink id="storage_bus" /> (3)は、石炭、または使用したい燃料にフィルタリングされます。
* 2番目の<ItemLink id="storage_bus" /> (4)は、<ItemLink id="inverter_card" />を使用して、使用している燃料をブラックリストに登録するようにフィルタリングされます。

## 仕組み

1. <ItemLink id="pattern_provider" />は、材料を<ItemLink id="interface" />に送信します。(実際には最適化として、ストレージバスがプロバイダーの面の延長であるかのように、直接送り込みます。アイテムは実際にはインターフェースに入力されません。)
2. インターフェースは何も保存しないように設定されているため、材料を[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)に送信しようとします。
3. 緑色のサブネット上の唯一のストレージは<ItemLink id="storage_bus" />です。石炭にフィルターされたバスは、側面からかまどの燃料スロットに石炭を配置します。石炭以外をフィルタリングしたバスは、精錬するアイテムを上面から上部のスロットに配置します。
4. かまどがかまどの仕事をします
5. ホッパーがかまどの底面から結果を取り出してプロバイダーの返却スロットに入れ、メインネットワークに戻します。
