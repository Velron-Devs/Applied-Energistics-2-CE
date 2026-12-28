---
navigation:
  parent: example-setups/example-setups-index.md
  title: Automação de Fornalha
  icon: minecraft:furnace
---

# Automação de Fornalha

Observe que, como isto usa um <ItemLink id="pattern_provider" />, a ideia é integrá-lo à sua montagem de [fabricação
automática](../ae2-mechanics/autocrafting.md). Se você só quer automatizar uma fornalha isolada, use funis, baús e essas
coisas.

A automação de uma <ItemLink id="minecraft:furnace" /> é um pouco mais complexa que a de máquinas mais simples, como um
[carregador](../example-setups/charger-automation.md). Uma fornalha exige entrada por dois lados diferentes e extração
por um terceiro. O item a ser fundido deve ser inserido pela face de cima, o combustível, por uma face lateral, e o
resultado deve ser retirado por baixo.

Isso poderia ser feito com um <ItemLink id="pattern_provider" /> em cima, um <ItemLink id="export_bus" /> na lateral
empurrando combustível constantemente, e um <ItemLink id="import_bus" /> embaixo para importar os resultados para a
rede. No entanto, isso usa 3 [canais](../ae2-mechanics/channels.md).

Veja como fazer isso com apenas 1 canal:

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/furnace_automation.snbt" />

<BoxAnnotation color="#dddddd" min="1 0 0" max="2 1 1">
        (1) Provedor de Padrões: A variante direcional, obtida com uma chave de quartzo certus, com os padrões de
        processamento relevantes.

        ![Padrão de ferro](../assets/diagrams/furnace_pattern_small.png)
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 1 0" max="2 1.3 1">
        (2) Interface: Na configuração padrão.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 1 0" max="1.3 2 1">
        (3) Ponto de Armazenamento #1: Filtrado para carvão.
        <ItemImage id="minecraft:coal" scale="2" />
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 2 0" max="1 2.3 1">
        (4) Ponto de Armazenamento #2: Filtrado para bloquear carvão, usando um cartão inversor.
        <Row><ItemImage id="minecraft:coal" scale="2" /><ItemImage id="inverter_card" scale="2" /></Row>
  </BoxAnnotation>

<DiamondAnnotation pos="4 0.5 0.5" color="#00ff00">
        Para a Rede Principal
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Configurações

* O <ItemLink id="pattern_provider" /> (1) está na configuração padrão, com cada <ItemLink id="processing_pattern" />
  necessário. Ele se torna direcional quando você usa uma <ItemLink id="certus_quartz_wrench" /> nele.

  ![Padrão de ferro](../assets/diagrams/furnace_pattern.png)

* A <ItemLink id="interface" /> (2) está na configuração padrão.
* O primeiro <ItemLink id="storage_bus" /> (3) é filtrado para carvão, ou para o combustível que você quiser usar.
* O segundo <ItemLink id="storage_bus" /> (4) é filtrado para bloquear o combustível que você está usando, com um
  <ItemLink id="inverter_card" />.

## Como funciona

1. O <ItemLink id="pattern_provider" /> envia os ingredientes para a <ItemLink id="interface" />. (Na verdade, como
   otimização, ele envia direto pelos pontos de armazenamento, como se fossem extensões das faces do provedor. Os itens
   na verdade nunca entram na interface.)
2. A interface está configurada para não estocar nada, então ela tenta empurrar os ingredientes para o [armazenamento da
   rede](../ae2-mechanics/import-export-storage.md).
3. O único armazenamento na sub-rede verde são os <ItemLink id="storage_bus" />. O ponto filtrado para carvão coloca o
   carvão no espaço de combustível da fornalha pela face lateral. O ponto filtrado para tudo o que NÃO é carvão coloca
   os itens a serem fundidos no espaço de cima, pela face superior.
4. A fornalha faz as coisas de fornalha dela
5. O funil puxa os resultados pela face de baixo da fornalha e os coloca nos espaços de retorno do provedor,
   devolvendo-os à rede principal.
