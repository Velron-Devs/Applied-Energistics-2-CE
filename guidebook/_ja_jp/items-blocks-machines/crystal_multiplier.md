---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: クリスタルの機械
  icon: certus_quartz_crystal
  position: 318
categories:
- machines
item_ids:
- ae2:crystal_multiplier
- ae2:crystal_multiplier_advanced
- ae2:crystal_multiplier_elite
- ae2:crystal_multiplier_ultimate
- ae2:crystal_processing_machine
- ae2:crystal_processing_machine_advanced
- ae2:crystal_processing_machine_elite
- ae2:crystal_processing_machine_ultimate
- ae2:crystal_crafting_machine
---

# クリスタルの機械

Mekanismを導入すると、結晶用の機械が3つ増えます。いずれもMekanismの素材で作ります。設置した増殖機と加工機は、Mekanismのティアインストーラーで中身を保ったまま次のティアに上げられます。

## クリスタル増殖機

<ItemLink id="crystal_multiplier" />の種スロットに、ケルタスクォーツ、チャージされたケルタスクォーツ、またはフルーシュの結晶を入れます。種は消費されません。結晶16個で並列が1つ増え、並列1つにつき1回の生産で結晶が2個増えます。並列は64までです。種スロットにはすべて同じ種類の結晶が入ります。

| ティア | 速度 | 種スロット | 出力スロット |
| --- | --- | --- | --- |
| 基本 | 1倍 | 1 | 3 |
| 発展 | 2倍 | 2 | 6 |
| 精鋭 | 4倍 | 4 | 9 |
| 究極 | 8倍 | 8 | 12 |

ティアが高いほど、1ティックあたりのエネルギー消費も増えます。<ItemLink id="speed_card" />は並列を増やし、4枚で10倍になります。<ItemLink id="energy_card" />は消費を減らし、4枚で10分の1になります。

## クリスタル加工機

<ItemLink id="crystal_processing_machine" />には、それぞれ独立して動く列が3、5、7、または9列あります。<ItemLink id="inscriber" />で作るプリント回路とプリントシリコンを、プレスなしで作ります。加速カード1枚ごとに時間が半分になり、1ティックあたりのエネルギーが2倍になります。エネルギーカードは消費を減らします。

## クリスタルクラフト機

<ItemLink id="crystal_crafting_machine" />は、3x3のグリッドにあるレシピをエネルギーなしでクラフトします。左側のボタンで、レシピの固定、隣接するインベントリからの不足分の補充、各スロットに入る個数の上限(1、4、16、64)を設定できます。完成品は、正面から見て右側のインベントリに入ります。

## エネルギーと出力

増殖機と加工機は、ネットワークまたはFEケーブルからエネルギーを得ます。生産物はMEネットワークに入ります。左側のボタンで、隣接するインベントリへの搬出に切り替えられます。ネットワークがないときも、そちらに搬出します。出力スロットが満杯になると機械は止まります。<ItemLink id="redstone_card" />を入れると、レッドストーンで制御できます。

<Row>
<BlockImage id="crystal_multiplier" scale="4" />
<BlockImage id="crystal_processing_machine" scale="4" />
<BlockImage id="crystal_crafting_machine" scale="4" />
</Row>
