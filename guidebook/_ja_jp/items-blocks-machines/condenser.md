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

## カスタムレシピ

データパックで他の出力を追加できます。出力の横のボタンで切り替え、`>`ボタンですべての出力の一覧を表示します。レシピは`data/<namespace>/recipe/<name>.json`に置きます:

```json
{
  "type": "ae2:condenser",
  "result": {
    "id": "minecraft:nether_star",
    "count": 1
  },
  "required_power": 131072,
  "catalyst": [
    { "item": "minecraft:diamond" },
    { "tag": "c:storage_blocks/gold" }
  ]
}
```

*   `result`: 作られるアイテムです。個数と、必要ならコンポーネントも指定できます。
*   `required_power`: 1回の作成に必要な物質の量で、アイテムまたはバケツの数で数えます。
*   `catalyst`(省略可): アイテムまたはタグです。そのうちの1つを上部スロットに入れる必要がありますが、消費されません。省略した場合は、マターボールと同じように、`required_power`が入る容量のストレージコンポーネントが必要です。

NeoForge版だけがあるKubeJSでは、同じレシピを次のように書きます:

```js
ServerEvents.recipes(event => {
  event.recipes.ae2.condenser("minecraft:nether_star", 131072, ["minecraft:diamond"])
})
```

マターボールとシンギュラリティもレシピ`ae2:condenser/matter_ball`と`ae2:condenser/singularity`なので、データパックで変更や削除ができます。これらには`required_power`がなく、AE2の設定の値を使います。選択中のレシピが削除されると、別の出力を選ぶまでコンデンサーは何も受け付けません。

すべてのレシピは[Mk1からMk8のコンデンサー](tiered_condensers.md)でも使えます。

## レシピ

<RecipeFor id="condenser" />
