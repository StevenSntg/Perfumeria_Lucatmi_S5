package pe.edu.untels.perfumeria_lucatmi.ui.activities

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import pe.edu.untels.perfumeria_lucatmi.R

class RegisterActivity : AppCompatActivity() {

    // Referencias a las vistas usando findViewById
    private lateinit var editTextName: EditText
    private lateinit var editTextEmail: EditText
    private lateinit var editTextPhone: EditText
    private lateinit var editTextPassword: EditText
    private lateinit var editTextConfirmPassword: EditText
    private lateinit var buttonRegister: Button
    private lateinit var textViewLogin: TextView

    companion object {
        private const val TAG = "RegisterActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate() - Activity creado")

        setContentView(R.layout.activity_register)

        // Obtener referencias a las vistas
        editTextName = findViewById(R.id.editTextName)
        editTextEmail = findViewById(R.id.editTextEmail)
        editTextPhone = findViewById(R.id.editTextPhone)
        editTextPassword = findViewById(R.id.editTextPassword)
        editTextConfirmPassword = findViewById(R.id.editTextConfirmPassword)
        buttonRegister = findViewById(R.id.buttonRegister)
        textViewLogin = findViewById(R.id.textViewLogin)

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
        // Click en botón Registrar
        buttonRegister.setOnClickListener {
            Log.d(TAG, "Click en botón Registrar")
            realizarRegistro()
        }

        // Click en texto "Inicia sesión aquí"
        textViewLogin.setOnClickListener {
            Log.d(TAG, "Click en Inicia sesión")
            finish() // Volver a LoginActivity
        }
    }

    private fun realizarRegistro() {
        // Obtener valores de los EditText
        val name = editTextName.text.toString().trim()
        val email = editTextEmail.text.toString().trim()
        val phone = editTextPhone.text.toString().trim()
        val password = editTextPassword.text.toString().trim()
        val confirmPassword = editTextConfirmPassword.text.toString().trim()

        Log.d(TAG, "Intentando registro con email: $email")

        // Validaciones
        if (!validarCampos(name, email, password, confirmPassword)) {
            return
        }

        // Simulación de registro exitoso
        Toast.makeText(this, getString(R.string.message_register_success), Toast.LENGTH_SHORT).show()
        Log.d(TAG, "Registro exitoso")

        // Volver a LoginActivity después de registrarse
        finish()
    }

    private fun validarCampos(
        name: String,
        email: String,
        password: String,
        confirmPassword: String
    ): Boolean {
        // Validar nombre vacío
        if (name.isEmpty()) {
            editTextName.error = getString(R.string.validation_name_empty)
            editTextName.requestFocus()
            Log.d(TAG, "Validación fallida: nombre vacío")
            return false
        }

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

        // Validar que las contraseñas coincidan
        if (password != confirmPassword) {
            editTextConfirmPassword.error = getString(R.string.validation_passwords_mismatch)
            editTextConfirmPassword.requestFocus()
            Log.d(TAG, "Validación fallida: contraseñas no coinciden")
            return false
        }

        Log.d(TAG, "Validación exitosa")
        return true
    }
}
