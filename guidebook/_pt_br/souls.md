---
navigation:
  parent: occultae-index.md
  title: Almas na rede ME
  icon: ae2:soul_storage_cell_1k
  position: 20
item_ids:
- ae2:soul_storage_cell_1k
- ae2:soul_storage_cell_4k
- ae2:soul_storage_cell_64k
- ae2:soul_storage_cell_16k
- ae2:soul_designator
---

# Almas na rede ME

A **alma** é um recurso próprio da rede, um por tipo de mob ("Alma de Vaca ×128"). No terminal ela aparece com o ovo do
mob, e dá para filtrar por tag de entidade (`#c:cows`).

* As **Células de Almas** (1k, 4k, 16k, 64k) vão nos drives como qualquer célula.
* As almas vêm do [Altar de Almas](soul-reliquary.md): ele colhe a alma dos mobs que morrem perto dele e extrai
  a alma de Soul Gems e Soul Vials cheios.
* As almas pagam os **sacrifícios** dos padrões da [Câmara Ritual](ritual-chamber.md), são invocadas pelo
  [Invocador](summoner.md).
* Com `chamberSoulGemPatterns` ligado na config, uma Câmara Ritual oferece **Soul Gem vazia + 1 alma → Soul Gem
  com o mob** (desligado por padrão, para o terminal não se encher de Soul Gems).

## Designador de Almas

<ItemImage id="soul_designator" scale="2" />

Shift + clique direito num Altar de Almas vincula. Depois, clique direito num mob adiciona o tipo dele ao filtro do
Altar, e shift + clique direito remove. Funciona até em aldeões (a troca não abre).

Ele também aponta um [Invocador](summoner.md) para uma Âncora de Invocação: shift + clique direito no Invocador
vincula, depois shift + clique direito numa Âncora (não precisa de cabo). Repetir na Âncora em uso desvincula.

<RecipeFor id="soul_storage_cell_1k" />

<RecipeFor id="soul_designator" />
