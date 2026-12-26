package es.dam.rutas

import androidx.navigation.NavDeepLink
import androidx.navigation.navDeepLink
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/* ═══════════════════════════════════════════════════════════════════
 *  🟡 NIVEL AMARILLO · Sigue los pasos                   (15 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Las mismas 5 cosas en una tienda.
 *  Ahora no tienes la solución, sino LOS PASOS para llegar a ella.
 *  Si te atascas, mira cómo quedó el mismo número en el nivel verde.
 */

// ───────────────────────────────────────────────────────────────────
//  🟡 1 · RUTA CON ARGUMENTO
//  PASOS:
//    1. Deja detalle/ como está.
//    2. Cambia el hueco {id} por el valor de la variable: $ y su nombre.
// ───────────────────────────────────────────────────────────────────
fun amarilloRuta(id: Int): String {
    return "detalle/{id}"
}

// ───────────────────────────────────────────────────────────────────
//  🟡 2 · UN ID QUE NO EXISTE
//  PASOS:
//    1. Cambia first por la versión que devuelve null si no encuentra
//       nada: firstOrNull
//    2. Lo que hay entre las llaves se queda igual.
// ───────────────────────────────────────────────────────────────────
fun amarilloBuscar(fichas: List<Ficha>, id: Int): Ficha? {
    return fichas.first { it.id == id }
}

// ───────────────────────────────────────────────────────────────────
//  🟡 3 · DEEP LINK
//  PASOS:
//    1. Cambia emptyList() por listOf( )
//    2. Dentro de los paréntesis, escribe navDeepLink { }
//    3. Entre las llaves, escribe uriPattern = y la dirección entre
//       comillas: tienda://ficha/{id}
//    Aquí sí se escribe {id}: es la plantilla.
// ───────────────────────────────────────────────────────────────────
fun amarilloDeepLinks(): List<NavDeepLink> {
    return emptyList()
}

class AmarilloViewModel : FormularioViewModel() {

    // El patrón de siempre: privado y modificable; público y de solo lectura
    private val _estado = MutableStateFlow(Estado())
    override val estado: StateFlow<Estado> = _estado.asStateFlow()

    // ───────────────────────────────────────────────────────────────
    //  🟡 4 · ESTADO EN EL VIEWMODEL
    //  PASOS:
    //    1. Dentro de cambiar, escribe _estado.update { }
    //    2. Entre las llaves, escribe it.copy( )
    //    3. Entre los paréntesis, nombre = nombre y, tras una coma, lo mismo
    //       con numero.
    //    Pruébalo: escribe algo y gira el móvil. No se borra.
    // ───────────────────────────────────────────────────────────────
    override fun cambiar(nombre: String, numero: String) {
        // ✍️ escribe aquí tu línea
    }

    // ───────────────────────────────────────────────────────────────
    //  🟡 5 · VALIDACIÓN
    //  PASOS:
    //    1. Borra : String? = null en las dos líneas y escribe = if ( )
    //    2. En errorNombre, la condición es e.nombre.isBlank()
    //    3. En errorNumero, que e.numero.length sea distinto de 5. Se
    //       escribe !=
    //    4. Detrás de cada paréntesis, el mensaje entre comillas y, para
    //       terminar, else null
    // ───────────────────────────────────────────────────────────────
    override fun guardar(): Boolean {
        val e = _estado.value
        val errorNombre: String? = null
        val errorNumero: String? = null
        _estado.update { it.copy(errorNombre = errorNombre, errorNumero = errorNumero) }
        return errorNombre == null && errorNumero == null
    }
}
