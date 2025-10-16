package pe.edu.untels.perfumeria_lucatmi.ui.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar
import pe.edu.untels.perfumeria_lucatmi.R
import pe.edu.untels.perfumeria_lucatmi.model.entities.Product
import pe.edu.untels.perfumeria_lucatmi.ui.activities.ProductDetailActivity
import pe.edu.untels.perfumeria_lucatmi.ui.adapters.ProductListAdapter

class ProductListFragment : Fragment() {

    // Referencias a las vistas
    private lateinit var textViewResults: TextView
    private lateinit var listViewProducts: ListView

    // Adapter y datos
    private lateinit var adapter: ProductListAdapter
    private var allProducts: List<Product> = emptyList()
    private var filteredProducts: List<Product> = emptyList()

    companion object {
        private const val TAG = "ProductListFragment"

        fun newInstance(): ProductListFragment {
            return ProductListFragment()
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

        // Cargar datos de productos
        cargarProductos()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Log.d(TAG, "onCreateView() - Inflando vista del Fragment")
        return inflater.inflate(R.layout.fragment_product_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "onViewCreated() - Vista creada, inicializando referencias")

        inicializarReferencias(view)
        configurarListView()
        mostrarTodosLosProductos()
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart() - Fragment visible")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume() - Fragment en primer plano")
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
        textViewResults = view.findViewById(R.id.textViewResults)
        listViewProducts = view.findViewById(R.id.listViewProducts)

        Log.d(TAG, "Referencias inicializadas correctamente")
    }

    private fun configurarListView() {
        // Crear adapter
        adapter = ProductListAdapter(requireContext(), filteredProducts)
        listViewProducts.adapter = adapter

        // Evento Click en items del ListView
        listViewProducts.setOnItemClickListener { parent, view, position, id ->
            val selectedProduct = filteredProducts[position]
            Log.d(TAG, "Click en producto: ${selectedProduct.name}")

            navegarADetalle(selectedProduct)
        }

        Log.d(TAG, "ListView configurado")
    }

    private fun cargarProductos() {
        // Crear lista de productos de ejemplo
        allProducts = listOf(
            Product(1, "Chanel N°5", "Floral", 450.00, "Para Mujer", "Perfume icónico con notas florales elegantes"),
            Product(2, "Dior Sauvage", "Fresco", 380.00, "Para Hombre", "Fragancia fresca y vibrante con notas amaderadas"),
            Product(3, "Versace Eros", "Oriental", 320.00, "Para Hombre", "Perfume seductor con notas orientales intensas"),
            Product(4, "Paco Rabanne 1 Million", "Amaderado", 350.00, "Para Hombre", "Fragancia audaz con notas amaderadas y especiadas"),
            Product(5, "Carolina Herrera Good Girl", "Floral", 420.00, "Para Mujer", "Perfume sofisticado con toques florales y almendrados"),
            Product(6, "Calvin Klein CK One", "Fresco", 180.00, "Unisex", "Fragancia fresca y moderna para todos"),
            Product(7, "Yves Saint Laurent Black Opium", "Oriental", 410.00, "Para Mujer", "Perfume adictivo con notas de café y vainilla"),
            Product(8, "Hugo Boss Bottled", "Amaderado", 290.00, "Para Hombre", "Fragancia elegante con notas amaderadas y frutales"),
            Product(9, "Lancôme La Vie Est Belle", "Floral", 440.00, "Para Mujer", "Perfume dulce con iris y pachulí"),
            Product(10, "Jean Paul Gaultier Le Male", "Oriental", 310.00, "Para Hombre", "Fragancia icónica con notas de menta y vainilla")
        )

        Log.d(TAG, "Productos cargados: ${allProducts.size}")
    }

    private fun navegarADetalle(product: Product) {
        // Intent explícito para navegar a ProductDetailActivity
        val intent = Intent(requireContext(), ProductDetailActivity::class.java)
        intent.putExtra("PRODUCT_ID", product.id)
        intent.putExtra("PRODUCT_NAME", product.name)
        intent.putExtra("PRODUCT_CATEGORY", product.category)
        intent.putExtra("PRODUCT_PRICE", product.price)
        intent.putExtra("PRODUCT_TYPE", product.type)
        intent.putExtra("PRODUCT_DESCRIPTION", product.description)

        startActivity(intent)
        Log.d(TAG, "Navegando a detalle del producto: ${product.name}")
    }

    private fun actualizarContador() {
        val cantidad = filteredProducts.size
        textViewResults.text = "$cantidad productos encontrados"
    }

    // Métodos públicos para comunicación con la Activity

    fun mostrarTodosLosProductos() {
        filteredProducts = allProducts
        adapter.updateProducts(filteredProducts)
        actualizarContador()

        Log.d(TAG, "Mostrando todos los productos: ${filteredProducts.size}")
    }

    fun filtrarPorBusqueda(query: String) {
        filteredProducts = if (query.isEmpty()) {
            allProducts
        } else {
            allProducts.filter { product ->
                product.name.contains(query, ignoreCase = true) ||
                        product.description.contains(query, ignoreCase = true)
            }
        }

        adapter.updateProducts(filteredProducts)
        actualizarContador()

        // SnackBar solo si no se encontraron resultados
        if (filteredProducts.isEmpty()) {
            view?.let { v ->
                Snackbar.make(v, "No se encontraron productos", Snackbar.LENGTH_SHORT).show()
            }
        }

        Log.d(TAG, "Búsqueda: '$query' - Resultados: ${filteredProducts.size}")
    }

    fun filtrarPorCriterios(types: List<String>, category: String) {
        filteredProducts = allProducts.filter { product ->
            val matchesTipo = if (types.isEmpty()) true else product.type in types
            val matchesCategoria = if (category == "Todos") true else product.category == category

            matchesTipo && matchesCategoria
        }

        adapter.updateProducts(filteredProducts)
        actualizarContador()

        // SnackBar solo si no hay resultados
        if (filteredProducts.isEmpty()) {
            view?.let { v ->
                Snackbar.make(v, "No hay productos con los filtros seleccionados", Snackbar.LENGTH_LONG).show()
            }
        }

        Log.d(TAG, "Filtros aplicados - Tipos: $types, Categoría: $category - Resultados: ${filteredProducts.size}")
    }

    fun limpiarFiltros() {
        mostrarTodosLosProductos()
        Log.d(TAG, "Filtros limpiados, mostrando todos los productos")
    }
}
