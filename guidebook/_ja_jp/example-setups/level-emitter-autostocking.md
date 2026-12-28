---
navigation:
  parent: example-setups/example-setups-index.md
  title: レベルエミッターの自動ストック
  icon: level_emitter
---

# レベルエミッターの自動ストック

「アイテムを一定量ストックしておき、必要に応じてさらにクラフトするにはどうすればいいですか？」と疑問に思う人もいるかもしれません。

1つの解決策は、<ItemLink id="export_bus" />、<ItemLink id="level_emitter" />、<ItemLink id="crafting_card" />を使用して、ネットワークの[自動クラフト](../ae2-mechanics/autocrafting.md)から新しいアイテムを自動的にリクエストすることです。このセットアップは1つのアイテムを大量に保管するためのものです。

もちろん、レベルエミッターとレッドストーンカードを省略することで、ネットワーククラフトを継続的に作成することもできます。

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/level_emitter_autostocking.snbt" />

  <BoxAnnotation color="#dddddd" min="1 1 0" max="2 1.3 1">
        (1)エクスポートバス：目的のアイテムにフィルタリングします。レッドストーンカードとクラフトカードが入っています。レッドストーンモードは「信号でアクティブ」に設定され、クラフト動作は「在庫アイテムを使用しない」に設定されています。
        <Row><ItemImage id="redstone_card" scale="2" /> <ItemImage id="crafting_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="0.7 1 0" max="1 2 1">
        (2)レベルエミッター: 必要なアイテムと数量で構成され、「レベルが制限を下回ったときに放出する」ように設定されます。
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1 0 0" max="2 1 1">
        (3)インターフェース: デフォルトの設定で。
  </BoxAnnotation>

<DiamondAnnotation pos="4 0.5 0.5" color="#00ff00">
        メインネットワークへ
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## 設定

* <ItemLink id="export_bus" />
  (1)は目的のアイテムにフィルタリングされます。<ItemLink id="redstone_card" />と<ItemLink id="crafting_card" />を持っています。「レッドストーンモード」は「信号でアクティブ」に設定され、「クラフト動作」は「インベントリアイテムを使用しない」に設定されています。
* <ItemLink id="level_emitter" /> (2)は、必要なアイテムと数量で構成され、「レベルが制限を下回った場合に放出する」ように設定されます。
* <ItemLink id="interface" /> (3)はデフォルトの設定です。

## 仕組み

1. [ネットワークストレージ](../ae2-mechanics/import-export-storage.md)内の目的のアイテムの量が、<ItemLink id="level_emitter" />で指定された数量を下回る場合、レッドストーン信号が発せられます。
2. レッドストーン信号を受信すると(<ItemLink id="crafting_card" />と、ストックされたアイテムを使用しないように設定されているため)、<ItemLink id="export_bus" />はネットワークの[自動クラフト](../ae2-mechanics/autocrafting.md)に、必要なアイテムをさらに作成してエクスポートするようにリクエストします。
3. アイテムが送信されると(内部インベントリに何も格納するように構成されていない場合)、<ItemLink id="interface" />はそのアイテムをネットワークストレージに送信します。