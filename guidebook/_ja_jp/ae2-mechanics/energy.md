---
navigation:
  parent: ae2-mechanics/ae2-mechanics-index.md
  title: エネルギー
  icon: energy_cell
---

# エネルギー

ネットワークの稼働にはエネルギーが必要です。ネットワークには、[デバイス](../ae2-mechanics/devices.md)が直接引き出すエネルギープールがあり、<ItemLink id="vibration_chamber" />、<ItemLink id="energy_acceptor" />(および<ItemLink id="controller" />)が追加します。ネットワークのエネルギー統計を表示するには、<ItemLink id="network_tool" />使用してネットワーク上の任意の場所を右クリックするか、ネットワークのコントローラーがある場合はそれを右クリックします。このネットワーク全体のストレージと配布は、エネルギー転送速度の制限がないことを意味し、デバイスは任意の量のエネルギーを引き出すことができ、エネルギーアクセプターは機能的に無制限の速度で取り込むことができ、制限されるのはエネルギーストレージのみです。

## エネルギーを受け入れる

<Row>
  <BlockImage id="energy_acceptor" scale="4" />

  <GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/blocks/cable_energy_acceptor.snbt" />
  </GameScene>

  <BlockImage id="controller" p:state="online" scale="4" />

  <BlockImage id="vibration_chamber" p:active="true" scale="4" />
  
  <BlockImage id="crystal_resonance_generator" scale="4" />
</Row>

AE2は内部的にForgeエネルギー(Forge上)またはTechRebornエネルギー(Fabric上)を使用しません。代わりに、それを独自の単位であるAEに変換します。この変換は一方向です。エネルギーは<ItemLink id="energy_acceptor" />と<ItemLink id="controller" />によって変換できますが、より多くの[チャンネル](../ae2-mechanics/channels.md)にはコントローラーフェイスを使用する方が適しています。<ItemLink id="vibration_chamber" />や<ItemLink id="crystal_resonance_generator" />を使用して受動的に生成することもできますが、AE2は、より優れたエネルギー生成機能を持つ他の技術Modと組み合わせて使用するように設計されています。

つまり、ベースのエネルギー分配インフラストラクチャーをレイアウトする際には、AE2ネットワークを単一の大規模なマルチブロックマシンとして考えるのが最適です。

ForgeエネルギーとTechrebornエネルギーの変換比率は

*   2 FE = 1 AE (Forge)
*   1 E = 2 AE (Fabric)

## エネルギーストレージ

<Row>
  <BlockImage id="energy_cell" scale="4" p:fullness="4" />

  <BlockImage id="dense_energy_cell" scale="4" p:fullness="4" />

  <BlockImage id="creative_energy_cell" scale="4" />
</Row>

当然ながら、ネットワークは、保存できる量を超えるエネルギーを1ゲームティックで取り込んだり消費したりすることはできません。ネットワークが800
AEしか保存できない場合、その[デバイス](../ae2-mechanics/devices.md)がエネルギーを要求したときに、使用できるのは最大800
AEまで(ストレージがいっぱいであると仮定)エネルギーアクセプターはネットワークに挿入できるのは最大800 AEまで(ストレージが空であると仮定)になります。

これは、おかしな挙動のよくある原因です。エネルギーアクセプター、ドライブ、ターミナル、いくつかのデバイスだけの小さなネットワークを作り、インベントリから大量のアイテムを一気にネットワークに入れようとした場合などです。丸石を1ゲームティックで一度に全部入れるには、ネットワークに蓄えられている以上のエネルギーが必要です。そのため一部の丸石は入らず、ネットワークはエネルギーが尽きて再起動します。

**これはエネルギーセルを追加することで解決できます。**

ネットワークには、ケーブル、マシン、またはパーツごとに25 AEのエネルギーバッファーが組み込まれています。

<ItemLink id="controller" />には、8,000 AEの小さな内部エネルギーストレージがあります

<ItemLink id="energy_cell" />は200k AEを保存でき、ほとんどのユースケースでは1つで十分であり、通常のネットワーク使用時の電力サージに簡単に対応できます。

<ItemLink id="dense_energy_cell" />は1.6M
AEを蓄えることができ、蓄えられた電力でネットワークを稼働させたい場合や、大規模な[空間ストレージ](spatial-io.md)セットアップの大量の瞬間エネルギー消費を処理したい場合に使用します。

<ItemLink id="creative_energy_cell" />は、無制限の電力などを提供する、テスト用のクリエイティブアイテムです。
