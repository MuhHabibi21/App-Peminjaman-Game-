package com.rentopia.app.data.local.relations

import androidx.room.Embedded
import androidx.room.Relation
import com.rentopia.app.data.local.entity.DetailPeminjaman
import com.rentopia.app.data.local.entity.Peminjaman
import com.rentopia.app.data.local.entity.User

data class PeminjamanWithDetails(
    @Embedded val peminjaman: Peminjaman,
    @Relation(
        entity = DetailPeminjaman::class,
        parentColumn = "id",
        entityColumn = "peminjaman_id"
    )
    val detailsWithProduk: List<DetailPeminjamanWithProduk>,
    @Relation(
        parentColumn = "user_id",
        entityColumn = "id"
    )
    val user: User
)
