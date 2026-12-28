---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: 成長加速器
  icon: growth_accelerator
  position: 310
categories:
- machines
item_ids:
- ae2:growth_accelerator
---

# 成長加速器

<BlockImage id="growth_accelerator" p:powered="true" scale="8"/>

成長加速器は、芽生えたブロックに隣接して配置すると、ケルタスまたはアメジストの[成長](../ae2-mechanics/certus-growth.md)を大幅に加速します。

興味深いことに、さまざまな植物の成長を促進することもできます。

これは、自然に発生するランダムティックに加えて、隣接するブロックに「ランダムティック」を適用することによって行われます。理論上は、1つの加速器で通常よりも約90倍速く成長し、その効果が加算的に蓄積されることを意味します。

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/growth_accelerator.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

電力は、AE2の[ケーブル](cables.md)または他のModの電力ケーブルを介して、上部または下部から供給できます。AE2の電力(AE)またはForgeエネルギー(FE)のいずれかを受け入れることができます。

手動で電力を供給するには、上部または下部に<ItemLink id="crank" />を配置して右クリックします。

上部と下部は、ピンク色のフルーシュの装飾的なディテールで識別できます。

<GameScene zoom="6" background="transparent">
<ImportStructure src="../assets/assemblies/accelerator_connections.snbt" />
<IsometricCamera yaw="195" pitch="30" />
</GameScene>

## レシピ

<RecipeFor id="growth_accelerator" />
