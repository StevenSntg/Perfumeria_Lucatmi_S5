package pe.edu.untels.perfumeria_lucatmi.model.entities

data class CartItem(
    val product: Product,
    var quantity: Int = 1
) {
    fun getTotalPrice(): Double {
        return product.price * quantity
    }
}
