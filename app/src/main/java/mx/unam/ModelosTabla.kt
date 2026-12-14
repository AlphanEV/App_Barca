package mx.unam

data class EquipoTabla(
    val posicion: Int,
    val nombre: String,
    val escudoUrl: String,   // URL del escudo que entrega la API
    val escudoLocal: Int,
    val pj: Int,             // Partidos jugados
    val g: Int,              // Ganados
    val e: Int,              // Empatados
    val p: Int,              // Perdidos
    val dg: Int,             // Diferencia de goles
    val pts: Int             // Puntos
)
