---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: エネルギーセル
  icon: energy_cell
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:energy_cell
- ae2:dense_energy_cell
- ae2:mega_energy_cell
- ae2:creative_energy_cell
---

# エネルギーセル

<Row gap="20">
  <BlockImage id="energy_cell" scale="8" p:fullness="4" />

  <BlockImage id="dense_energy_cell" scale="8" p:fullness="4" />

  <BlockImage id="mega_energy_cell" scale="8" p:fullness="4" />

  <BlockImage id="creative_energy_cell" scale="8" />
</Row>

エネルギーセルは、ネットワークにさらに多くの[エネルギー](../ae2-mechanics/energy.md)ストレージを提供します。ある程度のエネルギーバッファがあれば、大量のアイテムが挿入または抽出されるときにエネルギー消費の急増を緩和できます。また、大量のエネルギーストレージがあれば、エネルギーが生成されていないとき(夜間のソーラーパネル使用時など)にネットワークを実行したり、[空間ストレージ](../ae2-mechanics/spatial-io.md)の大量の瞬間エネルギー消費を処理したりできます。

## 残量バー

<Row>
<BlockImage id="energy_cell" scale="4" p:fullness="0" />
<BlockImage id="energy_cell" scale="4" p:fullness="1" />
<BlockImage id="energy_cell" scale="4" p:fullness="2" />
<BlockImage id="energy_cell" scale="4" p:fullness="3" />
<BlockImage id="energy_cell" scale="4" p:fullness="4" />
</Row>

セルの側面にあるバーは、セルが持つエネルギーの量に対応します。

*   充電量が25%以下の場合は0
*   充電量が25%から50%の場合は1
*   充電量が50%から75%の場合は2
*   充電量が75%から99%の場合は3
*   充電量が99%以上の場合は4

## セルの種類

*   <ItemLink id="energy_cell" />は200k AEを保存でき、ほとんどのユースケースでは1つで十分であり、通常のネットワーク使用時の電力サージに簡単に対応できます。
*   <ItemLink id="dense_energy_cell" />は1.6M
    AEを蓄えることができ、蓄えられた電力でネットワークを稼働させたい場合や、大規模な[空間ストレージ](../ae2-mechanics/spatial-io.md)セットアップの大量の瞬間エネルギー消費を処理したい場合に使用します。
*   <ItemLink id="mega_energy_cell" />は、濃縮エネルギーセル8個分にあたる12.8M AEを蓄えられます。
*   <ItemLink id="creative_energy_cell" />は、無制限の電力などを提供する、テスト用のクリエイティブアイテムです。

## レシピ

<Row>
  <RecipeFor id="energy_cell" />

  <RecipeFor id="dense_energy_cell" />

  <RecipeFor id="mega_energy_cell" />
</Row>
