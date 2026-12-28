---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Transceptor Sem Fio
  icon: wireless_transceiver
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:wireless_transceiver
---

# O Transceptor Sem Fio ME

<BlockImage id="wireless_transceiver" scale="4" />

Os transceptores sem fio unem partes de uma mesma [rede](../ae2-mechanics/me-network-connections.md) sem cabos. Um deles é o
**emissor**, e os outros, quantos você quiser, são **receptores**. Juntos, eles funcionam como um [cabo denso](cables.md#cabo-denso).

## Vincular

1. Coloque um transceptor em cada lado e conecte-o à rede com cabos.
2. Abra o primeiro, digite um nome de frequência, clique em *Definir* e mude para o modo emissor.
3. Abra os outros, digite o mesmo nome e deixe-os como receptores.

Com um <ItemLink id="memory_card" /> é mais rápido: use Shift + clique direito no emissor para copiar a frequência e depois clique
com o botão direito em cada receptor.

As frequências pertencem ao jogador que colocou o transceptor. Outros jogadores não podem abrir os seus transceptores, e o mesmo
nome usado por outra pessoa é outra frequência. Cada frequência tem um só emissor: o segundo mostra um aviso e não é usado.

## Canais e Energia

Todos os receptores de uma frequência compartilham os canais do emissor, que são tantos quanto os de um cabo denso. Os
transceptores não usam nenhum canal. Como nos cabos, não una dois controladores desta forma.

Cada transceptor consome energia, e um receptor consome mais se o seu emissor estiver em outra dimensão. A configuração comum tem as
opções `wirelessTransceiverPowerDrain`, `wirelessTransceiverCrossDimensionDrain` e `wirelessTransceiverCrossDimension`, que
permite ou não os vínculos entre dimensões.

## Carregamento de Chunks

O vínculo só existe enquanto os dois lados estão carregados. Os transceptores não carregam chunks: use uma
<ItemLink id="spatial_anchor" /> para isso.

## Receita

<RecipeFor id="wireless_transceiver" />
