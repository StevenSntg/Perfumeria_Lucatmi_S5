package pe.edu.untels.perfumeria_lucatmi.ui.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar
import pe.edu.untels.perfumeria_lucatmi.R
import pe.edu.untels.perfumeria_lucatmi.model.CartManager
import pe.edu.untels.perfumeria_lucatmi.ui.activities.LoginActivity

class ProfileFragment : Fragment() {

    // Referencias a las vistas
    private lateinit var textViewFavoritesCount: TextView
    private lateinit var textViewCartCount: TextView
    private lateinit var buttonEditProfile: Button
    private lateinit var buttonViewFavorites: Button
    private lateinit var buttonClearData: Button
    private lateinit var buttonLogout: Button

    companion object {
        private const val TAG = "ProfileFragment"

        fun newInstance(): ProfileFragment {
            return ProfileFragment()
        }
    }

    // Ciclo de vida del Fragment

    override fun onAttach(context: Context) {
        super.onAttach(context)
        Log.d(TAG, "onAttach() - Fragment adjuntado al contexto")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate() - Fragment creado")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Log.d(TAG, "onCreateView() - Inflando vista del Fragment")
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "onViewCreated() - Vista creada, inicializando referencias")

        inicializarReferencias(view)
        configurarEventos()
        actualizarEstadisticas()
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart() - Fragment visible")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume() - Fragment en primer plano")
        actualizarEstadisticas()
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause() - Fragment pausado")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop() - Fragment detenido")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d(TAG, "onDestroyView() - Vista del Fragment destruida")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy() - Fragment destruido")
    }

    override fun onDetach() {
        super.onDetach()
        Log.d(TAG, "onDetach() - Fragment desconectado del contexto")
    }

    // Métodos privados

    private fun inicializarReferencias(view: View) {
        textViewFavoritesCount = view.findViewById(R.id.textViewFavoritesCount)
        textViewCartCount = view.findViewById(R.id.textViewCartCount)
        buttonEditProfile = view.findViewById(R.id.buttonEditProfile)
        buttonViewFavorites = view.findViewById(R.id.buttonViewFavorites)
        buttonClearData = view.findViewById(R.id.buttonClearData)
        buttonLogout = view.findViewById(R.id.buttonLogout)

        Log.d(TAG, "Referencias inicializadas correctamente")
    }

    private fun configurarEventos() {
        // Evento Click en Button Editar Perfil
        buttonEditProfile.setOnClickListener {
            Log.d(TAG, "Click en Button Editar Perfil")

            // SnackBar informando funcionalidad
            view?.let { v ->
                Snackbar.make(v, "Edición de perfil disponible próximamente", Snackbar.LENGTH_LONG)
                    .setAction("OK") {
                        Log.d(TAG, "SnackBar action OK clicked")
                    }
                    .show()
            }

            // Toast adicional
            Toast.makeText(requireContext(), "Función en desarrollo", Toast.LENGTH_SHORT).show()
        }

        // Evento Click en Button Ver Favoritos
        buttonViewFavorites.setOnClickListener {
            Log.d(TAG, "Click en Button Ver Favoritos")

            val favoritesCount = CartManager.getFavorites().size

            if (favoritesCount == 0) {
                // Toast cuando no hay favoritos
                Toast.makeText(
                    requireContext(),
                    "No tienes productos favoritos aún",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                // SnackBar mostrando cantidad de favoritos
                view?.let { v ->
                    Snackbar.make(v, "Tienes $favoritesCount productos favoritos", Snackbar.LENGTH_LONG)
                        .setAction("VER") {
                            Log.d(TAG, "SnackBar action VER FAVORITOS clicked")
                            Toast.makeText(
                                requireContext(),
                                "Lista de favoritos próximamente",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                        .show()
                }
            }
        }

        // Evento Click en Button Limpiar Datos
        buttonClearData.setOnClickListener {
            Log.d(TAG, "Click en Button Limpiar Datos")

            val cartCount = CartManager.getCartItemCount()
            val favCount = CartManager.getFavorites().size

            if (cartCount == 0 && favCount == 0) {
                // Toast cuando no hay datos
                Toast.makeText(requireContext(), "No hay datos para limpiar", Toast.LENGTH_SHORT).show()
            } else {
                limpiarDatos(cartCount, favCount)
            }
        }

        // Evento Click en Button Logout
        buttonLogout.setOnClickListener {
            Log.d(TAG, "Click en Button Cerrar Sesión")

            cerrarSesion()
        }
    }

    private fun actualizarEstadisticas() {
        val favoritesCount = CartManager.getFavorites().size
        val cartCount = CartManager.getCartItemCount()

        textViewFavoritesCount.text = favoritesCount.toString()
        textViewCartCount.text = cartCount.toString()

        Log.d(TAG, "Estadísticas actualizadas - Favoritos: $favoritesCount, Carrito: $cartCount")
    }

    private fun limpiarDatos(cartCount: Int, favCount: Int) {
        // Guardar datos para poder deshacer
        val savedCartItems = CartManager.getCartItems().toList()
        val savedFavorites = CartManager.getFavorites().toList()

        // Limpiar datos
        CartManager.clearCart()
        CartManager.clearFavorites()
        actualizarEstadisticas()

        // SnackBar con opción de deshacer
        view?.let { v ->
            val mensaje = "Datos limpiados ($cartCount en carrito, $favCount favoritos)"
            Snackbar.make(v, mensaje, Snackbar.LENGTH_LONG)
                .setAction("DESHACER") {
                    Log.d(TAG, "SnackBar action DESHACER limpieza clicked")

                    // Restaurar datos
                    savedCartItems.forEach { item ->
                        CartManager.addToCart(item.product)
                        CartManager.updateQuantity(item.product, item.quantity)
                    }
                    savedFavorites.forEach { product ->
                        CartManager.addToFavorites(product)
                    }

                    actualizarEstadisticas()

                    // Toast de confirmación
                    Toast.makeText(requireContext(), "Datos restaurados", Toast.LENGTH_SHORT).show()
                }
                .show()
        }

        // Toast adicional
        Toast.makeText(requireContext(), "Todos los datos han sido eliminados", Toast.LENGTH_SHORT).show()

        Log.d(TAG, "Datos limpiados - Carrito: $cartCount items, Favoritos: $favCount items")
    }

    private fun cerrarSesion() {
        // SnackBar de confirmación
        view?.let { v ->
            Snackbar.make(v, "¿Estás seguro de cerrar sesión?", Snackbar.LENGTH_LONG)
                .setAction("CONFIRMAR") {
                    Log.d(TAG, "SnackBar action CONFIRMAR logout clicked")

                    // Toast de despedida
                    Toast.makeText(requireContext(), "¡Hasta pronto!", Toast.LENGTH_LONG).show()

                    // Limpiar datos
                    CartManager.clearCart()
                    CartManager.clearFavorites()

                    // Navegar a LoginActivity
                    val intent = Intent(requireContext(), LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    requireActivity().finish()

                    Log.d(TAG, "Sesión cerrada, navegando a LoginActivity")
                }
                .show()
        }
    }
}
