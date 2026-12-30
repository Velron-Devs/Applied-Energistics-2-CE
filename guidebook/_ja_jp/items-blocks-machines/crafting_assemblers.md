---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: 他のMod用の組立機
  icon: molecular_assembler
  position: 311
categories:
- machines
item_ids:
- ae2:assembler_sculk_table
- ae2:assembler_nether_table
- ae2:assembler_end_table
- ae2:assembler_extreme_table
- ae2:assembler_neutron_compressor
- ae2:assembler_basic_table
- ae2:assembler_advanced_table
- ae2:assembler_elite_table
- ae2:assembler_ultimate_table
- ae2:assembler_ender_crafter
- ae2:assembler_flux_crafter
- ae2:assembler_quantum_compressor
- ae2:assembler_combination_crafter
---

# 他のMod用の組立機

Re:AvaritiaまたはExtended Craftingを導入すると、それらの作業台と圧縮機に、1ブロックに収まりパターンで自動クラフトする分子組立機版が加わります。FabricではExtended Craftingの分だけで、その非公式移植版が必要です。

| Re:Avaritia | Extended Crafting |
| --- | --- |
| スカルク、ネザー、エンド、究極の作業台 | 基本、発展、精鋭、最終の作業台 |
| 中性子圧縮機 | エンダークラフターとフラックスクラフター |
| | 量子圧縮機とコンビネーションクラフター |

それぞれ、元のブロック、<ItemLink id="molecular_assembler" />、<ItemLink id="formation_core" />、<ItemLink id="annihilation_core" />から作ります。

## 使い方

1. <ItemLink id="pattern_provider" />を組立機の隣に置き、両方をネットワークにつなぎます。
2. すべての材料（順番は自由）と完成品を入れた**加工パターン**をエンコードします。機械はそのレシピが本当にあるかを確かめ、なければ作業を受け付けません。
3. ターミナルからクラフトを依頼します。

量は1回のクラフトとぴったり同じにします。圧縮機では、材料の全量をパターンに入れます。パターンエンコーディングターミナルでレシピビューアーの「+」ボタンを使えば自動でそうなり、触媒も除かれます。

一度に行う作業は1つです。エネルギーが必要なレシピはネットワークから取り出します（2 FEが1 AE）。エンダークラフターにオルタネーターは不要で、コンビネーションクラフターに台座は不要です。

**量子圧縮機:** 触媒は上のスロットに入れます。消費されず、パターンにも含めません。

ブロックを壊すと、中にあったものを落とします。

## アップグレード

これらの組立機は次の[アップグレード](upgrade_cards.md)に対応しています。

*   <ItemLink id="speed_card" />
