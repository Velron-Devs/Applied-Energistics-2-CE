---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: MEエクスポートバス
  icon: export_bus
  position: 220
categories:
- devices
item_ids:
- ae2:export_bus
---

# エクスポートバス

<GameScene zoom="8" background="transparent">
<ImportStructure src="../assets/blocks/export_bus.snbt" />
</GameScene>

エクスポートバスは、[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)からアイテムや流体(アドオンがあればそれ以外のものも)を取り出し、接しているインベントリに送り込みます。

遅延を減らすために、エクスポートバスが最近何かをエクスポートしていない場合、一種の「スリープモード」に入り、低速で動作します。そして、何かを正常にエクスポートすると、起動してフルスピード(1秒あたり4回の操作)まで加速します。

これらは[ケーブルサブパーツ](../ae2-mechanics/cable-subparts.md)です。

## フィルタリング

デフォルトでは、バスは何もエクスポートしません。フィルタースロットに挿入されたアイテムはホワイトリストとして機能し、特定のアイテムをエクスポートできるようになります。

アイテムや流体は、実際にそのアイテムを持っていなくても、JEI/REIからスロットにドラッグできます。

流体コンテナ(バケツや流体タンクなど)を右クリックすると、バケツやタンクのアイテムではなく、その流体がフィルターとして設定されます。

## アップグレード

インポートバスは次の[アップグレード](upgrade_cards.md)をサポートします:

*   <ItemLink id="capacity_card" />はフィルタースロットの数を増やし、フィルターに設定したものをどの順番でエクスポートするかの設定を表示します。
*   <ItemLink id="speed_card" />は操作ごとに移動する物の量を増やします
*   <ItemLink id="fuzzy_card" />はバスがダメージレベルでフィルタリングしたり、アイテムNBTを無視したりできるようにします
*   <ItemLink id="crafting_card" />を使用すると、バスは[自動クラフト](../ae2-mechanics/autocrafting.md)システムにクラフト要求を送信して、必要なアイテムを取得できます。可能な場合はアイテムをストレージから取り出すように設定することも、常に新しいアイテムの作成をリクエストするように設定することもできます。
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
