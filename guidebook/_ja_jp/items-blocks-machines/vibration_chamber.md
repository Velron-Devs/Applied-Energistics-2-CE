---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: 火力発電機
  icon: vibration_chamber
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:vibration_chamber
---

# 火力発電機

<BlockImage id="vibration_chamber" p:active="true" scale="8" />

ネットワークに[エネルギー](../ae2-mechanics/energy.md)を供給する主な方法は<ItemLink id="energy_acceptor" />ですが、火力発電機は少量から中程度の量のAEを直接生成できます。

デフォルト([アップグレード](upgrade_cards.md)なし、初期設定)では、40 AE/tを生成します。

ネットワークの[エネルギー](../ae2-mechanics/energy.md)ストレージがいっぱいになると、火力発電機は燃料を節約するために出力を下げますが、完全に停止することはできません。

## 設定

*   火力発電機では、AEまたはE/FEでエネルギーを表示するためのグローバル設定にアクセスできます。

## アップグレード

火力発電機は次の[アップグレード](upgrade_cards.md)をサポートします:

*   <ItemLink id="energy_card" />は発電機の効率を+50%増加させ、最大+150%、つまり基本効率の250%になります。
*   <ItemLink id="speed_card" />は発電機の燃焼速度を+50%増加させ、最大+150%、つまり基本出力の250%になります。

## コンフィグ

火力発電機の性能は、ゲームの.minecraft\
フォルダー内のconfigフォルダーにあるae2フォルダーのcommon.jsonで変更できます。

*   `baseEnergyPerFuelTick`は、アップグレードなしの火力発電機の基本効率を設定します。
*   `minEnergyPerGameTick`は、エネルギー生成量の下限を設定します(ネットワークがエネルギーを必要としていなくても、発電機は常に少しずつ燃料を消費します)。
*   `maxEnergyPerGameTick`は、アップグレードなしの火力発電機の最大出力(と速度)を設定します。

## レシピ

<RecipeFor id="vibration_chamber" />
