package com.example.MovieApp

import com.google.gson.annotations.SerializedName
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

// 1. Molde de la respuesta completa de TMDB
data class TmdbRespuesta(
    val results: List<PeliculaTmdb>
)

// 2. Molde de cada película que viene en el JSON
data class PeliculaTmdb(
    val id: Int,
    @SerializedName("title") val titulo: String,
    @SerializedName("overview") val sinopsis: String,
    @SerializedName("release_date") val fechaEstreno: String?,
    @SerializedName("vote_average") val puntuacion: Float,
    @SerializedName("poster_path") val posterPath: String?
) {
    // Helper rápido para sacar la URL completa del póster
    fun getPosterUrl(): String? {
        return posterPath?.let { "https://image.tmdb.org/t/p/w500$it" }
    }
}

// 3. Interfaz que define los endpoints que queremos consultar
interface TmdbService {
    @GET("movie/popular")
    suspend fun obtenerPopulares(
        @Query("api_key") apiKey: String,
        @Query("language") idioma: String = "es-ES"
    ): TmdbRespuesta
}

// 4. Objeto singleton para crear la conexión de Retrofit
object RetrofitClient {
    private const val BASE_URL = "https://api.themoviedb.org/3/"

    val service: TmdbService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TmdbService::class.java)
    }
}