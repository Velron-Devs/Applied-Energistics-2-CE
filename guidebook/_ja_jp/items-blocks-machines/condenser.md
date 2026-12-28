---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: マターコンデンサー
  icon: condenser
  position: 310
categories:
- machines
item_ids:
- ae2:condenser
---

# マターコンデンサー

<BlockImage id="condenser" scale="8" />

マターコンデンサーはゴミ箱として、または<ItemLink id="matter_ball" />や[シンギュラリティ](singularities.md)を作成するために使用できます。ストレージセルに保存できるあらゆるアイテムや流体などを入れることができます。

## 設定/レシピ

*   ゴミ箱モードでは、マターコンデンサーはそこに入るものをすべて無効にするだけです
*   マターボールモードでは、コンデンサーはその中に入れたものから<ItemLink id="matter_ball" />を作成します。このモードでは、コンデンサーの上部スロットにストレージコンポーネントを配置する必要があります。マターボールはそれぞれ256個のアイテムまたはバケツを必要とするため、<ItemLink id="cell_component_1k" />(8192ビットの容量を提供)で十分です。
*   マターシンギュラリティモードでは、コンデンサーはその中に入れたものから[シンギュラリティ](singularities.md)を作成します。このモードでは、コンデンサーの上部スロットにストレージコンポーネントを配置する必要があります。シンギュラリティはそれぞれ256,000個のアイテムまたはバケツを必要とするため、<ItemLink id="cell_component_64k" />(524,288ビットの容量を提供)で十分です。

後者の2つのモードでは、何らかのリソースが生成されますが、マターコンデンサーはバックアップすることが*でき*、エネルギーバッファーと出力アイテムバッファーの両方が完全に満たされると、それ以上の入力を受け付けなくなることに注意してください。

## レシピ

<RecipeFor id="condenser" />
