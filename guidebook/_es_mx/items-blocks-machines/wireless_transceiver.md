---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Transceptor inalámbrico
  icon: wireless_transceiver
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:wireless_transceiver
---

# El transceptor inalámbrico ME

<ItemImage id="wireless_transceiver" scale="4" />

Los transceptores inalámbricos unen partes de una misma [red](../ae2-mechanics/me-network-connections.md) sin cables.
Un transceptor es el **emisor** y todos los demás que quieras son **receptores**. Juntos actúan como un
[cable denso](cables.md#cable-denso).

## Enlazar

1. Coloca un transceptor en cada lado y conéctalos con cables.
2. Abre el primero, escribe un nombre de frecuencia, presiona Fijar y ponlo en modo emisor.
3. Abre los demás, escribe el mismo nombre y déjalos como receptores.

Con una [tarjeta de memoria](memory_card.md) es más rápido: agáchate y úsala sobre el emisor para guardar la
frecuencia, y luego úsala sobre cada receptor.

Las frecuencias pertenecen al jugador que colocó el transceptor. Los demás jugadores no pueden abrir tus
transceptores, y una frecuencia con el mismo nombre puesta por otra persona es distinta. Cada frecuencia tiene un solo
emisor.

## Canales y energía

Todos los receptores de una frecuencia comparten los canales del emisor, que transporta tantos como un
[cable denso](cables.md#cable-denso) con el modo de canales actual. Los transceptores no usan canal. Igual que con los
cables, no conectes así dos controladores distintos.

Cada transceptor consume energía, y un receptor enlazado con otra dimensión consume más. Ambos valores, y el enlace
entre dimensiones, se pueden cambiar en la configuración.

## Carga de chunks

El enlace solo existe mientras los dos extremos están cargados. Los transceptores no cargan chunks, usa un
[ancla espacial](spatial_anchor.md) para eso.

## Receta

<RecipeFor id="wireless_transceiver" />
