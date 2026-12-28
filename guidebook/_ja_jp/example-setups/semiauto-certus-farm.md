---
navigation:
  parent: example-setups/example-setups-index.md
  title: 半自動ケルタスファーム
  icon: certus_quartz_crystal
  position: 115
---

# 半自動ケルタスファーム

残念ながら、[シンプルなケルタスファーム](simple-certus-farm.md)を完全に自動的に動作させるには、<ItemLink id="flawless_budding_quartz" />が必要です。これには、[空間入出力](../ae2-mechanics/spatial-io.md)または[隕石](../ae2-mechanics/meteorites.md)でのファームの構築が必要です。

ただし、AE2はブロックを配置したり破壊したりできるので、農場で*芽生えたケルタスを置き換える*ことも可能かもしれません。(定期的に<ItemLink id="flawed_budding_quartz" />を入力用の樽に入れ、使い終わった芽生えたケルタスの樽から<ItemLink id="quartz_block" />を取り出す必要があります)

これを完全に自動的に行うには、[高度なケルタスファーム](advanced-certus-farm.md)を参照してください。

このファームは、[シンプルなケルタスファーム](simple-certus-farm.md)よりも少し複雑です。これは、実際には3つの個別のセットアップが詰め込まれているためです。

推定速度は[ケルタスの成長](../ae2-mechanics/certus-growth.md)をご覧ください。

**これは他のものの後ろに隠れている複雑な構造なので、パンしてあらゆる角度から見ることができます**

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/semiauto_certus_farm.snbt" />

  <BoxAnnotation color="#ddaaaa" min="3.7 2 1" max="4 3 2">
        (1)消滅プレーン#1: 設定するためのGUIはありませんが、幸運でエンチャントできます。
  </BoxAnnotation>

  <BoxAnnotation color="#ddaaaa" min="2 2 1" max="2.3 3 2">
        (2)ストレージバス#1: ケルタスクォーツの水晶にフィルタリングされます。
        <ItemImage id="certus_quartz_crystal" scale="2" />
  </BoxAnnotation>

  <DiamondAnnotation pos="3 2.5 1.5" color="#ff0000">
    クラスターブレーカーサブネット
  </DiamondAnnotation>

  <BoxAnnotation color="#aaddaa" min="3.7 1 1" max="4 2 2">
        (3)消滅プレーン#2: 設定するためのGUIはありませんが、シルクタッチがエンチャントされています。
  </BoxAnnotation>

  <BoxAnnotation color="#aaddaa" min="2 1 1" max="2.3 2 2">
        (4)ストレージバス #2: ケルタスクォーツブロックにフィルタリングされます。
        <BlockImage id="quartz_block" scale="2" />
  </BoxAnnotation>

  <DiamondAnnotation pos="3 1.5 1.5" color="#00ff00">
    ケルタスブロックブレーカーサブネット
  </DiamondAnnotation>

  <BoxAnnotation color="#ffddaa" min="4 0.7 1" max="5 1 2">
        (5)形成プレーン: デフォルトの構成で。
  </BoxAnnotation>

  <BoxAnnotation color="#ffddaa" min="2 0 1" max="2.3 1 2">
        (6)インポートバス: デフォルトの設定で。
  </BoxAnnotation>

  <DiamondAnnotation pos="3 0.5 1.5" color="#ddcc00">
    芽生えたブロックプレーカーサブネット
  </DiamondAnnotation>

  <BoxAnnotation color="#aaaadd" min="0.7 2 1" max="1 3 2">
        (7)ストレージバス#3: ケルタスクォーツの水晶にフィルタリングされます。メインストレージよりも高い優先度が設定されています。
        <ItemImage id="certus_quartz_crystal" scale="2" />
  </BoxAnnotation>

    <DiamondAnnotation pos="1.5 0.5 1.5" color="#00ff00">
        傷ついた芽生えたケルタスクォーツを手動で挿入します。
        <BlockImage id="flawed_budding_quartz" scale="2" />
    </DiamondAnnotation>

    <DiamondAnnotation pos="1.5 1.5 1.5" color="#00ff00">
        ケルタスクォーツブロックを手動で抽出します。
        <BlockImage id="quartz_block" scale="2" />
    </DiamondAnnotation>

<DiamondAnnotation pos="0.5 0.5 0" color="#00ff00">
        メインネットワークへ
    </DiamondAnnotation>

  <IsometricCamera yaw="165" pitch="5" />
</GameScene>

## 設定

### クラスターブレーカー:

* 最初の<ItemLink id="annihilation_plane" /> (1)にはGUIがなく、設定できませんが、幸運でエンチャントできます。
* 最初の<ItemLink id="storage_bus" /> (2)は<ItemLink id="certus_quartz_crystal" />にフィルタリングされます。

### ケルタスブロックブレーカー:

* 2番目の<ItemLink id="annihilation_plane" /> (3)にはGUIがなく、設定できませんが、シルクタッチでエンチャントする必要があります。
* 2番目の<ItemLink id="storage_bus" /> (4)は<ItemLink id="quartz_block" />にフィルタリングされます。

### 芽生えたブロックプレーサー:

* <ItemLink id="formation_plane" /> (5)はデフォルト設定になっています。
* <ItemLink id="import_bus" /> (6)はデフォルトの設定です。

### メインネットワークの場合:

* 3番目の<ItemLink id="storage_bus" />
  (7)は<ItemLink id="certus_quartz_crystal" />にフィルタリングされ、その[優先度](../ae2-mechanics/import-export-storage.md#ストレージの優先度)はメインストレージよりも高く設定されています。

## 仕組み

### クラスターブレーカー:

クラスターブレーカーサブネットは、[単純なケルタスファーム](simple-certus-farm.md)のサブネットと非常によく似た動作をします。

1. <ItemLink id="annihilation_plane" />は、その前にあるものを破壊しようとしますが、サブネット上の唯一のストレージは<ItemLink id="storage_bus" />であり、<ItemLink id="certus_quartz_crystal" />にフィルタリングされているため、破壊できるのは<ItemLink id="quartz_cluster" />だけです。
2. <ItemLink id="storage_bus" />はケルタスクォーツの水晶を樽の中に保存します。

### ケルタスブロックブレーカー

ケルタスブロックブレーカーサブネットは、枯渇した芽生えたブロックが単純な<ItemLink id="quartz_block" />になったときにそれを破壊するために使用されます。クラスターブレーカーと同様に動作します。

1. <ItemLink id="annihilation_plane" />は、その前にあるものを破壊しようとしますが、サブネット上の唯一のストレージは<ItemLink id="storage_bus" />であり、<ItemLink id="quartz_block" />にフィルタリングされているため、破壊できるのは<ItemLink id="quartz_block" />だけです。壊したときに芽生えたブロックが劣化しないよう、プレーンにはシルクタッチが必要です。そうすれば、プレーンがブロックを早まって壊すこともありません。
2. <ItemLink id="storage_bus" />は使用済みのケルタスクォーツブロックを芽生えたケルタスの樽に保管します。更新するには、<ItemLink id="charged_certus_quartz_crystal" />とともに手動で水に投げ込む必要があります。

### 芽生えたブロックプレーサー

芽生えたブロックプレーサーサブネットは、ブレーカーサブネットが古い枯渇したブロックを破壊したときに、新しい<ItemLink id="flawed_budding_quartz" />を配置するために使用されます。

1. <ItemLink id="import_bus" />は入力の樽から芽生えたブロックをインポートします。
2. サブネット上の唯一のストレージは、芽生えたブロックを配置する<ItemLink id="formation_plane" />です。

### メインネットワークの場合

* <ItemLink id="storage_bus" />は、メインネットワーク(および[チャージャー自動化](charger-automation.md))に、樽の中のすべてのケルタスクォーツの水晶へのアクセスを提供します。高い[優先度](../ae2-mechanics/import-export-storage.md#ストレージの優先度)に設定されているため、ケルタスクォーツの水晶は、メインストレージではなく、優先的に樽の中に戻されます。