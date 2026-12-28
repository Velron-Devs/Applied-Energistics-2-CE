---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: ストレージセル
  icon: item_storage_cell_1k
  position: 410
categories:
- tools
item_ids:
- ae2:item_cell_housing
- ae2:fluid_cell_housing
- ae2:cell_component_1k
- ae2:cell_component_4k
- ae2:cell_component_16k
- ae2:cell_component_64k
- ae2:cell_component_256k
- ae2:item_storage_cell_1k
- ae2:item_storage_cell_4k
- ae2:item_storage_cell_16k
- ae2:item_storage_cell_64k
- ae2:item_storage_cell_256k
- ae2:fluid_storage_cell_1k
- ae2:fluid_storage_cell_4k
- ae2:fluid_storage_cell_16k
- ae2:fluid_storage_cell_64k
- ae2:fluid_storage_cell_256k
---

# ストレージセル

<Column>
  <Row>
    <ItemImage id="item_storage_cell_1k" scale="4" />

    <ItemImage id="item_storage_cell_4k" scale="4" />

    <ItemImage id="item_storage_cell_16k" scale="4" />

    <ItemImage id="item_storage_cell_64k" scale="4" />

    <ItemImage id="item_storage_cell_256k" scale="4" />
  </Row>

  <Row>
    <ItemImage id="fluid_storage_cell_1k" scale="4" />

    <ItemImage id="fluid_storage_cell_4k" scale="4" />

    <ItemImage id="fluid_storage_cell_16k" scale="4" />

    <ItemImage id="fluid_storage_cell_64k" scale="4" />

    <ItemImage id="fluid_storage_cell_256k" scale="4" />
  </Row>
</Column>

ストレージセルは、Applied Energisticsにおける主要なストレージ方法の1つです。これらは<ItemLink id="drive" />または<ItemLink id="chest" />に収納されます。

バイトとタイプの容量については、[バイトとタイプ](../ae2-mechanics/bytes-and-types.md)を参照してください。

セルが空の場合、セルを手に持ってShift+右クリックすると、筐体からストレージコンポーネントを取り外せます。

<Row>
    <Recipe id="upgrade/item_storage_cell_1k_to_4k" />

    ストレージセルをクラフトグリッド内の上位レベルのストレージコンポーネントと組み合わせることで、ストレージセルを上位レベルにアップグレードできます。それらのコンテンツは保持され、下位層のコンポーネントが返されます。
</Row>

## さまざまなタイプの数によるストレージ容量

[タイプの初期コスト](../ae2-mechanics/bytes-and-types.md)は、1つのタイプを保持するセルが、63種類すべてを使用しているセルの2倍を保持できるほどです。

| セル | 1個のタイプの使用セルの合計容量 | 63個のタイプの使用セル容量の合計 |
| ---------------------------------------- | ----------------------------------------: | ------------------------------------------: |
| <ItemLink id="item_storage_cell_1k" /> | 8,128 | 4,160 |
| <ItemLink id="item_storage_cell_4k" /> | 32,512 | 16,640 |
| <ItemLink id="item_storage_cell_16k" /> | 130,048 | 66,560 |
| <ItemLink id="item_storage_cell_64k" /> | 520,192 | 266,240 |
| <ItemLink id="item_storage_cell_256k" /> | 2,080,768 | 1,064,960 |


## パーティション設定

<ItemLink id="storage_bus" />と同じように、セルにもフィルターを設定して、特定のアイテムだけを受け入れるようにできます。これは<ItemLink id="cell_workbench" />で行われます。

実際にアイテムを持っていなくても、JEI/REIからスロットにアイテムをドラッグできます。

## アップグレード

ストレージセルは、<ItemLink id="cell_workbench" />を介して挿入される次の[アップグレード](upgrade_cards.md)をサポートします:

*   <ItemLink id="fuzzy_card" />(流体セルでは利用できません)セルをダメージレベルによって分割したり、アイテムNBTを無視したりすることができます。
*   <ItemLink id="inverter_card" />はフィルターをホワイトリストからブラックリストに切り替えます
*   <ItemLink id="equal_distribution_card" />は各タイプに同じ量のセルのバイトスペースを割り当てるため、1つのタイプがセル全体を埋めることはできません。
*   <ItemLink id="void_card" />は、セルがいっぱいの場合(または等分配カードの場合は特定のタイプの割り当てスペースがいっぱいの場合)に挿入されたアイテムを無効にします。これは、ファームのバックアップを停止するのに役立ちます。パーティション分割には注意してください！
*   ポータブルセルはバッテリー容量を増やすために<ItemLink id="energy_card" />を受け入れることができます

## 着色

ポータブルアイテムと流体セルは、染料と一緒にクラフトすることで、革の防具に似た色にすることができます。

# ハウジング

セルは、ストレージコンポーネントとハウジングを使用して作成することも、ストレージコンポーネントの周囲にハウジングのレシピを使用して作成することもできます:

<Row>
  <Recipe id="network/cells/item_storage_cell_1k" />

  <Recipe id="network/cells/item_storage_cell_1k_storage" />
</Row>

ハウジング自体は次のように作られています:

<Row>
  <RecipeFor id="item_cell_housing" />

  <RecipeFor id="fluid_cell_housing" />
</Row>

# ストレージコンポーネント

ストレージコンポーネントはすべてのAE2セルの中核であり、セルの容量を決定します。各段階の容量は4倍になり、コストは前の段階の3倍になります。

<Column>
  <Row>
    <RecipeFor id="cell_component_1k" />

    <RecipeFor id="cell_component_4k" />

    <RecipeFor id="cell_component_16k" />
  </Row>

  <Row>
    <RecipeFor id="cell_component_64k" />

    <RecipeFor id="cell_component_256k" />
  </Row>
</Column>

# アイテムストレージセル

アイテムストレージセルには最大63種類のアイテムを保管でき、すべての標準容量で利用できます。

<Column>
  <Row>
    <Recipe id="network/cells/item_storage_cell_1k_storage" />

    <Recipe id="network/cells/item_storage_cell_4k_storage" />

    <Recipe id="network/cells/item_storage_cell_16k_storage" />
  </Row>

  <Row>
    <Recipe id="network/cells/item_storage_cell_64k_storage" />

    <Recipe id="network/cells/item_storage_cell_256k_storage" />
  </Row>
</Column>

## ポータブルアイテムストレージ

ポケットに入る小さな<ItemLink id="chest" />、あるいはバックパックのようなものです。<ItemLink id="charger" />で充電できます

標準的なストレージセルとは異なり、これらのセルはバイト容量が増加するにつれてタイプ容量が実際に*減少*し、合計バイト容量は半分になります。

すべてのセルが受け取ることができるアップグレードカードに加えて、これらのセルは<ItemLink id="energy_card" />も受け入れて内部バッテリーをアップグレードすることもできます。

<Column>
  <Row>
    <RecipeFor id="portable_item_cell_1k" />

    <RecipeFor id="portable_item_cell_4k" />

    <RecipeFor id="portable_item_cell_16k" />
  </Row>

  <Row>
    <RecipeFor id="portable_item_cell_64k" />

    <RecipeFor id="portable_item_cell_256k" />
  </Row>
</Column>

# 流体ストレージセル

液体ストレージセルは最大5種類の異なる流体を保管でき、すべての標準容量で利用できます。

<Column>
  <Row>
    <Recipe id="network/cells/fluid_storage_cell_1k_storage" />

    <Recipe id="network/cells/fluid_storage_cell_4k_storage" />

    <Recipe id="network/cells/fluid_storage_cell_16k_storage" />
  </Row>

  <Row>
    <Recipe id="network/cells/fluid_storage_cell_64k_storage" />

    <Recipe id="network/cells/fluid_storage_cell_256k_storage" />
  </Row>
</Column>

## ポータブル流体ストレージ

ポケットに入る小さな<ItemLink id="chest" />、あるいはバックパックのようなものです。<ItemLink id="charger" />で充電できます

標準的なストレージセルとは異なり、これらのセルはバイト容量が増加するにつれてタイプ容量が実際に*減少*し、合計バイト容量は半分になります。

すべてのセルが受け取ることができるアップグレードカードに加えて、これらのセルは<ItemLink id="energy_card" />も受け入れて内部バッテリーをアップグレードすることもできます。

<Column>
  <Row>
    <RecipeFor id="portable_fluid_cell_1k" />

    <RecipeFor id="portable_fluid_cell_4k" />

    <RecipeFor id="portable_fluid_cell_16k" />
  </Row>

  <Row>
    <RecipeFor id="portable_fluid_cell_64k" />

    <RecipeFor id="portable_fluid_cell_256k" />
  </Row>
</Column>

# クリエイティブストレージセル

<Row>
  <ItemImage id="creative_storage_cell" scale="2" />
</Row>

クリエイティブセルは**無限のストレージを提供するわけではありません**。代わりに、それらは、[パーティション化](cell_workbench.md)したアイテムまたは流体の無限のソースおよびシンクとして機能します。
