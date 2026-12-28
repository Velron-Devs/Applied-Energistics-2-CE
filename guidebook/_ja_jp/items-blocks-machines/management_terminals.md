---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: ドライブターミナルとフィルターターミナル
  icon: drive_terminal
  position: 211
categories:
- devices
item_ids:
- ae2:drive_terminal
- ae2:filter_terminal
---

# ドライブターミナルとフィルターターミナル

どちらも、ネットワークの他のデバイスを1か所で管理する[ケーブルサブパーツ](../ae2-mechanics/cable-subparts.md)で、[チャンネル](../ae2-mechanics/channels.md)を1つ使います。[無線ターミナル](wireless_terminals.md)版もあります。

## ME Drive Terminal

<ItemImage id="drive_terminal" scale="4" />

ネットワーク上のすべての<ItemLink id="drive" />を、名前、位置、優先度、セルとともに一覧表示します。ドライブまで歩かなくても、セルを取り出したり、入れたり、入れ替えたりできます。インベントリのセルをShift+クリックすると、最初の空きスロットに入ります。検索欄では、ドライブの名前、位置、セルの名前を検索できます。

<RecipeFor id="drive_terminal" />

## ME Filter Terminal

<ItemImage id="filter_terminal" scale="4" />

ネットワーク上のすべての<ItemLink id="storage_bus" />、<ItemLink id="import_bus" />、<ItemLink id="export_bus" />、<ItemLink id="formation_plane" />のフィルターを、それぞれが向いているブロックとともに一覧表示します。

* 何かを持ってフィルタースロットをクリックするとそのアイテムを、中身の入った容器で右クリックするとその中身をフィルターに設定します
* 何も持たずにクリックするか、Shift+クリックするとスロットが空になります
* 星をクリックすると、そのデバイスがリストの先頭に固定されます

<RecipeFor id="filter_terminal" />
