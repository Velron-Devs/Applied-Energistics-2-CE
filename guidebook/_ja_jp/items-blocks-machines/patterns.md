---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: パターン
  icon: crafting_pattern
  position: 410
categories:
- tools
item_ids:
- ae2:blank_pattern
- ae2:crafting_pattern
- ae2:processing_pattern
- ae2:smithing_table_pattern
- ae2:stonecutting_pattern
---

# パターン

<ItemImage id="crafting_pattern" scale="4" />

パターンは、<ItemLink id="pattern_encoding_terminal" />で空のパターンから作成され、<ItemLink id="pattern_provider" />または<ItemLink id="molecular_assembler" />に挿入されます。

さまざまなものに対して、いくつかの異なるタイプのパターンがあります:

*   <ItemLink id="crafting_pattern" />は、作業台で作られたレシピをエンコードします。これらは、<ItemLink id="molecular_assembler" />に直接配置して、材料が与えられたときにいつでも結果を作成するようにできますが、主な用途は、分子組立機の隣にある<ItemLink id="pattern_provider" />です。この場合、パターンプロバイダーは特別な動作を行い、関連するパターンをその材料とともに隣接する組立機に送信します。組立機はクラフトの結果を隣接するインベントリに自動的に排出するため、パターンプロバイダー上の組立機があれば、パターンの作成を自動化できます。

***

*   <ItemLink id="smithing_table_pattern" />はクラフトパターンと非常に似ていますが、鍛冶台のレシピをエンコードします。これらもパターンプロバイダーと分子組立機によって自動化されており、まったく同じように機能します。実際、クラフト、鍛冶、石切りのパターンを同じセットアップで使用できます。

***

*   <ItemLink id="stonecutting_pattern" />はクラフトパターンと非常に似ていますが、石切りのレシピをエンコードします。これらもパターンプロバイダーと分子組立機によって自動化されており、まったく同じように機能します。実際、クラフト、鍛冶、石切りのパターンを同じセットアップで使用できます。

***

*   <ItemLink id="processing_pattern" />は、自動クラフトの柔軟性を高めるためのものです。これらは最も一般化されたタイプで、単に「パターンプロバイダーがこれらの材料を隣接するインベントリに送信すると、MEシステムは近い将来または遠い将来のある時点でこれらのアイテムを受け取ります」と説明しています。これらは、ほぼすべての改造されたマシンやかまどなどを使用して自動クラフトを行う方法です。用途が非常に幅広く、材料を送ってから結果を受け取るまでに何が起こるかを気にしないので、かなり奇抜なこともできます。例えば、材料を複雑な工場の生産ライン全体に送り込み、そこでアイテムを仕分けし、無限に生産する農場から別の材料を取り込み、Bee
    Movieの脚本を丸ごと印刷することだってできます。パターンで指定された結果さえ受け取れれば、MEシステムは気にしません。実際、材料が結果と少しでも関係しているかどうかさえ気にしません。例えば「サクラの板材1枚 =
    ネザースター1個」と指定し、サクラの板材を受け取ったらウィザー農場でウィザーを倒すようにすれば、それでも機能します。

同一のパターンを持つ複数の<ItemLink id="pattern_provider" />がサポートされており、並行して動作します。さらに、パターンを、たとえば1つの丸石 = 1つの石ではなく8つの丸石 =
8つの石のように指定すると、パターンプロバイダーは、一度に1つではなく、操作ごとに8つの丸石を製錬セットアップに挿入します。

## レシピ

<RecipeFor id="blank_pattern" />
