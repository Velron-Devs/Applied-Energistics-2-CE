---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: モブの魂
  icon: mob_soul_storage_cell_1k
  position: 414
categories:
- tools
item_ids:
- ae2:soul_reliquary
- ae2:soul_designator
- ae2:reliquary_card_range
- ae2:reliquary_card_amplifier
- ae2:mob_soul_storage_cell_1k
- ae2:mob_soul_storage_cell_4k
- ae2:mob_soul_storage_cell_16k
- ae2:mob_soul_storage_cell_64k
- ae2:spirit_quartz
- ae2:spirit_geode
- ae2:small_spirit_quartz_bud
- ae2:medium_spirit_quartz_bud
- ae2:large_spirit_quartz_bud
- ae2:spirit_quartz_cluster
- ae2:chalk_anima
- ae2:chalk_anima_impure
- ae2:anima_alloy_ingot
- ae2:anima_press
- ae2:printed_anima_circuit
- ae2:anima_processor
---

# モブの魂

Occultismがあると、ネットワークにモブの魂を種類ごとに保存できます。Industrial Foregoing Soulsの[魂](souls.md)とは別のものです。

魂はターミナルにそのモブの姿で表示されます。専用のセルには1バイトあたり8個、最大63種類のモブの魂が入ります。セルはパーティションでき、反転カード、等分配カード、オーバーフロー破棄カードを入れられます。

魂をフィルターに設定するには、中身の入った魂の宝石でフィルタースロットを右クリックします。ターミナルでは、それを持って右クリックすると魂が保存され、宝石は手元に残ります。設定の`ritualChamberSoulGems`が有効なら、[儀式の間](ritual_chamber.md)で魂を宝石に戻せます。

<OptionalSection modId="occultism">
  <RecipeFor id="mob_soul_storage_cell_1k" />

  <RecipeFor id="mob_soul_storage_cell_4k" />

  <RecipeFor id="mob_soul_storage_cell_16k" />

  <RecipeFor id="mob_soul_storage_cell_64k" />
</OptionalSection>

## 魂の祭壇

周囲で死んだモブの魂を、何に倒されたかに関係なくネットワークに入れます。モブのドロップは変わりません。上下左右4ブロックまで届き、画面左のボタンでその範囲をワールドに表示できます。チャンネルが必要で、上面以外のどの面からも接続できます。

モブごとに100 AE、さらに最大体力1ポイントにつき5 AEを消費します。エネルギーが足りない場合や、魂を入れる空きがない場合は何も収穫しません。プレイヤー、防具立て、ボスは魂を落としません。

カードスロットは2つあります。
- **祭壇範囲カード**: 全方向に2ブロック広がります。
- **祭壇増幅カード**: モブごとの魂が1個増えますが、エネルギーは3倍になります。2枚では魂3個でエネルギー9倍です。

フィルターにはスポーンエッグと中身の入った魂の宝石を設定できます。その上の欄では、<ItemLink id="export_bus" />と同じようにタグでモブを絞り込めます。左のボタンで、それらのモブだけを収穫するか、それ以外をすべて収穫するかを切り替えます。フィルターが空の場合はすべて収穫します。

中身の入った魂の宝石、三位一体の宝石、脆い魂の宝石で右クリックすると、中のモブが魂として保存されます。ホッパーやパイプでも搬入でき、空の宝石はネットワークに入ります。Ender IOのSoul VialとIndustrial ForegoingのMob Imprisonment Toolも使えます。

バグなどで体力がないまま5秒間範囲内に残っているモブは削除されます。

<OptionalSection modId="occultism">
  <RecipeFor id="soul_reliquary" />

  <RecipeFor id="reliquary_card_range" />

  <RecipeFor id="reliquary_card_amplifier" />
</OptionalSection>

## 魂の指定器

魂の祭壇のフィルターを離れた場所から設定します。スニークしながら祭壇を右クリックしてリンクし、モブを右クリックするとフィルターに追加、または削除されます。

<OptionalSection modId="occultism">
  <RecipeFor id="soul_designator" />
</OptionalSection>

[召喚アンカー](summoner.md)を召喚機にリンクすることもできます。

## 材料

- **妖霊クォーツ**: <ItemLink id="charged_certus_quartz_crystal" />を妖霊の炎に投げ込みます。
- **妖霊のジオード**: 3ブロック以内で妖霊の炎が燃えている間、芽生えたアメジストのように空いた面に妖霊クォーツが育ちます。
- **アニマのチョーク**: 不純なアニマのチョークを妖霊の炎に投げ込みます。妖霊の辞典に載っている魔法陣「アニマの円」のグリフを描きます。
- **アニマ合金**: アニマの円で、束縛済みのジンの束縛の書、鉄インゴット2個、妖霊クォーツ2個を使い、一般的なモブを生け贄にする儀式です。2個できます。
- **アニマ回路の金型**: 同じ円での別の儀式で、鉄ブロック、アニマ合金2個、妖霊クォーツ1個、異界石2個を使います。<ItemLink id="inscriber" />と鉄ブロックで複製できます。

<OptionalSection modId="occultism">
  <RecipeFor id="chalk_anima_impure" />

  <RecipeFor id="printed_anima_circuit" />

  <RecipeFor id="anima_processor" />
</OptionalSection>
