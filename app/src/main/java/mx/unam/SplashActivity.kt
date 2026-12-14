package mx.unam

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Escondemos la barra superior (ActionBar) para que se vea a pantalla completa
        supportActionBar?.hide()

        // Corrutina que espera 2 segundos (2000 milisegundos)
        lifecycleScope.launch {
            delay(2000)

            // Pasamos a la pantalla principal
            val intent = Intent(this@SplashActivity, MainActivity::class.java)
            startActivity(intent)

            // Cerramos esta pantalla para que el usuario no pueda volver a ella con "Atrás"
            finish()
        }
    }
}
