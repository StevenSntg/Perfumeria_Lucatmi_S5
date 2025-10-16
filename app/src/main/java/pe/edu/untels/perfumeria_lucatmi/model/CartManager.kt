package pe.edu.untels.perfumeria_lucatmi.model

import pe.edu.untels.perfumeria_lucatmi.model.entities.CartItem
import pe.edu.untels.perfumeria_lucatmi.model.entities.Product

object CartManager {
    private val cartItems = mutableListOf<CartItem>()
    private val favoriteProducts = mutableListOf<Product>()

    // Métodos del carrito
    fun addToCart(product: Product) {
        val existingItem = cartItems.find { it.product.id == product.id }
        if (existingItem != null) {
            existingItem.quantity++
        } else {
            cartItems.add(CartItem(product, 1))
        }
    }

    fun removeFromCart(product: Product) {
        cartItems.removeAll { it.product.id == product.id }
    }

    fun updateQuantity(product: Product, quantity: Int) {
        val item = cartItems.find { it.product.id == product.id }
        if (item != null && quantity > 0) {
            item.quantity = quantity
        } else if (quantity <= 0) {
            removeFromCart(product)
        }
    }

    fun getCartItems(): List<CartItem> = cartItems.toList()

    fun getCartTotal(): Double = cartItems.sumOf { it.getTotalPrice() }

    fun getCartItemCount(): Int = cartItems.sumOf { it.quantity }

    fun clearCart() {
        cartItems.clear()
    }

    // Métodos de favoritos
    fun addToFavorites(product: Product) {
        if (!favoriteProducts.any { it.id == product.id }) {
            favoriteProducts.add(product)
        }
    }

    fun removeFromFavorites(product: Product) {
        favoriteProducts.removeAll { it.id == product.id }
    }

    fun isFavorite(product: Product): Boolean {
        return favoriteProducts.any { it.id == product.id }
    }

    fun getFavorites(): List<Product> = favoriteProducts.toList()

    fun clearFavorites() {
        favoriteProducts.clear()
    }
}
