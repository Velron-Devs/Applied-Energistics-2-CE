# Applied Energistics CE: lo último que hicimos

Rama `Neo/1.21.1`, Minecraft 1.21.1 con NeoForge. Subido a GitHub como versión 21.1.0.

## Arreglado en esta tanda

- **Pestaña creativa:** el mod y todos sus compats van en una sola pestaña. Las fachadas siguen aparte.
- **Discos en la pestaña:** agrupados por tipo y, dentro de cada tipo, carcasa, componentes, normales, sin tipos y portátiles, de menor a mayor.
- **Cables Super, Hyper y Ultra densos:** ahora muestran los canales en uso.
- **Terminal de codificación:** el botón de subir patrón ya no tapa al de codificar.
- **Ajustes de la terminal:** pantalla más ancha y filas separadas para que no se monten los textos en español.
- **Jade:** agregados los nombres que faltaban de la integración con Oritech.
- **Formato de versión:** cambió de 20.0.0 a 21.1.x, siguiendo a Minecraft 1.21.1.
- **Changelog:** lo de 20.0.0 se unió a la sección 21.1.0, como primera versión de Applied Energistics CE.

## Lo nuevo que trae la versión

- Niveles nuevos de ensambladores, proveedores de patrones y condensadores.
- Cables densos de 100, 180 y 400 canales, e inteligentes de 16, 32 y 64.
- Discos infinitos de materiales, aviso de almacenamiento casi lleno y transceptor inalámbrico.
- Subida de patrones, reposición de patrones en blanco y tarjeta de alimentación.
- ME Spawner, cámaras de cultivo, multiplicador de cristales y máquinas extra (desactivadas por defecto).
- Compats: Mekanism, Botania, Occultism, Create, Oritech, Astral Sorcery, Draconic Evolution, Re:Avaritia, Extended Crafting y conectores de almacenamiento.

El detalle completo para jugadores está en `CHANGELOG.md`.

## Para probarlo

- `./gradlew runClient` abre el juego normal.
- `./gradlew runClient -Pruntime_compats=true` lo abre con los mods opcionales.
- Añadiendo `"-Pquickplay=Nombre del mundo"` entra directo a ese mundo.

## Pendiente

- Texturas propias para los discos nuevos: los de más de 256k se ven igual que el de 256k, y los de energía, experiencia, source, maná y sangre usan el dibujo de los de fluidos.
- La pestaña todavía se llama "Applied Energistics 2".
- Oritech: el complemento se conecta a través del puerto de acoplamiento ME, no por cable directo.
