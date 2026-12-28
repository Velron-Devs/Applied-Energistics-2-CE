---
navigation:
  parent: example-setups/example-setups-index.md
  title: アメジスト農場
  icon: minecraft:amethyst_shard
---

# アメジストの栽培

<ItemLink id="growth_accelerator" />はアメジストに作用しますが、<ItemLink id="annihilation_plane" />を使用して[ケルタスの芽](../items-blocks-machines/budding_certus.md)をフィルタリングする通常の方法は、アメジストの芽には作用しません。未成熟のケルタスの芽は<ItemLink id="certus_quartz_dust" />をドロップしますが、未成熟のアメジストの芽は何もドロップしません。そのため、消滅プレーンは常にそれらを破壊します。ネットワークは常に「何も」保存できないためです。

これを回避するには、消滅プレーンにシルクタッチをエンチャントします。その後、未成熟のアメジストの芽は何か(物理的な芽ブロックのさまざまな段階)を*落として*、フィルタリングできるようになります。

<ItemLink id="minecraft:amethyst_cluster" />は、<ItemLink id="formation_plane" />によって再配置され、その後シルクタッチなしで<ItemLink id="annihilation_plane" />によって再破壊され、<ItemLink id="minecraft:amethyst_shard" />を取得する必要があります。

塊の方向性により、形成プレーンの真向かいに固体ブロック面が存在する必要があることに注意してください。

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/amethyst_farm.snbt" />

  <BoxAnnotation color="#dddddd" min="2.7 1 1" max="3 2 2">
        (1)消滅プレーン#1: 設定するためのGUIはありませんが、シルクタッチがエンチャントされています。
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2 1 1" max="2.3 2 2">
        (2)形成プレーン：アメジストの塊にフィルタリングします。
        <ItemImage id="minecraft:amethyst_cluster" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1.3 0.7 1" max="2 1 2">
        (3)消滅プレーン#2：設定するためのGUIはありませんが、幸運でエンチャントできます。
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1 0 1" max="1.3 1 2">
        (4)ストレージバス #1：アメジストの欠片にフィルタリングします。
        <ItemImage id="minecraft:amethyst_shard" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="0 0 .7" max="1 1 1">
        (5)ストレージバス #2：アメジストの欠片にフィルタリングします。メインストレージよりも高い優先度が設定されています。
        <ItemImage id="minecraft:amethyst_shard" scale="2" />
  </BoxAnnotation>

<DiamondAnnotation pos="0 0.5 0.5" color="#00ff00">
        メインネットワークへ
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## 設定

* 最初の<ItemLink id="annihilation_plane" /> (1)にはGUIがなく設定できませんが、シルクタッチをエンチャントする必要があります。
* <ItemLink id="formation_plane" /> (2)は<ItemLink id="minecraft:amethyst_cluster" />にフィルタリングされます。
* 2番目の<ItemLink id="annihilation_plane" /> (3)にはGUIがなく、設定できませんが、幸運でエンチャントできます。
* 最初の<ItemLink id="storage_bus" /> (4)は<ItemLink id="minecraft:amethyst_shard" />にフィルタリングされます。
* 2番目の<ItemLink id="storage_bus" />
  (5)は<ItemLink id="minecraft:amethyst_shard" />にフィルタリングされ、その[優先度](../ae2-mechanics/import-export-storage.md#ストレージの優先度)はメインストレージよりも高く設定されています。

## 仕組み

1. 最初の<ItemLink id="annihilation_plane" />は、その前にあるものを破壊しようとしますが、サブネット上の唯一のストレージはアメジストの塊にフィルターされた<ItemLink id="formation_plane" />であるため、破壊できるのは<ItemLink id="minecraft:amethyst_cluster" />だけです。これが機能するのは、プレーンにシルクタッチがエンチャントされているからです。そうでなければ、成長しきっていない芽は何もドロップしないため、プレーンはそれらも壊せてしまいます。
2. <ItemLink id="formation_plane" />は塊を反対側のブロックに配置します。
3. 2番目の<ItemLink id="annihilation_plane" />は塊を破壊し、<ItemLink id="minecraft:amethyst_shard" />を生成します。
4. 最初の<ItemLink id="storage_bus" />は欠片を樽の中に保管します。技術的には、これをフィルタリングする必要はありません。2番目の消滅プレーンが遭遇するのは、完全に成長した塊だけだからです。
5. 2番目の<ItemLink id="storage_bus" />は、メインネットワークに樽内のすべてのアメジストの欠片へのアクセスを提供します。これは高い[優先度](../ae2-mechanics/import-export-storage.md#ストレージの優先度)に設定されており、アメジストの欠片はメインのストレージではなく、優先的に樽に戻されます。
