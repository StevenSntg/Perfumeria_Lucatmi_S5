package pe.edu.untels.perfumeria_lucatmi.ui.activities

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar
import pe.edu.untels.perfumeria_lucatmi.R
import pe.edu.untels.perfumeria_lucatmi.model.CartManager
import pe.edu.untels.perfumeria_lucatmi.ui.fragments.CartFragment
import pe.edu.untels.perfumeria_lucatmi.ui.fragments.ProductFiltersFragment
import pe.edu.untels.perfumeria_lucatmi.ui.fragments.ProductListFragment
import pe.edu.untels.perfumeria_lucatmi.ui.fragments.ProfileFragment

/**
 * MainShopActivity - Activity principal que gestiona navegación entre Fragments
 *
 * Demuestra el uso de:
 * - Fragment: Múltiples fragments (Catálogo con filtros y lista, Carrito, Perfil)
 * - Ciclo de vida de Fragment: Todos los fragments con ciclo completo
 * - Context Activity: Activity coordina comunicación entre fragments
 * - Toast: Mensajes informativos en navegación y acciones
 * - SnackBar: Confirmaciones con acciones en eventos importantes
 */
class MainShopActivity : AppCompatActivity(), ProductFiltersFragment.OnFiltersChangeListener {

    // Referencias a vistas
    private lateinit var buttonCatalog: Button
    private lateinit var buttonCart: Button
    private lateinit var buttonProfile: Button
    private lateinit var textViewCartBadge: TextView

    // Fragments
    private var filtersFragment: ProductFiltersFragment? = null
    private var listFragment: ProductListFragment? = null
    private var cartFragment: CartFragment? = null
    private var profileFragment: ProfileFragment? = null

    // Estado actual
    private var currentSection: String = "catalog"

    companion object {
        private const val TAG = "MainShopActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate() - Activity creado")

        setContentView(R.layout.activity_main_shop)

        inicializarReferencias()
        configurarEventos()
        mostrarCatalogo()
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart() - Activity visible")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume() - Activity en primer plano")
        actualizarBadgeCarrito()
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

    private fun inicializarReferencias() {
        buttonCatalog = findViewById(R.id.buttonCatalog)
        buttonCart = findViewById(R.id.buttonCart)
        buttonProfile = findViewById(R.id.buttonProfile)
        textViewCartBadge = findViewById(R.id.textViewCartBadge)

        Log.d(TAG, "Referencias inicializadas correctamente")
    }

    private fun configurarEventos() {
        // Evento Click en Button Catálogo
        buttonCatalog.setOnClickListener {
            Log.d(TAG, "Click en Button Catálogo")

            if (currentSection != "catalog") {
                mostrarCatalogo()
            }
        }

        // Evento Click en Button Carrito
        buttonCart.setOnClickListener {
            Log.d(TAG, "Click en Button Carrito")

            if (currentSection != "cart") {
                mostrarCarrito()
            }
        }

        // Evento Click en Button Perfil
        buttonProfile.setOnClickListener {
            Log.d(TAG, "Click en Button Perfil")

            if (currentSection != "profile") {
                mostrarPerfil()
            }
        }
    }

    private fun mostrarCatalogo() {
        // Usar el fragment contenedor que ya tiene el layout con las posiciones de los fragments
        val catalogFragment = CatalogContainerFragment.newInstance()

        // Configurar listener antes de cargar el fragment
        catalogFragment.onFragmentsReadyListener = {
            // Ahora buscar los fragments dentro del contenedor
            filtersFragment = catalogFragment.childFragmentManager.findFragmentById(R.id.fragmentFilters) as? ProductFiltersFragment
            listFragment = catalogFragment.childFragmentManager.findFragmentById(R.id.fragmentProductList) as? ProductListFragment

            Log.d(TAG, "Fragments listos - Filters: ${filtersFragment != null}, List: ${listFragment != null}")
        }

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, catalogFragment)
            .commit()

        currentSection = "catalog"
        actualizarBotonesNavegacion()

        Log.d(TAG, "Mostrando sección: Catálogo")
    }

    private fun mostrarCarrito() {
        if (cartFragment == null) {
            cartFragment = CartFragment.newInstance()
        }

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, cartFragment!!)
            .commit()

        currentSection = "cart"
        actualizarBotonesNavegacion()

        Log.d(TAG, "Mostrando sección: Carrito")
    }

    private fun mostrarPerfil() {
        if (profileFragment == null) {
            profileFragment = ProfileFragment.newInstance()
        }

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, profileFragment!!)
            .commit()

        currentSection = "profile"
        actualizarBotonesNavegacion()

        Log.d(TAG, "Mostrando sección: Perfil")
    }

    private fun actualizarBotonesNavegacion() {
        // Resetear colores a gris para botones inactivos
        buttonCatalog.backgroundTintList = getColorStateList(R.color.text_hint)
        buttonCart.backgroundTintList = getColorStateList(R.color.text_hint)
        buttonProfile.backgroundTintList = getColorStateList(R.color.text_hint)

        // Resaltar botón activo con su color característico
        when (currentSection) {
            "catalog" -> buttonCatalog.backgroundTintList = getColorStateList(R.color.primary)
            "cart" -> buttonCart.backgroundTintList = getColorStateList(R.color.secondary)
            "profile" -> buttonProfile.backgroundTintList = getColorStateList(R.color.accent)
        }

        Log.d(TAG, "Botones de navegación actualizados - Sección: $currentSection")
    }

    private fun actualizarBadgeCarrito() {
        val itemCount = CartManager.getCartItemCount()

        if (itemCount > 0) {
            textViewCartBadge.visibility = View.VISIBLE
            textViewCartBadge.text = if (itemCount > 99) "99+" else itemCount.toString()
        } else {
            textViewCartBadge.visibility = View.GONE
        }

        // Actualizar cart fragment si está visible
        if (currentSection == "cart") {
            cartFragment?.actualizarCarrito()
        }

        Log.d(TAG, "Badge del carrito actualizado - Items: $itemCount")
    }

    // Implementación de OnFiltersChangeListener (Context Activity)

    override fun onSearchPerformed(query: String) {
        Log.d(TAG, "Context Activity - Búsqueda recibida: $query")
        listFragment?.filtrarPorBusqueda(query)
    }

    override fun onFiltersApplied(types: List<String>, category: String) {
        Log.d(TAG, "Context Activity - Filtros aplicados: Tipos=$types, Categoría=$category")
        listFragment?.filtrarPorCriterios(types, category)
    }

    override fun onFiltersCleaned() {
        Log.d(TAG, "Context Activity - Filtros limpiados")
        listFragment?.limpiarFiltros()
    }

    // Fragment contenedor para el catálogo (contiene filtros y lista)
    class CatalogContainerFragment : Fragment() {
        var onFragmentsReadyListener: (() -> Unit)? = null

        companion object {
            fun newInstance() = CatalogContainerFragment()
        }

        override fun onCreateView(
            inflater: android.view.LayoutInflater,
            container: android.view.ViewGroup?,
            savedInstanceState: Bundle?
        ): View? {
            return inflater.inflate(R.layout.activity_catalog_with_fragments, container, false)
        }

        override fun onViewCreated(view: android.view.View, savedInstanceState: Bundle?) {
            super.onViewCreated(view, savedInstanceState)

            // Notificar cuando los fragments estén listos
            view.post {
                onFragmentsReadyListener?.invoke()
            }
        }
    }
}
