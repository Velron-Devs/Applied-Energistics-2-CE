---
navigation:
  parent: example-setups/example-setups-index.md
  title: シンプルなケルタスファーム
  icon: certus_quartz_crystal
  position: 110
---

# シンプルなケルタスファーム

[ケルタスの成長](../ae2-mechanics/certus-growth.md)で述べたように、<ItemLink id="certus_quartz_crystal" />収穫の自動化には<ItemLink id="annihilation_plane" />と<ItemLink id="storage_bus" />が関係します。<ItemLink id="growth_accelerator" />は、ケルタスクォーツの芽の成長を大幅に加速するために使用され、その後、プレーンは完全に成長した<ItemLink id="quartz_cluster" />を破壊します。これらは、未成熟のケルタスの芽が何も落とさずに<ItemLink id="certus_quartz_dust" />を落とすという、疑わしいほど幸運な特性を利用してフィルタリングされます。

このファームは<ItemLink id="flawless_budding_quartz" />では完全に自動的に機能しますが、傷ついた、欠けた、または壊れかけた芽生えたケルタスクォーツの場合は、芽生えたブロックを手動で交換する必要があります。または、[半自動ケルタスファーム](semiauto-certus-farm.md)や[高度なケルタスファーム](advanced-certus-farm.md)で説明されているように、自動的に行います。

推定速度は[ケルタスの成長](../ae2-mechanics/certus-growth.md)をご覧ください。

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/simple_certus_farm.snbt" />

  <BoxAnnotation color="#dddddd" min="3.7 1 1" max="4 2 2">
        (1)消滅プレーン: 設定するためのGUIはありませんが、幸運でエンチャントできます。
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="3 1 1" max="3.3 2 2">
        (2)ストレージバス#1: ケルタスクォーツの水晶にフィルタリングされます。
        <ItemImage id="certus_quartz_crystal" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="3 1 .7" max="2 2 1">
        (3)ストレージバス#2: ケルタスクォーツの水晶にフィルタリングされます。メインストレージよりも高い優先度が設定されています。
        <ItemImage id="certus_quartz_crystal" scale="2" />
  </BoxAnnotation>

<DiamondAnnotation pos="1 0.5 0.5" color="#00ff00">
        メインネットワークへ
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## 設定

* 最初の<ItemLink id="annihilation_plane" /> (1)にはGUIがなく、設定できませんが、幸運でエンチャントできます。
* 最初の<ItemLink id="storage_bus" /> (2)は<ItemLink id="certus_quartz_crystal" />にフィルタリングされます。
* 2番目の<ItemLink id="storage_bus" />
  (3)は<ItemLink id="certus_quartz_crystal" />にフィルタリングされ、その[優先度](../ae2-mechanics/import-export-storage.md#ストレージの優先度)はメインストレージよりも高く設定されています。

## 仕組み

1. <ItemLink id="annihilation_plane" />は、その前にあるものを破壊しようとしますが、サブネット上の唯一のストレージは<ItemLink id="storage_bus" />であり、<ItemLink id="certus_quartz_crystal" />にフィルタリングされているため、破壊できるのは<ItemLink id="quartz_cluster" />だけです。
4. 最初の<ItemLink id="storage_bus" />は、ケルタスクォーツの水晶を樽の中に保存します。
5. 2番目の<ItemLink id="storage_bus" />は、メインネットワークに樽内のすべてのケルタスクォーツの水晶へのアクセスを提供します。高い[優先度](../ae2-mechanics/import-export-storage.md#ストレージの優先度)に設定されているため、ケルタスクォーツの水晶は、メインストレージではなく、優先的に樽の中に戻されます。
