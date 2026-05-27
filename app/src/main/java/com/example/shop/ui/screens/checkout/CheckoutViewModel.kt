package com.example.shop.ui.screens.checkout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shop.data.models.CartItem
import com.example.shop.data.models.Order
import com.example.shop.data.repository.ShopRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CheckoutViewModel(private val repository: ShopRepository) : ViewModel() {
    val cartItems: StateFlow<List<CartItem>> = repository.getCartItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _isProcessing = MutableStateFlow(false)
    val isProcessing: StateFlow<Boolean> = _isProcessing.asStateFlow()

    fun placeOrder(
        name: String,
        phone: String,
        address: String,
        city: String,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            _isProcessing.value = true
            val items = cartItems.value
            val total = items.sumOf { it.price * it.quantity }
            val count = items.sumOf { it.quantity }
            
            val order = Order(
                totalAmount = total,
                itemsCount = count,
                customerName = name,
                phone = phone,
                address = address,
                city = city
            )
            
            repository.checkout(order, items)
            _isProcessing.value = false
            onSuccess()
        }
    }
}
