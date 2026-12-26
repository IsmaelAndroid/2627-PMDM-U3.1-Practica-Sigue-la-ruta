package es.dam.rutas

import androidx.lifecycle.ViewModel
import androidx.navigation.NavDeepLink
import kotlinx.coroutines.flow.StateFlow

/*
 * Piezas comunes a los tres niveles. NO hace falta tocar este fichero.
 */

/** Una ficha de la lista. */
data class Ficha(val id: Int, val nombre: String, val numero: String)

/** Todo lo que pinta el formulario. Un error null significa «sin error». */
data class Estado(
    val nombre: String = "",
    val numero: String = "",
    val errorNombre: String? = null,
    val errorNumero: String? = null,
)

/** Lo que tiene que saber hacer el ViewModel de cada nivel. */
abstract class FormularioViewModel : ViewModel() {
    abstract val estado: StateFlow<Estado>
    abstract fun cambiar(nombre: String, numero: String)
    abstract fun guardar(): Boolean
}

/** Un nivel de la práctica: una app pequeña y las cinco cosas que escribes tú. */
class Nivel(
    val nombre: String,
    val app: String,
    val esquema: String,
    val campoNombre: String,
    val campoNumero: String,
    val cifras: Int,
    val fichas: List<Ficha>,
    val ruta: (id: Int) -> String,
    val buscar: (fichas: List<Ficha>, id: Int) -> Ficha?,
    val deepLinks: () -> List<NavDeepLink>,
    val crearViewModel: () -> FormularioViewModel,
)
