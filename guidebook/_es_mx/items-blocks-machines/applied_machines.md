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

Estas máquinas vienen **desactivadas**. Para activarlas, pon `enableExtraMachines = true` en
`config/ae2-machines-startup.toml` y reinicia el juego. El servidor y sus jugadores necesitan el mismo valor.

Todas las máquinas de red necesitan un canal. Las que tienen reserva propia también aceptan FE por cable.

## Mesa de encantamientos AE

Coloca un objeto o un libro, elige encantamientos y niveles, y confirma. Cada nivel añadido cuesta 8000 AE; no gasta
experiencia ni lapislázuli. Los encantamientos existentes se conservan. La reserva guarda 256 000 AE y los trabajos
grandes se pagan en varias recargas.

## Máquina de pesca AE

Coloca una caña de pescar, que no se desgasta. Un ciclo dura 200 ticks y cada captura cuesta 8000 AE. No necesita agua.
Cada tarjeta de velocidad (hasta cuatro) quita 30 ticks y añade una captura. Los botones limitan las capturas a peces,
tesoros u objetos de mods, y pueden bloquear objetos no apilables. Las capturas se pueden exportar automáticamente por las
caras elegidas.

## Máquina de pociones AE

Pon tres pociones idénticas y un ingrediente en las ranuras superiores. Un lote tarda 20 segundos y cuesta 16 000 AE;
cada tarjeta de velocidad (hasta cuatro) quita un segundo. No necesita polvo de blaze como combustible. Tres botellas de
cristal sin ingrediente se llenan de agua gratis.

## Protección de contenedores AE

Funciona para el jugador que la colocó mientras su chunk esté cargado. Consume 64 AE por segundo.

- **Proteger** (activado al colocarla) impide romper contenedores con más objetos que el umbral.
- **AE** con Proteger desactivado envía el contenido y los drops de los contenedores que rompas a las celdas de
  almacenamiento básicas de la red. Si no cabe todo, el contenedor no se rompe.

El umbral admite los sufijos k, m, g, t y e.

## Grabadoras paralelas

La Grabadora x8 y la x64 funcionan como la <ItemLink id="inscriber" />, pero terminan hasta 8 o 64 operaciones a la vez
con el tiempo y la energía de una. El lote se limita a lo que quepa en la ranura de salida. Aceptan las mismas tarjetas
de velocidad.
