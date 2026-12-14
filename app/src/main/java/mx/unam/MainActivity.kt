package mx.unam

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import mx.unam.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // 1. Creamos las pantallas UNA sola vez y las guardamos en memoria
    private val homeFragment = HomeFragment()
    private val calendarFragment = CalendarFragment()

    // Llevamos el control de cuál está visible
    private var fragmentoActivo: Fragment = homeFragment

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (BuildConfig.API_KEY.isBlank()) {
            Toast.makeText(
                this,
                "Falta FOOTBALL_API_KEY en local.properties",
                Toast.LENGTH_LONG
            ).show()
        }

        // 2. Agregamos las pantallas al contenedor, pero ocultamos la de Calendario
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .add(R.id.fragment_container, calendarFragment, "calendar").hide(calendarFragment)
                .add(R.id.fragment_container, homeFragment, "home")
                .commit()
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            supportFragmentManager.popBackStack(
                null,
                androidx.fragment.app.FragmentManager.POP_BACK_STACK_INCLUSIVE
            )
            when (item.itemId) {
                R.id.nav_home -> { cambiarFragmento(homeFragment); true }
                R.id.nav_calendar -> { cambiarFragmento(calendarFragment); true }
                else -> false
            }
        }
    }

    // 3. En lugar de .replace(), usamos .hide() y .show()
    private fun cambiarFragmento(fragmentoNuevo: Fragment) {
        if (fragmentoNuevo != fragmentoActivo) {
            supportFragmentManager.beginTransaction()
                .setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out)
                .hide(fragmentoActivo)   // Oculta la actual sin destruirla
                .show(fragmentoNuevo)    // Muestra la nueva tal cual la dejaste
                .commit()
            fragmentoActivo = fragmentoNuevo
        }
    }
}
