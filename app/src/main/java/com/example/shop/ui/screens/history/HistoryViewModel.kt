package com.example.shop.ui.screens.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shop.data.models.Order
import com.example.shop.data.models.OrderItem
import com.example.shop.data.repository.ShopRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HistoryViewModel(private val repository: ShopRepository) : ViewModel() {
    val orders: StateFlow<List<Order>> = repository.getAllOrders()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    suspend fun getItemsForOrder(orderId: Long): List<OrderItem> {
        return repository.getItemsForOrder(orderId)
    }
}
