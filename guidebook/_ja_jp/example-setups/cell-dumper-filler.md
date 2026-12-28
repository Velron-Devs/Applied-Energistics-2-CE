---
navigation:
  parent: example-setups/example-setups-index.md
  title: セルの排出及び充填
  icon: io_port
---

# セルの排出及び充填

「チェストや引き出しの配列、バックパックからセルをすばやく空にする、あるいは逆に、セルにデータを満たすにはどうすればよいか？」と疑問に思う人もいるかもしれません。

答えは、<ItemLink id="io_port" />とサブネットを使用して、アイテムを配置できる場所やアイテムを取得できる場所を制限することです。

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/cell_dumper_filler.snbt" />

<BoxAnnotation color="#dddddd" min="1 1 0" max="2 2 1">
        (1)入出力ポート: GUIの中央にある矢印ボタンを使用して、「ネットワークへのデータ転送」または「ストレージセルへのデータ転送」のいずれかに設定できます。加速カードが3枚入っています。
        <ItemImage id="speed_card" scale="2" />
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 0.7 0" max="1 1 1">
        (2)ストレージバス: デフォルトの設定で。
  </BoxAnnotation>

<BoxAnnotation color="#33dd33" min="0 1 0" max="1 2 1">
        ここに充填または空にしたいものを配置します。
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="2 0.35 0.35" max="2.3 0.65 0.65">
        クォーツファイバー: エネルギー源が別のネットワークである場合にのみ必要です。
  </BoxAnnotation>

<DiamondAnnotation pos="3 0.5 0.5" color="#00ff00">
        別のネットワークやエネルギーアクセプターなどのエネルギー源へ。
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## 設定

* <ItemLink id="io_port" />
  (1)は、GUIの中央にある矢印ボタンを使用して、「ネットワークへのデータ転送」または「ストレージセルへのデータ転送」のいずれかに設定できます。最高速度を実現する3枚の加速カードを搭載しています。
* <ItemLink id="storage_bus" /> (2)はデフォルトの設定です。

## 仕組み

### 「ネットワークへのデータ転送」モードの場合

1. <ItemLink id="io_port" />は、挿入された[ストレージセル](../items-blocks-machines/storage_cells.md)の内容を[ネットワークストレージ](../ae2-mechanics/import-export-storage.md)に移そうとします。
2. サブネット上の唯一のストレージは<ItemLink id="storage_bus" />で、その前に置いたアイテムや流体などをそこに保存します。
* <ItemLink id="energy_cell" />が十分な[エネルギー](../ae2-mechanics/energy.md)のバッファになるため、1ゲームティックで大量のアイテムを転送しても、ネットワークの電力が尽きることはありません。

### 「ストレージセルへのデータ転送」モードの場合

1. <ItemLink id="io_port" />は、[ネットワークのストレージ](../ae2-mechanics/import-export-storage.md)の内容を、挿入された[ストレージセル](../items-blocks-machines/storage_cells.md)に排出しようとします。
2. サブネット上の唯一のストレージは<ItemLink id="storage_bus" />で、その前に置かれたものからアイテムや流体などを取得します。
* <ItemLink id="energy_cell" />が十分な[エネルギー](../ae2-mechanics/energy.md)のバッファになるため、1ゲームティックで大量のアイテムを転送しても、ネットワークの電力が尽きることはありません。