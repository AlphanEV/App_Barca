package mx.unam

import java.time.LocalDate

// Esto define las reglas de un partido
data class Partido(
    val fecha: LocalDate,
    val rivalNombre: String,
    val rivalIconoUrl: String,
    val esLocal: Boolean,
    val competicion: String
)

// Esto define un "recuadro" del calendario
data class DiaCalendario(
    val fecha: LocalDate,
    val esMesActual: Boolean,
    val partido: Partido? = null
)

data class MesCalendario(
    val titulo: String,             // Ejemplo: "Marzo 2026"
    val dias: List<DiaCalendario>   // La lista de los 30/31 cuadros
)
