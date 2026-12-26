package es.dam.rutas

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import kotlinx.coroutines.launch

/*
 * El mapa de la app y sus tres pantallas: inicio, detalle y nueva.
 * NO hace falta tocar este fichero, pero míralo: aquí se usa tu código.
 */
@Composable
fun PantallaApp(nivel: Nivel, aviso: SnackbarHostState) {
    val nav = rememberNavController()
    OutlinedCard(Modifier.fillMaxWidth(), colors = CardDefaults.outlinedCardColors(containerColor = Color.White)) {
        NavHost(nav, startDestination = "inicio", modifier = Modifier.fillMaxWidth().padding(12.dp)) {
            composable("inicio") { Inicio(nivel, nav) }
            composable(
                route = "detalle/{id}", // {id} es un hueco: se rellena al navegar
                arguments = listOf(navArgument("id") { type = NavType.IntType }),
                deepLinks = nivel.deepLinks(), // tu concepto 3
            ) { entrada -> Detalle(nivel, nav, entrada.arguments?.getInt("id") ?: 0) }
            composable("nueva") { Nueva(nivel, nav, aviso) }
        }
    }
}

@Composable
private fun Inicio(nivel: Nivel, nav: NavController) {
    val contexto = LocalContext.current
    var fallo by remember { mutableStateOf("") }
    fun abrir(id: Int) {
        val ruta = nivel.ruta(id) // tu concepto 1
        runCatching { nav.navigate(ruta) }.onFailure { fallo = "💥 No existe la pantalla «$ruta». La app se habría cerrado." }
    }
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(nivel.app, style = MaterialTheme.typography.titleLarge)
        nivel.fichas.forEach { ficha ->
            OutlinedButton(onClick = { abrir(ficha.id) }, Modifier.fillMaxWidth()) { Text("${ficha.id} · ${ficha.nombre}") }
        }
        OutlinedButton(onClick = { abrir(99) }, Modifier.fillMaxWidth()) { Text("99 · Una que no existe") }
        if (fallo.isNotEmpty()) Text(fallo, color = MaterialTheme.colorScheme.error)
        Button(onClick = { nav.navigate("nueva") }, Modifier.fillMaxWidth()) { Text("Nueva ficha") }
        FilledTonalButton(
            onClick = {
                // Lo mismo que si tocas un enlace en un correo o lees un QR
                val enlace = Intent(Intent.ACTION_VIEW, "${nivel.esquema}://ficha/2".toUri())
                enlace.setPackage(contexto.packageName)
                enlace.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                contexto.startActivity(enlace)
            },
            Modifier.fillMaxWidth(),
        ) { Text("Abrir desde fuera ${nivel.esquema}://ficha/2") }
    }
}

@Composable
private fun Detalle(nivel: Nivel, nav: NavController, id: Int) {
    val busqueda = remember { runCatching { nivel.buscar(nivel.fichas, id) } } // tu concepto 2
    val ficha = busqueda.getOrNull()
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text("Detalle", style = MaterialTheme.typography.titleLarge)
        Text("Argumento recibido: id = $id")
        when {
            busqueda.isFailure -> Text("💥 La app se habría cerrado: la ficha $id no existe.", color = MaterialTheme.colorScheme.error)
            ficha == null -> Text("No existe la ficha $id")
            else -> Text("${ficha.nombre} · ${nivel.campoNumero}: ${ficha.numero}", style = MaterialTheme.typography.titleMedium)
        }
        Text("Pila: ${nav.previousBackStackEntry?.destination?.route} > ${nav.currentDestination?.route}",
            style = MaterialTheme.typography.bodySmall)
        Button(onClick = { nav.popBackStack() }) { Text("Volver") }
    }
}

@Composable
private fun Nueva(nivel: Nivel, nav: NavController, aviso: SnackbarHostState) {
    val vm = viewModel { nivel.crearViewModel() } // tus conceptos 4 y 5
    val estado by vm.estado.collectAsState()
    val alcance = rememberCoroutineScope()
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text("Nueva ficha", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(
            value = estado.nombre,
            onValueChange = { vm.cambiar(it, estado.numero) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text(nivel.campoNombre) },
            singleLine = true,
            isError = estado.errorNombre != null,
            supportingText = { estado.errorNombre?.let { Text(it) } },
        )
        OutlinedTextField(
            value = estado.numero,
            onValueChange = { vm.cambiar(estado.nombre, it) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text(nivel.campoNumero) },
            singleLine = true,
            isError = estado.errorNumero != null,
            supportingText = { estado.errorNumero?.let { Text(it) } },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {
                if (vm.guardar()) alcance.launch { aviso.showSnackbar("Datos correctos: «${estado.nombre}»") }
            }) { Text("Guardar") }
            OutlinedButton(onClick = { nav.popBackStack() }) { Text("Volver") }
        }
    }
}
