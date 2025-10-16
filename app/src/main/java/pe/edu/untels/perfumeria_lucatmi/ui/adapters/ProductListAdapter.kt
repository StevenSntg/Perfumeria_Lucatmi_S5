package pe.edu.untels.perfumeria_lucatmi.ui.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import pe.edu.untels.perfumeria_lucatmi.R
import pe.edu.untels.perfumeria_lucatmi.model.entities.Product

class ProductListAdapter(
    private val context: Context,
    private var products: List<Product>
) : BaseAdapter() {

    override fun getCount(): Int = products.size

    override fun getItem(position: Int): Any = products[position]

    override fun getItemId(position: Int): Long = products[position].id.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            // Inflar el layout del item
            view = LayoutInflater.from(context).inflate(R.layout.list_item_product, parent, false)

            // Crear ViewHolder y guardar referencias
            holder = ViewHolder()
            holder.imageViewProduct = view.findViewById(R.id.imageViewProduct)
            holder.textViewProductName = view.findViewById(R.id.textViewProductName)
            holder.textViewProductCategory = view.findViewById(R.id.textViewProductCategory)
            holder.textViewProductType = view.findViewById(R.id.textViewProductType)
            holder.textViewProductPrice = view.findViewById(R.id.textViewProductPrice)

            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        // Obtener el producto actual
        val product = products[position]

        // Establecer los datos en las vistas
        holder.textViewProductName?.text = product.name
        holder.textViewProductCategory?.text = product.category
        holder.textViewProductType?.text = product.type
        holder.textViewProductPrice?.text = "S/ ${String.format("%.2f", product.price)}"

        return view
    }

    // Método para actualizar la lista de productos
    fun updateProducts(newProducts: List<Product>) {
        products = newProducts
        notifyDataSetChanged()
    }

    // ViewHolder para mejorar rendimiento
    private class ViewHolder {
        var imageViewProduct: ImageView? = null
        var textViewProductName: TextView? = null
        var textViewProductCategory: TextView? = null
        var textViewProductType: TextView? = null
        var textViewProductPrice: TextView? = null
    }
}
