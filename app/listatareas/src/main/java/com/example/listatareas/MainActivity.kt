package com.example.listatareas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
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

    Mi_ProyectoTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = { TopAppBar(title = {Text("Lista de tareas")}) },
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
                    FilaTareas(tarea)
                }
                //Lista con texto (Todo va junto, no puedes seleccionar solo un texto)
//                items(textos) { texto ->
//                    Text(texto)
//                }
            }
//            Text("Aquí ira la lista",
//                modifier = Modifier.padding(innerPadding))
        }
    }
}

@Composable
fun FilaTareas(tarea: Tarea) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = tarea.titulo,
            modifier = Modifier.padding(16.dp)
        )
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TareasPreview() {
    PantallaTareas()
}