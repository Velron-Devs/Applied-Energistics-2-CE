---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: 空間アンカー
  icon: spatial_anchor
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:spatial_anchor
---

# 空間アンカー

<BlockImage id="spatial_anchor" p:powered="true" scale="8"/>

AE2ネットワークは、その[デバイス](../ae2-mechanics/devices.md)のいずれかが機能するためにはチャンクロードされる必要があり、ネットワークの一部しかロードされていない場合、正しく動作しない可能性があります。空間アンカーはこの問題を解決します。ネットワークが占めているチャンクを強制的に読み込みます。チャンクの境界を越えて伸びる1本のケーブルだけで、新しいチャンクを読み込むことができます。

その「読み込み」は[量子ブリッジ](quantum_bridge.md)全体に伝播しますが、ディメンションを超えて伝播することはありません。そのため、ネザーへの量子ブリッジがある場合は、基地のネットワークとネザーのネットワークに空間アンカーが必要です。

デフォルトでは、読み込んだチャンクでランダムティックも有効にしますが、AE2の設定で無効にできます。

何らかの理由で回転させたい場合は、<ItemLink id="certus_quartz_wrench" />で回転できます。

## 設定

*   空間アンカーを使用すると、AEまたはE/FEでエネルギーを表示するためのグローバル設定にアクセスできます。
*   ロード中のチャンクを示すワールド内ホログラムを表示できます。

## エネルギー

空間アンカーは、次の式に従って[エネルギー](../ae2-mechanics/energy.md)を使用します:

e = 80 + (x\*(x+1))/2

ここでのxはロードされるチャンクの数です

## レシピ

<RecipeFor id="spatial_anchor" />
