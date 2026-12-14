package mx.unam

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class TablaTabFragment : Fragment() {

    private lateinit var rvTabla: RecyclerView

    // El token viene de local.properties (ver README)
    private val MI_API_KEY = BuildConfig.API_KEY

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_tabla_tab, container, false)

        rvTabla = view.findViewById(R.id.rv_tabla_posiciones)
        rvTabla.layoutManager = LinearLayoutManager(requireContext())

        // Mientras carga el internet, mostramos la tabla vacía
        rvTabla.adapter = TablaAdapter(emptyList())

        descargarTablaReal()

        return view
    }

    private fun descargarTablaReal() {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.football-data.org/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(FootballApiService::class.java)

        // Usamos una corrutina para no trabar la pantalla mientras descarga
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val respuesta = api.obtenerTablaLaLiga(MI_API_KEY)
                val tablaGeneral = respuesta.standings.find { it.type == "TOTAL" }?.table ?: emptyList()

                // Convertimos el molde de internet a NUESTRO molde
                val listaEquipos = tablaGeneral.map { item ->
                    EquipoTabla(
                        posicion = item.position,
                        nombre = item.team.name,
                        escudoUrl = item.team.crest,
                        escudoLocal = R.drawable.escudo,
                        pj = item.playedGames,
                        g = item.won,
                        e = item.draw,
                        p = item.lost,
                        dg = item.goalDifference,
                        pts = item.points
                    )
                }

                // Regresamos a la pantalla principal para dibujar los datos
                withContext(Dispatchers.Main) {
                    rvTabla.adapter = TablaAdapter(listaEquipos)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Log.e("API_ERROR", "Error al descargar: ${e.message}")
                    context?.let {
                        Toast.makeText(it, "Error al cargar la tabla de internet", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
}
