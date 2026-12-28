---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Gabinete ME
  icon: drive
  position: 210
categories:
- devices
item_ids:
- ae2:drive
---

# O Gabinete ME

<GameScene zoom="8" background="transparent">
  <ImportStructure src="../assets/blocks/drive.snbt" />
</GameScene>

O Gabinete é o [dispositivo](../ae2-mechanics/devices.md) no qual você coloca suas [células de
armazenamento](storage_cells.md) para usá-las como [armazenamento da rede](../ae2-mechanics/import-export-storage.md).
Ele tem 10 espaços, e cada um aceita uma célula.

Se por algum motivo você quiser, pode colocar e retirar as células do inventário dele com qualquer logística de itens,
como funis ou pontos do AE2.

Ele pode ser girado com uma <ItemLink id="certus_quartz_wrench" />.

## LEDs de Status das Células

As células no gabinete têm um LED que mostra o status delas:

| Cor | Status |
| :----- | :------------------------------------------------------------------------------- |
| Verde | Vazio |
| Azul | Tem algum conteúdo |
| Laranja | [Tipos](../ae2-mechanics/bytes-and-types.md) cheios, não é possível adicionar novos tipos |
| Vermelho | [Bytes](../ae2-mechanics/bytes-and-types.md) cheios, não é possível inserir mais itens |
| Preto | Sem energia, ou o gabinete está sem [canal](../ae2-mechanics/channels.md) |

## Prioridade

As prioridades podem ser definidas clicando na chave no canto superior direito da interface. Os itens que entram na rede
têm o armazenamento de maior prioridade como primeiro destino. No caso de dois armazenamentos ou células com a mesma
prioridade, se um deles já contiver o item, esse armazenamento terá preferência sobre qualquer outro. Células
[particionadas](cell_workbench.md) são tratadas como se já contivessem o item quando estão no mesmo grupo de prioridade
que outros armazenamentos. Os itens retirados do armazenamento saem do armazenamento com a menor prioridade. Esse
sistema de prioridade significa que, conforme itens são inseridos e retirados do armazenamento da rede, os
armazenamentos de maior prioridade vão sendo enchidos e os de menor prioridade, esvaziados.

## Receita

<RecipeFor id="drive" />
