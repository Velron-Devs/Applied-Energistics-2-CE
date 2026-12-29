---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: 刻印機
  icon: inscriber
  position: 310
categories:
- machines
item_ids:
- ae2:inscriber
- ae2:inscriber_x8
- ae2:inscriber_x16
- ae2:advanced_inscriber
- ae2:advanced_inscriber_x8
- ae2:advanced_inscriber_x16
---

# 刻印機

<BlockImage id="inscriber" scale="8" />

刻印機は、[金型](presses.md)を使用して回路や[プロセッサ](processors.md)に刻印したり、さまざまなアイテムを粉砕して粉々にしたりするために使用されます。AE2の電力(AE)またはFabric/Forgeエネルギー(E/FE)のいずれかを受け入れることができます。側面を分けることができるので、異なる側面からアイテムを挿入すると、インベントリ内の異なるスロットに挿入されます。これを容易にするために、<ItemLink id="certus_quartz_wrench" />で回転させることができます。クラフトの結果を隣接するインベントリに送信するように設定することもできます。

入力バッファのサイズを調整できます。たとえば、1つのインベントリから多数の刻印機に材料を供給したい場合、材料が刻印機の間でより最適に分配されるように、小さなバッファーが必要になります(最初の刻印機が64までいっぱいになり、残りが空になるのではなく)。

4つの回路の金型は[プロセッサ](processors.md)を作成するために使用されます。

<Row>
  <ItemImage id="silicon_press" scale="4" />

  <ItemImage id="logic_processor_press" scale="4" />

  <ItemImage id="calculation_processor_press" scale="4" />

  <ItemImage id="engineering_processor_press" scale="4" />
</Row>

名称の金型は、金床と同様にブロックに名前を付けるために使用できますが、<ItemLink id="pattern_access_terminal" />内のものにラベルを付けるのに役立ちます。

<ItemImage id="name_press" scale="4" />

## 設定

* 刻印機は、(以下で説明するように)側面に設定することや、内部フィルターによってどこに何が入るかが決定され、どの側面からでもどのスロットにも入力できるように設定することもできます。非側面モードでは、上部と下部のスロットからアイテムを取り出すことはできません。
* 刻印機は、隣接するインベントリにアイテムを送信するように設定できます。
* 入力バッファのサイズは調整可能で、大きいオプションは手動で入力するスタンドアロンの刻印機用で、小さいオプションは大規模な並列化セットアップをより実行可能にするためのものです。
* 金型ごとにロックがあります。ロックした金型は自動化で取り出せません。通常の刻印機では最初はロックされておらず、Advanced Inscriberではロックされています。

## GUIと両面性

側面モードの場合、刻印機は、挿入または抽出する側によって、どこに何が配置されるかをフィルターします。

![刻印機のGUI](../assets/diagrams/inscriber_gui.png) ![刻印機の側面](../assets/diagrams/inscriber_sides.png)

A.**上部入力** 刻印機の上部からアクセスします(アイテムはこのスロットに送信することも、このスロットから取得することもできます)

B.**中央部入力** 刻印機の左側、右側、前面、背面から挿入されます(アイテムはこのスロットに送信することしかできず、取得することはできません)

C.**下部入力** 刻印機の下部からアクセスします(アイテムはこのスロットに送信することも、このスロットから取得することもできます)

D.**出力** 刻印機の左側、右側、前面、背面から取得します(アイテムはこのスロットから取得することしかできず、送信することはできません)

## シンプルな自動化

例えば、面ごとに役割があり回転もできるので、次のように刻印機を半自動化できます:

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/inscriber_hopper_automation.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

または、非側面モードの場合は、刻印機にパイプしたり、刻印機からパイプしたりします。

## アップグレード

次の[アップグレード](upgrade_cards.md)をサポートしています:

*   <ItemLink id="speed_card" />

## レシピ

<RecipeFor id="inscriber" />

# 大型の刻印機とAdvanced Inscriber

<Row>
  <BlockImage id="inscriber_x8" scale="3" />

  <BlockImage id="inscriber_x16" scale="3" />

  <BlockImage id="advanced_inscriber" scale="3" />

  <BlockImage id="advanced_inscriber_x8" scale="3" />

  <BlockImage id="advanced_inscriber_x16" scale="3" />
</Row>

一度に多く処理する刻印機と、より速く動作する刻印機があります:

*   <ItemLink id="inscriber_x8" />と<ItemLink id="inscriber_x16" />は、1回分の時間と電力で、同じレシピを最大8回または16回分同時に処理します。すべてが出力スロットに収まる必要があります。
*   <ItemLink id="advanced_inscriber" />はより速く動作し、<ItemLink id="speed_card" />を5枚まで入れられます。<ItemLink id="advanced_inscriber_x8" />と<ItemLink id="advanced_inscriber_x16" />は、さらに最大8回または16回分を同時に処理します。

<RecipeFor id="inscriber_x8" />

<RecipeFor id="inscriber_x16" />

<RecipeFor id="advanced_inscriber" />

<RecipeFor id="advanced_inscriber_x8" />

<RecipeFor id="advanced_inscriber_x16" />
