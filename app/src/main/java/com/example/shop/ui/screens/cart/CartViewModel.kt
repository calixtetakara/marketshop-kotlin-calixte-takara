package com.example.shop.ui.screens.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shop.data.models.CartItem
import com.example.shop.data.repository.ShopRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CartUiState(
    val items: List<CartItem> = emptyList(),
    val total: Double = 0.0
)

class CartViewModel(private val repository: ShopRepository) : ViewModel() {
    val uiState: StateFlow<CartUiState> = repository.getCartItems()
        .map { items ->
            CartUiState(
                items = items,
                total = items.sumOf { it.price * it.quantity }
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = CartUiState()
        )

    fun updateQuantity(item: CartItem, delta: Int) {
        viewModelScope.launch {
            repository.updateCartQuantity(item, item.quantity + delta)
        }
    }

    fun removeItem(item: CartItem) {
        viewModelScope.launch {
            repository.deleteCartItem(item)
        }
    }
}
