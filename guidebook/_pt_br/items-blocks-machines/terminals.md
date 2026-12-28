---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Terminais
  icon: crafting_terminal
  position: 210
categories:
- devices
item_ids:
- ae2:terminal
- ae2:crafting_terminal
- ae2:pattern_encoding_terminal
- ae2:pattern_access_terminal
---

# Terminais

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/terminals.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Enquanto <ItemLink id="pattern_provider" />, <ItemLink id="import_bus" />, <ItemLink id="storage_bus" /> etc. são o
principal meio pelo qual uma rede AE2 interage com o mundo, os terminais são o principal meio pelo qual uma rede AE2
interage com *você*. Existem várias variantes com diferentes funções.

Os terminais herdam a cor do [cabo](cables.md) em que estão montados.

Eles são [subpartes de cabos](../ae2-mechanics/cable-subparts.md).

## Posicionamento do Terminal

Como o terminal costuma ser a primeira [subparte](../ae2-mechanics/cable-subparts.md) que alguém coloca, é comum errar e
colocá-lo virado para trás. Aqui está um exemplo do que fazer e do que não fazer:

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/terminal_placement.snbt" />
  <IsometricCamera yaw="195" pitch="30" />

  <LineAnnotation color="#ff3333" from="2.5 .5 .5" to="4.5 2.5 .5" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#ff3333" from="2.5 2.5 .5" to="4.5 .5 .5" alwaysOnTop={true} thickness="0.05"/>

  <LineAnnotation color="#33ff33" from="-.5 2.5 .5" to="1 .5 .5" alwaysOnTop={true} thickness="0.05"/>
  <LineAnnotation color="#33ff33" from="1 .5 .5" to="1.5 1 .5" alwaysOnTop={true} thickness="0.05"/>
</GameScene>

Você ainda tem um terminal e um aceitador de energia, só que agora o terminal está virado para o lado certo e de fato
conectado à rede, e tudo ainda cabe em um espaço menor.

<a name="terminal-ui"></a>

# Pesquisa no Terminal

A caixa de pesquisa aceita termos Regex, então você pode, por exemplo, escrever "gtceu:.*ore" para obter todos os
minérios do GregTech. Aprender Regex fica como exercício para o leitor.

# Terminal

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/blocks/terminal.snbt" />
  <IsometricCamera yaw="180" />
</GameScene>

O seu terminal básico, que permite ver e acessar o conteúdo do [armazenamento da sua
rede](../ae2-mechanics/import-export-storage.md) e pedir coisas à sua montagem de [fabricação
automática](../ae2-mechanics/autocrafting.md).

## A interface

A interface de um terminal básico tem várias seções

A seção central dá acesso ao armazenamento da sua rede. Você pode colocar coisas nele e retirar coisas dele. Há vários
atalhos de mouse/teclado:

*   O clique esquerdo pega uma pilha, e o clique direito pega meia pilha.
*   Se um item, fluido etc. puder ser [fabricado automaticamente](../ae2-mechanics/autocrafting.md), a tecla que você
    definiu para "escolher bloco" (geralmente o clique do botão do meio) abre uma interface para informar a quantidade a
    ser fabricada. Você também pode digitar fórmulas como `3*64/2`, ou digitar `=32` para fabricar apenas a quantidade
    de itens necessária para chegar a 32 no armazenamento.
*   Segurar Shift congela os itens exibidos no lugar, impedindo que eles se reorganizem quando as quantidades mudam ou
    quando novos itens entram no sistema.
*   Clicar com o botão direito com um balde ou outro recipiente de fluido deposita o fluido; clicar com o botão esquerdo
    em um fluido no terminal com um recipiente de fluido vazio retira o fluido.

A seção à esquerda tem botões de configuração para:

*   Ordenar por diferentes atributos como nome, mod e quantidade
*   Ver armazenados, fabricáveis ou ambos
*   Ver itens, fluidos ou ambos
*   Alterar a ordem de classificação
*   Abrir a janela detalhada de configurações do terminal
*   Mudar a altura da interface do terminal

À direita, há espaços para <ItemLink id="view_cell" />.

O canto superior direito da seção central (botão do martelo) abre a interface de status da [fabricação
automática](../ae2-mechanics/autocrafting.md), onde você vê o progresso das suas fabricações automáticas e o que cada
[CPU de fabricação](crafting_cpu_multiblock.md) está fazendo.

## Receita

<RecipeFor id="terminal" />

<a name="crafting-terminal-ui"></a>

# Terminal de Fabricação

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/blocks/crafting_terminal.snbt" />
  <IsometricCamera yaw="180" />
</GameScene>

O Terminal de Fabricação é parecido com um terminal comum, com as mesmas configurações e seções, mas com uma grade de
fabricação a mais, que é reabastecida automaticamente a partir do [armazenamento da
rede](../ae2-mechanics/import-export-storage.md). Cuidado ao clicar no resultado com Shift!

Você deve transformar seu terminal em um terminal de fabricação o quanto antes.

## A interface

O terminal de fabricação tem a mesma interface do terminal comum, mas com uma grade de fabricação no meio.

Há 2 botões adicionais para esvaziar a grade de fabricação no armazenamento da rede ou no seu inventário.

## Receita

<RecipeFor id="crafting_terminal" />

<a name="pattern-encoding-terminal-ui"></a>

# Terminal de Codificação de Padrões

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/blocks/pattern_encoding_terminal.snbt" />
  <IsometricCamera yaw="180" />
</GameScene>

O Terminal de Codificação de Padrões é parecido com um terminal comum, com as mesmas configurações e seções, mas com uma
interface de codificação de [padrões](patterns.md) a mais. Ela se parece com a interface de um terminal de fabricação,
mas esta grade de fabricação não fabrica nada de verdade.

Você deve ter um desses além de um terminal de fabricação.

## A interface

O terminal de codificação de padrões tem a mesma interface do terminal comum, mas com uma interface adicional de
codificação de [padrões](patterns.md).

A interface de codificação de padrões tem várias seções:

Um espaço para inserir um <ItemLink id="blank_pattern" />.

Uma grande seta para codificar o padrão.

Um espaço para padrões codificados. Coloque neste espaço um padrão já codificado para editá-lo e depois clique na seta
"codificar".

4 abas à direita para trocar o tipo de padrão a ser codificado

*   Fabricação
*   Processamento
*   Ferraria
*   Alvenaria

A interface central muda conforme o tipo de padrão a ser codificado:

*   No modo de fabricação:
    *   Coloque os ingredientes com o clique esquerdo ou arraste-os do JEI/REI para formar a receita. Clique com o botão
        direito para remover o ingrediente.
    *   Ativar as substituições permite, por exemplo, fabricar gravetos com qualquer tipo de tábua. Isso deve ser usado
        apenas quando absolutamente necessário.
    *   Substituições de fluidos permitem usar fluidos armazenados no lugar de baldes de fluidos.
    *   Você também pode codificar um padrão diretamente na tela de receitas do JEI/REI.

*   No modo de processamento:
    * Coloque os ingredientes com o clique esquerdo ou direito, ou arraste-os do JEI/REI, para definir as entradas e
      saídas da receita.
    * Clique com o botão direito com um recipiente de fluido (como um balde ou tanque de fluido) para definir o fluido
      como ingrediente, em vez do item balde ou tanque.
    * Ao segurar uma pilha, o clique esquerdo coloca a pilha inteira e o clique direito coloca um item. Clique com o
      botão esquerdo em uma pilha de ingrediente já colocada para remover a pilha inteira e com o botão direito para
      diminuir a pilha em 1. Usar a tecla ou o botão que você associou a "Selecionar bloco" (normalmente o botão do meio
      do mouse) permite especificar uma quantidade exata do item ou fluido.
    * Os espaços de saída têm uma saída primária e lugar para quaisquer saídas secundárias que você queira que o
      algoritmo de fabricação automática conheça.
    * Os espaços de entrada e de saída têm rolagem, então você pode ter 81 ingredientes diferentes e 26 saídas
      secundárias.
    * Você também pode codificar um padrão diretamente na tela de receitas do JEI/REI.

*   As interfaces dos modos de ferraria e de alvenaria funcionam de forma parecida com uma bancada de ferraria e um
    cortador de pedras, respectivamente.

## Receita

<RecipeFor id="pattern_encoding_terminal" />

<a name="pattern-access-terminal-ui"></a>

# Terminal de Acesso aos Padrões

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/blocks/pattern_access_terminal.snbt" />
  <IsometricCamera yaw="180" />
</GameScene>

O Terminal de Acesso aos Padrões serve para resolver um problema específico: em uma torre densa de
<ItemLink id="pattern_provider" /> e <ItemLink id="molecular_assembler" />, você não consegue acessar fisicamente os
provedores para inserir novos padrões. Além disso, talvez você esteja com preguiça e não queira atravessar a base para
inserir um [padrão](patterns.md). O terminal de acesso aos padrões permite acessar todos os provedores de padrões da
rede.

## A interface

Este terminal tem uma interface diferente da de todos os outros terminais.

Ele tem configurações para a altura do terminal e para quais provedores de padrões mostrar.

Cada linha no terminal corresponde a um provedor de padrões específico.

No terminal, os provedores de padrões são ordenados e agrupados pelos blocos aos quais estão conectados ou pelo nome que
você deu a eles (usando uma <ItemLink id="name_press" /> ou uma bigorna).

## Receita

<RecipeFor id="pattern_access_terminal" />
