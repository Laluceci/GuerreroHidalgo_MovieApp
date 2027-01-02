package com.example.MovieApp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .statusBarsPadding(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PantallaPopulares()
                }
            }
        }
    }
}

@Composable
fun PantallaPopulares() {
    // Estados: lista de películas y mensaje de error/carga
    var peliculas by remember { mutableStateOf<List<PeliculaTmdb>>(emptyList()) }
    var mensajeEstado by remember { mutableStateOf("Cargando películas...") }


    val apiKey = "77be4759cee78c9fbf622fe4d18d61d6"

    // Se ejecuta una sola vez al abrir la pantalla
    LaunchedEffect(Unit) {
        try {
            val respuesta = RetrofitClient.service.obtenerPopulares(apiKey = apiKey)
            peliculas = respuesta.results
            mensajeEstado = ""
        } catch (e: Exception) {
            mensajeEstado = "Error al cargar: ${e.message}"
        }
    }

    if (mensajeEstado.isNotEmpty()) {
        Text(text = mensajeEstado, modifier = Modifier.padding(16.dp))
    } else {
        // Lista eficiente con scroll vertical
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(peliculas) { peli ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Imagen cargada desde internet con Coil
                    AsyncImage(
                        model = peli.getPosterUrl(),
                        contentDescription = "Póster de ${peli.titulo}",
                        modifier = Modifier
                            .width(90.dp)
                            .height(135.dp),
                        contentScale = ContentScale.Crop
                    )

                    Column {
                        Text("Título: ${peli.titulo}")
                        Text("Estreno: ${peli.fechaEstreno ?: "Desconocida"}")
                        Text("Nota: ${peli.puntuacion}")
                        Text("Sinopsis: ${peli.sinopsis}", maxLines = 3)
                    }
                }
            }
        }
    }
}