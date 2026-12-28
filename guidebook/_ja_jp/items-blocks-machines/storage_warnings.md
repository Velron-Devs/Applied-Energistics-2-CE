---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: ストレージの警告
  icon: drive
  position: 211
categories:
- devices
---

# ストレージの警告

ターミナルを開くと、ネットワークの<ItemLink id="drive" />と<ItemLink id="chest" />にある[ストレージセル](storage_cells.md)、または開いたポータブルセルが確認されます。ある種類のリソース（アイテム、流体など）の[バイトまたはタイプ](../ae2-mechanics/bytes-and-types.md)の空きが10%以下の場合、先に警告が表示されます。*無視*を押すとターミナルに進みます。

同じ種類のリソースのセルはまとめて計算されます。次のものは確認されません。

* <ItemLink id="void_card" />を入れたセル。いっぱいになることが前提のためです。
* [タイプレスセル](typeless_and_large_cells.md)のタイプ。ただし、サーバーが上限を設けている場合は確認されます。
* [無限セル](infinity_cells.md)、バルクセル、<ItemLink id="storage_bus" />の先にあるもの。

# 警告を選ぶ

警告画面の*警告を選ぶ*、またはターミナルの設定にある*ストレージの警告*タブで、すべての警告、または一部のリソースの警告だけをオフにできます。設定はプレイヤーごとに異なります。

割合は、サーバーの共通設定の`storageWarningThreshold`で決まります。

これとは別に、ドライブやMEチェストのセルがいっぱいになると、その所有者にチャットでメッセージが届きます。これは`notifyFullStorageCells`オプションです。
