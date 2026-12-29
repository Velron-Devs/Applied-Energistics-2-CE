---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Máquinas Extras
  icon: molecular_assembler
  position: 313
categories:
- machines
---

# Máquinas Extras

Estas máquinas vêm **desativadas**. Para adicioná-las, defina `enableExtraMachines = true` em
`config/ae2-machines-startup.toml` e reinicie o jogo. O servidor e seus jogadores precisam do mesmo valor.

Todas precisam de um [canal](../ae2-mechanics/channels.md). Elas pagam com uma reserva própria que a rede
enche, e que a energia de outros mods também pode encher.

## Mesa de Encantamentos AE

Coloque um item ou um livro, escolha os encantamentos e seus níveis, e pressione a seta. Um clique adiciona um nível e um clique
direito o retira; com Shift, é o nível máximo ou nenhum.

*   Cada nível adicionado custa 8.000 AE. Não gasta experiência nem lápis-lazúli.
*   O que o item já tem é mantido, e conta para saber quais encantamentos são compatíveis.
*   A reserva guarda 256.000 AE. O que custa mais é pago aos poucos, e o item fica dentro até terminar.

## Máquina de Pesca AE

Captura o mesmo que uma vara de pescar, sem água e sem desgastar a vara.

*   Trabalha a cada 10 segundos, e cada captura custa 8.000 AE. Cada <ItemLink id="speed_card" />, até 4, tira 1,5 segundo e
    adiciona uma captura.
*   Seus botões a limitam a peixes, a tesouros ou a itens de mods, e podem descartar os itens que não empilham.
*   Com a exportação automática ligada, as capturas vão para os recipientes ao lado das faces ativadas.

## Máquina de Poções AE

Coloque três poções iguais e um ingrediente nos espaços de cima. Um lote leva 20 segundos e custa 16.000 AE, sem pó de blaze.
Cada <ItemLink id="speed_card" />, até 4, tira um segundo.

*   Três frascos de vidro sem ingrediente são enchidos de água na hora e de graça.
*   O que sobra de um ingrediente, como o frasco do bafo do dragão, vai para a rede.
*   Tem exportação automática, como a máquina de pesca.

## Proteção de Recipientes AE

Funciona para o jogador que a colocou, em qualquer lugar, enquanto seu chunk estiver carregado. Consome 64 AE por segundo.

*   **Proteger**, ligado no início, impede que você quebre recipientes com mais itens do que o número escolhido: 1.024 no início. O
    número pode terminar em k, M, G, T, P ou E. As duas metades de um baú duplo contam.
*   **Coletar** só funciona com Proteger desligado. O conteúdo e os drops dos recipientes que você quebra vão para a rede. Se não
    couberem, o recipiente não quebra.

Não impede outros jogadores, explosões nem máquinas.
