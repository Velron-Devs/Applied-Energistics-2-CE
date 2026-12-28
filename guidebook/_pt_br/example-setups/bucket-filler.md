---
navigation:
  parent: example-setups/example-setups-index.md
  title: Enchedor de Baldes
  icon: minecraft:water_bucket
---

# Enchedor de Baldes

Veja também [Esvaziador de Baldes](bucket-emptier.md).

Observe que, como isto usa um <ItemLink id="pattern_provider" />, a ideia é integrá-lo à sua montagem de [fabricação
automática](../ae2-mechanics/autocrafting.md).

Às vezes, a vida é inconveniente e você precisa de baldes de um fluido em vez do próprio fluido. Às vezes uma máquina
pode fazer isso para você (como o Fluid Transposer do Thermal Expansion), mas nem sempre você terá um mod que faça isso
de forma prática. Felizmente o Minecraft vanilla tem um jeito um pouco menos conveniente, o
<ItemLink id="minecraft:dispenser" />.

**Observe que muitas vezes você não precisa fazer isso, porque as Substituições com Fluidos em um [Terminal de
Codificação de Padrões](../items-blocks-machines/terminals.md#terminal-de-codificação-de-padrões) permitem usar o
próprio fluido em uma receita de fabricação em vez de um balde.**

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/bucket_filler.snbt" />

<BoxAnnotation color="#dddddd" min="2 1 0" max="3 2 1">
        (1) Provedor de Padrões: Configurado para travar o processamento "Com sinal de redstone", com os padrões de
        processamento relevantes.

        <Row>
        ![Padrão de preenchimento](../assets/diagrams/water_fill_pattern_small.png)
        ![Padrão de preenchimento](../assets/diagrams/lava_fill_pattern_small.png)
        </Row>
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="3 1.1 0.1" max="3.2 1.9 0.9">
        (2) Interface: Na configuração padrão.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="3.1 1.1 0.8" max="3.9 1.9 1">
        (3) Ponto de Armazenamento #1: Na configuração padrão.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="4.05 1.05 0.8" max="4.95 1.95 1">
        (4) Plano de Formação: Filtrado para bloquear baldes, usando um cartão inversor.
        <Row><ItemImage id="minecraft:bucket" scale="2" /><ItemImage id="inverter_card" scale="2" /></Row>
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="3.2 2 1.2" max="3.8 2.2 1.8">
        (5) Ponto de Importação: Filtrado para bloquear baldes, usando um cartão inversor.
        <Row><ItemImage id="minecraft:bucket" scale="2" /><ItemImage id="inverter_card" scale="2" /></Row>
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="2.1 2 0.1" max="2.9 2.2 0.9">
        (6) Ponto de Armazenamento #2: Na configuração padrão.
  </BoxAnnotation>

<DiamondAnnotation pos="0 1.5 0.5" color="#00ff00">
        Para a Rede Principal
    </DiamondAnnotation>

  <IsometricCamera yaw="225" pitch="45" />
</GameScene>

## Configurações

* O <ItemLink id="pattern_provider" /> (1) está configurado para travar o processamento "Com sinal de redstone", com
  cada <ItemLink id="processing_pattern" /> necessário.
  
    ![Padrão do carregador](../assets/diagrams/water_fill_pattern.png)
    ![Padrão do carregador](../assets/diagrams/lava_fill_pattern.png)

* A <ItemLink id="interface" /> (2) está na configuração padrão.
* O primeiro <ItemLink id="storage_bus" /> (3) está na configuração padrão.
* O <ItemLink id="formation_plane" /> (4) é filtrado para bloquear baldes, usando um cartão inversor.
  <Row><ItemImage id="minecraft:bucket" scale="2" /><ItemImage id="inverter_card" scale="2" /></Row>
* O <ItemLink id="import_bus" /> (5) é filtrado para bloquear baldes, usando um cartão inversor.
  <Row><ItemImage id="minecraft:bucket" scale="2" /><ItemImage id="inverter_card" scale="2" /></Row>
* O segundo <ItemLink id="storage_bus" /> (6) está na configuração padrão.

## Como funciona

1. O <ItemLink id="pattern_provider" /> envia os ingredientes para a <ItemLink id="interface" />. (Na verdade, como
   otimização, ele envia direto pelo ponto de armazenamento e pelo plano de formação, como se fossem extensões das faces
   do provedor. Os itens na verdade nunca entram na interface.)
2. Pelos mecanismos descritos em [sub-redes de tubo](pipe-subnet.md#fornecendo-para-vários-lugares) e
   <ItemLink id="formation_plane" />, o balde vai parar no <ItemLink id="minecraft:dispenser" /> e o fluido é colocado
   pelo plano de formação.
3. O <ItemLink id="minecraft:comparator" /> detecta o balde no ejetor e, assim, ao mesmo tempo energiza o ejetor e trava
   o <ItemLink id="pattern_provider" />.
4. O ejetor recolhe o fluido com o balde; agora há um balde cheio dentro dele.
5. O <ItemLink id="import_bus" /> puxa o balde cheio para fora do ejetor e o armazena, através do
   <ItemLink id="storage_bus" />, no provedor de padrões, devolvendo-o à rede principal.
6. O comparador vê que o ejetor está vazio e destrava o provedor.
