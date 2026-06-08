package com.rentopia.app.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "produks")
data class Produk(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "nama_produk") val namaProduk: String,
    val deskripsi: String,
    val kategori: String, // "game" or "android"
    @ColumnInfo(name = "harga_sewa") val hargaSewa: Double,
    val stok: Int = 0,
    @ColumnInfo(name = "gambar_uri") val gambarUri: String? = null,
    @ColumnInfo(name = "link_akses") val linkAkses: String
)
