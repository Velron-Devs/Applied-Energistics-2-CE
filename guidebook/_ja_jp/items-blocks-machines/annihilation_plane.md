---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: 消滅プレーン
  icon: annihilation_plane
  position: 210
categories:
- devices
item_ids:
- ae2:annihilation_plane
---

# 消滅プレーン

<GameScene zoom="8" background="transparent">
<ImportStructure src="../assets/blocks/annihilation_plane.snbt" />
</GameScene>

消滅プレーンはブロックを破壊し、アイテムを拾います。<ItemLink id="import_bus" />と同様に動作し、[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)にアイテムを送り込みます。アイテムを拾うには、プレーンの面に衝突する必要があり、エリア内で拾うことはできません。

消滅プレーンは、あらゆるツルハシのエンチャントでエンチャントできるため、一部のプレーンに非常に高いレベルの幸運を適用し、[鉱石処理を自動化](../example-setups/ore-fortuner.md)して、Modpackで許可されている場合は実行できます。また、シルクタッチは期待どおりに機能し、効率強化はブロックを壊すエネルギーコストを減らし、耐久力は一定の確率でエネルギーを消費しないようにします。

これらは[ケーブルサブパーツ](../ae2-mechanics/cable-subparts.md)です。

**チャンク獲得時に偽のプレイヤーを有効にすることを忘れないでください**

## フィルタリング

消滅プレーンは、結果として生じるドロップ/アイテムをネットワーク内に保存できる場合にのみ、ブロックを破壊したりアイテムを拾ったりします。つまり、フィルタリングするには、*そのネットワークに保存できるものを制限する必要があります*。多くの場合、[サブネットワーク](../ae2-mechanics/subnetworks.md)に置くことになるでしょう。これを実現するには、<ItemLink id="storage_bus" />または[セル](../items-blocks-machines/storage_cells.md)を[パーティション化](cell_workbench.md)します。

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/annihilation_filtering.snbt" />

  <DiamondAnnotation pos="1 0.5 0.5" color="#00ff00">
        破壊したいものからドロップされるものにフィルタリングされます。
  </DiamondAnnotation>

  <DiamondAnnotation pos=".5 0.5 2.5" color="#00ff00">
        破壊したいものからドロップに分割されます。
  </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

繰り返しになりますが、これは*アイテムドロップ*によってフィルタリングされるため、たとえば、<ItemLink id="minecraft:amethyst_cluster" />の破壊をフィルタリングしたい場合、シルクタッチでエンチャントされたプレーンが必要です。そうでない場合、ネットワークは常に「何も」を保存できるため、プレーンは何をしてもそれらを破壊します。

## レシピ

<RecipeFor id="annihilation_plane" />
