---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: 無線ターミナル
  icon: wireless_crafting_terminal
  position: 410
categories:
- tools
item_ids:
- ae2:wireless_terminal
- ae2:wireless_crafting_terminal
- ae2:wireless_pattern_encoding_terminal
- ae2:wireless_pattern_access_terminal
- ae2:wireless_filter_terminal
- ae2:wireless_drive_terminal
- ae2:wireless_universal_terminal
- ae2:quantum_bridge_card
- ae2:magnet_card
- ae2:feeding_card
---

# 無線ターミナル

<Row>
  <ItemImage id="wireless_terminal" scale="4" />

  <ItemImage id="wireless_crafting_terminal" scale="4" />
</Row>

無線ターミナルは、通常の有線[ターミナル](terminals.md)の携帯バージョンです。有線版とまったく同じUIを備えていますが、<ItemLink id="view_cell" />のスロットの代わりに[アップグレードカード](upgrade_cards.md)のスロットがあります。

ネットワークとペアリングするには、そのネットワークに接続されている<ItemLink id="wireless_access_point" />の右上のスロットにターミナルを挿入します。(無線ターミナルの絵とその下に矢印が描かれたスロット)

機能するには、<ItemLink id="wireless_access_point" />の範囲内にある必要があります。

エネルギーは<ItemLink id="charger" />で再充電できます。

# 無線ターミナル

<ItemImage id="wireless_terminal" scale="4" />

基本的なターミナルが持ち運べるようになりました！[ネットワークのストレージ](../ae2-mechanics/import-export-storage.md)の内容を表示およびアクセスし、<ItemLink id="wireless_access_point" />の範囲内のどこからでも[自動クラフト](../ae2-mechanics/autocrafting.md)セットアップからリクエストできます。

## UI

[ターミナル](terminals.md)を参照

## アップグレード

無線ターミナルは、次の[アップグレード](upgrade_cards.md)をサポートしています:

*   <ItemLink id="energy_card" />バッテリー容量を増やすために

## レシピ

<RecipeFor id="wireless_terminal" />

# 無線クラフトターミナル

<ItemImage id="wireless_crafting_terminal" scale="4" />

無線クラフトターミナルは通常の無線ターミナルと似ており、設定やセクションはすべて同じですが、[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)から自動的に補充されるクラフトグリッドが追加されています。出力をShiftキーを押しながらクリックするときは注意してください。

## UI

[ターミナル](terminals.md)を参照

## アップグレード

無線クラフトターミナルは、次の[アップグレード](upgrade_cards.md)をサポートしています:

*   <ItemLink id="energy_card" />バッテリー容量を増やすために

## レシピ

<RecipeFor id="wireless_crafting_terminal" />


# その他の無線ターミナル

<Row>
  <ItemImage id="wireless_pattern_encoding_terminal" scale="4" />

  <ItemImage id="wireless_pattern_access_terminal" scale="4" />

  <ItemImage id="wireless_filter_terminal" scale="4" />

  <ItemImage id="wireless_drive_terminal" scale="4" />
</Row>

パターンエンコーディング、パターンアクセス、[フィルター、ドライブ](management_terminals.md)の各ターミナルにも無線版があります。

<RecipeFor id="wireless_filter_terminal" />

<RecipeFor id="wireless_drive_terminal" />

# Universal Wireless Terminal

<ItemImage id="wireless_universal_terminal" scale="4" />

種類の異なる2つの無線ターミナルを一緒にクラフトすると、それらを切り替えられる1つのターミナルになります。入っているターミナルの一覧を開くボタン、または手に持ったままShift+マウスホイールで切り替えます。同じ方法でターミナルをさらに追加できます。

# 無線カード

すべての無線ターミナルで、次のカードを使えます:

*   <ItemLink id="quantum_bridge_card" />は、アップグレードスロットの隣に入れた量子もつれシンギュラリティを使い、[量子ブリッジ](../ae2-mechanics/quantum-bridge.md)を通じてどこでもターミナルの接続を保ちます
*   <ItemLink id="magnet_card" />は、近くのアイテムをインベントリまたはネットワークに引き寄せます
*   [Import CardとExport Card](transfer_cards.md)は、インベントリとネットワークの間でアイテムを移動します
*   <ItemLink id="feeding_card" />は、ネットワークの食料を食べさせてくれます

# 補充

ターミナルの設定またはホットキーで補充を有効にすると、使い切ったスタックがネットワークから補充されます。ホットバーには、各アイテムのネットワーク内の残量が表示されます。

# ブロック選択

インベントリにないブロックに「ブロック選択」(通常は中クリック)を使うと、ネットワークから1スタック取り出してホットバーに入れます。ターミナルは接続されている必要がありますが、手に持っている必要はありません。

デフォルトで有効です。ターミナルのサイドバーのボタンから開く無線設定で無効にできます。**Craft if missing**もあり、ネットワークに在庫がなくてもクラフトできる場合に、いくつクラフトするかを尋ねます。

# マグネットのモード

<ItemLink id="magnet_card" />を入れると、ホットキーで次のモードを切り替えられます:

| モード | 近くのアイテム | 拾ったアイテム |
| --- | --- | --- |
| オフ | その場に残る | インベントリに入る |
| インベントリに回収 | 引き寄せられる | インベントリに入る |
| ネットワークに回収 | 引き寄せられる | ネットワークに入る |
| マグネットオフ、ネットワークに回収 | その場に残る | ネットワークに入る |

無線設定にあるマグネットのフィルターで、どのアイテムを引き寄せ、どのアイテムをネットワークに送るかを選びます。

# Feeding Card

<ItemImage id="feeding_card" scale="4" />

<ItemLink id="feeding_card" />を入れると、空腹のときにターミナルに触れなくてもネットワークの食料を食べます。無駄にならない範囲で最も満腹度が回復する食料を選びます。満腹度が3目盛り分減ると、一部が無駄になる食料も使います。

金のリンゴや腐った肉のように、良し悪しにかかわらず効果のある食料は使いません。怪しげなシチューとコーラスフルーツも使いません。空のボウルはネットワークに戻ります。無線設定で無効にできます。

<RecipeFor id="feeding_card" />

# 色と名前

無線ターミナルを染料と一緒にクラフトすると、画面とアンテナの先端に色が付きます。色は革の防具と同じように混ざり、水の入った大釜で洗い落とせます。ターミナルの画面の背景も、同じ色の明るい色合いになります。

無線設定の一番下で、金床を使わずにターミナルの名前を変更できます。名前を空にすると元の名前に戻ります。

16色すべての染料で染めたことのあるターミナルは、一度に染めていなくても、無線設定の「虹色」ですべての色に変化し続けます。jeb_という名前を付けても同じです。

# ホットキー

これらはゲームの操作設定のApplied Energistics 2の項目にあります。自分で選ぶまでキーは割り当てられていません:

*   それぞれの無線ターミナルやポータブルセルを、手に持たずに開く
*   補充のオン/オフを切り替える
*   マグネットのモードを切り替える
*   手に持っているスタックをネットワークにしまう

# ターミナルの装備

無線ターミナルとポータブルセルは装備することもでき、装備したままでも動作します。NeoForgeではCurios、FabricではCurios
Fabric、Trinkets、Accessoriesに対応しています。上記のホットキーで、装備したものも開けます。
