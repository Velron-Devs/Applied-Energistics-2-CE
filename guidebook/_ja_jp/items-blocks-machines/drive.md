---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: MEドライブ
  icon: drive
  position: 210
categories:
- devices
item_ids:
- ae2:drive
---

# MEドライブ

<GameScene zoom="8" background="transparent">
  <ImportStructure src="../assets/blocks/drive.snbt" />
</GameScene>

ドライブは、[ストレージセル](storage_cells.md)を[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)として使用するために接続するための[デバイス](../ae2-mechanics/devices.md)です。それぞれセルを受け入れる10個のスロットがあります。

何らかの理由でそうしたい場合は、ホッパーやAE2のバスなど、任意のアイテム輸送手段を使って、インベントリにセルを出し入れできます。

<ItemLink id="certus_quartz_wrench" />で回転できます。

## セルのステータスLED

ドライブ内のセルにはステータスを示すLEDが付いています:

| 色 | ステータス |
| :----- | :------------------------------------------------------------------------------- |
| 緑色 | 空 |
| 青色 | 中身あり |
| 橙色 | [タイプ](../ae2-mechanics/bytes-and-types.md)がいっぱいなので、新しいタイプを追加することはできません |
| 赤色 | [バイト](../ae2-mechanics/bytes-and-types.md)がいっぱいなので、これ以上アイテムを挿入できません |
| 黒色 | 電力が無いかドライブに[チャンネル](../ae2-mechanics/channels.md)がありません |

## 優先度

優先度は、GUIの右上にあるレンチをクリックして設定できます。ネットワークに入るアイテムは、最初の宛先として、最も優先度の高いストレージから開始されます。2つのストレージまたはセルの優先度が同じ場合は、すでにそのアイテムが入っている方が優先されます。任意の[パーティション化](cell_workbench.md)されたセルは、他のストレージと同じ優先度グループにある場合、すでにアイテムが含まれているものとして扱われます。ストレージから削除されるアイテムは、最も優先度の低いストレージから削除されます。この優先度システムでは、アイテムがネットワークストレージに挿入されたり、ネットワークストレージから削除されたりすると、優先度の高いストレージがいっぱいになり、優先度の低いストレージが空になります。

## レシピ

<RecipeFor id="drive" />
