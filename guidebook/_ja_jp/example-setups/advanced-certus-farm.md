---
navigation:
  parent: example-setups/example-setups-index.md
  title: 高度なケルタスファーム
  icon: certus_quartz_crystal
  position: 120
---

# 高度なケルタスファーム

これは基本的に[半自動ケルタスファーム](semiauto-certus-farm.md)と同じですが、MEシステムに完全に統合されています。

大量の芽生えたブロックを備蓄して時々手動で更新する代わりに、この設定では[チャージャー自動装置](charger-automation.md)と[水に投げ入れる自動化装置](throw-in-water-automation.md)を使用して自動的に更新します。

推定速度は[ケルタスの成長](../ae2-mechanics/certus-growth.md)をご覧ください。

**これは他のものの後ろに隠れている複雑な構造なので、パンしてあらゆる角度から見ることができます**

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/advanced_certus_farm.snbt" />

  <BoxAnnotation color="#ddaaaa" min="3.7 2 1" max="4 3 2">
        (1)消滅プレーン#1: 設定するためのGUIはありませんが、幸運でエンチャントできます。
  </BoxAnnotation>

  <BoxAnnotation color="#ddaaaa" min="2 2 1.7" max="3 3 2">
        (2)ストレージバス#1: ケルタスクォーツの水晶にフィルタリングされます。
        <ItemImage id="certus_quartz_crystal" scale="2" />
  </BoxAnnotation>

  <DiamondAnnotation pos="3 2.5 1.5" color="#ff0000">
    クラスターブレーカーサブネット
  </DiamondAnnotation>

  <BoxAnnotation color="#aaddaa" min="3.7 1 1" max="4 2 2">
        (3)消滅プレーン#2: 設定するためのGUIはありませんが、シルクタッチがエンチャントされています。
  </BoxAnnotation>

  <BoxAnnotation color="#aaddaa" min="2 1 1.7" max="3 2 2">
        (4)ストレージバス #2: ケルタスクォーツブロックにフィルタリングされます。
        <BlockImage id="quartz_block" scale="2" />
  </BoxAnnotation>

  <DiamondAnnotation pos="3 1.5 1.5" color="#00ff00">
    ケルタスブロックブレーカーサブネット
  </DiamondAnnotation>

  <BoxAnnotation color="#ffddaa" min="4 0.7 1" max="5 1 2">
        (5)形成プレーン: デフォルトの構成で。
  </BoxAnnotation>

  <BoxAnnotation color="#ffddaa" min="2 0.7 2" max="3 1 3">
        (6)インポートバス: 傷ついた芽生えたケルタスクォーツにフィルタリングされます。
        <BlockImage id="flawed_budding_quartz" scale="2" />
  </BoxAnnotation>

  <DiamondAnnotation pos="3 0.5 1.5" color="#ddcc00">
    芽生えたブロックプレーカーサブネット
  </DiamondAnnotation>

  <BoxAnnotation color="#aaaadd" min="1.7 2 2" max="2 3 3">
        (7)ストレージバス#3: ケルタスクォーツの水晶にフィルタリングされます。メインストレージよりも高い優先度が設定されています。
        <ItemImage id="certus_quartz_crystal" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#aaaadd" min="2 1 2" max="3 2 3">
        (8)インターフェース: 傷ついた芽生えたケルタスクォーツ1個をそのまま保持するように設定されており、クラフトカードがあります。
        <Row><BlockImage id="flawed_budding_quartz" scale="2" /> <ItemImage id="crafting_card" scale="2" /></Row>
  </BoxAnnotation>

<DiamondAnnotation pos="1.5 0.5 0" color="#00ff00">
        メインネットワーク、チャージャー自動装置、水に投げ入れる自動化装置
        <Row>
        <GameScene zoom="3" background="transparent">
          <ImportStructure src="../assets/assemblies/charger_automation.snbt" />
          <IsometricCamera yaw="195" pitch="30" />
        </GameScene>
        <GameScene zoom="3" background="transparent">
          <ImportStructure src="../assets/assemblies/throw_in_water.snbt" />
          <IsometricCamera yaw="195" pitch="30" />
        </GameScene>
        </Row>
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
* <ItemLink id="import_bus" /> (6)は<ItemLink id="flawed_budding_quartz" />にフィルタリングされます。

### メインネットワークの場合:

* 3番目の<ItemLink id="storage_bus" />
  (7)は<ItemLink id="certus_quartz_crystal" />にフィルタリングされ、その[優先度](../ae2-mechanics/import-export-storage.md#ストレージの優先度)はメインストレージよりも高く設定されています。
* <ItemLink id="interface" /> (8)は、1個の傷ついた芽生えたケルタスクォーツをそれ自体の中に保持するように設定されており、<ItemLink id="crafting_card" />を持っています。

## 仕組み

### クラスターブレーカー:

クラスターブレーカーサブネットは、[単純なケルタスファーム](simple-certus-farm.md)のサブネットと非常によく似た動作をします。

1. <ItemLink id="annihilation_plane" />は、その前にあるものを破壊しようとしますが、サブネット上の唯一のストレージは<ItemLink id="storage_bus" />であり、<ItemLink id="certus_quartz_crystal" />にフィルタリングされているため、破壊できるのは<ItemLink id="quartz_cluster" />だけです。
2. <ItemLink id="storage_bus" />はケルタスクォーツの水晶を樽の中に保存します。

### ケルタスブロックブレーカー

ケルタスブロックブレーカーサブネットは、枯渇した芽生えたブロックが単純な<ItemLink id="quartz_block" />になったときにそれを破壊するために使用されます。クラスターブレーカーと同様に動作します。

1. <ItemLink id="annihilation_plane" />は、その前にあるものを破壊しようとしますが、サブネット上の唯一のストレージは<ItemLink id="storage_bus" />であり、<ItemLink id="quartz_block" />にフィルタリングされているため、破壊できるのは<ItemLink id="quartz_block" />だけです。壊したときに芽生えたブロックが劣化しないよう、プレーンにはシルクタッチが必要です。そうすれば、プレーンがブロックを早まって壊すこともありません。
2. <ItemLink id="storage_bus" />は、ケルタスクォーツブロックを<ItemLink id="interface" />に保存し、[水に投げ入れる自動化装置](throw-in-water-automation.md)がそれを使用して新しい<ItemLink id="flawed_budding_quartz" />を作成できるようにします。

### 芽生えたブロックプレーサー

芽生えたブロックプレーサーサブネットは、ブレーカーサブネットが古い枯渇したブロックを破壊したときに、新しい<ItemLink id="flawed_budding_quartz" />を配置するために使用されます。

1. <ItemLink id="import_bus" />は、<ItemLink id="interface" />から[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)に芽生えたブロックをインポートします。
2. サブネット上の唯一のストレージは、芽生えたブロックを配置する<ItemLink id="formation_plane" />です。

### メインネットワークの場合

* <ItemLink id="storage_bus" />は、メインネットワーク(および[チャージャー自動化](charger-automation.md))に、樽の中のすべてのケルタスクォーツの水晶へのアクセスを提供します。高い[優先度](../ae2-mechanics/import-export-storage.md#ストレージの優先度)に設定されているため、ケルタスクォーツの水晶は、メインストレージではなく、優先的に樽の中に戻されます。
* <ItemLink id="interface" />は、芽生えたブロックプレーサーサブネットに<ItemLink id="flawed_budding_quartz" />へのアクセスを提供し、ケルタスブロックブレーカーサブネットに、枯渇したブロックをメインネットワークに戻す方法を提供します。<ItemLink id="crafting_card" />により、インターフェースはメインネットワークの[自動クラフト](../ae2-mechanics/autocrafting.md)から新しい芽生えたブロックを要求できるようになります。