---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Máquinas de Oritech
  icon: me_dock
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

Con Oritech instalado, sus máquinas pueden formar parte de la red ME. Hay dos formas: complementos detrás de un muelle, o
núcleos de máquina dentro del multibloque.

## Muelle ME y complementos

1. Coloca el <ItemLink id="me_dock" /> donde la máquina admite un complemento y haz clic derecho en la máquina para que
   detecte sus complementos.
2. Conecta un cable ME al muelle.
3. Une un complemento proveedor de patrones o de interfaz a los complementos de la máquina, o ponlo pegado al muelle.

Un muelle y todos sus complementos usan un solo canal en total. Los complementos no aceptan cables.

El <ItemLink id="me_pattern_provider_addon" /> guarda nueve patrones de procesamiento. Los ingredientes solo entran en los
huecos y en el tanque de entrada de la máquina.

El <ItemLink id="me_interface_addon" /> mantiene en la máquina los objetos y fluidos que configures. Admite tarjetas de
fabricación y difusas.

## Núcleos de máquina ME

El <ItemLink id="me_pattern_core" /> y el <ItemLink id="me_interface_core" /> sustituyen a un núcleo de máquina, con la
calidad del mejor núcleo de Oritech. Funcionan como los complementos, pero sin muelle. Con la máquina formada, conecta un
cable a cualquier lado del núcleo; cada núcleo usa un canal. Haz clic derecho en él para abrir su pantalla.

## Resultados

Los proveedores y las interfaces tienen un botón para llevar los resultados de la máquina de vuelta a la red. Viene
activado. Un proveedor lo necesita para que terminen los trabajos de fabricación, a menos que recuperes los resultados de otra
forma.

Cada pila que se mueve cuesta algo de energía de la máquina, 20 RF por defecto. Es una de las opciones `oritech` de la
configuración de AE2.
