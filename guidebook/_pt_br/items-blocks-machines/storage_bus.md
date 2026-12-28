---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Ponto de Armazenamento
  icon: storage_bus
  position: 220
categories:
- devices
item_ids:
- ae2:storage_bus
---

# O Ponto de Armazenamento

<GameScene zoom="8" background="transparent">
<ImportStructure src="../assets/blocks/storage_bus.snbt" />
</GameScene>

Já quis *continuar* com o seu baú-monstro em vez de trocar por algo sensato? Apresentamos o ponto de armazenamento!

O ponto de armazenamento transforma o inventário em que está encostado em [armazenamento da
rede](../ae2-mechanics/import-export-storage.md). Ele faz isso permitindo que a rede veja o conteúdo daquele inventário,
e colocando e retirando coisas desse inventário para atender aos [dispositivos](../ae2-mechanics/devices.md) que colocam
e retiram do armazenamento da rede.

Devido à filosofia do AE2 de mecânicas emergentes, que surgem da interação entre as funções dos
[dispositivos](../ae2-mechanics/devices.md), você não *precisa* usar um ponto de armazenamento para *armazenar*. Usando
[sub-redes](../ae2-mechanics/subnetworks.md) para fazer de um ponto de armazenamento (ou de alguns deles) o *único*
armazenamento de uma rede, você pode usá-lo como origem ou destino na transferência de itens. Para ver exemplos,
consulte ["sub-rede de tubo"](../example-setups/pipe-subnet.md).

NOTA IMPORTANTE: NOTA IMPORTANTE: inventários grandes e otimizados, como gavetas, funcionam bem, mas inventários grandes
*não otimizados* e com muitos espaços, como baús colossais, são péssimos para o desempenho quando usados com pontos de
armazenamento.

Eles são [subpartes de cabos](../ae2-mechanics/cable-subparts.md).

## Filtro

Por padrão, o ponto armazena tudo. Itens inseridos nos espaços de filtro funcionam como uma lista de permissão, deixando
que apenas esses itens específicos sejam armazenados.

Itens e fluidos podem ser arrastados do JEI/REI para os espaços, mesmo que você não tenha nenhum deles.

Clique com o botão direito com um recipiente de fluido (como um balde ou tanque de fluido) para definir esse fluido como
filtro, em vez do item balde ou tanque.

## Prioridade

As prioridades podem ser definidas clicando na chave no canto superior direito da interface. Os itens que entram na rede
têm o armazenamento de maior prioridade como primeiro destino. Se dois armazenamentos tiverem a mesma prioridade e um
deles já contiver o item, ele terá preferência sobre qualquer outro. Qualquer armazenamento filtrado será tratado como
se já contivesse o item quando estiver no mesmo grupo de prioridade que outros armazenamentos. Os itens retirados do
armazenamento saem do armazenamento com a menor prioridade. Esse sistema de prioridade significa que, conforme itens são
inseridos e retirados do armazenamento da rede, os armazenamentos de maior prioridade vão sendo enchidos e os de menor
prioridade, esvaziados.

## Confirgurações

*   O ponto pode ser particionado (filtrado) de acordo com o que está no inventário ao lado no momento
*   É possível permitir ou impedir que a rede veja os itens do inventário ao lado que o ponto não consegue extrair (por
    exemplo, um ponto de armazenamento não consegue extrair itens do espaço de entrada do meio de um
    <ItemLink id="inscriber" />)
*   O ponto pode filtrar tanto na inserção quanto na extração, ou só na inserção
*   O ponto pode ser bidirecional, só de inserção ou só de extração

## Melhorias

O ponto de armazenamento aceita as seguintes [melhorias](upgrade_cards.md):

*   <ItemLink id="capacity_card" /> aumenta a quantidade de espaços de filtro
*   <ItemLink id="fuzzy_card" /> permite que o ponto filtre por nível de dano e/ou ignore o NBT dos itens
*   <ItemLink id="inverter_card" /> muda o filtro de lista de permissão para lista de bloqueio
*   <ItemLink id="void_card" /> destrói os itens inseridos se o inventário conectado estiver cheio, o que é útil para
    evitar que fazendas fiquem entupidas. Não se esqueça de particionar isto!

## Receita

<RecipeFor id="storage_bus" />
