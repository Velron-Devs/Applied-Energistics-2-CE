---
navigation:
  parent: example-setups/example-setups-index.md
  title: アイテム/流体「パイプ」サブネット
  icon: storage_bus
---

# アイテム/流体「パイプ」サブネット

AE2の[デバイス](../ae2-mechanics/devices.md)を使用してアイテムや流体のパイプをエミュレートする簡単な方法で、アイテムや流体のパイプを使用するあらゆる用途に役立ちます。これには、クラフトの結果を<ItemLink id="pattern_provider" />に返すことも含まれます。

これを実現するには、一般的に2つの方法があります:

## インポートバス → ストレージバス

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/import_storage_pipe.snbt" />

<BoxAnnotation color="#dddddd" min="3.7 0 0" max="4 1 1">
        (1)インポートバス: フィルタリングが可能です。
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 0 0" max="1.3 1 1">
        (2)ストレージバス: フィルタリングが可能です。これ(および搬入先にしたい他のストレージバス)が、ネットワーク上の唯一のストレージでなければなりません。
  </BoxAnnotation>

<DiamondAnnotation pos="4.5 0.5 0.5" color="#00ff00">
        取得元
    </DiamondAnnotation>

<DiamondAnnotation pos="0.5 0.5 0.5" color="#00ff00">
        宛先
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

取得元インベントリの<ItemLink id="import_bus" />
(1)はアイテムまたは流体をインポートし、[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)に保存しようとします。ネットワーク上の唯一のストレージは<ItemLink id="storage_bus" />
(2)であるため(これがサブネットであり、メインネットワーク上にない理由です)、アイテムまたは流体は宛先インベントリに配置され、転送されます。エネルギーは<ItemLink id="quartz_fiber" />を通じて供給されます。インポートバスとストレージバスはどちらもフィルタリングできますが、フィルターが適用されていない場合は、セットアップによってアクセスできるすべてのものが転送されます。このセットアップは、複数のインポートバスと複数のストレージバスでも機能します。

## ストレージバス →エクスポートバス

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/storage_export_pipe.snbt" />

<BoxAnnotation color="#dddddd" min="3.7 0 0" max="4 1 1">
        (1)ストレージバス: フィルタリングが可能です。これ(および搬出元にしたい他のストレージバス)が、ネットワーク上の唯一のストレージでなければなりません。
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 0 0" max="1.3 1 1">
        (2)エクスポートバス: フィルタリングが必要です。
  </BoxAnnotation>

<DiamondAnnotation pos="4.5 0.5 0.5" color="#00ff00">
        取得元
    </DiamondAnnotation>

<DiamondAnnotation pos="0.5 0.5 0.5" color="#00ff00">
        宛先
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

宛先インベントリの<ItemLink id="export_bus" />は、[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)からフィルター内のアイテムを取得しようとします。ネットワーク上の唯一のストレージは<ItemLink id="storage_bus" />であるため(これがサブネットであり、メインネットワーク上にない理由です)、アイテムまたは流体は取得元インベントリから取得され、転送されます。エネルギーは<ItemLink id="quartz_fiber" />を通じて供給されます。エクスポートバスはフィルターを設定しないと動作しないため、このセットアップはエクスポートバスにフィルターを設定した場合にのみ機能します。このセットアップは、複数のストレージバスと複数のエクスポートバスでも機能します。

## 動作しないセットアップ(インポートバス → エクスポートバス)

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/import_export_pipe.snbt" />

<BoxAnnotation color="#dd3333" min="3.7 0 0" max="4 1 1">
        インポートバス: ネットワークにストレージがないため、インポートする場所がありません。
  </BoxAnnotation>

<BoxAnnotation color="#dd3333" min="1 0 0" max="1.3 1 1">
        (2)エクスポートバス: ネットワークにはストレージがないため、エクスポートするものがありません。
  </BoxAnnotation>

<DiamondAnnotation pos="4.5 0.5 0.5" color="#ff0000">
        取得元
    </DiamondAnnotation>

<DiamondAnnotation pos="0.5 0.5 0.5" color="#ff0000">
        宛先
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

インポートおよびエクスポートバスだけのセットアップは動作しません。インポートバスは、取得元インベントリからアイテムまたは流体を取得し、ネットワークストレージに保管しようとします。エクスポートバスは、ネットワークストレージからアイテムまたは流体を取得し、宛先のインベントリに配置しようとします。ただし、このネットワークには**ストレージがない**ため、インポートバスはインポートできず、エクスポートバスはエクスポートできず、何も起こりません。

## 1つの面からの入力と出力

入力を受け取り、その出力を1つの面から取得することができるマシンがあるとします。(<ItemLink id="charger" />のように) 2つのパイプサブネット方式を組み合わせることで、材料を送信して結果を取得することができます:

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/import_storage_export_pipe.snbt" />

<BoxAnnotation color="#dddddd" min="4 1 1" max="5 1.3 2">
        (1)インポートバス: フィルタリングが可能です。
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="2 1 1" max="3 1.3 2">
        (2)ストレージバス: フィルタリングが可能です。これ(およびアイテムを出し入れしたい他のストレージバス)が、ネットワーク上の唯一のストレージでなければなりません。
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="2 0 1" max="3 1 2">
        (3)送信、取得したいもの: この場合はチャージャーです。
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 1 1" max="1 1.3 2">
        (4)エクスポートバス: フィルタリングが必要です。
  </BoxAnnotation>

<DiamondAnnotation pos="4.5 0.5 1.5" color="#00ff00">
        取得元
    </DiamondAnnotation>

<DiamondAnnotation pos="0.5 0.5 1.5" color="#00ff00">
        宛先
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## インターフェース

インポートバスとエクスポートバスの他に、[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)にアイテムを送信したり、そこからアイテムを取得したりする[デバイス](../ae2-mechanics/devices.md)があることがわかりました！ここで関連性があるのは<ItemLink id="interface" />です。インターフェースがストックに設定されていないアイテムが挿入された場合、インターフェースはそれをネットワークストレージに送信します。これは、インポートバス
→ ストレージバスパイプと同様に利用できます。インターフェースを設定してアイテムをストックすると、ストレージバス →
エクスポートバスパイプと同様に、ネットワークストレージからアイテムが取得されます。インターフェースインターフェースは、一部のものを保管し、他のものを保管しないように設定できるため、何らかの理由でストレージバスを介してリモートで送信および取得できます。

<GameScene zoom="6" background="transparent">
<ImportStructure src="../assets/assemblies/interface_pipes.snbt" />

<BoxAnnotation color="#dddddd" min="3.7 0 0" max="4 1 1">
        インターフェース
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 0 0" max="1.3 1 1">
        ストレージバス
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="3.7 0 2" max="4 1 3">
        ストレージバス
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 1 2" max="1 1.3 3">
        インターフェース
  </BoxAnnotation>

<IsometricCamera yaw="195" pitch="30" />
</GameScene>

## 1対多と多対1(および多対多)

もちろん、<ItemLink id="import_bus" />または<ItemLink id="export_bus" />または<ItemLink id="storage_bus" />のいずれか1つだけを使用する必要はありません

<GameScene zoom="3" background="transparent">
<ImportStructure src="../assets/assemblies/many_to_many_pipe.snbt" />

<IsometricCamera yaw="185" pitch="30" />
</GameScene>

## 複数の場所への提供

これらすべてから、1つの<ItemLink id="pattern_provider" />の面から、マシンの配列や1つのマシンの複数の異なる面など、さまざまな場所に材料を送信する方法を導き出すことができます。

<ItemLink id="pattern_provider" />には実際に材料が含まれていないため、インポート → ストレージパイプやストレージ →
エクスポートパイプは適しません。代わりに、プロバイダーは材料を隣接するインベントリに*送信*するため、アイテムをインポートできる隣接するインベントリが必要になります。

これは...<ItemLink id="interface" />のようです！プロバイダーが方向性またはフラットサブパーツモードになっていること、および/またはインターフェースがフラットサブパーツモードになっていることを確認して、2つがネットワーク接続を形成しないようにしてください。

<GameScene zoom="6" background="transparent">
<ImportStructure src="../assets/assemblies/provider_interface_storage.snbt" />

<BoxAnnotation color="#dddddd" min="2.7 0 1" max="3 1 2">
        インターフェース(フルブロックではなく、フラットである必要があります)
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 0 0" max="1.3 1 4">
        ストレージバス
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 0 0" max="1 1 4">
        パターン提供したい場所(複数台、または1台の複数面)
  </BoxAnnotation>

<IsometricCamera yaw="185" pitch="30" />
</GameScene>