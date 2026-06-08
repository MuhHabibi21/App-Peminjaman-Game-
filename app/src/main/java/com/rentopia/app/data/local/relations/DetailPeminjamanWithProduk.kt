package com.rentopia.app.data.local.relations

import androidx.room.Embedded
import androidx.room.Relation
import com.rentopia.app.data.local.entity.DetailPeminjaman
import com.rentopia.app.data.local.entity.Produk

data class DetailPeminjamanWithProduk(
    @Embedded val detail: DetailPeminjaman,
    @Relation(
        parentColumn = "product_id",
        entityColumn = "id"
    )
    val produk: Produk?
)
