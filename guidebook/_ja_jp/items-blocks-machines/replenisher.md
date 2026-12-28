---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: ME Replenisher
  icon: replenisher
  position: 112
categories:
- devices
item_ids:
- ae2:replenisher
---

# ME Replenisher

<BlockImage id="replenisher" scale="8" />

アイテムをストックしておくための大型の<ItemLink id="interface" />です。18個のスロットがあり、それぞれに通常のスタックよりはるかに多くストックできます。設定済みのスロットを中クリックすると数量を設定できます。[チャンネル](../ae2-mechanics/channels.md)を1つ使います。

設定した数量を超えたアイテムをReplenisherに残すか、ネットワークに戻すかをボタンで選べます。

## アップグレード

*   <ItemLink id="crafting_card" />は、足りないアイテムを[自動クラフト](../ae2-mechanics/autocrafting.md)にリクエストします。膨大な数量は、複数の小さなジョブに分けてクラフトします。
*   <ItemLink id="fuzzy_card" />

## 取り外し方

Replenisherを壊したり、レンチで外したり、爆発で壊れたりしても、中身はブロックのアイテムの中に残り、再び設置すると元に戻ります。アップグレードカードだけは別にドロップします。`/setblock`のようにブロックを置き換えるコマンドは、チェストと同じように中身を消してしまいます。

<RecipeFor id="replenisher" />
