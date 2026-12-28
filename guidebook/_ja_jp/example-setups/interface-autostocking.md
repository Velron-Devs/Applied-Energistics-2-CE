---
navigation:
  parent: example-setups/example-setups-index.md
  title: インターフェイスの自動ストック
  icon: interface
---

# インターフェイスの自動ストック

「さまざまなアイテムを一定量ストックしておき、必要に応じてさらにクラフトするにはどうすればいいですか？」と疑問に思う人もいるかもしれません。

1つの解決策は、<ItemLink id="interface" />と<ItemLink id="crafting_card" />を使用して、ネットワークの[自動クラフト](../ae2-mechanics/autocrafting.md)から新しいアイテムを自動的にリクエストすることです。この設定は、少量の多種多様なアイテムを保管するのに適しています。

このセットアップデモは、あまり長くならないように短くカットされています。通常の[ケーブル](../items-blocks-machines/cables.md)の8つの[チャンネル](../ae2-mechanics/channels.md)すべてを使用するには、4つの<ItemLink id="interface" />と4つの<ItemLink id="storage_bus" />を使用するのが最適であると考えられます。

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/interface_autostocking.snbt" />

<BoxAnnotation color="#dddddd" min="0 0 0" max="2 1 1">
        (1)インターフェース: 希望するアイテムをそのまま保存するように設定します。クラフトカードを持っています。
        <ItemImage id="crafting_card" scale="2" />
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 1 0" max="2 1.3 1">
        (2)ストレージバス: 「入出力モード」を「抽出のみ」に設定。
  </BoxAnnotation>

<DiamondAnnotation pos="4 0.5 0.5" color="#00ff00">
        メインネットワークへ
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## 設定

* <ItemLink id="interface" />
  (1)は、目的のアイテムを上部のスロットをクリックするか、JEIから上部のスロットにドラッグして、スロットの上にあるレンチアイコンをクリックして数量を設定することで、目的のアイテムを内部に保持するように設定されています。<ItemLink id="crafting_card" />を持っています。
* <ItemLink id="storage_bus" /> (2)は、「入出力モード」が「抽出のみ」に設定されています。

## 仕組み

1. <ItemLink id="interface" />が[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)から構成済みアイテムを十分に取得できない場合、(<ItemLink id="crafting_card" />がある場合)、ネットワークの[自動クラフト](../ae2-mechanics/autocrafting.md)にそのアイテムをさらにクラフトするよう要求します。
2. <ItemLink id="storage_bus" />により、ネットワークはインターフェースの中身にアクセスできます。