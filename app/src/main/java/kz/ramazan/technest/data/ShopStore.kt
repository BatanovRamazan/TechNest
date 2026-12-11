package kz.ramazan.technest.data

import android.content.Context
import kz.ramazan.technest.model.Order
import kz.ramazan.technest.model.Product
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object ShopStore {

    private val favoriteIds = linkedSetOf<Int>()
    private val cart = linkedMapOf<Int, Int>()
    private val orders = mutableListOf<Order>()

    fun toggleFavorite(product: Product): Boolean {
        return if (favoriteIds.contains(product.id)) {
            favoriteIds.remove(product.id)
            false
        } else {
            favoriteIds.add(product.id)
            true
        }
    }

    fun isFavorite(product: Product): Boolean = favoriteIds.contains(product.id)

    fun favorites(): List<Product> =
        favoriteIds.mapNotNull { ProductRepository.byId(it) }

    fun addToCart(product: Product) {
        cart[product.id] = (cart[product.id] ?: 0) + 1
    }

    fun removeFromCart(product: Product) {
        val current = cart[product.id] ?: return
        if (current <= 1) cart.remove(product.id) else cart[product.id] = current - 1
    }

    fun cartProducts(): List<Pair<Product, Int>> =
        cart.mapNotNull { (id, count) ->
            ProductRepository.byId(id)?.let { it to count }
        }

    fun cartTotal(): Int =
        cartProducts().sumOf { (product, count) -> product.price * count }

    fun cartItemCount(): Int =
        cart.values.sum()

    fun checkout(): Order? {
        if (cart.isEmpty()) return null
        val order = Order(
            id = orders.size + 1,
            total = cartTotal(),
            itemCount = cartItemCount(),
            createdAt = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(Date())
        )
        orders.add(0, order)
        cart.clear()
        return order
    }

    fun orders(): List<Order> = orders.toList()

    fun saveProfile(context: Context, name: String, email: String) {
        context.getSharedPreferences("profile", Context.MODE_PRIVATE)
            .edit()
            .putString("name", name)
            .putString("email", email)
            .apply()
    }

    fun profileName(context: Context): String =
        context.getSharedPreferences("profile", Context.MODE_PRIVATE)
            .getString("name", "").orEmpty()

    fun profileEmail(context: Context): String =
        context.getSharedPreferences("profile", Context.MODE_PRIVATE)
            .getString("email", "").orEmpty()
}
