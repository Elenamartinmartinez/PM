package com.example.listatareas

import android.media.Image
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.content.MediaType.Companion.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role.Companion.Image
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.listatareas.ui.theme.Mi_ProyectoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PantallaTareas()
        }
    }
}

data class Tarea(
    val id:Int,
    val titulo:String,
    val hecha: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PantallaTareas(){
    //val textos = listOf("Estudiar mucho Compose","Comprar el pan", "Otra cosa")

    val tareas = remember {
        mutableStateListOf(
            Tarea(1,"Estudiar mucho Compose"),
            Tarea(2,"Comprar el pan")
        )
    }

    var mostrarAnadir by remember { mutableStateOf(false) }

    //Para el estado del diálogo
    var textoTarea by remember { mutableStateOf("") }
    var siguienteId by remember { mutableIntStateOf(3) } //Poner una tarea más de las que tenemos, para no repetir números en las nuevas tareas

    //Obtenemos el contexto (la propia pantalla)
    val contexto = LocalContext.current

    //Para borrar tarea
    var tareaABorrar by remember { mutableStateOf<Tarea?>(null) } //el signo '?' sirve para que algo se reconozca como un objeto Tarea o null

    Mi_ProyectoTheme {
        Box(modifier = Modifier.fillMaxSize()) { //NUEVO: el Box ahora envuelve todo para que el fondo quede detrás

            Image(//Fondo para la lista
                painter = painterResource(id = R.drawable.fondosvsss),
                contentDescription = null,
                alpha = 0.4f,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = Color.Transparent, //NUEVO: el Scaffold deja ver el fondo
                topBar = {
                    TopAppBar(
                        title = {Text("Lista de tareas")},
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color.Transparent //NUEVO: la barra también es transparente
                        )
                    )},
                floatingActionButton = {
                    FloatingActionButton(
                        onClick = {mostrarAnadir = true}
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_add),
                            contentDescription = "Añadir tarea"
                        )
                    }
                }
            ) { innerPadding ->
                LazyColumn(
                    modifier = Modifier.padding(innerPadding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {//Diferentes formas de mostrar listas
                    //Lista de tareas (Son elementos separados dentro de la lista)
                    items(tareas, key = {it.id}) { tarea ->
                        FilaTareas(
                            tarea,
                            onCambiar = { marcada ->
                                val i = tareas.indexOf(tarea)
                                tareas[i] = tarea.copy(hecha = marcada)
                            },
                            onBorrar = {tareaABorrar = tarea},
                        )
                    }
                    //Lista con texto (Todo va junto, no puedes seleccionar solo un texto)
//                items(textos) { texto ->
//                    Text(texto)
//                }
                }
//            Text("Aquí ira la lista",
//                modifier = Modifier.padding(innerPadding))
            }//Fin del Scaffold

            if (mostrarAnadir){
                AlertDialog(
                    onDismissRequest = {mostrarAnadir = false},
                    title = {Text("Nueva tarea:")},
                    text = {//El texto es un campo que el usuario puede editar para escribir
                        OutlinedTextField(
                            value = textoTarea,
                            onValueChange = {textoTarea = it}, //'it' representa lo que esté escribiendo el usuario
                            label = {Text("Descripción de la tarea")},
                            singleLine = true //El usuario no puede hacer cambios de linea de esta manera
                        )
                    },
                    confirmButton = {//Botón para confirmar
                        TextButton( //Se puede usar un botón normal, pero asi se ve como se ve este botón
                            onClick = {
                                tareas.add(Tarea(siguienteId, textoTarea.trim()))
                                siguienteId++//Implementa al siguiente id
                                textoTarea = "" //NUEVO: limpia el campo para la próxima tarea
                                mostrarAnadir = false
                                Toast.makeText(contexto, "Tarea añadida", Toast.LENGTH_LONG).show()
                            }
                        ) {
                            Text("Añadir")
                        }
                    },
                    dismissButton = { //Botón para cancelar
                        TextButton(
                            onClick = {
                                textoTarea = ""
                                mostrarAnadir = false
                            }
                        ) {
                            Text("Cancelar")
                        }
                    }
                )
            }

        }//Fin del Box

    }//Fin del tema
}//Fin de la pantalla tareas

@Composable
fun FilaTareas(
    tarea: Tarea,
    onCambiar : (Boolean) -> Unit, //Unit es como el 'void' de java
    onBorrar : () -> Unit
) {
    Row (
        modifier = Modifier.padding(horizontal = 8.dp),
        verticalAlignment =  Alignment.CenterVertically
    ) {
        Checkbox(checked = tarea.hecha, onCheckedChange = onCambiar)
        Text(
            text = tarea.titulo,
            modifier = Modifier.padding(16.dp),
            textDecoration = if (tarea.hecha) TextDecoration.LineThrough else null//Si la tarea está hecha, se tacha, sino no
        )
        IconButton(onClick = onBorrar) {
            Icon(
                painter = painterResource(R.drawable.ic_delete),
                contentDescription = "Borrar tarea"
            )
        }
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TareasPreview() {
    PantallaTareas()
}