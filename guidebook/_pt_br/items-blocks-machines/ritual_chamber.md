---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Câmara de Rituais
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

# Câmara de Rituais

A Câmara de Rituais faz sozinha os rituais do Occultism, como parte da [fabricação automática](../ae2-mechanics/autocrafting.md) da rede. Ela não precisa de
padrões: oferece à rede cada ritual que conhece, e gasta seus ingredientes, seu livro e seu sacrifício. Ela precisa de um canal.

<OptionalSection modId="occultism">
  <RecipeFor id="ritual_chamber" />
</OptionalSection>

## Como melhorá-la

Uma câmara nova está vazia e não pode fazer rituais. Coloque nela, à mão ou com canos, o que forma o pentáculo mostrado no
lado direito da sua tela: gizes, velas, cristais e tigelas. Cada glifo gasta um uso do seu giz. Depois aperte o botão. O que ela
aprende é mantido ao quebrá-la.

As setas alternam entre suas seis linhas:
- **Criação**: traz o espírito da câmara. Foliot, Djinni, Afrit e Marid, um depois do outro.
- **Invocação**: rituais para o [Invocador](summoner.md) da rede, não para a própria câmara.
- **Possessão**: os rituais que invocariam uma criatura possuída dão, em vez disso, o que ela solta.
- **Contato**: os rituais dos espíritos selvagens e ancestrais.
- **Ressurreição**: também para o Invocador.
- **Anima**: os rituais dos [círculos de anima](ritual_infusions.md), menos as infusões. O Círculo Maior é só um passo até o último.

Os níveis das outras precisam de uma câmara com um espírito forte o bastante.

## Rituais

As câmaras usam os coprocessadores das [CPUs de criação](crafting_cpu_multiblock.md) da rede: cada ritual ocupa um, e todas as câmaras os
compartilham. Sem nenhum, elas não fazem nada. Uma câmara faz no máximo 2 rituais ao mesmo tempo com um Foliot, 4 com um Djinni, 8 com
um Afrit e 16 com um Marid.

Um ritual dura o mesmo que no mundo, e custa 1000 AE, vezes 2, 4 ou 8 nos de um Djinni, um Afrit ou um Marid.
Os sacrifícios são pagos com as [almas de criaturas](mob_souls.md) guardadas na rede.

As câmaras com um espírito também:
- Transformam itens em fogo espiritual, na hora, por 50 AE cada um.
- Consertam as lâmpadas de minerador gastas guardadas na rede, com o ritual de conserto do Occultism. Isso precisa de um Afrit ou um Marid.
- Enchem Gemas de Alma vazias com as almas da rede, se `ritualChamberSoulGems` estiver ativado na configuração.

## Cartões

Ela aceita um de cada:
- **Celeridade**: os rituais são 4 vezes mais rápidos.
- **Epifania**: os rituais são instantâneos.

<OptionalSection modId="occultism">
  <RecipeFor id="thaumaturgic_card_celerity" />

  <RecipeFor id="thaumaturgic_card_epiphany" />
</OptionalSection>
