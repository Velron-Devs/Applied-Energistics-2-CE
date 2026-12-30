---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Máquinas Espirituais
  icon: spirit_mill
  position: 418
categories:
- tools
item_ids:
- ae2:spirit_mill
- ae2:spirit_furnace
- ae2:spirit_crystallizer
- ae2:spirit_trader
- ae2:lamp_warden
---

# Máquinas Espirituais

Estas máquinas têm dentro um espírito do Occultism, que faz o seu trabalho para a rede: 15 vezes mais rápido que no mundo, e com 8 vezes
mais itens de uma vez. Elas precisam de um canal, e de 5 AE por item.

- **Moinho Espiritual**: a trituração do Occultism.
- **Fornalha Espiritual**: tudo o que se faz em uma fornalha, um alto-forno, um defumador ou uma fogueira.
- **Cristalizador Espiritual**: transforma os pós de novo em cristais e pedras.
- **Mercador Espiritual**: as trocas do Occultism. Precisa de um espírito invocado como mercador, e faz as trocas dele.

<OptionalSection modId="occultism">
  <RecipeFor id="spirit_mill" />

  <RecipeFor id="spirit_furnace" />

  <RecipeFor id="spirit_crystallizer" />

  <RecipeFor id="spirit_trader" />
</OptionalSection>

## O espírito

Clique com o botão direito em um Foliot, Djinni, Afrit ou Marid domesticado por você com uma máquina vazia para capturá-lo. Ele solta o que
carrega. Um espírito mais forte é mais rápido e tira mais dos mesmos itens, como na configuração do Occultism, e algumas receitas precisam de um.

A máquina mantém o espírito quando é quebrada. Agache + clique direito na máquina colocada para libertá-lo.

## Itens

Os nove espaços de cima são o que ela pega da rede sozinha. Se estiverem vazios, ela só processa o que os funis e canos colocarem, ou
as máquinas ao lado. Um botão escolhe para onde vai o que ela faz:
- **Máquinas, depois rede**: primeiro para as máquinas espirituais que a tocam e podem usá-lo, e o resto para a rede. Um item nunca volta para um
  tipo de máquina por onde já passou, então um moinho e um cristalizador não ficam passando-o para sempre.
- **Só para a rede**.
- **Fica aqui**: para os funis e canos retirarem.

Ela aceita um de cada [Cartão Taumatúrgico](ritual_chamber.md): Celeridade a torna 4 vezes mais rápida, e Epifania, 8 vezes. Se ela não precisa de mais de
um tick por operação, faz 16 por tick. O cartão de memória copia sua configuração.

## Guardião de Lâmpadas

Cuida das lâmpadas mineradoras dos Poços de Mina Dimensionais que encostam nele, com as da rede. Ele precisa de um canal.

- Coloca uma lâmpada nos poços que não têm.
- Retira as lâmpadas com 90% de desgaste, antes que quebrem, devolve-as à rede e coloca outra.
- Pede de novo a mesma lâmpada quando não há mais na rede. Com uma [Câmara de Rituais](ritual_chamber.md) de Afrit ou Marid na rede, isso
  repara a gasta, que mantém seu nome e seus encantamentos.

Ele mantém o tipo de lâmpada de cada poço. Com os [Selos de Ascensão](ascension_seals.md) ele faz mais: o do Djinni permite usar a melhor lâmpada da rede, e
trocar a atual quando há uma melhor; o do Afrit, pedir lâmpadas; e o do Marid guarda o dobro de reservas.

<OptionalSection modId="occultism">
  <RecipeFor id="lamp_warden" />
</OptionalSection>
