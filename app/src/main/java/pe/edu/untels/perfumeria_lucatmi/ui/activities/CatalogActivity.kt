package pe.edu.untels.perfumeria_lucatmi.ui.activities

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import pe.edu.untels.perfumeria_lucatmi.R
import pe.edu.untels.perfumeria_lucatmi.ui.fragments.ProductFiltersFragment
import pe.edu.untels.perfumeria_lucatmi.ui.fragments.ProductListFragment

/**
 * CatalogActivity - Activity que usa Fragments para mostrar el catálogo de productos
 *
 * Temas de Semana 5 implementados:
 * - Fragment: Usa ProductFiltersFragment y ProductListFragment
 * - Ciclo de vida de Fragment: Ambos fragments tienen ciclo de vida completo
 * - Context Activity: Activity actúa como intermediaria entre fragments
 * - Toast: Mensajes en eventos clave
 * - SnackBar: Mensajes con acciones en eventos importantes
 */
class CatalogActivity : AppCompatActivity(), ProductFiltersFragment.OnFiltersChangeListener {

    // Referencias a los Fragments
    private var filtersFragment: ProductFiltersFragment? = null
    private var listFragment: ProductListFragment? = null

    // Referencias a vistas
    private lateinit var textViewTitle: TextView

    companion object {
        private const val TAG = "CatalogActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate() - Activity creado")

        setContentView(R.layout.activity_catalog_with_fragments)

        // Inicializar referencias
        inicializarReferencias()

        // Obtener referencias a los Fragments
        obtenerFragments()

        // Toast de bienvenida
        Toast.makeText(this, "Bienvenido al catálogo", Toast.LENGTH_SHORT).show()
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

    private fun inicializarReferencias() {
        textViewTitle = findViewById(R.id.textViewTitle)
        Log.d(TAG, "Referencias inicializadas correctamente")
    }

    private fun obtenerFragments() {
        // Obtener referencias a los fragments usando FragmentManager
        filtersFragment = supportFragmentManager.findFragmentById(R.id.fragmentFilters) as? ProductFiltersFragment
        listFragment = supportFragmentManager.findFragmentById(R.id.fragmentProductList) as? ProductListFragment

        Log.d(TAG, "Fragments obtenidos - FiltersFragment: ${filtersFragment != null}, ListFragment: ${listFragment != null}")
    }

    // Implementación de OnFiltersChangeListener (Context Activity)
    // La Activity actúa como intermediaria entre los dos Fragments

    override fun onSearchPerformed(query: String) {
        Log.d(TAG, "Context Activity - Búsqueda recibida: $query")

        // Comunicar al fragment de lista para filtrar por búsqueda
        listFragment?.filtrarPorBusqueda(query)

        // SnackBar confirmando búsqueda
        val rootView = findViewById<TextView>(R.id.textViewTitle)
        Snackbar.make(rootView, "Buscando: $query", Snackbar.LENGTH_SHORT).show()
    }

    override fun onFiltersApplied(types: List<String>, category: String) {
        Log.d(TAG, "Context Activity - Filtros aplicados: Tipos=$types, Categoría=$category")

        // Comunicar al fragment de lista para aplicar filtros
        listFragment?.filtrarPorCriterios(types, category)

        // Toast confirmando filtros
        val mensaje = if (types.isEmpty() && category == "Todos") {
            "Mostrando todos los productos"
        } else {
            "Filtros aplicados correctamente"
        }
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun onFiltersCleaned() {
        Log.d(TAG, "Context Activity - Filtros limpiados")

        // Comunicar al fragment de lista para limpiar filtros
        listFragment?.limpiarFiltros()

        // SnackBar confirmando limpieza
        val rootView = findViewById<TextView>(R.id.textViewTitle)
        Snackbar.make(rootView, "Filtros limpiados, mostrando todos los productos", Snackbar.LENGTH_LONG)
            .setAction("OK") {
                Log.d(TAG, "SnackBar action OK clicked")
            }
            .show()
    }
}
