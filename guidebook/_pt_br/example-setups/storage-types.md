---
navigation:
  parent: example-setups/example-setups-index.md
  title: Tipos de Armazenamento e Limpeza da Rede
  icon: drive
---

# Vários Tipos de Armazenamento e Como Manter Sua Rede Organizada

Usando filtros, [partições](../items-blocks-machines/cell_workbench.md) e [prioridade de
armazenamento](../ae2-mechanics/import-export-storage.md#prioridade-de-armazenamento), você pode configurar vários
níveis de armazenamento para vários tipos de coisas.

Os tipos de armazenamento tendem a ser:
* Armazenamento geral, para todas as coisas variadas que você tem em quantidades que vão de poucas unidades a alguns
  milhares. Usa [células](../items-blocks-machines/storage_cells.md) pequenas, como as de 4k ou 16k.
* Armazenamento em massa, para tudo aquilo de que você tem mais de alguns milhares, como pedregulho ou ferro. Usa
  células grandes, como as de 256k ou as do complemento MEGA.
* Armazenamento local em fazendas, como descrito em [Armazenamento Local Especializado](specialized-local-storage.md) e
  nas [diversas](simple-certus-farm.md) [fazendas](semiauto-certus-farm.md) [de certus](advanced-certus-farm.md).

As prioridades são definidas de modo que, quando itens são despejados na rede principal, ela primeiro tenta guardá-los
no armazenamento especializado, em massa ou local, e, se isso não for possível (por causa de filtros e partições),
coloca os itens no armazenamento geral. Isso significa que os itens NÃO SE MOVEM ATIVAMENTE de um armazenamento para
outro, mas "migram" conforme entram e saem da rede. Para mover itens ativamente, use um <ItemLink id="io_port" />.

<GameScene zoom="3" interactive={true}>
  <ImportStructure src="../assets/assemblies/network_storage_types.snbt" />

    <BoxAnnotation color="#33dd33" min="11 0 1" max="12 1.3 2" thickness="0.05">
        Armazenamento em Massa. Neste caso, um ponto de armazenamento filtrado em um armazenamento de grande capacidade,
        como uma gaveta. Este ponto de armazenamento está filtrado para carvão. Ele tem prioridade alta. Assim, sempre
        que carvão entra na rede, vai para este ponto de armazenamento, e, sempre que carvão é retirado da rede, sai de
        *todos os lugares, menos daqui*, de modo que o carvão "migra" para esta gaveta.

        NOTA IMPORTANTE: NOTA IMPORTANTE: inventários grandes e otimizados, como gavetas, funcionam bem para isso, mas
        inventários grandes *não* otimizados e com muitos espaços, como baús colossais, são péssimos para o desempenho
        quando usados com pontos de armazenamento.
    </BoxAnnotation>

    <BoxAnnotation color="#33dd33" min="11 0 3" max="12 1 4" thickness="0.05">
        Armazenamento em Massa. Neste caso, uma célula de 256k particionada em um gabinete com prioridade alta. Esta
        célula está particionada para pedregulho e ferro. Ela tem um Cartão de Distribuição Igualitária, para não ficar
        completamente cheia de pedregulho, sem deixar espaço para o ferro. O gabinete tem prioridade alta. Assim, sempre
        que pedregulho ou ferro entram na rede, vão para este ponto de armazenamento, e, sempre que são retirados da
        rede, saem de *todos os lugares, menos daqui*, de modo que o pedregulho e o ferro "migram" para esta célula.
    </BoxAnnotation>

    <BoxAnnotation color="#33dddd" min="11 0 5" max="12 1 6" thickness="0.05">
        Armazenamento Geral. Neste caso, um gabinete cheio de células de 16k. Estas células não estão particionadas. O
        gabinete tem prioridade neutra (neste caso, 0). Assim, sempre que algo entra na rede, vai primeiro para o
        armazenamento especializado, em massa ou local, e, sempre que algo é retirado da rede, sai primeiro daqui, de
        modo que os itens que têm armazenamento especializado naturalmente "migram" para fora do armazenamento geral.
    </BoxAnnotation>

    <BoxAnnotation color="#88ff88" min="11 0 8" max="12 1 9" thickness="0.05">
        Este Porto de Entrada/Saída tem um papel importante para manter a rede organizada. Como a prioridade de
        armazenamento não move itens *ativamente*, as células usadas no Armazenamento Geral devem ser "reembaralhadas"
        de tempos em tempos em um porto de E/S, para levar os itens que têm lugar no armazenamento especializado para
        esse armazenamento especializado. Isso "desfragmenta" o armazenamento, garantindo que as coisas não fiquem
        guardadas em vários lugares.
    </BoxAnnotation>

    <BoxAnnotation color="#dd3333" min="14 0 11" max="15 1 12" thickness="0.05">
        Armazenamento local em uma fazenda de monstros. Este gabinete tem células particionadas para os itens que você
        quer manter, como ossos e flechas. O gabinete em si não recebe prioridade, porque o que influencia a prioridade
        é o ponto de armazenamento que acessa a sub-rede a partir da rede principal. As células têm cartões de
        distribuição igualitária e cartões de destruição de sobras.
    </BoxAnnotation>

    <BoxAnnotation color="#dd3333" min="14 1 10" max="15 2.3 11" thickness="0.05">
        Armazenamento local em uma fazenda de monstros. Esta montagem de ponto de armazenamento com interface permite
        que a rede principal acesse o armazenamento desta sub-rede. O ponto de armazenamento recebe prioridade alta e é
        filtrado para as coisas guardadas nas células da sub-rede.

        IMPORTANTE: por causa da lixeira montada na sub-rede, não deixe de filtrar este ponto de armazenamento, ou ele
        começará a jogar fora *todo item, fluido etc. que entrar na rede*!
    </BoxAnnotation>

    <BoxAnnotation color="#dd3333" min="14 0 9" max="15 1.3 10" thickness="0.05">
        Armazenamento local em uma fazenda de monstros. Este ponto de armazenamento em um condensador de matéria tem
        prioridade menor que a do gabinete. Isso significa que os itens de monstros que não couberem nas células do
        gabinete transbordarão para cá e serão descartados. Isso é importante para evitar que a sub-rede fique entupida
        de tralha aleatória, como arcos quase quebrados.
    </BoxAnnotation>

    <BoxAnnotation color="#dd33dd" min="8 1 11.7" max="9 2.3 13" thickness="0.05">
        Armazenamento local em uma fazenda de melancia. Esta montagem usa um método parecido com o dos vários exemplos
        de fazenda de certus. Um ponto de armazenamento na sub-rede coloca em um barril aquilo que está sendo cultivado.
        Outro ponto de armazenamento, na rede principal (filtrado para fatias de melancia e com prioridade alta), dá à
        rede principal acesso ao que está sendo cultivado.
    </BoxAnnotation>

  <IsometricCamera yaw="270" pitch="30" />
</GameScene>
