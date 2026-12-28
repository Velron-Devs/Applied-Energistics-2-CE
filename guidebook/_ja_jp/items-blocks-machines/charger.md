---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: チャージャー
  icon: charger
  position: 310
categories:
- machines
item_ids:
- ae2:charger
---

# チャージャー

<BlockImage id="charger" scale="8" />

チャージャーは、サポートされているツールと<ItemLink id="certus_quartz_crystal" />を充電する方法を提供します。

電力は、AE2の[ケーブル](cables.md)または他のModの電力ケーブルを介して、上部または下部から供給できます。AE2の電力(AE)またはForgeエネルギー(FE)のいずれかを受け入れることができます。どの側面からもアイテムを挿入したり取り出すことができます。結果のみを除去できるため、チャージ済みのケルタスの代わりにケルタスの水晶が除去されるのを防ぐフィルターは必要ありません。自動化を容易にするために、<ItemLink id="certus_quartz_wrench" />で回転できます。

<ItemLink id="certus_quartz_crystal" />から<ItemLink id="charged_certus_quartz_crystal" />を、<ItemLink id="minecraft:compass" />から<ItemLink id="meteorite_compass" />を作成するために使用できます。

手動で電力を供給するには、上部または下部に<ItemLink id="crank" />を配置し、アイテムが充電されるまで右クリックします。

また、[フルーシュ研究員](fluix_researcher.md)の仕事場としても機能します。

## シンプルな自動化

たとえば、回転機能により次のように充電器を半自動化できます:

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/charger_hopper.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## レシピ

<RecipeFor id="charger" />
