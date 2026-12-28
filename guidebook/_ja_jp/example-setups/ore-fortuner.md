---
navigation:
  parent: example-setups/example-setups-index.md
  title: 鉱石の幸運自動化
  icon: minecraft:raw_iron
---

# 鉱石の幸運自動化

<ItemLink id="annihilation_plane" />には、幸運を含むあらゆるツルハシのエンチャントをかけることができるので、明らかな使用例としては、幸運をいくつかのツルハシに適用し、<ItemLink id="formation_plane" />と<ItemLink id="annihilation_plane" />で鉱石を素早く配置したり破壊したりすることが挙げられます。

<ItemLink id="import_bus" />は徐々に加速するため、このセットアップは最初は遅く、数秒で最高速度に達することに注意してください。

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/ore_fortuner.snbt" />

  <BoxAnnotation color="#dddddd" min="2.7 0 2" max="3 1 3">
        (1)インポートバス: 加速カードがいくつか入っています。
        <ItemImage id="speed_card" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="0 0 2" max="2 1 2.3">
        (2)形成プレーン: デフォルトの構成で。
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="0 0 0.7" max="2 1 1">
        (3)消滅プレーン: 設定するためのGUIはありませんが、幸運でエンチャントされます。
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.7 0 0" max="3 1 1">
        (4)ストレージバス: デフォルトの設定で。
  </BoxAnnotation>

<DiamondAnnotation pos="3.5 0.5 2.5" color="#00ff00">
        入力
    </DiamondAnnotation>

<DiamondAnnotation pos="3.5 0.5 0.5" color="#00ff00">
        出力
    </DiamondAnnotation>

<DiamondAnnotation pos="4 0.5 1.5" color="#00ff00">
        メインネットワークへ
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## 設定

*   <ItemLink id="import_bus" />
    (1)にはいくつかの<ItemLink id="speed_card" />が含まれています。配列内の形成プレーンの数が増えるほど、インポートバスが一度に取り込むアイテムが増えるため、より多くのものが必要になります。
*   <ItemLink id="formation_plane" /> (2)はデフォルト設定になっています。
*   <ItemLink id="annihilation_plane" /> (3)にはGUIがなく、設定できませんが、幸運のエンチャントがかかっています。
*   <ItemLink id="storage_bus" /> (4)はデフォルトの設定です。

## 仕組み

1.  緑色のサブネット上の<ItemLink id="import_bus" />は、最初の樽からブロックを[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)にインポートします
2.  緑色のサブネット上の唯一のストレージは、ブロックを配置する<ItemLink id="formation_plane" />です。
3.  橙色のサブネット上の<ItemLink id="annihilation_plane" />はブロックを破壊し、それらに幸運を適用します。
4.  オレンジ色のサブネット上の<ItemLink id="storage_bus" />は、2番目の樽の破壊の結果を保存します。
