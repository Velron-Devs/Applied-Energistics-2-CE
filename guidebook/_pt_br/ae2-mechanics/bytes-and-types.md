---
navigation:
  parent: ae2-mechanics/ae2-mechanics-index.md
  title: Bytes e Tipos
  icon: creative_storage_cell
---

# Bytes e Tipos

<Row>
    <ItemImage id="item_storage_cell_1k" scale="4" />

    <ItemImage id="item_storage_cell_4k" scale="4" />

    <ItemImage id="item_storage_cell_16k" scale="4" />

    <ItemImage id="item_storage_cell_64k" scale="4" />

    <ItemImage id="item_storage_cell_256k" scale="4" />
  </Row>

[Células de Armazenamento](../items-blocks-machines/storage_cells.md) são definidas por *bytes* e *tipos*. Bytes, como
no seu computador de verdade, são uma medida da quantidade total de "coisas" em uma célula de armazenamento. Tipos são
uma medida de quantos, bem, *tipos* diferentes de coisas estão guardados em uma célula. Cada tipo representa um item
único, então 4.096 pedregulhos são 1 tipo, mas 16 espadas diferentes, com encantamentos diferentes, são 16 tipos.

Cada célula de armazenamento pode guardar uma quantidade fixa de dados. Cada tipo consome logo de cara um número de
bytes (que varia com o tamanho da célula), e cada item consome um bit de armazenamento, então oito itens consomem um
byte, e uma pilha cheia de 64 consome 8 bytes, não importa como o item empilharia fora de uma rede ME. Por exemplo, 64
selas idênticas não ocupam mais espaço que 64 pedras.

Repetindo, cada item é 1 bit, então 8 itens equivalem a 1 byte. Nas células de fluidos, são 8 baldes por byte.

Muitas pessoas reclamam do número limitado de tipos que uma célula pode guardar, mas ele é uma ***limitação
necessária***. As células guardam seus dados em uma tag NBT no próprio item, o que as torna bastante estáveis. No
entanto, isso significa que colocar dados demais em uma célula pode fazer com que dados demais sejam enviados a um
jogador, causando um efeito parecido com o "Book Banning" do Minecraft original. Além disso, ter tipos diferentes demais
no sistema aumenta a carga de ordenação e manipulação de itens. No entanto, esta limitação não acaba sendo muito
restritiva. Um único <ItemLink id="drive" /> cheio de células são 630 tipos, o que na verdade é bastante coisa, desde
que você não guarde montes de itens únicos que não empilham.

Por isso, os tipos existem para "desencorajar com firmeza" que você despeje direto no seu sistema ME as centenas de
armaduras e ferramentas com danos aleatórios de uma fazenda de criaturas. Cada peça de armadura com dano e encantamentos
únicos precisa ser guardada como uma entrada separada, o que causa inchaço. é recomendável filtrá-las do fluxo de itens
antes que cheguem ao seu sistema.

Ir direto para as células de armazenamento do nível mais alto geralmente não é a melhor ideia, porque você gasta mais
recursos e não ganha espaço para mais tipos. Isso significa que todos os tamanhos de célula continuam úteis mesmo no fim
do jogo, pois cada um tem vantagens e desvantagens.

Abaixo está uma tabela comparando os diferentes níveis de células de armazenamento, quanto eles armazenam, e uma
estimativa aproximada de seu custo.

## Conteúdo x Custo das Células de Armazenamento

| Célula | Bytes | Tipos | Bytes por Tipo | Certus | Redstone | Ouro | Pedra luminosa |
| ---------------------------------------- | ------: | ----: | -------------: | -----: | -------: | ---: | --------: |
| <ItemLink id="item_storage_cell_1k" /> | 1,024 | 63 | 8 | 4 | 5 | 1 | 0 |
| <ItemLink id="item_storage_cell_4k" /> | 4,096 | 63 | 32 | 14.25 | 20 | 3 | 0 |
| <ItemLink id="item_storage_cell_16k" /> | 16,384 | 63 | 128 | 45 | 61 | 9 | 4 |
| <ItemLink id="item_storage_cell_64k" /> | 65,536 | 63 | 512 | 137.25 | 184 | 27 | 16 |
| <ItemLink id="item_storage_cell_256k" /> | 262,144 | 63 | 2048 | 414 | 553 | 81 | 48 |

## Capacidade de Armazenamento com Quantidades de Tipos Variadas

O custo inicial dos tipos faz com que uma célula com 1 tipo comporte 2x o que cabe em uma célula com todos os 63 tipos
em uso.

| Célula | Capacidade Total da Célula Com 1 Tipo Em Uso | Capacidade Total da Célula Com 63 Tipos Em Uso |
| ---------------------------------------- | ----------------------------------------: | ------------------------------------------: |
| <ItemLink id="item_storage_cell_1k" /> | 8,128 | 4,160 |
| <ItemLink id="item_storage_cell_4k" /> | 32,512 | 16,640 |
| <ItemLink id="item_storage_cell_16k" /> | 130,048 | 66,560 |
| <ItemLink id="item_storage_cell_64k" /> | 520,192 | 266,240 |
| <ItemLink id="item_storage_cell_256k" /> | 2,080,768 | 1,064,960 |

![Uma Célula com 1 Tipo](../assets/diagrams/1_type_cell.png)

![Uma célula com 63 tipos](../assets/diagrams/63_type_cell.png)
