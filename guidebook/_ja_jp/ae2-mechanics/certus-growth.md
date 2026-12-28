---
navigation:
  parent: ae2-mechanics/ae2-mechanics-index.md
  title: ケルタスの成長
  icon: quartz_cluster
---

# ケルタスの成長

## 基本的には「はじめに」のページからのコピー＆ペーストです

<GameScene zoom="6" background="transparent">
<ImportStructure src="../assets/assemblies/budding_certus_1.snbt" />
</GameScene>

アメジストと同様に、ケルタスクォーツの芽は[芽生えたケルタスブロック](../items-blocks-machines/budding_certus.md)から発芽します。成長が終わっていない芽を破壊した場合、幸運によって変化しない<ItemLink id="certus_quartz_dust" />をドロップします。完全に成長した塊を破壊すると、4つの<ItemLink id="certus_quartz_crystal" />がドロップされ、幸運によってこの数が増加します。

芽生えたケルタスブロックには次の4つの段階があります: 完璧な、傷ついた、欠けた、壊れかけ、そして最初は[隕石](../ae2-mechanics/meteorites.md)で見つけます。

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/budding_blocks.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

芽が次の段階に成長するたびに、芽生えたブロックは1段階ずつ劣化し、最終的には普通のケルタスクォーツブロックに変わる可能性があります。芽生えたブロック(またはケルタスクォーツブロック)を1つ以上の<ItemLink id="charged_certus_quartz_crystal" />と一緒に水に投げ込むことで修復(および新しい芽生えたブロックの作成)ができます。

<RecipeFor id="damaged_budding_quartz" />

完璧な芽生えたケルタスクォーツブロックは劣化せず、無限にケルタスを生成します。しかし、シルクタッチであってもつるはしでを作ったり動かしたりすることはできません。(ただし、[空間ストレージ](../ae2-mechanics/spatial-io.md)を使用して移動することは*できます*)

ケルタスクォーツの芽は、それ自体では非常にゆっくりと成長します。幸いなことに、<ItemLink id="growth_accelerator" />は、芽生えたブロックの隣に配置すると、このプロセスを大幅に加速します。最優先事項として、これらをいくつか構築する必要があります。

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/budding_certus_2.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

複雑な相互作用により、芽生えたブロックの各側面が覆われるたびに、芽生えたブロックからの累積的な成長速度を遅くし、最終的にはより多くの加速器の効果を圧倒します。実証的なテストはこう示しています:

![比率によるアイテム/分](../assets/diagrams/certus_farm_speed_chart_1.png)

![一般的なセットアップ](../assets/diagrams/certus_farm_speed_chart_2.png)

<ItemLink id="energy_acceptor" />や<ItemLink id="vibration_chamber" />も作るのに十分なクォーツがない場合は、<ItemLink id="crank" />を作って加速器の端に貼り付けることができます。

ケルタスを自動的に収集する方法については、[こちら](../example-setups/simple-certus-farm.md)で説明されています。