---
navigation:
  parent: example-setups/example-setups-index.md
  title: Fazenda de Ametista
  icon: minecraft:amethyst_shard
---

# Cultivo de Ametista

Embora o <ItemLink id="growth_accelerator" /> funcione com ametista, os métodos usuais de filtrar [brotos de
certus](../items-blocks-machines/budding_certus.md) com um <ItemLink id="annihilation_plane" /> não funcionam com brotos
de ametista. Diferente dos brotos de certus imaturos, que soltam <ItemLink id="certus_quartz_dust" />, os brotos de
ametista imaturos não soltam nada, então um plano de aniquilação sempre os quebra, porque uma rede sempre consegue
armazenar "nada".

O jeito de contornar isso é encantar o plano de aniquilação com Toque Suave. Assim, os brotos de ametista imaturos
*passam* a soltar algo (os blocos físicos dos vários estágios do broto) e, portanto, podem ser filtrados.

O <ItemLink id="minecraft:amethyst_cluster" /> então precisa ser colocado de novo por um
<ItemLink id="formation_plane" />, para depois ser quebrado outra vez por um <ItemLink id="annihilation_plane" /> sem
Toque Suave, a fim de obter <ItemLink id="minecraft:amethyst_shard" />.

Observe que, como o agregado é direcional, é preciso haver a face de um bloco sólido diretamente em frente ao plano de
formação.

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/amethyst_farm.snbt" />

  <BoxAnnotation color="#dddddd" min="2.7 1 1" max="3 2 2">
        (1) Plano de Aniquilação #1: Não tem interface para configurar, mas está encantado com Toque Suave.
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2 1 1" max="2.3 2 2">
        (2) Plano de Formação: Filtrado para Agregado de Ametista.
        <ItemImage id="minecraft:amethyst_cluster" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1.3 0.7 1" max="2 1 2">
        (3) Plano de Aniquilação #2: Não tem interface para configurar, mas pode ser encantado com Fortuna.
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1 0 1" max="1.3 1 2">
        (4) Ponto de Armazenamento #1: Filtrado para Fragmento de Ametista.
        <ItemImage id="minecraft:amethyst_shard" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="0 0 .7" max="1 1 1">
        (5) Ponto de Armazenamento #2: Filtrado para Fragmento de Ametista. Tem prioridade maior que a do seu
        armazenamento principal.
        <ItemImage id="minecraft:amethyst_shard" scale="2" />
  </BoxAnnotation>

<DiamondAnnotation pos="0 0.5 0.5" color="#00ff00">
        Para a Rede Principal
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Configurações

* O primeiro <ItemLink id="annihilation_plane" /> (1) não tem interface gráfica e não pode ser configurado, mas precisa
  ser encantado com Toque Suave.
* O <ItemLink id="formation_plane" /> (2) é filtrado para <ItemLink id="minecraft:amethyst_cluster" />.
* O segundo <ItemLink id="annihilation_plane" /> (3) não tem interface e não pode ser configurado, mas pode ser
  encantado com Fortuna.
* O primeiro <ItemLink id="storage_bus" /> (4) é filtrado para <ItemLink id="minecraft:amethyst_shard" />.
* O segundo <ItemLink id="storage_bus" /> (5) é filtrado para <ItemLink id="minecraft:amethyst_shard" /> e tem a
  [prioridade](../ae2-mechanics/import-export-storage.md#prioridade-de-armazenamento) definida como maior que a do seu
  armazenamento principal.

## Como funciona

1. O primeiro <ItemLink id="annihilation_plane" /> tenta quebrar o que está à sua frente, mas só consegue quebrar
   <ItemLink id="minecraft:amethyst_cluster" /> porque o único armazenamento da sub-rede é o
   <ItemLink id="formation_plane" />, filtrado para agregado de ametista. Isso só funciona porque o plano está encantado
   com Toque Suave. Caso contrário, ele conseguiria quebrar os brotos que ainda não cresceram, porque eles não soltam
   nada.
2. O <ItemLink id="formation_plane" /> coloca o agregado no bloco em frente a ele.
3. O segundo <ItemLink id="annihilation_plane" /> quebra o agregado, produzindo
   <ItemLink id="minecraft:amethyst_shard" />.
4. O primeiro <ItemLink id="storage_bus" /> armazena os fragmentos no barril. Tecnicamente, este não precisa ser
   filtrado, porque a única coisa que o segundo plano de aniquilação deve encontrar são agregados totalmente crescidos.
5. O segundo <ItemLink id="storage_bus" /> dá à rede principal acesso a todos os fragmentos de ametista no barril. Ele
   tem [prioridade](../ae2-mechanics/import-export-storage.md#prioridade-de-armazenamento) alta, para que os fragmentos
   de ametista voltem de preferência para o barril, e não para o seu armazenamento principal.
