package com.rentopia.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.rentopia.app.data.local.entity.Produk
import com.rentopia.app.data.local.relations.PeminjamanWithDetails
import com.rentopia.app.data.repository.AppRepository
import com.rentopia.app.data.repository.DashboardStats
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AdminViewModel(
    private val repository: AppRepository
) : ViewModel() {

    // Dashboard States
    private val _dashboardStats = MutableStateFlow<DashboardStats?>(null)
    val dashboardStats = _dashboardStats.asStateFlow()

    // Produk States
    private val _produkList = MutableStateFlow<List<Produk>>(emptyList())
    val produkList = _produkList.asStateFlow()
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    // Peminjaman States
    private val _peminjamanList = MutableStateFlow<List<PeminjamanWithDetails>>(emptyList())
    val peminjamanList = _peminjamanList.asStateFlow()
    private val _statusFilter = MutableStateFlow<String?>(null)
    val statusFilter = _statusFilter.asStateFlow()

    // Produk Form States
    private val _namaProduk = MutableStateFlow("")
    val namaProduk = _namaProduk.asStateFlow()
    private val _deskripsi = MutableStateFlow("")
    val deskripsi = _deskripsi.asStateFlow()
    private val _kategori = MutableStateFlow("")
    val kategori = _kategori.asStateFlow()
    private val _hargaSewa = MutableStateFlow("")
    val hargaSewa = _hargaSewa.asStateFlow()
    private val _stok = MutableStateFlow("")
    val stok = _stok.asStateFlow()
    private val _linkAkses = MutableStateFlow("")
    val linkAkses = _linkAkses.asStateFlow()
    private val _gambarUri = MutableStateFlow<String?>(null)
    val gambarUri = _gambarUri.asStateFlow()
    private val _isEditing = MutableStateFlow(false)
    val isEditing = _isEditing.asStateFlow()
    private var editingProdukId: Long = 0

    val isLoading = MutableStateFlow(false)
    val snackbarMessage = MutableStateFlow<String?>(null)

    fun clearSnackbar() { snackbarMessage.value = null }

    // Dashboard Functions
    fun loadDashboardStats() {
        viewModelScope.launch {
            _dashboardStats.value = repository.getDashboardStats()
        }
    }

    // Produk Functions
    fun loadProduks(search: String = "") {
        _searchQuery.value = search
        viewModelScope.launch {
            if (search.isBlank()) {
                repository.getAllProduks().collect { _produkList.value = it }
            } else {
                repository.searchProduks(search).collect { _produkList.value = it }
            }
        }
    }

    fun deleteProduk(produk: Produk) {
        viewModelScope.launch {
            repository.deleteProduk(produk)
            snackbarMessage.value = "Produk berhasil dihapus"
        }
    }

    // Peminjaman Functions
    fun loadPeminjamans(status: String? = null) {
        _statusFilter.value = status
        viewModelScope.launch {
            if (status.isNullOrBlank()) {
                repository.getAllPeminjamans().collect { _peminjamanList.value = it }
            } else {
                repository.getPeminjamansByStatus(status).collect { _peminjamanList.value = it }
            }
        }
    }

    fun approvePeminjaman(id: Long) {
        viewModelScope.launch {
            repository.approvePeminjaman(id)
            snackbarMessage.value = "Peminjaman disetujui"
        }
    }

    fun rejectPeminjaman(id: Long) {
        viewModelScope.launch {
            repository.rejectPeminjaman(id)
            snackbarMessage.value = "Peminjaman ditolak"
        }
    }

    // Produk Form Functions
    fun updateForm(
        nama: String? = null,
        desc: String? = null,
        kat: String? = null,
        harga: String? = null,
        stk: String? = null,
        link: String? = null,
        gambar: String? = null
    ) {
        nama?.let { _namaProduk.value = it }
        desc?.let { _deskripsi.value = it }
        kat?.let { _kategori.value = it }
        harga?.let { _hargaSewa.value = it }
        stk?.let { _stok.value = it }
        link?.let { _linkAkses.value = it }
        // For gambar, we allow it to be explicitly updated to null if needed via updateGambarUri
    }

    fun updateGambarUri(uri: String?) {
        _gambarUri.value = uri
    }

    fun setEditProduk(produk: Produk) {
        _isEditing.value = true
        editingProdukId = produk.id
        _namaProduk.value = produk.namaProduk
        _deskripsi.value = produk.deskripsi
        _kategori.value = produk.kategori
        _hargaSewa.value = produk.hargaSewa.toLong().toString()
        _stok.value = produk.stok.toString()
        _linkAkses.value = produk.linkAkses
        _gambarUri.value = produk.gambarUri
    }

    fun clearForm() {
        _isEditing.value = false
        editingProdukId = 0
        _namaProduk.value = ""
        _deskripsi.value = ""
        _kategori.value = ""
        _hargaSewa.value = ""
        _stok.value = ""
        _linkAkses.value = ""
        _gambarUri.value = null
    }

    fun saveProduk(onSuccess: () -> Unit) {
        if (_namaProduk.value.isBlank() || _kategori.value.isBlank() || _hargaSewa.value.isBlank() || _stok.value.isBlank() || _linkAkses.value.isBlank()) {
            snackbarMessage.value = "Lengkapi semua data bertanda *"
            return
        }
        val harga = _hargaSewa.value.toDoubleOrNull()
        val stokInt = _stok.value.toIntOrNull()
        if (harga == null || stokInt == null) {
            snackbarMessage.value = "Harga dan stok harus berupa angka"
            return
        }

        val produk = Produk(
            id = if (_isEditing.value) editingProdukId else 0,
            namaProduk = _namaProduk.value,
            deskripsi = _deskripsi.value,
            kategori = _kategori.value,
            hargaSewa = harga,
            stok = stokInt,
            gambarUri = _gambarUri.value,
            linkAkses = _linkAkses.value
        )

        viewModelScope.launch {
            isLoading.value = true
            try {
                if (_isEditing.value) {
                    repository.updateProduk(produk)
                    snackbarMessage.value = "Produk berhasil diupdate"
                } else {
                    repository.saveProduk(produk)
                    snackbarMessage.value = "Produk berhasil ditambahkan"
                }
                clearForm()
                onSuccess()
            } catch (e: Exception) {
                snackbarMessage.value = "Gagal menyimpan produk: ${e.message}"
            } finally {
                isLoading.value = false
            }
        }
    }

    class Factory(
        private val repository: AppRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return AdminViewModel(repository) as T
        }
    }
}
