---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Âncora Espacial
  icon: spatial_anchor
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:spatial_anchor
---

# A Âncora Espacial

<BlockImage id="spatial_anchor" p:powered="true" scale="8"/>

Uma rede AE2 precisa estar em chunks carregados para que qualquer um dos seus
[dispositivos](../ae2-mechanics/devices.md) funcione, e, se apenas parte da rede estiver carregada, ela pode não
funcionar direito. A Âncora Espacial resolve esse problema. Ela força o carregamento dos chunks que a rede dela ocupa.
Um único cabo atravessando a borda de um chunk já é suficiente para carregar esse novo chunk.

Ela propaga seu "carregamento" através de [pontes quânticas](quantum_bridge.md), mas não entre dimensões. Portanto, se
você tiver uma ponte quântica para o Nether, precisa de uma âncora espacial na rede da sua base e outra na rede do
Nether.

Por padrão, ela também ativa ticks aleatórios nos chunks que carrega, mas isso pode ser desativado na configuração do
AE2.

Ela pode ser girada com uma <ItemLink id="certus_quartz_wrench" />, se por algum motivo você quiser fazer isso.

## Confirgurações

*   A âncora espacial fornece acesso à configuração global para ver energia em AE ou E/FE.
*   É possível exibir um holograma no mundo mostrando os chunks que estão sendo carregados.

## Energia

A âncora espacial consome [energia](../ae2-mechanics/energy.md) de acordo com esta equação:

e = 80 + (x\*(x+1))/2

em que x é o número de chunks sendo carregados

## Receita

<RecipeFor id="spatial_anchor" />
