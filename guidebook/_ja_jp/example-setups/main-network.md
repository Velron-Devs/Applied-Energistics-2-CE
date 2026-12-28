---
navigation:
  parent: example-setups/example-setups-index.md
  title: メインネットワークの例
  icon: controller
---

# メインネットワークの例

他の多くの設定では、「メインネットワーク」が参照されます。また、これらすべての[デバイス](../ae2-mechanics/devices.md)がどのようにして機能的なシステムに組み合わされるのか疑問に思うかもしれません。以下に例を示します：

<GameScene zoom="2.5" interactive={true}>
  <ImportStructure src="../assets/assemblies/small_base_network.snbt" />

    <BoxAnnotation color="#33dd33" min="5 1 10" max="9 7 14" thickness="0.05">
        パターンプロバイダーと組立機の大規模なクラスターにより、パターンの作成、石切り、鍛冶に多くのスペースが提供されます。チェッカーボードパターンを使用すると、プロバイダーはコンパクトさを保ちながら複数の組立機を並行して利用できます。8のグループにすると、チャンネルが誤ってルーティングされることがなくなります。
    </BoxAnnotation>

    <BoxAnnotation color="#33dd33" min="13 10 12" max="14 11 14" thickness="0.05">
        実際には、それほど大きなコントローラーは必要ありません。人々の基地で見かける巨大なリングやキューブのデザインは、主に見た目をかっこよくするためだけのものです。
    </BoxAnnotation>

    <BoxAnnotation color="#33dd33" min="13 12 13" max="14 13 14" thickness="0.05">
        優れたネットワークには必ずエネルギーセルがあり、ゲームティックあたりのエネルギー入力を高め、電力の変動をスムーズにします。
    </BoxAnnotation>
    
    <BoxAnnotation color="#33dd33" min="2 1 10" max="4 4 13" thickness="0.05">
        おそらく、他のModの電力、原子炉、ソーラーパネル、発電機などを使用したいでしょう。火力発電機はまあまあですが、AE2はModpackで使用し、基地のメイン電力の発電機を使用するように設計されています。
    </BoxAnnotation>

    <BoxAnnotation color="#33dd33" min="15 1 9" max="16 3 14" thickness="0.05">
        外装は壁の後ろに物を隠すために使用できます。
    </BoxAnnotation>
    <BoxAnnotation color="#33dd33" min="15 3 12" max="16 10 14" thickness="0.05">
        外装は壁の後ろに物を隠すために使用できます。
    </BoxAnnotation>

    <BoxAnnotation color="#33dd33" min="13 9 7" max="14 10 9" thickness="0.05">
        一般的なストレージに、それほど多くのドライブやセルは必要ありません。4kまたは16kのセルを入れたドライブが2～4台あれば、ほとんどの場合は十分です。
    </BoxAnnotation>

    <BoxAnnotation color="#33dd33" min="13 9 10" max="14 11 11" thickness="0.05">
        大容量ストレージの場合、大きなセルを特定のアイテムにフィルタリングし、別のドライブでより高い優先度に設定します。
    </BoxAnnotation>

    <BoxAnnotation color="#33dd33" min="10 9 13" max="11.7 13 14" thickness="0.05">
        インターフェースベースの自動ストックです。
    </BoxAnnotation>

    <BoxAnnotation color="#33dd33" min="6 10 12" max="9 12 15" thickness="0.05">
        チャージャー自動化設定を複数のチャージャーに論理的に拡張します。
    </BoxAnnotation>

    <BoxAnnotation color="#33dd33" min="2 10 12" max="5 11 15" thickness="0.05">
        1.20では、刻印機が出力を自動排出できるようになったため、プロセッサを自動化する別の方法になりました。
    </BoxAnnotation>

    <BoxAnnotation color="#33dd33" min="3 10 10" max="4 12 11" thickness="0.05">
        1.20では、刻印機が出力を自動排出できるようになったため、プロセッサを自動化する別の方法になりました。
    </BoxAnnotation>

    <BoxAnnotation color="#33dd33" min="7.2 9.2 8.2" max="7.8 10 8.8" thickness="0.05">
        無線アクセスポイントが中央にあるのは、その範囲が球形だからです。
    </BoxAnnotation>

    <BoxAnnotation color="#33dd33" min="14 1 2" max="16 5 7" thickness="0.05">
        通常は、大きなジョブ用の大きなクラフトCPUを1～2台と、それらが忙しい間に別のジョブを処理する小さめのCPUを数台用意します。
    </BoxAnnotation>

    <BoxAnnotation color="#33dd33" min="5 3 6" max="6 4 7" thickness="0.05">
        8台を超えるデバイスがある場合(8か所以上に配布する場合など)、サブネットに独自のコントローラーが必要になることがあります。
    </BoxAnnotation>

    <BoxAnnotation color="#33dd33" min="7.3 1 3.3" max="9.7 4 6" thickness="0.05">
        ケルタスファーム
    </BoxAnnotation>

    <BoxAnnotation color="#33dd33" min="10.3 1 2.3" max="12.7 3.7 5" thickness="0.05">
        水への投入の自動化です。
    </BoxAnnotation>

  <IsometricCamera yaw="135" pitch="15" />
</GameScene>
