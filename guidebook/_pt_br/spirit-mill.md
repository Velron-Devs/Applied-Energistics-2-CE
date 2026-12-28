---
navigation:
  parent: occultae-index.md
  title: Moinho de Espíritos
  icon: ae2:spirit_mill
  position: 55
item_ids:
- ae2:spirit_mill
---

# Moinho de Espíritos

<BlockImage id="spirit_mill" scale="4" />

Uma gaiola de vidro com um espírito do Occultism preso dentro: dá para vê-lo trabalhando. Ele tritura com as
**receitas de moagem** do Occultism (minério em pó e afins), com o rendimento do espírito moedor do tier dele (Foliot,
Djinni, Afrit ou Marid), lido da própria configuração do Occultism, mas **muito mais rápido** (15× por padrão) e até 8
itens de uma pilha de uma vez.

**Só funciona numa rede ME**: precisa de um cabo com canal e energia. Fora da rede, não tritura nem aceita itens de
fora. Cada item triturado custa 5 AE.

* **Melhorias.** Dois slots ao lado da janela aceitam [Cartões Taumatúrgicos](ritual-chamber.md), um de cada, e eles
  se combinam: a **Celeridade** o deixa 4× mais rápido, a **Epifania** 8×, os dois juntos 32×. Com um tick ou menos o
  Moinho fica *instantâneo* e mói várias vezes por tick: o Marid chega lá só com a Celeridade, o Afrit com a Epifania,
  o Djinni e o Foliot com os dois. O bastante para uma Dimensional Miner com Time in a Bottle.

* **Prender o espírito.** O Moinho nasce vazio. Invoque e domine um espírito pelos rituais do Occultism e **clique nele
  com o Moinho na mão**: o espírito vai para dentro do bloco e o Moinho ganha o tier dele. Shift + clique de mão vazia
  no Moinho colocado o solta; quebrado, o Moinho leva o espírito no item.
* **Entrada.** A janela tem um **filtro** de nove slots: clique num slot com um item na mão (ou arraste do JEI) e o
  Moinho pede esse item à rede, 16 de cada vez, desde que tenha receita no tier dele. Com o **filtro vazio ele não
  pede nada**, então dá para abastecê-lo com funil ou cano (Pipez, por exemplo); eles só enxergam os slots de entrada
  e são recusados com o Moinho fora da rede, vazio ou com item sem receita.
* **Saída.** Por padrão para as máquinas vizinhas que sabem usar e depois a rede (veja abaixo). O botão de saída também tem *só rede* e *externa*, que deixa nos slots de saída, que um cano ou funil pode
  esvaziar. Saída cheia segura o Moinho.

## Ligando as máquinas

Encoste uma máquina na outra e elas se ligam. **Um cabo** tocando a cadeia basta (as máquinas se conectam entre si), e
**cada máquina gasta um canal**. O Moinho, a [Fornalha](spirit-furnace.md) e o [Cristalizador](spirit-crystallizer.md) passam
uns aos outros o que fazem:

* Por padrão (*Saída: máquinas, depois rede*), o que uma máquina faz vai **na hora**, no mesmo tick, para a entrada da
  vizinha que sabe usar (o pó do Moinho para a Fornalha, o pó de gema para o Cristalizador); só o resto vai para a rede. O
  Cristalizador tem preferência sobre a Fornalha, e a Fornalha sobre o Moinho.
* *Saída: rede* não alimenta as vizinhas, e *Saída: externa* deixa tudo nos slots de saída.
* Um item nunca volta a uma máquina do tipo por onde já passou, então um laço entre máquinas (lingote em pó em lingote) não
  gira para sempre nem multiplica o item.

<RecipeFor id="spirit_mill" />
