package es.dam.rutas

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
 * Prueba tu código y dice qué está bien.
 * NO hace falta tocar este fichero.
 */

private data class Resultado(val nombre: String, val bien: Boolean, val detalle: String)

private fun revisarBuscar(nivel: Nivel): Resultado {
    val nombre = "2 · Id que no existe"
    val encuentra = nivel.fichas.all { f -> runCatching { nivel.buscar(nivel.fichas, f.id) }.getOrNull() == f }
    val perdida = runCatching { nivel.buscar(nivel.fichas, 99) }
    return when {
        !encuentra -> Resultado(nombre, false, "no encuentra las fichas que sí existen")
        perdida.isFailure -> Resultado(nombre, false, "con el id 99 la app se cierra")
        else -> Resultado(nombre, perdida.getOrNull() == null, "con el id 99 tiene que devolver null")
    }
}

private fun revisarValidacion(nivel: Nivel): Resultado {
    val nombre = "5 · Validación"
    val bueno = "1".repeat(nivel.cifras)
    val vm = nivel.crearViewModel()

    val guardaVacio = vm.guardar()
    val vacio = vm.estado.value
    vm.cambiar("Prueba", bueno)
    if (vm.estado.value.nombre != "Prueba") return Resultado(nombre, false, "arregla antes el 4")
    val guardaBueno = vm.guardar()
    val limpio = vm.estado.value
    vm.cambiar("Prueba", bueno.drop(1))
    val guardaCorto = vm.guardar()

    return Resultado(
        nombre,
        !guardaVacio && vacio.errorNombre != null && vacio.errorNumero != null &&
            guardaBueno && limpio.errorNombre == null && limpio.errorNumero == null && !guardaCorto,
        when {
            vacio.errorNombre == null -> "deja guardar sin nombre"
            vacio.errorNumero == null || guardaCorto -> "deja guardar un número que no tiene ${nivel.cifras} cifras"
            else -> "da error con datos que están bien"
        },
    )
}

private fun revisar(nivel: Nivel): List<Resultado> {
    val vm = nivel.crearViewModel()
    vm.cambiar("Prueba", "123")
    val estado = vm.estado.value
    val direccion = "${nivel.esquema}://ficha/{id}"
    return listOf(
        Resultado("1 · Ruta", listOf(1, 2, 7).all { nivel.ruta(it) == "detalle/$it" },
            "con el id 2 tiene que dar detalle/2 y da ${nivel.ruta(2)}"),
        revisarBuscar(nivel),
        Resultado("3 · Deep link", nivel.deepLinks().any { it.uriPattern == direccion }, "falta la dirección $direccion"),
        Resultado("4 · Estado", estado.nombre == "Prueba" && estado.numero == "123", "lo que se escribe no llega al estado"),
        revisarValidacion(nivel),
    )
}

@Composable
fun Comprobador(nivel: Nivel) {
    val resultados = remember { revisar(nivel) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text("Comprobador: ${resultados.count { it.bien }} de 5", style = MaterialTheme.typography.titleMedium)
            resultados.forEach {
                Text((if (it.bien) "✅ " else "❌ ") + it.nombre)
                if (!it.bien) Text(it.detalle, Modifier.padding(start = 26.dp), style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
