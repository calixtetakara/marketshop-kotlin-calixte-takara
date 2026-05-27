package com.example.shop.data.repository

import com.example.shop.data.api.FakeStoreApiService
import com.example.shop.data.local.ShopDao
import com.example.shop.data.models.CartItem
import com.example.shop.data.models.Order
import com.example.shop.data.models.OrderItem
import com.example.shop.data.models.Product
import kotlinx.coroutines.flow.Flow

class ShopRepository(
    private val api: FakeStoreApiService,
    private val dao: ShopDao
) {
    // API
    suspend fun getProducts() = api.getAllProducts()
    suspend fun getCategories() = api.getCategories()
    suspend fun getProductsByCategory(category: String) = api.getProductsByCategory(category)
    suspend fun getProductById(id: Int) = api.getProductById(id)

    // Cart
    fun getCartItems(): Flow<List<CartItem>> = dao.getCartItems()
    
    suspend fun addToCart(product: Product, quantity: Int) {
        dao.addToCart(CartItem(
            id = product.id,
            title = product.title,
            price = product.price,
            image = product.image,
            quantity = quantity
        ))
    }

    suspend fun updateCartQuantity(item: CartItem, newQuantity: Int) {
        if (newQuantity <= 0) {
            dao.deleteCartItem(item)
        } else {
            dao.updateCartItem(item.copy(quantity = newQuantity))
        }
    }

    suspend fun deleteCartItem(item: CartItem) = dao.deleteCartItem(item)
    suspend fun clearCart() = dao.clearCart()

    // Orders
    fun getAllOrders(): Flow<List<Order>> = dao.getAllOrders()
    
    suspend fun checkout(order: Order, items: List<CartItem>) {
        val orderId = dao.insertOrder(order)
        val orderItems = items.map {
            OrderItem(
                orderId = orderId,
                productId = it.id,
                title = it.title,
                price = it.price,
                quantity = it.quantity,
                image = it.image
            )
        }
        dao.insertOrderItems(orderItems)
        dao.clearCart()
    }

    suspend fun getItemsForOrder(orderId: Long) = dao.getItemsForOrder(orderId)

    suspend fun clearAllData() {
        dao.clearCart()
        dao.clearOrders()
    }
}
