---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: 芽生えたケルタスクォーツ
  icon: flawless_budding_quartz
  position: 010
categories:
- misc ingredients blocks
item_ids:
- ae2:flawless_budding_quartz
- ae2:flawed_budding_quartz
- ae2:chipped_budding_quartz
- ae2:damaged_budding_quartz
- ae2:small_quartz_bud
- ae2:medium_quartz_bud
- ae2:large_quartz_bud
- ae2:quartz_cluster
---

# 芽生えたケルタスクォーツ

([ケルタスの成長](../ae2-mechanics/certus-growth.md)もご覧ください。)

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/budding_blocks.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

ケルタスクォーツの芽は、アメジストと同様に、芽生えたケルタスブロックから発芽します。これらは[隕石](../ae2-mechanics/meteorites.md)にあります。芽生えたケルタスブロックには次の4つの段階があります:
完璧な、傷ついた、欠けた、壊れかけ。HWYLA、Jade、The One ProbeなどのMod(またはF3画面)を使うと、最も簡単に見分けられます。

傷ついた、欠けた、壊れかけの芽生えたケルタスでは、芽が次の段階に成長するたびに、芽生えたブロックが1段階劣化し、最終的に普通​​の<ItemLink id="quartz_block" />に変わる可能性があります。

完璧な芽生えたケルタスは、成長中の芽によって劣化することはなく、無限の供給源として機能します。

通常のツルハシで破壊した場合、芽生えたケルタスブロックは1段階劣化します。シルクタッチをエンチャントしたツルハシで壊した場合、完璧なものでない限り劣化しません。**つまり、完璧な芽生えたケルタスブロックはツルハシで持ち運ぶことはできません**。代わりに、[空間ストレージ](../ae2-mechanics/spatial-io.md)を使用して、完璧な芽生えたブロックをカットアンドペーストすることができます。

## レシピ

傷ついた、欠けた、壊れかけの芽生えたケルタスは、前の段階の芽生えたブロック(または<ItemLink id="quartz_block" />)を1つ以上の<ItemLink id="charged_certus_quartz_crystal" />とともに水に投げ込むことで作成できます。

完璧な芽生えたケルタスは、ワールドで見つけるか、傷ついた芽生えたケルタスとネザースターからクラフトできます。

<Row>
  <RecipeFor id="damaged_budding_quartz" />

  <RecipeFor id="chipped_budding_quartz" />

  <RecipeFor id="flawed_budding_quartz" />
</Row>

<RecipeFor id="flawless_budding_quartz" />
