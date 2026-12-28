---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: MEチェスト
  icon: chest
  position: 210
categories:
- devices
item_ids:
- ae2:chest
---

# MEチェスト

<GameScene zoom="8" background="transparent">
<ImportStructure src="../assets/blocks/chest.snbt" />
</GameScene>

MEチェストは、<ItemLink id="terminal" />、<ItemLink id="drive" />、および<ItemLink id="energy_acceptor" />を備えたミニチュアネットワークのように機能します。小さなストレージネットワークとして使用することもできますが、容量が1つの[ストレージセル](../items-blocks-machines/storage_cells.md)のみであるため、その実用性は限られています。

代わりに、内部に搭載されたストレージセルと具体的にやりとりする場合に役立ちます。統合されたターミナルはマウントされたドライブ内のアイテムのみを表示およびアクセスできますが、一般ネットワーク上の[デバイス](../ae2-mechanics/devices.md)はMEチェストを含むすべての[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)内のアイテムにアクセスできます。

2つの異なるGUIがあり、アイテムの輸送に適しています。上部のターミナルを操作すると、統合されたターミナルが開きます。この面からマウントされたストレージセルにアイテムを挿入することはできますが、取り出すことはできません。他の面とやりとりすると、ストレージセルのスロットと優先度設定を含むGUIが開きます。セルは、セルスロットのある面からのみアイテムロジスティクスによって挿入および取り外すことができます。

<ItemLink id="certus_quartz_wrench" />で回転できます。

AEエネルギー貯蔵バッファが小さいので、[エネルギーセル](../items-blocks-machines/energy_cells.md)のあるネットワークに接続されていない場合は、

ターミナルは<ItemLink id="color_applicator" />を使用して色付けできます。

<GameScene zoom="6" background="transparent">
<ImportStructure src="../assets/assemblies/chest_color.snbt" />
<IsometricCamera yaw="195" pitch="30" />
</GameScene>

## 設定

MEチェストには、<ItemLink id="terminal" />または<ItemLink id="crafting_terminal" />と同じ設定がすべてあります。ただし、<ItemLink id="view_cell" />には対応していません。

## セルのステータスLED

チェストのセルにはステータスを示すLEDが付いています:

| 色 | ステータス |
| :----- | :------------------------------------------------------------------------------- |
| 緑色 | 空 |
| 青色 | 中身あり |
| 橙色 | [タイプ](../ae2-mechanics/bytes-and-types.md)がいっぱいなので、新しいタイプを追加することはできません |
| 赤色 | [バイト](../ae2-mechanics/bytes-and-types.md)がいっぱいなので、これ以上アイテムを挿入できません |
| 黒色 | 電力が無いかドライブに[チャンネル](../ae2-mechanics/channels.md)がありません |

## 優先度

セルスロットGUIの右上にあるレンチをクリックすると、優先度を設定できます。ネットワークに入るアイテムは、最初の宛先として、最も優先度の高いストレージから開始されます。同じ優先順位を持つ2つのストレージやセルがある場合、そのうちの1つに既にその種類のアイテムが含まれていれば、そのアイテムは他のどのストレージよりもそのストレージを優先します。任意の[パーティション化](cell_workbench.md)されたセルは、他のストレージと同じ優先度グループにある場合、すでにアイテムが含まれているものとして扱われます。ストレージから削除されるアイテムは、最も優先度の低いストレージから削除されます。この優先度システムでは、アイテムがネットワークストレージに挿入されたり、ネットワークストレージから削除されたりすると、優先度の高いストレージがいっぱいになり、優先度の低いストレージが空になります。

## レシピ

<RecipeFor id="chest" />
