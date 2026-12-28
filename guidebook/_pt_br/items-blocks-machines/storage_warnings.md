---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Avisos de Armazenamento
  icon: drive
  position: 211
categories:
- devices
---

# Avisos de Armazenamento

Ao abrir um terminal, ele verifica as [células de armazenamento](storage_cells.md) em cada <ItemLink id="drive" /> e
<ItemLink id="chest" /> da rede, ou a célula portátil que você abriu. Se no máximo 10% dos
[bytes ou tipos](../ae2-mechanics/bytes-and-types.md) de uma classe de recurso (itens, fluidos etc.) estiverem livres, um aviso
aparece primeiro. Clique em *Ignorar* para seguir para o terminal.

Todas as células da mesma classe de recurso contam juntas. Alguns armazenamentos não são verificados:

* Células com <ItemLink id="void_card" />, pois elas devem mesmo ficar cheias.
* Os tipos das [células sem tipo](typeless_and_large_cells.md), a não ser que o servidor lhes dê um limite.
* As [células infinitas](infinity_cells.md), as células bulk e o que estiver atrás de um <ItemLink id="storage_bus" />.

# Escolher os Avisos

*Escolher avisos*, no próprio aviso, ou a aba *Avisos de armazenamento*, nas configurações do terminal, desativa todos ou só os de
alguns recursos. Cada jogador tem a sua própria escolha.

A porcentagem é `storageWarningThreshold` na configuração comum do servidor.

Além disso, o dono de um gabinete ou baú ME recebe uma mensagem no chat quando uma das células fica cheia. É a opção
`notifyFullStorageCells`.
