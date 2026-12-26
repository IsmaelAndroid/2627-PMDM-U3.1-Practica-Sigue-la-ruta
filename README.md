# PMDM · 2.º DAM · Unidad 3.1 · Práctica: sigue la ruta

**IES Rafael Alberti · Programación Multimedia y Dispositivos Móviles · RA2**

Aquí hay tres apps pequeñas con las pantallas hechas, pero los datos no llegan de una a otra. Vas a arreglar **las mismas 5 cosas en 3 niveles**, cada vez con menos ayuda. Dura **1 hora**.

📘 **Sigue la guía: [`GUIA.pdf`](GUIA.pdf).** Teoría: <https://revilofe.github.io/section5/u03/>

| Nivel | Fichero | Qué te da el comentario | Tiempo |
|---|---|---|---|
| 🟢 Verde | `Nivel1Verde.kt` | La solución: copia, pega y mira qué cambia | 10 min |
| 🟡 Amarillo | `Nivel2Amarillo.kt` | Los pasos para hacerlo | 15 min |
| 🔴 Rojo | `Nivel3Rojo.kt` | Solo pistas: el código lo escribes tú a mano | 20 min |

Los tres están en `app/src/main/java/es/dam/rutas/`. No hay que tocar nada más.

## Los 5 conceptos

1. **Ruta**: `detalle/{id}` es la plantilla; se navega con `detalle/2`.
2. **Id que no existe**: la app lo dice, no se cierra.
3. **Deep link**: un enlace de fuera abre una pantalla concreta.
4. **Estado**: vive en el ViewModel y se cambia con una copia.
5. **Validación**: va en el ViewModel, no en el botón.

Arriba en cada pestaña, el **Comprobador** te dice cuáles tienes bien.

## Empezar

1. En esta página: **Code → Download ZIP**, y descomprímelo en una carpeta con la ruta corta (por ejemplo, `C:\PMDM`).
2. En Android Studio: **File → Open** y elige la carpeta descomprimida.
3. Espera a que termine de cargar y pulsa **Ejecutar**.

> La primera vez descarga librerías y puede tardar varios minutos. Ábrelo antes de empezar a contar la hora.

## Entrega

Un **PDF** en la tarea de Moodle, con la plantilla de siempre: [`ENTREGA.md`](ENTREGA.md). Nombre: `PMDM-U3.1-Apellido1-Nombre.pdf`.

Solo se valora **que la entregues**. Si algún punto no te sale, entrégala igual.
