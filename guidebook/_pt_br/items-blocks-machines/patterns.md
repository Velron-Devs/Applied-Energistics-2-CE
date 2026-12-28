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

## Receita

<RecipeFor id="blank_pattern" />
