---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Cámara de rituales
  icon: ritual_chamber_marid
  position: 415
categories:
- tools
item_ids:
- ae2:ritual_chamber
- ae2:ritual_chamber_foliot
- ae2:ritual_chamber_djinni
- ae2:ritual_chamber_afrit
- ae2:ritual_chamber_marid
- ae2:thaumaturgic_card_celerity
- ae2:thaumaturgic_card_epiphany
---

# Cámara de rituales

La Cámara de rituales hace por sí sola los rituales de Occultism, como parte de la [fabricación automática](../ae2-mechanics/autocrafting.md) de la red. No necesita
patrones: ofrece a la red cada ritual que conoce, y gasta sus ingredientes, su libro y su sacrificio. Necesita un canal.

<OptionalSection modId="occultism">
  <RecipeFor id="ritual_chamber" />
</OptionalSection>

## Cómo mejorarla

Una cámara nueva está vacía y no puede hacer rituales. Mete en ella, a mano o con tuberías, lo que forma el pentáculo que se
muestra a la derecha de su pantalla: tizas, velas, cristales y cuencos. Cada glifo gasta un uso de su tiza. Después presiona el botón. Lo que
aprende se conserva al romperla.

Las flechas cambian entre sus seis líneas:
- **Fabricación**: trae el espíritu de la cámara. Foliot, Djinni, Afrit y Marid, uno tras otro.
- **Invocación**: rituales para el [Invocador](summoner.md) de la red, no para la propia cámara.
- **Posesión**: los rituales que invocarían una criatura poseída dan en su lugar lo que esta suelta.
- **Contacto**: los rituales de los espíritus salvajes y ancestrales.
- **Resurrección**: también para el Invocador.
- **Ánima**: los rituales de los [círculos de ánima](ritual_infusions.md), menos las infusiones. El círculo mayor solo es un paso hacia el último.

Los niveles de las demás requieren una cámara con un espíritu lo bastante fuerte.

## Rituales

Las cámaras usan los coprocesadores de las [CPU de fabricación](crafting_cpu_multiblock.md) de la red: cada ritual ocupa uno, y todas las cámaras los
comparten. Sin ninguno, no hacen nada. Una cámara hace como máximo 2 rituales a la vez con un Foliot, 4 con un Djinni, 8 con un
Afrit y 16 con un Marid.

Un ritual dura lo mismo que en el mundo, y cuesta 1000 AE, por 2, 4 u 8 en los de un Djinni, un Afrit o un Marid.
Los sacrificios se pagan con las [almas de criaturas](mob_souls.md) guardadas en la red.

Las cámaras con un espíritu también:
- Transforman objetos en fuego espiritual, al instante, por 50 AE cada uno.
- Reparan las lámparas de minero desgastadas guardadas en la red, con el ritual de reparación de Occultism. Esto requiere un Afrit o un Marid.
- Llenan gemas de alma vacías con las almas de la red, si `ritualChamberSoulGems` está activado en la configuración.

## Tarjetas

Admite una de cada:
- **Celeridad**: los rituales son 4 veces más rápidos.
- **Epifanía**: los rituales son instantáneos.

<OptionalSection modId="occultism">
  <RecipeFor id="thaumaturgic_card_celerity" />

  <RecipeFor id="thaumaturgic_card_epiphany" />
</OptionalSection>
