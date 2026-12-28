---
navigation:
  parent: occultae-index.md
  title: Câmara Ritual
  icon: ae2:ritual_chamber_foliot
  position: 10
item_ids:
- ae2:ritual_chamber
- ae2:ritual_chamber_foliot
- ae2:ritual_chamber_djinni
- ae2:ritual_chamber_afrit
- ae2:ritual_chamber_marid
- ae2:thaumaturgic_card_celerity
- ae2:thaumaturgic_card_epiphany
---

# Câmara Ritual

<BlockImage id="ritual_chamber_foliot" scale="4" />

Um pentáculo compacto. Em vez de desenhar giz e pôr tigelas no mundo, você embute os materiais na Câmara e ela vira o
bloco daquele tier: **Foliot → Djinni → Afrit → Marid**. Aí ela oferece ao AE2 os rituais do Occultism do tier dela
como padrões de autocrafting e os executa dentro do bloco.

## Evoluir

Clique na Câmara para abrir. À esquerda fica um baú de 27 slots para os materiais (hoppers e export buses também
abastecem); à direita, as cinco linhas de pentáculos do livro do Occultism (Criação, Invocação, Possessão, Contato,
Ressurreição) e a linha **Anímica**, com os círculos do mod para os rituais de criação dele. Cada material mostra quanto ainda falta. Com tudo no baú, **Evoluir** sobe o tier e **Melhorar** sobe as
outras linhas. Passe o mouse nos botões para ver os rituais que o próximo nível libera.

## Co-processadores

Cada **co-processador de crafting** da rede ME (Crafting Co-Processing Units do AE2, aceleradores do ExtendedAE) permite
um ritual por vez, dividido entre todas as Câmaras da rede. **Sem nenhum, a Câmara não executa rituais.** Cada
Câmara também tem um limite pelo tier: 2 rituais ao mesmo tempo no Foliot, 4 no Djinni, 8 no Afrit e 16 no Marid.

Cada ritual gasta 1000 AE vezes o espírito do pentáculo (Foliot ×1, Djinni ×2, Afrit ×4, Marid ×8).

## Spirit Fire

A partir do Foliot, a Câmara também faz as receitas de **Spirit Fire** do Occultism como padrões: o item que viraria
outro no fogo espiritual (diamante → spirit attuned gem, demon's dream essence → otherworld essence,
<ItemLink id="spirit_quartz" /> etc.) é queimado dentro do bloco, na hora. Cada item gasta 50 AE e ocupa um
co-processador livre, como os rituais.

## Cartões Taumatúrgicos

Cartões de melhoria no painel lateral da Câmara (no Invocador, clique nele com o cartão), no máximo um de cada:

* <ItemLink id="thaumaturgic_card_celerity" />: rituais 4× mais rápidos.
* <ItemLink id="thaumaturgic_card_epiphany" />: rituais instantâneos.


<RecipeFor id="ritual_chamber" />
