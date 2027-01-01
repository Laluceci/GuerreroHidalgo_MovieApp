package com.example.MovieApp

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun FichaPelicula(pelicula: Pelicula){
    Column() {
        Text("Titulo: ${pelicula.nombre}")
        Text("Titulo: ${pelicula.anioPublicacion}")
        Text("Titulo: ${pelicula.director}")
        Text("Titulo: ${pelicula.puntuacion}")
        Text("Titulo: ${pelicula.sinopsis}")
    }
}
@Preview(showBackground = true)
@Composable
fun MostrarPelicula() {
    val peliPrueba = Pelicula(
        nombre = "Interstellar",
        anioPublicacion = 2014,
        director = "Christopher Nolan",
        puntuacion = 8.6f,
        sinopsis = "Un grupo de exploradores viaja a través de un agujero de gusano."
    )
    FichaPelicula(pelicula = peliPrueba)
}