---
navigation:
  parent: ae2-mechanics/ae2-mechanics-index.md
  title: Importação, Exportação e Armazenamento
---

# Importação, Exportação e Armazenamento

**seu sistema ME e o mundo**

Um conceito importante no AE2 é a ideia de Armazenamento da Rede. É o lugar onde o conteúdo de uma rede fica armazenado,
geralmente em [células de armazenamento](../items-blocks-machines/storage_cells.md) ou em qualquer inventário ao qual um
<ItemLink id="storage_bus" /> esteja conectado. A maioria dos [dispositivos](../ae2-mechanics/devices.md) do AE2
interage com ele de uma forma ou de outra.

Por exemplo,

*   O <ItemLink id="import_bus" /> coloca coisas no armazenamento da rede
*   O <ItemLink id="export_bus" /> retira coisas do armazenamento da rede
*   A <ItemLink id="interface" /> tanto retira do armazenamento da rede quanto envia para ele
*   Os [Terminais](../items-blocks-machines/terminals.md) tanto enviam para o armazenamento da rede quanto retiram dele
    quando você insere ou pega itens, ou para reabastecer os espaços de fabricação
*   O <ItemLink id="storage_bus" /> na verdade não coloca nem retira do armazenamento; ele coloca e retira do inventário
    conectado para usá-lo como armazenamento da rede (ou seja, são os outros dispositivos que colocam e retiram *dele*)

<GameScene zoom="4" interactive={true}>
  <ImportStructure src="../assets/assemblies/import_export_storage.snbt" />

  <BoxAnnotation color="#dddddd" min="8 1 1" max="9 1.3 2">
        Os Pontos de Importação importam coisas dos inventários para os quais apontam para o armazenamento da rede
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="8 2 1" max="9 3 1.3">
        Inserir algo em um terminal a partir do seu inventário conta como a rede importando esse item
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="7 0 1" max="8 1 2">
        As interfaces importam dos seus inventários internos se aquele espaço não estiver configurado para estocar nada,
        ou se houver mais itens no espaço do que o configurado para estocar, então é possível enviar coisas para dentro
        delas para inseri-las na rede
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="6 0 1" max="7 1 2">
        Os Provedores de Padrões importam do inventário interno de espaços de retorno, então é possível enviar coisas
        para dentro deles para inseri-las na rede
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="4 1 1" max="5 2 2">
        Os gabinetes fornecem as células inseridas como armazenamento da rede
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="3 1 1" max="4 1.3 2">
        Os Pontos de Armazenamento usam o inventário para o qual apontam como armazenamento da rede
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1 1 1" max="2 1.3 2">
        Os Pontos de Exportação exportam coisas do armazenamento da rede para os inventários para os quais apontam
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1 2 1" max="2 3 1.3">
        Retirar algo de um terminal conta como a rede exportando esse item
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="0 1 1" max="1 2 2">
        As interfaces exportam para seus inventários internos se aquele espaço estiver configurado para estocar algo,
        então é possível retirar itens delas para extraí-los da rede
  </BoxAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

É importante ter em mente as ações/eventos de enviar para o armazenamento da rede e retirar dele ao projetar montagens
de automação e logística.

## Prioridade de armazenamento

As prioridades podem ser definidas clicando na chave no canto superior direito de algumas interfaces. Os itens que
entram na rede têm como primeiro destino o armazenamento de maior prioridade. Se dois armazenamentos tiverem a mesma
prioridade e um deles já contiver o item, esse armazenamento terá preferência sobre qualquer outro. Qualquer célula com
lista de permissão é tratada como se já contivesse o item quando está no mesmo grupo de prioridade que outros
armazenamentos. Os itens retirados do armazenamento saem do armazenamento com a menor prioridade. Esse sistema de
prioridade significa que, conforme itens são inseridos e retirados do armazenamento da rede, os armazenamentos de maior
prioridade vão sendo enchidos e os de menor prioridade, esvaziados.
