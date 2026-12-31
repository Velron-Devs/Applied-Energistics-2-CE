---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Mekanismの化学物質
  icon: pattern_provider
  position: 213
categories:
- devices
item_ids:
- ae2:chemical_cell_housing
- ae2:chemical_cell_housing_m
- ae2:chemical_cell_housing_b
- ae2:chemical_cell_housing_t
- ae2:chemical_cell_housing_q
- ae2:chemical_storage_cell_1k
- ae2:typeless_chemical_storage_cell_1k
- ae2:portable_chemical_cell_1k
- ae2:chemical_storage_cell_4k
- ae2:typeless_chemical_storage_cell_4k
- ae2:portable_chemical_cell_4k
- ae2:chemical_storage_cell_16k
- ae2:typeless_chemical_storage_cell_16k
- ae2:portable_chemical_cell_16k
- ae2:chemical_storage_cell_64k
- ae2:typeless_chemical_storage_cell_64k
- ae2:portable_chemical_cell_64k
- ae2:chemical_storage_cell_256k
- ae2:typeless_chemical_storage_cell_256k
- ae2:portable_chemical_cell_256k
- ae2:chemical_storage_cell_1m
- ae2:typeless_chemical_storage_cell_1m
- ae2:portable_chemical_cell_1m
- ae2:chemical_storage_cell_4m
- ae2:typeless_chemical_storage_cell_4m
- ae2:portable_chemical_cell_4m
- ae2:chemical_storage_cell_16m
- ae2:typeless_chemical_storage_cell_16m
- ae2:portable_chemical_cell_16m
- ae2:chemical_storage_cell_64m
- ae2:typeless_chemical_storage_cell_64m
- ae2:portable_chemical_cell_64m
- ae2:chemical_storage_cell_256m
- ae2:typeless_chemical_storage_cell_256m
- ae2:portable_chemical_cell_256m
- ae2:chemical_storage_cell_1b
- ae2:typeless_chemical_storage_cell_1b
- ae2:portable_chemical_cell_1b
- ae2:chemical_storage_cell_4b
- ae2:typeless_chemical_storage_cell_4b
- ae2:portable_chemical_cell_4b
- ae2:chemical_storage_cell_16b
- ae2:typeless_chemical_storage_cell_16b
- ae2:portable_chemical_cell_16b
- ae2:chemical_storage_cell_64b
- ae2:typeless_chemical_storage_cell_64b
- ae2:portable_chemical_cell_64b
- ae2:chemical_storage_cell_256b
- ae2:typeless_chemical_storage_cell_256b
- ae2:portable_chemical_cell_256b
- ae2:chemical_storage_cell_1t
- ae2:typeless_chemical_storage_cell_1t
- ae2:portable_chemical_cell_1t
- ae2:chemical_storage_cell_4t
- ae2:typeless_chemical_storage_cell_4t
- ae2:portable_chemical_cell_4t
- ae2:chemical_storage_cell_16t
- ae2:typeless_chemical_storage_cell_16t
- ae2:portable_chemical_cell_16t
- ae2:chemical_storage_cell_64t
- ae2:typeless_chemical_storage_cell_64t
- ae2:portable_chemical_cell_64t
- ae2:chemical_storage_cell_256t
- ae2:typeless_chemical_storage_cell_256t
- ae2:portable_chemical_cell_256t
- ae2:chemical_storage_cell_1q
- ae2:typeless_chemical_storage_cell_1q
- ae2:portable_chemical_cell_1q
- ae2:chemical_storage_cell_4q
- ae2:typeless_chemical_storage_cell_4q
- ae2:portable_chemical_cell_4q
- ae2:chemical_storage_cell_16q
- ae2:typeless_chemical_storage_cell_16q
- ae2:portable_chemical_cell_16q
- ae2:chemical_storage_cell_64q
- ae2:typeless_chemical_storage_cell_64q
- ae2:portable_chemical_cell_64q
- ae2:chemical_storage_cell_256q
- ae2:typeless_chemical_storage_cell_256q
- ae2:portable_chemical_cell_256q
- ae2:chemical_p2p_tunnel
- ae2:mekanistic_pattern_provider
- ae2:cable_mekanistic_pattern_provider
---

# Mekanismの化学物質

MekanismまたはModern Mekanism（FabricではMekanism Fabricated）を導入すると、MEネットワークは化学物質をアイテムや液体と同じように扱えます。Applied Mekanisticsを導入している場合は、これらすべてをそちらが受け持ちます。

## 保管と搬送

* 化学物質は、通常、無種別、ポータブルの化学物質ストレージセルに保管します。kのセルの筐体はオスミウムで作ります。M、B、T、Qの筐体は、Mekanismの結合機で1つ前の筐体から順に作ります。
* ターミナルにはネットワーク内の化学物質が表示されます。化学物質タンクを持ってクリックするとタンクを満たし、中身の入ったタンクでクリックするとネットワークに移します。
* 搬入バス、搬出バス、ストレージバス、インターフェース、パターンプロバイダー、レベルエミッターも化学物質に対応します。
* <ItemLink id="chemical_p2p_tunnel" />は化学物質を運びます。P2Pトンネルを化学物質タンクで同調させます。
* QIOダッシュボードの前面にストレージバスを付けると、その周波数のアイテムを利用できます。

放射性の化学物質は、セルにも<ItemLink id="condenser" />にも入りません。

## メカニスティックパターンプロバイダー

<ItemLink id="mekanistic_pattern_provider" />は、処理パターンの材料をそれぞれ指定した機械の面から搬入します。決まった面からしか材料を受け付けない機械に使います。ブロックとパネルがあります。

1. パターンエンコーディングターミナルで、放射線マークのタブを開きます。
2. カーソルに何も持たずに材料を左クリックまたは右クリックし、搬入する面を選びます。
3. パターンをエンコードし、プロバイダーに入れます。

面を選んでいない材料は、プロバイダーに接している面から入ります。
