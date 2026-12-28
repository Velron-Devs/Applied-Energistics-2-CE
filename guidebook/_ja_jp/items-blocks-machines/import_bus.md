---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: MEインポートバス
  icon: import_bus
  position: 220
categories:
- devices
item_ids:
- ae2:import_bus
---

# インポートバス

<GameScene zoom="8" background="transparent">
<ImportStructure src="../assets/blocks/import_bus.snbt" />
</GameScene>

インポートバスは、アイテムと流体(およびアドオンが指定されている場合はその他のもの)をインベントリから取得し、それらを[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)に送信します。

遅延を減らすために、インポートバスが最近何かをインポートしていない場合、インポートバスは一種の「スリープモード」に入り、低速で動作します。そして、何かを正常にインポートすると、起動してフルスピード(1秒あたり4回の操作)まで加速します。

これらは[ケーブルサブパーツ](../ae2-mechanics/cable-subparts.md)です。

## フィルタリング

デフォルトでは、バスはアクセスできるものを何でもインポートします。フィルタースロットに挿入されたアイテムはホワイトリストとして機能し、特定のアイテムのみをインポートできるようになります。

アイテムや流体は、実際にそのアイテムを持っていなくても、JEI/REIからスロットにドラッグできます。

流体コンテナ(バケツや流体タンクなど)を右クリックすると、バケツやタンクのアイテムではなく、その流体がフィルターとして設定されます。

## アップグレード

インポートバスは次の[アップグレード](upgrade_cards.md)をサポートします:

*   <ItemLink id="capacity_card" />はフィルタースロットの数を増やします
*   <ItemLink id="speed_card" />は操作ごとに移動する物の量を増やします
*   <ItemLink id="fuzzy_card" />はバスがダメージレベルでフィルタリングしたり、アイテムNBTを無視したりできるようにします
*   <ItemLink id="inverter_card" />はフィルターをホワイトリストからブラックリストに切り替えます
*   <ItemLink id="redstone_card" />はレッドストーン制御を追加し、高い信号、低い信号、または信号ごとに1回アクティブにできるようにします

## 速度

| 加速カード | 操作ごとに移動されるアイテム |
|:-------------------|:--------------------------|
| 0 | 1 |
| 1 | 8 |
| 2 | 32 |
| 3 | 64 |
| 4 | 96 |

## レシピ

<RecipeFor id="import_bus" />
