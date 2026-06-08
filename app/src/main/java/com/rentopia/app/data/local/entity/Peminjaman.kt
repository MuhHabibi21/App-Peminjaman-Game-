package com.rentopia.app.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "peminjamans",
    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["id"],
            childColumns = ["user_id"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Peminjaman(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "user_id", index = true) val userId: Long,
    @ColumnInfo(name = "tanggal_pinjam") val tanggalPinjam: Long? = null,
    @ColumnInfo(name = "tanggal_kembali") val tanggalKembali: Long? = null,
    val status: String = "Menunggu" // Menunggu, Disetujui, Ditolak, Selesai
)
