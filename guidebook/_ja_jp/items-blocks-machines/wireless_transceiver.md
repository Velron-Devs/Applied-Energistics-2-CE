---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: 無線トランシーバー
  icon: wireless_transceiver
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:wireless_transceiver
---

# ME無線トランシーバー

<BlockImage id="wireless_transceiver" scale="4" />

無線トランシーバーは、1つの[ネットワーク](../ae2-mechanics/me-network-connections.md)の離れた部分をケーブルなしでつなぎます。1台が**送信機**になり、残りは何台でも**受信機**になります。全体で[高密度ケーブル](cables.md#高密度ケーブル)のように働きます。

## リンクする

1. それぞれの側にトランシーバーを設置し、ケーブルでネットワークにつなぎます。
2. 1台目を開き、周波数の名前を入力して*設定*を押し、送信機モードに切り替えます。
3. ほかのトランシーバーを開き、同じ名前を入力して、受信機のままにします。

<ItemLink id="memory_card" />を使うとより簡単です。送信機をShiftキーを押しながら右クリックして周波数をコピーし、各受信機を右クリックします。

周波数は、トランシーバーを設置したプレイヤーのものです。ほかのプレイヤーはあなたのトランシーバーを開けません。また、ほかの人が同じ名前を使っても別の周波数になります。1つの周波数の送信機は1台だけで、2台目には警告が表示され、使用されません。

## チャンネルとエネルギー

同じ周波数の受信機は、すべて送信機のチャンネルを共有します。その数は高密度ケーブルと同じです。トランシーバー自体はチャンネルを使いません。ケーブルと同じく、この方法で2つのコントローラーをつながないでください。

トランシーバーはそれぞれエネルギーを消費し、送信機が別のディメンションにある受信機はさらに多く消費します。共通設定には`wirelessTransceiverPowerDrain`、`wirelessTransceiverCrossDimensionDrain`、およびディメンション間のリンクを許可するかどうかを決める`wirelessTransceiverCrossDimension`があります。

## チャンクの読み込み

リンクは、両端が読み込まれている間だけ存在します。トランシーバーはチャンクを読み込まないため、<ItemLink id="spatial_anchor" />を使ってください。

## レシピ

<RecipeFor id="wireless_transceiver" />
