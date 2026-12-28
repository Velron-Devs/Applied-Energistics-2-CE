---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Máquinas de Oritech
  icon: pattern_provider
  position: 222
categories:
- devices
item_ids:
- ae2:me_dock
- ae2:me_pattern_provider_addon
- ae2:me_interface_addon
- ae2:me_pattern_core
- ae2:me_interface_core
---

# Máquinas de Oritech

Con Oritech instalado, sus máquinas pueden unirse a la red ME. Hay dos formas: complementos detrás de un puerto de
acoplamiento, o núcleos de máquina dentro del multibloque.

## Puerto de acoplamiento ME y complementos

1. Coloca el puerto ME en una posición de complemento de la máquina y haz clic derecho en la máquina para que detecte
   sus complementos.
2. Conecta un cable ME al puerto.
3. Une un complemento proveedor o interfaz a la estructura de complementos, o colócalo pegado al puerto.

Un puerto y todos sus complementos usan un solo canal entre todos. Los complementos no aceptan cables.

El **complemento proveedor de patrones ME** guarda nueve patrones de procesamiento. Los ingredientes solo entran en las
ranuras y el tanque de entrada de la máquina.

El **complemento interfaz ME** mantiene en la máquina los objetos y fluidos configurados. Admite tarjetas de fabricación
y difusas.

## Núcleos de máquina ME

El **núcleo de patrones ME** y el **núcleo de interfaz ME** sustituyen a un núcleo de máquina, con la calidad del mejor
núcleo de Oritech. Funcionan como los complementos sin necesitar puerto. Con la máquina formada, conecta un cable a
cualquier lado del núcleo; cada núcleo usa un canal. Haz clic derecho para abrir su pantalla.

## Resultados

Los proveedores e interfaces tienen un botón para devolver a la red los resultados de la máquina. Viene activado. Un
proveedor lo necesita, u otra forma de recuperar los resultados, para que terminen las fabricaciones.

Cada pila movida cuesta algo de energía de la máquina (20 RF por defecto). Los ajustes están en
`config/ae2-oritech-common.toml`.
