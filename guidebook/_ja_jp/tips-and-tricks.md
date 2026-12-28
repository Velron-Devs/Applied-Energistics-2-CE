---
navigation:
  title: ヒントとコツ
  position: 20
---

# ヒントとコツ

大量のランダムなちょっとしたおすすめ

* OptiFineを削除しよう
* ズームと注釈の非表示/表示ボタンがあるガイドブックのシーンを回転したりズームしたりできます
* ネットワークをツリー状に保ち、ループを避ける
* [チャンネル](ae2-mechanics/channels.md)がネットワークをどのようにルーティングするかを深く理解していない限り、8個以下のグループで[デバイス](ae2-mechanics/devices.md)を完全にブロックします
* 木材を選択し、すべての[パターン](items-blocks-machines/patterns.md)にそれを使い続けます。そうですね、パターンの置換を有効にするとうまくいく場合もありますが、どこでも同じ木材タイプを使用すると手間が大幅に軽減されます。
* [パターン](items-blocks-machines/patterns.md)を<ItemLink id="pattern_access_terminal" />垂直に配置します/
  レシピを並行して実行できるように、パターンを[プロバイダー](items-blocks-machines/pattern_provider.md)間に分散します。
* ネットワークが電力スパイクを処理できるように、[エネルギーセル](items-blocks-machines/energy_cells.md)を追加します。
* <ItemLink id="condenser" />に水を入れることができます
* ネットワークをクリーンな状態に保つ最善の方法は、剣や防具などのランダムなMobの戦利品を置かないことです。エンチャントと耐久性のそれぞれのユニークな組み合わせは、別の[タイプ](ae2-mechanics/bytes-and-types.md)です。
* 「アイテム入力システム」イベントは、[処理パターン](items-blocks-machines/patterns.md)の結果を返すときに発生する必要があります。たとえば、<ItemLink id="import_bus" />、<ItemLink id="interface" />、または<ItemLink id="pattern_provider" />の戻りスロットを介して、結果を<ItemLink id="storage_bus" />のあるチェストにパイプするだけでは不十分です。
* ズームや注釈の非表示/表示ボタンを持つガイドブックのシーンに回転やズームができることを忘れないでください
* <ItemLink id="pattern_provider" />は、完全なレシピバッチだけを1つの側面でのみ送信します。これは、マシンが部分的なバッチを受け取らないようにするのに便利ですが、材料を複数の場所に移動させたい場合もあります。これを実現するには、<ItemLink id="interface" />を["パイプ"サブネット](example-setups/pipe-subnet.md)として使用するか、複数の異なるアイテムスタック、流体、化学物質などを一度に保持する機能を使用して、一種の中間チェスト/タンクとして使用します。
* ズームと注釈の非表示/表示ボタンがあるガイドブックのシーンを回転したりズームしたりできます