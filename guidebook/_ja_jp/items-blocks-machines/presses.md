---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: 金型
  icon: silicon_press
  position: 010
categories:
- misc ingredients blocks
item_ids:
- ae2:silicon_press
- ae2:logic_processor_press
- ae2:calculation_processor_press
- ae2:engineering_processor_press
- ae2:name_press
- ae2:universal_press
---

# 金型

<ItemLink id="inscriber" />では5種類の金型が使用されています。

<Row>
  <ItemImage id="silicon_press" scale="4" />

  <ItemImage id="logic_processor_press" scale="4" />

  <ItemImage id="calculation_processor_press" scale="4" />

  <ItemImage id="engineering_processor_press" scale="4" />
</Row>

<ItemImage id="name_press" scale="4" />

## 回路の金型

シリコン、論理、演算、情報処理の金型は、[プロセッサ](processors.md)の製造に使用されます。これら4つの金型は、[隕石](../ae2-mechanics/meteorites.md)内の<ItemLink id="mysterious_cube" />を破壊することによって取得されます。<ItemLink id="inscriber" />内で複製することもできます。

<Column>
  <Row>
    <RecipeFor id="silicon_press" />

    <RecipeFor id="logic_processor_press" />
  </Row>

  <Row>
    <RecipeFor id="calculation_processor_press" />

    <RecipeFor id="engineering_processor_press" />
  </Row>
</Column>

## 名称の金型

名称の金型は、金床と同様に、刻印機でアイテムに名前を付けるために使用できます。

クラフトするには、<ItemLink id="certus_quartz_cutting_knife" />または<ItemLink id="nether_quartz_cutting_knife" />を右クリックし、金属のインゴットを入れます。次に、プレートに刻みたい名前を入力し、完成したプレートを取り出します。刻印機では一度に1枚または2枚のプレートを使えます。2枚使うと、上のスロット、下のスロットの順に、両方の名前を組み合わせて刻印します。

## Universal Press

<ItemImage id="universal_press" scale="4" />

Universal
Pressは、他のModが追加するものも含め、回路を印刷するどの金型の代わりにもなるため、1台の刻印機ですべての回路を作れます。名称の金型の代わりにしたり、他の金型を複製したりはできませんが、鉄ブロックでそれ自体を複製できます。

<Row>
  <Recipe id="materials/universal_press" />

  <Recipe id="inscriber/universal_press" />
</Row>
