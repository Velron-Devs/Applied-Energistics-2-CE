---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Baú ME
  icon: chest
  position: 210
categories:
- devices
item_ids:
- ae2:chest
---

# O Baú ME

<GameScene zoom="8" background="transparent">
<ImportStructure src="../assets/blocks/chest.snbt" />
</GameScene>

O Baú ME funciona como uma rede em miniatura com <ItemLink id="terminal" />, <ItemLink id="drive" /> e
<ItemLink id="energy_acceptor" />. Embora possa ser usado como uma minúscula rede de armazenamento, sua capacidade para
uma única [célula de armazenamento](../items-blocks-machines/storage_cells.md) faz com que seja pouco útil para isso.

Em vez disso, ele é útil para interagir especificamente com a célula de armazenamento montada dentro dele. Seu terminal
integrado só consegue ver e acessar os itens da célula montada, enquanto os [dispositivos](../ae2-mechanics/devices.md)
na rede geral podem acessar itens em qualquer [armazenamento da rede](../ae2-mechanics/import-export-storage.md),
inclusive nos Baús ME.

Ele tem 2 interfaces diferentes e diferencia os lados no transporte de itens. Interagir com o terminal superior abre o
terminal integrado. Itens podem ser inseridos na célula de armazenamento montada por esta face, mas não extraídos.
Interagir com qualquer outra face abre a interface com o espaço para a célula de armazenamento e as configurações de
prioridade. A célula só pode ser inserida e retirada por logística de itens pela face que tem o espaço da célula.

Ele pode ser girado com uma <ItemLink id="certus_quartz_wrench" />.

Ele tem uma pequena reserva de energia AE; então, se não estiver em uma rede com uma [célula de
energia](../items-blocks-machines/energy_cells.md), inserir ou extrair itens demais de uma vez pode causar uma queda de
energia.

O terminal pode ser colorido com um <ItemLink id="color_applicator" />.

<GameScene zoom="6" background="transparent">
<ImportStructure src="../assets/assemblies/chest_color.snbt" />
<IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Confirgurações

O Baú ME tem todas as mesmas configurações de um <ItemLink id="terminal" /> ou <ItemLink id="crafting_terminal" />.
Porém, ele não aceita <ItemLink id="view_cell" />.

## LEDs de Status das Células

As células no baú têm um LED que mostra o status delas:

| Cor | Status |
| :----- | :------------------------------------------------------------------------------- |
| Verde | Vazio |
| Azul | Tem algum conteúdo |
| Laranja | [Tipos](../ae2-mechanics/bytes-and-types.md) cheios, não é possível adicionar novos tipos |
| Vermelho | [Bytes](../ae2-mechanics/bytes-and-types.md) cheios, não é possível inserir mais itens |
| Preto | Sem energia, ou o gabinete está sem [canal](../ae2-mechanics/channels.md) |

## Prioridade

As prioridades podem ser definidas clicando na chave no canto superior direito da interface do espaço de célula. Os
itens que entram na rede têm o armazenamento de maior prioridade como primeiro destino. No caso de dois armazenamentos
ou células com a mesma prioridade, se um deles já contiver aquele tipo de item, o item dará preferência a esse
armazenamento em vez de qualquer outro. Células [particionadas](cell_workbench.md) são tratadas como se já contivessem o
item quando estão no mesmo grupo de prioridade que outros armazenamentos. Os itens retirados do armazenamento saem do
armazenamento com a menor prioridade. Esse sistema de prioridade significa que, conforme itens são inseridos e retirados
do armazenamento da rede, os armazenamentos de maior prioridade vão sendo enchidos e os de menor prioridade, esvaziados.

## Receita

<RecipeFor id="chest" />
