---
navigation:
  parent: occultae-index.md
  title: Altar de Almas
  icon: ae2:soul_reliquary
  position: 30
item_ids:
- ae2:soul_reliquary
- ae2:reliquary_card_range
---

# Altar de Almas

<BlockImage id="soul_reliquary" scale="4" />

O Altar não fere ninguém. Quando um mob morre perto dele, de qualquer jeito (espada, fazenda de mobs, lava, queda),
ele **colhe a alma** e a manda para a rede ME, pagando a energia do AE2 (100 AE + 5 por ponto de vida do mob). Os
drops ficam onde caíram: o Altar só leva a alma.

* **Área:** um cubo em volta do bloco, de raio 4 (9×9×9) no Foliot. Cada [Selo de Ascensão](ascension.md) soma 2 ao
  raio, e no Marid cada alma custa metade da energia.
* **Ver alcance:** o botão no rodapé da interface desenha no mundo, com partículas ciano, as arestas do cubo.
* **Mobs presos:** um mob com 0 de vida que o jogo nunca remove (a morte dele foi cancelada por outro mod) ignora
  qualquer dano, até o `/kill`. Depois de 100 ticks assim dentro da área, o Altar colhe a alma dele e o tira do
  mundo. Jogadores, chefes e a tag soulless nunca são tocados; `altar.cleanStuckMobs` desliga.
* **Vários Altares:** a morte vai para o mais próximo que aceitar a alma.
* **Nunca rendem alma:** jogadores, chefes, os mobs da tag `ae2:soulless` e os mobs invocados de uma alma (senão
  alma → Invocador → Altar seria um ciclo). A alma levada pela [Lâmina Ceifadora](ritual-infusions.md) também não
  é colhida de novo.

Também extrai a alma de Soul Gems e Soul Vials cheios (clique, hopper ou export bus).

## Filtro

Clique para abrir. A grade 9×2 é o filtro (lista branca ou negra). Arraste ovos do JEI, clique com um ovo ou Soul Gem
cheia, use o [Designador de Almas](souls.md) ou digite uma tag de mobs como `#c:cows` no campo abaixo da grade. Botão
direito remove.

## Cartões

<ItemLink id="reliquary_card_range" />: +2 de raio cada, até 2.

<RecipeFor id="soul_reliquary" />

<RecipeFor id="reliquary_card_range" />

Sobe de tier com os [Selos de Ascensão](ascension.md).
