---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Máquinas adicionales
  icon: molecular_assembler
  position: 313
categories:
- machines
---

# Máquinas adicionales

Estas máquinas vienen **desactivadas**. Para añadirlas, pon `enableExtraMachines = true` en
`config/ae2-machines-startup.toml` y reinicia el juego. El servidor y sus jugadores necesitan el mismo valor.

Todas necesitan un [canal](../ae2-mechanics/channels.md). Pagan con una reserva propia que llena la red, y
que también puede llenar la energía de otros mods.

## Mesa de encantamientos AE

Coloca un objeto o un libro, elige los encantamientos y sus niveles, y presiona la flecha. Un clic añade un nivel y un clic derecho lo
quita; con Shift, es el nivel más alto o ninguno.

*   Cada nivel añadido cuesta 8000 AE. No gasta experiencia ni lapislázuli.
*   Lo que el objeto ya tiene se conserva, y cuenta para saber qué encantamientos son compatibles.
*   La reserva guarda 256 000 AE. Lo que cuesta más se paga poco a poco, y el objeto se queda dentro hasta terminar.

## Máquina de pesca AE

Captura lo mismo que una caña de pescar, sin agua y sin desgastar la caña.

*   Trabaja cada 10 segundos, y cada captura cuesta 8000 AE. Cada <ItemLink id="speed_card" />, hasta 4, le quita 1,5 segundos y
    añade una captura.
*   Sus botones la limitan a peces, a tesoros o a objetos de mods, y pueden descartar los objetos que no se apilan.
*   Con la exportación automática activada, las capturas van a los contenedores junto a sus lados activados.

## Máquina de pociones AE

Pon tres pociones iguales y un ingrediente en las ranuras de arriba. Un lote tarda 20 segundos y cuesta 16 000 AE, sin polvo de
blaze. Cada <ItemLink id="speed_card" />, hasta 4, le quita un segundo.

*   Tres frascos de vidrio sin ingrediente se llenan de agua al instante y gratis.
*   Lo que queda de un ingrediente, como el frasco del aliento de dragón, va a la red.
*   Tiene exportación automática, como la máquina de pesca.

## Protección de contenedores AE

Funciona para el jugador que la colocó, en cualquier lugar, mientras su chunk esté cargado. Consume 64 AE por segundo.

*   **Proteger**, activado al principio, evita que rompas contenedores con más objetos que el número que elijas: 1024 al principio.
    El número puede terminar en k, M, G, T, P o E. Cuentan las dos mitades de un cofre doble.
*   **Recoger** solo funciona con Proteger desactivado. El contenido y lo que sueltan los contenedores que rompes van a la red. Si
    no caben, el contenedor no se rompe.

No detiene a otros jugadores, ni explosiones, ni máquinas.
