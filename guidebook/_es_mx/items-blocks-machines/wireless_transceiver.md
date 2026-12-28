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

<BlockImage id="wireless_transceiver" scale="4" />

Los transceptores inalámbricos unen partes de una misma [red](../ae2-mechanics/me-network-connections.md) sin cables. Uno de ellos
es el **emisor** y los demás, tantos como se quiera, son **receptores**. Juntos actúan como un [cable denso](cables.md#cable-denso).

## Enlazar

1. Coloque un transceptor en cada lado y conéctelo a la red con cables.
2. Abra el primero, escriba un nombre de frecuencia, presione *Fijar* y póngalo en modo emisor.
3. Abra los demás, escriba el mismo nombre y déjelos como receptores.

Con una <ItemLink id="memory_card" /> es más rápido: haga Shift + clic derecho en el emisor para copiar la frecuencia y luego clic
derecho en cada receptor.

Las frecuencias pertenecen al jugador que colocó el transceptor. Los demás jugadores no pueden abrir sus transceptores, y el mismo
nombre usado por otra persona es otra frecuencia. Cada frecuencia tiene un solo emisor: el segundo muestra un aviso y no se usa.

## Canales y energía

Todos los receptores de una frecuencia comparten los canales del emisor, que son tantos como los de un cable denso. Los
transceptores no usan ningún canal. Igual que con los cables, no una dos controladores de esta forma.

Cada transceptor consume energía, y un receptor consume más si su emisor está en otra dimensión. En la configuración común están las
opciones `wirelessTransceiverPowerDrain`, `wirelessTransceiverCrossDimensionDrain` y `wirelessTransceiverCrossDimension`, que
permite o no los enlaces entre dimensiones.

## Carga de chunks

El enlace solo existe mientras los dos extremos están cargados. Los transceptores no cargan chunks: use un
<ItemLink id="spatial_anchor" /> para eso.

## Receta

<RecipeFor id="wireless_transceiver" />
