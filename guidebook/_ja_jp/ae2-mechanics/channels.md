---
navigation:
  parent: ae2-mechanics/ae2-mechanics-index.md
  title: チャンネル
  icon: controller
---

# チャンネル

Applied Energistics
2の[MEネットワーク](me-network-connections.md)には、ネットワークストレージやその他のネットワークサービスを使用する[デバイス](../ae2-mechanics/devices.md)をサポートするチャンネルが必要です。すべてのデバイスへのUSBケーブルのようなチャンネルを考えてみましょう。パソコンにはUSBポートが限られており、接続できるデバイスの数も限られています。ほとんどのマシン、フルブロックデバイス、標準ケーブルは、最大8つのチャンネルまでしか通過できません。フルブロックデバイスと標準ケーブルは、8本の「チャンネルワイヤー」の束と考えることができます。ただし、[高密度ケーブル](../items-blocks-machines/cables.md#高密度ケーブル)は最大32チャンネルをサポートできます。32を送信できる他のデバイスは、<ItemLink id="me_p2p_tunnel" />と[量子ネットワークブリッジ](../items-blocks-machines/quantum_bridge.md)のみです。デバイスがチャンネルを使い切るたびに、バンドルからUSB「ワイヤー」を引き抜くことを想像してください。これは明らかに、その「ワイヤー」がそれ以降使用できないことを意味します。

<GameScene zoom="7" interactive={true}>
  <ImportStructure src="../assets/assemblies/channel_demonstration_1.snbt" />

  <LineAnnotation color="#33ff33" from="1 .4 .7" to="2.4 .4 .7" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="1 .6 .7" to="2.4 .6 .7" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="1 .4 .6" to="2.6 .4 .6" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="1 .6 .6" to="2.6 .6 .6" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="1 .6 .6" to="2.6 .6 .6" alwaysOnTop={true}/>

  <LineAnnotation color="#33ff33" from="2.4 .6 .7" to="2.4 .6 1.5" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="2.4 .4 .7" to="2.4 .4 1.5" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="2.6 .6 .6" to="2.6 .6 1.5" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="2.6 .4 .6" to="2.6 .4 1.5" alwaysOnTop={true}/>

  <LineAnnotation color="#33ff33" from="2.1 .6 1.5" to="2.4 .6 1.5" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="2.6 .4 1.5" to="2.9 .4 1.5" alwaysOnTop={true}/>

  <LineAnnotation color="#33ff33" from="2.6 .6 1.5" to="2.6 .9 1.5" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="2.4 .1 1.5" to="2.4 .4 1.5" alwaysOnTop={true}/>

  <LineAnnotation color="#33ff33" from="1 .6 .4" to="3.5 .6 .4" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="1 .4 .4" to="3.5 .4 .4" alwaysOnTop={true}/>

  <LineAnnotation color="#33ff33" from="3.5 .6 .4" to="3.5 .9 .4" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="3.5 .1 .4" to="3.5 .4 .4" alwaysOnTop={true}/>

  <LineAnnotation color="#33ff33" from="1 .6 .3" to="1.5 .6 .3" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="1 .4 .3" to="1.5 .4 .3" alwaysOnTop={true}/>

  <LineAnnotation color="#33ff33" from="1.5 .6 .3" to="1.5 .9 .3" alwaysOnTop={true}/>
  <LineAnnotation color="#33ff33" from="1.5 .1 .3" to="1.5 .4 .3" alwaysOnTop={true}/>

  <LineAnnotation color="#ff3333" from="3.5 .5 .5" to="5.5 .5 .5" alwaysOnTop={true}>
  ケーブルの8つのチャンネルがすべて使用されているため、ドライブには1つも割り当てられません。  
  </LineAnnotation>

  <LineAnnotation color="#993333" from="1 .5 .5" to="1.25 .5 .5" alwaysOnTop={true}/>
  <LineAnnotation color="#993333" from="1.5 .5 .5" to="1.75 .5 .5" alwaysOnTop={true}/>
  <LineAnnotation color="#993333" from="2 .5 .5" to="2.25 .5 .5" alwaysOnTop={true}/>
  <LineAnnotation color="#993333" from="2.5 .5 .5" to="2.75 .5 .5" alwaysOnTop={true}/>
  <LineAnnotation color="#993333" from="3 .5 .5" to="3.25 .5 .5" alwaysOnTop={true}/>

  <DiamondAnnotation pos="3.6 0.5 0.5" color="#ff0000">
        ケーブルの8つのチャンネルがすべて使用されているため、ドライブには1つも割り当てられません。
    </DiamondAnnotation>

  <IsometricCamera yaw="15" pitch="30" />
</GameScene>

チャンネルがネットワーク内でどのように使用され、ルーティングされているかを確認する簡単な方法は、[スマートケーブル](../items-blocks-machines/cables.md)を使用することです。スマートケーブルには、チャンネルのパスと使用状況が表示されます。

チャンネルは、通過するノードごとに1⁄128
AE/tを消費します。つまり、デバイスが8台でノードが96を超えるネットワークに<ItemLink id="controller" />を追加すると、チャンネルの割り当て方が変わるため、消費電力がかえって減ることがあります。

なお、**チャンネルはケーブルの色とは一切関係ありません**。ケーブルの色は、ケーブル同士が接続されないようにするだけのものです。

## チャンネルルーティング

<ItemLink id="controller" />を使う場合、チャンネルは3つの段階で経路が決まります。まず、隣接するマシンを経由して最も近い[通常のケーブル](../items-blocks-machines/cables.md)(ガラス、カバー、またはスマート)までの最短経路をたどります。次に、その通常のケーブルを経由して最も近い[高密度ケーブル](../items-blocks-machines/cables.md)(高密度または高密度スマート)までの最短経路を取ります。次に、高密度ケーブルを通る最短経路を経由して<ItemLink id="controller" />に到達します。最短経路がすでに最大限に使用されている場合、一部の[デバイス](devices.md)が必要なチャンネルを取得できない可能性があります。色付きのケーブル、ケーブルアンカー、トンネルをうまく活用して、チャンネルが希望の経路を通るようにしてください。

たとえばこの場合、ケーブルに十分な容量があるにもかかわらず、チャンネルが最短経路を取ろうとするため、一部のケーブルに過負荷がかかり他のケーブルが空のままになるため、一部のドライブはチャンネルを取得できません。

<GameScene zoom="4" interactive={true}>
  <ImportStructure src="../assets/assemblies/channel_path_length_issue.snbt" />

  <LineAnnotation color="#33ff33" from="3 .5 1.4" to="0.4 0.5 1.4" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#33ff33" from="0.4 .5 1.4" to="0.4 0.5 3.6" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#33ff33" from="0.4 0.5 3.6" to="1.4 0.5 3.6" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#33ff33" from="1.4 0.5 3.6" to="1.4 0.5 5" alwaysOnTop={true} thickness="0.05"/>

  <LineAnnotation color="#33ff33" from="3 0.5 3.6" to="1.6 0.5 3.6" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#33ff33" from="1.6 0.5 3.6" to="1.6 0.5 5" alwaysOnTop={true} thickness="0.05"/>

  <LineAnnotation color="#ff3333" from="3 .5 1.6" to="0.6 .5 1.6" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#ff3333" from="0.6 .5 1.6" to="0.6 .5 3.4" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#ff3333" from="0.6 .5 3.4" to="1.4 .5 3.4" alwaysOnTop={true} thickness="0.05"/>

  <LineAnnotation color="#ff3333" from="3 .5 3.4" to="1.6 .5 3.4" alwaysOnTop={true} thickness="0.05"/>

  <BoxAnnotation color="#dddddd" min="1.2 0.2 3.2" max="1.8 0.8 3.8" alwaysOnTop={true} thickness="0.05">
        8つ以上のチャンネルがここを経由しようとしたため、一部が切断されます。
  </BoxAnnotation>

  <IsometricCamera yaw="90" pitch="90" />

</GameScene>

これは、チャンネルが取ることができるパスをより慎重に制限することで修正できます。ネットワークはツリー状(またはブッシュ状)である必要があります。ループとあいまいなチャンネルパスは最小限に抑える必要があります。

<GameScene zoom="4" interactive={true}>
  <ImportStructure src="../assets/assemblies/channel_path_length_issue_fix.snbt" />

  <LineAnnotation color="#33ff33" from="3 .5 1.4" to="0.4 0.5 1.4" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#33ff33" from="0.4 .5 1.4" to="0.4 0.5 5.6" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#33ff33" from="0.4 0.5 5.6" to="1 0.5 5.6" alwaysOnTop={true} thickness="0.05"/>

  <LineAnnotation color="#33ff33" from="3 0.5 3.6" to="1.6 0.5 3.6" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#33ff33" from="1.6 0.5 3.6" to="1.6 0.5 5" alwaysOnTop={true} thickness="0.05"/>

  <IsometricCamera yaw="90" pitch="90" />

</GameScene>

## アドホックネットワーク

<ItemLink id="controller" />のないネットワークはアドホックとみなされ、チャンネルを使うデバイスを8台まで接続できます。デバイスが8台を超えると、ネットワーク上のチャンネルを使うデバイスは停止します。デバイスを取り除くか、<ItemLink id="controller" />を追加してください。

コントローラーのあるネットワークと違い、アドホックネットワーク上の[スマートケーブル](../items-blocks-machines/cables.md)は、そのケーブルを流れるチャンネル数ではなく、ネットワーク全体で使用中のチャンネル数を表示します。

アドホックネットワークでは、各デバイスがネットワーク全体で1チャンネルを使います。これは、最短経路に基づいてチャンネルを割り当てる<ItemLink id="controller" />の方法とは大きく異なります。

## デザイン

[チャンネルルーティング](channels.md#チャンネルルーティング)で前述したように、高密度ケーブルをコントローラーから分岐させ、高密度ケーブルから通常のケーブルを分岐させ、通常のケーブル上に8個以下のクラスターの[デバイス](../ae2-mechanics/devices.md)を配置するツリー構造でネットワークを設計するのが最適です。

してはいけないことの例を以下に示します:

チャンネルパスに沿って、

1. コントローラーから右側に出るとすぐに、ドライブが通常のケーブルのように動作するため、8チャンネルにボトルネックが発生します。ただし、ここではスマートケーブルを使用していないため、使用されているチャンネルの数を確認することはできません。残り8チャンネルです。
2. ドライブはチャンネルを使用します。残り7チャンネルです。
3. 2つのチャンネルがターミナルまで上がります。残り5チャンネルです。
4. 右に進むと、インターフェースは別のチャンネルを取得します。残り4チャンネルです。
5. 1つのチャンネルはパターンプロバイダーまで上がります。残り3チャンネルです。
6. 右に進むと、1つのチャンネルがインポートバスに上がります。残り2チャンネルです。
7. 組立機に情報を提供するパターンプロバイダーのクラスターは2つのチャンネルしか取得しないため、プロバイダーのうち2つはチャンネルを取得しません。

結局のところ、エラーはチャンネルをボトルネックにし、チャンネルをどのように分散するかを十分に検討していないことにあります。

<GameScene zoom="4" interactive={true}>
  <ImportStructure src="../assets/assemblies/bad_network_structure.snbt" />

<LineAnnotation color="#33ff33" from="6.5 .5 1.5" to="6 .5 1.5" alwaysOnTop={true} thickness="0.4">
  32チャンネル
</LineAnnotation>

<LineAnnotation color="#33ff33" from="6 .5 1.5" to="5.5 .5 1.5" alwaysOnTop={true} thickness="0.2">
  8チャンネル
</LineAnnotation>

<LineAnnotation color="#33ff33" from="5.5 .5 1.5" to="5.5 1.5 1.5" alwaysOnTop={true} thickness="0.1">
  2チャンネル
</LineAnnotation>

<LineAnnotation color="#33ff33" from="5.5 .5 1.5" to="5.5 .3 1.5" alwaysOnTop={true} thickness="0.071">
  1チャンネル
</LineAnnotation>

<LineAnnotation color="#33ff33" from="5.5 1.5 1.5" to="5.5 2.5 1.5" alwaysOnTop={true} thickness="0.071">
  1チャンネル
</LineAnnotation>

<LineAnnotation color="#33ff33" from="5.5 2.5 1.5" to="5.5 2.5 1.1" alwaysOnTop={true} thickness="0.071">
  1チャンネル
</LineAnnotation>

<LineAnnotation color="#33ff33" from="5.5 .5 1.5" to="4.5 .5 1.5" alwaysOnTop={true} thickness="0.158">
  5チャンネル
</LineAnnotation>

<LineAnnotation color="#33ff33" from="4.5 .5 1.5" to="4.5 .3 1.5" alwaysOnTop={true} thickness="0.071">
  1チャンネル
</LineAnnotation>

<LineAnnotation color="#33ff33" from="4.5 .5 1.5" to="4.5 1.5 1.5" alwaysOnTop={true} thickness="0.071">
  1チャンネル
</LineAnnotation>

<LineAnnotation color="#33ff33" from="4.5 .5 1.5" to="3.5 .5 1.5" alwaysOnTop={true} thickness="0.122">
  3チャンネル
</LineAnnotation>

<LineAnnotation color="#33ff33" from="3.5 .5 1.5" to="3.5 2.5 1.5" alwaysOnTop={true} thickness="0.071">
  1チャンネル
</LineAnnotation>

<LineAnnotation color="#33ff33" from="3.5 2.5 1.5" to="3.7 2.5 1.5" alwaysOnTop={true} thickness="0.071">
  1チャンネル
</LineAnnotation>

<LineAnnotation color="#33ff33" from="3.5 .5 1.5" to="1.5 .5 1.5" alwaysOnTop={true} thickness="0.1">
  2チャンネル
</LineAnnotation>

<LineAnnotation color="#33ff33" from="1.5 0.5 1.5" to="1.5 0.3 1.5" alwaysOnTop={true} thickness="0.071">
  1チャンネル
</LineAnnotation>

<LineAnnotation color="#33ff33" from="1.5 0.5 1.5" to="0.5 0.5 1.5" alwaysOnTop={true} thickness="0.071">
  1チャンネル
</LineAnnotation>

<LineAnnotation color="#33ff33" from="0.5 0.5 1.5" to="0.5 0.5 0.5" alwaysOnTop={true} thickness="0.071">
  1チャンネル
</LineAnnotation>

<LineAnnotation color="#ff3333" from="0.5 1.5 1.5" to="0.5 1.3 1.5" alwaysOnTop={true} thickness="0.071">
  チャンネルなし
</LineAnnotation>

<LineAnnotation color="#ff3333" from="1.5 1.5 0.5" to="1.5 1.3 0.5" alwaysOnTop={true} thickness="0.071">
  チャンネルなし
</LineAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

---

良い構造の例を以下に示します:

<GameScene zoom="2.5" interactive={true}>
  <ImportStructure src="../assets/assemblies/treelike_network_structure.snbt" />

    <BoxAnnotation color="#dddddd" min="6.9 0 4.9" max="9.1 4 7.1" thickness="0.05">
        パターンプロバイダーが8つの別々のグループに分かれていることに注意してください。
    </BoxAnnotation>

    <BoxAnnotation color="#dddddd" min="5 4 4" max="8 5 5" thickness="0.05">
        チャンネルが満載の2本の通常ケーブルを結合するには、高密度ケーブルが必要です。
    </BoxAnnotation>

    <BoxAnnotation color="#dddddd" min="5 0 13" max="8 1 14" thickness="0.05">
        隣接するケーブルが接続されないように、異なるケーブル色が使用されます。
    </BoxAnnotation>


  <IsometricCamera yaw="315" pitch="30" />
</GameScene>

## チャンネルモード

マインクラフト1.18用のAE2
10.0.0では、ワールド内でのAE2チャンネルの動作を変更する新しいオプションが導入されています。このオプションを制御する一般セクション(`channels`)に新しい設定オプションがあり、オペレーターがゲーム内からモードと設定を変更するための新しいゲーム内コマンドもあります。モードを変更するにはコマンド`/ae2 channelmode <mode>`を使用し、現在のモードを表示するには`/ae2 channelmode`を使用します。ゲーム内でモードが変更されると、既存のグリッドはすべて再起動され、新しいモードがすぐに使用されます。

これは、マインクラフト1.12で利用可能だったオプションを復活させて改善し、もう少しゆったりとしたゲームプレイを望みながら、メカニズムを完全に削除したくないプレイヤーのために、より良いオプションを導入します。

次の表は、構成ファイルとコマンドの両方で使用可能なモードを示しています。

| 設定 | 説明 |
| ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `default` | このウェブサイト全体で説明されているケーブルおよびアドホックネットワークのチャンネル容量を備えた標準モード |
| `x2` | すべてのチャンネル容量が2倍になります(通常のケーブルでは16、高密度ケーブルでは64、アドホックネットワークでは16チャンネルをサポートします) |
| `x3` | すべてのチャンネル容量が3倍になります(通常のケーブルでは24、高密度ケーブルでは96、アドホックネットワークでは24チャンネルをサポートします) |
| `x4` | すべてのチャンネル容量が4倍になります(通常のケーブルでは32、高密度ケーブルでは128、アドホックネットワークでは32チャンネルをサポートします) |
| `x5`～`x20` | すべてのチャンネル容量がその倍数になります(`x10`の場合、通常のケーブルでは80、高密度ケーブルでは320、アドホックネットワークでは80チャンネルをサポートします) |
| `infinite` | すべてのチャンネル制限が削除されます。コントローラーはグリッドの電力消費を依然として*大幅*に削減します。スマートケーブルは、完全にオフ(チャンネルが伝送されない)と完全にオン(1つ以上のチャンネルが伝送される)の間でのみ切り替わります。|