---
navigation:
  parent: example-setups/example-setups-index.md
  title: 自動調節式の丸石製造機
  icon: minecraft:cobblestone
---

# 自動調節式の丸石製造機

丸石ジェネレーターの自動化は簡単で、<ItemLink id="annihilation_plane" />を標準のバニラの手動丸石ジェネレーターに向けるだけです。ただし、これを行うと、最終的にはネットワークが丸石でいっぱいになるため、何らかの規制が望まれます。

消滅プレーンの仕組み(<ItemLink id="import_bus" />のように動作します)により、<ItemLink id="level_emitter" />を<ItemLink id="redstone_card" />を備えた<ItemLink id="export_bus" />に単純に配置することはできません(間にストレージを置かずにインポートからエクスポートに直接移動することはできないため)。もう少し回りくどい言い方をしなければなりません。

<ItemLink id="toggle_bus" />を使用すると、レッドストーン信号を使用してネットワークの一部を接続したり切断したりできますが、これを行うたびにネットワークが再起動されます。簡単な回避策があります。トグルバスを[サブネットワーク](../ae2-mechanics/subnetworks.md)に配置して、サブネットのみを再起動するようにします。

自己完結型の<ItemLink id="annihilation_plane" />と<ItemLink id="storage_bus" />[サブネットワーク](../ae2-mechanics/subnetworks.md)をメインネットワーク上の<ItemLink id="interface" />に送信できます。トグルバスは、サブネットを<ItemLink id="quartz_fiber" />に接続および切断し、プレーンへの電力を切断します。

<GameScene zoom="4" interactive={true}>
  <ImportStructure src="../assets/assemblies/regulated_cobble_gen.snbt" />

<BoxAnnotation color="#dddddd" min="3 2 2" max="7 2.3 3">
        (1)消滅プレーン: 設定するGUIはありませんが、効率強化と爆発壊性でエンチャントして電力消費を減らすことができます。
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2 2 2" max="2.3 3 3">
        (2)ストレージバス: デフォルトの設定で。
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.3 2.3 2" max="2.7 2.7 2.3">
        (3)トグルバス: トグルバスがメインネットワークではなくサブネットワーク上にあることが非常に重要です。
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.3 3 2.3" max="2.7 3.3 2.7">
        (4)レベルエミッター: 丸石と必要な数量で構成され、「レベルが制限を下回った場合に放出」に設定されます。
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1 2 3" max="2 3 2">
        (5)インターフェース: デフォルトの設定で。
  </BoxAnnotation>

<DiamondAnnotation pos="0 2.5 1.5" color="#00ff00">
        メインネットワークへ
    </DiamondAnnotation>

<DiamondAnnotation pos="5 1.5 3.5" color="#00ff00">
        浸水した階段は水の流れを妨げ、溶岩を黒曜石に変えるのを防ぎます。
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## 設定

* <ItemLink id="annihilation_plane" /> (1)には設定するためのGUIはありませんが、効率強化と耐久力をエンチャントして電力消費を減らすことができます。
* <ItemLink id="storage_bus" /> (2)はデフォルトの設定です。
* <ItemLink id="toggle_bus" /> (3)は、メインネットワークではなく、クォーツファイバーのサブネットワーク側になければなりません。そうしないと、メインネットワークが切り替わるたびに再起動します。
* <ItemLink id="level_emitter" /> (4)は、必要なアイテムと数量で構成され、「レベルが制限を下回った場合に放出する」ように設定されます。
* <ItemLink id="interface" /> (5)はデフォルトの設定です。

## 仕組み

1. 丸石ジェネレーターは丸石を生成します。
2. <ItemLink id="annihilation_plane" />が丸石を破壊します。
3. <ItemLink id="storage_bus" />は、丸石を<ItemLink id="interface" />に保存し、メインネットワークに送信します。
4. メインネットワーク内の丸石の量が設定量を超えると、<ItemLink id="level_emitter" />は信号の送信を停止し、<ItemLink id="toggle_bus" />をオフにします。
5. これにより、サブネットワークへの電力が遮断され、消滅プレーンの動作が停止します。
