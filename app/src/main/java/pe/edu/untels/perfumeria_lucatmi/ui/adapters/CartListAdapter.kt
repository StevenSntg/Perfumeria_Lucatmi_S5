package pe.edu.untels.perfumeria_lucatmi.ui.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import pe.edu.untels.perfumeria_lucatmi.R
import pe.edu.untels.perfumeria_lucatmi.model.entities.CartItem

class CartListAdapter(
    private val context: Context,
    private var cartItems: List<CartItem>,
    private val onQuantityChange: (CartItem, Int) -> Unit,
    private val onRemove: (CartItem) -> Unit
) : BaseAdapter() {

    override fun getCount(): Int = cartItems.size

    override fun getItem(position: Int): Any = cartItems[position]

    override fun getItemId(position: Int): Long = cartItems[position].product.id.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.list_item_cart, parent, false)

            holder = ViewHolder()
            holder.imageViewProduct = view.findViewById(R.id.imageViewCartProduct)
            holder.textViewProductName = view.findViewById(R.id.textViewCartProductName)
            holder.textViewProductPrice = view.findViewById(R.id.textViewCartProductPrice)
            holder.textViewQuantity = view.findViewById(R.id.textViewQuantity)
            holder.buttonDecrease = view.findViewById(R.id.buttonDecreaseQuantity)
            holder.buttonIncrease = view.findViewById(R.id.buttonIncreaseQuantity)
            holder.buttonRemove = view.findViewById(R.id.buttonRemove)

            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        val cartItem = cartItems[position]
        val product = cartItem.product

        holder.textViewProductName?.text = product.name
        holder.textViewProductPrice?.text = "S/ ${String.format("%.2f", product.price)}"
        holder.textViewQuantity?.text = cartItem.quantity.toString()

        // Evento Click en Button Decrease
        holder.buttonDecrease?.setOnClickListener {
            val newQuantity = cartItem.quantity - 1
            if (newQuantity > 0) {
                onQuantityChange(cartItem, newQuantity)
            }
        }

        // Evento Click en Button Increase
        holder.buttonIncrease?.setOnClickListener {
            val newQuantity = cartItem.quantity + 1
            onQuantityChange(cartItem, newQuantity)
        }

        // Evento Click en Button Remove
        holder.buttonRemove?.setOnClickListener {
            onRemove(cartItem)
        }

        return view
    }

    fun updateCartItems(newItems: List<CartItem>) {
        cartItems = newItems
        notifyDataSetChanged()
    }

    private class ViewHolder {
        var imageViewProduct: ImageView? = null
        var textViewProductName: TextView? = null
        var textViewProductPrice: TextView? = null
        var textViewQuantity: TextView? = null
        var buttonDecrease: Button? = null
        var buttonIncrease: Button? = null
        var buttonRemove: Button? = null
    }
}
