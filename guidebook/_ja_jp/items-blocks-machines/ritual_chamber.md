---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: 儀式の間
  icon: ritual_chamber_marid
  position: 415
categories:
- tools
item_ids:
- ae2:ritual_chamber
- ae2:ritual_chamber_foliot
- ae2:ritual_chamber_djinni
- ae2:ritual_chamber_afrit
- ae2:ritual_chamber_marid
- ae2:thaumaturgic_card_celerity
- ae2:thaumaturgic_card_epiphany
---

# 儀式の間

儀式の間は、ネットワークの[自動クラフト](../ae2-mechanics/autocrafting.md)の一部として、Occultismの儀式を自動で行います。パターンは不要です。知っている儀式をすべてネットワークに提供し、材料、本、生贄を消費します。チャンネルが必要です。

<OptionalSection modId="occultism">
  <RecipeFor id="ritual_chamber" />
</OptionalSection>

## 強化

新しい儀式の間は空で、儀式を行えません。画面の右側に表示される魔法陣を作る材料（チョーク、キャンドル、クリスタル、鉢）を、手またはパイプで入れてください。グリフ1つにつきチョークを1回分使います。そろったらボタンを押します。覚えたことは壊しても残ります。

矢印で6つの系統を切り替えます。
- **作成**：儀式の間に妖霊を宿します。フォリオット、ジン、アフリート、マリッドの順です。
- **召喚**：儀式の間ではなく、ネットワークの[召喚機](summoner.md)のための儀式です。
- **憑依**：憑依されたモブを召喚する儀式では、代わりにそのモブのドロップ品が手に入ります。
- **交信**：野生の妖霊と異界の妖霊の儀式です。
- **復活**：これも召喚機のための儀式です。
- **アニマ**：[アニマの円](ritual_infusions.md)の儀式です。注入は含みません。大きなアニマの円は、最後の円への途中段階です。

ほかの系統のレベルには、十分に強い妖霊を宿した儀式の間が必要です。

## 儀式

儀式の間は、ネットワークの[クラフトCPU](crafting_cpu_multiblock.md)のコプロセッサを使います。儀式1つにつき1個を使い、すべての儀式の間で共有します。1個もなければ何もしません。同時に行える儀式は、フォリオットで2つ、ジンで4つ、アフリートで8つ、マリッドで16までです。

儀式にかかる時間はワールドで行う場合と同じで、1000 AEを消費します。ジン、アフリート、マリッドの儀式では2倍、4倍、8倍になります。生贄には、ネットワークに保存された[モブの魂](mob_souls.md)を使います。

妖霊を宿した儀式の間は、次のこともできます。
- 妖霊の炎によるアイテムの変化を、1個につき50 AEで一瞬で行います。
- ネットワークに保存された傷んだ採掘者のランプを、Occultismの修理の儀式で修理します。アフリートかマリッドが必要です。
- 設定の`ritualChamberSoulGems`が有効なら、ネットワークの魂を空の魂の宝石に入れます。

## カード

それぞれ1枚ずつ入れられます。
- **迅速**：儀式が4倍速くなります。
- **顕現**：儀式が一瞬で終わります。

<OptionalSection modId="occultism">
  <RecipeFor id="thaumaturgic_card_celerity" />

  <RecipeFor id="thaumaturgic_card_epiphany" />
</OptionalSection>
