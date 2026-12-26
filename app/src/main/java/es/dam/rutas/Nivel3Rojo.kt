package es.dam.rutas

import androidx.navigation.NavDeepLink
import androidx.navigation.navDeepLink
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/* ═══════════════════════════════════════════════════════════════════
 *  🔴 NIVEL ROJO · Escríbelo tú                          (20 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Las mismas 5 cosas en una lista de películas. Ahora solo tienes PISTAS.
 *
 *  ✍️ Escribe el código a mano, letra a letra: sin copiar y pegar.
 *  Donde pone «borra esta línea», bórrala entera y escribe la tuya.
 */

// ───────────────────────────────────────────────────────────────────
//  🔴 1 · RUTA CON ARGUMENTO
//  💡 PISTA: con el id 2 tiene que salir detalle/2.
//  💡 PISTA: ¿cómo se mete una variable dentro de un texto?
// ───────────────────────────────────────────────────────────────────
fun rojoRuta(id: Int): String {
    return "detalle/{id}" // ✍️ borra esta línea
}

// ───────────────────────────────────────────────────────────────────
//  🔴 2 · UN ID QUE NO EXISTE
//  💡 PISTA: busca la ficha que tiene ese id. Si no está, null.
//  💡 PISTA: es una sola función de las listas, con una condición.
// ───────────────────────────────────────────────────────────────────
fun rojoBuscar(fichas: List<Ficha>, id: Int): Ficha? {
    return fichas[id - 1] // ✍️ borra esta línea
}

// ───────────────────────────────────────────────────────────────────
//  🔴 3 · DEEP LINK
//  La dirección es cine://ficha/ y detrás el hueco del id.
//  💡 PISTA: se devuelve una lista con un navDeepLink.
//  💡 PISTA: dentro de sus llaves se rellena uriPattern.
// ───────────────────────────────────────────────────────────────────
fun rojoDeepLinks(): List<NavDeepLink> {
    return emptyList() // ✍️ borra esta línea
}

class RojoViewModel : FormularioViewModel() {

    // El patrón de siempre: privado y modificable; público y de solo lectura
    private val _estado = MutableStateFlow(Estado())
    override val estado: StateFlow<Estado> = _estado.asStateFlow()

    // ───────────────────────────────────────────────────────────────
    //  🔴 4 · ESTADO EN EL VIEWMODEL
    //  💡 PISTA: es una línea: se actualiza _estado con una copia.
    //  💡 PISTA: la copia cambia dos cosas: el nombre y el número.
    // ───────────────────────────────────────────────────────────────
    override fun cambiar(nombre: String, numero: String) {
        // ✍️ escribe aquí tu línea
    }

    // ───────────────────────────────────────────────────────────────
    //  🔴 5 · VALIDACIÓN
    //  Reglas: la película no puede estar vacía y el año tiene 4 cifras.
    //  💡 PISTA: cada línea es un if con su else: o el mensaje, o null.
    //  💡 PISTA: isBlank() dice si está vacío; length, cuántas letras tiene.
    // ───────────────────────────────────────────────────────────────
    override fun guardar(): Boolean {
        val e = _estado.value
        val errorNombre: String? = null // ✍️ borra esta línea
        val errorNumero: String? = null // ✍️ borra esta línea
        _estado.update { it.copy(errorNombre = errorNombre, errorNumero = errorNumero) }
        return errorNombre == null && errorNumero == null
    }
}
