---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Invocador
  icon: summoner
  position: 416
categories:
- tools
item_ids:
- ae2:summoner
- ae2:summon_anchor
- ae2:soul_emitter
- ae2:ritual_terminal
---

# Invocador

O Invocador traz ao mundo as criaturas dos rituais do Occultism, ou as das [almas de criaturas](mob_souls.md). Ele precisa de um canal,
e pode ser conectado por todos os lados menos por cima. As criaturas aparecem logo acima dele.

<OptionalSection modId="occultism">
  <RecipeFor id="summoner" />
</OptionalSection>

## O que ele invoca

- **Almas**: qualquer criatura cuja alma esteja na rede, por uma alma, 200 AE e mais 10 AE por ponto da sua vida máxima. Ela não solta
  itens nem experiência, mas sua alma pode ser colhida de novo: só uma, sejam quais forem os cartões do altar. Os slimes saem pequenos.
- **Rituais**: os dos pentáculos das linhas Invocação e Ressurreição de uma [Câmara de Rituais](ritual_chamber.md) da mesma
  rede. Duram o mesmo que no mundo, e custam tanta energia quanto na câmara. O item que um ritual pede para usar por perto
  precisa estar na rede, e é devolvido.

Os rituais do Afrit e do Marid desvinculados os invocam como no mundo: eles não são mansos. As criaturas dos rituais soltam itens.

## Sua tela

Escolha à esquerda o que invocar, e à direita um número:
- **Invocar**: essa quantidade, até 64, um depois do outro. Um pulso de redstone repete o último pedido.
- **Manter**: invoca outra criatura sempre que houver menos das suas do que este número a até 16 blocos. Até 4.
- **Parar**: devolve os ingredientes da invocação atual, e esquece todo o resto. A energia é perdida.

Se faltar algo, o pedido é descartado e o motivo é mostrado. Se faltar energia, ele espera por ela.

Os terminais também podem pedir invocações, como parte da [fabricação automática](../ae2-mechanics/autocrafting.md) da rede, que então
fabrica os ingredientes que faltarem. Os rituais que invocam uma criatura domesticada só estão na tela do Invocador, pois precisam saber de quem ela é.

Ele aceita os Cartões Taumatúrgicos da câmara: Celeridade o torna 4 vezes mais rápido, e Epifania, instantâneo.

Os [Selos de Ascensão](ascension_seals.md) aumentam de 4 para 32 o que ele pode manter e pôr na fila. Cada ritual precisa do selo do seu espírito; só os de Foliot não precisam de nenhum.

## Âncora de Invocação

Com o selo do Afrit, as criaturas podem aparecer acima de uma âncora. Ela não precisa de cabo. Agache + clique direito no Invocador com o
[Designador de Almas](mob_souls.md), e depois na âncora. Faça de novo para deixar de usá-la. Um Invocador pode ter 16 âncoras na sua
dimensão, e um botão da sua tela escolhe entre elas. A âncora precisa estar carregada.

<OptionalSection modId="occultism">
  <RecipeFor id="summon_anchor" />
</OptionalSection>

## Emissor de Almas

Um <ItemLink id="level_emitter" /> para almas, em forma de bloco. Dá um sinal de redstone enquanto a rede tiver pelo menos essa quantidade
de almas de uma criatura, ou menos. Coloque no seu espaço uma alma, um ovo gerador ou uma Gema de Alma cheia, ou clique nele com o botão direito segurando um destes dois.
O cartão de memória copia sua configuração. Ele precisa de um canal.

<OptionalSection modId="occultism">
  <RecipeFor id="soul_emitter" />
</OptionalSection>

## Terminal de Rituais

Mostra o que cada Câmara de Rituais e Invocador da rede está fazendo, e pode parar os invocadores. Ele precisa de um canal.

<OptionalSection modId="occultism">
  <RecipeFor id="ritual_terminal" />
</OptionalSection>
