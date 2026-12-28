---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: エネルギーアクセプター
  icon: energy_acceptor
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:energy_acceptor
- ae2:cable_energy_acceptor
---

# エネルギーアクセプター

<Row gap="20">
<BlockImage id="energy_acceptor" scale="8" /> 

<GameScene zoom="8" background="transparent">
  <ImportStructure src="../assets/blocks/cable_energy_acceptor.snbt" />
</GameScene>
</Row>

エネルギーアクセプターは、他の技術Modからの一般的な形式のエネルギーをAE2の内部形式の[エネルギー](../ae2-mechanics/energy.md)であるAEに変換します。<ItemLink id="controller" />でもこれを行うことができますが、コントローラーフェイスは貴重なので、代わりにエネルギーアクセプターを使用する方がよい場合がよくあります。

ForgeエネルギーとTechrebornエネルギーの変換比率は

*   2 FE = 1 AE (Forge)
*   1 E = 2 AE (Fabric)

変換速度は、ネットワークが保存できるAEの量に完全に依存します。その理由は、[このページ](../ae2-mechanics/energy.md)で説明されています。

## バリエーション

エネルギーアクセプターには2つの異なるバリエーションがあります: ノーマルとフラット/[サブパーツ](../ae2-mechanics/cable-subparts.md)。これにより、いくつかのセットアップをよりコンパクトにできます。

エネルギーアクセプターは、クラフトグリッドで通常と平面の間で交換することができます。

## レシピ

<RecipeFor id="energy_acceptor" />

<RecipeFor id="cable_energy_acceptor" />