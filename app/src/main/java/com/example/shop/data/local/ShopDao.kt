package com.example.shop.data.local

import androidx.room.*
import com.example.shop.data.models.CartItem
import com.example.shop.data.models.Order
import com.example.shop.data.models.OrderItem
import kotlinx.coroutines.flow.Flow

@Dao
interface ShopDao {
    // Cart
    @Query("SELECT * FROM cart_items")
    fun getCartItems(): Flow<List<CartItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToCart(item: CartItem)

    @Update
    suspend fun updateCartItem(item: CartItem)

    @Delete
    suspend fun deleteCartItem(item: CartItem)

    @Query("DELETE FROM cart_items")
    suspend fun clearCart()

    // Orders
    @Query("SELECT * FROM orders ORDER BY date DESC")
    fun getAllOrders(): Flow<List<Order>>

    @Insert
    suspend fun insertOrder(order: Order): Long

    @Query("DELETE FROM orders")
    suspend fun clearOrders()

    // Order Items
    @Insert
    suspend fun insertOrderItems(items: List<OrderItem>)

    @Query("SELECT * FROM order_items WHERE orderId = :orderId")
    suspend fun getItemsForOrder(orderId: Long): List<OrderItem>
}
