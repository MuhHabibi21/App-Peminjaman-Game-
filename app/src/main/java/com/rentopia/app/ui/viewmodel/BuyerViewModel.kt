package com.rentopia.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.rentopia.app.data.local.entity.Produk
import com.rentopia.app.data.local.relations.CartItemWithProduk
import com.rentopia.app.data.local.relations.PeminjamanWithDetails
import com.rentopia.app.data.repository.AppRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class BuyerViewModel(
    private val repository: AppRepository
) : ViewModel() {

    // Katalog States
    private val _produkList = MutableStateFlow<List<Produk>>(emptyList())
    val produkList = _produkList.asStateFlow()
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    // Cart States
    private val _cartItems = MutableStateFlow<List<CartItemWithProduk>>(emptyList())
    val cartItems = _cartItems.asStateFlow()
    private val _cartItemCount = MutableStateFlow(0)
    val cartItemCount = _cartItemCount.asStateFlow()

    // Peminjaman States
    private val _peminjamanList = MutableStateFlow<List<PeminjamanWithDetails>>(emptyList())
    val peminjamanList = _peminjamanList.asStateFlow()

    val isLoading = MutableStateFlow(false)
    val snackbarMessage = MutableStateFlow<String?>(null)
    
    fun clearSnackbar() { snackbarMessage.value = null }

    // Katalog Functions
    fun loadKatalog(search: String = "") {
        _searchQuery.value = search
        viewModelScope.launch {
            if (search.isBlank()) {
                repository.getAllProduks().collect { _produkList.value = it }
            } else {
                repository.searchProduks(search).collect { _produkList.value = it }
            }
        }
    }

    fun addToCart(userId: Long, productId: Long, qty: Int = 1) {
        viewModelScope.launch {
            try {
                repository.addToCart(userId, productId, qty)
                snackbarMessage.value = "Berhasil ditambahkan ke keranjang"
            } catch (e: Exception) {
                snackbarMessage.value = "Gagal menambahkan: ${e.message}"
            }
        }
    }

    // Cart Functions
    fun loadCart(userId: Long) {
        viewModelScope.launch {
            val cart = repository.getCartByUserId(userId)
            if (cart != null) {
                repository.getCartItems(cart.id).collect {
                    _cartItems.value = it
                }
            } else {
                _cartItems.value = emptyList()
            }
        }
    }

    fun observeCartItemCount(userId: Long) {
        viewModelScope.launch {
            val cart = repository.getCartByUserId(userId)
            if (cart != null) {
                repository.getCartItemCount(cart.id).collect {
                    _cartItemCount.value = it ?: 0
                }
            } else {
                _cartItemCount.value = 0
            }
        }
    }

    fun updateCartItemQty(itemId: Long, qty: Int) {
        viewModelScope.launch {
            repository.updateCartItemQty(itemId, qty)
        }
    }

    fun removeCartItem(itemId: Long) {
        viewModelScope.launch {
            repository.removeCartItem(itemId)
            snackbarMessage.value = "Item dihapus dari keranjang"
        }
    }

    fun checkout(userId: Long, onSuccess: () -> Unit) {
        viewModelScope.launch {
            isLoading.value = true
            try {
                repository.checkout(userId)
                snackbarMessage.value = "Peminjaman berhasil diajukan"
                onSuccess()
            } catch (e: Exception) {
                snackbarMessage.value = "Checkout gagal: ${e.message}"
            } finally {
                isLoading.value = false
            }
        }
    }

    // Peminjaman Functions
    fun loadPeminjaman(userId: Long) {
        viewModelScope.launch {
            repository.getPeminjamansByUserId(userId).collect {
                _peminjamanList.value = it
            }
        }
    }

    class Factory(
        private val repository: AppRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return BuyerViewModel(repository) as T
        }
    }
}
