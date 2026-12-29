---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Gerador de Criaturas ME
  icon: me_spawner
  position: 312
categories:
- machines
item_ids:
- ae2:me_spawner
- ae2:spawner_controller
- ae2:experience_liquefier
- ae2:experience_crystal
- ae2:experience_crystal_block
- ae2:experience_conversion_card
- ae2:experience_differentiation_card
- ae2:probability_card
- ae2:looting_card
- ae2:compressed_looting_card
- ae2:ultimate_looting_card
- ae2:spawner_cell_1k
- ae2:spawner_cell_4k
- ae2:spawner_cell_16k
- ae2:spawner_cell_64k
- ae2:spawner_cell_256k
- ae2:monster_disk_1k
- ae2:monster_disk_4k
- ae2:monster_disk_16k
- ae2:monster_disk_64k
- ae2:monster_disk_256k
---

# Gerador de Criaturas ME

<Row>
  <BlockImage id="me_spawner" scale="4" />
  <BlockImage id="spawner_controller" scale="4" />
  <BlockImage id="experience_liquefier" scale="4" />
</Row>

O <ItemLink id="me_spawner" /> produz os itens de uma criatura sem fazê-la aparecer. Coloque um ovo gerador ou um
<ItemLink id="monster_disk_1k" /> no primeiro espaço. A espada ou ferramenta do segundo espaço é usada para "matar" a
criatura, então seus encantamentos são aplicados e podem sair os itens que precisam de um jogador. Ela não se desgasta.
Com o Apotheosis, uma arma com raridade também adiciona uma gema e um material de fabricação do seu nível por ciclo, às vezes melhores.

*   Trabalha a cada 10 segundos. Cada <ItemLink id="speed_card" /> reduz esse tempo pela metade, até 4 cartões.
*   Cada criatura custa 100.000 AE por ciclo (`spawnerEnergyCost` na configuração). Precisa de um
    [canal](../ae2-mechanics/channels.md) e tem sua própria reserva de 2.000.000 AE para a energia que vem de fora da rede.
*   Os produtos vão para a rede, ou só para os recipientes ao lado das faces ativadas. O que não couber é destruído.
*   Aceleradores de ticks não o fazem trabalhar com mais frequência. Eles só acumulam um multiplicador, de até 64x.
*   <ItemLink id="probability_card" />: sai tudo o que está na tabela de itens na quantidade máxima, e os outros itens que
    saírem nos sorteios normais são lembrados.
*   <ItemLink id="looting_card" /> (x2), <ItemLink id="compressed_looting_card" /> (x6) e
    <ItemLink id="ultimate_looting_card" /> (x9): até 3 de cada, mas só os 3 melhores se multiplicam entre si.
*   Algumas criaturas dão itens extras: ovelhas dão lã, o Warden fragmentos de eco, o Wither estrelas do Nether e o Dragão
    Ender o seu ovo.

## Controlador de Geradores

Um <ItemLink id="spawner_controller" /> por rede cuida de tudo o que os geradores enviam para a rede. Se houver vários, só
um funciona.

*   Sem itens marcados, tudo passa. Com marcas, só os itens marcados passam e o resto é destruído.
*   O <ItemLink id="inverter_card" /> transforma as marcas na lista do que é destruído.
*   O <ItemLink id="experience_conversion_card" /> transforma cada item destruído em um
    <ItemLink id="experience_crystal" />.
*   Os cartões de pilhagem do controlador multiplicam os produtos de novo.
*   O <ItemLink id="capacity_card" /> libera todas as 7 linhas de marcas.

## Discos de Monstros

Agache-se e clique com o botão direito em uma criatura para adicioná-la a um disco. Agache-se e clique com o botão direito no
ar para copiar nele suas estatísticas de mortes, ou clique com o botão direito no ar sem se agachar para vê-lo. Uma criatura
funciona no gerador quando suas mortes passam de 1000 dividido pela sua vida máxima. Fabricar um disco com um ovo gerador
adiciona essa criatura já pronta. Os discos comportam 1, 4, 16, 64 ou 256 criaturas.

## Experiência

Um <ItemLink id="experience_crystal" /> dá de 3 a 11 pontos de experiência ao ser usado (a pilha inteira se você estiver
agachado) e vira um frasco de experiência quando fabricado com um frasco de vidro. O
<ItemLink id="experience_crystal_block" /> dá um nível.

O <ItemLink id="experience_liquefier" /> transforma 9 cristais ou 1 bloco de cristal em 1 balde de experiência líquida, por
10.000 AE por ciclo. Um ciclo dura 10 segundos e converte todos os cristais que estiverem dentro, e cada cartão de aceleração
divide esse tempo por 4. Os cristais podem entrar por tubos em qualquer lado. O fluido vai para a rede ou para os lados
ativados, e fica no tanque enquanto não houver espaço. Com um <ItemLink id="experience_differentiation_card" /> ele pode
produzir a experiência líquida de outros mods.

## Receitas

<Row>
  <RecipeFor id="me_spawner" />
  <RecipeFor id="spawner_controller" />
  <RecipeFor id="experience_liquefier" />
</Row>

<Row>
  <RecipeFor id="experience_conversion_card" />
  <RecipeFor id="experience_differentiation_card" />
  <RecipeFor id="probability_card" />
</Row>

<Row>
  <RecipeFor id="looting_card" />
  <RecipeFor id="compressed_looting_card" />
  <RecipeFor id="ultimate_looting_card" />
</Row>

<Row>
  <RecipeFor id="spawner_cell_1k" />
  <RecipeFor id="spawner_cell_4k" />
  <RecipeFor id="monster_disk_1k" />
</Row>

<Row>
  <RecipeFor id="experience_crystal_block" />
</Row>
