package com.rentopia.app.data.repository

import com.rentopia.app.data.SessionManager
import com.rentopia.app.data.local.dao.AppDao
import com.rentopia.app.data.local.entity.Cart
import com.rentopia.app.data.local.entity.CartItem
import com.rentopia.app.data.local.entity.DetailPeminjaman
import com.rentopia.app.data.local.entity.Peminjaman
import com.rentopia.app.data.local.entity.Produk
import com.rentopia.app.data.local.entity.User
import kotlinx.coroutines.flow.first

class AppRepository(
    private val dao: AppDao,
    private val sessionManager: SessionManager
) {
    // Auth
    suspend fun login(email: String, pass: String): User? {
        val user = dao.getUserByEmailAndPassword(email, pass)
        if (user != null) {
            sessionManager.saveSession(user.id, user.name, user.email, user.role)
        }
        return user
    }

    suspend fun register(name: String, email: String, pass: String): User {
        val user = User(name = name, email = email, password = pass, role = "pembeli")
        val id = dao.insertUser(user)
        val savedUser = user.copy(id = id)
        dao.insertCart(Cart(userId = id))
        sessionManager.saveSession(id, savedUser.name, savedUser.email, savedUser.role)
        return savedUser
    }

    suspend fun logout() {
        sessionManager.clearSession()
    }

    // Admin Dashboard
    suspend fun getDashboardStats(): DashboardStats {
        return DashboardStats(
            totalProduk = dao.getProdukCount(),
            peminjamanMenunggu = dao.getPeminjamanMenungguCount(),
            totalPembeli = dao.getPembeliCount(),
            peminjamanAktif = dao.getPeminjamanAktifCount()
        )
    }

    // Produk
    fun getAllProduks() = dao.getAllProduks()
    fun searchProduks(query: String) = dao.searchProduks(query)
    suspend fun getProdukById(id: Long) = dao.getProdukById(id)
    suspend fun saveProduk(produk: Produk) = dao.insertProduk(produk)
    suspend fun updateProduk(produk: Produk) = dao.updateProduk(produk)
    suspend fun deleteProduk(produk: Produk) = dao.deleteProduk(produk)

    // Cart
    suspend fun addToCart(userId: Long, productId: Long, qty: Int = 1) {
        var cart = dao.getCartByUserId(userId)
        if (cart == null) {
            val cartId = dao.insertCart(Cart(userId = userId))
            cart = Cart(id = cartId, userId = userId)
        }
        
        val existingItem = dao.getCartItemByCartAndProduct(cart.id, productId)
        if (existingItem != null) {
            dao.updateCartItemQty(existingItem.id, existingItem.qty + qty)
        } else {
            dao.insertCartItem(CartItem(cartId = cart.id, productId = productId, qty = qty))
        }
    }

    fun getCartItems(cartId: Long) = dao.getCartItemsWithProdukByCartId(cartId)
    suspend fun getCartByUserId(userId: Long) = dao.getCartByUserId(userId)
    fun getCartItemCount(cartId: Long) = dao.getCartItemCountByCartId(cartId)
    suspend fun updateCartItemQty(itemId: Long, qty: Int) = dao.updateCartItemQty(itemId, qty)
    suspend fun removeCartItem(itemId: Long) = dao.deleteCartItem(itemId)

    // Peminjaman
    suspend fun checkout(userId: Long) {
        val cart = dao.getCartByUserId(userId) ?: return
        val cartItems = dao.getCartItemsByCartIdSync(cart.id)
        if (cartItems.isEmpty()) return

        val peminjamanId = dao.insertPeminjaman(
            Peminjaman(userId = userId, status = "Menunggu")
        )

        for (item in cartItems) {
            val produk = dao.getProdukById(item.productId)
            if (produk != null) {
                dao.insertDetailPeminjaman(
                    DetailPeminjaman(
                        peminjamanId = peminjamanId,
                        productId = item.productId,
                        hargaSewa = produk.hargaSewa,
                        qty = item.qty
                    )
                )
            }
        }
        dao.clearCartItems(cart.id)
    }

    fun getPeminjamansByUserId(userId: Long) = dao.getPeminjamansByUserId(userId)
    fun getAllPeminjamans() = dao.getAllPeminjamans()
    fun getPeminjamansByStatus(status: String) = dao.getPeminjamansByStatus(status)

    suspend fun approvePeminjaman(peminjamanId: Long) {
        val now = System.currentTimeMillis()
        val sevenDays = 7L * 24 * 60 * 60 * 1000
        val kembali = now + sevenDays
        dao.updatePeminjamanStatusAndDates(peminjamanId, "Disetujui", now, kembali)
        
        // Reduce stock
        val details = dao.getDetailsByPeminjamanIdSync(peminjamanId)
        for (detail in details) {
            val produk = dao.getProdukById(detail.productId)
            if (produk != null) {
                val newStok = (produk.stok - detail.qty).coerceAtLeast(0)
                dao.updateProduk(produk.copy(stok = newStok))
            }
        }
    }

    suspend fun rejectPeminjaman(peminjamanId: Long) {
        dao.updatePeminjamanStatus(peminjamanId, "Ditolak")
    }

    suspend fun checkExpiredRentals() {
        val now = System.currentTimeMillis()
        val expired = dao.getExpiredApprovedPeminjamans(now)
        for (peminjaman in expired) {
            dao.updatePeminjamanStatus(peminjaman.id, "Selesai")
            // Restore stock
            val details = dao.getDetailsByPeminjamanIdSync(peminjaman.id)
            for (detail in details) {
                val produk = dao.getProdukById(detail.productId)
                if (produk != null) {
                    dao.updateProduk(produk.copy(stok = produk.stok + detail.qty))
                }
            }
        }
    }
}

data class DashboardStats(
    val totalProduk: Int,
    val peminjamanMenunggu: Int,
    val totalPembeli: Int,
    val peminjamanAktif: Int
)
