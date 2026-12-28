---
navigation:
  title: はじめに(1.20以降)
  position: 10
---

<div class="notification is-info">
  以下の情報はマインクラフト1.20以降のApplied Energics 2にのみ適用されます。
</div>

# はじめに

## 最初の材料を集める

<GameScene zoom="4" background="transparent">
  <ImportStructure src="assets/assemblies/meteor_interior.snbt" />
</GameScene>

Applied Energistics
2を始めるには、まず[隕石](ae2-mechanics/meteorites.md)を見つける必要があります。これらはかなり一般的であり、地形に大きな穴を残す傾向があるため、探検中に遭遇したことがあるかもしれません。まだクラフトしていない場合は、最も近い<ItemLink id="mysterious_cube" />を指す<ItemLink id="meteorite_compass" />を作成できます。

隕石を見つけたらその中心に向かって採掘します。中央にはケルタスクォーツの塊、ケルタスクォーツの芽、さまざまな種類の[芽生えたケルタスブロック](items-blocks-machines/budding_certus.md)、そして神秘的なキューブが見つかります。

見つけたケルタスクォーツの塊とケルタスクォーツブロックを採掘します。(ケルタスクォーツは[鉱石](items-blocks-machines/certus_quartz_ore.md)からも採掘できます。)芽生えたケルタスブロックも拾えますが、シルクタッチがないと1段階劣化します。

完璧な芽生えたケルタスは壊さないでください。シルクタッチでも傷ついた芽生えたケルタスに劣化し、完璧な状態に戻すにはネザースターが必要です。

また、隕石の中心にある神秘的なキューブを採掘して、金型を4つすべて入手します。

## 成長中のケルタスクォーツ

<GameScene zoom="4" background="transparent">
<ImportStructure src="assets/assemblies/budding_certus_1.snbt" />
</GameScene>

アメジストと同様に、ケルタスクォーツの芽は[芽生えたケルタスブロック](items-blocks-machines/budding_certus.md)から発芽します。成長が終わっていない芽を破壊した場合、幸運によって変化しない<ItemLink id="certus_quartz_dust" />をドロップします。完全に成長した塊を破壊すると、4つの<ItemLink id="certus_quartz_crystal" />がドロップされ、幸運によってこの数が増加します。

芽生えたケルタスブロックには次の4つの段階があります: 完璧な、傷ついた、欠けた、壊れかけ。

<GameScene zoom="4" background="transparent">
<ImportStructure src="assets/assemblies/budding_blocks.snbt" />
<IsometricCamera yaw="195" pitch="30" />
</GameScene>

芽が次の段階に成長するたびに、芽生えたブロックは1段階ずつ劣化し、最終的には普通のケルタスクォーツブロックに変わる可能性があります。芽生えたブロック(またはケルタスクォーツブロック)を1つ以上の<ItemLink id="charged_certus_quartz_crystal" />と一緒に水に投げ込むことで修復(および新しい芽生えたブロックの作成)ができます。

<RecipeFor id="damaged_budding_quartz" />

完璧な芽生えたケルタスブロックは劣化せず、無限にケルタスを生成します。ただし、シルクタッチがあってもツルハシでは移動できず([空間ストレージ](ae2-mechanics/spatial-io.md)を使えば移動*できます*)、[クラフト](items-blocks-machines/budding_certus.md#レシピ)にはネザースターが必要です。

ケルタスクォーツの芽は、それ自体では非常にゆっくりと成長します。幸いなことに、<ItemLink id="growth_accelerator" />は、芽生えたブロックの隣に配置すると、このプロセスを大幅に加速します。最優先事項として、これらをいくつか構築する必要があります。

<GameScene zoom="4" background="transparent">
<ImportStructure src="assets/assemblies/budding_certus_2.snbt" />
<IsometricCamera yaw="195" pitch="30" />
</GameScene>

<ItemLink id="energy_acceptor" />や<ItemLink id="vibration_chamber" />も作るのに十分なクォーツがない場合は、<ItemLink id="crank" />を作って加速器の端に貼り付けることができます。

ケルタスを自動的に収集する方法については、[こちら](example-setups/simple-certus-farm.md)で説明されています。

## フルーシュについての余談

必要となるもう1つの材料はフルーシュです。これは成長加速器の作成ですでに使用したことがあります。チャージ済みケルタス、レッドストーン、ネザークォーツを水に投げ込むことで作られます。これを自動的に行うことは「読者の課題として残す」に記されています。

まだ作成していない場合は、<ItemLink id="charged_certus_quartz_crystal" />を作成するために<ItemLink id="charger" />が必要です。

## いくつかのプロセッサの刻印

隕石の採掘で、あなたは神秘的なキューブを壊すことから4つの「金型」を見つけるでしょう。これらは3種類のプロセッサを作るために<ItemLink id="inscriber" />で使用されます。

<ItemGrid>
  <ItemIcon id="silicon_press" />

  <ItemIcon id="logic_processor_press" />

  <ItemIcon id="calculation_processor_press" />

  <ItemIcon id="engineering_processor_press" />
</ItemGrid>

刻印機はバニラのかまどによく似た両面の機械です。上部または下部から挿入すると、アイテムは上部または下部のスロットに配置され、側面または背面から挿入すると、中央のスロットに挿入されます。結果は横からでも後ろからでも取得できます。

ホッパーによる自動化を容易にするため(そしてパイプのスパゲッティを減らすため)、刻印機を<ItemLink id="certus_quartz_wrench" />で回転させることができます。

次のステップに備えて各タイプのプロセッサをいくつか作成し、ごく基本的なMEシステムを構築してください。プロセッサ生産の自動化は「[読者の課題として残す](example-setups/processor-automation.md)」です。

## 物質エネルギー技術: MEネットワークとストレージ

### MEストレージとは？

発音は「エム・イー」で、Matter Energy(物質エネルギー)の略です。

Matter EnergyはApplied Energistics
2の主要な構成要素です。マルチブロックチェストの狂気の科学者バージョンのようなもので、保管状況に革命をもたらすことができます。MEはMinecraftの他のストレージシステムとは大きく異なり、慣れるには少し柔軟な発想が必要かもしれません。しかし一度使い始めれば、わずかなスペースでの膨大なストレージや複数のアクセスターミナルは、可能になることのほんの一部にすぎません。

### 始めるには何を知っておく必要がありますか？

まず、MEはアイテムを[ストレージセル](items-blocks-machines/storage_cells.md)と呼ばれる別のアイテムの中に保存します。セルには5つの段階があり、段階が上がるほど容量が増えます。ストレージセルを使用するには<ItemLink id="chest" />または<ItemLink id="drive" />のいずれかの中に配置する必要があります。

<ItemLink id="chest" />はセル内に配置するとすぐにその内容を表示し、<ItemLink id="minecraft:chest" />のようにアイテムを追加したり削除したりできます。ただし、アイテムは実際にはストレージセルに保存され、<ItemLink id="chest" />自体には保存されないという点が異なります。

<ItemLink id="chest" />は状況に応じて使い分けられ、実用性も限られています。AE2を最大限に活用するには、[MEネットワーク](ae2-mechanics/me-network-connections.md)をセットアップする必要があります。

## 初めてのMEシステム

Applied Energistics 2に必要な基本的な素材や機械がすべて揃いましたので、いよいよ最初のME(Matter
Energy)システムを構築できます。これは非常に基本的なもので自動作成やロジスティクスはなく、シンプルで検索可能なストレージだけです。

<GameScene zoom="6" interactive={true}>
<ImportStructure src="assets/assemblies/tiny_me_system.snbt" />

</GameScene>

*   材料リスト:
    * 1x <ItemLink id="drive" />
    * <ItemLink id="terminal" />または<ItemLink id="crafting_terminal" /> x1
    * 1x <ItemLink id="energy_acceptor" />
    * いくつかの[ケーブル](items-blocks-machines/cables.md)、ガラス、カバー付き、またはスマートだが高密度ではないもの
    * いくつかの[ストレージセル](items-blocks-machines/storage_cells.md)で、容量と種類の適切な組み合わせとして4kの種類が推奨されます(4kと1kを[分割](items-blocks-machines/cell_workbench.md)して組み合わせるとより効率的ですが、これは複雑なのでここでは説明しません)
---
1.  ドライブを設置します。
2.  エネルギーアクセプター(および他のいくつかのAE2[デバイス](ae2-mechanics/devices.md))には、キューブモードとフラットモードの2つのモードがあります。これらはクラフトグリッドで相互に切り替えることができます。エネルギーアクセプターがキューブの場合は、ドライブの隣に配置します。平らな四角形の場合は、ドライブにケーブルを配置し、その上にアクセプターを配置します。
3.  お気に入りのエネルギー生成Modからのケーブル/パイプ/導管を使用して、エネルギーアクセプターにエネルギーを流します。
4.  ケーブルをドライブの上(または目の高さ)に置き、その上に端末またはクラフト端末を置きます。
5.  ストレージセルをドライブに挿入します。
6.  利益を得ます
7.  ターミナルの設定をいじります。
8.  究極のパワーと能力を満喫しましょう
9.  このネットワークは、大局的に見るとかなり小さいものであることを認識してください

### ネットワークの拡大

これで基本的なストレージと、それにアクセスする手段ができました。良いスタートですが、そろそろ加工も自動化したくなるでしょう。

良い例としては、かまどの上部に<ItemLink id="export_bus" />を配置して鉱​​石を投入し、かまどの下部に<ItemLink id="import_bus" />を配置して精錬した鉱石を抽出することが挙げられます。

<ItemLink id="export_bus" />を使用すると、ネットワークから接続されたインベントリにアイテムをエクスポートできます。一方、<ItemLink id="import_bus" />を使用すると、接続されたインベントリからネットワークにアイテムをインポートできます。

### 限界を乗り越える

そろそろ[デバイス](ae2-mechanics/devices.md)が8台近くになっている頃でしょう。9台になると、[チャンネル](ae2-mechanics/channels.md)の管理が必要になります。すべてのデバイスではありませんが、多くのデバイスは機能するためにチャンネルを必要とします。

デフォルトでは、ネットワークは8つのチャンネルをサポートできますが、この制限を超えるとネットワークに<ItemLink id="controller" />を追加する必要があります。これにより、ネットワークを大幅に拡張できます。[スマートケーブル](items-blocks-machines/cables.md)を使用すると、チャンネルがネットワーク上でどのようにルーティングされるかを確認できます。チャンネルの動作を学習し始めるとき、またはレッドストーンやグロウストーンがたくさんある場合に、これらを多用してください。
