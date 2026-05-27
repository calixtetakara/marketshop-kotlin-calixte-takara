package com.example.shop.ui.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shop.data.models.Product
import com.example.shop.data.repository.ShopRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class DetailUiState {
    object Loading : DetailUiState()
    data class Success(val product: Product) : DetailUiState()
    data class Error(val message: String) : DetailUiState()
}

class ProductDetailViewModel(private val repository: ShopRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    private val _quantity = MutableStateFlow(1)
    val quantity: StateFlow<Int> = _quantity.asStateFlow()

    fun loadProduct(productId: Int) {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            try {
                val product = repository.getProductById(productId)
                _uiState.value = DetailUiState.Success(product)
            } catch (e: Exception) {
                _uiState.value = DetailUiState.Error("Erreur: ${e.message}")
            }
        }
    }

    fun updateQuantity(delta: Int) {
        val next = _quantity.value + delta
        if (next >= 1) {
            _quantity.value = next
        }
    }

    fun addToCart(product: Product, onComplete: () -> Unit) {
        viewModelScope.launch {
            repository.addToCart(product, _quantity.value)
            onComplete()
        }
    }
}
