package com.example.shop.ui.screens.catalogue

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shop.data.models.Product
import com.example.shop.data.repository.ShopRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class CatalogueUiState {
    object Loading : CatalogueUiState()
    data class Success(val products: List<Product>, val categories: List<String>, val selectedCategory: String?) : CatalogueUiState()
    data class Error(val message: String) : CatalogueUiState()
}

class CatalogueViewModel(private val repository: ShopRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<CatalogueUiState>(CatalogueUiState.Loading)
    val uiState: StateFlow<CatalogueUiState> = _uiState.asStateFlow()

    private var allProducts = listOf<Product>()
    private var allCategories = listOf<String>()

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            _uiState.value = CatalogueUiState.Loading
            try {
                allProducts = repository.getProducts()
                allCategories = repository.getCategories()
                _uiState.value = CatalogueUiState.Success(allProducts, allCategories, null)
            } catch (e: Exception) {
                _uiState.value = CatalogueUiState.Error("Échec du chargement des produits: ${e.message}")
            }
        }
    }

    fun selectCategory(category: String?) {
        viewModelScope.launch {
            _uiState.value = CatalogueUiState.Loading
            try {
                val filteredProducts = if (category == null) {
                    allProducts
                } else {
                    repository.getProductsByCategory(category)
                }
                _uiState.value = CatalogueUiState.Success(filteredProducts, allCategories, category)
            } catch (e: Exception) {
                _uiState.value = CatalogueUiState.Error("Erreur lors du filtrage: ${e.message}")
            }
        }
    }
}
