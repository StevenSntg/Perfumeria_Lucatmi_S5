package pe.edu.untels.perfumeria_lucatmi.ui.activities

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import pe.edu.untels.perfumeria_lucatmi.R
import pe.edu.untels.perfumeria_lucatmi.model.CartManager
import pe.edu.untels.perfumeria_lucatmi.model.entities.Product

class ProductDetailActivity : AppCompatActivity() {

    // Referencias a las vistas
    private lateinit var imageViewProductDetail: ImageView
    private lateinit var textViewProductName: TextView
    private lateinit var textViewPrice: TextView
    private lateinit var textViewCategory: TextView
    private lateinit var textViewType: TextView
    private lateinit var textViewDescription: TextView
    private lateinit var buttonAddToCart: Button
    private lateinit var buttonBack: Button

    // Variables para almacenar los datos del producto
    private var productId: Int = 0
    private var productName: String = ""
    private var productCategory: String = ""
    private var productPrice: Double = 0.0
    private var productType: String = ""
    private var productDescription: String = ""

    companion object {
        private const val TAG = "ProductDetailActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate() - Activity creado")

        setContentView(R.layout.activity_product_detail)

        // Inicializar referencias a las vistas
        inicializarReferencias()

        // Recibir datos del Intent
        recibirDatosIntent()

        // Mostrar los datos del producto
        mostrarDatosProducto()

        // Configurar eventos de clic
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

    private fun inicializarReferencias() {
        imageViewProductDetail = findViewById(R.id.imageViewProductDetail)
        textViewProductName = findViewById(R.id.textViewProductName)
        textViewPrice = findViewById(R.id.textViewPrice)
        textViewCategory = findViewById(R.id.textViewCategory)
        textViewType = findViewById(R.id.textViewType)
        textViewDescription = findViewById(R.id.textViewDescription)
        buttonAddToCart = findViewById(R.id.buttonAddToCart)
        buttonBack = findViewById(R.id.buttonBack)

        Log.d(TAG, "Referencias inicializadas correctamente")
    }

    private fun recibirDatosIntent() {
        // Recibir datos del Intent explícito
        val intent = intent

        productId = intent.getIntExtra("PRODUCT_ID", 0)
        productName = intent.getStringExtra("PRODUCT_NAME") ?: ""
        productCategory = intent.getStringExtra("PRODUCT_CATEGORY") ?: ""
        productPrice = intent.getDoubleExtra("PRODUCT_PRICE", 0.0)
        productType = intent.getStringExtra("PRODUCT_TYPE") ?: ""
        productDescription = intent.getStringExtra("PRODUCT_DESCRIPTION") ?: ""

        Log.d(TAG, "Datos recibidos - ID: $productId, Nombre: $productName")
    }

    private fun mostrarDatosProducto() {
        // Establecer los datos en las vistas
        textViewProductName.text = productName
        textViewPrice.text = "S/ ${String.format("%.2f", productPrice)}"
        textViewCategory.text = productCategory
        textViewType.text = productType
        textViewDescription.text = productDescription

        // La imagen se mantiene con el drawable por defecto
        imageViewProductDetail.setImageResource(R.drawable.ic_perfume)

        Log.d(TAG, "Datos del producto mostrados en pantalla")
    }

    private fun configurarEventos() {
        // Evento Click en Button Agregar al Carrito
        buttonAddToCart.setOnClickListener {
            Log.d(TAG, "Click en Button Agregar al Carrito - Producto: $productName")
            agregarAlCarrito()
        }

        // Evento Click en Button Volver
        buttonBack.setOnClickListener {
            Log.d(TAG, "Click en Button Volver al Catálogo")
            volverAlCatalogo()
        }
    }

    private fun agregarAlCarrito() {
        // Crear producto y agregarlo al carrito
        val product = Product(
            id = productId,
            name = productName,
            category = productCategory,
            price = productPrice,
            type = productType,
            description = productDescription
        )

        CartManager.addToCart(product)

        val cantidadEnCarrito = CartManager.getCartItemCount()

        Log.d(TAG, "Producto agregado al carrito: ID=$productId, Nombre=$productName, Precio=$productPrice - Total items: $cantidadEnCarrito")

        // SnackBar con información y volver automáticamente al catálogo
        val rootView = findViewById<ImageView>(R.id.imageViewProductDetail)
        Snackbar.make(rootView, "✓ Agregado al carrito ($cantidadEnCarrito)", Snackbar.LENGTH_SHORT)
            .addCallback(object : Snackbar.Callback() {
                override fun onDismissed(transientBottomBar: Snackbar?, event: Int) {
                    // Volver al catálogo cuando se cierre el SnackBar
                    finish()
                }
            })
            .show()
    }

    private fun volverAlCatalogo() {
        // Finalizar esta Activity y volver al catálogo
        finish()
        Log.d(TAG, "Volviendo al catálogo")
    }
}
