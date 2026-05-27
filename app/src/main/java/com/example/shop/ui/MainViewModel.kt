package com.example.shop.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.shop.data.api.FakeStoreApiService
import com.example.shop.data.local.AppDatabase
import com.example.shop.data.repository.ProfileRepository
import com.example.shop.data.repository.ShopRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val apiService = FakeStoreApiService.create()
    
    val repository = ShopRepository(apiService, database.shopDao())
    val profileRepository = ProfileRepository(application)

    val isDarkMode = profileRepository.isDarkMode.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        false
    )
}
