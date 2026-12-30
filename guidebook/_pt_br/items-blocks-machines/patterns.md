---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Padrões
  icon: crafting_pattern
  position: 410
categories:
- tools
item_ids:
- ae2:blank_pattern
- ae2:crafting_pattern
- ae2:processing_pattern
- ae2:smithing_table_pattern
- ae2:stonecutting_pattern
---

# Padrões

<ItemImage id="crafting_pattern" scale="4" />

Os padrões são feitos em um <ItemLink id="pattern_encoding_terminal" /> a partir de padrões em branco e inseridos em um
<ItemLink id="pattern_provider" /> ou em um <ItemLink id="molecular_assembler" />.

Existem vários tipos diferentes de padrão para coisas diferentes:

*   O <ItemLink id="crafting_pattern" /> codifica receitas feitas em uma bancada de trabalho. Ele pode ser colocado
    diretamente em um <ItemLink id="molecular_assembler" /> para fazê-lo fabricar o resultado sempre que receber os
    ingredientes, mas seu uso principal é em um <ItemLink id="pattern_provider" /> ao lado de um montador molecular. Os
    provedores de padrões têm um comportamento especial neste caso e enviam o padrão correspondente junto com os
    ingredientes para os montadores adjacentes. Como os montadores ejetam automaticamente o resultado das fabricações
    nos inventários adjacentes, um montador em um provedor de padrões é tudo o que você precisa para automatizar padrões
    de fabricação.

***

*   O <ItemLink id="smithing_table_pattern" /> é muito parecido com o padrão de fabricação, mas codifica receitas de
    bancada de ferraria. Ele também é automatizado por um provedor de padrões e um montador molecular, e funciona
    exatamente da mesma forma. Na verdade, padrões de fabricação, ferraria e alvenaria podem ser usados na mesma
    montagem.

***

*   O <ItemLink id="stonecutting_pattern" /> é muito parecido com o padrão de fabricação, mas codifica receitas de
    cortador de pedras. Ele também é automatizado por um provedor de padrões e um montador molecular, e funciona
    exatamente da mesma forma. Na verdade, padrões de fabricação, ferraria e alvenaria podem ser usados na mesma
    montagem.

***

*   É do <ItemLink id="processing_pattern" /> que vem grande parte da flexibilidade da fabricação automática. Ele é o
    tipo mais genérico, dizendo apenas "se um provedor de padrões enviar estes ingredientes aos inventários adjacentes,
    o sistema ME receberá estes itens em algum momento do futuro próximo ou distante". É com ele que você fará
    fabricação automática com quase qualquer máquina de mod, ou com fornalhas e afins. Como eles têm um uso muito geral
    e não se importam com o que acontece entre o envio dos ingredientes e o recebimento do resultado, você pode fazer
    coisas bem malucas, como enviar os ingredientes para uma cadeia de produção industrial complexa inteira, que vai
    separar as coisas, receber outros ingredientes de fazendas de produção infinita e imprimir o roteiro completo de Bee
    Movie: o sistema ME não se importa, contanto que receba o resultado especificado pelo padrão. Na verdade, nem se
    importa se os ingredientes estão relacionados ao resultado de alguma forma. Você poderia dizer a ele "1 Tábuas de
    Cerejeira = 1 Estrela do Nether" e fazer sua fazenda de Wither matar um Wither ao receber as Tábuas de Cerejeira, e
    funcionaria.

É possível usar mais de um <ItemLink id="pattern_provider" /> com padrões idênticos, e eles funcionam em paralelo. Além
disso, você pode fazer um padrão dizer, por exemplo, 8 pedregulhos = 8 pedras em vez de 1 pedregulho = 1 pedra, e o
provedor de padrões vai inserir 8 pedregulhos na sua montagem de fundição a cada operação, em vez de um por vez.

## Enviar a um provedor de padrões

A setinha ao lado do botão de codificar do <ItemLink id="pattern_encoding_terminal" /> coloca o padrão codificado em um
<ItemLink id="pattern_provider" /> da rede, inclusive nos [de nível superior](tiered_pattern_providers.md), sem precisar levá-lo até
lá.

*   A lista mostra os provedores que têm slots livres para esse padrão e estão visíveis no
    <ItemLink id="pattern_access_terminal" />. Os que têm o mesmo nome aparecem uma vez só, com os slots livres e quantos
    são. Clique com o botão direito em uma entrada para fixá-la.
*   Depois de codificar uma receita pelo JEI, REI ou EMI, a lista já pesquisa o nome da categoria da receita. Se só um
    provedor corresponder, o padrão é enviado sem perguntar.
*   Se seus provedores não têm o nome da categoria, associe a categoria, ou o ID do tipo de receita, ao nome que você usa.

Com um terminal aberto, pressione F sobre um item do JEI, REI ou EMI para pesquisá-lo no terminal.

## Padrões em branco

Quando o slot de padrões em branco do terminal está vazio, ele é reposto pela rede com uma pilha inteira. A cruzinha ao
lado de um padrão codificado faz com que ele volte a ficar em branco.

Tudo isso pode ser desativado na aba *Configurações de padrões* das configurações do terminal.

## Padrões do canhão de esquemas

Com o Create instalado no NeoForge, o canhão de esquemas pode escrever um <ItemLink id="processing_pattern" /> com os
materiais de um esquema. Coloque um padrão em branco, ou um já codificado, no slot onde iria o livro.

*   As entradas são os materiais que ainda faltam. A saída é o próprio esquema, com o nome do seu arquivo.
*   Um padrão aceita até 81 materiais diferentes. Se houver mais, o padrão fica vazio e avisa.
*   Um padrão que está no slot de saída nunca é sobrescrito: retire-o para imprimir o próximo.

A configuração permite incluir os materiais já reunidos, mudar o item de saída ou não dar nome a ele.

## Receita

<RecipeFor id="blank_pattern" />
