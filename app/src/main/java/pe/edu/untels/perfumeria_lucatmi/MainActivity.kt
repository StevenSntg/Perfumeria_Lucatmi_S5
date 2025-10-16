package pe.edu.untels.perfumeria_lucatmi

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import pe.edu.untels.perfumeria_lucatmi.ui.activities.LoginActivity

class MainActivity : AppCompatActivity() {

    // Referencias a las vistas usando findViewById
    private lateinit var imageViewLogo: ImageView
    private lateinit var textViewTitle: TextView
    private lateinit var textViewSubtitle: TextView

    companion object {
        private const val TAG = "MainActivity"
        private const val SPLASH_DELAY = 3000L // 3 segundos
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate() - Activity creado")

        setContentView(R.layout.activity_main)

        // Obtener referencias a las vistas del layout
        imageViewLogo = findViewById(R.id.imageViewLogo)
        textViewTitle = findViewById(R.id.textViewTitle)
        textViewSubtitle = findViewById(R.id.textViewSubtitle)

        Log.d(TAG, "Referencias obtenidas correctamente")

        // Navegar a LoginActivity después del delay
        Handler(Looper.getMainLooper()).postDelayed({
            navegarALogin()
        }, SPLASH_DELAY)
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart() - Activity visible")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume() - Activity en primer plano")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause() - Activity pausado")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop() - Activity detenido")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy() - Activity destruido")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart() - Activity reiniciado")
    }

    private fun navegarALogin() {
        Log.d(TAG, "Navegando a LoginActivity")
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish() // Cerrar MainActivity para que no vuelva con el botón atrás
    }
}