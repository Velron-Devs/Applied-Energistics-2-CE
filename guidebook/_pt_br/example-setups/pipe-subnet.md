---
navigation:
  parent: example-setups/example-setups-index.md
  title: Sub-rede de "Tubo" de Itens/Fluidos
  icon: storage_bus
---

# Sub-rede de "Tubo" de Itens/Fluidos

Um método simples de imitar um tubo de itens e/ou fluidos com [dispositivos](../ae2-mechanics/devices.md) do AE2, útil
para, bem, tudo em que você usaria um tubo de itens ou de fluidos. Isso inclui devolver o resultado de uma fabricação a
um <ItemLink id="pattern_provider" />.

Em geral, há dois métodos diferentes para fazer isso:

## Ponto de Importação -> Ponto de Armazenamento

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/import_storage_pipe.snbt" />

<BoxAnnotation color="#dddddd" min="3.7 0 0" max="4 1 1">
        (1) Ponto de Importação: Pode ser filtrado.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 0 0" max="1.3 1 1">
        (2) Ponto de Armazenamento: Pode ser filtrado. Este (e outros pontos de armazenamento que você queira usar como
        destino) deve ser o único armazenamento da rede.
  </BoxAnnotation>

<DiamondAnnotation pos="4.5 0.5 0.5" color="#00ff00">
        Fonte
    </DiamondAnnotation>

<DiamondAnnotation pos="0.5 0.5 0.5" color="#00ff00">
        Destino
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

O <ItemLink id="import_bus" /> (1) no inventário de origem importa os itens ou fluidos e tenta guardá-los no
[armazenamento da rede](../ae2-mechanics/import-export-storage.md). Como o único armazenamento na rede é o
<ItemLink id="storage_bus" /> (2) (e é por isso que esta é uma sub-rede, e não a sua rede principal), os itens ou
fluidos são colocados no inventário de destino, sendo assim transferidos. A energia é fornecida por uma
<ItemLink id="quartz_fiber" />. Tanto o ponto de importação quanto o ponto de armazenamento podem ser filtrados, mas, se
nenhum filtro for aplicado, a montagem transfere tudo a que tiver acesso. Esta montagem também funciona com vários
pontos de importação e vários pontos de armazenamento.

## Ponto de Armazenamento -> Ponto de Exportação

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/storage_export_pipe.snbt" />

<BoxAnnotation color="#dddddd" min="3.7 0 0" max="4 1 1">
        (1) Ponto de Armazenamento: Pode ser filtrado. Este (e os outros pontos de armazenamento que você quiser usar
        como origem) deve ser o único armazenamento da rede.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 0 0" max="1.3 1 1">
        (2) Ponto de Exportação: Precisa ser filtrado.
  </BoxAnnotation>

<DiamondAnnotation pos="4.5 0.5 0.5" color="#00ff00">
        Fonte
    </DiamondAnnotation>

<DiamondAnnotation pos="0.5 0.5 0.5" color="#00ff00">
        Destino
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

O <ItemLink id="export_bus" /> no inventário de destino tenta puxar do [armazenamento da
rede](../ae2-mechanics/import-export-storage.md) os itens do filtro dele. Como o único armazenamento na rede é o
<ItemLink id="storage_bus" /> (e é por isso que esta é uma sub-rede, e não a sua rede principal), os itens ou fluidos
são retirados do inventário de origem, sendo assim transferidos. A energia é fornecida por uma
<ItemLink id="quartz_fiber" />. Como os pontos de exportação precisam de filtro para funcionar, esta montagem só opera
se você filtrar o ponto de exportação. Esta montagem também funciona com vários pontos de armazenamento e vários pontos
de exportação.

## Uma Montagem Que Não Funciona (Ponto de Importação -> Ponto de Exportação)

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/import_export_pipe.snbt" />

<BoxAnnotation color="#dd3333" min="3.7 0 0" max="4 1 1">
        Ponto de Importação: Como a rede não tem armazenamento, não há para onde importar.
  </BoxAnnotation>

<BoxAnnotation color="#dd3333" min="1 0 0" max="1.3 1 1">
        (2) Ponto de Exportação: Como a rede não tem armazenamento, não há nada para exportar.
  </BoxAnnotation>

<DiamondAnnotation pos="4.5 0.5 0.5" color="#ff0000">
        Fonte
    </DiamondAnnotation>

<DiamondAnnotation pos="0.5 0.5 0.5" color="#ff0000">
        Destino
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Uma montagem só com um ponto de importação e um de exportação não funciona. O ponto de importação tentará retirar do
inventário de origem e guardar os itens ou o fluido no armazenamento da rede. O ponto de exportação tentará retirar do
armazenamento da rede e colocar os itens ou o fluido no inventário de destino. No entanto, como esta rede **não tem
armazenamento**, o ponto de importação não consegue importar e o ponto de exportação não consegue exportar, então nada
acontece.

## Entrada e Saída por 1 Face

Digamos que você tenha uma máquina que pode receber os ingredientes e ter o resultado retirado por 1 face. (Como um
<ItemLink id="charger" />) Você pode tanto inserir os ingredientes quanto retirar o resultado, combinando os 2 métodos
de sub-rede de tubo:

<GameScene zoom="6" background="transparent">
  <ImportStructure src="../assets/assemblies/import_storage_export_pipe.snbt" />

<BoxAnnotation color="#dddddd" min="4 1 1" max="5 1.3 2">
        (1) Ponto de Importação: Pode ser filtrado.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="2 1 1" max="3 1.3 2">
        (2) Ponto de Armazenamento: Pode ser filtrado. Este (e os outros pontos de armazenamento que você quiser usar
        para colocar e retirar itens) deve ser o único armazenamento da rede.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="2 0 1" max="3 1 2">
        (3) Coisa em que você quer inserir e de onde quer extrair: neste caso, um Carregador.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 1 1" max="1 1.3 2">
        (4) Ponto de Exportação: Precisa ser filtrado.
  </BoxAnnotation>

<DiamondAnnotation pos="4.5 0.5 1.5" color="#00ff00">
        Fonte
    </DiamondAnnotation>

<DiamondAnnotation pos="0.5 0.5 1.5" color="#00ff00">
        Destino
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Interfaces

Acontece que, além dos pontos de importação e de exportação, há outros [dispositivos](../ae2-mechanics/devices.md) que
colocam e retiram itens do [armazenamento da rede](../ae2-mechanics/import-export-storage.md)! O que importa aqui é a
<ItemLink id="interface" />. Se for inserido um item que a interface não está configurada para estocar, ela o enviará
para o armazenamento da rede, o que podemos aproveitar de forma parecida com o tubo ponto de importação -> ponto de
armazenamento. Configurar uma interface para estocar um item faz com que ela o retire do armazenamento da rede, de forma
parecida com o tubo ponto de armazenamento -> ponto de exportação. Interfaces As interfaces podem ser configuradas para
estocar algumas coisas e outras não, o que permite colocar e retirar itens a distância pelos pontos de armazenamento, se
por algum motivo você quiser fazer isso.

<GameScene zoom="6" background="transparent">
<ImportStructure src="../assets/assemblies/interface_pipes.snbt" />

<BoxAnnotation color="#dddddd" min="3.7 0 0" max="4 1 1">
        Interface
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 0 0" max="1.3 1 1">
        Ponto de Armazenamento
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="3.7 0 2" max="4 1 3">
        Ponto de Armazenamento
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 1 2" max="1 1.3 3">
        Interface
  </BoxAnnotation>

<IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Um para Muitos e Muitos para Um (e muitos para muitos)

É claro que você não precisa usar apenas um <ItemLink id="import_bus" />, <ItemLink id="export_bus" />
ou <ItemLink id="storage_bus" />

<GameScene zoom="3" background="transparent">
<ImportStructure src="../assets/assemblies/many_to_many_pipe.snbt" />

<IsometricCamera yaw="185" pitch="30" />
</GameScene>

## Fornecendo para Vários Lugares

Com tudo isso, podemos criar um método para enviar ingredientes de uma única face do <ItemLink id="pattern_provider" />
para muitos lugares diferentes, como um conjunto de máquinas, ou várias faces diferentes de uma máquina.

Não queremos um tubo importação -> armazenamento nem um tubo armazenamento -> exportação, porque o
<ItemLink id="pattern_provider" /> nunca chega a conter os ingredientes. Em vez disso, os provedores *empurram* os
ingredientes para os inventários adjacentes, então precisamos de algum inventário adjacente que também consiga importar
itens.

Isso soa como... uma <ItemLink id="interface" />! Certifique-se de que o provedor esteja no modo direcional ou de
subparte plana e/ou que a interface esteja no modo de subparte plana, para que os dois não formem uma conexão de rede.

<GameScene zoom="6" background="transparent">
<ImportStructure src="../assets/assemblies/provider_interface_storage.snbt" />

<BoxAnnotation color="#dddddd" min="2.7 0 1" max="3 1 2">
        Interface (precisa ser plana, não de bloco inteiro)
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 0 0" max="1.3 1 4">
        Pontos de Armazenamento
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 0 0" max="1 1 4">
        Lugares para onde você quer que o provedor de padrões envie (várias máquinas ou várias faces de 1 máquina)
  </BoxAnnotation>

<IsometricCamera yaw="185" pitch="30" />
</GameScene>