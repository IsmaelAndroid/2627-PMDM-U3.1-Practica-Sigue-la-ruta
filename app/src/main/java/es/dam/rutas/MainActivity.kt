package es.dam.rutas

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
 * Las tres pestañas de la práctica. NO hace falta tocar este fichero.
 * Tu trabajo está en Nivel1Verde.kt, Nivel2Amarillo.kt y Nivel3Rojo.kt.
 */
private val niveles = listOf(
    Nivel(
        "🟢 Verde", "Agenda", "agenda", "Nombre", "Teléfono", 9,
        listOf(Ficha(1, "Ana López", "956111222"), Ficha(2, "Nerea Ruiz", "956123456"), Ficha(3, "Hugo Díaz", "956333444")),
        ::verdeRuta, ::verdeBuscar, ::verdeDeepLinks, ::VerdeViewModel,
    ),
    Nivel(
        "🟡 Amarillo", "Tienda", "tienda", "Producto", "Código", 5,
        listOf(Ficha(1, "Teclado", "10234"), Ficha(2, "Ratón", "10567"), Ficha(3, "Monitor", "20110")),
        ::amarilloRuta, ::amarilloBuscar, ::amarilloDeepLinks, ::AmarilloViewModel,
    ),
    Nivel(
        "🔴 Rojo", "Cine", "cine", "Película", "Año", 4,
        listOf(Ficha(1, "Metrópolis", "1927"), Ficha(2, "Tiempos modernos", "1936"), Ficha(3, "Casablanca", "1942")),
        ::rojoRuta, ::rojoBuscar, ::rojoDeepLinks, ::RojoViewModel,
    ),
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Si la app se abre con un enlace, se elige la pestaña de ese enlace
        val inicial = niveles.indexOfFirst { it.esquema == intent.data?.scheme }.coerceAtLeast(0)
        setContent { MaterialTheme { AppRutas(inicial, olvidarEnlace = { intent = Intent() }) } }
    }
}

@Composable
fun AppRutas(inicial: Int, olvidarEnlace: () -> Unit) {
    var elegido by rememberSaveable { mutableIntStateOf(inicial) }
    val aviso = remember { SnackbarHostState() }
    Scaffold(snackbarHost = { SnackbarHost(aviso) }) { relleno ->
        Column(Modifier.padding(relleno)) {
            PrimaryTabRow(selectedTabIndex = elegido) {
                niveles.forEachIndexed { i, nivel ->
                    Tab(selected = elegido == i, onClick = { olvidarEnlace(); elegido = i }, text = { Text(nivel.nombre) })
                }
            }
            key(elegido) {
                Column(
                    Modifier.verticalScroll(rememberScrollState()).padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Comprobador(niveles[elegido])
                    PantallaApp(niveles[elegido], aviso)
                }
            }
        }
    }
}
