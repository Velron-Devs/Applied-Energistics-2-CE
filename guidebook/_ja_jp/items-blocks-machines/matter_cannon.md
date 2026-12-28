---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: マターキャノン
  icon: matter_cannon
  position: 410
categories:
- tools
item_ids:
- ae2:matter_cannon
---

# マターキャノン

<ItemImage id="matter_cannon" scale="4" />

マターキャノンは、<ItemLink id="matter_ball" />や金属塊などの小さなアイテムを発射物として発射できるポータブルレールガンです。ダメージは発射されるアイテムによって異なり、金塊(ダメージ10)などの「重い」アイテムは、マターボール(ダメージ2)などの軽いアイテムよりも多くのダメージを与えます。1ショットあたり1600
AEの基本エネルギーを消費します。

設定オプション「matterCannonBlockDamage」がtrueの場合、キャノンはブロックの硬度と弾薬のダメージに応じてブロックを破壊します。

エネルギーは<ItemLink id="charger" />で再充電できます。

マターキャノンは[ストレージセル](storage_cells.md)のように機能し、その弾薬マガジンは、キャノンを<ItemLink id="chest" />のストレージセルスロットに差し込むことで最も簡単に充填できます。

## アップグレード

マターキャノンは、<ItemLink id="cell_workbench" />を介して挿入される次の[アップグレード](upgrade_cards.md)をサポートします:

*   <ItemLink id="fuzzy_card" />はセルをダメージレベルによって分割したり、アイテムNBTを無視したりできるようにします
*   <ItemLink id="inverter_card" />はフィルターをホワイトリストからブラックリストに切り替えます
*   <ItemLink id="speed_card" />は各ショットで使用されるエネルギーを増加させ、より強力に発射します。
*   <ItemLink id="void_card" />はセルがいっぱいの場合、挿入されたアイテムを無効にします。パーティション分割には注意してください！
*   <ItemLink id="energy_card" />バッテリー容量を増やすために

## レシピ

<RecipeFor id="matter_cannon" />
