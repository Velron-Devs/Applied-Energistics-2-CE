---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: MEスポナー
  icon: me_spawner
  position: 312
categories:
- machines
item_ids:
- ae2:me_spawner
- ae2:spawner_controller
- ae2:experience_liquefier
- ae2:experience_crystal
- ae2:experience_crystal_block
- ae2:experience_conversion_card
- ae2:experience_differentiation_card
- ae2:probability_card
- ae2:looting_card
- ae2:compressed_looting_card
- ae2:ultimate_looting_card
- ae2:spawner_cell_1k
- ae2:spawner_cell_4k
- ae2:spawner_cell_16k
- ae2:spawner_cell_64k
- ae2:spawner_cell_256k
- ae2:monster_disk_1k
- ae2:monster_disk_4k
- ae2:monster_disk_16k
- ae2:monster_disk_64k
- ae2:monster_disk_256k
---

# MEスポナー

<Row>
  <BlockImage id="me_spawner" scale="4" />
  <BlockImage id="spawner_controller" scale="4" />
  <BlockImage id="experience_liquefier" scale="4" />
</Row>

<ItemLink id="me_spawner" />は、モブをスポーンさせずにそのドロップ品を生み出します。1つ目のスロットにスポーンエッグか
<ItemLink id="monster_disk_1k" />を入れてください。2つ目のスロットの剣やツールはモブを「倒す」ために使われるので、エンチャントが
適用され、プレイヤーが倒したときにしか出ないドロップ品も手に入ります。耐久値は減りません。
Apotheosisがある場合、レアリティの付いた武器は、1サイクルごとにそのレベルの宝石とクラフト素材も1つずつ生み出します。より良いものが出ることもあります。

*   10秒ごとに動作します。<ItemLink id="speed_card" />1枚ごとに時間が半分になります (最大4枚)。
*   1サイクルにつき、モブ1種類あたり100,000 AEを消費します (設定の`spawnerEnergyCost`)。
    [チャンネル](../ae2-mechanics/channels.md)が必要で、ネットワークの外からのエネルギーを蓄える2,000,000 AEのバッファを持ちます。
*   生成物はネットワークか、有効な面に隣接するコンテナだけに送られます。入りきらない分は破棄されます。
*   tick加速装置を使っても動作の頻度は上がりません。最大64倍の倍率がたまるだけです。
*   <ItemLink id="probability_card" />: ルートテーブルにあるすべてのものが最大数でドロップし、通常の抽選で出たそれ以外のアイテムも
    記憶されます。
*   <ItemLink id="looting_card" /> (2倍)、<ItemLink id="compressed_looting_card" /> (6倍)、
    <ItemLink id="ultimate_looting_card" /> (9倍): それぞれ3枚まで入りますが、掛け合わされるのは効果の高い3枚だけです。
*   追加のドロップ品があるモブもいます。ヒツジは羊毛、ウォーデンは残響の欠片、ウィザーはネザースター、エンダードラゴンは卵を落とします。

## スポナーコントローラー

<ItemLink id="spawner_controller" />は、スポナーがネットワークに送るものをすべて管理します。ネットワークに複数あっても、動作するのは
1台だけです。

*   何も登録していなければ、すべて通します。登録すると、そのアイテムだけを通し、残りは破棄します。
*   <ItemLink id="inverter_card" />を入れると、登録したアイテムのほうが破棄されます。
*   <ItemLink id="experience_conversion_card" />を入れると、破棄されるアイテムが<ItemLink id="experience_crystal" />に変わります。
*   コントローラーのドロップ増加カードは、生成物をさらに増やします。
*   <ItemLink id="capacity_card" />を入れると、7行すべてを使えます。

## モンスターディスク

スニークしながらモブを右クリックすると、ディスクに追加します。スニークしながら空中を右クリックすると、自分の討伐数の統計をディスクに
写し、そのまま空中を右クリックすると中身を表示します。討伐数が「1000÷最大体力」を超えたモブは、スポナーで使えます。ディスクを
スポーンエッグと一緒にクラフトすると、すぐに使える状態でそのモブを追加します。ディスクには1、4、16、64、256種類のモブが入ります。

## 経験値

<ItemLink id="experience_crystal" />を使うと3から11の経験値を得ます (スニーク中はスタックごと)。ガラス瓶と一緒にクラフトすると
エンチャントの瓶になります。<ItemLink id="experience_crystal_block" />は1レベル分です。

<ItemLink id="experience_liquefier" />は、クリスタル9個またはクリスタルブロック1個をバケツ1杯分の液体経験値に変えます。1サイクルは
10,000 AEで10秒かかり、中のクリスタルをまとめて変換します。加速カード1枚ごとに時間が4分の1になります。クリスタルはどの面からでも
パイプで搬入できます。液体はネットワークか有効な面に送られ、空きがない間はタンクに残ります。
<ItemLink id="experience_differentiation_card" />を入れると、ほかのModの液体経験値も作れます。

## レシピ

<Row>
  <RecipeFor id="me_spawner" />
  <RecipeFor id="spawner_controller" />
  <RecipeFor id="experience_liquefier" />
</Row>

<Row>
  <RecipeFor id="experience_conversion_card" />
  <RecipeFor id="experience_differentiation_card" />
  <RecipeFor id="probability_card" />
</Row>

<Row>
  <RecipeFor id="looting_card" />
  <RecipeFor id="compressed_looting_card" />
  <RecipeFor id="ultimate_looting_card" />
</Row>

<Row>
  <RecipeFor id="spawner_cell_1k" />
  <RecipeFor id="spawner_cell_4k" />
  <RecipeFor id="monster_disk_1k" />
</Row>

<Row>
  <RecipeFor id="experience_crystal_block" />
</Row>
