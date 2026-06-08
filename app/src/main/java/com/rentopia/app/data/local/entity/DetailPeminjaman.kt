package com.rentopia.app.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "detail_peminjamans",
    foreignKeys = [
        ForeignKey(
            entity = Peminjaman::class,
            parentColumns = ["id"],
            childColumns = ["peminjaman_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Produk::class,
            parentColumns = ["id"],
            childColumns = ["product_id"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class DetailPeminjaman(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "peminjaman_id", index = true) val peminjamanId: Long,
    @ColumnInfo(name = "product_id", index = true) val productId: Long,
    @ColumnInfo(name = "harga_sewa") val hargaSewa: Double,
    val qty: Int
)
