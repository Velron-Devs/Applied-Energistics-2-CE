---
navigation:
  parent: example-setups/example-setups-index.md
  title: Esvaziador de Baldes
  icon: minecraft:bucket
---

# Esvaziador de Baldes

Veja também [Enchedor de Baldes](bucket-filler.md).

Observe que, como isto usa um <ItemLink id="pattern_provider" />, a ideia é integrá-lo à sua montagem de [fabricação
automática](../ae2-mechanics/autocrafting.md).

Às vezes a vida é inconveniente: você precisa do fluido em si, mas só consegue produzi-lo dentro de um balde. Às vezes
uma máquina pode fazer isso para você (como o Fluid Transposer do Thermal Expansion), mas nem sempre você terá um mod
que faça isso de forma prática. Felizmente o Minecraft vanilla tem um jeito um pouco menos conveniente, o
<ItemLink id="minecraft:dispenser" />.

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/bucket_emptier.snbt" />

<BoxAnnotation color="#dddddd" min="2 1 0" max="3 2 1">
        (1) Provedor de Padrões: Configurado para travar o processamento "Com sinal de redstone" e com o modo de
        bloqueio ativado, com os padrões de processamento correspondentes.

        <Row>
        ![Padrão de preenchimento](../assets/diagrams/water_empty_pattern_small.png)
        ![Padrão de preenchimento](../assets/diagrams/lava_empty_pattern_small.png)
        </Row>
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="2.1 2 0.1" max="2.9 2.2 0.9">
        (2) Interface: Na configuração padrão.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="3.1 2 1.1" max="3.9 2.2 1.9">
        (3) Ponto de Armazenamento #1: Na configuração padrão.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="4.05 1.05 0.8" max="4.95 1.95 1">
        (4) Plano de Aniquilação: Não tem interface para configurar.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="3.2 1.2 0.8" max="3.8 1.8 1">
        (5) Ponto de Importação: Filtrado para baldes.
        <ItemImage id="minecraft:bucket" scale="2" />
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="3 1.1 0.1" max="3.2 1.9 0.9">
        (6) Ponto de Armazenamento #2: Na configuração padrão.
  </BoxAnnotation>

<DiamondAnnotation pos="0 1.5 0.5" color="#00ff00">
        Para a Rede Principal
    </DiamondAnnotation>

  <IsometricCamera yaw="225" pitch="45" />
</GameScene>

## Configurações

* O <ItemLink id="pattern_provider" /> (1) está configurado para travar o processamento "Com sinal de redstone" e com o
  modo de bloqueio ativado, com os itens <ItemLink id="processing_pattern" /> correspondentes.
  
    ![Padrão do carregador](../assets/diagrams/water_empty_pattern.png)
    ![Padrão do carregador](../assets/diagrams/lava_empty_pattern.png)

* A <ItemLink id="interface" /> (2) está na configuração padrão.
* O primeiro <ItemLink id="storage_bus" /> (3) está na configuração padrão.
* O <ItemLink id="annihilation_plane" /> (4) não tem interface e não pode ser configurado.
* O <ItemLink id="import_bus" /> (5) está filtrado para baldes.
  <ItemImage id="minecraft:bucket" scale="2" />
* O segundo <ItemLink id="storage_bus" /> (6) está na configuração padrão.

## Como funciona

1. O <ItemLink id="pattern_provider" /> envia os ingredientes para a <ItemLink id="interface" />. (Na verdade, como
   otimização, ele envia direto pelo ponto de armazenamento, como se fosse uma extensão das faces do provedor. Os itens
   na verdade nunca entram na interface.)
2. Pelos mecanismos descritos em [sub-redes de tubo](pipe-subnet.md#fornecendo-para-vários-lugares), o balde vai parar
   no <ItemLink id="minecraft:dispenser" />.
3. O <ItemLink id="minecraft:comparator" /> detecta o balde no ejetor e, assim, ao mesmo tempo energiza o ejetor e trava
   o <ItemLink id="pattern_provider" />.
4. O ejetor despeja o fluido do balde e agora tem um balde vazio dentro dele.
5. O <ItemLink id="import_bus" /> retira o balde vazio do ejetor e o guarda, através do <ItemLink id="storage_bus" />,
   no provedor de padrões, devolvendo-o à rede principal.
6. O comparador vê que o ejetor está vazio e destrava o provedor.