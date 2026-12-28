---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: アップグレードカード
  icon: speed_card
  position: 410
categories:
- tools
item_ids:
- ae2:basic_card
- ae2:advanced_card
- ae2:redstone_card
- ae2:capacity_card
- ae2:void_card
- ae2:fuzzy_card
- ae2:speed_card
- ae2:inverter_card
- ae2:crafting_card
- ae2:equal_distribution_card
- ae2:energy_card
- ae2:greater_energy_card
---

# アップグレードカード

<Row>
  <ItemImage id="redstone_card" scale="2" />

  <ItemImage id="capacity_card" scale="2" />

  <ItemImage id="void_card" scale="2" />

  <ItemImage id="fuzzy_card" scale="2" />

  <ItemImage id="speed_card" scale="2" />

  <ItemImage id="inverter_card" scale="2" />

  <ItemImage id="crafting_card" scale="2" />

  <ItemImage id="equal_distribution_card" scale="2" />

  <ItemImage id="energy_card" scale="2" />

  <ItemImage id="greater_energy_card" scale="2" />
</Row>

アップグレードカードは、AE2[デバイス](../ae2-mechanics/devices.md)とマシンの動作を変更し、速度を上げたり、フィルター容量を改善したり、レッドストーン制御を有効にしたりします。

## カードコンポーネント

<Row>
  <ItemImage id="basic_card" scale="2" />

  <ItemImage id="advanced_card" scale="2" />
</Row>

カードは基本または上級カードベースで作成されます

<Row>
  <RecipeFor id="basic_card" />

  <RecipeFor id="advanced_card" />
</Row>

## レッドストーンカード

<ItemImage id="redstone_card" scale="2" />

レッドストーンカードはレッドストーン制御を追加し、デバイスのGUIにさまざまなレッドストーン条件を切り替えるための切り替えボタンを追加します。

<RecipeFor id="redstone_card" />

## 容量カード

<ItemImage id="capacity_card" scale="2" />

容量カードは、インポートバス、エクスポートバス、ストレージバス、形成プレーンのフィルタースロットの数を増やします。

<RecipeFor id="capacity_card" />

## オーバーフロー破棄カード

<ItemImage id="void_card" scale="2" />

オーバーフロー破棄カードは、<ItemLink id="cell_workbench" />の[ストレージセル](storage_cells.md)に適用でき、セルがいっぱいになると、入ってくるアイテムを削除します。(必ずセルを[パーティション分割](cell_workbench.md)してください！)等分配カードと組み合わせると、他のアイテムのセクションが空であっても、セルの特定のアイテムのセクションがいっぱいになるとアイテムは無効になります。

<RecipeFor id="void_card" />

## ファジーカード

<ItemImage id="fuzzy_card" scale="2" />

ファジーカードを使用すると、フィルター付きのデバイスやツールで、ダメージレベルでフィルターしたり、アイテムのNBTを無視したりできるため、ダメージレベルやエンチャントに関係なくすべての鉄の斧をエクスポートしたり、完全に修復されたダイヤモンドの剣ではなく、損傷したダイヤモンドの剣だけをエクスポートしたりできます。

以下は、ファジーダメージ比較モッドの動作例です。左側はバス構成、上部は比較対象項目です。

| 25% | 10%損傷したツルハシ | 30%損傷したツルハシ | 80%損傷したツルハシ | 完全に修復されたツルハシ |
| ---------------------- | ------------------- | ------------------- | ------------------- | ------------------- |
| 壊れかけのツルハシ | ✅ | \*\*\*\* | \*\*\*\* | \*\*\*\* |
| 完全に修復されたツルハシ | \*\*\*\* | ✅ | ✅ | ✅ |

| 50% | 10%損傷したツルハシ | 30%損傷したツルハシ | 80%損傷したツルハシ | 完全に修復されたツルハシ |
| ---------------------- | ------------------- | ------------------- | ------------------- | ------------------- |
| 壊れかけのツルハシ | ✅ | ✅ | \*\*\*\* | \*\*\*\* |
| 完全に修復されたツルハシ | \*\*\*\* | \*\*\*\* | ✅ | ✅ |

| 75% | 10%損傷したツルハシ | 30%損傷したツルハシ | 80%損傷したツルハシ | 完全に修復されたツルハシ |
| ---------------------- | ------------------- | ------------------- | ------------------- | ------------------- |
| 壊れかけのツルハシ | ✅ | ✅ | \*\*\*\* | \*\*\*\* |
| 完全に修復されたツルハシ | \*\*\*\* | | ✅ | ✅ |

| 99% | 10%損傷したツルハシ | 30%損傷したツルハシ | 80%損傷したツルハシ | 完全に修復されたツルハシ |
| ---------------------- | ------------------- | ------------------- | ------------------- | ------------------- |
| 壊れかけのツルハシ | ✅ | ✅ | ✅ | \*\*\*\* |
| 完全に修復されたツルハシ | \*\*\*\* | \*\*\*\* | \*\*\*\* | ✅ |

| 無視 | 10%損傷したツルハシ | 30%損傷したツルハシ | 80%損傷したツルハシ | 完全に修復されたツルハシ |
| ---------------------- | ------------------- | ------------------- | ------------------- | ------------------- |
| 壊れかけのツルハシ | ✅ | ✅ | ✅ | **✅** |
| 完全に修復されたツルハシ | **✅** | **✅** | **✅** | ✅ |

<RecipeFor id="fuzzy_card" />

## 加速カード

<ItemImage id="speed_card" scale="2" />

加速カードは動作を速くします。インポートバスとエクスポートバスは1回の動作で運べるアイテムが増え、刻印機と分子組立機は作業が速くなります。

<RecipeFor id="speed_card" />

## 反転カード

<ItemImage id="inverter_card" scale="2" />

反転カードは、デバイスとツールのフィルターをホワイトリストからブラックリストに切り替えます。

<RecipeFor id="inverter_card" />

## クラフトカード

<ItemImage id="crafting_card" scale="2" />

クラフトカードを使用すると、デバイスは[自動クラフト](../ae2-mechanics/autocrafting.md)システムにクラフト要求を送信して、必要なアイテムを取得できます。

<RecipeFor id="crafting_card" />

## 等分配カード

<ItemImage id="equal_distribution_card" scale="2" />

等分配カードは<ItemLink id="cell_workbench" />で[ストレージセル](storage_cells.md)に入れることができ、カードの[パーティション](cell_workbench.md)に設定された内容に基づいて、セルを同じ大きさの区画に分けます。これにより、1種類のアイテムがセルを埋め尽くすのを防ぎます。

<RecipeFor id="equal_distribution_card" />

## エネルギーカード

<ItemImage id="energy_card" scale="2" />

エネルギーカードは、ポータブルターミナルなどの特定のツールにエネルギー貯蔵量を追加し、<ItemLink id="vibration_chamber" />の効率を高めます。

<RecipeFor id="energy_card" />

## Greater Energy Card

<ItemImage id="greater_energy_card" scale="2" />

Greater Energy Cardは、エネルギーカード8枚分のエネルギー容量を追加します。同じツールやポータブルセルに入れられますが、<ItemLink id="vibration_chamber" />には入れられません。

<RecipeFor id="greater_energy_card" />
