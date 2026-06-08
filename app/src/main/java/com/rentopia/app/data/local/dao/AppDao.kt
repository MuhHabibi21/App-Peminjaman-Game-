package com.rentopia.app.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.rentopia.app.data.local.entity.Cart
import com.rentopia.app.data.local.entity.CartItem
import com.rentopia.app.data.local.entity.DetailPeminjaman
import com.rentopia.app.data.local.entity.Peminjaman
import com.rentopia.app.data.local.entity.Produk
import com.rentopia.app.data.local.entity.User
import com.rentopia.app.data.local.relations.CartItemWithProduk
import com.rentopia.app.data.local.relations.PeminjamanWithDetails
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    // User
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertUser(user: User): Long

    @Query("SELECT * FROM users WHERE email = :email AND password = :password LIMIT 1")
    suspend fun getUserByEmailAndPassword(email: String, password: String): User?

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    suspend fun getUserById(id: Long): User?

    @Query("SELECT COUNT(*) FROM users WHERE role = 'pembeli'")
    suspend fun getPembeliCount(): Int

    // Produk
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduk(produk: Produk): Long

    @Update
    suspend fun updateProduk(produk: Produk)

    @Delete
    suspend fun deleteProduk(produk: Produk)

    @Query("SELECT * FROM produks ORDER BY id DESC")
    fun getAllProduks(): Flow<List<Produk>>

    @Query("SELECT * FROM produks WHERE nama_produk LIKE '%' || :search || '%' OR kategori LIKE '%' || :search || '%' ORDER BY id DESC")
    fun searchProduks(search: String): Flow<List<Produk>>

    @Query("SELECT * FROM produks WHERE id = :id LIMIT 1")
    suspend fun getProdukById(id: Long): Produk?

    @Query("SELECT COUNT(*) FROM produks")
    suspend fun getProdukCount(): Int

    // Cart
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertCart(cart: Cart): Long

    @Query("SELECT * FROM carts WHERE user_id = :userId LIMIT 1")
    suspend fun getCartByUserId(userId: Long): Cart?

    @Query("DELETE FROM carts WHERE id = :cartId")
    suspend fun deleteCart(cartId: Long)

    // CartItem
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCartItem(cartItem: CartItem)

    @Query("UPDATE cart_items SET qty = :qty WHERE id = :itemId")
    suspend fun updateCartItemQty(itemId: Long, qty: Int)

    @Query("DELETE FROM cart_items WHERE id = :itemId")
    suspend fun deleteCartItem(itemId: Long)

    @Query("DELETE FROM cart_items WHERE cart_id = :cartId")
    suspend fun clearCartItems(cartId: Long)

    @Transaction
    @Query("SELECT * FROM cart_items WHERE cart_id = :cartId")
    fun getCartItemsWithProdukByCartId(cartId: Long): Flow<List<CartItemWithProduk>>

    @Query("SELECT * FROM cart_items WHERE cart_id = :cartId")
    suspend fun getCartItemsByCartIdSync(cartId: Long): List<CartItem>

    @Query("SELECT SUM(qty) FROM cart_items WHERE cart_id = :cartId")
    fun getCartItemCountByCartId(cartId: Long): Flow<Int?>

    @Query("SELECT * FROM cart_items WHERE cart_id = :cartId AND product_id = :productId LIMIT 1")
    suspend fun getCartItemByCartAndProduct(cartId: Long, productId: Long): CartItem?

    // Peminjaman
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPeminjaman(peminjaman: Peminjaman): Long

    @Transaction
    @Query("SELECT * FROM peminjamans WHERE user_id = :userId ORDER BY id DESC")
    fun getPeminjamansByUserId(userId: Long): Flow<List<PeminjamanWithDetails>>

    @Transaction
    @Query("SELECT * FROM peminjamans ORDER BY id DESC")
    fun getAllPeminjamans(): Flow<List<PeminjamanWithDetails>>

    @Transaction
    @Query("SELECT * FROM peminjamans WHERE status = :status ORDER BY id DESC")
    fun getPeminjamansByStatus(status: String): Flow<List<PeminjamanWithDetails>>

    @Query("UPDATE peminjamans SET status = :status WHERE id = :id")
    suspend fun updatePeminjamanStatus(id: Long, status: String)

    @Query("UPDATE peminjamans SET status = :status, tanggal_pinjam = :tanggalPinjam, tanggal_kembali = :tanggalKembali WHERE id = :id")
    suspend fun updatePeminjamanStatusAndDates(id: Long, status: String, tanggalPinjam: Long, tanggalKembali: Long)

    @Query("SELECT COUNT(*) FROM peminjamans WHERE status = 'Menunggu'")
    suspend fun getPeminjamanMenungguCount(): Int

    @Query("SELECT COUNT(*) FROM peminjamans WHERE status = 'Disetujui'")
    suspend fun getPeminjamanAktifCount(): Int

    @Query("SELECT * FROM peminjamans WHERE status = 'Disetujui' AND tanggal_kembali < :currentTime")
    suspend fun getExpiredApprovedPeminjamans(currentTime: Long): List<Peminjaman>

    @Query("SELECT * FROM peminjamans WHERE id = :id LIMIT 1")
    suspend fun getPeminjamanById(id: Long): Peminjaman?

    // DetailPeminjaman
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDetailPeminjaman(detail: DetailPeminjaman)

    @Query("SELECT * FROM detail_peminjamans WHERE peminjaman_id = :peminjamanId")
    suspend fun getDetailsByPeminjamanIdSync(peminjamanId: Long): List<DetailPeminjaman>
}
