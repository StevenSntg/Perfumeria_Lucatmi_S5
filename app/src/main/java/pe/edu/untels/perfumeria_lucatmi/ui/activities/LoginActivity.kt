package pe.edu.untels.perfumeria_lucatmi.ui.activities

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import pe.edu.untels.perfumeria_lucatmi.R

class LoginActivity : AppCompatActivity() {

    // Referencias a las vistas usando findViewById
    private lateinit var editTextEmail: EditText
    private lateinit var editTextPassword: EditText
    private lateinit var buttonLogin: Button
    private lateinit var textViewRegister: TextView
    private lateinit var textViewForgotPassword: TextView

    companion object {
        private const val TAG = "LoginActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate() - Activity creado")

        setContentView(R.layout.activity_login)

        // Obtener referencias a las vistas
        editTextEmail = findViewById(R.id.editTextEmail)
        editTextPassword = findViewById(R.id.editTextPassword)
        buttonLogin = findViewById(R.id.buttonLogin)
        textViewRegister = findViewById(R.id.textViewRegister)
        textViewForgotPassword = findViewById(R.id.textViewForgotPassword)

        Log.d(TAG, "Referencias obtenidas correctamente")

        // Configurar listeners
        configurarEventos()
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

    private fun configurarEventos() {
        // Click en botón Login
        buttonLogin.setOnClickListener {
            Log.d(TAG, "Click en botón Login")
            realizarLogin()
        }

        // Click en texto Registrarse
        textViewRegister.setOnClickListener {
            Log.d(TAG, "Click en Registrarse")
            navegarARegistro()
        }

        // Click en Olvidaste tu contraseña
        textViewForgotPassword.setOnClickListener {
            Log.d(TAG, "Click en Olvidaste tu contraseña")
            Toast.makeText(this, "Funcionalidad próximamente", Toast.LENGTH_SHORT).show()
        }
    }

    private fun realizarLogin() {
        // Obtener valores de los EditText
        val email = editTextEmail.text.toString().trim()
        val password = editTextPassword.text.toString().trim()

        Log.d(TAG, "Intentando login con email: $email")

        // Validaciones
        if (!validarCampos(email, password)) {
            return
        }

        // Simulación de login exitoso
        Toast.makeText(this, getString(R.string.message_login_success), Toast.LENGTH_SHORT).show()
        Log.d(TAG, "Login exitoso")

        // Navegar a CatalogActivity
        navegarACatalogo()
    }

    private fun navegarACatalogo() {
        val intent = Intent(this, MainShopActivity::class.java)
        startActivity(intent)
        finish() // Cerrar LoginActivity para que no vuelva con el botón atrás
    }

    private fun validarCampos(email: String, password: String): Boolean {
        // Validar email vacío
        if (email.isEmpty()) {
            editTextEmail.error = getString(R.string.validation_email_empty)
            editTextEmail.requestFocus()
            Log.d(TAG, "Validación fallida: email vacío")
            return false
        }

        // Validar formato de email
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editTextEmail.error = getString(R.string.validation_email_invalid)
            editTextEmail.requestFocus()
            Log.d(TAG, "Validación fallida: email inválido")
            return false
        }

        // Validar password vacío
        if (password.isEmpty()) {
            editTextPassword.error = getString(R.string.validation_password_empty)
            editTextPassword.requestFocus()
            Log.d(TAG, "Validación fallida: password vacío")
            return false
        }

        // Validar longitud mínima de password
        if (password.length < 6) {
            editTextPassword.error = getString(R.string.validation_password_short)
            editTextPassword.requestFocus()
            Log.d(TAG, "Validación fallida: password muy corto")
            return false
        }

        Log.d(TAG, "Validación exitosa")
        return true
    }

    private fun navegarARegistro() {
        val intent = Intent(this, RegisterActivity::class.java)
        startActivity(intent)
    }
}
