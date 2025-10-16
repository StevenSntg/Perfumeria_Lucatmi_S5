package pe.edu.untels.perfumeria_lucatmi.ui.fragments

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar
import pe.edu.untels.perfumeria_lucatmi.R
import pe.edu.untels.perfumeria_lucatmi.model.CartManager
import pe.edu.untels.perfumeria_lucatmi.model.entities.CartItem
import pe.edu.untels.perfumeria_lucatmi.ui.adapters.CartListAdapter

class CartFragment : Fragment() {

    // Referencias a las vistas
    private lateinit var textViewCartInfo: TextView
    private lateinit var listViewCart: ListView
    private lateinit var layoutEmptyCart: LinearLayout
    private lateinit var textViewSubtotal: TextView
    private lateinit var textViewTotal: TextView
    private lateinit var buttonCheckout: Button
    private lateinit var buttonClearCart: Button

    // Adapter
    private lateinit var adapter: CartListAdapter

    companion object {
        private const val TAG = "CartFragment"

        fun newInstance(): CartFragment {
            return CartFragment()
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
        return inflater.inflate(R.layout.fragment_cart, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "onViewCreated() - Vista creada, inicializando referencias")

        inicializarReferencias(view)
        configurarListView()
        configurarEventos()
        actualizarCarrito()
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart() - Fragment visible")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume() - Fragment en primer plano")
        // Actualizar carrito al volver al fragment
        actualizarCarrito()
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
        textViewCartInfo = view.findViewById(R.id.textViewCartInfo)
        listViewCart = view.findViewById(R.id.listViewCart)
        layoutEmptyCart = view.findViewById(R.id.layoutEmptyCart)
        textViewSubtotal = view.findViewById(R.id.textViewSubtotal)
        textViewTotal = view.findViewById(R.id.textViewTotal)
        buttonCheckout = view.findViewById(R.id.buttonCheckout)
        buttonClearCart = view.findViewById(R.id.buttonClearCart)

        Log.d(TAG, "Referencias inicializadas correctamente")
    }

    private fun configurarListView() {
        adapter = CartListAdapter(
            requireContext(),
            CartManager.getCartItems(),
            onQuantityChange = { cartItem, newQuantity ->
                handleQuantityChange(cartItem, newQuantity)
            },
            onRemove = { cartItem ->
                handleRemoveItem(cartItem)
            }
        )
        listViewCart.adapter = adapter

        Log.d(TAG, "ListView configurado")
    }

    private fun configurarEventos() {
        // Evento Click en Button Checkout
        buttonCheckout.setOnClickListener {
            Log.d(TAG, "Click en Button Pagar")

            if (CartManager.getCartItemCount() == 0) {
                // Toast si el carrito está vacío
                Toast.makeText(requireContext(), "El carrito está vacío", Toast.LENGTH_SHORT).show()
            } else {
                realizarPago()
            }
        }

        // Evento Click en Button Clear Cart
        buttonClearCart.setOnClickListener {
            Log.d(TAG, "Click en Button Vaciar Carrito")

            if (CartManager.getCartItemCount() == 0) {
                Toast.makeText(requireContext(), "El carrito ya está vacío", Toast.LENGTH_SHORT).show()
            } else {
                vaciarCarrito()
            }
        }
    }

    private fun handleQuantityChange(cartItem: CartItem, newQuantity: Int) {
        Log.d(TAG, "Cambio de cantidad: ${cartItem.product.name} - Nueva cantidad: $newQuantity")

        CartManager.updateQuantity(cartItem.product, newQuantity)
        actualizarCarrito()

        // Toast confirmando cambio
        Toast.makeText(
            requireContext(),
            "Cantidad actualizada: $newQuantity",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun handleRemoveItem(cartItem: CartItem) {
        Log.d(TAG, "Eliminar item: ${cartItem.product.name}")

        CartManager.removeFromCart(cartItem.product)
        actualizarCarrito()

        // SnackBar con opción de deshacer
        view?.let { v ->
            Snackbar.make(v, "${cartItem.product.name} eliminado del carrito", Snackbar.LENGTH_LONG)
                .setAction("DESHACER") {
                    Log.d(TAG, "SnackBar action DESHACER clicked")
                    CartManager.addToCart(cartItem.product)
                    CartManager.updateQuantity(cartItem.product, cartItem.quantity)
                    actualizarCarrito()
                    Toast.makeText(requireContext(), "Producto restaurado", Toast.LENGTH_SHORT).show()
                }
                .show()
        }
    }

    private fun realizarPago() {
        val total = CartManager.getCartTotal()
        val itemCount = CartManager.getCartItemCount()

        // SnackBar con información de pago
        view?.let { v ->
            Snackbar.make(
                v,
                "Procesando pago de S/ ${String.format("%.2f", total)}",
                Snackbar.LENGTH_LONG
            )
                .setAction("CONFIRMAR") {
                    Log.d(TAG, "SnackBar action CONFIRMAR PAGO clicked")

                    // Toast de confirmación
                    Toast.makeText(
                        requireContext(),
                        "¡Compra realizada con éxito! $itemCount productos",
                        Toast.LENGTH_LONG
                    ).show()

                    // Limpiar carrito después del pago
                    CartManager.clearCart()
                    actualizarCarrito()

                    // SnackBar de agradecimiento
                    Snackbar.make(v, "¡Gracias por tu compra!", Snackbar.LENGTH_SHORT).show()
                }
                .show()
        }

        Log.d(TAG, "Iniciando proceso de pago - Total: S/ $total")
    }

    private fun vaciarCarrito() {
        val itemCount = CartManager.getCartItemCount()

        // Guardar items para poder deshacer
        val savedItems = CartManager.getCartItems().toList()

        CartManager.clearCart()
        actualizarCarrito()

        // SnackBar con opción de deshacer
        view?.let { v ->
            Snackbar.make(v, "Carrito vaciado ($itemCount productos)", Snackbar.LENGTH_LONG)
                .setAction("DESHACER") {
                    Log.d(TAG, "SnackBar action DESHACER vaciado clicked")
                    savedItems.forEach { item ->
                        CartManager.addToCart(item.product)
                        CartManager.updateQuantity(item.product, item.quantity)
                    }
                    actualizarCarrito()
                    Toast.makeText(requireContext(), "Carrito restaurado", Toast.LENGTH_SHORT).show()
                }
                .show()
        }

        Log.d(TAG, "Carrito vaciado - Items eliminados: $itemCount")
    }

    fun actualizarCarrito() {
        val items = CartManager.getCartItems()
        val itemCount = CartManager.getCartItemCount()
        val total = CartManager.getCartTotal()

        // Actualizar adapter
        adapter.updateCartItems(items)

        // Actualizar información
        textViewCartInfo.text = "$itemCount productos en el carrito"
        textViewSubtotal.text = "S/ ${String.format("%.2f", total)}"
        textViewTotal.text = "S/ ${String.format("%.2f", total)}"

        // Mostrar/ocultar mensaje de carrito vacío
        if (items.isEmpty()) {
            listViewCart.visibility = View.GONE
            layoutEmptyCart.visibility = View.VISIBLE
        } else {
            listViewCart.visibility = View.VISIBLE
            layoutEmptyCart.visibility = View.GONE
        }

        Log.d(TAG, "Carrito actualizado - Items: $itemCount, Total: S/ $total")
    }
}
