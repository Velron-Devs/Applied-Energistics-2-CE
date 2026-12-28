---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: モニター
  icon: storage_monitor
  position: 210
categories:
- devices
item_ids:
- ae2:storage_monitor
- ae2:conversion_monitor
---

# モニター

<GameScene zoom="8" background="transparent">
<ImportStructure src="../assets/assemblies/monitors.snbt" />
<IsometricCamera yaw="195" pitch="30" />
</GameScene>

モニターを使用すると、GUIを開かずに、単一のアイテムまたは流体タイプを視覚化して操作できます。

モニターは取り付けられている[ケーブル](cables.md)の色を継承します。

モニターが床または天井にある場合は、<ItemLink id="certus_quartz_wrench" />を使用して回転させることができます。

これらは[ケーブルサブパーツ](../ae2-mechanics/cable-subparts.md)です。

# ストレージモニター

アイテムまたは流体とその数量を表示します。農場の隣か何かに置いてください...

[チャンネル](../ae2-mechanics/channels.md)は**必要ありません**。

キー割り当て：

*   アイテムを右クリックするか、流体コンテナーをダブルクリックして、モニターをそのアイテム/流体に設定します。
*   モニターをクリアするには、空の手で右クリックします。
*   空いている手でShiftキーを押しながら右クリックすると、モニターがロックされます。

## レシピ

<RecipeFor id="storage_monitor" />

# 変換モニター

変換モニターはストレージモニターに似ていますが、構成されたアイテムを挿入または抽出できます。

設定されたアイテムが[自動クラフト可能](../ae2-mechanics/autocrafting.md)であり、保管場所にアイテムがない場合、アイテムを取得しようとすると、代わりに作成する量を指定するUIが開きます。

[チャンネル](../ae2-mechanics/channels.md)が**必要です**。

追加のキー割り当て:

*   左クリックすると、設定されたアイテムを1スタック取り出します(ストレージにない場合は、そのアイテムのクラフトをリクエストします)。
*   任意のアイテムを右クリックすると、そのアイテムが挿入されます。
*   空いている手で右クリックすると、設定されたアイテムがすべてインベントリから挿入されます。

## レシピ

<RecipeFor id="conversion_monitor" />
