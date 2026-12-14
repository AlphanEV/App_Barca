package mx.unam

import android.animation.ObjectAnimator
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.animation.LinearInterpolator
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import androidx.appcompat.app.AppCompatActivity

class StoryActivity : AppCompatActivity() {

    private var imagesArray = intArrayOf()
    private var currentIndex = 0
    private lateinit var storyImageView: ImageView
    private lateinit var progressContainer: LinearLayout

    private val handler = Handler(Looper.getMainLooper())
    private var runnable: Runnable? = null
    private val tiempoPorHistoria = 5000L // 5 segundos

    // Controla la animación de la barra de progreso
    private var animacionProgreso: ObjectAnimator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_story)

        storyImageView = findViewById(R.id.story_image_view)
        progressContainer = findViewById(R.id.progress_container)
        val btnClose = findViewById<ImageView>(R.id.btn_close_story)
        val clickLeft = findViewById<View>(R.id.click_left)
        val clickRight = findViewById<View>(R.id.click_right)

        imagesArray = intent.getIntArrayExtra("STORY_IMAGES") ?: intArrayOf()

        if (imagesArray.isNotEmpty()) {
            setupProgressBars()
            mostrarImagen(currentIndex)
            iniciarTemporizador()
        }

        // Tocar a la izquierda (regresar)
        clickLeft.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                mostrarImagen(currentIndex)
                iniciarTemporizador()
            }
        }

        // Tocar a la derecha (avanzar)
        clickRight.setOnClickListener {
            if (currentIndex < imagesArray.size - 1) {
                currentIndex++
                mostrarImagen(currentIndex)
                iniciarTemporizador()
            } else {
                finish()
            }
        }

        btnClose.setOnClickListener { finish() }
    }

    private fun iniciarTemporizador() {
        runnable?.let { handler.removeCallbacks(it) }
        runnable = Runnable {
            if (currentIndex < imagesArray.size - 1) {
                currentIndex++
                mostrarImagen(currentIndex)
                iniciarTemporizador()
            } else {
                finish()
            }
        }
        handler.postDelayed(runnable!!, tiempoPorHistoria)
    }

    override fun onDestroy() {
        super.onDestroy()
        runnable?.let { handler.removeCallbacks(it) }
        animacionProgreso?.cancel() // Limpiamos la animación al salir
    }

    private fun setupProgressBars() {
        progressContainer.weightSum = imagesArray.size.toFloat()
        progressContainer.removeAllViews()

        for (i in imagesArray.indices) {
            val pb = ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal)
            val params = LinearLayout.LayoutParams(0, 8, 1f)
            params.setMargins(6, 0, 6, 0)
            pb.layoutParams = params

            // Con 1000 el "rellenado" de la barra es mucho más suave
            pb.max = 1000
            pb.progress = 0
            pb.progressTintList = ColorStateList.valueOf(Color.WHITE)
            pb.progressBackgroundTintList = ColorStateList.valueOf(Color.parseColor("#80FFFFFF"))
            progressContainer.addView(pb)
        }
    }

    private fun mostrarImagen(index: Int) {
        storyImageView.setImageResource(imagesArray[index])

        // Cancelamos cualquier animación anterior para que no se encimen
        animacionProgreso?.cancel()

        for (i in 0 until progressContainer.childCount) {
            val pb = progressContainer.getChildAt(i) as ProgressBar
            when {
                i < index -> pb.progress = 1000 // Ya pasaron (llenas)
                i > index -> pb.progress = 0    // Faltan por ver (vacías)
                i == index -> {
                    // La actual: animamos la barra de 0 a 1000 durante los 5 segundos
                    pb.progress = 0
                    animacionProgreso = ObjectAnimator.ofInt(pb, "progress", 0, 1000)
                    animacionProgreso?.duration = tiempoPorHistoria
                    // Velocidad constante (sin acelerar ni frenar)
                    animacionProgreso?.interpolator = LinearInterpolator()
                    animacionProgreso?.start()
                }
            }
        }
    }
}
