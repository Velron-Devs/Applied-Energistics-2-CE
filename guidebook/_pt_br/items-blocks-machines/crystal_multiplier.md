---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Máquinas de Cristais
  icon: certus_quartz_crystal
  position: 318
categories:
- machines
item_ids:
- ae2:crystal_multiplier
- ae2:crystal_multiplier_advanced
- ae2:crystal_multiplier_elite
- ae2:crystal_multiplier_ultimate
- ae2:crystal_processing_machine
- ae2:crystal_processing_machine_advanced
- ae2:crystal_processing_machine_elite
- ae2:crystal_processing_machine_ultimate
- ae2:crystal_crafting_machine
---

# Máquinas de Cristais

Com o Mekanism instalado, há mais três máquinas para cristais. Elas são construídas com materiais do Mekanism. Os instaladores de
nível do Mekanism elevam ao próximo nível um multiplicador ou uma processadora já colocados, que mantêm seu conteúdo.

## Multiplicador de Cristais

Coloque cristais de quartzo certus, de quartzo certus carregado ou de fluix nos slots de semente do
<ItemLink id="crystal_multiplier" />. Eles nunca são consumidos. Cada 16 cristais formam uma linha, e cada linha adiciona 2 cristais a
cada lote, até 64 linhas. Todos os slots de semente levam o mesmo tipo de cristal.

| Nível | Velocidade | Slots de semente | Slots de saída |
| --- | --- | --- | --- |
| Básico | 1x | 1 | 3 |
| Avançado | 2x | 2 | 6 |
| De elite | 4x | 4 | 9 |
| Supremo | 8x | 8 | 12 |

Um nível mais alto também gasta mais energia por tick. Cada <ItemLink id="speed_card" /> adiciona linhas, 10 vezes mais com quatro, e
cada <ItemLink id="energy_card" /> reduz o consumo, a um décimo com quatro.

## Processadora de Cristais

A <ItemLink id="crystal_processing_machine" /> tem 3, 5, 7 ou 9 colunas, cada uma por conta própria. Ela faz os circuitos impressos e
o silício impresso do <ItemLink id="inscriber" /> sem prensas. Cada cartão de aceleração reduz o tempo pela metade e dobra a energia por
tick. Os cartões de energia reduzem o consumo.

## Fabricadora de Cristais

A <ItemLink id="crystal_crafting_machine" /> fabrica sem energia a receita da sua grade 3x3. Os botões à esquerda bloqueiam a receita,
pegam dos inventários ao lado os ingredientes que faltam e limitam quantos itens cabem em cada slot: 1, 4, 16 ou 64. O resultado vai
para o inventário do seu lado direito, vista de frente.

## Energia e saída

O multiplicador e a processadora usam energia da rede ou de cabos de FE. Seus produtos vão para a rede ME. Um botão à esquerda os envia
para os inventários ao lado, o que também acontece sem rede. Quando os slots de saída ficam cheios, a máquina para. Com um
<ItemLink id="redstone_card" />, a redstone a controla.

<Row>
<BlockImage id="crystal_multiplier" scale="4" />
<BlockImage id="crystal_processing_machine" scale="4" />
<BlockImage id="crystal_crafting_machine" scale="4" />
</Row>
