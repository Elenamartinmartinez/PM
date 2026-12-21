package com.example.seccion_2_6_navegacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.seccion_2_6_navegacion.ui.theme.Mi_ProyectoTheme
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

class MainActivityNavegacion : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavegacion()
        }
    }
} // Fin de MainActivityNavegacion

@Serializable
data object Inicio : NavKey
@Serializable
data class Mensaje(val texto: String) : NavKey
@Serializable
data object Acerca : NavKey


//Navegación entre pantallas
@Composable
fun AppNavegacion() {
    // Pila de pantallas: empieza solo con Inicio. Se ve la de arriba.
    val pilaPantallas = rememberNavBackStack(Inicio)

    // Volver: quitamos la pantalla de arriba (la primera no se quita nunca)
    fun volver() {
        if (pilaPantallas.size > 1) {
            pilaPantallas.removeLastOrNull()
        }
    }

    Mi_ProyectoTheme {
        NavDisplay(
            backStack = pilaPantallas,
            onBack = { volver() },
            entryProvider = entryProvider {
                // Clave Inicio -> PantallaInicio
                entry<Inicio> {
                    PantallaInicio(
                        onVerTexto = { texto ->
                            pilaPantallas.add(Mensaje(texto))
                        }
                    )
                }

                // Clave Mensaje -> PantallaMensaje
                entry<Mensaje> { elementoPila ->
                    PantallaMensaje(
                        texto = elementoPila.texto,
                        onVolver = { volver() },
                        onAcerca = { pilaPantallas.add(Acerca) }
                    )
                }

                // Clave Acerca -> PantallaAcerca
                entry<Acerca> {
                    PantallaAcerca(
                        onVolver = { volver() }
                    )
                }
            }
        )
    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaInicio(onVerTexto : (String) -> Unit) {
    var texto by rememberSaveable { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar( //Título de la pantalla
                title = { Text("Navegación de Elena") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White,
                    )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = texto,
                onValueChange = { texto = it },
                label = { Text("Escribe un mensaje") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Button(onClick = {onVerTexto(texto)}) { //Botón a la siguiente pantalla
                Text("Ver mi texto")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaInicioPreview() {
    Mi_ProyectoTheme {
        PantallaInicio(
            onVerTexto = { }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaMensaje(
    texto : String,
    onVolver : () -> Unit,
    onAcerca : () -> Unit
) {
    Scaffold(
        topBar = { //Título de la pantalla
            TopAppBar(
                title = { Text("Tu mensaje")},
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            painter = painterResource(R.drawable.ic_atras),
                            contentDescription = "Atrás"

                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Has escrito: $texto") //Muestra el texto escrito en 'PantallaInicio'
            Button(onClick = onAcerca) { //Botón a la siguiente pantalla
                Text("Acerca de")
            }
            Button(onClick = onVolver) { //Botón a la siguiente pantalla
                Text("Atrás")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaMensajePreview() {
    Mi_ProyectoTheme {
        PantallaMensaje(
            texto = "Hola",
            onVolver = {},
            onAcerca = {}
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaAcerca(onVolver: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Acerca de Elena") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            painter = painterResource(
                                R.drawable.ic_atras
                            ),
                            contentDescription = "Atrás"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(onClick = onVolver) {
                Text("Atrás")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaAcercaPreview() {
    Mi_ProyectoTheme {
        PantallaAcerca(onVolver = {})
    }
}