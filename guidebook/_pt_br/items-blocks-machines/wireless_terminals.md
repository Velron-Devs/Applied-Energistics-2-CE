---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Terminais Sem Fio
  icon: wireless_crafting_terminal
  position: 410
categories:
- tools
item_ids:
- ae2:wireless_terminal
- ae2:wireless_crafting_terminal
- ae2:wireless_pattern_encoding_terminal
- ae2:wireless_pattern_access_terminal
- ae2:wireless_filter_terminal
- ae2:wireless_drive_terminal
- ae2:wireless_universal_terminal
- ae2:quantum_bridge_card
- ae2:magnet_card
- ae2:feeding_card
---

# Terminais Sem Fio

<Row>
  <ItemImage id="wireless_terminal" scale="4" />

  <ItemImage id="wireless_crafting_terminal" scale="4" />
</Row>

Os terminais sem fio são versões portáteis dos [terminais](terminals.md) comuns com fio. Eles têm exatamente as mesmas
interfaces que as versões com fio, só que, em vez de espaços para <ItemLink id="view_cell" />, têm espaços para [cartões
de melhoria](upgrade_cards.md)

Para pareá-los com uma rede, insira o terminal no espaço superior direito de um <ItemLink id="wireless_access_point" />
conectado a essa rede. (O espaço com o desenho de um terminal sem fio e uma seta embaixo)

Eles precisam estar dentro do alcance de um <ItemLink id="wireless_access_point" /> para funcionar.

A energia deles pode ser recarregada em um <ItemLink id="charger" />.

# Terminal Sem Fio

<ItemImage id="wireless_terminal" scale="4" />

Seu terminal básico, agora portátil! Veja e acesse o conteúdo do [armazenamento da sua
rede](../ae2-mechanics/import-export-storage.md) e solicite itens ao seu sistema de [fabricação
automática](../ae2-mechanics/autocrafting.md) de qualquer lugar dentro do alcance de um
<ItemLink id="wireless_access_point" />.

## A interface

Veja [terminais](terminals.md)

## Melhorias

O Terminal Sem Fio aceita as seguintes [melhorias](upgrade_cards.md):

*   <ItemLink id="energy_card" /> para aumentar a capacidade da bateria

## Receita

<RecipeFor id="wireless_terminal" />

# Terminal de Fabricação Sem Fio

<ItemImage id="wireless_crafting_terminal" scale="4" />

O Terminal de Fabricação Sem Fio é parecido com um terminal sem fio comum, com todas as mesmas configurações e seções,
mas com uma grade de fabricação a mais, que é automaticamente reabastecida a partir do [armazenamento da
rede](../ae2-mechanics/import-export-storage.md). Cuidado ao clicar no resultado com Shift!

## A interface

Veja [terminais](terminals.md)

## Melhorias

O Terminal de Fabricação Sem Fio aceita as seguintes [melhorias](upgrade_cards.md):

*   <ItemLink id="energy_card" /> para aumentar a capacidade da bateria

## Receita

<RecipeFor id="wireless_crafting_terminal" />


# Outros Terminais Sem Fio

<Row>
  <ItemImage id="wireless_pattern_encoding_terminal" scale="4" />

  <ItemImage id="wireless_pattern_access_terminal" scale="4" />

  <ItemImage id="wireless_filter_terminal" scale="4" />

  <ItemImage id="wireless_drive_terminal" scale="4" />
</Row>

Também há versões sem fio dos terminais de codificação de padrões, de acesso aos padrões, e [de filtros e de
gabinetes](management_terminals.md).

<RecipeFor id="wireless_filter_terminal" />

<RecipeFor id="wireless_drive_terminal" />

# Universal Wireless Terminal

<ItemImage id="wireless_universal_terminal" scale="4" />

Fabrique dois terminais sem fio de tipos diferentes juntos para obter um terminal que alterna entre eles, com um botão
que abre a lista de terminais instalados ou com Shift + roda do mouse enquanto o segura. Mais terminais podem ser
adicionados do mesmo jeito.

# Cartões Sem Fio

Todos os terminais sem fio aceitam estes cartões:

*   <ItemLink id="quantum_bridge_card" /> mantém o terminal conectado em qualquer lugar por uma [ponte
    quântica](../ae2-mechanics/quantum-bridge.md), usando uma singularidade entrelaçada colocada ao lado dos espaços de
    melhoria
*   <ItemLink id="magnet_card" /> puxa itens próximos para o seu inventário ou para a rede
*   [Cartões de importação e exportação](transfer_cards.md) movem coisas entre o seu inventário e a rede
*   <ItemLink id="feeding_card" /> alimenta você com a comida da rede

# Reabastecimento

Com o reabastecimento ativado nas configurações do terminal, ou com a tecla de atalho dele, as pilhas que você gasta são
repostas da rede. A barra rápida mostra quanto de cada item resta na rede.

# Selecionar Bloco

Usar "selecionar bloco" (normalmente o botão do meio) em um bloco que você não tem no inventário retira uma pilha dele
da rede e a coloca na sua barra rápida. O terminal precisa estar conectado; não precisa estar na sua mão.

Isto vem ativado por padrão. As configurações sem fio, um botão na barra lateral do terminal, podem desativá-lo e também
têm **Craft if missing**: quando a rede não tem mais nenhum mas pode fabricá-lo, ela pergunta quantos fabricar.

# Modos do Ímã

Com um <ItemLink id="magnet_card" /> instalado, a tecla de atalho dele passa por estes modos:

| Modo | Itens próximos | Itens que você pega |
| --- | --- | --- |
| Desligado | Ficam onde estão | Vão para o seu inventário |
| Coleta para o inventário | São puxados | Vão para o seu inventário |
| Coleta para a rede | São puxados | Vão para a rede |
| Ímã desligado, coleta para a rede | Ficam onde estão | Vão para a rede |

O filtro do ímã, nas configurações sem fio, escolhe quais itens são puxados e quais vão para a rede.

# Cartão de Alimentação

<ItemImage id="feeding_card" scale="4" />

Com um <ItemLink id="feeding_card" /> instalado, você come da rede quando está com fome, sem tocar no terminal. Ele escolhe
a comida que mais sacia sem desperdício. Quando faltam 3 coxinhas, também usa comida que é desperdiçada em parte.

Ele nunca usa comida com efeitos, bons ou ruins, como maçãs douradas ou carne podre, nem ensopados suspeitos e frutas do
coro. As tigelas vazias voltam para a rede. As configurações sem fio podem desativá-lo.

<RecipeFor id="feeding_card" />

# Cor e Nome

Fabrique um terminal sem fio junto com corantes para colorir a tela e a ponta da antena. As cores se misturam como na armadura de
couro, e um caldeirão com água as remove. As janelas do terminal ficam com um tom mais claro da mesma cor.

No fim das configurações sem fio, você pode renomear o terminal sem usar uma bigorna. Deixe o nome vazio para recuperar o
original.

Quando um terminal já foi tingido com os 16 corantes, mesmo que não ao mesmo tempo, a opção Arco-íris das configurações sem fio faz
com que ele passe por todas as cores. Dar a ele o nome jeb_ faz o mesmo.

# Teclas de Atalho

Elas ficam nos controles do jogo, em Applied Energistics 2. Não têm tecla até você escolher uma:

*   Abrir cada terminal sem fio, ou uma célula portátil, sem segurá-lo
*   Ativar ou desativar o reabastecimento
*   Mudar o modo do ímã
*   Guardar na rede a pilha que está na sua mão

# Vestindo Terminais

Terminais sem fio e células portáteis também podem ser vestidos, e continuam funcionando assim: com Curios no NeoForge,
e com Curios Fabric, Trinkets ou Accessories no Fabric. As teclas de atalho acima também os abrem de lá.
