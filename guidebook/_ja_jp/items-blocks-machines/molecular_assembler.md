---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: 分子組立機
  icon: molecular_assembler
  position: 310
categories:
- machines
item_ids:
- ae2:molecular_assembler
- ae2:mega_molecular_assembler
---

# 分子組立機

<BlockImage id="molecular_assembler" scale="8" />

分子組立機は、入力されたアイテムを受け取り、隣接する<ItemLink id="pattern_provider" />、または挿入された<ItemLink id="crafting_pattern" />、<ItemLink id="smithing_table_pattern" />、または<ItemLink id="stonecutting_pattern" />によって定義された操作を実行し、その結果を隣接するインベントリに送信します。

この組立機には、オークの原木1本 = オークの板材4枚のレシピを指定するクラフトパターンがあります。オークの原木が上部ホッパーに投入されると、組立機はオークの板材をクラフトして下部ホッパーに吐き出します。

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/standalone_assembler.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## 分子組立機の主な用途

ただし、主な使用場所は<ItemLink id="pattern_provider" />の隣です。この場合、パターンプロバイダーは特別な動作をし、関連するパターンに関する情報を材料とともに隣接する組立機に送信します。組立機はクラフトの結果を隣接するインベントリ(つまりパターンプロバイダーの戻りスロット)に自動的に排出するため、パターンプロバイダー上の組立機だけでパターンの作成を自動化できます。

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/assembler_tower.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## アップグレード

分子組立機は次の[アップグレード](upgrade_cards.md)をサポートしています:

*   <ItemLink id="speed_card" />

## レシピ

<RecipeFor id="molecular_assembler" />

## 注意

OptiFineは「隣接するインベントリへの送信」機能を壊すので、分子組立機を使ったほとんどのクラフトセットアップは機能しません。

# MEGA Molecular Assembler

<BlockImage id="mega_molecular_assembler" scale="6" />

4つのジョブを同時に行います。ジョブは<ItemLink id="pattern_provider" />からのみ受け取り、パターン用のスロットはありません。中の加速カードはすべてのジョブに効果があります。

<RecipeFor id="mega_molecular_assembler" />
