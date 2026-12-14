package mx.unam

import retrofit2.http.GET
import retrofit2.http.Header

interface FootballApiService {

    @GET("v4/competitions/2014/standings")
    suspend fun obtenerTablaLaLiga(
        @Header("X-Auth-Token") apiKey: String
    ): RespuestaTablaApi

    // Para obtener los partidos del Barcelona (ID 81)
    @GET("v4/teams/81/matches")
    suspend fun obtenerPartidosBarcelona(@Header("X-Auth-Token") apiKey: String): RespuestaPartidosApi

    // Para leer nuestro propio JSON desde GitHub (el repositorio debe ser público)
    @GET("AlphanEV/Assets-app-barca-main/main/plantilla.json")
    suspend fun obtenerMiPlantillaPropia(): List<JugadorGitHub>
}
