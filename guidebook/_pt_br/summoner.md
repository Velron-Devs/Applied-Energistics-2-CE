---
navigation:
  parent: occultae-index.md
  title: Invocador
  icon: ae2:summoner
  position: 40
item_ids:
- ae2:summoner
- ae2:summon_anchor
- ae2:ritual_terminal
---

# Invocador

<BlockImage id="summoner" scale="4" />

Invoca mobs **no mundo, logo acima dele**. Clique para abrir.

* **À esquerda:** as almas da rede (com a quantidade) e os rituais de invocação liberados (✦), que vêm dos pentáculos
  das [Câmaras Rituais](ritual-chamber.md) da mesma rede.
* **À direita:** o selecionado, os ingredientes (✖ no que falta), a quantidade e **Invocar**. Os pedidos entram numa
  fila de até 4 (8, 16 ou 32 com os [Selos de Ascensão](ascension.md)).
* **Almas** invocam o mob **sem drops nem XP** (senão uma alma viraria drops).
* **Rituais:** possessões, hordas selvagens, espíritos com trabalho, familiares, até o espírito do tier do
  Invocador (um Invocador Foliot só roda rituais Foliot). Quem executa é o próprio ritual do
  Occultism, então o espírito nasce com o trabalho certo e o familiar fica com quem pediu.
* **Manter N vivos:** o botão `Pedido`/`Manter` troca o modo. Em "Manter", o Invocador conta os mobs dele por perto a
  cada 2 segundos e invoca mais um quando houver menos que N. Ao lado de um [Altar de Almas](soul-reliquary.md),
  vira uma farm sem redstone.
* **Redstone:** um pulso repete o último pedido.
* **Cancelar:** o botão `X` cancela a invocação em andamento e devolve a alma ou os ingredientes à rede (a energia
  gasta não volta).
* **Âncora de Invocação** (Invocador Afrit ou acima): <ItemLink id="summon_anchor" /> faz o mob aparecer em cima dela. Não precisa de cabo: vincule com o
  [Designador de Almas](souls.md) e escolha entre as vinculadas pelo botão `A` ou
  com o [Designador de Almas](souls.md). Âncora bloqueada, descarregada ou removida cancela o pedido e devolve os
  recursos.
* **Terminal Ritualístico:** <ItemLink id="ritual_terminal" /> lista as Câmaras e os Invocadores da rede e cancela
  invocações à distância.
* **Energia:** por alma, 200 AE + 10 por ponto de vida do mob (vaca 300, warden 5200); por ritual, 1000 AE vezes
  o tier do espírito.
* **Cartões Taumatúrgicos:** clique no Invocador com o cartão na mão para instalar.

<RecipeFor id="summoner" />

Sobe de tier com os [Selos de Ascensão](ascension.md).
