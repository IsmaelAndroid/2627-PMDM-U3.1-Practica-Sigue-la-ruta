package es.dam.rutas

import androidx.navigation.NavDeepLink
import androidx.navigation.navDeepLink
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/* ═══════════════════════════════════════════════════════════════════
 *  🟢 NIVEL VERDE · Copia, pega y mira qué cambia        (10 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Una agenda con tres pantallas: inicio, detalle y nueva ficha.
 *  Están hechas, pero los datos no llegan. Hay que arreglar 5 cosas.
 *
 *    1. Lee qué falla y ejecuta la app para verlo.
 *    2. Copia el código de la SOLUCIÓN (sin las barras //).
 *    3. Pégalo donde te dice, ejecuta y mira el Comprobador.
 */

// ───────────────────────────────────────────────────────────────────
//  🟢 1 · RUTA CON ARGUMENTO
//  QUÉ FALLA: pulses la ficha que pulses, no se abre el detalle.
//  LA REGLA:  detalle/{id} es la plantilla, con un hueco. Para navegar,
//             el hueco se rellena: detalle/2.
//
//  ✅ SOLUCIÓN · cambia la línea del return por esta:
//
//    return "detalle/$id"
//
//  $id mete dentro del texto el valor de la variable.
// ───────────────────────────────────────────────────────────────────
fun verdeRuta(id: Int): String {
    return "detalle/{id}"
}

// ───────────────────────────────────────────────────────────────────
//  🟢 2 · UN ID QUE NO EXISTE
//  QUÉ FALLA: con la ficha 99, la app se cerraría.
//  LA REGLA:  el id puede venir de fuera y ser cualquiera. Si no hay
//             ficha, se devuelve null y la pantalla lo dice.
//
//  ✅ SOLUCIÓN · cambia la línea del return por esta:
//
//    return fichas.firstOrNull { it.id == id }
//
//  first se rompe si no encuentra nada; firstOrNull devuelve null.
// ───────────────────────────────────────────────────────────────────
fun verdeBuscar(fichas: List<Ficha>, id: Int): Ficha? {
    return fichas.first { it.id == id }
}

// ───────────────────────────────────────────────────────────────────
//  🟢 3 · DEEP LINK (abrir la app desde fuera)
//  QUÉ FALLA: el enlace agenda://ficha/2 abre la app, pero se queda en
//             la lista.
//  LA REGLA:  hacen falta dos declaraciones: el intent-filter del
//             Manifest (ya está) y el navDeepLink, que dice a qué
//             pantalla ir.
//
//  ✅ SOLUCIÓN · cambia la línea del return por esta:
//
//    return listOf(navDeepLink { uriPattern = "agenda://ficha/{id}" })
// ───────────────────────────────────────────────────────────────────
fun verdeDeepLinks(): List<NavDeepLink> {
    return emptyList()
}

class VerdeViewModel : FormularioViewModel() {

    // El patrón de siempre: privado y modificable; público y de solo lectura
    private val _estado = MutableStateFlow(Estado())
    override val estado: StateFlow<Estado> = _estado.asStateFlow()

    // ───────────────────────────────────────────────────────────────
    //  🟢 4 · ESTADO EN EL VIEWMODEL
    //  QUÉ FALLA: escribes en «Nueva ficha» y no sale nada.
    //  LA REGLA:  el estado no se cambia a mano: se hace una copia nueva
    //             con update y copy. Así la pantalla se entera.
    //
    //  ✅ SOLUCIÓN · pega esta línea dentro de cambiar:
    //
    //    _estado.update { it.copy(nombre = nombre, numero = numero) }
    //
    //  Después escribe algo y gira el móvil: el texto sigue ahí, porque
    //  el ViewModel no se destruye al girar.
    // ───────────────────────────────────────────────────────────────
    override fun cambiar(nombre: String, numero: String) {
        // pega aquí la línea
    }

    // ───────────────────────────────────────────────────────────────
    //  🟢 5 · VALIDACIÓN
    //  QUÉ FALLA: deja guardar la ficha vacía.
    //  LA REGLA:  se valida en el ViewModel, no en el botón. Se miran todas
    //             las reglas a la vez, y null significa «sin error».
    //
    //  ✅ SOLUCIÓN · cambia las dos líneas de los errores por estas:
    //
    //    val errorNombre = if (e.nombre.isBlank()) "Escribe el nombre" else null
    //    val errorNumero = if (e.numero.length != 9) "Tiene que tener 9 cifras" else null
    // ───────────────────────────────────────────────────────────────
    override fun guardar(): Boolean {
        val e = _estado.value
        val errorNombre: String? = null
        val errorNumero: String? = null
        _estado.update { it.copy(errorNombre = errorNombre, errorNumero = errorNumero) }
        return errorNombre == null && errorNumero == null
    }
}
